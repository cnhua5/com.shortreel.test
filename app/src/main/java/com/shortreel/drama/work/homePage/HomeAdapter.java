package com.shortreel.drama.work.homePage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bumptech.glide.O0Oo0O0Oo0;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.R$string;
import java.util.ArrayList;
import p147Ooo0OOoo0O.C1339O0OooO0Ooo;
import p147Ooo0OOoo0O.OoOoOOoOoO;

/* loaded from: classes6.dex */
public class HomeAdapter extends BaseQuickAdapter<ShortPlay, QuickViewHolder> {

    /* renamed from: OOOoźOOOoօź */
    public boolean f14595OOOoOOOo;

    public HomeAdapter(boolean z) {
        this.f14595OOOoOOOo = z;
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OooooƞOooooלƞ */
    public QuickViewHolder mo6995OoO0OoO0(Context context, ViewGroup viewGroup, int i) {
        return new QuickViewHolder(R$layout.reelact_im_drama_home, viewGroup);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OoooƝOoooैƝ */
    public void mo6993Oo0o0Oo0o0(QuickViewHolder quickViewHolder, int i, ShortPlay shortPlay) {
        ArrayList<ShortPlay.ShortPlayCategory> arrayList;
        ImageView imageView = (ImageView) quickViewHolder.m7124oOooOoOooO(R$id.cover);
        ((O0Oo0O0Oo0) ComponentCallbacks2C2758oOooooOooo.m6898OOo0OOo0(imageView).m6733O0oo0O0oo0(shortPlay.coverImage).m15965o0OOOo0OOO(new C1339O0OooO0Ooo(), new OoOoOOoOoO(PhoneUtils.m12277oOooOoOooO(4.0f)))).m6718o0ooo0oo(imageView);
        ((TextView) quickViewHolder.m7124oOooOoOooO(R$id.title)).setText(shortPlay.title);
        quickViewHolder.m7123oOoOoOoO(R$id.desc, String.format(m7026O0ooO0oo().getString(R$string.reelact_tol_number), Integer.valueOf(shortPlay.total)));
        TextView textView = (TextView) quickViewHolder.m7124oOooOoOooO(R$id.tv_tag);
        if (!this.f14595OOOoOOOo || (arrayList = shortPlay.categories) == null || arrayList.isEmpty()) {
            textView.setVisibility(8);
        } else {
            textView.setText(shortPlay.categories.get(0).name);
            textView.setVisibility(0);
        }
    }
}
