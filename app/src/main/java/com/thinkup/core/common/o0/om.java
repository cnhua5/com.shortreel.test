package com.thinkup.core.common.o0;

import android.content.ContentValues;
import android.database.Cursor;
import com.thinkup.core.common.on.o0oo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class om extends n<o0oo> {
    private static volatile om m = null;
    private static final String o = "com.thinkup.core.common.o0.om";

    public static class o {
        public static final String m = "key";
        public static final String n = "type";
        public static final String o = "sdkconfig";
        public static final String o0 = "value";
        public static final String om = "CREATE TABLE IF NOT EXISTS sdkconfig(key TEXT ,type TEXT ,lastupdatetime TEXT ,value TEXT )";
        public static final String oo = "lastupdatetime";
    }

    private om(o0 o0Var) {
        super(o0Var);
    }

    private synchronized boolean m(String str, String str2) {
        Cursor cursorQuery = n().query(o.o, new String[]{"key"}, "key=? AND type=?", new String[]{str, str2}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }

    private synchronized void n(String str, String str2) {
        List<o0oo> listN = n(str, str2, o0oo.o.o);
        if (listN == null || listN.size() <= 0) {
            o0oo o0ooVar = new o0oo();
            o0ooVar.o(str2);
            o0ooVar.o0("1");
            o0ooVar.n(o0oo.o.o);
            o0ooVar.m(str);
            o(o0ooVar);
            return;
        }
        for (o0oo o0ooVar2 : listN) {
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.parseInt(o0ooVar2.o0()) + 1);
            o0ooVar2.o0(sb.toString());
            o(o0ooVar2);
        }
    }

    public static om o(o0 o0Var) {
        if (m == null) {
            synchronized (om.class) {
                try {
                    if (m == null) {
                        m = new om(o0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028 A[Catch: all -> 0x0020, PHI: r10
  0x0028: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0026, B:19:0x0030, B:28:0x003e] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x001c, B:15:0x0028, B:24:0x0037, B:25:0x003a, B:18:0x002d), top: B:36:0x0002, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized java.util.List<com.thinkup.core.common.on.o0oo> o0(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.n()     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L3b
            java.lang.String r2 = "sdkconfig"
            java.lang.String r4 = "key != ? and type = ?"
            java.lang.String[] r5 = new java.lang.String[]{r10, r11}     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L3b
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L3b
            java.util.List r11 = r9.o(r10)     // Catch: java.lang.Throwable -> L26 java.lang.OutOfMemoryError -> L2d java.lang.Exception -> L3c
            if (r10 == 0) goto L23
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L23
        L20:
            r0 = move-exception
            r10 = r0
            goto L3f
        L23:
            monitor-exit(r9)
            return r11
        L25:
            r10 = r0
        L26:
            if (r10 == 0) goto L41
        L28:
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L41
        L2c:
            r10 = r0
        L2d:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L33
            if (r10 == 0) goto L41
            goto L28
        L33:
            r0 = move-exception
            r11 = r0
            if (r10 == 0) goto L3a
            r10.close()     // Catch: java.lang.Throwable -> L20
        L3a:
            throw r11     // Catch: java.lang.Throwable -> L20
        L3b:
            r10 = r0
        L3c:
            if (r10 == 0) goto L41
            goto L28
        L3f:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L20
            throw r10
        L41:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0.om.o0(java.lang.String, java.lang.String):java.util.List");
    }

    private synchronized boolean m(String str, String str2, String str3) {
        Cursor cursorQuery = n().query(o.o, new String[]{"key"}, "key=? AND type=? AND lastupdatetime=?", new String[]{str, str3, str2}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }

    public final synchronized long o(String str, String str2, String str3) {
        if (o0() == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("key", str);
            contentValues.put("type", str3);
            contentValues.put("value", str2);
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            contentValues.put(o.oo, sb.toString());
            if (m(str, str3)) {
                return o0().update(o.o, contentValues, "key = ? AND type = ?", new String[]{str, str3});
            }
            return o0().insert(o.o, null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028 A[Catch: all -> 0x0020, PHI: r10
  0x0028: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0026, B:19:0x0030, B:27:0x003d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x001c, B:15:0x0028, B:23:0x0036, B:24:0x0039, B:18:0x002d), top: B:35:0x0002, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized java.util.List<com.thinkup.core.common.on.o0oo> m(java.lang.String r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.n()     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L3a
            java.lang.String r2 = "sdkconfig"
            java.lang.String r4 = "type = ?"
            java.lang.String[] r5 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L3a
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L3a
            java.util.List r0 = r9.o(r10)     // Catch: java.lang.Throwable -> L26 java.lang.OutOfMemoryError -> L2d java.lang.Exception -> L3b
            if (r10 == 0) goto L23
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L23
        L20:
            r0 = move-exception
            r10 = r0
            goto L3e
        L23:
            monitor-exit(r9)
            return r0
        L25:
            r10 = r0
        L26:
            if (r10 == 0) goto L40
        L28:
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L40
        L2c:
            r10 = r0
        L2d:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L33
            if (r10 == 0) goto L40
            goto L28
        L33:
            r0 = move-exception
            if (r10 == 0) goto L39
            r10.close()     // Catch: java.lang.Throwable -> L20
        L39:
            throw r0     // Catch: java.lang.Throwable -> L20
        L3a:
            r10 = r0
        L3b:
            if (r10 == 0) goto L40
            goto L28
        L3e:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L20
            throw r10
        L40:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0.om.m(java.lang.String):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028 A[Catch: all -> 0x0020, PHI: r10
  0x0028: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0026, B:19:0x0030, B:28:0x003e] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x001c, B:15:0x0028, B:24:0x0037, B:25:0x003a, B:18:0x002d), top: B:36:0x0002, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized java.util.List<com.thinkup.core.common.on.o0oo> n(java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.n()     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L3b
            java.lang.String r2 = "sdkconfig"
            java.lang.String r4 = "key = ? and type = ? and lastupdatetime = ?"
            java.lang.String[] r5 = new java.lang.String[]{r10, r12, r11}     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L3b
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L3b
            java.util.List r11 = r9.o(r10)     // Catch: java.lang.Throwable -> L26 java.lang.OutOfMemoryError -> L2d java.lang.Exception -> L3c
            if (r10 == 0) goto L23
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L23
        L20:
            r0 = move-exception
            r10 = r0
            goto L3f
        L23:
            monitor-exit(r9)
            return r11
        L25:
            r10 = r0
        L26:
            if (r10 == 0) goto L41
        L28:
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L41
        L2c:
            r10 = r0
        L2d:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L33
            if (r10 == 0) goto L41
            goto L28
        L33:
            r0 = move-exception
            r11 = r0
            if (r10 == 0) goto L3a
            r10.close()     // Catch: java.lang.Throwable -> L20
        L3a:
            throw r11     // Catch: java.lang.Throwable -> L20
        L3b:
            r10 = r0
        L3c:
            if (r10 == 0) goto L41
            goto L28
        L3f:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L20
            throw r10
        L41:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0.om.n(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    private synchronized long o(o0oo o0ooVar) {
        if (o0() == null || o0ooVar == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("key", o0ooVar.m());
            contentValues.put("type", o0ooVar.n());
            contentValues.put("value", o0ooVar.o0());
            contentValues.put(o.oo, o0ooVar.o());
            if (m(o0ooVar.m(), o0ooVar.o(), o0ooVar.n())) {
                return o0().update(o.o, contentValues, "key = ? AND type = ? AND lastupdatetime = ?  ", new String[]{o0ooVar.m(), o0ooVar.n(), o0ooVar.o()});
            }
            return o0().insert(o.o, null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    private synchronized List<o0oo> o(Cursor cursor) {
        if (cursor != null) {
            try {
                if (cursor.getCount() > 0) {
                    ArrayList arrayList = new ArrayList();
                    while (cursor.moveToNext()) {
                        o0oo o0ooVar = new o0oo();
                        o0ooVar.m(cursor.getString(cursor.getColumnIndex("key")));
                        o0ooVar.n(cursor.getString(cursor.getColumnIndex("type")));
                        o0ooVar.o0(cursor.getString(cursor.getColumnIndex("value")));
                        o0ooVar.o(cursor.getString(cursor.getColumnIndex(o.oo)));
                        arrayList.add(o0ooVar);
                    }
                    cursor.close();
                    return arrayList;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return null;
    }

    private synchronized void o(String str) {
        try {
            if (o0() == null) {
                return;
            }
            o0().delete(o.o, "lastupdatetime< ? and type = ?", new String[]{str, o0oo.o.o});
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028 A[Catch: all -> 0x0020, PHI: r10
  0x0028: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0026, B:19:0x0030, B:28:0x003e] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x001c, B:15:0x0028, B:24:0x0037, B:25:0x003a, B:18:0x002d), top: B:36:0x0002, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized java.util.List<com.thinkup.core.common.on.o0oo> o(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.n()     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L3b
            java.lang.String r2 = "sdkconfig"
            java.lang.String r4 = "key = ? and type = ?"
            java.lang.String[] r5 = new java.lang.String[]{r10, r11}     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L3b
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L25 java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L3b
            java.util.List r11 = r9.o(r10)     // Catch: java.lang.Throwable -> L26 java.lang.OutOfMemoryError -> L2d java.lang.Exception -> L3c
            if (r10 == 0) goto L23
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L23
        L20:
            r0 = move-exception
            r10 = r0
            goto L3f
        L23:
            monitor-exit(r9)
            return r11
        L25:
            r10 = r0
        L26:
            if (r10 == 0) goto L41
        L28:
            r10.close()     // Catch: java.lang.Throwable -> L20
            goto L41
        L2c:
            r10 = r0
        L2d:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L33
            if (r10 == 0) goto L41
            goto L28
        L33:
            r0 = move-exception
            r11 = r0
            if (r10 == 0) goto L3a
            r10.close()     // Catch: java.lang.Throwable -> L20
        L3a:
            throw r11     // Catch: java.lang.Throwable -> L20
        L3b:
            r10 = r0
        L3c:
            if (r10 == 0) goto L41
            goto L28
        L3f:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L20
            throw r10
        L41:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0.om.o(java.lang.String, java.lang.String):java.util.List");
    }
}
