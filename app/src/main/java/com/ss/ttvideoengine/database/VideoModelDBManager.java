package com.ss.ttvideoengine.database;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* loaded from: classes7.dex */
public class VideoModelDBManager {
    private static final int MAX_CACHE_SIZE = 200;
    private static final int MIN_CACHE_SIZE = 20;
    private static final String NAME = "videomodel";
    private static final String TAG = "VideoModelDBManager";
    private static int mCacheSize = 200;
    private static SQLiteDatabase mDB = null;
    private static VideoModelDBManager mInstance = null;
    private static boolean sEnableSizeLimit = true;

    public static class CacheInfo {
        public long time = 0;
        public String videoModelStr = null;
        public String vid = null;
    }

    private VideoModelDBManager(Context context) {
        DBHelper dBHelper;
        if (context == null || (dBHelper = DBHelper.getInstance(context)) == null) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = dBHelper.getWritableDatabase();
            mDB = writableDatabase;
            if (writableDatabase != null) {
                mDB.execSQL(String.format("CREATE TABLE IF NOT EXISTS %s(vid TEXT PRIMARY KEY,videomodel TEXT,time INTEGER)", NAME));
            }
        } catch (Throwable th) {
            TTVideoEngineLog.d(th);
        }
    }

    public static void clear() {
        SQLiteDatabase sQLiteDatabase = mDB;
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            sQLiteDatabase.beginTransaction();
            try {
                try {
                    mDB.execSQL(String.format("DELETE FROM %s ", NAME));
                    mDB.setTransactionSuccessful();
                    TTVideoEngineLog.i(TAG, "all cleared");
                } catch (Exception e) {
                    TTVideoEngineLog.d(e);
                }
                mDB.endTransaction();
            } catch (Throwable th) {
                mDB.endTransaction();
                throw th;
            }
        } catch (Exception e2) {
            TTVideoEngineLog.d(e2);
        }
    }

    public static int count() {
        if (mDB == null) {
            return -1;
        }
        try {
            Cursor cursorRawQuery = mDB.rawQuery(String.format("SELECT COUNT(*) FROM %s", NAME), null);
            i = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
            cursorRawQuery.close();
        } catch (Exception e) {
            TTVideoEngineLog.d(e);
        }
        TTVideoEngineLog.d(TAG, "count:" + i);
        return i;
    }

    public static void delete(String str) {
        SQLiteDatabase sQLiteDatabase = mDB;
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            sQLiteDatabase.beginTransaction();
        } catch (Exception e) {
            TTVideoEngineLog.d(e);
        }
        try {
            try {
                mDB.execSQL(String.format("DELETE FROM %s WHERE vid='%s'", NAME, str));
                mDB.setTransactionSuccessful();
            } catch (Exception e2) {
                TTVideoEngineLog.d(e2);
            }
            TTVideoEngineLog.i(TAG, "deleted vid:" + str);
        } finally {
            mDB.endTransaction();
        }
    }

    public static VideoModelDBManager getInstance(Context context) {
        if (mInstance == null) {
            synchronized (VideoModelDBManager.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new VideoModelDBManager(context);
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public static void insert(String str, String str2) {
        if (mDB == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        TTVideoEngineLog.i(TAG, "insert vid:" + str + " videomodel:" + str2);
        try {
            mDB.beginTransaction();
            try {
                try {
                    try {
                        mDB.execSQL(String.format("REPLACE INTO %s VALUES ('%s','%s',%d)", NAME, str, str2, Long.valueOf(System.currentTimeMillis())));
                        if (sEnableSizeLimit) {
                            mDB.execSQL(String.format("DELETE FROM %s WHERE vid IN (SELECT vid FROM %s ORDER BY time DESC LIMIT -1 OFFSET %d)", NAME, NAME, Integer.valueOf(mCacheSize)));
                        }
                        mDB.setTransactionSuccessful();
                    } catch (IllegalStateException e) {
                        TTVideoEngineLog.d(e);
                    }
                    mDB.endTransaction();
                } catch (SQLException e2) {
                    TTVideoEngineLog.d(e2);
                    mDB.endTransaction();
                    int iCount = count();
                    TTVideoEngineLog.d(TAG, "sqlExcHappen count " + iCount);
                    if (iCount > 0) {
                        int i = iCount - 10;
                        mCacheSize = i;
                        if (i < 20) {
                            mCacheSize = 20;
                        }
                    }
                }
            } catch (Throwable th) {
                mDB.endTransaction();
                throw th;
            }
        } catch (Exception e3) {
            TTVideoEngineLog.d(e3);
        }
    }

    public static CacheInfo query(String str) {
        CacheInfo cacheInfo = null;
        if (!TextUtils.isEmpty(str) && mDB != null) {
            try {
                Cursor cursorRawQuery = mDB.rawQuery(String.format("SELECT * FROM %s WHERE vid='%s'", NAME, str), null);
                CacheInfo cacheInfo2 = new CacheInfo();
                try {
                    cacheInfo2.vid = str;
                    if (cursorRawQuery.moveToFirst()) {
                        cacheInfo2.videoModelStr = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(NAME));
                        cacheInfo2.time = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("time"));
                    }
                    cursorRawQuery.close();
                    TTVideoEngineLog.d(TAG, "query vid:" + str + " videomodel:" + cacheInfo2.videoModelStr);
                    return cacheInfo2;
                } catch (Exception e) {
                    e = e;
                    cacheInfo = cacheInfo2;
                    TTVideoEngineLog.d(e);
                    return cacheInfo;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return cacheInfo;
    }

    public static void setCacheSize(int i) {
        mCacheSize = i;
    }

    public static void setEnableSizeLimit(boolean z) {
        sEnableSizeLimit = z;
    }
}
