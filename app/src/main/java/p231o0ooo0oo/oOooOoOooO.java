package p231o0ooo0oo;

import java.util.concurrent.TimeUnit;
import p215o0o0Oo0o0O.oOoOoOoO;

/* renamed from: o0ooǆo0ooӗǆ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public interface oOooOoOooO {
    @oOoOoOoO
    default long now() {
        return TimeUnit.NANOSECONDS.toMillis(nowNanos());
    }

    @oOoOoOoO
    long nowNanos();
}
