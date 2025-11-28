package p215o0o0Oo0o0O;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: o0o0Oƾo0o0Oĉƾ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6393oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Logger f17346oOooOoOooO = Logger.getLogger(AbstractC6393oOooooOooo.class.getName());

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m17039oOooOoOooO(Closeable closeable, boolean z) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            if (!z) {
                throw e;
            }
            f17346oOooOoOooO.log(Level.WARNING, "IOException thrown while closing Closeable.", (Throwable) e);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m17040oOooooOooo(InputStream inputStream) {
        try {
            m17039oOooOoOooO(inputStream, true);
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
