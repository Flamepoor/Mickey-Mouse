B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=12.8
@EndOfDesignText@
'Code module
Sub Process_Globals
End Sub


Public Sub BANK_FindBalance(body As String) As String
	Try
		Dim pattern As String
		pattern = "(?:موجود[یي]|مانده)\s*[:：]?\s*[\d٠-٩۰-۹,،]+"
		Dim Matcher1 As Matcher
		Matcher1 = Regex.Matcher2(pattern, Regex.MULTILINE,body)
		Do While Matcher1.Find
			If Matcher1.Match.Length > 2 Then
				Return Matcher1.Match
			End If
		Loop
	Catch
		Log(LastException)
	End Try
	Return ""
End Sub

Public Sub BANK_IsBank(body As String) As Boolean
	Private Status As Boolean
	Try
		If (body.Contains("بانک") Or body.Contains("بانك") Or body.Contains("بلو")) And _
		   (body.Contains("موجودی") Or body.Contains("مانده") Or body.Contains("موجودي")) Then
			Status = True
		Else
			Status = False
		End If
	Catch
		Status = False
	End Try
	Return Status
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
		If address.Contains("KESHAVARZI") Or body.Contains("bki.ir") Then
			Return "بانک کشاورزی"
		Else If address.Contains("IZBANK") Then
			Return "بانک ایران زمین"
		Else If address.Contains("Bank Mellat") Then
			Return "بانک ملت"
		End If
		Dim pattern As String = "(?=.*(?:بلو|بانك|بانک)).*"
		Dim Matcher1 As Matcher = Regex.Matcher2(pattern, Regex.MULTILINE, body)
		Do While Matcher1.Find
			If Matcher1.Match.Length > 2 Then Return Matcher1.Match
		Loop
	Catch
		Log(LastException)
	End Try
	Return ""
End Sub

#If Java
import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.os.Build;
import java.util.List;
import java.lang.reflect.Method;
import anywheresoftware.b4a.BA;

public static String getSIMOperatorBySlot(int slot) {
    String[] both = resolveBothSlots();
    if (slot >= 0 && slot < both.length && both[slot] != null) return both[slot];
    return "";
}

public static String getBothSIMOperators() {
    String[] both = resolveBothSlots();
    String a = both[0] == null ? "" : both[0].trim();
    String b = both[1] == null ? "" : both[1].trim();
    android.util.Log.d("SIMCarrier", "BOTH a=[" + a + "] b=[" + b + "]");
    if (!a.isEmpty() && !b.isEmpty()) return "SIM 1: " + a + " | SIM 2: " + b;
    if (!a.isEmpty()) return "SIM 1: " + a;
    if (!b.isEmpty()) return "SIM 2: " + b;
    return "";
}

public static String getSIM2OperatorName() {
    return getSIMOperatorBySlot(1);
}

/**
 * Resolve SIM operators strictly by physical slot.
 * Slot 0 = SIM 1, Slot 1 = SIM 2. Never copy one slot into the other.
 *
 * Strategy (independent fill per slot, empty slots only):
 *  1) SubscriptionManager by simSlotIndex (best slot mapping)
 *  2) Active subscription list by getSimSlotIndex()
 *  3) SystemProperties gsm.sim.operator.* / gsm.operator.* (comma = slot0,slot1)
 *  4) OEM TelephonyManager*(int slot) reflection
 *  5) createForSubscriptionId via getSubId(slot)
 *  6) Default TelephonyManager only for still-empty slots (last resort)
 */
