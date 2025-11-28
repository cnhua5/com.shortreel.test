package p110Oo0OOo0O;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import java.util.Arrays;
import java.util.Comparator;
import p120Oo0oOo0o.OoOoOOoOoO;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo0OɗOo0Oકɗ.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1180oOoOoOoO implements O0ooO0oo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final C4857o0o0o0o0[] f3082O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long[] f3083O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f3084O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f3085oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int[] f3086oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final OoOoOOoOoO f3087oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f3088oOooooOooo;

    public AbstractC1180oOoOoOoO(OoOoOOoOoO ooOoOOoOoO, int[] iArr, int i) {
        int i2 = 0;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(iArr.length > 0);
        this.f3085oOOoooOOoo = i;
        this.f3087oOooOoOooO = (OoOoOOoOoO) AbstractC6466oOooOoOooO.m17693O000oO000o(ooOoOOoOoO);
        int length = iArr.length;
        this.f3088oOooooOooo = length;
        this.f3082O000oO000o = new C4857o0o0o0o0[length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            this.f3082O000oO000o[i3] = ooOoOOoOoO.m2670oOoOoOoO(iArr[i3]);
        }
        Arrays.sort(this.f3082O000oO000o, new Comparator() { // from class: Oo0OɗOo0Oકɗ.oOoooĚoOoooюĚ
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC1180oOoOoOoO.m2511oOooOoOooO((C4857o0o0o0o0) obj, (C4857o0o0o0o0) obj2);
            }
        });
        this.f3086oOoOoOoO = new int[this.f3088oOooooOooo];
        while (true) {
            int i4 = this.f3088oOooooOooo;
            if (i2 >= i4) {
                this.f3083O00ooO00oo = new long[i4];
                return;
            } else {
                this.f3086oOoOoOoO[i2] = ooOoOOoOoO.m2669oOOoooOOoo(this.f3082O000oO000o[i2]);
                i2++;
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ int m2511oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0, C4857o0o0o0o0 c4857o0o0o0o02) {
        return c4857o0o0o0o02.f10916O0o00O0o00 - c4857o0o0o0o0.f10916O0o00O0o00;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC1180oOoOoOoO abstractC1180oOoOoOoO = (AbstractC1180oOoOoOoO) obj;
            if (this.f3087oOooOoOooO == abstractC1180oOoOoOoO.f3087oOooOoOooO && Arrays.equals(this.f3086oOoOoOoO, abstractC1180oOoOoOoO.f3086oOoOoOoO)) {
                return true;
            }
        }
        return false;
    }

    @Override // p110Oo0OOo0O.OOo0OOo0
    public final C4857o0o0o0o0 getFormat(int i) {
        return this.f3082O000oO000o[i];
    }

    @Override // p110Oo0OOo0O.OOo0OOo0
    public final int getIndexInTrackGroup(int i) {
        return this.f3086oOoOoOoO[i];
    }

    @Override // p110Oo0OOo0O.O0ooO0oo
    public final C4857o0o0o0o0 getSelectedFormat() {
        return this.f3082O000oO000o[getSelectedIndex()];
    }

    @Override // p110Oo0OOo0O.OOo0OOo0
    public final OoOoOOoOoO getTrackGroup() {
        return this.f3087oOooOoOooO;
    }

    public int hashCode() {
        if (this.f3084O0O0oO0O0o == 0) {
            this.f3084O0O0oO0O0o = (System.identityHashCode(this.f3087oOooOoOooO) * 31) + Arrays.hashCode(this.f3086oOoOoOoO);
        }
        return this.f3084O0O0oO0O0o;
    }

    @Override // p110Oo0OOo0O.OOo0OOo0
    public final int indexOf(int i) {
        for (int i2 = 0; i2 < this.f3088oOooooOooo; i2++) {
            if (this.f3086oOoOoOoO[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p110Oo0OOo0O.OOo0OOo0
    public final int length() {
        return this.f3086oOoOoOoO.length;
    }

    @Override // p110Oo0OOo0O.O0ooO0oo
    public void disable() {
    }

    @Override // p110Oo0OOo0O.O0ooO0oo
    public void enable() {
    }

    @Override // p110Oo0OOo0O.O0ooO0oo
    public void onPlaybackSpeed(float f) {
    }
}
