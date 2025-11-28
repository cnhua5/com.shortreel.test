package p048O0oO0o;

import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.OpusUtil;

/* renamed from: O0oȥO0oࡐȥ.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class OOo0OOo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final String[] f1240oOooOoOooO = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final int[] f1241oOooooOooo = {DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE, OpusUtil.SAMPLE_RATE, 32000};

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int[] f1239oOoOoOoO = {32000, 64000, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_BITRATE, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final int[] f1238oOOoooOOoo = {32000, OpusUtil.SAMPLE_RATE, 56000, 64000, 80000, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_BITRATE, 112000, 128000, 144000, 160000, 176000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final int[] f1235O000oO000o = {32000, OpusUtil.SAMPLE_RATE, 56000, 64000, 80000, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_BITRATE, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000, 384000};

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final int[] f1236O00ooO00oo = {32000, 40000, OpusUtil.SAMPLE_RATE, 56000, 64000, 80000, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_BITRATE, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000};

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final int[] f1237O0O0oO0O0o = {8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 24000, 32000, 40000, OpusUtil.SAMPLE_RATE, 56000, 64000, 80000, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_BITRATE, 112000, 128000, 144000, 160000};

    /* renamed from: O0oȥO0oࡐȥ.OOo0ŻOOo0૭Ż$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f1242O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public int f1243O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public int f1244O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f1245oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f1246oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int f1247oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String f1248oOooooOooo;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean m1016oOooOoOooO(int i) {
            int i2;
            int i3;
            int i4;
            int i5;
            if (!OOo0OOo0.m1010O0o0OO0o0O(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
                return false;
            }
            this.f1247oOooOoOooO = i2;
            this.f1248oOooooOooo = OOo0OOo0.f1240oOooOoOooO[3 - i3];
            int i6 = OOo0OOo0.f1241oOooooOooo[i5];
            this.f1245oOOoooOOoo = i6;
            if (i2 == 2) {
                this.f1245oOOoooOOoo = i6 / 2;
            } else if (i2 == 0) {
                this.f1245oOOoooOOoo = i6 / 4;
            }
            int i7 = (i >>> 9) & 1;
            this.f1244O0O0oO0O0o = OOo0OOo0.m1009O0o00O0o00(i2, i3);
            if (i3 == 3) {
                int i8 = i2 == 3 ? OOo0OOo0.f1239oOoOoOoO[i4 - 1] : OOo0OOo0.f1238oOOoooOOoo[i4 - 1];
                this.f1243O00ooO00oo = i8;
                this.f1246oOoOoOoO = (((i8 * 12) / this.f1245oOOoooOOoo) + i7) * 4;
            } else {
                if (i2 == 3) {
                    int i9 = i3 == 2 ? OOo0OOo0.f1235O000oO000o[i4 - 1] : OOo0OOo0.f1236O00ooO00oo[i4 - 1];
                    this.f1243O00ooO00oo = i9;
                    this.f1246oOoOoOoO = ((i9 * 144) / this.f1245oOOoooOOoo) + i7;
                } else {
                    int i10 = OOo0OOo0.f1237O0O0oO0O0o[i4 - 1];
                    this.f1243O00ooO00oo = i10;
                    this.f1246oOoOoOoO = (((i3 == 1 ? 72 : 144) * i10) / this.f1245oOOoooOOoo) + i7;
                }
            }
            this.f1242O000oO000o = ((i >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static int m1008O0OooO0Ooo(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (!m1010O0o0OO0o0O(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i6 = f1241oOooooOooo[i5];
        if (i2 == 2) {
            i6 /= 2;
        } else if (i2 == 0) {
            i6 /= 4;
        }
        int i7 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? f1239oOoOoOoO[i4 - 1] : f1238oOOoooOOoo[i4 - 1]) * 12) / i6) + i7) * 4;
        }
        int i8 = i2 == 3 ? i3 == 2 ? f1235O000oO000o[i4 - 1] : f1236O00ooO00oo[i4 - 1] : f1237O0O0oO0O0o[i4 - 1];
        if (i2 == 3) {
            return ((i8 * 144) / i6) + i7;
        }
        return (((i3 == 1 ? 72 : 144) * i8) / i6) + i7;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static int m1009O0o00O0o00(int i, int i2) {
        if (i2 == 1) {
            return i == 3 ? 1152 : 576;
        }
        if (i2 == 2) {
            return 1152;
        }
        if (i2 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static boolean m1010O0o0OO0o0O(int i) {
        return (i & (-2097152)) == -2097152;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static int m1011O0o0oO0o0o(int i) {
        int i2;
        int i3;
        if (!m1010O0o0OO0o0O(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0) {
            return -1;
        }
        int i4 = (i >>> 12) & 15;
        int i5 = (i >>> 10) & 3;
        if (i4 == 0 || i4 == 15 || i5 == 3) {
            return -1;
        }
        return m1009O0o00O0o00(i2, i3);
    }
}
