package sg.bigo.ads.ad.banner;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import java.util.Map;
import java.util.WeakHashMap;
import sg.bigo.ads.api.Ad;

/* loaded from: classes8.dex */
public final class b {
    private static final Map<InterfaceC0754b, a> a = new WeakHashMap();

    public static final class a {
        final long[] a;

        private a() {
            this.a = new long[9];
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* renamed from: sg.bigo.ads.ad.banner.b$b, reason: collision with other inner class name */
    public interface InterfaceC0754b {
    }

    public static <T extends Ad> long a(InterfaceC0754b interfaceC0754b, long j) {
        if (j == -1) {
            return -1L;
        }
        return j - j(interfaceC0754b).a[4];
    }

    public static <T extends Ad> void b(InterfaceC0754b interfaceC0754b) {
        a(interfaceC0754b, 1);
    }

    public static <T extends Ad> void c(InterfaceC0754b interfaceC0754b) {
        a(interfaceC0754b, 2);
    }

    public static <T extends Ad> void d(InterfaceC0754b interfaceC0754b) {
        a(interfaceC0754b, 3);
    }

    public static <T extends Ad> void e(InterfaceC0754b interfaceC0754b) {
        a(interfaceC0754b, 4);
    }

    public static <T extends Ad> void f(InterfaceC0754b interfaceC0754b) {
        a(interfaceC0754b, 5);
    }

    public static <T extends Ad> void g(InterfaceC0754b interfaceC0754b) {
        a(interfaceC0754b, 6);
    }

    public static <T extends Ad> void h(InterfaceC0754b interfaceC0754b) {
        a.remove(interfaceC0754b);
    }

    public static <T extends Ad> long i(InterfaceC0754b interfaceC0754b) {
        long[] jArr = j(interfaceC0754b).a;
        return jArr[6] - jArr[4];
    }

    @NonNull
    private static <T extends Ad> a j(InterfaceC0754b interfaceC0754b) {
        Map<InterfaceC0754b, a> map = a;
        a aVar = map.get(interfaceC0754b);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a((byte) 0);
        map.put(interfaceC0754b, aVar2);
        return aVar2;
    }

    public static <T extends Ad> void a(InterfaceC0754b interfaceC0754b) {
        a(interfaceC0754b, 0);
    }

    private static <T extends Ad> void a(InterfaceC0754b interfaceC0754b, int i) {
        j(interfaceC0754b).a[i] = SystemClock.elapsedRealtime();
    }
}
