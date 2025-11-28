package p138OoOooOoOoo;

import android.content.Context;
import android.net.Uri;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p128OoO0OoO0.AbstractC1257oOooooOooo;
import p128OoO0OoO0.oOoOoOoO;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;
import p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO;
import p137OoOoOOoOoO.O0ooO0oo;
import p182o00Oo00O.C6167oOooooOooo;

/* renamed from: OoOooƔOoOooғƔ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1309oOooooOooo implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f4015oOooOoOooO;

    /* renamed from: OoOooƔOoOooғƔ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements InterfaceC1289O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f4016oOooOoOooO;

        public oOooOoOooO(Context context) {
            this.f4016oOooOoOooO = context;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new C1309oOooooOooo(this.f4016oOooOoOooO);
        }
    }

    public C1309oOooooOooo(Context context) {
        this.f4015oOooOoOooO = context.getApplicationContext();
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo3244oOooooOooo(Uri uri) {
        return AbstractC1257oOooooOooo.m3080oOooooOooo(uri);
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(Uri uri, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        if (AbstractC1257oOooooOooo.m3074O00ooO00oo(i, i2)) {
            return new InterfaceC1288O0oO0O0oO0.oOooOoOooO(new C6167oOooooOooo(uri), oOoOoOoO.m3063O000oO000o(this.f4015oOooOoOooO, uri));
        }
        return null;
    }
}
