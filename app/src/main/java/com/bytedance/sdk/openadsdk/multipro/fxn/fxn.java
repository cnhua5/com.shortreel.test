package com.bytedance.sdk.openadsdk.multipro.fxn;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.bh.fxn.bh;
import com.bytedance.sdk.openadsdk.core.rb;
import com.bytedance.sdk.openadsdk.multipro.hm;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class fxn {
    public static bh fxn;
    private static final ConcurrentHashMap<String, Object> kg = new ConcurrentHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:21:0x0009 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:18:0x0002, B:19:0x0005, B:21:0x0009, B:23:0x000f, B:24:0x001f), top: B:29:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.bytedance.sdk.component.bh.fxn.bh fxn(android.content.Context r1) {
        /*
            if (r1 != 0) goto L5
            com.bytedance.sdk.openadsdk.core.rmu.fxn()     // Catch: java.lang.Throwable -> L26
        L5:
            com.bytedance.sdk.component.bh.fxn.bh r1 = com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn     // Catch: java.lang.Throwable -> L26
            if (r1 != 0) goto L2b
            boolean r1 = com.bytedance.sdk.openadsdk.multipro.kg.gff()     // Catch: java.lang.Throwable -> L26
            if (r1 == 0) goto L1f
            com.bytedance.sdk.openadsdk.multipro.aidl.fxn r1 = com.bytedance.sdk.openadsdk.multipro.aidl.fxn.fxn()     // Catch: java.lang.Throwable -> L26
            r0 = 5
            android.os.IBinder r1 = r1.fxn(r0)     // Catch: java.lang.Throwable -> L26
            com.bytedance.sdk.component.bh.fxn.bh r1 = com.bytedance.sdk.component.bh.fxn.bh.fxn.fxn(r1)     // Catch: java.lang.Throwable -> L26
            com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn = r1     // Catch: java.lang.Throwable -> L26
            goto L2b
        L1f:
            com.bytedance.sdk.openadsdk.multipro.aidl.fxn.bh r1 = com.bytedance.sdk.openadsdk.multipro.aidl.fxn.bh.kg()     // Catch: java.lang.Throwable -> L26
            com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn = r1     // Catch: java.lang.Throwable -> L26
            goto L2b
        L26:
            java.lang.String r1 = "binder error"
            com.bytedance.sdk.openadsdk.utils.qhf.tw(r1)
        L2b:
            com.bytedance.sdk.component.bh.fxn.bh r1 = com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn(android.content.Context):com.bytedance.sdk.component.bh.fxn.bh");
    }

    private static String fxn() {
        return hm.kg + "/t_db/ttopensdk.db/";
    }

    public static void fxn(Context context, String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (fxn(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                rb.fxn(context).fxn().fxn(str, (String) null, contentValues);
                return;
            }
            bh bhVarFxn = fxn(context);
            if (bhVarFxn != null) {
                bhVarFxn.fxn(Uri.parse(fxn() + str), contentValues);
            }
        }
    }

    public static int fxn(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (fxn(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                return rb.fxn(context).fxn().fxn(str, str2, strArr);
            }
            bh bhVarFxn = fxn(context);
            if (bhVarFxn != null) {
                return bhVarFxn.fxn(Uri.parse(fxn() + str), str2, strArr);
            }
            return 0;
        }
    }

    public static int fxn(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            synchronized (fxn(str)) {
                if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                    return rb.fxn(context).fxn().fxn(str, contentValues, str2, strArr);
                }
                bh bhVarFxn = fxn(context);
                if (bhVarFxn != null) {
                    return bhVarFxn.fxn(Uri.parse(fxn() + str), contentValues, str2, strArr);
                }
            }
        }
        return 0;
    }

    public static Map<String, List<String>> fxn(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (fxn(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                return fxn(rb.fxn(context).fxn().fxn(str, strArr, str2, strArr2, str3, str4, str5));
            }
            bh bhVarFxn = fxn(context);
            if (bhVarFxn != null) {
                return bhVarFxn.fxn(Uri.parse(fxn() + str), strArr, str2, strArr2, str5);
            }
            return null;
        }
    }

    public static Map<String, List<String>> fxn(Cursor cursor) {
        HashMap map = new HashMap();
        if (cursor != null) {
            try {
                String[] columnNames = cursor.getColumnNames();
                while (cursor.getCount() > 0 && cursor.moveToNext()) {
                    for (String str : columnNames) {
                        if (!map.containsKey(str)) {
                            map.put(str, new LinkedList());
                        }
                        ((List) map.get(str)).add(cursor.getString(cursor.getColumnIndex(str)));
                    }
                }
                cursor.close();
                return map;
            } catch (Throwable unused) {
                cursor.close();
            }
        }
        return map;
    }

    private static Object fxn(String str) {
        Object obj;
        ConcurrentHashMap<String, Object> concurrentHashMap = kg;
        Object obj2 = concurrentHashMap.get(str);
        if (obj2 != null) {
            return obj2;
        }
        synchronized (fxn.class) {
            try {
                obj = concurrentHashMap.get(str);
                if (obj == null) {
                    obj = new Object();
                    concurrentHashMap.put(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
