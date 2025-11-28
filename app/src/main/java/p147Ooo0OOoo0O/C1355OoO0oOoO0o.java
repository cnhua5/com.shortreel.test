package p147Ooo0OOoo0O;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import p127OoO0oOoO0o.InterfaceC1248O0oo0O0oo0;
import p127OoO0oOoO0o.OOo0OOo0;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: Ooo0OƗOoo0OઘƗ.OoO0oƋOoO0oǯƋ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1355OoO0oOoO0o implements OOo0OOo0, InterfaceC1248O0oo0O0oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final OOo0OOo0 f4306O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Resources f4307oOOoooOOoo;

    public C1355OoO0oOoO0o(Resources resources, OOo0OOo0 oOo0OOo0) {
        this.f4307oOOoooOOoo = (Resources) AbstractC6160O0OooO0Ooo.m16100O000oO000o(resources);
        this.f4306O000oO000o = (OOo0OOo0) AbstractC6160O0OooO0Ooo.m16100O000oO000o(oOo0OOo0);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static OOo0OOo0 m3617oOoOoOoO(Resources resources, OOo0OOo0 oOo0OOo0) {
        if (oOo0OOo0 == null) {
            return null;
        }
        return new C1355OoO0oOoO0o(resources, oOo0OOo0);
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public int getSize() {
        return this.f4306O000oO000o.getSize();
    }

    @Override // p127OoO0oOoO0o.InterfaceC1248O0oo0O0oo0
    public void initialize() {
        OOo0OOo0 oOo0OOo0 = this.f4306O000oO000o;
        if (oOo0OOo0 instanceof InterfaceC1248O0oo0O0oo0) {
            ((InterfaceC1248O0oo0O0oo0) oOo0OOo0).initialize();
        }
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    /* renamed from: oOooOęoOooOၑę */
    public Class mo3026oOooOoOooO() {
        return BitmapDrawable.class;
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f4307oOOoooOOoo, (Bitmap) this.f4306O000oO000o.get());
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public void recycle() {
        this.f4306O000oO000o.recycle();
    }
}
