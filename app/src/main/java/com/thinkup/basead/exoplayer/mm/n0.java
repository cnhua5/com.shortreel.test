package com.thinkup.basead.exoplayer.mm;

import com.thinkup.basead.exoplayer.mn.m00;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class n0 implements m {
    private static final int o = 100;
    private final boolean m;
    private int m0;
    private o[] mo;
    private final int n;
    private final byte[] o0;
    private int om;
    private int on;
    private final o[] oo;

    public n0(byte b) {
        this();
    }

    @Override // com.thinkup.basead.exoplayer.mm.m
    public final synchronized void m() {
        try {
            int i = 0;
            int iMax = Math.max(0, m00.o(this.om, this.n) - this.on);
            int i2 = this.m0;
            if (iMax >= i2) {
                return;
            }
            if (this.o0 != null) {
                int i3 = i2 - 1;
                while (i <= i3) {
                    o[] oVarArr = this.mo;
                    o oVar = oVarArr[i];
                    byte[] bArr = oVar.o;
                    byte[] bArr2 = this.o0;
                    if (bArr == bArr2) {
                        i++;
                    } else {
                        o oVar2 = oVarArr[i3];
                        if (oVar2.o != bArr2) {
                            i3--;
                        } else {
                            oVarArr[i] = oVar2;
                            oVarArr[i3] = oVar;
                            i3--;
                            i++;
                        }
                    }
                }
                iMax = Math.max(iMax, i);
                if (iMax >= this.m0) {
                    return;
                }
            }
            Arrays.fill(this.mo, iMax, this.m0, (Object) null);
            this.m0 = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.m
    public final synchronized int n() {
        return this.on * this.n;
    }

    public final synchronized void o(int i) {
        boolean z = i < this.om;
        this.om = i;
        if (z) {
            m();
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.m
    public final int o0() {
        return this.n;
    }

    public final synchronized void oo() {
        if (this.m) {
            o(0);
        }
    }

    private n0() {
        com.thinkup.basead.exoplayer.mn.o.o(true);
        com.thinkup.basead.exoplayer.mn.o.o(true);
        this.m = true;
        this.n = 65536;
        this.m0 = 0;
        this.mo = new o[100];
        this.o0 = null;
        this.oo = new o[1];
    }

    @Override // com.thinkup.basead.exoplayer.mm.m
    public final synchronized o o() {
        o oVar;
        try {
            this.on++;
            int i = this.m0;
            if (i > 0) {
                o[] oVarArr = this.mo;
                int i2 = i - 1;
                this.m0 = i2;
                oVar = oVarArr[i2];
                oVarArr[i2] = null;
            } else {
                oVar = new o(new byte[this.n]);
            }
        } catch (Throwable th) {
            throw th;
        }
        return oVar;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m
    public final synchronized void o(o oVar) {
        o[] oVarArr = this.oo;
        oVarArr[0] = oVar;
        o(oVarArr);
    }

    @Override // com.thinkup.basead.exoplayer.mm.m
    public final synchronized void o(o[] oVarArr) {
        try {
            int i = this.m0;
            int length = oVarArr.length + i;
            o[] oVarArr2 = this.mo;
            if (length >= oVarArr2.length) {
                this.mo = (o[]) Arrays.copyOf(oVarArr2, Math.max(oVarArr2.length * 2, i + oVarArr.length));
            }
            for (o oVar : oVarArr) {
                byte[] bArr = oVar.o;
                if (bArr != this.o0 && bArr.length != this.n) {
                    throw new IllegalArgumentException("Unexpected allocation: " + System.identityHashCode(oVar.o) + ", " + System.identityHashCode(this.o0) + ", " + oVar.o.length + ", " + this.n);
                }
                o[] oVarArr3 = this.mo;
                int i2 = this.m0;
                this.m0 = i2 + 1;
                oVarArr3[i2] = oVar;
            }
            this.on -= oVarArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }
}
