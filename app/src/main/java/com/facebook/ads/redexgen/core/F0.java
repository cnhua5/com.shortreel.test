package com.facebook.ads.redexgen.core;

/* loaded from: assets/audience_network.dex */
public class F0 implements R6 {
    public final /* synthetic */ R0 A00;
    public final /* synthetic */ C28963q A01;

    public F0(C28963q c28963q, R0 r0) {
        this.A01 = c28963q;
        this.A00 = r0;
    }

    @Override // com.facebook.ads.redexgen.core.R6
    public final boolean AAA() {
        if (!this.A01.A0b()) {
            if (this.A01.A0c()) {
                return true;
            }
            return this.A01.A0d();
        }
        this.A01.A0a(this.A00);
        return true;
    }
}
