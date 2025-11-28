package p312ooOOOooOOO;

import java.util.Arrays;
import p312ooOOOooOOO.AbstractC6634O0oo0O0oo0;

/* renamed from: ooOOOȁooOOOԚȁ.O0O0oŦO0O0oࢼŦ */
/* loaded from: classes4.dex */
public final class O0O0oO0O0o extends AbstractC6634O0oo0O0oo0 {

    /* renamed from: oOooOęoOooOၑę */
    public final byte[] f18693oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final byte[] f18694oOooooOooo;

    /* renamed from: ooOOOȁooOOOԚȁ.O0O0oŦO0O0oࢼŦ$oOoooĚoOoooюĚ */
    public static final class C6620oOooooOooo extends AbstractC6634O0oo0O0oo0.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public byte[] f18695oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public byte[] f18696oOooooOooo;

        @Override // p312ooOOOooOOO.AbstractC6634O0oo0O0oo0.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public AbstractC6634O0oo0O0oo0.oOooOoOooO mo18673oOoOoOoO(byte[] bArr) {
            this.f18696oOooooOooo = bArr;
            return this;
        }

        @Override // p312ooOOOooOOO.AbstractC6634O0oo0O0oo0.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public AbstractC6634O0oo0O0oo0 mo18674oOooOoOooO() {
            return new O0O0oO0O0o(this.f18695oOooOoOooO, this.f18696oOooooOooo);
        }

        @Override // p312ooOOOooOOO.AbstractC6634O0oo0O0oo0.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public AbstractC6634O0oo0O0oo0.oOooOoOooO mo18675oOooooOooo(byte[] bArr) {
            this.f18695oOooOoOooO = bArr;
            return this;
        }
    }

    public /* synthetic */ O0O0oO0O0o(byte[] bArr, byte[] bArr2, oOooOoOooO oooooooooo) {
        this(bArr, bArr2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6634O0oo0O0oo0) {
            AbstractC6634O0oo0O0oo0 abstractC6634O0oo0O0oo0 = (AbstractC6634O0oo0O0oo0) obj;
            boolean z = abstractC6634O0oo0O0oo0 instanceof O0O0oO0O0o;
            if (Arrays.equals(this.f18693oOooOoOooO, z ? ((O0O0oO0O0o) abstractC6634O0oo0O0oo0).f18693oOooOoOooO : abstractC6634O0oo0O0oo0.mo18672oOooooOooo())) {
                if (Arrays.equals(this.f18694oOooooOooo, z ? ((O0O0oO0O0o) abstractC6634O0oo0O0oo0).f18694oOooooOooo : abstractC6634O0oo0O0oo0.mo18671oOoOoOoO())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f18693oOooOoOooO) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f18694oOooooOooo);
    }

    @Override // p312ooOOOooOOO.AbstractC6634O0oo0O0oo0
    /* renamed from: oOoOŞoOoO๓Ş */
    public byte[] mo18671oOoOoOoO() {
        return this.f18694oOooooOooo;
    }

    @Override // p312ooOOOooOOO.AbstractC6634O0oo0O0oo0
    /* renamed from: oOoooĚoOoooюĚ */
    public byte[] mo18672oOooooOooo() {
        return this.f18693oOooOoOooO;
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f18693oOooOoOooO) + ", encryptedBlob=" + Arrays.toString(this.f18694oOooooOooo) + "}";
    }

    public O0O0oO0O0o(byte[] bArr, byte[] bArr2) {
        this.f18693oOooOoOooO = bArr;
        this.f18694oOooooOooo = bArr2;
    }
}
