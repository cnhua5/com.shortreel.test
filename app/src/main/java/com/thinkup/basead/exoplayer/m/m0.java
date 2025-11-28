package com.thinkup.basead.exoplayer.m;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.oom;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public interface m0 {
    public static final long o = Long.MIN_VALUE;

    public static final class m extends Exception {
        public final int o;

        public m(int i, int i2, int i3, int i4) {
            super("AudioTrack init failed: " + i + ", Config(" + i2 + ", " + i3 + ", " + i4 + ")");
            this.o = i;
        }
    }

    public interface n {
        void o();

        void o(int i);

        void o(int i, long j, long j2);
    }

    public static final class o extends Exception {
        public o(Throwable th) {
            super(th);
        }

        public o(String str) {
            super(str);
        }
    }

    public static final class o0 extends Exception {
        public final int o;

        public o0(int i) {
            super("AudioTrack write failed: ".concat(String.valueOf(i)));
            this.o = i;
        }
    }

    void m();

    void m(int i);

    void m0();

    void mm();

    void mo();

    void n();

    void n(int i);

    long o(boolean z);

    oom o(oom oomVar);

    void o();

    void o(float f);

    void o(int i, int i2, int i3, @Nullable int[] iArr, int i4, int i5);

    void o(n nVar);

    void o(com.thinkup.basead.exoplayer.m.m mVar);

    boolean o(int i);

    boolean o(ByteBuffer byteBuffer, long j);

    boolean o0();

    oom om();

    void on();

    boolean oo();
}
