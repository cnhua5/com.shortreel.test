package com.liulishuo.okdownload.core.exception;

import java.io.IOException;

/* loaded from: classes6.dex */
public class InterruptException extends IOException {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final InterruptException f13359oOOoooOOoo = new oOooOoOooO();

    /* renamed from: com.liulishuo.okdownload.core.exception.InterruptException$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends InterruptException {
        public oOooOoOooO() {
            super(null);
        }

        @Override // java.lang.Throwable
        public void printStackTrace() {
            throw new IllegalAccessError("Stack is ignored for signal");
        }
    }

    public /* synthetic */ InterruptException(oOooOoOooO oooooooooo) {
        this();
    }

    private InterruptException() {
        super("Interrupted");
    }
}
