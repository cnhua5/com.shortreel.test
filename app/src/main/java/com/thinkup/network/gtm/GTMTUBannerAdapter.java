package com.thinkup.network.gtm;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBridgeIds;
import com.thinkup.banner.unitgroup.api.CustomBannerAdapter;
import com.thinkup.banner.unitgroup.api.CustomBannerEventListener;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.api.TUCustomLoadListener;
import com.thinkup.core.api.TUInitMediation;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/* loaded from: classes7.dex */
public class GTMTUBannerAdapter extends CustomBannerAdapter {
    String m = "";
    String n = "";
    MBBannerView o;
    String o0;
    int om;
    String oo;

    /* renamed from: com.thinkup.network.gtm.GTMTUBannerAdapter$2, reason: invalid class name */
    public class AnonymousClass2 implements BannerAdListener {
        public AnonymousClass2() {
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public final void closeFullScreen(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public final void onClick(MBridgeIds mBridgeIds) {
            CustomBannerEventListener customBannerEventListener = GTMTUBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClicked();
            }
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public final void onCloseBanner(MBridgeIds mBridgeIds) {
            CustomBannerEventListener customBannerEventListener = GTMTUBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdClose();
            }
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public final void onLeaveApp(MBridgeIds mBridgeIds) {
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public final void onLoadFailed(MBridgeIds mBridgeIds, String str) {
            if (((TUBaseAdInternalAdapter) GTMTUBannerAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) GTMTUBannerAdapter.this).mLoadListener.onAdLoadError("", str);
            }
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public final void onLoadSuccessed(MBridgeIds mBridgeIds) {
            if (((TUBaseAdInternalAdapter) GTMTUBannerAdapter.this).mLoadListener != null) {
                ((TUBaseAdInternalAdapter) GTMTUBannerAdapter.this).mLoadListener.onAdCacheLoaded(new BaseAd[0]);
            }
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public final void onLogImpression(MBridgeIds mBridgeIds) {
            try {
                GTMTUInitManager.getInstance().o(GTMTUBannerAdapter.this.getTrackingInfo().omm(), new WeakReference(GTMTUBannerAdapter.this.o));
            } catch (Throwable unused) {
            }
            CustomBannerEventListener customBannerEventListener = GTMTUBannerAdapter.this.mImpressionEventListener;
            if (customBannerEventListener != null) {
                customBannerEventListener.onBannerAdShow();
            }
        }

        @Override // com.mbridge.msdk.out.BannerAdListener
        public final void showFullScreen(MBridgeIds mBridgeIds) {
        }
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        MBBannerView mBBannerView = this.o;
        if (mBBannerView != null) {
            mBBannerView.setBannerAdListener(null);
            this.o.release();
            this.o = null;
        }
    }

    @Override // com.thinkup.banner.unitgroup.api.CustomBannerAdapter
    public View getBannerView() {
        return this.o;
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, TUBidRequestInfoListener tUBidRequestInfoListener) {
        this.m = GTMTUInitManager.getStringByMap(map, "unitid");
        GTMTUInitManager.getInstance().o(context, map, map2, 2, tUBidRequestInfoListener);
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
        return this.m;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return GTMTUInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(Context context, final Map<String, Object> map, final Map<String, Object> map2) {
        String stringByMap = GTMTUInitManager.getStringByMap(map, "appid");
        String stringByMap2 = GTMTUInitManager.getStringByMap(map, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPKEY);
        this.m = GTMTUInitManager.getStringByMap(map, "unitid");
        this.o0 = GTMTUInitManager.getStringByMap(map, "size");
        this.oo = GTMTUInitManager.getStringByMap(map, "payload");
        this.n = GTMTUInitManager.getStringByMap(map, "placement_id");
        if (TextUtils.isEmpty(stringByMap) || TextUtils.isEmpty(stringByMap2) || TextUtils.isEmpty(this.m)) {
            TUCustomLoadListener tUCustomLoadListener = this.mLoadListener;
            if (tUCustomLoadListener != null) {
                tUCustomLoadListener.onAdLoadError("", "appid、appkey or unitid is empty.");
                return;
            }
            return;
        }
        this.om = 0;
        try {
            if (map.containsKey("nw_rft")) {
                this.om = (int) (Integer.valueOf((String) map.get("nw_rft")).intValue() / 1000.0f);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        final Context applicationContext = context.getApplicationContext();
        GTMTUInitManager.getInstance().initSDK(applicationContext, map, new MediationInitCallback() { // from class: com.thinkup.network.gtm.GTMTUBannerAdapter.1
            @Override // com.thinkup.core.api.MediationInitCallback
            public final void onFail(String str) {
                if (((TUBaseAdInternalAdapter) GTMTUBannerAdapter.this).mLoadListener != null) {
                    ((TUBaseAdInternalAdapter) GTMTUBannerAdapter.this).mLoadListener.onAdLoadError("", str);
                }
            }

            @Override // com.thinkup.core.api.MediationInitCallback
            public final void onSuccess() throws NoSuchAlgorithmException {
                GTMTUBannerAdapter.o(GTMTUBannerAdapter.this, applicationContext, map, map2);
            }
        });
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        return GTMTUInitManager.getInstance().setUserDataConsent(context, z, z2);
    }

    private static int m(Context context, float f) {
        return (int) (f / context.getResources().getDisplayMetrics().density);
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
    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(android.content.Context r7, java.util.Map<java.lang.String, java.lang.Object> r8, java.util.Map<java.lang.String, java.lang.Object> r9) throws java.security.NoSuchAlgorithmException {
        /*
            r6 = this;
            com.mbridge.msdk.out.MBBannerView r0 = new com.mbridge.msdk.out.MBBannerView
            r0.<init>(r7)
            r6.o = r0
            com.mbridge.msdk.out.BannerSize r0 = new com.mbridge.msdk.out.BannerSize
            r1 = 4
            r2 = 0
            r0.<init>(r1, r2, r2)
            java.lang.String r0 = r6.o0
            int r3 = r0.hashCode()
            r4 = -1
            switch(r3) {
                case -559799608: goto L45;
                case 109549001: goto L35;
                case 1507809730: goto L2e;
                case 1507809854: goto L19;
                default: goto L18;
            }
        L18:
            goto L5a
        L19:
            java.lang.String r3 = "320x90"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5a
            com.mbridge.msdk.out.BannerSize r0 = new com.mbridge.msdk.out.BannerSize
            r1 = 1
            r0.<init>(r1, r2, r2)
            r1 = 1119092736(0x42b40000, float:90.0)
            int r1 = o(r7, r1)
            goto L65
        L2e:
            java.lang.String r3 = "320x50"
            boolean r0 = r0.equals(r3)
            goto L5a
        L35:
            java.lang.String r3 = "smart"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5a
            com.mbridge.msdk.out.BannerSize r0 = new com.mbridge.msdk.out.BannerSize
            r1 = 3
            r0.<init>(r1, r2, r2)
            r1 = r4
            goto L65
        L45:
            java.lang.String r3 = "300x250"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5a
            com.mbridge.msdk.out.BannerSize r0 = new com.mbridge.msdk.out.BannerSize
            r1 = 2
            r0.<init>(r1, r2, r2)
            r1 = 1132068864(0x437a0000, float:250.0)
            int r1 = o(r7, r1)
            goto L65
        L5a:
            com.mbridge.msdk.out.BannerSize r0 = new com.mbridge.msdk.out.BannerSize
            r0.<init>(r1, r2, r2)
            r1 = 1112014848(0x42480000, float:50.0)
            int r1 = o(r7, r1)
        L65:
            if (r9 == 0) goto L89
            java.lang.String r3 = "key_width"
            int r3 = com.thinkup.core.api.TUInitMediation.getIntFromMap(r9, r3, r4)
            java.lang.String r5 = "key_height"
            int r9 = com.thinkup.core.api.TUInitMediation.getIntFromMap(r9, r5, r4)
            if (r3 <= 0) goto L89
            if (r9 <= 0) goto L89
            com.mbridge.msdk.out.BannerSize r0 = new com.mbridge.msdk.out.BannerSize
            float r1 = (float) r3
            int r1 = m(r7, r1)
            float r4 = (float) r9
            int r7 = m(r7, r4)
            r4 = 5
            r0.<init>(r4, r1, r7)
            r1 = r9
            r4 = r3
        L89:
            com.mbridge.msdk.out.MBBannerView r7 = r6.o
            java.lang.String r9 = r6.n
            java.lang.String r3 = r6.m
            r7.init(r0, r9, r3)
            com.mbridge.msdk.out.MBBannerView r7 = r6.o
            android.view.ViewGroup$LayoutParams r9 = new android.view.ViewGroup$LayoutParams
            r9.<init>(r4, r1)
            r7.setLayoutParams(r9)
            com.mbridge.msdk.out.MBBannerView r7 = r6.o
            com.thinkup.network.gtm.GTMTUBannerAdapter$2 r9 = new com.thinkup.network.gtm.GTMTUBannerAdapter$2
            r9.<init>()
            r7.setBannerAdListener(r9)
            int r7 = r6.om
            if (r7 <= 0) goto Lb0
            com.mbridge.msdk.out.MBBannerView r9 = r6.o
            r9.setRefreshTime(r7)
            goto Lb5
        Lb0:
            com.mbridge.msdk.out.MBBannerView r7 = r6.o
            r7.setRefreshTime(r2)
        Lb5:
            java.lang.String r7 = r6.oo
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 != 0) goto Lcd
            com.thinkup.network.gtm.GTMTUInitManager r7 = com.thinkup.network.gtm.GTMTUInitManager.getInstance()
            r9 = 7
            r7.setCustomInfo(r9, r8)
            com.mbridge.msdk.out.MBBannerView r7 = r6.o
            java.lang.String r8 = r6.oo
            r7.loadFromBid(r8)
            return
        Lcd:
            com.thinkup.network.gtm.GTMTUInitManager r7 = com.thinkup.network.gtm.GTMTUInitManager.getInstance()
            r9 = 8
            r7.setCustomInfo(r9, r8)
            com.mbridge.msdk.out.MBBannerView r7 = r6.o
            r7.load()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.gtm.GTMTUBannerAdapter.o(android.content.Context, java.util.Map, java.util.Map):void");
    }

    private static int o(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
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
    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void o(com.thinkup.network.gtm.GTMTUBannerAdapter r6, android.content.Context r7, java.util.Map r8, java.util.Map r9) throws java.security.NoSuchAlgorithmException {
        /*
            com.mbridge.msdk.out.MBBannerView r0 = new com.mbridge.msdk.out.MBBannerView
            r0.<init>(r7)
            r6.o = r0
            com.mbridge.msdk.out.BannerSize r0 = new com.mbridge.msdk.out.BannerSize
            r1 = 4
            r2 = 0
            r0.<init>(r1, r2, r2)
            java.lang.String r0 = r6.o0
            int r3 = r0.hashCode()
            r4 = -1
            switch(r3) {
                case -559799608: goto L45;
                case 109549001: goto L35;
                case 1507809730: goto L2e;
                case 1507809854: goto L19;
                default: goto L18;
            }
        L18:
            goto L5a
        L19:
            java.lang.String r3 = "320x90"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5a
            com.mbridge.msdk.out.BannerSize r0 = new com.mbridge.msdk.out.BannerSize
            r1 = 1
            r0.<init>(r1, r2, r2)
            r1 = 1119092736(0x42b40000, float:90.0)
            int r1 = o(r7, r1)
            goto L65
        L2e:
            java.lang.String r3 = "320x50"
            boolean r0 = r0.equals(r3)
            goto L5a
        L35:
            java.lang.String r3 = "smart"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5a
            com.mbridge.msdk.out.BannerSize r0 = new com.mbridge.msdk.out.BannerSize
            r1 = 3
            r0.<init>(r1, r2, r2)
            r1 = r4
            goto L65
        L45:
            java.lang.String r3 = "300x250"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5a
            com.mbridge.msdk.out.BannerSize r0 = new com.mbridge.msdk.out.BannerSize
            r1 = 2
            r0.<init>(r1, r2, r2)
            r1 = 1132068864(0x437a0000, float:250.0)
            int r1 = o(r7, r1)
            goto L65
        L5a:
            com.mbridge.msdk.out.BannerSize r0 = new com.mbridge.msdk.out.BannerSize
            r0.<init>(r1, r2, r2)
            r1 = 1112014848(0x42480000, float:50.0)
            int r1 = o(r7, r1)
        L65:
            if (r9 == 0) goto L89
            java.lang.String r3 = "key_width"
            int r3 = com.thinkup.core.api.TUInitMediation.getIntFromMap(r9, r3, r4)
            java.lang.String r5 = "key_height"
            int r9 = com.thinkup.core.api.TUInitMediation.getIntFromMap(r9, r5, r4)
            if (r3 <= 0) goto L89
            if (r9 <= 0) goto L89
            com.mbridge.msdk.out.BannerSize r0 = new com.mbridge.msdk.out.BannerSize
            float r1 = (float) r3
            int r1 = m(r7, r1)
            float r4 = (float) r9
            int r7 = m(r7, r4)
            r4 = 5
            r0.<init>(r4, r1, r7)
            r1 = r9
            r4 = r3
        L89:
            com.mbridge.msdk.out.MBBannerView r7 = r6.o
            java.lang.String r9 = r6.n
            java.lang.String r3 = r6.m
            r7.init(r0, r9, r3)
            com.mbridge.msdk.out.MBBannerView r7 = r6.o
            android.view.ViewGroup$LayoutParams r9 = new android.view.ViewGroup$LayoutParams
            r9.<init>(r4, r1)
            r7.setLayoutParams(r9)
            com.mbridge.msdk.out.MBBannerView r7 = r6.o
            com.thinkup.network.gtm.GTMTUBannerAdapter$2 r9 = new com.thinkup.network.gtm.GTMTUBannerAdapter$2
            r9.<init>()
            r7.setBannerAdListener(r9)
            int r7 = r6.om
            if (r7 <= 0) goto Lb0
            com.mbridge.msdk.out.MBBannerView r9 = r6.o
            r9.setRefreshTime(r7)
            goto Lb5
        Lb0:
            com.mbridge.msdk.out.MBBannerView r7 = r6.o
            r7.setRefreshTime(r2)
        Lb5:
            java.lang.String r7 = r6.oo
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 != 0) goto Lcd
            com.thinkup.network.gtm.GTMTUInitManager r7 = com.thinkup.network.gtm.GTMTUInitManager.getInstance()
            r9 = 7
            r7.setCustomInfo(r9, r8)
            com.mbridge.msdk.out.MBBannerView r7 = r6.o
            java.lang.String r6 = r6.oo
            r7.loadFromBid(r6)
            return
        Lcd:
            com.thinkup.network.gtm.GTMTUInitManager r7 = com.thinkup.network.gtm.GTMTUInitManager.getInstance()
            r9 = 8
            r7.setCustomInfo(r9, r8)
            com.mbridge.msdk.out.MBBannerView r6 = r6.o
            r6.load()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.gtm.GTMTUBannerAdapter.o(com.thinkup.network.gtm.GTMTUBannerAdapter, android.content.Context, java.util.Map, java.util.Map):void");
    }
}
