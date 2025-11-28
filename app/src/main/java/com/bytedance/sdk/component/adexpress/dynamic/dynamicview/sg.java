package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class sg extends bh {
    public sg(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        super(context, dynamicRootView, twVar);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.fxn fxnVar = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.fxn(context);
        this.ckl = fxnVar;
        fxnVar.setTag(Integer.valueOf(getClickArea()));
        addView(this.ckl, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        if (!com.bytedance.sdk.component.adexpress.hm.kg() || !"fillButton".equals(this.rlu.hie().kg())) {
            return super.getWidgetLayoutParams();
        }
        ((TextView) this.ckl).setEllipsize(TextUtils.TruncateAt.END);
        ((TextView) this.ckl).setMaxLines(1);
        FrameLayout.LayoutParams widgetLayoutParams = super.getWidgetLayoutParams();
        widgetLayoutParams.width -= this.mvp.je() * 2;
        widgetLayoutParams.height -= this.mvp.je() * 2;
        widgetLayoutParams.topMargin += this.mvp.je();
        int iJe = widgetLayoutParams.leftMargin + this.mvp.je();
        widgetLayoutParams.leftMargin = iJe;
        widgetLayoutParams.setMarginStart(iJe);
        widgetLayoutParams.setMarginEnd(widgetLayoutParams.rightMargin);
        return widgetLayoutParams;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bh, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ils
    public boolean jq() {
        super.jq();
        if (TextUtils.equals("download-progress-button", this.rlu.hie().kg()) && TextUtils.isEmpty(this.mvp.hie())) {
            this.ckl.setVisibility(4);
            return true;
        }
        this.ckl.setTextAlignment(this.mvp.tw());
        ((TextView) this.ckl).setText(this.mvp.hie());
        ((TextView) this.ckl).setTextColor(this.mvp.sg());
        ((TextView) this.ckl).setTextSize(this.mvp.rb());
        ((TextView) this.ckl).setGravity(17);
        ((TextView) this.ckl).setIncludeFontPadding(false);
        if ("fillButton".equals(this.rlu.hie().kg())) {
            this.ckl.setPadding(0, 0, 0, 0);
        } else {
            this.ckl.setPadding(this.mvp.gff(), this.mvp.kg(), this.mvp.hm(), this.mvp.fxn());
        }
        return true;
    }
}
