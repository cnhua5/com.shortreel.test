package p016O0O0oO0O0o;

import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.unity3d.scar.adapter.common.oOOoooOOoo;
import p006O00o0O00o0.InterfaceC0849oOooooOooo;
import p006O00o0O00o0.oOoOoOoO;
import p009O00ooO00oo.oOooOoOooO;

/* renamed from: O0O0o͠O0O0oੰ͠.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC0860oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public AbstractC0861oOooooOooo f117O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public oOOoooOOoo f118O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOooOoOooO f119oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public oOoOoOoO f120oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Object f121oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Context f122oOooooOooo;

    public AbstractC0860oOooOoOooO(Context context, oOoOoOoO oooooooo, oOooOoOooO oooooooooo, oOOoooOOoo oooooooooo2) {
        this.f122oOooooOooo = context;
        this.f120oOoOoOoO = oooooooo;
        this.f119oOOoooOOoo = oooooooooo;
        this.f118O00ooO00oo = oooooooooo2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m128oOoOoOoO(Object obj) {
        this.f121oOooOoOooO = obj;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m129oOooOoOooO(InterfaceC0849oOooooOooo interfaceC0849oOooooOooo) {
        AdRequest adRequestM70oOooooOooo = this.f119oOOoooOOoo.m70oOooooOooo(this.f120oOoOoOoO.m61oOooOoOooO());
        if (interfaceC0849oOooooOooo != null) {
            this.f117O000oO000o.m130oOooOoOooO(interfaceC0849oOooooOooo);
        }
        mo114oOooooOooo(adRequestM70oOooooOooo, interfaceC0849oOooooOooo);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract void mo114oOooooOooo(AdRequest adRequest, InterfaceC0849oOooooOooo interfaceC0849oOooooOooo);
}
