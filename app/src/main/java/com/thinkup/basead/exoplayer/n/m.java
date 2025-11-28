package com.thinkup.basead.exoplayer.n;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import com.thinkup.basead.exoplayer.mn.m00;

/* loaded from: classes7.dex */
public final class m {
    public byte[] m;
    public int m0;
    private final o mm;
    private final MediaCodec.CryptoInfo mo;
    public int n;
    public byte[] o;
    public int[] o0;
    public int om;
    public int on;
    public int[] oo;

    @TargetApi(24)
    public static final class o {
        private final MediaCodec.CryptoInfo.Pattern m;
        private final MediaCodec.CryptoInfo o;

        public /* synthetic */ o(MediaCodec.CryptoInfo cryptoInfo, byte b) {
            this(cryptoInfo);
        }

        private void o(int i, int i2) {
            this.m.set(i, i2);
            this.o.setPattern(this.m);
        }

        private o(MediaCodec.CryptoInfo cryptoInfo) {
            this.o = cryptoInfo;
            this.m = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        public static /* synthetic */ void o(o oVar, int i, int i2) {
            oVar.m.set(i, i2);
            oVar.o.setPattern(oVar.m);
        }
    }

    public m() {
        int i = m00.o;
        MediaCodec.CryptoInfo cryptoInfo = i >= 16 ? new MediaCodec.CryptoInfo() : null;
        this.mo = cryptoInfo;
        this.mm = i >= 24 ? new o(cryptoInfo, (byte) 0) : null;
    }

    @TargetApi(16)
    private static MediaCodec.CryptoInfo m() {
        return new MediaCodec.CryptoInfo();
    }

    @TargetApi(16)
    private void n() {
        MediaCodec.CryptoInfo cryptoInfo = this.mo;
        cryptoInfo.numSubSamples = this.om;
        cryptoInfo.numBytesOfClearData = this.o0;
        cryptoInfo.numBytesOfEncryptedData = this.oo;
        cryptoInfo.key = this.m;
        cryptoInfo.iv = this.o;
        cryptoInfo.mode = this.n;
        if (m00.o >= 24) {
            o.o(this.mm, this.on, this.m0);
        }
    }

    public final void o(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.om = i;
        this.o0 = iArr;
        this.oo = iArr2;
        this.m = bArr;
        this.o = bArr2;
        this.n = i2;
        this.on = i3;
        this.m0 = i4;
        int i5 = m00.o;
        if (i5 >= 16) {
            MediaCodec.CryptoInfo cryptoInfo = this.mo;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr;
            cryptoInfo.iv = bArr2;
            cryptoInfo.mode = i2;
            if (i5 >= 24) {
                o.o(this.mm, i3, i4);
            }
        }
    }

    @TargetApi(16)
    public final MediaCodec.CryptoInfo o() {
        return this.mo;
    }
}
