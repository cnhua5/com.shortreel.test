package p318ooOoOooOoO;

import java.util.Arrays;
import p318ooOoOooOoO.O00ooO00oo;

/* renamed from: ooOoOȄooOoOͿȄ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6677oOooOoOooO extends O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Iterable f19090oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final byte[] f19091oOooooOooo;

    /* renamed from: ooOoOȄooOoOͿȄ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static final class oOooooOooo extends O00ooO00oo.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public Iterable f19092oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public byte[] f19093oOooooOooo;

        @Override // p318ooOoOooOoO.O00ooO00oo.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public O00ooO00oo.oOooOoOooO mo18985oOoOoOoO(byte[] bArr) {
            this.f19093oOooooOooo = bArr;
            return this;
        }

        @Override // p318ooOoOooOoO.O00ooO00oo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public O00ooO00oo mo18986oOooOoOooO() {
            String str = "";
            if (this.f19092oOooOoOooO == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new C6677oOooOoOooO(this.f19092oOooOoOooO, this.f19093oOooooOooo);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p318ooOoOooOoO.O00ooO00oo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public O00ooO00oo.oOooOoOooO mo18987oOooooOooo(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f19092oOooOoOooO = iterable;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O00ooO00oo) {
            O00ooO00oo o00ooO00oo = (O00ooO00oo) obj;
            if (this.f19090oOooOoOooO.equals(o00ooO00oo.mo18984oOooooOooo())) {
                if (Arrays.equals(this.f19091oOooooOooo, o00ooO00oo instanceof C6677oOooOoOooO ? ((C6677oOooOoOooO) o00ooO00oo).f19091oOooooOooo : o00ooO00oo.mo18983oOoOoOoO())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f19090oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f19091oOooooOooo);
    }

    @Override // p318ooOoOooOoO.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş */
    public byte[] mo18983oOoOoOoO() {
        return this.f19091oOooooOooo;
    }

    @Override // p318ooOoOooOoO.O00ooO00oo
    /* renamed from: oOoooĚoOoooюĚ */
    public Iterable mo18984oOooooOooo() {
        return this.f19090oOooOoOooO;
    }

    public String toString() {
        return "BackendRequest{events=" + this.f19090oOooOoOooO + ", extras=" + Arrays.toString(this.f19091oOooooOooo) + "}";
    }

    public C6677oOooOoOooO(Iterable iterable, byte[] bArr) {
        this.f19090oOooOoOooO = iterable;
        this.f19091oOooooOooo = bArr;
    }
}
