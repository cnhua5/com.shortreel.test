package p039O0ooOO0ooO;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: O0ooOȬO0ooOࡈȬ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0O0oO0O0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f994O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f995oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C4857o0o0o0o0 f996oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f997oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C4857o0o0o0o0 f998oOooooOooo;

    public O0O0oO0O0o(String str, C4857o0o0o0o0 c4857o0o0o0o0, C4857o0o0o0o0 c4857o0o0o0o02, int i, int i2) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i == 0 || i2 == 0);
        this.f997oOooOoOooO = AbstractC6466oOooOoOooO.m17699oOOoooOOoo(str);
        this.f998oOooooOooo = (C4857o0o0o0o0) AbstractC6466oOooOoOooO.m17693O000oO000o(c4857o0o0o0o0);
        this.f996oOoOoOoO = (C4857o0o0o0o0) AbstractC6466oOooOoOooO.m17693O000oO000o(c4857o0o0o0o02);
        this.f995oOOoooOOoo = i;
        this.f994O000oO000o = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && O0O0oO0O0o.class == obj.getClass()) {
            O0O0oO0O0o o0O0oO0O0o = (O0O0oO0O0o) obj;
            if (this.f995oOOoooOOoo == o0O0oO0O0o.f995oOOoooOOoo && this.f994O000oO000o == o0O0oO0O0o.f994O000oO000o && this.f997oOooOoOooO.equals(o0O0oO0O0o.f997oOooOoOooO) && this.f998oOooooOooo.equals(o0O0oO0O0o.f998oOooooOooo) && this.f996oOoOoOoO.equals(o0O0oO0O0o.f996oOoOoOoO)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f995oOOoooOOoo) * 31) + this.f994O000oO000o) * 31) + this.f997oOooOoOooO.hashCode()) * 31) + this.f998oOooooOooo.hashCode()) * 31) + this.f996oOoOoOoO.hashCode();
    }
}
