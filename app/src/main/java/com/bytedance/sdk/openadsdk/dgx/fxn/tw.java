package com.bytedance.sdk.openadsdk.dgx.fxn;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.ils;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class tw extends com.bytedance.sdk.component.fxn.je<JSONObject, JSONObject> {
    public static final HashSet<String> fxn = new HashSet<>(Arrays.asList("appInfo", "adInfo", "sendLog", "playable_style", "getTemplateInfo", "getTeMaiAds", "isViewable", "getScreenSize", "getCloseButtonInfo", "getVolume", "removeLoading", "sendReward", "subscribe_app_ad", "download_app_ad", "cancel_download_app_ad", "unsubscribe_app_ad", "landscape_click", "clickEvent", "renderDidFinish", "dynamicTrack", "skipVideo", "muteVideo", "changeVideoState", "getCurrentVideoState", "send_temai_product_ids", "getMaterialMeta", "endcard_load", "pauseWebView", "pauseWebViewTimers", "webview_time_track", "getDownloadStatus", "openPrivacy", "openAdLandPageLinks", "getNativeSiteCustomData", "close"));
    private final ils kg;

    public tw(ils ilsVar) {
        this.kg = ilsVar;
    }

    public static void fxn(com.bytedance.sdk.component.fxn.ckl cklVar, ils ilsVar) {
        cklVar.fxn(fxn, new tw(ilsVar));
    }

    @Override // com.bytedance.sdk.component.fxn.hm
    @Nullable
    public JSONObject fxn(String str, @NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.fxn.rb rbVar) throws Exception {
        ils.kg kgVar = new ils.kg();
        kgVar.fxn = NotificationCompat.CATEGORY_CALL;
        kgVar.gff = str;
        kgVar.hm = jSONObject;
        return this.kg.fxn(kgVar, 3);
    }
}
