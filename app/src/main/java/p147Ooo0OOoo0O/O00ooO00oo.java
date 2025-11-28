package p147Ooo0OOoo0O;

import android.graphics.Bitmap;
import p126OoO0OOoO0O.oOOoooOOoo;
import p127OoO0oOoO0o.InterfaceC1248O0oo0O0oo0;
import p127OoO0oOoO0o.OOo0OOo0;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: Ooo0OƗOoo0OઘƗ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public class O00ooO00oo implements OOo0OOo0, InterfaceC1248O0oo0O0oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOOoooOOoo f4250O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Bitmap f4251oOOoooOOoo;

    public O00ooO00oo(Bitmap bitmap, oOOoooOOoo oooooooooo) {
        this.f4251oOOoooOOoo = (Bitmap) AbstractC6160O0OooO0Ooo.m16101O00ooO00oo(bitmap, "Bitmap must not be null");
        this.f4250O000oO000o = (oOOoooOOoo) AbstractC6160O0OooO0Ooo.m16101O00ooO00oo(oooooooooo, "BitmapPool must not be null");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static O00ooO00oo m3534oOoOoOoO(Bitmap bitmap, oOOoooOOoo oooooooooo) {
        if (bitmap == null) {
            return null;
        }
        return new O00ooO00oo(bitmap, oooooooooo);
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public int getSize() {
        return O0o00O0o00.m16109O0OOoO0OOo(this.f4251oOOoooOOoo);
    }

    @Override // p127OoO0oOoO0o.InterfaceC1248O0oo0O0oo0
    public void initialize() {
        this.f4251oOOoooOOoo.prepareToDraw();
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    /* renamed from: oOooOęoOooOၑę */
    public Class mo3026oOooOoOooO() {
        return Bitmap.class;
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f4251oOOoooOOoo;
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public void recycle() {
        this.f4250O000oO000o.mo2833oOoOoOoO(this.f4251oOOoooOOoo);
    }
}
