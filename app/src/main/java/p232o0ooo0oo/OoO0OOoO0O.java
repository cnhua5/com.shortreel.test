package p232o0ooo0oo;

import com.ss.texturerender.TextureRenderKeys;

/* renamed from: o0ooɜo0ooșɜ.OoO0OƌOoO0Oҏƌ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class OoO0OOoO0O {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f17658oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f17659oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final OoO0OOoO0O f17657oOoOoOoO = new OoO0OOoO0O(-1, -1);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final OoO0OOoO0O f17656oOOoooOOoo = new OoO0OOoO0O(0, 0);

    public OoO0OOoO0O(int i, int i2) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.f17658oOooOoOooO = i;
        this.f17659oOooooOooo = i2;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof OoO0OOoO0O) {
            OoO0OOoO0O ooO0OOoO0O = (OoO0OOoO0O) obj;
            if (this.f17658oOooOoOooO == ooO0OOoO0O.f17658oOooOoOooO && this.f17659oOooooOooo == ooO0OOoO0O.f17659oOooooOooo) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.f17659oOooooOooo;
        int i2 = this.f17658oOooOoOooO;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int m17535oOooOoOooO() {
        return this.f17659oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m17536oOooooOooo() {
        return this.f17658oOooOoOooO;
    }

    public String toString() {
        return this.f17658oOooOoOooO + TextureRenderKeys.KEY_IS_X + this.f17659oOooooOooo;
    }
}
