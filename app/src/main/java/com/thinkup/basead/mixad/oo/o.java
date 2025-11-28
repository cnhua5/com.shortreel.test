package com.thinkup.basead.mixad.oo;

import android.util.Log;
import com.thinkup.core.api.TUAdAppInfo;
import com.thinkup.core.common.mn.on.o0;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class o extends ooo implements Serializable {
    final String o;

    public o(o0 o0Var) {
        String simpleName = o.class.getSimpleName();
        this.o = simpleName;
        nn(o0Var.getIconImageUrl());
        Double starRating = o0Var.getStarRating();
        if (starRating != null) {
            mo(starRating.intValue());
        }
        o0o(o0Var.getMainImageUrl());
        no(o0Var.getTitle());
        o0n(o0Var.getCallToActionText());
        nm(o0Var.getDescriptionText());
        o0m(o0Var.getAdChoiceIconUrl());
        o(o0Var.getAdLogo());
        m0o(o0Var.getAdFrom());
        m00(o0Var.getWarning());
        onn(o0Var.getDomain());
        TUAdAppInfo adAppInfo = o0Var.getAdAppInfo();
        if (adAppInfo != null) {
            if (o0n.m().m00()) {
                Log.i(simpleName, "AdAppInfo:" + o0Var.getAdAppInfo().toString());
            }
            omm(adAppInfo.getPublisher());
            omn(adAppInfo.getAppVersion());
            on0(adAppInfo.getAppPrivacyUrl());
            ono(adAppInfo.getAppPermissonUrl());
            n(adAppInfo.getFunctionUrl());
        }
        n(new n(o0Var));
    }

    @Override // com.thinkup.core.common.on.ooo
    public final int m() {
        return 10;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final boolean n() {
        return true;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final List<String> o(oon oonVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(on0());
        return arrayList;
    }

    public String toString() {
        return "ThirdPartyAdContent{, offerId='" + this.no + "', creativeId='" + this.nm + "', title='" + this.nn + "', desc='" + this.o00 + "', iconUrl='" + this.o0o + "', mainImageUrl='" + this.o0m + "', endCardImageUrl='" + this.o0n + "', adChoiceUrl='" + this.oo0 + "', ctaText='" + this.ooo + "', videoUrl='" + this.oom + "', previewUrl='" + this.oon + "', deeplinkUrl='" + this.om0 + "', clickUrl='" + this.omo + "', pkgName='" + this.omm + "', unitType=" + this.omn + ", clickType=" + this.onm + ", rating=" + this.onn + ", adLogoTitle='" + this.m00 + "', offerNetworkFirmId=" + this.m0o + ", jumpUrl='" + this.m0m + "', publisher='" + this.m0n + "', appVersion='" + this.mo0 + "', privacyUrl='" + this.moo + "', permissionUrl='" + this.mom + "', functionUrl='" + this.mon + "', templateVersion='" + this.mm0 + "', adLogo=" + this.mmo + ", baseAdSetting=" + this.mmm + ", requestId='" + this.mmn + "', webControlObject='" + this.mn0 + "', protocolType=" + this.mno + ", offerHtml='" + this.mnm + "', offerUrl='" + this.mnn + "', wxUserName='" + this.n00 + "', wxPath='" + this.n0o + "', offerWidth=" + this.n0m + ", offerHeight=" + this.n0n + ", mApkDownloadStatus=" + this.no0 + ", mNativeMainImageWidth=" + this.noo + ", mNativeMainImageHeight=" + this.nom + ", mVideoWidth=" + this.non + ", mVideoHeight=" + this.nm0 + ", mVideoDuration=" + this.nmo + ", deeplinkPackageInstallState=" + this.nmm + ", mraidJSUrl='" + this.nn0 + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final List<String> m(oon oonVar) {
        return new ArrayList();
    }

    @Override // com.thinkup.core.common.on.ooo
    public final String o() {
        return "";
    }
}
