package p053OO00oOO00o;

import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.avi.AviExtractor;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.common.collect.Oo00oOo00o;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OO00oȱOO00oԀȱ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0O0oO0O0o implements InterfaceC1032oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C4857o0o0o0o0 f1351oOooOoOooO;

    public O0O0oO0O0o(C4857o0o0o0o0 c4857o0o0o0o0) {
        this.f1351oOooOoOooO = c4857o0o0o0o0;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static InterfaceC1032oOooOoOooO m1126O000oO000o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17507Oo0o0Oo0o0 = c6454Oo0oOOo0oO.m17507Oo0o0Oo0o0();
        String strM1130oOooooOooo = m1130oOooooOooo(iM17507Oo0o0Oo0o0);
        if (strM1130oOooooOooo == null) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("StreamFormatChunk", "Ignoring track with unsupported format tag " + iM17507Oo0o0Oo0o0);
            return null;
        }
        int iM17507Oo0o0Oo0o02 = c6454Oo0oOOo0oO.m17507Oo0o0Oo0o0();
        int iM17502OOo0OOo0 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        c6454Oo0oOOo0oO.m17530o00Oo00O(6);
        int iM17629o00Oo00O = AbstractC6462OooOoOooOo.m17629o00Oo00O(c6454Oo0oOOo0oO.m17523OoooOooo());
        int iM17507Oo0o0Oo0o03 = c6454Oo0oOOo0oO.m17507Oo0o0Oo0o0();
        byte[] bArr = new byte[iM17507Oo0o0Oo0o03];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, iM17507Oo0o0Oo0o03);
        C4857o0o0o0o0.C4858oOooooOooo c4858oOooooOooo = new C4857o0o0o0o0.C4858oOooooOooo();
        c4858oOooooOooo.m9266o0OOoo0OOo(strM1130oOooooOooo).m9245Ooo0OOoo0O(iM17507Oo0o0Oo0o02).m9268o0Oo0o0Oo0(iM17502OOo0OOo0);
        if ("audio/raw".equals(strM1130oOooooOooo) && iM17629o00Oo00O != 0) {
            c4858oOooooOooo.m9275oo000oo000(iM17629o00Oo00O);
        }
        if ("audio/mp4a-latm".equals(strM1130oOooooOooo) && iM17507Oo0o0Oo0o03 > 0) {
            c4858oOooooOooo.m9259o00Oo00O(Oo00oOo00o.m10883OOOoOOOo(bArr));
        }
        return new O0O0oO0O0o(c4858oOooooOooo.m9242OoOoOOoOoO());
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static InterfaceC1032oOooOoOooO m1127oOOoooOOoo(int i, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        if (i == 2) {
            return m1128oOoOoOoO(c6454Oo0oOOo0oO);
        }
        if (i == 1) {
            return m1126O000oO000o(c6454Oo0oOOo0oO);
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + AbstractC6462OooOoOooOo.m17637o0OOo0OO(i));
        return null;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static InterfaceC1032oOooOoOooO m1128oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        c6454Oo0oOOo0oO.m17530o00Oo00O(4);
        int iM17502OOo0OOo0 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        int iM17502OOo0OOo02 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        c6454Oo0oOOo0oO.m17530o00Oo00O(4);
        int iM17502OOo0OOo03 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        String strM1129oOooOoOooO = m1129oOooOoOooO(iM17502OOo0OOo03);
        if (strM1129oOooOoOooO != null) {
            C4857o0o0o0o0.C4858oOooooOooo c4858oOooooOooo = new C4857o0o0o0o0.C4858oOooooOooo();
            c4858oOooooOooo.m9273o0o0Oo0o0O(iM17502OOo0OOo0).m9253o000Oo000O(iM17502OOo0OOo02).m9266o0OOoo0OOo(strM1129oOooOoOooO);
            return new O0O0oO0O0o(c4858oOooooOooo.m9242OoOoOOoOoO());
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("StreamFormatChunk", "Ignoring track with unsupported compression " + iM17502OOo0OOo03);
        return null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m1129oOooOoOooO(int i) {
        switch (i) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return MimeTypes.VIDEO_MP42;
            case 859066445:
                return MimeTypes.VIDEO_MP43;
            case 1196444237:
            case 1735420525:
                return MimeTypes.VIDEO_MJPEG;
            default:
                return null;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m1130oOooooOooo(int i) {
        if (i == 1) {
            return "audio/raw";
        }
        if (i == 85) {
            return "audio/mpeg";
        }
        if (i == 255) {
            return "audio/mp4a-latm";
        }
        if (i == 8192) {
            return "audio/ac3";
        }
        if (i != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    @Override // p053OO00oOO00o.InterfaceC1032oOooOoOooO
    public int getType() {
        return AviExtractor.FOURCC_strf;
    }
}
