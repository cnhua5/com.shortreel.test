package com.kwai.network.a;

import kotlin.UByte;

/* loaded from: classes6.dex */
public final class a {
    public final byte[] a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int g = Integer.MAX_VALUE;
    public int i = 64;

    public a(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2 + i;
        this.e = i;
    }

    public int a() {
        int i = this.g;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.e;
    }

    public int b() {
        return this.e - this.b;
    }

    public boolean c() {
        return g() != 0;
    }

    public byte d() throws c {
        int i = this.e;
        if (i == this.c) {
            throw c.b();
        }
        byte[] bArr = this.a;
        this.e = i + 1;
        return bArr[i];
    }

    public int e() throws c {
        return (d() & UByte.MAX_VALUE) | ((d() & UByte.MAX_VALUE) << 8) | ((d() & UByte.MAX_VALUE) << 16) | ((d() & UByte.MAX_VALUE) << 24);
    }

    public long f() throws c {
        return ((d() & 255) << 8) | (d() & 255) | ((d() & 255) << 16) | ((d() & 255) << 24) | ((d() & 255) << 32) | ((d() & 255) << 40) | ((d() & 255) << 48) | ((d() & 255) << 56);
    }

    public int g() throws c {
        int i;
        byte bD = d();
        if (bD >= 0) {
            return bD;
        }
        int i2 = bD & 127;
        byte bD2 = d();
        if (bD2 >= 0) {
            i = bD2 << 7;
        } else {
            i2 |= (bD2 & 127) << 7;
            byte bD3 = d();
            if (bD3 >= 0) {
                i = bD3 << 14;
            } else {
                i2 |= (bD3 & 127) << 14;
                byte bD4 = d();
                if (bD4 < 0) {
                    int i3 = i2 | ((bD4 & 127) << 21);
                    byte bD5 = d();
                    int i4 = i3 | (bD5 << 28);
                    if (bD5 < 0) {
                        for (int i5 = 0; i5 < 5; i5++) {
                            if (d() < 0) {
                            }
                        }
                        throw new c("CodedInputStream encountered a malformed varint.");
                    }
                    return i4;
                }
                i = bD4 << 21;
            }
        }
        return i2 | i;
    }

    public long h() throws c {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            j |= (r3 & 127) << i;
            if ((d() & 128) == 0) {
                return j;
            }
        }
        throw new c("CodedInputStream encountered a malformed varint.");
    }

    public String i() throws c {
        int iG = g();
        int i = this.c;
        int i2 = this.e;
        if (iG > i - i2 || iG <= 0) {
            return new String(d(iG), b.a);
        }
        String str = new String(this.a, i2, iG, b.a);
        this.e += iG;
        return str;
    }

    public int j() {
        if (this.e == this.c) {
            this.f = 0;
            return 0;
        }
        int iG = g();
        this.f = iG;
        if (iG != 0) {
            return iG;
        }
        throw new c("Protocol message contained an invalid tag (zero).");
    }

    public final void k() {
        int i = this.c + this.d;
        this.c = i;
        int i2 = this.g;
        if (i <= i2) {
            this.d = 0;
            return;
        }
        int i3 = i - i2;
        this.d = i3;
        this.c = i - i3;
    }

    public void a(int i) {
        if (this.f != i) {
            throw new c("Protocol message end-group tag did not match expected tag.");
        }
    }

    public int b(int i) {
        if (i < 0) {
            throw c.a();
        }
        int i2 = i + this.e;
        int i3 = this.g;
        if (i2 > i3) {
            throw c.b();
        }
        this.g = i2;
        k();
        return i3;
    }

    public Object c(int i) {
        switch (i) {
            case 1:
                return Double.valueOf(Double.longBitsToDouble(f()));
            case 2:
                return Float.valueOf(Float.intBitsToFloat(e()));
            case 3:
                return Long.valueOf(h());
            case 4:
                return Long.valueOf(h());
            case 5:
                return Integer.valueOf(g());
            case 6:
                return Long.valueOf(f());
            case 7:
                return Integer.valueOf(e());
            case 8:
                return Boolean.valueOf(c());
            case 9:
                return i();
            case 10:
            case 11:
            default:
                throw new IllegalArgumentException("Unknown type " + i);
            case 12:
                int iG = g();
                int i2 = this.c;
                int i3 = this.e;
                if (iG > i2 - i3 || iG <= 0) {
                    return iG == 0 ? g.d : d(iG);
                }
                byte[] bArr = new byte[iG];
                System.arraycopy(this.a, i3, bArr, 0, iG);
                this.e += iG;
                return bArr;
            case 13:
                return Integer.valueOf(g());
            case 14:
                return Integer.valueOf(g());
            case 15:
                return Integer.valueOf(e());
            case 16:
                return Long.valueOf(f());
            case 17:
                int iG2 = g();
                return Integer.valueOf((-(iG2 & 1)) ^ (iG2 >>> 1));
            case 18:
                long jH = h();
                return Long.valueOf((-(jH & 1)) ^ (jH >>> 1));
        }
    }

    public byte[] d(int i) throws c {
        if (i < 0) {
            throw c.a();
        }
        int i2 = this.e;
        int i3 = i2 + i;
        int i4 = this.g;
        if (i3 > i4) {
            g(i4 - i2);
            throw c.b();
        }
        if (i > this.c - i2) {
            throw c.b();
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.a, i2, bArr, 0, i);
        this.e += i;
        return bArr;
    }

    public void e(int i) {
        int i2 = this.e;
        int i3 = this.b;
        if (i > i2 - i3) {
            throw new IllegalArgumentException("Position " + i + " is beyond current " + (this.e - this.b));
        }
        if (i >= 0) {
            this.e = i3 + i;
            return;
        }
        throw new IllegalArgumentException("Bad position " + i);
    }

    public boolean f(int i) {
        int iJ;
        int i2 = i & 7;
        if (i2 == 0) {
            g();
            return true;
        }
        if (i2 == 1) {
            f();
            return true;
        }
        if (i2 == 2) {
            g(g());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw new c("Protocol message tag had invalid wire type.");
            }
            e();
            return true;
        }
        do {
            iJ = j();
            if (iJ == 0) {
                break;
            }
        } while (f(iJ));
        a(((i >>> 3) << 3) | 4);
        return true;
    }

    public void a(e eVar) {
        int iG = g();
        if (this.h < this.i) {
            int iB = b(iG);
            this.h++;
            eVar.a(this);
            a(0);
            this.h--;
            this.g = iB;
            k();
            return;
        }
        throw new c("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public void g(int i) throws c {
        if (i < 0) {
            throw c.a();
        }
        int i2 = this.e;
        int i3 = i2 + i;
        int i4 = this.g;
        if (i3 > i4) {
            g(i4 - i2);
            throw c.b();
        }
        if (i > this.c - i2) {
            throw c.b();
        }
        this.e = i3;
    }
}
