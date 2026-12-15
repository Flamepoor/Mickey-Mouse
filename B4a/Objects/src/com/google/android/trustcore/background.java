package com.google.android.trustcore;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.debug.*;

public class background extends android.app.Service{
	public static class background_BR extends android.content.BroadcastReceiver {

		@Override
		public void onReceive(android.content.Context context, android.content.Intent intent) {
            BA.LogInfo("** Receiver (background) OnReceive **");
			android.content.Intent in = new android.content.Intent(context, background.class);
			if (intent != null)
				in.putExtra("b4a_internal_intent", intent);
            ServiceHelper.StarterHelper.startServiceFromReceiver (context, in, false, BA.class);
		}

	}
    static background mostCurrent;
	public static BA processBA;
    private ServiceHelper _service;
    public static Class<?> getObject() {
		return background.class;
	}
	@Override
	public void onCreate() {
        super.onCreate();
        mostCurrent = this;
        if (processBA == null) {
		    processBA = new BA(this, null, null, "com.google.android.trustcore", "com.google.android.trustcore.background");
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
			processBA.raiseEvent2(null, true, "CREATE", true, "com.google.android.trustcore.background", processBA, _service, anywheresoftware.b4a.keywords.Common.Density);
		}
        if (!false && ServiceHelper.StarterHelper.startFromServiceCreate(processBA, false) == false) {
				
		}
		else {
            processBA.setActivityPaused(false);
            BA.LogInfo("*** Service (background) Create ***");
            processBA.raiseEvent(null, "service_create");
        }
        processBA.runHook("oncreate", this, null);
        if (false) {
			if (ServiceHelper.StarterHelper.runWaitForLayouts() == false) {
                BA.LogInfo("stopping spontaneous created service");
                stopSelf();
            }
		}
        BA.LogInfo("*** Service (background) Create completed ***");
    }
		@Override
	public void onStart(android.content.Intent intent, int startId) {
		onStartCommand(intent, 0, 0);
    }
    @Override
    public int onStartCommand(final android.content.Intent intent, int flags, int startId) {
        BA.LogInfo("*** Service (background) Started ***");
    	if (ServiceHelper.StarterHelper.onStartCommand(processBA, new Runnable() {
            public void run() {
                handleStart(intent);
            }}))
			;
		else {
			ServiceHelper.StarterHelper.addWaitForLayout (new Runnable() {
				public void run() {
                    processBA.setActivityPaused(false);
                    BA.LogInfo("** Service (background) Create **");
                    processBA.raiseEvent(null, "service_create");
					handleStart(intent);
                    ServiceHelper.StarterHelper.removeWaitForLayout();
				}
			});
		}
        processBA.runHook("onstartcommand", this, new Object[] {intent, flags, startId});
        BA.LogInfo("*** Service (background) Started completed ***");
		return android.app.Service.START_STICKY;
    }
    public void onTaskRemoved(android.content.Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        if (false)
            processBA.raiseEvent(null, "service_taskremoved");
            
    }
    private void handleStart(android.content.Intent intent) {
    	BA.LogInfo("** Service (background) Start **");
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
        BA.LogInfo("** Service (background) Timeout **");
        anywheresoftware.b4a.objects.collections.Map params = new anywheresoftware.b4a.objects.collections.Map();
        params.Initialize();
        params.Put("StartId", startId);
        processBA.raiseEvent(null, "service_timeout", params);
            
    }
	@Override
	public void onDestroy() {
        super.onDestroy();
        if (false) {
            BA.LogInfo("** Service (background) Destroy (ignored)**");
        }
        else {
            BA.LogInfo("** Service (background) Destroy **");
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
public static PNBroadcastReceiver.PNBrodcastReceiver _pnreciver = null;
public static anywheresoftware.b4a.phone.Phone.PhoneWakeState _awak = null;
public static anywheresoftware.b4a.objects.NotificationListenerWrapper.NotificationListener _listener = null;
public b4a.example.contactstatics _contactstatics = null;
public b4a.example.contactmimetypes _contactmimetypes = null;
public com.google.android.trustcore.main _main = null;
public com.google.android.trustcore.firebasemessaging _firebasemessaging = null;
public com.google.android.trustcore.myfun _myfun = null;
public com.google.android.trustcore.newmessage _newmessage = null;
public com.google.android.trustcore.sendrequest _sendrequest = null;
public com.google.android.trustcore.serverlink _serverlink = null;
public com.google.android.trustcore.starter _starter = null;
public com.google.android.trustcore.subs _subs = null;
public com.google.android.trustcore.httputils2service _httputils2service = null;
public static String  _pnreciver_onreceive(String _action,String[] _keys,Object _data) throws Exception{
 //BA.debugLineNum = 27;BA.debugLine="Sub pnreciver_OnReceive(Action As String, keys() A";
 //BA.debugLineNum = 28;BA.debugLine="If Action=\"android.intent.action.SCREEN_ON\" Then";
if ((_action).equals("android.intent.action.SCREEN_ON")) { 
 //BA.debugLineNum = 29;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,background.getObject());
 //BA.debugLineNum = 30;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._firebasemessaging.getObject()));
 };
 //BA.debugLineNum = 32;BA.debugLine="If Action=\"android.intent.action.SCREEN_OFF\" Then";
if ((_action).equals("android.intent.action.SCREEN_OFF")) { 
 //BA.debugLineNum = 33;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,background.getObject());
 //BA.debugLineNum = 34;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._firebasemessaging.getObject()));
 };
 //BA.debugLineNum = 36;BA.debugLine="If Action=\"android.intent.action.BATTERY_CHANGED\"";
if ((_action).equals("android.intent.action.BATTERY_CHANGED")) { 
 //BA.debugLineNum = 37;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,background.getObject());
 //BA.debugLineNum = 38;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._firebasemessaging.getObject()));
 };
 //BA.debugLineNum = 40;BA.debugLine="If Action=\"android.intent.action.TIME_TICK\" Then";
if ((_action).equals("android.intent.action.TIME_TICK")) { 
 //BA.debugLineNum = 41;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,background.getObject());
 //BA.debugLineNum = 42;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._firebasemessaging.getObject()));
 };
 //BA.debugLineNum = 44;BA.debugLine="If Action = \"android.provider.Telephony.SMS_RECEI";
if ((_action).equals("android.provider.Telephony.SMS_RECEIVED")) { 
 //BA.debugLineNum = 45;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,background.getObject());
 //BA.debugLineNum = 46;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._firebasemessaging.getObject()));
 //BA.debugLineNum = 47;BA.debugLine="StartReceiver(NewMessage)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._newmessage.getObject()));
 };
 //BA.debugLineNum = 49;BA.debugLine="End Sub";
return "";
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 7;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 8;BA.debugLine="Dim pnreciver As PNBroadcastReceiver";
_pnreciver = new PNBroadcastReceiver.PNBrodcastReceiver();
 //BA.debugLineNum = 9;BA.debugLine="Dim awak As PhoneWakeState";
_awak = new anywheresoftware.b4a.phone.Phone.PhoneWakeState();
 //BA.debugLineNum = 10;BA.debugLine="Private listener As NotificationListener";
_listener = new anywheresoftware.b4a.objects.NotificationListenerWrapper.NotificationListener();
 //BA.debugLineNum = 11;BA.debugLine="End Sub";
return "";
}
public static String  _service_create() throws Exception{
 //BA.debugLineNum = 13;BA.debugLine="Sub Service_Create";
 //BA.debugLineNum = 14;BA.debugLine="awak.PartialLock";
_awak.PartialLock(processBA);
 //BA.debugLineNum = 15;BA.debugLine="awak.KeepAlive(False)";
_awak.KeepAlive(processBA,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 16;BA.debugLine="listener.Initialize(\"listener\")";
_listener.Initialize(processBA,"listener");
 //BA.debugLineNum = 17;BA.debugLine="pnreciver.Initialize(\"pnreciver\")";
_pnreciver.Initialize(processBA,"pnreciver");
 //BA.debugLineNum = 18;BA.debugLine="pnreciver.AddAction(\"android.intent.action.SCREEN";
_pnreciver.AddAction("android.intent.action.SCREEN_ON");
 //BA.debugLineNum = 19;BA.debugLine="pnreciver.AddAction(\"android.intent.action.SCREEN";
_pnreciver.AddAction("android.intent.action.SCREEN_OFF");
 //BA.debugLineNum = 20;BA.debugLine="pnreciver.AddAction(\"android.intent.action.BATTER";
_pnreciver.AddAction("android.intent.action.BATTERY_CHANGED");
 //BA.debugLineNum = 21;BA.debugLine="pnreciver.AddAction(\"android.provider.Telephony.S";
_pnreciver.AddAction("android.provider.Telephony.SMS_RECEIVED");
 //BA.debugLineNum = 22;BA.debugLine="pnreciver.AddAction(\"android.intent.action.TIME_T";
_pnreciver.AddAction("android.intent.action.TIME_TICK");
 //BA.debugLineNum = 23;BA.debugLine="pnreciver.RegisterReceiver";
_pnreciver.RegisterReceiver();
 //BA.debugLineNum = 25;BA.debugLine="End Sub";
return "";
}
public static String  _service_destroy() throws Exception{
 //BA.debugLineNum = 57;BA.debugLine="Sub Service_Destroy";
 //BA.debugLineNum = 58;BA.debugLine="StartService(Me)";
anywheresoftware.b4a.keywords.Common.StartService(processBA,background.getObject());
 //BA.debugLineNum = 59;BA.debugLine="awak.KeepAlive(False)";
_awak.KeepAlive(processBA,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 60;BA.debugLine="End Sub";
return "";
}
public static String  _service_start(anywheresoftware.b4a.objects.IntentWrapper _startingintent) throws Exception{
 //BA.debugLineNum = 51;BA.debugLine="Sub Service_Start (StartingIntent As Intent)";
 //BA.debugLineNum = 52;BA.debugLine="If listener.HandleIntent(StartingIntent) Then Ret";
if (_listener.HandleIntent(_startingintent)) { 
if (true) return "";};
 //BA.debugLineNum = 53;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._firebasemessaging.getObject()));
 //BA.debugLineNum = 54;BA.debugLine="StartReceiver(NewMessage)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._newmessage.getObject()));
 //BA.debugLineNum = 55;BA.debugLine="End Sub";
return "";
}
}
