package p173o000Oo000O;

import p173o000Oo000O.oOOoooOOoo;

/* renamed from: o000OƢo000OཱƢ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6142oOooooOooo implements oOOoooOOoo, oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public oOOoooOOoo.oOooOoOooO f16102O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public oOOoooOOoo.oOooOoOooO f16103O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public volatile oOoOoOoO f16104oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public volatile oOoOoOoO f16105oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Object f16106oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOOoooOOoo f16107oOooooOooo;

    public C6142oOooooOooo(Object obj, oOOoooOOoo oooooooooo) {
        oOOoooOOoo.oOooOoOooO oooooooooo2 = oOOoooOOoo.oOooOoOooO.CLEARED;
        this.f16102O000oO000o = oooooooooo2;
        this.f16103O00ooO00oo = oooooooooo2;
        this.f16106oOooOoOooO = obj;
        this.f16107oOooooOooo = oooooooooo;
    }

    @Override // p173o000Oo000O.oOoOoOoO
    /* renamed from: O000oŠO000o͗Š */
    public boolean mo15879O000oO000o() {
        boolean z;
        synchronized (this.f16106oOooOoOooO) {
            try {
                oOOoooOOoo.oOooOoOooO oooooooooo = this.f16102O000oO000o;
                oOOoooOOoo.oOooOoOooO oooooooooo2 = oOOoooOOoo.oOooOoOooO.CLEARED;
                z = oooooooooo == oooooooooo2 && this.f16103O00ooO00oo == oooooooooo2;
            } finally {
            }
        }
        return z;
    }

    @Override // p173o000Oo000O.oOoOoOoO
    /* renamed from: O00ooťO00ooӂť */
    public boolean mo15880O00ooO00oo() {
        boolean z;
        synchronized (this.f16106oOooOoOooO) {
            try {
                oOOoooOOoo.oOooOoOooO oooooooooo = this.f16102O000oO000o;
                oOOoooOOoo.oOooOoOooO oooooooooo2 = oOOoooOOoo.oOooOoOooO.SUCCESS;
                z = oooooooooo == oooooooooo2 || this.f16103O00ooO00oo == oooooooooo2;
            } finally {
            }
        }
        return z;
    }

    @Override // p173o000Oo000O.oOOoooOOoo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public boolean mo15906O0O0oO0O0o(oOoOoOoO oooooooo) {
        boolean zM15974O0oO0O0oO0;
        synchronized (this.f16106oOooOoOooO) {
            zM15974O0oO0O0oO0 = m15974O0oO0O0oO0();
        }
        return zM15974O0oO0O0oO0;
    }

    @Override // p173o000Oo000O.oOoOoOoO
    /* renamed from: O0OOoŨO0OOoચŨ */
    public boolean mo15881O0OOoO0OOo(oOoOoOoO oooooooo) {
        if (oooooooo instanceof C6142oOooooOooo) {
            C6142oOooooOooo c6142oOooooOooo = (C6142oOooooOooo) oooooooo;
            if (this.f16105oOoOoOoO.mo15881O0OOoO0OOo(c6142oOooooOooo.f16105oOoOoOoO) && this.f16104oOOoooOOoo.mo15881O0OOoO0OOo(c6142oOooooOooo.f16104oOOoooOOoo)) {
                return true;
            }
        }
        return false;
    }

    @Override // p173o000Oo000O.oOoOoOoO
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo15882O0Oo0O0Oo0() {
        synchronized (this.f16106oOooOoOooO) {
            try {
                oOOoooOOoo.oOooOoOooO oooooooooo = this.f16102O000oO000o;
                oOOoooOOoo.oOooOoOooO oooooooooo2 = oOOoooOOoo.oOooOoOooO.RUNNING;
                if (oooooooooo != oooooooooo2) {
                    this.f16102O000oO000o = oooooooooo2;
                    this.f16105oOoOoOoO.mo15882O0Oo0O0Oo0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p173o000Oo000O.oOOoooOOoo
    /* renamed from: O0OooūO0Oooېū */
    public boolean mo15907O0OooO0Ooo(oOoOoOoO oooooooo) {
        boolean z;
        synchronized (this.f16106oOooOoOooO) {
            try {
                z = m15973O0o0oO0o0o() && m15971O0o00O0o00(oooooooo);
            } finally {
            }
        }
        return z;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final boolean m15971O0o00O0o00(oOoOoOoO oooooooo) {
        oOOoooOOoo.oOooOoOooO oooooooooo = this.f16102O000oO000o;
        oOOoooOOoo.oOooOoOooO oooooooooo2 = oOOoooOOoo.oOooOoOooO.FAILED;
        if (oooooooooo != oooooooooo2) {
            return oooooooo.equals(this.f16105oOoOoOoO);
        }
        if (!oooooooo.equals(this.f16104oOOoooOOoo)) {
            return false;
        }
        oOOoooOOoo.oOooOoOooO oooooooooo3 = this.f16103O00ooO00oo;
        return oooooooooo3 == oOOoooOOoo.oOooOoOooO.SUCCESS || oooooooooo3 == oooooooooo2;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final boolean m15972O0o0OO0o0O() {
        oOOoooOOoo oooooooooo = this.f16107oOooooOooo;
        return oooooooooo == null || oooooooooo.mo15910oOoOoOoO(this);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final boolean m15973O0o0oO0o0o() {
        oOOoooOOoo oooooooooo = this.f16107oOooooOooo;
        return oooooooooo == null || oooooooooo.mo15907O0OooO0Ooo(this);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final boolean m15974O0oO0O0oO0() {
        oOOoooOOoo oooooooooo = this.f16107oOooooOooo;
        return oooooooooo == null || oooooooooo.mo15906O0O0oO0O0o(this);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void m15975O0oOOO0oOO(oOoOoOoO oooooooo, oOoOoOoO oooooooo2) {
        this.f16105oOoOoOoO = oooooooo;
        this.f16104oOOoooOOoo = oooooooo2;
    }

    @Override // p173o000Oo000O.oOoOoOoO
    public void clear() {
        synchronized (this.f16106oOooOoOooO) {
            try {
                oOOoooOOoo.oOooOoOooO oooooooooo = oOOoooOOoo.oOooOoOooO.CLEARED;
                this.f16102O000oO000o = oooooooooo;
                this.f16105oOoOoOoO.clear();
                if (this.f16103O00ooO00oo != oooooooooo) {
                    this.f16103O00ooO00oo = oooooooooo;
                    this.f16104oOOoooOOoo.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p173o000Oo000O.oOOoooOOoo
    public oOOoooOOoo getRoot() {
        oOOoooOOoo root;
        synchronized (this.f16106oOooOoOooO) {
            try {
                oOOoooOOoo oooooooooo = this.f16107oOooooOooo;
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
        synchronized (this.f16106oOooOoOooO) {
            try {
                oOOoooOOoo.oOooOoOooO oooooooooo = this.f16102O000oO000o;
                oOOoooOOoo.oOooOoOooO oooooooooo2 = oOOoooOOoo.oOooOoOooO.RUNNING;
                z = oooooooooo == oooooooooo2 || this.f16103O00ooO00oo == oooooooooo2;
            } finally {
            }
        }
        return z;
    }

    @Override // p173o000Oo000O.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş */
    public void mo15909oOOoooOOoo(oOoOoOoO oooooooo) {
        synchronized (this.f16106oOooOoOooO) {
            try {
                if (oooooooo.equals(this.f16105oOoOoOoO)) {
                    this.f16102O000oO000o = oOOoooOOoo.oOooOoOooO.SUCCESS;
                } else if (oooooooo.equals(this.f16104oOOoooOOoo)) {
                    this.f16103O00ooO00oo = oOOoooOOoo.oOooOoOooO.SUCCESS;
                }
                oOOoooOOoo oooooooooo = this.f16107oOooooOooo;
                if (oooooooooo != null) {
                    oooooooooo.mo15909oOOoooOOoo(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p173o000Oo000O.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean mo15910oOoOoOoO(oOoOoOoO oooooooo) {
        boolean z;
        synchronized (this.f16106oOooOoOooO) {
            try {
                z = m15972O0o0OO0o0O() && oooooooo.equals(this.f16105oOoOoOoO);
            } finally {
            }
        }
        return z;
    }

    @Override // p173o000Oo000O.oOOoooOOoo, p173o000Oo000O.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo15901oOooOoOooO() {
        boolean z;
        synchronized (this.f16106oOooOoOooO) {
            try {
                z = this.f16105oOoOoOoO.mo15901oOooOoOooO() || this.f16104oOOoooOOoo.mo15901oOooOoOooO();
            } finally {
            }
        }
        return z;
    }

    @Override // p173o000Oo000O.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo15911oOooooOooo(oOoOoOoO oooooooo) {
        synchronized (this.f16106oOooOoOooO) {
            try {
                if (oooooooo.equals(this.f16104oOOoooOOoo)) {
                    this.f16103O00ooO00oo = oOOoooOOoo.oOooOoOooO.FAILED;
                    oOOoooOOoo oooooooooo = this.f16107oOooooOooo;
                    if (oooooooooo != null) {
                        oooooooooo.mo15911oOooooOooo(this);
                    }
                    return;
                }
                this.f16102O000oO000o = oOOoooOOoo.oOooOoOooO.FAILED;
                oOOoooOOoo.oOooOoOooO oooooooooo2 = this.f16103O00ooO00oo;
                oOOoooOOoo.oOooOoOooO oooooooooo3 = oOOoooOOoo.oOooOoOooO.RUNNING;
                if (oooooooooo2 != oooooooooo3) {
                    this.f16103O00ooO00oo = oooooooooo3;
                    this.f16104oOOoooOOoo.mo15882O0Oo0O0Oo0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p173o000Oo000O.oOoOoOoO
    public void pause() {
        synchronized (this.f16106oOooOoOooO) {
            try {
                oOOoooOOoo.oOooOoOooO oooooooooo = this.f16102O000oO000o;
                oOOoooOOoo.oOooOoOooO oooooooooo2 = oOOoooOOoo.oOooOoOooO.RUNNING;
                if (oooooooooo == oooooooooo2) {
                    this.f16102O000oO000o = oOOoooOOoo.oOooOoOooO.PAUSED;
                    this.f16105oOoOoOoO.pause();
                }
                if (this.f16103O00ooO00oo == oooooooooo2) {
                    this.f16103O00ooO00oo = oOOoooOOoo.oOooOoOooO.PAUSED;
                    this.f16104oOOoooOOoo.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
