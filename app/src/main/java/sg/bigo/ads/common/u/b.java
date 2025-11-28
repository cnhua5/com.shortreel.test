package sg.bigo.ads.common.u;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.common.u.b.c;
import sg.bigo.ads.common.u.c.c;

/* loaded from: classes8.dex */
public abstract class b<Req extends sg.bigo.ads.common.u.b.c, Res extends sg.bigo.ads.common.u.c.c> {
    public static b<sg.bigo.ads.common.u.b.c, sg.bigo.ads.common.u.c.a> d = new a();

    public static class a<Req extends sg.bigo.ads.common.u.b.c> extends b<Req, sg.bigo.ads.common.u.c.a> {
        Req a;
        sg.bigo.ads.common.u.c.a b;
        h c;

        @Override // sg.bigo.ads.common.u.b
        public final /* bridge */ /* synthetic */ sg.bigo.ads.common.u.c.c a(@NonNull sg.bigo.ads.common.u.c.a aVar) {
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // sg.bigo.ads.common.u.b
        public final /* bridge */ /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.c.c cVar2) {
            this.a = cVar;
            this.b = (sg.bigo.ads.common.u.c.a) cVar2;
        }

        @Override // sg.bigo.ads.common.u.b
        public final void a(@NonNull Req req, @NonNull h hVar) {
            this.a = req;
            this.c = hVar;
        }
    }

    public abstract Res a(@NonNull sg.bigo.ads.common.u.c.a aVar);

    public void a(@NonNull Req req) {
    }

    public abstract void a(@NonNull Req req, @NonNull Res res);

    public abstract void a(@NonNull Req req, @NonNull h hVar);

    public void a(@NonNull Req req, @Nullable String str, int i) {
    }

    public boolean a(@NonNull Req req, int i) {
        return i >= 200 && i < 300;
    }
}
