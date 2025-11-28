package androidx.media3.common.util;

import android.os.Looper;
import com.google.common.base.O0O0oO0O0o;

/* loaded from: classes.dex */
public final class BackgroundThreadStateHandler<T> {
    private final HandlerWrapper backgroundHandler;
    private T backgroundState;
    private final HandlerWrapper foregroundHandler;
    private T foregroundState;
    private final StateChangeListener<T> onStateChanged;
    private int pendingOperations;

    public interface StateChangeListener<T> {
        void onStateChanged(T t, T t2);
    }

    public BackgroundThreadStateHandler(T t, Looper looper, Looper looper2, Clock clock, StateChangeListener<T> stateChangeListener) {
        this.backgroundHandler = clock.createHandler(looper, null);
        this.foregroundHandler = clock.createHandler(looper2, null);
        this.foregroundState = t;
        this.backgroundState = t;
        this.onStateChanged = stateChangeListener;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ void m5068oOoOoOoO(BackgroundThreadStateHandler backgroundThreadStateHandler, Object obj) {
        int i = backgroundThreadStateHandler.pendingOperations - 1;
        backgroundThreadStateHandler.pendingOperations = i;
        if (i == 0) {
            backgroundThreadStateHandler.updateStateInForeground(obj);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m5069oOooOoOooO(final BackgroundThreadStateHandler backgroundThreadStateHandler, O0O0oO0O0o o0O0oO0O0o) {
        final T t = (T) o0O0oO0O0o.apply(backgroundThreadStateHandler.backgroundState);
        backgroundThreadStateHandler.backgroundState = t;
        backgroundThreadStateHandler.runInForeground(new Runnable() { // from class: androidx.media3.common.util.oOoOŞoOoO๓Ş
            @Override // java.lang.Runnable
            public final void run() {
                BackgroundThreadStateHandler.m5068oOoOoOoO(this.f6053oOOoooOOoo, t);
            }
        });
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m5070oOooooOooo(BackgroundThreadStateHandler backgroundThreadStateHandler, Object obj) {
        if (backgroundThreadStateHandler.pendingOperations == 0) {
            backgroundThreadStateHandler.updateStateInForeground(obj);
        }
    }

    private void runInForeground(Runnable runnable) {
        if (this.foregroundHandler.getLooper().getThread().isAlive()) {
            this.foregroundHandler.post(runnable);
        }
    }

    private void updateStateInForeground(T t) {
        T t2 = this.foregroundState;
        this.foregroundState = t;
        if (t2.equals(t)) {
            return;
        }
        this.onStateChanged.onStateChanged(t2, t);
    }

    public T get() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == this.foregroundHandler.getLooper()) {
            return this.foregroundState;
        }
        Assertions.checkState(looperMyLooper == this.backgroundHandler.getLooper());
        return this.backgroundState;
    }

    public void runInBackground(Runnable runnable) {
        if (this.backgroundHandler.getLooper().getThread().isAlive()) {
            this.backgroundHandler.post(runnable);
        }
    }

    public void setStateInBackground(final T t) {
        this.backgroundState = t;
        runInForeground(new Runnable() { // from class: androidx.media3.common.util.oOoooĚoOoooюĚ
            @Override // java.lang.Runnable
            public final void run() {
                BackgroundThreadStateHandler.m5070oOooooOooo(this.f6057oOOoooOOoo, t);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateStateAsync(O0O0oO0O0o o0O0oO0O0o, final O0O0oO0O0o o0O0oO0O0o2) {
        Assertions.checkState(Looper.myLooper() == this.foregroundHandler.getLooper());
        this.pendingOperations++;
        runInBackground(new Runnable() { // from class: androidx.media3.common.util.oOooOęoOooOၑę
            @Override // java.lang.Runnable
            public final void run() {
                BackgroundThreadStateHandler.m5069oOooOoOooO(this.f6055oOOoooOOoo, o0O0oO0O0o2);
            }
        });
        updateStateInForeground(o0O0oO0O0o.apply(this.foregroundState));
    }
}
