package com.thinkup.expressad.video.signal.o;

import android.app.Activity;
import com.thinkup.expressad.video.module.TUContainerView;

/* loaded from: classes7.dex */
public final class nn extends oo {
    private Activity nm;
    private TUContainerView nn;

    private nn(Activity activity, TUContainerView tUContainerView) {
        this.nm = activity;
        this.nn = tUContainerView;
    }

    @Override // com.thinkup.expressad.video.signal.o.oo, com.thinkup.expressad.video.signal.on
    public final void o(int i, String str) {
        Activity activity;
        super.o(i, str);
        int iIntValue = 1;
        if (i != 1) {
            if (i == 2 && (activity = this.nm) != null) {
                activity.finish();
                return;
            }
            return;
        }
        if (this.nn != null) {
            try {
                iIntValue = Integer.valueOf(str).intValue();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.nn.showVideoClickView(iIntValue);
        }
    }
}
