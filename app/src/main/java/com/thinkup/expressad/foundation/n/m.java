package com.thinkup.expressad.foundation.n;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* loaded from: classes7.dex */
public abstract class m {
    private o o;

    public class o extends SQLiteOpenHelper {
        public o(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 72);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            m.this.m(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            m.this.o(sQLiteDatabase);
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

    public abstract void m(SQLiteDatabase sQLiteDatabase);

    public abstract String n();

    public final SQLiteDatabase o() {
        return this.o.getReadableDatabase();
    }

    public abstract void o(SQLiteDatabase sQLiteDatabase);

    public abstract int o0();

    public abstract void oo();
}
