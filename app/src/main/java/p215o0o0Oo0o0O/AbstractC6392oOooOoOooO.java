package p215o0o0Oo0o0O;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: o0o0Oƾo0o0Oĉƾ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6392oOooOoOooO {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m17038oOooOoOooO(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(inputStream);
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(bArr);
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("len is negative");
        }
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i + i3, i2 - i3);
            if (i4 == -1) {
                break;
            }
            i3 += i4;
        }
        return i3;
    }
}
