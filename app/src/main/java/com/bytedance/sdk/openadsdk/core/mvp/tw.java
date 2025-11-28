package com.bytedance.sdk.openadsdk.core.mvp;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.CreativeType;
import com.iab.omid.library.bytedance2.adsession.ImpressionType;
import com.iab.omid.library.bytedance2.adsession.Owner;
import com.iab.omid.library.bytedance2.adsession.Partner;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes4.dex */
public class tw {
    @NonNull
    public static sg fxn(@NonNull View view, @NonNull Set<hie> set) {
        AdSession adSessionFxn = fxn(CreativeType.VIDEO, set, Owner.NATIVE);
        return new jq(adSessionFxn, AdEvents.createAdEvents(adSessionFxn), view, MediaEvents.createMediaEvents(adSessionFxn));
    }

    public static sg fxn(WebView webView) {
        Partner partnerFxn = rb.fxn();
        if (partnerFxn != null) {
            AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), AdSessionContext.createHtmlAdSessionContext(partnerFxn, webView, "", ""));
            return new sg(adSessionCreateAdSession, AdEvents.createAdEvents(adSessionCreateAdSession), webView);
        }
        throw new IllegalArgumentException("Parameter 'partner' may not be null.");
    }

    private static AdSession fxn(CreativeType creativeType, Set<hie> set, Owner owner) {
        List<VerificationScriptResource> listFxn = fxn(set);
        listFxn.isEmpty();
        Partner partnerFxn = rb.fxn();
        if (partnerFxn == null) {
            return null;
        }
        return AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, owner, false), AdSessionContext.createNativeAdSessionContext(partnerFxn, rb.kg(), listFxn, "", ""));
    }

    private static List<VerificationScriptResource> fxn(Set<hie> set) {
        ArrayList arrayList = new ArrayList();
        for (hie hieVar : set) {
            try {
                if (!TextUtils.isEmpty(hieVar.fxn()) && !TextUtils.isEmpty(hieVar.kg())) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(hieVar.fxn(), hieVar.gff(), hieVar.kg()));
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(hieVar.gff()));
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }
}
