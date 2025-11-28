package p215o0o0Oo0o0O;

/* renamed from: o0o0Oƾo0o0Oĉƾ.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6391O0o0oO0o0o {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m17035oOoOoOoO(Throwable th) throws Throwable {
        m17037oOooooOooo(th, Error.class);
        m17037oOooooOooo(th, RuntimeException.class);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static RuntimeException m17036oOooOoOooO(Throwable th) throws Throwable {
        m17035oOoOoOoO((Throwable) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(th));
        throw new RuntimeException(th);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m17037oOooooOooo(Throwable th, Class cls) throws Throwable {
        if (th != null && cls.isInstance(th)) {
            throw ((Throwable) cls.cast(th));
        }
    }
}
