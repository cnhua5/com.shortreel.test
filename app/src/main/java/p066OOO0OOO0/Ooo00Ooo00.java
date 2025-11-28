package p066OOO0OOO0;

import android.util.SparseArray;
import java.util.Collections;
import java.util.List;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOO0ȻOOO0ůȻ.Ooo00ƕOoo00ชƕ, reason: invalid class name */
/* loaded from: classes4.dex */
public interface Ooo00Ooo00 {

    /* renamed from: OOO0ȻOOO0ůȻ.Ooo00ƕOoo00ชƕ$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public String f2040O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f2041oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f2042oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f2043oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f2044oOooooOooo;

        public oOOoooOOoo(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final void m1494oOOoooOOoo() {
            if (this.f2041oOOoooOOoo == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int m1495oOoOoOoO() {
            m1494oOOoooOOoo();
            return this.f2041oOOoooOOoo;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m1496oOooOoOooO() {
            int i = this.f2041oOOoooOOoo;
            this.f2041oOOoooOOoo = i == Integer.MIN_VALUE ? this.f2044oOooooOooo : i + this.f2042oOoOoOoO;
            this.f2040O000oO000o = this.f2043oOooOoOooO + this.f2041oOOoooOOoo;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String m1497oOooooOooo() {
            m1494oOOoooOOoo();
            return this.f2040O000oO000o;
        }

        public oOOoooOOoo(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                str = i + "/";
            } else {
                str = "";
            }
            this.f2043oOooOoOooO = str;
            this.f2044oOooooOooo = i2;
            this.f2042oOoOoOoO = i3;
            this.f2041oOOoooOOoo = Integer.MIN_VALUE;
            this.f2040O000oO000o = "";
        }
    }

    /* renamed from: OOO0ȻOOO0ůȻ.Ooo00ƕOoo00ชƕ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
        SparseArray createInitialPayloadReaders();

        /* renamed from: oOooOęoOooOၑę */
        Ooo00Ooo00 mo1364oOooOoOooO(int i, C1077oOooooOooo c1077oOooooOooo);
    }

    /* renamed from: OOO0ȻOOO0ůȻ.Ooo00ƕOoo00ชƕ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public static final class C1076oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final byte[] f2045oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f2046oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f2047oOooooOooo;

        public C1076oOooOoOooO(String str, int i, byte[] bArr) {
            this.f2046oOooOoOooO = str;
            this.f2047oOooooOooo = i;
            this.f2045oOoOoOoO = bArr;
        }
    }

    /* renamed from: OOO0ȻOOO0ůȻ.Ooo00ƕOoo00ชƕ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1077oOooooOooo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final byte[] f2048oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final List f2049oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f2050oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final String f2051oOooooOooo;

        public C1077oOooooOooo(int i, String str, List list, byte[] bArr) {
            this.f2050oOooOoOooO = i;
            this.f2051oOooooOooo = str;
            this.f2049oOoOoOoO = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
            this.f2048oOOoooOOoo = bArr;
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    void mo1435oOooOoOooO(p232o0ooo0oo.Ooo00Ooo00 ooo00Ooo00, InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, oOOoooOOoo oooooooooo);

    /* renamed from: oOoooĚoOoooюĚ */
    void mo1436oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i);

    void seek();
}
