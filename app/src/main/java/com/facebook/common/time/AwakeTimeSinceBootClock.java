package com.facebook.common.time;

import p215o0o0Oo0o0O.oOoOoOoO;
import p231o0ooo0oo.InterfaceC6438oOooooOooo;

@oOoOoOoO
/* loaded from: classes4.dex */
public class AwakeTimeSinceBootClock implements InterfaceC6438oOooooOooo {

    @oOoOoOoO
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    private AwakeTimeSinceBootClock() {
    }

    @oOoOoOoO
    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // p231o0ooo0oo.InterfaceC6438oOooooOooo, p231o0ooo0oo.oOooOoOooO
    @oOoOoOoO
    public /* bridge */ /* synthetic */ long now() {
        return super.now();
    }

    @Override // p231o0ooo0oo.InterfaceC6438oOooooOooo, p231o0ooo0oo.oOooOoOooO
    @oOoOoOoO
    public long nowNanos() {
        return System.nanoTime();
    }
}
