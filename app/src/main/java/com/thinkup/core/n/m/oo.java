package com.thinkup.core.n.m;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.thinkup.core.common.n.o0n;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class oo extends com.thinkup.core.common.o0.n<com.thinkup.core.n.o.o> {
    private static final int m = 50;
    private static volatile oo n = null;
    private static final String o = "PlacementStatisticsDao";

    public static class o {
        public static final String m = "type";
        public static final String m0 = "price";
        public static final String mm = "ps_id";
        public static final String mn = "segment_id";
        public static final String mo = "record_time";
        public static final String n = "placement_id";
        public static final String n0 = "CREATE TABLE IF NOT EXISTS user_value_placement(type INTEGER, placement_id TEXT, request_id TEXT, network_firm_id INTEGER, ad_source_id TEXT, dsp_id TEXT, price DOUBLE, record_time INTEGER, ps_id TEXT )";
        public static final String nm = "CREATE INDEX placement_id ON user_value_placement (placement_id)";
        public static final String no = "ALTER TABLE user_value_placement ADD COLUMN segment_id INTEGER";
        public static final String o = "user_value_placement";
        public static final String o0 = "request_id";
        public static final String om = "ad_source_id";
        public static final String on = "dsp_id";
        public static final String oo = "network_firm_id";
    }

    private oo(com.thinkup.core.common.o0.o0 o0Var) {
        super(o0Var);
    }

    public static oo o() {
        if (n == null) {
            synchronized (oo.class) {
                try {
                    if (n == null) {
                        n = new oo(com.thinkup.core.common.o0.oo.o(o0n.m().on()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    public final synchronized void o(com.thinkup.core.n.o.o oVar) {
        int iMn = oVar.mn();
        Cursor cursor = null;
        try {
            try {
                String strMm = oVar.mm();
                String strM = oVar.m();
                SQLiteDatabase sQLiteDatabaseO0 = o0();
                ContentValues contentValues = new ContentValues();
                contentValues.put("type", Integer.valueOf(iMn));
                contentValues.put("placement_id", strMm);
                contentValues.put("request_id", strM);
                contentValues.put("ad_source_id", oVar.o0());
                contentValues.put("network_firm_id", Integer.valueOf(oVar.n()));
                contentValues.put("dsp_id", oVar.oo());
                contentValues.put("price", Double.valueOf(oVar.om()));
                contentValues.put(o.mo, Long.valueOf(oVar.on()));
                contentValues.put("ps_id", oVar.m0());
                contentValues.put("segment_id", Integer.valueOf(oVar.o()));
                Cursor cursorQuery = n().query(o.o, new String[]{"placement_id", "request_id"}, "placement_id=? AND request_id=? AND type=?", new String[]{strMm, strM, String.valueOf(iMn)}, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    cursorQuery.close();
                    o0().update(o.o, contentValues, "placement_id = ? AND request_id = ? AND type = ?", new String[]{strMm, strM, String.valueOf(iMn)});
                    return;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                Cursor cursorQuery2 = sQLiteDatabaseO0.query(o.o, new String[]{o.mo}, "type = ? AND placement_id = ?", new String[]{String.valueOf(iMn), strMm}, null, null, "record_time ASC");
                try {
                    if (cursorQuery2.getCount() > 50) {
                        long j = cursorQuery2.moveToNext() ? cursorQuery2.getLong(cursorQuery2.getColumnIndexOrThrow(o.mo)) : 0L;
                        if (j != 0) {
                            sQLiteDatabaseO0.delete(o.o, "record_time = ?", new String[]{String.valueOf(j)});
                        }
                    }
                    sQLiteDatabaseO0.insertOrThrow(o.o, null, contentValues);
                    Thread.currentThread().getName();
                    cursorQuery2.close();
                } catch (Exception e) {
                    e = e;
                    cursor = cursorQuery2;
                    e.getMessage();
                    Thread.currentThread().getName();
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean o(String str, String str2, int i) {
        Cursor cursorQuery = n().query(o.o, new String[]{"placement_id", "request_id"}, "placement_id=? AND request_id=? AND type=?", new String[]{str, str2, String.valueOf(i)}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery == null) {
            return false;
        }
        cursorQuery.close();
        return false;
    }

    public final synchronized List<com.thinkup.core.n.o.o> o(String str, int i, long j, int i2) {
        ArrayList arrayList;
        String[] strArr;
        String str2;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                if (i == -1) {
                    strArr = new String[]{str, String.valueOf(j), "0"};
                    str2 = "placement_id = ? AND record_time > ? AND price > ?";
                } else {
                    strArr = new String[]{str, String.valueOf(i), String.valueOf(j), "0"};
                    str2 = "placement_id = ? AND segment_id = ? AND record_time > ? AND price > ?";
                }
                cursorQuery = n().query(o.o, null, str2, strArr, null, null, null, String.valueOf(i2));
                while (cursorQuery.moveToNext()) {
                    arrayList.add(o(cursorQuery));
                    Thread.currentThread().getName();
                }
                cursorQuery.close();
            } catch (Exception e) {
                e.getMessage();
                Thread.currentThread().getName();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            }
        } finally {
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064 A[Catch: all -> 0x0048, TRY_ENTER, TryCatch #2 {, blocks: (B:13:0x0043, B:28:0x0064, B:29:0x0067, B:24:0x005d), top: B:33:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[Catch: all -> 0x0048, SYNTHETIC, TryCatch #2 {, blocks: (B:13:0x0043, B:28:0x0064, B:29:0x0067, B:24:0x005d), top: B:33:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized java.util.List<com.thinkup.core.n.o.o> o(int r12, java.lang.String r13, int r14) {
        /*
            r11 = this;
            monitor-enter(r11)
            r1 = 0
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            r0.<init>()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            android.database.sqlite.SQLiteDatabase r2 = r11.n()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            java.lang.String r5 = "type = ? AND placement_id = ?"
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            java.lang.String[] r6 = new java.lang.String[]{r12, r13}     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            java.lang.String r9 = "record_time DESC"
            java.lang.String r3 = "user_value_placement"
            java.lang.String r10 = java.lang.String.valueOf(r14)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            r4 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r12 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
        L24:
            boolean r13 = r12.moveToNext()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            if (r13 == 0) goto L39
            com.thinkup.core.n.o.o r13 = o(r12)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            r0.add(r13)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            goto L24
        L32:
            r0 = move-exception
            r13 = r0
            r1 = r12
            goto L62
        L36:
            r0 = move-exception
            r13 = r0
            goto L51
        L39:
            r0.size()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            java.lang.Thread r13 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            r13.getId()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            r12.close()     // Catch: java.lang.Throwable -> L48
            monitor-exit(r11)
            return r0
        L48:
            r0 = move-exception
            r12 = r0
            goto L68
        L4b:
            r0 = move-exception
            r13 = r0
            goto L62
        L4e:
            r0 = move-exception
            r13 = r0
            r12 = r1
        L51:
            r13.getMessage()     // Catch: java.lang.Throwable -> L32
            java.lang.Thread r13 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L32
            r13.getName()     // Catch: java.lang.Throwable -> L32
            if (r12 == 0) goto L60
            r12.close()     // Catch: java.lang.Throwable -> L48
        L60:
            monitor-exit(r11)
            return r1
        L62:
            if (r1 == 0) goto L67
            r1.close()     // Catch: java.lang.Throwable -> L48
        L67:
            throw r13     // Catch: java.lang.Throwable -> L48
        L68:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L48
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.n.m.oo.o(int, java.lang.String, int):java.util.List");
    }

    private static com.thinkup.core.n.o.o o(Cursor cursor) {
        com.thinkup.core.n.o.o oVar = new com.thinkup.core.n.o.o();
        int i = cursor.getInt(cursor.getColumnIndexOrThrow("type"));
        String string = cursor.getString(cursor.getColumnIndexOrThrow("placement_id"));
        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("request_id"));
        int i2 = cursor.getInt(cursor.getColumnIndexOrThrow("network_firm_id"));
        String string3 = cursor.getString(cursor.getColumnIndexOrThrow("ad_source_id"));
        String string4 = cursor.getString(cursor.getColumnIndexOrThrow("dsp_id"));
        double d = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
        long j = cursor.getLong(cursor.getColumnIndexOrThrow(o.mo));
        String string5 = cursor.getString(cursor.getColumnIndexOrThrow("ps_id"));
        int i3 = cursor.getInt(cursor.getColumnIndexOrThrow("segment_id"));
        oVar.n(i);
        oVar.oo(string);
        oVar.o(string2);
        oVar.m(i2);
        oVar.m(string3);
        oVar.n(string4);
        oVar.o(d);
        oVar.o(j);
        oVar.o0(string5);
        oVar.o(i3);
        return oVar;
    }

    public final synchronized void o(String str) {
        try {
            o0().delete(o.o, "placement_id = ?", new String[]{str});
        } catch (Exception e) {
            e.getMessage();
            Thread.currentThread().getName();
        }
    }

    public final synchronized double[] o(String[] strArr, String str) {
        double[] dArr;
        dArr = new double[2];
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = n().query(str, strArr, null, null, null, null, null, null);
                if (cursorQuery.moveToNext()) {
                    dArr[0] = cursorQuery.getDouble(0);
                    dArr[1] = cursorQuery.getInt(1);
                }
            } catch (Exception e) {
                e.getMessage();
                Thread.currentThread().getName();
                if (cursorQuery != null) {
                }
            }
            cursorQuery.close();
        } finally {
        }
        return dArr;
    }
}
