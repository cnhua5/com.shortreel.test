package p153OooOOOooOO;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* renamed from: OooOOɲOooOOҍɲ.Oooo0ƜOooo0भƜ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC1407Oooo0Oooo0 {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m3930oOooOoOooO(InputStream inputStream, File file) throws Throwable {
        if (inputStream == null) {
            return;
        }
        byte[] bArr = new byte[8192];
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i = inputStream.read(bArr);
                    if (i <= 0) {
                        gZIPOutputStream2.finish();
                        O0Oo0O0Oo0.m3734O0O0oO0O0o(gZIPOutputStream2);
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, i);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    O0Oo0O0Oo0.m3734O0O0oO0O0o(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m3931oOooooOooo(File file, List list) throws IOException {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1406OooOoOooOo interfaceC1406OooOoOooOo = (InterfaceC1406OooOoOooOo) it.next();
            InputStream stream = null;
            try {
                stream = interfaceC1406OooOoOooOo.getStream();
                if (stream != null) {
                    m3930oOooOoOooO(stream, new File(file, interfaceC1406OooOoOooOo.mo3724oOooOoOooO()));
                }
            } catch (IOException unused) {
            } catch (Throwable th) {
                O0Oo0O0Oo0.m3734O0O0oO0O0o(null);
                throw th;
            }
            O0Oo0O0Oo0.m3734O0O0oO0O0o(stream);
        }
    }
}
