package com.facebook.ads.redexgen.core;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.kV */
/* loaded from: assets/audience_network.dex */
public final class C4341kV implements InterfaceC3275Iw {
    public static byte[] A0C;
    public static String[] A0D = {"jRj2ugi7SPR", "MNKsBNeD8MF1tCUmeU2P5Nj3hkdjoOc", "XMkmXaTlrOCX5lXmL6kh3TwHyWbdiNoj", "CqZnv6WT0ufq4g7hl2oSYE9w8", "bGEXSwT2dmCwLmvORXS7whQ8v", "55313totkqX4mBMXvHmYF6PzdsDv8MD", "C0ywJUyDCeWGQi9DxnjwsD3coqyGffR", "BhHq3twmKlbS1H4hpApJBSGHB"};
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public final long A08;
    public final long A09;
    public final C3274Iv A0A;
    public final AbstractC3278Iz A0B;

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 83);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0C = new byte[]{-68, -35, -114, -35, -43, -43, -114, -34, -49, -43, -45, -114, -47, -49, -36, -114, -48, -45, -114, -44, -35, -29, -36, -46, -100};
    }

    static {
        A08();
    }

    public C4341kV(AbstractC3278Iz abstractC3278Iz, long j, long j2, long j3, long j4, boolean z) {
        C3M.A07(j >= 0 && j2 > j);
        this.A0B = abstractC3278Iz;
        this.A09 = j;
        this.A08 = j2;
        if (j3 == j2 - j || z) {
            this.A07 = j4;
            this.A00 = 4;
        } else {
            this.A00 = 0;
        }
        this.A0A = new C3274Iv();
    }

    private long A00(InterfaceC4383lN interfaceC4383lN) throws IOException {
        if (this.A04 == this.A01) {
            return -1L;
        }
        long jA8f = interfaceC4383lN.A8f();
        if (!this.A0A.A04(interfaceC4383lN, this.A01)) {
            if (this.A04 != jA8f) {
                return this.A04;
            }
            throw new IOException(A07(0, 25, 27));
        }
        this.A0A.A05(interfaceC4383lN, false);
        interfaceC4383lN.AI1();
        long currentPosition = this.A06 - this.A0A.A05;
        int i = this.A0A.A01 + this.A0A.A00;
        if (0 <= currentPosition && currentPosition < 72000) {
            return -1L;
        }
        if (currentPosition >= 0) {
            this.A04 = interfaceC4383lN.A8f() + i;
            this.A05 = this.A0A.A05;
        } else {
            this.A01 = jA8f;
            C3274Iv c3274Iv = this.A0A;
            String[] strArr = A0D;
            if (strArr[0].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[3] = "rTnMeKP9Ntef56gYj2I82A9Og";
            strArr2[7] = "Ns8cmH2a0bzEbJPPC1zDKlbsv";
            this.A02 = c3274Iv.A05;
        }
        if (this.A01 - this.A04 < SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) {
            this.A01 = this.A04;
            return this.A04;
        }
        long offset = i * (currentPosition <= 0 ? 2L : 1L);
        long jA8f2 = interfaceC4383lN.A8f() - offset;
        long offset2 = this.A01;
        return AbstractC29064a.A0T(jA8f2 + (((offset2 - this.A04) * currentPosition) / (this.A02 - this.A05)), this.A04, this.A01 - 1);
    }

    private final long A01(InterfaceC4383lN interfaceC4383lN) throws IOException {
        this.A0A.A02();
        if (this.A0A.A03(interfaceC4383lN)) {
            this.A0A.A05(interfaceC4383lN, false);
            interfaceC4383lN.AJJ(this.A0A.A01 + this.A0A.A00);
            C3274Iv c3274Iv = this.A0A;
            String[] strArr = A0D;
            if (strArr[0].length() != strArr[1].length()) {
                String[] strArr2 = A0D;
                strArr2[3] = "I2mhjjmoE8ZJ2Dg0LzbNmT9WC";
                strArr2[7] = "IEpLWq2gVTEx0SVSUh2piystZ";
                long j = c3274Iv.A05;
                while ((this.A0A.A04 & 4) != 4 && this.A0A.A03(interfaceC4383lN) && interfaceC4383lN.A8f() < this.A08) {
                    if (this.A0A.A05(interfaceC4383lN, true)) {
                        C3274Iv c3274Iv2 = this.A0A;
                        String[] strArr3 = A0D;
                        if (strArr3[6].length() == strArr3[5].length()) {
                            A0D[2] = "1J9QEDZvjIULKx6bD2w0xEMzJBfvilpU";
                            if (GZ.A02(interfaceC4383lN, c3274Iv2.A01 + this.A0A.A00)) {
                                j = this.A0A.A05;
                            }
                        }
                    }
                    return j;
                }
                return j;
            }
            throw new RuntimeException();
        }
        throw new EOFException();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3275Iw
    /* renamed from: A05 */
    public final C4342kW A5R() {
        if (this.A07 != 0) {
            return new C4342kW(this);
        }
        return null;
    }

    private void A09(InterfaceC4383lN interfaceC4383lN) throws IOException {
        while (true) {
            this.A0A.A03(interfaceC4383lN);
            this.A0A.A05(interfaceC4383lN, false);
            if (this.A0A.A05 > this.A06) {
                interfaceC4383lN.AI1();
                return;
            } else {
                interfaceC4383lN.AJJ(this.A0A.A01 + this.A0A.A00);
                this.A04 = interfaceC4383lN.A8f();
                this.A05 = this.A0A.A05;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3275Iw
    public final long AGd(InterfaceC4383lN interfaceC4383lN) throws IOException {
        switch (this.A00) {
            case 0:
                this.A03 = interfaceC4383lN.A8f();
                this.A00 = 1;
                long j = this.A08 - 65307;
                if (j > this.A03) {
                    return j;
                }
            case 1:
                long lastPageSearchPosition = A01(interfaceC4383lN);
                this.A07 = lastPageSearchPosition;
                String[] strArr = A0D;
                if (strArr[6].length() != strArr[5].length()) {
                    A0D[4] = "Q";
                    this.A00 = 4;
                    return this.A03;
                }
                A0D[2] = "zPL0M1I0YHefEI7ePcrxVR039vnXiGQX";
                this.A00 = 4;
                return this.A03;
            case 2:
                long position = A00(interfaceC4383lN);
                if (A0D[2].charAt(28) != 'i') {
                    throw new RuntimeException();
                }
                A0D[4] = "EIP7mTXqLgr9aPVawFNgKKAemnhenv";
                if (position != -1) {
                    return position;
                }
                this.A00 = 3;
            case 3:
                A09(interfaceC4383lN);
                this.A00 = 4;
                return -(this.A05 + 2);
            case 4:
                return -1L;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3275Iw
    public final void AJR(long j) {
        this.A06 = AbstractC29064a.A0T(j, 0L, this.A07 - 1);
        this.A00 = 2;
        this.A04 = this.A09;
        this.A01 = this.A08;
        this.A05 = 0L;
        this.A02 = this.A07;
    }
}
