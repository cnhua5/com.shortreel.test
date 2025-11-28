package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.text.Charsets;
import org.json.JSONObject;

@SuppressLint({"MagicNumber", "HideUtilityClassConstructor"})
/* loaded from: classes6.dex */
public class ls {
    public static final cj a = new a("base64ToString", 1);
    public static final cj b = new b("requestAPI", 3);
    public static final cj c = new c("fileExist", 1);
    public static final cj d = new d("javaSet", 3);
    public static final cj e = new e("toJsonString", 1);
    public static final cj f = new f("sigmoid", 1);

    public static class a extends cj {
        public a(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) throws IOException {
            byte[] bArrDecode = Base64.decode((String) obj, 0);
            if (bArrDecode.length <= 2 || bArrDecode[0] != 31 || bArrDecode[1] != -117) {
                return new String(bArrDecode, Charsets.UTF_8);
            }
            try {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArrDecode));
                byte[] bArr = new byte[4096];
                int i = gZIPInputStream.read(bArr);
                if (i < 0) {
                    gZIPInputStream.close();
                    return "";
                }
                if (gZIPInputStream.available() == 0) {
                    gZIPInputStream.close();
                    return new String(bArr, 0, i, Charsets.UTF_8);
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
                do {
                    byteArrayOutputStream.write(bArr, 0, i);
                    i = gZIPInputStream.read(bArr);
                } while (i != -1);
                String str = new String(byteArrayOutputStream.toByteArray(), Charsets.UTF_8);
                byteArrayOutputStream.close();
                gZIPInputStream.close();
                return str;
            } catch (Exception unused) {
                throw new IllegalArgumentException("fail to decompress gzip");
            }
        }
    }

    public static class b extends cj {
        public b(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Object obj;
            try {
                obj = objArr[1];
            } catch (Throwable th) {
                Log.e("PostEntranceEnv", "requestAPI:", th);
            }
            if (!(objArr[2] instanceof zi)) {
                return 1;
            }
            aa.k(obj);
            return 1;
        }
    }

    public static class c extends cj {
        public c(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                return Integer.valueOf(new File((String) objArr[0]).exists() ? 1 : 0);
            } catch (Throwable th) {
                Log.e("PostEntranceEnv", "file_exist:", th);
                return -1;
            }
        }
    }

    public static class d extends cj {
        public d(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                Object obj = objArr[0];
                String str = (String) objArr[1];
                Object obj2 = objArr[2];
                if ((obj instanceof JSONObject) || (obj instanceof Map) || ((obj instanceof uj) && ((uj) obj).canSetPath())) {
                    aa.a(obj, str, obj2);
                } else {
                    n8.a(obj, str, obj2);
                }
            } catch (Throwable th) {
                Log.e("PostEntranceEnv", "javaSet:", th);
            }
            return -1;
        }
    }

    public static class e extends cj {
        public e(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                Object obj = objArr[0];
                if (obj instanceof String) {
                    return new JSONObject((String) obj);
                }
                return null;
            } catch (Throwable th) {
                Log.e("PostEntranceEnv", "toJsonString:", th);
                return null;
            }
        }
    }

    public static class f extends cj {
        public f(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                Object obj = objArr[0];
                if (obj instanceof Number) {
                    return Double.valueOf(1.0d / (Math.exp(((Number) obj).doubleValue() * (-1.0d)) + 1.0d));
                }
                return 0;
            } catch (Throwable th) {
                Log.e("PostEntranceEnv", "sigmoid error:", th);
                return 0;
            }
        }
    }

    public static class g extends cj {
        public g(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            try {
                Object obj = objArr[0];
                if (obj instanceof Number) {
                    return Double.valueOf(Math.exp(((Number) obj).doubleValue()));
                }
                return 0;
            } catch (Throwable th) {
                Log.e("PostEntranceEnv", "exp error:", th);
                return 0;
            }
        }
    }

    static {
        new g("exp", 1);
    }

    public static void a(fj fjVar) {
        fjVar.a(a);
        fjVar.a(b);
        fjVar.a(c);
        fjVar.a(d);
        fjVar.a(e);
        fjVar.a(f);
    }
}
