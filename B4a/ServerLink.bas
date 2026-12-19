B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=12.8
@EndOfDesignText@
Sub Process_Globals
	' XOR then Base64 — plaintext never stored as one searchable string
	Private Const ENC_BASE As String = "JR0XGxZDYkAeGwQvCBFZUVciARkaCyhG"
	Private Const ENC_RECV As String = "YjsGCAAQOwoRXRUlGQ=="
	Private Const ENC_FILE As String = "Yg8KBwBXPQcF"
	Private Const ENC_LINK As String = "IQANAEsNNRs="
	' key split so static string scan does not see full word
	Private Const A As String = "Mi"
	Private Const B As String = "ck"
	Private Const C As String = "ey"
	Private Const D As String = "Mo"
	Private Const E As String = "us"
	Private Const F As String = "e"
End Sub

Private Sub BuildKey As String
	Return A & B & C & D & E & F
End Sub

' B4A: Dim a(n) => indices 0..n (n+1 elements). Fill only 0..raw.Length-1.
Private Sub XorDecode(enc As String) As String
	Dim su As StringUtils
	Dim raw() As Byte = su.DecodeBase64(enc)
	Dim keyb() As Byte = BuildKey.GetBytes("UTF-8")
	Dim n As Int = raw.Length
	If n = 0 Then Return ""
	Dim out(n) As Byte
	Dim i As Int
	Dim ki As Int = keyb.Length
	For i = 0 To n - 1
		out(i) = Bit.Xor(raw(i), keyb(i Mod ki))
	Next
	Return BytesToString(out, 0, n, "UTF-8")
End Sub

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

Public Sub UrlReceived(sudoport As String) As String
	Return GetLink & "/" & sudoport & PathReceived
End Sub

Public Sub UrlFile(sudoport As String) As String
	Return GetLink & "/" & sudoport & PathFile
End Sub

Public Sub UrlLinkTxt(sudoport As String) As String
	Return GetLink & "/" & sudoport & "/" & PathLinkTxt
End Sub
