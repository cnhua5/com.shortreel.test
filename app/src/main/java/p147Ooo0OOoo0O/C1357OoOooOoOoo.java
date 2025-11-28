package p147Ooo0OOoo0O;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p126OoO0OOoO0O.oOOoooOOoo;
import p127OoO0oOoO0o.OOo0OOo0;
import p147Ooo0OOoo0O.O0ooO0oo;
import p180o00OOo00OO.oOoOoOoO;

/* renamed from: Ooo0OƗOoo0OઘƗ.OoOooƔOoOooғƔ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1357OoOooOoOoo implements InterfaceC1193O0OooO0Ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O0ooO0oo f4317oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC1233oOooooOooo f4318oOooooOooo;

    /* renamed from: Ooo0OƗOoo0OઘƗ.OoOooƔOoOooғƔ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements O0ooO0oo.InterfaceC1349oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final OoOO0OoOO0 f4319oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final oOoOoOoO f4320oOooooOooo;

        public oOooOoOooO(OoOO0OoOO0 ooOO0OoOO0, oOoOoOoO oooooooo) {
            this.f4319oOooOoOooO = ooOO0OoOO0;
            this.f4320oOooooOooo = oooooooo;
        }

        @Override // p147Ooo0OOoo0O.O0ooO0oo.InterfaceC1349oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public void mo3577oOooOoOooO() {
            this.f4319oOooOoOooO.m3622oOOoooOOoo();
        }

        @Override // p147Ooo0OOoo0O.O0ooO0oo.InterfaceC1349oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo3578oOooooOooo(oOOoooOOoo oooooooooo, Bitmap bitmap) throws IOException {
            IOException iOExceptionM16135oOooooOooo = this.f4320oOooooOooo.m16135oOooooOooo();
            if (iOExceptionM16135oOooooOooo != null) {
                if (bitmap == null) {
                    throw iOExceptionM16135oOooooOooo;
                }
                oooooooooo.mo2833oOoOoOoO(bitmap);
                throw iOExceptionM16135oOooooOooo;
            }
        }
    }

    public C1357OoOooOoOoo(O0ooO0oo o0ooO0oo, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        this.f4317oOooOoOooO = o0ooO0oo;
        this.f4318oOooooOooo = interfaceC1233oOooooOooo;
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo2634oOooooOooo(InputStream inputStream, O0OOoO0OOo o0OOoO0OOo) {
        return this.f4317oOooOoOooO.m3572O0oOoO0oOo(inputStream);
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public OOo0OOo0 mo2633oOooOoOooO(InputStream inputStream, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        boolean z;
        OoOO0OoOO0 ooOO0OoOO0;
        if (inputStream instanceof OoOO0OoOO0) {
            ooOO0OoOO0 = (OoOO0OoOO0) inputStream;
            z = false;
        } else {
            z = true;
            ooOO0OoOO0 = new OoOO0OoOO0(inputStream, this.f4318oOooooOooo);
        }
        oOoOoOoO ooooooooM16133oOOoooOOoo = oOoOoOoO.m16133oOOoooOOoo(ooOO0OoOO0);
        try {
            OOo0OOo0 oOo0OOo0M3568O00ooO00oo = this.f4317oOooOoOooO.m3568O00ooO00oo(new p180o00OOo00OO.O0OOoO0OOo(ooooooooM16133oOOoooOOoo), i, i2, o0OOoO0OOo, new oOooOoOooO(ooOO0OoOO0, ooooooooM16133oOOoooOOoo));
            ooooooooM16133oOOoooOOoo.release();
            if (z) {
                ooOO0OoOO0.release();
            }
            return oOo0OOo0M3568O00ooO00oo;
        } finally {
        }
    }
}
