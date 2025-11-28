package com.bytedance.sdk.openadsdk.multipro.hm;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.openadsdk.core.rmu;
import java.util.Map;

/* loaded from: classes4.dex */
public class gff implements com.bytedance.sdk.openadsdk.multipro.fxn {
    private Context fxn;

    private Context kg() {
        Context context = this.fxn;
        return context == null ? rmu.fxn() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    @NonNull
    public String fxn() {
        return "t_sp";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public Cursor fxn(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        Map<String, ?> mapGff;
        if (!uri.getPath().split("/")[2].equals("get_all") || (mapGff = kg.gff(kg(), uri.getQueryParameter("sp_file_name"))) == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_name", "cursor_type", "cursor_value"});
        for (String str3 : mapGff.keySet()) {
            Object[] objArr = new Object[3];
            objArr[0] = str3;
            Object obj = mapGff.get(str3);
            objArr[2] = obj;
            if (obj instanceof Boolean) {
                objArr[1] = TypedValues.Custom.S_BOOLEAN;
            } else if (obj instanceof String) {
                objArr[1] = "string";
            } else if (obj instanceof Integer) {
                objArr[1] = "int";
            } else if (obj instanceof Long) {
                objArr[1] = Constants.LONG;
            } else if (obj instanceof Float) {
                objArr[1] = TypedValues.Custom.S_FLOAT;
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public String fxn(@NonNull Uri uri) {
        String[] strArrSplit = uri.getPath().split("/");
        String str = strArrSplit[2];
        String str2 = strArrSplit[3];
        if (str.equals("contain")) {
            return String.valueOf(kg.fxn(rmu.fxn(), uri.getQueryParameter("sp_file_name"), str2));
        }
        return kg.fxn(kg(), uri.getQueryParameter("sp_file_name"), str2, str);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public Uri fxn(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        String str = uri.getPath().split("/")[3];
        Object obj = contentValues.get("value");
        if (obj != null) {
            kg.fxn(kg(), uri.getQueryParameter("sp_file_name"), str, obj);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public int fxn(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        String[] strArrSplit = uri.getPath().split("/");
        if (strArrSplit[2].equals("clean")) {
            kg.kg(kg(), uri.getQueryParameter("sp_file_name"));
            return 0;
        }
        String str2 = strArrSplit[3];
        if (kg.fxn(kg(), uri.getQueryParameter("sp_file_name"), str2)) {
            kg.kg(kg(), uri.getQueryParameter("sp_file_name"), str2);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.fxn
    public int fxn(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        if (contentValues == null) {
            return 0;
        }
        fxn(uri, contentValues);
        return 0;
    }
}
