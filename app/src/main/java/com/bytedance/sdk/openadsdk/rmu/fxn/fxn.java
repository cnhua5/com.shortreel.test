package com.bytedance.sdk.openadsdk.rmu.fxn;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.bytedance.sdk.component.utils.dx;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class fxn extends SQLiteOpenHelper {
    private static volatile fxn kg;
    final Context fxn;

    private fxn(Context context) {
        super(context, "pag_monitor.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.fxn = context;
    }

    public static SQLiteDatabase fxn() {
        try {
            fxn fxnVarGff = gff();
            if (fxnVarGff == null) {
                return null;
            }
            SQLiteDatabase writableDatabase = fxnVarGff.getWritableDatabase();
            if (writableDatabase.isOpen()) {
                return writableDatabase;
            }
            return null;
        } catch (Throwable th) {
            Log.i("MonitorSQLiteOpenHelper", th.getMessage());
            return null;
        }
    }

    private static fxn gff() {
        if (kg == null) {
            synchronized (fxn.class) {
                try {
                    if (kg == null) {
                        kg = new fxn(com.bytedance.sdk.openadsdk.rmu.fxn.fxn());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kg;
    }

    public static SQLiteDatabase kg() {
        try {
            fxn fxnVarGff = gff();
            if (fxnVarGff == null) {
                return null;
            }
            SQLiteDatabase readableDatabase = fxnVarGff.getReadableDatabase();
            if (readableDatabase.isOpen()) {
                return readableDatabase;
            }
            return null;
        } catch (Throwable th) {
            Log.i("MonitorSQLiteOpenHelper", th.getMessage());
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(new StringBuilder("CREATE TABLE IF NOT EXISTS monitor_table (_id INTEGER PRIMARY KEY AUTOINCREMENT,sdk_version TEXT ,scene TEXT ,start_count INTEGER default 0 , success_count INTEGER default 0  , fail_count INTEGER default 0  , rit TEXT  , tag TEXT  , label TEXT  , timestamp INTEGER default 0 ,mediation TEXT  , is_init INTEGER , extra TEXT )").toString());
        } catch (Throwable th) {
            Log.e("MonitorSQLiteOpenHelper", th.getMessage());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            if (i <= i2) {
                onCreate(sQLiteDatabase);
            } else {
                fxn(sQLiteDatabase);
                onCreate(sQLiteDatabase);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    private void fxn(SQLiteDatabase sQLiteDatabase) throws SQLException {
        ArrayList<String> arrayListKg = kg(sQLiteDatabase);
        if (arrayListKg == null || arrayListKg.size() <= 0) {
            return;
        }
        Iterator<String> it = arrayListKg.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }

    private ArrayList<String> kg(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                cursorRawQuery.close();
            }
            return arrayList;
        } catch (Exception e) {
            dx.gff("MonitorSQLiteOpenHelper", e.getMessage());
            return arrayList;
        }
    }
}
