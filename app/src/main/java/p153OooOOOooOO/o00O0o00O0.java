package p153OooOOOooOO;

import android.os.Looper;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: OooOOɲOooOOҍɲ.o00O0ƥo00O0υƥ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class o00O0o00O0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final ExecutorService f4590oOooOoOooO = OoOoOOoOoO.m3901oOoOoOoO("awaitEvenIfOnMainThread task continuation executor");

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m3961oOoOoOoO(CountDownLatch countDownLatch, long j, TimeUnit timeUnit) {
        boolean z = false;
        try {
            long nanos = timeUnit.toNanos(j);
            while (true) {
                try {
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                    nanos = (System.nanoTime() + nanos) - System.nanoTime();
                }
            }
            return countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
        } finally {
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ Object m3962oOooOoOooO(CountDownLatch countDownLatch, Task task) {
        countDownLatch.countDown();
        return null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Object m3963oOooooOooo(Task task) throws InterruptedException, TimeoutException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        task.continueWith(f4590oOooOoOooO, new Continuation() { // from class: OooOOɲOooOOҍɲ.o000oƣo000o০ƣ
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return o00O0o00O0.m3962oOooOoOooO(countDownLatch, task2);
            }
        });
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
        } else {
            countDownLatch.await(4000L, TimeUnit.MILLISECONDS);
        }
        if (task.isSuccessful()) {
            return task.getResult();
        }
        if (task.isCanceled()) {
            throw new CancellationException("Task is already canceled");
        }
        if (task.isComplete()) {
            throw new IllegalStateException(task.getException());
        }
        throw new TimeoutException();
    }
}
