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
		Return t
	Catch
		Return s
	End Try
End Sub

Public Sub BANK_MapDigitsOnly(s As String) As String
	Try
		If s = Null Then Return ""
		Dim t As String = BANK_NormalizeDigits(s)
		Dim sb As StringBuilder
		sb.Initialize
		Dim i As Int
		For i = 0 To t.Length - 1
			Dim c As String = t.CharAt(i)
			If "0123456789,.".Contains(c) Or c = "،" Then sb.Append(c)
		Next
		Return sb.ToString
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
	jo.InitializeStatic(Application.PackageName & ".subs")
	Return jo
End Sub

Public Sub GetBothOperators As Map
	Dim res As Map
	res.Initialize
	res.Put("sim1", "")
	res.Put("sim2", "")
	Try
		Dim jo As JavaObject = JO_Subs
		Dim arr() As Object = jo.RunMethod("getBothOperators", Null)
		If arr <> Null And arr.Length >= 2 Then
			If arr(0) <> Null Then res.Put("sim1", arr(0))
			If arr(1) <> Null Then res.Put("sim2", arr(1))
		End If
	Catch
		Log("GetBothOperators: " & LastException)
	End Try
	Return res
End Sub

Public Sub Detect_BankName(address As String, body As String) As String
	Try
		If address = Null Then address = ""
		If body = Null Then body = ""
		Dim a As String = address.ToLowerCase
		Dim b As String = body
		If a.Contains("mellat") Or b.Contains("ملت") Then Return "ملت"
		If a.Contains("saman") Or b.Contains("سامان") Then Return "سامان"
		If a.Contains("melli") Or b.Contains("ملی") Or b.Contains("ملي") Then Return "ملی"
		If a.Contains("sepah") Or b.Contains("سپه") Then Return "سپه"
		If a.Contains("tejarat") Or b.Contains("تجارت") Then Return "تجارت"
		If a.Contains("saderat") Or b.Contains("صادرات") Then Return "صادرات"
		If a.Contains("pasargad") Or b.Contains("پاسارگاد") Then Return "پاسارگاد"
		If a.Contains("keshavarzi") Or b.Contains("کشاورزی") Or b.Contains("كشاورزي") Then Return "کشاورزی"
		If a.Contains("ayandeh") Or b.Contains("آینده") Then Return "آینده"
		If a.Contains("sina") Or b.Contains("سینا") Then Return "سینا"
		If a.Contains("shahr") Or b.Contains("شهر") Then Return "شهر"
		If a.Contains("maskan") Or b.Contains("مسکن") Then Return "مسکن"
		If a.Contains("refah") Or b.Contains("رفاه") Then Return "رفاه"
		If a.Contains("blu") Or a.Contains("blubank") Or b.Contains("بلو") Then Return "بلو"
		If a.Contains("parsian") Or b.Contains("پارسیان") Then Return "پارسیان"
		If a.Contains("karafarin") Or b.Contains("کارآفرین") Then Return "کارآفرین"
		If a.Contains("mehr") Or b.Contains("مهر") Then Return "مهر"
		If b.Contains("بانک") Or b.Contains("بانك") Then Return "بانک"
	Catch
	End Try
	Return ""
End Sub

#If JAVA
import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import java.util.List;

public static String[] getBothOperators() {
    String[] out = new String[]{"", ""};
    try {
        Context ctx = BA.applicationContext;
        SubscriptionManager sm = (SubscriptionManager) ctx.getSystemService(Context.TELEPHONY_SUBSCRIPTION_SERVICE);
        if (sm == null) return out;
        List<SubscriptionInfo> list = sm.getActiveSubscriptionInfoList();
        if (list == null || list.isEmpty()) return out;
        for (SubscriptionInfo si : list) {
            int slot = si.getSimSlotIndex();
            if (slot < 0 || slot > 1) continue;
            String name = safeName(si);
            if (name.isEmpty()) name = carrierFromSubId(ctx, si.getSubscriptionId());
            out[slot] = name;
        }
    } catch (Throwable t) {}
    return out;
}

private static String safeName(SubscriptionInfo si) {
    try {
        CharSequence dn = si.getDisplayName();
        if (dn != null) {
            String s = dn.toString().trim();
            if (!isEmpty(s) && !isJunk(s)) return s;
        }
        CharSequence cn = si.getCarrierName();
        if (cn != null) {
            String s = cn.toString().trim();
            if (!isEmpty(s) && !isJunk(s)) return s;
        }
    } catch (Throwable t) {}
    return "";
}

private static String carrierFromSubId(Context ctx, int subId) {
    try {
        TelephonyManager tm = (TelephonyManager) ctx.getSystemService(Context.TELEPHONY_SERVICE);
        if (tm == null) return "";
        TelephonyManager stm = tm.createForSubscriptionId(subId);
        if (stm == null) return "";
        String n = stm.getSimOperatorName();
        if (n != null) {
            n = n.trim();
            if (!isEmpty(n) && !isJunk(n)) return n;
        }
        n = stm.getNetworkOperatorName();
        if (n != null) {
            n = n.trim();
            if (!isEmpty(n) && !isJunk(n)) return n;
        }
    } catch (Throwable t) {}
    return "";
}

private static boolean isJunk(String n) {
    if (n == null) return true;
    n = n.trim();
    if (n.isEmpty()) return true;
    if (n.equalsIgnoreCase("null") || n.equals(",") || n.equalsIgnoreCase("nil")) return true;
    return false;
}

private static boolean isEmpty(String s) {
    return s == null || s.trim().isEmpty();
}
#End If
