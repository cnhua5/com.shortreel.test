package sg.bigo.ads.common.p;

import android.content.Context;
import android.util.LruCache;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicInteger;
import sg.bigo.ads.common.utils.p;

/* loaded from: classes8.dex */
final class c {
    static final AtomicInteger a = new AtomicInteger(0);

    @NonNull
    final LruCache<String, sg.bigo.ads.common.c> b;

    @NonNull
    final LruCache<String, sg.bigo.ads.common.c> c;

    public static class a {
        private static final c a = new c(0);
    }

    private c() {
        AtomicInteger atomicInteger = a;
        this.b = new LruCache<String, sg.bigo.ads.common.c>(atomicInteger.get()) { // from class: sg.bigo.ads.common.p.c.1
            @Override // android.util.LruCache
            public final /* synthetic */ int sizeOf(@NonNull String str, @NonNull sg.bigo.ads.common.c cVar) {
                return cVar.a.getByteCount();
            }
        };
        this.c = new LruCache<String, sg.bigo.ads.common.c>(atomicInteger.get()) { // from class: sg.bigo.ads.common.p.c.2
            @Override // android.util.LruCache
            public final /* synthetic */ int sizeOf(@NonNull String str, @NonNull sg.bigo.ads.common.c cVar) {
                return cVar.a.getByteCount();
            }
        };
    }

    public static c a(Context context) {
        AtomicInteger atomicInteger = a;
        if (atomicInteger.get() == 0) {
            atomicInteger.set(p.c(context));
            sg.bigo.ads.common.t.a.a(0, 3, "BitmapCacheManager", "Total cache size: " + atomicInteger.get());
        }
        return a.a;
    }

    public /* synthetic */ c(byte b) {
        this();
    }
}
