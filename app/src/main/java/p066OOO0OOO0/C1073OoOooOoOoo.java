package p066OOO0OOO0;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.ParserException;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1317O0oOoO0oOo;
import p140OoOoOoOo.O0o00O0o00;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOO0ȻOOO0ůȻ.OoOooƔOoOooғƔ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1073OoOooOoOoo implements O0o00O0o00 {

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static final InterfaceC1317O0oOoO0oOo f2004OOOoOOOo = new InterfaceC1317O0oOoO0oOo() { // from class: OOO0ȻOOO0ůȻ.OoOoOƓOoOoOಢƓ
        @Override // p140OoOoOoOo.InterfaceC1317O0oOoO0oOo
        public final O0o00O0o00[] createExtractors() {
            return C1073OoOooOoOoo.m1479oOOoooOOoo();
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final SparseIntArray f2005O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Ooo00Ooo00.oOoOoOoO f2006O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final SparseArray f2007O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final SparseBooleanArray f2008O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final SparseBooleanArray f2009O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final C1075OoOoOoOo f2010O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public OoOO0OoOO0 f2011O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public InterfaceC1314O0o0oO0o0o f2012O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f2013O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean f2014O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean f2015O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean f2016O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public Ooo00Ooo00 f2017O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public int f2018O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f2019O0ooO0oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f2020oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final List f2021oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f2022oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f2023oOooooOooo;

    public C1073OoOooOoOoo() {
        this(0);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static /* synthetic */ int m1468O0OooO0Ooo(C1073OoOooOoOoo c1073OoOooOoOoo) {
        int i = c1073OoOooOoOoo.f2013O0o0oO0o0o;
        c1073OoOooOoOoo.f2013O0o0oO0o0o = i + 1;
        return i;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    private void m1478OOoOOOoO(long j) {
        if (this.f2015O0oOOO0oOO) {
            return;
        }
        this.f2015O0oOOO0oOO = true;
        if (this.f2010O0OooO0Ooo.m1493oOooooOooo() == -9223372036854775807L) {
            this.f2012O0o0OO0o0O.mo1193oOooooOooo(new Oo0o0Oo0o0.C1322oOooooOooo(this.f2010O0OooO0Ooo.m1493oOooooOooo()));
            return;
        }
        OoOO0OoOO0 ooOO0OoOO0 = new OoOO0OoOO0(this.f2010O0OooO0Ooo.m1491oOoOoOoO(), this.f2010O0OooO0Ooo.m1493oOooooOooo(), j, this.f2018O0oooO0ooo, this.f2023oOooooOooo);
        this.f2011O0o00O0o00 = ooOO0OoOO0;
        this.f2012O0o0OO0o0O.mo1193oOooooOooo(ooOO0OoOO0.m3471oOooooOooo());
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ O0o00O0o00[] m1479oOOoooOOoo() {
        return new O0o00O0o00[]{new C1073OoOooOoOoo()};
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final boolean m1480OOOoOOOo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        byte[] bArrM17486O000oO000o = this.f2020oOOoooOOoo.m17486O000oO000o();
        if (9400 - this.f2020oOOoooOOoo.m17487O00ooO00oo() < 188) {
            int iM17533oOooOoOooO = this.f2020oOOoooOOoo.m17533oOooOoOooO();
            if (iM17533oOooOoOooO > 0) {
                System.arraycopy(bArrM17486O000oO000o, this.f2020oOOoooOOoo.m17487O00ooO00oo(), bArrM17486O000oO000o, 0, iM17533oOooOoOooO);
            }
            this.f2020oOOoooOOoo.m17525o000Oo000O(bArrM17486O000oO000o, iM17533oOooOoOooO);
        }
        while (this.f2020oOOoooOOoo.m17533oOooOoOooO() < 188) {
            int iM17488O0O0oO0O0o = this.f2020oOOoooOOoo.m17488O0O0oO0O0o();
            int i = interfaceC1313O0o0OO0o0O.read(bArrM17486O000oO000o, iM17488O0O0oO0O0o, 9400 - iM17488O0O0oO0O0o);
            if (i == -1) {
                return false;
            }
            this.f2020oOOoooOOoo.m17526o000oo000o(iM17488O0O0oO0O0o + i);
        }
        return true;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final int m1481OOo0OOo0() throws ParserException {
        int iM17487O00ooO00oo = this.f2020oOOoooOOoo.m17487O00ooO00oo();
        int iM17488O0O0oO0O0o = this.f2020oOOoooOOoo.m17488O0O0oO0O0o();
        int iM1500oOooOoOooO = AbstractC1078Ooo0OOoo0O.m1500oOooOoOooO(this.f2020oOOoooOOoo.m17486O000oO000o(), iM17487O00ooO00oo, iM17488O0O0oO0O0o);
        this.f2020oOOoooOOoo.m17528o00O0o00O0(iM1500oOooOoOooO);
        int i = iM1500oOooOoOooO + 188;
        if (i <= iM17488O0O0oO0O0o) {
            this.f2019O0ooO0oo = 0;
            return i;
        }
        int i2 = this.f2019O0ooO0oo + (iM1500oOooOoOooO - iM17487O00ooO00oo);
        this.f2019O0ooO0oo = i2;
        if (this.f2022oOooOoOooO != 2 || i2 <= 376) {
            return i;
        }
        throw ParserException.m8356oOooOoOooO("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final void m1482Oo00oOo00o() {
        this.f2008O0OOoO0OOo.clear();
        this.f2007O0O0oO0O0o.clear();
        SparseArray sparseArrayCreateInitialPayloadReaders = this.f2006O00ooO00oo.createInitialPayloadReaders();
        int size = sparseArrayCreateInitialPayloadReaders.size();
        for (int i = 0; i < size; i++) {
            this.f2007O0O0oO0O0o.put(sparseArrayCreateInitialPayloadReaders.keyAt(i), (Ooo00Ooo00) sparseArrayCreateInitialPayloadReaders.valueAt(i));
        }
        this.f2007O0O0oO0O0o.put(0, new C1071OoO0oOoO0o(new oOooOoOooO()));
        this.f2017O0oo0O0oo0 = null;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final boolean m1483Oo0OOOo0OO(int i) {
        return this.f2022oOooOoOooO == 2 || this.f2014O0oO0O0oO0 || !this.f2009O0Oo0O0Oo0.get(i, false);
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo956oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) throws ParserException {
        long j;
        long length = interfaceC1313O0o0OO0o0O.getLength();
        if (this.f2014O0oO0O0oO0) {
            if (length != -1 && this.f2022oOooOoOooO != 2 && !this.f2010O0OooO0Ooo.m1490oOOoooOOoo()) {
                return this.f2010O0OooO0Ooo.m1485O000oO000o(interfaceC1313O0o0OO0o0O, c1321Oo0OoOo0Oo, this.f2018O0oooO0ooo);
            }
            m1478OOoOOOoO(length);
            if (this.f2016O0oOoO0oOo) {
                this.f2016O0oOoO0oOo = false;
                seek(0L, 0L);
                if (interfaceC1313O0o0OO0o0O.getPosition() != 0) {
                    c1321Oo0OoOo0Oo.f4095oOooOoOooO = 0L;
                    return 1;
                }
            }
            OoOO0OoOO0 ooOO0OoOO0 = this.f2011O0o00O0o00;
            if (ooOO0OoOO0 != null && ooOO0OoOO0.m3468oOOoooOOoo()) {
                return this.f2011O0o00O0o00.m3469oOoOoOoO(interfaceC1313O0o0OO0o0O, c1321Oo0OoOo0Oo);
            }
        }
        if (!m1480OOOoOOOo(interfaceC1313O0o0OO0o0O)) {
            return -1;
        }
        int iM1481OOo0OOo0 = m1481OOo0OOo0();
        int iM17488O0O0oO0O0o = this.f2020oOOoooOOoo.m17488O0O0oO0O0o();
        if (iM1481OOo0OOo0 > iM17488O0O0oO0O0o) {
            return 0;
        }
        int iM17498O0oo0O0oo0 = this.f2020oOOoooOOoo.m17498O0oo0O0oo0();
        if ((8388608 & iM17498O0oo0O0oo0) != 0) {
            this.f2020oOOoooOOoo.m17528o00O0o00O0(iM1481OOo0OOo0);
            return 0;
        }
        int i = (4194304 & iM17498O0oo0O0oo0) != 0 ? 1 : 0;
        int i2 = (2096896 & iM17498O0oo0O0oo0) >> 8;
        boolean z = (iM17498O0oo0O0oo0 & 32) != 0;
        Ooo00Ooo00 ooo00Ooo00 = (iM17498O0oo0O0oo0 & 16) != 0 ? (Ooo00Ooo00) this.f2007O0O0oO0O0o.get(i2) : null;
        if (ooo00Ooo00 == null) {
            this.f2020oOOoooOOoo.m17528o00O0o00O0(iM1481OOo0OOo0);
            return 0;
        }
        if (this.f2022oOooOoOooO != 2) {
            int i3 = iM17498O0oo0O0oo0 & 15;
            j = -1;
            int i4 = this.f2005O000oO000o.get(i2, i3 - 1);
            this.f2005O000oO000o.put(i2, i3);
            if (i4 == i3) {
                this.f2020oOOoooOOoo.m17528o00O0o00O0(iM1481OOo0OOo0);
                return 0;
            }
            if (i3 != ((i4 + 1) & 15)) {
                ooo00Ooo00.seek();
            }
        } else {
            j = -1;
        }
        if (z) {
            int iM17514OoOooOoOoo = this.f2020oOOoooOOoo.m17514OoOooOoOoo();
            i |= (this.f2020oOOoooOOoo.m17514OoOooOoOoo() & 64) != 0 ? 2 : 0;
            this.f2020oOOoooOOoo.m17530o00Oo00O(iM17514OoOooOoOoo - 1);
        }
        boolean z2 = this.f2014O0oO0O0oO0;
        if (m1483Oo0OOOo0OO(i2)) {
            this.f2020oOOoooOOoo.m17526o000oo000o(iM1481OOo0OOo0);
            ooo00Ooo00.mo1436oOooooOooo(this.f2020oOOoooOOoo, i);
            this.f2020oOOoooOOoo.m17526o000oo000o(iM17488O0O0oO0O0o);
        }
        if (this.f2022oOooOoOooO != 2 && !z2 && this.f2014O0oO0O0oO0 && length != j) {
            this.f2016O0oOoO0oOo = true;
        }
        this.f2020oOOoooOOoo.m17528o00O0o00O0(iM1481OOo0OOo0);
        return 0;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public void mo957oOooOoOooO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o) {
        this.f2012O0o0OO0o0O = interfaceC1314O0o0oO0o0o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoooĚoOoooюĚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo958oOooooOooo(p140OoOoOoOo.InterfaceC1313O0o0OO0o0O r7) {
        /*
            r6 = this;
            o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ r0 = r6.f2020oOOoooOOoo
            byte[] r0 = r0.m17486O000oO000o()
            r1 = 940(0x3ac, float:1.317E-42)
            r2 = 0
            r7.peekFully(r0, r2, r1)
            r1 = r2
        Ld:
            r3 = 188(0xbc, float:2.63E-43)
            if (r1 >= r3) goto L29
            r3 = r2
        L12:
            r4 = 5
            if (r3 >= r4) goto L24
            int r4 = r3 * 188
            int r4 = r4 + r1
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L21
            int r1 = r1 + 1
            goto Ld
        L21:
            int r3 = r3 + 1
            goto L12
        L24:
            r7.skipFully(r1)
            r7 = 1
            return r7
        L29:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p066OOO0OOO0.C1073OoOooOoOoo.mo958oOooooOooo(OoOoȮOoOoՏȮ.O0o0OŮO0o0OࢎŮ):boolean");
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void seek(long j, long j2) {
        OoOO0OoOO0 ooOO0OoOO0;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f2022oOooOoOooO != 2);
        int size = this.f2021oOoOoOoO.size();
        for (int i = 0; i < size; i++) {
            p232o0ooo0oo.Ooo00Ooo00 ooo00Ooo00 = (p232o0ooo0oo.Ooo00Ooo00) this.f2021oOoOoOoO.get(i);
            boolean z = ooo00Ooo00.m17574O000oO000o() == -9223372036854775807L;
            if (!z) {
                long jM17577oOoOoOoO = ooo00Ooo00.m17577oOoOoOoO();
                z = (jM17577oOoOoOoO == -9223372036854775807L || jM17577oOoOoOoO == 0 || jM17577oOoOoOoO == j2) ? false : true;
            }
            if (z) {
                ooo00Ooo00.m17575O0O0oO0O0o(j2);
            }
        }
        if (j2 != 0 && (ooOO0OoOO0 = this.f2011O0o00O0o00) != null) {
            ooOO0OoOO0.m3466O0OOoO0OOo(j2);
        }
        this.f2020oOOoooOOoo.m17524o0000o0000(0);
        this.f2005O000oO000o.clear();
        for (int i2 = 0; i2 < this.f2007O0O0oO0O0o.size(); i2++) {
            ((Ooo00Ooo00) this.f2007O0O0oO0O0o.valueAt(i2)).seek();
        }
        this.f2019O0ooO0oo = 0;
    }

    public C1073OoOooOoOoo(int i) {
        this(1, i, TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    public C1073OoOooOoOoo(int i, int i2, int i3) {
        this(i, new p232o0ooo0oo.Ooo00Ooo00(0L), new C1057O0OooO0Ooo(i2), i3);
    }

    public C1073OoOooOoOoo(int i, p232o0ooo0oo.Ooo00Ooo00 ooo00Ooo00, Ooo00Ooo00.oOoOoOoO oooooooo, int i2) {
        this.f2006O00ooO00oo = (Ooo00Ooo00.oOoOoOoO) AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooo);
        this.f2023oOooooOooo = i2;
        this.f2022oOooOoOooO = i;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.f2021oOoOoOoO = arrayList;
            arrayList.add(ooo00Ooo00);
        } else {
            this.f2021oOoOoOoO = Collections.singletonList(ooo00Ooo00);
        }
        this.f2020oOOoooOOoo = new C6454Oo0oOOo0oO(new byte[AVMDLDataLoader.KeyIsIgnorePlayInfo], 0);
        this.f2008O0OOoO0OOo = new SparseBooleanArray();
        this.f2009O0Oo0O0Oo0 = new SparseBooleanArray();
        this.f2007O0O0oO0O0o = new SparseArray();
        this.f2005O000oO000o = new SparseIntArray();
        this.f2010O0OooO0Ooo = new C1075OoOoOoOo(i2);
        this.f2012O0o0OO0o0O = InterfaceC1314O0o0oO0o0o.f4066oOooOoOooO;
        this.f2018O0oooO0ooo = -1;
        m1482Oo00oOo00o();
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void release() {
    }

    /* renamed from: OOO0ȻOOO0ůȻ.OoOooƔOoOooғƔ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements InterfaceC1072OoO0OoO0 {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final p232o0ooo0oo.Oo0o0Oo0o0 f2024oOooOoOooO = new p232o0ooo0oo.Oo0o0Oo0o0(new byte[4]);

        public oOooOoOooO() {
        }

        @Override // p066OOO0OOO0.InterfaceC1072OoO0OoO0
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo1430oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
            if (c6454Oo0oOOo0oO.m17514OoOooOoOoo() == 0 && (c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 128) != 0) {
                c6454Oo0oOOo0oO.m17530o00Oo00O(6);
                int iM17533oOooOoOooO = c6454Oo0oOOo0oO.m17533oOooOoOooO() / 4;
                for (int i = 0; i < iM17533oOooOoOooO; i++) {
                    c6454Oo0oOOo0oO.m17492O0o00O0o00(this.f2024oOooOoOooO, 4);
                    int iM17470O0OOoO0OOo = this.f2024oOooOoOooO.m17470O0OOoO0OOo(16);
                    this.f2024oOooOoOooO.m17481O0ooO0oo(3);
                    if (iM17470O0OOoO0OOo == 0) {
                        this.f2024oOooOoOooO.m17481O0ooO0oo(13);
                    } else {
                        int iM17470O0OOoO0OOo2 = this.f2024oOooOoOooO.m17470O0OOoO0OOo(13);
                        if (C1073OoOooOoOoo.this.f2007O0O0oO0O0o.get(iM17470O0OOoO0OOo2) == null) {
                            C1073OoOooOoOoo.this.f2007O0O0oO0O0o.put(iM17470O0OOoO0OOo2, new C1071OoO0oOoO0o(C1073OoOooOoOoo.this.new C1074oOooooOooo(iM17470O0OOoO0OOo2)));
                            C1073OoOooOoOoo.m1468O0OooO0Ooo(C1073OoOooOoOoo.this);
                        }
                    }
                }
                if (C1073OoOooOoOoo.this.f2022oOooOoOooO != 2) {
                    C1073OoOooOoOoo.this.f2007O0O0oO0O0o.remove(0);
                }
            }
        }

        @Override // p066OOO0OOO0.InterfaceC1072OoO0OoO0
        /* renamed from: oOooOęoOooOၑę */
        public void mo1429oOooOoOooO(p232o0ooo0oo.Ooo00Ooo00 ooo00Ooo00, InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, Ooo00Ooo00.oOOoooOOoo oooooooooo) {
        }
    }

    /* renamed from: OOO0ȻOOO0ůȻ.OoOooƔOoOooғƔ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C1074oOooooOooo implements InterfaceC1072OoO0OoO0 {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f2027oOOoooOOoo;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final p232o0ooo0oo.Oo0o0Oo0o0 f2029oOooOoOooO = new p232o0ooo0oo.Oo0o0Oo0o0(new byte[5]);

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final SparseArray f2030oOooooOooo = new SparseArray();

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final SparseIntArray f2028oOoOoOoO = new SparseIntArray();

        public C1074oOooooOooo(int i) {
            this.f2027oOOoooOOoo = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final p066OOO0OOO0.Ooo00Ooo00.C1077oOooooOooo m1484oOoOoOoO(p232o0ooo0oo.C6454Oo0oOOo0oO r13, int r14) {
            /*
                r12 = this;
                int r0 = r13.m17487O00ooO00oo()
                int r14 = r14 + r0
                r1 = -1
                r2 = 0
                r3 = r2
            L8:
                int r4 = r13.m17487O00ooO00oo()
                if (r4 >= r14) goto Lbd
                int r4 = r13.m17514OoOooOoOoo()
                int r5 = r13.m17514OoOooOoOoo()
                int r6 = r13.m17487O00ooO00oo()
                int r6 = r6 + r5
                if (r6 <= r14) goto L1f
                goto Lbd
            L1f:
                r5 = 5
                r7 = 172(0xac, float:2.41E-43)
                r8 = 135(0x87, float:1.89E-43)
                r9 = 129(0x81, float:1.81E-43)
                if (r4 != r5) goto L51
                long r4 = r13.m17517Ooo0OOoo0O()
                r10 = 1094921523(0x41432d33, double:5.409631094E-315)
                int r10 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
                if (r10 != 0) goto L34
                goto L55
            L34:
                r9 = 1161904947(0x45414333, double:5.74057318E-315)
                int r9 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r9 != 0) goto L3c
                goto L5b
            L3c:
                r8 = 1094921524(0x41432d34, double:5.4096311E-315)
                int r8 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r8 != 0) goto L46
            L43:
                r1 = r7
                goto Lb3
            L46:
                r7 = 1212503619(0x48455643, double:5.990563836E-315)
                int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
                if (r4 != 0) goto Lb3
                r1 = 36
                goto Lb3
            L51:
                r5 = 106(0x6a, float:1.49E-43)
                if (r4 != r5) goto L57
            L55:
                r1 = r9
                goto Lb3
            L57:
                r5 = 122(0x7a, float:1.71E-43)
                if (r4 != r5) goto L5d
            L5b:
                r1 = r8
                goto Lb3
            L5d:
                r5 = 127(0x7f, float:1.78E-43)
                if (r4 != r5) goto L6a
                int r4 = r13.m17514OoOooOoOoo()
                r5 = 21
                if (r4 != r5) goto Lb3
                goto L43
            L6a:
                r5 = 123(0x7b, float:1.72E-43)
                if (r4 != r5) goto L71
                r1 = 138(0x8a, float:1.93E-43)
                goto Lb3
            L71:
                r5 = 10
                r7 = 3
                if (r4 != r5) goto L7f
                java.lang.String r2 = r13.m17512OoOO0OoOO0(r7)
                java.lang.String r2 = r2.trim()
                goto Lb3
            L7f:
                r5 = 89
                if (r4 != r5) goto Lad
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
            L88:
                int r3 = r13.m17487O00ooO00oo()
                if (r3 >= r6) goto Laa
                java.lang.String r3 = r13.m17512OoOO0OoOO0(r7)
                java.lang.String r3 = r3.trim()
                int r4 = r13.m17514OoOooOoOoo()
                r8 = 4
                byte[] r9 = new byte[r8]
                r10 = 0
                r13.m17493O0o0OO0o0O(r9, r10, r8)
                OOO0ȻOOO0ůȻ.Ooo00ƕOoo00ชƕ$oOooOęoOooOၑę r8 = new OOO0ȻOOO0ůȻ.Ooo00ƕOoo00ชƕ$oOooOęoOooOၑę
                r8.<init>(r3, r4, r9)
                r1.add(r8)
                goto L88
            Laa:
                r3 = r1
                r1 = r5
                goto Lb3
            Lad:
                r5 = 111(0x6f, float:1.56E-43)
                if (r4 != r5) goto Lb3
                r1 = 257(0x101, float:3.6E-43)
            Lb3:
                int r4 = r13.m17487O00ooO00oo()
                int r6 = r6 - r4
                r13.m17530o00Oo00O(r6)
                goto L8
            Lbd:
                r13.m17528o00O0o00O0(r14)
                OOO0ȻOOO0ůȻ.Ooo00ƕOoo00ชƕ$oOoooĚoOoooюĚ r4 = new OOO0ȻOOO0ůȻ.Ooo00ƕOoo00ชƕ$oOoooĚoOoooюĚ
                byte[] r13 = r13.m17486O000oO000o()
                byte[] r13 = java.util.Arrays.copyOfRange(r13, r0, r14)
                r4.<init>(r1, r2, r3, r13)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p066OOO0OOO0.C1073OoOooOoOoo.C1074oOooooOooo.m1484oOoOoOoO(o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ, int):OOO0ȻOOO0ůȻ.Ooo00ƕOoo00ชƕ$oOoooĚoOoooюĚ");
        }

        @Override // p066OOO0OOO0.InterfaceC1072OoO0OoO0
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo1430oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
            p232o0ooo0oo.Ooo00Ooo00 ooo00Ooo00;
            if (c6454Oo0oOOo0oO.m17514OoOooOoOoo() != 2) {
                return;
            }
            if (C1073OoOooOoOoo.this.f2022oOooOoOooO == 1 || C1073OoOooOoOoo.this.f2022oOooOoOooO == 2 || C1073OoOooOoOoo.this.f2013O0o0oO0o0o == 1) {
                ooo00Ooo00 = (p232o0ooo0oo.Ooo00Ooo00) C1073OoOooOoOoo.this.f2021oOoOoOoO.get(0);
            } else {
                ooo00Ooo00 = new p232o0ooo0oo.Ooo00Ooo00(((p232o0ooo0oo.Ooo00Ooo00) C1073OoOooOoOoo.this.f2021oOoOoOoO.get(0)).m17577oOoOoOoO());
                C1073OoOooOoOoo.this.f2021oOoOoOoO.add(ooo00Ooo00);
            }
            if ((c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 128) == 0) {
                return;
            }
            c6454Oo0oOOo0oO.m17530o00Oo00O(1);
            int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
            int i = 3;
            c6454Oo0oOOo0oO.m17530o00Oo00O(3);
            c6454Oo0oOOo0oO.m17492O0o00O0o00(this.f2029oOooOoOooO, 2);
            this.f2029oOooOoOooO.m17481O0ooO0oo(3);
            int i2 = 13;
            C1073OoOooOoOoo.this.f2018O0oooO0ooo = this.f2029oOooOoOooO.m17470O0OOoO0OOo(13);
            c6454Oo0oOOo0oO.m17492O0o00O0o00(this.f2029oOooOoOooO, 2);
            int i3 = 4;
            this.f2029oOooOoOooO.m17481O0ooO0oo(4);
            c6454Oo0oOOo0oO.m17530o00Oo00O(this.f2029oOooOoOooO.m17470O0OOoO0OOo(12));
            if (C1073OoOooOoOoo.this.f2022oOooOoOooO == 2 && C1073OoOooOoOoo.this.f2017O0oo0O0oo0 == null) {
                Ooo00Ooo00.C1077oOooooOooo c1077oOooooOooo = new Ooo00Ooo00.C1077oOooooOooo(21, null, null, AbstractC6462OooOoOooOo.f17690O00ooO00oo);
                C1073OoOooOoOoo c1073OoOooOoOoo = C1073OoOooOoOoo.this;
                c1073OoOooOoOoo.f2017O0oo0O0oo0 = c1073OoOooOoOoo.f2006O00ooO00oo.mo1364oOooOoOooO(21, c1077oOooooOooo);
                if (C1073OoOooOoOoo.this.f2017O0oo0O0oo0 != null) {
                    C1073OoOooOoOoo.this.f2017O0oo0O0oo0.mo1435oOooOoOooO(ooo00Ooo00, C1073OoOooOoOoo.this.f2012O0o0OO0o0O, new Ooo00Ooo00.oOOoooOOoo(iM17523OoooOooo, 21, 8192));
                }
            }
            this.f2030oOooooOooo.clear();
            this.f2028oOoOoOoO.clear();
            int iM17533oOooOoOooO = c6454Oo0oOOo0oO.m17533oOooOoOooO();
            while (iM17533oOooOoOooO > 0) {
                c6454Oo0oOOo0oO.m17492O0o00O0o00(this.f2029oOooOoOooO, 5);
                int iM17470O0OOoO0OOo = this.f2029oOooOoOooO.m17470O0OOoO0OOo(8);
                this.f2029oOooOoOooO.m17481O0ooO0oo(i);
                int iM17470O0OOoO0OOo2 = this.f2029oOooOoOooO.m17470O0OOoO0OOo(i2);
                this.f2029oOooOoOooO.m17481O0ooO0oo(i3);
                int iM17470O0OOoO0OOo3 = this.f2029oOooOoOooO.m17470O0OOoO0OOo(12);
                Ooo00Ooo00.C1077oOooooOooo c1077oOooooOoooM1484oOoOoOoO = m1484oOoOoOoO(c6454Oo0oOOo0oO, iM17470O0OOoO0OOo3);
                if (iM17470O0OOoO0OOo == 6 || iM17470O0OOoO0OOo == 5) {
                    iM17470O0OOoO0OOo = c1077oOooooOoooM1484oOoOoOoO.f2050oOooOoOooO;
                }
                iM17533oOooOoOooO -= iM17470O0OOoO0OOo3 + 5;
                int i4 = C1073OoOooOoOoo.this.f2022oOooOoOooO == 2 ? iM17470O0OOoO0OOo : iM17470O0OOoO0OOo2;
                if (!C1073OoOooOoOoo.this.f2008O0OOoO0OOo.get(i4)) {
                    Ooo00Ooo00 ooo00Ooo00Mo1364oOooOoOooO = (C1073OoOooOoOoo.this.f2022oOooOoOooO == 2 && iM17470O0OOoO0OOo == 21) ? C1073OoOooOoOoo.this.f2017O0oo0O0oo0 : C1073OoOooOoOoo.this.f2006O00ooO00oo.mo1364oOooOoOooO(iM17470O0OOoO0OOo, c1077oOooooOoooM1484oOoOoOoO);
                    if (C1073OoOooOoOoo.this.f2022oOooOoOooO != 2 || iM17470O0OOoO0OOo2 < this.f2028oOoOoOoO.get(i4, 8192)) {
                        this.f2028oOoOoOoO.put(i4, iM17470O0OOoO0OOo2);
                        this.f2030oOooooOooo.put(i4, ooo00Ooo00Mo1364oOooOoOooO);
                    }
                }
                i = 3;
                i3 = 4;
                i2 = 13;
            }
            int size = this.f2028oOoOoOoO.size();
            for (int i5 = 0; i5 < size; i5++) {
                int iKeyAt = this.f2028oOoOoOoO.keyAt(i5);
                int iValueAt = this.f2028oOoOoOoO.valueAt(i5);
                C1073OoOooOoOoo.this.f2008O0OOoO0OOo.put(iKeyAt, true);
                C1073OoOooOoOoo.this.f2009O0Oo0O0Oo0.put(iValueAt, true);
                Ooo00Ooo00 ooo00Ooo002 = (Ooo00Ooo00) this.f2030oOooooOooo.valueAt(i5);
                if (ooo00Ooo002 != null) {
                    if (ooo00Ooo002 != C1073OoOooOoOoo.this.f2017O0oo0O0oo0) {
                        ooo00Ooo002.mo1435oOooOoOooO(ooo00Ooo00, C1073OoOooOoOoo.this.f2012O0o0OO0o0O, new Ooo00Ooo00.oOOoooOOoo(iM17523OoooOooo, iKeyAt, 8192));
                    }
                    C1073OoOooOoOoo.this.f2007O0O0oO0O0o.put(iValueAt, ooo00Ooo002);
                }
            }
            if (C1073OoOooOoOoo.this.f2022oOooOoOooO == 2) {
                if (C1073OoOooOoOoo.this.f2014O0oO0O0oO0) {
                    return;
                }
                C1073OoOooOoOoo.this.f2012O0o0OO0o0O.endTracks();
                C1073OoOooOoOoo.this.f2013O0o0oO0o0o = 0;
                C1073OoOooOoOoo.this.f2014O0oO0O0oO0 = true;
                return;
            }
            C1073OoOooOoOoo.this.f2007O0O0oO0O0o.remove(this.f2027oOOoooOOoo);
            C1073OoOooOoOoo c1073OoOooOoOoo2 = C1073OoOooOoOoo.this;
            c1073OoOooOoOoo2.f2013O0o0oO0o0o = c1073OoOooOoOoo2.f2022oOooOoOooO == 1 ? 0 : C1073OoOooOoOoo.this.f2013O0o0oO0o0o - 1;
            if (C1073OoOooOoOoo.this.f2013O0o0oO0o0o == 0) {
                C1073OoOooOoOoo.this.f2012O0o0OO0o0O.endTracks();
                C1073OoOooOoOoo.this.f2014O0oO0O0oO0 = true;
            }
        }

        @Override // p066OOO0OOO0.InterfaceC1072OoO0OoO0
        /* renamed from: oOooOęoOooOၑę */
        public void mo1429oOooOoOooO(p232o0ooo0oo.Ooo00Ooo00 ooo00Ooo00, InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, Ooo00Ooo00.oOOoooOOoo oooooooooo) {
        }
    }
}
