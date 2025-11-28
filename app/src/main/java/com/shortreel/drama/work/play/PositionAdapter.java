package com.shortreel.drama.work.play;

import android.content.Context;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.shortreel.base.util.utils.span.MySpannable;
import com.shortreel.drama.R$color;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public class PositionAdapter extends BaseQuickAdapter<Integer, QuickViewHolder> {

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public int f14679OOOoOOOo;

    public PositionAdapter(int i) {
        this.f14679OOOoOOOo = i;
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public QuickViewHolder mo6995OoO0OoO0(Context context, ViewGroup viewGroup, int i) {
        return new QuickViewHolder(R$layout.reelact_im_play_position, viewGroup);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6993Oo0o0Oo0o0(QuickViewHolder quickViewHolder, int i, Integer num) {
        boolean z = num.intValue() == this.f14679OOOoOOOo;
        quickViewHolder.m7122oOOoooOOoo(R$id.img_play_status, z);
        ((CardView) quickViewHolder.m7124oOooOoOooO(R$id.card_view)).setSelected(z);
        int i2 = z ? R$color.color_EA4867_reelact : R$color.color_222226_reelact;
        quickViewHolder.m7123oOoOoOoO(R$id.tv_position, MySpannable.m12284O000oO000o().m12291O000oO000o(num + "").m12294oOoOoOoO(i2).m12296oOooooOooo());
    }
}
