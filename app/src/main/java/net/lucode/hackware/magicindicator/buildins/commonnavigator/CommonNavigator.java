package net.lucode.hackware.magicindicator.buildins.commonnavigator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.R$id;
import net.lucode.hackware.magicindicator.R$layout;
import p105Oo00Oo00.AbstractC1156oOooOoOooO;
import p105Oo00Oo00.InterfaceC1157oOooooOooo;
import p105Oo00Oo00.oOOoooOOoo;
import p105Oo00Oo00.oOoOoOoO;
import p159OooOOooO.C1423oOooooOooo;

/* loaded from: classes8.dex */
public class CommonNavigator extends FrameLayout implements p168OoooOooo.oOooOoOooO, C1423oOooooOooo.oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public LinearLayout f15942O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public LinearLayout f15943O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public oOoOoOoO f15944O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public AbstractC1156oOooOoOooO f15945O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public C1423oOooooOooo f15946O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f15947O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f15948O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public float f15949O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean f15950O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean f15951O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public int f15952O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f15953O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean f15954O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public boolean f15955O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public boolean f15956O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public List f15957OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public DataSetObserver f15958OOo0OOo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public HorizontalScrollView f15959oOOoooOOoo;

    /* renamed from: net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends DataSetObserver {
        public oOooOoOooO() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CommonNavigator.this.f15946O0Oo0O0Oo0.m4016O0o0oO0o0o(CommonNavigator.this.f15945O0OOoO0OOo.mo2219oOooOoOooO());
            CommonNavigator.this.m15846O0OooO0Ooo();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    public CommonNavigator(Context context) {
        super(context);
        this.f15949O0o0OO0o0O = 0.5f;
        this.f15950O0o0oO0o0o = true;
        this.f15951O0oO0O0oO0 = true;
        this.f15955O0oooO0ooo = true;
        this.f15957OOOoOOOo = new ArrayList();
        this.f15958OOo0OOo0 = new oOooOoOooO();
        C1423oOooooOooo c1423oOooooOooo = new C1423oOooooOooo();
        this.f15946O0Oo0O0Oo0 = c1423oOooooOooo;
        c1423oOooooOooo.m4014O0o00O0o00(this);
    }

    @Override // p168OoooOooo.oOooOoOooO
    /* renamed from: O000oŠO000o͗Š */
    public void mo4201O000oO000o() {
        m15846O0OooO0Ooo();
    }

    @Override // p168OoooOooo.oOooOoOooO
    /* renamed from: O00ooťO00ooӂť */
    public void mo4202O00ooO00oo() {
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m15846O0OooO0Ooo() {
        removeAllViews();
        View viewInflate = this.f15947O0OooO0Ooo ? LayoutInflater.from(getContext()).inflate(R$layout.pager_navigator_layout_no_scroll, this) : LayoutInflater.from(getContext()).inflate(R$layout.pager_navigator_layout, this);
        this.f15959oOOoooOOoo = (HorizontalScrollView) viewInflate.findViewById(R$id.scroll_view);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R$id.title_container);
        this.f15942O000oO000o = linearLayout;
        linearLayout.setPadding(this.f15953O0oOoO0oOo, 0, this.f15952O0oOOO0oOO, 0);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R$id.indicator_container);
        this.f15943O00ooO00oo = linearLayout2;
        if (this.f15954O0oo0O0oo0) {
            linearLayout2.getParent().bringChildToFront(this.f15943O00ooO00oo);
        }
        m15847O0o00O0o00();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m15847O0o00O0o00() {
        LinearLayout.LayoutParams layoutParams;
        int iM4010O0O0oO0O0o = this.f15946O0Oo0O0Oo0.m4010O0O0oO0O0o();
        for (int i = 0; i < iM4010O0O0oO0O0o; i++) {
            Object objMo2218oOoOoOoO = this.f15945O0OOoO0OOo.mo2218oOoOoOoO(getContext(), i);
            if (objMo2218oOoOoOoO instanceof View) {
                View view = (View) objMo2218oOoOoOoO;
                if (this.f15947O0OooO0Ooo) {
                    layoutParams = new LinearLayout.LayoutParams(0, -1);
                    layoutParams.weight = this.f15945O0OOoO0OOo.m2217oOOoooOOoo(getContext(), i);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                }
                this.f15942O000oO000o.addView(view, layoutParams);
            }
        }
        AbstractC1156oOooOoOooO abstractC1156oOooOoOooO = this.f15945O0OOoO0OOo;
        if (abstractC1156oOooOoOooO != null) {
            oOoOoOoO ooooooooMo2220oOooooOooo = abstractC1156oOooOoOooO.mo2220oOooooOooo(getContext());
            this.f15944O0O0oO0O0o = ooooooooMo2220oOooooOooo;
            if (ooooooooMo2220oOooooOooo instanceof View) {
                this.f15943O00ooO00oo.addView((View) this.f15944O0O0oO0O0o, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m15848O0o0OO0o0O(int i) {
        if (this.f15945O0OOoO0OOo != null) {
            this.f15946O0Oo0O0Oo0.m4011O0OOoO0OOo(i);
            oOoOoOoO oooooooo = this.f15944O0O0oO0O0o;
            if (oooooooo != null) {
                oooooooo.onPageScrollStateChanged(i);
            }
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m15849O0o0oO0o0o(int i, float f, int i2) {
        if (this.f15945O0OOoO0OOo != null) {
            this.f15946O0Oo0O0Oo0.m4012O0Oo0O0Oo0(i, f, i2);
            oOoOoOoO oooooooo = this.f15944O0O0oO0O0o;
            if (oooooooo != null) {
                oooooooo.onPageScrolled(i, f, i2);
            }
            if (this.f15959oOOoooOOoo == null || this.f15957OOOoOOOo.size() <= 0 || i < 0 || i >= this.f15957OOOoOOOo.size() || !this.f15951O0oO0O0oO0) {
                return;
            }
            int iMin = Math.min(this.f15957OOOoOOOo.size() - 1, i);
            int iMin2 = Math.min(this.f15957OOOoOOOo.size() - 1, i + 1);
            p098Oo00OOo00O.oOooOoOooO oooooooooo = (p098Oo00OOo00O.oOooOoOooO) this.f15957OOOoOOOo.get(iMin);
            p098Oo00OOo00O.oOooOoOooO oooooooooo2 = (p098Oo00OOo00O.oOooOoOooO) this.f15957OOOoOOOo.get(iMin2);
            float fM2134oOooOoOooO = oooooooooo.m2134oOooOoOooO() - (this.f15959oOOoooOOoo.getWidth() * this.f15949O0o0OO0o0O);
            this.f15959oOOoooOOoo.scrollTo((int) (fM2134oOooOoOooO + (((oooooooooo2.m2134oOooOoOooO() - (this.f15959oOOoooOOoo.getWidth() * this.f15949O0o0OO0o0O)) - fM2134oOooOoOooO) * f)), 0);
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void m15850O0oO0O0oO0(int i) {
        if (this.f15945O0OOoO0OOo != null) {
            this.f15946O0Oo0O0Oo0.m4013O0OooO0Ooo(i);
            oOoOoOoO oooooooo = this.f15944O0O0oO0O0o;
            if (oooooooo != null) {
                oooooooo.onPageSelected(i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m15851O0oOOO0oOO() {
        this.f15957OOOoOOOo.clear();
        int iM4010O0O0oO0O0o = this.f15946O0Oo0O0Oo0.m4010O0O0oO0O0o();
        for (int i = 0; i < iM4010O0O0oO0O0o; i++) {
            p098Oo00OOo00O.oOooOoOooO oooooooooo = new p098Oo00OOo00O.oOooOoOooO();
            View childAt = this.f15942O000oO000o.getChildAt(i);
            if (childAt != 0) {
                oooooooooo.f2709oOooOoOooO = childAt.getLeft();
                oooooooooo.f2710oOooooOooo = childAt.getTop();
                oooooooooo.f2708oOoOoOoO = childAt.getRight();
                int bottom = childAt.getBottom();
                oooooooooo.f2707oOOoooOOoo = bottom;
                if (childAt instanceof InterfaceC1157oOooooOooo) {
                    InterfaceC1157oOooooOooo interfaceC1157oOooooOooo = (InterfaceC1157oOooooOooo) childAt;
                    oooooooooo.f2703O000oO000o = interfaceC1157oOooooOooo.getContentLeft();
                    oooooooooo.f2704O00ooO00oo = interfaceC1157oOooooOooo.getContentTop();
                    oooooooooo.f2705O0O0oO0O0o = interfaceC1157oOooooOooo.getContentRight();
                    oooooooooo.f2706O0OOoO0OOo = interfaceC1157oOooooOooo.getContentBottom();
                } else {
                    oooooooooo.f2703O000oO000o = oooooooooo.f2709oOooOoOooO;
                    oooooooooo.f2704O00ooO00oo = oooooooooo.f2710oOooooOooo;
                    oooooooooo.f2705O0O0oO0O0o = oooooooooo.f2708oOoOoOoO;
                    oooooooooo.f2706O0OOoO0OOo = bottom;
                }
            }
            this.f15957OOOoOOOo.add(oooooooooo);
        }
    }

    public AbstractC1156oOooOoOooO getAdapter() {
        return this.f15945O0OOoO0OOo;
    }

    public int getLeftPadding() {
        return this.f15953O0oOoO0oOo;
    }

    public oOoOoOoO getPagerIndicator() {
        return this.f15944O0O0oO0O0o;
    }

    public int getRightPadding() {
        return this.f15952O0oOOO0oOO;
    }

    public float getScrollPivotX() {
        return this.f15949O0o0OO0o0O;
    }

    public LinearLayout getTitleContainer() {
        return this.f15942O000oO000o;
    }

    @Override // p159OooOOooO.C1423oOooooOooo.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public void mo4021oOOoooOOoo(int i, int i2, float f, boolean z) {
        LinearLayout linearLayout = this.f15942O000oO000o;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i);
        if (childAt instanceof oOOoooOOoo) {
            ((oOOoooOOoo) childAt).mo2209oOOoooOOoo(i, i2, f, z);
        }
    }

    @Override // p159OooOOooO.C1423oOooooOooo.oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo4022oOoOoOoO(int i, int i2) {
        LinearLayout linearLayout = this.f15942O000oO000o;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i);
        if (childAt instanceof oOOoooOOoo) {
            ((oOOoooOOoo) childAt).mo2210oOoOoOoO(i, i2);
        }
        if (this.f15947O0OooO0Ooo || this.f15951O0oO0O0oO0 || this.f15959oOOoooOOoo == null || this.f15957OOOoOOOo.size() <= 0) {
            return;
        }
        p098Oo00OOo00O.oOooOoOooO oooooooooo = (p098Oo00OOo00O.oOooOoOooO) this.f15957OOOoOOOo.get(Math.min(this.f15957OOOoOOOo.size() - 1, i));
        if (this.f15948O0o00O0o00) {
            float fM2134oOooOoOooO = oooooooooo.m2134oOooOoOooO() - (this.f15959oOOoooOOoo.getWidth() * this.f15949O0o0OO0o0O);
            if (this.f15950O0o0oO0o0o) {
                this.f15959oOOoooOOoo.smoothScrollTo((int) fM2134oOooOoOooO, 0);
                return;
            } else {
                this.f15959oOOoooOOoo.scrollTo((int) fM2134oOooOoOooO, 0);
                return;
            }
        }
        int scrollX = this.f15959oOOoooOOoo.getScrollX();
        int i3 = oooooooooo.f2709oOooOoOooO;
        if (scrollX > i3) {
            if (this.f15950O0o0oO0o0o) {
                this.f15959oOOoooOOoo.smoothScrollTo(i3, 0);
                return;
            } else {
                this.f15959oOOoooOOoo.scrollTo(i3, 0);
                return;
            }
        }
        int scrollX2 = this.f15959oOOoooOOoo.getScrollX() + getWidth();
        int i4 = oooooooooo.f2708oOoOoOoO;
        if (scrollX2 < i4) {
            if (this.f15950O0o0oO0o0o) {
                this.f15959oOOoooOOoo.smoothScrollTo(i4 - getWidth(), 0);
            } else {
                this.f15959oOOoooOOoo.scrollTo(i4 - getWidth(), 0);
            }
        }
    }

    @Override // p159OooOOooO.C1423oOooooOooo.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public void mo4023oOooOoOooO(int i, int i2, float f, boolean z) {
        LinearLayout linearLayout = this.f15942O000oO000o;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i);
        if (childAt instanceof oOOoooOOoo) {
            ((oOOoooOOoo) childAt).mo2211oOooOoOooO(i, i2, f, z);
        }
    }

    @Override // p159OooOOooO.C1423oOooooOooo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo4024oOooooOooo(int i, int i2) {
        LinearLayout linearLayout = this.f15942O000oO000o;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i);
        if (childAt instanceof oOOoooOOoo) {
            ((oOOoooOOoo) childAt).mo2212oOooooOooo(i, i2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f15945O0OOoO0OOo != null) {
            m15851O0oOOO0oOO();
            oOoOoOoO oooooooo = this.f15944O0O0oO0O0o;
            if (oooooooo != null) {
                oooooooo.mo2213oOooOoOooO(this.f15957OOOoOOOo);
            }
            if (this.f15955O0oooO0ooo && this.f15946O0Oo0O0Oo0.m4009O00ooO00oo() == 0) {
                m15850O0oO0O0oO0(this.f15946O0Oo0O0Oo0.m4008O000oO000o());
                m15849O0o0oO0o0o(this.f15946O0Oo0O0Oo0.m4008O000oO000o(), 0.0f, 0);
            }
        }
    }

    public void setAdapter(AbstractC1156oOooOoOooO abstractC1156oOooOoOooO) {
        AbstractC1156oOooOoOooO abstractC1156oOooOoOooO2 = this.f15945O0OOoO0OOo;
        if (abstractC1156oOooOoOooO2 == abstractC1156oOooOoOooO) {
            return;
        }
        if (abstractC1156oOooOoOooO2 != null) {
            abstractC1156oOooOoOooO2.m2216O0O0oO0O0o(this.f15958OOo0OOo0);
        }
        this.f15945O0OOoO0OOo = abstractC1156oOooOoOooO;
        if (abstractC1156oOooOoOooO == null) {
            this.f15946O0Oo0O0Oo0.m4016O0o0oO0o0o(0);
            m15846O0OooO0Ooo();
            return;
        }
        abstractC1156oOooOoOooO.m2215O00ooO00oo(this.f15958OOo0OOo0);
        this.f15946O0Oo0O0Oo0.m4016O0o0oO0o0o(this.f15945O0OOoO0OOo.mo2219oOooOoOooO());
        if (this.f15942O000oO000o != null) {
            this.f15945O0OOoO0OOo.m2214O000oO000o();
        }
    }

    public void setAdjustMode(boolean z) {
        this.f15947O0OooO0Ooo = z;
    }

    public void setEnablePivotScroll(boolean z) {
        this.f15948O0o00O0o00 = z;
    }

    public void setFollowTouch(boolean z) {
        this.f15951O0oO0O0oO0 = z;
    }

    public void setIndicatorOnTop(boolean z) {
        this.f15954O0oo0O0oo0 = z;
    }

    public void setLeftPadding(int i) {
        this.f15953O0oOoO0oOo = i;
    }

    public void setReselectWhenLayout(boolean z) {
        this.f15955O0oooO0ooo = z;
    }

    public void setRightPadding(int i) {
        this.f15952O0oOOO0oOO = i;
    }

    public void setScrollPivotX(float f) {
        this.f15949O0o0OO0o0O = f;
    }

    public void setSkimOver(boolean z) {
        this.f15956O0ooO0oo = z;
        this.f15946O0Oo0O0Oo0.m4015O0o0OO0o0O(z);
    }

    public void setSmoothScroll(boolean z) {
        this.f15950O0o0oO0o0o = z;
    }
}
