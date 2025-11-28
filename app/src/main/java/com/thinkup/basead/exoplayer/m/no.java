package com.thinkup.basead.exoplayer.m;

import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.android.material.internal.ViewUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.expressad.foundation.m0.o00;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class no {
    private static final int m = 536864768;
    private static final byte m0 = -1;
    private static final int n = -25230976;
    private static final int o = 2147385345;
    private static final int o0 = -14745368;
    private static final byte om = 31;
    private static final byte on = -2;
    private static final byte oo = 127;
    private static final int[] mo = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] mm = {-1, 8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 32000, -1, -1, 11025, 22050, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE, -1, -1, 12000, 24000, OpusUtil.SAMPLE_RATE, -1, -1};
    private static final int[] mn = {64, 112, 128, 192, 224, 256, 384, o00.o.o, 512, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK, ViewUtils.EDGE_TO_EDGE_FLAGS, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_FRAME_COUNT, 1024, 1152, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    private no() {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int m(byte[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 7
            r4 = 6
            r5 = 1
            r6 = 4
            if (r1 == r2) goto L4f
            r2 = -1
            if (r1 == r2) goto L3e
            r2 = 31
            if (r1 == r2) goto L26
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r3]
        L20:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r7 = r7 | r1
            int r7 = r7 + r5
            goto L5e
        L26:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 8
            r7 = r7[r1]
        L36:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r7 = r7 | r0
            int r7 = r7 + r5
            r0 = r5
            goto L5e
        L3e:
            r0 = r7[r3]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 9
            r7 = r7[r1]
            goto L36
        L4f:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r4]
            goto L20
        L5e:
            if (r0 == 0) goto L64
            int r7 = r7 * 16
            int r7 = r7 / 14
        L64:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.m.no.m(byte[]):int");
    }

    private static com.thinkup.basead.exoplayer.mn.o0m n(byte[] bArr) {
        if (bArr[0] == 127) {
            return new com.thinkup.basead.exoplayer.mn.o0m(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b = bArrCopyOf[0];
        if (b == -2 || b == -1) {
            for (int i = 0; i < bArrCopyOf.length - 1; i += 2) {
                byte b2 = bArrCopyOf[i];
                int i2 = i + 1;
                bArrCopyOf[i] = bArrCopyOf[i2];
                bArrCopyOf[i2] = b2;
            }
        }
        com.thinkup.basead.exoplayer.mn.o0m o0mVar = new com.thinkup.basead.exoplayer.mn.o0m(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            com.thinkup.basead.exoplayer.mn.o0m o0mVar2 = new com.thinkup.basead.exoplayer.mn.o0m(bArrCopyOf);
            while (o0mVar2.o() >= 16) {
                o0mVar2.m(2);
                o0mVar.o0(o0mVar2.n(14));
            }
        }
        o0mVar.o(bArrCopyOf, bArrCopyOf.length);
        return o0mVar;
    }

    private static boolean o(int i) {
        return i == o || i == n || i == m || i == o0;
    }

    private static boolean o0(byte[] bArr) {
        byte b = bArr[0];
        return b == -2 || b == -1;
    }

    private static int o(byte[] bArr) {
        int i;
        byte b;
        int i2;
        byte b2;
        byte b3 = bArr[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i = (bArr[4] & 7) << 4;
                b2 = bArr[7];
            } else if (b3 != 31) {
                i = (bArr[4] & 1) << 6;
                b = bArr[5];
            } else {
                i = (bArr[5] & 7) << 4;
                b2 = bArr[6];
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (bArr[5] & 1) << 6;
        b = bArr[4];
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    public static int o(ByteBuffer byteBuffer) {
        int i;
        byte b;
        int i2;
        byte b2;
        int iPosition = byteBuffer.position();
        byte b3 = byteBuffer.get(iPosition);
        if (b3 != -2) {
            if (b3 == -1) {
                i = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b2 = byteBuffer.get(iPosition + 7);
            } else if (b3 != 31) {
                i = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b = byteBuffer.get(iPosition + 5);
            } else {
                i = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b2 = byteBuffer.get(iPosition + 6);
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b = byteBuffer.get(iPosition + 4);
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    private static com.thinkup.basead.exoplayer.no o(byte[] bArr, String str, String str2, com.thinkup.basead.exoplayer.o0.oo ooVar) {
        com.thinkup.basead.exoplayer.mn.o0m o0mVar;
        if (bArr[0] == 127) {
            o0mVar = new com.thinkup.basead.exoplayer.mn.o0m(bArr);
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            byte b = bArrCopyOf[0];
            if (b == -2 || b == -1) {
                for (int i = 0; i < bArrCopyOf.length - 1; i += 2) {
                    byte b2 = bArrCopyOf[i];
                    int i2 = i + 1;
                    bArrCopyOf[i] = bArrCopyOf[i2];
                    bArrCopyOf[i2] = b2;
                }
            }
            o0mVar = new com.thinkup.basead.exoplayer.mn.o0m(bArrCopyOf);
            if (bArrCopyOf[0] == 31) {
                com.thinkup.basead.exoplayer.mn.o0m o0mVar2 = new com.thinkup.basead.exoplayer.mn.o0m(bArrCopyOf);
                while (o0mVar2.o() >= 16) {
                    o0mVar2.m(2);
                    o0mVar.o0(o0mVar2.n(14));
                }
            }
            o0mVar.o(bArrCopyOf, bArrCopyOf.length);
        }
        o0mVar.m(60);
        int i3 = mo[o0mVar.n(6)];
        int i4 = mm[o0mVar.n(4)];
        int iN = o0mVar.n(5);
        int[] iArr = mn;
        int i5 = iN < iArr.length ? (iArr[iN] * 1000) / 2 : -1;
        o0mVar.m(10);
        return com.thinkup.basead.exoplayer.no.o(str, "audio/vnd.dts", null, i5, i3 + (o0mVar.n(2) > 0 ? 1 : 0), i4, null, ooVar, str2);
    }
}
