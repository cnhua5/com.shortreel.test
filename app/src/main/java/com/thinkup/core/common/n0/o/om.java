package com.thinkup.core.common.n0.o;

import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class om {
    private static final long mn = 30000;
    private static final long n0 = 30000;
    private static final TimeUnit nm = TimeUnit.MILLISECONDS;
    private static final long no = 30000;
    public TimeUnit m;
    public final List<oo> m0;
    public int mm;
    public o0 mo;
    public long n;
    public long o;
    public TimeUnit o0;
    public TimeUnit om;
    public ExecutorService on;
    public long oo;

    public static class o {
        private ExecutorService m0;
        private int mm;
        private o0 mo;
        private long m = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        private TimeUnit n = om.nm;
        private long o0 = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        private TimeUnit oo = om.nm;
        private long om = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        private TimeUnit on = om.nm;
        final List<oo> o = new ArrayList();

        public final o m(TimeUnit timeUnit) {
            this.o0 = 60000L;
            this.oo = timeUnit;
            return this;
        }

        public final o n(TimeUnit timeUnit) {
            this.om = 60000L;
            this.on = timeUnit;
            return this;
        }

        public final o o(ExecutorService executorService) {
            this.m0 = executorService;
            return this;
        }

        public final o o(TimeUnit timeUnit) {
            this.m = 60000L;
            this.n = timeUnit;
            return this;
        }

        public final o o(o0 o0Var) {
            this.mo = o0Var;
            return this;
        }

        public final o o(int i) {
            this.mm = i;
            return this;
        }

        public final om o() {
            om omVar = new om((byte) 0);
            omVar.oo = this.om;
            omVar.om = this.on;
            omVar.n = this.o0;
            omVar.o0 = this.oo;
            omVar.o = this.m;
            omVar.m = this.n;
            omVar.on = this.m0;
            omVar.mo = this.mo;
            omVar.mm = this.mm;
            if (!this.o.isEmpty()) {
                omVar.m0.addAll(new ArrayList(this.o));
            }
            return omVar;
        }
    }

    public /* synthetic */ om(byte b) {
        this();
    }

    private om() {
        this.m0 = new ArrayList();
    }
}
