package com.shortreel.drama.work.mine;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.basic.MCommonFFragment;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.EventBusRegisterUtil;
import com.shortreel.base.util.utils.ItemDecoration.GridItemDecoration;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.base.util.utils.statusView.StatusViewUtils;
import com.shortreel.drama.databinding.ReelactFgMyBinding;
import com.shortreel.drama.work.Info.HomeInfoModel;
import com.shortreel.drama.work.dramaU.C5506oOooOoOooO;
import com.shortreel.drama.work.dramaU.ReelsModel;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p112Oo0OOo0O.oOOoooOOoo;
import p212o0Ooo0Oo.InterfaceC6379O0o0OO0o0O;
import p220o0o0o0o0.O0OOoO0OOo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;
import p281oOoOoOoO.AbstractC6540oOooooOooo;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes6.dex */
public class MineFFragmentM extends MCommonFFragment implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public ReelactFgMyBinding f14637O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public MineHistoryAdapter f14638O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public HomeInfoModel f14639O0OooO0Ooo;

    /* renamed from: com.shortreel.drama.work.mine.MineFFragmentM$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements PSSDK.FeedListResultListener {
        public oOooOoOooO() {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(PSSDK.ErrorInfo errorInfo) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
            List<ShortPlay> list;
            if (feedListLoadResult == null || (list = feedListLoadResult.dataList) == null || list.isEmpty()) {
                return;
            }
            AbstractC6497oOooooOooo.m17938oOoOoOoO(MineFFragmentM.this.getActivity(), "startPlayDrama", feedListLoadResult.dataList.get(0));
        }
    }

    /* renamed from: com.shortreel.drama.work.mine.MineFFragmentM$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5512oOooooOooo implements Callback {
        public C5512oOooooOooo() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (response.body() != null) {
                MineFFragmentM.this.f14639O0OooO0Ooo = (HomeInfoModel) response.body();
                MineFFragmentM.this.m12832Oo0OoOo0Oo();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public /* synthetic */ void m12829OOoOOOoO(List list) {
        if (this.f14637O0OOoO0OOo == null) {
            return;
        }
        if (list == null || list.isEmpty()) {
            this.f14637O0OOoO0OOo.f14272OOo0OOo0.setVisibility(8);
            return;
        }
        this.f14637O0OOoO0OOo.f14272OOo0OOo0.setVisibility(0);
        if (list.size() > 4) {
            list = list.subList(0, 4);
        }
        this.f14638O0Oo0O0Oo0.submitList(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public /* synthetic */ void m12830Oo00oOo00o(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ReelsModel reelsModel;
        if (i < baseQuickAdapter.m7028OOoOOOoO().size() && (reelsModel = (ReelsModel) baseQuickAdapter.getItem(i)) != null) {
            m12214O0oOoO0oOo("mineHistory", "click", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("id", reelsModel.id + "")}));
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(reelsModel.id));
            com.shortreel.drama.work.dramaU.oOOoooOOoo.m12749OoOO0OoOO0(arrayList, new oOooOoOooO());
        }
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    private void m12831Oo0OOOo0OO() {
        if (com.shortreel.drama.work.dramaU.oOOoooOOoo.m12733O0oOOO0oOO()) {
            com.shortreel.drama.work.dramaU.oOOoooOOoo.m12729O0o00O0o00(new CommonCallBack() { // from class: oo0O͍oo0Oઐ͍.oOooOęoOooOၑę
                @Override // com.shortreel.base.util.utils.CommonCallBack
                public final void onResult(Object obj) {
                    this.f18578oOooOoOooO.m12829OOoOOOoO((List) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public void m12832Oo0OoOo0Oo() {
        ReelactFgMyBinding reelactFgMyBinding;
        HomeInfoModel homeInfoModel = this.f14639O0OooO0Ooo;
        if (homeInfoModel == null || (reelactFgMyBinding = this.f14637O0OOoO0OOo) == null) {
            return;
        }
        reelactFgMyBinding.f14275Oo0OOOo0OO.setText(homeInfoModel.balance);
        if (!this.f14639O0OooO0Ooo.showWithdraw) {
            this.f14637O0OOoO0OOo.f14258O0O0oO0O0o.setVisibility(8);
            this.f14637O0OOoO0OOo.f14257O00ooO00oo.setVisibility(0);
            return;
        }
        this.f14637O0OOoO0OOo.f14258O0O0oO0O0o.setVisibility(0);
        this.f14637O0OOoO0OOo.f14257O00ooO00oo.setVisibility(8);
        if (TextUtils.isEmpty(this.f14639O0OooO0Ooo.desc)) {
            this.f14637O0OOoO0OOo.f14281OoO0OoO0.setVisibility(8);
            this.f14637O0OOoO0OOo.f14269O0oooO0ooo.setVisibility(8);
        } else {
            this.f14637O0OOoO0OOo.f14281OoO0OoO0.setVisibility(0);
            this.f14637O0OOoO0OOo.f14269O0oooO0ooo.setVisibility(0);
            this.f14637O0OOoO0OOo.f14281OoO0OoO0.setText(this.f14639O0OooO0Ooo.desc);
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public void mo1879oOOoooOOoo() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.mo1879oOOoooOOoo();
        StatusViewUtils.m12320oOOoooOOoo(getActivity(), false);
        m12831Oo0OOOo0OO();
        ReelactFgMyBinding reelactFgMyBinding = this.f14637O0OOoO0OOo;
        if (reelactFgMyBinding != null) {
            reelactFgMyBinding.f14273OOoOOOoO.setText(AbstractC6540oOooooOooo.m18218oOooooOooo(AbstractC6540oOooooOooo.m18217oOooOoOooO(getContext())));
        }
        p198o0O0o0O0.oOooOoOooO.m16864oOOoooOOoo(getActivity(), "MyFragment", "onVisible", new C5512oOooooOooo());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ReelactFgMyBinding reelactFgMyBinding = this.f14637O0OOoO0OOo;
        if (reelactFgMyBinding == null) {
            return;
        }
        if (view == reelactFgMyBinding.f14256O000oO000o) {
            AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), "history", new Object[0]);
            return;
        }
        if (view == reelactFgMyBinding.f14285oOoOoOoO) {
            AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), "aboutUs", new Object[0]);
            return;
        }
        if (view == reelactFgMyBinding.f14284oOOoooOOoo) {
            AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), "favorites", new Object[0]);
            return;
        }
        if (view == reelactFgMyBinding.f14257O00ooO00oo) {
            AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), "language", new Object[0]);
            return;
        }
        if (view == reelactFgMyBinding.f14282OoOO0OoOO0) {
            m12214O0oOoO0oOo("click", "withdraw", null);
            AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), "withdraw", new Object[0]);
        } else if (view == reelactFgMyBinding.f14275Oo0OOOo0OO) {
            m12214O0oOoO0oOo("click", "money", null);
            AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), "withdraw", new Object[0]);
        } else if (view == reelactFgMyBinding.f14287oOooooOooo) {
            m12214O0oOoO0oOo("click", "feedBack", null);
            AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), "feedBack", new Object[0]);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        EventBusRegisterUtil.f13858oOooOoOooO.m12229oOooOoOooO(this);
        ReelactFgMyBinding reelactFgMyBindingM12484oOoOoOoO = ReelactFgMyBinding.m12484oOoOoOoO(layoutInflater, viewGroup, false);
        this.f14637O0OOoO0OOo = reelactFgMyBindingM12484oOoOoOoO;
        return reelactFgMyBindingM12484oOoOoOoO.getRoot();
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f14637O0OOoO0OOo = null;
        EventBusRegisterUtil.f13858oOooOoOooO.m12230oOooooOooo(this);
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onReelsInitEvent(C5506oOooOoOooO c5506oOooOoOooO) {
        if (c5506oOooOoOooO.f14582oOooOoOooO.booleanValue()) {
            m12831Oo0OOOo0OO();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        UiUtils.m12254oOooooOooo(this.f14637O0OOoO0OOo.f14283OoOoOoOo);
        this.f14637O0OOoO0OOo.f14279OoO0OOoO0O.setText("1.1.2.9.251112");
        MineHistoryAdapter mineHistoryAdapter = new MineHistoryAdapter();
        this.f14638O0Oo0O0Oo0 = mineHistoryAdapter;
        this.f14637O0OOoO0OOo.f14272OOo0OOo0.setAdapter(mineHistoryAdapter);
        GridItemDecoration gridItemDecoration = new GridItemDecoration(PhoneUtils.m12277oOooOoOooO(8.0f), false);
        gridItemDecoration.m12237oOooOoOooO(0, 0);
        this.f14637O0OOoO0OOo.f14272OOo0OOo0.addItemDecoration(gridItemDecoration);
        this.f14638O0Oo0O0Oo0.m7038Ooo0OOoo0O(new BaseQuickAdapter.OnItemClickListener() { // from class: oo0O͍oo0Oઐ͍.oOoooĚoOoooюĚ
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
            /* renamed from: oOoooĚoOoooюĚ */
            public final void mo1093oOooooOooo(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                this.f18579oOooOoOooO.m12830Oo00oOo00o(baseQuickAdapter, view2, i);
            }
        });
        ReelactFgMyBinding reelactFgMyBinding = this.f14637O0OOoO0OOo;
        viewClick(reelactFgMyBinding.f14256O000oO000o, reelactFgMyBinding.f14285oOoOoOoO, reelactFgMyBinding.f14284oOOoooOOoo, reelactFgMyBinding.f14257O00ooO00oo, reelactFgMyBinding.f14282OoOO0OoOO0, reelactFgMyBinding.f14275Oo0OOOo0OO, reelactFgMyBinding.f14287oOooooOooo);
        if (MmKvManager.m12201oOooooOooo("hasEnterDetail")) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17133Oo00oOo00o(2);
        }
    }
}
