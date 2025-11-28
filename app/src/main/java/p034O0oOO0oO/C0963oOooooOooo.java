package p034O0oOO0oO;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* renamed from: O0oOȧO0oOɼȧ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0963oOooooOooo implements oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final SQLiteOpenHelper f835oOooOoOooO;

    public C0963oOooooOooo(SQLiteOpenHelper sQLiteOpenHelper) {
        this.f835oOooOoOooO = sQLiteOpenHelper;
    }

    @Override // p034O0oOO0oO.oOooOoOooO
    public SQLiteDatabase getReadableDatabase() {
        return this.f835oOooOoOooO.getReadableDatabase();
    }

    @Override // p034O0oOO0oO.oOooOoOooO
    public SQLiteDatabase getWritableDatabase() {
        return this.f835oOooOoOooO.getWritableDatabase();
    }
}
