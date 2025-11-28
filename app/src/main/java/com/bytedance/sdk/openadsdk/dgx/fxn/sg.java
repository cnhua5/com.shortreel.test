package com.bytedance.sdk.openadsdk.dgx.fxn;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.ils;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class sg extends com.bytedance.sdk.component.fxn.hm<JSONObject, JSONObject> {
    private final ils fxn;
    private final String kg;

    public sg(String str, ils ilsVar) {
        this.fxn = ilsVar;
        this.kg = str;
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, ils ilsVar) {
        cklVar.fxn("appInfo", new sg("appInfo", ilsVar));
        cklVar.fxn("adInfo", new sg("adInfo", ilsVar));
        cklVar.fxn("sendLog", new sg("sendLog", ilsVar));
        cklVar.fxn("playable_style", new sg("playable_style", ilsVar));
        cklVar.fxn("getTemplateInfo", new sg("getTemplateInfo", ilsVar));
        cklVar.fxn("getTeMaiAds", new sg("getTeMaiAds", ilsVar));
        cklVar.fxn("isViewable", new sg("isViewable", ilsVar));
        cklVar.fxn("getScreenSize", new sg("getScreenSize", ilsVar));
        cklVar.fxn("getCloseButtonInfo", new sg("getCloseButtonInfo", ilsVar));
        cklVar.fxn("getVolume", new sg("getVolume", ilsVar));
        cklVar.fxn("removeLoading", new sg("removeLoading", ilsVar));
        cklVar.fxn("sendReward", new sg("sendReward", ilsVar));
        cklVar.fxn("subscribe_app_ad", new sg("subscribe_app_ad", ilsVar));
        cklVar.fxn("download_app_ad", new sg("download_app_ad", ilsVar));
        cklVar.fxn("cancel_download_app_ad", new sg("cancel_download_app_ad", ilsVar));
        cklVar.fxn("unsubscribe_app_ad", new sg("unsubscribe_app_ad", ilsVar));
        cklVar.fxn("landscape_click", new sg("landscape_click", ilsVar));
        cklVar.fxn("clickEvent", new sg("clickEvent", ilsVar));
        cklVar.fxn("renderDidFinish", new sg("renderDidFinish", ilsVar));
        cklVar.fxn("dynamicTrack", new sg("dynamicTrack", ilsVar));
        cklVar.fxn("skipVideo", new sg("skipVideo", ilsVar));
        cklVar.fxn("muteVideo", new sg("muteVideo", ilsVar));
        cklVar.fxn("changeVideoState", new sg("changeVideoState", ilsVar));
        cklVar.fxn("getCurrentVideoState", new sg("getCurrentVideoState", ilsVar));
        cklVar.fxn("send_temai_product_ids", new sg("send_temai_product_ids", ilsVar));
        cklVar.fxn("getMaterialMeta", new sg("getMaterialMeta", ilsVar));
        cklVar.fxn("endcard_load", new sg("endcard_load", ilsVar));
        cklVar.fxn("pauseWebView", new sg("pauseWebView", ilsVar));
        cklVar.fxn("pauseWebViewTimers", new sg("pauseWebViewTimers", ilsVar));
        cklVar.fxn("webview_time_track", new sg("webview_time_track", ilsVar));
        cklVar.fxn("openPrivacy", new sg("openPrivacy", ilsVar));
        cklVar.fxn("openAdLandPageLinks", new sg("openAdLandPageLinks", ilsVar));
        cklVar.fxn("getNativeSiteCustomData", new sg("getNativeSiteCustomData", ilsVar));
        cklVar.fxn("close", new sg("close", ilsVar));
    }

    @Override // com.bytedance.sdk.component.fxn.hm
    @Nullable
    public JSONObject fxn(String str, @NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        ils.kg kgVar = new ils.kg();
        kgVar.fxn = NotificationCompat.CATEGORY_CALL;
        kgVar.gff = this.kg;
        kgVar.hm = jSONObject;
        return this.fxn.fxn(kgVar, 3);
    }
}
