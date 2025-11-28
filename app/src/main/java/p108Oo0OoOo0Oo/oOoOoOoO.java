package p108Oo0OoOo0Oo;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* renamed from: Oo0OoƃOo0Oo෦ƃ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Charset f2796oOooOoOooO = Charset.forName("US-ASCII");

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Charset f2797oOooooOooo = Charset.forName("UTF-8");

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m2221oOooOoOooO(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m2222oOooooOooo(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: " + file);
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m2222oOooooOooo(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: " + file2);
            }
        }
    }
}
