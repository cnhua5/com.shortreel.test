package p181o00Ooo00Oo;

/* renamed from: o00Ooƨo00Oo٨ƨ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class oOoOoOoO {

    /* renamed from: o00Ooƨo00Oo٨ƨ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C6164oOooooOooo extends oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public volatile boolean f16217oOooOoOooO;

        public C6164oOooooOooo() {
            super();
        }

        @Override // p181o00Ooo00Oo.oOoOoOoO
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo16146oOoOoOoO() {
            if (this.f16217oOooOoOooO) {
                throw new IllegalStateException("Already released");
            }
        }

        @Override // p181o00Ooo00Oo.oOoOoOoO
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo16147oOooooOooo(boolean z) {
            this.f16217oOooOoOooO = z;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOoOoOoO m16145oOooOoOooO() {
        return new C6164oOooooOooo();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public abstract void mo16146oOoOoOoO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public abstract void mo16147oOooooOooo(boolean z);

    public oOoOoOoO() {
    }
}
