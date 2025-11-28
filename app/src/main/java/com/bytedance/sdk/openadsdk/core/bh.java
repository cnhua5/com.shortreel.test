package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class bh {
    private static final Object gff = new Object();
    private gff fxn;
    private Context kg;

    public class kg extends AbstractCursor {
        private kg() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i) {
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i) {
            return true;
        }
    }

    public bh(Context context) {
        try {
            this.kg = context == null ? rmu.fxn() : context.getApplicationContext();
            if (this.fxn == null) {
                this.fxn = new gff();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context gff() {
        Context context = this.kg;
        return context == null ? rmu.fxn() : context;
    }

    public class gff {
        private SQLiteDatabase kg = null;

        public gff() {
        }

        private synchronized boolean bh() {
            SQLiteDatabase sQLiteDatabase = this.kg;
            if (sQLiteDatabase != null) {
                if (sQLiteDatabase.inTransaction()) {
                    return true;
                }
            }
            return false;
        }

        private synchronized void rb() {
            try {
                synchronized (bh.gff) {
                    try {
                        SQLiteDatabase sQLiteDatabase = this.kg;
                        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                            bh bhVar = bh.this;
                            SQLiteDatabase writableDatabase = bhVar.new fxn(bhVar.gff()).getWritableDatabase();
                            this.kg = writableDatabase;
                            writableDatabase.setLockingEnabled(false);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.gff("DBHelper", th.getMessage());
                if (bh()) {
                    throw th;
                }
            }
        }

        public SQLiteDatabase fxn() {
            rb();
            return this.kg;
        }

        public synchronized void gff() {
            rb();
            SQLiteDatabase sQLiteDatabase = this.kg;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.setTransactionSuccessful();
        }

        public synchronized void hm() {
            rb();
            SQLiteDatabase sQLiteDatabase = this.kg;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        }

        public synchronized void kg() {
            rb();
            SQLiteDatabase sQLiteDatabase = this.kg;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.beginTransaction();
        }

        public synchronized void fxn(String str) throws SQLException {
            try {
                rb();
                this.kg.execSQL(str);
            } catch (Throwable th) {
                if (bh()) {
                    throw th;
                }
            }
        }

        public synchronized Cursor fxn(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Cursor cursorQuery;
            try {
                rb();
                cursorQuery = this.kg.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.gff("DBHelper", th.getMessage());
                kg kgVar = new kg();
                if (bh()) {
                    throw th;
                }
                cursorQuery = kgVar;
            }
            return cursorQuery;
        }

        public synchronized int fxn(String str, ContentValues contentValues, String str2, String[] strArr) {
            int iUpdate;
            try {
                rb();
                iUpdate = this.kg.update(str, contentValues, str2, strArr);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.dx.gff("DBHelper", e.getMessage());
                if (bh()) {
                    throw e;
                }
                iUpdate = 0;
            }
            return iUpdate;
        }

        public synchronized long fxn(String str, String str2, ContentValues contentValues) {
            long jReplace;
            try {
                rb();
                jReplace = this.kg.replace(str, str2, contentValues);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.dx.gff("DBHelper", e.getMessage());
                if (bh()) {
                    throw e;
                }
                jReplace = -1;
            }
            return jReplace;
        }

        public synchronized int fxn(String str, String str2, String[] strArr) {
            int iDelete;
            try {
                rb();
                iDelete = this.kg.delete(str, str2, strArr);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.dx.gff("DBHelper", e.getMessage());
                if (bh()) {
                    throw e;
                }
                iDelete = 0;
            }
            return iDelete;
        }
    }

    public gff fxn() {
        return this.fxn;
    }

    public class fxn extends SQLiteOpenHelper {
        final Context fxn;

        public fxn(Context context) {
            super(context, "ttopensdk.db", (SQLiteDatabase.CursorFactory) null, 11);
            this.fxn = context;
        }

        private void fxn(SQLiteDatabase sQLiteDatabase, Context context) throws SQLException {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.hm.hm.fxn());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.hm.hie.gff());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.hm.ckl.fxn());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.hm.zu.fxn());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.bx.kg.fxn());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.hm.rmu.gff());
            sQLiteDatabase.execSQL(com.bytedance.sdk.component.adexpress.fxn.kg.kg.gff());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.dgx.fxn.gff.gff());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.hm.xdg.fxn());
        }

        private void gff(SQLiteDatabase sQLiteDatabase) throws SQLException {
            ArrayList<String> arrayListHm = hm(sQLiteDatabase);
            if (arrayListHm == null || arrayListHm.size() <= 0) {
                return;
            }
            Iterator<String> it = arrayListHm.iterator();
            while (it.hasNext()) {
                sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
            }
        }

        private ArrayList<String> hm(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> arrayList = new ArrayList<>();
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        String string = cursorRawQuery.getString(0);
                        if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                            arrayList.add(string);
                        }
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                    return arrayList;
                }
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
            return arrayList;
        }

        private void kg(SQLiteDatabase sQLiteDatabase) throws SQLException {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.core.dgx.fxn.gff.hm());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                fxn(sQLiteDatabase, this.fxn);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.gff("DBHelper", th.getMessage());
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i > i2) {
                try {
                    gff(sQLiteDatabase);
                    fxn(sQLiteDatabase, bh.this.kg);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.dx.gff(th.getMessage(), new Object[0]);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002c A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0037 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0040 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0012 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0016 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0002, B:4:0x0005, B:5:0x000e, B:7:0x0012, B:8:0x0016, B:9:0x0021, B:10:0x002c, B:11:0x0037, B:12:0x0040), top: B:21:0x0002 }] */
        @Override // android.database.sqlite.SQLiteOpenHelper
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            /*
                r0 = this;
                if (r2 <= r3) goto L5
                r0.gff(r1)     // Catch: java.lang.Throwable -> L43
            L5:
                com.bytedance.sdk.openadsdk.core.bh r3 = com.bytedance.sdk.openadsdk.core.bh.this     // Catch: java.lang.Throwable -> L43
                android.content.Context r3 = com.bytedance.sdk.openadsdk.core.bh.kg(r3)     // Catch: java.lang.Throwable -> L43
                r0.fxn(r1, r3)     // Catch: java.lang.Throwable -> L43
                switch(r2) {
                    case 1: goto L40;
                    case 2: goto L37;
                    case 3: goto L2c;
                    case 4: goto L21;
                    case 5: goto L16;
                    case 6: goto L12;
                    default: goto L11;
                }     // Catch: java.lang.Throwable -> L43
            L11:
                goto L43
            L12:
                r0.fxn(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L16:
                java.lang.String r3 = com.bytedance.sdk.openadsdk.hm.zu.fxn()     // Catch: java.lang.Throwable -> L43
                r1.execSQL(r3)     // Catch: java.lang.Throwable -> L43
                r0.fxn(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L21:
                java.lang.String r3 = com.bytedance.sdk.component.adexpress.fxn.kg.kg.gff()     // Catch: java.lang.Throwable -> L43
                r1.execSQL(r3)     // Catch: java.lang.Throwable -> L43
                r0.fxn(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L2c:
                java.lang.String r3 = com.bytedance.sdk.openadsdk.hm.ckl.fxn()     // Catch: java.lang.Throwable -> L43
                r1.execSQL(r3)     // Catch: java.lang.Throwable -> L43
                r0.fxn(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L37:
                java.lang.String r3 = "DROP TABLE IF EXISTS 'ad_video_info';"
                r1.execSQL(r3)     // Catch: java.lang.Throwable -> L43
                r0.fxn(r1)     // Catch: java.lang.Throwable -> L43
                goto L43
            L40:
                r0.fxn(r1)     // Catch: java.lang.Throwable -> L43
            L43:
                r3 = 11
                if (r2 >= r3) goto L58
                r0.kg(r1)     // Catch: java.lang.Throwable -> L4e
                com.bytedance.sdk.openadsdk.bx.kg.fxn(r1)     // Catch: java.lang.Throwable -> L4e
                goto L58
            L4e:
                r1 = move-exception
                java.lang.String r2 = "DBHelper"
                java.lang.String r1 = r1.getMessage()
                com.bytedance.sdk.component.utils.dx.gff(r2, r1)
            L58:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.bh.fxn.onUpgrade(android.database.sqlite.SQLiteDatabase, int, int):void");
        }

        private void fxn(SQLiteDatabase sQLiteDatabase) throws SQLException {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.hm.hm.kg());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.hm.hie.hm());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.hm.ckl.kg());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.hm.zu.kg());
        }
    }
}
