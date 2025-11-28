package com.bytedance.sdk.openadsdk.multipro.gff;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.bh.fxn.bh;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.multipro.hm;
import java.util.Objects;

/* loaded from: classes4.dex */
public class fxn implements com.bytedance.sdk.openadsdk.multipro.fxn {
    public static String gff() {
        if (rmu.fxn() == null) {
            return null;
        }
        try {
            bh bhVarHm = hm();
            if (bhVarHm != null) {
                return bhVarHm.fxn(Uri.parse(rb() + "maxRit"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static bh hm() {
        try {
            if (rmu.fxn() != null) {
                return com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn(rmu.fxn());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean kg() {
        if (rmu.fxn() == null) {
            return false;
        }
        try {
            bh bhVarHm = hm();
            if (bhVarHm != null) {
                return "true".equals(bhVarHm.fxn(Uri.parse(rb() + "isSilent")));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static String rb() {
        return hm.kg + "/t_frequent/";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public int fxn(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public int fxn(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public Cursor fxn(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public Uri fxn(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    public static boolean fxn(String str) {
        if (rmu.fxn() == null) {
            return false;
        }
        try {
            bh bhVarHm = hm();
            if (bhVarHm != null) {
                return "true".equals(bhVarHm.fxn(Uri.parse(rb() + "checkFrequency?rit=" + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    @NonNull
    public String fxn() {
        return "t_frequent";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public String fxn(@NonNull Uri uri) {
        Objects.toString(uri);
        String str = uri.getPath().split("/")[2];
        if ("checkFrequency".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.tw.fxn.fxn().fxn(uri.getQueryParameter("rit")) ? "true" : "false";
        }
        if ("isSilent".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.tw.fxn.fxn().kg() ? "true" : "false";
        }
        if ("maxRit".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.tw.fxn.fxn().gff();
        }
        return null;
    }
}
