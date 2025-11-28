package com.thinkup.basead.exoplayer.mo;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.onn;
import com.thinkup.basead.exoplayer.mo.om;

/* loaded from: classes7.dex */
public final class o0 extends m {

    @Nullable
    private final Object m;
    private final int o;

    public o0(onn onnVar, int i) {
        this(onnVar, i, 0, null);
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final int m() {
        return 0;
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final int n() {
        return this.o;
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    public final void o(long j, long j2) {
    }

    @Override // com.thinkup.basead.exoplayer.mo.om
    @Nullable
    public final Object o0() {
        return this.m;
    }

    public o0(onn onnVar, int i, int i2, @Nullable Object obj) {
        super(onnVar, i);
        this.o = i2;
        this.m = obj;
    }

    public static final class o implements om.o {

        @Nullable
        private final Object m;
        private final int o;

        public o() {
            this.o = 0;
            this.m = null;
        }

        private o0 m(onn onnVar, int... iArr) {
            com.thinkup.basead.exoplayer.mn.o.o(iArr.length == 1);
            return new o0(onnVar, iArr[0], this.o, this.m);
        }

        @Override // com.thinkup.basead.exoplayer.mo.om.o
        public final /* synthetic */ om o(onn onnVar, int[] iArr) {
            com.thinkup.basead.exoplayer.mn.o.o(iArr.length == 1);
            return new o0(onnVar, iArr[0], this.o, this.m);
        }

        private o(int i, @Nullable Object obj) {
            this.o = i;
            this.m = obj;
        }
    }
}
