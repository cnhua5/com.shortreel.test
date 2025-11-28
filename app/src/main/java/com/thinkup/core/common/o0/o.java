package com.thinkup.core.common.o0;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.provider.BaseColumns;
import android.util.Pair;
import com.mbridge.msdk.foundation.download.Command;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class o extends n<com.thinkup.core.common.on.o0> {
    public static final String m = "2";
    public static final String n = "3";
    public static final String o = "1";
    public static final String o0 = "4";
    private static volatile o on;
    private final String om;

    /* renamed from: com.thinkup.core.common.o0.o$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ com.thinkup.core.common.on.o0 o;

        public AnonymousClass1(com.thinkup.core.common.on.o0 o0Var) {
            o0Var = o0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            o.this.m(o0Var);
        }
    }

    /* renamed from: com.thinkup.core.common.o0.o$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ int n;
        final /* synthetic */ String o;
        final /* synthetic */ long o0;

        public AnonymousClass2(String str, String str2, int i, long j) {
            str = str;
            str = str2;
            i = i;
            j = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (o.this.o0(str, str) != null) {
                o.this.o(str, str, i, j);
            } else {
                o.this.n(str, str, i, j);
            }
        }
    }

    /* renamed from: com.thinkup.core.common.o0.o$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ com.thinkup.core.common.on.o0 m;
        final /* synthetic */ boolean o;

        public AnonymousClass3(boolean z, com.thinkup.core.common.on.o0 o0Var) {
            z = z;
            o0Var = o0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (z) {
                o.o(o.this, o0Var);
            } else {
                o.m(o.this, o0Var);
            }
        }
    }

    /* renamed from: com.thinkup.core.common.o0.o$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ List o;

        public AnonymousClass4(List list) {
            list = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this) {
                try {
                    Pair pairN = o.n((List<Pair<String, String>>) list);
                    o.this.o0().delete(C0542o.o, (String) pairN.first, (String[]) pairN.second);
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* renamed from: com.thinkup.core.common.o0.o$o */
    public static class C0542o implements BaseColumns {
        public static final String m = "event_type";
        public static final String m0 = "source_id";
        public static final String mm = "month";
        public static final String mn = "day";
        public static final String mo = "extra";
        public static final String n = "app";
        public static final String n0 = "hour";
        public static final String nm = "req_num";
        public static final String nn = "rule_id";
        public static final String no = "time_stamp";
        public static final String o = "ad_frequency";
        public static final String o0 = "format";
        public static final String o00 = "fail_count";
        public static final String o0m = "CREATE TABLE IF NOT EXISTS ad_frequency(_id INTEGER PRIMARY KEY AUTOINCREMENT ,event_type TEXT ,app TEXT ,network_id TEXT ,format TEXT ,network_format TEXT ,placement_id TEXT ,source_id TEXT ,extra TEXT ,month INTEGER ,day INTEGER ,hour INTEGER , req_num INTEGER , time_stamp INTEGER)";
        public static final String o0n = "ALTER TABLE ad_frequency ADD COLUMN rule_id INTEGER;";
        public static final String o0o = "next_req_timestamp";
        public static final String om = "network_format";
        public static final String on = "placement_id";
        public static final String oo = "network_id";
        public static final String oo0 = "ALTER TABLE ad_frequency ADD COLUMN fail_count INTEGER;";
        public static final String ooo = "ALTER TABLE ad_frequency ADD COLUMN next_req_timestamp INTEGER;";
    }

    private o(o0 o0Var) {
        super(o0Var);
        this.om = "AdFrequencyDao";
    }

    public static o o(o0 o0Var) {
        if (on == null) {
            synchronized (o.class) {
                try {
                    if (on == null) {
                        on = new o(o0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return on;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x003c A[Catch: all -> 0x0040, DONT_GENERATE, PHI: r0 r4
  0x003c: PHI (r0v2 com.thinkup.core.common.on.o0) = (r0v0 com.thinkup.core.common.on.o0), (r0v3 com.thinkup.core.common.on.o0) binds: [B:54:0x0047, B:46:0x003a] A[DONT_GENERATE, DONT_INLINE]
  0x003c: PHI (r4v4 android.database.Cursor) = (r4v2 android.database.Cursor), (r4v8 android.database.Cursor) binds: [B:54:0x0047, B:46:0x003a] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:47:0x003c, B:56:0x004a, B:60:0x004f, B:61:0x0052, B:53:0x0044), top: B:64:0x0044, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.core.common.on.o0 n(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            r0 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = "select * from ad_frequency where event_type = '2' and %s = '"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L42
            r1.append(r4)     // Catch: java.lang.Throwable -> L42
            java.lang.String r4 = "' order by time_stamp DESC limit 1"
            r1.append(r4)     // Catch: java.lang.Throwable -> L42
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L42
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> L42
            java.lang.String r4 = java.lang.String.format(r4, r5)     // Catch: java.lang.Throwable -> L42
            android.database.sqlite.SQLiteDatabase r5 = r3.n()     // Catch: java.lang.Throwable -> L42
            android.database.Cursor r4 = r5.rawQuery(r4, r0)     // Catch: java.lang.Throwable -> L42
            java.util.List r5 = o(r4)     // Catch: java.lang.Throwable -> L38
            boolean r1 = r5.isEmpty()     // Catch: java.lang.Throwable -> L38
            if (r1 != 0) goto L3a
            r1 = 0
            java.lang.Object r5 = r5.get(r1)     // Catch: java.lang.Throwable -> L38
            com.thinkup.core.common.on.o0 r5 = (com.thinkup.core.common.on.o0) r5     // Catch: java.lang.Throwable -> L38
            r0 = r5
            goto L3a
        L38:
            r5 = move-exception
            goto L44
        L3a:
            if (r4 == 0) goto L4a
        L3c:
            r4.close()     // Catch: java.lang.Throwable -> L40
            goto L4a
        L40:
            r4 = move-exception
            goto L53
        L42:
            r5 = move-exception
            r4 = r0
        L44:
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L4c
            if (r4 == 0) goto L4a
            goto L3c
        L4a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L40
            return r0
        L4c:
            r5 = move-exception
            if (r4 == 0) goto L52
            r4.close()     // Catch: java.lang.Throwable -> L40
        L52:
            throw r5     // Catch: java.lang.Throwable -> L40
        L53:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0.o.n(java.lang.String, java.lang.String):com.thinkup.core.common.on.o0");
    }

    @SuppressLint({Command.HTTP_HEADER_RANGE})
    public final com.thinkup.core.common.on.o0 o0(String str, String str2) {
        Throwable th;
        com.thinkup.core.common.on.o0 o0Var;
        com.thinkup.core.common.on.o0 o0Var2;
        synchronized (this) {
            Cursor cursor = null;
            o0Var2 = null;
            try {
                Cursor cursorQuery = n().query(C0542o.o, null, String.format("event_type = ? and %s = ?", str2), new String[]{"1", str}, null, null, null, "1");
                while (cursorQuery.moveToNext()) {
                    try {
                        String str3 = str2;
                        o0Var2 = new com.thinkup.core.common.on.o0(cursorQuery.getString(cursorQuery.getColumnIndex("event_type")), cursorQuery.getString(cursorQuery.getColumnIndex(str2)), str3, cursorQuery.getLong(cursorQuery.getColumnIndex(C0542o.no)), cursorQuery.getInt(cursorQuery.getColumnIndex(C0542o.nm)));
                        str2 = str3;
                    } catch (Throwable th2) {
                        th = th2;
                        com.thinkup.core.common.on.o0 o0Var3 = o0Var2;
                        cursor = cursorQuery;
                        o0Var = o0Var3;
                        try {
                            th.printStackTrace();
                            if (cursor != null) {
                                cursor.close();
                            }
                            o0Var2 = o0Var;
                            return o0Var2;
                        } finally {
                        }
                    }
                }
                cursorQuery.close();
            } catch (Throwable th3) {
                th = th3;
                o0Var = null;
            }
        }
        return o0Var2;
    }

    public final void oo(String str, String str2) {
        synchronized (this) {
            try {
            } finally {
            }
            if (o0() == null) {
                return;
            }
            o0().delete(C0542o.o, "event_type = ? and month != ? or day != ?", new String[]{"2", str, str2});
        }
    }

    public final void m(com.thinkup.core.common.on.o0 o0Var) {
        synchronized (this) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("event_type", "2");
                    contentValues.put("app", o0Var.mm());
                    contentValues.put("placement_id", o0Var.o0());
                    contentValues.put("network_id", o0Var.m());
                    contentValues.put("format", o0Var.n());
                    contentValues.put(C0542o.om, o0Var.mn());
                    contentValues.put(C0542o.m0, o0Var.oo());
                    contentValues.put(C0542o.mm, Integer.valueOf(o0Var.om()));
                    contentValues.put(C0542o.mn, Integer.valueOf(o0Var.on()));
                    contentValues.put(C0542o.n0, Integer.valueOf(o0Var.m0()));
                    contentValues.put(C0542o.no, Long.valueOf(o0Var.mo()));
                    o0().insert(C0542o.o, null, contentValues);
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(com.thinkup.core.common.on.o0 o0Var) {
        try {
            com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.o0.o.1
                final /* synthetic */ com.thinkup.core.common.on.o0 o;

                public AnonymousClass1(com.thinkup.core.common.on.o0 o0Var2) {
                    o0Var = o0Var2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o.this.m(o0Var);
                }
            }, 2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0033 A[Catch: all -> 0x0037, PHI: r1 r12
  0x0033: PHI (r1v3 java.util.List<com.thinkup.core.common.on.o0>) = (r1v0 java.util.List<com.thinkup.core.common.on.o0>), (r1v5 java.util.List<com.thinkup.core.common.on.o0>) binds: [B:53:0x0043, B:43:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0033: PHI (r12v4 android.database.Cursor) = (r12v3 android.database.Cursor), (r12v5 android.database.Cursor) binds: [B:53:0x0043, B:43:0x0031] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:39:0x0001, B:44:0x0033, B:55:0x0046, B:60:0x004c, B:61:0x004f, B:52:0x0040), top: B:64:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.thinkup.core.common.on.o0> o(java.lang.String r12, java.lang.String r13) {
        /*
            r11 = this;
            monitor-enter(r11)
            java.util.Date r0 = new java.util.Date     // Catch: java.lang.Throwable -> L37
            r0.<init>()     // Catch: java.lang.Throwable -> L37
            r1 = 0
            java.lang.String r2 = "event_type = ? and %s = ? and month = ? and day = ?"
            java.lang.Object[] r13 = new java.lang.Object[]{r13}     // Catch: java.lang.Throwable -> L3d
            java.lang.String r6 = java.lang.String.format(r2, r13)     // Catch: java.lang.Throwable -> L3d
            android.database.sqlite.SQLiteDatabase r3 = r11.n()     // Catch: java.lang.Throwable -> L3d
            java.lang.String r4 = "ad_frequency"
            java.lang.String r13 = "2"
            java.lang.String r2 = com.thinkup.core.o.m.o(r0)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r0 = com.thinkup.core.o.m.m(r0)     // Catch: java.lang.Throwable -> L3d
            java.lang.String[] r7 = new java.lang.String[]{r13, r12, r2, r0}     // Catch: java.lang.Throwable -> L3d
            r9 = 0
            r10 = 0
            r5 = 0
            r8 = 0
            android.database.Cursor r12 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L3d
            java.util.List r1 = o(r12)     // Catch: java.lang.Throwable -> L3a
            if (r12 == 0) goto L46
        L33:
            r12.close()     // Catch: java.lang.Throwable -> L37
            goto L46
        L37:
            r0 = move-exception
            r12 = r0
            goto L50
        L3a:
            r0 = move-exception
            r13 = r0
            goto L40
        L3d:
            r0 = move-exception
            r13 = r0
            r12 = r1
        L40:
            r13.printStackTrace()     // Catch: java.lang.Throwable -> L48
            if (r12 == 0) goto L46
            goto L33
        L46:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L37
            return r1
        L48:
            r0 = move-exception
            r13 = r0
            if (r12 == 0) goto L4f
            r12.close()     // Catch: java.lang.Throwable -> L37
        L4f:
            throw r13     // Catch: java.lang.Throwable -> L37
        L50:
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0.o.o(java.lang.String, java.lang.String):java.util.List");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void n(String str, String str2, int i, long j) {
        synchronized (this) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("event_type", "1");
                    contentValues.put(C0542o.nm, Integer.valueOf(i));
                    contentValues.put(C0542o.no, Long.valueOf(j));
                    switch (str2.hashCode()) {
                        case -1928631512:
                            if (str2.equals(C0542o.om)) {
                                contentValues.put(C0542o.om, str);
                                break;
                            }
                            break;
                        case -1698410561:
                            if (str2.equals(C0542o.m0)) {
                                contentValues.put(C0542o.m0, str);
                                break;
                            }
                            break;
                        case -1268779017:
                            if (str2.equals("format")) {
                                contentValues.put("format", str);
                                break;
                            }
                            break;
                        case -478232372:
                            if (str2.equals("network_id")) {
                                contentValues.put("network_id", str);
                                break;
                            }
                            break;
                        case 96801:
                            if (str2.equals("app")) {
                                contentValues.put("app", str);
                                break;
                            }
                            break;
                        case 1224358069:
                            if (str2.equals("placement_id")) {
                                contentValues.put("placement_id", str);
                                break;
                            }
                            break;
                    }
                    o0().insert(C0542o.o, null, contentValues);
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o0(com.thinkup.core.common.on.o0 o0Var) {
        synchronized (this) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(C0542o.no, Long.valueOf(o0Var.mo()));
                contentValues.put(C0542o.o0o, Long.valueOf(o0Var.nm()));
                contentValues.put(C0542o.o00, Integer.valueOf(o0Var.no()));
                contentValues.put(C0542o.nm, Integer.valueOf(o0Var.o));
                if (o0().update(C0542o.o, contentValues, String.format("%s = ? and %s = ? and %s = ?", "event_type", C0542o.m0, C0542o.nn), new String[]{o0Var.o(), o0Var.oo(), String.valueOf(o0Var.n0())}) < 0) {
                    o0Var.oo();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0037 A[Catch: all -> 0x003b, PHI: r1 r12
  0x0037: PHI (r1v3 java.util.List<com.thinkup.core.common.on.o0>) = (r1v0 java.util.List<com.thinkup.core.common.on.o0>), (r1v5 java.util.List<com.thinkup.core.common.on.o0>) binds: [B:53:0x0047, B:43:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x0037: PHI (r12v4 android.database.Cursor) = (r12v3 android.database.Cursor), (r12v5 android.database.Cursor) binds: [B:53:0x0047, B:43:0x0035] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:39:0x0001, B:44:0x0037, B:55:0x004a, B:60:0x0050, B:61:0x0053, B:52:0x0044), top: B:66:0x0001, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.thinkup.core.common.on.o0> m(java.lang.String r12, java.lang.String r13) {
        /*
            r11 = this;
            monitor-enter(r11)
            java.util.Date r0 = new java.util.Date     // Catch: java.lang.Throwable -> L3b
            r0.<init>()     // Catch: java.lang.Throwable -> L3b
            r1 = 0
            java.lang.String r2 = "event_type = ? and %s = ? and month = ? and day = ? and hour = ?"
            java.lang.Object[] r13 = new java.lang.Object[]{r13}     // Catch: java.lang.Throwable -> L41
            java.lang.String r6 = java.lang.String.format(r2, r13)     // Catch: java.lang.Throwable -> L41
            android.database.sqlite.SQLiteDatabase r3 = r11.n()     // Catch: java.lang.Throwable -> L41
            java.lang.String r4 = "ad_frequency"
            java.lang.String r13 = "2"
            java.lang.String r2 = com.thinkup.core.o.m.o(r0)     // Catch: java.lang.Throwable -> L41
            java.lang.String r5 = com.thinkup.core.o.m.m(r0)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = com.thinkup.core.o.m.n(r0)     // Catch: java.lang.Throwable -> L41
            java.lang.String[] r7 = new java.lang.String[]{r13, r12, r2, r5, r0}     // Catch: java.lang.Throwable -> L41
            r9 = 0
            r10 = 0
            r5 = 0
            r8 = 0
            android.database.Cursor r12 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L41
            java.util.List r1 = o(r12)     // Catch: java.lang.Throwable -> L3e
            if (r12 == 0) goto L4a
        L37:
            r12.close()     // Catch: java.lang.Throwable -> L3b
            goto L4a
        L3b:
            r0 = move-exception
            r12 = r0
            goto L54
        L3e:
            r0 = move-exception
            r13 = r0
            goto L44
        L41:
            r0 = move-exception
            r13 = r0
            r12 = r1
        L44:
            r13.printStackTrace()     // Catch: java.lang.Throwable -> L4c
            if (r12 == 0) goto L4a
            goto L37
        L4a:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L3b
            return r1
        L4c:
            r0 = move-exception
            r13 = r0
            if (r12 == 0) goto L53
            r12.close()     // Catch: java.lang.Throwable -> L3b
        L53:
            throw r13     // Catch: java.lang.Throwable -> L3b
        L54:
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0.o.m(java.lang.String, java.lang.String):java.util.List");
    }

    @SuppressLint({Command.HTTP_HEADER_RANGE})
    private static List<com.thinkup.core.common.on.o0> o(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    arrayList.add(new com.thinkup.core.common.on.o0(cursor.getString(cursor.getColumnIndex("event_type")), cursor.getString(cursor.getColumnIndex("app")), cursor.getString(cursor.getColumnIndex("network_id")), cursor.getString(cursor.getColumnIndex("format")), cursor.getString(cursor.getColumnIndex(C0542o.om)), cursor.getString(cursor.getColumnIndex("placement_id")), cursor.getString(cursor.getColumnIndex(C0542o.m0)), cursor.getInt(cursor.getColumnIndex(C0542o.mm)), cursor.getInt(cursor.getColumnIndex(C0542o.mn)), cursor.getInt(cursor.getColumnIndex(C0542o.n0)), cursor.getLong(cursor.getColumnIndex(C0542o.no))));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    private void n(com.thinkup.core.common.on.o0 o0Var) {
        synchronized (this) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("event_type", o0Var.o());
                    contentValues.put(C0542o.nn, Integer.valueOf(o0Var.n0()));
                    contentValues.put(C0542o.m0, o0Var.oo());
                    contentValues.put(C0542o.no, Long.valueOf(o0Var.mo()));
                    contentValues.put(C0542o.o0o, Long.valueOf(o0Var.nm()));
                    contentValues.put(C0542o.o00, Integer.valueOf(o0Var.no()));
                    contentValues.put(C0542o.nm, Integer.valueOf(o0Var.o));
                    if (o0().insert(C0542o.o, null, contentValues) < 0) {
                        o0Var.oo();
                    }
                } catch (Throwable unused) {
                    o0Var.oo();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(String str, String str2, int i, long j) {
        try {
            com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.o0.o.2
                final /* synthetic */ String m;
                final /* synthetic */ int n;
                final /* synthetic */ String o;
                final /* synthetic */ long o0;

                public AnonymousClass2(String str3, String str22, int i2, long j2) {
                    str = str3;
                    str = str22;
                    i = i2;
                    j = j2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (o.this.o0(str, str) != null) {
                        o.this.o(str, str, i, j);
                    } else {
                        o.this.n(str, str, i, j);
                    }
                }
            }, 2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static /* synthetic */ void m(o oVar, com.thinkup.core.common.on.o0 o0Var) {
        synchronized (oVar) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("event_type", o0Var.o());
                    contentValues.put(C0542o.nn, Integer.valueOf(o0Var.n0()));
                    contentValues.put(C0542o.m0, o0Var.oo());
                    contentValues.put(C0542o.no, Long.valueOf(o0Var.mo()));
                    contentValues.put(C0542o.o0o, Long.valueOf(o0Var.nm()));
                    contentValues.put(C0542o.o00, Integer.valueOf(o0Var.no()));
                    contentValues.put(C0542o.nm, Integer.valueOf(o0Var.o));
                    if (oVar.o0().insert(C0542o.o, null, contentValues) < 0) {
                        o0Var.oo();
                    }
                } catch (Throwable unused) {
                    o0Var.oo();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(String str, String str2, int i, long j) {
        synchronized (this) {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(C0542o.nm, Integer.valueOf(i));
                    contentValues.put(C0542o.no, Long.valueOf(j));
                    o0().update(C0542o.o, contentValues, String.format("event_type = ? and %s = ?", str2), new String[]{"1", str});
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Pair<String, String[]> n(List<Pair<String, String>> list) {
        String[] strArr;
        StringBuilder sb = new StringBuilder();
        if (list == null || list.isEmpty()) {
            strArr = null;
        } else {
            strArr = new String[list.size()];
            for (int i = 0; i < list.size(); i++) {
                Pair<String, String> pair = list.get(i);
                sb.append((String) pair.first);
                if (i != list.size() - 1) {
                    sb.append(" and ");
                }
                strArr[i] = (String) pair.second;
            }
        }
        return new Pair<>(sb.toString(), strArr);
    }

    public final void o(com.thinkup.core.common.on.o0 o0Var, boolean z) {
        if (o0Var == null) {
            return;
        }
        try {
            com.thinkup.core.common.ooo.m.m.o().n(new Runnable() { // from class: com.thinkup.core.common.o0.o.3
                final /* synthetic */ com.thinkup.core.common.on.o0 m;
                final /* synthetic */ boolean o;

                public AnonymousClass3(boolean z2, com.thinkup.core.common.on.o0 o0Var2) {
                    z = z2;
                    o0Var = o0Var2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (z) {
                        o.o(o.this, o0Var);
                    } else {
                        o.m(o.this, o0Var);
                    }
                }
            }, 13);
        } catch (Throwable unused) {
        }
    }

    @SuppressLint({Command.HTTP_HEADER_RANGE})
    public final List<com.thinkup.core.common.on.o0> o(List<Pair<String, String>> list, int i) {
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Pair<String, String[]> pairN = n(list);
                cursorQuery = i > 0 ? n().query(C0542o.o, null, (String) pairN.first, (String[]) pairN.second, null, null, "time_stamp DESC", String.valueOf(i)) : n().query(C0542o.o, null, (String) pairN.first, (String[]) pairN.second, null, null, "time_stamp DESC", null);
                while (cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("event_type"));
                        long j = cursorQuery.getLong(cursorQuery.getColumnIndex(C0542o.no));
                        int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex(C0542o.nm));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(C0542o.m0));
                        int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex(C0542o.nn));
                        int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex(C0542o.o00));
                        long j2 = cursorQuery.getLong(cursorQuery.getColumnIndex(C0542o.o0o));
                        com.thinkup.core.common.on.o0 o0Var = new com.thinkup.core.common.on.o0(string, string2, C0542o.m0, j, i2);
                        o0Var.o(i3);
                        o0Var.m(i4);
                        o0Var.m(j2);
                        arrayList.add(o0Var);
                    } catch (Throwable unused) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return arrayList;
                    }
                }
            } catch (Throwable unused2) {
                cursorQuery = null;
            }
            try {
                cursorQuery.close();
            } catch (Throwable unused3) {
            }
        }
        return arrayList;
    }

    public final void o(List<Pair<String, String>> list) {
        com.thinkup.core.common.ooo.m.m.o().n(new Runnable() { // from class: com.thinkup.core.common.o0.o.4
            final /* synthetic */ List o;

            public AnonymousClass4(List list2) {
                list = list2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this) {
                    try {
                        Pair pairN = o.n((List<Pair<String, String>>) list);
                        o.this.o0().delete(C0542o.o, (String) pairN.first, (String[]) pairN.second);
                    } catch (Throwable unused) {
                    }
                }
            }
        }, 13);
    }

    public static /* synthetic */ void o(o oVar, com.thinkup.core.common.on.o0 o0Var) {
        synchronized (oVar) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(C0542o.no, Long.valueOf(o0Var.mo()));
                contentValues.put(C0542o.o0o, Long.valueOf(o0Var.nm()));
                contentValues.put(C0542o.o00, Integer.valueOf(o0Var.no()));
                contentValues.put(C0542o.nm, Integer.valueOf(o0Var.o));
                if (oVar.o0().update(C0542o.o, contentValues, String.format("%s = ? and %s = ? and %s = ?", "event_type", C0542o.m0, C0542o.nn), new String[]{o0Var.o(), o0Var.oo(), String.valueOf(o0Var.n0())}) < 0) {
                    o0Var.oo();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
