package com.bytedance.adsdk.ugeno.jq.gff;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.jq.hm.gff;
import com.thinkup.expressad.foundation.m0.mn;
import org.json.JSONException;

/* loaded from: classes3.dex */
public abstract class fxn extends gff {
    private int jt;

    public fxn(Context context) {
        super(context);
        this.jt = ViewCompat.MEASURED_STATE_MASK;
    }

    private String rlu(String str) {
        String strDgx = dgx(str);
        return TextUtils.isEmpty(strDgx) ? "" : "local://".concat(String.valueOf(strDgx));
    }

    public abstract String dgx(String str);

    @Override // com.bytedance.adsdk.ugeno.jq.hm.gff, com.bytedance.adsdk.ugeno.kg.gff
    public void fxn(String str, String str2) {
        super.fxn(str, str2);
        str.getClass();
        if (str.equals("textColor")) {
            this.jt = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jq.hm.gff
    public String gff() {
        return mn.n;
    }

    @Override // com.bytedance.adsdk.ugeno.jq.hm.gff, com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException, NumberFormatException {
        ((gff) this).fxn = rlu(((gff) this).fxn);
        super.kg();
        ((com.bytedance.adsdk.ugeno.jq.hm.fxn) this.rb).setColorFilter(this.jt);
        ((com.bytedance.adsdk.ugeno.jq.hm.fxn) this.rb).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }
}
