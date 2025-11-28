package sg.bigo.ads.controller.a.b;

import android.text.TextUtils;
import android.util.Pair;
import com.ss.texturerender.TextureRenderKeys;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.common.g;
import sg.bigo.ads.controller.b.h;

/* loaded from: classes6.dex */
public abstract class c {
    protected final sg.bigo.ads.controller.a.b b;
    protected final g c;
    protected final sg.bigo.ads.controller.b.d d;
    protected final h e;
    protected sg.bigo.ads.common.n.e f = null;
    protected AtomicInteger g = new AtomicInteger(0);
    protected AtomicBoolean h = new AtomicBoolean(false);
    private long a = 0;
    private final Runnable i = new Runnable() { // from class: sg.bigo.ads.controller.a.b.c.1
        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            if (cVar.b != null) {
                if (cVar.f == null) {
                    cVar.f = cVar.a();
                }
                sg.bigo.ads.common.n.e eVar = c.this.f;
                if (eVar == null || eVar.a.get() != 0) {
                    c.this.d();
                    return;
                }
                Pair<String, Integer> pairA = c.a(c.this);
                if (pairA == null || TextUtils.isEmpty((CharSequence) pairA.first)) {
                    return;
                }
                c.this.a(pairA);
                c.this.b.a.a(0L);
                if (1 == ((Integer) pairA.second).intValue() % i.a.y()) {
                    c.this.a((String) pairA.first, ((Integer) pairA.second).intValue(), "0");
                }
            }
        }
    };

    public c(sg.bigo.ads.controller.a.b bVar, g gVar, sg.bigo.ads.controller.b.d dVar, h hVar) {
        this.b = bVar;
        this.c = gVar;
        this.d = dVar;
        this.e = hVar;
    }

    public static /* synthetic */ Pair a(c cVar) {
        sg.bigo.ads.controller.a.b bVar = cVar.b;
        if (bVar == null || bVar.a == null) {
            return null;
        }
        return cVar.b().a(i.a);
    }

    public abstract sg.bigo.ads.common.n.e a();

    public abstract void a(Pair<String, Integer> pair);

    public abstract sg.bigo.ads.controller.a.a.b b();

    public final void c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iRound = Math.round((i.a.z() / 2.0f) * 60000.0f);
        long jAbs = Math.abs(jCurrentTimeMillis - this.a);
        if (this.a == 0 || jAbs > iRound) {
            this.a = jCurrentTimeMillis;
            this.g.set(0);
            d();
        }
    }

    public final void d() {
        if (this.g.getAndAdd(1) >= 3 || this.h.get()) {
            return;
        }
        sg.bigo.ads.common.n.d.a(this.i);
        sg.bigo.ads.common.n.d.a(1, this.i, 5000L);
    }

    public final void a(Pair<String, Integer> pair, boolean z) {
        if (this.b == null || this.c == null || this.d == null || pair == null) {
            return;
        }
        boolean zA = b().a((String) pair.first, this.c.v(), this.d.s(), i.a, z);
        this.b.a.a(0L);
        if (zA) {
            a((String) pair.first, ((Integer) pair.second).intValue(), "1");
        }
    }

    public final void a(String str, int i, String str2) {
        String str3 = this instanceof b ? "1" : this instanceof a ? "2" : "0";
        HashMap map = new HashMap();
        map.put("type", str3);
        map.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, str);
        map.put("retry_times", String.valueOf(i.a.y()));
        map.put("retry_interval", String.valueOf(i.a.z()));
        map.put("next_retry_interval", String.valueOf(i.a.A()));
        map.put("cur_retry_time", String.valueOf(i));
        map.put("uuid", this.c.X());
        map.put("action", str2);
        sg.bigo.ads.core.d.b.d(map);
    }

    public static boolean a(int i) {
        return i == 702 || i == 701 || i == 700;
    }
}
