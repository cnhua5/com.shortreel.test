package p031O0oO0O0oO0;

import androidx.collection.LruCache;
import com.airbnb.lottie.C2427O0OooO0Ooo;

/* renamed from: O0oO0űO0oO0ƙű.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0O0oO0O0o {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final O0O0oO0O0o f629oOooooOooo = new O0O0oO0O0o();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final LruCache f630oOooOoOooO = new LruCache(20);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static O0O0oO0O0o m534oOooooOooo() {
        return f629oOooooOooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m535oOoOoOoO(String str, C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        if (str == null) {
            return;
        }
        this.f630oOooOoOooO.put(str, c2427O0OooO0Ooo);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public C2427O0OooO0Ooo m536oOooOoOooO(String str) {
        if (str == null) {
            return null;
        }
        return (C2427O0OooO0Ooo) this.f630oOooOoOooO.get(str);
    }
}
