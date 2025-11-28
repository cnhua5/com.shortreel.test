package p092OOooOOoo;

import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOooȹOOooપȹ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1135oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f2597oOooOoOooO;

    /* renamed from: OOooȹOOooપȹ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static final class C0025oOooOoOooO extends AbstractC1135oOooOoOooO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final List f2598oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final List f2599oOoOoOoO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f2600oOooooOooo;

        public C0025oOooOoOooO(int i, long j) {
            super(i);
            this.f2600oOooooOooo = j;
            this.f2599oOoOoOoO = new ArrayList();
            this.f2598oOOoooOOoo = new ArrayList();
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void m2021O000oO000o(oOooooOooo oooooooooo) {
            this.f2599oOoOoOoO.add(oooooooooo);
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public C0025oOooOoOooO m2022O00ooO00oo(int i) {
            int size = this.f2598oOOoooOOoo.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0025oOooOoOooO c0025oOooOoOooO = (C0025oOooOoOooO) this.f2598oOOoooOOoo.get(i2);
                if (c0025oOooOoOooO.f2597oOooOoOooO == i) {
                    return c0025oOooOoOooO;
                }
            }
            return null;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public oOooooOooo m2023O0O0oO0O0o(int i) {
            int size = this.f2599oOoOoOoO.size();
            for (int i2 = 0; i2 < size; i2++) {
                oOooooOooo oooooooooo = (oOooooOooo) this.f2599oOoOoOoO.get(i2);
                if (oooooooooo.f2597oOooOoOooO == i) {
                    return oooooooooo;
                }
            }
            return null;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public void m2024oOOoooOOoo(C0025oOooOoOooO c0025oOooOoOooO) {
            this.f2598oOOoooOOoo.add(c0025oOooOoOooO);
        }

        @Override // p092OOooOOoo.AbstractC1135oOooOoOooO
        public String toString() {
            return AbstractC1135oOooOoOooO.m2019oOooOoOooO(this.f2597oOooOoOooO) + " leaves: " + Arrays.toString(this.f2599oOoOoOoO.toArray()) + " containers: " + Arrays.toString(this.f2598oOOoooOOoo.toArray());
        }
    }

    /* renamed from: OOooȹOOooપȹ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static final class oOooooOooo extends AbstractC1135oOooOoOooO {

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final C6454Oo0oOOo0oO f2601oOooooOooo;

        public oOooooOooo(int i, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
            super(i);
            this.f2601oOooooOooo = c6454Oo0oOOo0oO;
        }
    }

    public AbstractC1135oOooOoOooO(int i) {
        this.f2597oOooOoOooO = i;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m2018oOoOoOoO(int i) {
        return (i >> 24) & 255;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m2019oOooOoOooO(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m2020oOooooOooo(int i) {
        return i & ViewCompat.MEASURED_SIZE_MASK;
    }

    public String toString() {
        return m2019oOooOoOooO(this.f2597oOooOoOooO);
    }
}
