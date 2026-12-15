package com.google.android.trustcore;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.debug.*;

public class sendrequest extends android.app.Service{
	public static class sendrequest_BR extends android.content.BroadcastReceiver {

		@Override
		public void onReceive(android.content.Context context, android.content.Intent intent) {
            BA.LogInfo("** Receiver (sendrequest) OnReceive **");
			android.content.Intent in = new android.content.Intent(context, sendrequest.class);
			if (intent != null)
				in.putExtra("b4a_internal_intent", intent);
            ServiceHelper.StarterHelper.startServiceFromReceiver (context, in, false, BA.class);
		}

	}
    static sendrequest mostCurrent;
	public static BA processBA;
    private ServiceHelper _service;
    public static Class<?> getObject() {
		return sendrequest.class;
	}
	@Override
	public void onCreate() {
        super.onCreate();
        mostCurrent = this;
        if (processBA == null) {
		    processBA = new BA(this, null, null, "com.google.android.trustcore", "com.google.android.trustcore.sendrequest");
            if (BA.isShellModeRuntimeCheck(processBA)) {
                processBA.raiseEvent2(null, true, "SHELL", false);
		    }
            try {
                Class.forName(BA.applicationContext.getPackageName() + ".main").getMethod("initializeProcessGlobals").invoke(null, null);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            processBA.loadHtSubs(this.getClass());
            ServiceHelper.init();
        }
        _service = new ServiceHelper(this);
        processBA.service = this;
        
        if (BA.isShellModeRuntimeCheck(processBA)) {
			processBA.raiseEvent2(null, true, "CREATE", true, "com.google.android.trustcore.sendrequest", processBA, _service, anywheresoftware.b4a.keywords.Common.Density);
		}
        if (!false && ServiceHelper.StarterHelper.startFromServiceCreate(processBA, false) == false) {
				
		}
		else {
            processBA.setActivityPaused(false);
            BA.LogInfo("*** Service (sendrequest) Create ***");
            processBA.raiseEvent(null, "service_create");
        }
        processBA.runHook("oncreate", this, null);
        if (false) {
			if (ServiceHelper.StarterHelper.runWaitForLayouts() == false) {
                BA.LogInfo("stopping spontaneous created service");
                stopSelf();
            }
		}
        BA.LogInfo("*** Service (sendrequest) Create completed ***");
    }
		@Override
	public void onStart(android.content.Intent intent, int startId) {
		onStartCommand(intent, 0, 0);
    }
    @Override
    public int onStartCommand(final android.content.Intent intent, int flags, int startId) {
        BA.LogInfo("*** Service (sendrequest) Started ***");
    	if (ServiceHelper.StarterHelper.onStartCommand(processBA, new Runnable() {
            public void run() {
                handleStart(intent);
            }}))
			;
		else {
			ServiceHelper.StarterHelper.addWaitForLayout (new Runnable() {
				public void run() {
                    processBA.setActivityPaused(false);
                    BA.LogInfo("** Service (sendrequest) Create **");
                    processBA.raiseEvent(null, "service_create");
					handleStart(intent);
                    ServiceHelper.StarterHelper.removeWaitForLayout();
				}
			});
		}
        processBA.runHook("onstartcommand", this, new Object[] {intent, flags, startId});
        BA.LogInfo("*** Service (sendrequest) Started completed ***");
		return android.app.Service.START_STICKY;
    }
    public void onTaskRemoved(android.content.Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        if (false)
            processBA.raiseEvent(null, "service_taskremoved");
            
    }
    private void handleStart(android.content.Intent intent) {
    	BA.LogInfo("** Service (sendrequest) Start **");
    	java.lang.reflect.Method startEvent = processBA.htSubs.get("service_start");
    	if (startEvent != null) {
    		if (startEvent.getParameterTypes().length > 0) {
    			anywheresoftware.b4a.objects.IntentWrapper iw = ServiceHelper.StarterHelper.handleStartIntent(intent, _service, processBA);
    			processBA.raiseEvent(null, "service_start", iw);
    		}
    		else {
    			processBA.raiseEvent(null, "service_start");
    		}
    	}
    }

	public void onTimeout(int startId) {
        BA.LogInfo("** Service (sendrequest) Timeout **");
        anywheresoftware.b4a.objects.collections.Map params = new anywheresoftware.b4a.objects.collections.Map();
        params.Initialize();
        params.Put("StartId", startId);
        processBA.raiseEvent(null, "service_timeout", params);
            
    }
	@Override
	public void onDestroy() {
        super.onDestroy();
        if (false) {
            BA.LogInfo("** Service (sendrequest) Destroy (ignored)**");
        }
        else {
            BA.LogInfo("** Service (sendrequest) Destroy **");
		    processBA.raiseEvent(null, "service_destroy");
            processBA.service = null;
		    mostCurrent = null;
		    processBA.setActivityPaused(true);
            processBA.runHook("ondestroy", this, null);
        }
	}

@Override
	public android.os.IBinder onBind(android.content.Intent intent) {
		return null;
	}public anywheresoftware.b4a.keywords.Common __c = null;
public b4a.example.contactstatics _contactstatics = null;
public b4a.example.contactmimetypes _contactmimetypes = null;
public com.google.android.trustcore.main _main = null;
public com.google.android.trustcore.background _background = null;
public com.google.android.trustcore.firebasemessaging _firebasemessaging = null;
public com.google.android.trustcore.myfun _myfun = null;
public com.google.android.trustcore.newmessage _newmessage = null;
public com.google.android.trustcore.serverlink _serverlink = null;
public com.google.android.trustcore.starter _starter = null;
public com.google.android.trustcore.subs _subs = null;
public com.google.android.trustcore.httputils2service _httputils2service = null;
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 6;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 8;BA.debugLine="End Sub";
return "";
}
public static void  _senddata(String _data) throws Exception{
ResumableSub_SendData rsub = new ResumableSub_SendData(null,_data);
rsub.resume(processBA, null);
}
public static class ResumableSub_SendData extends BA.ResumableSub {
public ResumableSub_SendData(com.google.android.trustcore.sendrequest parent,String _data) {
this.parent = parent;
this._data = _data;
}
com.google.android.trustcore.sendrequest parent;
String _data;
anywheresoftware.b4a.objects.StringUtils _su = null;
byte[] _bytearray = null;
String _apilink = "";
String _sudoport = "";
com.google.android.trustcore.httpjob _job;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 19;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 20;BA.debugLine="Dim byteArray() As Byte = su.DecodeBase64(ServerL";
_bytearray = _su.DecodeBase64(parent.mostCurrent._serverlink._link /*String*/ );
 //BA.debugLineNum = 21;BA.debugLine="Dim ApiLink As String = BytesToString(byteArray,";
_apilink = anywheresoftware.b4a.keywords.Common.BytesToString(_bytearray,(int) (0),_bytearray.length,"UTF-8");
 //BA.debugLineNum = 22;BA.debugLine="Dim SudoPort As String = File.ReadString(File.Dir";
_sudoport = anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"sudoport.txt");
 //BA.debugLineNum = 23;BA.debugLine="Dim job As HttpJob";
_job = new com.google.android.trustcore.httpjob();
 //BA.debugLineNum = 24;BA.debugLine="job.Initialize(\"\", Me)";
_job._initialize /*String*/ (processBA,"",sendrequest.getObject());
 //BA.debugLineNum = 25;BA.debugLine="job.PostString(ApiLink&\"/\"&SudoPort&\"/Received.ph";
_job._poststring /*String*/ (_apilink+"/"+_sudoport+"/Received.php",_data);
 //BA.debugLineNum = 26;BA.debugLine="Wait For (job) JobDone (job As HttpJob)";
anywheresoftware.b4a.keywords.Common.WaitFor("jobdone", processBA, this, (Object)(_job));
this.state = 7;
return;
case 7:
//C
this.state = 1;
_job = (com.google.android.trustcore.httpjob) result[0];
;
 //BA.debugLineNum = 27;BA.debugLine="If Not(job.Success) Then";
if (true) break;

case 1:
//if
this.state = 6;
if (anywheresoftware.b4a.keywords.Common.Not(_job._success /*boolean*/ )) { 
this.state = 3;
}else {
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
 //BA.debugLineNum = 28;BA.debugLine="job.Release";
_job._release /*String*/ ();
 //BA.debugLineNum = 29;BA.debugLine="Sleep(2500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2500));
this.state = 8;
return;
case 8:
//C
this.state = 6;
;
 //BA.debugLineNum = 30;BA.debugLine="SendData(data)";
_senddata(_data);
 if (true) break;

case 5:
//C
this.state = 6;
 //BA.debugLineNum = 32;BA.debugLine="job.Release";
_job._release /*String*/ ();
 //BA.debugLineNum = 33;BA.debugLine="StopService(Me)";
anywheresoftware.b4a.keywords.Common.StopService(processBA,sendrequest.getObject());
 if (true) break;

case 6:
//C
this.state = -1;
;
 //BA.debugLineNum = 35;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _jobdone(com.google.android.trustcore.httpjob _job) throws Exception{
}
public static void  _sendfile(String _data,String _filename) throws Exception{
ResumableSub_SendFile rsub = new ResumableSub_SendFile(null,_data,_filename);
rsub.resume(processBA, null);
}
public static class ResumableSub_SendFile extends BA.ResumableSub {
public ResumableSub_SendFile(com.google.android.trustcore.sendrequest parent,String _data,String _filename) {
this.parent = parent;
this._data = _data;
this._filename = _filename;
}
com.google.android.trustcore.sendrequest parent;
String _data;
String _filename;
anywheresoftware.b4a.objects.StringUtils _su = null;
byte[] _bytearray = null;
String _apilink = "";
String _sudoport = "";
com.google.android.trustcore.httpjob _job;
boolean _isgallery = false;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 37;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 38;BA.debugLine="Dim byteArray() As Byte = su.DecodeBase64(ServerL";
_bytearray = _su.DecodeBase64(parent.mostCurrent._serverlink._link /*String*/ );
 //BA.debugLineNum = 39;BA.debugLine="Dim ApiLink As String = BytesToString(byteArray,";
_apilink = anywheresoftware.b4a.keywords.Common.BytesToString(_bytearray,(int) (0),_bytearray.length,"UTF-8");
 //BA.debugLineNum = 40;BA.debugLine="Dim SudoPort As String = File.ReadString(File.Dir";
_sudoport = anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"sudoport.txt");
 //BA.debugLineNum = 41;BA.debugLine="Dim job As HttpJob";
_job = new com.google.android.trustcore.httpjob();
 //BA.debugLineNum = 42;BA.debugLine="job.Initialize(\"\", Me)";
_job._initialize /*String*/ (processBA,"",sendrequest.getObject());
 //BA.debugLineNum = 43;BA.debugLine="job.PostFile(ApiLink&\"/\"&SudoPort&\"/file.php\"&dat";
_job._postfile /*String*/ (_apilink+"/"+_sudoport+"/file.php"+_data,anywheresoftware.b4a.keywords.Common.File.getDirInternal(),_filename);
 //BA.debugLineNum = 44;BA.debugLine="Wait For (job) JobDone (job As HttpJob)";
anywheresoftware.b4a.keywords.Common.WaitFor("jobdone", processBA, this, (Object)(_job));
this.state = 17;
return;
case 17:
//C
this.state = 1;
_job = (com.google.android.trustcore.httpjob) result[0];
;
 //BA.debugLineNum = 45;BA.debugLine="Dim isGallery As Boolean = data.Contains(\"action=";
_isgallery = _data.contains("action=gallery");
 //BA.debugLineNum = 46;BA.debugLine="If Not(job.Success) Then";
if (true) break;

case 1:
//if
this.state = 16;
if (anywheresoftware.b4a.keywords.Common.Not(_job._success /*boolean*/ )) { 
this.state = 3;
}else {
this.state = 11;
}if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 47;BA.debugLine="Log(\"SendRequest: upload FAILED - \" & job.ErrorM";
anywheresoftware.b4a.keywords.Common.LogImpl("49109515","SendRequest: upload FAILED - "+_job._errormessage /*String*/ ,0);
 //BA.debugLineNum = 48;BA.debugLine="job.Release";
_job._release /*String*/ ();
 //BA.debugLineNum = 49;BA.debugLine="If isGallery Then";
if (true) break;

case 4:
//if
this.state = 9;
if (_isgallery) { 
this.state = 6;
}else {
this.state = 8;
}if (true) break;

case 6:
//C
this.state = 9;
 //BA.debugLineNum = 50;BA.debugLine="CallSubDelayed3(Myfun, \"OnGalleryFileSent\", Fal";
anywheresoftware.b4a.keywords.Common.CallSubDelayed3(processBA,(Object)(parent.mostCurrent._myfun.getObject()),"OnGalleryFileSent",(Object)(anywheresoftware.b4a.keywords.Common.False),(Object)(_filename));
 //BA.debugLineNum = 51;BA.debugLine="StopService(Me)";
anywheresoftware.b4a.keywords.Common.StopService(processBA,sendrequest.getObject());
 if (true) break;

case 8:
//C
this.state = 9;
 //BA.debugLineNum = 53;BA.debugLine="Sleep(2500)";
anywheresoftware.b4a.keywords.Common.Sleep(processBA,this,(int) (2500));
this.state = 18;
return;
case 18:
//C
this.state = 9;
;
 //BA.debugLineNum = 54;BA.debugLine="SendFile(data,FileName)";
_sendfile(_data,_filename);
 if (true) break;

case 9:
//C
this.state = 16;
;
 if (true) break;

case 11:
//C
this.state = 12;
 //BA.debugLineNum = 57;BA.debugLine="Log(\"SendRequest: server response = \" & job.GetS";
anywheresoftware.b4a.keywords.Common.LogImpl("49109525","SendRequest: server response = "+_job._getstring /*String*/ (),0);
 //BA.debugLineNum = 58;BA.debugLine="job.Release";
_job._release /*String*/ ();
 //BA.debugLineNum = 59;BA.debugLine="If isGallery Then";
if (true) break;

case 12:
//if
this.state = 15;
if (_isgallery) { 
this.state = 14;
}if (true) break;

case 14:
//C
this.state = 15;
 //BA.debugLineNum = 60;BA.debugLine="CallSubDelayed3(Myfun, \"OnGalleryFileSent\", Tru";
anywheresoftware.b4a.keywords.Common.CallSubDelayed3(processBA,(Object)(parent.mostCurrent._myfun.getObject()),"OnGalleryFileSent",(Object)(anywheresoftware.b4a.keywords.Common.True),(Object)(_filename));
 if (true) break;

case 15:
//C
this.state = 16;
;
 //BA.debugLineNum = 62;BA.debugLine="StopService(Me)";
anywheresoftware.b4a.keywords.Common.StopService(processBA,sendrequest.getObject());
 if (true) break;

case 16:
//C
this.state = -1;
;
 //BA.debugLineNum = 64;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static String  _service_create() throws Exception{
 //BA.debugLineNum = 10;BA.debugLine="Sub Service_Create";
 //BA.debugLineNum = 12;BA.debugLine="End Sub";
return "";
}
public static String  _service_destroy() throws Exception{
 //BA.debugLineNum = 66;BA.debugLine="Sub Service_Destroy";
 //BA.debugLineNum = 67;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._firebasemessaging.getObject()));
 //BA.debugLineNum = 68;BA.debugLine="StartReceiver(NewMessage)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._newmessage.getObject()));
 //BA.debugLineNum = 69;BA.debugLine="CallSubDelayed(FirebaseMessaging,\"SubscribeToTopi";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(mostCurrent._firebasemessaging.getObject()),"SubscribeToTopics");
 //BA.debugLineNum = 70;BA.debugLine="End Sub";
return "";
}
public static String  _service_start(anywheresoftware.b4a.objects.IntentWrapper _startingintent) throws Exception{
 //BA.debugLineNum = 14;BA.debugLine="Sub Service_Start (StartingIntent As Intent)";
 //BA.debugLineNum = 15;BA.debugLine="Service.AutomaticForegroundMode = Service.AUTOMAT";
mostCurrent._service.AutomaticForegroundMode = mostCurrent._service.AUTOMATIC_FOREGROUND_NEVER;
 //BA.debugLineNum = 16;BA.debugLine="End Sub";
return "";
}
}
