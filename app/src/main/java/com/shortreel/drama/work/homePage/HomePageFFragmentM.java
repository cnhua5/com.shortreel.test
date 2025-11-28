package com.shortreel.drama.work.homePage;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.applovin.sdk.AppLovinEventTypes;
import com.shortreel.base.util.basic.MCommonFFragment;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.EventBusRegisterUtil;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.base.util.utils.statusView.StatusViewUtils;
import com.shortreel.base.util.view.SuofangTitleView;
import com.shortreel.drama.R$color;
import com.shortreel.drama.R$string;
import com.shortreel.drama.databinding.ReelactFgHomeBinding;
import com.shortreel.drama.work.Info.HomeInfoModel;
import com.shortreel.drama.work.dramaU.C5506oOooOoOooO;
import com.shortreel.drama.work.dramaU.ReelsType;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.greenrobot.eventbus.ThreadMode;
import p103Oo00Oo00.AbstractC1154oOooOoOooO;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p105Oo00Oo00.AbstractC1156oOooOoOooO;
import p113Oo0OOo0O.oOooOoOooO;
import p212o0Ooo0Oo.InterfaceC6379O0o0OO0o0O;
import p234o0ooo0oo.InterfaceC6472oOooooOooo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;

/* loaded from: classes6.dex */
public class HomePageFFragmentM extends MCommonFFragment implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public ReelactFgHomeBinding f14597O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public List f14598O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public AbstractC1156oOooOoOooO f14599O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public CommonNavigator f14600O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public HomeFragmentStateAdapter f14601O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean f14602O0o0oO0o0o;

    /* renamed from: com.shortreel.drama.work.homePage.HomePageFFragmentM$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo implements InterfaceC6472oOooooOooo {
        public oOOoooOOoo() {
        }

        @Override // p234o0ooo0oo.InterfaceC6472oOooooOooo
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public void mo12795oOOoooOOoo(HomeInfoModel homeInfoModel) {
            if (homeInfoModel == null || HomePageFFragmentM.this.f14597O0OOoO0OOo == null) {
                return;
            }
            if (homeInfoModel.showWithdraw) {
                UiUtils.m12253oOooOoOooO(HomePageFFragmentM.this.f14597O0OOoO0OOo.f14255oOooooOooo, PhoneUtils.m12277oOooOoOooO(68.0f));
            } else {
                UiUtils.m12253oOooOoOooO(HomePageFFragmentM.this.f14597O0OOoO0OOo.f14255oOooooOooo, PhoneUtils.m12277oOooOoOooO(10.0f));
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.homePage.HomePageFFragmentM$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO extends ViewPager2.OnPageChangeCallback {
        public oOoOoOoO() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i) {
            super.onPageScrollStateChanged(i);
            HomePageFFragmentM.this.f14600O0o00O0o00.m15848O0o0OO0o0O(i);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i, float f, int i2) {
            super.onPageScrolled(i, f, i2);
            HomePageFFragmentM.this.f14600O0o00O0o00.m15849O0o0oO0o0o(i, f, i2);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) {
            super.onPageSelected(i);
            HomePageFFragmentM.this.f14600O0o00O0o00.m15850O0oO0O0oO0(i);
        }
    }

    /* renamed from: com.shortreel.drama.work.homePage.HomePageFFragmentM$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C5509oOooOoOooO extends ViewPager2.OnPageChangeCallback {
        public C5509oOooOoOooO() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) {
            ((RecyclerView) HomePageFFragmentM.this.f14597O0OOoO0OOo.f14251O00ooO00oo.getChildAt(0)).setNestedScrollingEnabled(true);
        }
    }

    /* renamed from: com.shortreel.drama.work.homePage.HomePageFFragmentM$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5510oOooooOooo extends AbstractC1156oOooOoOooO {
        public C5510oOooooOooo() {
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final /* synthetic */ void m12797O0Oo0O0Oo0(int i, View view) {
            if (HomePageFFragmentM.this.f14597O0OOoO0OOo != null) {
                HomePageFFragmentM.this.f14597O0OOoO0OOo.f14251O00ooO00oo.setCurrentItem(i);
            }
        }

        @Override // p105Oo00Oo00.AbstractC1156oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public p105Oo00Oo00.oOOoooOOoo mo2218oOoOoOoO(Context context, final int i) {
            SuofangTitleView suofangTitleView = new SuofangTitleView(context);
            AbstractC1154oOooOoOooO.m2198oOooOoOooO(context, suofangTitleView, 1);
            suofangTitleView.setText(((ReelsType) HomePageFFragmentM.this.f14598O0Oo0O0Oo0.get(i)).name);
            suofangTitleView.setTextSize(18.0f);
            suofangTitleView.setSelectedColor(ContextCompat.getColor(context, R$color.main_color_reelact));
            suofangTitleView.setNormalColor(ContextCompat.getColor(context, R$color.white_reelact_));
            int iM12278oOooooOooo = PhoneUtils.m12278oOooooOooo(context, 10.0f);
            if (i == 0) {
                suofangTitleView.setPadding(0, 0, iM12278oOooooOooo, 0);
            } else if (i == HomePageFFragmentM.this.f14598O0Oo0O0Oo0.size() - 1) {
                suofangTitleView.setPadding(iM12278oOooooOooo, 0, 0, 0);
            }
            suofangTitleView.setOnClickListener(new View.OnClickListener() { // from class: oOo0͈oOo0ฆ͈.oOOooşoOOooವş
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f18285oOOoooOOoo.m12797O0Oo0O0Oo0(i, view);
                }
            });
            return suofangTitleView;
        }

        @Override // p105Oo00Oo00.AbstractC1156oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public int mo2219oOooOoOooO() {
            if (HomePageFFragmentM.this.f14598O0Oo0O0Oo0 == null) {
                return 0;
            }
            return HomePageFFragmentM.this.f14598O0Oo0O0Oo0.size();
        }

        @Override // p105Oo00Oo00.AbstractC1156oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public p105Oo00Oo00.oOoOoOoO mo2220oOooooOooo(Context context) {
            return null;
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final void m12792Oo00oOo00o() {
        if (com.shortreel.drama.work.dramaU.oOOoooOOoo.m12733O0oOOO0oOO()) {
            com.shortreel.drama.work.dramaU.oOOoooOOoo.m12732O0oO0O0oO0(new CommonCallBack() { // from class: oOo0͈oOo0ฆ͈.oOoooĚoOoooюĚ
                @Override // com.shortreel.base.util.utils.CommonCallBack
                public final void onResult(Object obj) {
                    this.f18288oOooOoOooO.m12794Oo0OoOo0Oo((List) obj);
                }
            });
        } else {
            this.f14602O0o0oO0o0o = true;
        }
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final /* synthetic */ void m12793Oo0OOOo0OO() {
        HomeFragmentStateAdapter homeFragmentStateAdapter = this.f14601O0o0OO0o0O;
        if (homeFragmentStateAdapter != null) {
            homeFragmentStateAdapter.notifyDataSetChanged();
            this.f14599O0OooO0Ooo.m2214O000oO000o();
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final /* synthetic */ void m12794Oo0OoOo0Oo(List list) {
        if (this.f14598O0Oo0O0Oo0 == null) {
            this.f14598O0Oo0O0Oo0 = new ArrayList();
        }
        this.f14598O0Oo0O0Oo0.addAll(list);
        oOooOoOooO.m2535oOooooOooo().m2536oOOoooOOoo(new Runnable() { // from class: oOo0͈oOo0ฆ͈.oOoOŞoOoO๓Ş
            @Override // java.lang.Runnable
            public final void run() {
                this.f18286oOOoooOOoo.m12793Oo0OOOo0OO();
            }
        });
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public void mo1879oOOoooOOoo() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.mo1879oOOoooOOoo();
        StatusViewUtils.m12320oOOoooOOoo(getActivity(), false);
        ReelactFgHomeBinding reelactFgHomeBinding = this.f14597O0OOoO0OOo;
        if (reelactFgHomeBinding != null) {
            reelactFgHomeBinding.f14253oOoOoOoO.setVisible(true);
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public void mo1881oOooOoOooO() {
        super.mo1881oOooOoOooO();
        ReelactFgHomeBinding reelactFgHomeBinding = this.f14597O0OOoO0OOo;
        if (reelactFgHomeBinding != null) {
            reelactFgHomeBinding.f14253oOoOoOoO.setVisible(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ReelactFgHomeBinding reelactFgHomeBinding = this.f14597O0OOoO0OOo;
        if (reelactFgHomeBinding != null && view == reelactFgHomeBinding.f14255oOooooOooo) {
            AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), AppLovinEventTypes.USER_EXECUTED_SEARCH, new Object[0]);
            m12214O0oOoO0oOo("click", AppLovinEventTypes.USER_EXECUTED_SEARCH, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        EventBusRegisterUtil.f13858oOooOoOooO.m12229oOooOoOooO(this);
        ReelactFgHomeBinding reelactFgHomeBindingM12481oOoOoOoO = ReelactFgHomeBinding.m12481oOoOoOoO(layoutInflater, viewGroup, false);
        this.f14597O0OOoO0OOo = reelactFgHomeBindingM12481oOoOoOoO;
        return reelactFgHomeBindingM12481oOoOoOoO.getRoot();
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f14597O0OOoO0OOo = null;
        EventBusRegisterUtil.f13858oOooOoOooO.m12230oOooooOooo(this);
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onReelsInitEvent(C5506oOooOoOooO c5506oOooOoOooO) {
        if (c5506oOooOoOooO.f14582oOooOoOooO.booleanValue() && this.f14602O0o0oO0o0o) {
            this.f14602O0o0oO0o0o = false;
            m12792Oo00oOo00o();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        UiUtils.m12254oOooooOooo(this.f14597O0OOoO0OOo.f14250O000oO000o);
        if (this.f14597O0OOoO0OOo.f14251O00ooO00oo.getChildAt(0) instanceof RecyclerView) {
            ((RecyclerView) this.f14597O0OOoO0OOo.f14251O00ooO00oo.getChildAt(0)).setNestedScrollingEnabled(false);
        }
        this.f14597O0OOoO0OOo.f14251O00ooO00oo.registerOnPageChangeCallback(new C5509oOooOoOooO());
        ArrayList arrayList = new ArrayList();
        this.f14598O0Oo0O0Oo0 = arrayList;
        arrayList.add(new ReelsType(getString(R$string.reelact_hot), com.shortreel.drama.work.dramaU.oOOoooOOoo.f14570oOooOoOooO.longValue()));
        this.f14598O0Oo0O0Oo0.add(new ReelsType(getString(R$string.reelact_latest), com.shortreel.drama.work.dramaU.oOOoooOOoo.f14571oOooooOooo.longValue()));
        this.f14600O0o00O0o00 = new CommonNavigator(getContext());
        C5510oOooooOooo c5510oOooooOooo = new C5510oOooooOooo();
        this.f14599O0OooO0Ooo = c5510oOooooOooo;
        this.f14600O0o00O0o00.setAdapter(c5510oOooooOooo);
        this.f14597O0OOoO0OOo.f14252oOOoooOOoo.setNavigator(this.f14600O0o00O0o00);
        this.f14597O0OOoO0OOo.f14251O00ooO00oo.registerOnPageChangeCallback(new oOoOoOoO());
        HomeFragmentStateAdapter homeFragmentStateAdapter = new HomeFragmentStateAdapter(this, this.f14598O0Oo0O0Oo0);
        this.f14601O0o0OO0o0O = homeFragmentStateAdapter;
        this.f14597O0OOoO0OOo.f14251O00ooO00oo.setAdapter(homeFragmentStateAdapter);
        m12792Oo00oOo00o();
        viewClick(this.f14597O0OOoO0OOo.f14255oOooooOooo);
        this.f14597O0OOoO0OOo.f14253oOoOoOoO.m12666O0oooO0ooo(new oOOoooOOoo());
    }
}
