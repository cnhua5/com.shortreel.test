package p333oooooooo;

import java.util.Arrays;
import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: ooooɶooooΧɶ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O0O0oO0O0o extends AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f19410oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final byte[] f19411oOooooOooo;

    /* renamed from: ooooɶooooΧɶ.O0O0oŦO0O0oࢼŦ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6747oOooooOooo extends AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f19412oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public byte[] f19413oOooooOooo;

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo.oOooOoOooO mo19363oOoOoOoO(String str) {
            if (str == null) {
                throw new NullPointerException("Null filename");
            }
            this.f19412oOooOoOooO = str;
            return this;
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo mo19364oOooOoOooO() {
            byte[] bArr;
            String str = this.f19412oOooOoOooO;
            if (str != null && (bArr = this.f19413oOooooOooo) != null) {
                return new O0O0oO0O0o(str, bArr);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f19412oOooOoOooO == null) {
                sb.append(" filename");
            }
            if (this.f19413oOooooOooo == null) {
                sb.append(" contents");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo.oOooOoOooO mo19365oOooooOooo(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("Null contents");
            }
            this.f19413oOooooOooo = bArr;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo) {
            AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo abstractC6786oOooooOooo = (AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo) obj;
            if (this.f19410oOooOoOooO.equals(abstractC6786oOooooOooo.mo19361oOoOoOoO())) {
                if (Arrays.equals(this.f19411oOooooOooo, abstractC6786oOooooOooo instanceof O0O0oO0O0o ? ((O0O0oO0O0o) abstractC6786oOooooOooo).f19411oOooooOooo : abstractC6786oOooooOooo.mo19362oOooooOooo())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f19410oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f19411oOooooOooo);
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String mo19361oOoOoOoO() {
        return this.f19410oOooOoOooO;
    }

    @Override // p333oooooooo.AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public byte[] mo19362oOooooOooo() {
        return this.f19411oOooooOooo;
    }

    public String toString() {
        return "File{filename=" + this.f19410oOooOoOooO + ", contents=" + Arrays.toString(this.f19411oOooooOooo) + "}";
    }

    public O0O0oO0O0o(String str, byte[] bArr) {
        this.f19410oOooOoOooO = str;
        this.f19411oOooooOooo = bArr;
    }
}
