package com.thinkup.basead.exoplayer.m0;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.o0n;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public interface oo0 {

    public static final class m {
        public final long m;
        public final long n;
        public final com.thinkup.basead.exoplayer.mm.mn o;
        public final long o0;

        public m(com.thinkup.basead.exoplayer.mm.mn mnVar, long j, long j2, long j3) {
            this.o = mnVar;
            this.m = j;
            this.n = j2;
            this.o0 = j3;
        }
    }

    public static final class n {
        public final int m;

        @Nullable
        public final com.thinkup.basead.exoplayer.no n;
        public final int o;
        public final int o0;
        public final long om;
        public final long on;

        @Nullable
        public final Object oo;

        public n(int i, int i2, @Nullable com.thinkup.basead.exoplayer.no noVar, int i3, @Nullable Object obj, long j, long j2) {
            this.o = i;
            this.m = i2;
            this.n = noVar;
            this.o0 = i3;
            this.oo = obj;
            this.om = j;
            this.on = j2;
        }
    }

    public static final class o {

        @Nullable
        public final o0n.o m;
        private final CopyOnWriteArrayList<C0466o> n;
        public final int o;
        private final long o0;

        /* renamed from: com.thinkup.basead.exoplayer.m0.oo0$o$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ oo0 o;

            public AnonymousClass1(oo0 oo0Var) {
                oo0Var = oo0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oo0 oo0Var = oo0Var;
                o oVar = o.this;
                oo0Var.o(oVar.o, oVar.m);
            }
        }

        /* renamed from: com.thinkup.basead.exoplayer.m0.oo0$o$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ oo0 o;

            public AnonymousClass2(oo0 oo0Var) {
                oo0Var = oo0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oo0 oo0Var = oo0Var;
                o oVar = o.this;
                oo0Var.m(oVar.o, oVar.m);
            }
        }

        /* renamed from: com.thinkup.basead.exoplayer.m0.oo0$o$3 */
        public class AnonymousClass3 implements Runnable {
            final /* synthetic */ m m;
            final /* synthetic */ n n;
            final /* synthetic */ oo0 o;

            public AnonymousClass3(oo0 oo0Var, m mVar, n nVar) {
                oo0Var = oo0Var;
                mVar = mVar;
                nVar = nVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oo0 oo0Var = oo0Var;
                o oVar = o.this;
                oo0Var.o(oVar.o, oVar.m, mVar, nVar);
            }
        }

        /* renamed from: com.thinkup.basead.exoplayer.m0.oo0$o$4 */
        public class AnonymousClass4 implements Runnable {
            final /* synthetic */ m m;
            final /* synthetic */ n n;
            final /* synthetic */ oo0 o;

            public AnonymousClass4(oo0 oo0Var, m mVar, n nVar) {
                oo0Var = oo0Var;
                mVar = mVar;
                nVar = nVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oo0 oo0Var = oo0Var;
                o oVar = o.this;
                oo0Var.m(oVar.o, oVar.m, mVar, nVar);
            }
        }

        /* renamed from: com.thinkup.basead.exoplayer.m0.oo0$o$5 */
        public class AnonymousClass5 implements Runnable {
            final /* synthetic */ m m;
            final /* synthetic */ n n;
            final /* synthetic */ oo0 o;

            public AnonymousClass5(oo0 oo0Var, m mVar, n nVar) {
                oo0Var = oo0Var;
                mVar = mVar;
                nVar = nVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oo0 oo0Var = oo0Var;
                o oVar = o.this;
                oo0Var.n(oVar.o, oVar.m, mVar, nVar);
            }
        }

        /* renamed from: com.thinkup.basead.exoplayer.m0.oo0$o$6 */
        public class AnonymousClass6 implements Runnable {
            final /* synthetic */ m m;
            final /* synthetic */ n n;
            final /* synthetic */ oo0 o;
            final /* synthetic */ IOException o0;
            final /* synthetic */ boolean oo;

            public AnonymousClass6(oo0 oo0Var, m mVar, n nVar, IOException iOException, boolean z) {
                oo0Var = oo0Var;
                mVar = mVar;
                nVar = nVar;
                iOException = iOException;
                z = z;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oo0 oo0Var = oo0Var;
                o oVar = o.this;
                oo0Var.o(oVar.o, oVar.m, mVar, nVar, iOException, z);
            }
        }

        /* renamed from: com.thinkup.basead.exoplayer.m0.oo0$o$7 */
        public class AnonymousClass7 implements Runnable {
            final /* synthetic */ oo0 o;

            public AnonymousClass7(oo0 oo0Var) {
                oo0Var = oo0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oo0 oo0Var = oo0Var;
                o oVar = o.this;
                oo0Var.n(oVar.o, oVar.m);
            }
        }

        /* renamed from: com.thinkup.basead.exoplayer.m0.oo0$o$8 */
        public class AnonymousClass8 implements Runnable {
            final /* synthetic */ n m;
            final /* synthetic */ oo0 o;

            public AnonymousClass8(oo0 oo0Var, n nVar) {
                oo0Var = oo0Var;
                nVar = nVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oo0 oo0Var = oo0Var;
                o oVar = o.this;
                oo0Var.o(oVar.o, oVar.m, nVar);
            }
        }

        /* renamed from: com.thinkup.basead.exoplayer.m0.oo0$o$9 */
        public class AnonymousClass9 implements Runnable {
            final /* synthetic */ n m;
            final /* synthetic */ oo0 o;

            public AnonymousClass9(oo0 oo0Var, n nVar) {
                oo0Var = oo0Var;
                nVar = nVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oo0 oo0Var = oo0Var;
                o oVar = o.this;
                oo0Var.m(oVar.o, oVar.m, nVar);
            }
        }

        /* renamed from: com.thinkup.basead.exoplayer.m0.oo0$o$o */
        public static final class C0466o {
            public final oo0 m;
            public final Handler o;

            public C0466o(Handler handler, oo0 oo0Var) {
                this.o = handler;
                this.m = oo0Var;
            }
        }

        public o() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        public final void m() {
            com.thinkup.basead.exoplayer.mn.o.m(this.m != null);
            Iterator<C0466o> it = this.n.iterator();
            while (it.hasNext()) {
                C0466o next = it.next();
                o(next.o, new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.oo0.o.2
                    final /* synthetic */ oo0 o;

                    public AnonymousClass2(oo0 oo0Var) {
                        oo0Var = oo0Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        oo0 oo0Var = oo0Var;
                        o oVar = o.this;
                        oo0Var.m(oVar.o, oVar.m);
                    }
                });
            }
        }

        public final void n(m mVar, n nVar) {
            Iterator<C0466o> it = this.n.iterator();
            while (it.hasNext()) {
                C0466o next = it.next();
                o(next.o, new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.oo0.o.5
                    final /* synthetic */ m m;
                    final /* synthetic */ n n;
                    final /* synthetic */ oo0 o;

                    public AnonymousClass5(oo0 oo0Var, m mVar2, n nVar2) {
                        oo0Var = oo0Var;
                        mVar = mVar2;
                        nVar = nVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        oo0 oo0Var = oo0Var;
                        o oVar = o.this;
                        oo0Var.n(oVar.o, oVar.m, mVar, nVar);
                    }
                });
            }
        }

        @CheckResult
        public final o o(int i, @Nullable o0n.o oVar, long j) {
            return new o(this.n, i, oVar, j);
        }

        private o(CopyOnWriteArrayList<C0466o> copyOnWriteArrayList, int i, @Nullable o0n.o oVar, long j) {
            this.n = copyOnWriteArrayList;
            this.o = i;
            this.m = oVar;
            this.o0 = j;
        }

        public final void o(Handler handler, oo0 oo0Var) {
            com.thinkup.basead.exoplayer.mn.o.o((handler == null || oo0Var == null) ? false : true);
            this.n.add(new C0466o(handler, oo0Var));
        }

        public final void n() {
            com.thinkup.basead.exoplayer.mn.o.m(this.m != null);
            Iterator<C0466o> it = this.n.iterator();
            while (it.hasNext()) {
                C0466o next = it.next();
                o(next.o, new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.oo0.o.7
                    final /* synthetic */ oo0 o;

                    public AnonymousClass7(oo0 oo0Var) {
                        oo0Var = oo0Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        oo0 oo0Var = oo0Var;
                        o oVar = o.this;
                        oo0Var.n(oVar.o, oVar.m);
                    }
                });
            }
        }

        public final void o(oo0 oo0Var) {
            Iterator<C0466o> it = this.n.iterator();
            while (it.hasNext()) {
                C0466o next = it.next();
                if (next.m == oo0Var) {
                    this.n.remove(next);
                }
            }
        }

        public final void m(m mVar, n nVar) {
            Iterator<C0466o> it = this.n.iterator();
            while (it.hasNext()) {
                C0466o next = it.next();
                o(next.o, new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.oo0.o.4
                    final /* synthetic */ m m;
                    final /* synthetic */ n n;
                    final /* synthetic */ oo0 o;

                    public AnonymousClass4(oo0 oo0Var, m mVar2, n nVar2) {
                        oo0Var = oo0Var;
                        mVar = mVar2;
                        nVar = nVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        oo0 oo0Var = oo0Var;
                        o oVar = o.this;
                        oo0Var.m(oVar.o, oVar.m, mVar, nVar);
                    }
                });
            }
        }

        public final void o() {
            com.thinkup.basead.exoplayer.mn.o.m(this.m != null);
            Iterator<C0466o> it = this.n.iterator();
            while (it.hasNext()) {
                C0466o next = it.next();
                o(next.o, new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.oo0.o.1
                    final /* synthetic */ oo0 o;

                    public AnonymousClass1(oo0 oo0Var) {
                        oo0Var = oo0Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        oo0 oo0Var = oo0Var;
                        o oVar = o.this;
                        oo0Var.o(oVar.o, oVar.m);
                    }
                });
            }
        }

        private void m(com.thinkup.basead.exoplayer.mm.mn mnVar, int i, long j, long j2, long j3) {
            m(mnVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3);
        }

        public final void m(com.thinkup.basead.exoplayer.mm.mn mnVar, int i, int i2, @Nullable com.thinkup.basead.exoplayer.no noVar, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            n(new m(mnVar, j3, j4, j5), new n(i, i2, noVar, i3, obj, o(j), o(j2)));
        }

        private void o(com.thinkup.basead.exoplayer.mm.mn mnVar, int i, long j) {
            o(mnVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j);
        }

        public final void o(com.thinkup.basead.exoplayer.mm.mn mnVar, int i, int i2, @Nullable com.thinkup.basead.exoplayer.no noVar, int i3, @Nullable Object obj, long j, long j2, long j3) {
            o(new m(mnVar, j3, 0L, 0L), new n(i, i2, noVar, i3, obj, o(j), o(j2)));
        }

        public final void m(n nVar) {
            Iterator<C0466o> it = this.n.iterator();
            while (it.hasNext()) {
                C0466o next = it.next();
                o(next.o, new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.oo0.o.9
                    final /* synthetic */ n m;
                    final /* synthetic */ oo0 o;

                    public AnonymousClass9(oo0 oo0Var, n nVar2) {
                        oo0Var = oo0Var;
                        nVar = nVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        oo0 oo0Var = oo0Var;
                        o oVar = o.this;
                        oo0Var.m(oVar.o, oVar.m, nVar);
                    }
                });
            }
        }

        public final void o(m mVar, n nVar) {
            Iterator<C0466o> it = this.n.iterator();
            while (it.hasNext()) {
                C0466o next = it.next();
                o(next.o, new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.oo0.o.3
                    final /* synthetic */ m m;
                    final /* synthetic */ n n;
                    final /* synthetic */ oo0 o;

                    public AnonymousClass3(oo0 oo0Var, m mVar2, n nVar2) {
                        oo0Var = oo0Var;
                        mVar = mVar2;
                        nVar = nVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        oo0 oo0Var = oo0Var;
                        o oVar = o.this;
                        oo0Var.o(oVar.o, oVar.m, mVar, nVar);
                    }
                });
            }
        }

        private void o(com.thinkup.basead.exoplayer.mm.mn mnVar, int i, long j, long j2, long j3) {
            o(mnVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j, j2, j3);
        }

        public final void o(com.thinkup.basead.exoplayer.mm.mn mnVar, int i, int i2, @Nullable com.thinkup.basead.exoplayer.no noVar, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
            m(new m(mnVar, j3, j4, j5), new n(i, i2, noVar, i3, obj, o(j), o(j2)));
        }

        public final void o(com.thinkup.basead.exoplayer.mm.mn mnVar, IOException iOException) {
            o(mnVar, 6, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, -1L, 0L, 0L, iOException, true);
        }

        public final void o(com.thinkup.basead.exoplayer.mm.mn mnVar, int i, int i2, @Nullable com.thinkup.basead.exoplayer.no noVar, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
            o(new m(mnVar, j3, j4, j5), new n(i, i2, noVar, i3, obj, o(j), o(j2)), iOException, z);
        }

        public final void o(m mVar, n nVar, IOException iOException, boolean z) {
            Iterator<C0466o> it = this.n.iterator();
            while (it.hasNext()) {
                C0466o next = it.next();
                o(next.o, new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.oo0.o.6
                    final /* synthetic */ m m;
                    final /* synthetic */ n n;
                    final /* synthetic */ oo0 o;
                    final /* synthetic */ IOException o0;
                    final /* synthetic */ boolean oo;

                    public AnonymousClass6(oo0 oo0Var, m mVar2, n nVar2, IOException iOException2, boolean z2) {
                        oo0Var = oo0Var;
                        mVar = mVar2;
                        nVar = nVar2;
                        iOException = iOException2;
                        z = z2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        oo0 oo0Var = oo0Var;
                        o oVar = o.this;
                        oo0Var.o(oVar.o, oVar.m, mVar, nVar, iOException, z);
                    }
                });
            }
        }

        public final void o(int i, long j, long j2) {
            o(new n(1, i, null, 3, null, o(j), o(j2)));
        }

        public final void o(n nVar) {
            Iterator<C0466o> it = this.n.iterator();
            while (it.hasNext()) {
                C0466o next = it.next();
                o(next.o, new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.oo0.o.8
                    final /* synthetic */ n m;
                    final /* synthetic */ oo0 o;

                    public AnonymousClass8(oo0 oo0Var, n nVar2) {
                        oo0Var = oo0Var;
                        nVar = nVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        oo0 oo0Var = oo0Var;
                        o oVar = o.this;
                        oo0Var.o(oVar.o, oVar.m, nVar);
                    }
                });
            }
        }

        public final void o(int i, @Nullable com.thinkup.basead.exoplayer.no noVar, int i2, @Nullable Object obj, long j) {
            m(new n(1, i, noVar, i2, obj, o(j), -9223372036854775807L));
        }

        private long o(long j) {
            long jO = com.thinkup.basead.exoplayer.m.o(j);
            if (jO == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.o0 + jO;
        }

        private static void o(Handler handler, Runnable runnable) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    void m(int i, o0n.o oVar);

    void m(int i, @Nullable o0n.o oVar, m mVar, n nVar);

    void m(int i, @Nullable o0n.o oVar, n nVar);

    void n(int i, o0n.o oVar);

    void n(int i, @Nullable o0n.o oVar, m mVar, n nVar);

    void o(int i, o0n.o oVar);

    void o(int i, @Nullable o0n.o oVar, m mVar, n nVar);

    void o(int i, @Nullable o0n.o oVar, m mVar, n nVar, IOException iOException, boolean z);

    void o(int i, o0n.o oVar, n nVar);
}
