package com.lxj.xpopup.impl;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.google.android.material.transition.MaterialFade;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.O000oO000o;

/* loaded from: classes6.dex */
public class LoadingPopupView extends CenterPopupView {

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public View f13575OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public TextView f13576OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public EnumC5475oOooooOooo f13577OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public View f13578OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public CharSequence f13579OoOoOOoOoO;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public boolean f13580OoOoOoOo;

    /* renamed from: com.lxj.xpopup.impl.LoadingPopupView$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Runnable {
        public oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!LoadingPopupView.this.f13580OoOoOoOo) {
                TransitionManager.beginDelayedTransition(LoadingPopupView.this.f13459Oo0OOOo0OO, new TransitionSet().setDuration(LoadingPopupView.this.getAnimationDuration()).addTransition(new MaterialFade()).addTransition(new ChangeBounds()));
            }
            if (LoadingPopupView.this.f13579OoOoOOoOoO == null || LoadingPopupView.this.f13579OoOoOOoOoO.length() == 0) {
                O000oO000o.m12080OoO0oOoO0o(LoadingPopupView.this.f13576OoO0oOoO0o, false);
            } else {
                O000oO000o.m12080OoO0oOoO0o(LoadingPopupView.this.f13576OoO0oOoO0o, true);
                if (LoadingPopupView.this.f13576OoO0oOoO0o != null) {
                    LoadingPopupView.this.f13576OoO0oOoO0o.setText(LoadingPopupView.this.f13579OoOoOOoOoO);
                }
            }
            if (LoadingPopupView.this.f13577OoO0OoO0 == EnumC5475oOooooOooo.Spinner) {
                O000oO000o.m12080OoO0oOoO0o(LoadingPopupView.this.f13575OoO0OOoO0O, false);
                O000oO000o.m12080OoO0oOoO0o(LoadingPopupView.this.f13578OoOO0OoOO0, true);
            } else {
                O000oO000o.m12080OoO0oOoO0o(LoadingPopupView.this.f13575OoO0OOoO0O, true);
                O000oO000o.m12080OoO0oOoO0o(LoadingPopupView.this.f13578OoOO0OoOO0, false);
            }
        }
    }

    /* renamed from: com.lxj.xpopup.impl.LoadingPopupView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public enum EnumC5475oOooooOooo {
        Spinner,
        ProgressBar
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        this.f13576OoO0oOoO0o = (TextView) findViewById(R$id.tv_title);
        this.f13575OoO0OOoO0O = findViewById(R$id.loadProgress);
        this.f13578OoOO0OoOO0 = findViewById(R$id.loadview);
        getPopupImplView().setElevation(10.0f);
        if (this.f13460Oo0OoOo0Oo == 0) {
            getPopupImplView().setBackground(O000oO000o.m12059O0OOoO0OOo(Color.parseColor("#212121"), this.f13418oOOoooOOoo.f18479O0oO0O0oO0));
        }
        m12043o00OOo00OO();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOooƔOoOooғƔ */
    public void mo11984OoOooOoOoo() {
        super.mo11984OoOooOoOoo();
        this.f13580OoOoOoOo = false;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOoƒOoOoतƒ */
    public void mo11985OoOoOoOo() {
        super.mo11985OoOoOoOo();
        this.f13580OoOoOoOo = true;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.f13460Oo0OoOo0Oo;
        return i != 0 ? i : R$layout._xpopup_center_impl_loading;
    }

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public void m12043o00OOo00OO() {
        post(new oOooOoOooO());
    }
}
