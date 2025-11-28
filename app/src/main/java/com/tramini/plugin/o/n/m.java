package com.tramini.plugin.o.n;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* loaded from: classes7.dex */
public abstract class m {
    private o o;

    public class o extends SQLiteOpenHelper {
        public o(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    public m(Context context) {
        this.o = new o(context, n());
    }

    public final synchronized SQLiteDatabase m() {
        SQLiteDatabase writableDatabase;
        try {
            writableDatabase = this.o.getWritableDatabase();
        } catch (Exception unused) {
            writableDatabase = null;
        }
        return writableDatabase;
    }

    public abstract String n();

    public final SQLiteDatabase o() {
        return this.o.getReadableDatabase();
    }

    public abstract int o0();

    public abstract void om();

    public abstract void on();

    public abstract void oo();
}
