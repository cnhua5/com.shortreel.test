package com.thinkup.core.common.o0;

import android.content.ContentValues;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class mo extends n<com.thinkup.core.common.o.n0> {
    private static volatile mo n;
    private final long m;
    private final String o;

    public static class o {
        public static final String m = "dsp_id";
        public static final String m0 = "CREATE TABLE IF NOT EXISTS dsp_offer_show_record(dsp_id TEXT ,dsp_offer_id TEXT ,show_limit INTEGER ,show_count INTEGER ,create_time INTEGER ,last_update_time INTEGER)";
        public static final String n = "dsp_offer_id";
        public static final String o = "dsp_offer_show_record";
        public static final String o0 = "show_limit";
        public static final String om = "create_time";
        public static final String on = "last_update_time";
        public static final String oo = "show_count";
    }

    private mo(o0 o0Var) {
        super(o0Var);
        this.o = mo.class.getName();
        this.m = 86400000L;
    }

    public static mo o(o0 o0Var) {
        if (n == null) {
            synchronized (mo.class) {
                try {
                    if (n == null) {
                        n = new mo(o0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    public final synchronized long m(com.thinkup.core.common.o.n0 n0Var) {
        if (o0() == null) {
            return -1L;
        }
        if (n0Var.n() <= 0) {
            return -1L;
        }
        com.thinkup.core.common.o.n0 n0VarO = o(n0Var.o(), n0Var.m());
        if (n0VarO != null) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("dsp_id", n0Var.o());
                contentValues.put("dsp_offer_id", n0Var.m());
                contentValues.put(o.o0, Integer.valueOf(n0Var.n()));
                contentValues.put("show_count", Integer.valueOf(n0VarO.o0() + 1));
                contentValues.put("last_update_time", Long.valueOf(System.currentTimeMillis()));
                n0Var.o();
                n0Var.m();
                n0VarO.o0();
                n0Var.n();
                return o0().update(o.o, contentValues, "dsp_id = ? and dsp_offer_id = ? ", new String[]{n0Var.o(), n0Var.m()});
            } catch (Exception unused) {
            }
        }
        return -1L;
    }

    public final synchronized long o(com.thinkup.core.common.o.n0 n0Var) {
        if (o0() == null) {
            return -1L;
        }
        if (n0Var.n() <= 0) {
            return -1L;
        }
        if (o(n0Var.o(), n0Var.m()) == null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("dsp_id", n0Var.o());
            contentValues.put("dsp_offer_id", n0Var.m());
            contentValues.put(o.o0, Integer.valueOf(n0Var.n()));
            contentValues.put("show_count", (Integer) 0);
            contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("last_update_time", Long.valueOf(System.currentTimeMillis()));
            n0Var.o();
            n0Var.m();
            return o0().insert(o.o, null, contentValues);
        }
        n0Var.o();
        n0Var.m();
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032 A[Catch: all -> 0x002f, PHI: r10
  0x0032: PHI (r10v8 android.database.Cursor) = 
  (r10v5 android.database.Cursor)
  (r10v6 android.database.Cursor)
  (r10v7 android.database.Cursor)
  (r10v9 android.database.Cursor)
 binds: [B:16:0x0037, B:20:0x003e, B:29:0x004c, B:6:0x0021] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #7 {, blocks: (B:8:0x002a, B:13:0x0032, B:25:0x0045, B:26:0x0048, B:19:0x003b), top: B:39:0x0002, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized com.thinkup.core.common.o.n0 o(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.n()     // Catch: java.lang.Throwable -> L36 java.lang.OutOfMemoryError -> L3a java.lang.Exception -> L49
            java.lang.String r2 = "dsp_offer_show_record"
            java.lang.String r4 = "dsp_id = ?  AND dsp_offer_id = ? "
            java.lang.String[] r5 = new java.lang.String[]{r10, r11}     // Catch: java.lang.Throwable -> L36 java.lang.OutOfMemoryError -> L3a java.lang.Exception -> L49
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L36 java.lang.OutOfMemoryError -> L3a java.lang.Exception -> L49
            java.util.List r11 = r9.o(r10)     // Catch: java.lang.Throwable -> L37 java.lang.OutOfMemoryError -> L3b java.lang.Exception -> L4a
            r10.close()     // Catch: java.lang.Throwable -> L37 java.lang.OutOfMemoryError -> L3b java.lang.Exception -> L4a
            int r1 = r11.size()     // Catch: java.lang.Throwable -> L37 java.lang.OutOfMemoryError -> L3b java.lang.Exception -> L4a
            if (r1 <= 0) goto L32
            r1 = 0
            java.lang.Object r11 = r11.get(r1)     // Catch: java.lang.Throwable -> L37 java.lang.OutOfMemoryError -> L3b java.lang.Exception -> L4a
            com.thinkup.core.common.o.n0 r11 = (com.thinkup.core.common.o.n0) r11     // Catch: java.lang.Throwable -> L37 java.lang.OutOfMemoryError -> L3b java.lang.Exception -> L4a
            r10.close()     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r9)
            return r11
        L2f:
            r0 = move-exception
            r10 = r0
            goto L4d
        L32:
            r10.close()     // Catch: java.lang.Throwable -> L2f
            goto L4f
        L36:
            r10 = r0
        L37:
            if (r10 == 0) goto L4f
            goto L32
        L3a:
            r10 = r0
        L3b:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L41
            if (r10 == 0) goto L4f
            goto L32
        L41:
            r0 = move-exception
            r11 = r0
            if (r10 == 0) goto L48
            r10.close()     // Catch: java.lang.Throwable -> L2f
        L48:
            throw r11     // Catch: java.lang.Throwable -> L2f
        L49:
            r10 = r0
        L4a:
            if (r10 == 0) goto L4f
            goto L32
        L4d:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L2f
            throw r10
        L4f:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0.mo.o(java.lang.String, java.lang.String):com.thinkup.core.common.o.n0");
    }

    private synchronized List<com.thinkup.core.common.o.n0> o(Cursor cursor) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if (cursor != null) {
            if (cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    try {
                        com.thinkup.core.common.o.n0 n0Var = new com.thinkup.core.common.o.n0();
                        n0Var.o(cursor.getString(cursor.getColumnIndex("dsp_id")));
                        n0Var.m(cursor.getString(cursor.getColumnIndex("dsp_offer_id")));
                        n0Var.o(cursor.getInt(cursor.getColumnIndex(o.o0)));
                        n0Var.m(cursor.getInt(cursor.getColumnIndex("show_count")));
                        arrayList.add(n0Var);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return arrayList;
    }

    public final synchronized List<com.thinkup.core.common.o.mm> o(int i) {
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            return arrayList;
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = n().query(o.o, null, "show_count > show_limit", null, null, null, "last_update_time DESC", String.valueOf(i));
                List<com.thinkup.core.common.o.n0> listO = o(cursorQuery);
                listO.size();
                cursorQuery.close();
                arrayList.addAll(listO);
            } catch (Exception unused) {
                if (cursorQuery != null) {
                }
            } catch (OutOfMemoryError unused2) {
                System.gc();
                if (cursorQuery != null) {
                }
            } catch (Throwable unused3) {
                if (cursorQuery != null) {
                }
            }
            cursorQuery.close();
            return arrayList;
        } finally {
        }
    }

    public final void o() {
        try {
            String str = "create_time < " + (System.currentTimeMillis() - 86400000);
            if (o0() == null) {
                return;
            }
            o0().delete(o.o, str, null);
        } catch (Exception unused) {
        }
    }
}
