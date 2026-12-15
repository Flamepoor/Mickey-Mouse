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
