package com.thinkup.basead.exoplayer.oo;

import com.thinkup.basead.exoplayer.mn.m00;
import java.io.EOFException;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class m implements om {
    private static final int m = 524288;
    private static final int n = 4096;
    private static final int o = 65536;
    private int mm;
    private int mo;
    private final long om;
    private long on;
    private final com.thinkup.basead.exoplayer.mm.m0 oo;
    private byte[] m0 = new byte[65536];
    private final byte[] o0 = new byte[4096];

    public m(com.thinkup.basead.exoplayer.mm.m0 m0Var, long j, long j2) {
        this.oo = m0Var;
        this.on = j;
        this.om = j2;
    }

    private void m0(int i) {
        int i2 = this.mm - i;
        this.mm = i2;
        this.mo = 0;
        byte[] bArr = this.m0;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.m0 = bArr2;
    }

    private void mo(int i) {
        if (i != -1) {
            this.on += i;
        }
    }

    private void om(int i) {
        int i2 = this.mo + i;
        byte[] bArr = this.m0;
        if (i2 > bArr.length) {
            this.m0 = Arrays.copyOf(this.m0, m00.o(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    private int on(int i) {
        int iMin = Math.min(this.mm, i);
        m0(iMin);
        return iMin;
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final void m(byte[] bArr, int i, int i2) throws InterruptedException, EOFException {
        o(bArr, i, i2, false);
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final boolean n(byte[] bArr, int i, int i2) {
        if (!o0(i2)) {
            return false;
        }
        System.arraycopy(this.m0, this.mo - i2, bArr, i, i2);
        return true;
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final int o(byte[] bArr, int i, int i2) throws InterruptedException, EOFException {
        int iOo = oo(bArr, i, i2);
        if (iOo == 0) {
            iOo = o(bArr, i, i2, 0, true);
        }
        mo(iOo);
        return iOo;
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final boolean o0(int i) throws InterruptedException, EOFException {
        om(i);
        int iMin = Math.min(this.mm - this.mo, i);
        while (iMin < i) {
            int i2 = i;
            iMin = o(this.m0, this.mo, i2, iMin, false);
            if (iMin == -1) {
                return false;
            }
            i = i2;
        }
        int i3 = this.mo + i;
        this.mo = i3;
        this.mm = Math.max(this.mm, i3);
        return true;
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final void oo(int i) throws InterruptedException, EOFException {
        o0(i);
    }

    private int oo(byte[] bArr, int i, int i2) {
        int i3 = this.mm;
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.m0, 0, bArr, i, iMin);
        m0(iMin);
        return iMin;
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final boolean m(int i) throws InterruptedException, EOFException {
        int iOn = on(i);
        while (iOn < i && iOn != -1) {
            iOn = o(this.o0, -iOn, Math.min(i, this.o0.length + iOn), iOn, false);
        }
        mo(iOn);
        return iOn != -1;
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final long n() {
        return this.on;
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final void n(int i) throws InterruptedException, EOFException {
        int iOn = on(i);
        while (iOn < i && iOn != -1) {
            iOn = o(this.o0, -iOn, Math.min(i, this.o0.length + iOn), iOn, false);
        }
        mo(iOn);
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final boolean o(byte[] bArr, int i, int i2, boolean z) throws InterruptedException, EOFException {
        int iOo = oo(bArr, i, i2);
        while (iOo < i2 && iOo != -1) {
            iOo = o(bArr, i, i2, iOo, z);
        }
        mo(iOo);
        return iOo != -1;
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final long o0() {
        return this.om;
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final long m() {
        return this.on + this.mo;
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final int o(int i) throws InterruptedException, EOFException {
        int iOn = on(i);
        if (iOn == 0) {
            byte[] bArr = this.o0;
            iOn = o(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        mo(iOn);
        return iOn;
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final void o0(byte[] bArr, int i, int i2) {
        if (o0(i2)) {
            System.arraycopy(this.m0, this.mo - i2, bArr, i, i2);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oo.om
    public final void o() {
        this.mo = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    @Override // com.thinkup.basead.exoplayer.oo.om
    public final <E extends Throwable> void o(long j, E e) throws E {
        com.thinkup.basead.exoplayer.mn.o.o(j >= 0);
        this.on = j;
        throw e;
    }

    private int o(byte[] bArr, int i, int i2, int i3, boolean z) throws InterruptedException, EOFException {
        if (!Thread.interrupted()) {
            int iO = this.oo.o(bArr, i + i3, i2 - i3);
            if (iO != -1) {
                return i3 + iO;
            }
            if (i3 == 0 && z) {
                return -1;
            }
            throw new EOFException();
        }
        throw new InterruptedException();
    }
}
