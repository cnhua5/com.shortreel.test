package sg.bigo.ads.common.f;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public final class a {
    private static final a e = new a();
    boolean a = true;
    long b;
    long c;
    public InterfaceC0802a d;

    /* renamed from: sg.bigo.ads.common.f.a$a, reason: collision with other inner class name */
    public interface InterfaceC0802a {
        void a(long j, long j2);

        void a(boolean z, long j, long j2, long j3);
    }

    private a() {
        b();
    }

    public static a a() {
        return e;
    }

    public final void b() {
        this.b = SystemClock.elapsedRealtime();
        this.c = System.currentTimeMillis();
    }

    public final boolean c() {
        return this.b > 0;
    }
}
