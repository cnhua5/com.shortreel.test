package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.bh.ke;
import com.bytedance.sdk.component.utils.jz;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ud implements sg<ke> {
    private com.bytedance.sdk.component.adexpress.dynamic.hm.hie bh;
    private ke fxn;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb gff;
    private com.bytedance.sdk.component.adexpress.dynamic.hm.sg hm;
    private Context kg;
    private String rb;

    public ud(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar, String str, com.bytedance.sdk.component.adexpress.dynamic.hm.hie hieVar) {
        this.kg = context;
        this.gff = rbVar;
        this.hm = sgVar;
        this.rb = str;
        this.bh = hieVar;
        rb();
    }

    private void rb() {
        int iNp = this.hm.np();
        final com.bytedance.sdk.component.adexpress.dynamic.bh.fxn dynamicClickListener = this.gff.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 2);
        } catch (Throwable unused) {
        }
        if ("18".equals(this.rb)) {
            Context context = this.kg;
            ke keVar = new ke(context, com.bytedance.sdk.component.adexpress.gff.fxn.jq(context), this.bh);
            this.fxn = keVar;
            if (keVar.getWriggleLayout() != null) {
                this.fxn.getWriggleLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
            if (this.fxn.getTopTextView() != null) {
                if (TextUtils.isEmpty(this.hm.afz())) {
                    this.fxn.getTopTextView().setText(jz.kg(this.kg, "tt_splash_wriggle_top_text_style_17"));
                } else {
                    this.fxn.getTopTextView().setText(this.hm.afz());
                }
            }
        } else {
            Context context2 = this.kg;
            this.fxn = new ke(context2, com.bytedance.sdk.component.adexpress.gff.fxn.jq(context2), this.bh);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        this.fxn.setTranslationY(-((int) com.bytedance.sdk.component.adexpress.hm.sg.fxn(this.kg, iNp)));
        this.fxn.setLayoutParams(layoutParams);
        this.fxn.setShakeText(this.hm.kwc());
        this.fxn.setClipChildren(false);
        final View wriggleProgressIv = this.fxn.getWriggleProgressIv();
        this.fxn.setOnShakeViewListener(new ke.fxn() { // from class: com.bytedance.sdk.component.adexpress.dynamic.gff.ud.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void fxn() {
        this.fxn.fxn();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    /* renamed from: hm, reason: merged with bridge method [inline-methods] */
    public ke gff() {
        return this.fxn;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.sg
    public void kg() {
        this.fxn.clearAnimation();
    }
}
