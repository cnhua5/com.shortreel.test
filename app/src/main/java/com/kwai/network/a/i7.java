package com.kwai.network.a;

import android.content.Context;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class i7 implements h7 {
    public int b;
    public final HashMap<String, String> e;
    public final String a = "KSTESecurityRequest";
    public int c = 4;
    public boolean d = l7.a.a();

    public i7() {
        HashMap<String, String> map = new HashMap<>();
        map.put(e("/rest/n/adintl/KwaiNetwork/sdk/getSdkAd"), "/rest/n/adintl/KwaiNetwork/sdk/getSdkAdSig");
        Unit unit = Unit.INSTANCE;
        this.e = map;
    }

    @Override // com.kwai.network.a.h7
    @Nullable
    public String a(@Nullable String str) {
        try {
            URI uri = new URI(str);
            String strE = e(uri.getPath());
            nd.d(this.a, "getEncryptUrl: key" + strE);
            String str2 = this.e.get(strE);
            if (str2 == null) {
                return null;
            }
            URI uri2 = new URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), uri.getPort(), str2, uri.getQuery(), uri.getFragment());
            nd.d(this.a, "getEncryptUrl success : Original URL: " + str + " New URL: " + uri2);
            return uri2.toString();
        } catch (Exception e) {
            nd.c(this.a, "getEncryptUrl error: " + e);
            return null;
        }
    }

    @Override // com.kwai.network.a.h7
    @Nullable
    public String b(@Nullable String str) {
        try {
            nd.a(this.a, "doDecrypt start {" + str + AbstractJsonLexerKt.END_OBJ);
            byte[] bArrA = wx.a.a(ServiceManager.getContext(), f.d(str));
            String str2 = this.a;
            StringBuilder sb = new StringBuilder();
            sb.append("doDecrypt done bytes.size=");
            sb.append(bArrA != null ? Integer.valueOf(bArrA.length) : null);
            nd.d(str2, sb.toString());
            if (bArrA != null) {
                if (!(bArrA.length == 0)) {
                    Charset charset = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset, "StandardCharsets.UTF_8");
                    return new String(bArrA, charset);
                }
            }
            f("Decrypt Empty");
        } catch (Throwable th) {
            f("Decrypt error: " + th.getMessage());
        }
        return null;
    }

    @Override // com.kwai.network.a.h7
    @NotNull
    public String c() {
        return "1.0";
    }

    @Override // com.kwai.network.a.h7
    public void d() {
        nd.d(this.a, "onServiceVerifySuccess");
        this.b = 0;
    }

    public final String e(String str) {
        if (str == null || str.length() == 0 || StringsKt.endsWith$default(str, "/", false, 2, (Object) null)) {
            return null;
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null);
        if (iLastIndexOf$default == -1) {
            return str;
        }
        int i = iLastIndexOf$default + 1;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public final void f(String str) {
        nd.d(this.a, "onLocalKSTEError: " + str);
        this.c = this.c + 1;
        ((ja) ia.d).b("alliance_sdk_network_sign_error", "onLocalKSTEError:" + str);
    }

    @Override // com.kwai.network.a.h7
    public boolean g() {
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        boolean zA = g0Var != null ? g0Var.a((j0) v5.SWITCH_ENABLE_INIT_KSTE_TASK, false) : false;
        if (this.d != zA) {
            f.a(new k7(zA));
            this.d = zA;
        }
        if (zA) {
            nd.d(this.a, "serverCount: " + this.b + " localCount: " + this.c);
            if (this.c < 3 && this.b < 3) {
                return true;
            }
        }
        return false;
    }

    @Override // com.kwai.network.a.h7
    public void a(boolean z, @Nullable String str) {
        nd.d(this.a, "onInitComplete: " + z + ", " + str);
        if (z) {
            this.c = 0;
            return;
        }
        ((ja) ia.d).b("alliance_sdk_network_init_error", "KSTE InitError: " + str);
    }

    @Override // com.kwai.network.a.h7
    @Nullable
    public byte[] c(@Nullable String str) {
        byte[] bytes;
        try {
            ux uxVar = wx.a;
            Context context = ServiceManager.getContext();
            if (str != null) {
                bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            } else {
                bytes = null;
            }
            byte[] bArrB = uxVar.b(context, bytes);
            if (bArrB == null || bArrB.length == 0) {
                f("Encrypt Empty");
            }
            nd.a(this.a, "doEncrypt: " + str);
            return bArrB;
        } catch (Exception e) {
            f(e.getMessage());
            return null;
        }
    }

    @Override // com.kwai.network.a.h7
    public void d(@Nullable String str) {
        nd.c(this.a, "onServiceVerifyError:" + str);
        this.b = this.b + 1;
        ((ja) ia.d).b("alliance_sdk_network_unsign_error", "network_unsign_error: " + str);
    }
}
