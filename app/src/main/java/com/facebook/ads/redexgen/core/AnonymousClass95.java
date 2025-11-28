package com.facebook.ads.redexgen.core;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;

/* renamed from: com.facebook.ads.redexgen.X.95 */
/* loaded from: assets/audience_network.dex */
public final class AnonymousClass95 implements InterfaceC4333kN {
    public static String[] A05 = {"09FvAMDbH0ybjBvy7etGUlmvLnEax64M", "9UhXzLA65KAjnLS2nIkoWygikqgIUMi6", "7x5jjcV5dGluzAi4xLXm7mPjpISGuC5w", "OMb242EU3cjCZF5lkBhqnraDuTpVEe8I", "YkwDHYmprJhwUHAQbO7ClYxi5co4mZVB", "F0wri1MO2ggHk2Yd2fKtZmsEqFQ1SY6P", "VahsyjeijnOod8dsGLMZVGg77qfAqG3R", "hv5jyUmHRXfPhpozztfXRSgwdurH1xzL"};
    public int A00;
    public boolean A01;
    public final J5 A02 = new J5();
    public final C29937j A03 = new C29937j();
    public final Deque<AbstractC29927i> A04 = new ArrayDeque();

    public AnonymousClass95() {
        for (int i = 0; i < 2; i++) {
            this.A04.addFirst(new AbstractC29927i() { // from class: com.facebook.ads.redexgen.X.10
                @Override // com.facebook.ads.redexgen.core.AbstractC29927i, com.facebook.ads.redexgen.core.AbstractC4515nX
                public final void A0B() {
                    this.A00.A04(this);
                }
            });
        }
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.core.C5O
    /* renamed from: A00 */
    public final C29937j A5j() throws C4332kM {
        C3M.A08(!this.A01);
        if (this.A00 != 0) {
            return null;
        }
        this.A00 = 1;
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.C5O
    /* renamed from: A01 */
    public final AbstractC29927i A5l() throws C4332kM {
        C3M.A08(!this.A01);
        if (this.A00 != 2 || this.A04.isEmpty()) {
            return null;
        }
        AbstractC29927i abstractC29927iRemoveFirst = this.A04.removeFirst();
        if (this.A03.A05()) {
            String[] strArr = A05;
            if (strArr[5].charAt(13) == strArr[0].charAt(13)) {
                throw new RuntimeException();
            }
            A05[4] = "JYyYZLdoMjCFjS6FBvPaG66m4kKjUjXi";
            abstractC29927iRemoveFirst.A00(4);
        } else {
            abstractC29927iRemoveFirst.A0C(this.A03.A01, new C4428m7(this.A03.A01, this.A02.A02(((ByteBuffer) C3M.A01(this.A03.A02)).array())), 0L);
        }
        this.A03.A0A();
        this.A00 = 0;
        return abstractC29927iRemoveFirst;
    }

    @Override // com.facebook.ads.redexgen.core.C5O
    /* renamed from: A03 */
    public final void AGZ(C29937j c29937j) throws C4332kM {
        C3M.A08(!this.A01);
        C3M.A08(this.A00 == 1);
        C3M.A07(this.A03 == c29937j);
        this.A00 = 2;
    }

    public void A04(AbstractC29927i abstractC29927i) {
        C3M.A08(this.A04.size() < 2);
        C3M.A07(!this.A04.contains(abstractC29927i));
        abstractC29927i.A0A();
        this.A04.addFirst(abstractC29927i);
    }

    @Override // com.facebook.ads.redexgen.core.C5O
    public final void AGr() {
        this.A01 = true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4333kN
    public final void AIx(long j) {
    }

    @Override // com.facebook.ads.redexgen.core.C5O
    public final void flush() {
        C3M.A08(!this.A01);
        this.A03.A0A();
        this.A00 = 0;
    }
}
