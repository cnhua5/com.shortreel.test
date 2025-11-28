package net.lucode.hackware.magicindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p168OoooOooo.oOooOoOooO;

/* loaded from: classes8.dex */
public class MagicIndicator extends FrameLayout {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOooOoOooO f15926oOOoooOOoo;

    public MagicIndicator(Context context) {
        super(context);
    }

    public oOooOoOooO getNavigator() {
        return this.f15926oOOoooOOoo;
    }

    public void setNavigator(oOooOoOooO oooooooooo) {
        oOooOoOooO oooooooooo2 = this.f15926oOOoooOOoo;
        if (oooooooooo2 == oooooooooo) {
            return;
        }
        if (oooooooooo2 != null) {
            oooooooooo2.mo4202O00ooO00oo();
        }
        this.f15926oOOoooOOoo = oooooooooo;
        removeAllViews();
        if (this.f15926oOOoooOOoo instanceof View) {
            addView((View) this.f15926oOOoooOOoo, new FrameLayout.LayoutParams(-1, -1));
            this.f15926oOOoooOOoo.mo4201O000oO000o();
        }
    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
