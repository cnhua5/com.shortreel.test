package com.thinkup.core.common.o0;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.thinkup.core.common.on.onn;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class on extends n<onn> {
    private static volatile on m = null;
    private static final String o = "on";

    public static class o {
        public static final String m = "unique_id";
        public static final String m0 = "title";
        public static final String m00 = "apk_allow_install_in_bg";
        public static final String m0m = "app_name";
        public static final String m0n = "downloading_scene";
        public static final String m0o = "offer_cache_time";
        public static final String mm = "apk_verify";
        public static final String mm0 = "app_desc";
        public static final String mmo = "CREATE TABLE IF NOT EXISTS download_task(unique_id TEXT ,click_id TEXT ,request_id TEXT ,offer_id TEXT ,pkg_name TEXT ,url TEXT ,title TEXT ,deeplink_click_action TEXT ,icon_url TEXT ,deeplink_url TEXT ,file_path TEXT ,placement_id TEXT ,ad_source_id TEXT ,network_firm_id TEXT ,app_name TEXT ,download_failed_scene_list TEXT ,dsp_id TEXT ,action_offer_download_tk TEXT ,app_desc TEXT ,apk_verify INTEGER ,enable_use_webview_ua INTEGER ,download_type INTEGER ,notification_type INTEGER ,int_open_switch INTEGER ,int_open_time INTEGER ,offer_source_type INTEGER ,part_count INTEGER ,enable_part_download INTEGER ,download_start_timestamp INTEGER ,download_end_timestamp INTEGER ,status INTEGER ,is_upload_installed_agentevent INTEGER ,progress INTEGER ,file_size INTEGER ,apk_redownload INTEGER ,apk_allow_install_in_bg INTEGER ,offer_cache_time INTEGER ,downloading_scene INTEGER ,recover_download_scene INTEGER)";
        public static final String mn = "enable_use_webview_ua";
        public static final String mo = "deeplink_click_action";
        public static final String mo0 = "recover_download_scene";
        public static final String mom = "dsp_id";
        public static final String mon = "action_offer_download_tk";
        public static final String moo = "download_failed_scene_list";
        public static final String n = "click_id";
        public static final String n0 = "download_type";
        public static final String nm = "int_open_switch";
        public static final String nn = "int_open_time";
        public static final String no = "notification_type";
        public static final String o = "download_task";
        public static final String o0 = "request_id";
        public static final String o00 = "icon_url";
        public static final String o0m = "offer_source_type";
        public static final String o0n = "file_path";
        public static final String o0o = "deeplink_url";
        public static final String om = "url";
        public static final String om0 = "status";
        public static final String omm = "placement_id";
        public static final String omn = "ad_source_id";
        public static final String omo = "is_upload_installed_agentevent";
        public static final String on = "pkg_name";
        public static final String on0 = "network_firm_id";
        public static final String onm = "file_size";
        public static final String onn = "apk_redownload";
        public static final String ono = "progress";
        public static final String oo = "offer_id";
        public static final String oo0 = "part_count";
        public static final String oom = "download_start_timestamp";
        public static final String oon = "download_end_timestamp";
        public static final String ooo = "enable_part_download";
    }

    private on(o0 o0Var) {
        super(o0Var);
    }

    private boolean n(onn onnVar) {
        Cursor cursorQuery = n().query(o.o, new String[]{"unique_id"}, "unique_id = ?", new String[]{onnVar.mm()}, null, null, null);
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

    public static on o(Context context) {
        if (m == null) {
            synchronized (on.class) {
                try {
                    if (m == null) {
                        m = new on(oo.o(context));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final synchronized void m(onn onnVar) {
        if (onnVar != null) {
            try {
                if (!TextUtils.isEmpty(onnVar.mm())) {
                    SQLiteDatabase sQLiteDatabaseO0 = o0();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("unique_id", onnVar.mm());
                    contentValues.put(o.n, onnVar.mn());
                    contentValues.put("request_id", onnVar.n0());
                    contentValues.put("offer_id", onnVar.no());
                    contentValues.put(o.on, onnVar.nn());
                    contentValues.put("url", onnVar.nm());
                    contentValues.put("title", onnVar.o00());
                    contentValues.put(o.mo, onnVar.o0o());
                    contentValues.put("icon_url", onnVar.oom());
                    contentValues.put("deeplink_url", onnVar.oon());
                    contentValues.put("file_path", onnVar.on());
                    contentValues.put(o.mm, Integer.valueOf(onnVar.ono()));
                    contentValues.put(o.mn, Integer.valueOf(onnVar.omo()));
                    contentValues.put(o.n0, Integer.valueOf(onnVar.o0m()));
                    contentValues.put(o.no, Integer.valueOf(onnVar.o0n()));
                    contentValues.put(o.nm, Integer.valueOf(onnVar.oo0()));
                    contentValues.put(o.nn, Integer.valueOf(onnVar.ooo()));
                    contentValues.put(o.o0m, Integer.valueOf(onnVar.omm()));
                    contentValues.put(o.oo0, Integer.valueOf(onnVar.m0()));
                    contentValues.put(o.ooo, Integer.valueOf(onnVar.mo() ? 1 : 0));
                    contentValues.put(o.oom, Long.valueOf(onnVar.omn()));
                    contentValues.put(o.oon, Long.valueOf(onnVar.on0()));
                    contentValues.put("status", Integer.valueOf(onnVar.onm()));
                    contentValues.put(o.omo, Integer.valueOf(onnVar.onn()));
                    contentValues.put("placement_id", onnVar.o0());
                    contentValues.put("ad_source_id", onnVar.oo());
                    contentValues.put("network_firm_id", onnVar.om());
                    contentValues.put("progress", Long.valueOf(onnVar.m00()));
                    contentValues.put("file_size", Long.valueOf(onnVar.m0o()));
                    contentValues.put(o.onn, Integer.valueOf(onnVar.m0m()));
                    contentValues.put(o.m00, Integer.valueOf(onnVar.m0n()));
                    contentValues.put(o.m0o, Long.valueOf(onnVar.mo0()));
                    contentValues.put("app_name", onnVar.moo());
                    contentValues.put(o.m0n, Integer.valueOf(onnVar.o()));
                    contentValues.put(o.mo0, Integer.valueOf(onnVar.m()));
                    contentValues.put(o.moo, onnVar.n());
                    contentValues.put("dsp_id", onnVar.n());
                    contentValues.put(o.mon, onnVar.mon());
                    contentValues.put(o.mm0, onnVar.mm0());
                    if (n(onnVar)) {
                        sQLiteDatabaseO0.update(o.o, contentValues, "unique_id = ?", new String[]{onnVar.mm()});
                    } else {
                        sQLiteDatabaseO0.insertOrThrow(o.o, null, contentValues);
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public final synchronized void oo() {
        try {
            o0().delete(o.o, "download_start_timestamp <= " + System.currentTimeMillis() + " - offer_cache_time", null);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final synchronized void o(onn onnVar) {
        try {
            SQLiteDatabase sQLiteDatabaseO0 = o0();
            if (n(onnVar)) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("progress", Long.valueOf(onnVar.m00()));
                sQLiteDatabaseO0.update(o.o, contentValues, "unique_id = ?", new String[]{onnVar.mm()});
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final synchronized onn o(String str) {
        Cursor cursorQuery;
        onn onnVar;
        try {
            onnVar = new onn();
            cursorQuery = n().query(o.o, null, "download_start_timestamp > " + System.currentTimeMillis() + " - offer_cache_time AND unique_id = '" + str + "'", null, null, null, o.oom);
        } catch (Throwable th) {
            th = th;
            cursorQuery = null;
        }
        try {
            if (cursorQuery.moveToFirst()) {
                onnVar = o(cursorQuery);
            }
            cursorQuery.close();
            return onnVar;
        } catch (Throwable th2) {
            th = th2;
            try {
                th.getMessage();
                return null;
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
    }

    public final synchronized List<onn> o() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            cursorQuery = n().query(o.o, null, "download_start_timestamp <= " + System.currentTimeMillis() + " - offer_cache_time", null, null, null, o.oom);
            while (cursorQuery.moveToNext()) {
                arrayList.add(o(cursorQuery));
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
                if (cursorQuery != null) {
                }
            } catch (Throwable th2) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th2;
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    public final synchronized List<onn> o(List<Integer> list, int i) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("status IN (");
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(list.get(i2));
                if (i2 != list.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append(")");
            sb.append(" AND ");
            sb.append(o.oom);
            sb.append(" > ");
            sb.append(System.currentTimeMillis());
            sb.append(" - ");
            sb.append(o.m0o);
            if (i > 0) {
                sb.append(" AND ");
                sb.append(o.onn);
                sb.append(" = ");
                sb.append(i);
            }
            cursorQuery = n().query(o.o, null, sb.toString(), null, null, null, o.oom);
            while (cursorQuery.moveToNext()) {
                arrayList.add(o(cursorQuery));
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
                if (cursorQuery != null) {
                }
            } finally {
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    public final synchronized List<onn> m() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            cursorQuery = n().query(o.o, null, "status = 5 AND is_upload_installed_agentevent != 1 AND download_end_timestamp >= " + (System.currentTimeMillis() - com.thinkup.core.o0.m0.om), null, null, null, o.oom);
            while (cursorQuery.moveToNext()) {
                arrayList.add(o(cursorQuery));
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
                if (cursorQuery != null) {
                }
            } catch (Throwable th2) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th2;
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    private synchronized onn m(List<Integer> list, int i) {
        Throwable th;
        Cursor cursor;
        Cursor cursorQuery;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("status IN (");
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(list.get(i2));
                if (i2 != list.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append(")");
            sb.append(" AND ");
            sb.append(o.oom);
            sb.append(" > ");
            sb.append(System.currentTimeMillis());
            sb.append(" - ");
            sb.append(o.m0o);
            cursorQuery = n().query(o.o, null, sb.toString(), null, null, null, o.oom, String.valueOf(i));
            try {
            } catch (Throwable th2) {
                cursor = cursorQuery;
                th = th2;
                try {
                    th.getMessage();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } finally {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        if (cursorQuery.moveToFirst()) {
            onn onnVarO = o(cursorQuery);
            cursorQuery.close();
            return onnVarO;
        }
        cursorQuery.close();
        return null;
    }

    private static onn o(Cursor cursor) {
        onn onnVar = new onn();
        try {
            onnVar.om(cursor.getString(o(cursor, "unique_id")));
            onnVar.on(cursor.getString(o(cursor, o.n)));
            onnVar.m0(cursor.getString(o(cursor, "request_id")));
            onnVar.mo(cursor.getString(o(cursor, "offer_id")));
            onnVar.mm(cursor.getString(o(cursor, "url")));
            onnVar.mn(cursor.getString(o(cursor, o.on)));
            onnVar.n0(cursor.getString(o(cursor, "title")));
            onnVar.no(cursor.getString(o(cursor, o.mo)));
            onnVar.nm(cursor.getString(o(cursor, "icon_url")));
            onnVar.nn(cursor.getString(o(cursor, "deeplink_url")));
            onnVar.oo(cursor.getString(o(cursor, "file_path")));
            onnVar.m(cursor.getString(o(cursor, "placement_id")));
            onnVar.n(cursor.getString(o(cursor, "ad_source_id")));
            onnVar.o0(cursor.getString(o(cursor, "network_firm_id")));
            onnVar.o00(cursor.getString(o(cursor, "app_name")));
            onnVar.o(cursor.getString(o(cursor, o.moo)));
            onnVar.o0o(cursor.getString(o(cursor, "dsp_id")));
            onnVar.o0m(cursor.getString(o(cursor, o.mon)));
            onnVar.o0n(cursor.getString(o(cursor, o.mm0)));
            onnVar.mm(cursor.getInt(o(cursor, o.mm)));
            onnVar.m0(cursor.getInt(o(cursor, o.mn)));
            onnVar.o0(cursor.getInt(o(cursor, o.n0)));
            onnVar.oo(cursor.getInt(o(cursor, o.no)));
            onnVar.om(cursor.getInt(o(cursor, o.nm)));
            onnVar.on(cursor.getInt(o(cursor, o.nn)));
            onnVar.mo(cursor.getInt(o(cursor, o.o0m)));
            onnVar.n(cursor.getInt(o(cursor, o.oo0)));
            boolean z = true;
            if (cursor.getInt(o(cursor, o.ooo)) != 1) {
                z = false;
            }
            onnVar.o(z);
            onnVar.o(cursor.getLong(o(cursor, o.oom)));
            onnVar.m(cursor.getLong(o(cursor, o.oon)));
            onnVar.mn(cursor.getInt(o(cursor, "status")));
            onnVar.n0(cursor.getInt(o(cursor, o.omo)));
            onnVar.n(cursor.getLong(o(cursor, "progress")));
            onnVar.o0(cursor.getLong(o(cursor, "file_size")));
            onnVar.no(cursor.getInt(o(cursor, o.onn)));
            onnVar.nm(cursor.getInt(o(cursor, o.m00)));
            onnVar.oo(cursor.getLong(o(cursor, o.m0o)));
            onnVar.o(cursor.getInt(o(cursor, o.m0n)));
            onnVar.m(cursor.getInt(o(cursor, o.mo0)));
            return onnVar;
        } catch (Throwable th) {
            th.getMessage();
            return onnVar;
        }
    }

    public final synchronized void m(String str) {
        try {
            o0().delete(o.o, "unique_id = ?", new String[]{str});
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private static int o(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        throw new IllegalArgumentException("columnIndex must >= 0.");
    }
}
