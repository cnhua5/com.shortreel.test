package com.thinkup.expressad.video.signal.o;

import android.app.Activity;
import com.thinkup.expressad.video.bt.module.TUBTContainer;

/* loaded from: classes7.dex */
public final class mo extends m {
    private Activity o;
    private TUBTContainer oo;

    public mo(Activity activity, TUBTContainer tUBTContainer) {
        this.o = activity;
        this.oo = tUBTContainer;
    }

    @Override // com.thinkup.expressad.video.signal.o.m, com.thinkup.expressad.video.signal.o0
    public final void click(int i, String str) {
        super.click(i, str);
        TUBTContainer tUBTContainer = this.oo;
        if (tUBTContainer != null) {
            tUBTContainer.click(i, str);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.m, com.thinkup.expressad.video.signal.o0
    public final void handlerH5Exception(int i, String str) {
        super.handlerH5Exception(i, str);
        TUBTContainer tUBTContainer = this.oo;
        if (tUBTContainer != null) {
            tUBTContainer.handlerH5Exception(i, str);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.m, com.thinkup.expressad.video.signal.m
    public final void reactDeveloper(Object obj, String str) {
        super.reactDeveloper(obj, str);
        TUBTContainer tUBTContainer = this.oo;
        if (tUBTContainer != null) {
            tUBTContainer.reactDeveloper(obj, str);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.m, com.thinkup.expressad.video.signal.m
    public final void reportUrls(Object obj, String str) {
        super.reportUrls(obj, str);
        TUBTContainer tUBTContainer = this.oo;
        if (tUBTContainer != null) {
            tUBTContainer.reportUrls(obj, str);
        } else {
            com.thinkup.expressad.video.bt.o.n.o();
            com.thinkup.expressad.video.bt.o.n.m(obj, str);
        }
    }
}
