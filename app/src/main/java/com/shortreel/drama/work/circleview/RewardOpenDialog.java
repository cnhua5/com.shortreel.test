package com.shortreel.drama.work.circleview;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.google.common.base.OOo0OOo0;
import com.shortreel.base.util.Popup.CommonFullScreenPopupView;
import com.shortreel.base.util.retrofit.RetrofitManager;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.databinding.ReelactDialogRewardDoubleBinding;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.common.n.mo;
import com.thinkup.expressad.om.o.m;
import java.util.AbstractMap;
import java.util.Map;
import p103Oo00Oo00.O0Oo0O0Oo0;
import p112Oo0OOo0O.oOOoooOOoo;
import p212o0Ooo0Oo.oOoOoOoO;
import p220o0o0o0o0.AbstractC6413Oo0oOOo0oO;
import p220o0o0o0o0.InterfaceC6406O0oO0O0oO0;
import p220o0o0o0o0.O0OOoO0OOo;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes6.dex */
public class RewardOpenDialog extends CommonFullScreenPopupView {

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public ReelactDialogRewardDoubleBinding f14530OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public String f14531OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public Activity f14532OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public int f14533OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public ObjectAnimator f14534Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public String f14535Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public GetRedpacketModel f14536Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public String f14537OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public String f14538Oooo0Oooo0;

    /* renamed from: com.shortreel.drama.work.circleview.RewardOpenDialog$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements InterfaceC6406O0oO0O0oO0 {
        public oOooOoOooO() {
        }

        @Override // p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo12713oOooOoOooO(TUAdInfo tUAdInfo, String str) {
            RewardOpenDialog rewardOpenDialog = RewardOpenDialog.this;
            rewardOpenDialog.f14538Oooo0Oooo0 = AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tUAdInfo, mo.nm.m, rewardOpenDialog.f14531OoOoOOoOoO);
            BaseLog.m12271oOooooOooo("unlockByAd  onShow");
            RewardOpenDialog.this.mo12206oOooOoOooO("doubleRewardAd", "onShow");
            PSSDK.RevenueInfo revenueInfo = new PSSDK.RevenueInfo(PSSDK.RevenueInfo.RevenueType.IAA, PSSDK.RevenueInfo.CurrencyType.USD);
            revenueInfo.revenue((float) (tUAdInfo.getEcpm() / 1000.0d));
            revenueInfo.adnName(tUAdInfo.getNetworkName());
            revenueInfo.adFormat(RewardOpenDialog.this.f14533OoOoOoOo == 0 ? PSSDK.RevenueInfo.AdFormat.REWARD_VIDEO : PSSDK.RevenueInfo.AdFormat.INTERSTITIAL_VIDEO);
            revenueInfo.aboutUnlock(false);
            PSSDK.reportRevenueInfo(revenueInfo);
        }

        @Override // p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void mo12714oOooooOooo(int i) {
            RewardOpenDialog.this.mo12206oOooOoOooO("doubleRewardAd", "onClose");
            if (i == 1 || i == 4) {
                RewardOpenDialog.this.m12708o00Ooo00Oo("");
            } else if (i != 100 && i != 2) {
                RewardOpenDialog.this.m12708o00Ooo00Oo("");
            } else {
                RewardOpenDialog rewardOpenDialog = RewardOpenDialog.this;
                rewardOpenDialog.m12708o00Ooo00Oo(rewardOpenDialog.f14538Oooo0Oooo0);
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.circleview.RewardOpenDialog$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5498oOooooOooo implements Callback {
        public C5498oOooooOooo() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            RewardOpenDialog.this.m12710o00ooo00oo();
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (response == null || response.body() == null) {
                RewardOpenDialog.this.m12710o00ooo00oo();
                return;
            }
            GetRedpacketModel getRedpacketModel = (GetRedpacketModel) response.body();
            if (getRedpacketModel.state == 0) {
                RewardOpenDialog.this.f14537OooOoOooOo = getRedpacketModel.reward;
            }
            RewardOpenDialog.this.m12710o00ooo00oo();
        }
    }

    public RewardOpenDialog(Activity activity, String str, GetRedpacketModel getRedpacketModel) {
        super(activity);
        this.f14532OoOooOoOoo = activity;
        this.f14535Ooo0OOoo0O = str;
        this.f14536Ooo0oOoo0o = getRedpacketModel;
        this.f14533OoOoOoOo = getRedpacketModel.adType;
        this.f14531OoOoOOoOoO = getRedpacketModel.adCode;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        this.f14530OoOO0OoOO0 = ReelactDialogRewardDoubleBinding.m12469oOooOoOooO(getPopupImplView());
        O0Oo0O0Oo0.m2187oOooOoOooO().m2189O00ooO00oo();
        m12711o0O0Oo0O0O();
    }

    @Override // com.shortreel.base.util.Popup.CommonFullScreenPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOooƔOoOooғƔ */
    public void mo11984OoOooOoOoo() {
        super.mo11984OoOooOoOoo();
        oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(new RewardDialogEvent(1));
    }

