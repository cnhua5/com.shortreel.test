package com.shortreel.base.util.utils;

import android.os.SystemClock;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u001a\u0010\r\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/shortreel/base/util/utils/ProcessTimeUtils;", "", "<init>", "()V", "", "oOoooĚoOoooюĚ", "", "J", "startClock", "", "oOooOęoOooOၑę", "()I", "getClock$annotations", "clock", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ProcessTimeUtils {

    /* renamed from: oOooOęoOooOၑę */
    public static final ProcessTimeUtils f13886oOooOoOooO = new ProcessTimeUtils();

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public static long startClock = SystemClock.elapsedRealtime();

    private ProcessTimeUtils() {
    }

    /* renamed from: oOooOęoOooOၑę */
    public static final int m12250oOooOoOooO() {
        return (int) (SystemClock.elapsedRealtime() - startClock);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static final void m12251oOooooOooo() {
        startClock = SystemClock.elapsedRealtime();
    }
}
