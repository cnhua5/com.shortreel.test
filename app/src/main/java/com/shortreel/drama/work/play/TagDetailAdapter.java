package com.shortreel.drama.work.play;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public class TagDetailAdapter extends BaseQuickAdapter<ShortPlay.ShortPlayCategory, QuickViewHolder> {
    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public QuickViewHolder mo6995OoO0OoO0(Context context, ViewGroup viewGroup, int i) {
        return new QuickViewHolder(R$layout.reelact_im_type_tag, viewGroup);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6993Oo0o0Oo0o0(QuickViewHolder quickViewHolder, int i, ShortPlay.ShortPlayCategory shortPlayCategory) {
        quickViewHolder.m7123oOoOoOoO(R$id.tv_tag, shortPlayCategory.name);
    }
}
