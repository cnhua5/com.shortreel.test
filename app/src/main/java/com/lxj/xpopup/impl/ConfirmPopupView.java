package com.lxj.xpopup.impl;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.lxj.xpopup.R$color;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.O000oO000o;
import p166OoooOooo.oOooOoOooO;
import p291oo00Ooo00O.C6585oOooooOooo;
import p311ooOO0ooOO0.InterfaceC6616oOooOoOooO;
import p311ooOO0ooOO0.oOoOoOoO;

/* loaded from: classes6.dex */
public class ConfirmPopupView extends CenterPopupView implements View.OnClickListener {

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public TextView f13552OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public TextView f13553OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public oOoOoOoO f13554OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public TextView f13555OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public CharSequence f13556OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public CharSequence f13557OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public TextView f13558OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public CharSequence f13559Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public CharSequence f13560Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public CharSequence f13561Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public EditText f13562OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public View f13563Oooo0Oooo0;

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public boolean f13564OooooOoooo;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public View f13565OoooOooo;

    public ConfirmPopupView(Context context, int i) {
        super(context);
        this.f13564OooooOoooo = false;
        this.f13460Oo0OoOo0Oo = i;
        m12002OoooOooo();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo11962O0Oo0O0Oo0() {
        super.mo11962O0Oo0O0Oo0();
        this.f13553OoO0oOoO0o.setTextColor(getResources().getColor(R$color._xpopup_white_color));
        this.f13552OoO0OOoO0O.setTextColor(getResources().getColor(R$color._xpopup_white_color));
        this.f13555OoOO0OoOO0.setTextColor(getResources().getColor(R$color._xpopup_white_color));
        this.f13558OoOoOoOo.setTextColor(getResources().getColor(R$color._xpopup_white_color));
        View view = this.f13563Oooo0Oooo0;
        if (view != null) {
            view.setBackgroundColor(getResources().getColor(R$color._xpopup_list_dark_divider));
        }
        View view2 = this.f13565OoooOooo;
        if (view2 != null) {
            view2.setBackgroundColor(getResources().getColor(R$color._xpopup_list_dark_divider));
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0OooūO0Oooېū */
    public void mo11963O0OooO0Ooo() {
        super.mo11963O0OooO0Ooo();
        this.f13553OoO0oOoO0o.setTextColor(getResources().getColor(R$color._xpopup_content_color));
        this.f13552OoO0OOoO0O.setTextColor(getResources().getColor(R$color._xpopup_content_color));
        this.f13555OoOO0OoOO0.setTextColor(Color.parseColor("#666666"));
        this.f13558OoOoOoOo.setTextColor(oOooOoOooO.m4182oOoOoOoO());
        View view = this.f13563Oooo0Oooo0;
        if (view != null) {
            view.setBackgroundColor(getResources().getColor(R$color._xpopup_list_divider));
        }
        View view2 = this.f13565OoooOooo;
        if (view2 != null) {
            view2.setBackgroundColor(getResources().getColor(R$color._xpopup_list_divider));
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        this.f13553OoO0oOoO0o = (TextView) findViewById(R$id.tv_title);
        this.f13552OoO0OOoO0O = (TextView) findViewById(R$id.tv_content);
        this.f13555OoOO0OoOO0 = (TextView) findViewById(R$id.tv_cancel);
        this.f13558OoOoOoOo = (TextView) findViewById(R$id.tv_confirm);
        this.f13552OoO0OOoO0O.setMovementMethod(LinkMovementMethod.getInstance());
        this.f13562OooOoOooOo = (EditText) findViewById(R$id.et_input);
        this.f13563Oooo0Oooo0 = findViewById(R$id.xpopup_divider1);
        this.f13565OoooOooo = findViewById(R$id.xpopup_divider2);
        this.f13555OoOO0OoOO0.setOnClickListener(this);
        this.f13558OoOoOoOo.setOnClickListener(this);
        if (TextUtils.isEmpty(this.f13556OoOoOOoOoO)) {
            O000oO000o.m12080OoO0oOoO0o(this.f13553OoO0oOoO0o, false);
        } else {
            this.f13553OoO0oOoO0o.setText(this.f13556OoOoOOoOoO);
        }
        if (TextUtils.isEmpty(this.f13557OoOooOoOoo)) {
            O000oO000o.m12080OoO0oOoO0o(this.f13552OoO0OOoO0O, false);
        } else {
            this.f13552OoO0OOoO0O.setText(this.f13557OoOooOoOoo);
        }
        if (!TextUtils.isEmpty(this.f13560Ooo0OOoo0O)) {
            this.f13555OoOO0OoOO0.setText(this.f13560Ooo0OOoo0O);
        }
        if (!TextUtils.isEmpty(this.f13561Ooo0oOoo0o)) {
            this.f13558OoOoOoOo.setText(this.f13561Ooo0oOoo0o);
        }
        if (this.f13564OooooOoooo) {
            O000oO000o.m12080OoO0oOoO0o(this.f13555OoOO0OoOO0, false);
            O000oO000o.m12080OoO0oOoO0o(this.f13565OoooOooo, false);
        }
        m12001OooooOoooo();
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public ConfirmPopupView m12029OoooOOoooO(CharSequence charSequence) {
        this.f13560Ooo0OOoo0O = charSequence;
        return this;
    }

    public TextView getCancelTextView() {
        return (TextView) findViewById(R$id.tv_cancel);
    }

    public TextView getConfirmTextView() {
        return (TextView) findViewById(R$id.tv_confirm);
    }

    public TextView getContentTextView() {
        return (TextView) findViewById(R$id.tv_content);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.f13460Oo0OoOo0Oo;
        return i != 0 ? i : R$layout._xpopup_center_impl_confirm;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return 0;
        }
        int i = c6585oOooooOooo.f18476O0o00O0o00;
        return i == 0 ? (int) (O000oO000o.m12064O0o0oO0o0o(getContext()) * 0.8d) : i;
    }

    public TextView getTitleTextView() {
        return (TextView) findViewById(R$id.tv_title);
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public ConfirmPopupView m12030o0000o0000(CharSequence charSequence) {
        this.f13561Ooo0oOoo0o = charSequence;
        return this;
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public ConfirmPopupView m12031o000Oo000O(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.f13556OoOoOOoOoO = charSequence;
        this.f13557OoOooOoOoo = charSequence2;
        this.f13559Ooo00Ooo00 = charSequence3;
        return this;
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public ConfirmPopupView m12032o000o000(oOoOoOoO oooooooo, InterfaceC6616oOooOoOooO interfaceC6616oOooOoOooO) {
        this.f13554OoO0OoO0 = oooooooo;
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f13555OoOO0OoOO0) {
            mo11970O0oo0O0oo0();
            return;
        }
        if (view == this.f13558OoOoOoOo) {
            oOoOoOoO oooooooo = this.f13554OoO0OoO0;
            if (oooooooo != null) {
                oooooooo.onConfirm();
            }
            if (this.f13418oOOoooOOoo.f18512oOoOoOoO.booleanValue()) {
                mo11970O0oo0O0oo0();
            }
        }
    }
}
