package com.thinkup.basead.ui.component;

import android.view.View;
import com.thinkup.basead.ui.CountDownView;
import com.thinkup.core.basead.ui.web.WebProgressBarView;
import com.thinkup.core.common.on.oon;

/* loaded from: classes7.dex */
public final class m {
    WebProgressBarView m;
    int n = 4;
    CountDownView o;
    private oon o0;
    private long oo;

    public m(oon oonVar, CountDownView countDownView, WebProgressBarView webProgressBarView) {
        this.o0 = oonVar;
        this.o = countDownView;
        this.m = webProgressBarView;
    }

    private boolean n() {
        return this.o0.on0o() == 2 || this.o0.on0o() == 4;
    }

    public final void m(long j) {
        CountDownView countDownView = this.o;
        if (countDownView != null) {
            countDownView.refresh(j);
        }
        WebProgressBarView webProgressBarView = this.m;
        if (webProgressBarView != null) {
            long j2 = this.oo;
            if (j2 > 0) {
                webProgressBarView.setProgress((int) ((j * 100.0d) / j2));
            } else {
                webProgressBarView.setProgress(100);
            }
        }
    }

    public final void o(long j) {
        this.oo = j;
        CountDownView countDownView = this.o;
        if (countDownView != null) {
            countDownView.setDuration(j);
        }
    }

    public final void o() {
        CountDownView countDownView = this.o;
        if (countDownView != null) {
            countDownView.refreshToEnd();
        }
        WebProgressBarView webProgressBarView = this.m;
        if (webProgressBarView != null) {
            webProgressBarView.setProgress(100);
        }
    }

    private boolean m() {
        return this.o0.on0o() == 1 || this.o0.on0o() == 4;
    }

    public final void o(int i) {
        this.n = i;
        if (this.o0.on0o() != 1 && this.o0.on0o() != 4) {
            o(this.o, 8);
        } else {
            o(this.o, i);
        }
        if (this.o0.on0o() != 2 && this.o0.on0o() != 4) {
            o(this.m, 8);
        } else {
            o(this.m, i);
        }
    }

    private static void o(View view, int i) {
        if (view == null || view.getVisibility() == i) {
            return;
        }
        view.setVisibility(i);
    }
}
