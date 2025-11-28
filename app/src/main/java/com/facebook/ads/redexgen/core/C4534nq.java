package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Message;

/* renamed from: com.facebook.ads.redexgen.X.nq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C4534nq implements InterfaceC29003u {
    public Message A00;
    public C4533np A01;

    public C4534nq() {
    }

    private void A00() {
        this.A00 = null;
        this.A01 = null;
        C4533np.A01(this);
    }

    public final C4534nq A01(Message message, C4533np c4533np) {
        this.A00 = message;
        this.A01 = c4533np;
        return this;
    }

    public final void A02() {
        ((Message) C3M.A01(this.A00)).sendToTarget();
        A00();
    }

    public final boolean A03(Handler handler) {
        boolean success = handler.sendMessageAtFrontOfQueue((Message) C3M.A01(this.A00));
        A00();
        return success;
    }
}
