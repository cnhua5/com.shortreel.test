package p186o00o0o00o0;

/* renamed from: o00o0Ʃo00o0శƩ.oOo00ǦoOo00ႎǦ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6287oOo00oOo00 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public volatile Object f16791oOooOoOooO;

    /* renamed from: oOooOęoOooOၑę */
    public abstract Object mo16373oOooOoOooO(Object... objArr);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Object m16602oOooooOooo(Object... objArr) {
        if (this.f16791oOooOoOooO == null) {
            synchronized (this) {
                try {
                    if (this.f16791oOooOoOooO == null) {
                        this.f16791oOooOoOooO = mo16373oOooOoOooO(objArr);
                    }
                } finally {
                }
            }
        }
        return this.f16791oOooOoOooO;
    }
}
