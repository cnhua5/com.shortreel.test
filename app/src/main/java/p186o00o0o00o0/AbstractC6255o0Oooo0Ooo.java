package p186o00o0o00o0;

/* renamed from: o00o0Ʃo00o0శƩ.o0Oooƻo0OooԹƻ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6255o0Oooo0Ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public volatile Object f16714oOooOoOooO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public abstract Object mo16545oOooOoOooO(Object... objArr);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Object m16546oOooooOooo(Object... objArr) {
        if (this.f16714oOooOoOooO == null) {
            synchronized (this) {
                try {
                    if (this.f16714oOooOoOooO == null) {
                        this.f16714oOooOoOooO = mo16545oOooOoOooO(objArr);
                    }
                } finally {
                }
            }
        }
        return this.f16714oOooOoOooO;
    }
}
