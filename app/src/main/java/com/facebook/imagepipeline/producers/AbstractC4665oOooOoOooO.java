package com.facebook.imagepipeline.producers;

import p222o0oO0o0oO0.oOooOoOooO;

/* renamed from: com.facebook.imagepipeline.producers.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4665oOooOoOooO implements oOOoooOOoo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean f9225oOooOoOooO = false;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m7770O000oO000o(int i) {
        return !m7772oOOoooOOoo(i);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static boolean m7771O0o00O0o00(int i, int i2) {
        return (i & i2) == i2;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m7772oOOoooOOoo(int i) {
        return (i & 1) == 1;
    }

    /* renamed from: O00ooťO00ooӂť */
    public abstract void mo7593O00ooO00oo();

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public abstract void mo7594O0O0oO0O0o(Throwable th);

    /* renamed from: O0OOoŨO0OOoચŨ */
    public abstract void mo7595O0OOoO0OOo(Object obj, int i);

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public abstract void mo7596O0Oo0O0Oo0(float f);

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m7773O0OooO0Ooo(Exception exc) {
        oOooOoOooO.m17244OOo0OOo0(getClass(), "unhandled exception", exc);
    }

    @Override // com.facebook.imagepipeline.producers.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public synchronized void mo7767oOoOoOoO(float f) {
        if (this.f9225oOooOoOooO) {
            return;
        }
        try {
            mo7596O0Oo0O0Oo0(f);
        } catch (Exception e) {
            m7773O0OooO0Ooo(e);
        }
    }

    @Override // com.facebook.imagepipeline.producers.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public synchronized void mo7768oOooOoOooO(Object obj, int i) {
        if (this.f9225oOooOoOooO) {
            return;
        }
        this.f9225oOooOoOooO = m7772oOOoooOOoo(i);
        try {
            mo7595O0OOoO0OOo(obj, i);
        } catch (Exception e) {
            m7773O0OooO0Ooo(e);
        }
    }

    @Override // com.facebook.imagepipeline.producers.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public synchronized void mo7769oOooooOooo() {
        if (this.f9225oOooOoOooO) {
            return;
        }
        this.f9225oOooOoOooO = true;
        try {
            mo7593O00ooO00oo();
        } catch (Exception e) {
            m7773O0OooO0Ooo(e);
        }
    }

    @Override // com.facebook.imagepipeline.producers.oOOoooOOoo
    public synchronized void onFailure(Throwable th) {
        if (this.f9225oOooOoOooO) {
            return;
        }
        this.f9225oOooOoOooO = true;
        try {
            mo7594O0O0oO0O0o(th);
        } catch (Exception e) {
            m7773O0OooO0Ooo(e);
        }
    }
}
