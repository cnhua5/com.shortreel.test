package com.shortreel.drama.work.language;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;
import p281oOoOoOoO.AbstractC6540oOooooOooo;

/* loaded from: classes6.dex */
public class LanguageAdapter extends BaseQuickAdapter<String, QuickViewHolder> {

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public String f14621OOOoOOOo;

    public LanguageAdapter(Context context) {
        this.f14621OOOoOOOo = AbstractC6540oOooooOooo.m18217oOooOoOooO(context);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public QuickViewHolder mo6995OoO0OoO0(Context context, ViewGroup viewGroup, int i) {
        return new QuickViewHolder(R$layout.reelact_im_language, viewGroup);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6993Oo0o0Oo0o0(QuickViewHolder quickViewHolder, int i, String str) {
        quickViewHolder.m7123oOoOoOoO(R$id.tv_language_name, AbstractC6540oOooooOooo.m18218oOooooOooo(str));
        quickViewHolder.m7122oOOoooOOoo(R$id.img_check, TextUtils.equals(str, this.f14621OOOoOOOo));
        quickViewHolder.m7122oOOoooOOoo(R$id.view_line, quickViewHolder.getBindingAdapterPosition() != getItemCount() - 1);
    }
}
