package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.facebook.soloader.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOOoooOOoo extends Oo0o0Oo0o0 implements O0ooO0oo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Set f9386oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map f9387oOooOoOooO = new HashMap();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map f9388oOooooOooo = new HashMap();

    public oOOoooOOoo(Context context) {
        this.f9386oOoOoOoO = m8009O0o0OO0o0O(context);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static String m8008O0OooO0Ooo(String str) {
        return str.substring(0, str.indexOf(33));
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static Set m8009O0o0OO0o0O(Context context) {
        HashSet hashSet = new HashSet();
        String strM8010O0o0oO0o0o = m8010O0o0oO0o0o(context.getApplicationInfo().sourceDir);
        if (strM8010O0o0oO0o0o != null) {
            hashSet.add(strM8010O0o0oO0o0o);
        }
        if (context.getApplicationInfo().splitSourceDirs != null) {
            for (String str : context.getApplicationInfo().splitSourceDirs) {
                String strM8010O0o0oO0o0o2 = m8010O0o0oO0o0o(str);
                if (strM8010O0o0oO0o0o2 != null) {
                    hashSet.add(strM8010O0o0oO0o0o2);
                }
            }
        }
        return hashSet;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static String m8010O0o0oO0o0o(String str) {
        String[] strArrM7997O0OooO0Ooo = SysUtil.m7997O0OooO0Ooo();
        if (str == null || str.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot compute fallback path, apk path is ");
            sb.append(str == null ? AbstractJsonLexerKt.NULL : "empty");
            AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SoLoader", sb.toString());
            return null;
        }
        if (strArrM7997O0OooO0Ooo == null || strArrM7997O0OooO0Ooo.length == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Cannot compute fallback path, supportedAbis is ");
            sb2.append(strArrM7997O0OooO0Ooo == null ? AbstractJsonLexerKt.NULL : "empty");
            AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SoLoader", sb2.toString());
            return null;
        }
        return str + "!/lib/" + strArrM7997O0OooO0Ooo[0];
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: O000oŠO000o͗Š */
    public void mo7952O000oO000o(int i) throws IOException {
        m8018O0oOoO0oOo();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m8011O00ooO00oo(String str, String str2, String str3) {
        synchronized (this.f9388oOooooOooo) {
            try {
                String str4 = str + str2;
                if (!this.f9388oOooooOooo.containsKey(str4)) {
                    this.f9388oOooooOooo.put(str4, new HashSet());
                }
                ((Set) this.f9388oOooooOooo.get(str4)).add(str3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m8012O0O0oO0O0o(String str, String str2) {
        synchronized (this.f9387oOooOoOooO) {
            try {
                if (!this.f9387oOooOoOooO.containsKey(str)) {
                    this.f9387oOooOoOooO.put(str, new HashSet());
                }
                ((Set) this.f9387oOooOoOooO.get(str)).add(str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m8013O0OOoO0OOo(String str, String str2) throws IOException {
        ZipFile zipFile = new ZipFile(m8008O0OooO0Ooo(str));
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (zipEntryNextElement != null) {
                    if (zipEntryNextElement.getName().endsWith("/" + str2)) {
                        m8014O0Oo0O0Oo0(str, zipFile, zipEntryNextElement, str2);
                    }
                }
            }
            zipFile.close();
        } catch (Throwable th) {
            try {
                zipFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m8014O0Oo0O0Oo0(String str, ZipFile zipFile, ZipEntry zipEntry, String str2) throws IOException {
        O0Oo0O0Oo0 o0Oo0O0Oo0 = new O0Oo0O0Oo0(zipFile, zipEntry);
        try {
            for (String str3 : AbstractC4675O0oOoO0oOo.m7943oOooooOooo(str2, o0Oo0O0Oo0)) {
                if (!str3.startsWith("/")) {
                    m8011O00ooO00oo(str, str2, str3);
                }
            }
            o0Oo0O0Oo0.close();
        } catch (Throwable th) {
            try {
                o0Oo0O0Oo0.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final Set m8015O0o00O0o00(String str, String str2) {
        Set set;
        synchronized (this.f9388oOooooOooo) {
            set = (Set) this.f9388oOooooOooo.get(str + str2);
        }
        return set;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean m8016O0oO0O0oO0() {
        return !this.f9386oOoOoOoO.isEmpty();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m8017O0oOOO0oOO(String str, String str2, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        Set setM8015O0o00O0o00 = m8015O0o00O0o00(str, str2);
        if (setM8015O0o00O0o00 == null) {
            m8013O0OOoO0OOo(str, str2);
            setM8015O0o00O0o00 = m8015O0o00O0o00(str, str2);
        }
        if (setM8015O0o00O0o00 != null) {
            Iterator it = setM8015O0o00O0o00.iterator();
            while (it.hasNext()) {
                SoLoader.m7983O0ooO0oo((String) it.next(), i, threadPolicy);
            }
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m8018O0oOoO0oOo() throws IOException {
        int iIndexOf;
        int i;
        String strSubstring = null;
        for (String str : this.f9386oOoOoOoO) {
            if (!TextUtils.isEmpty(str) && (iIndexOf = str.indexOf(33)) >= 0 && (i = iIndexOf + 2) < str.length()) {
                strSubstring = str.substring(i);
            }
            if (!TextUtils.isEmpty(strSubstring)) {
                ZipFile zipFile = new ZipFile(m8008O0OooO0Ooo(str));
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement != null && zipEntryNextElement.getMethod() == 0 && zipEntryNextElement.getName().startsWith(strSubstring) && zipEntryNextElement.getName().endsWith(".so")) {
                            m8012O0O0oO0O0o(str, zipEntryNextElement.getName().substring(strSubstring.length() + 1));
                        }
                    }
                    zipFile.close();
                } catch (Throwable th) {
                    try {
                        zipFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: oOOooşoOOooವş */
    public int mo7904oOOoooOOoo(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (SoLoader.f9385oOooooOooo == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        for (String str2 : this.f9386oOoOoOoO) {
            Set set = (Set) this.f9387oOooOoOooO.get(str2);
            if (TextUtils.isEmpty(str2) || set == null || !set.contains(str)) {
                AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("SoLoader", str + " not found on " + str2);
            } else {
                m8017O0oOOO0oOO(str2, str, i, threadPolicy);
                try {
                    i |= 4;
                    SoLoader.f9385oOooooOooo.mo7945oOooOoOooO(str2 + File.separator + str, i);
                    AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", str + " found on " + str2);
                    return 1;
                } catch (UnsatisfiedLinkError e) {
                    AbstractC4672O0o0oO0o0o.m7919O0OOoO0OOo("SoLoader", str + " not found on " + str2 + " flag: " + i, e);
                }
            }
        }
        return 0;
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo7905oOoOoOoO() {
        return "DirectApkSoSource";
    }

    @Override // com.facebook.soloader.O0ooO0oo
    /* renamed from: oOoooĚoOoooюĚ */
    public Oo0o0Oo0o0 mo7946oOooooOooo(Context context) {
        oOOoooOOoo oooooooooo = new oOOoooOOoo(context);
        try {
            oooooooooo.m8018O0oOoO0oOo();
            return oooooooooo;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    public String toString() {
        return mo7905oOoOoOoO() + "[root = " + this.f9386oOoOoOoO.toString() + AbstractJsonLexerKt.END_LIST;
    }
}
