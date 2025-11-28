package p180o00OOo00OO;

import java.util.concurrent.Executor;

/* renamed from: o00OOƧo00OOਹƧ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class oOOoooOOoo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Executor f16204oOooOoOooO = new oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Executor f16205oOooooOooo = new ExecutorC6161oOooooOooo();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Executor f16203oOoOoOoO = new oOoOoOoO();

    /* renamed from: o00OOƧo00OOਹƧ.oOOooşoOOooವş$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* renamed from: o00OOƧo00OOਹƧ.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            O0o00O0o00.m16124Oo00oOo00o(runnable);
        }
    }

    /* renamed from: o00OOƧo00OOਹƧ.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class ExecutorC6161oOooooOooo implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            O0o00O0o00.m16123OOoOOOoO(runnable);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Executor m16131oOooOoOooO() {
        return f16203oOoOoOoO;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Executor m16132oOooooOooo() {
        return f16204oOooOoOooO;
    }
}
