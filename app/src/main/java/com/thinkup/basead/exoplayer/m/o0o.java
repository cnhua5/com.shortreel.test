package com.thinkup.basead.exoplayer.m;

import com.thinkup.basead.exoplayer.m.om;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes7.dex */
public final class o0o implements om {
    private static final long m = 150000;
    private static final int m0 = 2;
    private static final long n = 20000;
    private static final short o0 = 1024;
    private static final int om = 0;
    private static final int on = 1;
    private static final byte oo = 4;
    private int mm;
    private int mn;
    private int mo;
    private boolean n0;
    private ByteBuffer nm;
    private boolean nn;
    private ByteBuffer no;
    private byte[] o00;
    private int o0m;
    private int o0n;
    private byte[] o0o;
    private int oo0;
    private long oom;
    private boolean ooo;

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    public o0o() {
        ByteBuffer byteBuffer = om.o;
        this.no = byteBuffer;
        this.nm = byteBuffer;
        this.mo = -1;
        this.mm = -1;
        this.o00 = new byte[0];
        this.o0o = new byte[0];
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int m() {
        return this.mo;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void m0() {
        if (o()) {
            int iO = o(m) * this.mn;
            if (this.o00.length != iO) {
                this.o00 = new byte[iO];
            }
            int iO2 = o(20000L) * this.mn;
            this.oo0 = iO2;
            if (this.o0o.length != iO2) {
                this.o0o = new byte[iO2];
            }
        }
        this.o0m = 0;
        this.nm = om.o;
        this.nn = false;
        this.oom = 0L;
        this.o0n = 0;
        this.ooo = false;
    }

    public final long mm() {
        return this.oom;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void mo() {
        this.n0 = false;
        m0();
        this.no = om.o;
        this.mo = -1;
        this.mm = -1;
        this.oo0 = 0;
        this.o00 = new byte[0];
        this.o0o = new byte[0];
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int n() {
        return 2;
    }

    public final void o(boolean z) {
        this.n0 = z;
        m0();
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final int o0() {
        return this.mm;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final ByteBuffer om() {
        ByteBuffer byteBuffer = this.nm;
        this.nm = om.o;
        return byteBuffer;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean on() {
        return this.nn && this.nm == om.o;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void oo() {
        this.nn = true;
        int i = this.o0n;
        if (i > 0) {
            o(this.o00, i);
        }
        if (this.ooo) {
            return;
        }
        this.oom += this.oo0 / this.mn;
    }

    private void m(ByteBuffer byteBuffer) {
        int iPosition;
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.o00.length));
        int iLimit2 = byteBuffer.limit() - 1;
        while (true) {
            if (iLimit2 < byteBuffer.position()) {
                iPosition = byteBuffer.position();
                break;
            } else {
                if (Math.abs((int) byteBuffer.get(iLimit2)) > 4) {
                    int i = this.mn;
                    iPosition = ((iLimit2 / i) * i) + i;
                    break;
                }
                iLimit2 -= 2;
            }
        }
        if (iPosition == byteBuffer.position()) {
            this.o0m = 1;
        } else {
            byteBuffer.limit(iPosition);
            o(byteBuffer.remaining());
            this.no.put(byteBuffer);
            this.no.flip();
            this.nm = this.no;
        }
        byteBuffer.limit(iLimit);
    }

    private void n(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iOm = om(byteBuffer);
        int iPosition = iOm - byteBuffer.position();
        byte[] bArr = this.o00;
        int length = bArr.length;
        int i = this.o0n;
        int i2 = length - i;
        if (iOm < iLimit && iPosition < i2) {
            o(bArr, i);
            this.o0n = 0;
            this.o0m = 0;
            return;
        }
        int iMin = Math.min(iPosition, i2);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.o00, this.o0n, iMin);
        int i3 = this.o0n + iMin;
        this.o0n = i3;
        byte[] bArr2 = this.o00;
        if (i3 == bArr2.length) {
            if (this.ooo) {
                o(bArr2, this.oo0);
                this.oom += (this.o0n - (this.oo0 * 2)) / this.mn;
            } else {
                this.oom += (i3 - this.oo0) / this.mn;
            }
            o(byteBuffer, this.o00, this.o0n);
            this.o0n = 0;
            this.o0m = 2;
        }
        byteBuffer.limit(iLimit);
    }

    private void o0(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iOm = om(byteBuffer);
        byteBuffer.limit(iOm);
        this.oom += byteBuffer.remaining() / this.mn;
        o(byteBuffer, this.o0o, this.oo0);
        if (iOm < iLimit) {
            o(this.o0o, this.oo0);
            this.o0m = 0;
            byteBuffer.limit(iLimit);
        }
    }

    private int on(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (Math.abs((int) byteBuffer.get(iLimit)) > 4) {
                int i = this.mn;
                return ((iLimit / i) * i) + i;
            }
        }
        return byteBuffer.position();
    }

    private int om(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.get(iPosition)) > 4) {
                int i = this.mn;
                return i * (iPosition / i);
            }
        }
        return byteBuffer.limit();
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean o(int i, int i2, int i3) throws om.o {
        if (i3 == 2) {
            if (this.mm == i && this.mo == i2) {
                return false;
            }
            this.mm = i;
            this.mo = i2;
            this.mn = i2 * 2;
            return true;
        }
        throw new om.o(i, i2, i3);
    }

    private void oo(ByteBuffer byteBuffer) {
        o(byteBuffer.remaining());
        this.no.put(byteBuffer);
        this.no.flip();
        this.nm = this.no;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final boolean o() {
        return this.mm != -1 && this.n0;
    }

    @Override // com.thinkup.basead.exoplayer.m.om
    public final void o(ByteBuffer byteBuffer) {
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.nm.hasRemaining()) {
            int i = this.o0m;
            if (i == 0) {
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.o00.length));
                int iLimit2 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit2 >= byteBuffer.position()) {
                        if (Math.abs((int) byteBuffer.get(iLimit2)) > 4) {
                            int i2 = this.mn;
                            iPosition = ((iLimit2 / i2) * i2) + i2;
                            break;
                        }
                        iLimit2 -= 2;
                    } else {
                        iPosition = byteBuffer.position();
                        break;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.o0m = 1;
                } else {
                    byteBuffer.limit(iPosition);
                    o(byteBuffer.remaining());
                    this.no.put(byteBuffer);
                    this.no.flip();
                    this.nm = this.no;
                }
                byteBuffer.limit(iLimit);
            } else if (i == 1) {
                int iLimit3 = byteBuffer.limit();
                int iOm = om(byteBuffer);
                int iPosition2 = iOm - byteBuffer.position();
                byte[] bArr = this.o00;
                int length = bArr.length;
                int i3 = this.o0n;
                int i4 = length - i3;
                if (iOm < iLimit3 && iPosition2 < i4) {
                    o(bArr, i3);
                    this.o0n = 0;
                    this.o0m = 0;
                } else {
                    int iMin = Math.min(iPosition2, i4);
                    byteBuffer.limit(byteBuffer.position() + iMin);
                    byteBuffer.get(this.o00, this.o0n, iMin);
                    int i5 = this.o0n + iMin;
                    this.o0n = i5;
                    byte[] bArr2 = this.o00;
                    if (i5 == bArr2.length) {
                        if (this.ooo) {
                            o(bArr2, this.oo0);
                            this.oom += (this.o0n - (this.oo0 * 2)) / this.mn;
                        } else {
                            this.oom += (i5 - this.oo0) / this.mn;
                        }
                        o(byteBuffer, this.o00, this.o0n);
                        this.o0n = 0;
                        this.o0m = 2;
                    }
                    byteBuffer.limit(iLimit3);
                }
            } else if (i == 2) {
                int iLimit4 = byteBuffer.limit();
                int iOm2 = om(byteBuffer);
                byteBuffer.limit(iOm2);
                this.oom += byteBuffer.remaining() / this.mn;
                o(byteBuffer, this.o0o, this.oo0);
                if (iOm2 < iLimit4) {
                    o(this.o0o, this.oo0);
                    this.o0m = 0;
                    byteBuffer.limit(iLimit4);
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    private void o(byte[] bArr, int i) {
        o(i);
        this.no.put(bArr, 0, i);
        this.no.flip();
        this.nm = this.no;
    }

    private void o(int i) {
        if (this.no.capacity() < i) {
            this.no = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.no.clear();
        }
        if (i > 0) {
            this.ooo = true;
        }
    }

    private void o(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int iMin = Math.min(byteBuffer.remaining(), this.oo0);
        int i2 = this.oo0 - iMin;
        System.arraycopy(bArr, i - i2, this.o0o, 0, i2);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.o0o, i2, iMin);
    }

    private int o(long j) {
        return (int) ((j * this.mm) / 1000000);
    }
}
