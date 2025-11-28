package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes5.dex */
final class zzbzd extends ScheduledThreadPoolExecutor {
    public zzbzd(int i, ThreadFactory threadFactory) {
        super(3, threadFactory);
    }
}
