package p031O0oO0O0oO0;

import java.util.List;

/* renamed from: O0oO0űO0oO0ƙű.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f636O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f637O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final double f638oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final double f639oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f640oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final char f641oOooooOooo;

    public oOOoooOOoo(List list, char c, double d, double d2, String str, String str2) {
        this.f640oOooOoOooO = list;
        this.f641oOooooOooo = c;
        this.f639oOoOoOoO = d;
        this.f638oOOoooOOoo = d2;
        this.f636O000oO000o = str;
        this.f637O00ooO00oo = str2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m540oOoOoOoO(char c, String str, String str2) {
        return (((c * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public int hashCode() {
        return m540oOoOoOoO(this.f641oOooooOooo, this.f637O00ooO00oo, this.f636O000oO000o);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public List m541oOooOoOooO() {
        return this.f640oOooOoOooO;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public double m542oOooooOooo() {
        return this.f638oOOoooOOoo;
    }
}
