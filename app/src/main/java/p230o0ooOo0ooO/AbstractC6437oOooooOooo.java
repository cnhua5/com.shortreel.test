package p230o0ooOo0ooO;

import java.io.IOException;
import java.io.InputStream;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

/* renamed from: o0ooOǇo0ooO݁Ǉ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6437oOooooOooo {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static long m17361oOooOoOooO(InputStream inputStream, long j) throws IOException {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(inputStream);
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(j >= 0));
        long j2 = j;
        while (j2 > 0) {
            long jSkip = inputStream.skip(j2);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    return j - j2;
                }
                jSkip = 1;
            }
            j2 -= jSkip;
        }
        return j;
    }
}
