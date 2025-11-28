package com.shortreel.drama.work.searchDrama;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$color;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public class HotSearchDramaAdapter extends BaseQuickAdapter<ShortPlay, QuickViewHolder> {
    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public QuickViewHolder mo6995OoO0OoO0(Context context, ViewGroup viewGroup, int i) {
        return new QuickViewHolder(R$layout.reelact_im_search_hot, viewGroup);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6993Oo0o0Oo0o0(QuickViewHolder quickViewHolder, int i, ShortPlay shortPlay) {
        ImageView imageView = (ImageView) quickViewHolder.m7124oOooOoOooO(R$id.cover);
        ComponentCallbacks2C2758oOooooOooo.m6898OOo0OOo0(imageView).m6733O0oo0O0oo0(shortPlay.coverImage).m6718o0ooo0oo(imageView);
        quickViewHolder.m7123oOoOoOoO(R$id.title, shortPlay.title);
        MultiShapeText multiShapeText = (MultiShapeText) quickViewHolder.m7124oOooOoOooO(R$id.tv_tag);
        int color = ContextCompat.getColor(m7026O0ooO0oo(), R$color.black_50_reelact);
        if (i == 0) {
            color = ContextCompat.getColor(m7026O0ooO0oo(), R$color.color_C34430_reelact);
        } else if (i == 1) {
            color = ContextCompat.getColor(m7026O0ooO0oo(), R$color.color_E07F2F_reelact);
        } else if (i == 2) {
            color = ContextCompat.getColor(m7026O0ooO0oo(), R$color.color_F4BA40_reelact);
        }
        multiShapeText.getHelper().m12429O0O0oO0O0o(color).m12437oOoOoOoO();
        multiShapeText.setText((i + 1) + "");
    }
}
