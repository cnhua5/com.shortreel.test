package com.thinkup.network.adx;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.basead.mm.om;
import com.thinkup.basead.n;
import com.thinkup.basead.om.n.o;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.oom;
import com.thinkup.expressad.o.m;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public class AdxTUInitManager extends TUInitMediation {
    private static volatile AdxTUInitManager m = null;
    private static String o = "AdxTUInitManager";

    /* renamed from: oOooOęoOooOၑę */
    public static final /* synthetic */ int f15108oOooOoOooO = 0;
    private String m0;
    private boolean n;
    private List<MediationInitCallback> om;
    private AtomicBoolean o0 = new AtomicBoolean(false);
    private AtomicBoolean oo = new AtomicBoolean(false);
    private final Object on = new Object();

    /* renamed from: com.thinkup.network.adx.AdxTUInitManager$1 */
    public class AnonymousClass1 implements n.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.n.o
        public final void fail(String str) {
            String unused = AdxTUInitManager.o;
            AdxTUInitManager.this.o(false, str);
        }

        @Override // com.thinkup.basead.n.o
        public final void success() {
            String unused = AdxTUInitManager.o;
            AdxTUInitManager.o(AdxTUInitManager.this);
            AdxTUInitManager.this.o(true, "");
        }
    }

    /* renamed from: com.thinkup.network.adx.AdxTUInitManager$2 */
    public class AnonymousClass2 implements MediationInitCallback {
        final /* synthetic */ Context m;
        final /* synthetic */ Map n;
        final /* synthetic */ Map o;
        final /* synthetic */ int o0;
        final /* synthetic */ TUBidRequestInfoListener oo;

        public AnonymousClass2(Map map, Context context, Map map2, int i, TUBidRequestInfoListener tUBidRequestInfoListener) {
            map = map;
            context = context;
            map = map2;
            i = i;
            tUBidRequestInfoListener = tUBidRequestInfoListener;
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public final void onFail(String str) {
            TUBidRequestInfoListener tUBidRequestInfoListener = tUBidRequestInfoListener;
            if (tUBidRequestInfoListener != null) {
                tUBidRequestInfoListener.onFailed(str);
            }
        }

        @Override // com.thinkup.core.api.MediationInitCallback
        public final void onSuccess() {
            oom oomVar = (oom) map.get(mo.oon.o);
            AdxBidRequestInfo adxBidRequestInfo = new AdxBidRequestInfo(context, oomVar != null ? oomVar.m : "", map, map, i);
            int i = i;
            if (i == 0) {
                adxBidRequestInfo.fillNative(map);
            } else if (i == 1) {
                adxBidRequestInfo.fillRewardedVideo(map);
            } else if (i == 2) {
                adxBidRequestInfo.fillBannerData(map);
            } else if (i == 3) {
                adxBidRequestInfo.fillInterstitial(map);
            } else if (i == 4) {
                adxBidRequestInfo.fillSplashData();
            }
            TUBidRequestInfoListener tUBidRequestInfoListener = tUBidRequestInfoListener;
            if (tUBidRequestInfoListener != null) {
                tUBidRequestInfoListener.onSuccess(adxBidRequestInfo);
            }
        }
    }

    private AdxTUInitManager() {
        try {
            o.o(m.o());
        } catch (Throwable unused) {
        }
        try {
            om.o().o(new com.thinkup.basead.mn.n());
        } catch (Throwable unused2) {
        }
    }

    public static AdxTUInitManager getInstance() {
        if (m == null) {
            synchronized (AdxTUInitManager.class) {
                try {
                    if (m == null) {
                        m = new AdxTUInitManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private String n() {
        return "The " + this.m0 + " resources are missing, If shrinkResources is enabled, the " + this.m0 + " resources must be added to the whitelist (keep.xml)";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getAdapterVersion() {
        return mo.m;
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkName() {
        return "Adx";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkSDKClass() {
        return "com.thinkup.core.api.TUSDK";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkVersion() {
        return TUSDK.getSDKVersionName();
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public List getResourceStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("thinkup_myoffer_full_screen");
        arrayList.add("thinkup_myoffer_splash_ad_layout_asseblem_vertical_port");
        return arrayList;
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        if (TUInitMediation.getBooleanFromMap(map, TUAdConst.KEY.INIT_ADX_RES_VALID, false)) {
            String strO = o0n.m().o(context, getResourceStatus(), getDevBundleName());
            this.m0 = strO;
            if (TextUtils.isEmpty(strO)) {
                o(true, "");
                return;
            } else {
                o(false, n());
                return;
            }
        }
        if (this.n) {
            if (TextUtils.isEmpty(this.m0)) {
                if (mediationInitCallback != null) {
                    mediationInitCallback.onSuccess();
                    return;
                }
                return;
            } else {
                if (mediationInitCallback != null) {
                    mediationInitCallback.onFail(n());
                    return;
                }
                return;
            }
        }
        synchronized (this.on) {
            try {
                if (this.om == null) {
                    this.om = new ArrayList();
                }
                if (mediationInitCallback != null) {
                    this.om.add(mediationInitCallback);
                }
                if (this.o0.get()) {
                    return;
                }
                this.o0.set(true);
                if (this.m0 == null) {
                    this.m0 = o0n.m().o(context, getResourceStatus(), getDevBundleName());
                }
                if (TextUtils.isEmpty(this.m0)) {
                    n.o().o(context, new n.o() { // from class: com.thinkup.network.adx.AdxTUInitManager.1
                        public AnonymousClass1() {
                        }

                        @Override // com.thinkup.basead.n.o
                        public final void fail(String str) {
                            String unused = AdxTUInitManager.o;
                            AdxTUInitManager.this.o(false, str);
                        }

                        @Override // com.thinkup.basead.n.o
                        public final void success() {
                            String unused = AdxTUInitManager.o;
                            AdxTUInitManager.o(AdxTUInitManager.this);
                            AdxTUInitManager.this.o(true, "");
                        }
                    });
                } else {
                    o(false, n());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ boolean o(AdxTUInitManager adxTUInitManager) {
        adxTUInitManager.n = true;
        return true;
    }

    public void o(boolean z, String str) {
        synchronized (this.on) {
            try {
                int size = this.om.size();
                for (int i = 0; i < size; i++) {
                    MediationInitCallback mediationInitCallback = this.om.get(i);
                    if (mediationInitCallback != null) {
                        if (z) {
                            mediationInitCallback.onSuccess();
                        } else {
                            mediationInitCallback.onFail(str);
                        }
                    }
                }
                this.om.clear();
                this.o0.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean o() {
        return o.o();
    }

    public static void o(n0 n0Var, oom oomVar) {
        if (n0Var == null || oomVar == null) {
            return;
        }
        n0Var.nom(oomVar.mn);
    }

    public static JSONArray o(Map<String, Object> map) {
        String stringFromMap = TUInitMediation.getStringFromMap(map, "nv_tmpl_id", "[\"1\",\"2\",\"3\",\"4\",\"5\"]");
        if (!TextUtils.isEmpty(stringFromMap)) {
            try {
                JSONArray jSONArray = new JSONArray(stringFromMap);
                if (jSONArray.length() > 0) {
                    return jSONArray;
                }
            } catch (Throwable unused) {
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put("1");
        jSONArray2.put("2");
        jSONArray2.put("3");
        jSONArray2.put("4");
        jSONArray2.put("5");
        return jSONArray2;
    }

    public final void o(Context context, Map<String, Object> map, Map<String, Object> map2, TUBidRequestInfoListener tUBidRequestInfoListener, int i) {
        getInstance().initSDK(context, map, new MediationInitCallback() { // from class: com.thinkup.network.adx.AdxTUInitManager.2
            final /* synthetic */ Context m;
            final /* synthetic */ Map n;
            final /* synthetic */ Map o;
            final /* synthetic */ int o0;
            final /* synthetic */ TUBidRequestInfoListener oo;

            public AnonymousClass2(Map map3, Context context2, Map map22, int i2, TUBidRequestInfoListener tUBidRequestInfoListener2) {
                map = map3;
                context = context2;
                map = map22;
                i = i2;
                tUBidRequestInfoListener = tUBidRequestInfoListener2;
            }

            @Override // com.thinkup.core.api.MediationInitCallback
            public final void onFail(String str) {
                TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
                if (tUBidRequestInfoListener2 != null) {
                    tUBidRequestInfoListener2.onFailed(str);
                }
            }

            @Override // com.thinkup.core.api.MediationInitCallback
            public final void onSuccess() {
                oom oomVar = (oom) map.get(mo.oon.o);
                AdxBidRequestInfo adxBidRequestInfo = new AdxBidRequestInfo(context, oomVar != null ? oomVar.m : "", map, map, i);
                int i2 = i;
                if (i2 == 0) {
                    adxBidRequestInfo.fillNative(map);
                } else if (i2 == 1) {
                    adxBidRequestInfo.fillRewardedVideo(map);
                } else if (i2 == 2) {
                    adxBidRequestInfo.fillBannerData(map);
                } else if (i2 == 3) {
                    adxBidRequestInfo.fillInterstitial(map);
                } else if (i2 == 4) {
                    adxBidRequestInfo.fillSplashData();
                }
                TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
                if (tUBidRequestInfoListener2 != null) {
                    tUBidRequestInfoListener2.onSuccess(adxBidRequestInfo);
                }
            }
        });
    }
}
