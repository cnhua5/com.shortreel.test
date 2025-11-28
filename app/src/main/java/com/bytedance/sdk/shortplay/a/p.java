package com.bytedance.sdk.shortplay.a;

import android.content.Context;

/* loaded from: classes4.dex */
public final class p {
    public static int a(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static long[] a(long j) {
        return new long[]{j / 60, j % 60};
    }
}
