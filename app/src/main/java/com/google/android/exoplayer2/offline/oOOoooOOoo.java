package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.C4863o0ooOo0ooO;
import com.google.android.exoplayer2.offline.oOoOoOoO;
import com.google.android.exoplayer2.upstream.cache.oOooOoOooO;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p121Oo0oOo0o.O00ooO00oo;
import p211o0Ooo0Oo.O0o00O0o00;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.AbstractRunnableFutureC6455OoO0oOoO0o;

/* renamed from: com.google.android.exoplayer2.offline.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOOoooOOoo implements oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public oOoOoOoO.oOooOoOooO f11316O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public volatile AbstractRunnableFutureC6455OoO0oOoO0o f11317O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public volatile boolean f11318O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O00ooO00oo f11319oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final com.google.android.exoplayer2.upstream.cache.oOooOoOooO f11320oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Executor f11321oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0o00O0o00 f11322oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.offline.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends AbstractRunnableFutureC6455OoO0oOoO0o {
        public oOooOoOooO() {
        }

        @Override // p232o0ooo0oo.AbstractRunnableFutureC6455OoO0oOoO0o
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Void mo9554oOoOoOoO() throws InterruptedIOException {
            oOOoooOOoo.this.f11319oOOoooOOoo.m2687oOooOoOooO();
            return null;
        }

        @Override // p232o0ooo0oo.AbstractRunnableFutureC6455OoO0oOoO0o
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void mo9555oOooooOooo() {
            oOOoooOOoo.this.f11319oOOoooOOoo.m2688oOooooOooo();
        }
    }

    public oOOoooOOoo(C4863o0ooOo0ooO c4863o0ooOo0ooO, oOooOoOooO.oOoOoOoO oooooooo, Executor executor) {
        this.f11321oOooOoOooO = (Executor) AbstractC6466oOooOoOooO.m17693O000oO000o(executor);
        AbstractC6466oOooOoOooO.m17693O000oO000o(c4863o0ooOo0ooO.f10988O000oO000o);
        O0o00O0o00 o0o00O0o00M16916oOooOoOooO = new O0o00O0o00.C6362oOooooOooo().m16911O0Oo0O0Oo0(c4863o0ooOo0ooO.f10988O000oO000o.f11039oOooOoOooO).m16908O00ooO00oo(c4863o0ooOo0ooO.f10988O000oO000o.f11033O000oO000o).m16917oOooooOooo(4).m16916oOooOoOooO();
        this.f11322oOooooOooo = o0o00O0o00M16916oOooOoOooO;
        com.google.android.exoplayer2.upstream.cache.oOooOoOooO ooooooooooM10103oOooooOooo = oooooooo.m10103oOooooOooo();
        this.f11320oOoOoOoO = ooooooooooM10103oOooooOooo;
        this.f11319oOOoooOOoo = new O00ooO00oo(ooooooooooM10103oOooooOooo, o0o00O0o00M16916oOooOoOooO, null, new O00ooO00oo.oOooOoOooO() { // from class: Oo00ɆOo00θɆ.O0o0OŮO0o0OࢎŮ
            @Override // p121Oo0oOo0o.O00ooO00oo.oOooOoOooO
            public final void onProgress(long j, long j2, long j3) {
                this.f2718oOooOoOooO.m9551oOOoooOOoo(j, j2, j3);
            }
        });
        oooooooo.m10100oOOoooOOoo();
    }

    @Override // com.google.android.exoplayer2.offline.oOoOoOoO
    public void cancel() {
        this.f11318O0O0oO0O0o = true;
        AbstractRunnableFutureC6455OoO0oOoO0o abstractRunnableFutureC6455OoO0oOoO0o = this.f11317O00ooO00oo;
        if (abstractRunnableFutureC6455OoO0oOoO0o != null) {
            abstractRunnableFutureC6455OoO0oOoO0o.cancel(true);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m9551oOOoooOOoo(long j, long j2, long j3) {
        oOoOoOoO.oOooOoOooO oooooooooo = this.f11316O000oO000o;
        if (oooooooooo == null) {
            return;
        }
        oooooooooo.onProgress(j, j2, (j == -1 || j == 0) ? -1.0f : (j2 * 100.0f) / j);
    }

    @Override // com.google.android.exoplayer2.offline.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo9552oOooOoOooO(oOoOoOoO.oOooOoOooO oooooooooo) {
        this.f11316O000oO000o = oooooooooo;
        boolean z = false;
        while (!z) {
            try {
                if (this.f11318O0O0oO0O0o) {
                    break;
                }
                this.f11317O00ooO00oo = new oOooOoOooO();
                this.f11321oOooOoOooO.execute(this.f11317O00ooO00oo);
                try {
                    this.f11317O00ooO00oo.get();
                    z = true;
                } catch (ExecutionException e) {
                    Throwable th = (Throwable) AbstractC6466oOooOoOooO.m17693O000oO000o(e.getCause());
                    if (!(th instanceof PriorityTaskManager.PriorityTooLowException)) {
                        if (th instanceof IOException) {
                            throw ((IOException) th);
                        }
                        AbstractC6462OooOoOooOo.m17658oO0oOoO0oO(th);
                    }
                }
            } finally {
                ((AbstractRunnableFutureC6455OoO0oOoO0o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11317O00ooO00oo)).m17538oOooOoOooO();
            }
        }
    }

    @Override // com.google.android.exoplayer2.offline.oOoOoOoO
    public void remove() {
        this.f11320oOoOoOoO.m10095oOOoooOOoo().removeResource(this.f11320oOoOoOoO.m10084O000oO000o().mo2764oOooOoOooO(this.f11322oOooooOooo));
    }
}
