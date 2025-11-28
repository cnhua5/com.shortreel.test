package com.shortreel.drama.work.homePage;

import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;
import com.zhpan.bannerview.BaseBannerAdapter;
import com.zhpan.bannerview.BaseViewHolder;

/* loaded from: classes6.dex */
public class HomeBannerAdapter extends BaseBannerAdapter<ShortPlay> {
    @Override // com.zhpan.bannerview.BaseBannerAdapter
    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo12786oOooooOooo(BaseViewHolder baseViewHolder, ShortPlay shortPlay, int i, int i2) {
        ImageView imageView = (ImageView) baseViewHolder.m13621oOooOoOooO(R$id.img_cover);
        ComponentCallbacks2C2758oOooooOooo.m6898OOo0OOo0(imageView).m6733O0oo0O0oo0(shortPlay.coverImage).m6718o0ooo0oo(imageView);
    }

    @Override // com.zhpan.bannerview.BaseBannerAdapter
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int mo12785oOOoooOOoo(int i) {
        return R$layout.reelact_item_custom_banner_view;
    }
}
