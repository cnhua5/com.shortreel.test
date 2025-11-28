package com.thinkup.basead.exoplayer.mm;

import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mm.o0;

/* loaded from: classes7.dex */
public final class no implements o0, omn<Object> {
    public static final int m = 2000;
    private static final int n = 2000;
    public static final long o = 1000000;
    private static final int o0 = 524288;
    private final com.thinkup.basead.exoplayer.mn.n m0;
    private long mm;
    private long mn;
    private int mo;
    private long n0;
    private long nm;
    private long no;

    @Nullable
    private final o0.o om;
    private final com.thinkup.basead.exoplayer.mn.omo on;

    @Nullable
    private final Handler oo;

    /* renamed from: com.thinkup.basead.exoplayer.mm.no$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ long m;
        final /* synthetic */ long n;
        final /* synthetic */ int o;

        public AnonymousClass1(int i, long j, long j2) {
            this.o = i;
            this.m = j;
            this.n = j2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            no.this.om.n();
        }
    }

    public /* synthetic */ no(Handler handler, o0.o oVar, long j, int i, com.thinkup.basead.exoplayer.mn.n nVar, byte b) {
        this(handler, oVar, j, i, nVar);
    }

    @Override // com.thinkup.basead.exoplayer.mm.omn
    public final synchronized void m() {
        try {
            if (this.mo == 0) {
                this.mm = this.m0.o();
            }
            this.mo++;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.omn
    public final synchronized void n() throws Throwable {
        no noVar;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            com.thinkup.basead.exoplayer.mn.o.m(this.mo > 0);
            long jO = this.m0.o();
            int i = (int) (jO - this.mm);
            this.n0 += i;
            long j = this.no;
            long j2 = this.mn;
            this.no = j + j2;
            if (i > 0) {
                this.on.o((int) Math.sqrt(j2), (8000 * j2) / r6);
                if (this.n0 >= 2000 || this.no >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                    this.nm = (long) this.on.o();
                }
            }
            long j3 = this.mn;
            long j4 = this.nm;
            Handler handler = this.oo;
            if (handler == null || this.om == null) {
                noVar = this;
            } else {
                noVar = this;
                handler.post(noVar.new AnonymousClass1(i, j3, j4));
            }
            int i2 = noVar.mo - 1;
            noVar.mo = i2;
            if (i2 > 0) {
                noVar.mm = jO;
            }
            noVar.mn = 0L;
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public no() {
        this(null, null, 1000000L, 2000, com.thinkup.basead.exoplayer.mn.n.o);
    }

    @Override // com.thinkup.basead.exoplayer.mm.o0
    public final synchronized long o() {
        return this.nm;
    }

    public static final class o {

        @Nullable
        private o0.o m;

        @Nullable
        private Handler o;
        private long n = 1000000;
        private int o0 = 2000;
        private com.thinkup.basead.exoplayer.mn.n oo = com.thinkup.basead.exoplayer.mn.n.o;

        private o o(Handler handler, o0.o oVar) {
            com.thinkup.basead.exoplayer.mn.o.o((handler == null || oVar == null) ? false : true);
            this.o = handler;
            this.m = oVar;
            return this;
        }

        private o o(int i) {
            this.o0 = i;
            return this;
        }

        private o o(long j) {
            this.n = j;
            return this;
        }

        private o o(com.thinkup.basead.exoplayer.mn.n nVar) {
            this.oo = nVar;
            return this;
        }

        private no o() {
            return new no(this.o, this.m, this.n, this.o0, this.oo, (byte) 0);
        }
    }

    @Deprecated
    private no(Handler handler, o0.o oVar) {
        this(handler, oVar, 1000000L, 2000, com.thinkup.basead.exoplayer.mn.n.o);
    }

    @Override // com.thinkup.basead.exoplayer.mm.omn
    public final synchronized void o(int i) {
        this.mn += i;
    }

    @Deprecated
    private no(Handler handler, o0.o oVar, int i) {
        this(handler, oVar, 1000000L, i, com.thinkup.basead.exoplayer.mn.n.o);
    }

    private no(@Nullable Handler handler, @Nullable o0.o oVar, long j, int i, com.thinkup.basead.exoplayer.mn.n nVar) {
        this.oo = handler;
        this.om = oVar;
        this.on = new com.thinkup.basead.exoplayer.mn.omo(i);
        this.m0 = nVar;
        this.nm = j;
    }

    private void o(int i, long j, long j2) {
        Handler handler = this.oo;
        if (handler == null || this.om == null) {
            return;
        }
        handler.post(new AnonymousClass1(i, j, j2));
    }
}
