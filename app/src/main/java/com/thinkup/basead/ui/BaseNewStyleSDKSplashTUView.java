package com.thinkup.basead.ui;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.basead.m.om;
import com.thinkup.basead.m.oo;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.m0;

/* loaded from: classes7.dex */
public abstract class BaseNewStyleSDKSplashTUView extends BaseSdkSplashTUView {
    private boolean o;
    int om;
    int oo;

    public BaseNewStyleSDKSplashTUView(Context context) {
        super(context);
    }

    private void o0m() {
        String strOn0 = this.moo.on0();
        if (TextUtils.isEmpty(strOn0)) {
            if (this.moo.n00() <= 0 || this.moo.n0o() <= 0) {
                return;
            }
            this.oo = this.moo.n00();
            this.om = this.moo.n0o();
            return;
        }
        om.o();
        int[] iArrO = m0.o(om.o(1, strOn0));
        if (iArrO != null) {
            this.oo = iArrO[0];
            this.om = iArrO[1];
        }
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView
    public final void o(boolean z, int i) {
        int i2;
        super.o(z, i);
        if (this.o) {
            return;
        }
        this.o = true;
        oom oomVar = this.mo0;
        ooo oooVar = this.moo;
        oo.o(oomVar);
        int i3 = 2;
        if (this.oo > this.om) {
            i2 = 2;
        } else {
            i2 = 2;
            i3 = 1;
        }
        com.thinkup.core.common.oo0.oo.o(oomVar, oooVar, 1, i3, BaseSdkSplashTUView.isSinglePicture(this.moo, this.mo0.nn) ? i2 : 1, this.nom, this.non);
    }

    @Override // com.thinkup.basead.ui.BaseSplashTUView, com.thinkup.basead.ui.BaseTUView
    public final void on() {
        super.on();
        String strOn0 = this.moo.on0();
        if (TextUtils.isEmpty(strOn0)) {
            if (this.moo.n00() <= 0 || this.moo.n0o() <= 0) {
                return;
            }
            this.oo = this.moo.n00();
            this.om = this.moo.n0o();
            return;
        }
        om.o();
        int[] iArrO = m0.o(om.o(1, strOn0));
        if (iArrO != null) {
            this.oo = iArrO[0];
            this.om = iArrO[1];
        }
    }

    public BaseNewStyleSDKSplashTUView(Context context, oom oomVar, ooo oooVar, com.thinkup.basead.on.o oVar) {
        super(context, oomVar, oooVar, oVar);
    }
}
