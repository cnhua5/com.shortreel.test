package com.thinkup.network.facebook;

import android.view.View;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.NativeBannerAdView;

/* loaded from: classes7.dex */
public class FacebookTUNativeBannerExpressAd extends FacebookTUBaseNativeAd<NativeBannerAd> {
    View mm;
    private final String mn;
    NativeBannerAdView.Type mo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public FacebookTUNativeBannerExpressAd(android.content.Context r3, com.facebook.ads.NativeBannerAd r4, java.lang.String r5) {
        /*
            r2 = this;
            r0 = 1
            r2.<init>(r3, r4, r0)
            java.lang.Class<com.thinkup.network.facebook.FacebookTUNativeBannerExpressAd> r3 = com.thinkup.network.facebook.FacebookTUNativeBannerExpressAd.class
            java.lang.String r3 = r3.getSimpleName()
            r2.mn = r3
            com.facebook.ads.NativeBannerAdView$Type r3 = com.facebook.ads.NativeBannerAdView.Type.HEIGHT_50
            r2.mo = r3
            r5.getClass()
            int r4 = r5.hashCode()
            r1 = -1
            switch(r4) {
                case 1691: goto L31;
                case 48625: goto L28;
                case 48687: goto L1d;
                default: goto L1b;
            }
        L1b:
            r0 = r1
            goto L3b
        L1d:
            java.lang.String r4 = "120"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L26
            goto L1b
        L26:
            r0 = 2
            goto L3b
        L28:
            java.lang.String r4 = "100"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L3b
            goto L1b
        L31:
            java.lang.String r4 = "50"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L3a
            goto L1b
        L3a:
            r0 = 0
        L3b:
            switch(r0) {
                case 0: goto L49;
                case 1: goto L44;
                case 2: goto L3f;
                default: goto L3e;
            }
        L3e:
            return
        L3f:
            com.facebook.ads.NativeBannerAdView$Type r3 = com.facebook.ads.NativeBannerAdView.Type.HEIGHT_120
            r2.mo = r3
            return
        L44:
            com.facebook.ads.NativeBannerAdView$Type r3 = com.facebook.ads.NativeBannerAdView.Type.HEIGHT_100
            r2.mo = r3
            return
        L49:
            r2.mo = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.facebook.FacebookTUNativeBannerExpressAd.<init>(android.content.Context, com.facebook.ads.NativeBannerAd, java.lang.String):void");
    }

    @Override // com.thinkup.network.facebook.FacebookTUBaseNativeAd, com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        T t;
        try {
            if (!this.n || (t = this.o) == 0 || !(t instanceof NativeBannerAd)) {
                return null;
            }
            if (this.mm == null) {
                this.mm = NativeBannerAdView.render(this.m, (NativeBannerAd) t, this.mo);
            }
            return this.mm;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
