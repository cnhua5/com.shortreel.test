package p220o0o0o0o0;

import android.os.Handler;
import p112Oo0OOo0O.InterfaceC1184oOooOoOooO;

/* renamed from: o0o0̻o0o0ޭ̻.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class O0o00O0o00 implements InterfaceC1184oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Runnable f17412O000oO000o;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public String f17414O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f17415O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f17416O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Runnable f17419oOOoooOOoo;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public long f17417O0OooO0Ooo = 11000;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f17418O0o00O0o00 = 10000;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Handler f17413O00ooO00oo = new Handler();

    public O0o00O0o00(String str) {
        this.f17414O0O0oO0O0o = str;
    }

    /* renamed from: O000oŠO000o͗Š */
    public abstract void mo12577O000oO000o();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m17160O00ooO00oo() {
        m17161O0O0oO0O0o();
        m17162O0OOoO0OOo();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m17161O0O0oO0O0o() {
        Runnable runnable = this.f17419oOOoooOOoo;
        if (runnable != null) {
            this.f17413O00ooO00oo.removeCallbacks(runnable);
            this.f17419oOOoooOOoo = null;
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m17162O0OOoO0OOo() {
        Runnable runnable = this.f17412O000oO000o;
        if (runnable != null) {
            this.f17413O00ooO00oo.removeCallbacks(runnable);
            this.f17412O000oO000o = null;
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public abstract void mo12578O0Oo0O0Oo0();

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m17163O0OooO0Ooo() {
        Runnable runnable = new Runnable() { // from class: o0o0̻o0o0ޭ̻.O0Oo0ũO0Oo0ಒũ
            @Override // java.lang.Runnable
            public final void run() {
                this.f17410oOOoooOOoo.m17166oOoOoOoO();
            }
        };
        this.f17419oOOoooOOoo = runnable;
        this.f17413O00ooO00oo.postDelayed(runnable, this.f17417O0OooO0Ooo);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m17164O0o00O0o00() {
        Runnable runnable = new Runnable() { // from class: o0o0̻o0o0ޭ̻.O0OooūO0Oooېū
            @Override // java.lang.Runnable
            public final void run() {
                this.f17411oOOoooOOoo.m17165oOOoooOOoo();
            }
        };
        this.f17412O000oO000o = runnable;
        this.f17413O00ooO00oo.postDelayed(runnable, this.f17418O0o00O0o00);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final /* synthetic */ void m17165oOOoooOOoo() {
        this.f17416O0Oo0O0Oo0 = true;
        report("showTimeOut", this.f17414O0O0oO0O0o, null);
        m17162O0OOoO0OOo();
        mo12578O0Oo0O0Oo0();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final /* synthetic */ void m17166oOoOoOoO() {
        this.f17415O0OOoO0OOo = true;
        report("loadTimeOut", this.f17414O0O0oO0O0o, null);
        m17161O0O0oO0O0o();
        mo12577O000oO000o();
    }
}
