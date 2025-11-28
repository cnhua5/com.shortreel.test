package com.thinkup.network.onlineapi;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.basead.om.o;
import com.thinkup.basead.ui.OwnNativeTUView;
import com.thinkup.nativead.api.TUNativePrepareExInfo;
import com.thinkup.nativead.api.TUNativePrepareInfo;
import com.thinkup.nativead.unitgroup.api.CustomNativeAd;

/* loaded from: classes7.dex */
public class OnlineApiTUNativeAd extends CustomNativeAd {
    Context m;
    View n;
    o o;

    /* JADX WARN: Removed duplicated region for block: B:15:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public OnlineApiTUNativeAd(android.content.Context r3, com.thinkup.basead.om.o r4) {
        /*
            r2 = this;
            r2.<init>()
            android.content.Context r3 = r3.getApplicationContext()
            r2.m = r3
            r2.o = r4
            com.thinkup.network.onlineapi.OnlineApiTUNativeAd$1 r3 = new com.thinkup.network.onlineapi.OnlineApiTUNativeAd$1
            r3.<init>()
            r4.o(r3)
            com.thinkup.basead.om.o r3 = r2.o
            com.thinkup.core.common.on.ooo r3 = r3.o()
            java.util.Map r3 = com.thinkup.basead.o0.o(r3)
            r2.setNetworkInfoMap(r3)
            com.thinkup.basead.om.o r3 = r2.o
            java.lang.String r3 = r3.m0()
            r2.setAdChoiceIconUrl(r3)
            com.thinkup.basead.om.o r3 = r2.o
            java.lang.String r3 = r3.n()
            r2.setTitle(r3)
            com.thinkup.basead.om.o r3 = r2.o
            java.lang.String r3 = r3.o0()
            r2.setDescriptionText(r3)
            com.thinkup.basead.om.o r3 = r2.o
            java.lang.String r3 = r3.om()
            r2.setIconImageUrl(r3)
            com.thinkup.basead.om.o r3 = r2.o
            java.lang.String r3 = r3.on()
            r2.setMainImageUrl(r3)
            com.thinkup.basead.om.o r3 = r2.o
            java.lang.String r3 = r3.oo()
            r2.setCallToActionText(r3)
            com.thinkup.basead.om.o r3 = r2.o
            boolean r3 = r3.nn()
            if (r3 == 0) goto L68
            com.thinkup.network.adx.AdxAppInfo r3 = new com.thinkup.network.adx.AdxAppInfo
            com.thinkup.basead.om.o r4 = r2.o
            r3.<init>(r4)
            r2.setAdAppInfo(r3)
        L68:
            com.thinkup.basead.om.o r3 = r2.o
            int r3 = r3.omm()
            r4 = 1
            if (r3 == r4) goto L7f
            r0 = 2
            if (r3 == r0) goto L7b
            r1 = 3
            if (r3 == r1) goto L7b
            r0 = 4
            if (r3 == r0) goto L7f
            goto L82
        L7b:
            r2.setNativeInteractionType(r0)
            goto L82
        L7f:
            r2.setNativeInteractionType(r4)
        L82:
            com.thinkup.basead.om.o r3 = r2.o
            int r3 = r3.om0()
            r2.setMainImageWidth(r3)
            com.thinkup.basead.om.o r3 = r2.o
            int r3 = r3.omo()
            r2.setMainImageHeight(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.onlineapi.OnlineApiTUNativeAd.<init>(android.content.Context, com.thinkup.basead.om.o):void");
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void clear(View view) {
        o oVar = this.o;
        if (oVar != null) {
            oVar.o0o();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void destroy() {
        o oVar = this.o;
        if (oVar != null) {
            oVar.o((com.thinkup.basead.on.o) null);
            this.o.o0m();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (this.n == null) {
            this.n = this.o.o(this.m, false, null);
        }
        return this.n;
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public ViewGroup getCustomAdContainer() {
        if (this.o != null) {
            return new OwnNativeTUView(this.m);
        }
        return null;
    }

    @Override // com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public int getDownloadStatus() {
        int iOmn;
        o oVar = this.o;
        if (oVar == null || (iOmn = oVar.omn()) < 0) {
            return 0;
        }
        return iOmn;
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o
    public void prepare(View view, TUNativePrepareInfo tUNativePrepareInfo) {
        if (this.o != null) {
            this.o.o(view, tUNativePrepareInfo.getClickViewList(), tUNativePrepareInfo instanceof TUNativePrepareExInfo ? ((TUNativePrepareExInfo) tUNativePrepareInfo).getCreativeClickViewList() : null, tUNativePrepareInfo.getChoiceViewLayoutParams(), tUNativePrepareInfo.getCloseView());
        }
    }
}
