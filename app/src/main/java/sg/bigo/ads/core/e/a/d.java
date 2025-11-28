package sg.bigo.ads.core.e.a;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.core.r;
import sg.bigo.ads.common.k;
import sg.bigo.ads.common.utils.p;
import sg.bigo.ads.core.e.a.g;

/* loaded from: classes7.dex */
public final class d {
    private static boolean f = false;
    private static final d g = new d();
    public r c;
    public k d;
    public Context e;
    public final Set<f> a = p.a(50);
    public final AtomicBoolean b = new AtomicBoolean(false);
    private final Runnable h = new Runnable() { // from class: sg.bigo.ads.core.e.a.d.2
        public AnonymousClass2() {
        }

        /* JADX WARN: Removed duplicated region for block: B:131:0x00b5  */
        /* JADX WARN: Removed duplicated region for block: B:134:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:151:0x013a  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x0145  */
        /* JADX WARN: Removed duplicated region for block: B:172:0x01c8  */
        /* JADX WARN: Removed duplicated region for block: B:174:0x01cf  */
        /* JADX WARN: Removed duplicated region for block: B:191:0x025e  */
        /* JADX WARN: Removed duplicated region for block: B:202:0x02b6  */
        /* JADX WARN: Removed duplicated region for block: B:214:0x02a5 A[SYNTHETIC] */
        @Override // java.lang.Runnable
        @android.annotation.SuppressLint({"ConcurrentModification", "IteratorRemove"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 842
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.e.a.d.AnonymousClass2.run():void");
        }
    };

    /* renamed from: sg.bigo.ads.core.e.a.d$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ f a;

        public AnonymousClass1(f fVar) {
            fVar = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g gVar = g.a.a;
            g.b(fVar);
        }
    }

    /* renamed from: sg.bigo.ads.core.e.a.d$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"ConcurrentModification", "IteratorRemove"})
        public final void run() {
            /*
                Method dump skipped, instructions count: 842
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.e.a.d.AnonymousClass2.run():void");
        }
    }

    /* renamed from: sg.bigo.ads.core.e.a.d$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "init retry tracker");
            Set set = d.this.a;
            g gVar = g.a.a;
            set.addAll(g.a(0L, d.this.c));
            d.this.d();
        }
    }

    public static d a() {
        return g;
    }

    public static /* synthetic */ boolean c() {
        f = false;
        return false;
    }

    public void d() {
        f = true;
        b();
        sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "startCheckRetryTrack");
        sg.bigo.ads.common.n.d.a(1, this.h, 20000L);
    }

    public final void b() {
        sg.bigo.ads.common.t.a.a(0, 3, "RetryTrackerManager", "stopCheckRetryTrack");
        sg.bigo.ads.common.n.d.a(this.h);
    }

    public final void a(f fVar) {
        if (!f) {
            d();
        }
        this.a.add(fVar);
        g gVar = g.a.a;
        g.a(fVar);
    }

    public final void b(f fVar) {
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.d.1
            final /* synthetic */ f a;

            public AnonymousClass1(f fVar2) {
                fVar = fVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                g gVar = g.a.a;
                g.b(fVar);
            }
        });
    }
}
