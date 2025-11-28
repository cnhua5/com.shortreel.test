package com.kwai.network.a;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwai.network.a.e0;
import com.kwai.network.library.adnet.tool.Tool;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes6.dex */
public class w6 {
    public static String a = "unknown";

    public static String a(@NonNull e0.c cVar) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        Uri.Builder builderBuildUpon;
        Mac mac;
        Charset charset;
        Uri.Builder builderBuildUpon2 = Uri.parse(cVar.b()).buildUpon();
        String strA = x6.i.a(b(), cVar.b());
        if (cVar.a() == null || cVar.a().isEmpty() || TextUtils.isEmpty(strA)) {
            builderBuildUpon = null;
        } else {
            Uri uriBuild = builderBuildUpon2.build();
            String str = uriBuild.getScheme() + "://" + strA;
            if (!TextUtils.isEmpty(uriBuild.getPath())) {
                str = str + uriBuild.getPath();
            }
            builderBuildUpon = Uri.parse(str).buildUpon();
        }
        if (builderBuildUpon != null) {
            builderBuildUpon2 = builderBuildUpon;
        }
        if (cVar instanceof p6) {
            p6 p6Var = (p6) cVar;
            if (p6Var.f()) {
                j7 j7Var = j7.a;
                String strC = cVar.c();
                String strA2 = "";
                if (strC == null) {
                    strC = "";
                }
                String inputContent = Tool.inputContent(strC);
                String str2 = f.b.token;
                if (str2 == null) {
                    str2 = "";
                }
                Intrinsics.checkNotNullExpressionValue(str2, "ServiceProvider.getSDKConfig().token ?: \"\"");
                try {
                    String strAlgorithm = Tool.algorithm();
                    mac = Mac.getInstance(strAlgorithm);
                    charset = Charsets.UTF_8;
                    byte[] bytes = str2.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                    mac.init(new SecretKeySpec(bytes, strAlgorithm));
                    Intrinsics.checkNotNullExpressionValue(inputContent, "inputContent");
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (inputContent == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes2 = inputContent.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "(this as java.lang.String).getBytes(charset)");
                byte[] bytes3 = mac.doFinal(bytes2);
                Intrinsics.checkNotNullExpressionValue(bytes3, "bytes");
                strA2 = j7Var.a(bytes3);
                p6Var.b.put("sign", strA2);
            }
        }
        Map<String, String> map = ((p6) cVar).b;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builderBuildUpon2.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        return builderBuildUpon2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b() {
        /*
            java.lang.String r0 = com.kwai.network.a.w6.a
            java.lang.String r1 = "unknown"
            boolean r0 = java.util.Objects.equals(r0, r1)
            java.lang.String r1 = "RequestServiceHelper"
            if (r0 != 0) goto L25
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "inited : "
            r0.append(r2)
            java.lang.String r2 = com.kwai.network.a.w6.a
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.kwai.network.a.nd.a(r1, r0)
            java.lang.String r0 = com.kwai.network.a.w6.a
            return r0
        L25:
            boolean r0 = com.kwai.network.a.f.d()
            if (r0 == 0) goto L4c
            android.content.Context r0 = com.kuaishou.commercial.utility.ioc.ServiceManager.getContext()
            if (r0 != 0) goto L34
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L41
        L34:
            java.lang.String r0 = "alliance_key_enable_beta_test_net"
            r2 = 0
            java.lang.String r3 = "alliance_sp_debug"
            boolean r0 = com.kwai.network.a.t8.a(r3, r0, r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L41:
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4c
            java.lang.String r0 = "white"
        L49:
            com.kwai.network.a.w6.a = r0
            goto L4f
        L4c:
            java.lang.String r0 = "api"
            goto L49
        L4f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "init getHostType : "
            r0.append(r2)
            java.lang.String r2 = com.kwai.network.a.w6.a
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.kwai.network.a.nd.a(r1, r0)
            java.lang.String r0 = com.kwai.network.a.w6.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.w6.b():java.lang.String");
    }

    @NonNull
    public static String a() {
        x6 x6Var = x6.i;
        String hostType = b();
        Intrinsics.checkNotNullParameter(hostType, "hostType");
        try {
            String str = x6Var.c().get(hostType);
            nd.a("NetIdcManager", "currentUsingHost Type = " + hostType + ",currentHost = " + str);
            return str != null ? str.length() == 0 ? "" : str : "";
        } catch (Exception e) {
            nd.b("NetIdcManager", "currentUsingHost error", e);
            return "";
        }
    }

    public static String a(String str, e0.c cVar) {
        String str2;
        if (cVar.d()) {
            h7 h7Var = m7.b;
            if (h7Var.g()) {
                nd.a("RequestServiceHelper", "KSTE tryEncryptRequest");
                if (h7Var.g()) {
                    nd.d("KSTESignDecryptRequestTool", "getCurrentTool newSecurityRequest");
                } else {
                    nd.d("KSTESignDecryptRequestTool", "getCurrentTool defaultSecurityRequest");
                    h7Var = m7.a;
                }
                byte[] bArrC = h7Var.c(cVar.c());
                if (bArrC == null || bArrC.length <= 0) {
                    str2 = "KSTE tryEncryptRequest doEncrypt error";
                } else {
                    String strA = h7Var.a(str);
                    if (!TextUtils.isEmpty(strA)) {
                        p6 p6Var = (p6) cVar;
                        p6Var.f = bArrC;
                        p6Var.a.put("SigCrypto-Version", h7Var.c());
                        return strA;
                    }
                    str2 = "KSTE tryEncryptRequest getEncryptUrl error";
                }
                nd.c("RequestServiceHelper", str2);
                return str;
            }
        }
        return str;
    }
}
