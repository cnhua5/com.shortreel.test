package p186o00o0o00o0;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.bdtracker.C2763oOooooOooo;
import java.util.Iterator;

/* renamed from: o00o0Ʃo00o0శƩ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public class O000oO000o extends SQLiteOpenHelper {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C2763oOooooOooo f16399oOOoooOOoo;

    public O000oO000o(C2763oOooooOooo c2763oOooooOooo, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(c2763oOooooOooo.m6957O0o00O0o00(), str, cursorFactory, i);
        this.f16399oOOoooOOoo = c2763oOooooOooo;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.beginTransaction();
            Iterator it = OO0OOO0O.m16450OOo0OOo0().values().iterator();
            while (it.hasNext()) {
                String strM16459oOoOoOoO = ((OO0OOO0O) it.next()).m16459oOoOoOoO();
                if (strM16459oOoOoOoO != null) {
                    sQLiteDatabase.execSQL(strM16459oOoOoOoO);
                }
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        onUpgrade(sQLiteDatabase, i, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.f16399oOOoooOOoo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug(5, "Database upgrade from:{} to:{}", Integer.valueOf(i), Integer.valueOf(i2));
        try {
            sQLiteDatabase.beginTransaction();
            Iterator it = OO0OOO0O.m16450OOo0OOo0().values().iterator();
            while (it.hasNext()) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + ((OO0OOO0O) it.next()).mo6915O0oo0O0oo0());
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            try {
                AbstractC6307ooO0OooO0O.m16645O0Oo0O0Oo0(sQLiteDatabase);
                onCreate(sQLiteDatabase);
            } catch (Throwable th) {
            }
        }
        AbstractC6307ooO0OooO0O.m16645O0Oo0O0Oo0(sQLiteDatabase);
        onCreate(sQLiteDatabase);
    }
}
