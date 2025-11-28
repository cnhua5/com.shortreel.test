package com.unity3d.scar.adapter.common;

import android.os.Handler;
import android.os.Looper;

/* renamed from: com.unity3d.scar.adapter.common.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC5810O0o0OO0o0O {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m13367oOooOoOooO(Runnable runnable) {
        m13368oOooooOooo(runnable, 0L);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m13368oOooooOooo(Runnable runnable, long j) {
        new Handler(Looper.getMainLooper()).postDelayed(runnable, j);
    }
}
