package com.facebook.soloader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.StrictMode;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p290oo00Ooo00O.oOoOoOoO;
import p292oo00ooo00o.O00ooO00oo;
import p292oo00ooo00o.O0O0oO0O0o;
import p292oo00ooo00o.oOOoooOOoo;

/* loaded from: classes4.dex */
public class SoLoader {

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static int f9380O0o0OO0o0O;

    /* renamed from: oOoooĚoOoooюĚ */
    public static InterfaceC4677O0oooO0ooo f9385oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final ReentrantReadWriteLock f9383oOoOoOoO = new ReentrantReadWriteLock();

    /* renamed from: oOOooşoOOooವş */
    public static Context f9382oOOoooOOoo = null;

    /* renamed from: O000oŠO000o͗Š */
    public static volatile Oo0o0Oo0o0[] f9373O000oO000o = null;

    /* renamed from: O00ooťO00ooӂť */
    public static final AtomicInteger f9374O00ooO00oo = new AtomicInteger(0);

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static O0O0oO0O0o f9375O0O0oO0O0o = null;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final HashSet f9376O0OOoO0OOo = new HashSet();

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final Map f9377O0Oo0O0Oo0 = new HashMap();

    /* renamed from: O0OooūO0Oooېū */
    public static final Set f9378O0OooO0Ooo = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static boolean f9379O0o00O0o00 = true;

    /* renamed from: O0o0oůO0o0oͻů */
    public static int f9381O0o0oO0o0o = 0;

    /* renamed from: oOooOęoOooOၑę */
    public static final boolean f9384oOooOoOooO = true;