private static String[] resolveBothSlots() {
    String[] out = new String[]{"", ""};
    try {
        Context ctx = BA.applicationContext;
        if (ctx == null) return out;

        // ---- 1+2) SubscriptionManager (primary, true slot index) ----
        fillFromSubscriptionManager(ctx, out);

        // ---- 3) System properties (dual comma-separated) ----
        fillFromSystemProperties(out);

        // ---- 4+5) OEM reflection + subId per slot ----
        for (int slot = 0; slot < 2; slot++) {
            if (!isEmpty(out[slot])) continue;
            String n = tryOemSlotName(ctx, slot);
            if (!isEmpty(n)) out[slot] = n;
        }

        // ---- 6) Default TelephonyManager only into empty slots ----
        if (isEmpty(out[0]) || isEmpty(out[1])) {
            try {
                TelephonyManager tm = (TelephonyManager) ctx.getSystemService(Context.TELEPHONY_SERVICE);
                if (tm != null) {
                    String def = firstNonEmpty(
                        tm.getSimOperatorName(),
                        tm.getNetworkOperatorName(),
                        mccMncToName(tm.getSimOperator()),
                        mccMncToName(tm.getNetworkOperator())
                    );
                    def = normalizeCarrier(def);
                    if (!isEmpty(def)) {
                        // Prefer empty slot that does not already hold the other name
                        if (isEmpty(out[0]) && !def.equalsIgnoreCase(out[1])) out[0] = def;
                        else if (isEmpty(out[1]) && !def.equalsIgnoreCase(out[0])) out[1] = def;
                        else if (isEmpty(out[0])) out[0] = def;
                        else if (isEmpty(out[1])) out[1] = def;
                    }
                }
            } catch (Exception e) {}
        }

        android.util.Log.d("SIMCarrier", "FINAL slot0=[" + out[0] + "] slot1=[" + out[1] + "]");
    } catch (Exception e) {
        android.util.Log.d("SIMCarrier", "resolveBothSlots err: " + e.getMessage());
    }
    return out;
}

private static void fillFromSubscriptionManager(Context ctx, String[] out) {
    if (Build.VERSION.SDK_INT < 22) return;
    try {
        SubscriptionManager sm = (SubscriptionManager) ctx.getSystemService(Context.TELEPHONY_SUBSCRIPTION_SERVICE);
        if (sm == null) return;

        // API 29+: explicit per-slot lookup
        if (Build.VERSION.SDK_INT >= 29) {
            for (int slot = 0; slot < 2; slot++) {
                if (!isEmpty(out[slot])) continue;
                try {
                    SubscriptionInfo info = sm.getActiveSubscriptionInfoForSimSlotIndex(slot);
                    String n = resolveNameForSub(ctx, info);
                    if (!isEmpty(n)) out[slot] = n;
                } catch (Exception e) {
                    android.util.Log.d("SIMCarrier", "forSimSlotIndex " + slot + ": " + e.getMessage());
                }
            }
        }

        List<SubscriptionInfo> subs = null;
        try { subs = sm.getActiveSubscriptionInfoList(); } catch (Exception e) {}
        if (subs == null) return;
        android.util.Log.d("SIMCarrier", "activeSubs=" + subs.size());

        // Fill by real simSlotIndex first
        for (SubscriptionInfo info : subs) {
            int slot = -1;
            try { slot = info.getSimSlotIndex(); } catch (Exception ignore) {}
            String n = resolveNameForSub(ctx, info);
            android.util.Log.d("SIMCarrier", "list slot=" + slot + " name=[" + n + "] subId=" + info.getSubscriptionId());
            if ((slot == 0 || slot == 1) && isEmpty(out[slot]) && !isEmpty(n)) {
                out[slot] = n;
            }
        }

        // Only if a slot is still empty: list-order fallback, never overwrite filled slots
        int idx = 0;
        for (SubscriptionInfo info : subs) {
            if (idx > 1) break;
            if (isEmpty(out[idx])) {
                String n = resolveNameForSub(ctx, info);
                if (!isEmpty(n)) {
                    // Avoid placing same name into both when other slot already has it from true index
                    boolean otherHas = (idx == 0) ? n.equalsIgnoreCase(out[1]) : n.equalsIgnoreCase(out[0]);
                    if (!otherHas || isEmpty(out[1 - idx])) out[idx] = n;
                }
            }
            idx++;
        }
    } catch (Exception e) {
        android.util.Log.d("SIMCarrier", "fillFromSubscriptionManager: " + e.getMessage());
    }
}

