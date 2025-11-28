package com.bytedance.sdk.openadsdk.multipro.fxn;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.rb;
import com.bytedance.sdk.openadsdk.core.rmu;

/* loaded from: classes4.dex */
public class kg implements com.bytedance.sdk.openadsdk.multipro.fxn {
    private static final Object kg = new Object();
    private Context fxn;

    private boolean kg(Uri uri) {
        return uri == null || TextUtils.isEmpty(uri.getPath());
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    @NonNull
    public String fxn() {
        return "t_db";
    }

    private Context kg() {
        Context context = this.fxn;
        return context == null ? rmu.fxn() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public Cursor fxn(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        synchronized (kg) {
            try {
                if (kg(uri)) {
                    return null;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str3 = strArrSplit[2];
                    String str4 = strArrSplit[3];
                    if (!"ttopensdk.db".equals(str3)) {
                        return null;
                    }
                    return rb.fxn(kg()).fxn().fxn(str4, strArr, str, strArr2, null, null, str2);
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public String fxn(@NonNull Uri uri) {
        synchronized (kg) {
            try {
                if (kg(uri)) {
                    return null;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 5) {
                    String str = strArrSplit[2];
                    String str2 = strArrSplit[4];
                    if ("ttopensdk.db".equals(str)) {
                        if ("execSQL".equals(str2)) {
                            String queryParameter = uri.getQueryParameter("sql");
                            if (!TextUtils.isEmpty(queryParameter)) {
                                rb.fxn(kg()).fxn().fxn(Uri.decode(queryParameter));
                            }
                        } else if ("transactionBegin".equals(str2)) {
                            rb.fxn(kg()).fxn().kg();
                        } else if ("transactionSetSuccess".equals(str2)) {
                            rb.fxn(kg()).fxn().gff();
                        } else if ("transactionEnd".equals(str2)) {
                            rb.fxn(kg()).fxn().hm();
                        }
                    }
                    return null;
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public Uri fxn(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        synchronized (kg) {
            try {
                if (kg(uri)) {
                    return null;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str = strArrSplit[2];
                    String str2 = strArrSplit[3];
                    if ("ttopensdk.db".equals(str)) {
                        rb.fxn(kg()).fxn().fxn(str2, (String) null, contentValues);
                    }
                    return null;
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public int fxn(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        synchronized (kg) {
            try {
                if (kg(uri)) {
                    return 0;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str2 = strArrSplit[2];
                    String str3 = strArrSplit[3];
                    if (!"ttopensdk.db".equals(str2)) {
                        return 0;
                    }
                    return rb.fxn(kg()).fxn().fxn(str3, str, strArr);
                }
                return 0;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public int fxn(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        synchronized (kg) {
            try {
                if (kg(uri)) {
                    return 0;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str2 = strArrSplit[2];
                    String str3 = strArrSplit[3];
                    if (!"ttopensdk.db".equals(str2)) {
                        return 0;
                    }
                    return rb.fxn(kg()).fxn().fxn(str3, contentValues, str, strArr);
                }
                return 0;
            } finally {
            }
        }
    }
}
