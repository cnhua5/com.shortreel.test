package com.thinkup.network.myoffer;

import android.content.Context;
import android.view.View;
import com.thinkup.basead.m0.oo;
import com.thinkup.basead.on.o;
import com.thinkup.nativead.api.TUNativePrepareExInfo;
import com.thinkup.nativead.api.TUNativePrepareInfo;
import com.thinkup.nativead.unitgroup.api.CustomNativeAd;

/* loaded from: classes7.dex */
public class MyOfferTUNativeAd extends CustomNativeAd {
    Context m;
    View n;
    oo o;

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MyOfferTUNativeAd(android.content.Context r3, com.thinkup.basead.m0.oo r4) {
        /*
            r2 = this;
            r2.<init>()
            android.content.Context r3 = r3.getApplicationContext()
            r2.m = r3
            r2.o = r4
            com.thinkup.network.myoffer.MyOfferTUNativeAd$1 r3 = new com.thinkup.network.myoffer.MyOfferTUNativeAd$1
            r3.<init>()
            r4.o(r3)
            com.thinkup.basead.m0.oo r3 = r2.o
            com.thinkup.core.common.on.n0o r3 = r3.oo()
            java.util.Map r3 = com.thinkup.basead.o0.o(r3)
            r2.setNetworkInfoMap(r3)
            com.thinkup.basead.m0.oo r3 = r2.o
            java.lang.String r3 = r3.mn()
            r2.setAdChoiceIconUrl(r3)
            com.thinkup.basead.m0.oo r3 = r2.o
            java.lang.String r3 = r3.m()
            r2.setTitle(r3)
            com.thinkup.basead.m0.oo r3 = r2.o
            java.lang.String r3 = r3.on()
            r2.setDescriptionText(r3)
            com.thinkup.basead.m0.oo r3 = r2.o
            java.lang.String r3 = r3.mo()
            r2.setIconImageUrl(r3)
            com.thinkup.basead.m0.oo r3 = r2.o
            java.lang.String r3 = r3.mm()
            r2.setMainImageUrl(r3)
            com.thinkup.basead.m0.oo r3 = r2.o
            java.lang.String r3 = r3.m0()
            r2.setCallToActionText(r3)
            com.thinkup.basead.m0.oo r3 = r2.o
            int r3 = r3.o0o()
            r4 = 1
            if (r3 == r4) goto L6d
            r0 = 2
            if (r3 == r0) goto L69
            r1 = 3
            if (r3 == r1) goto L69
            r0 = 4
            if (r3 == r0) goto L6d
            goto L70
        L69:
            r2.setNativeInteractionType(r0)
            goto L70
        L6d:
            r2.setNativeInteractionType(r4)
        L70:
            com.thinkup.basead.m0.oo r3 = r2.o
            int r3 = r3.no()
            r2.setMainImageWidth(r3)
            com.thinkup.basead.m0.oo r3 = r2.o
            int r3 = r3.nm()
            r2.setMainImageHeight(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.myoffer.MyOfferTUNativeAd.<init>(android.content.Context, com.thinkup.basead.m0.oo):void");
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void clear(View view) {
        oo ooVar = this.o;
        if (ooVar != null) {
            ooVar.nn();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void destroy() {
        oo ooVar = this.o;
        if (ooVar != null) {
            ooVar.o((o) null);
            this.o.o00();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (this.n == null) {
            this.n = oo.n0();
        }
        return this.n;
    }

    @Override // com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public int getDownloadStatus() {
        int iO0m;
        oo ooVar = this.o;
        if (ooVar == null || (iO0m = ooVar.o0m()) < 0) {
            return 0;
        }
        return iO0m;
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o
    public void prepare(View view, TUNativePrepareInfo tUNativePrepareInfo) {
        if (this.o != null) {
            this.o.o(view, tUNativePrepareInfo.getClickViewList(), tUNativePrepareInfo instanceof TUNativePrepareExInfo ? ((TUNativePrepareExInfo) tUNativePrepareInfo).getCreativeClickViewList() : null);
        }
    }
}
