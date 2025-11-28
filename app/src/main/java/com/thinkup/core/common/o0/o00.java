package com.thinkup.core.common.o0;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.nmo;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.on.onm;

/* loaded from: classes7.dex */
public class o00 extends n<com.thinkup.core.common.o.no> {
    private static volatile o00 m;
    private final String o;

    public static class o {
        public static final String m = "placement_id";
        public static final String m0 = "out_date_timestamp";
        public static final String mm = "CREATE TABLE IF NOT EXISTS offer_data_cache(placement_id TEXT ,bid_id TEXT ,adsource_id TEXT ,network_firm_id INTEGER ,bid_result TEXT ,offer_data TEXT ,out_date_timestamp INTEGER ,vast_parse_result TEXT)";
        public static final String mo = "vast_parse_result";
        public static final String n = "bid_id";
        public static final String o = "offer_data_cache";
        public static final String o0 = "adsource_id";
        public static final String om = "bid_result";
        public static final String on = "offer_data";
        public static final String oo = "network_firm_id";
    }

    private o00(o0 o0Var) {
        super(o0Var);
        this.o = o00.class.getName();
    }

    public static o00 o(o0 o0Var) {
        if (m == null) {
            synchronized (o00.class) {
                try {
                    if (m == null) {
                        m = new o00(o0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private synchronized boolean oo(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = n().query(o.o, new String[]{"offer_data"}, "bid_id=?", new String[]{str}, null, null, null);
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

    public final synchronized onm m(String str) {
        onm onmVar;
        Cursor cursorQuery;
        onmVar = new onm();
        try {
            cursorQuery = n().query(o.o, new String[]{"placement_id", "adsource_id", o.om}, "out_date_timestamp>? AND placement_id=?", new String[]{String.valueOf(System.currentTimeMillis()), str}, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("adsource_id"));
                    on0 on0VarO = on0.o(cursorQuery.getString(cursorQuery.getColumnIndex(o.om)));
                    if (on0VarO != null) {
                        onmVar.o(string, on0VarO);
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Throwable unused3) {
            }
        }
        return onmVar;
    }

    public final synchronized nmo n(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = n().query(o.o, new String[]{"offer_data", o.m0}, "bid_id=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToNext();
                        nmo nmoVar = new nmo(cursorQuery.getString(0), cursorQuery.getLong(1));
                        cursorQuery.close();
                        cursorQuery.close();
                        return nmoVar;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final synchronized String o0(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = n().query(o.o, new String[]{o.mo}, "bid_id=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToNext();
                        String string = cursorQuery.getString(0);
                        cursorQuery.close();
                        string.length();
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final synchronized void o(String str) {
        try {
            o0().delete(o.o, "bid_id = ? ", new String[]{str});
        } catch (Throwable th) {
            com.thinkup.core.common.oo0.oo.m("Error_SQL_DELETE", th.getMessage(), o0n.m().o0m());
        }
    }

    public final synchronized long o(String str, on0 on0Var) {
        try {
            if (o0() == null || on0Var == null) {
                return -1L;
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("placement_id", str);
                contentValues.put("adsource_id", on0Var.mn);
                contentValues.put("network_firm_id", Integer.valueOf(on0Var.o0));
                contentValues.put(o.n, on0Var.token);
                contentValues.put(o.om, on0Var.m());
                contentValues.put(o.m0, Long.valueOf(on0Var.om));
                if (!TextUtils.isEmpty(on0Var.mo)) {
                    contentValues.put("offer_data", on0Var.mo);
                }
                if (oo(on0Var.token)) {
                    return o0().update(o.o, contentValues, "bid_id = ? ", new String[]{on0Var.token});
                }
                return o0().insert(o.o, null, contentValues);
            } catch (Exception unused) {
                return -1L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int o(on0 on0Var) {
        if (oo(on0Var.token)) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(o.om, on0Var.m());
                return o0().update(o.o, contentValues, "bid_id = ? ", new String[]{on0Var.token});
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    public final synchronized long o(String str, String str2, String str3) {
        if (o0() == null) {
            return -1L;
        }
        try {
            new ContentValues().put("offer_data", str3);
            if (!oo(str2)) {
                return -1L;
            }
            return o0().update(o.o, r5, "bid_id = ? ", new String[]{str2});
        } catch (Exception unused) {
            return -1L;
        }
    }

    public final synchronized long o(String str, String str2) {
        if (o0() == null) {
            return -1L;
        }
        try {
            new ContentValues().put(o.mo, str2);
            if (oo(str)) {
                str2.length();
                return o0().update(o.o, r0, "bid_id = ? ", new String[]{str});
            }
            str2.length();
            return -1L;
        } catch (Exception unused) {
            return -1L;
        }
    }
}
