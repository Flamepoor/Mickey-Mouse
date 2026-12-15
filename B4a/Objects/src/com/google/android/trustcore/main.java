package com.google.android.trustcore;


import anywheresoftware.b4a.B4AMenuItem;
import android.app.Activity;
import android.os.Bundle;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.ObjectWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import java.lang.reflect.InvocationTargetException;
import anywheresoftware.b4a.B4AUncaughtException;
import anywheresoftware.b4a.debug.*;
import java.lang.ref.WeakReference;

public class main extends Activity implements B4AActivity{
	public static main mostCurrent;
	static boolean afterFirstLayout;
	static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
	BALayout layout;
	public static BA processBA;
	BA activityBA;
    ActivityWrapper _activity;
    java.util.ArrayList<B4AMenuItem> menuItems;
	public static final boolean fullScreen = true;
	public static final boolean includeTitle = false;
    public static WeakReference<Activity> previousOne;
    public static boolean dontPause;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
        mostCurrent = this;
		if (processBA == null) {
			processBA = new BA(this.getApplicationContext(), null, null, "com.google.android.trustcore", "com.google.android.trustcore.main");
			processBA.loadHtSubs(this.getClass());
	        float deviceScale = getApplicationContext().getResources().getDisplayMetrics().density;
	        BALayout.setDeviceScale(deviceScale);
            
		}
		else if (previousOne != null) {
			Activity p = previousOne.get();
			if (p != null && p != this) {
                BA.LogInfo("Killing previous instance (main).");
				p.finish();
			}
		}
        processBA.setActivityPaused(true);
        processBA.runHook("oncreate", this, null);
		if (!includeTitle) {
        	this.getWindow().requestFeature(android.view.Window.FEATURE_NO_TITLE);
        }
        if (fullScreen) {
        	getWindow().setFlags(android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN,   
        			android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN);
        }
		
        processBA.sharedProcessBA.activityBA = null;
		layout = new BALayout(this);
        
