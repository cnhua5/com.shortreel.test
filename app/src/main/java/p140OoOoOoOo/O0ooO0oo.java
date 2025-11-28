package p140OoOoOoOo;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.common.collect.Oo00oOo00o;
import java.util.Arrays;
import java.util.List;
import p076OOOoOOOo.C1095oOooooOooo;
import p140OoOoOoOo.OOOoOOOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Oo0o0Oo0o0;

/* renamed from: OoOoȮOoOoՏȮ.O0ooŵO0ooॷŵ */
/* loaded from: classes4.dex */
public abstract class O0ooO0oo {

    /* renamed from: OoOoȮOoOoՏȮ.O0ooŵO0ooॷŵ$oOooOęoOooOၑę */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public OOOoOOOo f4071oOooOoOooO;

        public oOooOoOooO(OOOoOOOo oOOoOOOo) {
            this.f4071oOooOoOooO = oOOoOOOo;
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static boolean m3410O000oO000o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, oOooOoOooO oooooooooo) {
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        Oo0o0Oo0o0 oo0o0Oo0o0 = new Oo0o0Oo0o0(new byte[4]);
        interfaceC1313O0o0OO0o0O.peekFully(oo0o0Oo0o0.f17648oOooOoOooO, 0, 4);
        boolean zM17469O0O0oO0O0o = oo0o0Oo0o0.m17469O0O0oO0O0o();
        int iM17470O0OOoO0OOo = oo0o0Oo0o0.m17470O0OOoO0OOo(7);
        int iM17470O0OOoO0OOo2 = oo0o0Oo0o0.m17470O0OOoO0OOo(24) + 4;
        if (iM17470O0OOoO0OOo == 0) {
            oooooooooo.f4071oOooOoOooO = m3413O0OOoO0OOo(interfaceC1313O0o0OO0o0O);
            return zM17469O0O0oO0O0o;
        }
        OOOoOOOo oOOoOOOo = oooooooooo.f4071oOooOoOooO;
        if (oOOoOOOo == null) {
            throw new IllegalArgumentException();
        }
        if (iM17470O0OOoO0OOo == 3) {
            oooooooooo.f4071oOooOoOooO = oOOoOOOo.m3429oOooooOooo(m3411O00ooO00oo(interfaceC1313O0o0OO0o0O, iM17470O0OOoO0OOo2));
            return zM17469O0O0oO0O0o;
        }
        if (iM17470O0OOoO0OOo == 4) {
            oooooooooo.f4071oOooOoOooO = oOOoOOOo.m3427oOoOoOoO(m3415O0OooO0Ooo(interfaceC1313O0o0OO0o0O, iM17470O0OOoO0OOo2));
            return zM17469O0O0oO0O0o;
        }
        if (iM17470O0OOoO0OOo != 6) {
            interfaceC1313O0o0OO0o0O.skipFully(iM17470O0OOoO0OOo2);
            return zM17469O0O0oO0O0o;
        }
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(iM17470O0OOoO0OOo2);
        interfaceC1313O0o0OO0o0O.readFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, iM17470O0OOoO0OOo2);
        c6454Oo0oOOo0oO.m17530o00Oo00O(4);
        oooooooooo.f4071oOooOoOooO = oOOoOOOo.m3428oOooOoOooO(Oo00oOo00o.m10883OOOoOOOo(PictureFrame.m8886oOooOoOooO(c6454Oo0oOOo0oO)));
        return zM17469O0O0oO0O0o;
    }

    /* renamed from: O00ooťO00ooӂť */
    public static OOOoOOOo.oOooOoOooO m3411O00ooO00oo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, int i) {
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(i);
        interfaceC1313O0o0OO0o0O.readFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, i);
        return m3412O0O0oO0O0o(c6454Oo0oOOo0oO);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static OOOoOOOo.oOooOoOooO m3412O0O0oO0O0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        c6454Oo0oOOo0oO.m17530o00Oo00O(1);
        int iM17518Ooo0oOoo0o = c6454Oo0oOOo0oO.m17518Ooo0oOoo0o();
        long jM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo() + iM17518Ooo0oOoo0o;
        int i = iM17518Ooo0oOoo0o / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long jM17508Oo0oOOo0oO = c6454Oo0oOOo0oO.m17508Oo0oOOo0oO();
            if (jM17508Oo0oOOo0oO == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jM17508Oo0oOOo0oO;
            jArrCopyOf2[i2] = c6454Oo0oOOo0oO.m17508Oo0oOOo0oO();
            c6454Oo0oOOo0oO.m17530o00Oo00O(2);
            i2++;
        }
        c6454Oo0oOOo0oO.m17530o00Oo00O((int) (jM17487O00ooO00oo - c6454Oo0oOOo0oO.m17487O00ooO00oo()));
        return new OOOoOOOo.oOooOoOooO(jArrCopyOf, jArrCopyOf2);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static OOOoOOOo m3413O0OOoO0OOo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        byte[] bArr = new byte[38];
        interfaceC1313O0o0OO0o0O.readFully(bArr, 0, 38);
        return new OOOoOOOo(bArr, 4);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static void m3414O0Oo0O0Oo0(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException {
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(4);
        interfaceC1313O0o0OO0o0O.readFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, 4);
        if (c6454Oo0oOOo0oO.m17517Ooo0OOoo0O() != 1716281667) {
            throw ParserException.m8356oOooOoOooO("Failed to read FLAC stream marker.", null);
        }
    }

    /* renamed from: O0OooūO0Oooېū */
    public static List m3415O0OooO0Ooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, int i) {
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(i);
        interfaceC1313O0o0OO0o0O.readFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, i);
        c6454Oo0oOOo0oO.m17530o00Oo00O(4);
        return Arrays.asList(OoOO0OoOO0.m3451O0OooO0Ooo(c6454Oo0oOOo0oO, false, false).f4139oOooooOooo);
    }

    /* renamed from: oOOooşoOOooವş */
    public static Metadata m3416oOOoooOOoo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, boolean z) throws Throwable {
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        long peekPosition = interfaceC1313O0o0OO0o0O.getPeekPosition();
        Metadata metadataM3417oOoOoOoO = m3417oOoOoOoO(interfaceC1313O0o0OO0o0O, z);
        interfaceC1313O0o0OO0o0O.skipFully((int) (interfaceC1313O0o0OO0o0O.getPeekPosition() - peekPosition));
        return metadataM3417oOoOoOoO;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static Metadata m3417oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, boolean z) throws Throwable {
        Metadata metadataM3434oOooOoOooO = new Oo00oOo00o().m3434oOooOoOooO(interfaceC1313O0o0OO0o0O, z ? null : C1095oOooooOooo.f2134oOooooOooo);
        if (metadataM3434oOooOoOooO == null || metadataM3434oOooOoOooO.m8876O0O0oO0O0o() == 0) {
            return null;
        }
        return metadataM3434oOooOoOooO;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static boolean m3418oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(4);
        interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, 4);
        return c6454Oo0oOOo0oO.m17517Ooo0OOoo0O() == 1716281667;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static int m3419oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException {
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(2);
        interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, 2);
        int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
        if ((iM17523OoooOooo >> 2) == 16382) {
            interfaceC1313O0o0OO0o0O.resetPeekPosition();
            return iM17523OoooOooo;
        }
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        throw ParserException.m8356oOooOoOooO("First frame does not start with sync code.", null);
    }
}
