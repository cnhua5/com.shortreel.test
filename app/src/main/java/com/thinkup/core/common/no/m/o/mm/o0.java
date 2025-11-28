package com.thinkup.core.common.no.m.o.mm;

import javax.security.auth.x500.X500Principal;

/* loaded from: classes7.dex */
final class o0 {
    private final int m;
    private int n;
    private final String o;
    private int o0;
    private int om;
    private char[] on;
    private int oo;

    private o0(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.o = name;
        this.m = name.length();
    }

    private String m() {
        int i = this.n + 1;
        this.n = i;
        this.o0 = i;
        this.oo = i;
        while (true) {
            int i2 = this.n;
            if (i2 == this.m) {
                throw new IllegalStateException("Unexpected end of DN: " + this.o);
            }
            char[] cArr = this.on;
            char c = cArr[i2];
            if (c == '\"') {
                this.n = i2 + 1;
                while (true) {
                    int i3 = this.n;
                    if (i3 >= this.m || this.on[i3] != ' ') {
                        break;
                    }
                    this.n = i3 + 1;
                }
                char[] cArr2 = this.on;
                int i4 = this.o0;
                return new String(cArr2, i4, this.oo - i4);
            }
            if (c == '\\') {
                cArr[this.oo] = oo();
            } else {
                cArr[this.oo] = c;
            }
            this.n++;
            this.oo++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        r6.oo = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String n() {
        /*
            r6 = this;
            int r0 = r6.n
            int r1 = r0 + 4
            int r2 = r6.m
            java.lang.String r3 = "Unexpected end of DN: "
            if (r1 >= r2) goto L95
            r6.o0 = r0
            int r0 = r0 + 1
            r6.n = r0
        L10:
            int r0 = r6.n
            int r1 = r6.m
            if (r0 == r1) goto L54
            char[] r1 = r6.on
            char r2 = r1[r0]
            r4 = 43
            if (r2 == r4) goto L54
            r4 = 44
            if (r2 == r4) goto L54
            r4 = 59
            if (r2 != r4) goto L27
            goto L54
        L27:
            r4 = 32
            if (r2 != r4) goto L42
            r6.oo = r0
            int r0 = r0 + 1
            r6.n = r0
        L31:
            int r0 = r6.n
            int r1 = r6.m
            if (r0 >= r1) goto L56
            char[] r1 = r6.on
            char r1 = r1[r0]
            if (r1 != r4) goto L56
            int r0 = r0 + 1
            r6.n = r0
            goto L31
        L42:
            r4 = 65
            if (r2 < r4) goto L4f
            r4 = 70
            if (r2 > r4) goto L4f
            int r2 = r2 + 32
            char r2 = (char) r2
            r1[r0] = r2
        L4f:
            int r0 = r0 + 1
            r6.n = r0
            goto L10
        L54:
            r6.oo = r0
        L56:
            int r0 = r6.oo
            int r1 = r6.o0
            int r0 = r0 - r1
            r2 = 5
            if (r0 < r2) goto L81
            r2 = r0 & 1
            if (r2 == 0) goto L81
            int r2 = r0 / 2
            byte[] r3 = new byte[r2]
            int r1 = r1 + 1
            r4 = 0
        L69:
            if (r4 >= r2) goto L77
            int r5 = r6.o(r1)
            byte r5 = (byte) r5
            r3[r4] = r5
            int r1 = r1 + 2
            int r4 = r4 + 1
            goto L69
        L77:
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.on
            int r3 = r6.o0
            r1.<init>(r2, r3, r0)
            return r1
        L81:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            java.lang.String r2 = r6.o
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L95:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            java.lang.String r2 = r6.o
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.mm.o0.n():java.lang.String");
    }

    private String o() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        char c;
        int i6;
        int i7;
        char c2;
        char c3;
        while (true) {
            i = this.n;
            i2 = this.m;
            if (i >= i2 || this.on[i] != ' ') {
                break;
            }
            this.n = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.o0 = i;
        this.n = i + 1;
        while (true) {
            i3 = this.n;
            i4 = this.m;
            if (i3 >= i4 || (c3 = this.on[i3]) == '=' || c3 == ' ') {
                break;
            }
            this.n = i3 + 1;
        }
        if (i3 >= i4) {
            throw new IllegalStateException("Unexpected end of DN: " + this.o);
        }
        this.oo = i3;
        if (this.on[i3] == ' ') {
            while (true) {
                i6 = this.n;
                i7 = this.m;
                if (i6 >= i7 || (c2 = this.on[i6]) == '=' || c2 != ' ') {
                    break;
                }
                this.n = i6 + 1;
            }
            if (this.on[i6] != '=' || i6 == i7) {
                throw new IllegalStateException("Unexpected end of DN: " + this.o);
            }
        }
        do {
            i5 = this.n + 1;
            this.n = i5;
            if (i5 >= this.m) {
                break;
            }
        } while (this.on[i5] == ' ');
        int i8 = this.oo;
        int i9 = this.o0;
        if (i8 - i9 > 4) {
            char[] cArr = this.on;
            if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && ((cArr[i9 + 1] == 'I' || cArr[i9 + 1] == 'i') && (cArr[i9 + 2] == 'D' || cArr[i9 + 2] == 'd')))) {
                this.o0 = i9 + 4;
            }
        }
        char[] cArr2 = this.on;
        int i10 = this.o0;
        return new String(cArr2, i10, i8 - i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r2 = r8.o0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        return new java.lang.String(r1, r2, r8.oo - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String o0() {
        /*
            r8 = this;
            int r0 = r8.n
            r8.o0 = r0
            r8.oo = r0
        L6:
            int r0 = r8.n
            int r1 = r8.m
            if (r0 < r1) goto L19
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.on
            int r2 = r8.o0
            int r3 = r8.oo
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L19:
            char[] r1 = r8.on
            char r2 = r1[r0]
            r3 = 44
            r4 = 43
            r5 = 59
            r6 = 32
            if (r2 == r6) goto L5c
            if (r2 == r5) goto L51
            r5 = 92
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L51
            if (r2 == r3) goto L51
            int r3 = r8.oo
            int r4 = r3 + 1
            r8.oo = r4
            r1[r3] = r2
            int r0 = r0 + 1
            r8.n = r0
            goto L6
        L3e:
            int r0 = r8.oo
            int r2 = r0 + 1
            r8.oo = r2
            char r2 = r8.oo()
            r1[r0] = r2
            int r0 = r8.n
            int r0 = r0 + 1
            r8.n = r0
            goto L6
        L51:
            java.lang.String r0 = new java.lang.String
            int r2 = r8.o0
            int r3 = r8.oo
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L5c:
            int r2 = r8.oo
            r8.om = r2
            int r0 = r0 + 1
            r8.n = r0
            int r0 = r2 + 1
            r8.oo = r0
            r1[r2] = r6
        L6a:
            int r0 = r8.n
            int r1 = r8.m
            if (r0 >= r1) goto L83
            char[] r2 = r8.on
            char r7 = r2[r0]
            if (r7 != r6) goto L83
            int r1 = r8.oo
            int r7 = r1 + 1
            r8.oo = r7
            r2[r1] = r6
            int r0 = r0 + 1
            r8.n = r0
            goto L6a
        L83:
            if (r0 == r1) goto L8f
            char[] r1 = r8.on
            char r0 = r1[r0]
            if (r0 == r3) goto L8f
            if (r0 == r4) goto L8f
            if (r0 != r5) goto L6
        L8f:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.on
            int r2 = r8.o0
            int r3 = r8.om
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.mm.o0.o0():java.lang.String");
    }

    private char om() {
        int i;
        int i2;
        int iO = o(this.n);
        this.n++;
        if (iO < 128) {
            return (char) iO;
        }
        if (iO < 192 || iO > 247) {
            return '?';
        }
        if (iO <= 223) {
            i = iO & 31;
            i2 = 1;
        } else if (iO <= 239) {
            i = iO & 15;
            i2 = 2;
        } else {
            i = iO & 7;
            i2 = 3;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.n;
            int i5 = i4 + 1;
            this.n = i5;
            if (i5 == this.m || this.on[i5] != '\\') {
                return '?';
            }
            int i6 = i4 + 2;
            this.n = i6;
            int iO2 = o(i6);
            this.n++;
            if ((iO2 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (iO2 & 63);
        }
        return (char) i;
    }

    private char oo() {
        int i = this.n + 1;
        this.n = i;
        if (i == this.m) {
            throw new IllegalStateException("Unexpected end of DN: " + this.o);
        }
        char c = this.on[i];
        if (c == ' ' || c == '%' || c == '\\' || c == '_' || c == '\"' || c == '#') {
            return c;
        }
        switch (c) {
            case '*':
            case '+':
            case ',':
                return c;
            default:
                switch (c) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        return c;
                    default:
                        return om();
                }
        }
    }

    private int o(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.m) {
            char[] cArr = this.on;
            char c = cArr[i];
            if (c >= '0' && c <= '9') {
                i2 = c - '0';
            } else if (c >= 'a' && c <= 'f') {
                i2 = c - 'W';
            } else {
                if (c < 'A' || c > 'F') {
                    throw new IllegalStateException("Malformed DN: " + this.o);
                }
                i2 = c - '7';
            }
            char c2 = cArr[i4];
            if (c2 >= '0' && c2 <= '9') {
                i3 = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i3 = c2 - 'W';
            } else {
                if (c2 < 'A' || c2 > 'F') {
                    throw new IllegalStateException("Malformed DN: " + this.o);
                }
                i3 = c2 - '7';
            }
            return (i2 << 4) + i3;
        }
        throw new IllegalStateException("Malformed DN: " + this.o);
    }

    private String o(String str) {
        String str2;
        this.n = 0;
        this.o0 = 0;
        this.oo = 0;
        this.om = 0;
        this.on = this.o.toCharArray();
        String strO = o();
        if (strO == null) {
            return null;
        }
        do {
            int i = this.n;
            if (i == this.m) {
                return null;
            }
            char c = this.on[i];
            if (c == '\"') {
                int i2 = i + 1;
                this.n = i2;
                this.o0 = i2;
                this.oo = i2;
                while (true) {
                    int i3 = this.n;
                    if (i3 != this.m) {
                        char[] cArr = this.on;
                        char c2 = cArr[i3];
                        if (c2 == '\"') {
                            this.n = i3 + 1;
                            while (true) {
                                int i4 = this.n;
                                if (i4 >= this.m || this.on[i4] != ' ') {
                                    break;
                                }
                                this.n = i4 + 1;
                            }
                            char[] cArr2 = this.on;
                            int i5 = this.o0;
                            str2 = new String(cArr2, i5, this.oo - i5);
                        } else {
                            if (c2 == '\\') {
                                cArr[this.oo] = oo();
                            } else {
                                cArr[this.oo] = c2;
                            }
                            this.n++;
                            this.oo++;
                        }
                    } else {
                        throw new IllegalStateException("Unexpected end of DN: " + this.o);
                    }
                }
            } else if (c == '#') {
                str2 = n();
            } else if (c != '+' && c != ',' && c != ';') {
                str2 = o0();
            } else {
                str2 = "";
            }
            if (str.equalsIgnoreCase(strO)) {
                return str2;
            }
            int i6 = this.n;
            if (i6 >= this.m) {
                return null;
            }
            char c3 = this.on[i6];
            if (c3 != ',' && c3 != ';' && c3 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.o);
            }
            this.n = i6 + 1;
            strO = o();
        } while (strO != null);
        throw new IllegalStateException("Malformed DN: " + this.o);
    }
}
