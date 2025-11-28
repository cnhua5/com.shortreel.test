package p173o000Oo000O;

import p173o000Oo000O.oOOoooOOoo;

/* renamed from: o000OƢo000OཱƢ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0Oo0O0Oo0 implements oOOoooOOoo, oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public oOOoooOOoo.oOooOoOooO f16063O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public oOOoooOOoo.oOooOoOooO f16064O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f16065O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public volatile oOoOoOoO f16066oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public volatile oOoOoOoO f16067oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOOoooOOoo f16068oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Object f16069oOooooOooo;

    public O0Oo0O0Oo0(Object obj, oOOoooOOoo oooooooooo) {
        oOOoooOOoo.oOooOoOooO oooooooooo2 = oOOoooOOoo.oOooOoOooO.CLEARED;
        this.f16063O000oO000o = oooooooooo2;
        this.f16064O00ooO00oo = oooooooooo2;
        this.f16069oOooooOooo = obj;
        this.f16068oOooOoOooO = oooooooooo;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    private boolean m15903O0o00O0o00() {
        oOOoooOOoo oooooooooo = this.f16068oOooOoOooO;
        return oooooooooo == null || oooooooooo.mo15910oOoOoOoO(this);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    private boolean m15904O0o0OO0o0O() {
        oOOoooOOoo oooooooooo = this.f16068oOooOoOooO;
        return oooooooooo == null || oooooooooo.mo15907O0OooO0Ooo(this);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    private boolean m15905O0o0oO0o0o() {
        oOOoooOOoo oooooooooo = this.f16068oOooOoOooO;
        return oooooooooo == null || oooooooooo.mo15906O0O0oO0O0o(this);
    }

    @Override // p173o000Oo000O.oOoOoOoO
    /* renamed from: O000oŠO000o͗Š */
    public boolean mo15879O000oO000o() {
        boolean z;
        synchronized (this.f16069oOooooOooo) {
            z = this.f16063O000oO000o == oOOoooOOoo.oOooOoOooO.CLEARED;
        }
        return z;
    }

    @Override // p173o000Oo000O.oOoOoOoO
    /* renamed from: O00ooťO00ooӂť */
    public boolean mo15880O00ooO00oo() {
        boolean z;
        synchronized (this.f16069oOooooOooo) {
            z = this.f16063O000oO000o == oOOoooOOoo.oOooOoOooO.SUCCESS;
        }
        return z;
    }

    @Override // p173o000Oo000O.oOOoooOOoo
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean mo15906O0O0oO0O0o(oOoOoOoO oooooooo) {
        boolean z;
        synchronized (this.f16069oOooooOooo) {
            try {
                z = m15905O0o0oO0o0o() && (oooooooo.equals(this.f16067oOoOoOoO) || this.f16063O000oO000o != oOOoooOOoo.oOooOoOooO.SUCCESS);
            } finally {
            }
        }
        return z;
    }

    @Override // p173o000Oo000O.oOoOoOoO
    /* renamed from: O0OOoŨO0OOoચŨ */
    public boolean mo15881O0OOoO0OOo(oOoOoOoO oooooooo) {
        if (oooooooo instanceof O0Oo0O0Oo0) {
            O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) oooooooo;
            if (this.f16067oOoOoOoO != null ? this.f16067oOoOoOoO.mo15881O0OOoO0OOo(o0Oo0O0Oo0.f16067oOoOoOoO) : o0Oo0O0Oo0.f16067oOoOoOoO == null) {
                if (this.f16066oOOoooOOoo == null) {
                    if (o0Oo0O0Oo0.f16066oOOoooOOoo == null) {
                        return true;
                    }
                } else if (this.f16066oOOoooOOoo.mo15881O0OOoO0OOo(o0Oo0O0Oo0.f16066oOOoooOOoo)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p173o000Oo000O.oOoOoOoO
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo15882O0Oo0O0Oo0() {
        synchronized (this.f16069oOooooOooo) {
            try {
                this.f16065O0O0oO0O0o = true;
                try {
                    if (this.f16063O000oO000o != oOOoooOOoo.oOooOoOooO.SUCCESS) {
                        oOOoooOOoo.oOooOoOooO oooooooooo = this.f16064O00ooO00oo;
                        oOOoooOOoo.oOooOoOooO oooooooooo2 = oOOoooOOoo.oOooOoOooO.RUNNING;
                        if (oooooooooo != oooooooooo2) {
                            this.f16064O00ooO00oo = oooooooooo2;
                            this.f16066oOOoooOOoo.mo15882O0Oo0O0Oo0();
                        }
                    }
                    if (this.f16065O0O0oO0O0o) {
                        oOOoooOOoo.oOooOoOooO oooooooooo3 = this.f16063O000oO000o;
                        oOOoooOOoo.oOooOoOooO oooooooooo4 = oOOoooOOoo.oOooOoOooO.RUNNING;
                        if (oooooooooo3 != oooooooooo4) {
                            this.f16063O000oO000o = oooooooooo4;
                            this.f16067oOoOoOoO.mo15882O0Oo0O0Oo0();
                        }
                    }
                    this.f16065O0O0oO0O0o = false;
                } catch (Throwable th) {
                    this.f16065O0O0oO0O0o = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p173o000Oo000O.oOOoooOOoo
    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean mo15907O0OooO0Ooo(oOoOoOoO oooooooo) {
        boolean z;
        synchronized (this.f16069oOooooOooo) {
            try {
                z = m15904O0o0OO0o0O() && oooooooo.equals(this.f16067oOoOoOoO) && !mo15901oOooOoOooO();
            } finally {
            }
        }
        return z;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public void m15908O0oO0O0oO0(oOoOoOoO oooooooo, oOoOoOoO oooooooo2) {
        this.f16067oOoOoOoO = oooooooo;
        this.f16066oOOoooOOoo = oooooooo2;
    }

    @Override // p173o000Oo000O.oOoOoOoO
    public void clear() {
        synchronized (this.f16069oOooooOooo) {
            this.f16065O0O0oO0O0o = false;
            oOOoooOOoo.oOooOoOooO oooooooooo = oOOoooOOoo.oOooOoOooO.CLEARED;
            this.f16063O000oO000o = oooooooooo;
            this.f16064O00ooO00oo = oooooooooo;
            this.f16066oOOoooOOoo.clear();
            this.f16067oOoOoOoO.clear();
        }
    }

    @Override // p173o000Oo000O.oOOoooOOoo
    public oOOoooOOoo getRoot() {
        oOOoooOOoo root;
        synchronized (this.f16069oOooooOooo) {
            try {
                oOOoooOOoo oooooooooo = this.f16068oOooOoOooO;
                root = oooooooooo != null ? oooooooooo.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // p173o000Oo000O.oOoOoOoO
    public boolean isRunning() {
        boolean z;
        synchronized (this.f16069oOooooOooo) {
            z = this.f16063O000oO000o == oOOoooOOoo.oOooOoOooO.RUNNING;
        }
        return z;
    }

    @Override // p173o000Oo000O.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void mo15909oOOoooOOoo(oOoOoOoO oooooooo) {
        synchronized (this.f16069oOooooOooo) {
            try {
                if (oooooooo.equals(this.f16066oOOoooOOoo)) {
                    this.f16064O00ooO00oo = oOOoooOOoo.oOooOoOooO.SUCCESS;
                    return;
                }
                this.f16063O000oO000o = oOOoooOOoo.oOooOoOooO.SUCCESS;
                oOOoooOOoo oooooooooo = this.f16068oOooOoOooO;
                if (oooooooooo != null) {
                    oooooooooo.mo15909oOOoooOOoo(this);
                }
                if (!this.f16064O00ooO00oo.m15913oOooooOooo()) {
                    this.f16066oOOoooOOoo.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p173o000Oo000O.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean mo15910oOoOoOoO(oOoOoOoO oooooooo) {
        boolean z;
        synchronized (this.f16069oOooooOooo) {
            try {
                z = m15903O0o00O0o00() && oooooooo.equals(this.f16067oOoOoOoO) && this.f16063O000oO000o != oOOoooOOoo.oOooOoOooO.PAUSED;
            } finally {
            }
        }
        return z;
    }

    @Override // p173o000Oo000O.oOOoooOOoo, p173o000Oo000O.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo15901oOooOoOooO() {
        boolean z;
        synchronized (this.f16069oOooooOooo) {
            try {
                z = this.f16066oOOoooOOoo.mo15901oOooOoOooO() || this.f16067oOoOoOoO.mo15901oOooOoOooO();
            } finally {
            }
        }
        return z;
    }

    @Override // p173o000Oo000O.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo15911oOooooOooo(oOoOoOoO oooooooo) {
        synchronized (this.f16069oOooooOooo) {
            try {
                if (!oooooooo.equals(this.f16067oOoOoOoO)) {
                    this.f16064O00ooO00oo = oOOoooOOoo.oOooOoOooO.FAILED;
                    return;
                }
                this.f16063O000oO000o = oOOoooOOoo.oOooOoOooO.FAILED;
                oOOoooOOoo oooooooooo = this.f16068oOooOoOooO;
                if (oooooooooo != null) {
                    oooooooooo.mo15911oOooooOooo(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p173o000Oo000O.oOoOoOoO
    public void pause() {
        synchronized (this.f16069oOooooOooo) {
            try {
                if (!this.f16064O00ooO00oo.m15913oOooooOooo()) {
                    this.f16064O00ooO00oo = oOOoooOOoo.oOooOoOooO.PAUSED;
                    this.f16066oOOoooOOoo.pause();
                }
                if (!this.f16063O000oO000o.m15913oOooooOooo()) {
                    this.f16063O000oO000o = oOOoooOOoo.oOooOoOooO.PAUSED;
                    this.f16067oOoOoOoO.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
