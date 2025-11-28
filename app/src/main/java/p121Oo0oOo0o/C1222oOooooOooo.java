package p121Oo0oOo0o;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.database.DatabaseIOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p034O0oOO0oO.oOoOoOoO;
import p034O0oOO0oO.oOooOoOooO;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo0oɚOo0oϨɚ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1222oOooooOooo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final String[] f3382oOoOoOoO = {"name", "length", "last_touch_timestamp"};

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f3383oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String f3384oOooooOooo;

    public C1222oOooooOooo(oOooOoOooO oooooooooo) {
        this.f3383oOooOoOooO = oooooooooo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m2765oOOoooOOoo(String str) {
        return "ExoPlayerCacheFileMetadata" + str;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m2766oOooOoOooO(SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m2767O000oO000o(long j) throws DatabaseIOException {
        try {
            String hexString = Long.toHexString(j);
            this.f3384oOooooOooo = m2765oOOoooOOoo(hexString);
            if (oOoOoOoO.m692oOooooOooo(this.f3383oOooOoOooO.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f3383oOooOoOooO.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    oOoOoOoO.m689oOOoooOOoo(writableDatabase, 2, hexString, 1);
                    m2766oOooOoOooO(writableDatabase, this.f3384oOooooOooo);
                    writableDatabase.execSQL("CREATE TABLE " + this.f3384oOooooOooo + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m2768O00ooO00oo(String str) throws DatabaseIOException {
        AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3384oOooooOooo);
        try {
            this.f3383oOooOoOooO.getWritableDatabase().delete(this.f3384oOooooOooo, "name = ?", new String[]{str});
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m2769O0O0oO0O0o(Set set) throws DatabaseIOException {
        AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3384oOooooOooo);
        try {
            SQLiteDatabase writableDatabase = this.f3383oOooOoOooO.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f3384oOooooOooo, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m2770O0OOoO0OOo(String str, long j, long j2) throws SQLException, DatabaseIOException {
        AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3384oOooooOooo);
        try {
            SQLiteDatabase writableDatabase = this.f3383oOooOoOooO.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow(this.f3384oOooooOooo, null, contentValues);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Cursor m2771oOoOoOoO() {
        AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3384oOooooOooo);
        return this.f3383oOooOoOooO.getReadableDatabase().query(this.f3384oOooooOooo, f3382oOoOoOoO, null, null, null, null, null);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Map m2772oOooooOooo() throws DatabaseIOException {
        try {
            Cursor cursorM2771oOoOoOoO = m2771oOoOoOoO();
            try {
                HashMap map = new HashMap(cursorM2771oOoOoOoO.getCount());
                while (cursorM2771oOoOoOoO.moveToNext()) {
                    map.put((String) AbstractC6466oOooOoOooO.m17693O000oO000o(cursorM2771oOoOoOoO.getString(0)), new C1221oOooOoOooO(cursorM2771oOoOoOoO.getLong(1), cursorM2771oOoOoOoO.getLong(2)));
                }
                cursorM2771oOoOoOoO.close();
                return map;
            } finally {
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }
}
