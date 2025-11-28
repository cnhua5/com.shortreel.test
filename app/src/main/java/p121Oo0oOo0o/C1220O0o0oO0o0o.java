package p121Oo0oOo0o;

import com.thinkup.core.common.n.mo;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo0oɚOo0oϨɚ.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1220O0o0oO0o0o extends O000oO000o {

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final Pattern f3376O0OooO0Ooo = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final Pattern f3377O0o00O0o00 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final Pattern f3378O0o0OO0o0O = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public C1220O0o0oO0o0o(String str, long j, long j2, long j3, File file) {
        super(str, j, j2, j3, file);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static C1220O0o0oO0o0o m2756O000oO000o(File file, long j, long j2, O0OOoO0OOo o0OOoO0OOo) {
        String strM2717O0o00O0o00;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            file = m2761O0OooO0Ooo(file, o0OOoO0OOo);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        File file2 = file;
        Matcher matcher = f3378O0o0OO0o0O.matcher(name);
        if (!matcher.matches() || (strM2717O0o00O0o00 = o0OOoO0OOo.m2717O0o00O0o00(Integer.parseInt((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1))))) == null) {
            return null;
        }
        if (j == -1) {
            j = file2.length();
        }
        long j3 = j;
        if (j3 == 0) {
            return null;
        }
        return new C1220O0o0oO0o0o(strM2717O0o00O0o00, Long.parseLong((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(2))), j3, j2 == -9223372036854775807L ? Long.parseLong((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(3))) : j2, file2);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static C1220O0o0oO0o0o m2757O00ooO00oo(File file, long j, O0OOoO0OOo o0OOoO0OOo) {
        return m2756O000oO000o(file, j, -9223372036854775807L, o0OOoO0OOo);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static C1220O0o0oO0o0o m2758O0O0oO0O0o(String str, long j, long j2) {
        return new C1220O0o0oO0o0o(str, j, j2, -9223372036854775807L, null);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static C1220O0o0oO0o0o m2759O0OOoO0OOo(String str, long j) {
        return new C1220O0o0oO0o0o(str, j, -1L, -9223372036854775807L, null);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static File m2760O0Oo0O0Oo0(File file, int i, long j, long j2) {
        return new File(file, i + mo.on0 + j + mo.on0 + j2 + ".v3.exo");
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static File m2761O0OooO0Ooo(File file, O0OOoO0OOo o0OOoO0OOo) {
        String strM17671oOo00oOo00;
        String name = file.getName();
        Matcher matcher = f3377O0o00O0o00.matcher(name);
        if (matcher.matches()) {
            strM17671oOo00oOo00 = AbstractC6462OooOoOooOo.m17671oOo00oOo00((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1)));
        } else {
            matcher = f3376O0OooO0Ooo.matcher(name);
            strM17671oOo00oOo00 = matcher.matches() ? (String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1)) : null;
        }
        if (strM17671oOo00oOo00 == null) {
            return null;
        }
        File fileM2760O0Oo0O0Oo0 = m2760O0Oo0O0Oo0((File) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(file.getParentFile()), o0OOoO0OOo.m2713O00ooO00oo(strM17671oOo00oOo00), Long.parseLong((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(2))), Long.parseLong((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(3))));
        if (file.renameTo(fileM2760O0Oo0O0Oo0)) {
            return fileM2760O0Oo0O0Oo0;
        }
        return null;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public C1220O0o0oO0o0o m2762oOOoooOOoo(File file, long j) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f3331O0O0oO0O0o);
        return new C1220O0o0oO0o0o(this.f3334oOOoooOOoo, this.f3329O000oO000o, this.f3330O00ooO00oo, j, file);
    }
}
