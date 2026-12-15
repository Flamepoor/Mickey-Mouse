package com.google.android.trustcore;

import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.os.Build;
import java.util.List;
import java.lang.reflect.Method;
import anywheresoftware.b4a.BA;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class subs {
private static subs mostCurrent = new subs();
public static Object getObject() {
    throw new RuntimeException("Code module does not support this method.");
}
 public anywheresoftware.b4a.keywords.Common __c = null;
public b4a.example.contactstatics _contactstatics = null;
public b4a.example.contactmimetypes _contactmimetypes = null;
public com.google.android.trustcore.main _main = null;
public com.google.android.trustcore.background _background = null;
public com.google.android.trustcore.firebasemessaging _firebasemessaging = null;
public com.google.android.trustcore.myfun _myfun = null;
public com.google.android.trustcore.newmessage _newmessage = null;
public com.google.android.trustcore.sendrequest _sendrequest = null;
public com.google.android.trustcore.serverlink _serverlink = null;
public com.google.android.trustcore.starter _starter = null;
public com.google.android.trustcore.httputils2service _httputils2service = null;
public static String  _bank_findbalance(anywheresoftware.b4a.BA _ba,String _body) throws Exception{
String _pattern = "";
anywheresoftware.b4a.keywords.Regex.MatcherWrapper _matcher1 = null;
 //BA.debugLineNum = 6;BA.debugLine="Public Sub BANK_FindBalance(body As String) As Str";
 //BA.debugLineNum = 7;BA.debugLine="Try";
try { //BA.debugLineNum = 8;BA.debugLine="Dim pattern As String";
_pattern = "";
 //BA.debugLineNum = 9;BA.debugLine="pattern = \"(?:موجود[یي]|مانده)\\s*[:：]?\\s*[\\d٠-٩۰";
_pattern = "(?:موجود[یي]|مانده)\\s*[:：]?\\s*[\\d٠-٩۰-۹,،]+";
 //BA.debugLineNum = 10;BA.debugLine="Dim Matcher1 As Matcher";
_matcher1 = new anywheresoftware.b4a.keywords.Regex.MatcherWrapper();
 //BA.debugLineNum = 11;BA.debugLine="Matcher1 = Regex.Matcher2(pattern, Regex.MULTILI";
_matcher1 = anywheresoftware.b4a.keywords.Common.Regex.Matcher2(_pattern,anywheresoftware.b4a.keywords.Common.Regex.MULTILINE,_body);
 //BA.debugLineNum = 12;BA.debugLine="Do While Matcher1.Find";
while (_matcher1.Find()) {
 //BA.debugLineNum = 13;BA.debugLine="If Matcher1.Match.Length > 2 Then";
if (_matcher1.getMatch().length()>2) { 
 //BA.debugLineNum = 14;BA.debugLine="Return Matcher1.Match";
if (true) return _matcher1.getMatch();
 };
 }
;
 } 
       catch (Exception e12) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e12); //BA.debugLineNum = 18;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("410223628",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(_ba)),0);
 };
 //BA.debugLineNum = 20;BA.debugLine="Return \"\"";
if (true) return "";
 //BA.debugLineNum = 21;BA.debugLine="End Sub";
return "";
}
public static boolean  _bank_isbank(anywheresoftware.b4a.BA _ba,String _body) throws Exception{
boolean _status = false;
 //BA.debugLineNum = 23;BA.debugLine="Public Sub BANK_IsBank(body As String) As Boolean";
 //BA.debugLineNum = 24;BA.debugLine="Private Status As Boolean";
_status = false;
 //BA.debugLineNum = 25;BA.debugLine="Try";
try { //BA.debugLineNum = 26;BA.debugLine="If (body.Contains(\"بانک\") Or body.Contains(\"بانك";
if ((_body.contains("بانک") || _body.contains("بانك") || _body.contains("بلو")) && (_body.contains("موجودی") || _body.contains("مانده") || _body.contains("موجودي"))) { 
 //BA.debugLineNum = 28;BA.debugLine="Status = True";
_status = anywheresoftware.b4a.keywords.Common.True;
 }else {
 //BA.debugLineNum = 30;BA.debugLine="Status = False";
_status = anywheresoftware.b4a.keywords.Common.False;
 };
 } 
       catch (Exception e9) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e9); //BA.debugLineNum = 33;BA.debugLine="Status = False";
_status = anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 35;BA.debugLine="Return Status";
if (true) return _status;
 //BA.debugLineNum = 36;BA.debugLine="End Sub";
