package p232o0ooo0oo;

import android.util.Pair;
import androidx.exifinterface.media.ExifInterface;
import java.util.Collections;
import java.util.List;

/* renamed from: o0ooɜo0ooșɜ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final byte[] f17560oOooOoOooO = {0, 0, 0, 1};

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final String[] f17561oOooooOooo = {"", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C"};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Pair m17362O000oO000o(byte[] bArr) {
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(bArr);
        c6454Oo0oOOo0oO.m17528o00O0o00O0(9);
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        c6454Oo0oOOo0oO.m17528o00O0o00O0(20);
        return Pair.create(Integer.valueOf(c6454Oo0oOOo0oO.m17519OooOoOooOo()), Integer.valueOf(iM17514OoOooOoOoo));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean m17363O00ooO00oo(List list) {
        return list.size() == 1 && ((byte[]) list.get(0)).length == 1 && ((byte[]) list.get(0))[0] == 1;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static byte[] m17364oOOoooOOoo(byte[] bArr, int i, int i2) {
        byte[] bArr2 = f17560oOooOoOooO;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, bArr2.length, i2);
        return bArr3;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m17365oOoOoOoO(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        StringBuilder sb = new StringBuilder(AbstractC6462OooOoOooOo.m17605Oo0o0Oo0o0("hvc1.%s%d.%X.%c%d", f17561oOooooOooo[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(z ? 'H' : 'L'), Integer.valueOf(i4)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i5 = 0; i5 < length; i5++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i5])));
        }
        return sb.toString();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m17366oOooOoOooO(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static List m17367oOooooOooo(boolean z) {
        return Collections.singletonList(z ? new byte[]{1} : new byte[]{0});
    }
}
