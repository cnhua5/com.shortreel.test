package p223o0oO0o0oO0;

import p223o0oO0o0oO0.oOOoooOOoo;

/* renamed from: o0oO0ʗo0oO0ȩʗ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C6420oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f17496oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public oOOoooOOoo.oOooOoOooO f17497oOooooOooo = oOOoooOOoo.oOooOoOooO.DEFAULT;

    /* renamed from: o0oO0ʗo0oO0ȩʗ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static final class C0693oOooOoOooO implements oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f17498oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final oOOoooOOoo.oOooOoOooO f17499oOooooOooo;

        public C0693oOooOoOooO(int i, oOOoooOOoo.oOooOoOooO oooooooooo) {
            this.f17498oOooOoOooO = i;
            this.f17499oOooooOooo = oooooooooo;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return oOOoooOOoo.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof oOOoooOOoo)) {
                return false;
            }
            oOOoooOOoo oooooooooo = (oOOoooOOoo) obj;
            return this.f17498oOooOoOooO == oooooooooo.tag() && this.f17499oOooooOooo.equals(oooooooooo.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f17498oOooOoOooO) + (this.f17499oOooooOooo.hashCode() ^ 2041407134);
        }

        @Override // p223o0oO0o0oO0.oOOoooOOoo
        public oOOoooOOoo.oOooOoOooO intEncoding() {
            return this.f17499oOooooOooo;
        }

        @Override // p223o0oO0o0oO0.oOOoooOOoo
        public int tag() {
            return this.f17498oOooOoOooO;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f17498oOooOoOooO + "intEncoding=" + this.f17499oOooooOooo + ')';
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C6420oOooOoOooO m17284oOooooOooo() {
        return new C6420oOooOoOooO();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public C6420oOooOoOooO m17285oOoOoOoO(int i) {
        this.f17496oOooOoOooO = i;
        return this;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public oOOoooOOoo m17286oOooOoOooO() {
        return new C0693oOooOoOooO(this.f17496oOooOoOooO, this.f17497oOooooOooo);
    }
}