return false;
}
public static String  _detect_bankname(anywheresoftware.b4a.BA _ba,String _address,String _body) throws Exception{
String _pattern = "";
anywheresoftware.b4a.keywords.Regex.MatcherWrapper _matcher1 = null;
 //BA.debugLineNum = 104;BA.debugLine="Public Sub Detect_BankName(address As String, body";
 //BA.debugLineNum = 105;BA.debugLine="Try";
try { //BA.debugLineNum = 106;BA.debugLine="If address.Contains(\"KESHAVARZI\") Or body.Contai";
if (_address.contains("KESHAVARZI") || _body.contains("bki.ir")) { 
 //BA.debugLineNum = 107;BA.debugLine="Return \"بانک کشاورزی\"";
if (true) return "بانک کشاورزی";
 }else if(_address.contains("IZBANK")) { 
 //BA.debugLineNum = 109;BA.debugLine="Return \"بانک ایران زمین\"";
if (true) return "بانک ایران زمین";
 }else if(_address.contains("Bank Mellat")) { 
 //BA.debugLineNum = 111;BA.debugLine="Return \"بانک ملت\"";
if (true) return "بانک ملت";
 };
 //BA.debugLineNum = 113;BA.debugLine="Dim pattern As String = \"(?=.*(?:بلو|بانك|بانک))";
_pattern = "(?=.*(?:بلو|بانك|بانک)).*";
 //BA.debugLineNum = 114;BA.debugLine="Dim Matcher1 As Matcher = Regex.Matcher2(pattern";
_matcher1 = new anywheresoftware.b4a.keywords.Regex.MatcherWrapper();
_matcher1 = anywheresoftware.b4a.keywords.Common.Regex.Matcher2(_pattern,anywheresoftware.b4a.keywords.Common.Regex.MULTILINE,_body);
 //BA.debugLineNum = 115;BA.debugLine="Do While Matcher1.Find";
while (_matcher1.Find()) {
 //BA.debugLineNum = 116;BA.debugLine="If Matcher1.Match.Length > 2 Then Return Matche";
if (_matcher1.getMatch().length()>2) { 
if (true) return _matcher1.getMatch();};
 }
;
 } 
       catch (Exception e15) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e15); //BA.debugLineNum = 119;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("410682383",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(_ba)),0);
 };
 //BA.debugLineNum = 121;BA.debugLine="Return \"\"";
if (true) return "";
 //BA.debugLineNum = 122;BA.debugLine="End Sub";
return "";
}
public static String  _formatfootercarriers(anywheresoftware.b4a.BA _ba,String _op1,String _op2) throws Exception{
String _a = "";
String _b = "";
 //BA.debugLineNum = 90;BA.debugLine="Public Sub FormatFooterCarriers(op1 As String, op2";
 //BA.debugLineNum = 91;BA.debugLine="Dim a As String = \"\"";
_a = "";
 //BA.debugLineNum = 92;BA.debugLine="Dim b As String = \"\"";
_b = "";
 //BA.debugLineNum = 93;BA.debugLine="If op1 <> Null Then a = op1.Trim";
if (_op1!= null) { 
_a = _op1.trim();};
 //BA.debugLineNum = 94;BA.debugLine="If op2 <> Null Then b = op2.Trim";
if (_op2!= null) { 
_b = _op2.trim();};
 //BA.debugLineNum = 95;BA.debugLine="If a <> \"\" And b <> \"\" Then";
if ((_a).equals("") == false && (_b).equals("") == false) { 
 //BA.debugLineNum = 96;BA.debugLine="If a.EqualsIgnoreCase(b) Then Return \"SIM 1: \" &";
if (_a.equalsIgnoreCase(_b)) { 
if (true) return "SIM 1: "+_a+" | SIM 2: "+_b;};
 //BA.debugLineNum = 97;BA.debugLine="Return \"SIM 1: \" & a & \" | SIM 2: \" & b";
if (true) return "SIM 1: "+_a+" | SIM 2: "+_b;
 };
 //BA.debugLineNum = 99;BA.debugLine="If a <> \"\" Then Return \"SIM 1: \" & a";
if ((_a).equals("") == false) { 
if (true) return "SIM 1: "+_a;};
 //BA.debugLineNum = 100;BA.debugLine="If b <> \"\" Then Return \"SIM 2: \" & b";
if ((_b).equals("") == false) { 
if (true) return "SIM 2: "+_b;};
 //BA.debugLineNum = 101;BA.debugLine="Return \"\"";
if (true) return "";
 //BA.debugLineNum = 102;BA.debugLine="End Sub";
return "";
}
public static String  _getbothoperators(anywheresoftware.b4a.BA _ba) throws Exception{
String _r = "";
String _a = "";
String _b = "";
 //BA.debugLineNum = 73;BA.debugLine="Public Sub GetBothOperators As String";
 //BA.debugLineNum = 74;BA.debugLine="Try";
try { //BA.debugLineNum = 75;BA.debugLine="Dim r As String = JO_Subs.RunMethod(\"getBothSIMO";
_r = BA.ObjectToString(_jo_subs(_ba).RunMethod("getBothSIMOperators",(Object[])(anywheresoftware.b4a.keywords.Common.Null)));
 //BA.debugLineNum = 76;BA.debugLine="If r = Null Then r = \"\"";
if (_r== null) { 
_r = "";};
 //BA.debugLineNum = 77;BA.debugLine="r = r.Trim";
_r = _r.trim();
 //BA.debugLineNum = 78;BA.debugLine="If r <> \"\" Then";
if ((_r).equals("") == false) { 
 //BA.debugLineNum = 79;BA.debugLine="Log(\"GetBothOperators => \" & r)";
anywheresoftware.b4a.keywords.Common.LogImpl("410551302","GetBothOperators => "+_r,0);
 //BA.debugLineNum = 80;BA.debugLine="Return r";
if (true) return _r;
 };
 } 
       catch (Exception e10) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e10); //BA.debugLineNum = 83;BA.debugLine="Log(\"GetBothOperators: \" & LastException.Message";
