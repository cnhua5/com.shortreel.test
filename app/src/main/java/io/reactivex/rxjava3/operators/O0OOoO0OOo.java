package io.reactivex.rxjava3.operators;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: io.reactivex.rxjava3.operators.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O0OOoO0OOo implements O000oO000o {

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final int f15680O0o0OO0o0O = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final Object f15681O0o0oO0o0o = new Object();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f15682O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long f15683O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int f15684O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public AtomicReferenceArray f15685O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int f15686O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public AtomicReferenceArray f15687O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AtomicLong f15689oOOoooOOoo = new AtomicLong();

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final AtomicLong f15688O0o00O0o00 = new AtomicLong();

    public O0OOoO0OOo(int i) {
        int iM13946oOooOoOooO = io.reactivex.rxjava3.internal.util.O0OOoO0OOo.m13946oOooOoOooO(Math.max(8, i));
        int i2 = iM13946oOooOoOooO - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(iM13946oOooOoOooO + 1);
        this.f15685O0OOoO0OOo = atomicReferenceArray;
        this.f15684O0O0oO0O0o = i2;
        m13986oOooooOooo(iM13946oOooOoOooO);
        this.f15687O0OooO0Ooo = atomicReferenceArray;
        this.f15686O0Oo0O0Oo0 = i2;
        this.f15683O00ooO00oo = iM13946oOooOoOooO - 2;
        m13974O0oOoO0oOo(0L);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static Object m13971O0OOoO0OOo(AtomicReferenceArray atomicReferenceArray, int i) {
        return atomicReferenceArray.get(i);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    private void m13972O0o0oO0o0o(long j) {
        this.f15688O0o00O0o00.lazySet(j);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static void m13973O0oO0O0oO0(AtomicReferenceArray atomicReferenceArray, int i, Object obj) {
        atomicReferenceArray.lazySet(i, obj);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    private void m13974O0oOoO0oOo(long j) {
        this.f15689oOOoooOOoo.lazySet(j);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static int m13975oOOoooOOoo(long j, int i) {
        return m13976oOoOoOoO(((int) j) & i);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m13976oOoOoOoO(int i) {
        return i;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long m13977O000oO000o() {
        return this.f15688O0o00O0o00.get();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long m13978O00ooO00oo() {
        return this.f15689oOOoooOOoo.get();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final long m13979O0O0oO0O0o() {
        return this.f15688O0o00O0o00.get();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final AtomicReferenceArray m13980O0Oo0O0Oo0(AtomicReferenceArray atomicReferenceArray, int i) {
        int iM13976oOoOoOoO = m13976oOoOoOoO(i);
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) m13971O0OOoO0OOo(atomicReferenceArray, iM13976oOoOoOoO);
        m13973O0oO0O0oO0(atomicReferenceArray, iM13976oOoOoOoO, null);
        return atomicReferenceArray2;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final long m13981O0OooO0Ooo() {
        return this.f15689oOOoooOOoo.get();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final Object m13982O0o00O0o00(AtomicReferenceArray atomicReferenceArray, long j, int i) {
        this.f15687O0OooO0Ooo = atomicReferenceArray;
        int iM13975oOOoooOOoo = m13975oOOoooOOoo(j, i);
        Object objM13971O0OOoO0OOo = m13971O0OOoO0OOo(atomicReferenceArray, iM13975oOOoooOOoo);
        if (objM13971O0OOoO0OOo != null) {
            m13973O0oO0O0oO0(atomicReferenceArray, iM13975oOOoooOOoo, null);
            m13972O0o0oO0o0o(j + 1);
        }
        return objM13971O0OOoO0OOo;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m13983O0o0OO0o0O(AtomicReferenceArray atomicReferenceArray, long j, int i, Object obj, long j2) {
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.f15685O0OOoO0OOo = atomicReferenceArray2;
        this.f15683O00ooO00oo = (j2 + j) - 1;
        m13973O0oO0O0oO0(atomicReferenceArray2, i, obj);
        m13984O0oOOO0oOO(atomicReferenceArray, atomicReferenceArray2);
        m13973O0oO0O0oO0(atomicReferenceArray, i, f15681O0o0oO0o0o);
        m13974O0oOoO0oOo(j + 1);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m13984O0oOOO0oOO(AtomicReferenceArray atomicReferenceArray, AtomicReferenceArray atomicReferenceArray2) {
        m13973O0oO0O0oO0(atomicReferenceArray, m13976oOoOoOoO(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean m13985O0oo0O0oo0(AtomicReferenceArray atomicReferenceArray, Object obj, long j, int i) {
        m13973O0oO0O0oO0(atomicReferenceArray, i, obj);
        m13974O0oOoO0oOo(j + 1);
        return true;
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public boolean isEmpty() {
        return m13981O0OooO0Ooo() == m13979O0O0oO0O0o();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m13986oOooooOooo(int i) {
        this.f15682O000oO000o = Math.min(i / 4, f15680O0o0OO0o0O);
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray atomicReferenceArray = this.f15685O0OOoO0OOo;
        long jM13978O00ooO00oo = m13978O00ooO00oo();
        int i = this.f15684O0O0oO0O0o;
        int iM13975oOOoooOOoo = m13975oOOoooOOoo(jM13978O00ooO00oo, i);
        if (jM13978O00ooO00oo < this.f15683O00ooO00oo) {
            return m13985O0oo0O0oo0(atomicReferenceArray, obj, jM13978O00ooO00oo, iM13975oOOoooOOoo);
        }
        long j = this.f15682O000oO000o + jM13978O00ooO00oo;
        if (m13971O0OOoO0OOo(atomicReferenceArray, m13975oOOoooOOoo(j, i)) == null) {
            this.f15683O00ooO00oo = j - 1;
            return m13985O0oo0O0oo0(atomicReferenceArray, obj, jM13978O00ooO00oo, iM13975oOOoooOOoo);
        }
        if (m13971O0OOoO0OOo(atomicReferenceArray, m13975oOOoooOOoo(jM13978O00ooO00oo + 1, i)) == null) {
            return m13985O0oo0O0oo0(atomicReferenceArray, obj, jM13978O00ooO00oo, iM13975oOOoooOOoo);
        }
        m13983O0o0OO0o0O(atomicReferenceArray, jM13978O00ooO00oo, iM13975oOOoooOOoo, obj, i);
        return true;
    }

    @Override // io.reactivex.rxjava3.operators.O000oO000o, io.reactivex.rxjava3.operators.O00ooO00oo
    public Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.f15687O0OooO0Ooo;
        long jM13977O000oO000o = m13977O000oO000o();
        int i = this.f15686O0Oo0O0Oo0;
        int iM13975oOOoooOOoo = m13975oOOoooOOoo(jM13977O000oO000o, i);
        Object objM13971O0OOoO0OOo = m13971O0OOoO0OOo(atomicReferenceArray, iM13975oOOoooOOoo);
        boolean z = objM13971O0OOoO0OOo == f15681O0o0oO0o0o;
        if (objM13971O0OOoO0OOo == null || z) {
            if (z) {
                return m13982O0o00O0o00(m13980O0Oo0O0Oo0(atomicReferenceArray, i + 1), jM13977O000oO000o, i);
            }
            return null;
        }
        m13973O0oO0O0oO0(atomicReferenceArray, iM13975oOOoooOOoo, null);
        m13972O0o0oO0o0o(jM13977O000oO000o + 1);
        return objM13971O0OOoO0OOo;
    }
}
