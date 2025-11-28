package com.shortreel.drama.work.tixian;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.shortreel.base.util.view.shap.MultiShapeHelper;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$color;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public class TixianInfoAdapter extends BaseQuickAdapter<WithdrawConfigItem, QuickViewHolder> {
    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public QuickViewHolder mo6995OoO0OoO0(Context context, ViewGroup viewGroup, int i) {
        return new QuickViewHolder(R$layout.reelact_item_tixian_info, viewGroup);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6993Oo0o0Oo0o0(QuickViewHolder quickViewHolder, int i, WithdrawConfigItem withdrawConfigItem) {
        TextView textView = (TextView) quickViewHolder.m7124oOooOoOooO(R$id.tv_title);
        TextView textView2 = (TextView) quickViewHolder.m7124oOooOoOooO(R$id.tv_tag);
        TextView textView3 = (TextView) quickViewHolder.m7124oOooOoOooO(R$id.tv_desc);
        MultiShapeText multiShapeText = (MultiShapeText) quickViewHolder.m7124oOooOoOooO(R$id.tv_bt);
        textView.setText(withdrawConfigItem.rmbText);
        ((ProgressBar) quickViewHolder.m7124oOooOoOooO(R$id.progress)).setProgress(withdrawConfigItem.progress);
        multiShapeText.setText(withdrawConfigItem.button);
        if (TextUtils.isEmpty(withdrawConfigItem.flagText)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(withdrawConfigItem.flagText);
        }
        textView3.setText(withdrawConfigItem.note1);
        MultiShapeHelper helper = multiShapeText.getHelper();
        if (withdrawConfigItem.enable) {
            helper.m12430O0OOoO0OOo(R$color.color_FFBB3E_reelact).m12432O0OooO0Ooo(0.0f).m12437oOoOoOoO();
        } else {
            helper.m12430O0OOoO0OOo(R$color.white_10_reelact).m12432O0OooO0Ooo(1.0f).m12431O0Oo0O0Oo0(ContextCompat.getColor(m7026O0ooO0oo(), R$color.color_FFDA54_50_reelact)).m12437oOoOoOoO();
        }
    }
}
