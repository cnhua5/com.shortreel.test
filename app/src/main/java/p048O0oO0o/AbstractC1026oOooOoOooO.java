package p048O0oO0o;

import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.android.exoplayer2.ParserException;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.Oo0o0Oo0o0;

/* renamed from: O0oȥO0oࡐȥ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1026oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final int[] f1277oOooOoOooO = {DefaultEncoderProfilesProvider.DEFAULT_AUDIO_BITRATE, 88200, 64000, OpusUtil.SAMPLE_RATE, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE, 32000, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, AVMDLDataLoader.KeyIsEnableByteMediaNetLoader};

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final int[] f1278oOooooOooo = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* renamed from: O0oȥO0oࡐȥ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static final class oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final String f1279oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f1280oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f1281oOooooOooo;

        public oOooooOooo(int i, int i2, String str) {
            this.f1280oOooOoOooO = i;
            this.f1281oOooooOooo = i2;
            this.f1279oOoOoOoO = str;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static oOooooOooo m1055O000oO000o(byte[] bArr) {
        return m1057oOOoooOOoo(new Oo0o0Oo0o0(bArr), false);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m1056O00ooO00oo(Oo0o0Oo0o0 oo0o0Oo0o0, int i, int i2) {
        if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (oo0o0Oo0o0.m17469O0O0oO0O0o()) {
            oo0o0Oo0o0.m17481O0ooO0oo(14);
        }
        boolean zM17469O0O0oO0O0o = oo0o0Oo0o0.m17469O0O0oO0O0o();
        if (i2 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i == 6 || i == 20) {
            oo0o0Oo0o0.m17481O0ooO0oo(3);
        }
        if (zM17469O0O0oO0O0o) {
            if (i == 22) {
                oo0o0Oo0o0.m17481O0ooO0oo(16);
            }
            if (i == 17 || i == 19 || i == 20 || i == 23) {
                oo0o0Oo0o0.m17481O0ooO0oo(3);
            }
            oo0o0Oo0o0.m17481O0ooO0oo(1);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOooooOooo m1057oOOoooOOoo(Oo0o0Oo0o0 oo0o0Oo0o0, boolean z) throws ParserException {
        int iM1060oOooooOooo = m1060oOooooOooo(oo0o0Oo0o0);
        int iM1058oOoOoOoO = m1058oOoOoOoO(oo0o0Oo0o0);
        int iM17470O0OOoO0OOo = oo0o0Oo0o0.m17470O0OOoO0OOo(4);
        String str = "mp4a.40." + iM1060oOooooOooo;
        if (iM1060oOooooOooo == 5 || iM1060oOooooOooo == 29) {
            iM1058oOoOoOoO = m1058oOoOoOoO(oo0o0Oo0o0);
            iM1060oOooooOooo = m1060oOooooOooo(oo0o0Oo0o0);
            if (iM1060oOooooOooo == 22) {
                iM17470O0OOoO0OOo = oo0o0Oo0o0.m17470O0OOoO0OOo(4);
            }
        }
        if (z) {
            if (iM1060oOooooOooo != 1 && iM1060oOooooOooo != 2 && iM1060oOooooOooo != 3 && iM1060oOooooOooo != 4 && iM1060oOooooOooo != 6 && iM1060oOooooOooo != 7 && iM1060oOooooOooo != 17) {
                switch (iM1060oOooooOooo) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.m8355oOoOoOoO("Unsupported audio object type: " + iM1060oOooooOooo);
                }
            }
            m1056O00ooO00oo(oo0o0Oo0o0, iM1060oOooooOooo, iM17470O0OOoO0OOo);
            switch (iM1060oOooooOooo) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iM17470O0OOoO0OOo2 = oo0o0Oo0o0.m17470O0OOoO0OOo(2);
                    if (iM17470O0OOoO0OOo2 == 2 || iM17470O0OOoO0OOo2 == 3) {
                        throw ParserException.m8355oOoOoOoO("Unsupported epConfig: " + iM17470O0OOoO0OOo2);
                    }
            }
        }
        int i = f1278oOooooOooo[iM17470O0OOoO0OOo];
        if (i != -1) {
            return new oOooooOooo(iM1058oOoOoOoO, i, str);
        }
        throw ParserException.m8356oOooOoOooO(null, null);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m1058oOoOoOoO(Oo0o0Oo0o0 oo0o0Oo0o0) throws ParserException {
        int iM17470O0OOoO0OOo = oo0o0Oo0o0.m17470O0OOoO0OOo(4);
        if (iM17470O0OOoO0OOo == 15) {
            if (oo0o0Oo0o0.m17485oOooooOooo() >= 24) {
                return oo0o0Oo0o0.m17470O0OOoO0OOo(24);
            }
            throw ParserException.m8356oOooOoOooO("AAC header insufficient data", null);
        }
        if (iM17470O0OOoO0OOo < 13) {
            return f1277oOooOoOooO[iM17470O0OOoO0OOo];
        }
        throw ParserException.m8356oOooOoOooO("AAC header wrong Sampling Frequency Index", null);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static byte[] m1059oOooOoOooO(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m1060oOooooOooo(Oo0o0Oo0o0 oo0o0Oo0o0) {
        int iM17470O0OOoO0OOo = oo0o0Oo0o0.m17470O0OOoO0OOo(5);
        return iM17470O0OOoO0OOo == 31 ? oo0o0Oo0o0.m17470O0OOoO0OOo(6) + 32 : iM17470O0OOoO0OOo;
    }
}
