package com.bytedance.sdk.component.pglcrypt;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.thinkup.expressad.foundation.on.o;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MVCryptUtils {
    private static volatile MVCryptUtils a = null;
    private static volatile boolean b = true;

    private MVCryptUtils() {
    }

    public static Pair<Integer, String> a(String str) throws Throwable {
        byte[] bArrBc;
        if (!b) {
            return new Pair<>(501, null);
        }
        if (str == null || str.length() == 0) {
            return new Pair<>(502, null);
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        if (bArrDecode == null || bArrDecode.length == 0) {
            return new Pair<>(504, null);
        }
        try {
            bArrBc = bc(1011, bArrDecode);
        } catch (Throwable th) {
            Log.e("ARMOR", th.toString());
            bArrBc = null;
        }
        if (bArrBc == null || bArrBc.length == 0) {
            return new Pair<>(506, null);
        }
        String strB = b(bArrBc);
        return TextUtils.isEmpty(strB) ? new Pair<>(503, null) : new Pair<>(0, strB);
    }

    private static String b(byte[] bArr) throws Throwable {
        GZIPInputStream gZIPInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        Exception exc;
        String str;
        GZIPInputStream gZIPInputStream2 = null;
        String string = null;
        gZIPInputStream2 = null;
        gZIPInputStream2 = null;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                    try {
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int i = gZIPInputStream.read(bArr2);
                            if (i == -1) {
                                string = byteArrayOutputStream.toString(o.moo0);
                                byteArrayInputStream.close();
                                try {
                                    gZIPInputStream.close();
                                    byteArrayOutputStream.close();
                                    return string;
                                } catch (Exception e) {
                                    Log.e("ARMOR", e.toString());
                                    return string;
                                }
                            }
                            byteArrayOutputStream.write(bArr2, 0, i);
                        }
                    } catch (Exception e2) {
                        str = string;
                        gZIPInputStream2 = gZIPInputStream;
                        exc = e2;
                        Log.e("ARMOR", exc.toString());
                        if (gZIPInputStream2 != null) {
                            try {
                                gZIPInputStream2.close();
                            } catch (Exception e3) {
                                Log.e("ARMOR", e3.toString());
                                return str;
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        return str;
                    } catch (Throwable th2) {
                        th = th2;
                        if (gZIPInputStream != null) {
                            try {
                                gZIPInputStream.close();
                            } catch (Exception e4) {
                                Log.e("ARMOR", e4.toString());
                                throw th;
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    gZIPInputStream = gZIPInputStream2;
                    th = th3;
                }
            } catch (Exception e5) {
                exc = e5;
                str = null;
            }
        } catch (Exception e6) {
            byteArrayOutputStream = null;
            exc = e6;
            str = null;
        } catch (Throwable th4) {
            gZIPInputStream = null;
            th = th4;
            byteArrayOutputStream = null;
        }
    }

    public static native byte[] bc(int i, byte[] bArr);

    public static Pair<Integer, JSONObject> a(JSONObject jSONObject) throws Throwable {
        Pair pair;
        Pair pair2;
        String string = jSONObject.toString();
        if (!b) {
            pair = new Pair(501, null);
        } else if (TextUtils.isEmpty(string)) {
            pair = new Pair(502, null);
        } else {
            byte[] bArrB = b(string);
            if (bArrB == null || bArrB.length == 0) {
                pair = new Pair(503, null);
            } else {
                Pair<Integer, byte[]> pairA = a(bArrB);
                if (((Integer) pairA.first).intValue() == 0) {
                    String strEncodeToString = Base64.encodeToString((byte[]) pairA.second, 2);
                    if (TextUtils.isEmpty(strEncodeToString)) {
                        pair = new Pair(504, null);
                    } else {
                        pair2 = new Pair(0, strEncodeToString);
                    }
                } else {
                    pair2 = new Pair(pairA.first, null);
                }
                pair = pair2;
            }
        }
        if (((Integer) pair.first).intValue() != 0) {
            return new Pair<>(pair.first, null);
        }
        JSONObject jSONObject2 = new JSONObject();
        String str = (String) pair.second;
        if (TextUtils.isEmpty(str)) {
            return new Pair<>(504, null);
        }
        jSONObject2.put(PglCryptUtils.KEY_MESSAGE, str);
        jSONObject2.put("cypher", 4);
        return new Pair<>(0, jSONObject2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    private static byte[] b(String str) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        byte[] byteArray = null;
        gZIPOutputStream = null;
        byteArray = null;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (str != null) {
            ?? length = str.length();
            try {
                try {
                    if (length != 0) {
                        try {
                            length = new ByteArrayOutputStream();
                        } catch (Exception e) {
                            e = e;
                            length = 0;
                            gZIPOutputStream = null;
                        } catch (Throwable th) {
                            th = th;
                            length = 0;
                        }
                        try {
                            gZIPOutputStream = new GZIPOutputStream(length);
                        } catch (Exception e2) {
                            e = e2;
                            gZIPOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (gZIPOutputStream2 != null) {
                                try {
                                    gZIPOutputStream2.close();
                                } catch (Exception e3) {
                                    Log.e("ARMOR", e3.toString());
                                    throw th;
                                }
                            }
                            if (length != 0) {
                                length.toByteArray();
                                length.close();
                            }
                            throw th;
                        }
                        try {
                            gZIPOutputStream.write(str.getBytes(o.moo0));
                            gZIPOutputStream.close();
                            byte[] byteArray2 = length.toByteArray();
                            length.close();
                            return byteArray2;
                        } catch (Exception e4) {
                            e = e4;
                            Log.e("ARMOR", e.toString());
                            if (gZIPOutputStream != null) {
                                gZIPOutputStream.close();
                            }
                            if (length != 0) {
                                byteArray = length.toByteArray();
                                length.close();
                            }
                            return byteArray;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    gZIPOutputStream2 = gZIPOutputStream;
                }
            } catch (Exception e5) {
                Log.e("ARMOR", e5.toString());
            }
        }
        return null;
    }

    private static Pair<Integer, byte[]> a(byte[] bArr) {
        byte[] bArrBc;
        if (!b) {
            return new Pair<>(501, null);
        }
        if (bArr == null || bArr.length == 0) {
            return new Pair<>(502, null);
        }
        try {
            bArrBc = bc(1010, bArr);
        } catch (Throwable th) {
            Log.e("ARMOR", th.toString());
            bArrBc = null;
        }
        return (bArrBc == null || bArrBc.length == 0) ? new Pair<>(505, null) : new Pair<>(0, bArrBc);
    }

    public static MVCryptUtils a() {
        if (a == null) {
            synchronized (MVCryptUtils.class) {
                try {
                    if (a == null) {
                        try {
                            System.loadLibrary("mvarmor");
                        } catch (Throwable unused) {
                            b = false;
                        }
                        a = new MVCryptUtils();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }
}
