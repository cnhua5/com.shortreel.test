package p147Ooo0OOoo0O;

import android.graphics.Bitmap;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p127OoO0oOoO0o.OOo0OOo0;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: Ooo0OƗOoo0OઘƗ.Ooo0OƗOoo0OઘƗ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1360Ooo0OOoo0O implements InterfaceC1193O0OooO0Ooo {
    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo2634oOooooOooo(Bitmap bitmap, O0OOoO0OOo o0OOoO0OOo) {
        return true;
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public OOo0OOo0 mo2633oOooOoOooO(Bitmap bitmap, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        return new oOooOoOooO(bitmap);
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo0OƗOoo0OઘƗ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements OOo0OOo0 {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Bitmap f4329oOOoooOOoo;

        public oOooOoOooO(Bitmap bitmap) {
            this.f4329oOOoooOOoo = bitmap;
        }

        @Override // p127OoO0oOoO0o.OOo0OOo0
        public int getSize() {
            return O0o00O0o00.m16109O0OOoO0OOo(this.f4329oOOoooOOoo);
        }

        @Override // p127OoO0oOoO0o.OOo0OOo0
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3026oOooOoOooO() {
            return Bitmap.class;
        }

        @Override // p127OoO0oOoO0o.OOo0OOo0
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f4329oOOoooOOoo;
        }

        @Override // p127OoO0oOoO0o.OOo0OOo0
        public void recycle() {
        }
    }
}
