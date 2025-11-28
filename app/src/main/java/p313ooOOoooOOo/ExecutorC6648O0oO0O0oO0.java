package p313ooOOoooOOo;

import java.util.concurrent.Executor;

/* renamed from: ooOOoȂooOOoྔȂ.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class ExecutorC6648O0oO0O0oO0 implements Executor {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Executor f18891oOOoooOOoo;

    /* renamed from: ooOOoȂooOOoྔȂ.O0oO0űO0oO0ƙű$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements Runnable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Runnable f18892oOOoooOOoo;

        public oOooOoOooO(Runnable runnable) {
            this.f18892oOOoooOOoo = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f18892oOOoooOOoo.run();
            } catch (Exception e) {
                p323ooo0oooo0o.oOooOoOooO.m19029oOOoooOOoo("Executor", "Background execution failure.", e);
            }
        }
    }

    public ExecutorC6648O0oO0O0oO0(Executor executor) {
        this.f18891oOOoooOOoo = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f18891oOOoooOOoo.execute(new oOooOoOooO(runnable));
    }
}
