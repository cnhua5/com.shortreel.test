package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import p105Oo00Oo00.InterfaceC1157oOooooOooo;
import p105Oo00Oo00.oOOoooOOoo;
import p190o00oo00o.oOooOoOooO;

/* loaded from: classes8.dex */
public class BadgePagerTitleView extends FrameLayout implements InterfaceC1157oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public View f16022O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f16023O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOOoooOOoo f16024oOOoooOOoo;

    public BadgePagerTitleView(Context context) {
        super(context);
        this.f16023O00ooO00oo = true;
    }

    public View getBadgeView() {
        return this.f16022O000oO000o;
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentBottom() {
        oOOoooOOoo oooooooooo = this.f16024oOOoooOOoo;
        return oooooooooo instanceof InterfaceC1157oOooooOooo ? ((InterfaceC1157oOooooOooo) oooooooooo).getContentBottom() : getBottom();
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentLeft() {
        return this.f16024oOOoooOOoo instanceof InterfaceC1157oOooooOooo ? getLeft() + ((InterfaceC1157oOooooOooo) this.f16024oOOoooOOoo).getContentLeft() : getLeft();
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentRight() {
        return this.f16024oOOoooOOoo instanceof InterfaceC1157oOooooOooo ? getLeft() + ((InterfaceC1157oOooooOooo) this.f16024oOOoooOOoo).getContentRight() : getRight();
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentTop() {
        oOOoooOOoo oooooooooo = this.f16024oOOoooOOoo;
        return oooooooooo instanceof InterfaceC1157oOooooOooo ? ((InterfaceC1157oOooooOooo) oooooooooo).getContentTop() : getTop();
    }

    public oOOoooOOoo getInnerPagerTitleView() {
        return this.f16024oOOoooOOoo;
    }

    public oOooOoOooO getXBadgeRule() {
        return null;
    }

    public oOooOoOooO getYBadgeRule() {
        return null;
    }

    @Override // p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş */
    public void mo2209oOOoooOOoo(int i, int i2, float f, boolean z) {
        oOOoooOOoo oooooooooo = this.f16024oOOoooOOoo;
        if (oooooooooo != null) {
            oooooooooo.mo2209oOOoooOOoo(i, i2, f, z);
        }
    }

    @Override // p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo2210oOoOoOoO(int i, int i2) {
        oOOoooOOoo oooooooooo = this.f16024oOOoooOOoo;
        if (oooooooooo != null) {
            oooooooooo.mo2210oOoOoOoO(i, i2);
        }
        if (this.f16023O00ooO00oo) {
            setBadgeView(null);
        }
    }

    @Override // p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public void mo2211oOooOoOooO(int i, int i2, float f, boolean z) {
        oOOoooOOoo oooooooooo = this.f16024oOOoooOOoo;
        if (oooooooooo != null) {
            oooooooooo.mo2211oOooOoOooO(i, i2, f, z);
        }
    }

    @Override // p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo2212oOooooOooo(int i, int i2) {
        oOOoooOOoo oooooooooo = this.f16024oOOoooOOoo;
        if (oooooooooo != null) {
            oooooooooo.mo2212oOooooOooo(i, i2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Object obj = this.f16024oOOoooOOoo;
        if (!(obj instanceof View) || this.f16022O000oO000o == null) {
            return;
        }
        int[] iArr = new int[14];
        View view = (View) obj;
        iArr[0] = view.getLeft();
        iArr[1] = view.getTop();
        iArr[2] = view.getRight();
        iArr[3] = view.getBottom();
        oOOoooOOoo oooooooooo = this.f16024oOOoooOOoo;
        if (oooooooooo instanceof InterfaceC1157oOooooOooo) {
            InterfaceC1157oOooooOooo interfaceC1157oOooooOooo = (InterfaceC1157oOooooOooo) oooooooooo;
            iArr[4] = interfaceC1157oOooooOooo.getContentLeft();
            iArr[5] = interfaceC1157oOooooOooo.getContentTop();
            iArr[6] = interfaceC1157oOooooOooo.getContentRight();
            iArr[7] = interfaceC1157oOooooOooo.getContentBottom();
        } else {
            for (int i5 = 4; i5 < 8; i5++) {
                iArr[i5] = iArr[i5 - 4];
            }
        }
        iArr[8] = view.getWidth() / 2;
        iArr[9] = view.getHeight() / 2;
        iArr[10] = iArr[4] / 2;
        iArr[11] = iArr[5] / 2;
        int i6 = iArr[6];
        iArr[12] = i6 + ((iArr[2] - i6) / 2);
        int i7 = iArr[7];
        iArr[13] = i7 + ((iArr[3] - i7) / 2);
    }

    public void setAutoCancelBadge(boolean z) {
        this.f16023O00ooO00oo = z;
    }

    public void setBadgeView(View view) {
        if (this.f16022O000oO000o == view) {
            return;
        }
        this.f16022O000oO000o = view;
        removeAllViews();
        if (this.f16024oOOoooOOoo instanceof View) {
            addView((View) this.f16024oOOoooOOoo, new FrameLayout.LayoutParams(-1, -1));
        }
        if (this.f16022O000oO000o != null) {
            addView(this.f16022O000oO000o, new FrameLayout.LayoutParams(-2, -2));
        }
    }

    public void setInnerPagerTitleView(oOOoooOOoo oooooooooo) {
        if (this.f16024oOOoooOOoo == oooooooooo) {
            return;
        }
        this.f16024oOOoooOOoo = oooooooooo;
        removeAllViews();
        if (this.f16024oOOoooOOoo instanceof View) {
            addView((View) this.f16024oOOoooOOoo, new FrameLayout.LayoutParams(-1, -1));
        }
        if (this.f16022O000oO000o != null) {
            addView(this.f16022O000oO000o, new FrameLayout.LayoutParams(-2, -2));
        }
    }

    public void setXBadgeRule(oOooOoOooO oooooooooo) {
    }

    public void setYBadgeRule(oOooOoOooO oooooooooo) {
    }
}
