package sg.bigo.ads.ad.b;

import android.content.Context;
import androidx.annotation.NonNull;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.b.d;
import sg.bigo.ads.core.f.a.p;
import sg.bigo.ads.core.player.b;

/* loaded from: classes8.dex */
public final class g<T extends Ad> {

    @NonNull
    T a;

    @NonNull
    Context b;

    @NonNull
    sg.bigo.ads.core.a.a c;
    p d;

    @NonNull
    d.a<T> e;
    final sg.bigo.ads.core.g.c f;
    b.a g;
    sg.bigo.ads.core.player.b.d h;

    /* renamed from: sg.bigo.ads.ad.b.g$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ int a;

        public AnonymousClass1(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.a;
            if (i != 0) {
                g gVar = g.this;
                gVar.e.a(gVar.a, 1006, i, "Invalid VPAID media files.");
                return;
            }
            g.this.g = new b.a() { // from class: sg.bigo.ads.ad.b.g.1.1
                @Override // sg.bigo.ads.core.player.b.a
                public final void a() {
                }

                @Override // sg.bigo.ads.core.player.b.a
                public final void b(int i2) {
                    g gVar2 = g.this;
                    gVar2.e.a(gVar2.a, 1006, i2, "Failed to download VPAID.");
                }

                @Override // sg.bigo.ads.core.player.b.a
                public final void a(int i2) {
                    g gVar2 = g.this;
                    if (gVar2.d == null) {
                        gVar2.e.a(gVar2.a, 1006, 10075, "VPAID video config is empty.");
                    } else {
                        sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.ad.b.g.1.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                sg.bigo.ads.api.c.b bVarB = sg.bigo.ads.api.c.b.b(g.this.c.x());
                                bVarB.c = false;
                                g gVar3 = g.this;
                                p pVar = gVar3.d;
                                int i3 = pVar.x;
                                int i4 = pVar.w;
                                g gVar4 = g.this;
                                gVar3.h = new sg.bigo.ads.core.player.b.d(gVar4.b, i3, i4, bVarB, gVar4.c);
                                g gVar5 = g.this;
                                gVar5.h.setOnEventListener(gVar5.f);
                            }
                        });
                    }
                }

                @Override // sg.bigo.ads.core.player.b.a
                public final void a(String str, sg.bigo.ads.common.h.a aVar) {
                }
            };
            sg.bigo.ads.core.player.b bVarA = sg.bigo.ads.core.player.b.a();
            g gVar2 = g.this;
            bVarA.a(gVar2.b, gVar2.c, gVar2.g);
        }
    }

    public g(@NonNull Context context, sg.bigo.ads.core.g.c cVar, @NonNull sg.bigo.ads.core.a.a aVar, p pVar, @NonNull d.a<T> aVar2, @NonNull T t) {
        this.b = context;
        this.f = cVar;
        this.c = aVar;
        this.d = pVar;
        this.e = aVar2;
        this.a = t;
    }

    public final boolean a() {
        return this.c.at() == 1;
    }
}
