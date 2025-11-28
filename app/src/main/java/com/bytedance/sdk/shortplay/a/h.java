package com.bytedance.sdk.shortplay.a;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;

/* loaded from: classes4.dex */
public final class h {
    private static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final Random b = new SecureRandom();

    public static String a() {
        int iNextInt = b.nextInt(7) + 6;
        try {
            String strB = b(UUID.randomUUID().toString());
            return strB.length() <= iNextInt ? strB : strB.substring(0, iNextInt);
        } catch (Throwable unused) {
            return String.valueOf(iNextInt);
        }
    }

    public static String b() {
        try {
            String string = UUID.randomUUID().toString();
            return string.substring(1, 4) + string.substring(string.length() - 4);
        } catch (Throwable unused) {
            return String.valueOf(System.currentTimeMillis());
        }
    }

    public static String a(String str) {
        return b(String.format(Locale.getDefault(), "%s%s", l.b().securityKey, str)).toLowerCase().substring(0, 16);
    }

    private static String b(String str) {
        return (str == null || str.length() <= 0) ? "" : a(str.getBytes());
    }

    private static String a(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            try {
                return b(a(bArr, "MD5"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    private static String b(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            char[] cArr2 = a;
            cArr[i] = cArr2[(b2 >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public static String a(String... strArr) {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < 4; i++) {
                String str = strArr[i];
                if (str != null) {
                    arrayList.add(str);
                }
            }
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            byte[] bytes = sb.toString().getBytes();
            return b((bytes == null || bytes.length <= 0) ? null : a(bytes, "SHA1"));
        } catch (Throwable unused) {
            return "";
        }
    }

    private static byte[] a(byte[] bArr, String str) {
        if (bArr != null && bArr.length > 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                messageDigest.update(bArr);
                return messageDigest.digest();
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
