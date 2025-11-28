package com.kuaishou.weapon.p0;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class t {
    public static t E = null;
    public static final String a = "k";
    public static final String b = "p";
    public static final String c = "v";
    public static final String d = "l";
    public static final String e = "i";
    public static final String f = "a";
    public static final String g = "s";
    public static final String h = "n";
    public static final String i = "u";
    public static final String j = "c";
    public static final String k = "r";
    public static final String l = "b";
    public static final String m = "m";
    public static final String n = "el";
    public static final String o = "ail";
    public static final String p = "aps";
    public static final String q = "dp";
    public static final String r = "pcn";
    public static final String s = "pst";
    public static final String t = "d";
    public static final String u = "at";
    public static final String v = "dm";
    public static final String w = "rm";
    public static final String x = "pc";
    public static final String y = "cbl";
    public a B;
    public SQLiteDatabase C;
    public Context D;
    public int z = 1;
    public String A = "create table wp(k INTEGER PRIMARY KEY ON CONFLICT ABORT,p TEXT UNIQUE ON CONFLICT ABORT,v TEXT,n INTEGER,s INTEGER,i INTEGER,u INTEGER,el INTEGER,c INTEGER,r INTEGER,aps INTEGER,dp TEXT,pcn TEXT,b TEXT,m TEXT,ail BLOB,pst INTEGER,d INTEGER,at INTEGER,dm TEXT,rm INTEGER,l TEXT,pc INTEGER DEFAULT -1,a TEXT,cbl INTEGER)";

    public class a extends SQLiteOpenHelper {
        public a(Context context) {
            super(context, bg.p, (SQLiteDatabase.CursorFactory) null, t.this.z);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.execSQL(t.this.A);
            } catch (Throwable unused) {
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i >= 3 || i2 < 3) {
                return;
            }
            try {
                sQLiteDatabase.beginTransaction();
                try {
                    sQLiteDatabase.execSQL("ALTER TABLE wp ADD COLUMN pc INTEGER  DEFAULT -1");
                    sQLiteDatabase.setTransactionSuccessful();
                    sQLiteDatabase.endTransaction();
                } catch (Throwable unused) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public t(Context context) {
        this.D = context.getApplicationContext();
        this.B = new a(context.getApplicationContext());
        try {
            if (context.getFilesDir().getParentFile().exists()) {
                this.C = this.B.getWritableDatabase();
            }
        } catch (Throwable unused) {
        }
    }

    public int a(int i2, int i3) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(i, Integer.valueOf(i3));
            return this.C.update(bg.q, contentValues, "k=" + i2, null);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public s b(String str) {
        Cursor cursorQuery;
        s sVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            cursorQuery = this.C.query(bg.q, null, "p=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        s sVar2 = new s();
                        try {
                            sVar2.a = cursorQuery.getInt(cursorQuery.getColumnIndex("k"));
                            sVar2.b = cursorQuery.getInt(cursorQuery.getColumnIndex("n"));
                            sVar2.c = cursorQuery.getString(cursorQuery.getColumnIndex("p"));
                            sVar2.e = cursorQuery.getString(cursorQuery.getColumnIndex("a"));
                            sVar2.h = cursorQuery.getString(cursorQuery.getColumnIndex("l"));
                            sVar2.d = cursorQuery.getString(cursorQuery.getColumnIndex("v"));
                            sVar2.n = cursorQuery.getString(cursorQuery.getColumnIndex(q));
                            sVar2.p = cursorQuery.getInt(cursorQuery.getColumnIndex(p));
                            sVar2.o = cursorQuery.getString(cursorQuery.getColumnIndex(r));
                            sVar2.q = cursorQuery.getInt(cursorQuery.getColumnIndex("at"));
                            sVar2.s = cursorQuery.getLong(cursorQuery.getColumnIndex(s));
                            sVar2.t = cursorQuery.getInt(cursorQuery.getColumnIndex("d"));
                            sVar2.w = cursorQuery.getInt(cursorQuery.getColumnIndex(w));
                            sVar2.j = cursorQuery.getString(cursorQuery.getColumnIndex("dm"));
                            sVar2.x = cursorQuery.getInt(cursorQuery.getColumnIndex(x));
                            boolean z = true;
                            if (cursorQuery.getInt(cursorQuery.getColumnIndex(y)) != 1) {
                                z = false;
                            }
                            sVar2.y = z;
                            sVar = sVar2;
                        } catch (Throwable unused) {
                            sVar = sVar2;
                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return sVar;
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            if (cursorQuery == null || cursorQuery.isClosed()) {
                return sVar;
            }
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return sVar;
    }

    public int c(int i2) {
        Cursor cursorQuery;
        int i3 = 0;
        try {
            cursorQuery = this.C.query(bg.q, new String[]{"n"}, "k=" + i2, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("n"));
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return i3;
                }
            }
            if (cursorQuery == null || cursorQuery.isClosed()) {
                return i3;
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return i3;
    }

    public void d() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(i, (Integer) 0);
        try {
            this.C.update(bg.q, contentValues, "u=1", null);
        } catch (Throwable unused) {
        }
    }

    public void c() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("n", (Integer) 0);
        try {
            this.C.update(bg.q, contentValues, "n=-1", null);
        } catch (Throwable unused) {
        }
    }

    public boolean d(int i2) {
        Cursor cursorQuery;
        boolean z = false;
        try {
            cursorQuery = this.C.query(bg.q, new String[]{"s"}, "k=" + i2, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex("s")) == 1) {
                            z = true;
                        }
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return z;
                }
            }
            if (cursorQuery == null || cursorQuery.isClosed()) {
                return z;
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return z;
    }

    public long a(s sVar) {
        if (sVar == null) {
            return 0L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("n", Integer.valueOf(sVar.b));
        contentValues.put(p, Integer.valueOf(sVar.p));
        contentValues.put("p", sVar.c);
        contentValues.put("a", sVar.e);
        contentValues.put("l", sVar.h);
        contentValues.put("v", sVar.d);
        contentValues.put(q, sVar.n);
        contentValues.put("a", sVar.e);
        contentValues.put(r, sVar.o);
        contentValues.put(s, Long.valueOf(sVar.s));
        contentValues.put(w, Integer.valueOf(sVar.w));
        contentValues.put("at", Integer.valueOf(sVar.q));
        contentValues.put(x, Integer.valueOf(sVar.x));
        contentValues.put(y, Integer.valueOf(sVar.y ? 1 : 0));
        if (!TextUtils.isEmpty(sVar.j)) {
            contentValues.put("dm", sVar.j);
        }
        try {
            if (!b(sVar.a)) {
                contentValues.put("k", Integer.valueOf(sVar.a));
                return this.C.insert(bg.q, null, contentValues);
            }
            SQLiteDatabase sQLiteDatabase = this.C;
            return sQLiteDatabase.update(bg.q, contentValues, "k=" + sVar.a, null);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public void b() {
        ArrayList arrayList = new ArrayList();
        for (s sVar : a()) {
            if (!dl.a(sVar.e)) {
                arrayList.add(sVar);
            }
        }
        try {
            r rVarA = r.a();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                s sVar2 = (s) it.next();
                if (rVarA != null) {
                    rVarA.a(sVar2.e);
                }
                this.C.delete(bg.q, "k=" + sVar2.a, null);
                List<Integer> list = r.b;
                if (list != null && !list.contains(Integer.valueOf(sVar2.a))) {
                    dl.c(this.D.getFilesDir().getCanonicalPath() + bg.j + sVar2.a);
                }
                if (rVarA.b() != null && rVarA.b().get(sVar2.c) != null) {
                    dl.c(this.D.getFileStreamPath(sVar2.c).getAbsolutePath());
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void c(int i2, int i3) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(x, Integer.valueOf(i3));
            this.C.update(bg.q, contentValues, "k=" + i2, null);
        } catch (Throwable unused) {
        }
    }

    public s a(int i2) {
        Cursor cursorQuery;
        s sVar = null;
        try {
            cursorQuery = this.C.query(bg.q, null, "k=" + i2, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        s sVar2 = new s();
                        try {
                            sVar2.a = i2;
                            sVar2.b = cursorQuery.getInt(cursorQuery.getColumnIndex("n"));
                            sVar2.c = cursorQuery.getString(cursorQuery.getColumnIndex("p"));
                            sVar2.e = cursorQuery.getString(cursorQuery.getColumnIndex("a"));
                            sVar2.h = cursorQuery.getString(cursorQuery.getColumnIndex("l"));
                            sVar2.d = cursorQuery.getString(cursorQuery.getColumnIndex("v"));
                            sVar2.n = cursorQuery.getString(cursorQuery.getColumnIndex(q));
                            sVar2.p = cursorQuery.getInt(cursorQuery.getColumnIndex(p));
                            sVar2.o = cursorQuery.getString(cursorQuery.getColumnIndex(r));
                            sVar2.q = cursorQuery.getInt(cursorQuery.getColumnIndex("at"));
                            sVar2.s = cursorQuery.getLong(cursorQuery.getColumnIndex(s));
                            sVar2.t = cursorQuery.getInt(cursorQuery.getColumnIndex("d"));
                            sVar2.w = cursorQuery.getInt(cursorQuery.getColumnIndex(w));
                            sVar2.j = cursorQuery.getString(cursorQuery.getColumnIndex("dm"));
                            sVar2.x = cursorQuery.getInt(cursorQuery.getColumnIndex(x));
                            boolean z = true;
                            if (cursorQuery.getInt(cursorQuery.getColumnIndex(y)) != 1) {
                                z = false;
                            }
                            sVar2.y = z;
                            sVar = sVar2;
                        } catch (Throwable unused) {
                            sVar = sVar2;
                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return sVar;
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            if (cursorQuery == null || cursorQuery.isClosed()) {
                return sVar;
            }
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return sVar;
    }

    public void b(int i2, int i3) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("n", Integer.valueOf(i3));
            this.C.update(bg.q, contentValues, "k=" + i2, null);
        } catch (Throwable unused) {
        }
    }

    public static synchronized t a(Context context) {
        try {
            if (E == null) {
                E = new t(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return E;
    }

    public boolean b(int i2) {
        Cursor cursorQuery;
        boolean z = false;
        try {
            cursorQuery = this.C.query(bg.q, new String[]{"p"}, "k=" + i2, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        z = true;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return z;
                }
            }
            if (cursorQuery == null || cursorQuery.isClosed()) {
                return z;
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b6 A[PHI: r1
  0x00b6: PHI (r1v2 android.database.Cursor) = (r1v1 android.database.Cursor), (r1v4 android.database.Cursor) binds: [B:20:0x00b4, B:15:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.kuaishou.weapon.p0.s> a() {
        /*
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r9.C     // Catch: java.lang.Throwable -> Lad
            java.lang.String r2 = "wp"
            r7 = 0
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lad
            if (r1 == 0) goto La4
        L16:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> Lae
            if (r2 == 0) goto La4
            com.kuaishou.weapon.p0.s r2 = new com.kuaishou.weapon.p0.s     // Catch: java.lang.Throwable -> Lae
            r2.<init>()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "k"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Lae
            int r3 = r1.getInt(r3)     // Catch: java.lang.Throwable -> Lae
            r2.a = r3     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "p"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = r1.getString(r3)     // Catch: java.lang.Throwable -> Lae
            r2.c = r3     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "a"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = r1.getString(r3)     // Catch: java.lang.Throwable -> Lae
            r2.e = r3     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "l"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = r1.getString(r3)     // Catch: java.lang.Throwable -> Lae
            r2.h = r3     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "v"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = r1.getString(r3)     // Catch: java.lang.Throwable -> Lae
            r2.d = r3     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "pst"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Lae
            long r3 = r1.getLong(r3)     // Catch: java.lang.Throwable -> Lae
            r2.s = r3     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "d"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Lae
            int r3 = r1.getInt(r3)     // Catch: java.lang.Throwable -> Lae
            r2.t = r3     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "rm"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Lae
            int r3 = r1.getInt(r3)     // Catch: java.lang.Throwable -> Lae
            r2.w = r3     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "pc"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Lae
            int r3 = r1.getInt(r3)     // Catch: java.lang.Throwable -> Lae
            r2.x = r3     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = "cbl"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Lae
            int r3 = r1.getInt(r3)     // Catch: java.lang.Throwable -> Lae
            r4 = 1
            if (r3 != r4) goto L9c
            goto L9d
        L9c:
            r4 = 0
        L9d:
            r2.y = r4     // Catch: java.lang.Throwable -> Lae
            r0.add(r2)     // Catch: java.lang.Throwable -> Lae
            goto L16
        La4:
            if (r1 == 0) goto Lb9
            boolean r2 = r1.isClosed()
            if (r2 != 0) goto Lb9
            goto Lb6
        Lad:
            r1 = 0
        Lae:
            if (r1 == 0) goto Lb9
            boolean r2 = r1.isClosed()
            if (r2 != 0) goto Lb9
        Lb6:
            r1.close()
        Lb9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.t.a():java.util.List");
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.C.delete(bg.q, "p=?", new String[]{str});
        } catch (Throwable unused) {
        }
    }
}
