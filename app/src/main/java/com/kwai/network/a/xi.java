package com.kwai.network.a;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class xi {

    @NotNull
    public static final xi a = new xi();

    @Nullable
    public final Object a(@Nullable Object obj, @Nullable String str) {
        String strSubstring;
        if (obj == null) {
            return null;
        }
        if (str != null && str.length() != 0) {
            int length = str.length();
            int i = 0;
            while (i < length && obj != null) {
                if (obj instanceof wi) {
                    String strSubstring2 = str.substring(i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                    return ((wi) obj).getPath(strSubstring2);
                }
                String str2 = str;
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, '.', i, false, 4, (Object) null);
                if (iIndexOf$default < 0) {
                    strSubstring = str2.substring(i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    i = length;
                } else {
                    String strSubstring3 = str2.substring(i, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    i = iIndexOf$default + 1;
                    strSubstring = strSubstring3;
                }
                if (strSubstring.length() > 0) {
                    if (obj instanceof JSONObject) {
                        obj = strSubstring.length() == 0 ? null : ((JSONObject) obj).get(strSubstring);
                    } else if (obj instanceof Map) {
                        obj = ((Map) obj).get(strSubstring);
                    }
                }
                str = str2;
            }
        }
        return obj;
    }
}
