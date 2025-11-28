package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import p105Oo00Oo00.InterfaceC1157oOooooOooo;

/* loaded from: classes8.dex */
public class CommonPagerTitleView extends FrameLayout implements InterfaceC1157oOooooOooo {

    /* renamed from: net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
    }

    /* renamed from: net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC6138oOooooOooo {
    }

    public CommonPagerTitleView(Context context) {
        super(context);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m15862O000oO000o(View view, FrameLayout.LayoutParams layoutParams) {
        removeAllViews();
        if (view != null) {
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            addView(view, layoutParams);
        }
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentBottom() {
        return getBottom();
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentLeft() {
        return getLeft();
    }

    public oOooOoOooO getContentPositionDataProvider() {
        return null;
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentRight() {
        return getRight();
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentTop() {
        return getTop();
    }

    public InterfaceC6138oOooooOooo getOnPagerTitleChangeListener() {
        return null;
    }

    @Override // p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş */
    public void mo2209oOOoooOOoo(int i, int i2, float f, boolean z) {
    }

    @Override // p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo2210oOoOoOoO(int i, int i2) {
    }

    @Override // p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public void mo2211oOooOoOooO(int i, int i2, float f, boolean z) {
    }

    @Override // p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo2212oOooooOooo(int i, int i2) {
    }

    public void setContentPositionDataProvider(oOooOoOooO oooooooooo) {
    }

    public void setContentView(View view) {
        m15862O000oO000o(view, null);
    }

    public void setOnPagerTitleChangeListener(InterfaceC6138oOooooOooo interfaceC6138oOooooOooo) {
    }

    public void setContentView(int i) {
        m15862O000oO000o(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null), null);
    }
}
