package p159OooOOooO;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* renamed from: OooOΙOooŌΙ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C1423oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f4639O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float f4640O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f4641O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f4642O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public oOooOoOooO f4643O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f4644oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f4645oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public SparseBooleanArray f4646oOooOoOooO = new SparseBooleanArray();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public SparseArray f4647oOooooOooo = new SparseArray();

    /* renamed from: OooOΙOooŌΙ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        void mo4021oOOoooOOoo(int i, int i2, float f, boolean z);

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        void mo4022oOoOoOoO(int i, int i2);

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo4023oOooOoOooO(int i, int i2, float f, boolean z);

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        void mo4024oOooooOooo(int i, int i2);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int m4008O000oO000o() {
        return this.f4644oOOoooOOoo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int m4009O00ooO00oo() {
        return this.f4641O0O0oO0O0o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int m4010O0O0oO0O0o() {
        return this.f4645oOoOoOoO;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m4011O0OOoO0OOo(int i) {
        this.f4641O0O0oO0O0o = i;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m4012O0Oo0O0Oo0(int i, float f, int i2) {
        boolean z;
        Float fValueOf = Float.valueOf(0.0f);
        float f2 = i + f;
        float f3 = this.f4640O00ooO00oo;
        boolean z2 = f3 <= f2;
        if (this.f4641O0O0oO0O0o == 0) {
            for (int i3 = 0; i3 < this.f4645oOoOoOoO; i3++) {
                if (i3 != this.f4644oOOoooOOoo) {
                    if (!this.f4646oOooOoOooO.get(i3)) {
                        m4019oOooOoOooO(i3);
                    }
                    if (((Float) this.f4647oOooooOooo.get(i3, fValueOf)).floatValue() != 1.0f) {
                        m4018oOoOoOoO(i3, 1.0f, false, true);
                    }
                }
            }
            m4020oOooooOooo(this.f4644oOOoooOOoo, 1.0f, false, true);
            m4017oOOoooOOoo(this.f4644oOOoooOOoo);
        } else {
            if (f2 == f3) {
                return;
            }
            int i4 = i + 1;
            if (f == 0.0f && z2) {
                i4 = i - 1;
                z = false;
            } else {
                z = true;
            }
            for (int i5 = 0; i5 < this.f4645oOoOoOoO; i5++) {
                if (i5 != i && i5 != i4 && ((Float) this.f4647oOooooOooo.get(i5, fValueOf)).floatValue() != 1.0f) {
                    m4018oOoOoOoO(i5, 1.0f, z2, true);
                }
            }
            if (!z) {
                float f4 = 1.0f - f;
                m4018oOoOoOoO(i4, f4, true, false);
                m4020oOooooOooo(i, f4, true, false);
            } else if (z2) {
                m4018oOoOoOoO(i, f, true, false);
                m4020oOooooOooo(i4, f, true, false);
            } else {
                float f5 = 1.0f - f;
                m4018oOoOoOoO(i4, f5, false, false);
                m4020oOooooOooo(i, f5, false, false);
            }
        }
        this.f4640O00ooO00oo = f2;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m4013O0OooO0Ooo(int i) {
        this.f4639O000oO000o = this.f4644oOOoooOOoo;
        this.f4644oOOoooOOoo = i;
        m4017oOOoooOOoo(i);
        for (int i2 = 0; i2 < this.f4645oOoOoOoO; i2++) {
            if (i2 != this.f4644oOOoooOOoo && !this.f4646oOooOoOooO.get(i2)) {
                m4019oOooOoOooO(i2);
            }
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m4014O0o00O0o00(oOooOoOooO oooooooooo) {
        this.f4643O0Oo0O0Oo0 = oooooooooo;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m4015O0o0OO0o0O(boolean z) {
        this.f4642O0OOoO0OOo = z;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m4016O0o0oO0o0o(int i) {
        this.f4645oOoOoOoO = i;
        this.f4646oOooOoOooO.clear();
        this.f4647oOooooOooo.clear();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m4017oOOoooOOoo(int i) {
        oOooOoOooO oooooooooo = this.f4643O0Oo0O0Oo0;
        if (oooooooooo != null) {
            oooooooooo.mo4022oOoOoOoO(i, this.f4645oOoOoOoO);
        }
        this.f4646oOooOoOooO.put(i, false);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m4018oOoOoOoO(int i, float f, boolean z, boolean z2) {
        if (!this.f4642O0OOoO0OOo && i != this.f4639O000oO000o && this.f4641O0O0oO0O0o != 1) {
            int i2 = this.f4644oOOoooOOoo;
            if (((i != i2 - 1 && i != i2 + 1) || ((Float) this.f4647oOooooOooo.get(i, Float.valueOf(0.0f))).floatValue() == 1.0f) && !z2) {
                return;
            }
        }
        oOooOoOooO oooooooooo = this.f4643O0Oo0O0Oo0;
        if (oooooooooo != null) {
            oooooooooo.mo4021oOOoooOOoo(i, this.f4645oOoOoOoO, f, z);
        }
        this.f4647oOooooOooo.put(i, Float.valueOf(f));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m4019oOooOoOooO(int i) {
        oOooOoOooO oooooooooo = this.f4643O0Oo0O0Oo0;
        if (oooooooooo != null) {
            oooooooooo.mo4024oOooooOooo(i, this.f4645oOoOoOoO);
        }
        this.f4646oOooOoOooO.put(i, true);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m4020oOooooOooo(int i, float f, boolean z, boolean z2) {
        if (this.f4642O0OOoO0OOo || i == this.f4644oOOoooOOoo || this.f4641O0O0oO0O0o == 1 || z2) {
            oOooOoOooO oooooooooo = this.f4643O0Oo0O0Oo0;
            if (oooooooooo != null) {
                oooooooooo.mo4023oOooOoOooO(i, this.f4645oOoOoOoO, f, z);
            }
            this.f4647oOooooOooo.put(i, Float.valueOf(1.0f - f));
        }
    }
}
