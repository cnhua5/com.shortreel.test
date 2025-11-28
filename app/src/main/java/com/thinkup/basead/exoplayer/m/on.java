package com.thinkup.basead.exoplayer.m;

import android.os.Handler;
import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
public interface on {

    public static final class o {

        @Nullable
        private final on m;

        @Nullable
        private final Handler o;

        public o(@Nullable Handler handler, @Nullable on onVar) {
            this.o = onVar != null ? (Handler) com.thinkup.basead.exoplayer.mn.o.o(handler) : null;
            this.m = onVar;
        }

        public final void m(final com.thinkup.basead.exoplayer.n.o0 o0Var) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m.on.o.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.o0(o0Var);
                    }
                });
            }
        }

        public final void o(final com.thinkup.basead.exoplayer.n.o0 o0Var) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m.on.o.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.n(o0Var);
                    }
                });
            }
        }

        public final void o(final String str, final long j, final long j2) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m.on.o.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.m(str, j, j2);
                    }
                });
            }
        }

        public final void o(final com.thinkup.basead.exoplayer.no noVar) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m.on.o.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.m(noVar);
                    }
                });
            }
        }

        public final void o(final int i, final long j, final long j2) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m.on.o.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.o(i, j, j2);
                    }
                });
            }
        }

        public final void o(final int i) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m.on.o.6
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.o(i);
                    }
                });
            }
        }
    }

    void m(com.thinkup.basead.exoplayer.no noVar);

    void m(String str, long j, long j2);

    void n(com.thinkup.basead.exoplayer.n.o0 o0Var);

    void o(int i);

    void o(int i, long j, long j2);

    void o0(com.thinkup.basead.exoplayer.n.o0 o0Var);
}
