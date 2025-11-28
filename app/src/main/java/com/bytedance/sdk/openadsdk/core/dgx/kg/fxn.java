package com.bytedance.sdk.openadsdk.core.dgx.kg;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.jz;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public class fxn extends com.bytedance.adsdk.ugeno.jq.bh.kg {
    public fxn(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.jq.bh.kg
    public void dgx(String str) {
        super.dgx(str);
        if (TextUtils.isEmpty(str) || TextUtils.equals(AbstractJsonLexerKt.NULL, str)) {
            return;
        }
        try {
            String str2 = String.format(jz.fxn(this.kg, "tt_comment_num"), Integer.valueOf(Integer.parseInt(str)));
            ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).setText("(" + str2 + ")");
        } catch (Exception unused) {
        }
    }
}
