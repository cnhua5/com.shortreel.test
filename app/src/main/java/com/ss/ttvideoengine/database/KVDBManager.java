package com.ss.ttvideoengine.database;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* loaded from: classes7.dex */
public class KVDBManager implements IKVStorage {
    private static final String TAG = "KVDBManager";
    private boolean createDBSuccess;
    private SQLiteDatabase mDB;
    private KVDBHelper mHelper;
    private String mTableName;

    public KVDBManager(Context context, String str) {
        this.mDB = null;
        this.mTableName = null;
        this.mHelper = null;
        this.createDBSuccess = false;
        if (context == null || TextUtils.isEmpty(str)) {
            TTVideoEngineLog.e(TAG, "context or name is invalid");
            return;
        }
        this.mTableName = str;
        KVDBHelper kVDBHelper = new KVDBHelper(context, this.mTableName);
        this.mHelper = kVDBHelper;
        try {
            SQLiteDatabase writableDatabase = kVDBHelper.getWritableDatabase();
            this.mDB = writableDatabase;
            if (writableDatabase != null) {
                this.mDB.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s(key TEXT PRIMARY KEY,value TEXT,time INTEGER)", this.mTableName));
            }
        } catch (Throwable th) {
            try {
                TTVideoEngineLog.d(th);
                TTVideoEngineLog.e(TAG, "create db fail, table name " + this.mTableName);
                if (this.mHelper == null) {
                    TTVideoEngineLog.e(TAG, "create db fail, mHelper == null, table name " + this.mTableName);
                }
                this.createDBSuccess = false;
            } finally {
                if (this.mHelper == null) {
                    TTVideoEngineLog.e(TAG, "create db fail, mHelper == null, table name " + this.mTableName);
                }
                this.createDBSuccess = this.mHelper != null;
            }
        }
    }

