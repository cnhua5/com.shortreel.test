package p138OoOooOoOoo;

import android.content.Context;
import android.net.Uri;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p128OoO0OoO0.AbstractC1257oOooooOooo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;
import p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO;
import p137OoOoOOoOoO.O0ooO0oo;
import p147Ooo0OOoo0O.C1361Ooo0oOoo0o;
import p182o00Oo00O.C6167oOooooOooo;

/* renamed from: OoOooƔOoOooғƔ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOoOoOoO implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f4010oOooOoOooO;

    /* renamed from: OoOooƔOoOooғƔ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements InterfaceC1289O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f4011oOooOoOooO;

        public oOooOoOooO(Context context) {
            this.f4011oOooOoOooO = context;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new oOoOoOoO(this.f4011oOooOoOooO);
        }
    }

    public oOoOoOoO(Context context) {
        this.f4010oOooOoOooO = context.getApplicationContext();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean m3354O000oO000o(O0OOoO0OOo o0OOoO0OOo) {
        Long l = (Long) o0OOoO0OOo.m2631oOoOoOoO(C1361Ooo0oOoo0o.f4333oOOoooOOoo);
        return l != null && l.longValue() == -1;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo3244oOooooOooo(Uri uri) {
        return AbstractC1257oOooooOooo.m3073O000oO000o(uri);
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(Uri uri, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        if (AbstractC1257oOooooOooo.m3074O00ooO00oo(i, i2) && m3354O000oO000o(o0OOoO0OOo)) {
            return new InterfaceC1288O0oO0O0oO0.oOooOoOooO(new C6167oOooooOooo(uri), p128OoO0OoO0.oOoOoOoO.m3064O00ooO00oo(this.f4010oOooOoOooO, uri));
        }
        return null;
    }
}
