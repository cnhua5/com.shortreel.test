package com.thinkup.basead.n;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;

/* loaded from: classes7.dex */
public final class o {
    private static o o;
    private Context m;

    /* renamed from: com.thinkup.basead.n.o$o, reason: collision with other inner class name */
    public static class C0494o {
        public static final String m = "offer_id";
        public static final String m0 = "CREATE TABLE IF NOT EXISTS my_offer_cap_pacing (offer_id TEXT,offer_cap INTEGER,offer_pacing INTEGER,show_num INTEGER,show_time INTEGER,record_date INTEGER )";
        public static final String n = "offer_cap";
        public static final String o = "my_offer_cap_pacing";
        public static final String o0 = "offer_pacing";
        public static final String om = "show_time";
        public static final String on = "record_date";
        public static final String oo = "show_num";
    }

    private o(Context context) {
        this.m = context;
    }

    public static o o(Context context) {
        if (o == null) {
            o = new o(context);
        }
        return o;
    }

    private synchronized boolean o0(String str) {
        Cursor cursorQuery = n.o(this.m).getReadableDatabase().query(C0494o.o, new String[]{"offer_id"}, "offer_id = ?", new String[]{str}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046 A[Catch: all -> 0x0041, DONT_GENERATE, PHI: r11
  0x0046: PHI (r11v8 android.database.Cursor) = 
  (r11v5 android.database.Cursor)
  (r11v6 android.database.Cursor)
  (r11v7 android.database.Cursor)
  (r11v9 android.database.Cursor)
 binds: [B:22:0x004b, B:26:0x0052, B:34:0x005f, B:18:0x0044] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:13:0x003c, B:19:0x0046, B:30:0x0058, B:31:0x005b, B:25:0x004f), top: B:42:0x0002, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized java.util.List<com.thinkup.basead.o0.n> m(java.lang.String r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            r0 = 0
            android.content.Context r1 = r10.m     // Catch: java.lang.Throwable -> L4a java.lang.OutOfMemoryError -> L4e java.lang.Exception -> L5c
            com.thinkup.basead.n.n r1 = com.thinkup.basead.n.n.o(r1)     // Catch: java.lang.Throwable -> L4a java.lang.OutOfMemoryError -> L4e java.lang.Exception -> L5c
            android.database.sqlite.SQLiteDatabase r2 = r1.getReadableDatabase()     // Catch: java.lang.Throwable -> L4a java.lang.OutOfMemoryError -> L4e java.lang.Exception -> L5c
            java.lang.String r3 = "my_offer_cap_pacing"
            java.lang.String r5 = "offer_cap <= show_num AND record_date = ? AND offer_cap  >= ?"
            java.lang.String r1 = "0"
            java.lang.String[] r6 = new java.lang.String[]{r11, r1}     // Catch: java.lang.Throwable -> L4a java.lang.OutOfMemoryError -> L4e java.lang.Exception -> L5c
            r8 = 0
            r9 = 0
            r4 = 0
            r7 = 0
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L4a java.lang.OutOfMemoryError -> L4e java.lang.Exception -> L5c
            if (r11 == 0) goto L44
            int r1 = r11.getCount()     // Catch: java.lang.Throwable -> L4b java.lang.OutOfMemoryError -> L4f java.lang.Exception -> L5d
            if (r1 <= 0) goto L44
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4b java.lang.OutOfMemoryError -> L4f java.lang.Exception -> L5d
            r1.<init>()     // Catch: java.lang.Throwable -> L4b java.lang.OutOfMemoryError -> L4f java.lang.Exception -> L5d
        L2b:
            boolean r2 = r11.moveToNext()     // Catch: java.lang.Throwable -> L4b java.lang.OutOfMemoryError -> L4f java.lang.Exception -> L5d
            if (r2 == 0) goto L39
            com.thinkup.basead.o0.n r2 = o(r11)     // Catch: java.lang.Throwable -> L4b java.lang.OutOfMemoryError -> L4f java.lang.Exception -> L5d
            r1.add(r2)     // Catch: java.lang.Throwable -> L4b java.lang.OutOfMemoryError -> L4f java.lang.Exception -> L5d
            goto L2b
        L39:
            r11.close()     // Catch: java.lang.Throwable -> L4b java.lang.OutOfMemoryError -> L4f java.lang.Exception -> L5d
            r11.close()     // Catch: java.lang.Throwable -> L41
            monitor-exit(r10)
            return r1
        L41:
            r0 = move-exception
            r11 = r0
            goto L60
        L44:
            if (r11 == 0) goto L62
        L46:
            r11.close()     // Catch: java.lang.Throwable -> L41
            goto L62
        L4a:
            r11 = r0
        L4b:
            if (r11 == 0) goto L62
            goto L46
        L4e:
            r11 = r0
        L4f:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L55
            if (r11 == 0) goto L62
            goto L46
        L55:
            r0 = move-exception
            if (r11 == 0) goto L5b
            r11.close()     // Catch: java.lang.Throwable -> L41
        L5b:
            throw r0     // Catch: java.lang.Throwable -> L41
        L5c:
            r11 = r0
        L5d:
            if (r11 == 0) goto L62
            goto L46
        L60:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L41
            throw r11
        L62:
            monitor-exit(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.n.o.m(java.lang.String):java.util.List");
    }

    public final synchronized void n(String str) {
        String str2;
        synchronized (this) {
            try {
                str2 = "record_date != '" + str + "'";
            } catch (Exception unused) {
            }
            if (n.o(this.m).getWritableDatabase() == null) {
                return;
            }
            n.o(this.m).getWritableDatabase().delete(C0494o.o, str2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038 A[Catch: all -> 0x0033, DONT_GENERATE, PHI: r11
  0x0038: PHI (r11v8 android.database.Cursor) = 
  (r11v5 android.database.Cursor)
  (r11v6 android.database.Cursor)
  (r11v7 android.database.Cursor)
  (r11v9 android.database.Cursor)
 binds: [B:18:0x003d, B:22:0x0044, B:30:0x0051, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:9:0x002e, B:15:0x0038, B:26:0x004a, B:27:0x004d, B:21:0x0041), top: B:38:0x0002, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized com.thinkup.basead.o0.n o(java.lang.String r11) {
        /*
            r10 = this;
            monitor-enter(r10)
            r0 = 0
            android.content.Context r1 = r10.m     // Catch: java.lang.Throwable -> L3c java.lang.OutOfMemoryError -> L40 java.lang.Exception -> L4e
            com.thinkup.basead.n.n r1 = com.thinkup.basead.n.n.o(r1)     // Catch: java.lang.Throwable -> L3c java.lang.OutOfMemoryError -> L40 java.lang.Exception -> L4e
            android.database.sqlite.SQLiteDatabase r2 = r1.getReadableDatabase()     // Catch: java.lang.Throwable -> L3c java.lang.OutOfMemoryError -> L40 java.lang.Exception -> L4e
            java.lang.String r3 = "my_offer_cap_pacing"
            java.lang.String r5 = "offer_id = ?"
            java.lang.String[] r6 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L3c java.lang.OutOfMemoryError -> L40 java.lang.Exception -> L4e
            r8 = 0
            r9 = 0
            r4 = 0
            r7 = 0
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L3c java.lang.OutOfMemoryError -> L40 java.lang.Exception -> L4e
            if (r11 == 0) goto L36
            int r1 = r11.getCount()     // Catch: java.lang.Throwable -> L3d java.lang.OutOfMemoryError -> L41 java.lang.Exception -> L4f
            if (r1 <= 0) goto L36
            r11.moveToNext()     // Catch: java.lang.Throwable -> L3d java.lang.OutOfMemoryError -> L41 java.lang.Exception -> L4f
            com.thinkup.basead.o0.n r1 = o(r11)     // Catch: java.lang.Throwable -> L3d java.lang.OutOfMemoryError -> L41 java.lang.Exception -> L4f
            r11.close()     // Catch: java.lang.Throwable -> L3d java.lang.OutOfMemoryError -> L41 java.lang.Exception -> L4f
            r11.close()     // Catch: java.lang.Throwable -> L33
            monitor-exit(r10)
            return r1
        L33:
            r0 = move-exception
            r11 = r0
            goto L52
        L36:
            if (r11 == 0) goto L54
        L38:
            r11.close()     // Catch: java.lang.Throwable -> L33
            goto L54
        L3c:
            r11 = r0
        L3d:
            if (r11 == 0) goto L54
            goto L38
        L40:
            r11 = r0
        L41:
            java.lang.System.gc()     // Catch: java.lang.Throwable -> L47
            if (r11 == 0) goto L54
            goto L38
        L47:
            r0 = move-exception
            if (r11 == 0) goto L4d
            r11.close()     // Catch: java.lang.Throwable -> L33
        L4d:
            throw r0     // Catch: java.lang.Throwable -> L33
        L4e:
            r11 = r0
        L4f:
            if (r11 == 0) goto L54
            goto L38
        L52:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L33
            throw r11
        L54:
            monitor-exit(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.n.o.o(java.lang.String):com.thinkup.basead.o0.n");
    }

    public final synchronized long o(com.thinkup.basead.o0.n nVar) {
        synchronized (this) {
            if (nVar == null) {
                return 0L;
            }
            try {
                if (n.o(this.m).getWritableDatabase() == null) {
                    return -1L;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("offer_id", nVar.o);
                contentValues.put(C0494o.oo, Integer.valueOf(nVar.o0));
                contentValues.put("show_time", Long.valueOf(nVar.oo));
                contentValues.put(C0494o.on, nVar.om);
                contentValues.put(C0494o.n, Integer.valueOf(nVar.m));
                contentValues.put(C0494o.o0, Long.valueOf(nVar.n));
                if (o0(nVar.o)) {
                    return n.o(this.m).getWritableDatabase().update(C0494o.o, contentValues, "offer_id = '" + nVar.o + "'", null);
                }
                return n.o(this.m).getWritableDatabase().insert(C0494o.o, null, contentValues);
            } catch (Exception e) {
                e.printStackTrace();
                return -1L;
            }
        }
    }

    private static com.thinkup.basead.o0.n o(Cursor cursor) {
        com.thinkup.basead.o0.n nVar = new com.thinkup.basead.o0.n();
        nVar.o = cursor.getString(cursor.getColumnIndex("offer_id"));
        nVar.o0 = cursor.getInt(cursor.getColumnIndex(C0494o.oo));
        nVar.oo = cursor.getLong(cursor.getColumnIndex("show_time"));
        nVar.om = cursor.getString(cursor.getColumnIndex(C0494o.on));
        nVar.m = cursor.getInt(cursor.getColumnIndex(C0494o.n));
        nVar.n = cursor.getLong(cursor.getColumnIndex(C0494o.o0));
        return nVar;
    }
}
