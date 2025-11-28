package p232o0ooo0oo;

import android.util.SparseBooleanArray;

/* renamed from: o0ooɜo0ooșɜ.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6440O0o0OO0o0O {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final SparseBooleanArray f17572oOooOoOooO;

    /* renamed from: o0ooɜo0ooșɜ.O0o0OŮO0o0OࢎŮ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6441oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final SparseBooleanArray f17573oOooOoOooO = new SparseBooleanArray();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean f17574oOooooOooo;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public C6440O0o0OO0o0O m17386O000oO000o() {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f17574oOooooOooo);
            this.f17574oOooooOooo = true;
            return new C6440O0o0OO0o0O(this.f17573oOooOoOooO);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public C6441oOooooOooo m17387oOOoooOOoo(int i, boolean z) {
            return z ? m17389oOooOoOooO(i) : this;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public C6441oOooooOooo m17388oOoOoOoO(int... iArr) {
            for (int i : iArr) {
                m17389oOooOoOooO(i);
            }
            return this;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public C6441oOooooOooo m17389oOooOoOooO(int i) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f17574oOooooOooo);
            this.f17573oOooOoOooO.append(i, true);
            return this;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public C6441oOooooOooo m17390oOooooOooo(C6440O0o0OO0o0O c6440O0o0OO0o0O) {
            for (int i = 0; i < c6440O0o0OO0o0O.m17383oOoOoOoO(); i++) {
                m17389oOooOoOooO(c6440O0o0OO0o0O.m17385oOooooOooo(i));
            }
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6440O0o0OO0o0O)) {
            return false;
        }
        C6440O0o0OO0o0O c6440O0o0OO0o0O = (C6440O0o0OO0o0O) obj;
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 24) {
            return this.f17572oOooOoOooO.equals(c6440O0o0OO0o0O.f17572oOooOoOooO);
        }
        if (m17383oOoOoOoO() != c6440O0o0OO0o0O.m17383oOoOoOoO()) {
            return false;
        }
        for (int i = 0; i < m17383oOoOoOoO(); i++) {
            if (m17385oOooooOooo(i) != c6440O0o0OO0o0O.m17385oOooooOooo(i)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 24) {
            return this.f17572oOooOoOooO.hashCode();
        }
        int iM17383oOoOoOoO = m17383oOoOoOoO();
        for (int i = 0; i < m17383oOoOoOoO(); i++) {
            iM17383oOoOoOoO = (iM17383oOoOoOoO * 31) + m17385oOooooOooo(i);
        }
        return iM17383oOoOoOoO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m17383oOoOoOoO() {
        return this.f17572oOooOoOooO.size();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m17384oOooOoOooO(int i) {
        return this.f17572oOooOoOooO.get(i);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m17385oOooooOooo(int i) {
        AbstractC6466oOooOoOooO.m17700oOoOoOoO(i, 0, m17383oOoOoOoO());
        return this.f17572oOooOoOooO.keyAt(i);
    }

    public C6440O0o0OO0o0O(SparseBooleanArray sparseBooleanArray) {
        this.f17572oOooOoOooO = sparseBooleanArray;
    }
}
