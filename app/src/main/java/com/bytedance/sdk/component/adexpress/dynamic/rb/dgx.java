package com.bytedance.sdk.component.adexpress.dynamic.rb;

import android.text.TextUtils;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import com.bytedance.sdk.component.adexpress.dynamic.rb.kg;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class dgx {
    private static final Set<String> fxn = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));
    private static String kg;

    /* JADX WARN: Removed duplicated region for block: B:503:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0449 A[Catch: Exception -> 0x045a, TryCatch #1 {Exception -> 0x045a, blocks: (B:504:0x043f, B:506:0x0449, B:511:0x0453), top: B:559:0x043f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.bytedance.sdk.component.adexpress.dynamic.rb.kg.gff fxn(java.lang.String r22, java.lang.String r23, java.lang.String r24, boolean r25, boolean r26, int r27, com.bytedance.sdk.component.adexpress.dynamic.hm.tw r28, double r29, int r31, double r32, java.lang.String r34, com.bytedance.sdk.component.adexpress.kg.rlu r35) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.rb.dgx.fxn(java.lang.String, java.lang.String, java.lang.String, boolean, boolean, int, com.bytedance.sdk.component.adexpress.dynamic.hm.tw, double, int, double, java.lang.String, com.bytedance.sdk.component.adexpress.kg.rlu):com.bytedance.sdk.component.adexpress.dynamic.rb.kg$gff");
    }

    public static double kg(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString("fontSize"));
        } catch (Throwable unused) {
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
    }

    public static int[] kg(String str, float f, boolean z) {
        try {
            TextView textView = new TextView(com.bytedance.sdk.component.adexpress.hm.fxn());
            textView.setTextSize(f);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    public static boolean kg() {
        return !TextUtils.isEmpty(kg);
    }

    public static String fxn(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("adx:")) == null || strArrSplit.length < 2) ? "" : strArrSplit[1];
    }

    private static kg.gff fxn(kg.gff gffVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            gffVar.fxn = 0.0f;
            gffVar.kg = 0.0f;
            return gffVar;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = fxn(str);
        }
        if (TextUtils.isEmpty(str3)) {
            gffVar.fxn = 0.0f;
            gffVar.kg = 0.0f;
            return gffVar;
        }
        return fxn(str3, str2);
    }

    public static kg.gff fxn(String str, String str2) {
        return fxn(str, str2, false);
    }

    public static kg.gff fxn(String str, String str2, boolean z) {
        kg.gff gffVar = new kg.gff();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] iArrFxn = fxn(str, (float) kg(str2), z);
            gffVar.fxn = iArrFxn[0];
            gffVar.kg = iArrFxn[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == AudioStats.AUDIO_AMPLITUDE_NONE) {
                gffVar.kg = 0.0f;
            }
        } catch (Exception unused) {
        }
        return gffVar;
    }

    public static int[] fxn(String str, float f, boolean z) {
        int[] iArrKg = kg(str, f, z);
        return new int[]{com.bytedance.sdk.component.adexpress.hm.sg.kg(com.bytedance.sdk.component.adexpress.hm.fxn(), iArrKg[0]), com.bytedance.sdk.component.adexpress.hm.sg.kg(com.bytedance.sdk.component.adexpress.hm.fxn(), iArrKg[1])};
    }

    public static String fxn() {
        return kg;
    }
}