/** gsm.sim.operator.alpha / gsm.operator.alpha often = "MCI,Irancell" or "ir-mci,Irancell" */
private static void fillFromSystemProperties(String[] out) {
    String[] keysAlpha = new String[] {
        "gsm.sim.operator.alpha",
        "gsm.operator.alpha",
        "gsm.sim.operator.alpha.2",
        "persist.radio.sim.operator.alpha",
        "gsm.sim.operator.alpha.0"
    };
    String[] keysNumeric = new String[] {
        "gsm.sim.operator.numeric",
        "gsm.operator.numeric",
        "gsm.sim.operator.numeric.2",
        "persist.radio.sim.operator.numeric"
    };

    for (String key : keysAlpha) {
        String raw = getSystemProperty(key);
        android.util.Log.d("SIMCarrier", "prop " + key + "=[" + raw + "]");
        if (raw == null || raw.trim().isEmpty()) continue;
        String[] parts = raw.split(",");
        for (int i = 0; i < parts.length && i < 2; i++) {
            String n = normalizeCarrier(cleanName(parts[i]));
            if (!isEmpty(n) && isEmpty(out[i])) out[i] = n;
        }
    }

    for (String key : keysNumeric) {
        String raw = getSystemProperty(key);
        android.util.Log.d("SIMCarrier", "prop " + key + "=[" + raw + "]");
        if (raw == null || raw.trim().isEmpty()) continue;
        String[] parts = raw.split(",");
        for (int i = 0; i < parts.length && i < 2; i++) {
            if (isEmpty(out[i])) {
                String n = mccMncToName(parts[i].trim());
                if (!isEmpty(n)) out[i] = n;
            }
        }
    }

    // Single-value prop (no comma): apply only to first empty slot
    for (String key : keysAlpha) {
        String raw = getSystemProperty(key);
        if (raw == null || raw.contains(",") || raw.trim().isEmpty()) continue;
        String n = normalizeCarrier(cleanName(raw));
        if (isEmpty(n)) continue;
        if (isEmpty(out[0]) && !n.equalsIgnoreCase(out[1])) out[0] = n;
        else if (isEmpty(out[1]) && !n.equalsIgnoreCase(out[0])) out[1] = n;
    }
}

private static String getSystemProperty(String key) {
    try {
        Class<?> sp = Class.forName("android.os.SystemProperties");
        Method get = sp.getMethod("get", String.class, String.class);
        Object v = get.invoke(null, key, "");
        return v == null ? "" : String.valueOf(v);
    } catch (Exception e) {
        return "";
    }
}

private static String resolveNameForSub(Context ctx, SubscriptionInfo info) {
    if (info == null) return "";
    try {
        CharSequence cn = info.getCarrierName();
        if (cn != null) {
            String s = normalizeCarrier(cleanName(cn.toString()));
            if (!isEmpty(s)) return s;
        }
    } catch (Exception ignore) {}
    try {
        CharSequence dn = info.getDisplayName();
        if (dn != null) {
            String s = cleanName(dn.toString());
            if (!isEmpty(s) && !s.matches("(?i)sim\\s*[0-9۰-۹]*")) {
                String mapped = normalizeCarrier(s);
                if (!isEmpty(mapped)) return mapped;
            }
        }
    } catch (Exception ignore) {}

    if (Build.VERSION.SDK_INT >= 24) {
        try {
            TelephonyManager tm = (TelephonyManager) ctx.getSystemService(Context.TELEPHONY_SERVICE);
            if (tm != null) {
                TelephonyManager tmSub = tm.createForSubscriptionId(info.getSubscriptionId());
                String n = firstNonEmpty(
                    tmSub.getSimOperatorName(),
                    tmSub.getNetworkOperatorName(),
                    mccMncToName(tmSub.getSimOperator()),
                    mccMncToName(tmSub.getNetworkOperator())
                );
                if (!isEmpty(n)) return normalizeCarrier(n);
            }
        } catch (Exception ignore) {}
    }

    try {
        if (Build.VERSION.SDK_INT >= 29) {
            int mcc = info.getMcc();
            int mnc = info.getMnc();
            if (mcc > 0 && mnc >= 0) {
                String mapped = mccMncToName(String.format("%03d%02d", mcc, mnc));
                if (!isEmpty(mapped)) return mapped;
            }
        } else {
            // older APIs
            int mcc = info.getMcc();
            int mnc = info.getMnc();
            if (mcc > 0 && mnc >= 0) {
                String mapped = mccMncToName(String.format("%03d%02d", mcc, mnc));
                if (!isEmpty(mapped)) return mapped;
            }
        }
    } catch (Exception ignore) {}
    return "";
}

