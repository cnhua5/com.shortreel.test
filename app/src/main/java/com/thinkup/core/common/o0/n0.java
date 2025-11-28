package com.thinkup.core.common.o0;

import android.content.ContentValues;
import android.database.Cursor;
import com.thinkup.core.common.on.mn0;

/* loaded from: classes7.dex */
public class n0 extends n<mn0> {
    private static volatile n0 m = null;
    private static final String o = "com.thinkup.core.common.o0.n0";
    private int n;
    private int o0;

    public static class o {
        public static final String m = "inspect_id";
        public static final String m0 = "ALTER TABLE inspect_info ADD COLUMN inspect_result INTEGER DEFAULT 1";
        public static final String mo = "ALTER TABLE inspect_info DROP COLUMN pgk_name";
        public static final String n = "update_time";
        public static final String o = "inspect_info";
        public static final String o0 = "inspect_result";
        public static final String om = "CREATE TABLE IF NOT EXISTS inspect_info(inspect_id TEXT, inspect_result INTEGER, pgk_name TEXT, update_time INTEGER )";
        public static final String on = "CREATE TABLE IF NOT EXISTS inspect_info(inspect_id TEXT, update_time INTEGER )";
        public static final String oo = "pgk_name";
    }

    private n0(o0 o0Var) {
        super(o0Var);
        this.n = 500;
        this.o0 = -1627869184;
    }

    private synchronized void m(String str) {
        try {
            o0().delete(o.o, "inspect_id = ? ", new String[]{str});
        } catch (Throwable unused) {
        }
    }

    public static n0 o(o0 o0Var) {
        if (m == null) {
            synchronized (n0.class) {
                try {
                    if (m == null) {
                        m = new n0(o0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069 A[Catch: all -> 0x0065, DONT_GENERATE, PHI: r1
  0x0069: PHI (r1v6 android.database.Cursor) = 
  (r1v3 android.database.Cursor)
  (r1v4 android.database.Cursor)
  (r1v5 android.database.Cursor)
  (r1v8 android.database.Cursor)
 binds: [B:26:0x006e, B:30:0x0075, B:38:0x0082, B:22:0x0067] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:17:0x0060, B:23:0x0069, B:34:0x007b, B:35:0x007e, B:29:0x0072), top: B:49:0x0002, inners: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized java.util.List<com.thinkup.core.common.on.mn0> m() {
        /*
            r10 = this;
            monitor-enter(r10)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r10.n()     // Catch: java.lang.Throwable -> L6d java.lang.OutOfMemoryError -> L71 java.lang.Exception -> L7f
            java.lang.String r2 = "inspect_info"
            r8 = 0
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6d java.lang.OutOfMemoryError -> L71 java.lang.Exception -> L7f
            if (r1 == 0) goto L67
            int r2 = r1.getCount()     // Catch: java.lang.Throwable -> L6e java.lang.OutOfMemoryError -> L72 java.lang.Exception -> L80
            if (r2 <= 0) goto L67
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L6e java.lang.OutOfMemoryError -> L72 java.lang.Exception -> L80
            r2.<init>()     // Catch: java.lang.Throwable -> L6e java.lang.OutOfMemoryError -> L72 java.lang.Exception -> L80
        L20:
            boolean r3 = r1.moveToNext()     // Catch: java.lang.Throwable -> L6e java.lang.OutOfMemoryError -> L72 java.lang.Exception -> L80
            if (r3 == 0) goto L5d
            com.thinkup.core.common.on.mn0 r3 = new com.thinkup.core.common.on.mn0     // Catch: java.lang.Throwable -> L20
            r3.<init>()     // Catch: java.lang.Throwable -> L20
            java.lang.String r4 = "inspect_id"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L20
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> L20
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L20
            if (r5 == 0) goto L3c
            goto L20
        L3c:
            java.lang.String r5 = "inspect_result"
            int r5 = r1.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L20
            int r5 = r1.getInt(r5)     // Catch: java.lang.Throwable -> L20
            java.lang.String r6 = "update_time"
            int r6 = r1.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L20
            long r6 = r1.getLong(r6)     // Catch: java.lang.Throwable -> L20
            r3.o(r4)     // Catch: java.lang.Throwable -> L20
            r3.o(r5)     // Catch: java.lang.Throwable -> L20
            r3.o(r6)     // Catch: java.lang.Throwable -> L20
            r2.add(r3)     // Catch: java.lang.Throwable -> L20
            goto L20
        L5d:
            r1.close()     // Catch: java.lang.Throwable -> L6e java.lang.OutOfMemoryError -> L72 java.lang.Exception -> L80
            r1.close()     // Catch: java.lang.Throwable -> L65
            monitor-exit(r10)
            return r2
        L65:
            r0 = move-exception
            goto L83
        L67:
            if (r1 == 0) goto L85
        L69:
            r1.close()     // Catch: java.lang.Throwable -> L65
            goto L85
        L6d:
            r1 = r0
        L6e:
            if (r1 == 0) goto L85
            goto L69
        L71:
            r1 = r0
        L72:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L78
            if (r1 == 0) goto L85
            goto L69
        L78:
            r0 = move-exception
            if (r1 == 0) goto L7e
            r1.close()     // Catch: java.lang.Throwable -> L65
        L7e:
            throw r0     // Catch: java.lang.Throwable -> L65
        L7f:
            r1 = r0
        L80:
            if (r1 == 0) goto L85
            goto L69
        L83:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L65
            throw r0
        L85:
            monitor-exit(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0.n0.m():java.util.List");
    }

    public final synchronized long o(String str, boolean z) {
        if (o0() == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(o.m, str);
            contentValues.put(o.o0, Integer.valueOf(z ? 1 : 2));
            contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
            if (o(str)) {
                return o0().update(o.o, contentValues, "inspect_id = ? ", new String[]{str});
            }
            return o0().insert(o.o, null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    private synchronized boolean o(String str) {
        Cursor cursorQuery;
        if (str == null) {
            return false;
        }
        try {
            cursorQuery = n().query(o.o, new String[]{o.m}, "inspect_id=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.close();
                        cursorQuery.close();
                        return true;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return false;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }

    public final synchronized void o() {
        Cursor cursorQuery = null;
        long j = -1;
        try {
            cursorQuery = n().query(o.o, null, null, null, null, null, "update_time DESC", String.valueOf(this.n));
            if (cursorQuery != null && cursorQuery.getCount() >= this.n) {
                cursorQuery.moveToLast();
                j = cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                cursorQuery.close();
            }
        } catch (Exception unused) {
            if (cursorQuery != null) {
            }
        } catch (OutOfMemoryError unused2) {
            long j2 = j;
            Cursor cursor = cursorQuery;
            try {
                System.gc();
                j = j2;
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        } catch (Throwable unused3) {
            if (cursorQuery != null) {
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.o0;
        if (j == 0 || j > jCurrentTimeMillis) {
            j = jCurrentTimeMillis;
        }
        if (j > 0) {
            try {
                o0().delete(o.o, "update_time<?", new String[]{String.valueOf(j)});
            } catch (Throwable unused4) {
            }
        }
    }
}
