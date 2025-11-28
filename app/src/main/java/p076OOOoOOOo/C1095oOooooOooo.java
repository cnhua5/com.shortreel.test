package p076OOOoOOOo;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.common.base.AbstractC5168oOoOoOoO;
import com.google.common.collect.Oo00oOo00o;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.UByte;
import p071OOOOOOOO.O000oO000o;
import p071OOOOOOOO.oOoOoOoO;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Oo0o0Oo0o0;

/* renamed from: OOOoɃOOOoअɃ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1095oOooooOooo extends O000oO000o {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final oOooOoOooO f2134oOooooOooo = new oOooOoOooO() { // from class: OOOoɃOOOoअɃ.oOooOęoOooOၑę
        @Override // p076OOOoOOOo.C1095oOooooOooo.oOooOoOooO
        public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
            return C1095oOooooOooo.m1598oOoOoOoO(i, i2, i3, i4, i5);
        }
    };

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f2135oOooOoOooO;

    /* renamed from: OOOoɃOOOoअɃ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        boolean evaluate(int i, int i2, int i3, int i4, int i5);
    }

    /* renamed from: OOOoɃOOOoअɃ.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
    public static final class C0020oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f2136oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f2137oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean f2138oOooooOooo;

        public C0020oOooooOooo(int i, boolean z, int i2) {
            this.f2137oOooOoOooO = i;
            this.f2138oOooooOooo = z;
            this.f2136oOoOoOoO = i2;
        }
    }

    public C1095oOooooOooo() {
        this(null);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static ApicFrame m1574O00ooO00oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2) {
        int iM1594Oo0o0Oo0o0;
        String str;
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        Charset charsetM1591Oo00oOo00o = m1591Oo00oOo00o(iM17514OoOooOoOoo);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, i3);
        if (i2 == 2) {
            str = "image/" + AbstractC5168oOoOoOoO.m10735O000oO000o(new String(bArr, 0, 3, com.google.common.base.O000oO000o.f12353oOooooOooo));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            iM1594Oo0o0Oo0o0 = 2;
        } else {
            iM1594Oo0o0Oo0o0 = m1594Oo0o0Oo0o0(bArr, 0);
            String strM10735O000oO000o = AbstractC5168oOoOoOoO.m10735O000oO000o(new String(bArr, 0, iM1594Oo0o0Oo0o0, com.google.common.base.O000oO000o.f12353oOooooOooo));
            if (strM10735O000oO000o.indexOf(47) == -1) {
                str = "image/" + strM10735O000oO000o;
            } else {
                str = strM10735O000oO000o;
            }
        }
        int i4 = bArr[iM1594Oo0o0Oo0o0 + 1] & UByte.MAX_VALUE;
        int i5 = iM1594Oo0o0Oo0o0 + 2;
        int iM1593Oo0OoOo0Oo = m1593Oo0OoOo0Oo(bArr, i5, iM17514OoOooOoOoo);
        return new ApicFrame(str, new String(bArr, i5, iM1593Oo0OoOo0Oo - i5, charsetM1591Oo00oOo00o), i4, m1597oOOoooOOoo(bArr, iM1593Oo0OoOo0Oo + m1590OOoOOOoO(iM17514OoOooOoOoo), i3));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static BinaryFrame m1575O0O0oO0O0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, String str) {
        byte[] bArr = new byte[i];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, i);
        return new BinaryFrame(str, bArr);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static ChapterFrame m1576O0OOoO0OOo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2, boolean z, int i3, oOooOoOooO oooooooooo) throws Throwable {
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        int iM1594Oo0o0Oo0o0 = m1594Oo0o0Oo0o0(c6454Oo0oOOo0oO.m17486O000oO000o(), iM17487O00ooO00oo);
        String str = new String(c6454Oo0oOOo0oO.m17486O000oO000o(), iM17487O00ooO00oo, iM1594Oo0o0Oo0o0 - iM17487O00ooO00oo, com.google.common.base.O000oO000o.f12353oOooooOooo);
        c6454Oo0oOOo0oO.m17528o00O0o00O0(iM1594Oo0o0Oo0o0 + 1);
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        int iM17498O0oo0O0oo02 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        long jM17517Ooo0OOoo0O = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
        if (jM17517Ooo0OOoo0O == 4294967295L) {
            jM17517Ooo0OOoo0O = -1;
        }
        long jM17517Ooo0OOoo0O2 = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
        long j = jM17517Ooo0OOoo0O2 == 4294967295L ? -1L : jM17517Ooo0OOoo0O2;
        ArrayList arrayList = new ArrayList();
        int i4 = iM17487O00ooO00oo + i;
        while (c6454Oo0oOOo0oO.m17487O00ooO00oo() < i4) {
            Id3Frame id3FrameM1579O0o00O0o00 = m1579O0o00O0o00(i2, c6454Oo0oOOo0oO, z, i3, oooooooooo);
            if (id3FrameM1579O0o00O0o00 != null) {
                arrayList.add(id3FrameM1579O0o00O0o00);
            }
        }
        return new ChapterFrame(str, iM17498O0oo0O0oo0, iM17498O0oo0O0oo02, jM17517Ooo0OOoo0O, j, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static ChapterTocFrame m1577O0Oo0O0Oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2, boolean z, int i3, oOooOoOooO oooooooooo) throws Throwable {
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        int iM1594Oo0o0Oo0o0 = m1594Oo0o0Oo0o0(c6454Oo0oOOo0oO.m17486O000oO000o(), iM17487O00ooO00oo);
        String str = new String(c6454Oo0oOOo0oO.m17486O000oO000o(), iM17487O00ooO00oo, iM1594Oo0o0Oo0o0 - iM17487O00ooO00oo, com.google.common.base.O000oO000o.f12353oOooooOooo);
        c6454Oo0oOOo0oO.m17528o00O0o00O0(iM1594Oo0o0Oo0o0 + 1);
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        boolean z2 = (iM17514OoOooOoOoo & 2) != 0;
        boolean z3 = (iM17514OoOooOoOoo & 1) != 0;
        int iM17514OoOooOoOoo2 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        String[] strArr = new String[iM17514OoOooOoOoo2];
        for (int i4 = 0; i4 < iM17514OoOooOoOoo2; i4++) {
            int iM17487O00ooO00oo2 = c6454Oo0oOOo0oO.m17487O00ooO00oo();
            int iM1594Oo0o0Oo0o02 = m1594Oo0o0Oo0o0(c6454Oo0oOOo0oO.m17486O000oO000o(), iM17487O00ooO00oo2);
            strArr[i4] = new String(c6454Oo0oOOo0oO.m17486O000oO000o(), iM17487O00ooO00oo2, iM1594Oo0o0Oo0o02 - iM17487O00ooO00oo2, com.google.common.base.O000oO000o.f12353oOooooOooo);
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM1594Oo0o0Oo0o02 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = iM17487O00ooO00oo + i;
        while (c6454Oo0oOOo0oO.m17487O00ooO00oo() < i5) {
            Id3Frame id3FrameM1579O0o00O0o00 = m1579O0o00O0o00(i2, c6454Oo0oOOo0oO, z, i3, oooooooooo);
            if (id3FrameM1579O0o00O0o00 != null) {
                arrayList.add(id3FrameM1579O0o00O0o00);
            }
        }
        return new ChapterTocFrame(str, z2, z3, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static CommentFrame m1578O0OooO0Ooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        if (i < 4) {
            return null;
        }
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        Charset charsetM1591Oo00oOo00o = m1591Oo00oOo00o(iM17514OoOooOoOoo);
        byte[] bArr = new byte[3];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr2, 0, i2);
        int iM1593Oo0OoOo0Oo = m1593Oo0OoOo0Oo(bArr2, 0, iM17514OoOooOoOoo);
        String str2 = new String(bArr2, 0, iM1593Oo0OoOo0Oo, charsetM1591Oo00oOo00o);
        int iM1590OOoOOOoO = iM1593Oo0OoOo0Oo + m1590OOoOOOoO(iM17514OoOooOoOoo);
        return new CommentFrame(str, str2, m1584O0oOoO0oOo(bArr2, iM1590OOoOOOoO, m1593Oo0OoOo0Oo(bArr2, iM1590OOoOOOoO, iM17514OoOooOoOoo), charsetM1591Oo00oOo00o));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f5 A[Catch: all -> 0x01e0, TryCatch #0 {all -> 0x01e0, blocks: (B:168:0x01ff, B:156:0x01db, B:165:0x01f0, B:166:0x01f5), top: B:175:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ff A[Catch: all -> 0x01e0, TRY_LEAVE, TryCatch #0 {all -> 0x01e0, blocks: (B:168:0x01ff, B:156:0x01db, B:165:0x01f0, B:166:0x01f5), top: B:175:0x0109 }] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.id3.Id3Frame m1579O0o00O0o00(int r18, p232o0ooo0oo.C6454Oo0oOOo0oO r19, boolean r20, int r21, p076OOOoOOOo.C1095oOooooOooo.oOooOoOooO r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p076OOOoOOOo.C1095oOooooOooo.m1579O0o00O0o00(int, o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ, boolean, int, OOOoɃOOOoअɃ.oOoooĚoOoooюĚ$oOooOęoOooOၑę):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static GeobFrame m1580O0o0OO0o0O(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        Charset charsetM1591Oo00oOo00o = m1591Oo00oOo00o(iM17514OoOooOoOoo);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, i2);
        int iM1594Oo0o0Oo0o0 = m1594Oo0o0Oo0o0(bArr, 0);
        String str = new String(bArr, 0, iM1594Oo0o0Oo0o0, com.google.common.base.O000oO000o.f12353oOooooOooo);
        int i3 = iM1594Oo0o0Oo0o0 + 1;
        int iM1593Oo0OoOo0Oo = m1593Oo0OoOo0Oo(bArr, i3, iM17514OoOooOoOoo);
        String strM1584O0oOoO0oOo = m1584O0oOoO0oOo(bArr, i3, iM1593Oo0OoOo0Oo, charsetM1591Oo00oOo00o);
        int iM1590OOoOOOoO = iM1593Oo0OoOo0Oo + m1590OOoOOOoO(iM17514OoOooOoOoo);
        int iM1593Oo0OoOo0Oo2 = m1593Oo0OoOo0Oo(bArr, iM1590OOoOOOoO, iM17514OoOooOoOoo);
        return new GeobFrame(str, strM1584O0oOoO0oOo, m1584O0oOoO0oOo(bArr, iM1590OOoOOOoO, iM1593Oo0OoOo0Oo2, charsetM1591Oo00oOo00o), m1597oOOoooOOoo(bArr, iM1593Oo0OoOo0Oo2 + m1590OOoOOOoO(iM17514OoOooOoOoo), i2));
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static C0020oOooooOooo m1581O0o0oO0o0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        if (c6454Oo0oOOo0oO.m17533oOooOoOooO() < 10) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iM17518Ooo0oOoo0o = c6454Oo0oOOo0oO.m17518Ooo0oOoo0o();
        if (iM17518Ooo0oOoo0o != 4801587) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iM17518Ooo0oOoo0o)));
            return null;
        }
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        c6454Oo0oOOo0oO.m17530o00Oo00O(1);
        int iM17514OoOooOoOoo2 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        int iM17513OoOoOOoOoO = c6454Oo0oOOo0oO.m17513OoOoOOoOoO();
        if (iM17514OoOooOoOoo == 2) {
            if ((iM17514OoOooOoOoo2 & 64) != 0) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iM17514OoOooOoOoo == 3) {
            if ((iM17514OoOooOoOoo2 & 64) != 0) {
                int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
                c6454Oo0oOOo0oO.m17530o00Oo00O(iM17498O0oo0O0oo0);
                iM17513OoOoOOoOoO -= iM17498O0oo0O0oo0 + 4;
            }
        } else {
            if (iM17514OoOooOoOoo != 4) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iM17514OoOooOoOoo);
                return null;
            }
            if ((iM17514OoOooOoOoo2 & 64) != 0) {
                int iM17513OoOoOOoOoO2 = c6454Oo0oOOo0oO.m17513OoOoOOoOoO();
                c6454Oo0oOOo0oO.m17530o00Oo00O(iM17513OoOoOOoOoO2 - 4);
                iM17513OoOoOOoOoO -= iM17513OoOoOOoOoO2;
            }
            if ((iM17514OoOooOoOoo2 & 16) != 0) {
                iM17513OoOoOOoOoO -= 10;
            }
        }
        return new C0020oOooooOooo(iM17514OoOooOoOoo, iM17514OoOooOoOoo < 4 && (iM17514OoOooOoOoo2 & 128) != 0, iM17513OoOoOOoOoO);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static MlltFrame m1582O0oO0O0oO0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
        int iM17518Ooo0oOoo0o = c6454Oo0oOOo0oO.m17518Ooo0oOoo0o();
        int iM17518Ooo0oOoo0o2 = c6454Oo0oOOo0oO.m17518Ooo0oOoo0o();
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        int iM17514OoOooOoOoo2 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        Oo0o0Oo0o0 oo0o0Oo0o0 = new Oo0o0Oo0o0();
        oo0o0Oo0o0.m17475O0o0oO0o0o(c6454Oo0oOOo0oO);
        int i2 = ((i - 10) * 8) / (iM17514OoOooOoOoo + iM17514OoOooOoOoo2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iM17470O0OOoO0OOo = oo0o0Oo0o0.m17470O0OOoO0OOo(iM17514OoOooOoOoo);
            int iM17470O0OOoO0OOo2 = oo0o0Oo0o0.m17470O0OOoO0OOo(iM17514OoOooOoOoo2);
            iArr[i3] = iM17470O0OOoO0OOo;
            iArr2[i3] = iM17470O0OOoO0OOo2;
        }
        return new MlltFrame(iM17523OoooOooo, iM17518Ooo0oOoo0o, iM17518Ooo0oOoo0o2, iArr, iArr2);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static PrivFrame m1583O0oOOO0oOO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        byte[] bArr = new byte[i];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, i);
        int iM1594Oo0o0Oo0o0 = m1594Oo0o0Oo0o0(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iM1594Oo0o0Oo0o0, com.google.common.base.O000oO000o.f12353oOooooOooo), m1597oOOoooOOoo(bArr, iM1594Oo0o0Oo0o0 + 1, i));
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static String m1584O0oOoO0oOo(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static TextInformationFrame m1585O0oo0O0oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, String str) {
        if (i < 1) {
            return null;
        }
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, i2);
        return new TextInformationFrame(str, null, m1587O0ooO0oo(bArr, iM17514OoOooOoOoo, 0));
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static TextInformationFrame m1586O0oooO0ooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        if (i < 1) {
            return null;
        }
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, i2);
        int iM1593Oo0OoOo0Oo = m1593Oo0OoOo0Oo(bArr, 0, iM17514OoOooOoOoo);
        return new TextInformationFrame("TXXX", new String(bArr, 0, iM1593Oo0OoOo0Oo, m1591Oo00oOo00o(iM17514OoOooOoOoo)), m1587O0ooO0oo(bArr, iM17514OoOooOoOoo, iM1593Oo0OoOo0Oo + m1590OOoOOOoO(iM17514OoOooOoOoo)));
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static Oo00oOo00o m1587O0ooO0oo(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return Oo00oOo00o.m10883OOOoOOOo("");
        }
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
        int iM1593Oo0OoOo0Oo = m1593Oo0OoOo0Oo(bArr, i2, i);
        while (i2 < iM1593Oo0OoOo0Oo) {
            c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(new String(bArr, i2, iM1593Oo0OoOo0Oo - i2, m1591Oo00oOo00o(i)));
            i2 = m1590OOoOOOoO(i) + iM1593Oo0OoOo0Oo;
            iM1593Oo0OoOo0Oo = m1593Oo0OoOo0Oo(bArr, i2, i);
        }
        Oo00oOo00o oo00oOo00oM10898O0o0oO0o0o = c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
        return oo00oOo00oM10898O0o0oO0o0o.isEmpty() ? Oo00oOo00o.m10883OOOoOOOo("") : oo00oOo00oM10898O0o0oO0o0o;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static UrlLinkFrame m1588OOOoOOOo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, String str) {
        byte[] bArr = new byte[i];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, m1594Oo0o0Oo0o0(bArr, 0), com.google.common.base.O000oO000o.f12353oOooooOooo));
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static UrlLinkFrame m1589OOo0OOo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        if (i < 1) {
            return null;
        }
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, i2);
        int iM1593Oo0OoOo0Oo = m1593Oo0OoOo0Oo(bArr, 0, iM17514OoOooOoOoo);
        String str = new String(bArr, 0, iM1593Oo0OoOo0Oo, m1591Oo00oOo00o(iM17514OoOooOoOoo));
        int iM1590OOoOOOoO = iM1593Oo0OoOo0Oo + m1590OOoOOOoO(iM17514OoOooOoOoo);
        return new UrlLinkFrame("WXXX", str, m1584O0oOoO0oOo(bArr, iM1590OOoOOOoO, m1594Oo0o0Oo0o0(bArr, iM1590OOoOOOoO), com.google.common.base.O000oO000o.f12353oOooooOooo));
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static int m1590OOoOOOoO(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static Charset m1591Oo00oOo00o(int i) {
        return i != 1 ? i != 2 ? i != 3 ? com.google.common.base.O000oO000o.f12353oOooooOooo : com.google.common.base.O000oO000o.f12351oOoOoOoO : com.google.common.base.O000oO000o.f12350oOOoooOOoo : com.google.common.base.O000oO000o.f12349O00ooO00oo;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static String m1592Oo0OOOo0OO(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static int m1593Oo0OoOo0Oo(byte[] bArr, int i, int i2) {
        int iM1594Oo0o0Oo0o0 = m1594Oo0o0Oo0o0(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iM1594Oo0o0Oo0o0;
        }
        while (iM1594Oo0o0Oo0o0 < bArr.length - 1) {
            if ((iM1594Oo0o0Oo0o0 - i) % 2 == 0 && bArr[iM1594Oo0o0Oo0o0 + 1] == 0) {
                return iM1594Oo0o0Oo0o0;
            }
            iM1594Oo0o0Oo0o0 = m1594Oo0o0Oo0o0(bArr, iM1594Oo0o0Oo0o0 + 1);
        }
        return bArr.length;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public static int m1594Oo0o0Oo0o0(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static int m1595Oo0oOOo0oO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        byte[] bArrM17486O000oO000o = c6454Oo0oOOo0oO.m17486O000oO000o();
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        int i2 = iM17487O00ooO00oo;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iM17487O00ooO00oo + i) {
                return i;
            }
            if ((bArrM17486O000oO000o[i2] & UByte.MAX_VALUE) == 255 && bArrM17486O000oO000o[i3] == 0) {
                System.arraycopy(bArrM17486O000oO000o, i2 + 2, bArrM17486O000oO000o, i3, (i - (i2 - iM17487O00ooO00oo)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[PHI: r3
  0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m1596OoO0OoO0(p232o0ooo0oo.C6454Oo0oOOo0oO r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r1.m17487O00ooO00oo()
        L8:
            int r3 = r1.m17533oOooOoOooO()     // Catch: java.lang.Throwable -> L22
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lae
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L25
            int r7 = r1.m17498O0oo0O0oo0()     // Catch: java.lang.Throwable -> L22
            long r8 = r1.m17517Ooo0OOoo0O()     // Catch: java.lang.Throwable -> L22
            int r10 = r1.m17523OoooOooo()     // Catch: java.lang.Throwable -> L22
            goto L2f
        L22:
            r0 = move-exception
            goto Lb2
        L25:
            int r7 = r1.m17518Ooo0oOoo0o()     // Catch: java.lang.Throwable -> L22
            int r8 = r1.m17518Ooo0oOoo0o()     // Catch: java.lang.Throwable -> L22
            long r8 = (long) r8
            r10 = r6
        L2f:
            r11 = 0
            if (r7 != 0) goto L3d
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3d
            if (r10 != 0) goto L3d
            r1.m17528o00O0o00O0(r2)
            return r4
        L3d:
            r7 = 4
            if (r0 != r7) goto L6e
            if (r21 != 0) goto L6e
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4e
            r1.m17528o00O0o00O0(r2)
            return r6
        L4e:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6e:
            if (r0 != r7) goto L7e
            r3 = r10 & 64
            if (r3 == 0) goto L76
            r3 = r4
            goto L77
        L76:
            r3 = r6
        L77:
            r7 = r10 & 1
            if (r7 == 0) goto L7c
            goto L8e
        L7c:
            r4 = r6
            goto L8e
        L7e:
            if (r0 != r3) goto L8c
            r3 = r10 & 32
            if (r3 == 0) goto L86
            r3 = r4
            goto L87
        L86:
            r3 = r6
        L87:
            r7 = r10 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L7c
            goto L8e
        L8c:
            r3 = r6
            r4 = r3
        L8e:
            if (r4 == 0) goto L92
            int r3 = r3 + 4
        L92:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L9b
            r1.m17528o00O0o00O0(r2)
            return r6
        L9b:
            int r3 = r1.m17533oOooOoOooO()     // Catch: java.lang.Throwable -> L22
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La8
            r1.m17528o00O0o00O0(r2)
            return r6
        La8:
            int r3 = (int) r8
            r1.m17530o00Oo00O(r3)     // Catch: java.lang.Throwable -> L22
            goto L8
        Lae:
            r1.m17528o00O0o00O0(r2)
            return r4
        Lb2:
            r1.m17528o00O0o00O0(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p076OOOoOOOo.C1095oOooooOooo.m1596OoO0OoO0(o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ, int, int, boolean):boolean");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static byte[] m1597oOOoooOOoo(byte[] bArr, int i, int i2) {
        return i2 <= i ? AbstractC6462OooOoOooOo.f17690O00ooO00oo : Arrays.copyOfRange(bArr, i, i2);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ boolean m1598oOoOoOoO(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Metadata m1599O000oO000o(byte[] bArr, int i) throws Throwable {
        ArrayList arrayList = new ArrayList();
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(bArr, i);
        C0020oOooooOooo c0020oOooooOoooM1581O0o0oO0o0o = m1581O0o0oO0o0o(c6454Oo0oOOo0oO);
        if (c0020oOooooOoooM1581O0o0oO0o0o == null) {
            return null;
        }
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        int i2 = c0020oOooooOoooM1581O0o0oO0o0o.f2137oOooOoOooO == 2 ? 6 : 10;
        int iM1595Oo0oOOo0oO = c0020oOooooOoooM1581O0o0oO0o0o.f2136oOoOoOoO;
        if (c0020oOooooOoooM1581O0o0oO0o0o.f2138oOooooOooo) {
            iM1595Oo0oOOo0oO = m1595Oo0oOOo0oO(c6454Oo0oOOo0oO, c0020oOooooOoooM1581O0o0oO0o0o.f2136oOoOoOoO);
        }
        c6454Oo0oOOo0oO.m17526o000oo000o(iM17487O00ooO00oo + iM1595Oo0oOOo0oO);
        boolean z = false;
        if (!m1596OoO0OoO0(c6454Oo0oOOo0oO, c0020oOooooOoooM1581O0o0oO0o0o.f2137oOooOoOooO, i2, false)) {
            if (c0020oOooooOoooM1581O0o0oO0o0o.f2137oOooOoOooO != 4 || !m1596OoO0OoO0(c6454Oo0oOOo0oO, 4, i2, true)) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + c0020oOooooOoooM1581O0o0oO0o0o.f2137oOooOoOooO);
                return null;
            }
            z = true;
        }
        while (c6454Oo0oOOo0oO.m17533oOooOoOooO() >= i2) {
            Id3Frame id3FrameM1579O0o00O0o00 = m1579O0o00O0o00(c0020oOooooOoooM1581O0o0oO0o0o.f2137oOooOoOooO, c6454Oo0oOOo0oO, z, i2, this.f2135oOooOoOooO);
            if (id3FrameM1579O0o00O0o00 != null) {
                arrayList.add(id3FrameM1579O0o00O0o00);
            }
        }
        return new Metadata(arrayList);
    }

    @Override // p071OOOOOOOO.O000oO000o
    /* renamed from: oOoooĚoOoooюĚ */
    public Metadata mo1513oOooooOooo(oOoOoOoO oooooooo, ByteBuffer byteBuffer) {
        return m1599O000oO000o(byteBuffer.array(), byteBuffer.limit());
    }

    public C1095oOooooOooo(oOooOoOooO oooooooooo) {
        this.f2135oOooOoOooO = oooooooooo;
    }
}
