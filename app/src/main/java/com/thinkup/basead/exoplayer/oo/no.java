package com.thinkup.basead.exoplayer.oo;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mn.o0n;
import java.util.Arrays;

/* loaded from: classes7.dex */
public interface no {

    public static final class o {
        public final byte[] m;
        public final int n;
        public final int o;
        public final int o0;

        public o(int i, byte[] bArr, int i2, int i3) {
            this.o = i;
            this.m = bArr;
            this.n = i2;
            this.o0 = i3;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && o.class == obj.getClass()) {
                o oVar = (o) obj;
                if (this.o == oVar.o && this.n == oVar.n && this.o0 == oVar.o0 && Arrays.equals(this.m, oVar.m)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (((((this.o * 31) + Arrays.hashCode(this.m)) * 31) + this.n) * 31) + this.o0;
        }
    }

    int o(om omVar, int i, boolean z);

    void o(long j, int i, int i2, int i3, o oVar);

    void o(o0n o0nVar, int i);

    void o(com.thinkup.basead.exoplayer.no noVar);
}
