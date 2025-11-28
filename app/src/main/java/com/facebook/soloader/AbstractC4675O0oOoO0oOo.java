package com.facebook.soloader;

import android.os.StrictMode;
import com.facebook.soloader.AbstractC4674O0oOOO0oOO;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: com.facebook.soloader.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4675O0oOoO0oOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static byte[] f9349O000oO000o = null;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static List f9350O00ooO00oo = null;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static Map f9351O0O0oO0O0o = null;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static volatile boolean f9352O0OOoO0OOo = false;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static volatile boolean f9354oOOoooOOoo = false;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final int f9356oOooOoOooO = 3;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final int f9357oOooooOooo = 3;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int f9355oOoOoOoO = 3 + 3;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final ReentrantReadWriteLock f9353O0Oo0O0Oo0 = new ReentrantReadWriteLock();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m7935O000oO000o(String str) {
        List list = (List) f9351O0O0oO0O0o.get(Integer.valueOf(m7936O00ooO00oo(str)));
        if (list == null) {
            return -1;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (m7937O0O0oO0O0o(str, iIntValue)) {
                return iIntValue;
            }
        }
        return -1;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m7936O00ooO00oo(String str) {
        int iCodePointAt = 5381;
        for (int i = f9356oOooOoOooO; i < str.length() - f9357oOooooOooo; i++) {
            iCodePointAt = str.codePointAt(i) + (iCodePointAt << 5) + iCodePointAt;
        }
        return iCodePointAt;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m7937O0O0oO0O0o(String str, int i) {
        int i2;
        int i3 = f9356oOooOoOooO;
        while (true) {
            int length = str.length();
            i2 = f9357oOooooOooo;
            if (i3 >= length - i2 || i >= f9349O000oO000o.length || (str.codePointAt(i3) & 255) != f9349O000oO000o[i]) {
                break;
            }
            i3++;
            i++;
        }
        return i3 == str.length() - i2;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static void m7938O0OOoO0OOo(String str, O0O0oO0O0o o0O0oO0O0o, int i, StrictMode.ThreadPolicy threadPolicy) {
        String[] strArrM7943oOooooOooo = m7943oOooooOooo(str, o0O0oO0O0o);
        AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "Loading " + str + "'s dependencies: " + Arrays.toString(strArrM7943oOooooOooo));
        for (String str2 : strArrM7943oOooooOooo) {
            if (!str2.startsWith("/")) {
                SoLoader.m7983O0ooO0oo(str2, i, threadPolicy);
            }
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static String[] m7939O0Oo0O0Oo0(String str) {
        int iM7935O000oO000o;
        if (f9354oOOoooOOoo && str.length() > f9355oOoOoOoO && (iM7935O000oO000o = m7935O000oO000o(str)) != -1) {
            return m7941oOoOoOoO(iM7935O000oO000o, str.length());
        }
        return null;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m7940oOOoooOOoo(int i) {
        if (i >= f9350O00ooO00oo.size()) {
            return null;
        }
        int iIntValue = ((Integer) f9350O00ooO00oo.get(i)).intValue();
        int i2 = iIntValue;
        while (true) {
            byte[] bArr = f9349O000oO000o;
            if (i2 >= bArr.length || bArr[i2] <= 32) {
                break;
            }
            i2++;
        }
        int i3 = (i2 - iIntValue) + f9355oOoOoOoO;
        char[] cArr = new char[i3];
        cArr[0] = 'l';
        cArr[1] = 'i';
        cArr[2] = 'b';
        for (int i4 = 0; i4 < i3 - f9355oOoOoOoO; i4++) {
            cArr[f9356oOooOoOooO + i4] = (char) f9349O000oO000o[iIntValue + i4];
        }
        cArr[i3 - 3] = '.';
        cArr[i3 - 2] = 's';
        cArr[i3 - 1] = 'o';
        return new String(cArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003e, code lost:
    
        if (r2 == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
    
        r6 = m7940oOOoooOOoo(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if (r6 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
    
        r0.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
    
        if (r0.isEmpty() == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        return (java.lang.String[]) r0.toArray(new java.lang.String[r0.size()]);
     */
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String[] m7941oOoOoOoO(int r6, int r7) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r6 = r6 + r7
            int r7 = com.facebook.soloader.AbstractC4675O0oOoO0oOo.f9355oOoOoOoO
            int r6 = r6 - r7
            r7 = 0
            r1 = r7
            r2 = r1
        Lc:
            byte[] r3 = com.facebook.soloader.AbstractC4675O0oOoO0oOo.f9349O000oO000o
            int r4 = r3.length
            r5 = 0
            if (r6 >= r4) goto L3e
            r3 = r3[r6]
            r4 = 10
            if (r3 == r4) goto L3e
            r4 = 32
            if (r3 != r4) goto L2b
            if (r2 == 0) goto L3a
            java.lang.String r1 = m7940oOOoooOOoo(r1)
            if (r1 != 0) goto L25
            return r5
        L25:
            r0.add(r1)
            r1 = r7
            r2 = r1
            goto L3a
        L2b:
            r2 = 48
            if (r3 < r2) goto L3d
            r2 = 57
            if (r3 <= r2) goto L34
            goto L3d
        L34:
            int r1 = r1 * 10
            int r3 = r3 + (-48)
            int r1 = r1 + r3
            r2 = 1
        L3a:
            int r6 = r6 + 1
            goto Lc
        L3d:
            return r5
        L3e:
            if (r2 == 0) goto L4a
            java.lang.String r6 = m7940oOOoooOOoo(r1)
            if (r6 != 0) goto L47
            return r5
        L47:
            r0.add(r6)
        L4a:
            boolean r6 = r0.isEmpty()
            if (r6 == 0) goto L51
            return r5
        L51:
            int r6 = r0.size()
            java.lang.String[] r6 = new java.lang.String[r6]
            java.lang.Object[] r6 = r0.toArray(r6)
            java.lang.String[] r6 = (java.lang.String[]) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.AbstractC4675O0oOoO0oOo.m7941oOoOoOoO(int, int):java.lang.String[]");
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String[] m7942oOooOoOooO(String str) {
        if (f9354oOOoooOOoo) {
            return m7939O0Oo0O0Oo0(str);
        }
        if (!f9352O0OOoO0OOo) {
            return null;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f9353O0Oo0O0Oo0;
        reentrantReadWriteLock.readLock().lock();
        try {
            String[] strArrM7939O0Oo0O0Oo0 = m7939O0Oo0O0Oo0(str);
            reentrantReadWriteLock.readLock().unlock();
            return strArrM7939O0Oo0O0Oo0;
        } catch (Throwable th) {
            f9353O0Oo0O0Oo0.readLock().unlock();
            throw th;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String[] m7943oOooooOooo(String str, O0O0oO0O0o o0O0oO0O0o) {
        boolean z = SoLoader.f9384oOooOoOooO;
        if (z) {
            Api18TraceUtils.m7900oOooOoOooO("soloader.NativeDeps.getDependencies[", str, "]");
        }
        try {
            try {
                String[] strArrM7942oOooOoOooO = m7942oOooOoOooO(str);
                if (strArrM7942oOooOoOooO != null) {
                    if (z) {
                        Api18TraceUtils.m7901oOooooOooo();
                    }
                    return strArrM7942oOooOoOooO;
                }
                String[] strArrM7933oOooOoOooO = AbstractC4674O0oOOO0oOO.m7933oOooOoOooO(o0O0oO0O0o);
                if (z) {
                    Api18TraceUtils.m7901oOooooOooo();
                }
                return strArrM7933oOooOoOooO;
            } catch (AbstractC4674O0oOOO0oOO.oOooOoOooO e) {
                throw AbstractC4679Oo0OoOo0Oo.m7951oOooooOooo(str, e);
            }
        } catch (Throwable th) {
            if (SoLoader.f9384oOooOoOooO) {
                Api18TraceUtils.m7901oOooooOooo();
            }
            throw th;
        }
    }
}
