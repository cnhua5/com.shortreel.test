package p043O0ooO0oo;

import android.util.Pair;
import com.kuaishou.weapon.p0.d;
import com.thinkup.core.common.n.mo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p081OOo0OOo0.O000oO000o;

/* renamed from: O0ooŵO0ooॷŵ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0O0oO0O0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O000oO000o f1125oOooOoOooO;

    public O0O0oO0O0o(O000oO000o o000oO000o) {
        this.f1125oOooOoOooO = o000oO000o;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m920oOOoooOOoo(String str, int i) throws NoSuchAlgorithmException {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            return str.substring(0, i);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m921oOooooOooo(String str, oOoOoOoO oooooooo, boolean z) throws NoSuchAlgorithmException {
        String strM938oOooooOooo = z ? oooooooo.m938oOooooOooo() : oooooooo.extension;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strM938oOooooOooo.length();
        if (strReplaceAll.length() > length) {
            strReplaceAll = m920oOOoooOOoo(strReplaceAll, length);
        }
        return "lottie_cache_" + strReplaceAll + strM938oOooooOooo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final File m922O000oO000o() {
        File cacheDir = this.f1125oOooOoOooO.getCacheDir();
        if (cacheDir.isFile()) {
            cacheDir.delete();
        }
        if (!cacheDir.exists()) {
            cacheDir.mkdirs();
        }
        return cacheDir;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m923O00ooO00oo(String str, oOoOoOoO oooooooo) throws NoSuchAlgorithmException {
        File file = new File(m922O000oO000o(), m921oOooooOooo(str, oooooooo, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        O000oO000o.m1627oOooOoOooO("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        O000oO000o.m1626oOoOoOoO("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + mo.on0);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public File m924O0O0oO0O0o(String str, InputStream inputStream, oOoOoOoO oooooooo) throws NoSuchAlgorithmException, IOException {
        File file = new File(m922O000oO000o(), m921oOooooOooo(str, oooooooo, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
            inputStream.close();
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final File m925oOoOoOoO(String str) {
        File file = new File(m922O000oO000o(), m921oOooooOooo(str, oOoOoOoO.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m922O000oO000o(), m921oOooooOooo(str, oOoOoOoO.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(m922O000oO000o(), m921oOooooOooo(str, oOoOoOoO.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Pair m926oOooOoOooO(String str) {
        try {
            File fileM925oOoOoOoO = m925oOoOoOoO(str);
            if (fileM925oOoOoOoO == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileM925oOoOoOoO);
            oOoOoOoO oooooooo = fileM925oOoOoOoO.getAbsolutePath().endsWith(".zip") ? oOoOoOoO.ZIP : fileM925oOoOoOoO.getAbsolutePath().endsWith(d.b) ? oOoOoOoO.GZIP : oOoOoOoO.JSON;
            O000oO000o.m1627oOooOoOooO("Cache hit for " + str + " at " + fileM925oOoOoOoO.getAbsolutePath());
            return new Pair(oooooooo, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }
}