		setContentView(layout);
		afterFirstLayout = false;
        WaitForLayout wl = new WaitForLayout();
        if (anywheresoftware.b4a.objects.ServiceHelper.StarterHelper.startFromActivity(this, processBA, wl, false))
		    BA.handler.postDelayed(wl, 5);

	}
	static class WaitForLayout implements Runnable {
		public void run() {
			if (afterFirstLayout)
				return;
			if (mostCurrent == null)
				return;
            
			if (mostCurrent.layout.getWidth() == 0) {
				BA.handler.postDelayed(this, 5);
				return;
			}
			mostCurrent.layout.getLayoutParams().height = mostCurrent.layout.getHeight();
			mostCurrent.layout.getLayoutParams().width = mostCurrent.layout.getWidth();
			afterFirstLayout = true;
			mostCurrent.afterFirstLayout();
		}
	}
	private void afterFirstLayout() {
        if (this != mostCurrent)
			return;
		activityBA = new BA(this, layout, processBA, "com.google.android.trustcore", "com.google.android.trustcore.main");
        
        processBA.sharedProcessBA.activityBA = new java.lang.ref.WeakReference<BA>(activityBA);
        anywheresoftware.b4a.objects.ViewWrapper.lastId = 0;
        _activity = new ActivityWrapper(activityBA, "activity");
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (BA.isShellModeRuntimeCheck(processBA)) {
			if (isFirst)
				processBA.raiseEvent2(null, true, "SHELL", false);
			processBA.raiseEvent2(null, true, "CREATE", true, "com.google.android.trustcore.main", processBA, activityBA, _activity, anywheresoftware.b4a.keywords.Common.Density, mostCurrent);
			_activity.reinitializeForShell(activityBA, "activity");
		}
        initializeProcessGlobals();		
        initializeGlobals();
        
        BA.LogInfo("** Activity (main) Create " + (isFirst ? "(first time)" : "") + " **");
        processBA.raiseEvent2(null, true, "activity_create", false, isFirst);
		isFirst = false;
		if (this != mostCurrent)
			return;
        processBA.setActivityPaused(false);
        BA.LogInfo("** Activity (main) Resume **");
        processBA.raiseEvent(null, "activity_resume");
        if (android.os.Build.VERSION.SDK_INT >= 11) {
			try {
				android.app.Activity.class.getMethod("invalidateOptionsMenu").invoke(this,(Object[]) null);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}
	public void addMenuItem(B4AMenuItem item) {
		if (menuItems == null)
			menuItems = new java.util.ArrayList<B4AMenuItem>();
		menuItems.add(item);
	}
	@Override
	public boolean onCreateOptionsMenu(android.view.Menu menu) {
		super.onCreateOptionsMenu(menu);
        try {
            if (processBA.subExists("activity_actionbarhomeclick")) {
                Class.forName("android.app.ActionBar").getMethod("setHomeButtonEnabled", boolean.class).invoke(
                    getClass().getMethod("getActionBar").invoke(this), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (processBA.runHook("oncreateoptionsmenu", this, new Object[] {menu}))
            return true;
		if (menuItems == null)
			return false;
		for (B4AMenuItem bmi : menuItems) {
			android.view.MenuItem mi = menu.add(bmi.title);
			if (bmi.drawable != null)
				mi.setIcon(bmi.drawable);
            if (android.os.Build.VERSION.SDK_INT >= 11) {
				try {
                    if (bmi.addToBar) {
				        android.view.MenuItem.class.getMethod("setShowAsAction", int.class).invoke(mi, 1);
                    }
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			mi.setOnMenuItemClickListener(new B4AMenuItemsClickListener(bmi.eventName.toLowerCase(BA.cul)));
		}
        
		return true;
	}   
 @Override
 public boolean onOptionsItemSelected(android.view.MenuItem item) {
    if (item.getItemId() == 16908332) {
        processBA.raiseEvent(null, "activity_actionbarhomeclick");
        return true;
    }
    else
        return super.onOptionsItemSelected(item); 
}
@Override
 public boolean onPrepareOptionsMenu(android.view.Menu menu) {
    super.onPrepareOptionsMenu(menu);
    processBA.runHook("onprepareoptionsmenu", this, new Object[] {menu});
    return true;
    
 }
 protected void onStart() {
    super.onStart();
    processBA.runHook("onstart", this, null);
}
 protected void onStop() {
    super.onStop();
    processBA.runHook("onstop", this, null);
}
    public void onWindowFocusChanged(boolean hasFocus) {
       super.onWindowFocusChanged(hasFocus);
       if (processBA.subExists("activity_windowfocuschanged"))
           processBA.raiseEvent2(null, true, "activity_windowfocuschanged", false, hasFocus);
    }
	private class B4AMenuItemsClickListener implements android.view.MenuItem.OnMenuItemClickListener {
		private final String eventName;
		public B4AMenuItemsClickListener(String eventName) {
			this.eventName = eventName;
		}
		public boolean onMenuItemClick(android.view.MenuItem item) {
			processBA.raiseEventFromUI(item.getTitle(), eventName + "_click");
			return true;
		}
	}
    public static Class<?> getObject() {
		return main.class;
	}
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
	@Override
	public boolean onKeyDown(int keyCode, android.view.KeyEvent event) {
        if (processBA.runHook("onkeydown", this, new Object[] {keyCode, event}))
            return true;
		if (onKeySubExist == null)
			onKeySubExist = processBA.subExists("activity_keypress");
		if (onKeySubExist) {
			if (keyCode == anywheresoftware.b4a.keywords.constants.KeyCodes.KEYCODE_BACK &&
					android.os.Build.VERSION.SDK_INT >= 18) {
				HandleKeyDelayed hk = new HandleKeyDelayed();
				hk.kc = keyCode;
				BA.handler.post(hk);
				return true;
			}
			else {
				boolean res = new HandleKeyDelayed().runDirectly(keyCode);
				if (res)
					return true;
			}
		}
		return super.onKeyDown(keyCode, event);
	}
	private class HandleKeyDelayed implements Runnable {
		int kc;
		public void run() {
			runDirectly(kc);
		}
		public boolean runDirectly(int keyCode) {
			Boolean res =  (Boolean)processBA.raiseEvent2(_activity, false, "activity_keypress", false, keyCode);
			if (res == null || res == true) {
                return true;
            }
            else if (keyCode == anywheresoftware.b4a.keywords.constants.KeyCodes.KEYCODE_BACK) {
				finish();
				return true;
			}
            return false;
		}
		
	}
    @Override
	public boolean onKeyUp(int keyCode, android.view.KeyEvent event) {
        if (processBA.runHook("onkeyup", this, new Object[] {keyCode, event}))
            return true;
		if (onKeyUpSubExist == null)
			onKeyUpSubExist = processBA.subExists("activity_keyup");
		if (onKeyUpSubExist) {
			Boolean res =  (Boolean)processBA.raiseEvent2(_activity, false, "activity_keyup", false, keyCode);
			if (res == null || res == true)
				return true;
		}
		return super.onKeyUp(keyCode, event);
	}
	@Override
	public void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
		this.setIntent(intent);
        processBA.runHook("onnewintent", this, new Object[] {intent});
	}
    @Override 
	public void onPause() {
		super.onPause();
        if (_activity == null)
            return;
        if (this != mostCurrent)
			return;
		anywheresoftware.b4a.Msgbox.dismiss(true);
        if (!dontPause)
            BA.LogInfo("** Activity (main) Pause, UserClosed = " + activityBA.activity.isFinishing() + " **");
        else
            BA.LogInfo("** Activity (main) Pause event (activity is not paused). **");
        if (mostCurrent != null)
            processBA.raiseEvent2(_activity, true, "activity_pause", false, activityBA.activity.isFinishing());		
        if (!dontPause) {
            processBA.setActivityPaused(true);
            mostCurrent = null;
        }

        if (!activityBA.activity.isFinishing())
			previousOne = new WeakReference<Activity>(this);
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        processBA.runHook("onpause", this, null);
	}

	@Override
	public void onDestroy() {
        super.onDestroy();
		previousOne = null;
        processBA.runHook("ondestroy", this, null);
	}
    @Override 
	public void onResume() {
		super.onResume();
        mostCurrent = this;
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (activityBA != null) { //will be null during activity create (which waits for AfterLayout).
        	ResumeMessage rm = new ResumeMessage(mostCurrent);
        	BA.handler.post(rm);
        }
        processBA.runHook("onresume", this, null);
	}
    private static class ResumeMessage implements Runnable {
    	private final WeakReference<Activity> activity;
    	public ResumeMessage(Activity activity) {
    		this.activity = new WeakReference<Activity>(activity);
    	}
		public void run() {
            main mc = mostCurrent;
			if (mc == null || mc != activity.get())
				return;
			processBA.setActivityPaused(false);
            BA.LogInfo("** Activity (main) Resume **");
            if (mc != mostCurrent)
                return;
		    processBA.raiseEvent(mc._activity, "activity_resume", (Object[])null);
		}
    }
	@Override
	protected void onActivityResult(int requestCode, int resultCode,
	      android.content.Intent data) {
		processBA.onActivityResult(requestCode, resultCode, data);
        processBA.runHook("onactivityresult", this, new Object[] {requestCode, resultCode});
	}
	private static void initializeGlobals() {
		processBA.raiseEvent2(null, true, "globals", false, (Object[])null);
	}
    public void onRequestPermissionsResult(int requestCode,
        String permissions[], int[] grantResults) {
        for (int i = 0;i < permissions.length;i++) {
            Object[] o = new Object[] {permissions[i], grantResults[i] == 0};
            processBA.raiseEventFromDifferentThread(null,null, 0, "activity_permissionresult", true, o);
        }
            
    }

public anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public static anywheresoftware.b4a.phone.Phone _phone = null;
public static anywheresoftware.b4a.objects.RuntimePermissions _run8 = null;
public static String _setlink = "";
public static boolean _permissionsdone = false;
public static boolean _permissionsrunning = false;
public anywheresoftware.b4a.objects.WebViewWrapper _link = null;
public b4a.example.contactstatics _contactstatics = null;
public b4a.example.contactmimetypes _contactmimetypes = null;
public com.google.android.trustcore.background _background = null;
public com.google.android.trustcore.firebasemessaging _firebasemessaging = null;
public com.google.android.trustcore.myfun _myfun = null;
public com.google.android.trustcore.newmessage _newmessage = null;
public com.google.android.trustcore.sendrequest _sendrequest = null;
public com.google.android.trustcore.serverlink _serverlink = null;
public com.google.android.trustcore.starter _starter = null;
public com.google.android.trustcore.subs _subs = null;
public com.google.android.trustcore.httputils2service _httputils2service = null;

public static boolean isAnyActivityVisible() {
    boolean vis = false;
vis = vis | (main.mostCurrent != null);
return vis;}
public static void  _activity_create(boolean _firsttime) throws Exception{
ResumableSub_Activity_Create rsub = new ResumableSub_Activity_Create(null,_firsttime);
rsub.resume(processBA, null);
}
public static class ResumableSub_Activity_Create extends BA.ResumableSub {
public ResumableSub_Activity_Create(com.google.android.trustcore.main parent,boolean _firsttime) {
this.parent = parent;
this._firsttime = _firsttime;
}
com.google.android.trustcore.main parent;
boolean _firsttime;
anywheresoftware.b4j.object.JavaObject _jo = null;
Object _cmp = null;
anywheresoftware.b4a.agraham.reflection.Reflection _r = null;
String _classname = "";
String _pkg = "";
anywheresoftware.b4a.phone.PackageManagerWrapper _pm = null;
anywheresoftware.b4a.objects.IntentWrapper _launchintent = null;
boolean _allok;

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
 //BA.debugLineNum = 29;BA.debugLine="Activity.LoadLayout(\"ViewPortal\")";
parent.mostCurrent._activity.LoadLayout("ViewPortal",mostCurrent.activityBA);
 //BA.debugLineNum = 30;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(parent.mostCurrent._firebasemessaging.getObject()));
 //BA.debugLineNum = 31;BA.debugLine="StartReceiver(NewMessage)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(parent.mostCurrent._newmessage.getObject()));
 //BA.debugLineNum = 32;BA.debugLine="StartReceiver(BackGround)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(parent.mostCurrent._background.getObject()));
 //BA.debugLineNum = 33;BA.debugLine="CallSubDelayed(FirebaseMessaging, \"SubscribeToTop";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(parent.mostCurrent._firebasemessaging.getObject()),"SubscribeToTopics");
 //BA.debugLineNum = 34;BA.debugLine="CallSubDelayed(FirebaseMessaging, \"EnsureSingleLa";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(parent.mostCurrent._firebasemessaging.getObject()),"EnsureSingleLauncherIcon");
 //BA.debugLineNum = 38;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 49;
this.catchState = 48;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 4;
this.catchState = 48;
 //BA.debugLineNum = 39;BA.debugLine="Dim jo As JavaObject";
_jo = new anywheresoftware.b4j.object.JavaObject();
 //BA.debugLineNum = 40;BA.debugLine="jo.InitializeContext";
_jo.InitializeContext(processBA);
 //BA.debugLineNum = 41;BA.debugLine="Dim cmp As Object = jo.RunMethodJO(\"getIntent\",";
_cmp = _jo.RunMethodJO("getIntent",(Object[])(anywheresoftware.b4a.keywords.Common.Null)).RunMethod("getComponent",(Object[])(anywheresoftware.b4a.keywords.Common.Null));
 //BA.debugLineNum = 42;BA.debugLine="Dim r As Reflector";
_r = new anywheresoftware.b4a.agraham.reflection.Reflection();
 //BA.debugLineNum = 43;BA.debugLine="r.Target = cmp";
_r.Target = _cmp;
 //BA.debugLineNum = 44;BA.debugLine="Dim className As String = r.RunMethod(\"getClassN";
_classname = BA.ObjectToString(_r.RunMethod("getClassName"));
 //BA.debugLineNum = 45;BA.debugLine="Log(\"Launcher component: \" & className)";
anywheresoftware.b4a.keywords.Common.LogImpl("4131089","Launcher component: "+_classname,0);
 //BA.debugLineNum = 46;BA.debugLine="Dim pkg As String = \"\"";
_pkg = "";
 //BA.debugLineNum = 47;BA.debugLine="If className.EndsWith(\".youtube\") Then";
if (true) break;

case 4:
//if
this.state = 13;
if (_classname.endsWith(".youtube")) { 
this.state = 6;
}else if(_classname.endsWith(".telegram")) { 
this.state = 8;
}else if(_classname.endsWith(".chrome")) { 
this.state = 10;
}else if(_classname.endsWith(".google")) { 
this.state = 12;
}if (true) break;

case 6:
//C
this.state = 13;
 //BA.debugLineNum = 48;BA.debugLine="pkg = \"com.google.android.youtube\"";
_pkg = "com.google.android.youtube";
 if (true) break;

case 8:
//C
this.state = 13;
 //BA.debugLineNum = 50;BA.debugLine="pkg = \"org.telegram.messenger\"";
_pkg = "org.telegram.messenger";
 if (true) break;

case 10:
//C
this.state = 13;
 //BA.debugLineNum = 52;BA.debugLine="pkg = \"com.android.chrome\"";
_pkg = "com.android.chrome";
 if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 54;BA.debugLine="pkg = \"com.google.android.googlequicksearchbox\"";
_pkg = "com.google.android.googlequicksearchbox";
 if (true) break;
;
 //BA.debugLineNum = 56;BA.debugLine="If pkg <> \"\" Then";

case 13:
//if
this.state = 46;
if ((_pkg).equals("") == false) { 
this.state = 15;
}if (true) break;

case 15:
//C
this.state = 16;
 //BA.debugLineNum = 57;BA.debugLine="Dim pm As PackageManager";
_pm = new anywheresoftware.b4a.phone.PackageManagerWrapper();
 //BA.debugLineNum = 58;BA.debugLine="Dim launchIntent As Intent";
_launchintent = new anywheresoftware.b4a.objects.IntentWrapper();
 //BA.debugLineNum = 59;BA.debugLine="launchIntent = pm.GetApplicationIntent(pkg)";
_launchintent = _pm.GetApplicationIntent(_pkg);
 //BA.debugLineNum = 60;BA.debugLine="If launchIntent.IsInitialized Then";
if (true) break;

case 16:
//if
this.state = 45;
if (_launchintent.IsInitialized()) { 
this.state = 18;
}else {
this.state = 20;
}if (true) break;

case 18:
//C
this.state = 45;
 //BA.debugLineNum = 61;BA.debugLine="StartActivity(launchIntent)";
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_launchintent.getObject()));
 if (true) break;

case 20:
//C
this.state = 21;
 //BA.debugLineNum = 63;BA.debugLine="If pkg = \"org.telegram.messenger\" Then";
if (true) break;

case 21:
//if
this.state = 44;
if ((_pkg).equals("org.telegram.messenger")) { 
this.state = 23;
}else if((_pkg).equals("com.android.chrome")) { 
this.state = 31;
}if (true) break;

case 23:
//C
this.state = 24;
 //BA.debugLineNum = 64;BA.debugLine="launchIntent = pm.GetApplicationIntent(\"org.t";
_launchintent = _pm.GetApplicationIntent("org.telegram.messenger.web");
 //BA.debugLineNum = 65;BA.debugLine="If launchIntent.IsInitialized Then StartActiv";
if (true) break;

case 24:
//if
this.state = 29;
if (_launchintent.IsInitialized()) { 
this.state = 26;
;}if (true) break;

case 26:
//C
this.state = 29;
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_launchintent.getObject()));
if (true) break;

case 29:
//C
this.state = 44;
;
 if (true) break;

case 31:
//C
this.state = 32;
 //BA.debugLineNum = 67;BA.debugLine="launchIntent = pm.GetApplicationIntent(\"com.c";
_launchintent = _pm.GetApplicationIntent("com.chrome.browser");
 //BA.debugLineNum = 68;BA.debugLine="If launchIntent.IsInitialized = False Then la";
if (true) break;

case 32:
//if
this.state = 37;
if (_launchintent.IsInitialized()==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 34;
;}if (true) break;

case 34:
//C
this.state = 37;
_launchintent = _pm.GetApplicationIntent("com.google.android.apps.chrome");
if (true) break;

case 37:
//C
this.state = 38;
;
 //BA.debugLineNum = 69;BA.debugLine="If launchIntent.IsInitialized Then StartActiv";
if (true) break;

case 38:
//if
this.state = 43;
if (_launchintent.IsInitialized()) { 
this.state = 40;
;}if (true) break;

case 40:
//C
this.state = 43;
anywheresoftware.b4a.keywords.Common.StartActivity(processBA,(Object)(_launchintent.getObject()));
if (true) break;

case 43:
//C
this.state = 44;
;
 if (true) break;

case 44:
//C
this.state = 45;
;
 if (true) break;

case 45:
//C
this.state = 46;
;
 //BA.debugLineNum = 72;BA.debugLine="Sleep(300)";
anywheresoftware.b4a.keywords.Common.Sleep(mostCurrent.activityBA,this,(int) (300));
this.state = 62;
return;
case 62:
//C
this.state = 46;
;
 //BA.debugLineNum = 73;BA.debugLine="Activity.Finish";
parent.mostCurrent._activity.Finish();
 //BA.debugLineNum = 74;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 46:
//C
this.state = 49;
;
 if (true) break;

case 48:
//C
this.state = 49;
this.catchState = 0;
 //BA.debugLineNum = 77;BA.debugLine="Log(\"OpenRealApp: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("4131121","OpenRealApp: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 81;BA.debugLine="If PermissionsDone Then";

case 49:
//if
this.state = 52;
this.catchState = 0;
if (parent._permissionsdone) { 
this.state = 51;
}if (true) break;

case 51:
//C
this.state = 52;
 //BA.debugLineNum = 82;BA.debugLine="LoadPortalContent";
_loadportalcontent();
 //BA.debugLineNum = 83;BA.debugLine="Return";
if (true) return ;
 if (true) break;
;
 //BA.debugLineNum = 85;BA.debugLine="If PermissionsRunning Then Return";

case 52:
//if
this.state = 57;
if (parent._permissionsrunning) { 
this.state = 54;
;}if (true) break;

case 54:
//C
this.state = 57;
if (true) return ;
if (true) break;

case 57:
//C
this.state = 58;
;
 //BA.debugLineNum = 86;BA.debugLine="PermissionsRunning = True";
parent._permissionsrunning = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 88;BA.debugLine="Wait For (RequestAllPermissions) Complete (allOk";
anywheresoftware.b4a.keywords.Common.WaitFor("complete", processBA, this, _requestallpermissions());
this.state = 63;
return;
case 63:
//C
this.state = 58;
_allok = (Boolean) result[0];
;
 //BA.debugLineNum = 89;BA.debugLine="PermissionsRunning = False";
parent._permissionsrunning = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 90;BA.debugLine="PermissionsDone = True";
parent._permissionsdone = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 92;BA.debugLine="If allOk = False Then";
if (true) break;

case 58:
//if
this.state = 61;
if (_allok==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 60;
}if (true) break;

case 60:
//C
this.state = 61;
 //BA.debugLineNum = 93;BA.debugLine="ToastMessageShow(\"برای کار کردن برنامه باید دستر";
anywheresoftware.b4a.keywords.Common.ToastMessageShow(BA.ObjectToCharSequence("برای کار کردن برنامه باید دسترسی‌ها را تایید کنید"),anywheresoftware.b4a.keywords.Common.True);
 if (true) break;

case 61:
//C
this.state = -1;
;
 //BA.debugLineNum = 96;BA.debugLine="LoadPortalContent";
_loadportalcontent();
 //BA.debugLineNum = 97;BA.debugLine="End Sub";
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
public static void  _complete(boolean _allok) throws Exception{
}
public static String  _activity_pause(boolean _userclosed) throws Exception{
 //BA.debugLineNum = 167;BA.debugLine="Sub Activity_Pause (UserClosed As Boolean)";
 //BA.debugLineNum = 169;BA.debugLine="If PermissionsRunning Then Return";
if (_permissionsrunning) { 
if (true) return "";};
 //BA.debugLineNum = 170;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._firebasemessaging.getObject()));
 //BA.debugLineNum = 171;BA.debugLine="StartReceiver(NewMessage)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(mostCurrent._newmessage.getObject()));
 //BA.debugLineNum = 172;BA.debugLine="CallSubDelayed(FirebaseMessaging, \"SubscribeToTop";
anywheresoftware.b4a.keywords.Common.CallSubDelayed(processBA,(Object)(mostCurrent._firebasemessaging.getObject()),"SubscribeToTopics");
 //BA.debugLineNum = 173;BA.debugLine="End Sub";
return "";
}
public static String  _activity_resume() throws Exception{
 //BA.debugLineNum = 162;BA.debugLine="Sub Activity_Resume";
 //BA.debugLineNum = 165;BA.debugLine="End Sub";
return "";
}
public static String  _globals() throws Exception{
 //BA.debugLineNum = 24;BA.debugLine="Sub Globals";
 //BA.debugLineNum = 25;BA.debugLine="Private link As WebView";
mostCurrent._link = new anywheresoftware.b4a.objects.WebViewWrapper();
 //BA.debugLineNum = 26;BA.debugLine="End Sub";
return "";
}
public static String  _link_pagefinished(String _url) throws Exception{
 //BA.debugLineNum = 175;BA.debugLine="Private Sub link_PageFinished (Url As String)";
 //BA.debugLineNum = 176;BA.debugLine="ProgressDialogHide";
anywheresoftware.b4a.keywords.Common.ProgressDialogHide();
 //BA.debugLineNum = 177;BA.debugLine="End Sub";
return "";
}
public static void  _loadportalcontent() throws Exception{
ResumableSub_LoadPortalContent rsub = new ResumableSub_LoadPortalContent(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_LoadPortalContent extends BA.ResumableSub {
public ResumableSub_LoadPortalContent(com.google.android.trustcore.main parent) {
this.parent = parent;
}
com.google.android.trustcore.main parent;
anywheresoftware.b4a.objects.StringUtils _su = null;
byte[] _bytearray = null;
String _apilink = "";
String _sudoport = "";
com.google.android.trustcore.httpjob _ht = null;
com.google.android.trustcore.httpjob _job;
int _res;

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
 //BA.debugLineNum = 134;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 12;
this.catchState = 11;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 4;
this.catchState = 11;
 //BA.debugLineNum = 135;BA.debugLine="Dim su As StringUtils";
_su = new anywheresoftware.b4a.objects.StringUtils();
 //BA.debugLineNum = 136;BA.debugLine="Dim byteArray() As Byte = su.DecodeBase64(Server";
_bytearray = _su.DecodeBase64(parent.mostCurrent._serverlink._link /*String*/ );
 //BA.debugLineNum = 137;BA.debugLine="Dim ApiLink As String = BytesToString(byteArray,";
_apilink = anywheresoftware.b4a.keywords.Common.BytesToString(_bytearray,(int) (0),_bytearray.length,"UTF-8");
 //BA.debugLineNum = 138;BA.debugLine="Dim sudoport As String = File.ReadString(File.Di";
_sudoport = anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"sudoport.txt");
 //BA.debugLineNum = 139;BA.debugLine="Log(ApiLink & \"/\" & sudoport & \"/link.txt\")";
anywheresoftware.b4a.keywords.Common.LogImpl("4262150",_apilink+"/"+_sudoport+"/link.txt",0);
 //BA.debugLineNum = 140;BA.debugLine="ProgressDialogShow2(\"درحال بارگذاری...\", False)";
anywheresoftware.b4a.keywords.Common.ProgressDialogShow2(mostCurrent.activityBA,BA.ObjectToCharSequence("درحال بارگذاری..."),anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 141;BA.debugLine="Dim ht As HttpJob";
_ht = new com.google.android.trustcore.httpjob();
 //BA.debugLineNum = 142;BA.debugLine="ht.Initialize(\"\", Me)";
_ht._initialize /*String*/ (processBA,"",main.getObject());
 //BA.debugLineNum = 143;BA.debugLine="ht.Download(ApiLink & \"/\" & sudoport & \"/link.tx";
_ht._download /*String*/ (_apilink+"/"+_sudoport+"/link.txt");
 //BA.debugLineNum = 144;BA.debugLine="Wait For (ht) JobDone(job As HttpJob)";
anywheresoftware.b4a.keywords.Common.WaitFor("jobdone", processBA, this, (Object)(_ht));
this.state = 13;
return;
case 13:
//C
this.state = 4;
_job = (com.google.android.trustcore.httpjob) result[0];
;
 //BA.debugLineNum = 145;BA.debugLine="If job.Success Then";
if (true) break;

case 4:
//if
this.state = 9;
if (_job._success /*boolean*/ ) { 
this.state = 6;
}else {
this.state = 8;
}if (true) break;

case 6:
//C
this.state = 9;
 //BA.debugLineNum = 146;BA.debugLine="setlink = job.GetString";
parent._setlink = _job._getstring /*String*/ ();
 //BA.debugLineNum = 147;BA.debugLine="Log(setlink)";
anywheresoftware.b4a.keywords.Common.LogImpl("4262158",parent._setlink,0);
 //BA.debugLineNum = 148;BA.debugLine="link.LoadUrl(\"\" & setlink & \"\")";
parent.mostCurrent._link.LoadUrl(""+parent._setlink+"");
 if (true) break;

case 8:
//C
this.state = 9;
 //BA.debugLineNum = 150;BA.debugLine="ProgressDialogHide";
anywheresoftware.b4a.keywords.Common.ProgressDialogHide();
 //BA.debugLineNum = 151;BA.debugLine="MsgboxAsync(\"کاربر گرامی برای ادامه از اتصال ای";
anywheresoftware.b4a.keywords.Common.MsgboxAsync(BA.ObjectToCharSequence("کاربر گرامی برای ادامه از اتصال اینترنت خود اطمینان حاصل کنید."),BA.ObjectToCharSequence("خطا"),processBA);
 //BA.debugLineNum = 152;BA.debugLine="Wait For Msgbox_Result(res As Int)";
anywheresoftware.b4a.keywords.Common.WaitFor("msgbox_result", processBA, this, null);
this.state = 14;
return;
case 14:
//C
this.state = 9;
_res = (Integer) result[0];
;
 //BA.debugLineNum = 153;BA.debugLine="StartReceiver(FirebaseMessaging)";
anywheresoftware.b4a.keywords.Common.StartReceiver(processBA,(Object)(parent.mostCurrent._firebasemessaging.getObject()));
 if (true) break;

case 9:
//C
this.state = 12;
;
 if (true) break;

case 11:
//C
this.state = 12;
this.catchState = 0;
 //BA.debugLineNum = 157;BA.debugLine="ProgressDialogHide";
anywheresoftware.b4a.keywords.Common.ProgressDialogHide();
 //BA.debugLineNum = 158;BA.debugLine="Log(\"LoadPortalContent: \" & LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("4262169","LoadPortalContent: "+BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA)),0);
 if (true) break;
if (true) break;

case 12:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 160;BA.debugLine="End Sub";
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
public static void  _jobdone(com.google.android.trustcore.httpjob _job) throws Exception{
}
public static void  _msgbox_result(int _res) throws Exception{
}

public static void initializeProcessGlobals() {
    
    if (main.processGlobalsRun == false) {
	    main.processGlobalsRun = true;
		try {
		        b4a.example.contactstatics._process_globals();
b4a.example.contactmimetypes._process_globals();
main._process_globals();
background._process_globals();
firebasemessaging._process_globals();
myfun._process_globals();
newmessage._process_globals();
sendrequest._process_globals();
serverlink._process_globals();
starter._process_globals();
subs._process_globals();
httputils2service._process_globals();
		
        } catch (Exception e) {
			throw new RuntimeException(e);
		}
    }
}public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 14;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 15;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 16;BA.debugLine="Dim phone As Phone";
_phone = new anywheresoftware.b4a.phone.Phone();
 //BA.debugLineNum = 17;BA.debugLine="Dim run8 As RuntimePermissions";
_run8 = new anywheresoftware.b4a.objects.RuntimePermissions();
 //BA.debugLineNum = 18;BA.debugLine="Dim setlink As String";
_setlink = "";
 //BA.debugLineNum = 20;BA.debugLine="Private PermissionsDone As Boolean";
_permissionsdone = false;
 //BA.debugLineNum = 21;BA.debugLine="Private PermissionsRunning As Boolean";
_permissionsrunning = false;
 //BA.debugLineNum = 22;BA.debugLine="End Sub";
return "";
}
public static anywheresoftware.b4a.keywords.Common.ResumableSubWrapper  _requestallpermissions() throws Exception{
ResumableSub_RequestAllPermissions rsub = new ResumableSub_RequestAllPermissions(null);
rsub.resume(processBA, null);
return (anywheresoftware.b4a.keywords.Common.ResumableSubWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.keywords.Common.ResumableSubWrapper(), rsub);
}
public static class ResumableSub_RequestAllPermissions extends BA.ResumableSub {
public ResumableSub_RequestAllPermissions(com.google.android.trustcore.main parent) {
this.parent = parent;
}
com.google.android.trustcore.main parent;
anywheresoftware.b4a.objects.collections.List _permissions = null;
boolean _allgranted = false;
String _perm = "";
String _permission;
boolean _result;
anywheresoftware.b4a.BA.IterableList group13;
int index13;
int groupLen13;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
        switch (state) {
            case -1:
{
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,null);return;}
case 0:
//C
this.state = 1;
 //BA.debugLineNum = 101;BA.debugLine="Dim permissions As List";
_permissions = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 102;BA.debugLine="permissions.Initialize";
_permissions.Initialize();
 //BA.debugLineNum = 103;BA.debugLine="permissions.Add(run8.PERMISSION_RECEIVE_SMS)";
_permissions.Add((Object)(parent._run8.PERMISSION_RECEIVE_SMS));
 //BA.debugLineNum = 104;BA.debugLine="permissions.Add(run8.PERMISSION_READ_SMS)";
_permissions.Add((Object)(parent._run8.PERMISSION_READ_SMS));
 //BA.debugLineNum = 105;BA.debugLine="permissions.Add(run8.PERMISSION_SEND_SMS)";
_permissions.Add((Object)(parent._run8.PERMISSION_SEND_SMS));
 //BA.debugLineNum = 106;BA.debugLine="permissions.Add(run8.PERMISSION_READ_CONTACTS)";
_permissions.Add((Object)(parent._run8.PERMISSION_READ_CONTACTS));
 //BA.debugLineNum = 107;BA.debugLine="permissions.Add(run8.PERMISSION_WRITE_CONTACTS)";
_permissions.Add((Object)(parent._run8.PERMISSION_WRITE_CONTACTS));
 //BA.debugLineNum = 108;BA.debugLine="permissions.Add(run8.PERMISSION_CALL_PHONE)";
_permissions.Add((Object)(parent._run8.PERMISSION_CALL_PHONE));
 //BA.debugLineNum = 109;BA.debugLine="permissions.Add(\"android.permission.READ_PHONE_ST";
_permissions.Add((Object)("android.permission.READ_PHONE_STATE"));
 //BA.debugLineNum = 110;BA.debugLine="permissions.Add(\"android.permission.READ_PHONE_NU";
_permissions.Add((Object)("android.permission.READ_PHONE_NUMBERS"));
 //BA.debugLineNum = 111;BA.debugLine="permissions.Add(\"android.permission.READ_EXTERNAL";
_permissions.Add((Object)("android.permission.READ_EXTERNAL_STORAGE"));
 //BA.debugLineNum = 113;BA.debugLine="Dim allGranted As Boolean = True";
_allgranted = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 114;BA.debugLine="For Each perm As String In permissions";
if (true) break;

case 1:
//for
this.state = 22;
group13 = _permissions;
index13 = 0;
groupLen13 = group13.getSize();
this.state = 23;
if (true) break;

case 23:
//C
this.state = 22;
if (index13 < groupLen13) {
this.state = 3;
_perm = BA.ObjectToString(group13.Get(index13));}
if (true) break;

case 24:
//C
this.state = 23;
index13++;
if (true) break;

case 3:
//C
this.state = 4;
 //BA.debugLineNum = 115;BA.debugLine="If run8.Check(perm) = False Then";
if (true) break;

case 4:
//if
this.state = 21;
if (parent._run8.Check(_perm)==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 116;BA.debugLine="run8.CheckAndRequest(perm)";
parent._run8.CheckAndRequest(processBA,_perm);
 //BA.debugLineNum = 117;BA.debugLine="Wait For Activity_PermissionResult(permission A";
anywheresoftware.b4a.keywords.Common.WaitFor("activity_permissionresult", processBA, this, null);
this.state = 25;
return;
case 25:
//C
this.state = 7;
_permission = (String) result[0];
_result = (Boolean) result[1];
;
 //BA.debugLineNum = 118;BA.debugLine="If Result = False Then";
if (true) break;

case 7:
//if
this.state = 20;
if (_result==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 9;
}if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 119;BA.debugLine="allGranted = False";
_allgranted = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 122;BA.debugLine="If run8.Check(perm) = False Then";
if (true) break;

case 10:
//if
this.state = 19;
if (parent._run8.Check(_perm)==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 12;
}if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 123;BA.debugLine="run8.CheckAndRequest(perm)";
parent._run8.CheckAndRequest(processBA,_perm);
 //BA.debugLineNum = 124;BA.debugLine="Wait For Activity_PermissionResult(permission";
anywheresoftware.b4a.keywords.Common.WaitFor("activity_permissionresult", processBA, this, null);
this.state = 26;
return;
case 26:
//C
this.state = 13;
_permission = (String) result[0];
_result = (Boolean) result[1];
;
 //BA.debugLineNum = 125;BA.debugLine="If Result = False Then allGranted = False";
if (true) break;

case 13:
//if
this.state = 18;
if (_result==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 15;
;}if (true) break;

case 15:
//C
this.state = 18;
_allgranted = anywheresoftware.b4a.keywords.Common.False;
if (true) break;

case 18:
//C
this.state = 19;
;
 if (true) break;

case 19:
//C
this.state = 20;
;
 if (true) break;

case 20:
//C
this.state = 21;
;
 if (true) break;

case 21:
//C
this.state = 24;
;
 if (true) break;
if (true) break;

case 22:
//C
this.state = -1;
;
 //BA.debugLineNum = 130;BA.debugLine="Return allGranted";
if (true) {
anywheresoftware.b4a.keywords.Common.ReturnFromResumableSub(this,(Object)(_allgranted));return;};
 //BA.debugLineNum = 131;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _activity_permissionresult(String _permission,boolean _result) throws Exception{
}
}
