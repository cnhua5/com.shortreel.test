package p294oo0O0oo0O0;

import com.fasterxml.jackson.core.util.oOoOoOoO;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: oo0O0ǲoo0O0෯ǲ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOooOoOooO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int[] f18527O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f18528O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f18529O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f18530O0Oo0O0Oo0;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int f18532O0o00O0o00;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f18535oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final AtomicReference f18537oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f18536oOooOoOooO = null;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f18531O0OooO0Ooo = 0;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean f18533O0o0OO0o0O = true;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOoOoOoO f18534oOOoooOOoo = null;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean f18526O000oO000o = true;

    /* renamed from: oo0O0ǲoo0O0෯ǲ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static final class C0710oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final String[] f18538O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final int f18539O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final int f18540O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int[] f18541oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f18542oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f18543oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f18544oOooooOooo;

        public C0710oOooOoOooO(int i, int i2, int i3, int[] iArr, String[] strArr, int i4, int i5) {
            this.f18543oOooOoOooO = i;
            this.f18544oOooooOooo = i2;
            this.f18542oOoOoOoO = i3;
            this.f18541oOOoooOOoo = iArr;
            this.f18538O000oO000o = strArr;
            this.f18539O00ooO00oo = i4;
            this.f18540O0O0oO0O0o = i5;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static C0710oOooOoOooO m18564oOooOoOooO(int i) {
            int i2 = i << 3;
            return new C0710oOooOoOooO(i, 0, oOooOoOooO.m18557oOooOoOooO(i), new int[i2], new String[i << 1], i2 - i, i2);
        }
    }

    public oOooOoOooO(int i, int i2) {
        this.f18535oOoOoOoO = i2;
        int i3 = 16;
        if (i < 16) {
            i = i3;
        } else if (((i - 1) & i) != 0) {
            while (i3 < i) {
                i3 += i3;
            }
            i = i3;
        }
        this.f18537oOooooOooo = new AtomicReference(C0710oOooOoOooO.m18564oOooOoOooO(i));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOooOoOooO m18555oOOoooOOoo(int i) {
        return new oOooOoOooO(64, i);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static oOooOoOooO m18556oOoOoOoO() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return m18555oOOoooOOoo((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m18557oOooOoOooO(int i) {
        int i2 = i >> 2;
        if (i2 < 64) {
            return 4;
        }
        if (i2 <= 256) {
            return 5;
        }
        return i2 <= 1024 ? 6 : 7;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int m18558O000oO000o() {
        int i = this.f18529O0OOoO0OOo;
        int i2 = 0;
        for (int i3 = 3; i3 < i; i3 += 4) {
            if (this.f18527O00ooO00oo[i3] != 0) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int m18559O00ooO00oo() {
        int i = this.f18530O0Oo0O0Oo0;
        int i2 = 0;
        for (int i3 = this.f18529O0OOoO0OOo + 3; i3 < i; i3 += 4) {
            if (this.f18527O00ooO00oo[i3] != 0) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int m18560O0O0oO0O0o() {
        return (this.f18532O0o00O0o00 - m18563oOooooOooo()) >> 2;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int m18561O0OOoO0OOo() {
        int i = this.f18530O0Oo0O0Oo0 + 3;
        int i2 = this.f18528O0O0oO0O0o + i;
        int i3 = 0;
        while (i < i2) {
            if (this.f18527O00ooO00oo[i] != 0) {
                i3++;
            }
            i += 4;
        }
        return i3;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int m18562O0Oo0O0Oo0() {
        int i = this.f18528O0O0oO0O0o << 3;
        int i2 = 0;
        for (int i3 = 3; i3 < i; i3 += 4) {
            if (this.f18527O00ooO00oo[i3] != 0) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int m18563oOooooOooo() {
        int i = this.f18528O0O0oO0O0o;
        return (i << 3) - i;
    }

    public String toString() {
        int iM18558O000oO000o = m18558O000oO000o();
        int iM18559O00ooO00oo = m18559O00ooO00oo();
        int iM18561O0OOoO0OOo = m18561O0OOoO0OOo();
        int iM18560O0O0oO0O0o = m18560O0O0oO0O0o();
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", oOooOoOooO.class.getName(), Integer.valueOf(this.f18531O0OooO0Ooo), Integer.valueOf(this.f18528O0O0oO0O0o), Integer.valueOf(iM18558O000oO000o), Integer.valueOf(iM18559O00ooO00oo), Integer.valueOf(iM18561O0OOoO0OOo), Integer.valueOf(iM18560O0O0oO0O0o), Integer.valueOf(iM18558O000oO000o + iM18559O00ooO00oo + iM18561O0OOoO0OOo + iM18560O0O0oO0O0o), Integer.valueOf(m18562O0Oo0O0Oo0()));
    }
}
