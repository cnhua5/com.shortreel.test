package com.shortreel.drama.work.recommend;

import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.R$string;
import com.shortreel.drama.work.dramaU.oOOoooOOoo;
import java.util.List;

/* loaded from: classes6.dex */
public class RecommendAdapter extends BaseQuickAdapter<ShortPlay, QuickViewHolder> {
    public RecommendAdapter() {
        m7021O0Oo0O0Oo0(R$id.img_down, new BaseQuickAdapter.OnItemChildClickListener() { // from class: ooOO͑ooOOஐ͑.oOooOęoOooOၑę
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemChildClickListener
            /* renamed from: oOooOęoOooOၑę */
            public final void mo7042oOooOoOooO(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                this.f19058oOooOoOooO.m12932o000o000(baseQuickAdapter, view, i);
            }
        });
        m7021O0Oo0O0Oo0(R$id.tv_desc, new BaseQuickAdapter.OnItemChildClickListener() { // from class: ooOO͑ooOOஐ͑.oOoooĚoOoooюĚ
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemChildClickListener
            /* renamed from: oOooOęoOooOၑę */
            public final void mo7042oOooOoOooO(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                this.f19059oOooOoOooO.m12930o000Oo000O(baseQuickAdapter, view, i);
            }
        });
        m7021O0Oo0O0Oo0(R$id.ll_favorites, new BaseQuickAdapter.OnItemChildClickListener() { // from class: ooOO͑ooOOஐ͑.oOoOŞoOoO๓Ş
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemChildClickListener
            /* renamed from: oOooOęoOooOၑę */
            public final void mo7042oOooOoOooO(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                this.f19057oOooOoOooO.m12931o000oo000o(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final void m12929o0000o0000(QuickViewHolder quickViewHolder) {
        if (quickViewHolder != null) {
            TextView textView = (TextView) quickViewHolder.m7124oOooOoOooO(R$id.tv_desc);
            ImageView imageView = (ImageView) quickViewHolder.m7124oOooOoOooO(R$id.img_down);
            if (imageView.getTag() == null || !imageView.getTag().equals("down")) {
                imageView.setTag("down");
                imageView.setRotation(180.0f);
                textView.setMaxLines(2);
            } else {
                imageView.setTag("up");
                imageView.setRotation(0.0f);
                textView.setMaxLines(15);
            }
        }
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public final /* synthetic */ void m12930o000Oo000O(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        m12929o0000o0000((QuickViewHolder) baseQuickAdapter.m7030Oo0OOOo0OO().findViewHolderForLayoutPosition(i));
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public final /* synthetic */ void m12931o000oo000o(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ImageView imageView = (ImageView) view.findViewById(R$id.img_favorites);
        boolean zIsSelected = imageView.isSelected();
        imageView.setSelected(!zIsSelected);
        ShortPlay shortPlay = (ShortPlay) getItem(i);
        if (zIsSelected) {
            oOOoooOOoo.m12744Oo0o0Oo0o0(shortPlay.id);
        } else {
            oOOoooOOoo.m12741Oo00oOo00o(shortPlay);
        }
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public final /* synthetic */ void m12932o000o000(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        m12929o0000o0000((QuickViewHolder) baseQuickAdapter.m7030Oo0OOOo0OO().findViewHolderForLayoutPosition(i));
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6993Oo0o0Oo0o0(QuickViewHolder quickViewHolder, int i, ShortPlay shortPlay) {
        if (shortPlay == null) {
            return;
        }
        ImageView imageView = (ImageView) quickViewHolder.m7124oOooOoOooO(R$id.img_cover);
        ComponentCallbacks2C2758oOooooOooo.m6898OOo0OOo0(imageView).m6733O0oo0O0oo0(shortPlay.coverImage).m6718o0ooo0oo(imageView);
        imageView.setVisibility(0);
        quickViewHolder.m7123oOoOoOoO(R$id.tv_all_count, String.format(m7026O0ooO0oo().getString(R$string.reelact_tol_number), Integer.valueOf(shortPlay.total)));
        quickViewHolder.m7123oOoOoOoO(R$id.tv_desc, shortPlay.desc);
        quickViewHolder.m7123oOoOoOoO(R$id.tv_title, shortPlay.title);
        ImageView imageView2 = (ImageView) quickViewHolder.m7124oOooOoOooO(R$id.img_down);
        imageView2.setTag("down");
        imageView2.setRotation(180.0f);
        TextView textView = (TextView) quickViewHolder.m7124oOooOoOooO(R$id.tv_desc);
        textView.setMaxLines(2);
        textView.setMovementMethod(new ScrollingMovementMethod());
        ((ImageView) quickViewHolder.m7124oOooOoOooO(R$id.img_favorites)).setSelected(oOOoooOOoo.m12739OOo0OOo0(shortPlay.id));
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public QuickViewHolder mo6995OoO0OoO0(Context context, ViewGroup viewGroup, int i) {
        return new QuickViewHolder(R$layout.reelact_im_video_recommend, viewGroup);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6994Oo0oOOo0oO(QuickViewHolder quickViewHolder, int i, ShortPlay shortPlay, List list) {
        if (shortPlay == null || list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if ((list.get(i2) instanceof String) && ((String) list.get(i2)).equals("favorites")) {
                ((ImageView) quickViewHolder.m7124oOooOoOooO(R$id.img_favorites)).setSelected(oOOoooOOoo.m12739OOo0OOo0(shortPlay.id));
            }
        }
    }
}
