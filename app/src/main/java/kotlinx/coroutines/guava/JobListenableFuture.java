package kotlinx.coroutines.guava;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.util.concurrent.AbstractC5259OoOoOoOo;
import com.google.common.util.concurrent.Oo00oOo00o;
import com.google.common.util.concurrent.OoO0OOoO0O;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.expressad.om.o.m;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00028\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u001aJ#\u0010!\u001a\u00020 2\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010\u0013J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010*R,\u0010-\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0007 ,*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010+0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Lkotlinx/coroutines/guava/JobListenableFuture;", "T", "Lcom/google/common/util/concurrent/Oo00oƀOo00oરƀ;", "Lkotlinx/coroutines/Job;", "jobToCancel", "<init>", "(Lkotlinx/coroutines/Job;)V", "", "result", "getInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "complete", "(Ljava/lang/Object;)Z", "", IVideoEventLogger.LOG_CALLBACK_TIME, "completeExceptionallyOrCancel", "(Ljava/lang/Throwable;)Z", "isCancelled", "()Z", "get", "()Ljava/lang/Object;", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Ljava/util/concurrent/Executor;", "executor", "", "addListener", "(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V", "isDone", "mayInterruptIfRunning", m.nnmm, "(Z)Z", "", "toString", "()Ljava/lang/String;", "Lkotlinx/coroutines/Job;", "Lcom/google/common/util/concurrent/OoO0OƌOoO0Oҏƌ;", "kotlin.jvm.PlatformType", "auxFuture", "Lcom/google/common/util/concurrent/OoO0OƌOoO0Oҏƌ;", "auxFutureIsFailed", "Z", "kotlinx-coroutines-guava"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListenableFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListenableFuture.kt\nkotlinx/coroutines/guava/JobListenableFuture\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,506:1\n1#2:507\n*E\n"})
/* loaded from: classes8.dex */
final class JobListenableFuture<T> implements Oo00oOo00o {
    private final OoO0OOoO0O auxFuture = OoO0OOoO0O.m11259Oooo0Oooo0();
    private boolean auxFutureIsFailed;

    @NotNull
    private final Job jobToCancel;

    public JobListenableFuture(@NotNull Job job) {
        this.jobToCancel = job;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final T getInternal(Object result) throws Throwable {
        if (result instanceof Cancelled) {
            throw new CancellationException().initCause(((Cancelled) result).exception);
        }
        return result;
    }

    @Override // com.google.common.util.concurrent.Oo00oOo00o
    public void addListener(@NotNull Runnable listener, @NotNull Executor executor) {
        this.auxFuture.addListener(listener, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        if (!this.auxFuture.cancel(mayInterruptIfRunning)) {
            return false;
        }
        Job.DefaultImpls.cancel$default(this.jobToCancel, (CancellationException) null, 1, (Object) null);
        return true;
    }

    public final boolean complete(T result) {
        return this.auxFuture.mo11260Ooo00Ooo00(result);
    }

    public final boolean completeExceptionallyOrCancel(@NotNull Throwable t) {
        if (t instanceof CancellationException) {
            return this.auxFuture.mo11260Ooo00Ooo00(new Cancelled((CancellationException) t));
        }
        boolean zMo11261Ooo0OOoo0O = this.auxFuture.mo11261Ooo0OOoo0O(t);
        if (zMo11261Ooo0OOoo0O) {
            this.auxFutureIsFailed = true;
        }
        return zMo11261Ooo0OOoo0O;
    }

    @Override // java.util.concurrent.Future
    public T get() {
        return getInternal(this.auxFuture.get());
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        boolean z;
        if (this.auxFuture.isCancelled()) {
            return true;
        }
        if (isDone() && !this.auxFutureIsFailed) {
            try {
                z = AbstractC5259OoOoOoOo.m11271oOooOoOooO(this.auxFuture) instanceof Cancelled;
            } catch (CancellationException unused) {
                z = true;
            } catch (ExecutionException unused2) {
                this.auxFutureIsFailed = true;
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.auxFuture.isDone();
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isDone()) {
            try {
                Object objM11271oOooOoOooO = AbstractC5259OoOoOoOo.m11271oOooOoOooO(this.auxFuture);
                if (objM11271oOooOoOooO instanceof Cancelled) {
                    sb.append("CANCELLED, cause=[" + ((Cancelled) objM11271oOooOoOooO).exception + AbstractJsonLexerKt.END_LIST);
                } else {
                    sb.append("SUCCESS, result=[" + objM11271oOooOoOooO + AbstractJsonLexerKt.END_LIST);
                }
            } catch (CancellationException unused) {
                sb.append("CANCELLED");
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[" + e.getCause() + AbstractJsonLexerKt.END_LIST);
            } catch (Throwable th) {
                sb.append("UNKNOWN, cause=[" + th.getClass() + " thrown from get()]");
            }
        } else {
            sb.append("PENDING, delegate=[" + this.auxFuture + AbstractJsonLexerKt.END_LIST);
        }
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public T get(long timeout, @NotNull TimeUnit unit) {
        return getInternal(this.auxFuture.get(timeout, unit));
    }
}
