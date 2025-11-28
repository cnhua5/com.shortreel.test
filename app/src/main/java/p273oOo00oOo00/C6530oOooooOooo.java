package p273oOo00oOo00;

import android.graphics.Bitmap;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

/* renamed from: oOo00ǦoOo00ႎǦ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6530oOooooOooo extends AbstractC6529oOooOoOooO implements O000oO000o {

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static boolean f18221O0o00O0o00 = false;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public AbstractC6435oOooOoOooO f18222O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public volatile Bitmap f18223O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final O0o00O0o00 f18224O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int f18225O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final int f18226O0OooO0Ooo;

    public C6530oOooooOooo(AbstractC6435oOooOoOooO abstractC6435oOooOoOooO, O0o00O0o00 o0o00O0o00, int i, int i2) {
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooO2 = (AbstractC6435oOooOoOooO) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(abstractC6435oOooOoOooO.mo17333O0Oo0O0Oo0());
        this.f18222O00ooO00oo = abstractC6435oOooOoOooO2;
        this.f18223O0O0oO0O0o = (Bitmap) abstractC6435oOooOoOooO2.m17344O0oO0O0oO0();
        this.f18224O0OOoO0OOo = o0o00O0o00;
        this.f18225O0Oo0O0Oo0 = i;
        this.f18226O0OooO0Ooo = i2;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public static boolean m18151OoOO0OoOO0() {
        return f18221O0o00O0o00;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final synchronized AbstractC6435oOooOoOooO m18152OoO0OOoO0O() {
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooO;
        abstractC6435oOooOoOooO = this.f18222O00ooO00oo;
        this.f18222O00ooO00oo = null;
        this.f18223O0O0oO0O0o = null;
        return abstractC6435oOooOoOooO;
    }

    @Override // p273oOo00oOo00.oOoOoOoO
    /* renamed from: OoOoƒOoOoतƒ */
    public Bitmap mo18150OoOoOoOo() {
        return this.f18223O0O0oO0O0o;
    }

    @Override // p273oOo00oOo00.oOOoooOOoo, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooOM18152OoO0OOoO0O = m18152OoO0OOoO0O();
        if (abstractC6435oOooOoOooOM18152OoO0OOoO0O != null) {
            abstractC6435oOooOoOooOM18152OoO0OOoO0O.close();
        }
    }

    @Override // p273oOo00oOo00.oOOoooOOoo
    public synchronized boolean isClosed() {
        return this.f18222O00ooO00oo == null;
    }

    @Override // p273oOo00oOo00.O000oO000o
    /* renamed from: oOoOŞoOoO๓Ş */
    public synchronized AbstractC6435oOooOoOooO mo18120oOoOoOoO() {
        return AbstractC6435oOooOoOooO.m17336O0OooO0Ooo(this.f18222O00ooO00oo);
    }
}
