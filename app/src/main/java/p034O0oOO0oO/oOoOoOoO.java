package p034O0oOO0oO;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.AbstractC4853o0Oooo0Ooo;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: O0oOȧO0oOɼȧ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOoOoOoO {
    static {
        AbstractC4853o0Oooo0Ooo.m9197oOooOoOooO("goog.exo.database");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m689oOOoooOOoo(SQLiteDatabase sQLiteDatabase, int i, String str, int i2) throws SQLException, DatabaseIOException {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_FEATURE, Integer.valueOf(i));
            contentValues.put("instance_uid", str);
            contentValues.put("version", Integer.valueOf(i2));
            sQLiteDatabase.replaceOrThrow("ExoPlayerVersions", null, contentValues);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m690oOoOoOoO(SQLiteDatabase sQLiteDatabase, int i, String str) throws DatabaseIOException {
        try {
            if (AbstractC6462OooOoOooOo.m17667oOOOoOOO(sQLiteDatabase, "ExoPlayerVersions")) {
                sQLiteDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", m691oOooOoOooO(i, str));
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String[] m691oOooOoOooO(int i, String str) {
        return new String[]{Integer.toString(i), str};
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m692oOooooOooo(SQLiteDatabase sQLiteDatabase, int i, String str) throws DatabaseIOException {
        try {
            if (!AbstractC6462OooOoOooOo.m17667oOOOoOOO(sQLiteDatabase, "ExoPlayerVersions")) {
                return -1;
            }
            Cursor cursorQuery = sQLiteDatabase.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", m691oOooOoOooO(i, str), null, null, null);
            try {
                if (cursorQuery.getCount() == 0) {
                    cursorQuery.close();
                    return -1;
                }
                cursorQuery.moveToNext();
                int i2 = cursorQuery.getInt(0);
                cursorQuery.close();
                return i2;
            } finally {
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }
}
