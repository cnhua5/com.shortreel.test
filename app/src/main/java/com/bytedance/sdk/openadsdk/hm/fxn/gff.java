package com.bytedance.sdk.openadsdk.hm.fxn;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.bx;
import com.bytedance.sdk.openadsdk.utils.ggo;
import com.bytedance.sdk.openadsdk.utils.mve;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.expressad.foundation.o0.on;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gff {
    private long fxn;
    private final Context gff;
    private final boolean hm;
    private int kg;
    private final String rb;

    public static class fxn {
        private static final gff fxn = new gff();
    }

    public /* synthetic */ gff(AnonymousClass1 anonymousClass1) {
        this();
    }

    private String bh() {
        StringBuilder sb = new StringBuilder();
        try {
            if (mve.rb()) {
                sb.append("MIUI-");
            } else if (mve.kg()) {
                sb.append("FLYME-");
            } else {
                String strZu = mve.zu();
                if (mve.fxn(strZu)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strZu)) {
                    sb.append(strZu);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    public static gff fxn() {
        return fxn.fxn;
    }

    private boolean gff() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private int hm() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / Constants.ONE_HOUR;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    private String rb() {
        return DeviceUtils.gff(this.gff) ? "tv" : DeviceUtils.kg(this.gff) ? "android_pad" : "android";
    }

    public List<com.bytedance.sdk.openadsdk.hm.fxn> kg(List<com.bytedance.sdk.openadsdk.hm.fxn> list) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.hm.fxn fxnVar : list) {
            try {
                JSONObject jSONObjectGff = fxnVar.gff();
                jSONObjectGff.putOpt("_ad_staging_flag", 1);
                arrayList.add(new com.bytedance.sdk.openadsdk.hm.fxn(fxnVar.fxn, jSONObjectGff));
            } catch (Exception e) {
                dx.gff("AdLogParamsGenerate", e.getMessage());
            }
        }
        return arrayList;
    }

    private gff() {
        this.hm = gff();
        this.gff = rmu.fxn().getApplicationContext();
        this.rb = rb();
    }

    public String fxn(List<com.bytedance.sdk.openadsdk.hm.fxn> list) {
        return qhf.rb((list.size() <= 0 || list.get(0) == null || list.get(0).gff() == null) ? "" : list.get(0).gff().optString("app_log_url"));
    }

    private void fxn(com.bytedance.sdk.openadsdk.hm.fxn fxnVar, boolean z) {
        if (fxnVar == null) {
            return;
        }
        try {
            String strOptString = z ? fxnVar.gff().optJSONObject("params").optString("log_extra", "") : fxnVar.gff().optString("log_extra", "");
            long jFxn = jz.fxn(strOptString);
            int iHm = jz.hm(strOptString);
            if (jFxn == 0) {
                jFxn = this.fxn;
            }
            this.fxn = jFxn;
            if (iHm == 0) {
                iHm = this.kg;
            }
            this.kg = iHm;
        } catch (Exception e) {
            dx.gff("AdLogParamsGenerate", "getInfoFromLogExtra exception", e.getMessage());
        }
    }

    @SuppressLint({"HardwareIds"})
    public JSONObject kg() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ua", qhf.hm());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_version", qhf.tw());
            jSONObject.put("sim_op", fxn(this.gff));
            jSONObject.put("root", this.hm ? 1 : 0);
            jSONObject.put("timezone", hm());
            jSONObject.put("access", bx.fxn(this.gff));
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, this.rb);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, wc.rb(this.gff) + TextureRenderKeys.KEY_IS_X + wc.gff(this.gff));
            jSONObject.put("display_density", fxn(wc.hie(this.gff)));
            jSONObject.put("density_dpi", wc.hie(this.gff));
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPID, "1371");
            jSONObject.put("device_id", com.bytedance.sdk.openadsdk.core.mvp.fxn(this.gff));
            jSONObject.put("rom", bh());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("ut", this.kg);
            jSONObject.put("uid", this.fxn);
            jSONObject.put("google_aid", com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().kg());
            jSONObject.put("locale_language", DeviceUtils.hm());
            jSONObject.put("screen_bright", Math.ceil(DeviceUtils.rb() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", !DeviceUtils.kg() ? 1 : 0);
            com.bytedance.sdk.openadsdk.core.settings.bh bhVarHm = rmu.hm();
            jSONObject.put("force_language", com.bytedance.sdk.component.utils.jz.fxn(this.gff, "tt_choose_language"));
            if (bhVarHm.ke("mnc")) {
                jSONObject.put("mnc", ggo.gff());
            }
            if (bhVarHm.ke("mcc")) {
                jSONObject.put("mcc", ggo.kg());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public JSONObject fxn(List<com.bytedance.sdk.openadsdk.hm.fxn> list, long j, JSONObject jSONObject, boolean z) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            fxn(list.get(0), z);
            jSONObject2.put(on.mm, jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.hm.fxn> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().fxn(z));
            }
            if (z) {
                jSONObject2.put("event_v3", jSONArray);
                jSONObject2.put("magic_tag", "ss_app_log");
            } else {
                jSONObject2.put("event", jSONArray);
            }
            jSONObject2.put("_gen_time", j);
            jSONObject2.put("local_time", j / 1000);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public List<com.bytedance.sdk.openadsdk.hm.fxn> fxn(List<com.bytedance.sdk.openadsdk.hm.fxn> list, boolean z) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.hm.fxn fxnVar : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectGff = fxnVar.gff();
                jSONObject.putOpt("event", jSONObjectGff.optString("label"));
                long jOptLong = jSONObjectGff.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(jOptLong));
                jSONObject.putOpt("datetime", com.bytedance.sdk.openadsdk.hm.bh.gff.format(new Date(jOptLong)));
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> itKeys = jSONObjectGff.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.equals(next, "label")) {
                        jSONObject2.putOpt(next, jSONObjectGff.opt(next));
                    }
                }
                if (z) {
                    jSONObject2.putOpt("_ad_staging_flag", 3);
                }
                jSONObject.putOpt("params", jSONObject2);
                arrayList.add(new com.bytedance.sdk.openadsdk.hm.bh(fxnVar.fxn, jSONObject));
            } catch (Exception e) {
                dx.gff("AdLogParamsGenerate", e.getMessage());
            }
        }
        return arrayList;
    }

    private String fxn(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            return telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    private String fxn(int i) {
        if (i == 120) {
            return "ldpi";
        }
        if (i == 160) {
            return "mdpi";
        }
        if (i == 240) {
            return "hdpi";
        }
        if (i == 320) {
            return "xhdpi";
        }
        if (i == 480) {
            return "xxhdpi";
        }
        if (i != 640) {
            return "mdpi";
        }
        return "xxxhdpi";
    }
}
