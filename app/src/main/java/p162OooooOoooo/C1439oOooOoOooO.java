package p162OooooOoooo;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p127OoO0oOoO0o.OOo0OOo0;
import p148Ooo0oOoo0o.C1368oOooooOooo;

/* renamed from: OooooƞOooooלƞ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1439oOooOoOooO implements O000oO000o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Bitmap.CompressFormat f4696oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f4697oOooooOooo;

    public C1439oOooOoOooO() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // p162OooooOoooo.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public OOo0OOo0 mo4072oOooOoOooO(OOo0OOo0 oOo0OOo0, O0OOoO0OOo o0OOoO0OOo) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) oOo0OOo0.get()).compress(this.f4696oOooOoOooO, this.f4697oOooooOooo, byteArrayOutputStream);
        oOo0OOo0.recycle();
        return new C1368oOooooOooo(byteArrayOutputStream.toByteArray());
    }

    public C1439oOooOoOooO(Bitmap.CompressFormat compressFormat, int i) {
        this.f4696oOooOoOooO = compressFormat;
        this.f4697oOooooOooo = i;
    }
}
