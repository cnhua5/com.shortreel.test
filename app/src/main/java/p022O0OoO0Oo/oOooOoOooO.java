package p022O0OoO0Oo;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import com.bytertc.volcbaselog.VolcBaseLogConfig;
import com.bytertc.volcbaselog.VolcBaseLogNative;
import com.pandora.common.applog.AppLogWrapper;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineLogListener;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import org.json.JSONObject;
import p309ooO0ooO0.AbstractC6606oOooooOooo;

/* renamed from: O0Oo̓O0OoФ̓.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int f281O000oO000o = 0;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int f282O00ooO00oo = 0;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int f283O0O0oO0O0o = 0;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static int f284O0OOoO0OOo = 0;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static String f285O0Oo0O0Oo0 = null;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static Context f286O0OooO0Ooo = null;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean f287oOOoooOOoo = false;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean f288oOoOoOoO = false;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Class f289oOooOoOooO = null;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static long f290oOooooOooo = -1;

    /* renamed from: O0Oo̓O0OoФ̓.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static class C0005oOooOoOooO implements TTVideoEngineLogListener {
        @Override // com.ss.ttvideoengine.utils.TTVideoEngineLogListener
        public void consoleLog(String str) {
            VolcBaseLogNative.writeLogContent(oOooOoOooO.f290oOooooOooo, 1, str);
        }
    }

    /* renamed from: O0Oo̓O0OoФ̓.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static class oOooooOooo implements CmLog.AlogCallback {
        @Override // com.bytedance.vcloud.cacheModule.utils.CmLog.AlogCallback
        public void onLogCallback(CmLog.LogLevel logLevel, String str, String str2) {
            String str3 = "cacheModule: tag = " + str + ";  logLevel = " + logLevel + ";  " + str2;
            if (TTVideoEngineLog.d()) {
                TTVideoEngineLog.d(str, str2);
            }
            VolcBaseLogNative.writeLogContent(oOooOoOooO.f290oOooooOooo, 1, str3);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m188O000oO000o() {
        JSONObject vodJsonObject = SettingsHelper.helper().getVodJsonObject("alog_config");
        if (vodJsonObject == null) {
            return;
        }
        f288oOoOoOoO = vodJsonObject.optInt("enable_log_file", 0) > 0;
        f287oOOoooOOoo = vodJsonObject.optInt("enable_query", 0) > 0;
        f281O000oO000o = vodJsonObject.optInt("query_interval", UnityAdsConstants.RequestPolicy.RETRY_MAX_DURATION);
        f282O00ooO00oo = vodJsonObject.optInt("max_log_size", 100);
        f283O0O0oO0O0o = vodJsonObject.optInt("single_log_file_size", 2);
        f284O0OOoO0OOo = vodJsonObject.optInt("log_expire_time", 604800);
        f285O0Oo0O0Oo0 = vodJsonObject.optString("query_url", "");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m189oOOoooOOoo(Context context) {
        if (context == null) {
            return;
        }
        f286O0OooO0Ooo = context;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static synchronized boolean m190oOoOoOoO() {
        if (f289oOooOoOooO != null) {
            return true;
        }
        try {
            int i = VolcBaseLogNative.f8355oOooOoOooO;
            f289oOooOoOooO = VolcBaseLogNative.class;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static synchronized void m192oOooooOooo() {
        Context context = f286O0OooO0Ooo;
        if (!m190oOoOoOoO()) {
            AbstractC6606oOooooOooo.m18630oOooOoOooO("VodALog", "init alog not exist");
            return;
        }
        if (context == null) {
            return;
        }
        if (f290oOooooOooo != -1) {
            return;
        }
        String did = AppLogWrapper.getDid();
        AbstractC6606oOooooOooo.m18630oOooOoOooO("VodALog", "init deviceID:" + did);
        if (TextUtils.isEmpty(did)) {
            return;
        }
        m188O000oO000o();
        if (!f288oOoOoOoO) {
            AbstractC6606oOooooOooo.m18630oOooOoOooO("VodALog", "init settings disable alog");
            return;
        }
        VolcBaseLogConfig volcBaseLogConfig = new VolcBaseLogConfig();
        volcBaseLogConfig.logPath = context.getFilesDir().getAbsolutePath() + File.separator + "VolcVodLog";
        volcBaseLogConfig.enableStdout = false;
        volcBaseLogConfig.logLevel = 1;
        volcBaseLogConfig.enableLogFile = f288oOoOoOoO;
        volcBaseLogConfig.enableThreadLoop = f287oOOoooOOoo;
        volcBaseLogConfig.query_url = f285O0Oo0O0Oo0;
        volcBaseLogConfig.interval = f281O000oO000o;
        volcBaseLogConfig.maxLogSize = f282O00ooO00oo;
        volcBaseLogConfig.singleLogSize = f283O0O0oO0O0o;
        volcBaseLogConfig.logExpireTime = f284O0OOoO0OOo;
        f290oOooooOooo = VolcBaseLogNative.init(volcBaseLogConfig, 20, did);
        AbstractC6606oOooooOooo.m18630oOooOoOooO("VodALog", "init handler:" + f290oOooooOooo + ", deviceID:" + did);
        TTVideoEngineLog.setListener(new C0005oOooOoOooO());
        CmLog.setAlogCallback(new oOooooOooo());
    }
}
