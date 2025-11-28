package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public class fq {
    public long a;

    @Nullable
    public b c;
    public long d;
    public long e;
    public int f;
    public boolean b = false;

    @SuppressLint({"HandlerLeak"})
    public final Handler g = new a(Looper.getMainLooper());

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message message) {
            synchronized (fq.this) {
                try {
                    if (fq.this.b) {
                        nd.a("ADBrowserLogger", "IntervalTimeController 本时间控制器已被取消，handler不需要往下执行interval逻辑");
                        return;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    fq fqVar = fq.this;
                    fqVar.c.a(fqVar.e, fqVar.a, jElapsedRealtime - fqVar.d);
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    fq fqVar2 = fq.this;
                    long j = fqVar2.a;
                    long j2 = 0;
                    if (jElapsedRealtime < j) {
                        long j3 = jElapsedRealtime - jElapsedRealtime3;
                        if (j3 >= 0) {
                            j2 = j3;
                        }
                    } else {
                        fqVar2.e++;
                        long j4 = j - jElapsedRealtime3;
                        while (j4 < 0) {
                            j4 += fq.this.a;
                        }
                        j2 = j4;
                    }
                    fq fqVar3 = fq.this;
                    int i = fqVar3.f;
                    if (i == 0 || fqVar3.e <= i) {
                        sendMessageDelayed(obtainMessage(1), j2);
                    } else {
                        fqVar3.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface b {
        void a(long j, long j2, long j3);
    }

    public final synchronized fq a(long j, int i, @NotNull b bVar) {
        this.e = 0L;
        this.a = j;
        this.f = i;
        this.b = false;
        this.c = bVar;
        this.d = SystemClock.elapsedRealtime();
        if (this.a > 0) {
            Handler handler = this.g;
            handler.sendMessage(handler.obtainMessage(1));
        }
        return this;
    }

    public final synchronized fq a(long j, @NotNull b bVar) {
        return a(j, 0, bVar);
    }

    public synchronized void a() {
        this.b = true;
        this.g.removeMessages(1);
    }
}
