package com.ss.ttvideoengine.log;

import com.bytedance.applog.AppLog;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.vodsetting.Module;
import com.pandora.common.applog.AppLogWrapper;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class AppLogTOBVer2 implements IVideoEventUploader {
    public static final String APPLOGWRAPPE_CLASS_NAME = "com.pandora.common.applog.AppLogWrapper";
    public static final String APPLOG_CLASS_NAME = "com.bytedance.applog.AppLog";
    private static final String TAG = "AppLogTOBVer2";
    private static Class<?> sAppLogClass;
    private static Class<?> sAppLogWrapperClass;
    private static AppLogTOBVer2 sInstance;

    private AppLogTOBVer2() {
    }

    private static Class<?> getAppLogClass() throws ClassNotFoundException {
        Class<?> cls;
        synchronized (AppLogTOBVer2.class) {
            try {
                if (sAppLogClass == null) {
                    IAppLogInstance iAppLogInstance = AppLog.a;
                    sAppLogClass = AppLog.class;
                }
                cls = sAppLogClass;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cls;
    }

    private static Class<?> getAppLogWrapperClass() throws ClassNotFoundException {
        Class<?> cls;
        synchronized (AppLogTOBVer2.class) {
            try {
                if (sAppLogWrapperClass == null) {
                    int i = AppLogWrapper.f13649oOooOoOooO;
                    sAppLogWrapperClass = AppLogWrapper.class;
                }
                cls = sAppLogWrapperClass;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cls;
    }

    public static String getDeviceID() throws NoSuchMethodException, SecurityException {
        try {
            Class<?> appLogWrapperClass = getAppLogWrapperClass();
            Method declaredMethod = appLogWrapperClass.getDeclaredMethod("getDid", null);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(appLogWrapperClass, null);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static synchronized AppLogTOBVer2 instance() {
        try {
            if (sInstance == null) {
                sInstance = new AppLogTOBVer2();
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    public static boolean isAppLogVer2Exist() {
        try {
            if (getAppLogClass() != null) {
                return getAppLogWrapperClass() != null;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public void upload(String str, JSONObject jSONObject) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> appLogWrapperClass = getAppLogWrapperClass();
            Method declaredMethod = appLogWrapperClass.getDeclaredMethod(Module.UPLOAD, String.class, JSONObject.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(appLogWrapperClass, str, jSONObject);
            if (TTVideoEngineLog.d()) {
                TTVideoEngineLog.d(TAG, "onUpload " + str + " " + jSONObject);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventUploader
    public void onUplaod(final String str, final JSONObject jSONObject) {
        EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.log.oOooOęoOooOၑę
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                this.f14966oOOoooOOoo.upload(str, jSONObject);
            }
        });
    }
}
