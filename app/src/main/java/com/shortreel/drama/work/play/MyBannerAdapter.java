package com.shortreel.drama.work.play;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bumptech.glide.O0Oo0O0Oo0;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.youth.banner.adapter.BannerAdapter;
import java.util.List;
import p147Ooo0OOoo0O.C1339O0OooO0Ooo;
import p147Ooo0OOoo0O.OoOoOOoOoO;

/* loaded from: classes6.dex */
public class MyBannerAdapter extends BannerAdapter<ShortPlay, oOooOoOooO> {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f14671oOOoooOOoo;

    /* renamed from: com.shortreel.drama.work.play.MyBannerAdapter$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends RecyclerView.ViewHolder {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public ImageView f14672O000oO000o;

        public oOooOoOooO(MyBannerAdapter myBannerAdapter, ImageView imageView) {
            super(imageView);
            this.f14672O000oO000o = imageView;
        }
    }

    public MyBannerAdapter(List list) {
        super(list);
        this.f14671oOOoooOOoo = PhoneUtils.m12277oOooOoOooO(30.0f);
    }

    @Override // com.youth.banner.holder.IViewHolder
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oOooOoOooO onCreateHolder(ViewGroup viewGroup, int i) {
        ImageView imageView = new ImageView(viewGroup.getContext());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        int i2 = this.f14671oOOoooOOoo;
        marginLayoutParams.leftMargin = i2;
        marginLayoutParams.rightMargin = i2;
        imageView.setLayoutParams(marginLayoutParams);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return new oOooOoOooO(this, imageView);
    }

    @Override // com.youth.banner.holder.IViewHolder
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindView(oOooOoOooO oooooooooo, ShortPlay shortPlay, int i, int i2) {
        ((O0Oo0O0Oo0) ComponentCallbacks2C2758oOooooOooo.m6898OOo0OOo0(oooooooooo.itemView).m6733O0oo0O0oo0(shortPlay.coverImage).m15965o0OOOo0OOO(new C1339O0OooO0Ooo(), new OoOoOOoOoO(PhoneUtils.m12277oOooOoOooO(10.0f)))).m6718o0ooo0oo(oooooooooo.f14672O000oO000o);
    }
}
