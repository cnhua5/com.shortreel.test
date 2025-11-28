package p320ooOoooOo;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: ooOoɳooOoڂɳ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public class O000oO000o implements Executor {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Object f19101O000oO000o = new Object();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Task f19102O00ooO00oo = Tasks.forResult(null);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ExecutorService f19103oOOoooOOoo;

    public O000oO000o(ExecutorService executorService) {
        this.f19103oOOoooOOoo = executorService;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ Task m19017oOooOoOooO(Runnable runnable, Task task) {
        runnable.run();
        return Tasks.forResult(null);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ Task m19018oOooooOooo(Callable callable, Task task) {
        return (Task) callable.call();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Task m19019O000oO000o(final Callable callable) {
        Task taskContinueWithTask;
        synchronized (this.f19101O000oO000o) {
            taskContinueWithTask = this.f19102O00ooO00oo.continueWithTask(this.f19103oOOoooOOoo, new Continuation() { // from class: ooOoɳooOoڂɳ.oOoOŞoOoO๓Ş
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return O000oO000o.m19018oOooooOooo(callable, task);
                }
            });
            this.f19102O00ooO00oo = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f19103oOOoooOOoo.execute(runnable);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Task m19020oOOoooOOoo(final Runnable runnable) {
        Task taskContinueWithTask;
        synchronized (this.f19101O000oO000o) {
            taskContinueWithTask = this.f19102O00ooO00oo.continueWithTask(this.f19103oOOoooOOoo, new Continuation() { // from class: ooOoɳooOoڂɳ.oOOooşoOOooವş
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return O000oO000o.m19017oOooOoOooO(runnable, task);
                }
            });
            this.f19102O00ooO00oo = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public ExecutorService m19021oOoOoOoO() {
        return this.f19103oOOoooOOoo;
    }
}
