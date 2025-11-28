package com.thinkup.network.pangle;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUBidRequestInfo;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.n.mo;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public class PangleTUInitManager extends TUInitMediation {
    public static final String TAG = "PangleTUInitManager";
    private static volatile PangleTUInitManager m;
    private List<MediationInitCallback> m0;
    private String n;
    private String o0;
    private boolean om;
    private final Object mo = new Object();
    private Map<String, WeakReference> mm = new ConcurrentHashMap();
    private int mn = -1;
    private Boolean n0 = null;
    private Boolean no = null;
    private int nm = 1;
    PAGConfig.Builder o = new PAGConfig.Builder();
    private Handler oo = new Handler(Looper.getMainLooper());
    private AtomicBoolean on = new AtomicBoolean(false);

    /* renamed from: com.thinkup.network.pangle.PangleTUInitManager$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context o;

        /* renamed from: com.thinkup.network.pangle.PangleTUInitManager$1$1 */
        public class C06201 implements PAGSdk.PAGInitCallback {
            public C06201() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
            public final void fail(int i, String str) {
                PangleTUInitManager.this.o(false, String.valueOf(i), str);
            }

            @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
            public final void success() {
                PangleTUInitManager.o(PangleTUInitManager.this);
                PangleTUInitManager.this.o(true, (String) null, (String) null);
            }
        }

        public AnonymousClass1(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                PAGSdk.init(context, PangleTUInitManager.this.o.build(), new PAGSdk.PAGInitCallback() { // from class: com.thinkup.network.pangle.PangleTUInitManager.1.1
                    public C06201() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
                    public final void fail(int i, String str) {
                        PangleTUInitManager.this.o(false, String.valueOf(i), str);
                    }

                    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
                    public final void success() {
                        PangleTUInitManager.o(PangleTUInitManager.this);
                        PangleTUInitManager.this.o(true, (String) null, (String) null);
                    }
                });
            } catch (Throwable th) {
                PangleTUInitManager.this.o(false, "", th.getMessage());
            }
        }
    }

    /* renamed from: com.thinkup.network.pangle.PangleTUInitManager$2 */
    public class AnonymousClass2 implements MediationInitCallback {
        final /* synthetic */ boolean m;
        final /* synthetic */ Context n;
        final /* synthetic */ Map o;
        final /* synthetic */ Map o0;
        final /* synthetic */ TUBidRequestInfoListener oo;

        /* renamed from: com.thinkup.network.pangle.PangleTUInitManager$2$1 */
        public class AnonymousClass1 implements BiddingTokenCallback {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
            public final void onBiddingTokenCollected(String str) {
                String str2 = PangleTUInitManager.TAG;
                Looper.getMainLooper();
                Looper.myLooper();
                AnonymousClass2.this.o(str);
            }
        }

        /* renamed from: com.thinkup.network.pangle.PangleTUInitManager$2$2 */
        public class C06212 implements BiddingTokenCallback {
            public C06212() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
            public final void onBiddingTokenCollected(String str) {
                String str2 = PangleTUInitManager.TAG;
                Looper.getMainLooper();
                Looper.myLooper();
                AnonymousClass2.this.o(str);
            }
        }

        public AnonymousClass2(Map map, boolean z, Context context, Map map2, TUBidRequestInfoListener tUBidRequestInfoListener) {
            map = map;
            z = z;
            context = context;
            map = map2;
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
            try {
                try {
                    PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
                    pAGBiddingRequest.setAdxId("193");
                    pAGBiddingRequest.setSlotId(TUInitMediation.getStringFromMap(map, "slot_id"));
                    if (z) {
                        pAGBiddingRequest.setBannerSize(PangleTUInitManager.getInstance().getBannerSize(context, map, map));
                    }
                    PAGSdk.getBiddingToken(context, pAGBiddingRequest, new BiddingTokenCallback() { // from class: com.thinkup.network.pangle.PangleTUInitManager.2.1
                        public AnonymousClass1() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
                        public final void onBiddingTokenCollected(String str) {
                            String str2 = PangleTUInitManager.TAG;
                            Looper.getMainLooper();
                            Looper.myLooper();
                            AnonymousClass2.this.o(str);
                        }
                    });
                } catch (Throwable unused) {
                    o(PAGSdk.getBiddingToken());
                }
            } catch (Throwable unused2) {
                PAGSdk.getBiddingToken(new BiddingTokenCallback() { // from class: com.thinkup.network.pangle.PangleTUInitManager.2.2
                    public C06212() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
                    public final void onBiddingTokenCollected(String str) {
                        String str2 = PangleTUInitManager.TAG;
                        Looper.getMainLooper();
                        Looper.myLooper();
                        AnonymousClass2.this.o(str);
                    }
                });
            }
        }

        public void o(String str) {
            PangleBidRequestInfo pangleBidRequestInfo = new PangleBidRequestInfo(context, map, map, str, z);
            if (pangleBidRequestInfo.isValid()) {
                TUBidRequestInfoListener tUBidRequestInfoListener = tUBidRequestInfoListener;
                if (tUBidRequestInfoListener != null) {
                    tUBidRequestInfoListener.onSuccess(pangleBidRequestInfo);
                    return;
                }
                return;
            }
            TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
            if (tUBidRequestInfoListener2 != null) {
                tUBidRequestInfoListener2.onFailed(TUBidRequestInfo.BIDTOKEN_EMPTY_ERROR_TYPE);
            }
        }
    }

    private PangleTUInitManager() {
    }

    public static PangleTUInitManager getInstance() {
        if (m == null) {
            synchronized (PangleTUInitManager.class) {
                try {
                    if (m == null) {
                        m = new PangleTUInitManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public static void setPangleUserData(Map<String, Object> map) {
        String str;
        String stringFromMap = TUInitMediation.getStringFromMap(map, mo.oon.nn);
        if (TextUtils.isEmpty(stringFromMap)) {
            str = "";
        } else {
            str = "{\"name\":\"hybrid_id\",\"value\":\"" + stringFromMap + "\"},";
        }
        String str2 = "[" + str + "{\"name\":\"mediation\",\"value\":\"TopOn\"},{\"name\":\"adapter_version\",\"value\":\"" + TUSDK.getSDKVersionName() + "_" + getInstance().getNetworkVersion() + "\"}]";
        PAGConfig.setUserData(str2);
        if (TUSDK.isNetworkLogDebug()) {
            Log.d(TAG, "extraData = ".concat(String.valueOf(str2)));
        }
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getAdapterVersion() {
        return "UA_6.5.16.2";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:55:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize getBannerSize(android.content.Context r6, java.util.Map<java.lang.String, java.lang.Object> r7, java.util.Map<java.lang.String, java.lang.Object> r8) {
        /*
            r5 = this;
            java.lang.String r0 = "key_width"
            java.lang.String r1 = "size"
            java.lang.String r1 = com.thinkup.core.api.TUInitMediation.getStringFromMap(r7, r1)
            java.lang.String r2 = "unit_type"
            r3 = 1
            int r7 = com.thinkup.core.api.TUInitMediation.getIntFromMap(r7, r2, r3)
            android.content.res.Resources r2 = r6.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.widthPixels
            float r2 = (float) r2
            int r2 = o(r6, r2)
            if (r8 == 0) goto L37
            boolean r4 = r8.containsKey(r0)     // Catch: java.lang.Throwable -> L37
            if (r4 == 0) goto L37
            java.lang.Object r8 = r8.get(r0)     // Catch: java.lang.Throwable -> L37
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L37
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.Throwable -> L37
            float r8 = (float) r8     // Catch: java.lang.Throwable -> L37
            int r2 = o(r6, r8)     // Catch: java.lang.Throwable -> L37
        L37:
            r8 = 2
            r0 = 0
            if (r7 != r3) goto L79
            boolean r6 = android.text.TextUtils.isEmpty(r1)
            if (r6 != 0) goto L8b
            r1.getClass()
            int r6 = r1.hashCode()
            r7 = -1
            switch(r6) {
                case -559799608: goto L62;
                case 1507809730: goto L59;
                case 1622564786: goto L4e;
                default: goto L4c;
            }
        L4c:
            r3 = r7
            goto L6c
        L4e:
            java.lang.String r6 = "728x90"
            boolean r6 = r1.equals(r6)
            if (r6 != 0) goto L57
            goto L4c
        L57:
            r3 = r8
            goto L6c
        L59:
            java.lang.String r6 = "320x50"
            boolean r6 = r1.equals(r6)
            if (r6 != 0) goto L6c
            goto L4c
        L62:
            java.lang.String r6 = "300x250"
            boolean r6 = r1.equals(r6)
            if (r6 != 0) goto L6b
            goto L4c
        L6b:
            r3 = 0
        L6c:
            switch(r3) {
                case 0: goto L76;
                case 1: goto L73;
                case 2: goto L70;
                default: goto L6f;
            }
        L6f:
            goto L8b
        L70:
            com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize r0 = com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize.BANNER_W_728_H_90
            goto L8b
        L73:
            com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize r0 = com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize.BANNER_W_320_H_50
            goto L8b
        L76:
            com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize r0 = com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize.BANNER_W_300_H_250
            goto L8b
        L79:
            if (r7 != r8) goto L82
            java.lang.String r7 = "getCurrentOrientationAnchoredAdaptiveBannerAdSize"
            com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize r0 = o(r6, r2, r7)
            goto L8b
        L82:
            r8 = 3
            if (r7 != r8) goto L8b
            java.lang.String r7 = "getCurrentOrientationInlineAdaptiveBannerAdSize"
            com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize r0 = o(r6, r2, r7)
        L8b:
            if (r0 != 0) goto L8f
            com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize r0 = com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize.BANNER_W_320_H_50
        L8f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.pangle.PangleTUInitManager.getBannerSize(android.content.Context, java.util.Map, java.util.Map):com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize");
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkName() {
        return "Pangle";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkSDKClass() {
        return "com.bytedance.sdk.openadsdk.api.init.PAGSdk";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkVersion() {
        return PangleTUConst.getNetworkVersion();
    }

    public synchronized void initSDK(Context context, Map<String, Object> map) {
        initSDK(context, map, null);
    }

    @Deprecated
    public void setAppIconId(int i) {
        this.mn = i;
    }

    public void setPAConsent(int i) {
        this.nm = i;
    }

    public void setSupportMultiProcessConfig(boolean z) {
        this.n0 = Boolean.valueOf(z);
    }

    public void setUseTextureView(boolean z) {
        this.no = Boolean.valueOf(z);
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        if (this.o == null) {
            this.o = new PAGConfig.Builder();
        }
        this.o.setGDPRConsent(z ? 1 : 0);
        return true;
    }

    public static /* synthetic */ boolean o(PangleTUInitManager pangleTUInitManager) {
        pangleTUInitManager.om = true;
        return true;
    }

    public void o(boolean z, String str, String str2) {
        synchronized (this.mo) {
            try {
                int size = this.m0.size();
                for (int i = 0; i < size; i++) {
                    MediationInitCallback mediationInitCallback = this.m0.get(i);
                    if (mediationInitCallback != null) {
                        if (z) {
                            mediationInitCallback.onSuccess();
                        } else {
                            mediationInitCallback.onFail(str + " | " + str2);
                        }
                    }
                }
                this.m0.clear();
                this.on.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public synchronized void initSDK(Context context, Map<String, Object> map, MediationInitCallback mediationInitCallback) {
        initSDK(context, map, new HashMap(1), mediationInitCallback);
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x0011, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0026 A[Catch: all -> 0x0029, TryCatch #2 {all -> 0x0029, all -> 0x0011, all -> 0x0076, all -> 0x014d, blocks: (B:135:0x0018, B:137:0x0026, B:145:0x0046, B:148:0x0050, B:151:0x0057, B:153:0x005d, B:156:0x0063, B:157:0x0065, B:173:0x0090, B:215:0x0199, B:218:0x01a7, B:219:0x01a8, B:221:0x01ab, B:140:0x002c, B:142:0x0030, B:144:0x0036, B:134:0x0015, B:125:0x0001, B:128:0x000b, B:158:0x0066, B:161:0x0070, B:164:0x0079, B:167:0x007c, B:169:0x0080, B:170:0x0087, B:171:0x008d, B:175:0x0096, B:192:0x013f, B:194:0x0143, B:197:0x014f, B:199:0x0153, B:212:0x018f, B:191:0x013c, B:183:0x00fc, B:184:0x00ff, B:188:0x0130, B:176:0x00c2, B:180:0x00f0), top: B:229:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x002c A[Catch: all -> 0x0029, TryCatch #2 {all -> 0x0029, all -> 0x0011, all -> 0x0076, all -> 0x014d, blocks: (B:135:0x0018, B:137:0x0026, B:145:0x0046, B:148:0x0050, B:151:0x0057, B:153:0x005d, B:156:0x0063, B:157:0x0065, B:173:0x0090, B:215:0x0199, B:218:0x01a7, B:219:0x01a8, B:221:0x01ab, B:140:0x002c, B:142:0x0030, B:144:0x0036, B:134:0x0015, B:125:0x0001, B:128:0x000b, B:158:0x0066, B:161:0x0070, B:164:0x0079, B:167:0x007c, B:169:0x0080, B:170:0x0087, B:171:0x008d, B:175:0x0096, B:192:0x013f, B:194:0x0143, B:197:0x014f, B:199:0x0153, B:212:0x018f, B:191:0x013c, B:183:0x00fc, B:184:0x00ff, B:188:0x0130, B:176:0x00c2, B:180:0x00f0), top: B:229:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0057 A[Catch: all -> 0x0029, TRY_ENTER, TryCatch #2 {all -> 0x0029, all -> 0x0011, all -> 0x0076, all -> 0x014d, blocks: (B:135:0x0018, B:137:0x0026, B:145:0x0046, B:148:0x0050, B:151:0x0057, B:153:0x005d, B:156:0x0063, B:157:0x0065, B:173:0x0090, B:215:0x0199, B:218:0x01a7, B:219:0x01a8, B:221:0x01ab, B:140:0x002c, B:142:0x0030, B:144:0x0036, B:134:0x0015, B:125:0x0001, B:128:0x000b, B:158:0x0066, B:161:0x0070, B:164:0x0079, B:167:0x007c, B:169:0x0080, B:170:0x0087, B:171:0x008d, B:175:0x0096, B:192:0x013f, B:194:0x0143, B:197:0x014f, B:199:0x0153, B:212:0x018f, B:191:0x013c, B:183:0x00fc, B:184:0x00ff, B:188:0x0130, B:176:0x00c2, B:180:0x00f0), top: B:229:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void initSDK(android.content.Context r5, java.util.Map<java.lang.String, java.lang.Object> r6, java.util.Map<java.lang.String, java.lang.Object> r7, com.thinkup.core.api.MediationInitCallback r8) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.pangle.PangleTUInitManager.initSDK(android.content.Context, java.util.Map, java.util.Map, com.thinkup.core.api.MediationInitCallback):void");
    }

    public final void o(Context context, Map<String, Object> map, Map<String, Object> map2, TUBidRequestInfoListener tUBidRequestInfoListener) {
        o(context, map, map2, tUBidRequestInfoListener, false);
    }

    public final void o(Context context, Map<String, Object> map, Map<String, Object> map2, TUBidRequestInfoListener tUBidRequestInfoListener, boolean z) {
        getInstance().initSDK(context, map, new MediationInitCallback() { // from class: com.thinkup.network.pangle.PangleTUInitManager.2
            final /* synthetic */ boolean m;
            final /* synthetic */ Context n;
            final /* synthetic */ Map o;
            final /* synthetic */ Map o0;
            final /* synthetic */ TUBidRequestInfoListener oo;

            /* renamed from: com.thinkup.network.pangle.PangleTUInitManager$2$1 */
            public class AnonymousClass1 implements BiddingTokenCallback {
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
                public final void onBiddingTokenCollected(String str) {
                    String str2 = PangleTUInitManager.TAG;
                    Looper.getMainLooper();
                    Looper.myLooper();
                    AnonymousClass2.this.o(str);
                }
            }

            /* renamed from: com.thinkup.network.pangle.PangleTUInitManager$2$2 */
            public class C06212 implements BiddingTokenCallback {
                public C06212() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
                public final void onBiddingTokenCollected(String str) {
                    String str2 = PangleTUInitManager.TAG;
                    Looper.getMainLooper();
                    Looper.myLooper();
                    AnonymousClass2.this.o(str);
                }
            }

            public AnonymousClass2(Map map3, boolean z2, Context context2, Map map22, TUBidRequestInfoListener tUBidRequestInfoListener2) {
                map = map3;
                z = z2;
                context = context2;
                map = map22;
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
                try {
                    try {
                        PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
                        pAGBiddingRequest.setAdxId("193");
                        pAGBiddingRequest.setSlotId(TUInitMediation.getStringFromMap(map, "slot_id"));
                        if (z) {
                            pAGBiddingRequest.setBannerSize(PangleTUInitManager.getInstance().getBannerSize(context, map, map));
                        }
                        PAGSdk.getBiddingToken(context, pAGBiddingRequest, new BiddingTokenCallback() { // from class: com.thinkup.network.pangle.PangleTUInitManager.2.1
                            public AnonymousClass1() {
                            }

                            @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
                            public final void onBiddingTokenCollected(String str) {
                                String str2 = PangleTUInitManager.TAG;
                                Looper.getMainLooper();
                                Looper.myLooper();
                                AnonymousClass2.this.o(str);
                            }
                        });
                    } catch (Throwable unused) {
                        o(PAGSdk.getBiddingToken());
                    }
                } catch (Throwable unused2) {
                    PAGSdk.getBiddingToken(new BiddingTokenCallback() { // from class: com.thinkup.network.pangle.PangleTUInitManager.2.2
                        public C06212() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
                        public final void onBiddingTokenCollected(String str) {
                            String str2 = PangleTUInitManager.TAG;
                            Looper.getMainLooper();
                            Looper.myLooper();
                            AnonymousClass2.this.o(str);
                        }
                    });
                }
            }

            public void o(String str) {
                PangleBidRequestInfo pangleBidRequestInfo = new PangleBidRequestInfo(context, map, map, str, z);
                if (pangleBidRequestInfo.isValid()) {
                    TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
                    if (tUBidRequestInfoListener2 != null) {
                        tUBidRequestInfoListener2.onSuccess(pangleBidRequestInfo);
                        return;
                    }
                    return;
                }
                TUBidRequestInfoListener tUBidRequestInfoListener22 = tUBidRequestInfoListener;
                if (tUBidRequestInfoListener22 != null) {
                    tUBidRequestInfoListener22.onFailed(TUBidRequestInfo.BIDTOKEN_EMPTY_ERROR_TYPE);
                }
            }
        });
    }

    public final void o(String str, WeakReference weakReference) {
        try {
            this.mm.put(str, weakReference);
        } catch (Throwable unused) {
        }
    }

    private static PAGBannerSize o(Context context, int i, String str) {
        try {
            Method method = PAGBannerSize.class.getMethod(str, Context.class, Integer.TYPE);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, context, Integer.valueOf(i));
            if (objInvoke instanceof PAGBannerSize) {
                return (PAGBannerSize) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static int o(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }
}
