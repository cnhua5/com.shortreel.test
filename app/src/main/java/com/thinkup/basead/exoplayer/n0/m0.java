package com.thinkup.basead.exoplayer.n0;

import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.no;

/* loaded from: classes7.dex */
public interface m0 {

    public static final class o {

        @Nullable
        private final m0 m;

        @Nullable
        private final Handler o;

        public o(@Nullable Handler handler, @Nullable m0 m0Var) {
            this.o = m0Var != null ? (Handler) com.thinkup.basead.exoplayer.mn.o.o(handler) : null;
            this.m = m0Var;
        }

        public final void m(final com.thinkup.basead.exoplayer.n.o0 o0Var) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.n0.m0.o.7
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.m(o0Var);
                    }
                });
            }
        }

        public final void o(final com.thinkup.basead.exoplayer.n.o0 o0Var) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.n0.m0.o.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.o(o0Var);
                    }
                });
            }
        }

        public final void o(final String str, final long j, final long j2) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.n0.m0.o.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.o(str, j, j2);
                    }
                });
            }
        }

        public final void o(final no noVar) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.n0.m0.o.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.o(noVar);
                    }
                });
            }
        }

        public final void o(final int i, final long j) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.n0.m0.o.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.o(i, j);
                    }
                });
            }
        }

        public final void o(final int i, final int i2, final int i3, final float f) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.n0.m0.o.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.o(i, i2, i3, f);
                    }
                });
            }
        }

        public final void o(final Surface surface) {
            if (this.m != null) {
                this.o.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.n0.m0.o.6
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.m.o(surface);
                    }
                });
            }
        }
    }

    void m(com.thinkup.basead.exoplayer.n.o0 o0Var);

    void o(int i, int i2, int i3, float f);

    void o(int i, long j);

    void o(Surface surface);

    void o(com.thinkup.basead.exoplayer.n.o0 o0Var);

    void o(no noVar);

    void o(String str, long j, long j2);
}
