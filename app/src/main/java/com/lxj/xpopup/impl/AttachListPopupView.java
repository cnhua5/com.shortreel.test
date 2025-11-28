package com.lxj.xpopup.impl;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.R$color;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.util.O000oO000o;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes6.dex */
public class AttachListPopupView extends AttachPopupView {

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public RecyclerView f13520OoOooOoOoo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public int f13521Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public int f13522Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public int f13523Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public String[] f13524OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public int[] f13525Oooo0Oooo0;

    /* renamed from: com.lxj.xpopup.impl.AttachListPopupView$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends EasyAdapter {
        public oOooOoOooO(List list, int i) {
            super(list, i);
        }

        @Override // com.lxj.easyadapter.EasyAdapter
        /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo11906Oo0OOOo0OO(ViewHolder viewHolder, String str, int i) {
            viewHolder.m11944oOOoooOOoo(R$id.tv_text, str);
            ImageView imageView = (ImageView) viewHolder.m11945oOoOoOoO(R$id.iv_image);
            int[] iArr = AttachListPopupView.this.f13525Oooo0Oooo0;
            if (iArr == null || iArr.length <= i) {
                O000oO000o.m12080OoO0oOoO0o(imageView, false);
            } else if (imageView != null) {
                O000oO000o.m12080OoO0oOoO0o(imageView, true);
                imageView.setBackgroundResource(AttachListPopupView.this.f13525Oooo0Oooo0[i]);
            }
            AttachListPopupView attachListPopupView = AttachListPopupView.this;
            if (attachListPopupView.f13522Ooo0OOoo0O == 0) {
                if (attachListPopupView.f13418oOOoooOOoo.f18497OoOoOOoOoO) {
                    ((TextView) viewHolder.m11947oOooooOooo(R$id.tv_text)).setTextColor(AttachListPopupView.this.getResources().getColor(R$color._xpopup_white_color));
                } else {
                    ((TextView) viewHolder.m11947oOooooOooo(R$id.tv_text)).setTextColor(AttachListPopupView.this.getResources().getColor(R$color._xpopup_dark_color));
                }
                ((LinearLayout) viewHolder.m11947oOooooOooo(R$id._ll_temp)).setGravity(AttachListPopupView.this.f13523Ooo0oOoo0o);
            }
        }
    }

    /* renamed from: com.lxj.xpopup.impl.AttachListPopupView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5472oOooooOooo extends MultiItemTypeAdapter.SimpleOnItemClickListener {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ EasyAdapter f13527oOooOoOooO;

        public C5472oOooooOooo(EasyAdapter easyAdapter) {
            this.f13527oOooOoOooO = easyAdapter;
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.SimpleOnItemClickListener, com.lxj.easyadapter.MultiItemTypeAdapter.OnItemClickListener
        /* renamed from: oOooOęoOooOၑę */
        public void mo11941oOooOoOooO(View view, RecyclerView.ViewHolder viewHolder, int i) {
            AttachListPopupView.m12020o000Oo000O(AttachListPopupView.this);
            if (AttachListPopupView.this.f13418oOOoooOOoo.f18512oOoOoOoO.booleanValue()) {
                AttachListPopupView.this.mo11970O0oo0O0oo0();
            }
        }
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public static /* synthetic */ p311ooOO0ooOO0.O000oO000o m12020o000Oo000O(AttachListPopupView attachListPopupView) {
        attachListPopupView.getClass();
        return null;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo11962O0Oo0O0Oo0() {
        super.mo11962O0Oo0O0Oo0();
        ((VerticalRecyclerView) this.f13520OoOooOoOoo).setupDivider(Boolean.TRUE);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0OooūO0Oooېū */
    public void mo11963O0OooO0Ooo() {
        super.mo11963O0OooO0Ooo();
        ((VerticalRecyclerView) this.f13520OoOooOoOoo).setupDivider(Boolean.FALSE);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recyclerView);
        this.f13520OoOooOoOoo = recyclerView;
        if (this.f13521Ooo00Ooo00 != 0) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        List listAsList = Arrays.asList(this.f13524OooOoOooOo);
        int i = this.f13522Ooo0OOoo0O;
        if (i == 0) {
            i = R$layout._xpopup_adapter_text;
        }
        oOooOoOooO oooooooooo = new oOooOoOooO(listAsList, i);
        oooooooooo.m11939OOoOOOoO(new C5472oOooooOooo(oooooooooo));
        this.f13520OoOooOoOoo.setAdapter(oooooooooo);
        m12021o000oo000o();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.f13521Ooo00Ooo00;
        return i == 0 ? R$layout._xpopup_attach_impl_list : i;
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public void m12021o000oo000o() {
        if (this.f13521Ooo00Ooo00 == 0) {
            if (this.f13418oOOoooOOoo.f18497OoOoOOoOoO) {
                mo11962O0Oo0O0Oo0();
            } else {
                mo11963O0OooO0Ooo();
            }
            this.f13384Oo0o0Oo0o0.setBackground(O000oO000o.m12059O0OOoO0OOo(getResources().getColor(this.f13418oOOoooOOoo.f18497OoOoOOoOoO ? R$color._xpopup_dark_color : R$color._xpopup_light_color), this.f13418oOOoooOOoo.f18479O0oO0O0oO0));
        }
    }
}
