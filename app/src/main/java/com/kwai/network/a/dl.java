package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.z2;
import java.util.List;

/* loaded from: classes6.dex */
public class dl {

    @NonNull
    public final sd a;
    public final List<z2.b> b;

    @Nullable
    public final cl c;

    public dl(@NonNull sd sdVar, List<z2.b> list, @Nullable cl clVar) {
        this.a = sdVar;
        this.b = list;
        this.c = clVar;
    }

    public /* synthetic */ void a(ud udVar) {
        final int iA;
        for (z2.b bVar : this.b) {
            if (bVar != null && aa.a((Object[]) bVar.a) && (iA = aa.a(this.c, bVar.b, 0)) != 0) {
                tf tfVar = new tf(bVar.a);
                sd sdVar = this.a;
                sdVar.c.a(tfVar, ae.a, new td(sdVar, new ji() { // from class: com.kwai.network.a.O0ooŵO0ooॷŵ
                    @Override // com.kwai.network.a.ji
                    public final Object a(gi giVar) {
                        return Integer.valueOf(iA);
                    }
                }));
            }
        }
    }

    public void a() {
        if (aa.a((List<?>) this.b)) {
            sd sdVar = this.a;
            sdVar.i.add(new zd() { // from class: com.kwai.network.a.O0oooŷO0oooـŷ
                @Override // com.kwai.network.a.zd
                public final void a(ud udVar) {
                    this.f13159oOooOoOooO.a(udVar);
                }
            });
        }
    }
}
