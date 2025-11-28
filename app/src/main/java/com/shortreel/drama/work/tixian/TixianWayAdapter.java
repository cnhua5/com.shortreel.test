package com.shortreel.drama.work.tixian;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.shortreel.base.util.view.shap.MultiShapeText;
import com.shortreel.drama.R$color;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;

/* loaded from: classes6.dex */
public class TixianWayAdapter extends BaseQuickAdapter<TixianWayModel, QuickViewHolder> {

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public int f14738OOOoOOOo = -1;

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public QuickViewHolder mo6995OoO0OoO0(Context context, ViewGroup viewGroup, int i) {
        return new QuickViewHolder(R$layout.reelact_item_tixian_way, viewGroup);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6993Oo0o0Oo0o0(QuickViewHolder quickViewHolder, int i, TixianWayModel tixianWayModel) {
        ((ImageView) quickViewHolder.m7124oOooOoOooO(R$id.img_bg)).setImageDrawable(ContextCompat.getDrawable(m7026O0ooO0oo(), tixianWayModel.getResId()));
        ((MultiShapeText) quickViewHolder.m7124oOooOoOooO(R$id.tv_select_tag)).getHelper().m12431O0Oo0O0Oo0(ContextCompat.getColor(m7026O0ooO0oo(), tixianWayModel.isSelect ? R$color.color_67C03B_reelact : R$color.transparent_reelact)).m12437oOoOoOoO();
        if (tixianWayModel.isSelect) {
            this.f14738OOOoOOOo = quickViewHolder.getBindingAdapterPosition();
        }
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public int m13014OoooOooo() {
        return this.f14738OOOoOOOo;
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public void m13015o0000o0000(int i) {
        int i2 = this.f14738OOOoOOOo;
        if (i2 != i) {
            if (i2 != -1) {
                ((TixianWayModel) getItem(i2)).isSelect = false;
                notifyItemChanged(this.f14738OOOoOOOo);
            }
            ((TixianWayModel) getItem(i)).isSelect = true;
            notifyItemChanged(i);
            this.f14738OOOoOOOo = i;
        }
    }
}
