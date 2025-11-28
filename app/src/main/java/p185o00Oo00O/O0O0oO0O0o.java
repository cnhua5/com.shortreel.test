package p185o00Oo00O;

import android.content.Context;
import com.google.firebase.crashlytics.internal.ProcessDetailsProvider;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p153OooOOOooOO.O0Oo0O0Oo0;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: o00Oɽo00Oѳɽ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes5.dex */
public class O0O0oO0O0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final File f16392O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final File f16393O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final File f16394O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final File f16395oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final File f16396oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f16397oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final File f16398oOooooOooo;

    public O0O0oO0O0o(Context context) {
        String str;
        String strMo19512oOOoooOOoo = ProcessDetailsProvider.f12693oOooOoOooO.m11354O000oO000o(context).mo19512oOOoooOOoo();
        this.f16397oOooOoOooO = strMo19512oOOoooOOoo;
        File filesDir = context.getFilesDir();
        this.f16398oOooooOooo = filesDir;
        if (m16339Oo0OOOo0OO()) {
            str = ".crashlytics.v3" + File.separator + m16323Oo00oOo00o(strMo19512oOOoooOOoo);
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File fileM16319O0oooO0ooo = m16319O0oooO0ooo(new File(filesDir, str));
        this.f16396oOoOoOoO = fileM16319O0oooO0ooo;
        this.f16395oOOoooOOoo = m16319O0oooO0ooo(new File(fileM16319O0oooO0ooo, "open-sessions"));
        this.f16392O000oO000o = m16319O0oooO0ooo(new File(fileM16319O0oooO0ooo, "reports"));
        this.f16393O00ooO00oo = m16319O0oooO0ooo(new File(fileM16319O0oooO0ooo, "priority-reports"));
        this.f16394O0O0oO0O0o = m16319O0oooO0ooo(new File(fileM16319O0oooO0ooo, "native-reports"));
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static synchronized File m16319O0oooO0ooo(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                O00ooO00oo.m18593O00ooO00oo().m18601oOOoooOOoo("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static File m16320OOOoOOOo(File file) {
        file.mkdirs();
        return file;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static boolean m16321OOo0OOo0(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                m16321OOo0OOo0(file2);
            }
        }
        return file.delete();
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static List m16322OOoOOOoO(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static String m16323Oo00oOo00o(String str) {
        return str.length() > 40 ? O0Oo0O0Oo0.m3754Oo0oOOo0oO(str) : str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean m16325O000oO000o(String str) {
        return m16321OOo0OOo0(new File(this.f16395oOOoooOOoo, str));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public List m16326O00ooO00oo() {
        return m16322OOoOOOoO(this.f16395oOOoooOOoo.list());
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public File m16327O0O0oO0O0o(String str) {
        return new File(this.f16396oOoOoOoO, str);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public List m16328O0OOoO0OOo(FilenameFilter filenameFilter) {
        return m16322OOoOOOoO(this.f16396oOoOoOoO.listFiles(filenameFilter));
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public File m16329O0Oo0O0Oo0(String str) {
        return new File(this.f16394O0O0oO0O0o, str);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public List m16330O0OooO0Ooo() {
        return m16322OOoOOOoO(this.f16394O0O0oO0O0o.listFiles());
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public File m16331O0o00O0o00(String str) {
        return m16320OOOoOOOo(new File(m16336O0oOoO0oOo(str), "native"));
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public File m16332O0o0OO0o0O(String str) {
        return new File(this.f16393O00ooO00oo, str);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public List m16333O0o0oO0o0o() {
        return m16322OOoOOOoO(this.f16393O00ooO00oo.listFiles());
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public File m16334O0oO0O0oO0(String str) {
        return new File(this.f16392O000oO000o, str);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public List m16335O0oOOO0oOO() {
        return m16322OOoOOOoO(this.f16392O000oO000o.listFiles());
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final File m16336O0oOoO0oOo(String str) {
        return m16320OOOoOOOo(new File(this.f16395oOOoooOOoo, str));
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public File m16337O0oo0O0oo0(String str, String str2) {
        return new File(m16336O0oOoO0oOo(str), str2);
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public List m16338O0ooO0oo(String str, FilenameFilter filenameFilter) {
        return m16322OOoOOOoO(m16336O0oOoO0oOo(str).listFiles(filenameFilter));
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final boolean m16339Oo0OOOo0OO() {
        return !this.f16397oOooOoOooO.isEmpty();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m16340oOOoooOOoo() {
        m16342oOooooOooo(".com.google.firebase.crashlytics");
        m16342oOooooOooo(".com.google.firebase.crashlytics-ndk");
        if (m16339Oo0OOOo0OO()) {
            m16342oOooooOooo(".com.google.firebase.crashlytics.files.v1");
            m16341oOoOoOoO(".com.google.firebase.crashlytics.files.v2" + File.pathSeparator);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m16341oOoOoOoO(final String str) {
        String[] list;
        if (!this.f16398oOooooOooo.exists() || (list = this.f16398oOooooOooo.list(new FilenameFilter() { // from class: o00Oɽo00Oѳɽ.O00ooťO00ooӂť
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith(str);
            }
        })) == null) {
            return;
        }
        for (String str2 : list) {
            m16342oOooooOooo(str2);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m16342oOooooOooo(String str) {
        File file = new File(this.f16398oOooooOooo, str);
        if (file.exists() && m16321OOo0OOo0(file)) {
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }
}
