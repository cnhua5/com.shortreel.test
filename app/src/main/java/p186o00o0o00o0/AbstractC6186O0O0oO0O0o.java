package p186o00o0o00o0;

import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import kotlin.UByte;

/* renamed from: o00o0Ʃo00o0శƩ.O0O0oȘO0O0oಌȘ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6186O0O0oO0O0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final char[] f16412oOooOoOooO = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m16349oOoOoOoO(byte[] bArr) {
        if (bArr == null) {
            LoggerImpl.global().warn(Collections.singletonList("DigestUtils"), "bytes is null", new Object[0]);
            return null;
        }
        int length = bArr.length;
        if (length > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i = length * 2;
        char[] cArr = new char[i];
        int i2 = 0;
        for (byte b : bArr) {
            int i3 = b & UByte.MAX_VALUE;
            int i4 = i2 + 1;
            char[] cArr2 = f16412oOooOoOooO;
            cArr[i2] = cArr2[i3 >> 4];
            i2 += 2;
            cArr[i4] = cArr2[b & 15];
        }
        return new String(cArr, 0, i);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m16350oOooOoOooO(String str) throws NoSuchAlgorithmException {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return m16349oOoOoOoO(messageDigest.digest());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m16351oOooooOooo(byte[] bArr) throws NoSuchAlgorithmException {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(bArr);
                    return m16349oOoOoOoO(messageDigest.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
