package sg.bigo.ads.controller.d;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import sg.bigo.ads.common.g;
import sg.bigo.ads.common.j;
import sg.bigo.ads.controller.g.m;

/* loaded from: classes6.dex */
public final class f extends a {
    public f(@NonNull g gVar, @NonNull sg.bigo.ads.controller.a.b bVar) {
        super(gVar, bVar);
    }

    @Override // sg.bigo.ads.common.j
    public final void a(@NonNull Map<String, Object> map, final j.a aVar) {
        new m(map, this.a, this.b, new sg.bigo.ads.controller.b() { // from class: sg.bigo.ads.controller.d.f.1
            @Override // sg.bigo.ads.controller.e
            public final void a(int i, int i2, int i3, @NonNull String str, @Nullable Object obj) {
                aVar.a(i2, i3, str);
            }

            @Override // sg.bigo.ads.controller.b
            public final void a(int i, @NonNull String str) {
                aVar.a();
            }
        }).b();
    }
}
