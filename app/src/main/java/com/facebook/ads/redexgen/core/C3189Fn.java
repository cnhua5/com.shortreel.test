package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* renamed from: com.facebook.ads.redexgen.X.Fn, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C3189Fn {
    public final Handler A00;
    public final InterfaceC3190Fo A01;

    public C3189Fn(Handler handler, InterfaceC3190Fo interfaceC3190Fo) {
        this.A00 = interfaceC3190Fo != null ? (Handler) C3M.A01(handler) : null;
        this.A01 = interfaceC3190Fo;
    }

    public final void A00(final int i, final long j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fj
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A02(i, j);
                }
            });
        }
    }

    public final void A01(final int i, final long j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fa
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A03(i, j);
                }
            });
        }
    }

    public final /* synthetic */ void A02(int i, long j) {
        ((InterfaceC3190Fo) AbstractC29064a.A0f(this.A01)).ACr(i, j);
    }

    public final /* synthetic */ void A03(int i, long j) {
        ((InterfaceC3190Fo) AbstractC29064a.A0f(this.A01)).AD7(i, j);
    }

    @MetaExoPlayerCustomization("New event handler")
    public final void A04(int i, C4594or c4594or) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC3188Fm(this, i, c4594or));
        }
    }

    public final void A05(final C4594or c4594or, final C29415j c29415j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fg
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A06(c4594or, c29415j);
                }
            });
        }
    }

    public final /* synthetic */ void A06(C4594or c4594or, C29415j c29415j) {
        ((InterfaceC3190Fo) AbstractC29064a.A0f(this.A01)).AFk(c4594or);
        ((InterfaceC3190Fo) AbstractC29064a.A0f(this.A01)).AFl(c4594or, c29415j);
    }

    public final void A07(final C4547o4 c4547o4) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fi
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A08(c4547o4);
                }
            });
        }
    }

    public final /* synthetic */ void A08(C4547o4 c4547o4) {
        ((InterfaceC3190Fo) AbstractC29064a.A0f(this.A01)).AFr(c4547o4);
    }

    public final void A09(final C29385g c29385g) {
        c29385g.A02();
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fk
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0B(c29385g);
                }
            });
        }
    }

    public final void A0A(final C29385g c29385g) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fe
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0C(c29385g);
                }
            });
        }
    }

    public final /* synthetic */ void A0B(C29385g c29385g) {
        c29385g.A02();
        ((InterfaceC3190Fo) AbstractC29064a.A0f(this.A01)).AFe(c29385g);
    }

    public final /* synthetic */ void A0C(C29385g c29385g) {
        ((InterfaceC3190Fo) AbstractC29064a.A0f(this.A01)).AFf(c29385g);
    }

    public final void A0D(final Object obj) {
        if (this.A00 != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Ff
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0E(obj, jElapsedRealtime);
                }
            });
        }
    }

    public final /* synthetic */ void A0E(Object obj, long j) {
        ((InterfaceC3190Fo) AbstractC29064a.A0f(this.A01)).AEx(obj, j);
    }

    @MetaExoPlayerCustomization("New event handler")
    public final void A0F(final String str) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fh
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public final void A0G(final String str, final long j, final long j2) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fd
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A0H(str, j, j2);
                }
            });
        }
    }

    public final /* synthetic */ void A0H(String str, long j, long j2) {
        ((InterfaceC3190Fo) AbstractC29064a.A0f(this.A01)).AFd(str, j, j2);
    }
}
