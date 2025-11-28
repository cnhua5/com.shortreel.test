package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class rb implements fxn {
    private static volatile rb fxn;
    private static final List<fxn> gff;
    private static WeakReference<Context> kg;

    static {
        List<fxn> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        gff = listSynchronizedList;
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.hm.gff());
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.fxn.kg());
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.gff.fxn());
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.hm.fxn.rb(new com.bytedance.sdk.component.bh.fxn.kg.kg.kg()));
        Iterator<fxn> it = listSynchronizedList.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private rb() {
    }

    public static rb fxn(Context context) {
        if (context != null) {
            kg = new WeakReference<>(context.getApplicationContext());
        }
        if (fxn == null) {
            synchronized (rb.class) {
                try {
                    if (fxn == null) {
                        fxn = new rb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    private boolean gff(Uri uri) {
        return true;
    }

    private fxn kg(Uri uri) {
        if (uri == null || !gff(uri)) {
            return null;
        }
        String[] strArrSplit = uri.getPath().split("/");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (fxn fxnVar : gff) {
            if (str.equals(fxnVar.fxn())) {
                return fxnVar;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    @NonNull
    public String fxn() {
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public Cursor fxn(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        try {
            fxn fxnVarKg = kg(uri);
            if (fxnVarKg != null) {
                return fxnVarKg.fxn(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public String fxn(@NonNull Uri uri) {
        try {
            fxn fxnVarKg = kg(uri);
            if (fxnVarKg != null) {
                return fxnVarKg.fxn(uri);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public Uri fxn(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        try {
            fxn fxnVarKg = kg(uri);
            if (fxnVarKg != null) {
                return fxnVarKg.fxn(uri, contentValues);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public int fxn(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        try {
            fxn fxnVarKg = kg(uri);
            if (fxnVarKg != null) {
                return fxnVarKg.fxn(uri, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public int fxn(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        try {
            fxn fxnVarKg = kg(uri);
            if (fxnVarKg != null) {
                return fxnVarKg.fxn(uri, contentValues, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }
}
