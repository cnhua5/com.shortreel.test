package com.thinkup.network.admob;

import android.content.Context;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.n.mo;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public class AdMobTUInitManager extends TUInitMediation {
    private static final String m0 = "AdMobTUInitManager";
    private static volatile AdMobTUInitManager mm;
    long m;
    private boolean mn;
    long n;
    private boolean n0;
    Context o;
    long o0;
    String om;
    long oo;
    private int no = 0;
    private Map<String, Object> nm = new ConcurrentHashMap();
    volatile int on = 0;
    private boolean mo = false;

    /* renamed from: com.thinkup.network.admob.AdMobTUInitManager$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Map m;
        final /* synthetic */ MediationInitCallback o;

        public AnonymousClass1(MediationInitCallback mediationInitCallback, Map map) {
            mediationInitCallback = mediationInitCallback;
            map = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdMobTUInitManager adMobTUInitManager = AdMobTUInitManager.this;
            AdMobTUInitManager.o(adMobTUInitManager, mediationInitCallback, map, adMobTUInitManager.o);
        }
    }

    /* renamed from: com.thinkup.network.admob.AdMobTUInitManager$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Map m;
        final /* synthetic */ Map n;
        final /* synthetic */ Context o;
        final /* synthetic */ AdFormat o0;
        final /* synthetic */ TUBidRequestInfoListener oo;

        /* renamed from: com.thinkup.network.admob.AdMobTUInitManager$2$1 */
        public class AnonymousClass1 extends QueryInfoGenerationCallback {
            public AnonymousClass1() {
            }

            @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
            public final void onFailure(String str) {
                TUBidRequestInfoListener tUBidRequestInfoListener = tUBidRequestInfoListener;
                if (tUBidRequestInfoListener != null) {
                    tUBidRequestInfoListener.onFailed(str);
                }
            }

            @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
            public final void onSuccess(QueryInfo queryInfo) {
                String query = queryInfo != null ? queryInfo.getQuery() : "";
                if (TextUtils.isEmpty(query)) {
                    TUBidRequestInfoListener tUBidRequestInfoListener = tUBidRequestInfoListener;
                    if (tUBidRequestInfoListener != null) {
                        tUBidRequestInfoListener.onFailed("Admob QueryInfo is empty.");
                        return;
                    }
                    return;
                }
                AdMobTUInitManager adMobTUInitManager = AdMobTUInitManager.this;
                if (adMobTUInitManager.oo == 0) {
                    adMobTUInitManager.oo = System.currentTimeMillis();
                }
                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                AdmobBidRequestInfo admobBidRequestInfo = new AdmobBidRequestInfo(context, query, map, map, adFormat);
                TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
                if (tUBidRequestInfoListener2 != null) {
                    tUBidRequestInfoListener2.onSuccess(admobBidRequestInfo);
                }
                if (TUInitMediation.getIntFromMap(map, mo.oon.m0o, 1) == 2) {
                    AdMobTUInitManager adMobTUInitManager2 = AdMobTUInitManager.getInstance();
                    AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                    adMobTUInitManager2.initSDK(context, map, null);
                }
            }
        }

        public AnonymousClass2(Context context, Map map, Map map2, AdFormat adFormat, TUBidRequestInfoListener tUBidRequestInfoListener) {
            context = context;
            map = map;
            map = map2;
            adFormat = adFormat;
            tUBidRequestInfoListener = tUBidRequestInfoListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                QueryInfo.generate(context, adFormat, AdMobTUInitManager.this.o(context, map, map, adFormat, true).build(), new QueryInfoGenerationCallback() { // from class: com.thinkup.network.admob.AdMobTUInitManager.2.1
                    public AnonymousClass1() {
                    }

                    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
                    public final void onFailure(String str) {
                        TUBidRequestInfoListener tUBidRequestInfoListener = tUBidRequestInfoListener;
                        if (tUBidRequestInfoListener != null) {
                            tUBidRequestInfoListener.onFailed(str);
                        }
                    }

                    @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
                    public final void onSuccess(QueryInfo queryInfo) {
                        String query = queryInfo != null ? queryInfo.getQuery() : "";
                        if (TextUtils.isEmpty(query)) {
                            TUBidRequestInfoListener tUBidRequestInfoListener = tUBidRequestInfoListener;
                            if (tUBidRequestInfoListener != null) {
                                tUBidRequestInfoListener.onFailed("Admob QueryInfo is empty.");
                                return;
                            }
                            return;
                        }
                        AdMobTUInitManager adMobTUInitManager = AdMobTUInitManager.this;
                        if (adMobTUInitManager.oo == 0) {
                            adMobTUInitManager.oo = System.currentTimeMillis();
                        }
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        AdmobBidRequestInfo admobBidRequestInfo = new AdmobBidRequestInfo(context, query, map, map, adFormat);
                        TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
                        if (tUBidRequestInfoListener2 != null) {
                            tUBidRequestInfoListener2.onSuccess(admobBidRequestInfo);
                        }
                        if (TUInitMediation.getIntFromMap(map, mo.oon.m0o, 1) == 2) {
                            AdMobTUInitManager adMobTUInitManager2 = AdMobTUInitManager.getInstance();
                            AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                            adMobTUInitManager2.initSDK(context, map, null);
                        }
                    }
                });
            } catch (Throwable th) {
                TUBidRequestInfoListener tUBidRequestInfoListener = tUBidRequestInfoListener;
                if (tUBidRequestInfoListener != null) {
                    tUBidRequestInfoListener.onFailed("Admob QueryInfo.generate() error: " + th.getMessage());
                }
            }
        }
    }

    private AdMobTUInitManager() {
    }

    public static AdMobTUInitManager getInstance() {
        if (mm == null) {
            synchronized (AdMobTUInitManager.class) {
                try {
                    if (mm == null) {
                        mm = new AdMobTUInitManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mm;
    }

    private Bundle m(Context context, Map<String, Object> map, Map<String, Object> map2, AdFormat adFormat, boolean z) {
        AdSize adSizeO;
        Context context2;
        Context context3;
        Bundle bundle = new Bundle();
        try {
            if (map.containsKey(mo.oon.om)) {
                if (((Boolean) map.get(mo.oon.om)).booleanValue()) {
                    bundle.putString("npa", "0");
                } else {
                    bundle.putString("npa", "1");
                }
            }
        } catch (Throwable unused) {
        }
        try {
            if (this.mn) {
                bundle.putString("rdp", "1");
                if (this.on != 1 && (context3 = this.o) != null) {
                    PreferenceManager.getDefaultSharedPreferences(context3).edit().putInt("gad_rdp", 1).apply();
                    this.on = 1;
                }
            } else if (this.on == 1 && (context2 = this.o) != null) {
                PreferenceManager.getDefaultSharedPreferences(context2).edit().remove("gad_rdp").apply();
                this.on = 0;
            }
        } catch (Throwable unused2) {
        }
        if (z) {
            bundle.putString("query_info_type", "requester_type_2");
            if (adFormat == AdFormat.BANNER && (adSizeO = AdmobTUConst.o(context, map2, map)) != null) {
                bundle.putInt("adaptive_banner_w", adSizeO.getWidth());
                bundle.putInt("adaptive_banner_h", adSizeO.getHeight());
            }
        }
        int intFromMap = TUInitMediation.getIntFromMap(map, "admob_clbn_sw", 1);
        if (adFormat == AdFormat.BANNER) {
            if (intFromMap == 2) {
                bundle.putString("collapsible", "bottom");
            } else if (intFromMap == 3) {
                bundle.putString("collapsible", "top");
            }
        }
        if (map.containsKey(mo.oon.oo0)) {
            bundle.putBoolean("is_hybrid_setup", TUInitMediation.getBooleanFromMap(map, mo.oon.oo0, false));
        }
        String stringFromMap = TUInitMediation.getStringFromMap(map, mo.oon.o0n, "");
        if (!TextUtils.isEmpty(stringFromMap)) {
            bundle.putString("placement_req_id", stringFromMap);
        }
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x005e A[Catch: all -> 0x000c, TryCatch #2 {all -> 0x000c, blocks: (B:60:0x0002, B:63:0x0008, B:66:0x000f, B:77:0x003d, B:79:0x0045, B:85:0x0053, B:86:0x0056, B:88:0x005e, B:89:0x00cb, B:90:0x00cd, B:80:0x004a), top: B:106:0x0002, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00d0 A[Catch: all -> 0x00d4, TRY_ENTER, TryCatch #1 {all -> 0x00d4, blocks: (B:59:0x0001, B:92:0x00d0, B:95:0x00d6, B:96:0x00d7, B:60:0x0002, B:63:0x0008, B:66:0x000f, B:77:0x003d, B:79:0x0045, B:85:0x0053, B:86:0x0056, B:88:0x005e, B:89:0x00cb, B:90:0x00cd, B:80:0x004a), top: B:105:0x0001, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(com.thinkup.core.api.MediationInitCallback r7, java.util.Map<java.lang.String, java.lang.Object> r8, android.content.Context r9) {
        /*
            r6 = this;
            r0 = 0
            monitor-enter(r6)     // Catch: java.lang.Throwable -> Ld4
            boolean r1 = r6.mo     // Catch: java.lang.Throwable -> Lc
            if (r1 == 0) goto L11
            if (r7 == 0) goto Lf
            r7.onSuccess()     // Catch: java.lang.Throwable -> Lc
            goto Lf
        Lc:
            r8 = move-exception
            goto Ld6
        Lf:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lc
            return
        L11:
            java.lang.String r1 = "mediation_switch"
            java.lang.Object r1 = r8.get(r1)     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L31
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L31
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L31
            if (r1 != 0) goto L31
            boolean r1 = com.thinkup.core.api.TUSDK.isNetworkLogDebug()     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L2e
            java.lang.String r1 = com.thinkup.network.admob.AdMobTUInitManager.m0     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = "disableMediationAdapterInitialization"
            android.util.Log.i(r1, r2)     // Catch: java.lang.Throwable -> L31
        L2e:
            com.google.android.gms.ads.MobileAds.disableMediationAdapterInitialization(r9)     // Catch: java.lang.Throwable -> L31
        L31:
            android.content.SharedPreferences r1 = android.preference.PreferenceManager.getDefaultSharedPreferences(r9)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r2 = "gad_rdp"
            int r1 = r1.getInt(r2, r0)     // Catch: java.lang.Throwable -> L3d
            r6.on = r1     // Catch: java.lang.Throwable -> L3d
        L3d:
            com.google.android.gms.ads.MobileAds.initialize(r9)     // Catch: java.lang.Throwable -> Lc
            java.lang.Boolean r9 = com.thinkup.core.api.TUSDKGlobalSetting.isGlobalMute     // Catch: java.lang.Throwable -> Lc
            r1 = 1
            if (r9 == 0) goto L4a
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> Lc
            goto L53
        L4a:
            int r9 = r6.no     // Catch: java.lang.Throwable -> Lc
            if (r9 == 0) goto L56
            if (r9 != r1) goto L52
            r9 = r1
            goto L53
        L52:
            r9 = r0
        L53:
            com.google.android.gms.ads.MobileAds.setAppMuted(r9)     // Catch: java.lang.Throwable -> Lc
        L56:
            long r2 = r6.n     // Catch: java.lang.Throwable -> Lc
            r4 = 0
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 != 0) goto Lcb
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lc
            r6.n = r2     // Catch: java.lang.Throwable -> Lc
            java.util.HashMap r9 = new java.util.HashMap     // Catch: java.lang.Throwable -> Lc
            r9.<init>()     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "init_st"
            long r3 = r6.m     // Catch: java.lang.Throwable -> Lc
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "init_et"
            long r3 = r6.n     // Catch: java.lang.Throwable -> Lc
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "token_st"
            long r3 = r6.o0     // Catch: java.lang.Throwable -> Lc
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "token_et"
            long r3 = r6.oo     // Catch: java.lang.Throwable -> Lc
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "admob_init_mode"
            java.lang.String r3 = "admob_init_mode"
            int r3 = com.thinkup.core.api.TUInitMediation.getIntFromMap(r8, r3, r1)     // Catch: java.lang.Throwable -> Lc
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "ad_format"
            java.lang.String r3 = "ad_format"
            java.lang.String r4 = "-1"
            java.lang.String r3 = com.thinkup.core.api.TUInitMediation.getStringFromMap(r8, r3, r4)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "admob_init_adsource_id"
            java.lang.String r3 = "admob_adsource_id"
            java.lang.String r4 = ""
            java.lang.String r8 = com.thinkup.core.api.TUInitMediation.getStringFromMap(r8, r3, r4)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r8)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r8 = "admob_token_adsource_id"
            java.lang.String r2 = r6.om     // Catch: java.lang.Throwable -> Lc
            r9.put(r8, r2)     // Catch: java.lang.Throwable -> Lc
            r8 = 2
            r2 = 10001(0x2711, float:1.4014E-41)
            r6.sendNetworkEvent(r8, r2, r9)     // Catch: java.lang.Throwable -> Lc
        Lcb:
            r6.mo = r1     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lc
            if (r7 == 0) goto Le3
            r7.onSuccess()     // Catch: java.lang.Throwable -> Ld4
            goto Le3
        Ld4:
            r8 = move-exception
            goto Ld8
        Ld6:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Ld4
            throw r8     // Catch: java.lang.Throwable -> Ld4
        Ld8:
            r6.mo = r0
            if (r7 == 0) goto Le3
            java.lang.String r8 = r8.getMessage()
            r7.onFail(r8)
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.admob.AdMobTUInitManager.o(com.thinkup.core.api.MediationInitCallback, java.util.Map, android.content.Context):void");
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getAdapterVersion() {
        return "UA_6.5.16.1";
    }

    public Method getAppOpenLoadMethod() {
        if (!isLowestFor2400()) {
            return null;
        }
        try {
            return AppOpenAd.class.getDeclaredMethod("load", Context.class, String.class, AdRequest.class, Integer.TYPE, AppOpenAd.AppOpenAdLoadCallback.class);
        } catch (Throwable th) {
            Log.e(m0, "startLoadSplashAd() >>> network version: +" + getNetworkVersion() + ", reflect method error: " + th.getMessage());
            return null;
        }
    }

    public String getGoogleAdManagerName() {
        return "Google Ad Manager";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public List getMetaValutStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.google.android.gms.ads.APPLICATION_ID");
        return arrayList;
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkName() {
        return "Admob";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkSDKClass() {
        return "com.google.android.gms.ads.MobileAdsInitProvider";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkVersion() {
        return AdmobTUConst.getNetworkVersion();
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public Map<String, Boolean> getPluginClassStatus() {
        HashMap map = new HashMap();
        Boolean bool = Boolean.FALSE;
        map.put("play-services-ads-*.aar", bool);
        map.put("play-services-ads-base-*.aar", bool);
        map.put("play-services-ads-lite-*.aar", bool);
        map.put("play-services-ads-identifier-*.aar", bool);
        map.put("play-services-basement-*.aar", bool);
        map.put("play-services-measurement-sdk-api-*.aar", bool);
        map.put("play-services-tasks-*.aar", bool);
        try {
            map.put("play-services-tasks-*.aar", Boolean.TRUE);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            map.put("play-services-ads-*.aar", Boolean.TRUE);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            map.put("play-services-ads-base-*.aar", Boolean.TRUE);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        try {
            map.put("play-services-ads-lite-*.aar", Boolean.TRUE);
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        try {
            map.put("play-services-ads-identifier-*.aar", Boolean.TRUE);
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        try {
            map.put("play-services-basement-*.aar", Boolean.TRUE);
        } catch (Throwable th6) {
            th6.printStackTrace();
        }
        try {
            map.put("play-services-measurement-sdk-api-*.aar", Boolean.TRUE);
        } catch (Throwable th7) {
            th7.printStackTrace();
        }
        return map;
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        if (this.m == 0) {
            this.m = System.currentTimeMillis();
        }
        if (this.mo) {
            if (mediationInitCallback != null) {
                mediationInitCallback.onSuccess();
                return;
            }
            return;
        }
        this.mn = TUInitMediation.getBooleanFromMap(map, mo.oon.o0);
        try {
            this.n0 = TUInitMediation.getBooleanFromMap(map, mo.oon.oo);
            RequestConfiguration requestConfiguration = MobileAds.getRequestConfiguration();
            if (requestConfiguration == null) {
                requestConfiguration = new RequestConfiguration.Builder().build();
            }
            if (this.n0) {
                MobileAds.setRequestConfiguration(requestConfiguration.toBuilder().setTagForChildDirectedTreatment(1).build());
            }
        } catch (Throwable unused) {
        }
        this.o = context.getApplicationContext();
        runOnThreadPool(new Runnable() { // from class: com.thinkup.network.admob.AdMobTUInitManager.1
            final /* synthetic */ Map m;
            final /* synthetic */ MediationInitCallback o;

            public AnonymousClass1(MediationInitCallback mediationInitCallback2, Map map2) {
                mediationInitCallback = mediationInitCallback2;
                map = map2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AdMobTUInitManager adMobTUInitManager = AdMobTUInitManager.this;
                AdMobTUInitManager.o(adMobTUInitManager, mediationInitCallback, map, adMobTUInitManager.o);
            }
        });
    }

    public boolean isLowestFor2400() {
        try {
            return Integer.parseInt(getNetworkVersion().replace(mo.on0, "")) < 2400;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void setAdmobAppMuted(boolean z) {
        if (this.mo) {
            MobileAds.setAppMuted(z);
        } else {
            this.no = z ? 1 : 2;
        }
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        return false;
    }

    public final void o(String str, Object obj) {
        this.nm.put(str, new WeakReference(obj));
    }

    public final void o(String str) {
        this.nm.remove(str);
    }

    public static void o(Map<String, Object> map, AdValue adValue) {
        if (adValue == null || map == null) {
            return;
        }
        map.put("value_micros", Long.valueOf(adValue.getValueMicros()));
        map.put("currency_code", adValue.getCurrencyCode());
        map.put("precision_type", Integer.valueOf(adValue.getPrecisionType()));
    }

    private static List<String> m(Map<String, Object> map) {
        if (!map.containsKey(AdmobTUConst.CONTENT_URLS)) {
            return null;
        }
        try {
            Object obj = map.get(AdmobTUConst.CONTENT_URLS);
            if (!(obj instanceof List)) {
                return null;
            }
            Iterator it = ((List) obj).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
            return arrayList;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    private static void o(Map<String, Object> map, Map<String, Object> map2, AdRequest.Builder builder) {
        try {
            List<String> listM = m(map2);
            if (listM == null || listM.size() == 0) {
                listM = o(map);
            }
            if (listM != null && listM.size() > 0) {
                if (TUSDK.isNetworkLogDebug()) {
                    listM.size();
                    for (int i = 0; i < listM.size(); i++) {
                        listM.get(i);
                    }
                }
                if (listM.size() == 1) {
                    builder.setContentUrl(listM.get(0));
                } else {
                    builder.setNeighboringContentUrls(listM);
                }
            }
            Object obj = map2.get(AdmobTUConst.CONTENT_KEYWORDS);
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.isEmpty()) {
                    return;
                }
                for (Object obj2 : list) {
                    if (TUSDK.isNetworkLogDebug()) {
                        Objects.toString(obj2);
                    }
                    if (obj2 instanceof String) {
                        builder.addKeyword((String) obj2);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static List<String> o(Map<String, Object> map) {
        if (!map.containsKey("web_content_urls")) {
            return null;
        }
        try {
            Object obj = map.get("web_content_urls");
            if (!(obj instanceof JSONArray)) {
                return null;
            }
            JSONArray jSONArray = (JSONArray) obj;
            if (jSONArray.length() <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            return arrayList;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public final AdRequest.Builder o(Context context, Map<String, Object> map, Map<String, Object> map2, AdFormat adFormat, boolean z) {
        AdRequest.Builder builder = new AdRequest.Builder();
        o(map, map2, builder);
        try {
            String stringFromMap = TUInitMediation.getStringFromMap(map, mo.oon.o0m, "");
            if (!TextUtils.isEmpty(stringFromMap)) {
                builder.setRequestAgent(stringFromMap);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        builder.addNetworkExtrasBundle(AdMobAdapter.class, m(context, map, map2, adFormat, z));
        return builder;
    }

    public final AdManagerAdRequest.Builder o(Context context, Map<String, Object> map, Map<String, Object> map2, AdFormat adFormat) {
        AdManagerAdRequest.Builder builder = new AdManagerAdRequest.Builder();
        builder.addNetworkExtrasBundle(AdMobAdapter.class, m(context, map, map2, adFormat, false));
        return builder;
    }

    public final void o(Context context, Map<String, Object> map, Map<String, Object> map2, AdFormat adFormat, TUBidRequestInfoListener tUBidRequestInfoListener) {
        if (this.o0 == 0) {
            this.o0 = System.currentTimeMillis();
            this.om = TUInitMediation.getStringFromMap(map, mo.oon.m0m, "");
        }
        runOnThreadPool(new Runnable() { // from class: com.thinkup.network.admob.AdMobTUInitManager.2
            final /* synthetic */ Map m;
            final /* synthetic */ Map n;
            final /* synthetic */ Context o;
            final /* synthetic */ AdFormat o0;
            final /* synthetic */ TUBidRequestInfoListener oo;

            /* renamed from: com.thinkup.network.admob.AdMobTUInitManager$2$1 */
            public class AnonymousClass1 extends QueryInfoGenerationCallback {
                public AnonymousClass1() {
                }

                @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
                public final void onFailure(String str) {
                    TUBidRequestInfoListener tUBidRequestInfoListener = tUBidRequestInfoListener;
                    if (tUBidRequestInfoListener != null) {
                        tUBidRequestInfoListener.onFailed(str);
                    }
                }

                @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
                public final void onSuccess(QueryInfo queryInfo) {
                    String query = queryInfo != null ? queryInfo.getQuery() : "";
                    if (TextUtils.isEmpty(query)) {
                        TUBidRequestInfoListener tUBidRequestInfoListener = tUBidRequestInfoListener;
                        if (tUBidRequestInfoListener != null) {
                            tUBidRequestInfoListener.onFailed("Admob QueryInfo is empty.");
                            return;
                        }
                        return;
                    }
                    AdMobTUInitManager adMobTUInitManager = AdMobTUInitManager.this;
                    if (adMobTUInitManager.oo == 0) {
                        adMobTUInitManager.oo = System.currentTimeMillis();
                    }
                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                    AdmobBidRequestInfo admobBidRequestInfo = new AdmobBidRequestInfo(context, query, map, map, adFormat);
                    TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
                    if (tUBidRequestInfoListener2 != null) {
                        tUBidRequestInfoListener2.onSuccess(admobBidRequestInfo);
                    }
                    if (TUInitMediation.getIntFromMap(map, mo.oon.m0o, 1) == 2) {
                        AdMobTUInitManager adMobTUInitManager2 = AdMobTUInitManager.getInstance();
                        AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                        adMobTUInitManager2.initSDK(context, map, null);
                    }
                }
            }

            public AnonymousClass2(Context context2, Map map3, Map map22, AdFormat adFormat2, TUBidRequestInfoListener tUBidRequestInfoListener2) {
                context = context2;
                map = map3;
                map = map22;
                adFormat = adFormat2;
                tUBidRequestInfoListener = tUBidRequestInfoListener2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    QueryInfo.generate(context, adFormat, AdMobTUInitManager.this.o(context, map, map, adFormat, true).build(), new QueryInfoGenerationCallback() { // from class: com.thinkup.network.admob.AdMobTUInitManager.2.1
                        public AnonymousClass1() {
                        }

                        @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
                        public final void onFailure(String str) {
                            TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
                            if (tUBidRequestInfoListener2 != null) {
                                tUBidRequestInfoListener2.onFailed(str);
                            }
                        }

                        @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
                        public final void onSuccess(QueryInfo queryInfo) {
                            String query = queryInfo != null ? queryInfo.getQuery() : "";
                            if (TextUtils.isEmpty(query)) {
                                TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
                                if (tUBidRequestInfoListener2 != null) {
                                    tUBidRequestInfoListener2.onFailed("Admob QueryInfo is empty.");
                                    return;
                                }
                                return;
                            }
                            AdMobTUInitManager adMobTUInitManager = AdMobTUInitManager.this;
                            if (adMobTUInitManager.oo == 0) {
                                adMobTUInitManager.oo = System.currentTimeMillis();
                            }
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            AdmobBidRequestInfo admobBidRequestInfo = new AdmobBidRequestInfo(context, query, map, map, adFormat);
                            TUBidRequestInfoListener tUBidRequestInfoListener22 = tUBidRequestInfoListener;
                            if (tUBidRequestInfoListener22 != null) {
                                tUBidRequestInfoListener22.onSuccess(admobBidRequestInfo);
                            }
                            if (TUInitMediation.getIntFromMap(map, mo.oon.m0o, 1) == 2) {
                                AdMobTUInitManager adMobTUInitManager2 = AdMobTUInitManager.getInstance();
                                AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                adMobTUInitManager2.initSDK(context, map, null);
                            }
                        }
                    });
                } catch (Throwable th) {
                    TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
                    if (tUBidRequestInfoListener2 != null) {
                        tUBidRequestInfoListener2.onFailed("Admob QueryInfo.generate() error: " + th.getMessage());
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x005e A[Catch: all -> 0x000c, TryCatch #2 {all -> 0x000c, blocks: (B:60:0x0002, B:63:0x0008, B:66:0x000f, B:77:0x003d, B:79:0x0045, B:85:0x0053, B:86:0x0056, B:88:0x005e, B:89:0x00cb, B:90:0x00cd, B:80:0x004a), top: B:106:0x0002, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00d0 A[Catch: all -> 0x00d4, TRY_ENTER, TryCatch #1 {all -> 0x00d4, blocks: (B:59:0x0001, B:92:0x00d0, B:95:0x00d6, B:96:0x00d7, B:60:0x0002, B:63:0x0008, B:66:0x000f, B:77:0x003d, B:79:0x0045, B:85:0x0053, B:86:0x0056, B:88:0x005e, B:89:0x00cb, B:90:0x00cd, B:80:0x004a), top: B:105:0x0001, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void o(com.thinkup.network.admob.AdMobTUInitManager r6, com.thinkup.core.api.MediationInitCallback r7, java.util.Map r8, android.content.Context r9) {
        /*
            r0 = 0
            monitor-enter(r6)     // Catch: java.lang.Throwable -> Ld4
            boolean r1 = r6.mo     // Catch: java.lang.Throwable -> Lc
            if (r1 == 0) goto L11
            if (r7 == 0) goto Lf
            r7.onSuccess()     // Catch: java.lang.Throwable -> Lc
            goto Lf
        Lc:
            r8 = move-exception
            goto Ld6
        Lf:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lc
            return
        L11:
            java.lang.String r1 = "mediation_switch"
            java.lang.Object r1 = r8.get(r1)     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L31
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L31
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L31
            if (r1 != 0) goto L31
            boolean r1 = com.thinkup.core.api.TUSDK.isNetworkLogDebug()     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L2e
            java.lang.String r1 = com.thinkup.network.admob.AdMobTUInitManager.m0     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = "disableMediationAdapterInitialization"
            android.util.Log.i(r1, r2)     // Catch: java.lang.Throwable -> L31
        L2e:
            com.google.android.gms.ads.MobileAds.disableMediationAdapterInitialization(r9)     // Catch: java.lang.Throwable -> L31
        L31:
            android.content.SharedPreferences r1 = android.preference.PreferenceManager.getDefaultSharedPreferences(r9)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r2 = "gad_rdp"
            int r1 = r1.getInt(r2, r0)     // Catch: java.lang.Throwable -> L3d
            r6.on = r1     // Catch: java.lang.Throwable -> L3d
        L3d:
            com.google.android.gms.ads.MobileAds.initialize(r9)     // Catch: java.lang.Throwable -> Lc
            java.lang.Boolean r9 = com.thinkup.core.api.TUSDKGlobalSetting.isGlobalMute     // Catch: java.lang.Throwable -> Lc
            r1 = 1
            if (r9 == 0) goto L4a
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> Lc
            goto L53
        L4a:
            int r9 = r6.no     // Catch: java.lang.Throwable -> Lc
            if (r9 == 0) goto L56
            if (r9 != r1) goto L52
            r9 = r1
            goto L53
        L52:
            r9 = r0
        L53:
            com.google.android.gms.ads.MobileAds.setAppMuted(r9)     // Catch: java.lang.Throwable -> Lc
        L56:
            long r2 = r6.n     // Catch: java.lang.Throwable -> Lc
            r4 = 0
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 != 0) goto Lcb
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lc
            r6.n = r2     // Catch: java.lang.Throwable -> Lc
            java.util.HashMap r9 = new java.util.HashMap     // Catch: java.lang.Throwable -> Lc
            r9.<init>()     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "init_st"
            long r3 = r6.m     // Catch: java.lang.Throwable -> Lc
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "init_et"
            long r3 = r6.n     // Catch: java.lang.Throwable -> Lc
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "token_st"
            long r3 = r6.o0     // Catch: java.lang.Throwable -> Lc
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "token_et"
            long r3 = r6.oo     // Catch: java.lang.Throwable -> Lc
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "admob_init_mode"
            java.lang.String r3 = "admob_init_mode"
            int r3 = com.thinkup.core.api.TUInitMediation.getIntFromMap(r8, r3, r1)     // Catch: java.lang.Throwable -> Lc
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "ad_format"
            java.lang.String r3 = "ad_format"
            java.lang.String r4 = "-1"
            java.lang.String r3 = com.thinkup.core.api.TUInitMediation.getStringFromMap(r8, r3, r4)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r2 = "admob_init_adsource_id"
            java.lang.String r3 = "admob_adsource_id"
            java.lang.String r4 = ""
            java.lang.String r8 = com.thinkup.core.api.TUInitMediation.getStringFromMap(r8, r3, r4)     // Catch: java.lang.Throwable -> Lc
            r9.put(r2, r8)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r8 = "admob_token_adsource_id"
            java.lang.String r2 = r6.om     // Catch: java.lang.Throwable -> Lc
            r9.put(r8, r2)     // Catch: java.lang.Throwable -> Lc
            r8 = 2
            r2 = 10001(0x2711, float:1.4014E-41)
            r6.sendNetworkEvent(r8, r2, r9)     // Catch: java.lang.Throwable -> Lc
        Lcb:
            r6.mo = r1     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lc
            if (r7 == 0) goto Le3
            r7.onSuccess()     // Catch: java.lang.Throwable -> Ld4
            goto Le3
        Ld4:
            r8 = move-exception
            goto Ld8
        Ld6:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Ld4
            throw r8     // Catch: java.lang.Throwable -> Ld4
        Ld8:
            r6.mo = r0
            if (r7 == 0) goto Le3
            java.lang.String r6 = r8.getMessage()
            r7.onFail(r6)
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.admob.AdMobTUInitManager.o(com.thinkup.network.admob.AdMobTUInitManager, com.thinkup.core.api.MediationInitCallback, java.util.Map, android.content.Context):void");
    }
}
