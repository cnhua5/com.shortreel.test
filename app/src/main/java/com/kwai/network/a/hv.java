package com.kwai.network.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class hv implements xu {
    public static final String[] c = {"count(*)"};
    public static volatile hv d;
    public ev a = new gv(ServiceManager.getContext(), gv.b);
    public final fv b = new fv();

    public static hv a() {
        if (d == null) {
            synchronized (hv.class) {
                try {
                    if (d == null) {
                        d = new hv();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    private synchronized long b() {
        long j;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.a.getReadableDatabase().query("kwai_custom_actions", c, null, null, null, null, null);
                cursorQuery.moveToFirst();
                j = cursorQuery.getLong(0);
            } catch (Exception e) {
                nd.c(e);
                j = 0;
            }
        } finally {
            aa.a((Closeable) cursorQuery);
        }
        return j;
    }

    private synchronized void c(List list) {
        try {
            nd.a("ReportActionDBManager", "write actionList size= " + list.size());
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    try {
                        SQLiteDatabase readableDatabase = this.a.getReadableDatabase();
                        try {
                            readableDatabase.beginTransaction();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                readableDatabase.insert("kwai_custom_actions", null, a(it.next()));
                            }
                            readableDatabase.setTransactionSuccessful();
                            readableDatabase.endTransaction();
                        } catch (Exception e) {
                            e = e;
                            sQLiteDatabase = readableDatabase;
                            nd.c(e);
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Throwable th) {
                            th = th;
                            sQLiteDatabase = readableDatabase;
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Exception e2) {
                                    nd.c(e2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception e4) {
                nd.c(e4);
            }
        } finally {
        }
    }

    private synchronized void d(List<String> list) {
        nd.a("ReportActionDBManager", "delete size= " + list.size());
        SQLiteDatabase readableDatabase = null;
        try {
            try {
                readableDatabase = this.a.getReadableDatabase();
                readableDatabase.beginTransaction();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
                readableDatabase.setTransactionSuccessful();
            } finally {
            }
        } catch (Exception e) {
            nd.c(e);
            if (readableDatabase != null) {
            }
        }
        try {
            readableDatabase.endTransaction();
        } catch (Exception e2) {
            nd.c(e2);
        }
    }

    @Override // com.kwai.network.a.xu
    public synchronized /* bridge */ /* synthetic */ void add(Object obj) {
        b(obj);
    }

    @Override // com.kwai.network.a.xu
    public void clear() {
    }

    @Override // com.kwai.network.a.xu
    public List<yu> remove(int i) {
        return Collections.EMPTY_LIST;
    }

    @Override // com.kwai.network.a.xu
    public synchronized /* bridge */ /* synthetic */ long size() {
        return b();
    }

    private synchronized void b(Object obj) {
        nd.a("ReportActionDBManager", "write = " + obj);
        try {
            this.a.getReadableDatabase().insert("kwai_custom_actions", null, a(obj));
        } catch (Exception e) {
            nd.c(e);
        }
    }

    @Override // com.kwai.network.a.xu
    public synchronized /* bridge */ /* synthetic */ List a(int i) {
        return b(i);
    }

    private synchronized void b(String str) {
        nd.a("ReportActionDBManager", "deleteAction action = " + str);
        try {
            this.a.getReadableDatabase().delete("kwai_custom_actions", "actionId=?", new String[]{str});
        } catch (Exception e) {
            nd.c(e);
        }
    }

    public synchronized /* bridge */ /* synthetic */ void a(String str) {
        b(str);
    }

    @Override // com.kwai.network.a.xu
    public synchronized /* bridge */ /* synthetic */ void a(List list) {
        c(list);
    }

    @Override // com.kwai.network.a.xu
    public synchronized /* bridge */ /* synthetic */ void b(List list) {
        d(list);
    }

    private synchronized List b(int i) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.a.getReadableDatabase().query("kwai_custom_actions", new String[]{"actionId", "aLog"}, null, null, null, null, null, "0," + i);
                while (cursorQuery.moveToNext()) {
                    try {
                        yu yuVarA = a(cursorQuery);
                        if (yuVarA != null) {
                            arrayList.add(yuVarA);
                        }
                    } catch (Exception e) {
                        nd.c(e);
                    }
                }
            } catch (Exception e2) {
                nd.c(e2);
            }
        } finally {
            aa.a((Closeable) cursorQuery);
        }
        return arrayList;
    }

    public ContentValues a(Object obj) {
        yu yuVar = (yu) obj;
        nd.a("ReportActionDBManager", "getContentValue: " + yuVar.a);
        ContentValues contentValues = new ContentValues();
        contentValues.put("actionId", yuVar.a);
        contentValues.put("aLog", yuVar.b.toString());
        return contentValues;
    }

    public synchronized yu a(@NonNull Cursor cursor) {
        yu yuVar;
        String string = cursor.getString(0);
        String string2 = cursor.getString(1);
        yuVar = null;
        if (this.b != null) {
            try {
                yuVar = new yu(string, new JSONObject(string2));
            } catch (JSONException e) {
                nd.c(e);
            }
        } else {
            throw null;
        }
        return yuVar;
    }
}
