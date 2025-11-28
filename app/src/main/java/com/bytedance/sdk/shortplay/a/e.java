package com.bytedance.sdk.shortplay.a;

import android.util.Log;
import com.bytedance.sdk.shortplay.api.PSSDK;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public final class e {
    public static void a(Object obj) {
        Log.w("PSSDK1700", obj != null ? obj.toString() : AbstractJsonLexerKt.NULL);
    }

    public static void a(String str, Throwable th) {
        Log.e("PSSDK1700", str, th);
    }

    public static void a(Object... objArr) {
        PSSDK.Config configB = l.b();
        if (configB != null && configB.debug) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                if (obj != null) {
                    sb.append(obj);
                } else {
                    sb.append(AbstractJsonLexerKt.NULL);
                }
                sb.append(" ");
            }
            Log.d("PSSDK1700", sb.toString());
        }
    }
}