    /* renamed from: com.facebook.soloader.SoLoader$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends UnsatisfiedLinkError {
        public oOooOoOooO(Throwable th, String str) {
            super("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil.m7997O0OooO0Ooo()) + " error: " + str);
            initCause(th);
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static void m7969O000oO000o(ArrayList arrayList) {
        String str = SysUtil.m7998O0o00O0o00() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String str2 = System.getenv("LD_LIBRARY_PATH");
        if (str2 != null && !str2.equals("")) {
            str = str2 + ":" + str;
        }
        for (String str3 : new HashSet(Arrays.asList(str.split(":")))) {
            AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "adding system library source: " + str3);
            arrayList.add(new O000oO000o(new File(str3), 2));
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public static void m7970O00ooO00oo(Context context, ArrayList arrayList) {
        C4680Oo0oOOo0oO c4680Oo0oOOo0oO = new C4680Oo0oOOo0oO();
        AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "adding systemLoadWrapper source: " + c4680Oo0oOOo0oO);
        arrayList.add(0, c4680Oo0oOOo0oO);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static void m7971O0O0oO0O0o() {
        if (!m7981O0oo0O0oo0()) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static void m7972O0OOoO0OOo(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        ReentrantReadWriteLock reentrantReadWriteLock = f9383oOoOoOoO;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (f9373O000oO000o == null) {
                AbstractC4672O0o0oO0o0o.m7923oOooooOooo("SoLoader", "Could not load: " + str + " because SoLoader is not initialized");
                throw new UnsatisfiedLinkError("SoLoader not initialized, couldn't find DSO to load: " + str);
            }
            reentrantReadWriteLock.readLock().unlock();
            if (threadPolicy == null) {
                threadPolicy = StrictMode.allowThreadDiskReads();
                z = true;
            } else {
                z = false;
            }
            if (f9384oOooOoOooO) {
                Api18TraceUtils.m7900oOooOoOooO("SoLoader.loadLibrary[", str, "]");
            }
            try {
                reentrantReadWriteLock.readLock().lock();
                try {
                    try {
                        for (Oo0o0Oo0o0 oo0o0Oo0o0 : f9373O000oO000o) {
                            if (oo0o0Oo0o0.mo7904oOOoooOOoo(str, i, threadPolicy) != 0) {
                                if (z) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                        throw Oo00oOo00o.m7948oOooooOooo(str, f9382oOOoooOOoo, f9373O000oO000o);
                    } finally {
                    }
                } catch (IOException e) {
                    Oo0OOOo0OO oo0OOOo0OO = new Oo0OOOo0OO(str, e.toString());
                    oo0OOOo0OO.initCause(e);
                    throw oo0OOOo0OO;
                }
            } finally {
                if (f9384oOooOoOooO) {
                    Api18TraceUtils.m7901oOooooOooo();
                }
                if (z) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
            }
        } finally {
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static int m7973O0Oo0O0Oo0(Context context) {
        int i = f9381O0o0oO0o0o;
        if (i != 0) {
            return i;
        }
        if (context == null) {
            AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "context is null, fallback to THIRD_PARTY_APP appType");
            return 1;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i2 = applicationInfo.flags;
        int i3 = (i2 & 1) != 0 ? (i2 & 128) != 0 ? 3 : 2 : 1;
        AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "ApplicationInfo.flags is: " + applicationInfo.flags + " appType is: " + i3);
        return i3;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static int m7974O0OooO0Ooo() {
        int i = f9381O0o0oO0o0o;
        if (i == 1) {
            return 0;
        }
        if (i == 2 || i == 3) {
            return 1;
        }
        throw new RuntimeException("Unsupported app type, we should not reach here");
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static synchronized O00ooO00oo m7975O0o00O0o00() {
        O0O0oO0O0o o0O0oO0O0o;
        o0O0oO0O0o = f9375O0O0oO0O0o;
        return o0O0oO0O0o == null ? null : o0O0oO0O0o.get();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static void m7976O0o0OO0o0O(Context context, int i, InterfaceC4677O0oooO0ooo interfaceC4677O0oooO0ooo) {
        if (m7981O0oo0O0oo0()) {
            AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SoLoader", "SoLoader already initialized");
            return;
        }
        AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SoLoader", "Initializing SoLoader: " + i);
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            boolean zM7978O0oO0O0oO0 = m7978O0oO0O0oO0(context);
            f9379O0o00O0o00 = zM7978O0oO0O0oO0;
            if (zM7978O0oO0O0oO0) {
                int iM7973O0Oo0O0Oo0 = m7973O0Oo0O0Oo0(context);
                f9381O0o0oO0o0o = iM7973O0Oo0O0Oo0;
                if ((i & 128) == 0 && SysUtil.m7999O0o0OO0o0O(context, iM7973O0Oo0O0Oo0)) {
                    i |= 8;
                }
                m7979O0oOOO0oOO(context, interfaceC4677O0oooO0ooo);
                m7980O0oOoO0oOo(context, i);
                AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("SoLoader", "Init SoLoader delegate");
                p290oo00Ooo00O.oOooOoOooO.m18538oOooooOooo(new C4676O0oo0O0oo0());
            } else {
                m7977O0o0oO0o0o();
                AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("SoLoader", "Init System Loader delegate");
                p290oo00Ooo00O.oOooOoOooO.m18538oOooooOooo(new oOoOoOoO());
            }
            AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SoLoader", "SoLoader initialized: " + i);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            throw th;
        }
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static void m7977O0o0oO0o0o() {
        if (f9373O000oO000o != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f9383oOoOoOoO;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (f9373O000oO000o == null) {
                f9373O000oO000o = new Oo0o0Oo0o0[0];
            }
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            f9383oOoOoOoO.writeLock().unlock();
            throw th;
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static boolean m7978O0oO0O0oO0(Context context) {
        String packageName;
        Bundle bundle = null;
        try {
            packageName = context.getPackageName();
            try {
                bundle = context.getPackageManager().getApplicationInfo(packageName, 128).metaData;
            } catch (Exception e) {
                e = e;
                AbstractC4672O0o0oO0o0o.m7919O0OOoO0OOo("SoLoader", "Unexpected issue with package manager (" + packageName + ")", e);
                return bundle == null ? true : true;
            }
        } catch (Exception e2) {
            e = e2;
            packageName = null;
        }
        if (bundle == null && !bundle.getBoolean("com.facebook.soloader.enabled", true)) {
            return false;
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static synchronized void m7979O0oOOO0oOO(Context context, InterfaceC4677O0oooO0ooo interfaceC4677O0oooO0ooo) {
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SoLoader", "context.getApplicationContext returned null, holding reference to original context.ApplicationSoSource fallbacks to: " + context.getApplicationInfo().nativeLibraryDir);
                } else {
                    context = applicationContext;
                }
                f9382oOOoooOOoo = context;
                f9375O0O0oO0O0o = new oOOoooOOoo(context);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC4677O0oooO0ooo != null || f9385oOooooOooo == null) {
            if (interfaceC4677O0oooO0ooo != null) {
                f9385oOooooOooo = interfaceC4677O0oooO0ooo;
            } else {
                f9385oOooooOooo = new OOOoOOOo();
            }
        }
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static void m7980O0oOoO0oOo(Context context, int i) {
        ReentrantReadWriteLock.WriteLock writeLock;
        if (f9373O000oO000o != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f9383oOoOoOoO;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (f9373O000oO000o != null) {
                writeLock = reentrantReadWriteLock.writeLock();
            } else {
                f9380O0o0OO0o0O = i;
                ArrayList arrayList = new ArrayList();
                if ((i & 512) != 0) {
                    m7970O00ooO00oo(context, arrayList);
                } else {
                    m7969O000oO000o(arrayList);
                    if (context != null) {
                        if ((i & 1) != 0) {
                            m7990oOooOoOooO(arrayList, m7974O0OooO0Ooo());
                            AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "Adding exo package source: lib-main");
                            arrayList.add(0, new C4668O0OooO0Ooo(context, "lib-main"));
                        } else {
                            if (SysUtil.m7999O0o0OO0o0O(context, f9381O0o0oO0o0o)) {
                                m7988oOOoooOOoo(context, arrayList);
                            }
                            m7990oOooOoOooO(arrayList, m7974O0OooO0Ooo());
                            m7991oOooooOooo(context, arrayList, 1);
                        }
                    }
                }
                Oo0o0Oo0o0[] oo0o0Oo0o0Arr = (Oo0o0Oo0o0[]) arrayList.toArray(new Oo0o0Oo0o0[arrayList.size()]);
                int iM7987Oo00oOo00o = m7987Oo00oOo00o();
                int length = oo0o0Oo0o0Arr.length;
                while (true) {
                    int i2 = length - 1;
                    if (length <= 0) {
                        break;
                    }
                    AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "Preparing SO source: " + oo0o0Oo0o0Arr[i2]);
                    boolean z = f9384oOooOoOooO;
                    if (z) {
                        Api18TraceUtils.m7900oOooOoOooO("SoLoader", "_", oo0o0Oo0o0Arr[i2].getClass().getSimpleName());
                    }
                    oo0o0Oo0o0Arr[i2].mo7952O000oO000o(iM7987Oo00oOo00o);
                    if (z) {
                        Api18TraceUtils.m7901oOooooOooo();
                    }
                    length = i2;
                }
                f9373O000oO000o = oo0o0Oo0o0Arr;
                f9374O00ooO00oo.getAndIncrement();
                AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "init finish: " + f9373O000oO000o.length + " SO sources prepared");
                writeLock = f9383oOoOoOoO.writeLock();
            }
            writeLock.unlock();
        } catch (Throwable th) {
            f9383oOoOoOoO.writeLock().unlock();
            throw th;
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static boolean m7981O0oo0O0oo0() {
        if (f9373O000oO000o != null) {
            return true;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f9383oOoOoOoO;
        reentrantReadWriteLock.readLock().lock();
        try {
            boolean z = f9373O000oO000o != null;
            reentrantReadWriteLock.readLock().unlock();
            return z;
        } catch (Throwable th) {
            f9383oOoOoOoO.readLock().unlock();
            throw th;
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static boolean m7982O0oooO0ooo(String str, int i) {
        Boolean boolM7986OOoOOOoO = m7986OOoOOOoO(str);
        if (boolM7986OOoOOOoO != null) {
            return boolM7986OOoOOOoO.booleanValue();
        }
        if (!f9379O0o00O0o00) {
            return p290oo00Ooo00O.oOooOoOooO.m18535oOOoooOOoo(str);
        }
        if (f9381O0o0oO0o0o != 2) {
        }
        String strM7925oOooooOooo = AbstractC4673O0oO0O0oO0.m7925oOooooOooo(str);
        return m7984OOOoOOOo(System.mapLibraryName(strM7925oOooooOooo != null ? strM7925oOooooOooo : str), str, strM7925oOooooOooo, i, null);
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static void m7983O0ooO0oo(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        m7985OOo0OOo0(str, null, null, i | 1, threadPolicy);
    }

    /* renamed from: OOOoźOOOoօź */
    public static boolean m7984OOOoOOOo(String str, String str2, String str3, int i, StrictMode.ThreadPolicy threadPolicy) {
        O00ooO00oo o00ooO00ooM7975O0o00O0o00 = null;
        while (true) {
            try {
                return m7985OOo0OOo0(str, str2, str3, i, threadPolicy);
            } catch (UnsatisfiedLinkError e) {
                AbstractC4672O0o0oO0o0o.m7919O0OOoO0OOo("SoLoader", "Starting recovery for " + str, e);
                f9383oOoOoOoO.writeLock().lock();
                if (o00ooO00ooM7975O0o00O0o00 == null) {
                    try {
                        try {
                            o00ooO00ooM7975O0o00O0o00 = m7975O0o00O0o00();
                        } catch (NoBaseApkException e2) {
                            AbstractC4672O0o0oO0o0o.m7921oOoOoOoO("SoLoader", "Base APK not found during recovery", e2);
                            throw e2;
                        } catch (Exception e3) {
                            AbstractC4672O0o0oO0o0o.m7921oOoOoOoO("SoLoader", "Got an exception during recovery, will throw the initial error instead", e3);
                            throw e;
                        }
                    } finally {
                        f9383oOoOoOoO.writeLock().unlock();
                    }
                }
                if (o00ooO00ooM7975O0o00O0o00 == null || !o00ooO00ooM7975O0o00O0o00.mo18549oOooOoOooO(e, f9373O000oO000o)) {
                    f9383oOoOoOoO.writeLock().unlock();
                    AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SoLoader", "Failed to recover");
                    throw e;
                }
                f9374O00ooO00oo.getAndIncrement();
                AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SoLoader", "Attempting to load library again");
            }
        }
        f9383oOoOoOoO.writeLock().unlock();
        AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SoLoader", "Failed to recover");
        throw e;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x00c3 A[Catch: all -> 0x005e, PHI: r3
  0x00c3: PHI (r3v3 boolean) = (r3v2 boolean), (r3v4 boolean), (r3v4 boolean) binds: [B:132:0x0047, B:148:0x0065, B:154:0x009d] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {, blocks: (B:134:0x004b, B:139:0x0055, B:149:0x0067, B:150:0x0080, B:151:0x0098, B:157:0x00a0, B:159:0x00a2, B:161:0x00a8, B:163:0x00b0, B:164:0x00bf, B:165:0x00c0, B:167:0x00c2, B:168:0x00c3, B:170:0x00c7, B:172:0x00cd, B:177:0x00da, B:179:0x00de, B:182:0x010d, B:189:0x0138, B:191:0x013c, B:192:0x013f, B:193:0x0140, B:180:0x00e5, B:187:0x0114, B:188:0x0137, B:135:0x004c, B:138:0x0054, B:147:0x0064, B:152:0x0099, B:153:0x009c), top: B:213:0x004b, outer: #5, inners: #1, #2, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00c7 A[Catch: all -> 0x005e, TryCatch #7 {, blocks: (B:134:0x004b, B:139:0x0055, B:149:0x0067, B:150:0x0080, B:151:0x0098, B:157:0x00a0, B:159:0x00a2, B:161:0x00a8, B:163:0x00b0, B:164:0x00bf, B:165:0x00c0, B:167:0x00c2, B:168:0x00c3, B:170:0x00c7, B:172:0x00cd, B:177:0x00da, B:179:0x00de, B:182:0x010d, B:189:0x0138, B:191:0x013c, B:192:0x013f, B:193:0x0140, B:180:0x00e5, B:187:0x0114, B:188:0x0137, B:135:0x004c, B:138:0x0054, B:147:0x0064, B:152:0x0099, B:153:0x009c), top: B:213:0x004b, outer: #5, inners: #1, #2, #3, #6 }] */
    /* renamed from: OOo0ŻOOo0૭Ż */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m7985OOo0OOo0(java.lang.String r9, java.lang.String r10, java.lang.String r11, int r12, android.os.StrictMode.ThreadPolicy r13) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.m7985OOo0OOo0(java.lang.String, java.lang.String, java.lang.String, int, android.os.StrictMode$ThreadPolicy):boolean");
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public static Boolean m7986OOoOOOoO(String str) {
        Boolean boolValueOf;
        if (f9373O000oO000o != null) {
            return null;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f9383oOoOoOoO;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (f9373O000oO000o == null) {
                if (!"http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                    synchronized (SoLoader.class) {
                        try {
                            boolean zContains = f9376O0OOoO0OOo.contains(str);
                            boolean z = !zContains;
                            if (!zContains) {
                                System.loadLibrary(str);
                            }
                            boolValueOf = Boolean.valueOf(z);
                        } finally {
                        }
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    return boolValueOf;
                }
                m7971O0O0oO0O0o();
            }
            reentrantReadWriteLock.readLock().unlock();
            return null;
        } catch (Throwable th) {
            f9383oOoOoOoO.readLock().unlock();
            throw th;
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public static int m7987Oo00oOo00o() {
        ReentrantReadWriteLock reentrantReadWriteLock = f9383oOoOoOoO;
        reentrantReadWriteLock.writeLock().lock();
        try {
            int i = f9380O0o0OO0o0O;
            int i2 = (i & 2) != 0 ? 1 : 0;
            if ((i & 256) != 0) {
                i2 |= 4;
            }
            reentrantReadWriteLock.writeLock().unlock();
            return i2;
        } catch (Throwable th) {
            f9383oOoOoOoO.writeLock().unlock();
            throw th;
        }
    }

    public static void init(Context context, int i) throws IOException {
        m7976O0o0OO0o0O(context, i, null);
    }

    /* renamed from: oOOooşoOOooವş */
    public static void m7988oOOoooOOoo(Context context, ArrayList arrayList) {
        oOOoooOOoo oooooooooo = new oOOoooOOoo(context);
        AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "validating/adding directApk source: " + oooooooooo.toString());
        if (oooooooooo.m8016O0oO0O0oO0()) {
            arrayList.add(0, oooooooooo);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static void m7989oOoOoOoO(Context context, int i, ArrayList arrayList) {
        if (context.getApplicationInfo().splitSourceDirs != null) {
            AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "adding backup sources from split apks");
            String[] strArr = context.getApplicationInfo().splitSourceDirs;
            int length = strArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                File file = new File(strArr[i2]);
                StringBuilder sb = new StringBuilder();
                sb.append("lib-");
                int i4 = i3 + 1;
                sb.append(i3);
                C4684oOoOoOoO c4684oOoOoOoO = new C4684oOoOoOoO(context, file, sb.toString(), i);
                AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "adding backup source: " + c4684oOoOoOoO.toString());
                if (c4684oOoOoOoO.m8020OOoOOOoO()) {
                    arrayList.add(c4684oOoOoOoO);
                }
                i2++;
                i3 = i4;
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static void m7990oOooOoOooO(ArrayList arrayList, int i) {
        C4685oOooOoOooO c4685oOooOoOooO = new C4685oOooOoOooO(f9382oOOoooOOoo, i);
        AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "Adding application source: " + c4685oOooOoOooO.toString());
        arrayList.add(0, c4685oOooOoOooO);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static void m7991oOooooOooo(Context context, ArrayList arrayList, int i) {
        if ((f9380O0o0OO0o0O & 8) != 0) {
            File fileM7955O0oO0O0oO0 = AbstractC4681OoO0OoO0.m7955O0oO0O0oO0(context, "lib-main");
            try {
                if (fileM7955O0oO0O0oO0.exists()) {
                    SysUtil.m8003oOoOoOoO(fileM7955O0oO0O0oO0);
                    return;
                }
                return;
            } catch (Throwable th) {
                AbstractC4672O0o0oO0o0o.m7919O0OOoO0OOo("SoLoader", "Failed to delete " + fileM7955O0oO0O0oO0.getCanonicalPath(), th);
                return;
            }
        }
        File file = new File(context.getApplicationInfo().sourceDir);
        ArrayList arrayList2 = new ArrayList();
        C4684oOoOoOoO c4684oOoOoOoO = new C4684oOoOoOoO(context, file, "lib-main", i);
        arrayList2.add(c4684oOoOoOoO);
        AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "adding backup source from : " + c4684oOoOoOoO.toString());
        m7989oOoOoOoO(context, i, arrayList2);
        arrayList.addAll(0, arrayList2);
    }
}
