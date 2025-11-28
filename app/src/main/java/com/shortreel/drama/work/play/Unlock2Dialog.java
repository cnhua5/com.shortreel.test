package com.shortreel.drama.work.play;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.shortreel.base.util.Popup.CommonFullScreenPopupView;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.EventBusRegisterUtil;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.databinding.ReelactDialogUnlock2Binding;
import com.shortreel.drama.work.cg.YingyongStateEvent;
import com.thinkup.expressad.om.o.m;
import org.greenrobot.eventbus.ThreadMode;
import p103Oo00Oo00.O0O0oO0O0o;
import p103Oo00Oo00.O0Oo0O0Oo0;
import p212o0Ooo0Oo.InterfaceC6379O0o0OO0o0O;

/* loaded from: classes6.dex */
public class Unlock2Dialog extends CommonFullScreenPopupView {

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public ReelactDialogUnlock2Binding f14686OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public TryUnlockDramaModel f14687OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public O0O0oO0O0o f14688OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public Activity f14689OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public CommonCallBack f14690Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public String f14691Ooo0OOoo0O;

    public Unlock2Dialog(Activity activity, String str, TryUnlockDramaModel tryUnlockDramaModel, CommonCallBack commonCallBack) {
        super(activity);
        this.f14689OoOoOoOo = activity;
        this.f14691Ooo0OOoo0O = str;
        this.f14687OoOoOOoOoO = tryUnlockDramaModel;
        this.f14690Ooo00Ooo00 = commonCallBack;
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    private void m12917o000oo000o() {
        this.f14686OoOO0OoOO0.f14241oOooooOooo.setVisibility(0);
        this.f14686OoOO0OoOO0.f14235O0OOoO0OOo.setText(this.f14687OoOoOOoOoO.button);
        this.f14686OoOO0OoOO0.f14237O0OooO0Ooo.setText(this.f14687OoOoOOoOoO.rmb);
        ReelactDialogUnlock2Binding reelactDialogUnlock2Binding = this.f14686OoOO0OoOO0;
        viewClick(reelactDialogUnlock2Binding.f14236O0Oo0O0Oo0, reelactDialogUnlock2Binding.f14238oOOoooOOoo, reelactDialogUnlock2Binding.f14234O0O0oO0O0o);
        if (TextUtils.isEmpty(this.f14687OoOoOOoOoO.button2)) {
            this.f14686OoOO0OoOO0.f14236O0Oo0O0Oo0.setVisibility(8);
            this.f14686OoOO0OoOO0.f14238oOOoooOOoo.setVisibility(0);
        } else {
            this.f14686OoOO0OoOO0.f14236O0Oo0O0Oo0.setVisibility(0);
            this.f14686OoOO0OoOO0.f14236O0Oo0O0Oo0.setText(this.f14687OoOoOOoOoO.button2);
            this.f14686OoOO0OoOO0.f14238oOOoooOOoo.setVisibility(8);
        }
        m12920o000o000();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        EventBusRegisterUtil.f13858oOooOoOooO.m12229oOooOoOooO(this);
        this.f14686OoOO0OoOO0 = ReelactDialogUnlock2Binding.m12477oOooOoOooO(getPopupImplView());
        O0Oo0O0Oo0.m2187oOooOoOooO().m2189O00ooO00oo();
        m12917o000oo000o();
    }

    @Override // com.shortreel.base.util.Popup.CommonFullScreenPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOoƒOoOoतƒ */
    public void mo11985OoOoOoOo() {
        super.mo11985OoOoOoOo();
        m12919o000Oo000O();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.reelact_dialog_unlock_2;
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final /* synthetic */ void m12918o0000o0000(int i, long j) {
        ReelactDialogUnlock2Binding reelactDialogUnlock2Binding = this.f14686OoOO0OoOO0;
        if (reelactDialogUnlock2Binding != null) {
            if (j <= 0) {
                mo12205oOoOoOoO("DramaUnlockView", "startCountdownComplete", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("countDownTime", i + ""));
                this.f14686OoOO0OoOO0.f14235O0OOoO0OOo.setText(this.f14687OoOoOOoOoO.button);
                this.f14686OoOO0OoOO0.f14235O0OOoO0OOo.performClick();
                return;
            }
            reelactDialogUnlock2Binding.f14235O0OOoO0OOo.setText(this.f14687OoOoOOoOoO.button + " " + j + "s");
        }
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public final void m12919o000Oo000O() {
        TryUnlockDramaModel tryUnlockDramaModel;
        O0O0oO0O0o o0O0oO0O0o = this.f14688OoOooOoOoo;
        if (o0O0oO0O0o != null) {
            o0O0oO0O0o.m2179O0OOoO0OOo();
            this.f14688OoOooOoOoo = null;
        }
        if (this.f14686OoOO0OoOO0 == null || (tryUnlockDramaModel = this.f14687OoOoOOoOoO) == null || TextUtils.isEmpty(tryUnlockDramaModel.button)) {
            return;
        }
        this.f14686OoOO0OoOO0.f14235O0OOoO0OOo.setText(this.f14687OoOoOOoOoO.button);
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public void m12920o000o000() {
        final int i;
        TryUnlockDramaModel tryUnlockDramaModel = this.f14687OoOoOOoOoO;
        if (tryUnlockDramaModel == null || (i = tryUnlockDramaModel.btCountDownTime) <= 0) {
            return;
        }
        mo12205oOoOoOoO("DramaUnlockView", "startCountdown", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("countDownTime", i + ""));
        if (this.f14688OoOooOoOoo == null) {
            this.f14688OoOooOoOoo = new O0O0oO0O0o();
        }
        this.f14688OoOooOoOoo.m2178O0O0oO0O0o(i, new O0O0oO0O0o.oOooOoOooO() { // from class: ooO0͐ooO0ࠡ͐.O0oO0űO0oO0ƙű
            @Override // p103Oo00Oo00.O0O0oO0O0o.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final void mo2182oOooOoOooO(long j) {
                this.f18678oOooOoOooO.m12918o0000o0000(i, j);
            }
        });
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onAppStateEvent(YingyongStateEvent yingyongStateEvent) {
        O0O0oO0O0o o0O0oO0O0o = this.f14688OoOooOoOoo;
        if (o0O0oO0O0o != null) {
            if (yingyongStateEvent.isEnterBackground) {
                o0O0oO0O0o.m2176O000oO000o();
            } else {
                o0O0oO0O0o.m2177O00ooO00oo();
            }
        }
    }

    @Override // com.shortreel.base.util.Popup.CommonFullScreenPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        ReelactDialogUnlock2Binding reelactDialogUnlock2Binding = this.f14686OoOO0OoOO0;
        if (reelactDialogUnlock2Binding == null || this.f14689OoOoOoOo == null) {
            return;
        }
        if (view == reelactDialogUnlock2Binding.f14236O0Oo0O0Oo0 || view == reelactDialogUnlock2Binding.f14238oOOoooOOoo) {
            mo12206oOooOoOooO("click", m.nnmm);
            CommonCallBack commonCallBack = this.f14690Ooo00Ooo00;
            if (commonCallBack != null) {
                commonCallBack.onResult(Boolean.FALSE);
            }
            mo11970O0oo0O0oo0();
            return;
        }
        if (view == reelactDialogUnlock2Binding.f14234O0O0oO0O0o) {
            m12919o000Oo000O();
            if (this.f14687OoOoOOoOoO != null) {
                mo12206oOooOoOooO("unlock", "click");
            }
            CommonCallBack commonCallBack2 = this.f14690Ooo00Ooo00;
            if (commonCallBack2 != null) {
                commonCallBack2.onResult(Boolean.TRUE);
            }
            mo11970O0oo0O0oo0();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
        this.f14686OoOO0OoOO0 = null;
        EventBusRegisterUtil.f13858oOooOoOooO.m12230oOooooOooo(this);
    }
}
