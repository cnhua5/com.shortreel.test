package com.thinkup.network.facebook;

import android.content.Context;
import com.thinkup.core.api.MediationBidManager;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.nativead.unitgroup.api.CustomNativeAdapter;
import com.thinkup.network.facebook.FacebookTUBaseNativeAd;
import java.util.Map;

/* loaded from: classes7.dex */
public class FacebookTUAdapter extends CustomNativeAdapter {
    String o;
    String m = "";
    String n = "0";
    String o0 = "";
    boolean oo = false;

    /* renamed from: com.thinkup.network.facebook.FacebookTUAdapter$1, reason: invalid class name */
    public class AnonymousClass1 implements FacebookTUBaseNativeAd.o {
        final /* synthetic */ FacebookTUBaseNativeAd o;

        public AnonymousClass1(FacebookTUBaseNativeAd facebookTUBaseNativeAd) {
            this.o = facebookTUBaseNativeAd;
        }

        @Override // com.thinkup.network.facebook.FacebookTUBaseNativeAd.o
        public final void onLoadFail(String str, String str2) {
            if (((TUBaseAdInternalAdapter) FacebookTUAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) FacebookTUAdapter.this).mLoadListener.onAdLoadError(str, str2);
            }
        }

        @Override // com.thinkup.network.facebook.FacebookTUBaseNativeAd.o
        public final void onLoadSuccess() {
            if (((TUBaseAdInternalAdapter) FacebookTUAdapter.this).mLoadListener == null || ((TUBaseAdInternalAdapter) FacebookTUAdapter.this).mLoadListener == null) {
                return;
            }
            ((TUBaseAdInternalAdapter) FacebookTUAdapter.this).mLoadListener.onAdCacheLoaded(this.o);
        }
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter
    public MediationBidManager getBidManager() {
        return FacebookBidkitManager.getInstance();
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, TUBidRequestInfoListener tUBidRequestInfoListener) {
        try {
            this.m = (String) map.get("unit_id");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        FacebookTUInitManager.getInstance().o(context, map, false, tUBidRequestInfoListener);
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter
    public TUInitMediation getMediationInitManager() {
        return FacebookTUInitManager.getInstance();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkName() {
        return FacebookTUInitManager.getInstance().getNetworkName();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.m;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return FacebookTUInitManager.getInstance().getNetworkVersion();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d1  */
    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void loadCustomNetworkAd(android.content.Context r4, java.util.Map<java.lang.String, java.lang.Object> r5, java.util.Map<java.lang.String, java.lang.Object> r6) {
        /*
            r3 = this;
            java.lang.String r6 = "height"
            java.lang.String r0 = "unit_type"
            java.lang.String r1 = "unit_id"
            boolean r2 = r5.containsKey(r1)     // Catch: java.lang.Exception -> L17
            if (r2 == 0) goto L19
            java.lang.Object r1 = r5.get(r1)     // Catch: java.lang.Exception -> L17
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L17
            r3.m = r1     // Catch: java.lang.Exception -> L17
            goto L19
        L17:
            r6 = move-exception
            goto L3a
        L19:
            boolean r1 = r5.containsKey(r0)     // Catch: java.lang.Exception -> L17
            if (r1 == 0) goto L29
            java.lang.Object r0 = r5.get(r0)     // Catch: java.lang.Exception -> L17
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L17
            r3.n = r0     // Catch: java.lang.Exception -> L17
        L29:
            boolean r0 = r5.containsKey(r6)     // Catch: java.lang.Exception -> L17
            if (r0 == 0) goto L3d
            java.lang.Object r6 = r5.get(r6)     // Catch: java.lang.Exception -> L17
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Exception -> L17
            r3.o0 = r6     // Catch: java.lang.Exception -> L17
            goto L3d
        L3a:
            r6.printStackTrace()
        L3d:
            java.lang.String r6 = r3.m
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L51
            com.thinkup.core.api.TUCustomLoadListener r4 = r3.mLoadListener
            if (r4 == 0) goto L50
            java.lang.String r5 = ""
            java.lang.String r6 = "facebook unitId is empty."
            r4.onAdLoadError(r5, r6)
        L50:
            return
        L51:
            if (r5 == 0) goto L63
            java.lang.String r6 = com.thinkup.nativead.unitgroup.api.CustomNativeAd.IS_AUTO_PLAY_KEY     // Catch: java.lang.Exception -> L63
            java.lang.Object r6 = r5.get(r6)     // Catch: java.lang.Exception -> L63
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Exception -> L63
            boolean r6 = java.lang.Boolean.parseBoolean(r6)     // Catch: java.lang.Exception -> L63
            r3.oo = r6     // Catch: java.lang.Exception -> L63
        L63:
            android.content.Context r4 = r4.getApplicationContext()
            com.thinkup.network.facebook.FacebookTUInitManager r6 = com.thinkup.network.facebook.FacebookTUInitManager.getInstance()
            r6.initSDK(r4, r5)
            java.lang.String r6 = "payload"
            boolean r0 = r5.containsKey(r6)
            if (r0 == 0) goto L80
            java.lang.Object r5 = r5.get(r6)
            java.lang.String r5 = r5.toString()
            r3.o = r5
        L80:
            java.lang.String r5 = r3.n
            int r6 = r5.hashCode()
            switch(r6) {
                case 48: goto Lcb;
                case 49: goto Lb4;
                case 50: goto L9f;
                case 51: goto L8a;
                default: goto L89;
            }
        L89:
            goto Ld1
        L8a:
            java.lang.String r6 = "3"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto Ld1
            com.facebook.ads.NativeBannerAd r5 = new com.facebook.ads.NativeBannerAd
            java.lang.String r6 = r3.m
            r5.<init>(r4, r6)
            com.thinkup.network.facebook.FacebookTUNativeBannerAd r6 = new com.thinkup.network.facebook.FacebookTUNativeBannerAd
            r6.<init>(r4, r5)
            goto Ldd
        L9f:
            java.lang.String r6 = "2"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto Ld1
            com.facebook.ads.NativeAd r5 = new com.facebook.ads.NativeAd
            java.lang.String r6 = r3.m
            r5.<init>(r4, r6)
            com.thinkup.network.facebook.FacebookTUNativeExpressAd r6 = new com.thinkup.network.facebook.FacebookTUNativeExpressAd
            r6.<init>(r4, r5)
            goto Ldd
        Lb4:
            java.lang.String r6 = "1"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto Ld1
            com.facebook.ads.NativeBannerAd r5 = new com.facebook.ads.NativeBannerAd
            java.lang.String r6 = r3.m
            r5.<init>(r4, r6)
            com.thinkup.network.facebook.FacebookTUNativeBannerExpressAd r6 = new com.thinkup.network.facebook.FacebookTUNativeBannerExpressAd
            java.lang.String r0 = r3.o0
            r6.<init>(r4, r5, r0)
            goto Ldd
        Lcb:
            java.lang.String r6 = "0"
            boolean r5 = r5.equals(r6)
        Ld1:
            com.facebook.ads.NativeAd r5 = new com.facebook.ads.NativeAd
            java.lang.String r6 = r3.m
            r5.<init>(r4, r6)
            com.thinkup.network.facebook.FacebookTUNativeAd r6 = new com.thinkup.network.facebook.FacebookTUNativeAd
            r6.<init>(r4, r5)
        Ldd:
            java.lang.String r4 = r3.o
            com.thinkup.network.facebook.FacebookTUAdapter$1 r5 = new com.thinkup.network.facebook.FacebookTUAdapter$1
            r5.<init>(r6)
            r6.loadAd(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.facebook.FacebookTUAdapter.loadCustomNetworkAd(android.content.Context, java.util.Map, java.util.Map):void");
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(android.content.Context r3, java.util.Map<java.lang.String, java.lang.Object> r4) {
        /*
            r2 = this;
            java.lang.String r0 = "payload"
            boolean r1 = r4.containsKey(r0)
            if (r1 == 0) goto L12
            java.lang.Object r4 = r4.get(r0)
            java.lang.String r4 = r4.toString()
            r2.o = r4
        L12:
            java.lang.String r4 = r2.n
            int r0 = r4.hashCode()
            switch(r0) {
                case 48: goto L5d;
                case 49: goto L46;
                case 50: goto L31;
                case 51: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L63
        L1c:
            java.lang.String r0 = "3"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L63
            com.facebook.ads.NativeBannerAd r4 = new com.facebook.ads.NativeBannerAd
            java.lang.String r0 = r2.m
            r4.<init>(r3, r0)
            com.thinkup.network.facebook.FacebookTUNativeBannerAd r0 = new com.thinkup.network.facebook.FacebookTUNativeBannerAd
            r0.<init>(r3, r4)
            goto L6f
        L31:
            java.lang.String r0 = "2"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L63
            com.facebook.ads.NativeAd r4 = new com.facebook.ads.NativeAd
            java.lang.String r0 = r2.m
            r4.<init>(r3, r0)
            com.thinkup.network.facebook.FacebookTUNativeExpressAd r0 = new com.thinkup.network.facebook.FacebookTUNativeExpressAd
            r0.<init>(r3, r4)
            goto L6f
        L46:
            java.lang.String r0 = "1"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L63
            com.facebook.ads.NativeBannerAd r4 = new com.facebook.ads.NativeBannerAd
            java.lang.String r0 = r2.m
            r4.<init>(r3, r0)
            com.thinkup.network.facebook.FacebookTUNativeBannerExpressAd r0 = new com.thinkup.network.facebook.FacebookTUNativeBannerExpressAd
            java.lang.String r1 = r2.o0
            r0.<init>(r3, r4, r1)
            goto L6f
        L5d:
            java.lang.String r0 = "0"
            boolean r4 = r4.equals(r0)
        L63:
            com.facebook.ads.NativeAd r4 = new com.facebook.ads.NativeAd
            java.lang.String r0 = r2.m
            r4.<init>(r3, r0)
            com.thinkup.network.facebook.FacebookTUNativeAd r0 = new com.thinkup.network.facebook.FacebookTUNativeAd
            r0.<init>(r3, r4)
        L6f:
            java.lang.String r3 = r2.o
            com.thinkup.network.facebook.FacebookTUAdapter$1 r4 = new com.thinkup.network.facebook.FacebookTUAdapter$1
            r4.<init>(r0)
            r0.loadAd(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.facebook.FacebookTUAdapter.o(android.content.Context, java.util.Map):void");
    }
}
