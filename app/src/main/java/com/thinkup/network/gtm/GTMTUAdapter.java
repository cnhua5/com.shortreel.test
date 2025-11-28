package com.thinkup.network.gtm;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.MBBidNativeHandler;
import com.mbridge.msdk.out.MBMultiStateEnum;
import com.mbridge.msdk.out.MBNativeAdvancedHandler;
import com.mbridge.msdk.out.MBNativeHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.NativeAdvancedAdListener;
import com.mbridge.msdk.out.NativeListener;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.nativead.unitgroup.api.CustomNativeAd;
import com.thinkup.nativead.unitgroup.api.CustomNativeAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class GTMTUAdapter extends CustomNativeAdapter {
    private static final String m0 = "GTMTUAdapter";
    String m;
    private String mo = "";
    String n;
    String o;
    String o0;
    int om;
    int on;
    String oo;

    /* renamed from: com.thinkup.network.gtm.GTMTUAdapter$2, reason: invalid class name */
    public class AnonymousClass2 implements NativeAdvancedAdListener {
        final /* synthetic */ Context m;
        final /* synthetic */ MBNativeAdvancedHandler o;

        public AnonymousClass2(MBNativeAdvancedHandler mBNativeAdvancedHandler, Context context) {
            this.o = mBNativeAdvancedHandler;
            this.m = context;
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public final void closeFullScreen(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public final void onClick(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public final void onClose(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public final void onLeaveApp(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public final void onLoadFailed(MBridgeIds mBridgeIds, String str) {
            if (((TUBaseAdInternalAdapter) GTMTUAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) GTMTUAdapter.this).mLoadListener.onAdLoadError("", str);
            }
            this.o.setAdListener(null);
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public final void onLoadSuccessed(MBridgeIds mBridgeIds) {
            GTMTUExpressNativeAd gTMTUExpressNativeAd = new GTMTUExpressNativeAd(this.m, this.o, false);
            if (((TUBaseAdInternalAdapter) GTMTUAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) GTMTUAdapter.this).mLoadListener.onAdCacheLoaded(gTMTUExpressNativeAd);
            }
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public final void onLogImpression(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
        public final void showFullScreen(MBridgeIds mBridgeIds) {
        }
    }

    /* renamed from: com.thinkup.network.gtm.GTMTUAdapter$3, reason: invalid class name */
    public class AnonymousClass3 implements NativeListener.NativeAdListener {
        final /* synthetic */ MBBidNativeHandler m;
        final /* synthetic */ Context n;
        final /* synthetic */ MBNativeHandler o;
        final /* synthetic */ String o0;
        final /* synthetic */ boolean om;
        final /* synthetic */ String oo;

        public AnonymousClass3(MBNativeHandler mBNativeHandler, MBBidNativeHandler mBBidNativeHandler, Context context, String str, String str2, boolean z) {
            this.o = mBNativeHandler;
            this.m = mBBidNativeHandler;
            this.n = context;
            this.o0 = str;
            this.oo = str2;
            this.om = z;
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
        public final void onAdClick(Campaign campaign) {
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
        public final void onAdFramesLoaded(List<Frame> list) {
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
        public final void onAdLoadError(String str) {
            if (((TUBaseAdInternalAdapter) GTMTUAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) GTMTUAdapter.this).mLoadListener.onAdLoadError("", str);
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
        public final void onAdLoaded(List<Campaign> list, int i) {
            if (list == null || list.size() <= 0) {
                if (((TUBaseAdInternalAdapter) GTMTUAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) GTMTUAdapter.this).mLoadListener.onAdLoadError("", "Request success but no Ad return!");
                }
                MBNativeHandler mBNativeHandler = this.o;
                if (mBNativeHandler != null) {
                    mBNativeHandler.setAdListener(null);
                    this.o.release();
                    return;
                }
                MBBidNativeHandler mBBidNativeHandler = this.m;
                if (mBBidNativeHandler != null) {
                    mBBidNativeHandler.setAdListener(null);
                    this.m.bidRelease();
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (Campaign campaign : list) {
                if (campaign != null) {
                    GTMTUNativeAd gTMTUNativeAd = new GTMTUNativeAd(this.n, this.o0, this.oo, campaign, !TextUtils.isEmpty(GTMTUAdapter.this.o));
                    gTMTUNativeAd.m0 = this.om;
                    gTMTUNativeAd.oo = GTMTUAdapter.this.n;
                    arrayList.add(gTMTUNativeAd);
                    z = true;
                }
            }
            if (z) {
                if (((TUBaseAdInternalAdapter) GTMTUAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) GTMTUAdapter.this).mLoadListener.onAdCacheLoaded((CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]));
                }
            } else if (((TUBaseAdInternalAdapter) GTMTUAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) GTMTUAdapter.this).mLoadListener.onAdLoadError("", "Request success but no Ad return!");
            }
            MBNativeHandler mBNativeHandler2 = this.o;
            if (mBNativeHandler2 != null) {
                mBNativeHandler2.setAdListener(null);
                this.o.release();
                return;
            }
            MBBidNativeHandler mBBidNativeHandler2 = this.m;
            if (mBBidNativeHandler2 != null) {
                mBBidNativeHandler2.setAdListener(null);
                this.m.bidRelease();
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
        public final void onLoggingImpression(int i) {
        }
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, TUBidRequestInfoListener tUBidRequestInfoListener) {
        this.mo = GTMTUInitManager.getStringByMap(map, "unitid");
        GTMTUInitManager.getInstance().o(context, map, map2, 0, tUBidRequestInfoListener);
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter
    public TUInitMediation getMediationInitManager() {
        return GTMTUInitManager.getInstance();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkName() {
        return GTMTUInitManager.getInstance().getNetworkName();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.mo;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return GTMTUInitManager.getInstance().getNetworkVersion();
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void loadCustomNetworkAd(final android.content.Context r18, final java.util.Map<java.lang.String, java.lang.Object> r19, java.util.Map<java.lang.String, java.lang.Object> r20) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.gtm.GTMTUAdapter.loadCustomNetworkAd(android.content.Context, java.util.Map, java.util.Map):void");
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        return GTMTUInitManager.getInstance().setUserDataConsent(context, z, z2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(android.content.Context r11, java.util.Map<java.lang.String, java.lang.Object> r12, java.lang.String r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.gtm.GTMTUAdapter.o(android.content.Context, java.util.Map, java.lang.String, java.lang.String, boolean):void");
    }

    private void o(Context context, String str, String str2, Map<String, Object> map) {
        MBNativeAdvancedHandler mBNativeAdvancedHandler = new MBNativeAdvancedHandler((Activity) context, str, str2);
        if (!TextUtils.isEmpty(this.n)) {
            String str3 = this.n;
            str3.getClass();
            if (str3.equals("0")) {
                mBNativeAdvancedHandler.setPlayMuteState(1);
            } else if (str3.equals("1")) {
                mBNativeAdvancedHandler.setPlayMuteState(2);
            }
        }
        if (!TextUtils.isEmpty(this.o0)) {
            String str4 = this.o0;
            str4.getClass();
            switch (str4) {
                case "1":
                    mBNativeAdvancedHandler.autoLoopPlay(1);
                    break;
                case "2":
                    mBNativeAdvancedHandler.autoLoopPlay(2);
                    break;
                case "3":
                    mBNativeAdvancedHandler.autoLoopPlay(3);
                    break;
            }
        }
        if (!TextUtils.isEmpty(this.oo)) {
            String str5 = this.oo;
            str5.getClass();
            if (str5.equals("0")) {
                mBNativeAdvancedHandler.setCloseButtonState(MBMultiStateEnum.positive);
            } else if (str5.equals("1")) {
                mBNativeAdvancedHandler.setCloseButtonState(MBMultiStateEnum.negative);
            }
        }
        mBNativeAdvancedHandler.setNativeViewSize(this.om, this.on);
        mBNativeAdvancedHandler.setAdListener(new AnonymousClass2(mBNativeAdvancedHandler, context));
        if (TextUtils.isEmpty(this.o)) {
            GTMTUInitManager.getInstance().setCustomInfo(8, map);
            mBNativeAdvancedHandler.load();
        } else {
            GTMTUInitManager.getInstance().setCustomInfo(7, map);
            mBNativeAdvancedHandler.loadByToken(this.o);
        }
    }

    private void o(Context context, String str, String str2, boolean z, boolean z2, Map<String, Object> map) {
        MBBidNativeHandler mBBidNativeHandler;
        MBNativeHandler mBNativeHandler;
        Map<String, Object> nativeProperties = MBNativeHandler.getNativeProperties(str, str2);
        nativeProperties.put("ad_num", 1);
        nativeProperties.put(MBridgeConstans.PROPERTIES_LAYOUT_TYPE, 0);
        nativeProperties.put(MBridgeConstans.NATIVE_VIDEO_SUPPORT, Boolean.valueOf(z));
        if (TextUtils.isEmpty(this.o)) {
            GTMTUInitManager.getInstance().setCustomInfo(8, map);
            mBNativeHandler = new MBNativeHandler(nativeProperties, context.getApplicationContext());
            mBBidNativeHandler = null;
        } else {
            GTMTUInitManager.getInstance().setCustomInfo(7, map);
            mBBidNativeHandler = new MBBidNativeHandler(nativeProperties, context.getApplicationContext());
            mBNativeHandler = null;
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(mBNativeHandler, mBBidNativeHandler, context, str, str2, z2);
        if (mBNativeHandler != null) {
            mBNativeHandler.setAdListener(anonymousClass3);
            mBNativeHandler.load();
        } else {
            mBBidNativeHandler.setAdListener(anonymousClass3);
            mBBidNativeHandler.bidLoad(this.o);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void o(com.thinkup.network.gtm.GTMTUAdapter r10, android.content.Context r11, java.util.Map r12, java.lang.String r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.gtm.GTMTUAdapter.o(com.thinkup.network.gtm.GTMTUAdapter, android.content.Context, java.util.Map, java.lang.String, java.lang.String, boolean):void");
    }
}
