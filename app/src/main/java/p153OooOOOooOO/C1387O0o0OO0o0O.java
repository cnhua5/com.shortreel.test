package p153OooOOOooOO;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import p185o00Oo00O.O0O0oO0O0o;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: OooOOɲOooOOҍɲ.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C1387O0o0OO0o0O {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O0O0oO0O0o f4451oOooOoOooO;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final FilenameFilter f4449oOOoooOOoo = new FilenameFilter() { // from class: OooOOɲOooOOҍɲ.O0OooūO0Oooېū
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("aqs.");
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final Comparator f4448O000oO000o = new Comparator() { // from class: OooOOɲOooOOҍɲ.O0o00ŬO0o00̹Ŭ
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    };

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String f4452oOooooOooo = null;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String f4450oOoOoOoO = null;

    public C1387O0o0OO0o0O(O0O0oO0O0o o0O0oO0O0o) {
        this.f4451oOooOoOooO = o0O0oO0O0o;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static String m3762O000oO000o(O0O0oO0O0o o0O0oO0O0o, String str) {
        List listM16338O0ooO0oo = o0O0oO0O0o.m16338O0ooO0oo(str, f4449oOOoooOOoo);
        if (!listM16338O0ooO0oo.isEmpty()) {
            return ((File) Collections.min(listM16338O0ooO0oo, f4448O000oO000o)).getName().substring(4);
        }
        O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Unable to read App Quality Sessions session id.");
        return null;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m3763oOOoooOOoo(O0O0oO0O0o o0O0oO0O0o, String str, String str2) throws IOException {
        if (str == null || str2 == null) {
            return;
        }
        try {
            o0O0oO0O0o.m16337O0oo0O0oo0(str, "aqs." + str2).createNewFile();
        } catch (IOException e) {
            O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Failed to persist App Quality Sessions session id.", e);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public synchronized void m3766O00ooO00oo(String str) {
        if (!Objects.equals(this.f4450oOoOoOoO, str)) {
            m3763oOOoooOOoo(this.f4451oOooOoOooO, this.f4452oOooooOooo, str);
            this.f4450oOoOoOoO = str;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public synchronized void m3767O0O0oO0O0o(String str) {
        if (!Objects.equals(this.f4452oOooooOooo, str)) {
            m3763oOOoooOOoo(this.f4451oOooOoOooO, str, this.f4450oOoOoOoO);
            this.f4452oOooooOooo = str;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized String m3768oOoOoOoO(String str) {
        if (Objects.equals(this.f4452oOooooOooo, str)) {
            return this.f4450oOoOoOoO;
        }
        return m3762O000oO000o(this.f4451oOooOoOooO, str);
    }
}
