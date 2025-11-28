package com.lxj.xpopup.impl;

import android.content.res.Resources;
import android.graphics.Color;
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
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.util.O000oO000o;
import com.lxj.xpopup.widget.CheckView;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes6.dex */
public class BottomListPopupView extends BottomPopupView {

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public RecyclerView f13529Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public TextView f13530Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public int f13531OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public View f13532OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public TextView f13533OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public int f13534OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public String[] f13535OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public int[] f13536OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public CharSequence f13537OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public int f13538Ooo00Ooo00;

    /* renamed from: com.lxj.xpopup.impl.BottomListPopupView$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO extends MultiItemTypeAdapter.SimpleOnItemClickListener {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ EasyAdapter f13539oOooOoOooO;

        public oOoOoOoO(EasyAdapter easyAdapter) {
            this.f13539oOooOoOooO = easyAdapter;
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.SimpleOnItemClickListener, com.lxj.easyadapter.MultiItemTypeAdapter.OnItemClickListener
        /* renamed from: oOooOęoOooOၑę */
        public void mo11941oOooOoOooO(View view, RecyclerView.ViewHolder viewHolder, int i) {
            BottomListPopupView.m12023OooooOoooo(BottomListPopupView.this);
            BottomListPopupView bottomListPopupView = BottomListPopupView.this;
            if (bottomListPopupView.f13538Ooo00Ooo00 != -1) {
                bottomListPopupView.f13538Ooo00Ooo00 = i;
                this.f13539oOooOoOooO.notifyDataSetChanged();
            }
            if (BottomListPopupView.this.f13418oOOoooOOoo.f18512oOoOoOoO.booleanValue()) {
                BottomListPopupView.this.mo11970O0oo0O0oo0();
            }
        }
    }

    /* renamed from: com.lxj.xpopup.impl.BottomListPopupView$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements View.OnClickListener {
        public oOooOoOooO() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BottomListPopupView.this.mo11970O0oo0O0oo0();
        }
    }

    /* renamed from: com.lxj.xpopup.impl.BottomListPopupView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5473oOooooOooo extends EasyAdapter {
        public C5473oOooooOooo(List list, int i) {
            super(list, i);
        }

        @Override // com.lxj.easyadapter.EasyAdapter
        /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo11906Oo0OOOo0OO(ViewHolder viewHolder, String str, int i) {
            viewHolder.m11944oOOoooOOoo(R$id.tv_text, str);
            ImageView imageView = (ImageView) viewHolder.m11945oOoOoOoO(R$id.iv_image);
            int[] iArr = BottomListPopupView.this.f13536OoOooOoOoo;
            if (iArr == null || iArr.length <= i) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else if (imageView != null) {
                imageView.setVisibility(0);
                imageView.setBackgroundResource(BottomListPopupView.this.f13536OoOooOoOoo[i]);
            }
            BottomListPopupView bottomListPopupView = BottomListPopupView.this;
            if (bottomListPopupView.f13534OoOO0OoOO0 == 0) {
                if (bottomListPopupView.f13418oOOoooOOoo.f18497OoOoOOoOoO) {
                    ((TextView) viewHolder.m11947oOooooOooo(R$id.tv_text)).setTextColor(BottomListPopupView.this.getResources().getColor(R$color._xpopup_white_color));
                } else {
                    ((TextView) viewHolder.m11947oOooooOooo(R$id.tv_text)).setTextColor(BottomListPopupView.this.getResources().getColor(R$color._xpopup_dark_color));
                }
            }
            if (BottomListPopupView.this.f13538Ooo00Ooo00 == -1) {
                if (viewHolder.m11945oOoOoOoO(R$id.check_view) != null) {
                    viewHolder.m11947oOooooOooo(R$id.check_view).setVisibility(8);
                }
                ((TextView) viewHolder.m11947oOooooOooo(R$id.tv_text)).setGravity(17);
                return;
            }
            if (viewHolder.m11945oOoOoOoO(R$id.check_view) != null) {
                viewHolder.m11947oOooooOooo(R$id.check_view).setVisibility(i != BottomListPopupView.this.f13538Ooo00Ooo00 ? 8 : 0);
                ((CheckView) viewHolder.m11947oOooooOooo(R$id.check_view)).setColor(p166OoooOooo.oOooOoOooO.m4182oOoOoOoO());
            }
            TextView textView = (TextView) viewHolder.m11947oOooooOooo(R$id.tv_text);
            BottomListPopupView bottomListPopupView2 = BottomListPopupView.this;
            textView.setTextColor(i == bottomListPopupView2.f13538Ooo00Ooo00 ? p166OoooOooo.oOooOoOooO.m4182oOoOoOoO() : bottomListPopupView2.getResources().getColor(R$color._xpopup_title_color));
            ((TextView) viewHolder.m11947oOooooOooo(R$id.tv_text)).setGravity(O000oO000o.m12072OOo0OOo0(BottomListPopupView.this.getContext()) ? GravityCompat.END : GravityCompat.START);
        }
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public static /* synthetic */ p311ooOO0ooOO0.O000oO000o m12023OooooOoooo(BottomListPopupView bottomListPopupView) {
        bottomListPopupView.getClass();
        return null;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo11962O0Oo0O0Oo0() throws Resources.NotFoundException {
        super.mo11962O0Oo0O0Oo0();
        ((VerticalRecyclerView) this.f13529Oo0o0Oo0o0).setupDivider(Boolean.TRUE);
        this.f13530Oo0oOOo0oO.setTextColor(getResources().getColor(R$color._xpopup_white_color));
        TextView textView = this.f13533OoO0OoO0;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R$color._xpopup_white_color));
        }
        findViewById(R$id.xpopup_divider).setBackgroundColor(getResources().getColor(R$color._xpopup_list_dark_divider));
        View view = this.f13532OoO0oOoO0o;
        if (view != null) {
            view.setBackgroundColor(Color.parseColor("#1B1B1B"));
        }
        View popupImplView = getPopupImplView();
        int color = getResources().getColor(R$color._xpopup_dark_color);
        float f = this.f13418oOOoooOOoo.f18479O0oO0O0oO0;
        popupImplView.setBackground(O000oO000o.m12060O0Oo0O0Oo0(color, f, f, 0.0f, 0.0f));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0OooūO0Oooېū */
    public void mo11963O0OooO0Ooo() throws Resources.NotFoundException {
        super.mo11963O0OooO0Ooo();
        ((VerticalRecyclerView) this.f13529Oo0o0Oo0o0).setupDivider(Boolean.FALSE);
        this.f13530Oo0oOOo0oO.setTextColor(getResources().getColor(R$color._xpopup_dark_color));
        TextView textView = this.f13533OoO0OoO0;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R$color._xpopup_dark_color));
        }
        findViewById(R$id.xpopup_divider).setBackgroundColor(getResources().getColor(R$color._xpopup_list_divider));
        View view = this.f13532OoO0oOoO0o;
        if (view != null) {
            view.setBackgroundColor(getResources().getColor(R$color._xpopup_white_color));
        }
        View popupImplView = getPopupImplView();
        int color = getResources().getColor(R$color._xpopup_light_color);
        float f = this.f13418oOOoooOOoo.f18479O0oO0O0oO0;
        popupImplView.setBackground(O000oO000o.m12060O0Oo0O0Oo0(color, f, f, 0.0f, 0.0f));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() throws Resources.NotFoundException {
        super.mo11982OoOO0OoOO0();
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recyclerView);
        this.f13529Oo0o0Oo0o0 = recyclerView;
        if (this.f13531OoO0OOoO0O != 0) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        this.f13530Oo0oOOo0oO = (TextView) findViewById(R$id.tv_title);
        this.f13533OoO0OoO0 = (TextView) findViewById(R$id.tv_cancel);
        this.f13532OoO0oOoO0o = findViewById(R$id.vv_divider);
        TextView textView = this.f13533OoO0OoO0;
        if (textView != null) {
            textView.setOnClickListener(new oOooOoOooO());
        }
        if (this.f13530Oo0oOOo0oO != null) {
            if (TextUtils.isEmpty(this.f13537OoOoOoOo)) {
                this.f13530Oo0oOOo0oO.setVisibility(8);
                if (findViewById(R$id.xpopup_divider) != null) {
                    findViewById(R$id.xpopup_divider).setVisibility(8);
                }
            } else {
                this.f13530Oo0oOOo0oO.setText(this.f13537OoOoOoOo);
            }
        }
        List listAsList = Arrays.asList(this.f13535OoOoOOoOoO);
        int i = this.f13534OoOO0OoOO0;
        if (i == 0) {
            i = R$layout._xpopup_adapter_text_match;
        }
        C5473oOooooOooo c5473oOooooOooo = new C5473oOooooOooo(listAsList, i);
        c5473oOooooOooo.m11939OOoOOOoO(new oOoOoOoO(c5473oOooooOooo));
        this.f13529Oo0o0Oo0o0.setAdapter(c5473oOooooOooo);
        m12024OoooOOoooO();
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public void m12024OoooOOoooO() throws Resources.NotFoundException {
        if (this.f13531OoO0OOoO0O == 0) {
            if (this.f13418oOOoooOOoo.f18497OoOoOOoOoO) {
                mo11962O0Oo0O0Oo0();
            } else {
                mo11963O0OooO0Ooo();
            }
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.f13531OoO0OOoO0O;
        return i == 0 ? R$layout._xpopup_bottom_impl_list : i;
    }
}
