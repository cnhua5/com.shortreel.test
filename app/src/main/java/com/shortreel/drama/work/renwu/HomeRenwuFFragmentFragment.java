package com.shortreel.drama.work.renwu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.shortreel.base.util.basic.MCommonFFragment;
import com.shortreel.base.util.retrofit.RetrofitManager;
import com.shortreel.base.util.utils.EventBusRegisterUtil;
import com.shortreel.base.util.utils.ItemDecoration.SpacesDecoration;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.base.util.utils.statusView.StatusViewUtils;
import com.shortreel.drama.R$color;
import com.shortreel.drama.R$id;
import com.shortreel.drama.databinding.ReelactFragmentRenwuBinding;
import com.shortreel.drama.work.circleview.RewardDialogEvent;
import java.lang.reflect.InvocationTargetException;
import org.greenrobot.eventbus.ThreadMode;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p167OoooOooo.InterfaceC1450oOooOoOooO;
import p212o0Ooo0Oo.InterfaceC6379O0o0OO0o0O;
import p246oO0OoO0O.AbstractC6497oOooooOooo;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes6.dex */
public class HomeRenwuFFragmentFragment extends MCommonFFragment implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public ReelactFragmentRenwuBinding f14714O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public RenwuAdapter f14715O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public TaskModel f14716O0OooO0Ooo;

    /* renamed from: com.shortreel.drama.work.renwu.HomeRenwuFFragmentFragment$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Callback {
        public oOooOoOooO() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (response == null || response.body() == null) {
                return;
            }
            if (HomeRenwuFFragmentFragment.this.f14715O0Oo0O0Oo0 != null) {
                HomeRenwuFFragmentFragment.this.f14715O0Oo0O0Oo0.submitList(((TaskModel) response.body()).items);
            }
            HomeRenwuFFragmentFragment.this.f14716O0OooO0Ooo = (TaskModel) response.body();
            HomeRenwuFFragmentFragment.this.m12973Oo0OOOo0OO();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public /* synthetic */ void m12971OOoOOOoO(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ChatEnter chatEnter = (ChatEnter) baseQuickAdapter.getItem(i);
        if (chatEnter != null) {
            if ("getreward".equals(chatEnter.action)) {
                AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), "home", new Object[0]);
            } else {
                AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), chatEnter.action, chatEnter.param0, chatEnter.param1);
            }
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    private void m12972Oo00oOo00o() {
        ((InterfaceC1450oOooOoOooO) RetrofitManager.m12222oOoOoOoO().create(InterfaceC1450oOooOoOooO.class)).m4198oOoOoOoO(0, 20).enqueue(new oOooOoOooO());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public void m12973Oo0OOOo0OO() {
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public void mo1879oOOoooOOoo() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.mo1879oOOoooOOoo();
        StatusViewUtils.m12320oOOoooOOoo(getActivity(), false);
        m12972Oo00oOo00o();
        ReelactFragmentRenwuBinding reelactFragmentRenwuBinding = this.f14714O0OOoO0OOo;
        if (reelactFragmentRenwuBinding != null) {
            reelactFragmentRenwuBinding.f14295O000oO000o.setVisible(true);
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public void mo1881oOooOoOooO() {
        super.mo1881oOooOoOooO();
        ReelactFragmentRenwuBinding reelactFragmentRenwuBinding = this.f14714O0OOoO0OOo;
        if (reelactFragmentRenwuBinding != null) {
            reelactFragmentRenwuBinding.f14295O000oO000o.setVisible(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        EventBusRegisterUtil.f13858oOooOoOooO.m12229oOooOoOooO(this);
        ReelactFragmentRenwuBinding reelactFragmentRenwuBindingM12493oOoOoOoO = ReelactFragmentRenwuBinding.m12493oOoOoOoO(layoutInflater, viewGroup, false);
        this.f14714O0OOoO0OOo = reelactFragmentRenwuBindingM12493oOoOoOoO;
        return reelactFragmentRenwuBindingM12493oOoOoOoO.getRoot();
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f14714O0OOoO0OOo = null;
        EventBusRegisterUtil.f13858oOooOoOooO.m12230oOooooOooo(this);
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onRewardEvent(RewardDialogEvent rewardDialogEvent) {
        m12972Oo00oOo00o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ReelactFragmentRenwuBinding reelactFragmentRenwuBinding = this.f14714O0OOoO0OOo;
        if (reelactFragmentRenwuBinding == null) {
            return;
        }
        UiUtils.m12254oOooooOooo(reelactFragmentRenwuBinding.f14296oOOoooOOoo);
        RenwuAdapter renwuAdapter = new RenwuAdapter();
        this.f14715O0Oo0O0Oo0 = renwuAdapter;
        this.f14714O0OOoO0OOo.f14297oOoOoOoO.setAdapter(renwuAdapter);
        SpacesDecoration spacesDecoration = new SpacesDecoration(getContext(), 1, 0, 0);
        spacesDecoration.m12238O000oO000o(R$color.transparent_reelact, PhoneUtils.m12277oOooOoOooO(12.0f), 0.0f, 0.0f);
        this.f14714O0OOoO0OOo.f14297oOoOoOoO.addItemDecoration(spacesDecoration);
        this.f14715O0Oo0O0Oo0.m7021O0Oo0O0Oo0(R$id.tv_bt, new BaseQuickAdapter.OnItemChildClickListener() { // from class: ooOo͒ooOoฺ͒.oOooOęoOooOၑę
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemChildClickListener
            /* renamed from: oOooOęoOooOၑę */
            public final void mo7042oOooOoOooO(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                this.f19110oOooOoOooO.m12971OOoOOOoO(baseQuickAdapter, view2, i);
            }
        });
    }
}
