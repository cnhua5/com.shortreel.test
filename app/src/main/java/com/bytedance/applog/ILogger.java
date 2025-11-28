package com.bytedance.applog;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public interface ILogger {
    void log(@NonNull String str, @Nullable Throwable th);
}