    @Override // com.ss.ttvideoengine.database.IKVStorage
    public boolean clear() {
        SQLiteDatabase sQLiteDatabase = this.mDB;
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            sQLiteDatabase.beginTransaction();
            try {
                try {
                    this.mDB.execSQL(String.format("DELETE FROM %s ", this.mTableName));
                    this.mDB.setTransactionSuccessful();
                    TTVideoEngineLog.d(TAG, "all cleared");
                } finally {
                    this.mDB.endTransaction();
                }
            } catch (Exception e) {
                TTVideoEngineLog.d(e);
            }
            return true;
        } catch (Exception e2) {
            TTVideoEngineLog.d(e2);
            return false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:16:0x0055
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0055: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:86), block:B:30:0x005b */
    public java.lang.String get(java.lang.String r6) {
        /*
            r5 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            java.lang.String r1 = "KVDBManager"
            r2 = 0
            if (r0 != 0) goto L5c
            android.database.sqlite.SQLiteDatabase r0 = r5.mDB
            if (r0 != 0) goto Le
            goto L5c
        Le:
            java.lang.String r0 = "SELECT * FROM %s WHERE key='%s'"
            java.lang.String r3 = r5.mTableName     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L5b
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r6}     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L5b
            java.lang.String r0 = java.lang.String.format(r0, r3)     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L5b
            android.database.sqlite.SQLiteDatabase r3 = r5.mDB     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L5b
            android.database.Cursor r0 = r3.rawQuery(r0, r2)     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L5b
            boolean r3 = r0.moveToFirst()     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L5b
            if (r3 == 0) goto L34
            java.lang.String r3 = "value"
            int r3 = r0.getColumnIndex(r3)     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L5b
            java.lang.String r3 = r0.getString(r3)     // Catch: java.lang.Exception -> L31 java.lang.Throwable -> L5b
            goto L35
        L31:
            r6 = move-exception
            r3 = r2
            goto L58
        L34:
            r3 = r2
        L35:
            r0.close()     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r0.<init>()     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            java.lang.String r4 = "get key: "
            r0.append(r4)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r0.append(r6)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            java.lang.String r6 = " value: "
            r0.append(r6)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            r0.append(r3)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r1, r6)     // Catch: java.lang.Throwable -> L55 java.lang.Exception -> L57
            return r3
        L55:
            r2 = r3
            goto L5b
        L57:
            r6 = move-exception
        L58:
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r6)     // Catch: java.lang.Throwable -> L55
        L5b:
            return r2
        L5c:
            java.lang.String r6 = "open db fail"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.e(r1, r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.database.KVDBManager.get(java.lang.String):java.lang.String");
    }

    @Override // com.ss.ttvideoengine.database.IKVStorage
    public String getString(String str) {
        return get(str);
    }

    public boolean isCreateDBSuccess() {
        return this.createDBSuccess;
    }

    @Override // com.ss.ttvideoengine.database.IKVStorage
    public boolean putString(String str, String str2) {
        return save(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005b A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #3 {all -> 0x0044, blocks: (B:8:0x0011, B:10:0x002c, B:21:0x0054, B:23:0x005b), top: B:38:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean remove(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "remove key "
            android.database.sqlite.SQLiteDatabase r1 = r6.mDB
            java.lang.String r2 = "KVDBManager"
            r3 = 0
            if (r1 == 0) goto L79
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            if (r1 == 0) goto L10
            goto L79
        L10:
            r1 = 1
            android.database.sqlite.SQLiteDatabase r4 = r6.mDB     // Catch: java.lang.Throwable -> L44
            r4.beginTransaction()     // Catch: java.lang.Throwable -> L44
            java.lang.String r4 = "DELETE FROM %s WHERE key='%s'"
            java.lang.String r5 = r6.mTableName     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L54
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r7}     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L54
            java.lang.String r4 = java.lang.String.format(r4, r5)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L54
            android.database.sqlite.SQLiteDatabase r5 = r6.mDB     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L54
            r5.execSQL(r4)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L54
            android.database.sqlite.SQLiteDatabase r4 = r6.mDB     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L54
            r4.setTransactionSuccessful()     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L54
            android.database.sqlite.SQLiteDatabase r4 = r6.mDB     // Catch: java.lang.Throwable -> L44
            r4.endTransaction()     // Catch: java.lang.Throwable -> L44
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L44
            r4.<init>()     // Catch: java.lang.Throwable -> L44
            r4.append(r0)     // Catch: java.lang.Throwable -> L44
            r4.append(r7)     // Catch: java.lang.Throwable -> L44
            java.lang.String r7 = r4.toString()     // Catch: java.lang.Throwable -> L44
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r2, r7)     // Catch: java.lang.Throwable -> L44
            return r1
        L44:
            r7 = move-exception
            goto L70
        L46:
            r4 = move-exception
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r4)     // Catch: java.lang.Throwable -> L53
            android.database.sqlite.SQLiteDatabase r7 = r6.mDB     // Catch: java.lang.Throwable -> L50
            r7.endTransaction()     // Catch: java.lang.Throwable -> L50
            return r3
        L50:
            r7 = move-exception
            r3 = r1
            goto L70
        L53:
            r3 = r1
        L54:
            android.database.sqlite.SQLiteDatabase r4 = r6.mDB     // Catch: java.lang.Throwable -> L44
            r4.endTransaction()     // Catch: java.lang.Throwable -> L44
            if (r3 != 0) goto L6d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L44
            r4.<init>()     // Catch: java.lang.Throwable -> L44
            r4.append(r0)     // Catch: java.lang.Throwable -> L44
            r4.append(r7)     // Catch: java.lang.Throwable -> L44
            java.lang.String r7 = r4.toString()     // Catch: java.lang.Throwable -> L44
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r2, r7)     // Catch: java.lang.Throwable -> L44
        L6d:
            r7 = r3 ^ 1
            return r7
        L70:
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r7)     // Catch: java.lang.Throwable -> L76
            r7 = r3 ^ 1
            return r7
        L76:
            r7 = r3 ^ 1
            return r7
        L79:
            java.lang.String r7 = "open db fail"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r2, r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.database.KVDBManager.remove(java.lang.String):boolean");
    }

    @Override // com.ss.ttvideoengine.database.IKVStorage
    public boolean removeString(String str) {
        return remove(str);
    }

    public boolean save(String str, String str2) {
        boolean z = false;
        if (this.mDB == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            TTVideoEngineLog.e(TAG, "open db fail");
            return false;
        }
        TTVideoEngineLog.i(TAG, "save key: " + str + " value: " + str2);
        try {
            this.mDB.beginTransaction();
            try {
                try {
                    try {
                        this.mDB.execSQL(String.format("REPLACE INTO %s VALUES ('%s','%s',%d)", this.mTableName, str, str2, Long.valueOf(System.currentTimeMillis())));
                        this.mDB.setTransactionSuccessful();
                        this.mDB.endTransaction();
                        return true;
                    } catch (IllegalStateException e) {
                        TTVideoEngineLog.d(e);
                        this.mDB.endTransaction();
                        return true;
                    }
                } catch (SQLException e2) {
                    TTVideoEngineLog.d(e2);
                    try {
                        this.mDB.endTransaction();
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        try {
                            TTVideoEngineLog.d(th);
                            return !z;
                        } catch (Throwable unused) {
                            return !z;
                        }
                    }
                }
            } catch (Throwable unused2) {
                this.mDB.endTransaction();
                return true;
            }
        } catch (Throwable th2) {
            th = th2;
            TTVideoEngineLog.d(th);
            return !z;
        }
    }
}
