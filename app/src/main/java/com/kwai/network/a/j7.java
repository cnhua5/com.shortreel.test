package com.kwai.network.a;

import java.util.Locale;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class j7 {

    @NotNull
    public static final j7 a = new j7();

    static {
        System.loadLibrary("alliance");
    }

    public final String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & UByte.MAX_VALUE);
            Intrinsics.checkNotNullExpressionValue(hexString, "Integer.toHexString(bytes[i].toInt() and 0xFF)");
            if (hexString.length() == 1) {
                sb.append("0");
            }
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "Locale.ROOT");
            String lowerCase = hexString.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            sb.append(lowerCase);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sign.toString()");
        return string;
    }
}
