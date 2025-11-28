package com.thinkup.basead.m0;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.thinkup.basead.ui.AsseblemSplashTUView;
import com.thinkup.basead.ui.BaseSdkSplashTUView;
import com.thinkup.basead.ui.BaseSplashTUView;
import com.thinkup.basead.ui.SinglePictureSplashTUView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import java.util.Map;

/* loaded from: classes7.dex */
public final class on extends n {
    BaseSplashTUView mn;
    boolean n0;
    com.thinkup.basead.on.o o;

    public on(Context context, oom oomVar, String str) {
        super(context, oomVar, str, false);
    }

    public final void m() {
        this.n0 = true;
    }

    @Override // com.thinkup.basead.m0.o
    public final void o(Activity activity, Map<String, Object> map) {
    }

    public final void on() {
        this.o = null;
        BaseSplashTUView baseSplashTUView = this.mn;
        if (baseSplashTUView != null) {
            baseSplashTUView.destroy();
            this.mn = null;
        }
    }

    public final void o(final ViewGroup viewGroup) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.basead.m0.on.1
            @Override // java.lang.Runnable
            public final void run() {
                on onVar = on.this;
                if (BaseSdkSplashTUView.isSinglePicture(onVar.on, onVar.o0.nn)) {
                    on onVar2 = on.this;
                    Context context = viewGroup.getContext();
                    on onVar3 = on.this;
                    onVar2.mn = new SinglePictureSplashTUView(context, onVar3.o0, onVar3.on, onVar3.o);
                } else {
                    on onVar4 = on.this;
                    Context context2 = viewGroup.getContext();
                    on onVar5 = on.this;
                    onVar4.mn = new AsseblemSplashTUView(context2, onVar5.o0, onVar5.on, onVar5.o);
                }
                on onVar6 = on.this;
                onVar6.mn.setDontCountDown(onVar6.n0);
                viewGroup.addView(on.this.mn);
            }
        });
    }

    public final void o(com.thinkup.basead.on.o oVar) {
        this.o = oVar;
    }

    @Override // com.thinkup.basead.m0.n, com.thinkup.basead.m0.o
    public final boolean o() {
        try {
            if (o0()) {
                return com.thinkup.basead.m0.o.o.o(this.n).o(this.on, this.o0, this.om);
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
