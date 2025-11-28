package com.thinkup.core.common.o0;

import android.content.ContentValues;
import android.database.Cursor;
import com.thinkup.core.common.on.mmo;

/* loaded from: classes7.dex */
public class mn extends n<mmo> {
    private static mn m = null;
    private static final String o = "com.thinkup.core.common.o0.mn";
    private int n;

    public static class o {
        public static final String m = "id";
        public static final String m0 = "extra";
        public static final String mo = "CREATE TABLE IF NOT EXISTS request_info(id TEXT, req_type INTEGER, req_url TEXT, req_head TEXT, req_content TEXT, time INTEGER, extra TEXT )";
        public static final String n = "req_type";
        public static final String o = "request_info";
        public static final String o0 = "req_url";
        public static final String om = "req_content";
        public static final String on = "time";
        public static final String oo = "req_head";
    }

    private mn(o0 o0Var) {
        super(o0Var);
        this.n = 1000;
    }

    private synchronized void m() {
        try {
            if (o0() == null) {
                return;
            }
            o0().delete(o.o, null, null);
        } catch (Exception unused) {
        }
    }

    public static mn o(o0 o0Var) {
        if (m == null) {
            synchronized (mn.class) {
                try {
                    if (m == null) {
                        m = new mn(o0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final synchronized int m(mmo mmoVar) {
        if (o0() == null || mmoVar == null) {
            return -1;
        }
        try {
            return o0().delete(o.o, "id=?", new String[]{mmoVar.o});
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final synchronized long o(mmo mmoVar) {
        Throwable th;
        Cursor cursorQuery;
        if (o0() == null) {
            return -1L;
        }
        Cursor cursor = null;
        try {
            cursorQuery = n().query(o.o, null, null, null, null, null, null);
            try {
                if (cursorQuery.getCount() >= this.n) {
                    m();
                }
            } catch (Exception unused) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", mmoVar.o);
                contentValues.put("req_type", Integer.valueOf(mmoVar.m));
                contentValues.put("req_url", mmoVar.o0);
                contentValues.put("req_head", mmoVar.n);
                contentValues.put(o.om, mmoVar.oo);
                contentValues.put("time", Long.valueOf(mmoVar.om));
                contentValues.put("extra", mmoVar.on);
                return o0().insert(o.o, null, contentValues);
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    try {
                        cursor.close();
                        throw th;
                    } catch (Exception unused2) {
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception unused3) {
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            cursorQuery.close();
        } catch (Exception unused4) {
        }
        try {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("id", mmoVar.o);
            contentValues2.put("req_type", Integer.valueOf(mmoVar.m));
            contentValues2.put("req_url", mmoVar.o0);
            contentValues2.put("req_head", mmoVar.n);
            contentValues2.put(o.om, mmoVar.oo);
            contentValues2.put("time", Long.valueOf(mmoVar.om));
            contentValues2.put("extra", mmoVar.on);
            return o0().insert(o.o, null, contentValues2);
        } catch (Exception unused5) {
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0099 A[Catch: all -> 0x008d, PHI: r1
  0x0099: PHI (r1v5 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:23:0x0097, B:28:0x00a1, B:36:0x00ae] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #7 {, blocks: (B:13:0x0088, B:19:0x0091, B:24:0x0099, B:32:0x00a7, B:33:0x00aa, B:27:0x009e), top: B:46:0x0002, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized java.util.List<com.thinkup.core.common.on.mmo> o() {
        /*
            r10 = this;
            monitor-enter(r10)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r10.n()     // Catch: java.lang.Throwable -> L96 java.lang.OutOfMemoryError -> L9d java.lang.Exception -> Lab
            java.lang.String r2 = "request_info"
            java.lang.String r8 = "time"
            java.lang.String r9 = "10"
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L96 java.lang.OutOfMemoryError -> L9d java.lang.Exception -> Lab
            if (r1 == 0) goto L8f
            int r2 = r1.getCount()     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            if (r2 <= 0) goto L8f
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r2.<init>()     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
        L22:
            boolean r3 = r1.moveToNext()     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            if (r3 == 0) goto L85
            com.thinkup.core.common.on.mmo r3 = new com.thinkup.core.common.on.mmo     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r3.<init>()     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r4 = "id"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r3.o = r4     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r4 = "req_type"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            int r4 = r1.getInt(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r3.m = r4     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r4 = "req_url"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r3.o0 = r4     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r4 = "req_head"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r3.n = r4     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r4 = "req_content"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r3.oo = r4     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r4 = "time"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            long r4 = r1.getLong(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r3.om = r4     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r4 = "extra"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r3.on = r4     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r2.add(r3)     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            goto L22
        L85:
            r1.close()     // Catch: java.lang.Throwable -> L97 java.lang.OutOfMemoryError -> L9e java.lang.Exception -> Lac
            r1.close()     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r10)
            return r2
        L8d:
            r0 = move-exception
            goto Laf
        L8f:
            if (r1 == 0) goto L94
            r1.close()     // Catch: java.lang.Throwable -> L8d
        L94:
            monitor-exit(r10)
            return r0
        L96:
            r1 = r0
        L97:
            if (r1 == 0) goto Lb1
        L99:
            r1.close()     // Catch: java.lang.Throwable -> L8d
            goto Lb1
        L9d:
            r1 = r0
        L9e:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto Lb1
            goto L99
        La4:
            r0 = move-exception
            if (r1 == 0) goto Laa
            r1.close()     // Catch: java.lang.Throwable -> L8d
        Laa:
            throw r0     // Catch: java.lang.Throwable -> L8d
        Lab:
            r1 = r0
        Lac:
            if (r1 == 0) goto Lb1
            goto L99
        Laf:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L8d
            throw r0
        Lb1:
            monitor-exit(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0.mn.o():java.util.List");
    }
}
