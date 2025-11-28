package com.thinkup.core.common.n;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.widget.Toast;
import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import com.thinkup.core.api.DeviceInfoCallback;
import com.thinkup.core.api.IDlHandler;
import com.thinkup.core.api.IExHandler;
import com.thinkup.core.api.IOdHandler;
import com.thinkup.core.api.IOsExHandler;
import com.thinkup.core.api.ITUAdFilter;
import com.thinkup.core.api.ITUDeviceRiskListener;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdFilter;
import com.thinkup.core.api.TUCommonConfig;
import com.thinkup.core.api.TUCustomAdapterConfig;
import com.thinkup.core.api.TUDebuggerConfig;
import com.thinkup.core.api.TUInitConfig;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.core.api.TUNetworkConfig;
import com.thinkup.core.api.TUOsDmEntity;
import com.thinkup.core.api.TUSharedPlacementConfig;
import com.thinkup.core.api.TUUserDeviceInfo;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.om0;
import com.thinkup.core.common.on.o0no;
import com.thinkup.core.common.oon;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.common.ooo.mo0;
import com.thinkup.core.common.ooo.on0;
import com.thinkup.core.common.ooo.ono;
import com.thinkup.network.adx.AdxTUInitManager;
import com.thinkup.network.facebook.FacebookTUInitConfig;
import com.unity3d.services.core.fid.Constants;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o0n {
    public static final int m = 1;
    private static volatile o0n mn;
    private static final Object nnn = new Object();
    public static final int o = 0;
    private int m0;
    private String m0n;
    private com.thinkup.core.common.mm.oo mmm;
    private Location mmn;
    private List<String> mnm;
    private JSONArray mno;
    private String mo0;
    private boolean mom;
    private Context n0;
    private String n00;
    private boolean n0m;
    private TUDebuggerConfig n0o;
    private String nm;
    private TUUserDeviceInfo nm0;
    private o0no nmo;
    private String nn0;
    private long nnm;
    private boolean nno;
    private String no;
    private ConcurrentHashMap<String, ITUAdFilter> nom;
    private TUNetworkConfig o00;
    private volatile com.thinkup.core.common.n0.n.mo o000;
    private Pair<Integer, List<String>> o00n;
    private String o0o;
    private Pair<Boolean, com.thinkup.core.common.on.n0> o0o0;
    ITUDeviceRiskListener om;
    private String omm;
    private String omn;
    private BroadcastReceiver omo;
    WeakReference<Activity> on;
    private String on0;
    private o0m ono;
    private ConcurrentHashMap<String, TUCustomAdapterConfig> oo0;
    private String oom;
    private final String mo = "SDK.init";
    private boolean mm = false;
    private final Object om0 = new Object();
    private boolean onn = false;
    private boolean m00 = false;
    private long m0o = 0;
    private long m0m = 0;
    private boolean mon = false;
    private boolean mm0 = false;
    private final Object mmo = new Object();
    private String mn0 = "";
    private int n0n = 1;
    private boolean no0 = false;
    private boolean noo = false;
    private String non = "";
    private final Object nmn = new Object();
    public volatile boolean n = false;
    boolean o0 = false;
    private long o00o = -1;
    long oo = 0;
    private int o00m = -1;
    private final List<n0> o0oo = new ArrayList();
    private final Map<String, TUAdFilter> o0om = new HashMap();
    private Handler nn = new Handler(Looper.getMainLooper());
    private ConcurrentHashMap<String, Map<String, Object>> o0n = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Object> o0m = new ConcurrentHashMap<>();
    private final String onm = File.separator + "thinkup.test";
    private boolean moo = true;
    private ConcurrentHashMap<String, List<String>> mnn = new ConcurrentHashMap<>();
    private JSONObject oon = new JSONObject();
    private long nmm = System.currentTimeMillis();
    private final Map<String, Boolean> ooo = new ConcurrentHashMap(2);

    /* renamed from: com.thinkup.core.common.n.o0n$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ String o;

        public AnonymousClass1(String str, String str2) {
            this.o = str;
            this.m = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m00.m(o0n.this.n0, oo0.m.o, oo0.o.m, this.o);
            m00.m(o0n.this.n0, oo0.m.o, oo0.o.n, this.m);
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$10 */
    public class AnonymousClass10 implements Runnable {
        private AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            o0m o0mVarN = o0n.m().n();
            if (o0mVarN != null) {
                o0mVarN.startPlugin(o0n.this.n0);
            }
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$11 */
    public class AnonymousClass11 implements Runnable {
        final /* synthetic */ Context o;

        public AnonymousClass11(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            o0n.m(o0n.this);
            o0n o0nVar = o0n.this;
            o0n.o(o0nVar, o0nVar.n0);
            com.thinkup.core.common.o.mo.o(context).o();
            com.thinkup.core.common.o0m.m mVarO = com.thinkup.core.common.o0m.m.o();
            Context context = context;
            String[] strArr = {oo0.m.o, oo0.m.n, oo0.m.o0, oo0.m.om, oo0.m.m0, oo0.m.mo, oo0.m.mm, oo0.m.mn, oo0.m.n0, oo0.m.no, oo0.m.nm, oo0.m.nn, oo0.m.o00, "thinkup_app_pl_cl_retry"};
            for (int i = 0; i < 14; i++) {
                com.thinkup.core.common.o0m.o oVarM = mVarO.m(context, strArr[i]);
                if (oVarM instanceof com.thinkup.core.common.o0m.m.oo) {
                    ((com.thinkup.core.common.o0m.m.oo) oVarM).n();
                }
            }
            o0n.n(o0n.this);
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$12 */
    public class AnonymousClass12 implements Runnable {
        final /* synthetic */ Context m;
        final /* synthetic */ Context o;

        public AnonymousClass12(Context context, Context context2) {
            context = context;
            context = context2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                o0n.this.mnm();
                com.thinkup.core.common.oo0.o0.o().o(context);
                o0n o0nVar = o0n.this;
                o0nVar.o(context, o0nVar.no, 0);
                o0n.m(o0n.this, context);
                mm.o(context).o();
                com.thinkup.core.common.o.nn.o().m();
                com.thinkup.core.common.mo.n.o().o(context);
                com.thinkup.core.common.res.o0.o(o0n.this.on()).m();
                com.thinkup.core.common.res.o0.o(o0n.this.on());
                com.thinkup.core.common.res.o0.n();
                com.thinkup.core.common.o.om.o();
                ono.o().o(o0n.this.on());
                com.thinkup.core.common.ooo.on.o().o(o0n.this.on());
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$13 */
    public class AnonymousClass13 implements Runnable {
        final /* synthetic */ Context o;

        public AnonymousClass13(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            o0n.this.ooo();
            o0n.o0(context);
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$14 */
    public class AnonymousClass14 implements Runnable {
        public AnonymousClass14() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.common.nn.o().o(o0n.this.n0);
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$15 */
    public class AnonymousClass15 implements Runnable {
        final /* synthetic */ Context m;
        final /* synthetic */ Context o;

        public AnonymousClass15(Context context, Context context2) {
            context = context;
            context = context2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            o0n.this.n();
            if (o0n.this.ono != null) {
                o0n.this.ono.initDeviceInfo(context);
                o0n.this.ono.cleanExpiredInfo();
            }
            com.thinkup.core.o0.nm.o(context).o();
            om0.o(context);
            com.thinkup.core.common.o0.o().o(context);
            if (TextUtils.isEmpty(o0n.this.n00)) {
                return;
            }
            String strOo0 = com.thinkup.core.common.ooo.no.oo0(o0n.this.n0);
            if (TextUtils.isEmpty(strOo0)) {
                return;
            }
            o0n.this.m0(strOo0);
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$16 */
    public class AnonymousClass16 implements Runnable {
        public AnonymousClass16() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            o0n o0nVar = o0n.this;
            o0n.o(o0nVar, o0nVar.n0, o0n.this.o00);
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$17 */
    public class AnonymousClass17 implements Runnable {
        public AnonymousClass17() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.common.oo0.o().m();
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$2 */
    public class AnonymousClass2 implements MediationInitCallback {

        /* renamed from: com.thinkup.core.common.n.o0n$2$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (o0n.this.n0 != null) {
                    Toast.makeText(o0n.this.n0, "There is a problem with the integrated resources of TU SDK, please check whether you have followed the steps of the integration document.", 1).show();
                }
            }
        }

        public AnonymousClass2() {
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public final void onFail(String str) {
            if (TUCommonConfig.isShowInitErrorTips) {
                o0n.this.o(new Runnable() { // from class: com.thinkup.core.common.n.o0n.2.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (o0n.this.n0 != null) {
                            Toast.makeText(o0n.this.n0, "There is a problem with the integrated resources of TU SDK, please check whether you have followed the steps of the integration document.", 1).show();
                        }
                    }
                }, 500L);
            }
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public final void onSuccess() {
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$3 */
    public class AnonymousClass3 extends BroadcastReceiver {

        /* renamed from: com.thinkup.core.common.n.o0n$3$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Intent m;
            final /* synthetic */ Context o;

            public AnonymousClass1(Context context, Intent intent) {
                context = context;
                intent = intent;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (com.thinkup.core.common.ooo.o0o.o(context)) {
                    com.thinkup.core.common.oo0.o().m();
                    com.thinkup.core.common.o0n.o().m();
                }
                com.thinkup.core.common.oo0.o0.o().m();
                o0n.this.o(context, false);
                if (TextUtils.equals(intent.getAction(), mo.om0)) {
                    com.thinkup.core.common.oo0.oo.o(intent.getStringExtra(mo.omo));
                }
            }
        }

        public AnonymousClass3() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            o0n.o(new Runnable() { // from class: com.thinkup.core.common.n.o0n.3.1
                final /* synthetic */ Intent m;
                final /* synthetic */ Context o;

                public AnonymousClass1(Context context2, Intent intent2) {
                    context = context2;
                    intent = intent2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (com.thinkup.core.common.ooo.o0o.o(context)) {
                        com.thinkup.core.common.oo0.o().m();
                        com.thinkup.core.common.o0n.o().m();
                    }
                    com.thinkup.core.common.oo0.o0.o().m();
                    o0n.this.o(context, false);
                    if (TextUtils.equals(intent.getAction(), mo.om0)) {
                        com.thinkup.core.common.oo0.oo.o(intent.getStringExtra(mo.omo));
                    }
                }
            });
            try {
                if (o0n.this.ono != null) {
                    o0n.this.ono.resetSSID();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ Context o;

        public AnonymousClass4(Context context, String str) {
            this.o = context;
            this.m = str;
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(this.o.getApplicationContext()).m(this.m);
            if (mVarM != null) {
                if (!mVarM.mno()) {
                    com.thinkup.core.common.o0o.o(o0n.this.n0).o(mVarM);
                    com.thinkup.core.common.m.m.o().o(mVarM.omo0() * 1000);
                    com.thinkup.core.common.m.m.o().o(mVarM.ooo(), mVarM.oo0m(), mVarM.oo0n(), mVarM.oom0());
                    com.thinkup.core.common.n.o().m(mVarM.mm());
                    com.thinkup.core.o.m.o(this.o.getApplicationContext()).o(mVarM.ooon());
                    o0n.m().m0m();
                    o0n.m().o(mVarM);
                    com.thinkup.core.common.ooo.oo.o().o(mVarM.on());
                    o0m o0mVarN = o0n.this.n();
                    if (o0mVarN != null) {
                        o0mVarN.uploadAegisData(mVarM);
                    }
                }
                oon.o().o(mVarM.m0());
                if (!com.thinkup.core.o0.o0.o(this.o.getApplicationContext()).o(this.m)) {
                    com.thinkup.core.o0.o0.o(this.o.getApplicationContext());
                }
                com.thinkup.core.common.nm.oo.o().o(mVarM);
            }
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ Context o;

        public AnonymousClass5(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object objInvoke;
            AnonymousClass5 anonymousClass5 = this;
            try {
                ArrayList arrayList = new ArrayList();
                Enumeration<String> enumerationEntries = new DexFile(context.getPackageCodePath()).entries();
                while (enumerationEntries.hasMoreElements()) {
                    String strNextElement = enumerationEntries.nextElement();
                    if (strNextElement.contains("com.thinkup.network") && strNextElement.contains("InitManager") && !strNextElement.contains("$")) {
                        arrayList.add(strNextElement);
                    }
                }
                Log.i(mo.o0n, "********************************** Network Integration Status *************************************");
                if (arrayList.size() != 0) {
                    Log.i(mo.o0n, "----------------------------------------");
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        Class<?> cls = Class.forName((String) it.next());
                        objInvoke = null;
                        try {
                            objInvoke = cls.getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                        } catch (Throwable unused) {
                            Log.e(mo.o0n, "Cannot instantiate " + cls.getName() + ", please check if a third-party SDK is imported");
                            Log.i(mo.o0n, "----------------------------------------");
                        }
                    } catch (Throwable unused2) {
                    }
                    if (objInvoke != null && (objInvoke instanceof TUInitMediation)) {
                        TUInitMediation tUInitMediation = (TUInitMediation) objInvoke;
                        String networkName = tUInitMediation.getNetworkName();
                        if (!TextUtils.isEmpty(networkName)) {
                            String networkVersion = tUInitMediation.getNetworkVersion();
                            if (TextUtils.isEmpty(networkVersion)) {
                                Log.i(mo.o0n, "NetworkName: ".concat(String.valueOf(networkName)));
                            } else {
                                Log.i(mo.o0n, "NetworkName: " + networkName + "  (v" + networkVersion + ")");
                            }
                            boolean zMo = o0n.mo(tUInitMediation.getNetworkSDKClass());
                            boolean zM = o0n.m(tUInitMediation.getPluginClassStatus());
                            boolean zO = o0n.o(context, (List<String>) tUInitMediation.getActivityStatus());
                            boolean zM2 = o0n.m(context, (List<String>) tUInitMediation.getServiceStatus());
                            boolean zN = o0n.n(context, (List<String>) tUInitMediation.getProviderStatus());
                            boolean zO0 = o0n.o0(context, (List<String>) tUInitMediation.getMetaValutStatus());
                            boolean zOo = o0n.oo(context, tUInitMediation.getPermissionStatus());
                            String strO = o0n.this.o(context, tUInitMediation.getResourceStatus(), tUInitMediation.getDevBundleName());
                            boolean zIsEmpty = TextUtils.isEmpty(strO);
                            if (zIsEmpty) {
                                Log.i(mo.o0n, "Resource: VERIFIED");
                            } else {
                                Log.e(mo.o0n, "Resource: The " + strO + " resources are missing. If shrinkResources is enabled, the " + strO + " resources must be added to the whitelist (keep.xml)");
                            }
                            boolean zOoo = tUInitMediation.needCheckAdapterVersion() ? o0n.ooo(tUInitMediation.getAdapterVersion()) : true;
                            if (zMo && zM && zO && zM2 && zN && zO0 && zOo && zIsEmpty && zOoo) {
                                Log.i(mo.o0n, "Status: Success");
                            } else {
                                Log.e(mo.o0n, "Status: Fail");
                            }
                            Log.i(mo.o0n, "----------------------------------------");
                        }
                    }
                    anonymousClass5 = this;
                }
                Log.i(mo.o0n, "********************************** Network Integration Status *************************************");
            } catch (Exception unused3) {
            }
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$6 */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ Context o;

        public AnonymousClass6(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (com.thinkup.core.o0.o0.o(context).o(o0n.this.no)) {
                com.thinkup.core.o0.o0.o(context).o(o0n.this.no, o0n.this.nm);
            }
            com.thinkup.core.o0.o0.o(context).m(o0n.this.no);
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ DeviceInfoCallback m;
        final /* synthetic */ Context o;

        public AnonymousClass7(Context context, DeviceInfoCallback deviceInfoCallback) {
            context = context;
            deviceInfoCallback = deviceInfoCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(context).m(o0n.m().o00());
            String strMn0 = mVarM != null ? mVarM.mn0() : "";
            boolean z = true;
            if (!TextUtils.isEmpty(strMn0)) {
                try {
                    JSONObject jSONObject = new JSONObject(strMn0);
                    if (!jSONObject.isNull("a")) {
                        if (jSONObject.optInt("a") != 1) {
                            z = false;
                        }
                    }
                } catch (Exception unused) {
                }
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                o0m o0mVarN = o0n.m().n();
                if (o0mVarN != null) {
                    o0mVarN.fillTestDeviceData(jSONObject2, mVarM);
                }
                jSONObject2.put("GAID", com.thinkup.core.common.ooo.no.oo0(context));
                jSONObject2.put("AndroidID", z ? com.thinkup.core.common.ooo.no.o0(context) : "");
                jSONObject2.put("How to config TestMode", "Please visit the document center and learn more through: Integration(Basic) -> How To Test");
                on0.o("testModeDeviceInfo", jSONObject2.toString());
                DeviceInfoCallback deviceInfoCallback = deviceInfoCallback;
                if (deviceInfoCallback != null) {
                    deviceInfoCallback.deviceInfo(jSONObject2.toString());
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$8 */
    public class AnonymousClass8 implements Runnable {
        final /* synthetic */ com.thinkup.core.common.om m;
        final /* synthetic */ String n;
        final /* synthetic */ String o;
        final /* synthetic */ com.thinkup.core.common.on.o o0;
        final /* synthetic */ boolean om;
        final /* synthetic */ String on;
        final /* synthetic */ Map oo;

        public AnonymousClass8(String str, com.thinkup.core.common.om omVar, String str2, com.thinkup.core.common.on.o oVar, Map map, boolean z, String str3) {
            str = str;
            omVar = omVar;
            str = str2;
            oVar = oVar;
            map = map;
            z = z;
            str = str3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.o0.n0 n0VarO = com.thinkup.core.o0.nm.o(o0n.this.n0).o(str);
            String strM0 = omVar.m0();
            String strO0 = com.thinkup.core.common.ooo.o00.o0(str);
            com.thinkup.core.common.on.o oVar = oVar;
            if (oVar != null) {
                com.thinkup.core.common.on.n0 n0VarNmm = oVar.mo().nmm();
                n0VarNmm.mn(1);
                n0VarNmm.m0o = strO0;
                if (oon.o().o(n0VarO)) {
                    mo0.o(str, n0VarO, n0VarNmm);
                }
                com.thinkup.core.common.oo0.n.o(o0n.this.n0).o(16, n0VarNmm);
                return;
            }
            if (TextUtils.isEmpty(strM0)) {
                strM0 = "";
            }
            com.thinkup.core.common.on.n0 n0VarO2 = mo0.o(strM0, str, n0VarO, 0, 0, map, null, 0, omVar.mo());
            n0VarO2.mn(z ? 3 : 2);
            if (n0VarO == null) {
                n0VarO2.mom(str);
            }
            n0VarO2.m0o = strO0;
            if (oon.o().o(n0VarO)) {
                mo0.o(str, n0VarO, n0VarO2);
            }
            com.thinkup.core.common.oo0.n.o(o0n.this.n0).o(16, n0VarO2);
        }
    }

    /* renamed from: com.thinkup.core.common.n.o0n$9 */
    public class AnonymousClass9 implements Runnable {
        final /* synthetic */ Context m;
        final /* synthetic */ TUInitConfig o;

        public AnonymousClass9(TUInitConfig tUInitConfig, Context context) {
            this.o = tUInitConfig;
            this.m = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:70:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x00a0 A[Catch: all -> 0x0025, TryCatch #3 {all -> 0x0025, blocks: (B:48:0x0000, B:50:0x0008, B:52:0x0020, B:68:0x005b, B:72:0x0078, B:76:0x008f, B:78:0x00a0, B:79:0x00d4, B:67:0x0058, B:55:0x0028), top: B:89:0x0000 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                r11 = this;
                com.thinkup.core.api.TUInitConfig r0 = r11.o     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.api.TUInitMediation r0 = r0.getInitMediation()     // Catch: java.lang.Throwable -> L25
                if (r0 == 0) goto Lde
                java.lang.String r1 = r0.getNetworkName()     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.common.n.o0n r2 = com.thinkup.core.common.n.o0n.this     // Catch: java.lang.Throwable -> L25
                android.content.Context r2 = com.thinkup.core.common.n.o0n.o(r2)     // Catch: java.lang.Throwable -> L25
                java.lang.String r3 = "thinkup_network_init_data"
                java.lang.String r4 = ""
                java.lang.String r2 = com.thinkup.core.common.ooo.m00.n(r2, r3, r1, r4)     // Catch: java.lang.Throwable -> L25
                boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L25
                if (r3 != 0) goto L28
                java.util.Map r2 = com.thinkup.core.common.ooo.o0o.n(r2)     // Catch: java.lang.Throwable -> L25
                goto L35
            L25:
                r0 = move-exception
                goto Ldf
            L28:
                com.thinkup.core.api.TUInitConfig r2 = r11.o     // Catch: java.lang.Throwable -> L25
                java.util.Map r2 = r2.getRequestParamMap()     // Catch: java.lang.Throwable -> L25
                java.lang.String r3 = "thinkup_local"
                java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L25
                r2.put(r3, r4)     // Catch: java.lang.Throwable -> L25
            L35:
                r3 = 0
                android.content.Context r4 = r11.m     // Catch: java.lang.Throwable -> L55
                com.thinkup.core.common.n.oom r4 = com.thinkup.core.common.n.oom.o(r4)     // Catch: java.lang.Throwable -> L55
                boolean r4 = r4.n()     // Catch: java.lang.Throwable -> L55
                android.content.Context r5 = r11.m     // Catch: java.lang.Throwable -> L52
                com.thinkup.core.common.n.oom r5 = com.thinkup.core.common.n.oom.o(r5)     // Catch: java.lang.Throwable -> L52
                boolean r5 = r5.o0()     // Catch: java.lang.Throwable -> L52
                android.content.Context r6 = r11.m     // Catch: java.lang.Throwable -> L50
                r0.setUserDataConsent(r6, r4, r5)     // Catch: java.lang.Throwable -> L50
                goto L5b
            L50:
                r6 = move-exception
                goto L58
            L52:
                r6 = move-exception
                r5 = r3
                goto L58
            L55:
                r6 = move-exception
                r4 = r3
                r5 = r4
            L58:
                r6.printStackTrace()     // Catch: java.lang.Throwable -> L25
            L5b:
                android.content.Context r6 = r11.m     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.o0.o0 r6 = com.thinkup.core.o0.o0.o(r6)     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.common.n.o0n r7 = com.thinkup.core.common.n.o0n.this     // Catch: java.lang.Throwable -> L25
                java.lang.String r7 = com.thinkup.core.common.n.o0n.o0(r7)     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.o0.m r6 = r6.m(r7)     // Catch: java.lang.Throwable -> L25
                java.lang.String r7 = "app_ccpa_switch"
                int r8 = r6.on0()     // Catch: java.lang.Throwable -> L25
                r9 = 3
                r10 = 1
                if (r8 != r9) goto L77
                r8 = r10
                goto L78
            L77:
                r8 = r3
            L78:
                java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.Throwable -> L25
                r2.put(r7, r8)     // Catch: java.lang.Throwable -> L25
                boolean r7 = com.thinkup.core.common.ooo.o00.m()     // Catch: java.lang.Throwable -> L25
                java.lang.String r8 = "app_coppa_switch"
                int r6 = r6.ono()     // Catch: java.lang.Throwable -> L25
                r9 = 2
                if (r6 != r9) goto L8f
                if (r7 == 0) goto L8f
                r3 = r10
            L8f:
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L25
                r2.put(r8, r3)     // Catch: java.lang.Throwable -> L25
                com.thinkup.core.common.n.o0n r3 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Throwable -> L25
                boolean r3 = r3.m00()     // Catch: java.lang.Throwable -> L25
                if (r3 == 0) goto Ld4
                java.lang.String r3 = "tpn_thinkup"
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L25
                java.lang.String r7 = "pre init network: ["
                r6.<init>(r7)     // Catch: java.lang.Throwable -> L25
                r6.append(r1)     // Catch: java.lang.Throwable -> L25
                java.lang.String r1 = "], params: "
                r6.append(r1)     // Catch: java.lang.Throwable -> L25
                org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L25
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L25
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L25
                r6.append(r1)     // Catch: java.lang.Throwable -> L25
                java.lang.String r1 = ", gdpr: "
                r6.append(r1)     // Catch: java.lang.Throwable -> L25
                r6.append(r4)     // Catch: java.lang.Throwable -> L25
                java.lang.String r1 = ", in eu: "
                r6.append(r1)     // Catch: java.lang.Throwable -> L25
                r6.append(r5)     // Catch: java.lang.Throwable -> L25
                java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L25
                android.util.Log.i(r3, r1)     // Catch: java.lang.Throwable -> L25
            Ld4:
                com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.this     // Catch: java.lang.Throwable -> L25
                android.content.Context r1 = com.thinkup.core.common.n.o0n.o(r1)     // Catch: java.lang.Throwable -> L25
                r3 = 0
                r0.initSDK(r1, r2, r3)     // Catch: java.lang.Throwable -> L25
            Lde:
                return
            Ldf:
                r0.printStackTrace()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n.o0n.AnonymousClass9.run():void");
        }
    }

    private o0n() {
    }

    public static o0n m() {
        if (mn == null) {
            synchronized (o0n.class) {
                try {
                    if (mn == null) {
                        mn = new o0n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mn;
    }

    public static com.thinkup.core.common.mm.oo m0o() {
        return new com.thinkup.core.common.o00.oo();
    }

    private static boolean nm0() {
        return om0();
    }

    private void nmm() {
        boolean zExists = false;
        if (this.n0 != null) {
            try {
                zExists = new File(this.n0.getExternalFilesDir(null), this.onm).exists();
                if (!zExists) {
                    zExists = new File(this.n0.getFilesDir(), this.onm).exists();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        this.onn = zExists;
    }

    private boolean nmn() {
        return this.moo;
    }

    private void nmo() {
        try {
            BroadcastReceiver broadcastReceiver = this.omo;
            if (broadcastReceiver != null) {
                this.n0.unregisterReceiver(broadcastReceiver);
                no.o(this.n0).o(this.omo);
            }
            this.omo = null;
        } catch (Throwable unused) {
        }
        try {
            this.omo = new AnonymousClass3();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction(mo.om0);
            this.n0.registerReceiver(this.omo, intentFilter);
            no.o(this.n0).o(this.omo, intentFilter);
        } catch (Throwable unused2) {
        }
    }

    private long nn0() {
        return this.nmm;
    }

    private static boolean nnm() {
        return true;
    }

    private static boolean nno() {
        return false;
    }

    private void non() {
        if (this.o00o == -1) {
            long jM = m00.m(this.n0, oo0.m.o, oo0.o.moo, 0L);
            this.o00o = jM;
            if (jM == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.o00o = jCurrentTimeMillis;
                m00.o(this.n0, oo0.m.o, oo0.o.moo, jCurrentTimeMillis);
            }
        }
    }

    public static boolean om0() {
        return !m.n().m();
    }

    private Map<String, Object> oom(String str) {
        if (this.o0n == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.o0n.get(str);
    }

    @Deprecated
    private void oon(String str) {
        this.n00 = str;
    }

    public final boolean m00() {
        return this.onn || this.m00;
    }

    public final void m0m() {
        com.thinkup.core.common.on.n0 n0Var;
        try {
            if (this.o00n != null) {
                if (this.n0 == null || TextUtils.isEmpty(this.no)) {
                    com.thinkup.core.common.on.n0 n0Var2 = new com.thinkup.core.common.on.n0();
                    n0Var2.mm0(((Integer) this.o00n.first).intValue());
                    Object obj = this.o00n.second;
                    if (obj != null) {
                        n0Var2.omo(((List) obj).toString());
                    }
                    this.o0o0 = new Pair<>(Boolean.FALSE, n0Var2);
                    return;
                }
                com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(this.n0).m(this.no);
                if (mVarM == null) {
                    com.thinkup.core.common.on.n0 n0Var3 = new com.thinkup.core.common.on.n0();
                    n0Var3.mm0(((Integer) this.o00n.first).intValue());
                    Object obj2 = this.o00n.second;
                    if (obj2 != null) {
                        n0Var3.omo(((List) obj2).toString());
                    }
                    this.o0o0 = new Pair<>(Boolean.FALSE, n0Var3);
                    return;
                }
                if (mVarM.oo() == 1) {
                    Pair<Boolean, com.thinkup.core.common.on.n0> pair = this.o0o0;
                    if (pair == null || ((Boolean) pair.first).booleanValue()) {
                        n0Var = new com.thinkup.core.common.on.n0();
                        n0Var.mm0(((Integer) this.o00n.first).intValue());
                        Object obj3 = this.o00n.second;
                        if (obj3 != null) {
                            n0Var.omo(((List) obj3).toString());
                        }
                    } else {
                        n0Var = (com.thinkup.core.common.on.n0) this.o0o0.second;
                        this.o0o0 = null;
                    }
                    com.thinkup.core.common.oo0.n.o(m().n0).o(27, n0Var);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final Pair<Integer, List<String>> m0n() {
        return this.o00n;
    }

    public final int mm() {
        return this.m0;
    }

    public final Activity mm0() {
        WeakReference<Activity> weakReference = this.on;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.on.get();
    }

    public final boolean mmm() {
        return this.mon;
    }

    public final TUUserDeviceInfo mmn() {
        return this.nm0;
    }

    public final String mmo() {
        return this.non;
    }

    public final List<String> mn() {
        return this.mnm;
    }

    public final o0no mn0() {
        if (this.nmo == null) {
            this.nmo = new o0no();
        }
        try {
            this.nmo.o(com.thinkup.core.common.ooo.no.ooo(m().n0));
            this.nmo.m(com.thinkup.core.common.ooo.no.n0());
            this.nmo.n(com.thinkup.core.common.ooo.no.nm());
            this.nmo.o0(com.thinkup.core.common.ooo.no.m(com.thinkup.core.common.ooo.no.no()));
        } catch (Throwable unused) {
        }
        return this.nmo;
    }

    public final void mnm() {
        Context context = this.n0;
        if (context == null || this.mm0) {
            return;
        }
        synchronized (this.mmo) {
            try {
                if (!this.mm0) {
                    long jM = m00.m(context, oo0.m.o, oo0.o.omo, 0L);
                    this.m0o = jM;
                    if (jM == 0) {
                        long j = this.nnm;
                        this.m0o = j;
                        m00.o(context, oo0.m.o, oo0.o.omo, j);
                    }
                    this.m0m = ((o(this.nnm) - o(this.m0o)) / 86400000) + 1;
                    com.thinkup.core.common.om.n.o().o(context);
                    this.mm0 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String mnn() {
        return this.nn0;
    }

    public final void mno() {
        this.nmm = System.currentTimeMillis();
    }

    public final long mo() {
        return this.m0m;
    }

    public final List<String> mo0() {
        return this.mnn.get("forbid_network_firm_list");
    }

    public final boolean mom() {
        return this.noo;
    }

    public final Context mon() {
        WeakReference<Activity> weakReference = this.on;
        return (weakReference == null || weakReference.get() == null) ? this.n0 : this.on.get();
    }

    public final boolean moo() {
        return this.no0;
    }

    public final o0m n() {
        IExHandler iExHandler;
        IDlHandler iDlHandler;
        IOdHandler iOdHandler;
        if (this.mm) {
            return this.ono;
        }
        synchronized (this.nmn) {
            if (this.mm) {
                return this.ono;
            }
            IOsExHandler iOsExHandler = null;
            try {
                iExHandler = (IExHandler) o((Class<?>) IExHandler.class, "");
            } catch (Throwable unused) {
                iExHandler = null;
            }
            try {
                iDlHandler = (IDlHandler) o((Class<?>) IDlHandler.class, mo.on.n);
            } catch (Throwable unused2) {
                iDlHandler = null;
            }
            try {
                iOdHandler = (IOdHandler) o((Class<?>) IOdHandler.class, mo.on.o0);
            } catch (Throwable unused3) {
                iOdHandler = null;
            }
            try {
                iOsExHandler = (IOsExHandler) o((Class<?>) IOsExHandler.class, mo.on.oo);
            } catch (Throwable unused4) {
            }
            if (iExHandler != null || iDlHandler != null || iOdHandler != null || iOsExHandler != null) {
                Objects.toString(iExHandler);
                Objects.toString(iDlHandler);
                Objects.toString(iOdHandler);
                Objects.toString(iOsExHandler);
                this.ono = new o0m(iExHandler, iDlHandler, iOdHandler, iOsExHandler);
            }
            this.mm = true;
            return this.ono;
        }
    }

    public final JSONArray n0() {
        return this.mno;
    }

    public final boolean n00() {
        return this.o0;
    }

    public final com.thinkup.core.common.n0.n.mo n0m() {
        if (this.o000 == null) {
            synchronized (nnn) {
                try {
                    if (this.o000 == null) {
                        this.o000 = new com.thinkup.core.common.n0.n.on(this.n0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.o000;
    }

    public final long n0n() {
        return this.nnm;
    }

    public final boolean n0o() {
        return this.nno;
    }

    public final String nm() {
        Object obj = this.o0m.get("channel");
        return obj != null ? obj.toString() : "";
    }

    public final String nn() {
        Object obj = this.o0m.get("sub_channel");
        return obj != null ? obj.toString() : "";
    }

    public final Map<String, Object> no() {
        return this.o0m;
    }

    public final int no0() {
        try {
            TUOsDmEntity osDmEntity = n().getOsDmEntity();
            if (osDmEntity != null) {
                return Integer.parseInt(osDmEntity.getTrafficType());
            }
            return 8;
        } catch (Throwable unused) {
            return 8;
        }
    }

    public final void nom() {
        this.o0om.clear();
    }

    public final Map<String, TUAdFilter> noo() {
        return this.o0om;
    }

    public final String o00() {
        if (TextUtils.isEmpty(this.no)) {
            this.no = m00.n(this.n0, oo0.m.o, oo0.o.m, "");
        }
        return this.no;
    }

    public final String o0m() {
        try {
            if (TextUtils.isEmpty(this.oom)) {
                o(this.n0, o00(), 0);
            }
        } catch (Exception unused) {
        }
        return this.oom;
    }

    public final Location o0n() {
        return this.mmn;
    }

    public final String o0o() {
        if (TextUtils.isEmpty(this.nm)) {
            this.nm = m00.n(this.n0, oo0.m.o, oo0.o.n, "");
        }
        return this.nm;
    }

    public final boolean omm() {
        return this.n0m && this.n0o != null;
    }

    public final TUDebuggerConfig omn() {
        return this.n0o;
    }

    public final boolean omo() {
        return this.n0m;
    }

    public final String on0() {
        if (TextUtils.isEmpty(this.omm)) {
            String strN = m00.n(this.n0, oo0.m.o, oo0.o.oon, "");
            this.omm = strN;
            TextUtils.isEmpty(strN);
        }
        return this.omm;
    }

    public final String onm() {
        if (TextUtils.isEmpty(this.on0)) {
            this.on0 = m00.n(this.n0, oo0.m.on, oo0.o.on0, "");
        }
        return this.on0;
    }

    public final int onn() {
        return this.o00m;
    }

    public final String ono() {
        if (TextUtils.isEmpty(this.omn)) {
            this.omn = m00.n(this.n0, oo0.m.on, oo0.o.omn, "");
        }
        return this.omn;
    }

    public final String oo0() {
        return this.mn0;
    }

    public final void ooo() {
        try {
            com.thinkup.core.common.ooo.no.o(this.n0);
            com.thinkup.core.common.ooo.no.o0n(this.n0);
        } catch (Exception unused) {
        }
        if (m00()) {
            String strO0 = com.thinkup.core.common.ooo.no.o0(this.n0);
            Log.i(mo.o0n, "********************************** " + com.thinkup.core.common.ooo.o00.o() + " *************************************");
            Log.i(mo.o0n, "GAID(ADID): " + com.thinkup.core.common.ooo.no.oo0(this.n0) + " , AndroidID: " + strO0 + ", OAID: " + com.thinkup.core.common.ooo.no.m0o());
            StringBuilder sb = new StringBuilder("********************************** ");
            sb.append(com.thinkup.core.common.ooo.o00.o());
            sb.append(" *************************************");
            Log.i(mo.o0n, sb.toString());
            if (TextUtils.isEmpty(strO0)) {
                return;
            }
            Log.i(mo.o0n, "You can use \"TUSDK.setDebuggerConfig(context, \"" + strO0 + "\",new TUDebuggerConfig.Builder(the NetworkFirmId you want to test).build());\" to open the debugger mode.");
        }
    }

    private void mm(Context context) {
        o(context, false);
    }

    private void mo(Context context) {
        long jCurrentTimeMillis = this.oo;
        try {
            String strN = m00.n(m().n0, oo0.m.o, m().o00() + "playRecord", "");
            if (!TextUtils.isEmpty(strN)) {
                JSONObject jSONObject = new JSONObject(strN);
                long jOptLong = jSONObject.optLong("start_time");
                long jOptLong2 = jSONObject.optLong("end_time");
                String strOptString = jSONObject.optString(om.n);
                int iOptInt = jSONObject.optInt(om.o0);
                if (jCurrentTimeMillis != 0) {
                    com.thinkup.core.common.oo0.oo.o(iOptInt == 1 ? 4 : 2, jOptLong, jOptLong2, strOptString);
                } else {
                    jCurrentTimeMillis = jOptLong;
                }
                m00.m(m().n0, oo0.m.o, m().o00() + "playRecord", "");
            }
        } catch (Exception unused) {
            m00.m(m().n0, oo0.m.o, m().o00() + "playRecord", "");
        }
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = m00.m(context, oo0.m.o, oo0.o.oom, 0L);
        }
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        m.n().o(new om(jCurrentTimeMillis));
    }

    private String om0(String str) {
        synchronized (this.om0) {
            try {
                String strOptString = this.oon.optString(str);
                if (!TextUtils.isEmpty(strOptString)) {
                    return strOptString;
                }
                String strOn0 = on0();
                String string = "";
                if (TextUtils.isEmpty(strOn0)) {
                    strOn0 = com.thinkup.core.common.ooo.no.o0(this.n0) + com.thinkup.core.common.ooo.no.om();
                    StringBuilder sb = new StringBuilder();
                    sb.append(new Random().nextInt(DefaultEncoderProfilesProvider.DEFAULT_VIDEO_BITRATE_FHD));
                    string = sb.toString();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strO = com.thinkup.core.common.ooo.nn.o(strOn0 + str + string + jCurrentTimeMillis);
                try {
                    this.oon.put(str, strO);
                } catch (Exception unused) {
                }
                m00.m(this.n0, oo0.m.o, oo0.o.ooo, this.oon.toString());
                if (!TextUtils.isEmpty(on0())) {
                    string = null;
                }
                com.thinkup.core.common.oo0.oo.o(str, "2", string, String.valueOf(jCurrentTimeMillis));
                return strO;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void omm(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e(mo.o0n, "AdSourceId is empty");
            return;
        }
        try {
            if (Long.parseLong(str) == 0) {
                Log.e(mo.o0n, "AdSourceId can't set 0");
            }
        } catch (Exception unused) {
            Log.e(mo.o0n, "AdSourceId '" + str + "' is not compliant");
        }
    }

    private static boolean omo(String str) {
        String strO = com.thinkup.core.common.ooo.o00.o();
        boolean z = !TextUtils.isEmpty(str) && str.startsWith(strO);
        if (z) {
            Log.i(mo.o0n, "Adapter Version: VERIFIED");
            return z;
        }
        Log.e(mo.o0n, String.format("Adapter Version: The current Adapter version(%s) does not apply to the SDK version(%s).", str, strO));
        return z;
    }

    public final long m0() {
        return this.m0o;
    }

    public final void mn(String str) {
        this.on0 = str;
        m00.m(this.n0, oo0.m.on, oo0.o.on0, str);
    }

    public final void n0(String str) {
        m00.m(this.n0, oo0.m.o, oo0.o.oon, str);
        this.omm = str;
    }

    public final List<String> no(String str) {
        return this.mnn.get(str);
    }

    public final boolean o() {
        return this.mom;
    }

    public final String o0() {
        return this.o0o;
    }

    public final void o0n(String str) {
        if (m00()) {
            Log.i(mo.o0n, "setBundleName: ".concat(String.valueOf(str)));
        }
        this.nn0 = str;
    }

    public final String[] om() {
        synchronized (this.ooo) {
            Set<String> setKeySet = this.ooo.keySet();
            int size = setKeySet.size();
            if (size <= 0) {
                return null;
            }
            String[] strArr = new String[size];
            setKeySet.toArray(strArr);
            return strArr;
        }
    }

    public final Context on() {
        return this.n0;
    }

    public final int oo() {
        return this.n0n;
    }

    public final void oo0(String str) {
        if (TextUtils.isEmpty(str) || this.o0om.isEmpty()) {
            return;
        }
        this.o0om.remove(str);
    }

    public final void oon() {
        if (this.o0) {
            oo(this.n0);
        } else {
            Log.e(mo.o0n, "Please exec TUSDK.init before TUSDK.start");
        }
    }

    private boolean m0(Context context) {
        String strO0 = com.thinkup.core.common.ooo.no.o0(context);
        if (!TextUtils.isEmpty(strO0) && strO0.equals(this.n00)) {
            return true;
        }
        String strOm = com.thinkup.core.common.ooo.no.om();
        if (!TextUtils.isEmpty(strOm) && strOm.equals(this.n00)) {
            return true;
        }
        o0m o0mVarN = m().n();
        return o0mVarN != null && o0mVarN.checkDebuggerDevice(context, this.n00);
    }

    private static Object o(Class<?> cls, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Constructor declaredConstructor = Class.forName(str).asSubclass(cls).getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(null);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return null;
    }

    public final void mm(String str) {
        this.omn = str;
        m00.m(this.n0, oo0.m.on, oo0.o.omn, str);
    }

    public final List<String> nm(String str) {
        return this.mnn.get(str + "_network_firm");
    }

    public final List<String> nn(String str) {
        return this.mnn.get(str + "_network_firm_a_s");
    }

    public final Map<String, Object> o0(String str) {
        HashMap map = new HashMap();
        Map<String, Object> map2 = this.o0n.get(str);
        ConcurrentHashMap<String, Object> concurrentHashMap = this.o0m;
        if (concurrentHashMap != null) {
            com.thinkup.core.common.ooo.mm.o(map, concurrentHashMap);
        }
        if (map2 != null) {
            com.thinkup.core.common.ooo.mm.o(map, map2);
        }
        map.remove("channel");
        map.remove("sub_channel");
        Object obj = this.o0m.get("channel");
        Object obj2 = this.o0m.get("sub_channel");
        if (obj != null) {
            map.put("channel", obj);
        }
        if (obj2 != null) {
            map.put("sub_channel", obj2);
        }
        return map;
    }

    public final String on(String str) {
        String strOptString;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        synchronized (this.om0) {
            strOptString = this.oon.optString(str);
        }
        return TextUtils.isEmpty(strOptString) ? om0(str) : strOptString;
    }

    public final void oo(String str) {
        this.m0n = str;
        this.o0m.put("channel", str);
    }

    public final boolean oom() {
        Context context = this.n0;
        if (context != null) {
            if (this.o00o == -1) {
                this.o00o = m00.m(context, oo0.m.o, oo0.o.moo, 0L);
            }
            if (this.o00o != 0 && System.currentTimeMillis() - this.o00o > 86400000) {
                return true;
            }
        }
        return false;
    }

    private static void mn(Context context) {
        com.thinkup.core.common.om.n.o().o(context);
    }

    private void n0(Context context) {
        long jM = m00.m(context, oo0.m.o, oo0.o.omo, 0L);
        this.m0o = jM;
        if (jM == 0) {
            long j = this.nnm;
            this.m0o = j;
            m00.o(context, oo0.m.o, oo0.o.omo, j);
        }
        this.m0m = ((o(this.nnm) - o(this.m0o)) / 86400000) + 1;
    }

    public final List<String> o00(String str) {
        return this.mnn.get(str + "_network_firm_f_s");
    }

    public final ITUAdFilter o0o(String str) {
        ConcurrentHashMap<String, ITUAdFilter> concurrentHashMap;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = this.nom) == null) {
            return null;
        }
        return concurrentHashMap.get(str);
    }

    private synchronized void oo(Context context) {
        if (context == null) {
            return;
        }
        this.n0 = context.getApplicationContext();
        if (!TextUtils.isEmpty(this.no) && !TextUtils.isEmpty(this.nm)) {
            if (this.mom) {
                return;
            }
            this.mom = true;
            try {
                Context applicationContext = context.getApplicationContext();
                this.no0 = com.thinkup.core.common.ooo.o0o.o();
                try {
                    BroadcastReceiver broadcastReceiver = this.omo;
                    if (broadcastReceiver != null) {
                        this.n0.unregisterReceiver(broadcastReceiver);
                        no.o(this.n0).o(this.omo);
                    }
                    this.omo = null;
                } catch (Throwable unused) {
                }
                try {
                    this.omo = new AnonymousClass3();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    intentFilter.addAction(mo.om0);
                    this.n0.registerReceiver(this.omo, intentFilter);
                    no.o(this.n0).o(this.omo, intentFilter);
                } catch (Throwable unused2) {
                }
                o(new Runnable() { // from class: com.thinkup.core.common.n.o0n.12
                    final /* synthetic */ Context m;
                    final /* synthetic */ Context o;

                    public AnonymousClass12(Context applicationContext2, Context context2) {
                        context = applicationContext2;
                        context = context2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            o0n.this.mnm();
                            com.thinkup.core.common.oo0.o0.o().o(context);
                            o0n o0nVar = o0n.this;
                            o0nVar.o(context, o0nVar.no, 0);
                            o0n.m(o0n.this, context);
                            mm.o(context).o();
                            com.thinkup.core.common.o.nn.o().m();
                            com.thinkup.core.common.mo.n.o().o(context);
                            com.thinkup.core.common.res.o0.o(o0n.this.on()).m();
                            com.thinkup.core.common.res.o0.o(o0n.this.on());
                            com.thinkup.core.common.res.o0.n();
                            com.thinkup.core.common.o.om.o();
                            ono.o().o(o0n.this.on());
                            com.thinkup.core.common.ooo.on.o().o(o0n.this.on());
                        } catch (Exception unused3) {
                        }
                    }
                });
                o(new Runnable() { // from class: com.thinkup.core.common.n.o0n.13
                    final /* synthetic */ Context o;

                    public AnonymousClass13(Context applicationContext2) {
                        context = applicationContext2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        o0n.this.ooo();
                        o0n.o0(context);
                    }
                });
                o(new Runnable() { // from class: com.thinkup.core.common.n.o0n.14
                    public AnonymousClass14() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        com.thinkup.core.common.nn.o().o(o0n.this.n0);
                    }
                });
                m.n().o(new on(om0()));
                o(new Runnable() { // from class: com.thinkup.core.common.n.o0n.15
                    final /* synthetic */ Context m;
                    final /* synthetic */ Context o;

                    public AnonymousClass15(Context context2, Context applicationContext2) {
                        context = context2;
                        context = applicationContext2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        o0n.this.n();
                        if (o0n.this.ono != null) {
                            o0n.this.ono.initDeviceInfo(context);
                            o0n.this.ono.cleanExpiredInfo();
                        }
                        com.thinkup.core.o0.nm.o(context).o();
                        om0.o(context);
                        com.thinkup.core.common.o0.o().o(context);
                        if (TextUtils.isEmpty(o0n.this.n00)) {
                            return;
                        }
                        String strOo0 = com.thinkup.core.common.ooo.no.oo0(o0n.this.n0);
                        if (TextUtils.isEmpty(strOo0)) {
                            return;
                        }
                        o0n.this.m0(strOo0);
                    }
                });
                o(new Runnable() { // from class: com.thinkup.core.common.n.o0n.16
                    public AnonymousClass16() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        o0n o0nVar = o0n.this;
                        o0n.o(o0nVar, o0nVar.n0, o0n.this.o00);
                    }
                });
                String str = this.no;
                o(context2.getApplicationContext(), false);
                o(new AnonymousClass4(context2, str));
            } catch (Exception e) {
                Log.e("SDK.init", "init failed: " + e.getMessage());
            }
            o(new Runnable() { // from class: com.thinkup.core.common.n.o0n.17
                public AnonymousClass17() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    com.thinkup.core.common.oo0.o().m();
                }
            });
        }
    }

    public final void o0m(String str) {
        this.non = str;
    }

    public final TUCustomAdapterConfig m(String str) {
        if (this.oo0 == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.oo0.get(str);
    }

    private void m(String str, String str2) {
        this.no = str;
        this.nm = str2;
        m();
        o(new AnonymousClass1(str, str2));
    }

    public final void o(String str) {
        this.o0o = str;
    }

    public static /* synthetic */ boolean ooo(String str) {
        String strO = com.thinkup.core.common.ooo.o00.o();
        boolean z = !TextUtils.isEmpty(str) && str.startsWith(strO);
        if (z) {
            Log.i(mo.o0n, "Adapter Version: VERIFIED");
            return z;
        }
        Log.e(mo.o0n, String.format("Adapter Version: The current Adapter version(%s) does not apply to the SDK version(%s).", str, strO));
        return z;
    }

    public final synchronized void o(String str, TUCustomAdapterConfig tUCustomAdapterConfig) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (this.oo0 == null) {
                this.oo0 = new ConcurrentHashMap<>();
            }
            if (tUCustomAdapterConfig == null) {
                this.oo0.remove(str);
            } else {
                this.oo0.put(str, tUCustomAdapterConfig);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void om(String str) {
        this.mo0 = str;
        this.o0m.put("sub_channel", str);
    }

    private void on(Context context) {
        try {
            int i = AdxTUInitManager.f15108oOooOoOooO;
            Object objInvoke = null;
            try {
                objInvoke = AdxTUInitManager.class.getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
            } catch (Throwable unused) {
                Log.e(mo.o0n, "Cannot instantiate " + AdxTUInitManager.class.getName() + ", please check if SDK is imported");
            }
            if (objInvoke == null || !(objInvoke instanceof TUInitMediation)) {
                return;
            }
            HashMap map = new HashMap(1);
            map.put(TUAdConst.KEY.INIT_ADX_RES_VALID, Boolean.TRUE);
            ((TUInitMediation) objInvoke).initSDK(context, map, new AnonymousClass2());
        } catch (Throwable unused2) {
        }
    }

    public final void m0(String str) {
        if (TextUtils.isEmpty(this.n00)) {
            return;
        }
        if (TextUtils.equals(str, this.n00)) {
            this.n0m = true;
        }
        if (this.n0m && m00()) {
            Log.i("SDK.init", "Update Setting Debugger's device success.");
        }
    }

    private static void om(Context context) {
        if (m().n("ua")) {
            return;
        }
        try {
            if (oom.o(context).m()) {
                String strMo = com.thinkup.core.common.ooo.no.mo();
                String strN = m00.n(context, oo0.m.o, oo0.o.o0n, "");
                if (TextUtils.isEmpty(strMo) || !Build.VERSION.RELEASE.equals(strN)) {
                    com.thinkup.core.common.ooo.no.o0m(context);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void m(int i) {
        this.m0 = i;
    }

    private void m(Context context, String str) {
        o(context.getApplicationContext(), false);
        o(new AnonymousClass4(context, str));
    }

    public static boolean o0(Context context, List<String> list) {
        boolean z = true;
        if (list == null || list.size() == 0) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                String str = list.get(i);
                if (TextUtils.isEmpty(applicationInfo.metaData.getString(str))) {
                    sb.append(", \"");
                    sb.append(str);
                    sb.append("\"");
                    z = false;
                }
            }
            if (sb.length() > 2) {
                sb.delete(0, 2);
            }
            z2 = z;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (z2) {
            Log.i(mo.o0n, "meta-data: VERIFIED");
        } else {
            Log.e(mo.o0n, "meta-data: Missing " + sb.toString() + " declare in AndroidManifest");
        }
        return z2;
    }

    public final boolean n(String str) {
        boolean zContainsKey;
        synchronized (this.ooo) {
            zContainsKey = this.ooo.containsKey(str);
        }
        return zContainsKey;
    }

    public final void m(Context context) {
        if (m00()) {
            com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.n.o0n.5
                final /* synthetic */ Context o;

                public AnonymousClass5(Context context2) {
                    context = context2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Object objInvoke;
                    AnonymousClass5 anonymousClass5 = this;
                    try {
                        ArrayList arrayList = new ArrayList();
                        Enumeration<String> enumerationEntries = new DexFile(context.getPackageCodePath()).entries();
                        while (enumerationEntries.hasMoreElements()) {
                            String strNextElement = enumerationEntries.nextElement();
                            if (strNextElement.contains("com.thinkup.network") && strNextElement.contains("InitManager") && !strNextElement.contains("$")) {
                                arrayList.add(strNextElement);
                            }
                        }
                        Log.i(mo.o0n, "********************************** Network Integration Status *************************************");
                        if (arrayList.size() != 0) {
                            Log.i(mo.o0n, "----------------------------------------");
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            try {
                                Class<?> cls = Class.forName((String) it.next());
                                objInvoke = null;
                                try {
                                    objInvoke = cls.getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                                } catch (Throwable unused) {
                                    Log.e(mo.o0n, "Cannot instantiate " + cls.getName() + ", please check if a third-party SDK is imported");
                                    Log.i(mo.o0n, "----------------------------------------");
                                }
                            } catch (Throwable unused2) {
                            }
                            if (objInvoke != null && (objInvoke instanceof TUInitMediation)) {
                                TUInitMediation tUInitMediation = (TUInitMediation) objInvoke;
                                String networkName = tUInitMediation.getNetworkName();
                                if (!TextUtils.isEmpty(networkName)) {
                                    String networkVersion = tUInitMediation.getNetworkVersion();
                                    if (TextUtils.isEmpty(networkVersion)) {
                                        Log.i(mo.o0n, "NetworkName: ".concat(String.valueOf(networkName)));
                                    } else {
                                        Log.i(mo.o0n, "NetworkName: " + networkName + "  (v" + networkVersion + ")");
                                    }
                                    boolean zMo = o0n.mo(tUInitMediation.getNetworkSDKClass());
                                    boolean zM = o0n.m(tUInitMediation.getPluginClassStatus());
                                    boolean zO = o0n.o(context, (List<String>) tUInitMediation.getActivityStatus());
                                    boolean zM2 = o0n.m(context, (List<String>) tUInitMediation.getServiceStatus());
                                    boolean zN = o0n.n(context, (List<String>) tUInitMediation.getProviderStatus());
                                    boolean zO0 = o0n.o0(context, (List<String>) tUInitMediation.getMetaValutStatus());
                                    boolean zOo = o0n.oo(context, tUInitMediation.getPermissionStatus());
                                    String strO = o0n.this.o(context, tUInitMediation.getResourceStatus(), tUInitMediation.getDevBundleName());
                                    boolean zIsEmpty = TextUtils.isEmpty(strO);
                                    if (zIsEmpty) {
                                        Log.i(mo.o0n, "Resource: VERIFIED");
                                    } else {
                                        Log.e(mo.o0n, "Resource: The " + strO + " resources are missing. If shrinkResources is enabled, the " + strO + " resources must be added to the whitelist (keep.xml)");
                                    }
                                    boolean zOoo = tUInitMediation.needCheckAdapterVersion() ? o0n.ooo(tUInitMediation.getAdapterVersion()) : true;
                                    if (zMo && zM && zO && zM2 && zN && zO0 && zOo && zIsEmpty && zOoo) {
                                        Log.i(mo.o0n, "Status: Success");
                                    } else {
                                        Log.e(mo.o0n, "Status: Fail");
                                    }
                                    Log.i(mo.o0n, "----------------------------------------");
                                }
                            }
                            anonymousClass5 = this;
                        }
                        Log.i(mo.o0n, "********************************** Network Integration Status *************************************");
                    } catch (Exception unused3) {
                    }
                }
            }, 2);
        }
    }

    public static boolean n(Context context, List<String> list) {
        PackageInfo packageInfo;
        boolean z = true;
        if (list == null) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 8);
        } catch (Throwable th) {
            sb.append(", error: ");
            sb.append(th.getMessage());
            packageInfo = null;
            z = false;
        }
        if (packageInfo == null) {
            return false;
        }
        ProviderInfo[] providerInfoArr = packageInfo.providers;
        for (String str : list) {
            int length = providerInfoArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (TextUtils.equals(providerInfoArr[i].name, str)) {
                        break;
                    }
                    i++;
                } else {
                    sb.append(", ");
                    sb.append(str);
                    z = false;
                    break;
                }
            }
        }
        if (sb.length() > 2) {
            sb.delete(0, 2);
        }
        if (z) {
            Log.i(mo.o0n, "Providers : VERIFIED");
        } else {
            Log.e(mo.o0n, "Providers : Missing " + sb.toString() + " declare in AndroidManifest");
        }
        return z;
    }

    private void om(boolean z) {
        this.no0 = z;
    }

    public final void o(int i) {
        if (i == 2) {
            this.n0n = 2;
        } else {
            this.n0n = 1;
        }
    }

    public static boolean m(Map<String, Boolean> map) {
        boolean z = true;
        if (map == null) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : map.keySet()) {
            if (!map.get(str).booleanValue()) {
                sb.append(", ");
                sb.append(str);
                z = false;
            }
        }
        if (sb.length() > 2) {
            sb.delete(0, 2);
        }
        if (z) {
            Log.i(mo.o0n, "Dependence Plugin: VERIFIED");
            return z;
        }
        Log.e(mo.o0n, "Dependence Plugin: Missing ".concat(String.valueOf(sb)));
        return z;
    }

    public final void o(String... strArr) {
        synchronized (this.ooo) {
            try {
                if (strArr != null) {
                    for (String str : strArr) {
                        this.ooo.put(str, Boolean.TRUE);
                    }
                } else {
                    this.ooo.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean mo(String str) {
        try {
            Class.forName(str);
            Log.i(mo.o0n, "SDK: VERIFIED");
            return true;
        } catch (Throwable unused) {
            Log.i(mo.o0n, "SDK: NOT VERIFIED");
            return false;
        }
    }

    public final void o(Context context) {
        if (context == null) {
            Log.w("SDK.init", "TUSDK.setContext() is null!");
        } else {
            this.n0 = context;
        }
    }

    public final void o(Map<String, Object> map) {
        String string;
        String string2 = "";
        if (map != null && map.containsKey("channel")) {
            Object obj = map.get("channel");
            if (obj == null) {
                string = "";
            } else {
                string = obj.toString();
            }
            this.m0n = string;
            if (!com.thinkup.core.common.ooo.o00.o(string)) {
                this.m0n = null;
                map.remove("channel");
            }
        }
        if (map != null && map.containsKey("sub_channel")) {
            Object obj2 = map.get("sub_channel");
            if (obj2 != null) {
                string2 = obj2.toString();
            }
            this.mo0 = string2;
            if (!com.thinkup.core.common.ooo.o00.m(string2)) {
                this.mo0 = null;
                map.remove("sub_channel");
            }
        }
        this.o0m.clear();
        if (map != null) {
            com.thinkup.core.common.ooo.mm.o(this.o0m, map);
        }
        if (!TextUtils.isEmpty(this.m0n)) {
            this.o0m.put("channel", this.m0n);
        }
        if (TextUtils.isEmpty(this.mo0)) {
            return;
        }
        this.o0m.put("sub_channel", this.mo0);
    }

    public static boolean m(Context context, List<String> list) {
        boolean z = true;
        if (list == null) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        PackageManager packageManager = context.getPackageManager();
        for (String str : list) {
            try {
            } catch (Throwable th) {
                sb.append(", error: ");
                sb.append(th.getMessage());
            }
            if (packageManager.queryIntentServices(new Intent(context, Class.forName(str)), 131072).size() <= 0) {
                sb.append(", ");
                sb.append(str);
                z = false;
            }
        }
        if (sb.length() > 2) {
            sb.delete(0, 2);
        }
        if (z) {
            Log.i(mo.o0n, "Services : VERIFIED");
        } else {
            Log.e(mo.o0n, "Services : Missing " + sb.toString() + " declare in AndroidManifest");
        }
        return z;
    }

    public static void n(Runnable runnable) {
        com.thinkup.core.common.ooo.m.m.o().m(runnable, 2);
    }

    public final void o0(Runnable runnable) {
        this.nn.removeCallbacks(runnable);
    }

    public final void o0(String str, List<String> list) {
        if (m00()) {
            Log.i(mo.o0n, String.format("setForbidShowNetworkFirmIdList, placementId=%s, ForbidShowList=%s", str, list));
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mnn.remove(str + "_network_firm_a_s");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        if (arrayList.size() == 0) {
            this.mnn.remove(str + "_network_firm_f_s");
            return;
        }
        this.mnn.put(str + "_network_firm_f_s", arrayList);
    }

    public final void n(int i) {
        this.o00m = i;
    }

    public final void n(boolean z) {
        this.moo = z;
    }

    public final void n(String str, List<String> list) {
        if (m00()) {
            Log.i(mo.o0n, String.format("setAllowedShowNetworkFimIdList, placementId=%s, allowShowList=%s", str, list));
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mnn.remove(str + "_network_firm_f_s");
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        if (arrayList.size() == 0) {
            this.mnn.remove(str + "_network_firm_a_s");
            return;
        }
        this.mnn.put(str + "_network_firm_a_s", arrayList);
    }

    private boolean m(Context context, List<String> list, String str) {
        String strO = o(context, list, str);
        boolean zIsEmpty = TextUtils.isEmpty(strO);
        if (zIsEmpty) {
            Log.i(mo.o0n, "Resource: VERIFIED");
            return zIsEmpty;
        }
        Log.e(mo.o0n, "Resource: The " + strO + " resources are missing. If shrinkResources is enabled, the " + strO + " resources must be added to the whitelist (keep.xml)");
        return zIsEmpty;
    }

    public static boolean oo(Context context, List<String> list) {
        int size;
        boolean z = true;
        if (list == null || (size = list.size()) == 0) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null) {
                for (int i = 0; i < size; i++) {
                    String str = list.get(i);
                    int length = strArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (TextUtils.equals(str, strArr[i2])) {
                                break;
                            }
                            i2++;
                        } else {
                            if (sb.length() == 0) {
                                sb.append(str);
                            } else {
                                sb.append(", ");
                                sb.append(str);
                            }
                            z = false;
                        }
                    }
                }
                z2 = z;
            } else {
                for (int i3 = 0; i3 < size; i3++) {
                    String str2 = list.get(i3);
                    if (i3 == 0) {
                        sb.append(str2);
                    } else {
                        sb.append(", ");
                        sb.append(str2);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (z2) {
            Log.i(mo.o0n, "Permission: VERIFIED");
        } else {
            Log.e(mo.o0n, "Permission: Missing " + sb.toString() + " declare in AndroidManifest");
        }
        return z2;
    }

    public final void m(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.nn.post(runnable);
        }
    }

    public final void o0(boolean z) {
        this.noo = z;
    }

    public final void o(String str, Map<String, Object> map) {
        if (map != null) {
            this.o0n.put(str, map);
        }
    }

    public final long o0(int i) {
        if (i != 1 && i != 4 && i != 5) {
            return 26214400L;
        }
        com.thinkup.core.o0.o0.o(this.n0);
        return com.thinkup.core.o0.o0.m() * 1024;
    }

    public static /* synthetic */ void o0(Context context) {
        if (m().n("ua")) {
            return;
        }
        try {
            if (oom.o(context).m()) {
                String strMo = com.thinkup.core.common.ooo.no.mo();
                String strN = m00.n(context, oo0.m.o, oo0.o.o0n, "");
                if (TextUtils.isEmpty(strMo) || !Build.VERSION.RELEASE.equals(strN)) {
                    com.thinkup.core.common.ooo.no.o0m(context);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void o(List<String> list) {
        try {
            this.mnm = list;
            if (list != null && !list.isEmpty()) {
                this.mno = new JSONArray((Collection) list);
            } else {
                this.mno = null;
            }
        } catch (Exception unused) {
        }
    }

    public static void m(Runnable runnable, long j) {
        com.thinkup.core.common.ooo.m.m.o().o(runnable, j);
    }

    public static void n(Context context) {
        m().oo(context);
        com.thinkup.core.common.m.m.o().oo();
    }

    public final void m(boolean z) {
        this.m00 = z;
    }

    public static /* synthetic */ void n(o0n o0nVar) {
        if (o0nVar.o00o == -1) {
            long jM = m00.m(o0nVar.n0, oo0.m.o, oo0.o.moo, 0L);
            o0nVar.o00o = jM;
            if (jM == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                o0nVar.o00o = jCurrentTimeMillis;
                m00.o(o0nVar.n0, oo0.m.o, oo0.o.moo, jCurrentTimeMillis);
            }
        }
    }

    public final void m(String str, List<String> list) {
        if (m00()) {
            Log.i(mo.o0n, String.format("setFilterNetworkFirmIdList, placementId=%s, networkFilmIdList=%s", str, list));
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (list == null) {
            this.mnn.remove(str + "_network_firm");
            return;
        }
        this.mnn.put(str + "_network_firm", list);
    }

    public final synchronized void o(Location location) {
        this.mmn = location;
    }

    public final synchronized void o(boolean z) {
        try {
            this.mn0 = z ? "1" : "2";
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void o(Context context, String str, String str2, TUNetworkConfig tUNetworkConfig) {
        try {
            if (this.o0) {
                return;
            }
            this.o0 = true;
            this.n0 = context.getApplicationContext();
            if (context instanceof Activity) {
                o((Activity) context);
            }
            this.o00 = tUNetworkConfig;
            try {
                this.nnm = System.currentTimeMillis();
                this.oo = 0L;
                com.thinkup.core.o.o.o(context.getApplicationContext()).o();
                o(this.n0);
                this.no = str;
                this.nm = str2;
                m();
                o(new AnonymousClass1(str, str2));
                m.n().o((Application) this.n0);
            } catch (Throwable unused) {
            }
            o(new Runnable() { // from class: com.thinkup.core.common.n.o0n.11
                final /* synthetic */ Context o;

                public AnonymousClass11(Context context2) {
                    context = context2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o0n.m(o0n.this);
                    o0n o0nVar = o0n.this;
                    o0n.o(o0nVar, o0nVar.n0);
                    com.thinkup.core.common.o.mo.o(context).o();
                    com.thinkup.core.common.o0m.m mVarO = com.thinkup.core.common.o0m.m.o();
                    Context context2 = context;
                    String[] strArr = {oo0.m.o, oo0.m.n, oo0.m.o0, oo0.m.om, oo0.m.m0, oo0.m.mo, oo0.m.mm, oo0.m.mn, oo0.m.n0, oo0.m.no, oo0.m.nm, oo0.m.nn, oo0.m.o00, "thinkup_app_pl_cl_retry"};
                    for (int i = 0; i < 14; i++) {
                        com.thinkup.core.common.o0m.o oVarM = mVarO.m(context2, strArr[i]);
                        if (oVarM instanceof com.thinkup.core.common.o0m.m.oo) {
                            ((com.thinkup.core.common.o0m.m.oo) oVarM).n();
                        }
                    }
                    o0n.n(o0n.this);
                }
            });
            oo(context2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void m(List<String> list) {
        if (m00()) {
            Log.i(mo.o0n, String.format("setForbidNetworkFirmIdList, ForbidList=%s", list));
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList.size() == 0) {
            this.mnn.remove("forbid_network_firm_list");
        } else {
            this.mnn.put("forbid_network_firm_list", arrayList);
        }
    }

    public final void oo(boolean z) {
        this.nno = z;
        try {
            synchronized (this.o0oo) {
                try {
                    if (!this.o0oo.isEmpty()) {
                        for (n0 n0Var : this.o0oo) {
                            if (n0Var != null) {
                                n0Var.o(z);
                            }
                        }
                    }
                } finally {
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void m(n0 n0Var) {
        if (n0Var != null) {
            try {
                synchronized (this.o0oo) {
                    this.o0oo.remove(n0Var);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static /* synthetic */ void m(o0n o0nVar) {
        boolean zExists = false;
        if (o0nVar.n0 != null) {
            try {
                zExists = new File(o0nVar.n0.getExternalFilesDir(null), o0nVar.onm).exists();
                if (!zExists) {
                    zExists = new File(o0nVar.n0.getFilesDir(), o0nVar.onm).exists();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        o0nVar.onn = zExists;
    }

    public static /* synthetic */ void m(o0n o0nVar, Context context) {
        long jCurrentTimeMillis = o0nVar.oo;
        try {
            String strN = m00.n(m().n0, oo0.m.o, m().o00() + "playRecord", "");
            if (!TextUtils.isEmpty(strN)) {
                JSONObject jSONObject = new JSONObject(strN);
                long jOptLong = jSONObject.optLong("start_time");
                long jOptLong2 = jSONObject.optLong("end_time");
                String strOptString = jSONObject.optString(om.n);
                int iOptInt = jSONObject.optInt(om.o0);
                if (jCurrentTimeMillis != 0) {
                    com.thinkup.core.common.oo0.oo.o(iOptInt == 1 ? 4 : 2, jOptLong, jOptLong2, strOptString);
                } else {
                    jCurrentTimeMillis = jOptLong;
                }
                m00.m(m().n0, oo0.m.o, m().o00() + "playRecord", "");
            }
        } catch (Exception unused) {
            m00.m(m().n0, oo0.m.o, m().o00() + "playRecord", "");
        }
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = m00.m(context, oo0.m.o, oo0.o.oom, 0L);
        }
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        m.n().o(new om(jCurrentTimeMillis));
    }

    public static void o(Runnable runnable) {
        com.thinkup.core.common.ooo.m.m.o().m(runnable, 7);
    }

    public final void o(Context context, String str, TUDebuggerConfig tUDebuggerConfig) {
        o0m o0mVarN;
        if (context == null) {
            if (m00()) {
                Log.e("SDK.init", "setDebuggerConfig fail, because context is null.");
                return;
            }
            return;
        }
        if (m().n0 == null) {
            m().o(context.getApplicationContext());
        }
        this.n00 = str;
        this.n0o = tUDebuggerConfig;
        String strO0 = com.thinkup.core.common.ooo.no.o0(context);
        boolean z = true;
        if (TextUtils.isEmpty(strO0) || !strO0.equals(this.n00)) {
            String strOm = com.thinkup.core.common.ooo.no.om();
            if ((TextUtils.isEmpty(strOm) || !strOm.equals(this.n00)) && ((o0mVarN = m().n()) == null || !o0mVarN.checkDebuggerDevice(context, this.n00))) {
                z = false;
            }
        }
        this.n0m = z;
        if (TextUtils.isEmpty(this.n00)) {
            if (m00()) {
                Log.e("SDK.init", "Setting Debugger's device fail, because deviceId is empty.");
            }
            this.n0m = false;
        } else {
            if (this.n0m) {
                if (m00()) {
                    Log.i("SDK.init", "Setting Debugger's device success.");
                }
                if (this.n0o == null || !m00()) {
                    return;
                }
                Log.i("SDK.init", "Debugger config is in effect now.");
                return;
            }
            if (m00()) {
                Log.e("SDK.init", "The incoming device id does not match the current device id, and the debugger mode cannot take effect.");
            }
        }
    }

    public final synchronized long o(Context context, String str, int i) {
        try {
            com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(context).m(str);
            String strN = m00.n(context, oo0.m.o, oo0.o.oo0, "");
            String strN2 = m00.n(context, oo0.m.o, oo0.o.ooo, "");
            long jM = m00.m(context, oo0.m.o, oo0.o.oom, 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jM < 0) {
                jM = 0;
            }
            if (jCurrentTimeMillis - jM <= (i == 0 ? mVarM.nm0() : mVarM.mm0())) {
                mVarM.nm0();
                this.oom = strN;
                if (!TextUtils.isEmpty(strN2)) {
                    synchronized (this.om0) {
                        this.oon = new JSONObject(strN2);
                    }
                }
                return 0L;
            }
            mVarM.nm0();
            String strOn0 = on0();
            String strValueOf = "";
            if (TextUtils.isEmpty(strOn0)) {
                strOn0 = com.thinkup.core.common.ooo.no.o0(context) + com.thinkup.core.common.ooo.no.om();
                strValueOf = String.valueOf(new Random().nextInt(DefaultEncoderProfilesProvider.DEFAULT_VIDEO_BITRATE_FHD));
            }
            this.oom = com.thinkup.core.common.ooo.nn.o(strOn0 + str + strValueOf + jCurrentTimeMillis);
            synchronized (this.om0) {
                this.oon = new JSONObject();
            }
            m00.m(context, oo0.m.o, oo0.o.oo0, this.oom);
            m00.m(context, oo0.m.o, oo0.o.ooo, "");
            m00.o(context, oo0.m.o, oo0.o.oom, jCurrentTimeMillis);
            com.thinkup.core.common.oo0.oo.o((String) null, "1", strValueOf, String.valueOf(jCurrentTimeMillis));
            if (i == 0) {
                this.oo = jCurrentTimeMillis;
            }
            return jCurrentTimeMillis;
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    public static boolean o(Context context, List<String> list) {
        boolean z = true;
        if (list == null) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            try {
            } catch (Throwable th) {
                sb.append(", error: ");
                sb.append(th.getMessage());
            }
            if (context.getPackageManager().queryIntentActivities(new Intent(context, Class.forName(str)), 131072).size() <= 0) {
                sb.append(", ");
                sb.append(str);
                z = false;
            }
        }
        if (sb.length() > 2) {
            sb.delete(0, 2);
        }
        if (z) {
            Log.i(mo.o0n, "Activities : VERIFIED");
        } else {
            Log.e(mo.o0n, "Activities : Missing " + sb.toString() + " declare in AndroidManifest");
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00c2 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String o(android.content.Context r12, java.util.List<java.lang.String> r13, java.lang.String r14) {
        /*
            r11 = this;
            java.lang.String r0 = ""
            if (r13 == 0) goto Lc3
            int r1 = r13.size()
            if (r1 != 0) goto Lc
            goto Lc3
        Lc:
            r1 = 0
            int r2 = r13.size()     // Catch: java.lang.Throwable -> Lba
            r3 = 1
            r5 = r0
            r4 = r1
            r6 = r3
        L15:
            if (r4 >= r2) goto Lb8
            java.lang.Object r7 = r13.get(r4)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> Lb6
            boolean r8 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> Lbf
            if (r8 == 0) goto L3c
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbf
            r8.<init>()     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r9 = "_"
            java.lang.String[] r9 = r7.split(r9)     // Catch: java.lang.Throwable -> Lbf
            r9 = r9[r1]     // Catch: java.lang.Throwable -> Lbf
            r8.append(r9)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r9 = "_*"
            r8.append(r9)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r5 = r8.toString()     // Catch: java.lang.Throwable -> Lbf
        L3c:
            boolean r8 = android.text.TextUtils.isEmpty(r14)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r9 = "layout"
            if (r8 != 0) goto L4d
            android.content.res.Resources r8 = r12.getResources()     // Catch: java.lang.Throwable -> Lbf
            int r8 = r8.getIdentifier(r7, r9, r14)     // Catch: java.lang.Throwable -> Lbf
            goto L4e
        L4d:
            r8 = -1
        L4e:
            if (r8 > 0) goto L62
            java.lang.String r10 = r11.nn0     // Catch: java.lang.Throwable -> Lbf
            boolean r10 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Throwable -> Lbf
            if (r10 != 0) goto L62
            android.content.res.Resources r8 = r12.getResources()     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r10 = r11.nn0     // Catch: java.lang.Throwable -> Lbf
            int r8 = r8.getIdentifier(r7, r9, r10)     // Catch: java.lang.Throwable -> Lbf
        L62:
            if (r8 > 0) goto L70
            android.content.res.Resources r8 = r12.getResources()     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r10 = r12.getPackageName()     // Catch: java.lang.Throwable -> Lbf
            int r8 = r8.getIdentifier(r7, r9, r10)     // Catch: java.lang.Throwable -> Lbf
        L70:
            if (r8 > 0) goto L73
            goto Lbf
        L73:
            r7 = 0
            android.content.res.Resources r9 = r12.getResources()     // Catch: java.lang.Throwable -> L99
            android.content.res.XmlResourceParser r7 = r9.getLayout(r8)     // Catch: java.lang.Throwable -> L99
        L7c:
            int r8 = r7.next()     // Catch: java.lang.Throwable -> L99
            if (r8 == r3) goto La1
            r9 = 2
            if (r8 != r9) goto L7c
            java.lang.String r8 = "x"
            java.lang.String r9 = r7.getName()     // Catch: java.lang.Throwable -> L99
            boolean r8 = r8.equalsIgnoreCase(r9)     // Catch: java.lang.Throwable -> L99
            if (r8 == 0) goto L9b
            int r8 = r7.getAttributeCount()     // Catch: java.lang.Throwable -> L99
            if (r8 != 0) goto L7c
            r6 = r1
            goto La1
        L99:
            r8 = move-exception
            goto La5
        L9b:
            int r8 = r7.getAttributeCount()     // Catch: java.lang.Throwable -> L99
            if (r8 < 0) goto L7c
        La1:
            r7.close()     // Catch: java.lang.Throwable -> Lbf
            goto Lab
        La5:
            r8.printStackTrace()     // Catch: java.lang.Throwable -> Laf
            if (r7 == 0) goto Lab
            goto La1
        Lab:
            int r4 = r4 + 1
            goto L15
        Laf:
            r12 = move-exception
            if (r7 == 0) goto Lb5
            r7.close()     // Catch: java.lang.Throwable -> Lbf
        Lb5:
            throw r12     // Catch: java.lang.Throwable -> Lbf
        Lb6:
            r12 = move-exception
            goto Lbc
        Lb8:
            r1 = r6
            goto Lbf
        Lba:
            r12 = move-exception
            r5 = r0
        Lbc:
            r12.printStackTrace()
        Lbf:
            if (r1 == 0) goto Lc2
            return r0
        Lc2:
            return r5
        Lc3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.n.o0n.o(android.content.Context, java.util.List, java.lang.String):java.lang.String");
    }

    public final void o(Context context, boolean z) {
        AnonymousClass6 anonymousClass6 = new Runnable() { // from class: com.thinkup.core.common.n.o0n.6
            final /* synthetic */ Context o;

            public AnonymousClass6(Context context2) {
                context = context2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (com.thinkup.core.o0.o0.o(context).o(o0n.this.no)) {
                    com.thinkup.core.o0.o0.o(context).o(o0n.this.no, o0n.this.nm);
                }
                com.thinkup.core.o0.o0.o(context).m(o0n.this.no);
            }
        };
        if (z) {
            com.thinkup.core.common.ooo.m.m.o().m((Runnable) anonymousClass6, 2);
        } else {
            com.thinkup.core.common.ooo.m.m.o().n(anonymousClass6, 13);
        }
    }

    public final void o(Runnable runnable, long j) {
        if (j <= 0 && Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.nn.postDelayed(runnable, j);
        }
    }

    private static long o(long j) {
        Date date = new Date(j);
        return new Date(date.getYear(), date.getMonth(), date.getDate()).getTime();
    }

    public final void o(String str, List<String> list) {
        if (m00()) {
            Log.i(mo.o0n, String.format("setFilterAdSourceIdList, placementId=%s, adSourceIdList=%s", str, list));
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (list == null) {
            this.mnn.remove(str);
        } else {
            this.mnn.put(str, list);
        }
    }

    public final void o(int i, List<String> list) {
        if (m00()) {
            Log.i(mo.o0n, String.format("setForbidShowNetworkFirmIdList, risk=%s, ForbidList=%s", Integer.valueOf(i), list));
        }
        this.o00n = new Pair<>(Integer.valueOf(i), list);
        m0m();
    }

    public final void o(ITUDeviceRiskListener iTUDeviceRiskListener) {
        this.om = iTUDeviceRiskListener;
    }

    public final void o(com.thinkup.core.o0.m mVar) throws JSONException {
        if (mVar != null) {
            try {
                if (m00()) {
                    Log.e(mo.o0n, "notifyDeviceRisk:" + this.om);
                }
                if (this.om != null) {
                    JSONObject jSONObject = new JSONObject();
                    String strOn0 = on0();
                    if (!TextUtils.isEmpty(strOn0)) {
                        jSONObject.put("device_upid", strOn0);
                    }
                    String strOm = mVar.om();
                    if (!TextUtils.isEmpty(strOm)) {
                        jSONObject.put("device_risk_labels", strOm);
                    }
                    this.om.onDeviceRiskInfo(jSONObject);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean o(List<String> list, String str) {
        return list != null && list.contains(str);
    }

    public final void o(Context context, DeviceInfoCallback deviceInfoCallback) {
        if (!m00()) {
            String strConcat = "Before call \"TUSDK.testModeDeviceInfo()\", you must to call \"TUSDK.setNetworkLogDebug(true);\" first. ".concat("Note: The call to the \"TUSDK.testModeDeviceInfo()\" method must be removed after the test is completed!!!");
            Log.e(mo.o0n, strConcat);
            if (deviceInfoCallback != null) {
                deviceInfoCallback.deviceInfo(strConcat);
                return;
            }
            return;
        }
        Log.e(mo.o0n, "Note: The call to the \"TUSDK.testModeDeviceInfo()\" method must be removed after the test is completed!!!");
        if (!this.o0) {
            Log.e(mo.o0n, "You should init SDK first.");
            if (deviceInfoCallback != null) {
                deviceInfoCallback.deviceInfo("You should init SDK first.");
                return;
            }
            return;
        }
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.n.o0n.7
            final /* synthetic */ DeviceInfoCallback m;
            final /* synthetic */ Context o;

            public AnonymousClass7(Context context2, DeviceInfoCallback deviceInfoCallback2) {
                context = context2;
                deviceInfoCallback = deviceInfoCallback2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(context).m(o0n.m().o00());
                String strMn0 = mVarM != null ? mVarM.mn0() : "";
                boolean z = true;
                if (!TextUtils.isEmpty(strMn0)) {
                    try {
                        JSONObject jSONObject = new JSONObject(strMn0);
                        if (!jSONObject.isNull("a")) {
                            if (jSONObject.optInt("a") != 1) {
                                z = false;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    o0m o0mVarN = o0n.m().n();
                    if (o0mVarN != null) {
                        o0mVarN.fillTestDeviceData(jSONObject2, mVarM);
                    }
                    jSONObject2.put("GAID", com.thinkup.core.common.ooo.no.oo0(context));
                    jSONObject2.put("AndroidID", z ? com.thinkup.core.common.ooo.no.o0(context) : "");
                    jSONObject2.put("How to config TestMode", "Please visit the document center and learn more through: Integration(Basic) -> How To Test");
                    on0.o("testModeDeviceInfo", jSONObject2.toString());
                    DeviceInfoCallback deviceInfoCallback2 = deviceInfoCallback;
                    if (deviceInfoCallback2 != null) {
                        deviceInfoCallback2.deviceInfo(jSONObject2.toString());
                    }
                } catch (Throwable unused2) {
                }
            }
        }, 2);
    }

    public final void o(String str, String str2, String str3, Map<String, Object> map) {
        if (!this.o0) {
            Log.e("SDK.init", "SDK should be inited first!");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e("SDK.init", "Please put placementId!");
            return;
        }
        com.thinkup.core.common.om omVarO = com.thinkup.core.common.ooo.o().o(str, str3);
        if (omVarO == null) {
            Log.e("SDK.init", "The \"" + str + "\" object has not been created yet!");
            return;
        }
        boolean zOn = omVarO.on();
        com.thinkup.core.common.on.ono onoVar = new com.thinkup.core.common.on.ono();
        onoVar.o(map);
        onoVar.o(omVarO.mo());
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.n.o0n.8
            final /* synthetic */ com.thinkup.core.common.om m;
            final /* synthetic */ String n;
            final /* synthetic */ String o;
            final /* synthetic */ com.thinkup.core.common.on.o o0;
            final /* synthetic */ boolean om;
            final /* synthetic */ String on;
            final /* synthetic */ Map oo;

            public AnonymousClass8(String str4, com.thinkup.core.common.om omVarO2, String str22, com.thinkup.core.common.on.o oVar, Map map2, boolean zOn2, String str32) {
                str = str4;
                omVar = omVarO2;
                str = str22;
                oVar = oVar;
                map = map2;
                z = zOn2;
                str = str32;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.thinkup.core.o0.n0 n0VarO = com.thinkup.core.o0.nm.o(o0n.this.n0).o(str);
                String strM0 = omVar.m0();
                String strO0 = com.thinkup.core.common.ooo.o00.o0(str);
                com.thinkup.core.common.on.o oVar = oVar;
                if (oVar != null) {
                    com.thinkup.core.common.on.n0 n0VarNmm = oVar.mo().nmm();
                    n0VarNmm.mn(1);
                    n0VarNmm.m0o = strO0;
                    if (oon.o().o(n0VarO)) {
                        mo0.o(str, n0VarO, n0VarNmm);
                    }
                    com.thinkup.core.common.oo0.n.o(o0n.this.n0).o(16, n0VarNmm);
                    return;
                }
                if (TextUtils.isEmpty(strM0)) {
                    strM0 = "";
                }
                com.thinkup.core.common.on.n0 n0VarO2 = mo0.o(strM0, str, n0VarO, 0, 0, map, null, 0, omVar.mo());
                n0VarO2.mn(z ? 3 : 2);
                if (n0VarO == null) {
                    n0VarO2.mom(str);
                }
                n0VarO2.m0o = strO0;
                if (oon.o().o(n0VarO)) {
                    mo0.o(str, n0VarO, n0VarO2);
                }
                com.thinkup.core.common.oo0.n.o(o0n.this.n0).o(16, n0VarO2);
            }
        }, 2);
    }

    public final void o(Activity activity) {
        WeakReference<Activity> weakReference = this.on;
        if (weakReference == null || weakReference.get() == null) {
            this.on = new WeakReference<>(activity);
        }
    }

    private void o(Context context, TUNetworkConfig tUNetworkConfig) {
        if (tUNetworkConfig == null) {
            tUNetworkConfig = new TUNetworkConfig();
        }
        List<TUInitConfig> tUInitConfigList = tUNetworkConfig.getTUInitConfigList();
        if (tUInitConfigList == null) {
            tUInitConfigList = new ArrayList<>(2);
        }
        try {
            if (omm()) {
                tUInitConfigList.clear();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            tUInitConfigList = new ArrayList<>(2);
        }
        boolean z = false;
        TUInitConfig tUInitConfig = null;
        if (Build.VERSION.SDK_INT != 29 && !o(m().mo0(), "1")) {
            try {
                Constructor declaredConstructor = FacebookTUInitConfig.class.asSubclass(TUInitConfig.class).getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                TUInitConfig tUInitConfig2 = (TUInitConfig) declaredConstructor.newInstance(null);
                try {
                    tUInitConfigList.add(0, tUInitConfig2);
                } catch (Throwable unused) {
                }
                tUInitConfig = tUInitConfig2;
            } catch (Throwable unused2) {
            }
        }
        this.mon = tUInitConfigList.size() > 0;
        for (TUInitConfig tUInitConfig3 : tUInitConfigList) {
            if (tUInitConfig3 != null) {
                if (tUInitConfig != null && TextUtils.equals(tUInitConfig.getClass().getSimpleName(), tUInitConfig3.getClass().getSimpleName())) {
                    if (!z) {
                        z = true;
                    }
                }
                o(new AnonymousClass9(tUInitConfig3, context));
            }
        }
    }

    public final void o(String str, Map<String, Object> map, String... strArr) {
        com.thinkup.core.common.on.n0 n0Var;
        if (map == null || map.containsKey(TUInitMediation.KEY_LOCAL)) {
            return;
        }
        try {
            n0Var = (com.thinkup.core.common.on.n0) map.get(mo.oon.mo);
        } catch (Throwable unused) {
            n0Var = null;
        }
        map.remove(mo.oon.mo);
        String string = new JSONObject(map).toString();
        Log.e(mo.o0n, "Mismatched initialization parameters! server params: [" + str + "], " + string);
        m00.m(this.n0, oo0.m.m0, str, string);
        if (n0Var == null || strArr == null) {
            return;
        }
        try {
            com.thinkup.core.common.oo0.oo.o(n0Var, strArr[0], strArr.length > 1 ? strArr[1] : null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void o(String[] strArr, ITUAdFilter iTUAdFilter) {
        ConcurrentHashMap<String, ITUAdFilter> concurrentHashMap = this.nom;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        if (this.nom == null) {
            this.nom = new ConcurrentHashMap<>();
        }
        for (String str : strArr) {
            this.nom.put(str, iTUAdFilter);
        }
    }

    public final void o(TUUserDeviceInfo tUUserDeviceInfo) {
        this.nm0 = tUUserDeviceInfo;
    }

    public static void o(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            com.thinkup.core.o0.nm.o(context.getApplicationContext()).mo(str);
            com.thinkup.core.o0.o0.o(context.getApplicationContext()).n(str);
        } else {
            Log.e("SDK.init", "setPrePlacementStrategy failed: path is null or empty.");
        }
    }

    public static void o(TUSharedPlacementConfig tUSharedPlacementConfig) {
        oon.o().o(tUSharedPlacementConfig);
    }

    public final void o(n0 n0Var) {
        if (n0Var != null) {
            try {
                synchronized (this.o0oo) {
                    try {
                        if (!this.o0oo.contains(n0Var)) {
                            this.o0oo.add(n0Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void o(String str, TUAdFilter tUAdFilter) {
        if (TextUtils.isEmpty(str) || tUAdFilter == null) {
            return;
        }
        this.o0om.put(str, tUAdFilter);
    }

    public static void o(String str, String str2) {
        com.thinkup.core.common.oo0.oo.o("1", str, str2);
    }

    public final void o(Boolean bool) {
        if (bool != null) {
            synchronized (this.ooo) {
                try {
                    if (!bool.booleanValue()) {
                        this.ooo.put("sensor_deny", Boolean.TRUE);
                    } else {
                        this.ooo.remove("sensor_deny");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void o(o0n o0nVar, Context context) {
        try {
            int i = AdxTUInitManager.f15108oOooOoOooO;
            Object objInvoke = null;
            try {
                objInvoke = AdxTUInitManager.class.getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
            } catch (Throwable unused) {
                Log.e(mo.o0n, "Cannot instantiate " + AdxTUInitManager.class.getName() + ", please check if SDK is imported");
            }
            if (objInvoke == null || !(objInvoke instanceof TUInitMediation)) {
                return;
            }
            HashMap map = new HashMap(1);
            map.put(TUAdConst.KEY.INIT_ADX_RES_VALID, Boolean.TRUE);
            ((TUInitMediation) objInvoke).initSDK(context, map, o0nVar.new AnonymousClass2());
        } catch (Throwable unused2) {
        }
    }

    public static /* synthetic */ void o(o0n o0nVar, Context context, TUNetworkConfig tUNetworkConfig) {
        if (tUNetworkConfig == null) {
            tUNetworkConfig = new TUNetworkConfig();
        }
        List<TUInitConfig> tUInitConfigList = tUNetworkConfig.getTUInitConfigList();
        if (tUInitConfigList == null) {
            tUInitConfigList = new ArrayList<>(2);
        }
        try {
            if (o0nVar.omm()) {
                tUInitConfigList.clear();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            tUInitConfigList = new ArrayList<>(2);
        }
        boolean z = false;
        TUInitConfig tUInitConfig = null;
        if (Build.VERSION.SDK_INT != 29 && !o(m().mo0(), "1")) {
            try {
                Constructor declaredConstructor = FacebookTUInitConfig.class.asSubclass(TUInitConfig.class).getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                TUInitConfig tUInitConfig2 = (TUInitConfig) declaredConstructor.newInstance(null);
                try {
                    tUInitConfigList.add(0, tUInitConfig2);
                } catch (Throwable unused) {
                }
                tUInitConfig = tUInitConfig2;
            } catch (Throwable unused2) {
            }
        }
        o0nVar.mon = tUInitConfigList.size() > 0;
        for (TUInitConfig tUInitConfig3 : tUInitConfigList) {
            if (tUInitConfig3 != null) {
                if (tUInitConfig != null && TextUtils.equals(tUInitConfig.getClass().getSimpleName(), tUInitConfig3.getClass().getSimpleName())) {
                    if (!z) {
                        z = true;
                    }
                }
                o(o0nVar.new AnonymousClass9(tUInitConfig3, context));
            }
        }
    }
}
