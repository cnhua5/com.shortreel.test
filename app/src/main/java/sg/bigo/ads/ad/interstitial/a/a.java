package sg.bigo.ads.ad.interstitial.a;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import sg.bigo.ads.ad.banner.h;
import sg.bigo.ads.ad.interstitial.a.b.a;
import sg.bigo.ads.ad.interstitial.a.b.b;
import sg.bigo.ads.ad.interstitial.a.b.c;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.a.l;
import sg.bigo.ads.core.f.a.a;
import sg.bigo.ads.core.f.a.p;

/* loaded from: classes8.dex */
public final class a implements sg.bigo.ads.ad.interstitial.a.b.b, c {
    public boolean a;

    @Nullable
    public sg.bigo.ads.ad.interstitial.a.b.a b;
    final a.C0765a c = new a.C0765a();

    /* renamed from: sg.bigo.ads.ad.interstitial.a.a$a, reason: collision with other inner class name */
    public final class C0762a implements b.a {
        private C0762a() {
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void a() {
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void b() {
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void c(@NonNull sg.bigo.ads.api.core.c cVar, long j) {
            a.this.c.a(cVar, 1, j);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void d(@NonNull sg.bigo.ads.api.core.c cVar, long j) {
            a.this.c.a(cVar, 5, j);
        }

        public /* synthetic */ C0762a(a aVar, byte b) {
            this();
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void a(@NonNull sg.bigo.ads.api.core.c cVar) {
            a.this.c.a(cVar, 6, 0L);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void b(@NonNull sg.bigo.ads.api.core.c cVar, long j) {
            a.this.c.a(cVar, 2, j);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final boolean c() {
            return true;
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.b.a
        public final void a(@NonNull sg.bigo.ads.api.core.c cVar, long j) {
            a.this.c.a(cVar, 0, j);
        }
    }

    public final class b implements c.b {
        private b() {
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.c.b
        public final void a(@NonNull sg.bigo.ads.api.core.c cVar) {
            a.this.c.a(cVar, 6, 0L);
        }

        public /* synthetic */ b(a aVar, byte b) {
            this();
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.c.b
        public final void a(@NonNull sg.bigo.ads.api.core.c cVar, long j) {
            a.this.c.a(cVar, 5, j);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.c.b
        public final void a(@NonNull sg.bigo.ads.api.core.c cVar, long j, @Nullable String str, int i, @Nullable String str2) {
            a.this.c.a(cVar, 3, j, str, i, str2, null);
        }

        @Override // sg.bigo.ads.ad.interstitial.a.b.c.b
        public final void a(@NonNull sg.bigo.ads.api.core.c cVar, long j, @Nullable String str, int i, @Nullable String str2, @Nullable String str3) {
            a.this.c.a(cVar, 4, j, str, i, str2, str3);
        }
    }

    public a(boolean z, @NonNull Ad ad, @NonNull l lVar, @NonNull sg.bigo.ads.api.core.c cVar, @Nullable sg.bigo.ads.core.player.c cVar2, @Nullable p pVar) {
        a.C0834a c0834aA;
        a.C0834a c0834aA2;
        sg.bigo.ads.core.f.a.a next;
        String str;
        byte b2 = 0;
        if (!cVar.ar() && !lVar.t()) {
            str = "render companion disable due to slot switch off";
        } else if (z) {
            str = "render companion disable due to playable";
        } else if (cVar.x() == 3 || cVar.x() == 4 || cVar.x() == 12 || cVar.x() == 20) {
            if (ad instanceof sg.bigo.ads.core.a.a) {
                sg.bigo.ads.core.a.a aVar = (sg.bigo.ads.core.a.a) ad;
                c0834aA = aVar.bn();
                c0834aA2 = aVar.bm();
            } else {
                c0834aA = null;
                c0834aA2 = null;
            }
            if ((c0834aA2 == null || !c0834aA2.a()) && ((c0834aA == null || !c0834aA.a()) && pVar != null)) {
                Iterator<sg.bigo.ads.core.f.a.a> it = pVar.A.iterator();
                while (it.hasNext() && ((next = it.next()) == null || (((c0834aA2 = sg.bigo.ads.core.f.a.a.a(next.b)) == null || !c0834aA2.a()) && ((c0834aA = next.a()) == null || !c0834aA.a())))) {
                }
            }
            a.C0834a c0834a = c0834aA;
            if (c0834aA2 != null && c0834aA2.a()) {
                sg.bigo.ads.common.t.a.a(0, 3, "EndPageVastCompanion", "render companion init with image.");
                this.b = new sg.bigo.ads.ad.interstitial.a.a.c(ad, cVar, cVar2, pVar, new b(this, b2));
            }
            if (this.b == null && c0834a != null && c0834a.a()) {
                sg.bigo.ads.common.t.a.a(0, 3, "EndPageVastCompanion", "render companion init with html.");
                this.b = new sg.bigo.ads.ad.interstitial.a.a.b(ad, cVar, cVar2, pVar, c0834a, new C0762a(this, b2));
            }
            this.a = this.b != null;
            str = "The ad with slot: " + lVar.l() + ", pid: " + lVar.n() + " isRenderable: " + this.a;
        } else {
            str = "render companion disable due to invalid type";
        }
        sg.bigo.ads.common.t.a.a(0, 3, "EndPageVastCompanion", str);
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    @Nullable
    public final View a() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar;
        if (this.a && (aVar = this.b) != null) {
            return aVar.a();
        }
        return null;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final boolean b() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar;
        if (this.a && (aVar = this.b) != null) {
            return aVar.b();
        }
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void c() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.b;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void d() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.b;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void e() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.b;
        if (aVar != null) {
            aVar.e();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void f() {
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.b;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void a(int i) {
        sg.bigo.ads.ad.interstitial.a.b.a aVar;
        if (this.a && (aVar = this.b) != null) {
            aVar.a(i);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void a(int i, int i2) {
        sg.bigo.ads.ad.interstitial.a.b.a aVar;
        if (this.a && (aVar = this.b) != null) {
            aVar.a(i, i2);
        }
    }

    public final void a(h hVar) {
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.b;
        if (aVar instanceof sg.bigo.ads.ad.interstitial.a.a.b) {
            ((sg.bigo.ads.ad.interstitial.a.a.b) aVar).g = hVar;
        }
    }

    public final void a(c.a aVar) {
        sg.bigo.ads.ad.interstitial.a.b.a aVar2 = this.b;
        if (aVar2 instanceof sg.bigo.ads.ad.interstitial.a.a.c) {
            ((sg.bigo.ads.ad.interstitial.a.a.c) aVar2).f = aVar;
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final boolean a(Context context) {
        sg.bigo.ads.common.t.a.a(0, 3, "EndPageVastCompanion", "tyr to start preload end page resource.");
        if (!this.a) {
            sg.bigo.ads.common.t.a.a(0, 3, "EndPageVastCompanion", "end page resource is unavailable.");
            return false;
        }
        sg.bigo.ads.ad.interstitial.a.b.a aVar = this.b;
        if (aVar != null) {
            return aVar.a(context);
        }
        return false;
    }
}
