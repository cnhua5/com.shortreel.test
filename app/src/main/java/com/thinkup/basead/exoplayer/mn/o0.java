package com.thinkup.basead.exoplayer.mn;

import android.util.Pair;
import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class o0 {
    private static final int m = 15;
    private static final int m0 = 22;
    private static final int mm = 31;
    private static final int mo = 29;
    private static final int o0 = -1;
    private static final int om = 2;
    private static final int on = 5;
    private static final byte[] o = {0, 0, 0, 1};
    private static final int[] n = {DefaultEncoderProfilesProvider.DEFAULT_AUDIO_BITRATE, 88200, 64000, OpusUtil.SAMPLE_RATE, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE, 32000, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, AVMDLDataLoader.KeyIsEnableByteMediaNetLoader};
    private static final int[] oo = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    private o0() {
    }

    private static byte[] m(int i, int i2) {
        return new byte[]{(byte) (((i >> 1) & 7) | 16), (byte) (((i << 7) & 128) | ((i2 << 3) & 120))};
    }

    private static int n(o0m o0mVar) {
        int iN = o0mVar.n(4);
        if (iN == 15) {
            return o0mVar.n(24);
        }
        o.o(iN < 13);
        return n[iN];
    }

    public static Pair<Integer, Integer> o(byte[] bArr) {
        o0m o0mVar = new o0m(bArr);
        int iM = m(o0mVar);
        int iN = n(o0mVar);
        int iN2 = o0mVar.n(4);
        if (iM == 5 || iM == 29) {
            iN = n(o0mVar);
            if (m(o0mVar) == 22) {
                iN2 = o0mVar.n(4);
            }
        }
        int i = oo[iN2];
        o.o(i != -1);
        return Pair.create(Integer.valueOf(iN), Integer.valueOf(i));
    }

    private static byte[][] m(byte[] bArr) {
        if (!m(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iO = 0;
        do {
            arrayList.add(Integer.valueOf(iO));
            iO = o(bArr, iO + o.length);
        } while (iO != -1);
        byte[][] bArr2 = new byte[arrayList.size()][];
        int i = 0;
        while (i < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i)).intValue();
            int iIntValue2 = (i < arrayList.size() + (-1) ? ((Integer) arrayList.get(i + 1)).intValue() : bArr.length) - iIntValue;
            byte[] bArr3 = new byte[iIntValue2];
            System.arraycopy(bArr, iIntValue, bArr3, 0, iIntValue2);
            bArr2[i] = bArr3;
            i++;
        }
        return bArr2;
    }

    private static Pair<Integer, Integer> o(o0m o0mVar) {
        int iM = m(o0mVar);
        int iN = n(o0mVar);
        int iN2 = o0mVar.n(4);
        if (iM == 5 || iM == 29) {
            iN = n(o0mVar);
            if (m(o0mVar) == 22) {
                iN2 = o0mVar.n(4);
            }
        }
        int i = oo[iN2];
        o.o(i != -1);
        return Pair.create(Integer.valueOf(iN), Integer.valueOf(i));
    }

    private static boolean m(byte[] bArr, int i) {
        if (bArr.length - i <= o.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = o;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    private static int m(o0m o0mVar) {
        int iN = o0mVar.n(5);
        return iN == 31 ? o0mVar.n(6) + 32 : iN;
    }

    private static byte[] o(int i, int i2) {
        int i3 = -1;
        int i4 = 0;
        while (true) {
            int[] iArr = n;
            if (i4 >= iArr.length) {
                break;
            }
            if (i == iArr[i4]) {
                i3 = i4;
            }
            i4++;
        }
        int i5 = -1;
        int i6 = 0;
        while (true) {
            int[] iArr2 = oo;
            if (i6 >= iArr2.length) {
                break;
            }
            if (i2 == iArr2[i6]) {
                i5 = i6;
            }
            i6++;
        }
        if (i != -1 && i5 != -1) {
            return new byte[]{(byte) (((i3 >> 1) & 7) | 16), (byte) (((i3 << 7) & 128) | ((i5 << 3) & 120))};
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i + ", " + i2);
    }

    public static byte[] o(byte[] bArr, int i, int i2) {
        byte[] bArr2 = o;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, bArr2.length, i2);
        return bArr3;
    }

    private static int o(byte[] bArr, int i) {
        int length = bArr.length - o.length;
        while (i <= length) {
            if (m(bArr, i)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private static void o(o0m o0mVar, int i, int i2) {
        o0mVar.m(1);
        if (o0mVar.o0()) {
            o0mVar.m(14);
        }
        boolean zO0 = o0mVar.o0();
        if (i2 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i == 6 || i == 20) {
            o0mVar.m(3);
        }
        if (zO0) {
            if (i == 22) {
                o0mVar.m(16);
            }
            if (i == 17 || i == 19 || i == 20 || i == 23) {
                o0mVar.m(3);
            }
            o0mVar.m(1);
        }
    }
}
