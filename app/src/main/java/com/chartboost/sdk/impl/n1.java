package com.chartboost.sdk.impl;

import android.util.Base64;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/chartboost/sdk/impl/n1;", "", "", "originalString", "c", "(Ljava/lang/String;)Ljava/lang/String;", "encodedString", "b", "a", "<init>", "()V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBase64Wrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Base64Wrapper.kt\ncom/chartboost/sdk/internal/utils/Base64Wrapper\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,24:1\n107#2:25\n79#2,22:26\n*S KotlinDebug\n*F\n+ 1 Base64Wrapper.kt\ncom/chartboost/sdk/internal/utils/Base64Wrapper\n*L\n22#1:25\n22#1:26,22\n*E\n"})
/* loaded from: classes4.dex */
public final class n1 {
    public final String a(String str) {
        String strReplace$default = StringsKt.replace$default(str, "\n", "", false, 4, (Object) null);
        int length = strReplace$default.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) strReplace$default.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return strReplace$default.subSequence(i, length + 1).toString();
    }

    @NotNull
    public final String b(@NotNull String encodedString) {
        Object objM14000constructorimpl;
        Intrinsics.checkNotNullParameter(encodedString, "encodedString");
        try {
            Result.Companion companion = Result.INSTANCE;
            byte[] bArrDecode = Base64.decode(a(encodedString), 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(encodedString.clean(), NO_WRAP)");
            objM14000constructorimpl = Result.m14000constructorimpl(new String(bArrDecode, Charsets.UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(objM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.b("Cannot decode base64 string: " + thM14003exceptionOrNullimpl.getLocalizedMessage(), null, 2, null);
        }
        if (Result.m14006isFailureimpl(objM14000constructorimpl)) {
            objM14000constructorimpl = "";
        }
        return (String) objM14000constructorimpl;
    }

    @NotNull
    public final String c(@NotNull String originalString) {
        Object objM14000constructorimpl;
        Intrinsics.checkNotNullParameter(originalString, "originalString");
        try {
            Result.Companion companion = Result.INSTANCE;
            byte[] bytes = originalString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            String strEncodeToString = Base64.encodeToString(bytes, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(originalS…g.toByteArray(), NO_WRAP)");
            objM14000constructorimpl = Result.m14000constructorimpl(a(strEncodeToString));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(objM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            b7.b("Cannot encode to base64 string: " + thM14003exceptionOrNullimpl.getLocalizedMessage(), null, 2, null);
        }
        if (Result.m14006isFailureimpl(objM14000constructorimpl)) {
            objM14000constructorimpl = "";
        }
        return (String) objM14000constructorimpl;
    }
}
