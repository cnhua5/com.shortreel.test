package com.lxj.xpopup.impl;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.lxj.xpopup.impl.InputConfirmPopupView;
import com.lxj.xpopup.util.O000oO000o;
import p166OoooOooo.oOooOoOooO;

/* loaded from: classes6.dex */
public class InputConfirmPopupView extends ConfirmPopupView implements View.OnClickListener {

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public CharSequence f13574OoooOOoooO;

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public static /* synthetic */ void m12035o000oo000o(InputConfirmPopupView inputConfirmPopupView) {
        if (inputConfirmPopupView.f13562OooOoOooOo.getMeasuredWidth() > 0) {
            inputConfirmPopupView.f13562OooOoOooOo.setBackgroundDrawable(O000oO000o.m12061O0OooO0Ooo(O000oO000o.m12058O0O0oO0O0o(inputConfirmPopupView.getContext(), inputConfirmPopupView.f13562OooOoOooOo.getMeasuredWidth(), Color.parseColor("#888888")), O000oO000o.m12058O0O0oO0O0o(inputConfirmPopupView.getContext(), inputConfirmPopupView.f13562OooOoOooOo.getMeasuredWidth(), oOooOoOooO.m4182oOoOoOoO())));
        }
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo11962O0Oo0O0Oo0() {
        super.mo11962O0Oo0O0Oo0();
        this.f13562OooOoOooOo.setHintTextColor(Color.parseColor("#888888"));
        this.f13562OooOoOooOo.setTextColor(Color.parseColor("#dddddd"));
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0OooūO0Oooېū */
    public void mo11963O0OooO0Ooo() {
        super.mo11963O0OooO0Ooo();
        this.f13562OooOoOooOo.setHintTextColor(Color.parseColor("#888888"));
        this.f13562OooOoOooOo.setTextColor(Color.parseColor("#333333"));
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        O000oO000o.m12080OoO0oOoO0o(this.f13562OooOoOooOo, true);
        if (!TextUtils.isEmpty(this.f13559Ooo00Ooo00)) {
            this.f13562OooOoOooOo.setHint(this.f13559Ooo00Ooo00);
        }
        if (!TextUtils.isEmpty(this.f13574OoooOOoooO)) {
            this.f13562OooOoOooOo.setText(this.f13574OoooOOoooO);
            this.f13562OooOoOooOo.setSelection(this.f13574OoooOOoooO.length());
        }
        O000oO000o.m12081OoO0OoO0(this.f13562OooOoOooOo, oOooOoOooO.m4182oOoOoOoO());
        if (this.f13460Oo0OoOo0Oo == 0) {
            this.f13562OooOoOooOo.post(new Runnable() { // from class: o0O0ˏo0O0ӏˏ.oOooOęoOooOၑę
                @Override // java.lang.Runnable
                public final void run() {
                    InputConfirmPopupView.m12035o000oo000o(this.f17081oOOoooOOoo);
                }
            });
        }
    }

    public EditText getEditText() {
        return this.f13562OooOoOooOo;
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f13555OoOO0OoOO0) {
            mo11970O0oo0O0oo0();
        } else if (view == this.f13558OoOoOoOo && this.f13418oOOoooOOoo.f18512oOoOoOoO.booleanValue()) {
            mo11970O0oo0O0oo0();
        }
    }
}
