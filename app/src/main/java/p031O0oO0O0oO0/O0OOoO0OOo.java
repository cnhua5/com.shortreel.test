package p031O0oO0O0oO0;

/* renamed from: O0oO0űO0oO0ƙű.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0OOoO0OOo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final float f631oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f632oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final float f633oOooooOooo;

    public O0OOoO0OOo(String str, float f, float f2) {
        this.f632oOooOoOooO = str;
        this.f631oOoOoOoO = f2;
        this.f633oOooooOooo = f;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m537oOooOoOooO(String str) {
        if (this.f632oOooOoOooO.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f632oOooOoOooO.endsWith("\r")) {
            String str2 = this.f632oOooOoOooO;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
