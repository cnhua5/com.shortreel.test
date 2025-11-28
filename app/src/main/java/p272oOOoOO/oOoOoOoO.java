package p272oOOoOO;

import com.ss.texturerender.effect.AbsEffect;

/* renamed from: oOOʳoOOཏʳ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes6.dex */
public enum oOoOoOoO {
    UNKNOWN(10000, "Unknown."),
    INVALID_REQUEST(10001, "Invalid Ad request."),
    NO_FILL(10002, "Ad request successful, but no ad returned due to lack of ad inventory."),
    NETWORK_ERROR(10003, "A network error occurred."),
    INTERNAL_ERROR(10004, "There was an internal error."),
    REQUEST_TIMES_ERROR(10005, "don't request multiple times, please create a new loader"),
    FEATURE_INIT_ERROR(10006, "Please initialize SDK."),
    FEATURE_DISABLE(10007, "Function not available."),
    OPERATION_ERROR(AbsEffect.OPTION_EFFECT_INT_VIEWPORT_X, "Operation error"),
    BID_FLOOR_ERROR(AbsEffect.OPTION_EFFECT_INT_VIEWPORT_Y, "BidFloor error");

    private final int mCode;
    private String mMessage;

    oOoOoOoO(int i, String str) {
        this.mCode = i;
        this.mMessage = str;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m18115oOoOoOoO(String str) {
        this.mMessage = str;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int m18116oOooOoOooO() {
        return this.mCode;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String m18117oOooooOooo() {
        return this.mMessage;
    }
}
