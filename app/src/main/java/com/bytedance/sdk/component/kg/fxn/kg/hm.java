package com.bytedance.sdk.component.kg.fxn.kg;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.UByte;

/* loaded from: classes3.dex */
public class hm implements Serializable, Comparable<hm> {
    transient String bh;
    final byte[] hm;
    transient int rb;
    static final char[] fxn = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Charset kg = Charset.forName("UTF-8");
    public static final hm gff = fxn(new byte[0]);

    public hm(byte[] bArr) {
        this.hm = bArr;
    }

    public static hm fxn(byte... bArr) {
        if (bArr != null) {
            return new hm((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hm) {
            hm hmVar = (hm) obj;
            int iGff = hmVar.gff();
            byte[] bArr = this.hm;
            if (iGff == bArr.length && hmVar.fxn(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int gff() {
        return this.hm.length;
    }

    public int hashCode() {
        int i = this.rb;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.hm);
        this.rb = iHashCode;
        return iHashCode;
    }

    public byte[] hm() {
        return (byte[]) this.hm.clone();
    }

    public String kg() {
        byte[] bArr = this.hm;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = fxn;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public String toString() {
        if (this.hm.length == 0) {
            return "[size=0]";
        }
        String strFxn = fxn();
        int iFxn = fxn(strFxn, 64);
        if (iFxn == -1) {
            if (this.hm.length <= 64) {
                return "[hex=" + kg() + "]";
            }
            return "[size=" + this.hm.length + " hex=" + fxn(0, 64).kg() + "…]";
        }
        String strReplace = strFxn.substring(0, iFxn).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (iFxn >= strFxn.length()) {
            return "[text=" + strReplace + "]";
        }
        return "[size=" + this.hm.length + " text=" + strReplace + "…]";
    }

    public String fxn() {
        String str = this.bh;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.hm, kg);
        this.bh = str2;
        return str2;
    }

    public hm fxn(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.hm;
            if (i2 > bArr.length) {
                throw new IllegalArgumentException("endIndex > length(" + this.hm.length + ")");
            }
            int i3 = i2 - i;
            if (i3 >= 0) {
                if (i == 0 && i2 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, i3);
                return new hm(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public byte fxn(int i) {
        return this.hm[i];
    }

    public boolean fxn(int i, hm hmVar, int i2, int i3) {
        return hmVar.fxn(i2, this.hm, i, i3);
    }

    public boolean fxn(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.hm;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && jq.fxn(bArr2, i, bArr, i2, i3);
    }

    @Override // java.lang.Comparable
    /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
    public int compareTo(hm hmVar) {
        int iGff = gff();
        int iGff2 = hmVar.gff();
        int iMin = Math.min(iGff, iGff2);
        for (int i = 0; i < iMin; i++) {
            int iFxn = fxn(i) & UByte.MAX_VALUE;
            int iFxn2 = hmVar.fxn(i) & UByte.MAX_VALUE;
            if (iFxn != iFxn2) {
                return iFxn < iFxn2 ? -1 : 1;
            }
        }
        if (iGff == iGff2) {
            return 0;
        }
        return iGff < iGff2 ? -1 : 1;
    }

    public static int fxn(String str, int i) {
        int length = str.length();
        int iCharCount = 0;
        int i2 = 0;
        while (iCharCount < length) {
            if (i2 == i) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i2++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }
}
