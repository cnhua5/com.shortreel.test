package com.thinkup.expressad.foundation.n;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* loaded from: classes7.dex */
public class n extends m {
    private static volatile n o;

    private n(Context context) {
        super(context);
    }

    public static n o(Context context) {
        if (o == null) {
            synchronized (n.class) {
                try {
                    if (o == null) {
                        o = new n(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    private static void om() {
    }

    @Override // com.thinkup.expressad.foundation.n.m
    public final void m(SQLiteDatabase sQLiteDatabase) throws SQLException {
        n(sQLiteDatabase);
    }

    @Override // com.thinkup.expressad.foundation.n.m
    public final String n() {
        return "thinkup_expressad.db";
    }

    @Override // com.thinkup.expressad.foundation.n.m
    public final int o0() {
        return 72;
    }

    @Override // com.thinkup.expressad.foundation.n.m
    public final void oo() {
    }

    private static void n(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'campaign'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'frequence'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'campaignclick'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'click_time'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'load_stat'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'fq_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'dailyplaycap'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'display_resource_type'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'unit_id'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'c_replace_temp'");
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.thinkup.expressad.foundation.n.m
    public final void o(SQLiteDatabase sQLiteDatabase) throws SQLException {
        n(sQLiteDatabase);
    }
}
