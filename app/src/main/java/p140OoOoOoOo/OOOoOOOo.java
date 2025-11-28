package p140OoOoOoOo;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Collections;
import java.util.List;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.Oo0o0Oo0o0;

/* renamed from: OoOoȮOoOoՏȮ.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes4.dex */
public final class OOOoOOOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f4072O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f4073O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int f4074O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int f4075O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int f4076O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final long f4077O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final oOooOoOooO f4078O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final Metadata f4079O0o0OO0o0O;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f4080oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f4081oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f4082oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f4083oOooooOooo;

    /* renamed from: OoOoȮOoOoՏȮ.OOOoźOOOoօź$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final long[] f4084oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long[] f4085oOooooOooo;

        public oOooOoOooO(long[] jArr, long[] jArr2) {
            this.f4084oOooOoOooO = jArr;
            this.f4085oOooooOooo = jArr2;
        }
    }

    public OOOoOOOo(byte[] bArr, int i) {
        Oo0o0Oo0o0 oo0o0Oo0o0 = new Oo0o0Oo0o0(bArr);
        oo0o0Oo0o0.m17478O0oOoO0oOo(i * 8);
        this.f4082oOooOoOooO = oo0o0Oo0o0.m17470O0OOoO0OOo(16);
        this.f4083oOooooOooo = oo0o0Oo0o0.m17470O0OOoO0OOo(16);
        this.f4081oOoOoOoO = oo0o0Oo0o0.m17470O0OOoO0OOo(24);
        this.f4080oOOoooOOoo = oo0o0Oo0o0.m17470O0OOoO0OOo(24);
        int iM17470O0OOoO0OOo = oo0o0Oo0o0.m17470O0OOoO0OOo(20);
        this.f4072O000oO000o = iM17470O0OOoO0OOo;
        this.f4073O00ooO00oo = m3421O0OooO0Ooo(iM17470O0OOoO0OOo);
        this.f4074O0O0oO0O0o = oo0o0Oo0o0.m17470O0OOoO0OOo(3) + 1;
        int iM17470O0OOoO0OOo2 = oo0o0Oo0o0.m17470O0OOoO0OOo(5) + 1;
        this.f4075O0OOoO0OOo = iM17470O0OOoO0OOo2;
        this.f4076O0Oo0O0Oo0 = m3420O000oO000o(iM17470O0OOoO0OOo2);
        this.f4077O0OooO0Ooo = oo0o0Oo0o0.m17472O0OooO0Ooo(36);
        this.f4078O0o00O0o00 = null;
        this.f4079O0o0OO0o0O = null;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m3420O000oO000o(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static int m3421O0OooO0Ooo(int i) {
        switch (i) {
            case 8000:
                return 4;
            case AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND /* 16000 */:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE /* 44100 */:
                return 9;
            case OpusUtil.SAMPLE_RATE /* 48000 */:
                return 10;
            case 88200:
                return 1;
            case DefaultEncoderProfilesProvider.DEFAULT_AUDIO_BITRATE /* 96000 */:
                return 11;
            case 176400:
                return 2;
            case DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND /* 192000 */:
                return 3;
            default:
                return -1;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long m3422O00ooO00oo() {
        long j = this.f4077O0OooO0Ooo;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / this.f4072O000oO000o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public C4857o0o0o0o0 m3423O0O0oO0O0o(byte[] bArr, Metadata metadata) {
        bArr[4] = -128;
        int i = this.f4080oOOoooOOoo;
        if (i <= 0) {
            i = -1;
        }
        return new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo("audio/flac").m9260o00o0o00o0(i).m9245Ooo0OOoo0O(this.f4074O0O0oO0O0o).m9268o0Oo0o0Oo0(this.f4072O000oO000o).m9259o00Oo00O(Collections.singletonList(bArr)).m9261o00ooo00oo(m3424O0OOoO0OOo(metadata)).m9242OoOoOOoOoO();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public Metadata m3424O0OOoO0OOo(Metadata metadata) {
        Metadata metadata2 = this.f4079O0o0OO0o0O;
        return metadata2 == null ? metadata : metadata2.m8877oOoOoOoO(metadata);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long m3425O0Oo0O0Oo0(long j) {
        return AbstractC6462OooOoOooOo.m17596O0oo0O0oo0((j * this.f4072O000oO000o) / 1000000, 0L, this.f4077O0OooO0Ooo - 1);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long m3426oOOoooOOoo() {
        long j;
        long j2;
        int i = this.f4080oOOoooOOoo;
        if (i > 0) {
            j = (i + this.f4081oOoOoOoO) / 2;
            j2 = 1;
        } else {
            int i2 = this.f4082oOooOoOooO;
            j = ((((i2 != this.f4083oOooooOooo || i2 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i2) * this.f4074O0O0oO0O0o) * this.f4075O0OOoO0OOo) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public OOOoOOOo m3427oOoOoOoO(List list) {
        return new OOOoOOOo(this.f4082oOooOoOooO, this.f4083oOooooOooo, this.f4081oOoOoOoO, this.f4080oOOoooOOoo, this.f4072O000oO000o, this.f4074O0O0oO0O0o, this.f4075O0OOoO0OOo, this.f4077O0OooO0Ooo, this.f4078O0o00O0o00, m3424O0OOoO0OOo(OoOO0OoOO0.m3456oOoOoOoO(list)));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public OOOoOOOo m3428oOooOoOooO(List list) {
        return new OOOoOOOo(this.f4082oOooOoOooO, this.f4083oOooooOooo, this.f4081oOoOoOoO, this.f4080oOOoooOOoo, this.f4072O000oO000o, this.f4074O0O0oO0O0o, this.f4075O0OOoO0OOo, this.f4077O0OooO0Ooo, this.f4078O0o00O0o00, m3424O0OOoO0OOo(new Metadata(list)));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public OOOoOOOo m3429oOooooOooo(oOooOoOooO oooooooooo) {
        return new OOOoOOOo(this.f4082oOooOoOooO, this.f4083oOooooOooo, this.f4081oOoOoOoO, this.f4080oOOoooOOoo, this.f4072O000oO000o, this.f4074O0O0oO0O0o, this.f4075O0OOoO0OOo, this.f4077O0OooO0Ooo, oooooooooo, this.f4079O0o0OO0o0O);
    }

    public OOOoOOOo(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, oOooOoOooO oooooooooo, Metadata metadata) {
        this.f4082oOooOoOooO = i;
        this.f4083oOooooOooo = i2;
        this.f4081oOoOoOoO = i3;
        this.f4080oOOoooOOoo = i4;
        this.f4072O000oO000o = i5;
        this.f4073O00ooO00oo = m3421O0OooO0Ooo(i5);
        this.f4074O0O0oO0O0o = i6;
        this.f4075O0OOoO0OOo = i7;
        this.f4076O0Oo0O0Oo0 = m3420O000oO000o(i7);
        this.f4077O0OooO0Ooo = j;
        this.f4078O0o00O0o00 = oooooooooo;
        this.f4079O0o0OO0o0O = metadata;
    }
}
