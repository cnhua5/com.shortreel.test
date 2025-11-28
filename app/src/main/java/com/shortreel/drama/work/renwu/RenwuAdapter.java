package com.shortreel.drama.work.renwu;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.google.common.base.OOo0OOo0;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$color;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public class RenwuAdapter extends BaseQuickAdapter<ChatEnter, QuickViewHolder> {
    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public QuickViewHolder mo6995OoO0OoO0(Context context, ViewGroup viewGroup, int i) {
        return new QuickViewHolder(R$layout.reelact_item_renwu, viewGroup);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6993Oo0o0Oo0o0(QuickViewHolder quickViewHolder, int i, ChatEnter chatEnter) {
        TextView textView = (TextView) quickViewHolder.m7124oOooOoOooO(R$id.tv_money);
        TextView textView2 = (TextView) quickViewHolder.m7124oOooOoOooO(R$id.tv_title);
        TextView textView3 = (TextView) quickViewHolder.m7124oOooOoOooO(R$id.tv_desc);
        MultiShapeText multiShapeText = (MultiShapeText) quickViewHolder.m7124oOooOoOooO(R$id.tv_bt);
        if (TextUtils.isEmpty(chatEnter.time)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(Html.fromHtml(OOo0OOo0.m10720O000oO000o(chatEnter.time)));
        }
        textView2.setText(OOo0OOo0.m10720O000oO000o(chatEnter.title));
        textView3.setText(Html.fromHtml(OOo0OOo0.m10720O000oO000o(chatEnter.desc)));
        multiShapeText.setText(chatEnter.count);
        int i2 = chatEnter.style;
        multiShapeText.getHelper().m12430O0OOoO0OOo(i2 == 1 ? R$color.color_FFBB3E_reelact : i2 == 0 ? R$color.color_FFBB3E_70_reelact : R$color.white_70_reelact).m12437oOoOoOoO();
    }
}
