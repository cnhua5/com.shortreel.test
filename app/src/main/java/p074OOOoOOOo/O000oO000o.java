package p074OOOoOOOo;

import java.io.EOFException;
import java.io.IOException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import p074OOOoOOOo.oOoOoOoO;

/* renamed from: OOOoźOOOoօź.O000oŠO000o͗Š */
/* loaded from: classes3.dex */
public final class O000oO000o extends oOoOoOoO {

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final BufferedSource f2106O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final Buffer f2107O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public int f2108O0o0oO0o0o = 0;

    /* renamed from: O0oO0űO0oO0ƙű */
    public long f2109O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public int f2110O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public String f2111O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static final ByteString f2101O0oo0O0oo0 = ByteString.encodeUtf8("'\\");

    /* renamed from: O0ooŵO0ooॷŵ */
    public static final ByteString f2103O0ooO0oo = ByteString.encodeUtf8("\"\\");

    /* renamed from: O0oooŷO0oooـŷ */
    public static final ByteString f2102O0oooO0ooo = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* renamed from: OOOoźOOOoօź */
    public static final ByteString f2104OOOoOOOo = ByteString.encodeUtf8("\n\r");

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static final ByteString f2105OOo0OOo0 = ByteString.encodeUtf8("*/");

    public O000oO000o(BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f2106O0o00O0o00 = bufferedSource;
        this.f2107O0o0OO0o0O = bufferedSource.getBufferField();
        m1567OoOO0OoOO0(6);
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo1535O0Oo0O0Oo0() throws IOException {
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        if (iM1551OoooOooo == 1) {
            m1567OoOO0OoOO0(3);
            this.f2108O0o0oO0o0o = 0;
            return;
        }
        throw new C1092oOooOoOooO("Expected BEGIN_OBJECT but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: O0OooūO0Oooېū */
    public void mo1536O0OooO0Ooo() throws IOException {
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        if (iM1551OoooOooo != 4) {
            throw new C1092oOooOoOooO("Expected END_ARRAY but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
        }
        int i = this.f2118oOOoooOOoo;
        this.f2118oOOoooOOoo = i - 1;
        int[] iArr = this.f2115O0O0oO0O0o;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.f2108O0o0oO0o0o = 0;
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void mo1537O0o00O0o00() throws IOException {
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        if (iM1551OoooOooo != 2) {
            throw new C1092oOooOoOooO("Expected END_OBJECT but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
        }
        int i = this.f2118oOOoooOOoo;
        int i2 = i - 1;
        this.f2118oOOoooOOoo = i2;
        this.f2114O00ooO00oo[i2] = null;
        int[] iArr = this.f2115O0O0oO0O0o;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.f2108O0o0oO0o0o = 0;
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: O0oO0űO0oO0ƙű */
    public boolean mo1538O0oO0O0oO0() throws IOException {
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        return (iM1551OoooOooo == 2 || iM1551OoooOooo == 4 || iM1551OoooOooo == 18) ? false : true;
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: O0ooŵO0ooॷŵ */
    public boolean mo1539O0ooO0oo() throws IOException {
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        if (iM1551OoooOooo == 5) {
            this.f2108O0o0oO0o0o = 0;
            int[] iArr = this.f2115O0O0oO0O0o;
            int i = this.f2118oOOoooOOoo - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iM1551OoooOooo == 6) {
            this.f2108O0o0oO0o0o = 0;
            int[] iArr2 = this.f2115O0O0oO0O0o;
            int i2 = this.f2118oOOoooOOoo - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new C1092oOooOoOooO("Expected a boolean but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: OOOoźOOOoօź */
    public double mo1540OOOoOOOo() throws IOException, NumberFormatException {
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        if (iM1551OoooOooo == 16) {
            this.f2108O0o0oO0o0o = 0;
            int[] iArr = this.f2115O0O0oO0O0o;
            int i = this.f2118oOOoooOOoo - 1;
            iArr[i] = iArr[i] + 1;
            return this.f2109O0oO0O0oO0;
        }
        if (iM1551OoooOooo == 17) {
            this.f2111O0oOoO0oOo = this.f2107O0o0OO0o0O.readUtf8(this.f2110O0oOOO0oOO);
        } else if (iM1551OoooOooo == 9) {
            this.f2111O0oOoO0oOo = m1555o000o000(f2103O0ooO0oo);
        } else if (iM1551OoooOooo == 8) {
            this.f2111O0oOoO0oOo = m1555o000o000(f2101O0oo0O0oo0);
        } else if (iM1551OoooOooo == 10) {
            this.f2111O0oOoO0oOo = m1553o000Oo000O();
        } else if (iM1551OoooOooo != 11) {
            throw new C1092oOooOoOooO("Expected a double but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
        }
        this.f2108O0o0oO0o0o = 11;
        try {
            double d = Double.parseDouble(this.f2111O0oOoO0oOo);
            if (this.f2116O0OOoO0OOo || !(Double.isNaN(d) || Double.isInfinite(d))) {
                this.f2111O0oOoO0oOo = null;
                this.f2108O0o0oO0o0o = 0;
                int[] iArr2 = this.f2115O0O0oO0O0o;
                int i2 = this.f2118oOOoooOOoo - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return d;
            }
            throw new C1093oOooooOooo("JSON forbids NaN and infinities: " + d + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new C1092oOooOoOooO("Expected a double but was " + this.f2111O0oOoO0oOo + " at path " + getPath());
        }
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: Oo00oƀOo00oરƀ */
    public int mo1541Oo00oOo00o() throws IOException, NumberFormatException {
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        if (iM1551OoooOooo == 16) {
            long j = this.f2109O0oO0O0oO0;
            int i = (int) j;
            if (j == i) {
                this.f2108O0o0oO0o0o = 0;
                int[] iArr = this.f2115O0O0oO0O0o;
                int i2 = this.f2118oOOoooOOoo - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new C1092oOooOoOooO("Expected an int but was " + this.f2109O0oO0O0oO0 + " at path " + getPath());
        }
        if (iM1551OoooOooo == 17) {
            this.f2111O0oOoO0oOo = this.f2107O0o0OO0o0O.readUtf8(this.f2110O0oOOO0oOO);
        } else if (iM1551OoooOooo == 9 || iM1551OoooOooo == 8) {
            String strM1555o000o000 = iM1551OoooOooo == 9 ? m1555o000o000(f2103O0ooO0oo) : m1555o000o000(f2101O0oo0O0oo0);
            this.f2111O0oOoO0oOo = strM1555o000o000;
            try {
                int i3 = Integer.parseInt(strM1555o000o000);
                this.f2108O0o0oO0o0o = 0;
                int[] iArr2 = this.f2115O0O0oO0O0o;
                int i4 = this.f2118oOOoooOOoo - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iM1551OoooOooo != 11) {
            throw new C1092oOooOoOooO("Expected an int but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
        }
        this.f2108O0o0oO0o0o = 11;
        try {
            double d = Double.parseDouble(this.f2111O0oOoO0oOo);
            int i5 = (int) d;
            if (i5 == d) {
                this.f2111O0oOoO0oOo = null;
                this.f2108O0o0oO0o0o = 0;
                int[] iArr3 = this.f2115O0O0oO0O0o;
                int i6 = this.f2118oOOoooOOoo - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new C1092oOooOoOooO("Expected an int but was " + this.f2111O0oOoO0oOo + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new C1092oOooOoOooO("Expected an int but was " + this.f2111O0oOoO0oOo + " at path " + getPath());
        }
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public String mo1542Oo0OOOo0OO() throws IOException {
        String strM1555o000o000;
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        if (iM1551OoooOooo == 14) {
            strM1555o000o000 = m1553o000Oo000O();
        } else if (iM1551OoooOooo == 13) {
            strM1555o000o000 = m1555o000o000(f2103O0ooO0oo);
        } else if (iM1551OoooOooo == 12) {
            strM1555o000o000 = m1555o000o000(f2101O0oo0O0oo0);
        } else {
            if (iM1551OoooOooo != 15) {
                throw new C1092oOooOoOooO("Expected a name but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
            }
            strM1555o000o000 = this.f2111O0oOoO0oOo;
        }
        this.f2108O0o0oO0o0o = 0;
        this.f2114O00ooO00oo[this.f2118oOOoooOOoo - 1] = strM1555o000o000;
        return strM1555o000o000;
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public String mo1543Oo0OoOo0Oo() throws IOException {
        String utf8;
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        if (iM1551OoooOooo == 10) {
            utf8 = m1553o000Oo000O();
        } else if (iM1551OoooOooo == 9) {
            utf8 = m1555o000o000(f2103O0ooO0oo);
        } else if (iM1551OoooOooo == 8) {
            utf8 = m1555o000o000(f2101O0oo0O0oo0);
        } else if (iM1551OoooOooo == 11) {
            utf8 = this.f2111O0oOoO0oOo;
            this.f2111O0oOoO0oOo = null;
        } else if (iM1551OoooOooo == 16) {
            utf8 = Long.toString(this.f2109O0oO0O0oO0);
        } else {
            if (iM1551OoooOooo != 17) {
                throw new C1092oOooOoOooO("Expected a string but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
            }
            utf8 = this.f2107O0o0OO0o0O.readUtf8(this.f2110O0oOOO0oOO);
        }
        this.f2108O0o0oO0o0o = 0;
        int[] iArr = this.f2115O0O0oO0O0o;
        int i = this.f2118oOOoooOOoo - 1;
        iArr[i] = iArr[i] + 1;
        return utf8;
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public oOoOoOoO.EnumC1091oOooooOooo mo1544OoO0OOoO0O() throws IOException {
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        switch (iM1551OoooOooo) {
            case 1:
                return oOoOoOoO.EnumC1091oOooooOooo.BEGIN_OBJECT;
            case 2:
                return oOoOoOoO.EnumC1091oOooooOooo.END_OBJECT;
            case 3:
                return oOoOoOoO.EnumC1091oOooooOooo.BEGIN_ARRAY;
            case 4:
                return oOoOoOoO.EnumC1091oOooooOooo.END_ARRAY;
            case 5:
            case 6:
                return oOoOoOoO.EnumC1091oOooooOooo.BOOLEAN;
            case 7:
                return oOoOoOoO.EnumC1091oOooooOooo.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return oOoOoOoO.EnumC1091oOooooOooo.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return oOoOoOoO.EnumC1091oOooooOooo.NAME;
            case 16:
            case 17:
                return oOoOoOoO.EnumC1091oOooooOooo.NUMBER;
            case 18:
                return oOoOoOoO.EnumC1091oOooooOooo.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: OoOooƔOoOooғƔ */
    public int mo1545OoOooOoOoo(oOoOoOoO.oOooOoOooO oooooooooo) throws IOException {
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        if (iM1551OoooOooo < 12 || iM1551OoooOooo > 15) {
            return -1;
        }
        if (iM1551OoooOooo == 15) {
            return m1550OooooOoooo(this.f2111O0oOoO0oOo, oooooooooo);
        }
        int iSelect = this.f2106O0o00O0o00.select(oooooooooo.f2120oOooooOooo);
        if (iSelect != -1) {
            this.f2108O0o0oO0o0o = 0;
            this.f2114O00ooO00oo[this.f2118oOOoooOOoo - 1] = oooooooooo.f2119oOooOoOooO[iSelect];
            return iSelect;
        }
        String str = this.f2114O00ooO00oo[this.f2118oOOoooOOoo - 1];
        String strMo1542Oo0OOOo0OO = mo1542Oo0OOOo0OO();
        int iM1550OooooOoooo = m1550OooooOoooo(strMo1542Oo0OOOo0OO, oooooooooo);
        if (iM1550OooooOoooo == -1) {
            this.f2108O0o0oO0o0o = 15;
            this.f2111O0oOoO0oOo = strMo1542Oo0OOOo0OO;
            this.f2114O00ooO00oo[this.f2118oOOoooOOoo - 1] = str;
        }
        return iM1550OooooOoooo;
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: Ooo00ƕOoo00ชƕ */
    public void mo1546Ooo00Ooo00() throws IOException {
        if (this.f2117O0Oo0O0Oo0) {
            throw new C1092oOooOoOooO("Cannot skip unexpected " + mo1544OoO0OOoO0O() + " at " + getPath());
        }
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        if (iM1551OoooOooo == 14) {
            m1561o00ooo00oo();
        } else if (iM1551OoooOooo == 13) {
            m1557o00OOo00OO(f2103O0ooO0oo);
        } else if (iM1551OoooOooo == 12) {
            m1557o00OOo00OO(f2101O0oo0O0oo0);
        } else if (iM1551OoooOooo != 15) {
            throw new C1092oOooOoOooO("Expected a name but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
        }
        this.f2108O0o0oO0o0o = 0;
        this.f2114O00ooO00oo[this.f2118oOOoooOOoo - 1] = AbstractJsonLexerKt.NULL;
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public void mo1547Ooo0OOoo0O() throws IOException {
        if (this.f2117O0Oo0O0Oo0) {
            throw new C1092oOooOoOooO("Cannot skip unexpected " + mo1544OoO0OOoO0O() + " at " + getPath());
        }
        int i = 0;
        do {
            int iM1551OoooOooo = this.f2108O0o0oO0o0o;
            if (iM1551OoooOooo == 0) {
                iM1551OoooOooo = m1551OoooOooo();
            }
            if (iM1551OoooOooo == 3) {
                m1567OoOO0OoOO0(1);
            } else if (iM1551OoooOooo == 1) {
                m1567OoOO0OoOO0(3);
            } else {
                if (iM1551OoooOooo == 4) {
                    i--;
                    if (i < 0) {
                        throw new C1092oOooOoOooO("Expected a value but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
                    }
                    this.f2118oOOoooOOoo--;
                } else if (iM1551OoooOooo == 2) {
                    i--;
                    if (i < 0) {
                        throw new C1092oOooOoOooO("Expected a value but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
                    }
                    this.f2118oOOoooOOoo--;
                } else if (iM1551OoooOooo == 14 || iM1551OoooOooo == 10) {
                    m1561o00ooo00oo();
                } else if (iM1551OoooOooo == 9 || iM1551OoooOooo == 13) {
                    m1557o00OOo00OO(f2103O0ooO0oo);
                } else if (iM1551OoooOooo == 8 || iM1551OoooOooo == 12) {
                    m1557o00OOo00OO(f2101O0oo0O0oo0);
                } else if (iM1551OoooOooo == 17) {
                    this.f2107O0o0OO0o0O.skip(this.f2110O0oOOO0oOO);
                } else if (iM1551OoooOooo == 18) {
                    throw new C1092oOooOoOooO("Expected a value but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
                }
                this.f2108O0o0oO0o0o = 0;
            }
            i++;
            this.f2108O0o0oO0o0o = 0;
        } while (i != 0);
        int[] iArr = this.f2115O0O0oO0O0o;
        int i2 = this.f2118oOOoooOOoo;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.f2114O00ooO00oo[i2 - 1] = AbstractJsonLexerKt.NULL;
    }

    /* renamed from: Oooo0ƜOooo0भƜ */
    public final void m1548Oooo0Oooo0() throws C1093oOooooOooo {
        if (!this.f2116O0OOoO0OOo) {
            throw m1568OooOoOooOo("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* renamed from: OoooOƟOoooOˡƟ */
    public final boolean m1549OoooOOoooO(int i) throws C1093oOooooOooo {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m1548Oooo0Oooo0();
        return false;
    }

    /* renamed from: OooooƞOooooלƞ */
    public final int m1550OooooOoooo(String str, oOoOoOoO.oOooOoOooO oooooooooo) {
        int length = oooooooooo.f2119oOooOoOooO.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(oooooooooo.f2119oOooOoOooO[i])) {
                this.f2108O0o0oO0o0o = 0;
                this.f2114O00ooO00oo[this.f2118oOOoooOOoo - 1] = str;
                return i;
            }
        }
        return -1;
    }

    /* renamed from: OoooƝOoooैƝ */
    public final int m1551OoooOooo() throws IOException {
        int[] iArr = this.f2113O000oO000o;
        int i = this.f2118oOOoooOOoo;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iM1552o0000o0000 = m1552o0000o0000(true);
            this.f2107O0o0OO0o0O.readByte();
            if (iM1552o0000o0000 != 44) {
                if (iM1552o0000o0000 != 59) {
                    if (iM1552o0000o0000 != 93) {
                        throw m1568OooOoOooOo("Unterminated array");
                    }
                    this.f2108O0o0oO0o0o = 4;
                    return 4;
                }
                m1548Oooo0Oooo0();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5) {
                    int iM1552o0000o00002 = m1552o0000o0000(true);
                    this.f2107O0o0OO0o0O.readByte();
                    if (iM1552o0000o00002 != 44) {
                        if (iM1552o0000o00002 != 59) {
                            if (iM1552o0000o00002 != 125) {
                                throw m1568OooOoOooOo("Unterminated object");
                            }
                            this.f2108O0o0oO0o0o = 2;
                            return 2;
                        }
                        m1548Oooo0Oooo0();
                    }
                }
                int iM1552o0000o00003 = m1552o0000o0000(true);
                if (iM1552o0000o00003 == 34) {
                    this.f2107O0o0OO0o0O.readByte();
                    this.f2108O0o0oO0o0o = 13;
                    return 13;
                }
                if (iM1552o0000o00003 == 39) {
                    this.f2107O0o0OO0o0O.readByte();
                    m1548Oooo0Oooo0();
                    this.f2108O0o0oO0o0o = 12;
                    return 12;
                }
                if (iM1552o0000o00003 != 125) {
                    m1548Oooo0Oooo0();
                    if (!m1549OoooOOoooO((char) iM1552o0000o00003)) {
                        throw m1568OooOoOooOo("Expected name");
                    }
                    this.f2108O0o0oO0o0o = 14;
                    return 14;
                }
                if (i2 == 5) {
                    throw m1568OooOoOooOo("Expected name");
                }
                this.f2107O0o0OO0o0O.readByte();
                this.f2108O0o0oO0o0o = 2;
                return 2;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iM1552o0000o00004 = m1552o0000o0000(true);
                this.f2107O0o0OO0o0O.readByte();
                if (iM1552o0000o00004 != 58) {
                    if (iM1552o0000o00004 != 61) {
                        throw m1568OooOoOooOo("Expected ':'");
                    }
                    m1548Oooo0Oooo0();
                    if (this.f2106O0o00O0o00.request(1L) && this.f2107O0o0OO0o0O.getByte(0L) == 62) {
                        this.f2107O0o0OO0o0O.readByte();
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (m1552o0000o0000(false) == -1) {
                    this.f2108O0o0oO0o0o = 18;
                    return 18;
                }
                m1548Oooo0Oooo0();
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM1552o0000o00005 = m1552o0000o0000(true);
        if (iM1552o0000o00005 == 34) {
            this.f2107O0o0OO0o0O.readByte();
            this.f2108O0o0oO0o0o = 9;
            return 9;
        }
        if (iM1552o0000o00005 == 39) {
            m1548Oooo0Oooo0();
            this.f2107O0o0OO0o0O.readByte();
            this.f2108O0o0oO0o0o = 8;
            return 8;
        }
        if (iM1552o0000o00005 != 44 && iM1552o0000o00005 != 59) {
            if (iM1552o0000o00005 == 91) {
                this.f2107O0o0OO0o0O.readByte();
                this.f2108O0o0oO0o0o = 3;
                return 3;
            }
            if (iM1552o0000o00005 != 93) {
                if (iM1552o0000o00005 == 123) {
                    this.f2107O0o0OO0o0O.readByte();
                    this.f2108O0o0oO0o0o = 1;
                    return 1;
                }
                int iM1554o000oo000o = m1554o000oo000o();
                if (iM1554o000oo000o != 0) {
                    return iM1554o000oo000o;
                }
                int iM1556o00O0o00O0 = m1556o00O0o00O0();
                if (iM1556o00O0o00O0 != 0) {
                    return iM1556o00O0o00O0;
                }
                if (!m1549OoooOOoooO(this.f2107O0o0OO0o0O.getByte(0L))) {
                    throw m1568OooOoOooOo("Expected value");
                }
                m1548Oooo0Oooo0();
                this.f2108O0o0oO0o0o = 10;
                return 10;
            }
            if (i2 == 1) {
                this.f2107O0o0OO0o0O.readByte();
                this.f2108O0o0oO0o0o = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            throw m1568OooOoOooOo("Unexpected value");
        }
        m1548Oooo0Oooo0();
        this.f2108O0o0oO0o0o = 7;
        return 7;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2108O0o0oO0o0o = 0;
        this.f2113O000oO000o[0] = 8;
        this.f2118oOOoooOOoo = 1;
        this.f2107O0o0OO0o0O.clear();
        this.f2106O0o00O0o00.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0025, code lost:
    
        r6.f2107O0o0OO0o0O.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x002d, code lost:
    
        if (r2 != 47) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0037, code lost:
    
        if (r6.f2106O0o00O0o00.request(2) != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x003a, code lost:
    
        m1548Oooo0Oooo0();
        r3 = r6.f2107O0o0OO0o0O.getByte(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0047, code lost:
    
        if (r3 == 42) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0049, code lost:
    
        if (r3 == 47) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x004c, code lost:
    
        r6.f2107O0o0OO0o0O.readByte();
        r6.f2107O0o0OO0o0O.readByte();
        m1560o00o0o00o0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x005a, code lost:
    
        r6.f2107O0o0OO0o0O.readByte();
        r6.f2107O0o0OO0o0O.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0068, code lost:
    
        if (m1558o00Ooo00Oo() == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0071, code lost:
    
        throw m1568OooOoOooOo("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0074, code lost:
    
        if (r2 != 35) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0076, code lost:
    
        m1548Oooo0Oooo0();
        m1560o00o0o00o0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x007d, code lost:
    
        return r2;
     */
    /* renamed from: o0000Ơo0000ୋƠ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m1552o0000o0000(boolean r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
        L1:
            r1 = r0
        L2:
            okio.BufferedSource r2 = r6.f2106O0o00O0o00
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.request(r4)
            if (r2 == 0) goto L80
            okio.Buffer r2 = r6.f2107O0o0OO0o0O
            long r4 = (long) r1
            byte r2 = r2.getByte(r4)
            r4 = 10
            if (r2 == r4) goto L7e
            r4 = 32
            if (r2 == r4) goto L7e
            r4 = 13
            if (r2 == r4) goto L7e
            r4 = 9
            if (r2 != r4) goto L25
            goto L7e
        L25:
            okio.Buffer r3 = r6.f2107O0o0OO0o0O
            long r4 = (long) r1
            r3.skip(r4)
            r1 = 47
            if (r2 != r1) goto L72
            okio.BufferedSource r3 = r6.f2106O0o00O0o00
            r4 = 2
            boolean r3 = r3.request(r4)
            if (r3 != 0) goto L3a
            goto L7d
        L3a:
            r6.m1548Oooo0Oooo0()
            okio.Buffer r3 = r6.f2107O0o0OO0o0O
            r4 = 1
            byte r3 = r3.getByte(r4)
            r4 = 42
            if (r3 == r4) goto L5a
            if (r3 == r1) goto L4c
            goto L7d
        L4c:
            okio.Buffer r1 = r6.f2107O0o0OO0o0O
            r1.readByte()
            okio.Buffer r1 = r6.f2107O0o0OO0o0O
            r1.readByte()
            r6.m1560o00o0o00o0()
            goto L1
        L5a:
            okio.Buffer r1 = r6.f2107O0o0OO0o0O
            r1.readByte()
            okio.Buffer r1 = r6.f2107O0o0OO0o0O
            r1.readByte()
            boolean r1 = r6.m1558o00Ooo00Oo()
            if (r1 == 0) goto L6b
            goto L1
        L6b:
            java.lang.String r7 = "Unterminated comment"
            OOOoźOOOoօź.oOoooĚoOoooюĚ r7 = r6.m1568OooOoOooOo(r7)
            throw r7
        L72:
            r1 = 35
            if (r2 != r1) goto L7d
            r6.m1548Oooo0Oooo0()
            r6.m1560o00o0o00o0()
            goto L1
        L7d:
            return r2
        L7e:
            r1 = r3
            goto L2
        L80:
            if (r7 != 0) goto L84
            r7 = -1
            return r7
        L84:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p074OOOoOOOo.O000oO000o.m1552o0000o0000(boolean):int");
    }

    /* renamed from: o000OƢo000OཱƢ */
    public final String m1553o000Oo000O() throws IOException {
        long jIndexOfElement = this.f2106O0o00O0o00.indexOfElement(f2102O0oooO0ooo);
        return jIndexOfElement != -1 ? this.f2107O0o0OO0o0O.readUtf8(jIndexOfElement) : this.f2107O0o0OO0o0O.readUtf8();
    }

    /* renamed from: o000oƣo000o০ƣ */
    public final int m1554o000oo000o() throws EOFException {
        String str;
        String str2;
        int i;
        byte b = this.f2107O0o0OO0o0O.getByte(0L);
        if (b == 116 || b == 84) {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (b == 102 || b == 70) {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (b != 110 && b != 78) {
                return 0;
            }
            str = AbstractJsonLexerKt.NULL;
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.f2106O0o00O0o00.request(i3)) {
                return 0;
            }
            byte b2 = this.f2107O0o0OO0o0O.getByte(i2);
            if (b2 != str.charAt(i2) && b2 != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.f2106O0o00O0o00.request(length + 1) && m1549OoooOOoooO(this.f2107O0o0OO0o0O.getByte(length))) {
            return 0;
        }
        this.f2107O0o0OO0o0O.skip(length);
        this.f2108O0o0oO0o0o = i;
        return i;
    }

    /* renamed from: o000ơo000ࠦơ */
    public final String m1555o000o000(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jIndexOfElement = this.f2106O0o00O0o00.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw m1568OooOoOooOo("Unterminated string");
            }
            if (this.f2107O0o0OO0o0O.getByte(jIndexOfElement) != 92) {
                if (sb == null) {
                    String utf8 = this.f2107O0o0OO0o0O.readUtf8(jIndexOfElement);
                    this.f2107O0o0OO0o0O.readByte();
                    return utf8;
                }
                sb.append(this.f2107O0o0OO0o0O.readUtf8(jIndexOfElement));
                this.f2107O0o0OO0o0O.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.f2107O0o0OO0o0O.readUtf8(jIndexOfElement));
            this.f2107O0o0OO0o0O.readByte();
            sb.append(m1559o00Oo00O());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0089, code lost:
    
        if (m1549OoooOOoooO(r1) != false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x008b, code lost:
    
        if (r6 != 2) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x008d, code lost:
    
        if (r7 == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0093, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0095, code lost:
    
        if (r10 == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0099, code lost:
    
        if (r8 != r16) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x009b, code lost:
    
        if (r10 != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x009d, code lost:
    
        if (r10 == false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x00a0, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x00a1, code lost:
    
        r19.f2109O0oO0O0oO0 = r8;
        r19.f2107O0o0OO0o0O.skip(r5);
        r19.f2108O0o0oO0o0o = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x00ad, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x00ae, code lost:
    
        if (r6 == 2) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x00b0, code lost:
    
        if (r6 == 4) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x00b3, code lost:
    
        if (r6 != 7) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x00b6, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x00b7, code lost:
    
        r19.f2110O0oOOO0oOO = r5;
        r19.f2108O0o0oO0o0o = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x00bd, code lost:
    
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x00be, code lost:
    
        return 0;
     */
    /* renamed from: o00O0ƥo00O0υƥ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m1556o00O0o00O0() throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p074OOOoOOOo.O000oO000o.m1556o00O0o00O0():int");
    }

    /* renamed from: o00OOƧo00OOਹƧ */
    public final void m1557o00OOo00OO(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.f2106O0o00O0o00.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw m1568OooOoOooOo("Unterminated string");
            }
            if (this.f2107O0o0OO0o0O.getByte(jIndexOfElement) != 92) {
                this.f2107O0o0OO0o0O.skip(jIndexOfElement + 1);
                return;
            } else {
                this.f2107O0o0OO0o0O.skip(jIndexOfElement + 1);
                m1559o00Oo00O();
            }
        }
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ */
    public final boolean m1558o00Ooo00Oo() throws IOException {
        long jIndexOf = this.f2106O0o00O0o00.indexOf(f2105OOo0OOo0);
        boolean z = jIndexOf != -1;
        Buffer buffer = this.f2107O0o0OO0o0O;
        buffer.skip(z ? jIndexOf + r1.size() : buffer.size());
        return z;
    }

    /* renamed from: o00OƦo00O॔Ʀ */
    public final char m1559o00Oo00O() throws C1093oOooooOooo, EOFException {
        int i;
        if (!this.f2106O0o00O0o00.request(1L)) {
            throw m1568OooOoOooOo("Unterminated escape sequence");
        }
        byte b = this.f2107O0o0OO0o0O.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            if (this.f2116O0OOoO0OOo) {
                return (char) b;
            }
            throw m1568OooOoOooOo("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.f2106O0o00O0o00.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte b2 = this.f2107O0o0OO0o0O.getByte(i2);
            char c2 = (char) (c << 4);
            if (b2 >= 48 && b2 <= 57) {
                i = b2 - 48;
            } else if (b2 >= 97 && b2 <= 102) {
                i = b2 - 87;
            } else {
                if (b2 < 65 || b2 > 70) {
                    throw m1568OooOoOooOo("\\u" + this.f2107O0o0OO0o0O.readUtf8(4L));
                }
                i = b2 - 55;
            }
            c = (char) (c2 + i);
        }
        this.f2107O0o0OO0o0O.skip(4L);
        return c;
    }

    /* renamed from: o00o0Ʃo00o0శƩ */
    public final void m1560o00o0o00o0() throws IOException {
        long jIndexOfElement = this.f2106O0o00O0o00.indexOfElement(f2104OOOoOOOo);
        Buffer buffer = this.f2107O0o0OO0o0O;
        buffer.skip(jIndexOfElement != -1 ? jIndexOfElement + 1 : buffer.size());
    }

    /* renamed from: o00ooƬo00ooญƬ */
    public final void m1561o00ooo00oo() throws IOException {
        long jIndexOfElement = this.f2106O0o00O0o00.indexOfElement(f2102O0oooO0ooo);
        Buffer buffer = this.f2107O0o0OO0o0O;
        if (jIndexOfElement == -1) {
            jIndexOfElement = buffer.size();
        }
        buffer.skip(jIndexOfElement);
    }

    @Override // p074OOOoOOOo.oOoOoOoO
    /* renamed from: oOOooşoOOooವş */
    public void mo1562oOOoooOOoo() throws IOException {
        int iM1551OoooOooo = this.f2108O0o0oO0o0o;
        if (iM1551OoooOooo == 0) {
            iM1551OoooOooo = m1551OoooOooo();
        }
        if (iM1551OoooOooo == 3) {
            m1567OoOO0OoOO0(1);
            this.f2115O0O0oO0O0o[this.f2118oOOoooOOoo - 1] = 0;
            this.f2108O0o0oO0o0o = 0;
        } else {
            throw new C1092oOooOoOooO("Expected BEGIN_ARRAY but was " + mo1544OoO0OOoO0O() + " at path " + getPath());
        }
    }

    public String toString() {
        return "JsonReader(" + this.f2106O0o00O0o00 + ")";
    }
}
