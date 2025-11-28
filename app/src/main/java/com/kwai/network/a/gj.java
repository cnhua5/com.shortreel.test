package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class gj {
    public final String a;
    public char[] b;
    public final int c;
    public final int d;
    public int e;
    public fj h;
    public int f = -1;
    public Object g = null;
    public HashSet<String> i = new HashSet<>();

    public gj(String str, int i, int i2, fj fjVar) {
        this.a = str;
        this.b = str.toCharArray();
        this.c = i;
        this.d = i2;
        this.e = i;
        this.h = fjVar;
    }

    public final Number a(String str, int i) {
        if (i == -1) {
            try {
                return Integer.valueOf(Integer.parseInt(str));
            } catch (NumberFormatException unused) {
            }
        }
        return Double.valueOf(Double.parseDouble(str));
    }

    public void b() {
        int i = this.f;
        if (i == -1) {
            throw new IllegalStateException();
        }
        this.e = i;
        this.f = -1;
        this.g = null;
    }

    @NonNull
    public String toString() {
        char c;
        int i = this.e;
        int i2 = this.c;
        if (i > i2) {
            i--;
        }
        int iMax = Math.max(i - 30, i2);
        int i3 = i;
        while (i3 > iMax && (c = this.b[i3 - 1]) != ';' && c != '{' && c != '}') {
            i3--;
        }
        int iMin = Math.min(i + 30, this.d);
        while (i < iMin) {
            char c2 = this.b[i];
            if (c2 == ';' || c2 == '{' || c2 == '}') {
                i++;
                break;
            }
            i++;
        }
        return (this.a.substring(i3, this.e) + "^" + this.a.substring(this.e, i)).trim();
    }

    /* JADX WARN: Code restructure failed: missing block: B:267:0x007e, code lost:
    
        r1 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0080, code lost:
    
        if (r1 >= r8) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0082, code lost:
    
        r15 = r9[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0085, code lost:
    
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0088, code lost:
    
        if (r15 != '=') goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x008a, code lost:
    
        if (r10 != '=') goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x008c, code lost:
    
        r17.e = r7 + 2;
        r1 = com.kwai.network.a.dj.p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0097, code lost:
    
        if (r10 != '!') goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0099, code lost:
    
        r17.e = r7 + 2;
        r1 = com.kwai.network.a.dj.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x00a2, code lost:
    
        if (r10 != '<') goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x00a4, code lost:
    
        r17.e = r7 + 2;
        r1 = com.kwai.network.a.dj.m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x00ad, code lost:
    
        if (r10 != '>') goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x00af, code lost:
    
        r17.e = r7 + 2;
        r1 = com.kwai.network.a.dj.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x00b8, code lost:
    
        if (r10 != '&') goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x00ba, code lost:
    
        if (r15 != '&') goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x00bc, code lost:
    
        r17.e = r7 + 2;
        r1 = com.kwai.network.a.dj.r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x00c5, code lost:
    
        if (r10 != '|') goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x00c7, code lost:
    
        if (r15 != '|') goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x00c9, code lost:
    
        r17.e = r7 + 2;
        r1 = com.kwai.network.a.dj.s;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x00d0, code lost:
    
        r1 = r17.h.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x00d5, code lost:
    
        if (r10 >= r1.length) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x00d7, code lost:
    
        r1 = r1[r10];
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x00d9, code lost:
    
        if (r1 == null) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x00db, code lost:
    
        r17.e = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x00f6, code lost:
    
        throw new java.lang.IllegalArgumentException("syntax error: " + r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0110, code lost:
    
        r1 = a(r3.toString(), r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x023e, code lost:
    
        if (r10 != ')') goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0240, code lost:
    
        r17.e = r7 + 1;
        r1 = r6.toString();
        r2 = r17.h.b.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x0252, code lost:
    
        if (r2 != null) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0254, code lost:
    
        r17.i.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0259, code lost:
    
        r1 = "has(" + r1 + ")";
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x0271, code lost:
    
        if (r2 != null) goto L405;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x0273, code lost:
    
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x0275, code lost:
    
        r15 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x027a, code lost:
    
        return new com.kwai.network.a.jj(r1, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x0291, code lost:
    
        throw new java.lang.IllegalArgumentException("has(symbol) syntax error: " + r17);
     */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0139 A[PHI: r1
  0x0139: PHI (r1v53 char) = (r1v29 char), (r1v33 char), (r1v50 char), (r1v51 char), (r1v52 char) binds: [B:322:0x0137, B:325:0x013f, B:341:0x0164, B:338:0x015d, B:329:0x0146] A[DONT_GENERATE, DONT_INLINE]] */
    @android.annotation.SuppressLint({"MethodCyclomaticComplexity"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a() {
        /*
            Method dump skipped, instructions count: 708
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.gj.a():java.lang.Object");
    }

    public final Object a(StringBuilder sb, int i) {
        dj djVar;
        String string = sb.toString();
        if (i == -1 && (djVar = this.h.b.get((string = sb.toString()))) != null) {
            return djVar;
        }
        try {
            Iterator<nj> it = this.h.c.iterator();
            while (it.hasNext()) {
                mj mjVarA = it.next().a(string);
                if (mjVarA != null) {
                    return mjVarA;
                }
            }
            throw new IllegalArgumentException("unknown ref: " + string);
        } catch (IllegalArgumentException e) {
            if (this.i.contains(string)) {
                return new xj(string);
            }
            throw new IllegalArgumentException(e.getMessage() + ": " + this);
        }
    }
}
