package p186o00o0o00o0;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.applog.InitConfig;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.UByte;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.O0oooȭO0oooжȭ */
/* loaded from: classes3.dex */
public class C6199O0oooO0ooo {

    /* renamed from: oOooOęoOooOၑę */
    public final C6210OOo0OOo0 f16448oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public static final String[] f16447oOooooOooo = {"tt_data", TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM};

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final String[] f16446oOoOoOoO = {TTVideoEngineInterface.PLAY_API_KEY_APPID, TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, TTVideoEngineInterface.PLAY_API_KEY_ABVERSION, "iid", TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM};

    /* renamed from: oOOooşoOOooವş */
    public static final String[] f16445oOOoooOOoo = {TTVideoEngineInterface.PLAY_API_KEY_APPID, "app_version", "tt_data", "device_id"};

    public C6199O0oooO0ooo(C6210OOo0OOo0 c6210OOo0OOo0) {
        this.f16448oOooOoOooO = c6210OOo0OOo0;
    }

    /* renamed from: O000oŠO000o͗Š */
    public static byte[] m16402O000oO000o(byte[] bArr, String str, String str2) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
            int length = str.length();
            byte[] bArr2 = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr2[i] = (byte) str.charAt(i);
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            int length2 = str2.length();
            byte[] bArr3 = new byte[length2];
            for (int i2 = 0; i2 < length2; i2++) {
                bArr3[i2] = (byte) str2.charAt(i2);
            }
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public static String[] m16403O00ooO00oo() {
        String[] strArr = new String[2];
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            SecureRandom secureRandom = new SecureRandom();
            keyGenerator.init(128, secureRandom);
            strArr[0] = m16406oOooooOooo(keyGenerator.generateKey().getEncoded());
            byte[] bArr = new byte[8];
            secureRandom.nextBytes(bArr);
            strArr[1] = m16406oOooooOooo(bArr);
            if (TextUtils.isEmpty(strArr[0]) || strArr[0].length() != 32 || TextUtils.isEmpty(strArr[1])) {
                return null;
            }
            if (strArr[1].length() == 16) {
                return strArr;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public static void m16404oOOoooOOoo(IAppLogInstance iAppLogInstance, JSONObject jSONObject) {
        String[] strArrM16403O00ooO00oo;
        boolean encryptAndCompress = iAppLogInstance.getEncryptAndCompress();
        InitConfig initConfig = iAppLogInstance.getInitConfig();
        boolean zIsResponseEncryptEnabled = initConfig != null ? initConfig.isResponseEncryptEnabled() : true;
        if (encryptAndCompress && zIsResponseEncryptEnabled && (strArrM16403O00ooO00oo = m16403O00ooO00oo()) != null) {
            try {
                jSONObject.put("key", strArrM16403O00ooO00oo[0]);
                jSONObject.put("iv", strArrM16403O00ooO00oo[1]);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static HashMap m16405oOoOoOoO(HashMap map, C6210OOo0OOo0 c6210OOo0OOo0) {
        String str;
        String strEncryptorType = (c6210OOo0OOo0.getInitConfig() == null || c6210OOo0OOo0.getInitConfig().getEncryptor() == null || !(c6210OOo0OOo0.getInitConfig().getEncryptor() instanceof C6220OOooOOoo)) ? "a" : ((C6220OOooOOoo) c6210OOo0OOo0.getInitConfig().getEncryptor()).encryptorType();
        if (c6210OOo0OOo0.f16565OoOO0OoOO0) {
            str = "application/octet-stream;tt-data=" + strEncryptorType;
        } else {
            str = "application/json; charset=utf-8";
        }
        map.put("Content-Type", str);
        return map;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static String m16406oOooooOooo(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; bArr != null && i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i] & UByte.MAX_VALUE);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] m16407O0O0oO0O0o(java.lang.String r7) {
        /*
            r6 = this;
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r1 = 8192(0x2000, float:1.148E-41)
            r0.<init>(r1)
            r1 = 0
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r2 = r6.f16448oOooOoOooO     // Catch: java.lang.Throwable -> L2c
            boolean r2 = r2.f16565OoOO0OoOO0     // Catch: java.lang.Throwable -> L2c
            java.lang.String r3 = "UTF-8"
            if (r2 == 0) goto L21
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L2c
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L2c
            byte[] r7 = r7.getBytes(r3)     // Catch: java.lang.Throwable -> L1e
            r2.write(r7)     // Catch: java.lang.Throwable -> L1e
            r1 = r2
            goto L28
        L1e:
            r7 = move-exception
            r1 = r2
            goto L2d
        L21:
            byte[] r7 = r7.getBytes(r3)     // Catch: java.lang.Throwable -> L2c
            r0.write(r7)     // Catch: java.lang.Throwable -> L2c
        L28:
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16647O0o00O0o00(r1)
            goto L42
        L2c:
            r7 = move-exception
        L2d:
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r2 = r6.f16448oOooOoOooO     // Catch: java.lang.Throwable -> L76
            com.bytedance.applog.log.IAppLogLogger r2 = r2.f16562OoO0OOoO0O     // Catch: java.lang.Throwable -> L76
            java.lang.String r3 = "EncryptUtils"
            java.util.List r3 = java.util.Collections.singletonList(r3)     // Catch: java.lang.Throwable -> L76
            java.lang.String r4 = "Convert string to bytes failed"
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L76
            r2.error(r3, r4, r7, r5)     // Catch: java.lang.Throwable -> L76
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16647O0o00O0o00(r1)
        L42:
            byte[] r7 = r0.toByteArray()
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r0 = r6.f16448oOooOoOooO
            boolean r0 = r0.f16565OoOO0OoOO0
            if (r0 == 0) goto L75
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r0 = r6.f16448oOooOoOooO
            com.bytedance.applog.InitConfig r0 = r0.getInitConfig()
            if (r0 == 0) goto L70
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r0 = r6.f16448oOooOoOooO
            com.bytedance.applog.InitConfig r0 = r0.getInitConfig()
            o0O0oƲo0O0oၜƲ.oOooOęoOooOၑę r0 = r0.getEncryptor()
            if (r0 == 0) goto L70
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r0 = r6.f16448oOooOoOooO
            com.bytedance.applog.InitConfig r0 = r0.getInitConfig()
            o0O0oƲo0O0oၜƲ.oOooOęoOooOၑę r0 = r0.getEncryptor()
            int r1 = r7.length
            byte[] r7 = r0.mo16486oOooOoOooO(r7, r1)
            goto L75
        L70:
            int r0 = r7.length
            byte[] r7 = com.bytedance.applog.encryptor.EncryptorUtil.encrypt(r7, r0)
        L75:
            return r7
        L76:
            r7 = move-exception
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16647O0o00O0o00(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.C6199O0oooO0ooo.m16407O0O0oO0O0o(java.lang.String):byte[]");
    }

    /* renamed from: oOooOęoOooOၑę */
    public String m16408oOooOoOooO(String str) {
        if (TextUtils.isEmpty(str) || !this.f16448oOooOoOooO.f16565OoOO0OoOO0) {
            return str;
        }
        Uri uri = Uri.parse(str);
        String encodedQuery = uri.getEncodedQuery();
        ArrayList<Pair> arrayList = new ArrayList();
        for (String str2 : f16445oOOoooOOoo) {
            String queryParameter = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                arrayList.add(new Pair(str2, queryParameter));
            }
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (Pair pair : arrayList) {
            builderBuildUpon.appendQueryParameter((String) pair.first, (String) pair.second);
        }
        builderBuildUpon.appendQueryParameter("tt_info", new String(Base64.encode(m16407O0O0oO0O0o(encodedQuery), 8)));
        return builderBuildUpon.build().toString();
    }
}
