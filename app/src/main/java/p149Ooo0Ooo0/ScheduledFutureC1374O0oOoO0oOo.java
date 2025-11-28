package p149Ooo0Ooo0;

import androidx.concurrent.futures.AbstractResolvableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: Ooo0ɬOoo0ଏɬ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class ScheduledFutureC1374O0oOoO0oOo extends AbstractResolvableFuture implements ScheduledFuture {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ScheduledFuture f4384oOOoooOOoo;

    /* renamed from: Ooo0ɬOoo0ଏɬ.O0oOoųO0oOoৈų$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
        /* renamed from: oOooOęoOooOၑę */
        ScheduledFuture mo3682oOooOoOooO(InterfaceC1375oOooooOooo interfaceC1375oOooooOooo);
    }

    /* renamed from: Ooo0ɬOoo0ଏɬ.O0oOoųO0oOoৈų$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements InterfaceC1375oOooooOooo {
        public oOooOoOooO() {
        }

        @Override // p149Ooo0Ooo0.ScheduledFutureC1374O0oOoO0oOo.InterfaceC1375oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo3698oOooOoOooO(Throwable th) {
            ScheduledFutureC1374O0oOoO0oOo.this.setException(th);
        }

        @Override // p149Ooo0Ooo0.ScheduledFutureC1374O0oOoO0oOo.InterfaceC1375oOooooOooo
        public void set(Object obj) {
            ScheduledFutureC1374O0oOoO0oOo.this.set(obj);
        }
    }

    /* renamed from: Ooo0ɬOoo0ଏɬ.O0oOoųO0oOoৈų$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC1375oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        void mo3698oOooOoOooO(Throwable th);

        void set(Object obj);
    }

    public ScheduledFutureC1374O0oOoO0oOo(oOoOoOoO oooooooo) {
        this.f4384oOOoooOOoo = oooooooo.mo3682oOooOoOooO(new oOooOoOooO());
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    public void afterDone() {
        this.f4384oOOoooOOoo.cancel(wasInterrupted());
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.f4384oOOoooOOoo.getDelay(timeUnit);
    }

    @Override // java.lang.Comparable
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        return this.f4384oOOoooOOoo.compareTo(delayed);
    }
}
