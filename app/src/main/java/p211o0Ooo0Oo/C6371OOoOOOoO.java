package p211o0Ooo0Oo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import p211o0Ooo0Oo.C6371OOoOOOoO;

/* renamed from: o0Ooəo0Ooٷə.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6371OOoOOOoO {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final Comparator f17216O0OOoO0OOo = new Comparator() { // from class: o0Ooəo0Ooٷə.OOOoźOOOoօź
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C6371OOoOOOoO.m16943oOooOoOooO((C6371OOoOOOoO.C6372oOooooOooo) obj, (C6371OOoOOOoO.C6372oOooooOooo) obj2);
        }
    };

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final Comparator f17217O0Oo0O0Oo0 = new Comparator() { // from class: o0Ooəo0Ooٷə.OOo0ŻOOo0૭Ż
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((C6371OOoOOOoO.C6372oOooooOooo) obj).f17225oOoOoOoO, ((C6371OOoOOOoO.C6372oOooooOooo) obj2).f17225oOoOoOoO);
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f17218O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f17219O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f17220O0O0oO0O0o;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f17223oOooOoOooO;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C6372oOooooOooo[] f17222oOoOoOoO = new C6372oOooooOooo[5];

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ArrayList f17224oOooooOooo = new ArrayList();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f17221oOOoooOOoo = -1;

    /* renamed from: o0Ooəo0Ooٷə.OOoOŽOOoOࣗŽ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C6372oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public float f17225oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int f17226oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f17227oOooooOooo;

        public C6372oOooooOooo() {
        }
    }

    public C6371OOoOOOoO(int i) {
        this.f17223oOooOoOooO = i;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ int m16943oOooOoOooO(C6372oOooooOooo c6372oOooooOooo, C6372oOooooOooo c6372oOooooOooo2) {
        return c6372oOooooOooo.f17226oOooOoOooO - c6372oOooooOooo2.f17226oOooOoOooO;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m16945O000oO000o() {
        if (this.f17221oOOoooOOoo != 0) {
            Collections.sort(this.f17224oOooooOooo, f17217O0Oo0O0Oo0);
            this.f17221oOOoooOOoo = 0;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float m16946O00ooO00oo(float f) {
        m16945O000oO000o();
        float f2 = f * this.f17219O00ooO00oo;
        int i = 0;
        for (int i2 = 0; i2 < this.f17224oOooooOooo.size(); i2++) {
            C6372oOooooOooo c6372oOooooOooo = (C6372oOooooOooo) this.f17224oOooooOooo.get(i2);
            i += c6372oOooooOooo.f17227oOooooOooo;
            if (i >= f2) {
                return c6372oOooooOooo.f17225oOoOoOoO;
            }
        }
        if (this.f17224oOooooOooo.isEmpty()) {
            return Float.NaN;
        }
        return ((C6372oOooooOooo) this.f17224oOooooOooo.get(r5.size() - 1)).f17225oOoOoOoO;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m16947O0O0oO0O0o() {
        this.f17224oOooooOooo.clear();
        this.f17221oOOoooOOoo = -1;
        this.f17218O000oO000o = 0;
        this.f17219O00ooO00oo = 0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m16948oOOoooOOoo() {
        if (this.f17221oOOoooOOoo != 1) {
            Collections.sort(this.f17224oOooooOooo, f17216O0OOoO0OOo);
            this.f17221oOOoooOOoo = 1;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m16949oOoOoOoO(int i, float f) {
        C6372oOooooOooo c6372oOooooOooo;
        m16948oOOoooOOoo();
        int i2 = this.f17220O0O0oO0O0o;
        if (i2 > 0) {
            C6372oOooooOooo[] c6372oOooooOoooArr = this.f17222oOoOoOoO;
            int i3 = i2 - 1;
            this.f17220O0O0oO0O0o = i3;
            c6372oOooooOooo = c6372oOooooOoooArr[i3];
        } else {
            c6372oOooooOooo = new C6372oOooooOooo();
        }
        int i4 = this.f17218O000oO000o;
        this.f17218O000oO000o = i4 + 1;
        c6372oOooooOooo.f17226oOooOoOooO = i4;
        c6372oOooooOooo.f17227oOooooOooo = i;
        c6372oOooooOooo.f17225oOoOoOoO = f;
        this.f17224oOooooOooo.add(c6372oOooooOooo);
        this.f17219O00ooO00oo += i;
        while (true) {
            int i5 = this.f17219O00ooO00oo;
            int i6 = this.f17223oOooOoOooO;
            if (i5 <= i6) {
                return;
            }
            int i7 = i5 - i6;
            C6372oOooooOooo c6372oOooooOooo2 = (C6372oOooooOooo) this.f17224oOooooOooo.get(0);
            int i8 = c6372oOooooOooo2.f17227oOooooOooo;
            if (i8 <= i7) {
                this.f17219O00ooO00oo -= i8;
                this.f17224oOooooOooo.remove(0);
                int i9 = this.f17220O0O0oO0O0o;
                if (i9 < 5) {
                    C6372oOooooOooo[] c6372oOooooOoooArr2 = this.f17222oOoOoOoO;
                    this.f17220O0O0oO0O0o = i9 + 1;
                    c6372oOooooOoooArr2[i9] = c6372oOooooOooo2;
                }
            } else {
                c6372oOooooOooo2.f17227oOooooOooo = i8 - i7;
                this.f17219O00ooO00oo -= i7;
            }
        }
    }
}
