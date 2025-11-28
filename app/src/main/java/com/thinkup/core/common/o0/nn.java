package com.thinkup.core.common.o0;

import android.content.ContentValues;
import android.database.Cursor;
import com.thinkup.core.common.on.non;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class nn extends n<non> {
    private static nn m;
    private final String o;

    public static class o {
        public static final String m = "adsource_id";
        public static final String m0 = "CREATE TABLE IF NOT EXISTS offer_action_record(adsource_id TEXT ,type INTEGER ,unit_id TEXT ,click_count INTEGER ,show_count INTEGER ,expire_time INTEGER )";
        public static final String n = "type";
        public static final String o = "offer_action_record";
        public static final String o0 = "unit_id";
        public static final String om = "show_count";
        public static final String on = "expire_time";
        public static final String oo = "click_count";
    }

    private nn(o0 o0Var) {
        super(o0Var);
        this.o = nn.class.getName();
    }

    private static String m(int i) {
        if (i <= 0) {
            throw new RuntimeException("No placeholders");
        }
        StringBuilder sb = new StringBuilder((i * 2) - 1);
        sb.append("?");
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(",?");
        }
        return sb.toString();
    }

    private boolean n(String str, int i, String str2) {
        Cursor cursorQuery = n().query(o.o, null, "adsource_id = ? and type = ? and unit_id = ?", new String[]{str, String.valueOf(i), str2}, null, null, null);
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

    public static nn o(o0 o0Var) {
        if (m == null) {
            synchronized (nn.class) {
                try {
                    if (m == null) {
                        m = new nn(o0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private synchronized long m(String str, int i, String str2) {
        try {
            if (o0() == null) {
                return -1L;
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("adsource_id", str);
                contentValues.put("type", Integer.valueOf(i));
                contentValues.put("unit_id", str2);
                non nonVarO = o(i, str2);
                if (nonVarO != null) {
                    contentValues.put(o.oo, Integer.valueOf(nonVarO.o0()));
                    contentValues.put("show_count", Integer.valueOf(nonVarO.n()));
                    contentValues.put(o.on, Long.valueOf(nonVarO.m()));
                } else {
                    contentValues.put(o.oo, (Integer) 0);
                    contentValues.put("show_count", (Integer) 0);
                    contentValues.put(o.on, (Integer) (-1));
                }
                return o0().insert(o.o, null, contentValues);
            } catch (Exception unused) {
                return -1L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void o(int i, String str, int i2, int i3) {
        non nonVarO = o(i, str);
        if (nonVarO != null) {
            nonVarO.m(nonVarO.o0() + i2);
            nonVarO.o(nonVarO.n() + i3);
            o(nonVarO);
        }
    }

    public final synchronized void o(int i, String str, long j) {
        non nonVarO = o(i, str);
        if (nonVarO != null) {
            nonVarO.o(j);
            o(nonVarO);
        }
    }

    public final synchronized List<non> o(int i) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = n().query(o.o, null, "type = ? and expire_time > ?", new String[]{String.valueOf(i), String.valueOf(System.currentTimeMillis())}, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    while (cursorQuery.moveToNext()) {
                        non nonVar = new non(i, cursorQuery.getString(cursorQuery.getColumnIndex("unit_id")));
                        nonVar.m(cursorQuery.getInt(cursorQuery.getColumnIndex(o.oo)));
                        nonVar.o(cursorQuery.getInt(cursorQuery.getColumnIndex("show_count")));
                        nonVar.o(cursorQuery.getLong(cursorQuery.getColumnIndex(o.on)));
                        arrayList.add(nonVar);
                    }
                }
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
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } finally {
        }
        return arrayList;
    }

    private boolean m(int i, String str) {
        Cursor cursorQuery = n().query(o.o, null, "type = ? and unit_id = ?", new String[]{String.valueOf(i), str}, null, null, null);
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

    public final synchronized List<non> o(List<String> list, int i) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        m(list.size());
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = new String[list.size() + 2];
                list.toArray(strArr);
                strArr[list.size()] = String.valueOf(i);
                strArr[list.size() + 1] = String.valueOf(System.currentTimeMillis());
                cursorQuery = n().query(o.o, null, "adsource_id IN (" + m(list.size()) + ") and type = ? and expire_time > ?", strArr, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    while (cursorQuery.moveToNext()) {
                        non nonVar = new non(i, cursorQuery.getString(cursorQuery.getColumnIndex("unit_id")));
                        nonVar.m(cursorQuery.getInt(cursorQuery.getColumnIndex(o.oo)));
                        nonVar.o(cursorQuery.getInt(cursorQuery.getColumnIndex("show_count")));
                        nonVar.o(cursorQuery.getLong(cursorQuery.getColumnIndex(o.on)));
                        arrayList.add(nonVar);
                    }
                }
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
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } finally {
        }
        return arrayList;
    }

    private synchronized long o(non nonVar) {
        if (o0() == null || nonVar == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(nonVar.oo()));
            contentValues.put("unit_id", nonVar.o());
            contentValues.put(o.oo, Integer.valueOf(nonVar.o0()));
            contentValues.put("show_count", Integer.valueOf(nonVar.n()));
            contentValues.put(o.on, Long.valueOf(nonVar.m()));
            return o0().update(o.o, contentValues, "type = ? and unit_id = ?", new String[]{String.valueOf(nonVar.oo()), nonVar.o()});
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[Catch: all -> 0x0059, PHI: r1
  0x0066: PHI (r1v5 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:19:0x0064, B:24:0x006e, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #7 {, blocks: (B:9:0x0054, B:15:0x005e, B:20:0x0066, B:29:0x0075, B:30:0x0078, B:23:0x006b), top: B:43:0x0002, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized com.thinkup.core.common.on.non o(int r10, java.lang.String r11) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r9.n()     // Catch: java.lang.Throwable -> L63 java.lang.OutOfMemoryError -> L6a java.lang.Exception -> L79
            java.lang.String r2 = "offer_action_record"
            java.lang.String r4 = "type=? and unit_id = ?"
            java.lang.String r3 = java.lang.String.valueOf(r10)     // Catch: java.lang.Throwable -> L63 java.lang.OutOfMemoryError -> L6a java.lang.Exception -> L79
            java.lang.String[] r5 = new java.lang.String[]{r3, r11}     // Catch: java.lang.Throwable -> L63 java.lang.OutOfMemoryError -> L6a java.lang.Exception -> L79
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L63 java.lang.OutOfMemoryError -> L6a java.lang.Exception -> L79
            if (r1 == 0) goto L5c
            int r2 = r1.getCount()     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            if (r2 <= 0) goto L5c
            r1.moveToNext()     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            com.thinkup.core.common.on.non r2 = new com.thinkup.core.common.on.non     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            r2.<init>(r10, r11)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            java.lang.String r10 = "click_count"
            int r10 = r1.getColumnIndex(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            int r10 = r1.getInt(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            r2.m(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            java.lang.String r10 = "show_count"
            int r10 = r1.getColumnIndex(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            int r10 = r1.getInt(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            r2.o(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            java.lang.String r10 = "expire_time"
            int r10 = r1.getColumnIndex(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            long r10 = r1.getLong(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            r2.o(r10)     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            r1.close()     // Catch: java.lang.Throwable -> L64 java.lang.OutOfMemoryError -> L6b java.lang.Exception -> L7a
            r1.close()     // Catch: java.lang.Throwable -> L59
            monitor-exit(r9)
            return r2
        L59:
            r0 = move-exception
            r10 = r0
            goto L7d
        L5c:
            if (r1 == 0) goto L61
            r1.close()     // Catch: java.lang.Throwable -> L59
        L61:
            monitor-exit(r9)
            return r0
        L63:
            r1 = r0
        L64:
            if (r1 == 0) goto L7f
        L66:
            r1.close()     // Catch: java.lang.Throwable -> L59
            goto L7f
        L6a:
            r1 = r0
        L6b:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L71
            if (r1 == 0) goto L7f
            goto L66
        L71:
            r0 = move-exception
            r10 = r0
            if (r1 == 0) goto L78
            r1.close()     // Catch: java.lang.Throwable -> L59
        L78:
            throw r10     // Catch: java.lang.Throwable -> L59
        L79:
            r1 = r0
        L7a:
            if (r1 == 0) goto L7f
            goto L66
        L7d:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L59
            throw r10
        L7f:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0.nn.o(int, java.lang.String):com.thinkup.core.common.on.non");
    }

    public final synchronized void o(String str, int i, String str2) {
        try {
            Cursor cursorQuery = n().query(o.o, null, "adsource_id = ? and type = ? and unit_id = ?", new String[]{str, String.valueOf(i), str2}, null, null, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                cursorQuery.close();
            } else {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                m(str, i, str2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
