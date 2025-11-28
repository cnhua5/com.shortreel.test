package p318ooOoOooOoO;

/* renamed from: ooOoOȄooOoOͿȄ.O0O0oŦO0O0oࢼŦ */
/* loaded from: classes4.dex */
public abstract class O0O0oO0O0o {

    /* renamed from: ooOoOȄooOoOͿȄ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę */
    public enum oOooOoOooO {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    /* renamed from: O000oŠO000o͗Š */
    public static O0O0oO0O0o m18988O000oO000o(long j) {
        return new C6678oOooooOooo(oOooOoOooO.OK, j);
    }

    /* renamed from: O00ooťO00ooӂť */
    public static O0O0oO0O0o m18989O00ooO00oo() {
        return new C6678oOooooOooo(oOooOoOooO.TRANSIENT_ERROR, -1L);
    }

    /* renamed from: oOOooşoOOooವş */
    public static O0O0oO0O0o m18990oOOoooOOoo() {
        return new C6678oOooooOooo(oOooOoOooO.INVALID_PAYLOAD, -1L);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static O0O0oO0O0o m18991oOooOoOooO() {
        return new C6678oOooooOooo(oOooOoOooO.FATAL_ERROR, -1L);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract oOooOoOooO mo18992oOoOoOoO();

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract long mo18993oOooooOooo();
}
