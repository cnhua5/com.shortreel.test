package com.facebook.common.time;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import p215o0o0Oo0o0O.oOoOoOoO;
import p231o0ooo0oo.oOooOoOooO;

@oOoOoOoO
/* loaded from: classes4.dex */
public class RealtimeSinceBootClock implements oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final RealtimeSinceBootClock f8530oOooOoOooO = new RealtimeSinceBootClock();

    private RealtimeSinceBootClock() {
    }

    @oOoOoOoO
    public static RealtimeSinceBootClock get() {
        return f8530oOooOoOooO;
    }

    @Override // p231o0ooo0oo.oOooOoOooO
    public long now() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p231o0ooo0oo.oOooOoOooO
    public long nowNanos() {
        return TimeUnit.MILLISECONDS.toNanos(now());
    }
}
