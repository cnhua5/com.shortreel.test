package com.thinkup.core.m.m;

import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUBiddingListener;

/* loaded from: classes7.dex */
public abstract class n implements TUBiddingListener {
    protected TUBaseAdAdapter n;

    public n(TUBaseAdAdapter tUBaseAdAdapter) {
        this.n = tUBaseAdAdapter;
    }

    private void o() {
        this.n = null;
    }
}
