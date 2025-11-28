package com.bytedance.sdk.openadsdk.component.sg;

import android.content.Context;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.sg;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.bh;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.multipro.kg;
import com.thinkup.expressad.foundation.o0.oo0;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {
    public static File fxn(String str) {
        return new File(CacheDirFactory.getICacheDir(0).kg() + File.separator + str);
    }

    public static File kg(String str) {
        return fxn(rmu.fxn(), bh.fxn(rmu.fxn()).kg(), str);
    }

    public static File fxn(Context context, String str, String str2) {
        return sg.fxn(context, kg.gff(), str, str2);
    }

    public static void fxn(File file) {
        if (file == null) {
            return;
        }
        try {
            sg.kg(file);
        } catch (Throwable unused) {
        }
    }

    public static void fxn(Context context) {
        try {
            bh.fxn(context).fxn();
        } catch (Throwable unused) {
        }
    }

    public static String fxn() {
        return sg.fxn(rmu.fxn(), kg.gff(), bh.fxn(rmu.fxn()).kg()).getAbsolutePath();
    }

    public static void fxn(JSONObject jSONObject, int i, boolean z) throws JSONException {
        try {
            String strTw = jq.kg().tw();
            int iJq = jq.kg().jq();
            JSONObject jSONObject2 = jSONObject.getJSONObject(oo0.oo0m);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("app_name", strTw);
            if (!z) {
                jSONObject3.put("app_icon_id", "@".concat(String.valueOf(iJq)));
            } else if (jq.kg().jq() != 0) {
                jSONObject3.put("app_icon_id", "local://pag_open_icon_id");
            }
            jSONObject2.put("open_app_info", jSONObject3);
            if (jSONObject2.optJSONObject("video") == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", rmu.hm().iwp(String.valueOf(i)));
                jSONObject2.put("video", jSONObject4);
            }
        } catch (Exception e) {
            dx.gff("TTAppOpenUtils", e.getMessage());
        }
    }

    public static int fxn(jz jzVar, int i) {
        return i - jzVar.ojs();
    }
}
