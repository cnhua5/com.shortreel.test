package p048O0oO0o;

import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.OpusUtil;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.ss.ttm.player.MediaPlayer;
import com.thinkup.core.common.o0m.o.n;
import java.nio.ByteBuffer;
import kotlin.UByte;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Oo0o0Oo0o0;

/* renamed from: O0oȥO0oࡐȥ.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1024oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final int[] f1271oOooOoOooO = {2002, 2000, 1920, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SUBTITLE_SENSE_BUFFERING, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* renamed from: O0oȥO0oࡐȥ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1025oOooooOooo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final int f1272O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f1273oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f1274oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f1275oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f1276oOooooOooo;

        public C1025oOooooOooo(int i, int i2, int i3, int i4, int i5) {
            this.f1275oOooOoOooO = i;
            this.f1274oOoOoOoO = i2;
            this.f1276oOooooOooo = i3;
            this.f1273oOOoooOOoo = i4;
            this.f1272O000oO000o = i5;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m1049O000oO000o(byte[] bArr, int i) {
        int i2 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i3 = ((bArr[2] & UByte.MAX_VALUE) << 8) | (bArr[3] & UByte.MAX_VALUE);
        if (i3 == 65535) {
            i3 = ((bArr[4] & UByte.MAX_VALUE) << 16) | ((bArr[5] & UByte.MAX_VALUE) << 8) | (bArr[6] & UByte.MAX_VALUE);
        } else {
            i2 = 4;
        }
        if (i == 44097) {
            i2 += 2;
        }
        return i3 + i2;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m1050O00ooO00oo(Oo0o0Oo0o0 oo0o0Oo0o0, int i) {
        int i2 = 0;
        while (true) {
            int iM17470O0OOoO0OOo = i2 + oo0o0Oo0o0.m17470O0OOoO0OOo(i);
            if (!oo0o0Oo0o0.m17469O0O0oO0O0o()) {
                return iM17470O0OOoO0OOo;
            }
            i2 = (iM17470O0OOoO0OOo + 1) << i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (r11 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0089, code lost:
    
        if (r11 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008e, code lost:
    
        if (r11 != 8) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p048O0oO0o.AbstractC1024oOoOoOoO.C1025oOooooOooo m1051oOOoooOOoo(p232o0ooo0oo.Oo0o0Oo0o0 r11) {
        /*
            r0 = 16
            int r1 = r11.m17470O0OOoO0OOo(r0)
            int r0 = r11.m17470O0OOoO0OOo(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r11.m17470O0OOoO0OOo(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r8 = r0
            r0 = 2
            int r1 = r11.m17470O0OOoO0OOo(r0)
            r2 = 3
            if (r1 != r2) goto L2f
            int r4 = m1050O00ooO00oo(r11, r0)
            int r1 = r1 + r4
        L2f:
            r5 = r1
            r1 = 10
            int r1 = r11.m17470O0OOoO0OOo(r1)
            boolean r4 = r11.m17469O0O0oO0O0o()
            if (r4 == 0) goto L45
            int r4 = r11.m17470O0OOoO0OOo(r2)
            if (r4 <= 0) goto L45
            r11.m17481O0ooO0oo(r0)
        L45:
            boolean r4 = r11.m17469O0O0oO0O0o()
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 48000(0xbb80, float:6.7262E-41)
            if (r4 == 0) goto L53
            r4 = r7
            goto L55
        L53:
            r4 = r7
            r7 = r6
        L55:
            int r11 = r11.m17470O0OOoO0OOo(r3)
            if (r7 != r6) goto L65
            r6 = 13
            if (r11 != r6) goto L65
            int[] r0 = p048O0oO0o.AbstractC1024oOoOoOoO.f1271oOooOoOooO
            r11 = r0[r11]
        L63:
            r9 = r11
            goto L95
        L65:
            if (r7 != r4) goto L93
            int[] r4 = p048O0oO0o.AbstractC1024oOoOoOoO.f1271oOooOoOooO
            int r6 = r4.length
            if (r11 >= r6) goto L93
            r4 = r4[r11]
            int r1 = r1 % 5
            r6 = 8
            r9 = 1
            if (r1 == r9) goto L8c
            r9 = 11
            if (r1 == r0) goto L87
            if (r1 == r2) goto L8c
            if (r1 == r3) goto L7e
            goto L91
        L7e:
            if (r11 == r2) goto L84
            if (r11 == r6) goto L84
            if (r11 != r9) goto L91
        L84:
            int r11 = r4 + 1
            goto L63
        L87:
            if (r11 == r6) goto L84
            if (r11 != r9) goto L91
            goto L84
        L8c:
            if (r11 == r2) goto L84
            if (r11 != r6) goto L91
            goto L84
        L91:
            r9 = r4
            goto L95
        L93:
            r11 = 0
            goto L63
        L95:
            O0oȥO0oࡐȥ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ r4 = new O0oȥO0oࡐȥ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ
            r6 = 2
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p048O0oO0o.AbstractC1024oOoOoOoO.m1051oOOoooOOoo(o0ooɜo0ooșɜ.Oo0o0ƄOo0o0కƄ):O0oȥO0oࡐȥ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m1052oOoOoOoO(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return m1051oOOoooOOoo(new Oo0o0Oo0o0(bArr)).f1272O000oO000o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m1053oOooOoOooO(int i, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        c6454Oo0oOOo0oO.m17524o0000o0000(7);
        byte[] bArrM17486O000oO000o = c6454Oo0oOOo0oO.m17486O000oO000o();
        bArrM17486O000oO000o[0] = -84;
        bArrM17486O000oO000o[1] = n.m;
        bArrM17486O000oO000o[2] = -1;
        bArrM17486O000oO000o[3] = -1;
        bArrM17486O000oO000o[4] = (byte) ((i >> 16) & 255);
        bArrM17486O000oO000o[5] = (byte) ((i >> 8) & 255);
        bArrM17486O000oO000o[6] = (byte) (i & 255);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C4857o0o0o0o0 m1054oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, String str, String str2, DrmInitData drmInitData) {
        c6454Oo0oOOo0oO.m17530o00Oo00O(1);
        return new C4857o0o0o0o0.C4858oOooooOooo().m9256o00O0o00O0(str).m9266o0OOoo0OOo(MimeTypes.AUDIO_AC4).m9245Ooo0OOoo0O(2).m9268o0Oo0o0Oo0(((c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 32) >> 5) == 1 ? OpusUtil.SAMPLE_RATE : DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE).m9250OooooOoooo(drmInitData).m9258o00Ooo00Oo(str2).m9242OoOoOOoOoO();
    }
}
