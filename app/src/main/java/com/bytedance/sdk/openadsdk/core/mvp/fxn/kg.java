package com.bytedance.sdk.openadsdk.core.mvp.fxn;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mvp.kg.gff;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.thinkup.expressad.foundation.o0.on;
import java.io.File;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class kg {
    public fxn bh;
    public int fxn;
    protected int gff;
    protected double hm;
    protected final Context kg;
    public int rb;

    public static class fxn {
        public int fxn;
        public boolean gff;
        public int kg;
    }

    public kg(Context context, int i, int i2) {
        this.gff = 0;
        this.hm = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (i2 > 0 && i > 0) {
            this.hm = i / i2;
        }
        float fTw = wc.tw(context);
        if (fTw != 0.0f && i > 0) {
            this.gff = (int) (i / fTw);
        }
        this.kg = context.getApplicationContext();
    }

    public abstract com.bytedance.sdk.openadsdk.core.mvp.fxn fxn(String str, File file, List<gff> list);

    public void fxn(Exception exc, int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(on.mo, exc.getMessage());
            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
            com.bytedance.sdk.openadsdk.ckl.gff.fxn().fxn("load_vast", jSONObject);
        } catch (Exception unused) {
        }
    }

    public boolean fxn(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return Integer.parseInt(str) < 2;
        } catch (NumberFormatException unused) {
            return true;
        }
    }

    public String fxn(String str, List<gff> list) throws JSONException {
        int i = this.fxn;
        String strHm = null;
        if (i >= 5) {
            return null;
        }
        this.fxn = i + 1;
        if (str == null) {
            return null;
        }
        try {
            com.bytedance.sdk.component.sg.kg.kg kgVarGff = com.bytedance.sdk.openadsdk.je.kg.kg().gff().gff();
            kgVarGff.kg(str);
            com.bytedance.sdk.component.sg.kg kgVarFxn = kgVarGff.fxn();
            strHm = kgVarFxn.hm();
            kgVarFxn.fxn();
            return strHm;
        } catch (Exception e) {
            fxn(e, 0);
            if (!list.isEmpty()) {
                gff.kg((jz) null, list, com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.WRAPPER_TIMEOUT, -1L, (String) null, (String) null);
            }
            return strHm;
        }
    }
}
