package p140OoOoOoOo;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import java.util.Arrays;
import p211o0Ooo0Oo.O00ooO00oo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OoOoȮOoOoՏȮ.OoO0ƊOoO0јƊ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC1325OoO0OoO0 {

    /* renamed from: OoOoȮOoOoՏȮ.OoO0ƊOoO0јƊ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f4114oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f4115oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f4116oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final byte[] f4117oOooooOooo;

        public oOooOoOooO(int i, byte[] bArr, int i2, int i3) {
            this.f4116oOooOoOooO = i;
            this.f4117oOooooOooo = bArr;
            this.f4115oOoOoOoO = i2;
            this.f4114oOOoooOOoo = i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && oOooOoOooO.class == obj.getClass()) {
                oOooOoOooO oooooooooo = (oOooOoOooO) obj;
                if (this.f4116oOooOoOooO == oooooooooo.f4116oOooOoOooO && this.f4115oOoOoOoO == oooooooooo.f4115oOoOoOoO && this.f4114oOOoooOOoo == oooooooooo.f4114oOOoooOOoo && Arrays.equals(this.f4117oOooooOooo, oooooooooo.f4117oOooooOooo)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f4116oOooOoOooO * 31) + Arrays.hashCode(this.f4117oOooooOooo)) * 31) + this.f4115oOoOoOoO) * 31) + this.f4114oOOoooOOoo;
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    void mo3389O000oO000o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    default int m3444O00ooO00oo(O00ooO00oo o00ooO00oo, int i, boolean z) {
        return mo3392oOooooOooo(o00ooO00oo, i, z, 0);
    }

    /* renamed from: oOOooşoOOooವş */
    void mo3390oOOoooOOoo(long j, int i, int i2, int i3, oOooOoOooO oooooooooo);

    /* renamed from: oOoOŞoOoO๓Ş */
    void mo3391oOoOoOoO(C4857o0o0o0o0 c4857o0o0o0o0);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    default void m3445oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        mo3389O000oO000o(c6454Oo0oOOo0oO, i, 0);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    int mo3392oOooooOooo(O00ooO00oo o00ooO00oo, int i, boolean z, int i2);
}
