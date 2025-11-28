package p011O00oO00o;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: O00oʣO00oखʣ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOOoooOOoo {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static volatile oOOoooOOoo f78oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Set f79oOooOoOooO = new HashSet();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOOoooOOoo m90oOooOoOooO() {
        oOOoooOOoo oooooooooo;
        oOOoooOOoo oooooooooo2 = f78oOooooOooo;
        if (oooooooooo2 != null) {
            return oooooooooo2;
        }
        synchronized (oOOoooOOoo.class) {
            try {
                oooooooooo = f78oOooooOooo;
                if (oooooooooo == null) {
                    oooooooooo = new oOOoooOOoo();
                    f78oOooooOooo = oooooooooo;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooooooooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Set m91oOooooOooo() {
        Set setUnmodifiableSet;
        synchronized (this.f79oOooOoOooO) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f79oOooOoOooO);
        }
        return setUnmodifiableSet;
    }
}
