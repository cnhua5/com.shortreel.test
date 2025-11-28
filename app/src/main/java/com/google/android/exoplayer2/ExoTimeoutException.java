package com.google.android.exoplayer2;

/* loaded from: classes4.dex */
public final class ExoTimeoutException extends RuntimeException {
    public final int timeoutOperation;

    public ExoTimeoutException(int i) {
        super(m8252oOooOoOooO(i));
        this.timeoutOperation = i;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m8252oOooOoOooO(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "Undefined timeout." : "Detaching surface timed out." : "Setting foreground mode timed out." : "Player release timed out.";
    }
}
