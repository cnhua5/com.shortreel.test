package p121Oo0oOo0o;

import com.google.android.exoplayer2.upstream.cache.Cache;
import java.io.IOException;
import java.io.InterruptedIOException;
import p211o0Ooo0Oo.AbstractC6361O0OooO0Ooo;
import p211o0Ooo0Oo.O0o00O0o00;

/* renamed from: Oo0oɚOo0oϨɚ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O00ooO00oo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final byte[] f3335O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final oOooOoOooO f3336O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long f3337O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f3338O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f3339O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public volatile boolean f3340O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f3341oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0o00O0o00 f3342oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final com.google.android.exoplayer2.upstream.cache.oOooOoOooO f3343oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Cache f3344oOooooOooo;

    /* renamed from: Oo0oɚOo0oϨɚ.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        void onProgress(long j, long j2, long j3);
    }

    public O00ooO00oo(com.google.android.exoplayer2.upstream.cache.oOooOoOooO oooooooooo, O0o00O0o00 o0o00O0o00, byte[] bArr, oOooOoOooO oooooooooo2) {
        this.f3343oOooOoOooO = oooooooooo;
        this.f3344oOooooOooo = oooooooooo.m10095oOOoooOOoo();
        this.f3342oOoOoOoO = o0o00O0o00;
        this.f3335O000oO000o = bArr == null ? new byte[131072] : bArr;
        this.f3336O00ooO00oo = oooooooooo2;
        this.f3341oOOoooOOoo = oooooooooo.m10084O000oO000o().mo2764oOooOoOooO(o0o00O0o00);
        this.f3337O0O0oO0O0o = o0o00O0o00.f17158O0O0oO0O0o;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m2682O000oO000o(long j) {
        if (this.f3338O0OOoO0OOo == j) {
            return;
        }
        this.f3338O0OOoO0OOo = j;
        oOooOoOooO oooooooooo = this.f3336O00ooO00oo;
        if (oooooooooo != null) {
            oooooooooo.onProgress(m2686oOoOoOoO(), this.f3339O0Oo0O0Oo0, 0L);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long m2683O00ooO00oo(long j, long j2) throws IOException {
        long jMo9786oOooOoOooO;
        boolean z = true;
        boolean z2 = j + j2 == this.f3338O0OOoO0OOo || j2 == -1;
        if (j2 != -1) {
            try {
                jMo9786oOooOoOooO = this.f3343oOooOoOooO.mo9786oOooOoOooO(this.f3342oOoOoOoO.m16905oOooOoOooO().m16910O0OOoO0OOo(j).m16909O0O0oO0O0o(j2).m16916oOooOoOooO());
            } catch (IOException unused) {
                AbstractC6361O0OooO0Ooo.m16901oOooOoOooO(this.f3343oOooOoOooO);
            }
        } else {
            z = false;
            jMo9786oOooOoOooO = -1;
        }
        if (!z) {
            m2684O0O0oO0O0o();
            try {
                jMo9786oOooOoOooO = this.f3343oOooOoOooO.mo9786oOooOoOooO(this.f3342oOoOoOoO.m16905oOooOoOooO().m16910O0OOoO0OOo(j).m16909O0O0oO0O0o(-1L).m16916oOooOoOooO());
            } catch (IOException e) {
                AbstractC6361O0OooO0Ooo.m16901oOooOoOooO(this.f3343oOooOoOooO);
                throw e;
            }
        }
        if (z2 && jMo9786oOooOoOooO != -1) {
            try {
                m2682O000oO000o(jMo9786oOooOoOooO + j);
            } catch (IOException e2) {
                AbstractC6361O0OooO0Ooo.m16901oOooOoOooO(this.f3343oOooOoOooO);
                throw e2;
            }
        }
        int i = 0;
        int i2 = 0;
        while (i != -1) {
            m2684O0O0oO0O0o();
            com.google.android.exoplayer2.upstream.cache.oOooOoOooO oooooooooo = this.f3343oOooOoOooO;
            byte[] bArr = this.f3335O000oO000o;
            i = oooooooooo.read(bArr, 0, bArr.length);
            if (i != -1) {
                m2685oOOoooOOoo(i);
                i2 += i;
            }
        }
        if (z2) {
            m2682O000oO000o(j + i2);
        }
        this.f3343oOooOoOooO.close();
        return i2;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m2684O0O0oO0O0o() throws InterruptedIOException {
        if (this.f3340O0OooO0Ooo) {
            throw new InterruptedIOException();
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m2685oOOoooOOoo(long j) {
        this.f3339O0Oo0O0Oo0 += j;
        oOooOoOooO oooooooooo = this.f3336O00ooO00oo;
        if (oooooooooo != null) {
            oooooooooo.onProgress(m2686oOoOoOoO(), this.f3339O0Oo0O0Oo0, j);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long m2686oOoOoOoO() {
        long j = this.f3338O0OOoO0OOo;
        if (j == -1) {
            return -1L;
        }
        return j - this.f3342oOoOoOoO.f17158O0O0oO0O0o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m2687oOooOoOooO() throws InterruptedIOException {
        m2684O0O0oO0O0o();
        Cache cache = this.f3344oOooooOooo;
        String str = this.f3341oOOoooOOoo;
        O0o00O0o00 o0o00O0o00 = this.f3342oOoOoOoO;
        this.f3339O0Oo0O0Oo0 = cache.getCachedBytes(str, o0o00O0o00.f17158O0O0oO0O0o, o0o00O0o00.f17159O0OOoO0OOo);
        O0o00O0o00 o0o00O0o002 = this.f3342oOoOoOoO;
        long j = o0o00O0o002.f17159O0OOoO0OOo;
        if (j != -1) {
            this.f3338O0OOoO0OOo = o0o00O0o002.f17158O0O0oO0O0o + j;
        } else {
            long jM2738oOooOoOooO = O0Oo0O0Oo0.m2738oOooOoOooO(this.f3344oOooooOooo.getContentMetadata(this.f3341oOOoooOOoo));
            if (jM2738oOooOoOooO == -1) {
                jM2738oOooOoOooO = -1;
            }
            this.f3338O0OOoO0OOo = jM2738oOooOoOooO;
        }
        oOooOoOooO oooooooooo = this.f3336O00ooO00oo;
        if (oooooooooo != null) {
            oooooooooo.onProgress(m2686oOoOoOoO(), this.f3339O0Oo0O0Oo0, 0L);
        }
        while (true) {
            long j2 = this.f3338O0OOoO0OOo;
            if (j2 != -1 && this.f3337O0O0oO0O0o >= j2) {
                return;
            }
            m2684O0O0oO0O0o();
            long j3 = this.f3338O0OOoO0OOo;
            long cachedLength = this.f3344oOooooOooo.getCachedLength(this.f3341oOOoooOOoo, this.f3337O0O0oO0O0o, j3 == -1 ? Long.MAX_VALUE : j3 - this.f3337O0O0oO0O0o);
            if (cachedLength > 0) {
                this.f3337O0O0oO0O0o += cachedLength;
            } else {
                long j4 = -cachedLength;
                if (j4 == Long.MAX_VALUE) {
                    j4 = -1;
                }
                long j5 = this.f3337O0O0oO0O0o;
                this.f3337O0O0oO0O0o = j5 + m2683O00ooO00oo(j5, j4);
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m2688oOooooOooo() {
        this.f3340O0OooO0Ooo = true;
    }
}
