package p052OO00OOO00O;

import androidx.media3.extractor.AacUtil;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.util.Arrays;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1317O0oOoO0oOo;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p140OoOoOoOo.O0o00O0o00;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p140OoOoOoOo.oOOoooOOoo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OO00OȰOO00OࢠȰ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1031oOooooOooo implements O0o00O0o00 {

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static final int[] f1319O0ooO0oo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static final int f1321OOo0OOo0;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f1322O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f1323O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f1324O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f1325O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f1326O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f1327O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f1328O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public InterfaceC1314O0o0oO0o0o f1329O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public InterfaceC1325OoO0OoO0 f1330O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public Oo0o0Oo0o0 f1331O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean f1332O0oOOO0oOO;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long f1333oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f1334oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final byte[] f1335oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f1336oOooooOooo;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static final InterfaceC1317O0oOoO0oOo f1316O0oOoO0oOo = new InterfaceC1317O0oOoO0oOo() { // from class: OO00OȰOO00OࢠȰ.oOooOęoOooOၑę
        @Override // p140OoOoOoOo.InterfaceC1317O0oOoO0oOo
        public final O0o00O0o00[] createExtractors() {
            return C1031oOooooOooo.m1096oOOoooOOoo();
        }
    };

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static final int[] f1317O0oo0O0oo0 = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static final byte[] f1318O0oooO0ooo = AbstractC6462OooOoOooOo.m17635o0OOOo0OOO("#!AMR\n");

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static final byte[] f1320OOOoOOOo = AbstractC6462OooOoOooOo.m17635o0OOOo0OOO("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f1319O0ooO0oo = iArr;
        f1321OOo0OOo0 = iArr[8];
    }

    public C1031oOooooOooo() {
        this(0);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m1094O00ooO00oo(int i, long j) {
        return (int) ((i * 8000000) / j);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static boolean m1095O0oO0O0oO0(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, byte[] bArr) {
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC1313O0o0OO0o0O.peekFully(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ O0o00O0o00[] m1096oOOoooOOoo() {
        return new O0o00O0o00[]{new C1031oOooooOooo()};
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m1097O000oO000o() {
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1330O0o0oO0o0o);
        AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1329O0o0OO0o0O);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final Oo0o0Oo0o0 m1098O0O0oO0O0o(long j, boolean z) {
        return new oOOoooOOoo(j, this.f1325O0OOoO0OOo, m1094O00ooO00oo(this.f1326O0Oo0O0Oo0, 20000L), this.f1326O0Oo0O0Oo0, z);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int m1099O0OOoO0OOo(int i) throws ParserException {
        if (m1101O0OooO0Ooo(i)) {
            return this.f1334oOoOoOoO ? f1319O0ooO0oo[i] : f1317O0oo0O0oo0[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f1334oOoOoOoO ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw ParserException.m8356oOooOoOooO(sb.toString(), null);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final boolean m1100O0Oo0O0Oo0(int i) {
        if (this.f1334oOoOoOoO) {
            return false;
        }
        return i < 12 || i > 14;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final boolean m1101O0OooO0Ooo(int i) {
        if (i < 0 || i > 15) {
            return false;
        }
        return m1102O0o00O0o00(i) || m1100O0Oo0O0Oo0(i);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final boolean m1102O0o00O0o00(int i) {
        if (this.f1334oOoOoOoO) {
            return i < 10 || i > 13;
        }
        return false;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m1103O0o0OO0o0O() {
        if (this.f1332O0oOOO0oOO) {
            return;
        }
        this.f1332O0oOOO0oOO = true;
        boolean z = this.f1334oOoOoOoO;
        this.f1330O0o0oO0o0o.mo3391oOoOoOoO(new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo(z ? "audio/amr-wb" : "audio/3gpp").m9260o00o0o00o0(f1321OOo0OOo0).m9245Ooo0OOoo0O(1).m9268o0Oo0o0Oo0(z ? AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND : 8000).m9242OoOoOOoOoO());
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m1104O0o0oO0o0o(long j, int i) {
        int i2;
        if (this.f1324O0O0oO0O0o) {
            return;
        }
        int i3 = this.f1336oOooooOooo;
        if ((i3 & 1) == 0 || j == -1 || !((i2 = this.f1326O0Oo0O0Oo0) == -1 || i2 == this.f1322O000oO000o)) {
            Oo0o0Oo0o0.C1322oOooooOooo c1322oOooooOooo = new Oo0o0Oo0o0.C1322oOooooOooo(-9223372036854775807L);
            this.f1331O0oO0O0oO0 = c1322oOooooOooo;
            this.f1329O0o0OO0o0O.mo1193oOooooOooo(c1322oOooooOooo);
            this.f1324O0O0oO0O0o = true;
            return;
        }
        if (this.f1327O0OooO0Ooo >= 20 || i == -1) {
            Oo0o0Oo0o0 oo0o0Oo0o0M1098O0O0oO0O0o = m1098O0O0oO0O0o(j, (i3 & 2) != 0);
            this.f1331O0oO0O0oO0 = oo0o0Oo0o0M1098O0O0oO0O0o;
            this.f1329O0o0OO0o0O.mo1193oOooooOooo(oo0o0Oo0o0M1098O0O0oO0O0o);
            this.f1324O0O0oO0O0o = true;
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final int m1105O0oOOO0oOO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException {
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        interfaceC1313O0o0OO0o0O.peekFully(this.f1335oOooOoOooO, 0, 1);
        byte b = this.f1335oOooOoOooO[0];
        if ((b & 131) <= 0) {
            return m1099O0OOoO0OOo((b >> 3) & 15);
        }
        throw ParserException.m8356oOooOoOooO("Invalid padding bits for frame header " + ((int) b), null);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final boolean m1106O0oOoO0oOo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        byte[] bArr = f1318O0oooO0ooo;
        if (m1095O0oO0O0oO0(interfaceC1313O0o0OO0o0O, bArr)) {
            this.f1334oOoOoOoO = false;
            interfaceC1313O0o0OO0o0O.skipFully(bArr.length);
            return true;
        }
        byte[] bArr2 = f1320OOOoOOOo;
        if (!m1095O0oO0O0oO0(interfaceC1313O0o0OO0o0O, bArr2)) {
            return false;
        }
        this.f1334oOoOoOoO = true;
        interfaceC1313O0o0OO0o0O.skipFully(bArr2.length);
        return true;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final int m1107O0oo0O0oo0(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException {
        if (this.f1323O00ooO00oo == 0) {
            try {
                int iM1105O0oOOO0oOO = m1105O0oOOO0oOO(interfaceC1313O0o0OO0o0O);
                this.f1322O000oO000o = iM1105O0oOOO0oOO;
                this.f1323O00ooO00oo = iM1105O0oOOO0oOO;
                if (this.f1326O0Oo0O0Oo0 == -1) {
                    this.f1325O0OOoO0OOo = interfaceC1313O0o0OO0o0O.getPosition();
                    this.f1326O0Oo0O0Oo0 = this.f1322O000oO000o;
                }
                if (this.f1326O0Oo0O0Oo0 == this.f1322O000oO000o) {
                    this.f1327O0OooO0Ooo++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iM3444O00ooO00oo = this.f1330O0o0oO0o0o.m3444O00ooO00oo(interfaceC1313O0o0OO0o0O, this.f1323O00ooO00oo, true);
        if (iM3444O00ooO00oo == -1) {
            return -1;
        }
        int i = this.f1323O00ooO00oo - iM3444O00ooO00oo;
        this.f1323O00ooO00oo = i;
        if (i > 0) {
            return 0;
        }
        this.f1330O0o0oO0o0o.mo3390oOOoooOOoo(this.f1328O0o00O0o00 + this.f1333oOOoooOOoo, 1, this.f1322O000oO000o, 0, null);
        this.f1333oOOoooOOoo += 20000;
        return 0;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo956oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) throws ParserException {
        m1097O000oO000o();
        if (interfaceC1313O0o0OO0o0O.getPosition() == 0 && !m1106O0oOoO0oOo(interfaceC1313O0o0OO0o0O)) {
            throw ParserException.m8356oOooOoOooO("Could not find AMR header.", null);
        }
        m1103O0o0OO0o0O();
        int iM1107O0oo0O0oo0 = m1107O0oo0O0oo0(interfaceC1313O0o0OO0o0O);
        m1104O0o0oO0o0o(interfaceC1313O0o0OO0o0O.getLength(), iM1107O0oo0O0oo0);
        return iM1107O0oo0O0oo0;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public void mo957oOooOoOooO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o) {
        this.f1329O0o0OO0o0O = interfaceC1314O0o0oO0o0o;
        this.f1330O0o0oO0o0o = interfaceC1314O0o0oO0o0o.track(0, 1);
        interfaceC1314O0o0oO0o0o.endTracks();
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo958oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        return m1106O0oOoO0oOo(interfaceC1313O0o0OO0o0O);
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void seek(long j, long j2) {
        this.f1333oOOoooOOoo = 0L;
        this.f1322O000oO000o = 0;
        this.f1323O00ooO00oo = 0;
        if (j != 0) {
            Oo0o0Oo0o0 oo0o0Oo0o0 = this.f1331O0oO0O0oO0;
            if (oo0o0Oo0o0 instanceof oOOoooOOoo) {
                this.f1328O0o00O0o00 = ((oOOoooOOoo) oo0o0Oo0o0).m3461oOooooOooo(j);
                return;
            }
        }
        this.f1328O0o00O0o00 = 0L;
    }

    public C1031oOooooOooo(int i) {
        this.f1336oOooooOooo = (i & 2) != 0 ? i | 1 : i;
        this.f1335oOooOoOooO = new byte[1];
        this.f1326O0Oo0O0Oo0 = -1;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void release() {
    }
}
