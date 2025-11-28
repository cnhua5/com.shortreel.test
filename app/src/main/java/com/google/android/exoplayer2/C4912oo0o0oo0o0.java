package com.google.android.exoplayer2;

import android.os.Looper;
import java.util.concurrent.TimeoutException;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.O000oO000o;

/* renamed from: com.google.android.exoplayer2.oo0o0Ƕoo0o0ƙǶ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4912oo0o0oo0o0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f11427O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Object f11428O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public Looper f11429O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f11430O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f11431O0Oo0O0Oo0 = -9223372036854775807L;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f11432O0OooO0Ooo = true;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f11433O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean f11434O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean f11435O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean f11436O0oO0O0oO0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AbstractC4930oooooooooo f11437oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O000oO000o f11438oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC4913oOooooOooo f11439oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f11440oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.oo0o0Ƕoo0o0ƙǶ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOoooĚoOoooюĚ */
        void mo9168oOooooOooo(C4912oo0o0oo0o0 c4912oo0o0oo0o0);
    }

    /* renamed from: com.google.android.exoplayer2.oo0o0Ƕoo0o0ƙǶ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC4913oOooooOooo {
        void handleMessage(int i, Object obj);
    }

    public C4912oo0o0oo0o0(oOooOoOooO oooooooooo, InterfaceC4913oOooooOooo interfaceC4913oOooooOooo, AbstractC4930oooooooooo abstractC4930oooooooooo, int i, O000oO000o o000oO000o, Looper looper) {
        this.f11440oOooooOooo = oooooooooo;
        this.f11439oOooOoOooO = interfaceC4913oOooooOooo;
        this.f11437oOOoooOOoo = abstractC4930oooooooooo;
        this.f11429O0O0oO0O0o = looper;
        this.f11438oOoOoOoO = o000oO000o;
        this.f11430O0OOoO0OOo = i;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Object m9655O000oO000o() {
        return this.f11428O00ooO00oo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long m9656O00ooO00oo() {
        return this.f11431O0Oo0O0Oo0;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public InterfaceC4913oOooooOooo m9657O0O0oO0O0o() {
        return this.f11439oOooOoOooO;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public AbstractC4930oooooooooo m9658O0OOoO0OOo() {
        return this.f11437oOOoooOOoo;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int m9659O0Oo0O0Oo0() {
        return this.f11427O000oO000o;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public synchronized boolean m9660O0OooO0Ooo() {
        return this.f11436O0oO0O0oO0;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public synchronized void m9661O0o00O0o00(boolean z) {
        this.f11434O0o0OO0o0O = z | this.f11434O0o0OO0o0O;
        this.f11435O0o0oO0o0o = true;
        notifyAll();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public C4912oo0o0oo0o0 m9662O0o0OO0o0O() {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11433O0o00O0o00);
        if (this.f11431O0Oo0O0Oo0 == -9223372036854775807L) {
            AbstractC6466oOooOoOooO.m17701oOooOoOooO(this.f11432O0OooO0Ooo);
        }
        this.f11433O0o00O0o00 = true;
        this.f11440oOooooOooo.mo9168oOooooOooo(this);
        return this;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public C4912oo0o0oo0o0 m9663O0o0oO0o0o(Object obj) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11433O0o00O0o00);
        this.f11428O00ooO00oo = obj;
        return this;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public C4912oo0o0oo0o0 m9664O0oO0O0oO0(int i) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11433O0o00O0o00);
        this.f11427O000oO000o = i;
        return this;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int m9665oOOoooOOoo() {
        return this.f11430O0OOoO0OOo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Looper m9666oOoOoOoO() {
        return this.f11429O0O0oO0O0o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized boolean m9667oOooOoOooO(long j) {
        boolean z;
        try {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f11433O0o00O0o00);
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f11429O0O0oO0O0o.getThread() != Thread.currentThread());
            long jElapsedRealtime = this.f11438oOoOoOoO.elapsedRealtime() + j;
            while (true) {
                z = this.f11435O0o0oO0o0o;
                if (z || j <= 0) {
                    break;
                }
                this.f11438oOoOoOoO.onThreadBlocked();
                wait(j);
                j = jElapsedRealtime - this.f11438oOoOoOoO.elapsedRealtime();
            }
            if (!z) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f11434O0o0OO0o0O;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m9668oOooooOooo() {
        return this.f11432O0OooO0Ooo;
    }
}