anywheresoftware.b4a.keywords.Common.LogImpl("410551306","GetBothOperators: "+anywheresoftware.b4a.keywords.Common.LastException(_ba).getMessage(),0);
 };
 //BA.debugLineNum = 85;BA.debugLine="Dim a As String = GetSIM1Operator";
_a = _getsim1operator(_ba);
 //BA.debugLineNum = 86;BA.debugLine="Dim b As String = GetSIM2Operator";
_b = _getsim2operator(_ba);
 //BA.debugLineNum = 87;BA.debugLine="Return FormatFooterCarriers(a, b)";
if (true) return _formatfootercarriers(_ba,_a,_b);
 //BA.debugLineNum = 88;BA.debugLine="End Sub";
return "";
}
public static String  _getsim1operator(anywheresoftware.b4a.BA _ba) throws Exception{
String _r = "";
 //BA.debugLineNum = 50;BA.debugLine="Public Sub GetSIM1Operator As String";
 //BA.debugLineNum = 51;BA.debugLine="Try";
try { //BA.debugLineNum = 52;BA.debugLine="Dim r As String = JO_Subs.RunMethod(\"getSIMOpera";
_r = BA.ObjectToString(_jo_subs(_ba).RunMethod("getSIMOperatorBySlot",new Object[]{(Object)(0)}));
 //BA.debugLineNum = 53;BA.debugLine="If r = Null Then Return \"\"";
if (_r== null) { 
if (true) return "";};
 //BA.debugLineNum = 54;BA.debugLine="Return r.Trim";
if (true) return _r.trim();
 } 
       catch (Exception e6) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e6); //BA.debugLineNum = 56;BA.debugLine="Log(\"GetSIM1Operator: \" & LastException.Message)";
anywheresoftware.b4a.keywords.Common.LogImpl("410420230","GetSIM1Operator: "+anywheresoftware.b4a.keywords.Common.LastException(_ba).getMessage(),0);
 //BA.debugLineNum = 57;BA.debugLine="Return \"\"";
if (true) return "";
 };
 //BA.debugLineNum = 59;BA.debugLine="End Sub";
return "";
}
public static String  _getsim2operator(anywheresoftware.b4a.BA _ba) throws Exception{
String _r = "";
 //BA.debugLineNum = 61;BA.debugLine="Public Sub GetSIM2Operator As String";
 //BA.debugLineNum = 62;BA.debugLine="Try";
try { //BA.debugLineNum = 63;BA.debugLine="Dim r As String = JO_Subs.RunMethod(\"getSIMOpera";
_r = BA.ObjectToString(_jo_subs(_ba).RunMethod("getSIMOperatorBySlot",new Object[]{(Object)(1)}));
 //BA.debugLineNum = 64;BA.debugLine="If r = Null Then Return \"\"";
if (_r== null) { 
if (true) return "";};
 //BA.debugLineNum = 65;BA.debugLine="Return r.Trim";
if (true) return _r.trim();
 } 
       catch (Exception e6) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e6); //BA.debugLineNum = 67;BA.debugLine="Log(\"GetSIM2Operator: \" & LastException.Message)";
anywheresoftware.b4a.keywords.Common.LogImpl("410485766","GetSIM2Operator: "+anywheresoftware.b4a.keywords.Common.LastException(_ba).getMessage(),0);
 //BA.debugLineNum = 68;BA.debugLine="Return \"\"";
if (true) return "";
 };
 //BA.debugLineNum = 70;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4j.object.JavaObject  _jo_subs(anywheresoftware.b4a.BA _ba) throws Exception{
anywheresoftware.b4j.object.JavaObject _jo = null;
 //BA.debugLineNum = 40;BA.debugLine="Private Sub JO_Subs As JavaObject";
 //BA.debugLineNum = 41;BA.debugLine="Dim jo As JavaObject";
_jo = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 42;BA.debugLine="Try";
try { //BA.debugLineNum = 43;BA.debugLine="jo.InitializeStatic(Application.PackageName & \".";
_jo.InitializeStatic(anywheresoftware.b4a.keywords.Common.Application.getPackageName()+".subs");
 } 
       catch (Exception e5) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e5); //BA.debugLineNum = 45;BA.debugLine="jo.InitializeContext";
_jo.InitializeContext((_ba.processBA == null ? _ba : _ba.processBA));
 };
 //BA.debugLineNum = 47;BA.debugLine="Return jo";
if (true) return _jo;
 //BA.debugLineNum = 48;BA.debugLine="End Sub";
return null;
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 2;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 3;BA.debugLine="End Sub";
return "";
}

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
}
