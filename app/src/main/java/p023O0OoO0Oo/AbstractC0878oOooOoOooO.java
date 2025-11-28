package p023O0OoO0Oo;

import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.unity3d.scar.adapter.common.oOOoooOOoo;
import p006O00o0O00o0.InterfaceC0849oOooooOooo;
import p006O00o0O00o0.oOoOoOoO;
import p037O0oOO0oO.oOooOoOooO;

/* renamed from: O0OoͨO0Oo࣐ͨ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC0878oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public AbstractC0879oOooooOooo f313O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public oOOoooOOoo f314O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOooOoOooO f315oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public oOoOoOoO f316oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Object f317oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Context f318oOooooOooo;

    public AbstractC0878oOooOoOooO(Context context, oOoOoOoO oooooooo, oOooOoOooO oooooooooo, oOOoooOOoo oooooooooo2) {
        this.f318oOooooOooo = context;
        this.f316oOoOoOoO = oooooooo;
        this.f315oOOoooOOoo = oooooooooo;
        this.f314O00ooO00oo = oooooooooo2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m207oOoOoOoO(Object obj) {
        this.f317oOooOoOooO = obj;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m208oOooOoOooO(InterfaceC0849oOooooOooo interfaceC0849oOooooOooo) {
        AdRequest adRequestM696oOooooOooo = this.f315oOOoooOOoo.m696oOooooOooo(this.f316oOoOoOoO.m61oOooOoOooO());
        if (interfaceC0849oOooooOooo != null) {
            this.f313O000oO000o.m209oOooOoOooO(interfaceC0849oOooooOooo);
        }
        mo193oOooooOooo(adRequestM696oOooooOooo, interfaceC0849oOooooOooo);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract void mo193oOooooOooo(AdRequest adRequest, InterfaceC0849oOooooOooo interfaceC0849oOooooOooo);
}
