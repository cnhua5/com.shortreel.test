package p149Ooo0Ooo0;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* renamed from: Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class Oo0o0Oo0o0 implements Executor {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final Logger f4386O0Oo0O0Oo0 = Logger.getLogger(Oo0o0Oo0o0.class.getName());

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Deque f4387O000oO000o = new ArrayDeque();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public oOoOoOoO f4388O00ooO00oo = oOoOoOoO.IDLE;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long f4389O0O0oO0O0o = 0;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final RunnableC1380oOooooOooo f4390O0OOoO0OOo = new RunnableC1380oOooooOooo(this, null);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Executor f4391oOOoooOOoo;

    /* renamed from: Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public enum oOoOoOoO {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    /* renamed from: Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Runnable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ Runnable f4398oOOoooOOoo;

        public oOooOoOooO(Runnable runnable) {
            this.f4398oOOoooOOoo = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4398oOOoooOOoo.run();
        }

        public String toString() {
            return this.f4398oOOoooOOoo.toString();
        }
    }

    /* renamed from: Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC1380oOooooOooo implements Runnable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public Runnable f4400oOOoooOOoo;

        public RunnableC1380oOooooOooo() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
            r2 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
        
            r8.f4400oOOoooOOoo.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
        
            p149Ooo0Ooo0.Oo0o0Oo0o0.f4386O0Oo0O0Oo0.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.f4400oOOoooOOoo, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
        
            r8.f4400oOOoooOOoo = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        /* JADX WARN: Removed duplicated region for block: B:46:0x003d A[SYNTHETIC] */
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m3706oOooOoOooO() {
            /*
                r8 = this;
                r0 = 0
                r1 = r0
            L2:
                Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ r2 = p149Ooo0Ooo0.Oo0o0Oo0o0.this     // Catch: java.lang.Throwable -> L58
                java.util.Deque r2 = p149Ooo0Ooo0.Oo0o0Oo0o0.m3703oOooOoOooO(r2)     // Catch: java.lang.Throwable -> L58
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L2d
                Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ r0 = p149Ooo0Ooo0.Oo0o0Oo0o0.this     // Catch: java.lang.Throwable -> L20
                Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş r0 = p149Ooo0Ooo0.Oo0o0Oo0o0.m3704oOooooOooo(r0)     // Catch: java.lang.Throwable -> L20
                Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş r3 = p149Ooo0Ooo0.Oo0o0Oo0o0.oOoOoOoO.RUNNING     // Catch: java.lang.Throwable -> L20
                if (r0 != r3) goto L22
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                if (r1 == 0) goto L48
            L18:
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
                goto L48
            L20:
                r0 = move-exception
                goto L7d
            L22:
                Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ r0 = p149Ooo0Ooo0.Oo0o0Oo0o0.this     // Catch: java.lang.Throwable -> L20
                p149Ooo0Ooo0.Oo0o0Oo0o0.m3701oOOoooOOoo(r0)     // Catch: java.lang.Throwable -> L20
                Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ r0 = p149Ooo0Ooo0.Oo0o0Oo0o0.this     // Catch: java.lang.Throwable -> L20
                p149Ooo0Ooo0.Oo0o0Oo0o0.m3702oOoOoOoO(r0, r3)     // Catch: java.lang.Throwable -> L20
                r0 = 1
            L2d:
                Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ r3 = p149Ooo0Ooo0.Oo0o0Oo0o0.this     // Catch: java.lang.Throwable -> L20
                java.util.Deque r3 = p149Ooo0Ooo0.Oo0o0Oo0o0.m3703oOooOoOooO(r3)     // Catch: java.lang.Throwable -> L20
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L20
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L20
                r8.f4400oOOoooOOoo = r3     // Catch: java.lang.Throwable -> L20
                if (r3 != 0) goto L49
                Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ r0 = p149Ooo0Ooo0.Oo0o0Oo0o0.this     // Catch: java.lang.Throwable -> L20
                Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş r3 = p149Ooo0Ooo0.Oo0o0Oo0o0.oOoOoOoO.IDLE     // Catch: java.lang.Throwable -> L20
                p149Ooo0Ooo0.Oo0o0Oo0o0.m3702oOoOoOoO(r0, r3)     // Catch: java.lang.Throwable -> L20
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                if (r1 == 0) goto L48
                goto L18
            L48:
                return
            L49:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L58
                r1 = r1 | r2
                r2 = 0
                java.lang.Runnable r3 = r8.f4400oOOoooOOoo     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
                r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            L55:
                r8.f4400oOOoooOOoo = r2     // Catch: java.lang.Throwable -> L58
                goto L2
            L58:
                r0 = move-exception
                goto L7f
            L5a:
                r0 = move-exception
                goto L7a
            L5c:
                r3 = move-exception
                java.util.logging.Logger r4 = p149Ooo0Ooo0.Oo0o0Oo0o0.m3700O000oO000o()     // Catch: java.lang.Throwable -> L5a
                java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
                r6.<init>()     // Catch: java.lang.Throwable -> L5a
                java.lang.String r7 = "Exception while executing runnable "
                r6.append(r7)     // Catch: java.lang.Throwable -> L5a
                java.lang.Runnable r7 = r8.f4400oOOoooOOoo     // Catch: java.lang.Throwable -> L5a
                r6.append(r7)     // Catch: java.lang.Throwable -> L5a
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
                r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
                goto L55
            L7a:
                r8.f4400oOOoooOOoo = r2     // Catch: java.lang.Throwable -> L58
                throw r0     // Catch: java.lang.Throwable -> L58
            L7d:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                throw r0     // Catch: java.lang.Throwable -> L58
            L7f:
                if (r1 == 0) goto L88
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r1.interrupt()
            L88:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p149Ooo0Ooo0.Oo0o0Oo0o0.RunnableC1380oOooooOooo.m3706oOooOoOooO():void");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m3706oOooOoOooO();
            } catch (Error e) {
                synchronized (Oo0o0Oo0o0.this.f4387O000oO000o) {
                    Oo0o0Oo0o0.this.f4388O00ooO00oo = oOoOoOoO.IDLE;
                    throw e;
                }
            }
        }

        public String toString() {
            Runnable runnable = this.f4400oOOoooOOoo;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + Oo0o0Oo0o0.this.f4388O00ooO00oo + "}";
        }

        public /* synthetic */ RunnableC1380oOooooOooo(Oo0o0Oo0o0 oo0o0Oo0o0, oOooOoOooO oooooooooo) {
            this();
        }
    }

    public Oo0o0Oo0o0(Executor executor) {
        this.f4391oOOoooOOoo = (Executor) Preconditions.checkNotNull(executor);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ long m3701oOOoooOOoo(Oo0o0Oo0o0 oo0o0Oo0o0) {
        long j = oo0o0Oo0o0.f4389O0O0oO0O0o;
        oo0o0Oo0o0.f4389O0O0oO0O0o = 1 + j;
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void execute(java.lang.Runnable r8) {
        /*
            r7 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)
            java.util.Deque r0 = r7.f4387O000oO000o
            monitor-enter(r0)
            Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş r1 = r7.f4388O00ooO00oo     // Catch: java.lang.Throwable -> L6d
            Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş r2 = p149Ooo0Ooo0.Oo0o0Oo0o0.oOoOoOoO.RUNNING     // Catch: java.lang.Throwable -> L6d
            if (r1 == r2) goto L6f
            Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş r2 = p149Ooo0Ooo0.Oo0o0Oo0o0.oOoOoOoO.QUEUED     // Catch: java.lang.Throwable -> L6d
            if (r1 != r2) goto L11
            goto L6f
        L11:
            long r3 = r7.f4389O0O0oO0O0o     // Catch: java.lang.Throwable -> L6d
            Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOooOęoOooOၑę r1 = new Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOooOęoOooOၑę     // Catch: java.lang.Throwable -> L6d
            r1.<init>(r8)     // Catch: java.lang.Throwable -> L6d
            java.util.Deque r8 = r7.f4387O000oO000o     // Catch: java.lang.Throwable -> L6d
            r8.add(r1)     // Catch: java.lang.Throwable -> L6d
            Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş r8 = p149Ooo0Ooo0.Oo0o0Oo0o0.oOoOoOoO.QUEUING     // Catch: java.lang.Throwable -> L6d
            r7.f4388O00ooO00oo = r8     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6d
            java.util.concurrent.Executor r0 = r7.f4391oOOoooOOoo     // Catch: java.lang.Error -> L44 java.lang.RuntimeException -> L46
            Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoooĚoOoooюĚ r5 = r7.f4390O0OOoO0OOo     // Catch: java.lang.Error -> L44 java.lang.RuntimeException -> L46
            r0.execute(r5)     // Catch: java.lang.Error -> L44 java.lang.RuntimeException -> L46
            Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş r0 = r7.f4388O00ooO00oo
            if (r0 == r8) goto L2e
            return
        L2e:
            java.util.Deque r0 = r7.f4387O000oO000o
            monitor-enter(r0)
            long r5 = r7.f4389O0O0oO0O0o     // Catch: java.lang.Throwable -> L3e
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L40
            Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş r1 = r7.f4388O00ooO00oo     // Catch: java.lang.Throwable -> L3e
            if (r1 != r8) goto L40
            r7.f4388O00ooO00oo = r2     // Catch: java.lang.Throwable -> L3e
            goto L40
        L3e:
            r8 = move-exception
            goto L42
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            return
        L42:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            throw r8
        L44:
            r8 = move-exception
            goto L47
        L46:
            r8 = move-exception
        L47:
            java.util.Deque r2 = r7.f4387O000oO000o
            monitor-enter(r2)
            Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş r0 = r7.f4388O00ooO00oo     // Catch: java.lang.Throwable -> L55
            Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş r3 = p149Ooo0Ooo0.Oo0o0Oo0o0.oOoOoOoO.IDLE     // Catch: java.lang.Throwable -> L55
            if (r0 == r3) goto L57
            Ooo0ɬOoo0ଏɬ.Oo0o0ƄOo0o0కƄ$oOoOŞoOoO๓Ş r3 = p149Ooo0Ooo0.Oo0o0Oo0o0.oOoOoOoO.QUEUING     // Catch: java.lang.Throwable -> L55
            if (r0 != r3) goto L61
            goto L57
        L55:
            r8 = move-exception
            goto L6b
        L57:
            java.util.Deque r0 = r7.f4387O000oO000o     // Catch: java.lang.Throwable -> L55
            boolean r0 = r0.removeLastOccurrence(r1)     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L61
            r0 = 1
            goto L62
        L61:
            r0 = 0
        L62:
            boolean r1 = r8 instanceof java.util.concurrent.RejectedExecutionException     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L6a
            if (r0 != 0) goto L6a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L55
            return
        L6a:
            throw r8     // Catch: java.lang.Throwable -> L55
        L6b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L55
            throw r8
        L6d:
            r8 = move-exception
            goto L76
        L6f:
            java.util.Deque r1 = r7.f4387O000oO000o     // Catch: java.lang.Throwable -> L6d
            r1.add(r8)     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6d
            return
        L76:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6d
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p149Ooo0Ooo0.Oo0o0Oo0o0.execute(java.lang.Runnable):void");
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f4391oOOoooOOoo + "}";
    }
}
