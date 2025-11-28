package sg.bigo.ads.controller.a.b;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import sg.bigo.ads.common.g;
import sg.bigo.ads.controller.b.h;
import sg.bigo.ads.controller.g.k;

/* loaded from: classes6.dex */
public final class e extends c {
    Pair<String, Integer> a;
    private final k.a i;

    public e(sg.bigo.ads.controller.a.b bVar, g gVar, sg.bigo.ads.controller.b.d dVar, h hVar) {
        super(bVar, gVar, dVar, hVar);
        this.a = null;
        this.i = new k.a() { // from class: sg.bigo.ads.controller.a.b.e.1
            @Override // sg.bigo.ads.controller.g.k.a
            public final void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map) {
                e.this.h.set(false);
                e eVar = e.this;
                eVar.a(eVar.a, c.a(i3));
            }

            @Override // sg.bigo.ads.controller.g.k.a
            public final void a(String str, int i, String str2, @Nullable Map<String, Object> map) {
                e.this.h.set(false);
                e eVar = e.this;
                eVar.a(eVar.a, false);
            }
        };
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final sg.bigo.ads.common.n.e a() {
        return sg.bigo.ads.common.u.a.e.b();
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final sg.bigo.ads.controller.a.a.b b() {
        return this.b.a.g;
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final void a(Pair<String, Integer> pair) {
        if (pair == null) {
            return;
        }
        this.h.set(true);
        this.a = pair;
        final sg.bigo.ads.controller.a.b bVar = this.b;
        String str = (String) pair.first;
        final k.a aVar = this.i;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final sg.bigo.ads.controller.a.a.c cVar = bVar.a.g;
        k kVar = new k(bVar.b, bVar, new k.a() { // from class: sg.bigo.ads.controller.a.b.3
            @Override // sg.bigo.ads.controller.g.k.a
            public final void a(String str2, int i, int i2, int i3, @NonNull String str3, @Nullable Map<String, Object> map) {
                k.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(str2, i, i2, i3, str3, map);
                }
            }

            @Override // sg.bigo.ads.controller.g.k.a
            public final void a(String str2, int i, String str3, @Nullable Map<String, Object> map) {
                cVar.h = System.currentTimeMillis();
                b.this.a.a(0L);
                k.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(str2, i, str3, map);
                }
            }
        });
        kVar.i = str;
        kVar.b();
    }
}
