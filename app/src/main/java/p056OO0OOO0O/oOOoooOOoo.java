package p056OO0OOO0O;

import android.util.Pair;
import androidx.media3.extractor.WavUtil;
import com.google.android.exoplayer2.ParserException;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OO0OȼOO0Oڞȼ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOOoooOOoo {

    /* renamed from: OO0OȼOO0Oڞȼ.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f1416oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f1417oOooooOooo;

        public oOooOoOooO(int i, long j) {
            this.f1416oOooOoOooO = i;
            this.f1417oOooooOooo = j;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static oOooOoOooO m1170oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
            interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, 8);
            c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
            return new oOooOoOooO(c6454Oo0oOOo0oO.m17498O0oo0O0oo0(), c6454Oo0oOOo0oO.m17505Oo0OOOo0OO());
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Pair m1165O000oO000o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException {
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        oOooOoOooO ooooooooooM1166oOOoooOOoo = m1166oOOoooOOoo(1684108385, interfaceC1313O0o0OO0o0O, new C6454Oo0oOOo0oO(8));
        interfaceC1313O0o0OO0o0O.skipFully(8);
        return Pair.create(Long.valueOf(interfaceC1313O0o0OO0o0O.getPosition()), Long.valueOf(ooooooooooM1166oOOoooOOoo.f1417oOooooOooo));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOooOoOooO m1166oOOoooOOoo(int i, InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) throws ParserException {
        oOooOoOooO ooooooooooM1170oOooOoOooO = oOooOoOooO.m1170oOooOoOooO(interfaceC1313O0o0OO0o0O, c6454Oo0oOOo0oO);
        while (ooooooooooM1170oOooOoOooO.f1416oOooOoOooO != i) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WavHeaderReader", "Ignoring unknown WAV chunk: " + ooooooooooM1170oOooOoOooO.f1416oOooOoOooO);
            long j = ooooooooooM1170oOooOoOooO.f1417oOooooOooo + 8;
            if (j > 2147483647L) {
                throw ParserException.m8355oOoOoOoO("Chunk is too large (~2GB+) to skip; id: " + ooooooooooM1170oOooOoOooO.f1416oOooOoOooO);
            }
            interfaceC1313O0o0OO0o0O.skipFully((int) j);
            ooooooooooM1170oOooOoOooO = oOooOoOooO.m1170oOooOoOooO(interfaceC1313O0o0OO0o0O, c6454Oo0oOOo0oO);
        }
        return ooooooooooM1170oOooOoOooO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static long m1167oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(8);
        oOooOoOooO ooooooooooM1170oOooOoOooO = oOooOoOooO.m1170oOooOoOooO(interfaceC1313O0o0OO0o0O, c6454Oo0oOOo0oO);
        if (ooooooooooM1170oOooOoOooO.f1416oOooOoOooO != 1685272116) {
            interfaceC1313O0o0OO0o0O.resetPeekPosition();
            return -1L;
        }
        interfaceC1313O0o0OO0o0O.advancePeekPosition(8);
        c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
        interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, 8);
        long jM17503OOoOOOoO = c6454Oo0oOOo0oO.m17503OOoOOOoO();
        interfaceC1313O0o0OO0o0O.skipFully(((int) ooooooooooM1170oOooOoOooO.f1417oOooooOooo) + 8);
        return jM17503OOoOOOoO;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m1168oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(8);
        int i = oOooOoOooO.m1170oOooOoOooO(interfaceC1313O0o0OO0o0O, c6454Oo0oOOo0oO).f1416oOooOoOooO;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, 4);
        c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        if (iM17498O0oo0O0oo0 == 1463899717) {
            return true;
        }
        AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("WavHeaderReader", "Unsupported form type: " + iM17498O0oo0O0oo0);
        return false;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static oOoOoOoO m1169oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException {
        byte[] bArr;
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(16);
        oOooOoOooO ooooooooooM1166oOOoooOOoo = m1166oOOoooOOoo(WavUtil.FMT_FOURCC, interfaceC1313O0o0OO0o0O, c6454Oo0oOOo0oO);
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(ooooooooooM1166oOOoooOOoo.f1417oOooooOooo >= 16);
        interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, 16);
        c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
        int iM17507Oo0o0Oo0o0 = c6454Oo0oOOo0oO.m17507Oo0o0Oo0o0();
        int iM17507Oo0o0Oo0o02 = c6454Oo0oOOo0oO.m17507Oo0o0Oo0o0();
        int iM17506Oo0OoOo0Oo = c6454Oo0oOOo0oO.m17506Oo0OoOo0Oo();
        int iM17506Oo0OoOo0Oo2 = c6454Oo0oOOo0oO.m17506Oo0OoOo0Oo();
        int iM17507Oo0o0Oo0o03 = c6454Oo0oOOo0oO.m17507Oo0o0Oo0o0();
        int iM17507Oo0o0Oo0o04 = c6454Oo0oOOo0oO.m17507Oo0o0Oo0o0();
        int i = ((int) ooooooooooM1166oOOoooOOoo.f1417oOooooOooo) - 16;
        if (i > 0) {
            bArr = new byte[i];
            interfaceC1313O0o0OO0o0O.peekFully(bArr, 0, i);
        } else {
            bArr = AbstractC6462OooOoOooOo.f17690O00ooO00oo;
        }
        byte[] bArr2 = bArr;
        interfaceC1313O0o0OO0o0O.skipFully((int) (interfaceC1313O0o0OO0o0O.getPeekPosition() - interfaceC1313O0o0OO0o0O.getPosition()));
        return new oOoOoOoO(iM17507Oo0o0Oo0o0, iM17507Oo0o0Oo0o02, iM17506Oo0OoOo0Oo, iM17506Oo0OoOo0Oo2, iM17507Oo0o0Oo0o03, iM17507Oo0o0Oo0o04, bArr2);
    }
}
