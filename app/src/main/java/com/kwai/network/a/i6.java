package com.kwai.network.a;

import android.os.SystemClock;
import android.util.Base64;
import com.kwai.network.sdk.api.SdkConfig;
import java.nio.charset.Charset;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class i6 {

    @NotNull
    public static final i6 a = new i6();

    @NotNull
    public final String a(@Nullable String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        SdkConfig sdkConfig = f.b;
        if (sdkConfig == null || (str2 = sdkConfig.appId) == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("#");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("#");
        UUID uuidRandomUUID = UUID.randomUUID();
        sb.append(uuidRandomUUID != null ? uuidRandomUUID : "");
        sb.append("#");
        sb.append(h6.a());
        try {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            Charset charset = Charsets.UTF_8;
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = string.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            String strEncodeToString = bytes == null ? null : Base64.encodeToString(bytes, 11);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "Base64Utils.encodeUrlSaf…toString().toByteArray())");
            return strEncodeToString;
        } catch (Exception e) {
            e.printStackTrace();
            return String.valueOf(SystemClock.elapsedRealtime());
        }
    }
}
