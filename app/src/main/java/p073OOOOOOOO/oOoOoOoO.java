package p073OOOOOOOO;

import android.os.Handler;
import android.os.Message;
import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import java.util.concurrent.TimeUnit;

/* renamed from: OOOOΈOOOOԉΈ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes8.dex */
public final class oOoOoOoO extends AbstractC5888OOoOOOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean f2091O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Handler f2092oOOoooOOoo;

    /* renamed from: OOOOΈOOOOԉΈ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AbstractC5888OOoOOOoO.oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final boolean f2093O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public volatile boolean f2094O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Handler f2095oOOoooOOoo;

        public oOooOoOooO(Handler handler, boolean z) {
            this.f2095oOOoooOOoo = handler;
            this.f2093O000oO000o = z;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            this.f2094O00ooO00oo = true;
            this.f2095oOOoooOOoo.removeCallbacksAndMessages(this);
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return this.f2094O00ooO00oo;
        }

        @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO.oOoOoOoO
        public p070OOOOoOOOOo.oOoOoOoO schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f2094O00ooO00oo) {
                return p070OOOOoOOOOo.oOoOoOoO.m1523oOOoooOOoo();
            }
            RunnableC1089oOooooOooo runnableC1089oOooooOooo = new RunnableC1089oOooooOooo(this.f2095oOOoooOOoo, p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable));
            Message messageObtain = Message.obtain(this.f2095oOOoooOOoo, runnableC1089oOooooOooo);
            messageObtain.obj = this;
            if (this.f2093O000oO000o) {
                messageObtain.setAsynchronous(true);
            }
            this.f2095oOOoooOOoo.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.f2094O00ooO00oo) {
                return runnableC1089oOooooOooo;
            }
            this.f2095oOOoooOOoo.removeCallbacks(runnableC1089oOooooOooo);
            return p070OOOOoOOOOo.oOoOoOoO.m1523oOOoooOOoo();
        }
    }

    /* renamed from: OOOOΈOOOOԉΈ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class RunnableC1089oOooooOooo implements Runnable, p070OOOOoOOOOo.oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final Runnable f2096O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public volatile boolean f2097O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Handler f2098oOOoooOOoo;

        public RunnableC1089oOooooOooo(Handler handler, Runnable runnable) {
            this.f2098oOOoooOOoo = handler;
            this.f2096O000oO000o = runnable;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public void dispose() {
            this.f2098oOOoooOOoo.removeCallbacks(this);
            this.f2097O00ooO00oo = true;
        }

        @Override // p070OOOOoOOOOo.oOoOoOoO
        public boolean isDisposed() {
            return this.f2097O00ooO00oo;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f2096O000oO000o.run();
            } catch (Throwable th) {
                p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            }
        }
    }

    public oOoOoOoO(Handler handler, boolean z) {
        this.f2092oOOoooOOoo = handler;
        this.f2091O000oO000o = z;
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public AbstractC5888OOoOOOoO.oOoOoOoO createWorker() {
        return new oOooOoOooO(this.f2092oOOoooOOoo, this.f2091O000oO000o);
    }

    @Override // io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO
    public p070OOOOoOOOOo.oOoOoOoO scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        RunnableC1089oOooooOooo runnableC1089oOooooOooo = new RunnableC1089oOooooOooo(this.f2092oOOoooOOoo, p124Oo0oOo0o.oOooOoOooO.m2820O0ooO0oo(runnable));
        Message messageObtain = Message.obtain(this.f2092oOOoooOOoo, runnableC1089oOooooOooo);
        if (this.f2091O000oO000o) {
            messageObtain.setAsynchronous(true);
        }
        this.f2092oOOoooOOoo.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        return runnableC1089oOooooOooo;
    }
}
