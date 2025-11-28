package com.thinkup.core.common.o0;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.thinkup.core.common.on.o00o;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class o0o extends n<o00o> {
    private static volatile o0o m;
    private final String o;

    public static class o {
        public static final String m = "format";
        public static final String m0 = "date_imp";
        public static final String mm = "CREATE TABLE IF NOT EXISTS placement_ad_impression(format INTEGER ,placement_id TEXT ,adsource_id TEXT ,hour_time TEXT ,hour_imp INTEGER ,date_time TEXT ,date_imp INTEGER , show_time INTEGER)";
        public static final String mo = "show_time";
        public static final String n = "placement_id";
        public static final String o = "placement_ad_impression";
        public static final String o0 = "adsource_id";
        public static final String om = "hour_imp";
        public static final String on = "date_time";
        public static final String oo = "hour_time";
    }

    private o0o(o0 o0Var) {
        super(o0Var);
        this.o = o0o.class.getName();
    }

    private boolean m(String str) {
        Cursor cursorQuery = n().query(o.o, new String[]{"adsource_id"}, "adsource_id=?", new String[]{str}, "adsource_id", null, null);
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

    public static o0o o(o0 o0Var) {
        if (m == null) {
            synchronized (o0o.class) {
                try {
                    if (m == null) {
                        m = new o0o(o0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final synchronized int[] o(int i, String str, String str2) {
        int[] iArr;
        iArr = new int[2];
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = n().query(o.o, new String[]{"sum(date_imp)"}, "format=? AND date_time=?", new String[]{String.valueOf(i), str}, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    cursorQuery.moveToNext();
                    iArr[0] = cursorQuery.getInt(0);
                }
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    cursorQuery.close();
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
            try {
                try {
                    cursorQuery = n().query(o.o, new String[]{"sum(hour_imp)"}, "format=? AND hour_time=?", new String[]{String.valueOf(i), str2}, null, null, null);
                    if (cursorQuery != null && cursorQuery.getCount() > 0) {
                        cursorQuery.moveToNext();
                        iArr[1] = cursorQuery.getInt(0);
                    }
                    if (cursorQuery != null && cursorQuery.getCount() > 0) {
                        cursorQuery.close();
                    }
                } catch (Exception unused4) {
                    if (cursorQuery != null) {
                    }
                } catch (OutOfMemoryError unused5) {
                    System.gc();
                    if (cursorQuery != null) {
                    }
                } catch (Throwable unused6) {
                    if (cursorQuery != null) {
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } finally {
            }
        } finally {
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00da A[Catch: all -> 0x00d4, PHI: r10
  0x00da: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:31:0x00d8, B:36:0x00e2, B:45:0x00f0] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:25:0x00cf, B:32:0x00da, B:41:0x00e9, B:42:0x00ec, B:35:0x00df), top: B:53:0x0002, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized com.thinkup.core.common.on.o00o o(java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0.o0o.o(java.lang.String, java.lang.String, java.lang.String):com.thinkup.core.common.on.o00o");
    }

    private synchronized long o(int i, String str, o00o.o oVar) {
        if (o0() == null || oVar == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("format", Integer.valueOf(i));
            contentValues.put("placement_id", str);
            contentValues.put("adsource_id", oVar.o);
            contentValues.put(o.oo, oVar.m);
            contentValues.put(o.om, Integer.valueOf(oVar.oo));
            contentValues.put(o.on, oVar.n);
            contentValues.put(o.m0, Integer.valueOf(oVar.o0));
            contentValues.put("show_time", Long.valueOf(oVar.om));
            Cursor cursorQuery = n().query(o.o, new String[]{"adsource_id"}, "adsource_id=?", new String[]{oVar.o}, "adsource_id", null, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                cursorQuery.close();
                return o0().update(o.o, contentValues, "adsource_id = ? ", new String[]{oVar.o});
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return o0().insert(o.o, null, contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    private static o00o o(Cursor cursor, String str, String str2) {
        if (cursor == null || cursor.getCount() <= 0) {
            return null;
        }
        o00o o00oVar = new o00o();
        o00oVar.m0 = new ConcurrentHashMap<>();
        while (cursor.moveToNext()) {
            o00oVar.o = cursor.getInt(cursor.getColumnIndex("format"));
            o00oVar.m = cursor.getString(cursor.getColumnIndex("placement_id"));
            o00o.o oVar = new o00o.o();
            oVar.o = cursor.getString(cursor.getColumnIndex("adsource_id"));
            oVar.m = cursor.getString(cursor.getColumnIndex(o.oo));
            oVar.n = cursor.getString(cursor.getColumnIndex(o.on));
            if (!TextUtils.equals(oVar.m, str2)) {
                oVar.oo = 0;
            } else {
                oVar.oo = cursor.getInt(cursor.getColumnIndex(o.om));
            }
            o00oVar.o0 += oVar.oo;
            if (!TextUtils.equals(oVar.n, str)) {
                oVar.o0 = 0;
            } else {
                oVar.o0 = cursor.getInt(cursor.getColumnIndex(o.m0));
            }
            o00oVar.n += oVar.o0;
            long j = cursor.getLong(cursor.getColumnIndex("show_time"));
            oVar.om = j;
            if (j >= o00oVar.oo) {
                o00oVar.oo = j;
            }
            o00oVar.m0.put(oVar.o, oVar);
        }
        return o00oVar;
    }

    public final void o(String str) {
        String str2;
        synchronized (this) {
            try {
                str2 = "date_time!='" + str + "'";
            } catch (Exception unused) {
            }
            if (o0() == null) {
                return;
            }
            o0().delete(o.o, str2, null);
        }
    }
}
