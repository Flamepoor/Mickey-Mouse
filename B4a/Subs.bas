B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=12.8
@EndOfDesignText@
'Code module
Sub Process_Globals
End Sub


' --- Bank balance (B4A-safe: no Matcher.GroupCount) ---
Public Sub BANK_NormalizeDigits(s As String) As String
	Try
		If s = Null Then Return ""
		Dim t As String = s
		t = t.Replace("۰","0").Replace("۱","1").Replace("۲","2").Replace("۳","3").Replace("۴","4")
		t = t.Replace("۵","5").Replace("۶","6").Replace("۷","7").Replace("۸","8").Replace("۹","9")
		t = t.Replace("٠","0").Replace("١","1").Replace("٢","2").Replace("٣","3").Replace("٤","4")
		t = t.Replace("٥","5").Replace("٦","6").Replace("٧","7").Replace("٨","8").Replace("٩","9")
		t = t.Replace(",","").Replace("،","").Replace(" ","").Replace(Chr(160),"")
		Return t.Trim
	Catch
		Return ""
	End Try
End Sub

' Map only persian/arabic digits → latin; keep commas and dots
Private Sub BANK_MapDigitsOnly(s As String) As String
	Try
		If s = Null Then Return ""
		Dim t As String = s
		t = t.Replace("۰","0").Replace("۱","1").Replace("۲","2").Replace("۳","3").Replace("۴","4")
		t = t.Replace("۵","5").Replace("۶","6").Replace("۷","7").Replace("۸","8").Replace("۹","9")
		t = t.Replace("٠","0").Replace("١","1").Replace("٢","2").Replace("٣","3").Replace("٤","4")
		t = t.Replace("٥","5").Replace("٦","6").Replace("٧","7").Replace("٨","8").Replace("٩","9")
		Return t.Trim
	Catch
		Return s
	End Try
End Sub

Public Sub BANK_FindBalance(body As String) As String
	Try
		If body = Null Or body = "" Then Return ""
		Dim patterns As List
		patterns.Initialize
		' full match includes label; we strip label after
		patterns.Add("(?:مانده|موجود[یي])\s*[:：]?\s*[\d٠-٩۰-۹,،\.]+")
		patterns.Add("(?:موجودی\s*حساب|موجودی)\s*[:：]?\s*[\d٠-٩۰-۹,،\.]+")
		Dim pi As Int
		For pi = 0 To patterns.Size - 1
			Dim pat As String = patterns.Get(pi)
			Dim m As Matcher = Regex.Matcher2(pat, Regex.MULTILINE, body)
			If m.Find Then
				Dim hit As String = m.Match.Trim
				' strip leading label words
				hit = hit.Replace("موجودی حساب","").Replace("موجودی","").Replace("موجودي","").Replace("مانده","")
				hit = hit.Replace(":","").Replace("：","").Trim
				hit = BANK_MapDigitsOnly(hit)
				Dim digs As String = BANK_NormalizeDigits(hit)
				If digs.Length >= 3 And Regex.IsMatch("^\d+$", digs) Then
					Return hit   ' keep commas
				End If
			End If
		Next
		' line fallback
		Dim tmp As String = body.Replace(Chr(13), "")
		Dim lines() As String = Regex.Split(Chr(10), tmp)
		Dim li As Int
		For li = 0 To lines.Length - 1
			Dim ln As String = lines(li).Trim
			If ln.StartsWith("مانده") Or ln.StartsWith("موجودی") Or ln.StartsWith("موجودي") Then
				Dim m2 As Matcher = Regex.Matcher2("[\d٠-٩۰-۹,،\.]+", 0, ln)
				If m2.Find Then
					Dim hit2 As String = BANK_MapDigitsOnly(m2.Match.Trim)
					Dim digs2 As String = BANK_NormalizeDigits(hit2)
					If digs2.Length >= 3 And Regex.IsMatch("^\d+$", digs2) Then Return hit2
				End If
			End If
		Next
	Catch
		Log("BANK_FindBalance: " & LastException)
	End Try
	Return ""
