package com.kwai.network.a;

import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class yv implements Runnable {
    public final /* synthetic */ Function0 a;

    public yv(Function0 function0) {
        this.a = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.invoke();
    }
}
