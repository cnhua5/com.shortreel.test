package com.shortreel.drama.work.tixian;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.Popup.CommonCenterPopupView;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.databinding.ReelactDialogTixianTwoBinding;
import p103Oo00Oo00.O0OOoO0OOo;

/* loaded from: classes6.dex */
public class WithdrawTwoDialog extends CommonCenterPopupView {

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public ObjectAnimator f14745OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public ValueAnimator f14746OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public ReelactDialogTixianTwoBinding f14747OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public String f14748OoOO0OoOO0;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public CommonCallBack f14749OoOoOoOo;

    /* renamed from: com.shortreel.drama.work.tixian.WithdrawTwoDialog$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends AnimatorListenerAdapter {
        public oOooOoOooO() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            WithdrawTwoDialog.this.m13020o000Oo000O();
        }
    }

    public WithdrawTwoDialog(Context context, String str, CommonCallBack commonCallBack) {
        super(context);
        this.f14748OoOO0OoOO0 = str;
        this.f14749OoOoOoOo = commonCallBack;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        ReelactDialogTixianTwoBinding reelactDialogTixianTwoBindingM12473oOooOoOooO = ReelactDialogTixianTwoBinding.m12473oOooOoOooO(getPopupImplView());
        this.f14747OoO0OoO0 = reelactDialogTixianTwoBindingM12473oOooOoOooO;
        viewClick(reelactDialogTixianTwoBindingM12473oOooOoOooO.f14219O0o0OO0o0O, reelactDialogTixianTwoBindingM12473oOooOoOooO.f14226oOooooOooo, reelactDialogTixianTwoBindingM12473oOooOoOooO.f14224oOoOoOoO);
        int iM12188O00ooO00oo = MmKvManager.m12188O00ooO00oo("key_last_pay_way", -1);
        if (iM12188O00ooO00oo > -1) {
            this.f14747OoO0OoO0.f14214O0O0oO0O0o.setImageDrawable(ContextCompat.getDrawable(getContext(), new TixianWayModel(iM12188O00ooO00oo).getResId()));
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 25, 50, 50, 50, 75, 100);
        this.f14746OoO0oOoO0o = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(2000L);
        this.f14746OoO0oOoO0o.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ooo0͓ooo0ӓ͓.oOoOŞoOoO๓Ş
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f19222oOOoooOOoo.m13021o000o000(valueAnimator);
            }
        });
        this.f14746OoO0oOoO0o.addListener(new oOooOoOooO());
        this.f14746OoO0oOoO0o.start();
        this.f14747OoO0OoO0.f14221O0oO0O0oO0.setText(this.f14748OoOO0OoOO0);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.reelact_dialog_tixian_two;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupWidth() {
        return PhoneUtils.m12274O00ooO00oo(getContext());
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public final void m13020o000Oo000O() {
        ReelactDialogTixianTwoBinding reelactDialogTixianTwoBinding = this.f14747OoO0OoO0;
        if (reelactDialogTixianTwoBinding != null) {
            ObjectAnimator objectAnimatorM2185oOooOoOooO = O0OOoO0OOo.m2185oOooOoOooO(reelactDialogTixianTwoBinding.f14213O00ooO00oo, 1200L);
            this.f14745OoO0OOoO0O = objectAnimatorM2185oOooOoOooO;
            objectAnimatorM2185oOooOoOooO.start();
        }
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public final /* synthetic */ void m13021o000o000(ValueAnimator valueAnimator) {
        if (valueAnimator != null) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ReelactDialogTixianTwoBinding reelactDialogTixianTwoBinding = this.f14747OoO0OoO0;
            if (reelactDialogTixianTwoBinding != null) {
                reelactDialogTixianTwoBinding.f14215O0OOoO0OOo.setProgress(iIntValue);
            }
        }
    }

    @Override // com.shortreel.base.util.Popup.CommonCenterPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        ReelactDialogTixianTwoBinding reelactDialogTixianTwoBinding = this.f14747OoO0OoO0;
        if (reelactDialogTixianTwoBinding == null) {
            return;
        }
        if (view == reelactDialogTixianTwoBinding.f14219O0o0OO0o0O) {
            mo12206oOooOoOooO("click", "tvBt");
            mo11970O0oo0O0oo0();
            CommonCallBack commonCallBack = this.f14749OoOoOoOo;
            if (commonCallBack != null) {
                commonCallBack.onResult("bt");
                return;
            }
            return;
        }
        if (view == reelactDialogTixianTwoBinding.f14226oOooooOooo) {
            mo12206oOooOoOooO("click", "back");
            mo11970O0oo0O0oo0();
            CommonCallBack commonCallBack2 = this.f14749OoOoOoOo;
            if (commonCallBack2 != null) {
                commonCallBack2.onResult("back");
                return;
            }
            return;
        }
        if (view == reelactDialogTixianTwoBinding.f14224oOoOoOoO) {
            mo12206oOooOoOooO("click", "close");
            mo11970O0oo0O0oo0();
            CommonCallBack commonCallBack3 = this.f14749OoOoOoOo;
            if (commonCallBack3 != null) {
                commonCallBack3.onResult("close");
            }
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
        this.f14747OoO0OoO0 = null;
        ObjectAnimator objectAnimator = this.f14745OoO0OOoO0O;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ValueAnimator valueAnimator = this.f14746OoO0oOoO0o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }
}