    @Override // com.shortreel.base.util.Popup.CommonFullScreenPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOoƒOoOoतƒ */
    public void mo11985OoOoOoOo() {
        super.mo11985OoOoOoOo();
        O0OOoO0OOo.m17119O0oOoO0oOo().m17133Oo00oOo00o(2);
        RewardDialogEvent rewardDialogEvent = new RewardDialogEvent(2);
        if (!TextUtils.isEmpty(this.f14537OooOoOooOo)) {
            rewardDialogEvent.reward = this.f14537OooOoOooOo;
        }
        oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(rewardDialogEvent);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.reelact_dialog_reward_double;
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public final void m12708o00Ooo00Oo(String str) {
        ((TimerApi) RetrofitManager.m12222oOoOoOoO().create(TimerApi.class)).getAdReward(this.f14535Ooo0OOoo0O, str, 0).enqueue(new C5498oOooooOooo());
    }

    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public final /* synthetic */ void m12709o00o0o00o0() {
        ReelactDialogRewardDoubleBinding reelactDialogRewardDoubleBinding = this.f14530OoOO0OoOO0;
        if (reelactDialogRewardDoubleBinding != null) {
            reelactDialogRewardDoubleBinding.f14197O0OOoO0OOo.setVisibility(0);
        }
    }

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public final void m12710o00ooo00oo() {
        if (this.f14530OoOO0OoOO0 != null) {
            mo11970O0oo0O0oo0();
        }
    }

    /* renamed from: o0O0OƱo0O0OĦƱ, reason: contains not printable characters */
    public final void m12711o0O0Oo0O0O() {
        this.f14530OoOO0OoOO0.f14202oOooooOooo.setVisibility(0);
        this.f14530OoOO0OoOO0.f14196O0O0oO0O0o.setText(this.f14536Ooo0oOoo0o.button);
        this.f14530OoOO0OoOO0.f14197O0OOoO0OOo.setText(this.f14536Ooo0oOoo0o.desc);
        if (!TextUtils.isEmpty(this.f14536Ooo0oOoo0o.title)) {
            this.f14530OoOO0OoOO0.f14198O0Oo0O0Oo0.setText(Html.fromHtml(this.f14536Ooo0oOoo0o.title));
        }
        ReelactDialogRewardDoubleBinding reelactDialogRewardDoubleBinding = this.f14530OoOO0OoOO0;
        viewClick(reelactDialogRewardDoubleBinding.f14197O0OOoO0OOo, reelactDialogRewardDoubleBinding.f14195O00ooO00oo);
        int i = this.f14533OoOoOoOo;
        if (i == 0) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17134Oo0OOOo0OO(2, this.f14531OoOoOOoOoO);
        } else if (i == 1) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17134Oo0OOOo0OO(1, this.f14531OoOoOOoOoO);
        }
        ObjectAnimator objectAnimatorM2185oOooOoOooO = p103Oo00Oo00.O0OOoO0OOo.m2185oOooOoOooO(this.f14530OoOO0OoOO0.f14194O000oO000o, 5000L);
        this.f14534Ooo00Ooo00 = objectAnimatorM2185oOooOoOooO;
        objectAnimatorM2185oOooOoOooO.start();
        int i2 = this.f14536Ooo0oOoo0o.cancelTime;
        if (i2 == -1) {
            this.f14530OoOO0OoOO0.f14197O0OOoO0OOo.setVisibility(8);
        } else if (i2 == 0) {
            this.f14530OoOO0OoOO0.f14197O0OOoO0OOo.setVisibility(0);
        } else {
            this.f14530OoOO0OoOO0.f14197O0OOoO0OOo.postDelayed(new Runnable() { // from class: o0oo̾o0ooޅ̾.O0OooūO0Oooېū
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17717oOOoooOOoo.m12709o00o0o00o0();
                }
            }, this.f14536Ooo0oOoo0o.cancelTime * 1000);
        }
    }

    @Override // com.shortreel.base.util.Popup.CommonFullScreenPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        ReelactDialogRewardDoubleBinding reelactDialogRewardDoubleBinding = this.f14530OoOO0OoOO0;
        if (reelactDialogRewardDoubleBinding == null || this.f14532OoOooOoOoo == null) {
            return;
        }
        if (view == reelactDialogRewardDoubleBinding.f14197O0OOoO0OOo) {
            mo12206oOooOoOooO("click", m.nnmm);
            m12708o00Ooo00Oo("");
            mo11970O0oo0O0oo0();
        } else if (view == reelactDialogRewardDoubleBinding.f14195O00ooO00oo) {
            GetRedpacketModel getRedpacketModel = this.f14536Ooo0oOoo0o;
            if (getRedpacketModel != null) {
                mo12205oOoOoOoO("click", "bt", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("money", OOo0OOo0.m10720O000oO000o(getRedpacketModel.reward))}));
            }
            m12712oo000oo000();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
        this.f14530OoOO0OoOO0 = null;
        ObjectAnimator objectAnimator = this.f14534Ooo00Ooo00;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.f14534Ooo00Ooo00 = null;
        }
    }

    /* renamed from: oo000ưoo000ວư, reason: contains not printable characters */
    public final void m12712oo000oo000() {
        oOooOoOooO oooooooooo = new oOooOoOooO();
        int i = this.f14533OoOoOoOo;
        if (i == 0) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17143OoOooOoOoo(this.f14532OoOooOoOoo, "RewardTimerDialog", this.f14531OoOoOOoOoO, oooooooooo);
        } else if (i == 1) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17144OoOoOoOo(this.f14532OoOooOoOoo, "RewardTimerDialog", this.f14531OoOoOOoOoO, oooooooooo);
        }
    }
}
