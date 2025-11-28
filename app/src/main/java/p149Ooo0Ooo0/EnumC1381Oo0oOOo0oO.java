package p149Ooo0Ooo0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* renamed from: Ooo0ɬOoo0ଏɬ.Oo0oOƆOo0oOࡂƆ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public enum EnumC1381Oo0oOOo0oO implements Executor {
    INSTANCE;


    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final Handler f4401O000oO000o = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        f4401O000oO000o.post(runnable);
    }
}
