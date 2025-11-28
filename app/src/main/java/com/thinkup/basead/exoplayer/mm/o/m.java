package com.thinkup.basead.exoplayer.mm.o;

import com.thinkup.basead.exoplayer.mm.o.o;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.om0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes7.dex */
public final class m implements com.thinkup.basead.exoplayer.mm.on {
    public static final int o = 20480;
    private final com.thinkup.basead.exoplayer.mm.o.o m;
    private OutputStream m0;
    private long mm;
    private long mn;
    private FileOutputStream mo;
    private final long n;
    private om0 n0;
    private final int o0;
    private com.thinkup.basead.exoplayer.mm.mn om;
    private File on;
    private final boolean oo;

    public static class o extends o.C0469o {
        public o(IOException iOException) {
            super(iOException);
        }
    }

    public m(com.thinkup.basead.exoplayer.mm.o.o oVar) {
        this(oVar, 2097152L, 20480, true);
    }

    private void m() {
        long j = this.om.on;
        if (j != -1) {
            Math.min(j - this.mn, this.n);
        }
        com.thinkup.basead.exoplayer.mm.o.o oVar = this.m;
        com.thinkup.basead.exoplayer.mm.mn mnVar = this.om;
        this.on = oVar.n(mnVar.m0, mnVar.oo + this.mn);
        FileOutputStream fileOutputStream = new FileOutputStream(this.on);
        this.mo = fileOutputStream;
        if (this.o0 > 0) {
            om0 om0Var = this.n0;
            if (om0Var == null) {
                this.n0 = new om0(this.mo, this.o0);
            } else {
                om0Var.o(fileOutputStream);
            }
            this.m0 = this.n0;
        } else {
            this.m0 = fileOutputStream;
        }
        this.mm = 0L;
    }

    private void n() throws IOException {
        OutputStream outputStream = this.m0;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            if (this.oo) {
                this.mo.getFD().sync();
            }
            m00.o(this.m0);
            this.m0 = null;
            File file = this.on;
            this.on = null;
            this.m.o(file);
        } catch (Throwable th) {
            m00.o(this.m0);
            this.m0 = null;
            File file2 = this.on;
            this.on = null;
            file2.delete();
            throw th;
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.on
    public final void o(com.thinkup.basead.exoplayer.mm.mn mnVar) throws o {
        if (mnVar.on == -1 && !mnVar.o(2)) {
            this.om = null;
            return;
        }
        this.om = mnVar;
        this.mn = 0L;
        try {
            m();
        } catch (IOException e) {
            throw new o(e);
        }
    }

    private m(com.thinkup.basead.exoplayer.mm.o.o oVar, long j, boolean z) {
        this(oVar, j, 20480, z);
    }

    private m(com.thinkup.basead.exoplayer.mm.o.o oVar, long j, int i) {
        this(oVar, j, i, true);
    }

    private m(com.thinkup.basead.exoplayer.mm.o.o oVar, long j, int i, boolean z) {
        this.m = (com.thinkup.basead.exoplayer.mm.o.o) com.thinkup.basead.exoplayer.mn.o.o(oVar);
        this.n = j;
        this.o0 = i;
        this.oo = z;
    }

    @Override // com.thinkup.basead.exoplayer.mm.on
    public final void o(byte[] bArr, int i, int i2) throws IOException {
        if (this.om == null) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.mm == this.n) {
                    n();
                    m();
                }
                int iMin = (int) Math.min(i2 - i3, this.n - this.mm);
                this.m0.write(bArr, i + i3, iMin);
                i3 += iMin;
                long j = iMin;
                this.mm += j;
                this.mn += j;
            } catch (IOException e) {
                throw new o(e);
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.on
    public final void o() throws o {
        if (this.om == null) {
            return;
        }
        try {
            n();
        } catch (IOException e) {
            throw new o(e);
        }
    }
}
