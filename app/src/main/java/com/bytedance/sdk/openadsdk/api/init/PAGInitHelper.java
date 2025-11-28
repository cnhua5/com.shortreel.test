package com.bytedance.sdk.openadsdk.api.init;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.fxn.kg.kg;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.common.rb;
import com.bytedance.sdk.openadsdk.core.fxn.fxn;
import com.bytedance.sdk.openadsdk.core.gff;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.mvp;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.multipro.hm.hm;
import com.bytedance.sdk.openadsdk.utils.rz;
import com.bytedance.sdk.openadsdk.utils.uhw;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class PAGInitHelper {
    public static final List<PAGSdk.PAGInitCallback> CALLBACK_LIST = new ArrayList();
    public static float animationScale = 1.0f;

    private static void fxn() {
        gff.fxn().fxn("uuid", uhw.fxn());
    }

    public static void initAPM() {
        if (rb.fxn()) {
            return;
        }
        try {
            String strHm = jq.kg().hm();
            if (TextUtils.isEmpty(strHm)) {
                return;
            }
            ApmHelper.initApm(rmu.fxn(), new PAGConfig.Builder().appId(strHm).build());
        } catch (Exception unused) {
        }
    }

    public static void initAnimationScale(Context context) {
        try {
            float f = Settings.System.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            animationScale = f;
            if (f <= 0.0f) {
                animationScale = 1.0f;
            }
        } catch (Throwable unused) {
            animationScale = 1.0f;
        }
    }

    public static void initMemoryData() {
        rmu.hm();
        hm.fxn("ttopenadsdk", "a", 0);
        hm.fxn("sp_global_file", "a", 0);
        hm.fxn("sp_global_privacy", "a", 0);
        hm.fxn("sp_global_app_id", "a", 0);
        hm.fxn("sp_global_icon_id", "a", 0);
        hm.fxn("tpl_fetch_model", "a", 0);
        hm.fxn("tt_sp", "a", 0);
        hm.fxn("tt_sdk_event_net_ad", "a", 0);
        hm.fxn("tt_sdk_event_net_state", "a", 0);
        hm.fxn("tt_sdk_event_net_trail", "a", 0);
        hm.fxn("tt_sdk_event_db_ad", "a", 0);
        hm.fxn("tt_sdk_event_db_state", "a", 0);
        hm.fxn("tt_sdk_event_db_trail", "a", 0);
        hm.fxn("pag_sp_bad_par", KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID);
        hm.fxn("pag_sp_bad_par", "gaid");
    }

    public static void maybeAsyncInitTask(Context context) {
        fxn.fxn(context);
        rz.fxn();
        wc.fxn(context);
        fxn();
        rmu.rb();
        String strFxn = mvp.fxn(context);
        com.bytedance.sdk.openadsdk.core.hie.gff.kg(strFxn);
        com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(strFxn, true);
        kg.fxn();
        com.bytedance.sdk.openadsdk.core.rlu.gff.fxn.fxn().kg();
        initAnimationScale(context);
    }
}
