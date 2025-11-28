package androidx.camera.core.impl.utils.futures;

import androidx.arch.core.util.Function;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.ImmediateFuture;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class Futures {
    private static final Function<?, ?> IDENTITY_FUNCTION = new Function<Object, Object>() { // from class: androidx.camera.core.impl.utils.futures.Futures.2
        @Override // androidx.arch.core.util.Function
        public Object apply(Object obj) {
            return obj;
        }
    };

    /* renamed from: androidx.camera.core.impl.utils.futures.Futures$1 */
    public class AnonymousClass1<I, O> implements AsyncFunction<I, O> {
        public AnonymousClass1() {
        }

        @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
        public Oo00oOo00o apply(I i) {
            return Futures.immediateFuture(function.apply(i));
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.futures.Futures$2 */
    public class AnonymousClass2 implements Function<Object, Object> {
        @Override // androidx.arch.core.util.Function
        public Object apply(Object obj) {
            return obj;
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.futures.Futures$3 */
    public class AnonymousClass3<I> implements FutureCallback<I> {
        final /* synthetic */ Function val$function;

        public AnonymousClass3(Function function) {
            function = function;
        }

        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
        public void onFailure(Throwable th) {
            completer.setException(th);
        }

        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
        public void onSuccess(I i) {
            try {
                completer.set(function.apply(i));
            } catch (Throwable th) {
                completer.setException(th);
            }
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.futures.Futures$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            oo00oOo00o.cancel(true);
        }
    }

    public static final class CallbackListener<V> implements Runnable {
        final FutureCallback<? super V> mCallback;
        final Future<V> mFuture;

        public CallbackListener(Future<V> future, FutureCallback<? super V> futureCallback) {
            this.mFuture = future;
            this.mCallback = futureCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.mCallback.onSuccess(Futures.getDone(this.mFuture));
            } catch (Error e) {
                e = e;
                this.mCallback.onFailure(e);
            } catch (RuntimeException e2) {
                e = e2;
                this.mCallback.onFailure(e);
            } catch (ExecutionException e3) {
                Throwable cause = e3.getCause();
                if (cause == null) {
                    this.mCallback.onFailure(e3);
                } else {
                    this.mCallback.onFailure(cause);
                }
            }
        }

        public String toString() {
            return CallbackListener.class.getSimpleName() + "," + this.mCallback;
        }
    }

    private Futures() {
    }

    /* renamed from: O00ooťO00ooӂť */
    public static /* synthetic */ Object m4553O00ooO00oo(Oo00oOo00o oo00oOo00o, final CallbackToFutureAdapter.Completer completer) {
        oo00oOo00o.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.oOoOŞoOoO๓Ş
            @Override // java.lang.Runnable
            public final void run() {
                completer.set(null);
            }
        }, CameraXExecutors.directExecutor());
        return "transformVoidFuture [" + oo00oOo00o + "]";
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static /* synthetic */ void m4555O0OOoO0OOo(CallbackToFutureAdapter.Completer completer, Object obj, boolean z, Oo00oOo00o oo00oOo00o) {
        completer.set(obj);
        if (z) {
            oo00oOo00o.cancel(true);
        }
    }

    public static <V> void addCallback(Oo00oOo00o oo00oOo00o, FutureCallback<? super V> futureCallback, Executor executor) {
        Preconditions.checkNotNull(futureCallback);
        oo00oOo00o.addListener(new CallbackListener(oo00oOo00o, futureCallback), executor);
    }

    public static <V> Oo00oOo00o allAsList(Collection<? extends Oo00oOo00o> collection) {
        return new ListFuture(new ArrayList(collection), true, CameraXExecutors.directExecutor());
    }

    public static <V> V getDone(Future<V> future) throws ExecutionException {
        Preconditions.checkState(future.isDone(), "Future was expected to be done, " + future);
        return (V) getUninterruptibly(future);
    }

    public static <V> V getUninterruptibly(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    public static <V> Oo00oOo00o immediateFailedFuture(Throwable th) {
        return new ImmediateFuture.ImmediateFailedFuture(th);
    }

    public static <V> ScheduledFuture<V> immediateFailedScheduledFuture(Throwable th) {
        return new ImmediateFuture.ImmediateFailedScheduledFuture(th);
    }

    public static <V> Oo00oOo00o immediateFuture(V v) {
        return v == null ? ImmediateFuture.nullFuture() : new ImmediateFuture.ImmediateSuccessfulFuture(v);
    }

    public static <V> Oo00oOo00o makeTimeoutFuture(final long j, final ScheduledExecutorService scheduledExecutorService, final Oo00oOo00o oo00oOo00o) {
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.impl.utils.futures.oOooOęoOooOၑę
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return Futures.m4557oOOoooOOoo(oo00oOo00o, scheduledExecutorService, j, completer);
            }
        });
    }

    public static <V> Oo00oOo00o nonCancellationPropagating(final Oo00oOo00o oo00oOo00o) {
        Preconditions.checkNotNull(oo00oOo00o);
        return oo00oOo00o.isDone() ? oo00oOo00o : CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.impl.utils.futures.oOOooşoOOooವş
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return Futures.m4558oOoOoOoO(oo00oOo00o, completer);
            }
        });
    }

    /* renamed from: oOOooşoOOooವş */
    public static /* synthetic */ Object m4557oOOoooOOoo(final Oo00oOo00o oo00oOo00o, ScheduledExecutorService scheduledExecutorService, final long j, final CallbackToFutureAdapter.Completer completer) {
        propagate(oo00oOo00o, completer);
        if (!oo00oOo00o.isDone()) {
            final ScheduledFuture scheduledFutureSchedule = scheduledExecutorService.schedule(new Callable() { // from class: androidx.camera.core.impl.utils.futures.O0OOoŨO0OOoચŨ
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(completer.setException(new TimeoutException("Future[" + oo00oOo00o + "] is not done within " + j + " ms.")));
                }
            }, j, TimeUnit.MILLISECONDS);
            oo00oOo00o.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.O0Oo0ũO0Oo0ಒũ
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, CameraXExecutors.directExecutor());
        }
        return "TimeoutFuture[" + oo00oOo00o + "]";
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static /* synthetic */ Object m4558oOoOoOoO(Oo00oOo00o oo00oOo00o, CallbackToFutureAdapter.Completer completer) {
        propagateTransform(false, oo00oOo00o, IDENTITY_FUNCTION, completer, CameraXExecutors.directExecutor());
        return "nonCancellationPropagating[" + oo00oOo00o + "]";
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ Object m4559oOooOoOooO(final Oo00oOo00o oo00oOo00o, ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z, long j, final CallbackToFutureAdapter.Completer completer) {
        propagate(oo00oOo00o, completer);
        if (!oo00oOo00o.isDone()) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.O00ooťO00ooӂť
                @Override // java.lang.Runnable
                public final void run() {
                    Futures.m4555O0OOoO0OOo(completer, obj, z, oo00oOo00o);
                }
            }, j, TimeUnit.MILLISECONDS);
            oo00oOo00o.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.O0O0oŦO0O0oࢼŦ
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, CameraXExecutors.directExecutor());
        }
        return "TimeoutFuture[" + oo00oOo00o + "]";
    }

    public static <V> void propagate(Oo00oOo00o oo00oOo00o, CallbackToFutureAdapter.Completer<V> completer) {
        propagateTransform(oo00oOo00o, IDENTITY_FUNCTION, completer, CameraXExecutors.directExecutor());
    }

    public static <I, O> void propagateTransform(Oo00oOo00o oo00oOo00o, Function<? super I, ? extends O> function, CallbackToFutureAdapter.Completer<O> completer, Executor executor) {
        propagateTransform(true, oo00oOo00o, function, completer, executor);
    }

    public static <V> Oo00oOo00o successfulAsList(Collection<? extends Oo00oOo00o> collection) {
        return new ListFuture(new ArrayList(collection), false, CameraXExecutors.directExecutor());
    }

    public static <I, O> Oo00oOo00o transform(Oo00oOo00o oo00oOo00o, Function<? super I, ? extends O> function, Executor executor) {
        Preconditions.checkNotNull(function);
        return transformAsync(oo00oOo00o, new AsyncFunction<I, O>() { // from class: androidx.camera.core.impl.utils.futures.Futures.1
            public AnonymousClass1() {
            }

            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            public Oo00oOo00o apply(I i) {
                return Futures.immediateFuture(function.apply(i));
            }
        }, executor);
    }

    public static <I, O> Oo00oOo00o transformAsync(Oo00oOo00o oo00oOo00o, AsyncFunction<? super I, ? extends O> asyncFunction, Executor executor) {
        ChainingListenableFuture chainingListenableFuture = new ChainingListenableFuture(asyncFunction, oo00oOo00o);
        oo00oOo00o.addListener(chainingListenableFuture, executor);
        return chainingListenableFuture;
    }

    public static <V> Oo00oOo00o transformAsyncOnCompletion(final Oo00oOo00o oo00oOo00o) {
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.impl.utils.futures.oOoooĚoOoooюĚ
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return Futures.m4553O00ooO00oo(oo00oOo00o, completer);
            }
        });
    }

    public static <V> Oo00oOo00o makeTimeoutFuture(final long j, final ScheduledExecutorService scheduledExecutorService, final V v, final boolean z, final Oo00oOo00o oo00oOo00o) {
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.impl.utils.futures.O000oŠO000o͗Š
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return Futures.m4559oOooOoOooO(oo00oOo00o, scheduledExecutorService, v, z, j, completer);
            }
        });
    }

    private static <I, O> void propagateTransform(boolean z, Oo00oOo00o oo00oOo00o, Function<? super I, ? extends O> function, CallbackToFutureAdapter.Completer<O> completer, Executor executor) {
        Preconditions.checkNotNull(oo00oOo00o);
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(completer);
        Preconditions.checkNotNull(executor);
        addCallback(oo00oOo00o, new FutureCallback<I>() { // from class: androidx.camera.core.impl.utils.futures.Futures.3
            final /* synthetic */ Function val$function;

            public AnonymousClass3(Function function2) {
                function = function2;
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onFailure(Throwable th) {
                completer.setException(th);
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onSuccess(I i) {
                try {
                    completer.set(function.apply(i));
                } catch (Throwable th) {
                    completer.setException(th);
                }
            }
        }, executor);
        if (z) {
            completer.addCancellationListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.Futures.4
                public AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    oo00oOo00o.cancel(true);
                }
            }, CameraXExecutors.directExecutor());
        }
    }
}
