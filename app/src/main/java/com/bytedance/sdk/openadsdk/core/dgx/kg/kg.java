package com.bytedance.sdk.openadsdk.core.dgx.kg;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class kg extends com.bytedance.adsdk.ugeno.jq.bh.kg {
    private String oox;
    private String vkm;

    public kg(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.jq.bh.kg
    public void dgx(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, AbstractJsonLexerKt.NULL)) {
            str = "";
        }
        if (TextUtils.isEmpty(this.oox) || TextUtils.equals(this.oox, AbstractJsonLexerKt.NULL)) {
            this.oox = "";
        }
        if (TextUtils.isEmpty(this.vkm) || TextUtils.equals(this.vkm, AbstractJsonLexerKt.NULL)) {
            this.vkm = "";
        }
        String str2 = this.vkm + str + this.oox;
        ((com.bytedance.adsdk.ugeno.jq.bh.kg) this).fxn = str2;
        ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).setText(str2);
        try {
            float f = this.rz ? this.mve : this.ke;
            float f2 = this.ils ? this.zn : this.ke;
            float fMeasureText = ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).getPaint().measureText(((com.bytedance.adsdk.ugeno.jq.bh.kg) this).fxn);
            if (fMeasureText >= 0.0f) {
                rb((int) (f + fMeasureText + f2));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jq.bh.kg, com.bytedance.adsdk.ugeno.kg.gff
    public void fxn(String str, String str2) {
        super.fxn(str, str2);
        str.getClass();
        if (str.equals(TtmlNode.ANNOTATION_POSITION_BEFORE)) {
            this.vkm = str2;
        } else if (str.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
            this.oox = str2;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jq.bh.kg, com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException {
        super.kg();
        if (TextUtils.isEmpty(this.oox) || TextUtils.equals(this.oox, AbstractJsonLexerKt.NULL)) {
            this.oox = "";
        }
        if (TextUtils.isEmpty(this.vkm) || TextUtils.equals(this.vkm, AbstractJsonLexerKt.NULL)) {
            this.vkm = "";
        }
        String str = this.vkm + this.oox;
        ((com.bytedance.adsdk.ugeno.jq.bh.kg) this).fxn = str;
        ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).setText(str);
        ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).setGravity(17);
    }
}
