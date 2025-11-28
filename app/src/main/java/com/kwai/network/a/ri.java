package com.kwai.network.a;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class ri {
    public final char[] a;
    public final int b;
    public final int c;
    public int d;
    public int e;
    public Object f;
    public final qi g;

    @NotNull
    public final String h;

    public ri(@NotNull String src, int i, int i2, @NotNull qi tokenFactory) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(tokenFactory, "tokenFactory");
        this.h = src;
        this.e = -1;
        if (src == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        char[] charArray = src.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "(this as java.lang.String).toCharArray()");
        this.a = charArray;
        this.b = i;
        this.c = i2;
        this.d = i;
        this.g = tokenFactory;
    }

    public final Object a(StringBuilder sb, int i) {
        oi oiVar;
        String strValueOf = String.valueOf(sb);
        if (i == -1 && (oiVar = this.g.b.get((strValueOf = String.valueOf(sb)))) != null) {
            return oiVar;
        }
        try {
            return this.g.a(strValueOf);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage() + ": " + this);
        }
    }

    public final void b() {
        int i = this.e;
        if (i == -1) {
            throw new IllegalStateException();
        }
        this.d = i;
        this.e = -1;
        this.f = null;
    }

    @NotNull
    public String toString() {
        char c;
        int i = this.d;
        int i2 = this.b;
        if (i > i2) {
            i--;
        }
        int iMax = Math.max(i - 30, i2);
        int i3 = i;
        while (i3 > iMax && (c = this.a[i3 - 1]) != ';' && c != '{' && c != '}') {
            i3--;
        }
        int iMin = Math.min(i + 30, this.c);
        while (i < iMin) {
            char c2 = this.a[i];
            if (c2 == ';' || c2 == '{' || c2 == '}') {
                i++;
                break;
            }
            i++;
        }
        StringBuilder sb = new StringBuilder();
        String str = this.h;
        int i4 = this.d;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(i3, i4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append("^");
        String str2 = this.h;
        int i5 = this.d;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring2 = str2.substring(i5, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        sb.append(strSubstring2);
        String string = sb.toString();
        int length = string.length() - 1;
        int i6 = 0;
        boolean z = false;
        while (i6 <= length) {
            boolean z2 = Intrinsics.compare((int) string.charAt(!z ? i6 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i6++;
            } else {
                z = true;
            }
        }
        return string.subSequence(i6, length + 1).toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0084, code lost:
    
        r1 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0086, code lost:
    
        if (r1 >= r8) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        r1 = r9[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        r1 = (char) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008f, code lost:
    
        if (r1 != '=') goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0093, code lost:
    
        if (r10 == '!') goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0095, code lost:
    
        switch(r10) {
            case 60: goto L56;
            case 61: goto L54;
            case 62: goto L52;
            default: goto L70;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0099, code lost:
    
        r16.d = r7 + 2;
        r1 = com.kwai.network.a.oi.o;
        r16.f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a1, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a2, code lost:
    
        r16.d = r7 + 2;
        r1 = com.kwai.network.a.oi.p;
        r16.f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00aa, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ab, code lost:
    
        r16.d = r7 + 2;
        r1 = com.kwai.network.a.oi.m;
        r16.f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b3, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b4, code lost:
    
        r16.d = r7 + 2;
        r1 = com.kwai.network.a.oi.q;
        r16.f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00bc, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00bf, code lost:
    
        if (r10 != '&') goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c1, code lost:
    
        if (r1 != '&') goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c3, code lost:
    
        r16.d = r7 + 2;
        r1 = com.kwai.network.a.oi.r;
        r16.f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00cb, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ce, code lost:
    
        if (r10 != '|') goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d0, code lost:
    
        if (r1 != '|') goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d2, code lost:
    
        r16.d = r7 + 2;
        r1 = com.kwai.network.a.oi.s;
        r16.f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00da, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00e5, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.compare((int) r10, (int) ((char) r16.g.a.length)) >= 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00e7, code lost:
    
        r1 = r16.g.a[r10];
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00ed, code lost:
    
        if (r1 == null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00ef, code lost:
    
        r16.d++;
        r16.f = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00f7, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x010e, code lost:
    
        throw new java.lang.IllegalArgumentException("syntax error: " + r16);
     */
    /* JADX WARN: Removed duplicated region for block: B:173:0x026e A[PHI: r5
  0x026e: PHI (r5v2 int) = (r5v1 int), (r5v4 int) binds: [B:172:0x026c, B:168:0x0262] A[DONT_GENERATE, DONT_INLINE]] */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a() {
        /*
            Method dump skipped, instructions count: 726
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.ri.a():java.lang.Object");
    }
}