End Sub

Public Sub BANK_IsBank(address As String, body As String) As Boolean
	Try
		If body = Null Then body = ""
		If address = Null Then address = ""
		Dim a As String = address.ToLowerCase
		Dim b As String = body

		' قبض اپراتور را بانک حساب نکن (باقيمانده داخل متن ایرانسل hasBalanceWord را فریب می‌دهد)
		If b.Contains("ايرانسل") Or b.Contains("ایرانسل") Or b.Contains("همراه اول") Or _
		   b.Contains("رايتل") Or b.Contains("رایتل") Or b.Contains("سيم‌کارت") Or b.Contains("سیم کارت") Or _
		   a.Contains("irancell") Or a.Contains("mci") Or a.Contains("rightel") Then
			Return False
		End If

		Dim hasBalanceWord As Boolean = b.Contains("مانده") Or b.Contains("موجودی") Or b.Contains("موجودي")
		If hasBalanceWord = False Then Return False

		' any sender that looks like a bank
		If a.Contains("bank") Or a.Contains("mellat") Or a.Contains("saman") Or a.Contains("melli") Or _
		   a.Contains("sepah") Or a.Contains("tejarat") Or a.Contains("saderat") Or a.Contains("pasargad") Or _
		   a.Contains("keshavarzi") Or a.Contains("ayandeh") Or a.Contains("sina") Or a.Contains("shahr") Or _
		   a.Contains("maskan") Or a.Contains("refah") Or a.Contains("ansar") Or a.Contains("resalat") Or _
		   a.Contains("blu") Or a.Contains("blubank") Or a.Contains("bmi") Or a.Contains("izbank") Or _
		   a.Contains("parsian") Or a.Contains("karafarin") Or a.Contains("mehr") Then
			Return True
		End If

		If b.Contains("بانک") Or b.Contains("بانك") Or b.Contains("بلو") Then
			Return True
		End If

		' Mellat compact: حساب + واریز|برداشت|مانده + digits (often NO "بانک" in body)
		If b.Contains("حساب") And (b.Contains("واریز") Or b.Contains("برداشت") Or b.Contains("مانده")) Then
			If Regex.IsMatch("[\d٠-٩۰-۹]{4,}", b) Then Return True
		End If

		' last resort: مانده/موجودی + enough digits (covers unknown bank senders)
		' B4A: Regex.IsMatch(Pattern, Text) — pattern FIRST
		If Regex.IsMatch("[\d٠-٩۰-۹]{5,}", b) Then Return True
	Catch
		Log("BANK_IsBank: " & LastException)
	End Try
	Return False
End Sub

Public Sub BANK_IsBank_BodyOnly(body As String) As Boolean
	Return BANK_IsBank("", body)
End Sub


' ========== Dual SIM ==========
' Slot 0 = SIM 1, Slot 1 = SIM 2. Never swap or share one SIM's name to the other.
Private Sub JO_Subs As JavaObject
	Dim jo As JavaObject
	Try
		jo.InitializeStatic(Application.PackageName & ".subs")
	Catch
		jo.InitializeContext
	End Try
	Return jo
End Sub

Public Sub GetSIM1Operator As String
	Try
		Dim r As String = JO_Subs.RunMethod("getSIMOperatorBySlot", Array(0))
		If r = Null Then Return ""
		Return r.Trim
	Catch
		Log("GetSIM1Operator: " & LastException.Message)
		Return ""
	End Try
End Sub

Public Sub GetSIM2Operator As String
	Try
		Dim r As String = JO_Subs.RunMethod("getSIMOperatorBySlot", Array(1))
		If r = Null Then Return ""
		Return r.Trim
	Catch
		Log("GetSIM2Operator: " & LastException.Message)
		Return ""
	End Try
End Sub

