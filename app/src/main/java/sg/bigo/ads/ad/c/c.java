package sg.bigo.ads.ad.c;

import sg.bigo.ads.api.core.g;

/* loaded from: classes8.dex */
public final class c {
    int a;
    int b;
    int c;

    public c(g gVar) {
        this.a = 2;
        this.b = 0;
        this.c = 1;
        if (gVar == null) {
            return;
        }
        this.a = gVar.a.ao();
        this.b = gVar.a.ap();
        this.c = gVar.a.aq();
    }
}
