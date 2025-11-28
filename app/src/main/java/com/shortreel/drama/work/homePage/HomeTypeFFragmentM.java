package com.shortreel.drama.work.homePage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.QuickAdapterHelper;
import com.chad.library.adapter4.layoutmanager.QuickGridLayoutManager;
import com.chad.library.adapter4.loadState.LoadState;
import com.chad.library.adapter4.loadState.trailing.TrailingLoadStateAdapter;
import com.shortreel.base.util.basic.MCommonFFragment;
import com.shortreel.base.util.utils.ItemDecoration.GridItemDecoration;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.databinding.ReelactFraggHomeItemBinding;
import com.shortreel.drama.work.dramaU.oOOoooOOoo;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;
import p246oO0OoO0O.AbstractC6497oOooooOooo;

/* loaded from: classes6.dex */
public class HomeTypeFFragmentM extends MCommonFFragment {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public ReelactFraggHomeItemBinding f14607O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f14608O0Oo0O0Oo0;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public HomeAdapter f14611O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public QuickAdapterHelper f14612O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public HeaderAdapter f14613O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public QuickGridLayoutManager f14614O0oOOO0oOO;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f14609O0OooO0Ooo = 0;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int f14610O0o00O0o00 = 21;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final int f14615O0oOoO0oOo = 6;

    /* renamed from: com.shortreel.drama.work.homePage.HomeTypeFFragmentM$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements PSSDK.FeedListResultListener {
        public oOoOoOoO() {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(PSSDK.ErrorInfo errorInfo) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
            List<ShortPlay> listSubList;
            if (feedListLoadResult == null) {
                return;
            }
            List<ShortPlay> list = feedListLoadResult.dataList;
            if (list != null && !list.isEmpty()) {
                if (HomeTypeFFragmentM.this.f14609O0OooO0Ooo == 1) {
                    if (HomeTypeFFragmentM.this.f14613O0oO0O0oO0 != null) {
                        List<ShortPlay> listSubList2 = feedListLoadResult.dataList.subList(0, 6);
                        List<ShortPlay> list2 = feedListLoadResult.dataList;
                        listSubList = list2.subList(6, list2.size());
                        HomeTypeFFragmentM.this.f14613O0oO0O0oO0.m7047OoooOOoooO(listSubList2);
                    } else {
                        listSubList = feedListLoadResult.dataList;
                    }
                    HomeTypeFFragmentM.this.f14611O0o0OO0o0O.submitList(listSubList);
                } else {
                    HomeTypeFFragmentM.this.f14611O0o0OO0o0O.m7019O00ooO00oo(feedListLoadResult.dataList);
                }
            }
            if (feedListLoadResult.hasMore) {
                HomeTypeFFragmentM.this.f14612O0o0oO0o0o.m7051O00ooO00oo(new LoadState.NotLoading(false));
            } else {
                HomeTypeFFragmentM.this.f14612O0o0oO0o0o.m7051O00ooO00oo(new LoadState.NotLoading(true));
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.homePage.HomeTypeFFragmentM$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends GridLayoutManager.SpanSizeLookup {
        public oOooOoOooO() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            return (HomeTypeFFragmentM.this.f14613O0oO0O0oO0 == null || i != 0) ? 1 : 3;
        }
    }

    /* renamed from: com.shortreel.drama.work.homePage.HomeTypeFFragmentM$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5511oOooooOooo implements TrailingLoadStateAdapter.OnTrailingListener {
        public C5511oOooooOooo() {
        }

        @Override // com.chad.library.adapter4.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo7118oOoOoOoO() {
            HomeTypeFFragmentM homeTypeFFragmentM = HomeTypeFFragmentM.this;
            homeTypeFFragmentM.f14609O0OooO0Ooo--;
            HomeTypeFFragmentM.this.m12805Oo0oOOo0oO();
        }

        @Override // com.chad.library.adapter4.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
        /* renamed from: oOooOęoOooOၑę */
        public void mo7119oOooOoOooO() {
            HomeTypeFFragmentM.this.m12805Oo0oOOo0oO();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public void m12805Oo0oOOo0oO() {
        int i = this.f14609O0OooO0Ooo + 1;
        this.f14609O0OooO0Ooo = i;
        oOOoooOOoo.m12746OoO0OOoO0O(this.f14608O0Oo0O0Oo0, i, this.f14610O0o00O0o00, new oOoOoOoO());
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public String mo12210O0o0OO0o0O() {
        return getClass().getSimpleName() + "_" + this.f14608O0Oo0O0Oo0;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final void m12806Oo0OoOo0Oo() {
        HeaderAdapter headerAdapter = new HeaderAdapter(getActivity());
        this.f14613O0oO0O0oO0 = headerAdapter;
        this.f14612O0o0oO0o0o.m7055oOooooOooo(headerAdapter);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final /* synthetic */ void m12807Oo0o0Oo0o0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ShortPlay shortPlay = (ShortPlay) this.f14611O0o0OO0o0O.getItem(i);
        m12214O0oOoO0oOo("clickItem", "click", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry(m.nom, i + "")}));
        AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), "startPlayDrama", shortPlay);
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public void mo1879oOOoooOOoo() {
        super.mo1879oOOoooOOoo();
    }