' Footer display: always "SIM 1: X | SIM 2: Y" when possible
Public Sub GetBothOperators As String
	Try
		Dim r As String = JO_Subs.RunMethod("getBothSIMOperators", Null)
		If r = Null Then r = ""
		r = r.Trim
		If r <> "" Then
			Log("GetBothOperators => " & r)
			Return r
		End If
	Catch
		Log("GetBothOperators: " & LastException.Message)
	End Try
	Dim a As String = GetSIM1Operator
	Dim b As String = GetSIM2Operator
	Return FormatFooterCarriers(a, b)
End Sub

Public Sub FormatFooterCarriers(op1 As String, op2 As String) As String
	Dim a As String = ""
	Dim b As String = ""
	If op1 <> Null Then a = op1.Trim
	If op2 <> Null Then b = op2.Trim
	If a <> "" And b <> "" Then
		If a.EqualsIgnoreCase(b) Then Return "SIM 1: " & a & " | SIM 2: " & b
		Return "SIM 1: " & a & " | SIM 2: " & b
	End If
	If a <> "" Then Return "SIM 1: " & a
	If b <> "" Then Return "SIM 2: " & b
	Return ""
End Sub

Public Sub Detect_BankName(address As String, body As String) As String
	Try
		If address = Null Then address = ""
		If body = Null Then body = ""
		Dim a As String = address.ToLowerCase
		Dim b As String = body

		If a.Contains("mellat") Or a.Contains("bank mellat") Then Return "بانک ملت"
		If a.Contains("keshavarzi") Or b.Contains("bki.ir") Then Return "بانک کشاورزی"
		If a.Contains("izbank") Then Return "بانک ایران زمین"
		If a.Contains("saman") Then Return "بانک سامان"
		If a.Contains("melli") Or a.Contains("bmi") Then Return "بانک ملی"
		If a.Contains("sepah") Then Return "بانک سپه"
		If a.Contains("tejarat") Then Return "بانک تجارت"
		If a.Contains("saderat") Then Return "بانک صادرات"
		If a.Contains("pasargad") Then Return "بانک پاسارگاد"
		If a.Contains("parsian") Then Return "بانک پارسیان"
		If a.Contains("maskan") Then Return "بانک مسکن"
		If a.Contains("refah") Then Return "بانک رفاه"
		If a.Contains("shahr") Then Return "بانک شهر"
		If a.Contains("sina") Then Return "بانک سینا"
		If a.Contains("ayandeh") Then Return "بانک آینده"
		If a.Contains("blu") Or a.Contains("blubank") Or b.Contains("بلو") Then Return "بلو"
		If a.Contains("resalat") Then Return "بانک رسالت"
		If a.Contains("karafarin") Then Return "بانک کارآفرین"
		If a.Contains("mehr") Then Return "بانک مهر"

		If b.Contains("بانک ملت") Or b.Contains("بانك ملت") Then Return "بانک ملت"
		If b.Contains("بانک ملی") Or b.Contains("بانك ملي") Then Return "بانک ملی"
		If b.Contains("بانک سامان") Then Return "بانک سامان"
		If b.Contains("بانک سپه") Then Return "بانک سپه"
		If b.Contains("بانک تجارت") Then Return "بانک تجارت"
		If b.Contains("بانک صادرات") Then Return "بانک صادرات"
		If b.Contains("بانک پاسارگاد") Then Return "بانک پاسارگاد"
		If b.Contains("بانک پارسیان") Then Return "بانک پارسیان"
		If b.Contains("بانک مسکن") Then Return "بانک مسکن"
		If b.Contains("بانک رفاه") Then Return "بانک رفاه"
		If b.Contains("بانک شهر") Then Return "بانک شهر"
		If b.Contains("بانک سینا") Then Return "بانک سینا"
		If b.Contains("بانک آینده") Then Return "بانک آینده"
		If b.Contains("بانک کشاورزی") Then Return "بانک کشاورزی"
		If b.Contains("بلو") Then Return "بلو"

		Dim clean As String = address.Trim
		If clean.Length > 2 And clean.Length < 40 Then Return clean
	Catch
		Log("Detect_BankName: " & LastException)
	End Try
	Return ""
End Sub
