package p121Oo0oOo0o;

import java.io.File;

/* renamed from: Oo0oɚOo0oϨɚ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O000oO000o implements Comparable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long f3329O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long f3330O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean f3331O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final File f3332O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final long f3333O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f3334oOOoooOOoo;

    public O000oO000o(String str, long j, long j2, long j3, File file) {
        this.f3334oOOoooOOoo = str;
        this.f3329O000oO000o = j;
        this.f3330O00ooO00oo = j2;
        this.f3331O0O0oO0O0o = file != null;
        this.f3332O0OOoO0OOo = file;
        this.f3333O0Oo0O0Oo0 = j3;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m2679oOoOoOoO() {
        return this.f3330O00ooO00oo == -1;
    }

    @Override // java.lang.Comparable
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(O000oO000o o000oO000o) {
        if (!this.f3334oOOoooOOoo.equals(o000oO000o.f3334oOOoooOOoo)) {
            return this.f3334oOOoooOOoo.compareTo(o000oO000o.f3334oOOoooOOoo);
        }
        long j = this.f3329O000oO000o - o000oO000o.f3329O000oO000o;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m2681oOooooOooo() {
        return !this.f3331O0O0oO0O0o;
    }

    public String toString() {
        return "[" + this.f3329O000oO000o + ", " + this.f3330O00ooO00oo + "]";
    }
}
