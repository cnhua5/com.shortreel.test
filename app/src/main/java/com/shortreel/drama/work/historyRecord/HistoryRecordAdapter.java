package com.shortreel.drama.work.historyRecord;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.R$string;
import com.shortreel.drama.work.dramaU.ReelsModel;
import com.shortreel.drama.work.dramaU.oOOoooOOoo;

/* loaded from: classes6.dex */
public class HistoryRecordAdapter extends BaseQuickAdapter<ReelsModel, QuickViewHolder> {

    /* renamed from: com.shortreel.drama.work.historyRecord.HistoryRecordAdapter$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements BaseQuickAdapter.OnItemChildClickListener {
        public oOooOoOooO() {
        }

        @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemChildClickListener
        /* renamed from: oOooOęoOooOၑę */
        public void mo7042oOooOoOooO(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            ReelsModel reelsModel = (ReelsModel) baseQuickAdapter.getItem(i);
            if (reelsModel != null) {
                HistoryRecordAdapter.this.notifyItemRemoved(i);
                oOOoooOOoo.m12745Oo0oOOo0oO(reelsModel.id);
            }
        }
    }

    public HistoryRecordAdapter() {
        m7021O0Oo0O0Oo0(R$id.img_delete, new oOooOoOooO());
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public QuickViewHolder mo6995OoO0OoO0(Context context, ViewGroup viewGroup, int i) {
        return new QuickViewHolder(R$layout.reelact_im_history_record, viewGroup);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6993Oo0o0Oo0o0(QuickViewHolder quickViewHolder, int i, ReelsModel reelsModel) {
        ShortPlay shortPlay;
        if (reelsModel == null || (shortPlay = reelsModel.shortPlay) == null) {
            return;
        }
        ImageView imageView = (ImageView) quickViewHolder.m7124oOooOoOooO(R$id.cover);
        ComponentCallbacks2C2758oOooooOooo.m6898OOo0OOo0(imageView).m6733O0oo0O0oo0(shortPlay.coverImage).m6718o0ooo0oo(imageView);
        quickViewHolder.m7123oOoOoOoO(R$id.tv_title, shortPlay.title);
        quickViewHolder.m7123oOoOoOoO(R$id.tv_position, String.format(m7026O0ooO0oo().getString(R$string.reelact_posi_current_all), Integer.valueOf(reelsModel.playPosition), Integer.valueOf(shortPlay.total)));
    }
}
