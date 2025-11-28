package p060OO0oOOO0oO;

import com.google.android.exoplayer2.ParserException;
import java.util.ArrayDeque;
import kotlin.UByte;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OO0oOȶOO0oOګȶ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1044oOooOoOooO implements oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f1602O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f1603O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long f1604O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public InterfaceC1045oOooooOooo f1605oOOoooOOoo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final byte[] f1607oOooOoOooO = new byte[8];

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ArrayDeque f1608oOooooOooo = new ArrayDeque();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0O0oO0O0o f1606oOoOoOoO = new O0O0oO0O0o();

    /* renamed from: OO0oOȶOO0oOګȶ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static final class oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f1609oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f1610oOooooOooo;

        public oOooooOooo(int i, long j) {
            this.f1609oOooOoOooO = i;
            this.f1610oOooooOooo = j;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static String m1263O00ooO00oo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, int i) {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        interfaceC1313O0o0OO0o0O.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long m1264O000oO000o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, int i) {
        interfaceC1313O0o0OO0o0O.readFully(this.f1607oOooOoOooO, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.f1607oOooOoOooO[i2] & UByte.MAX_VALUE);
        }
        return j;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final double m1265oOOoooOOoo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, int i) {
        return i == 4 ? Float.intBitsToFloat((int) r0) : Double.longBitsToDouble(m1264O000oO000o(interfaceC1313O0o0OO0o0O, i));
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long m1266oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        while (true) {
            interfaceC1313O0o0OO0o0O.peekFully(this.f1607oOooOoOooO, 0, 4);
            int iM1256oOoOoOoO = O0O0oO0O0o.m1256oOoOoOoO(this.f1607oOooOoOooO[0]);
            if (iM1256oOoOoOoO != -1 && iM1256oOoOoOoO <= 4) {
                int iM1257oOooOoOooO = (int) O0O0oO0O0o.m1257oOooOoOooO(this.f1607oOooOoOooO, iM1256oOoOoOoO, false);
                if (this.f1605oOOoooOOoo.isLevel1Element(iM1257oOooOoOooO)) {
                    interfaceC1313O0o0OO0o0O.skipFully(iM1256oOoOoOoO);
                    return iM1257oOooOoOooO;
                }
            }
            interfaceC1313O0o0OO0o0O.skipFully(1);
        }
    }

    @Override // p060OO0oOOO0oO.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo1261oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException {
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1605oOOoooOOoo);
        while (true) {
            oOooooOooo oooooooooo = (oOooooOooo) this.f1608oOooooOooo.peek();
            if (oooooooooo != null && interfaceC1313O0o0OO0o0O.getPosition() >= oooooooooo.f1610oOooooOooo) {
                this.f1605oOOoooOOoo.endMasterElement(((oOooooOooo) this.f1608oOooooOooo.pop()).f1609oOooOoOooO);
                return true;
            }
            if (this.f1602O000oO000o == 0) {
                long jM1259oOOoooOOoo = this.f1606oOoOoOoO.m1259oOOoooOOoo(interfaceC1313O0o0OO0o0O, true, false, 4);
                if (jM1259oOOoooOOoo == -2) {
                    jM1259oOOoooOOoo = m1266oOoOoOoO(interfaceC1313O0o0OO0o0O);
                }
                if (jM1259oOOoooOOoo == -1) {
                    return false;
                }
                this.f1603O00ooO00oo = (int) jM1259oOOoooOOoo;
                this.f1602O000oO000o = 1;
            }
            if (this.f1602O000oO000o == 1) {
                this.f1604O0O0oO0O0o = this.f1606oOoOoOoO.m1259oOOoooOOoo(interfaceC1313O0o0OO0o0O, false, true, 8);
                this.f1602O000oO000o = 2;
            }
            int elementType = this.f1605oOOoooOOoo.getElementType(this.f1603O00ooO00oo);
            if (elementType != 0) {
                if (elementType == 1) {
                    long position = interfaceC1313O0o0OO0o0O.getPosition();
                    this.f1608oOooooOooo.push(new oOooooOooo(this.f1603O00ooO00oo, this.f1604O0O0oO0O0o + position));
                    this.f1605oOOoooOOoo.startMasterElement(this.f1603O00ooO00oo, position, this.f1604O0O0oO0O0o);
                    this.f1602O000oO000o = 0;
                    return true;
                }
                if (elementType == 2) {
                    long j = this.f1604O0O0oO0O0o;
                    if (j <= 8) {
                        this.f1605oOOoooOOoo.integerElement(this.f1603O00ooO00oo, m1264O000oO000o(interfaceC1313O0o0OO0o0O, (int) j));
                        this.f1602O000oO000o = 0;
                        return true;
                    }
                    throw ParserException.m8356oOooOoOooO("Invalid integer size: " + this.f1604O0O0oO0O0o, null);
                }
                if (elementType == 3) {
                    long j2 = this.f1604O0O0oO0O0o;
                    if (j2 <= 2147483647L) {
                        this.f1605oOOoooOOoo.stringElement(this.f1603O00ooO00oo, m1263O00ooO00oo(interfaceC1313O0o0OO0o0O, (int) j2));
                        this.f1602O000oO000o = 0;
                        return true;
                    }
                    throw ParserException.m8356oOooOoOooO("String element size: " + this.f1604O0O0oO0O0o, null);
                }
                if (elementType == 4) {
                    this.f1605oOOoooOOoo.mo1253oOooOoOooO(this.f1603O00ooO00oo, (int) this.f1604O0O0oO0O0o, interfaceC1313O0o0OO0o0O);
                    this.f1602O000oO000o = 0;
                    return true;
                }
                if (elementType != 5) {
                    throw ParserException.m8356oOooOoOooO("Invalid element type " + elementType, null);
                }
                long j3 = this.f1604O0O0oO0O0o;
                if (j3 == 4 || j3 == 8) {
                    this.f1605oOOoooOOoo.floatElement(this.f1603O00ooO00oo, m1265oOOoooOOoo(interfaceC1313O0o0OO0o0O, (int) j3));
                    this.f1602O000oO000o = 0;
                    return true;
                }
                throw ParserException.m8356oOooOoOooO("Invalid float size: " + this.f1604O0O0oO0O0o, null);
            }
            interfaceC1313O0o0OO0o0O.skipFully((int) this.f1604O0O0oO0O0o);
            this.f1602O000oO000o = 0;
        }
    }

    @Override // p060OO0oOOO0oO.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo1262oOooooOooo(InterfaceC1045oOooooOooo interfaceC1045oOooooOooo) {
        this.f1605oOOoooOOoo = interfaceC1045oOooooOooo;
    }

    @Override // p060OO0oOOO0oO.oOoOoOoO
    public void reset() {
        this.f1602O000oO000o = 0;
        this.f1608oOooooOooo.clear();
        this.f1606oOoOoOoO.m1258O000oO000o();
    }
}
