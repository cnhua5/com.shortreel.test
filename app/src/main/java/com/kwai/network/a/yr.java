package com.kwai.network.a;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.f9;
import com.kwai.network.library.crash.model.CrashRation;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import com.kwai.network.sdk.api.SdkConfig;
import com.kwai.network.sdk.core.IKwaiAdSDK;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class yr {
    public static boolean a;
    public static List<Throwable> c;
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final List<i0> d = new CopyOnWriteArrayList();
    public static final List<k0> e = new CopyOnWriteArrayList();

    public static class a extends f8 {
        @Override // com.kwai.network.a.f8
        public void a() {
            g0 g0Var = (g0) ServiceManager.get(g0.class);
            Boolean boolValueOf = g0Var != null ? Boolean.valueOf(g0Var.a((j0) v5.SWITCH_ENABLE_CRASH_GATHER, true)) : null;
            nd.a("SwitchKeyConstants", "enable_crash_gather:" + boolValueOf);
            if (boolValueOf != null ? boolValueOf.booleanValue() : true) {
                nd.a("AdExceptionCollectorHelper", "init");
                e9.a(yr.a());
                yr.b.set(true);
                List<Throwable> list = yr.c;
                if (list == null) {
                    return;
                }
                Iterator<Throwable> it = list.iterator();
                while (it.hasNext()) {
                    e9.b(it.next());
                }
                yr.c.clear();
                yr.c = null;
            }
        }
    }

    public static /* synthetic */ void a(int i, ExceptionMessage exceptionMessage) {
        if (i == 1 || i == 3 || i == 4) {
            nd.a("AdExceptionCollectorHelper", "onOccurred crashType=" + i);
        }
        Iterator<k0> it = e.iterator();
        while (it.hasNext()) {
            it.next().a(i, exceptionMessage.a);
        }
    }

    public static synchronized void a(Context context) {
        if (context != null) {
            if (!b.get() && !a) {
                a = true;
                f.a(new a());
            }
        }
    }

    @NonNull
    public static f9 a() {
        File dataDir;
        CrashRation crashRation;
        HashMap<String, Double> map;
        final Context context = ServiceManager.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            dataDir = new File(context.getExternalFilesDir(null).getAbsolutePath());
        } else {
            dataDir = context.getDataDir();
            if (dataDir == null) {
                dataDir = new File(Environment.getDataDirectory().getPath() + "/data/" + context.getPackageName());
                if (!dataDir.exists()) {
                    dataDir = new File("/data/data/" + context.getPackageName());
                }
            }
        }
        File file = new File(dataDir, "kwad_ex");
        if (!file.exists()) {
            file.mkdir();
        }
        String absolutePath = file.getAbsolutePath();
        final IKwaiAdSDK iKwaiAdSDK = (IKwaiAdSDK) ServiceManager.get(IKwaiAdSDK.class);
        if (iKwaiAdSDK != null && context != null) {
            SdkConfig sdkConfig = f.b;
            String str = TextUtils.isEmpty(sdkConfig.appId) ? "" : sdkConfig.appId;
            f9.a aVar = new f9.a();
            aVar.f = context;
            boolean zG = false;
            zG = false;
            aVar.c = false;
            aVar.d = false;
            aVar.e = true;
            aVar.n = iKwaiAdSDK.getSDKVersion();
            aVar.o = iKwaiAdSDK.getSDKVersionCode();
            aVar.a = 0;
            aVar.m = "com.kwai.network";
            aVar.p = context.getPackageName();
            aVar.q = iKwaiAdSDK.getAppId();
            aVar.r = iKwaiAdSDK.getAppName();
            aVar.s = f.a(context);
            String strE = h6.e();
            aVar.i = TextUtils.isEmpty(strE) ? "" : strE;
            aVar.j = str;
            aVar.h = "Android";
            aVar.l = absolutePath;
            final int i = zG ? 1 : 0;
            aVar.u = new j9() { // from class: com.kwai.network.a.o0OOƵo0OOཱྀƵ
                @Override // com.kwai.network.a.j9
                public final r9 a(int i2) {
                    return yr.a(iKwaiAdSDK, context, i, i2);
                }
            };
            aVar.g = new i9() { // from class: com.kwai.network.a.o0OOOƶo0OOOདƶ
                @Override // com.kwai.network.a.i9
                public final void a(int i2, ExceptionMessage exceptionMessage) {
                    yr.a(i2, exceptionMessage);
                }
            };
            ArrayList arrayList = new ArrayList();
            aVar.v = (String[]) arrayList.toArray(new String[arrayList.size()]);
            String[] strArr = new String[1];
            try {
                String name = g9.class.getName();
                strArr[0] = name.substring(0, name.lastIndexOf(com.thinkup.core.common.n.mo.on0));
            } catch (Throwable th) {
                nd.d(th);
            }
            aVar.w = strArr;
            String appId = iKwaiAdSDK.getAppId();
            if (ServiceManager.get(x.class) != null) {
                String strI = ((x) ServiceManager.get(x.class)).i();
                if (!TextUtils.isEmpty(strI)) {
                    zG = f.g(strI);
                }
            }
            double dDoubleValue = 1.0d;
            try {
            } catch (Exception e2) {
                nd.b("CrashUploadRateConfigV2", "getUploadRate error", e2);
            }
            if (f.d()) {
                nd.a("CrashUploadRateConfigV2", "getUploadRate DebugEnv: 1.0");
            } else if (ServiceManager.get(g0.class) == null || (crashRation = (CrashRation) ((g0) ServiceManager.get(g0.class)).a(d9.SWITCH_CRASH_RATE, CrashRation.class, new CrashRation())) == null || (map = crashRation.a) == null) {
                nd.a("CrashUploadRateConfigV2", "getUploadRate default: 1.0");
            } else {
                Double d2 = map.get("latestVersion");
                Double d3 = crashRation.a.get("default");
                Double d4 = crashRation.a.get(appId);
                if (d2 != null && zG) {
                    nd.a("CrashUploadRateConfigV2", "getUploadRate latestVersionVal: " + d2);
                } else if (d4 != null) {
                    nd.a("CrashUploadRateConfigV2", "getUploadRate appIdMatchRate: " + d4);
                    d2 = d4;
                } else {
                    if (d3 != null) {
                        nd.a("CrashUploadRateConfigV2", "getUploadRate defaultConfig: " + d3);
                        d2 = d3;
                    }
                    nd.a("CrashUploadRateConfigV2", "getUploadRate default: 1.0");
                }
                dDoubleValue = d2.doubleValue();
            }
            aVar.y = dDoubleValue;
            return new f9(aVar);
        }
        return new f9(new f9.a());
    }

    public static /* synthetic */ r9 a(IKwaiAdSDK iKwaiAdSDK, Context context, int i, int i2) {
        r9 r9Var = new r9();
        r9Var.a(g9.g, (Object) UUID.randomUUID().toString());
        r9Var.a("mKsadAppId", iKwaiAdSDK.getAppId());
        r9Var.a("mKsadAppName", iKwaiAdSDK.getAppName());
        r9Var.a("mKsadAppPackageName", context.getPackageName());
        r9Var.a("mKsadAppVersion", f.a(context));
        r9Var.a("mKsadSdkName", "com.kwai.network.sdk");
        r9Var.a("mKsadSdkVersion", "1.2.21");
        r9Var.a("mKsadSdKVersionCode", (Object) 10221);
        r9Var.a("mKsadSdkType", Integer.valueOf(i));
        for (i0 i0Var : d) {
            String strA = i0Var.a();
            JSONObject jSONObjectB = i0Var.b();
            if (strA != null && jSONObjectB != null) {
                r9Var.a(i0Var.a(), i0Var.b());
            }
        }
        return r9Var;
    }

    public static void a(Throwable th) {
        nd.d(th);
        if (!b.get()) {
            if (c == null) {
                c = new CopyOnWriteArrayList();
            }
            c.add(th);
            return;
        }
        e9.b(th);
    }
}
