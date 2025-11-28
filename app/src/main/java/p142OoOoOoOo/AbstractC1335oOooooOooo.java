package p142OoOoOoOo;

import android.content.Context;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.UByte;

/* renamed from: OoOo̮OoOoԐ̮.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC1335oOooooOooo {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m3526oOooOoOooO(String str) throws NoSuchAlgorithmException {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("String to encript cannot be null or zero length");
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            for (int i = 0; i < bArrDigest.length; i++) {
                byte b = bArrDigest[i];
                if ((b & UByte.MAX_VALUE) < 16) {
                    stringBuffer.append("0" + Integer.toHexString(bArrDigest[i] & UByte.MAX_VALUE));
                } else {
                    stringBuffer.append(Integer.toHexString(b & UByte.MAX_VALUE));
                }
            }
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream] */
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static byte[] m3527oOooooOooo(Context context, int i) throws Throwable {
        InputStream inputStreamOpenRawResource;
        ?? r0 = 0;
        if (context != null) {
            try {
                if (i != 0) {
                    try {
                        inputStreamOpenRawResource = context.getResources().openRawResource(i);
                    } catch (Exception e) {
                        e = e;
                        inputStreamOpenRawResource = null;
                    } catch (Throwable th) {
                        th = th;
                        if (r0 != 0) {
                            try {
                                r0.close();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                    try {
                        byte[] bArr = new byte[inputStreamOpenRawResource.available()];
                        inputStreamOpenRawResource.read(bArr);
                        try {
                            inputStreamOpenRawResource.close();
                            return bArr;
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            return bArr;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        e.printStackTrace();
                        if (inputStreamOpenRawResource != null) {
                            try {
                                inputStreamOpenRawResource.close();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                        }
                        return null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = context;
            }
        }
        return null;
    }
}
