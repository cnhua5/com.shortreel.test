package p147Ooo0OOoo0O;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p118Oo0oOOo0oO.O000oO000o;
import p126OoO0OOoO0O.oOOoooOOoo;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: Ooo0OƗOoo0OઘƗ.OoOoOƓOoOoOಢƓ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class OoOoOOoOoO extends O0O0oO0O0o {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final byte[] f4315oOoOoOoO = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(O000oO000o.f3205oOooOoOooO);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f4316oOooooOooo;

    public OoOoOOoOoO(int i) {
        AbstractC6160O0OooO0Ooo.m16105oOooooOooo(i > 0, "roundingRadius must be greater than 0.");
        this.f4316oOooooOooo = i;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public boolean equals(Object obj) {
        return (obj instanceof OoOoOOoOoO) && this.f4316oOooooOooo == ((OoOoOOoOoO) obj).f4316oOooooOooo;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public int hashCode() {
        return O0o00O0o00.m16116O0oOOO0oOO(-569625254, O0o00O0o00.m16115O0oO0O0oO0(this.f4316oOooooOooo));
    }

    @Override // p147Ooo0OOoo0O.O0O0oO0O0o
    /* renamed from: oOoOŞoOoO๓Ş */
    public Bitmap mo3536oOoOoOoO(oOOoooOOoo oooooooooo, Bitmap bitmap, int i, int i2) {
        return Ooo00Ooo00.m3637O0oO0O0oO0(oooooooooo, bitmap, this.f4316oOooooOooo);
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public void mo2618oOooOoOooO(MessageDigest messageDigest) {
        messageDigest.update(f4315oOoOoOoO);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f4316oOooooOooo).array());
    }
}
