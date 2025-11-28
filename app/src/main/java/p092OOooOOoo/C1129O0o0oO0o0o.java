package p092OOooOOoo;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.common.base.OOOoOOOo;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOooȹOOooપȹ.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1129O0o0oO0o0o {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f2538oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f2539oOooOoOooO = new ArrayList();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f2540oOooooOooo = 0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final OOOoOOOo f2537oOOoooOOoo = OOOoOOOo.m10708O000oO000o(AbstractJsonLexerKt.COLON);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final OOOoOOOo f2536O000oO000o = OOOoOOOo.m10708O000oO000o('*');

    /* renamed from: OOooȹOOooપȹ.O0o0oůO0o0oͻů$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f2541oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f2542oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f2543oOooooOooo;

        public oOooOoOooO(int i, long j, int i2) {
            this.f2542oOooOoOooO = i;
            this.f2543oOooooOooo = j;
            this.f2541oOoOoOoO = i2;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static SlowMotionData m1995O00ooO00oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List listM10714O0O0oO0O0o = f2536O000oO000o.m10714O0O0oO0O0o(c6454Oo0oOOo0oO.m17512OoOO0OoOO0(i));
        for (int i2 = 0; i2 < listM10714O0O0oO0O0o.size(); i2++) {
            List listM10714O0O0oO0O0o2 = f2537oOOoooOOoo.m10714O0O0oO0O0o((CharSequence) listM10714O0O0oO0O0o.get(i2));
            if (listM10714O0O0oO0O0o2.size() != 3) {
                throw ParserException.m8356oOooOoOooO(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) listM10714O0O0oO0O0o2.get(0)), Long.parseLong((String) listM10714O0O0oO0O0o2.get(1)), 1 << (Integer.parseInt((String) listM10714O0O0oO0O0o2.get(2)) - 1)));
            } catch (NumberFormatException e) {
                throw ParserException.m8356oOooOoOooO(null, e);
            }
        }
        return new SlowMotionData(arrayList);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m1996oOooooOooo(String str) throws ParserException {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw ParserException.m8356oOooOoOooO("Invalid SEF name", null);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m1997O000oO000o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, List list) throws ParserException {
        long position = interfaceC1313O0o0OO0o0O.getPosition();
        int length = (int) ((interfaceC1313O0o0OO0o0O.getLength() - interfaceC1313O0o0OO0o0O.getPosition()) - this.f2538oOoOoOoO);
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(length);
        interfaceC1313O0o0OO0o0O.readFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, length);
        for (int i = 0; i < this.f2539oOooOoOooO.size(); i++) {
            oOooOoOooO oooooooooo = (oOooOoOooO) this.f2539oOooOoOooO.get(i);
            c6454Oo0oOOo0oO.m17528o00O0o00O0((int) (oooooooooo.f2543oOooooOooo - position));
            c6454Oo0oOOo0oO.m17530o00Oo00O(4);
            int iM17502OOo0OOo0 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
            int iM1996oOooooOooo = m1996oOooooOooo(c6454Oo0oOOo0oO.m17512OoOO0OoOO0(iM17502OOo0OOo0));
            int i2 = oooooooooo.f2541oOoOoOoO - (iM17502OOo0OOo0 + 8);
            if (iM1996oOooooOooo == 2192) {
                list.add(m1995O00ooO00oo(c6454Oo0oOOo0oO, i2));
            } else if (iM1996oOooooOooo != 2816 && iM1996oOooooOooo != 2817 && iM1996oOooooOooo != 2819 && iM1996oOooooOooo != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m1998O0O0oO0O0o() {
        this.f2539oOooOoOooO.clear();
        this.f2540oOooooOooo = 0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m1999oOOoooOOoo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        long length = interfaceC1313O0o0OO0o0O.getLength();
        int i = this.f2538oOoOoOoO - 20;
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(i);
        interfaceC1313O0o0OO0o0O.readFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, i);
        for (int i2 = 0; i2 < i / 12; i2++) {
            c6454Oo0oOOo0oO.m17530o00Oo00O(2);
            short sM17504Oo00oOo00o = c6454Oo0oOOo0oO.m17504Oo00oOo00o();
            if (sM17504Oo00oOo00o == 2192 || sM17504Oo00oOo00o == 2816 || sM17504Oo00oOo00o == 2817 || sM17504Oo00oOo00o == 2819 || sM17504Oo00oOo00o == 2820) {
                this.f2539oOooOoOooO.add(new oOooOoOooO(sM17504Oo00oOo00o, (length - this.f2538oOoOoOoO) - c6454Oo0oOOo0oO.m17502OOo0OOo0(), c6454Oo0oOOo0oO.m17502OOo0OOo0()));
            } else {
                c6454Oo0oOOo0oO.m17530o00Oo00O(8);
            }
        }
        if (this.f2539oOooOoOooO.isEmpty()) {
            c1321Oo0OoOo0Oo.f4095oOooOoOooO = 0L;
        } else {
            this.f2540oOooooOooo = 3;
            c1321Oo0OoOo0Oo.f4095oOooOoOooO = ((oOooOoOooO) this.f2539oOooOoOooO.get(0)).f2543oOooooOooo;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m2000oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo, List list) throws ParserException {
        int i = this.f2540oOooooOooo;
        long j = 0;
        if (i == 0) {
            long length = interfaceC1313O0o0OO0o0O.getLength();
            if (length != -1 && length >= 8) {
                j = length - 8;
            }
            c1321Oo0OoOo0Oo.f4095oOooOoOooO = j;
            this.f2540oOooooOooo = 1;
        } else if (i == 1) {
            m2001oOooOoOooO(interfaceC1313O0o0OO0o0O, c1321Oo0OoOo0Oo);
        } else if (i == 2) {
            m1999oOOoooOOoo(interfaceC1313O0o0OO0o0O, c1321Oo0OoOo0Oo);
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            m1997O000oO000o(interfaceC1313O0o0OO0o0O, list);
            c1321Oo0OoOo0Oo.f4095oOooOoOooO = 0L;
        }
        return 1;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m2001oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(8);
        interfaceC1313O0o0OO0o0O.readFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 0, 8);
        this.f2538oOoOoOoO = c6454Oo0oOOo0oO.m17502OOo0OOo0() + 8;
        if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() != 1397048916) {
            c1321Oo0OoOo0Oo.f4095oOooOoOooO = 0L;
        } else {
            c1321Oo0OoOo0Oo.f4095oOooOoOooO = interfaceC1313O0o0OO0o0O.getPosition() - (this.f2538oOoOoOoO - 12);
            this.f2540oOooooOooo = 2;
        }
    }
}