    @Override // p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo1880oOoOoOoO() {
        super.mo1880oOoOoOoO();
        HeaderAdapter headerAdapter = this.f14613O0oO0O0oO0;
        if (headerAdapter != null) {
            headerAdapter.m12780o00OOo00OO();
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public void mo1881oOooOoOooO() {
        super.mo1881oOooOoOooO();
        HeaderAdapter headerAdapter = this.f14613O0oO0O0oO0;
        if (headerAdapter != null) {
            headerAdapter.m12781o00Oo00O();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ReelactFraggHomeItemBinding reelactFraggHomeItemBindingM12490oOoOoOoO = ReelactFraggHomeItemBinding.m12490oOoOoOoO(layoutInflater, viewGroup, false);
        this.f14607O0OOoO0OOo = reelactFraggHomeItemBindingM12490oOoOoOoO;
        return reelactFraggHomeItemBindingM12490oOoOoOoO.getRoot();
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f14607O0OOoO0OOo = null;
        HeaderAdapter headerAdapter = this.f14613O0oO0O0oO0;
        if (headerAdapter != null) {
            headerAdapter.m12779o00O0o00O0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f14608O0Oo0O0Oo0 = arguments.getLong("type");
        }
        this.f14607O0OOoO0OOo.f14294oOooooOooo.setNestedScrollingEnabled(true);
        QuickGridLayoutManager quickGridLayoutManager = new QuickGridLayoutManager(getContext(), 3);
        this.f14614O0oOOO0oOO = quickGridLayoutManager;
        quickGridLayoutManager.setSpanSizeLookup(new oOooOoOooO());
        this.f14607O0OOoO0OOo.f14294oOooooOooo.setLayoutManager(this.f14614O0oOOO0oOO);
        GridItemDecoration gridItemDecoration = new GridItemDecoration(PhoneUtils.m12277oOooOoOooO(5.0f), false);
        gridItemDecoration.m12237oOooOoOooO(0, 0);
        this.f14607O0OOoO0OOo.f14294oOooooOooo.addItemDecoration(gridItemDecoration);
        HomeAdapter homeAdapter = new HomeAdapter(this.f14608O0Oo0O0Oo0 == oOOoooOOoo.f14571oOooooOooo.longValue() || this.f14608O0Oo0O0Oo0 == oOOoooOOoo.f14570oOooOoOooO.longValue());
        this.f14611O0o0OO0o0O = homeAdapter;
        homeAdapter.m7038Ooo0OOoo0O(new BaseQuickAdapter.OnItemClickListener() { // from class: oOo0͈oOo0ฆ͈.O000oŠO000o͗Š
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
            /* renamed from: oOoooĚoOoooюĚ */
            public final void mo1093oOooooOooo(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                this.f18283oOooOoOooO.m12807Oo0o0Oo0o0(baseQuickAdapter, view2, i);
            }
        });
        this.f14611O0o0OO0o0O.m7037Ooo00Ooo00(true);
        this.f14612O0o0oO0o0o = new QuickAdapterHelper.Builder(this.f14611O0o0OO0o0O).m7056oOoOoOoO(new C5511oOooooOooo()).m7057oOooOoOooO();
        if (this.f14608O0Oo0O0Oo0 == oOOoooOOoo.f14570oOooOoOooO.longValue()) {
            m12806Oo0OoOo0Oo();
        }
        this.f14607O0OOoO0OOo.f14294oOooooOooo.setAdapter(this.f14612O0o0oO0o0o.getMAdapter());
        m12805Oo0oOOo0oO();
    }
}
