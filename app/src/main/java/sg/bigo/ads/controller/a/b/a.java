package sg.bigo.ads.controller.a.b;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.common.g;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.controller.b.h;

/* loaded from: classes6.dex */
public final class a extends c {
    sg.bigo.ads.controller.e.e a;

    /* renamed from: sg.bigo.ads.controller.a.b.a$1 */
    public class AnonymousClass1 extends sg.bigo.ads.controller.b {
        final /* synthetic */ Pair a;

        public AnonymousClass1(Pair pair) {
            pair = pair;
        }

        @Override // sg.bigo.ads.controller.e
        public final void a(int i, int i2, int i3, @NonNull String str, @Nullable Object obj) {
            a.this.h.set(false);
            a.this.a(pair, c.a(i3));
        }

        @Override // sg.bigo.ads.controller.b
        public final void a(int i, @NonNull String str) {
            a.this.h.set(false);
            sg.bigo.ads.controller.e.e eVar = a.this.a;
            if (eVar != null) {
                eVar.a(i, str, true);
            }
            a.this.a(pair, false);
        }
    }

    public a(sg.bigo.ads.controller.a.b bVar, g gVar, sg.bigo.ads.controller.b.d dVar, h hVar) {
        super(bVar, gVar, dVar, hVar);
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final sg.bigo.ads.common.n.e a() {
        return sg.bigo.ads.common.u.a.e.d();
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final sg.bigo.ads.controller.a.a.b b() {
        return this.b.a.i;
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final void a(Pair<String, Integer> pair) {
        g gVar;
        if (pair == null || (gVar = this.c) == null || this.d == null || this.e == null) {
            return;
        }
        String strA = gVar.a();
        if (q.a((CharSequence) strA) || !sg.bigo.ads.controller.e.c.a().a(strA)) {
            sg.bigo.ads.common.t.a.a(0, 3, "GlobalConfig", "app key is empty or invalid");
            return;
        }
        this.h.set(true);
        sg.bigo.ads.controller.g.h hVar = new sg.bigo.ads.controller.g.h(this.c, this.b, sg.bigo.ads.controller.b.e.E(), new sg.bigo.ads.controller.b() { // from class: sg.bigo.ads.controller.a.b.a.1
            final /* synthetic */ Pair a;

            public AnonymousClass1(Pair pair2) {
                pair = pair2;
            }

            @Override // sg.bigo.ads.controller.e
            public final void a(int i, int i2, int i3, @NonNull String str, @Nullable Object obj) {
                a.this.h.set(false);
                a.this.a(pair, c.a(i3));
            }

            @Override // sg.bigo.ads.controller.b
            public final void a(int i, @NonNull String str) {
                a.this.h.set(false);
                sg.bigo.ads.controller.e.e eVar = a.this.a;
                if (eVar != null) {
                    eVar.a(i, str, true);
                }
                a.this.a(pair, false);
            }
        });
        hVar.i = (String) pair2.first;
        hVar.b();
    }
}
