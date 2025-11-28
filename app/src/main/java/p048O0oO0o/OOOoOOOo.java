package p048O0oO0o;

import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.material.internal.ViewUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.expressad.foundation.m0.o00;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p232o0ooo0oo.Oo0o0Oo0o0;

/* renamed from: O0oȥO0oࡐȥ.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class OOOoOOOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final int[] f1233oOooOoOooO = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final int[] f1234oOooooOooo = {-1, 8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 32000, -1, -1, 11025, 22050, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE, -1, -1, 12000, 24000, OpusUtil.SAMPLE_RATE, -1, -1};

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int[] f1232oOoOoOoO = {64, 112, 128, 192, 224, 256, 384, o00.o.o, 512, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK, ViewUtils.EDGE_TO_EDGE_FLAGS, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_FRAME_COUNT, 1024, 1152, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m996O000oO000o(ByteBuffer byteBuffer) {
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

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m997O00ooO00oo(byte[] bArr) {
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

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static C4857o0o0o0o0 m998O0O0oO0O0o(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        Oo0o0Oo0o0 oo0o0Oo0o0M1002oOooooOooo = m1002oOooooOooo(bArr);
        oo0o0Oo0o0M1002oOooooOooo.m17481O0ooO0oo(60);
        int i = f1233oOooOoOooO[oo0o0Oo0o0M1002oOooooOooo.m17470O0OOoO0OOo(6)];
        int i2 = f1234oOooooOooo[oo0o0Oo0o0M1002oOooooOooo.m17470O0OOoO0OOo(4)];
        int iM17470O0OOoO0OOo = oo0o0Oo0o0M1002oOooooOooo.m17470O0OOoO0OOo(5);
        int[] iArr = f1232oOoOoOoO;
        int i3 = iM17470O0OOoO0OOo >= iArr.length ? -1 : (iArr[iM17470O0OOoO0OOo] * 1000) / 2;
        oo0o0Oo0o0M1002oOooooOooo.m17481O0ooO0oo(10);
        return new C4857o0o0o0o0.C4858oOooooOooo().m9256o00O0o00O0(str).m9266o0OOoo0OOo("audio/vnd.dts").m9244Ooo00Ooo00(i3).m9245Ooo0OOoo0O(i + (oo0o0Oo0o0M1002oOooooOooo.m17470O0OOoO0OOo(2) > 0 ? 1 : 0)).m9268o0Oo0o0Oo0(i2).m9250OooooOoooo(drmInitData).m9258o00Ooo00Oo(str2).m9242OoOoOOoOoO();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m999oOOoooOOoo(int i) {
        return i == 2147385345 || i == -25230976 || i == 536864768 || i == -14745368;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m1000oOoOoOoO(byte[] bArr) {
        byte b = bArr[0];
        return b == -2 || b == -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m1001oOooOoOooO(byte[] r7) {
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
        throw new UnsupportedOperationException("Method not decompiled: p048O0oO0o.OOOoOOOo.m1001oOooOoOooO(byte[]):int");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Oo0o0Oo0o0 m1002oOooooOooo(byte[] bArr) {
        if (bArr[0] == 127) {
            return new Oo0o0Oo0o0(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (m1000oOoOoOoO(bArrCopyOf)) {
            for (int i = 0; i < bArrCopyOf.length - 1; i += 2) {
                byte b = bArrCopyOf[i];
                int i2 = i + 1;
                bArrCopyOf[i] = bArrCopyOf[i2];
                bArrCopyOf[i2] = b;
            }
        }
        Oo0o0Oo0o0 oo0o0Oo0o0 = new Oo0o0Oo0o0(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            Oo0o0Oo0o0 oo0o0Oo0o02 = new Oo0o0Oo0o0(bArrCopyOf);
            while (oo0o0Oo0o02.m17485oOooooOooo() >= 16) {
                oo0o0Oo0o02.m17481O0ooO0oo(2);
                oo0o0Oo0o0.m17468O00ooO00oo(oo0o0Oo0o02.m17470O0OOoO0OOo(14), 14);
            }
        }
        oo0o0Oo0o0.m17476O0oO0O0oO0(bArrCopyOf);
        return oo0o0Oo0o0;
    }
}