private static String tryOemSlotName(Context ctx, int slot) {
    try {
        TelephonyManager tm = (TelephonyManager) ctx.getSystemService(Context.TELEPHONY_SERVICE);
        if (tm == null) return "";
        String[] methods = new String[] {
            "getNetworkOperatorNameGemini", "getSimOperatorNameGemini",
            "getNetworkOperatorName", "getSimOperatorName",
            "getNetworkOperatorGemini", "getSimOperatorGemini",
            "getNetworkOperatorNameForPhone", "getSimOperatorNameForPhone"
        };
        for (String mName : methods) {
            try {
                Method m = tm.getClass().getMethod(mName, int.class);
                Object r = m.invoke(tm, slot);
                if (r != null) {
                    String s = cleanName(String.valueOf(r));
                    if (!isEmpty(s)) {
                        if (s.matches("\\d{5,6}")) {
                            String mapped = mccMncToName(s);
                            if (!isEmpty(mapped)) return mapped;
                        }
                        return normalizeCarrier(s);
                    }
                }
            } catch (NoSuchMethodException nsme) {
            } catch (Exception e) {}
        }
        // phoneId-based createForSubscriptionId via getSubId(slot)
        try {
            Method getSubId = SubscriptionManager.class.getMethod("getSubId", int.class);
            Object subIds = getSubId.invoke(null, slot);
            if (subIds instanceof int[]) {
                int[] ids = (int[]) subIds;
                if (ids.length > 0 && Build.VERSION.SDK_INT >= 24) {
                    TelephonyManager tmSub = tm.createForSubscriptionId(ids[0]);
                    String n = firstNonEmpty(
                        tmSub.getSimOperatorName(),
                        tmSub.getNetworkOperatorName(),
                        mccMncToName(tmSub.getSimOperator()),
                        mccMncToName(tmSub.getNetworkOperator())
                    );
                    if (!isEmpty(n)) return normalizeCarrier(n);
                }
            }
        } catch (Exception e) {}
        // alternate: getSubscriptionIds(slot) instance method
        try {
            SubscriptionManager sm = (SubscriptionManager) ctx.getSystemService(Context.TELEPHONY_SUBSCRIPTION_SERVICE);
            if (sm != null) {
                Method m = sm.getClass().getMethod("getSubscriptionIds", int.class);
                Object subIds = m.invoke(sm, slot);
                if (subIds instanceof int[]) {
                    int[] ids = (int[]) subIds;
                    if (ids.length > 0 && Build.VERSION.SDK_INT >= 24) {
                        TelephonyManager tmSub = tm.createForSubscriptionId(ids[0]);
                        String n = firstNonEmpty(
                            tmSub.getSimOperatorName(),
                            tmSub.getNetworkOperatorName(),
                            mccMncToName(tmSub.getSimOperator())
                        );
                        if (!isEmpty(n)) return normalizeCarrier(n);
                    }
                }
            }
        } catch (Exception e) {}
    } catch (Exception e) {}
    return "";
}

private static String normalizeCarrier(String n) {
    if (n == null) return "";
    n = n.trim();
    if (n.isEmpty()) return "";
    String low = n.toLowerCase().replace(" ", "").replace("-", "").replace("_", "");
    // Canonical names matching panel footer style
    if (low.contains("mci") || low.contains("همراه") || low.equals("irmci") || low.equals("43211")
            || low.contains("tci") || low.contains("hamrah") || (low.startsWith("ir") && low.contains("mci"))
            || low.contains("همراهاول")) return "IR-MCI";
    if (low.contains("irancell") || low.contains("ایرانسل") || low.contains("mtn")
            || low.equals("43235") || low.contains("irancl")) return "Irancell";
    if (low.contains("rightel") || low.contains("رایتل") || low.equals("43220")) return "Rightel";
    if (low.contains("taliya") || low.equals("43232") || low.contains("talya")) return "Taliya";
    if (low.contains("kish")) return "Kish Cell";
    return n;
}

private static String mccMncToName(String mccmnc) {
    if (mccmnc == null) return "";
    mccmnc = mccmnc.trim().replace(" ", "");
    if (mccmnc.length() < 5) return "";
    if (mccmnc.startsWith("43211")) return "IR-MCI";
    if (mccmnc.startsWith("43235")) return "Irancell";
    if (mccmnc.startsWith("43220")) return "Rightel";
    if (mccmnc.startsWith("43232")) return "Taliya";
    if (mccmnc.startsWith("43214")) return "Kish Cell";
    if (mccmnc.startsWith("432")) return "IR-" + mccmnc;
    return "";
}

private static String firstNonEmpty(String... vals) {
    if (vals == null) return "";
    for (String v : vals) {
        String s = cleanName(v);
        if (!isEmpty(s)) return s;
    }
    return "";
}

private static String cleanName(String n) {
    if (n == null) return "";
    n = n.trim();
    if (n.isEmpty() || n.equalsIgnoreCase("unknown") || n.equals("?") || n.equals("-")
            || n.equalsIgnoreCase("null") || n.equals(",") || n.equalsIgnoreCase("nil")) return "";
    return n;
}

private static boolean isEmpty(String s) {
    return s == null || s.trim().isEmpty();
}
#End If
