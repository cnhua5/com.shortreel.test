package com.lxj.xpopup.impl;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.R$color;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.O000oO000o;
import com.lxj.xpopup.widget.CheckView;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;
import p291oo00Ooo00O.C6585oOooooOooo;

/* loaded from: classes6.dex */
public class CenterListPopupView extends CenterPopupView {

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public CharSequence f13543OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public TextView f13544OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public RecyclerView f13545OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public String[] f13546OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public int f13547OoOoOOoOoO;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public int[] f13548OoOoOoOo;

    /* renamed from: com.lxj.xpopup.impl.CenterListPopupView$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends EasyAdapter {
        public oOooOoOooO(List list, int i) {
            super(list, i);
        }

        @Override // com.lxj.easyadapter.EasyAdapter
        /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo11906Oo0OOOo0OO(ViewHolder viewHolder, String str, int i) {
            viewHolder.m11944oOOoooOOoo(R$id.tv_text, str);
            ImageView imageView = (ImageView) viewHolder.m11945oOoOoOoO(R$id.iv_image);
            int[] iArr = CenterListPopupView.this.f13548OoOoOoOo;
            if (iArr == null || iArr.length <= i) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else if (imageView != null) {
                imageView.setVisibility(0);
                imageView.setBackgroundResource(CenterListPopupView.this.f13548OoOoOoOo[i]);
            }
            if (CenterListPopupView.this.f13461Oo0o0Oo0o0 == 0) {
                if (CenterListPopupView.this.f13418oOOoooOOoo.f18497OoOoOOoOoO) {
                    ((TextView) viewHolder.m11947oOooooOooo(R$id.tv_text)).setTextColor(CenterListPopupView.this.getResources().getColor(R$color._xpopup_white_color));
                } else {
                    ((TextView) viewHolder.m11947oOooooOooo(R$id.tv_text)).setTextColor(CenterListPopupView.this.getResources().getColor(R$color._xpopup_dark_color));
                }
            }
            if (CenterListPopupView.this.f13547OoOoOOoOoO == -1) {
                if (viewHolder.m11945oOoOoOoO(R$id.check_view) != null) {
                    viewHolder.m11947oOooooOooo(R$id.check_view).setVisibility(8);
                }
                ((TextView) viewHolder.m11947oOooooOooo(R$id.tv_text)).setGravity(17);
                return;
            }
            if (viewHolder.m11945oOoOoOoO(R$id.check_view) != null) {
                viewHolder.m11947oOooooOooo(R$id.check_view).setVisibility(i != CenterListPopupView.this.f13547OoOoOOoOoO ? 8 : 0);
                ((CheckView) viewHolder.m11947oOooooOooo(R$id.check_view)).setColor(p166OoooOooo.oOooOoOooO.m4182oOoOoOoO());
            }
            TextView textView = (TextView) viewHolder.m11947oOooooOooo(R$id.tv_text);
            CenterListPopupView centerListPopupView = CenterListPopupView.this;
            textView.setTextColor(i == centerListPopupView.f13547OoOoOOoOoO ? p166OoooOooo.oOooOoOooO.m4182oOoOoOoO() : centerListPopupView.getResources().getColor(R$color._xpopup_title_color));
            ((TextView) viewHolder.m11947oOooooOooo(R$id.tv_text)).setGravity(O000oO000o.m12072OOo0OOo0(CenterListPopupView.this.getContext()) ? GravityCompat.END : GravityCompat.START);
        }
    }

    /* renamed from: com.lxj.xpopup.impl.CenterListPopupView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5474oOooooOooo extends MultiItemTypeAdapter.SimpleOnItemClickListener {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ EasyAdapter f13550oOooOoOooO;

        public C5474oOooooOooo(EasyAdapter easyAdapter) {
            this.f13550oOooOoOooO = easyAdapter;
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.SimpleOnItemClickListener, com.lxj.easyadapter.MultiItemTypeAdapter.OnItemClickListener
        /* renamed from: oOooOęoOooOၑę */
        public void mo11941oOooOoOooO(View view, RecyclerView.ViewHolder viewHolder, int i) {
            CenterListPopupView.m12027o0000o0000(CenterListPopupView.this);
            CenterListPopupView centerListPopupView = CenterListPopupView.this;
            if (centerListPopupView.f13547OoOoOOoOoO != -1) {
                centerListPopupView.f13547OoOoOOoOoO = i;
                this.f13550oOooOoOooO.notifyDataSetChanged();
            }
            if (CenterListPopupView.this.f13418oOOoooOOoo.f18512oOoOoOoO.booleanValue()) {
                CenterListPopupView.this.mo11970O0oo0O0oo0();
            }
        }
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public static /* synthetic */ p311ooOO0ooOO0.O000oO000o m12027o0000o0000(CenterListPopupView centerListPopupView) {
        centerListPopupView.getClass();
        return null;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo11962O0Oo0O0Oo0() {
        super.mo11962O0Oo0O0Oo0();
        ((VerticalRecyclerView) this.f13545OoO0OoO0).setupDivider(Boolean.TRUE);
        this.f13544OoO0oOoO0o.setTextColor(getResources().getColor(R$color._xpopup_white_color));
        findViewById(R$id.xpopup_divider).setBackgroundColor(getResources().getColor(R$color._xpopup_list_dark_divider));
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0OooūO0Oooېū */
    public void mo11963O0OooO0Ooo() {
        super.mo11963O0OooO0Ooo();
        ((VerticalRecyclerView) this.f13545OoO0OoO0).setupDivider(Boolean.FALSE);
        this.f13544OoO0oOoO0o.setTextColor(getResources().getColor(R$color._xpopup_dark_color));
        findViewById(R$id.xpopup_divider).setBackgroundColor(getResources().getColor(R$color._xpopup_list_divider));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recyclerView);
        this.f13545OoO0OoO0 = recyclerView;
        if (this.f13460Oo0OoOo0Oo != 0) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        TextView textView = (TextView) findViewById(R$id.tv_title);
        this.f13544OoO0oOoO0o = textView;
        if (textView != null) {
            if (TextUtils.isEmpty(this.f13543OoO0OOoO0O)) {
                this.f13544OoO0oOoO0o.setVisibility(8);
                if (findViewById(R$id.xpopup_divider) != null) {
                    findViewById(R$id.xpopup_divider).setVisibility(8);
                }
            } else {
                this.f13544OoO0oOoO0o.setText(this.f13543OoO0OOoO0O);
            }
        }
        List listAsList = Arrays.asList(this.f13546OoOO0OoOO0);
        int i = this.f13461Oo0o0Oo0o0;
        if (i == 0) {
            i = R$layout._xpopup_adapter_text_match;
        }
        oOooOoOooO oooooooooo = new oOooOoOooO(listAsList, i);
        oooooooooo.m11939OOoOOOoO(new C5474oOooooOooo(oooooooooo));
        this.f13545OoO0OoO0.setAdapter(oooooooooo);
        m12001OooooOoooo();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.f13460Oo0OoOo0Oo;
        return i == 0 ? R$layout._xpopup_center_impl_list : i;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return 0;
        }
        int i = c6585oOooooOooo.f18475O0OooO0Ooo;
        return i == 0 ? super.getMaxWidth() : i;
    }
}
