package com.thinkup.basead.ui.component;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.thinkup.basead.ui.component.o.n;
import com.thinkup.basead.ui.component.o.o0;
import com.thinkup.basead.ui.component.o.oo;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public class CTAButtonLayout extends LinearLayout {
    protected final int m;
    protected final int n;
    protected final int o;
    protected final int o0;
    private int om;
    o0 oo;

    public CTAButtonLayout(Context context) {
        this(context, null);
    }

    private void o() {
        setOrientation(0);
        this.om = 0;
    }

    public void activateSubCloseButton() {
        o0 o0Var = this.oo;
        if (o0Var != null) {
            o0Var.o(this);
        }
    }

    public void changeMajorButtonBackground(Drawable drawable) {
        o0 o0Var = this.oo;
        if (o0Var != null) {
            o0Var.o(drawable);
        }
    }

    public void changeMinorButtonStyle() {
        o0 o0Var = this.oo;
        if (o0Var != null) {
            o0Var.n(this);
        }
    }

    public View getMajorCTAButtonView() {
        o0 o0Var = this.oo;
        return o0Var != null ? o0Var.m() : this;
    }

    public String getMajorCTAText() {
        o0 o0Var = this.oo;
        return o0Var != null ? o0Var.o() : "";
    }

    public View getSubCloseView() {
        o0 o0Var;
        if (this.om != 3 || (o0Var = this.oo) == null) {
            return null;
        }
        return o0Var.n();
    }

    public void initSetting(ooo oooVar, oom oomVar, boolean z, m.o oVar) {
        int iO = o(oooVar, oomVar, z);
        int i = this.om;
        if (iO != i) {
            if (i != 0) {
                removeAllViews();
            }
            this.om = iO;
            o0 nVar = iO != 2 ? iO != 3 ? new n() : new com.thinkup.basead.ui.component.o.m() : new oo();
            this.oo = nVar;
            nVar.m(this);
        }
        o0 o0Var = this.oo;
        if (o0Var != null) {
            o0Var.o(this, oooVar, oomVar, z, oVar);
        }
    }

    public boolean needInterceptCloseViewShow() {
        return this.om == 3;
    }

    public void setMajorCTAText(String str) {
        o0 o0Var = this.oo;
        if (o0Var != null) {
            o0Var.o(str);
        }
    }

    public CTAButtonLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CTAButtonLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = 0;
        this.m = 1;
        this.n = 2;
        this.o0 = 3;
        setOrientation(0);
        this.om = 0;
    }

    public int o(ooo oooVar, oom oomVar, boolean z) {
        String strValueOf = String.valueOf(oomVar.mm);
        strValueOf.getClass();
        if (strValueOf.equals("1")) {
            return (z || oomVar.nn.on0m() != 2) ? 1 : 3;
        }
        if (strValueOf.equals("3")) {
            return (TextUtils.equals("2", oomVar.nn.mmo()) || !com.thinkup.basead.m.oo.o(oooVar, oomVar)) ? oomVar.nn.on0m() == 2 ? 3 : 1 : (z || oomVar.nn.on0m() != 2) ? 1 : 3;
        }
        return 1;
    }

    private static o0 o(int i) {
        if (i == 2) {
            return new oo();
        }
        if (i != 3) {
            return new n();
        }
        return new com.thinkup.basead.ui.component.o.m();
    }
}
