package p048O0oO0o;

import com.ss.ttvideoengine.TTVideoEngineInterface;

/* renamed from: O0oȥO0oࡐȥ.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0ooO0oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f1230oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final float f1231oOooooOooo;

    public O0ooO0oo(int i, float f) {
        this.f1230oOooOoOooO = i;
        this.f1231oOooooOooo = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && O0ooO0oo.class == obj.getClass()) {
            O0ooO0oo o0ooO0oo = (O0ooO0oo) obj;
            if (this.f1230oOooOoOooO == o0ooO0oo.f1230oOooOoOooO && Float.compare(o0ooO0oo.f1231oOooooOooo, this.f1231oOooooOooo) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f1230oOooOoOooO) * 31) + Float.floatToIntBits(this.f1231oOooooOooo);
    }
}
