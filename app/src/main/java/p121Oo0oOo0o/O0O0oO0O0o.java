package p121Oo0oOo0o;

import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo0oɚOo0oϨɚ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0O0oO0O0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public O0o00O0o00 f3345O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ArrayList f3346oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final TreeSet f3347oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f3348oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f3349oOooooOooo;

    /* renamed from: Oo0oɚOo0oϨɚ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final long f3350oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f3351oOooooOooo;

        public oOooOoOooO(long j, long j2) {
            this.f3350oOooOoOooO = j;
            this.f3351oOooooOooo = j2;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean m2702oOooOoOooO(long j, long j2) {
            long j3 = this.f3351oOooooOooo;
            if (j3 == -1) {
                return j >= this.f3350oOooOoOooO;
            }
            if (j2 == -1) {
                return false;
            }
            long j4 = this.f3350oOooOoOooO;
            return j4 <= j && j + j2 <= j4 + j3;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean m2703oOooooOooo(long j, long j2) {
            long j3 = this.f3350oOooOoOooO;
            if (j3 > j) {
                return j2 == -1 || j + j2 > j3;
            }
            long j4 = this.f3351oOooooOooo;
            return j4 == -1 || j3 + j4 > j;
        }
    }

    public O0O0oO0O0o(int i, String str) {
        this(i, str, O0o00O0o00.f3372oOoOoOoO);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public C1220O0o0oO0o0o m2689O000oO000o(long j, long j2) {
        C1220O0o0oO0o0o c1220O0o0oO0o0oM2759O0OOoO0OOo = C1220O0o0oO0o0o.m2759O0OOoO0OOo(this.f3349oOooooOooo, j);
        C1220O0o0oO0o0o c1220O0o0oO0o0o = (C1220O0o0oO0o0o) this.f3347oOoOoOoO.floor(c1220O0o0oO0o0oM2759O0OOoO0OOo);
        if (c1220O0o0oO0o0o != null && c1220O0o0oO0o0o.f3329O000oO000o + c1220O0o0oO0o0o.f3330O00ooO00oo > j) {
            return c1220O0o0oO0o0o;
        }
        C1220O0o0oO0o0o c1220O0o0oO0o0o2 = (C1220O0o0oO0o0o) this.f3347oOoOoOoO.ceiling(c1220O0o0oO0o0oM2759O0OOoO0OOo);
        if (c1220O0o0oO0o0o2 != null) {
            long j3 = c1220O0o0oO0o0o2.f3329O000oO000o - j;
            j2 = j2 == -1 ? j3 : Math.min(j3, j2);
        }
        return C1220O0o0oO0o0o.m2758O0O0oO0O0o(this.f3349oOooooOooo, j, j2);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public TreeSet m2690O00ooO00oo() {
        return this.f3347oOoOoOoO;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean m2691O0O0oO0O0o() {
        return this.f3347oOoOoOoO.isEmpty();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean m2692O0OOoO0OOo(long j, long j2) {
        for (int i = 0; i < this.f3346oOOoooOOoo.size(); i++) {
            if (((oOooOoOooO) this.f3346oOOoooOOoo.get(i)).m2702oOooOoOooO(j, j2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean m2693O0Oo0O0Oo0() {
        return this.f3346oOOoooOOoo.isEmpty();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean m2694O0OooO0Ooo(long j, long j2) {
        for (int i = 0; i < this.f3346oOOoooOOoo.size(); i++) {
            if (((oOooOoOooO) this.f3346oOOoooOOoo.get(i)).m2703oOooooOooo(j, j2)) {
                return false;
            }
        }
        this.f3346oOOoooOOoo.add(new oOooOoOooO(j, j2));
        return true;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean m2695O0o00O0o00(O000oO000o o000oO000o) {
        if (!this.f3347oOoOoOoO.remove(o000oO000o)) {
            return false;
        }
        File file = o000oO000o.f3332O0OOoO0OOo;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public C1220O0o0oO0o0o m2696O0o0OO0o0O(C1220O0o0oO0o0o c1220O0o0oO0o0o, long j, boolean z) {
        long j2;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f3347oOoOoOoO.remove(c1220O0o0oO0o0o));
        File file = (File) AbstractC6466oOooOoOooO.m17693O000oO000o(c1220O0o0oO0o0o.f3332O0OOoO0OOo);
        if (z) {
            j2 = j;
            File fileM2760O0Oo0O0Oo0 = C1220O0o0oO0o0o.m2760O0Oo0O0Oo0((File) AbstractC6466oOooOoOooO.m17693O000oO000o(file.getParentFile()), this.f3348oOooOoOooO, c1220O0o0oO0o0o.f3329O000oO000o, j2);
            if (file.renameTo(fileM2760O0Oo0O0Oo0)) {
                file = fileM2760O0Oo0O0Oo0;
            } else {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("CachedContent", "Failed to rename " + file + " to " + fileM2760O0Oo0O0Oo0);
            }
        } else {
            j2 = j;
        }
        C1220O0o0oO0o0o c1220O0o0oO0o0oM2762oOOoooOOoo = c1220O0o0oO0o0o.m2762oOOoooOOoo(file, j2);
        this.f3347oOoOoOoO.add(c1220O0o0oO0o0oM2762oOOoooOOoo);
        return c1220O0o0oO0o0oM2762oOOoooOOoo;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m2697O0o0oO0o0o(long j) {
        for (int i = 0; i < this.f3346oOOoooOOoo.size(); i++) {
            if (((oOooOoOooO) this.f3346oOOoooOOoo.get(i)).f3350oOooOoOooO == j) {
                this.f3346oOOoooOOoo.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && O0O0oO0O0o.class == obj.getClass()) {
            O0O0oO0O0o o0O0oO0O0o = (O0O0oO0O0o) obj;
            if (this.f3348oOooOoOooO == o0O0oO0O0o.f3348oOooOoOooO && this.f3349oOooooOooo.equals(o0O0oO0O0o.f3349oOooooOooo) && this.f3347oOoOoOoO.equals(o0O0oO0O0o.f3347oOoOoOoO) && this.f3345O000oO000o.equals(o0O0oO0O0o.f3345O000oO000o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f3348oOooOoOooO * 31) + this.f3349oOooooOooo.hashCode()) * 31) + this.f3345O000oO000o.hashCode();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public O0o00O0o00 m2698oOOoooOOoo() {
        return this.f3345O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long m2699oOoOoOoO(long j, long j2) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(j >= 0);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(j2 >= 0);
        C1220O0o0oO0o0o c1220O0o0oO0o0oM2689O000oO000o = m2689O000oO000o(j, j2);
        if (c1220O0o0oO0o0oM2689O000oO000o.m2681oOooooOooo()) {
            return -Math.min(c1220O0o0oO0o0oM2689O000oO000o.m2679oOoOoOoO() ? Long.MAX_VALUE : c1220O0o0oO0o0oM2689O000oO000o.f3330O00ooO00oo, j2);
        }
        long j3 = j + j2;
        long j4 = j3 >= 0 ? j3 : Long.MAX_VALUE;
        long jMax = c1220O0o0oO0o0oM2689O000oO000o.f3329O000oO000o + c1220O0o0oO0o0oM2689O000oO000o.f3330O00ooO00oo;
        if (jMax < j4) {
            for (C1220O0o0oO0o0o c1220O0o0oO0o0o : this.f3347oOoOoOoO.tailSet(c1220O0o0oO0o0oM2689O000oO000o, false)) {
                long j5 = c1220O0o0oO0o0o.f3329O000oO000o;
                if (j5 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j5 + c1220O0o0oO0o0o.f3330O00ooO00oo);
                if (jMax >= j4) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j2);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m2700oOooOoOooO(C1220O0o0oO0o0o c1220O0o0oO0o0o) {
        this.f3347oOoOoOoO.add(c1220O0o0oO0o0o);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m2701oOooooOooo(C1218O0OooO0Ooo c1218O0OooO0Ooo) {
        this.f3345O000oO000o = this.f3345O000oO000o.m2753O000oO000o(c1218O0OooO0Ooo);
        return !r2.equals(r0);
    }

    public O0O0oO0O0o(int i, String str, O0o00O0o00 o0o00O0o00) {
        this.f3348oOooOoOooO = i;
        this.f3349oOooooOooo = str;
        this.f3345O000oO000o = o0o00O0o00;
        this.f3347oOoOoOoO = new TreeSet();
        this.f3346oOOoooOOoo = new ArrayList();
    }
}
