package com.shortreel.drama.work.homePage;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseSingleItemAdapter;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;
import com.thinkup.expressad.foundation.on.on.o.m;
import com.zhpan.bannerview.BannerViewPager;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;
import p112Oo0OOo0O.InterfaceC1184oOooOoOooO;
import p112Oo0OOo0O.oOOoooOOoo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;

/* loaded from: classes6.dex */
public class HeaderAdapter extends BaseSingleItemAdapter<List<ShortPlay>, VH> implements InterfaceC1184oOooOoOooO {

    /* renamed from: OOo0ŻOOo0૭Ż */
    public BannerViewPager f14592OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ */
    public Activity f14593OOoOOOoO;

    public static class VH extends RecyclerView.ViewHolder {
        public VH(View view) {
            super(view);
        }
    }

    /* renamed from: com.shortreel.drama.work.homePage.HeaderAdapter$oOooOęoOooOၑę */
    public class oOooOoOooO extends ViewPager2.OnPageChangeCallback {
        public oOooOoOooO() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) {
            super.onPageSelected(i);
            HeaderAdapter.this.report("homeBanner", "onPageSelected", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry(m.nom, i + "")}));
        }
    }

    public HeaderAdapter(Activity activity) {
        this.f14593OOoOOOoO = activity;
    }

    @Override // com.chad.library.adapter4.BaseSingleItemAdapter
    /* renamed from: o000OƢo000OཱƢ */
    public void mo7049OoooOooo(VH vh, List list) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        BannerViewPager bannerViewPager = (BannerViewPager) vh.itemView.findViewById(R$id.banner);
        this.f14592OOo0OOo0 = bannerViewPager;
        if (bannerViewPager.getTag() == list) {
            return;
        }
        this.f14592OOo0OOo0.setTag(list);
        this.f14592OOo0OOo0.m13603OoO0OoO0(new HomeBannerAdapter());
        this.f14592OOo0OOo0.m13605OoOoOOoOoO(8);
        this.f14592OOo0OOo0.m13608Ooo00Ooo00(PhoneUtils.m12277oOooOoOooO(40.0f));
        this.f14592OOo0OOo0.m13607OoOoOoOo(PhoneUtils.m12277oOooOoOooO(12.0f));
        this.f14592OOo0OOo0.m13579O00ooO00oo(list);
        this.f14592OOo0OOo0.m13601OoO0OOoO0O(new BannerViewPager.InterfaceC5860oOooooOooo() { // from class: oOo0͈oOo0ฆ͈.oOooOęoOooOၑę
            @Override // com.zhpan.bannerview.BannerViewPager.InterfaceC5860oOooooOooo
            /* renamed from: oOooOęoOooOၑę */
            public final void mo13612oOooOoOooO(View view, int i) {
                this.f18287oOooOoOooO.m12778o000o000(view, i);
            }
        });
        this.f14592OOo0OOo0.m13598Oo0OoOo0Oo(new oOooOoOooO());
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: o000oƣo000o০ƣ */
    public VH mo6995OoO0OoO0(Context context, ViewGroup viewGroup, int i) {
        return new VH(LayoutInflater.from(context).inflate(R$layout.reelact_home_banner_header, viewGroup, false));
    }

    /* renamed from: o000ơo000ࠦơ */
    public final /* synthetic */ void m12778o000o000(View view, int i) {
        BaseLog.m12271oOooooOooo("home banner onPageClick " + i);
        List data = this.f14592OOo0OOo0.getData();
        if (data == null || i < 0 || i >= data.size()) {
            return;
        }
        ShortPlay shortPlay = (ShortPlay) data.get(i);
        report("homeBanner", "click", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry(m.nom, i + "")}));
        AbstractC6497oOooooOooo.m17938oOoOoOoO(this.f14593OOoOOOoO, "startPlayDrama", shortPlay);
    }

    /* renamed from: o00O0ƥo00O0υƥ */
    public void m12779o00O0o00O0() {
        BannerViewPager bannerViewPager = this.f14592OOo0OOo0;
        if (bannerViewPager != null) {
            bannerViewPager.onDestroy();
        }
    }

    /* renamed from: o00OOƧo00OOਹƧ */
    public void m12780o00OOo00OO() {
        BannerViewPager bannerViewPager = this.f14592OOo0OOo0;
        if (bannerViewPager != null) {
            bannerViewPager.onResume();
        }
    }

    /* renamed from: o00OƦo00O॔Ʀ */
    public void m12781o00Oo00O() {
        BannerViewPager bannerViewPager = this.f14592OOo0OOo0;
        if (bannerViewPager != null) {
            bannerViewPager.onPause();
        }
    }
}
