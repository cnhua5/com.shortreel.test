package p211o0Ooo0Oo;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: o0Ooəo0Ooٷə.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6369O0oo0O0oo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map f17212oOooOoOooO = new HashMap();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Map f17213oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized Map m16939oOooOoOooO() {
        try {
            if (this.f17213oOooooOooo == null) {
                this.f17213oOooooOooo = Collections.unmodifiableMap(new HashMap(this.f17212oOooOoOooO));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f17213oOooooOooo;
    }
}
