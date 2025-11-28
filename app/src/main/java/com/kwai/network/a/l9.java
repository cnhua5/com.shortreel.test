package com.kwai.network.a;

import com.kwai.network.library.crash.handler.AnrHandler;
import java.io.File;

/* loaded from: classes6.dex */
public final class l9 implements Runnable {
    public final /* synthetic */ File a;

    public l9(File file) {
        this.a = file;
    }

    @Override // java.lang.Runnable
    public void run() {
        AnrHandler.m11891oOoOoOoO(null, this.a);
    }
}
