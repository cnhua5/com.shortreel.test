package p153OooOOOooOO;

/* renamed from: OooOOɲOooOOҍɲ.OoOoƒOoOoतƒ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public enum EnumC1403OoOoOoOo {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);

    private final int id;

    EnumC1403OoOoOoOo(int i) {
        this.id = i;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static EnumC1403OoOoOoOo m3907oOooooOooo(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m3908oOoOoOoO() {
        return this.id;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.id);
    }
}
