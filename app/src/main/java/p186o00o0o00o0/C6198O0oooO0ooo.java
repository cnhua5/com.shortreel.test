package p186o00o0o00o0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.bdtracker.C2762oOooOoOooO;
import com.bytedance.bdtracker.C2763oOooooOooo;
import com.bytedance.bdtracker.O000oO000o;
import com.bytedance.bdtracker.oOOoooOOoo;
import com.bytedance.bdtracker.oOoOoOoO;
import com.google.android.gms.common.Scopes;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.O0oooŷO0oooـŷ */
/* loaded from: classes3.dex */
public class C6198O0oooO0ooo {

    /* renamed from: oOoOŞoOoO๓Ş */
    public final C6190O0o0OO0o0O f16442oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final O000oO000o f16443oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final C2763oOooooOooo f16444oOooooOooo;

    public C6198O0oooO0ooo(C2763oOooooOooo c2763oOooooOooo, String str) {
        O000oO000o o000oO000o = new O000oO000o(c2763oOooooOooo, str, null, 51);
        this.f16443oOooOoOooO = o000oO000o;
        this.f16444oOooooOooo = c2763oOooooOooo;
        this.f16442oOoOoOoO = new C6190O0o0OO0o0O(c2763oOooooOooo, o000oO000o);
    }

    /* renamed from: O000oŠO000o͗Š */
    public final List m16380O000oO000o(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("local_time_ms")) {
                    try {
                        arrayList.add(Long.valueOf(jSONObjectOptJSONObject.getLong("local_time_ms")));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: O00ooťO00ooӂť */
    public synchronized Map m16381O00ooO00oo(String str) {
        HashMap map;
        boolean z;
        map = new HashMap();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.f16443oOooOoOooO.getWritableDatabase().rawQuery("SELECT * FROM profile WHERE _app_id=? ORDER BY _id DESC LIMIT 200", new String[]{str});
            while (cursorRawQuery.moveToNext()) {
                oOoOoOoO oooooooo = new oOoOoOoO();
                oooooooo.mo6949oOooOoOooO(cursorRawQuery);
                String strM16675oOoOoOoO = AbstractC6307ooO0OooO0O.m16675oOoOoOoO(oooooooo.f16480O0OooO0Ooo);
                List arrayList = (List) map.get(strM16675oOoOoOoO);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(strM16675oOoOoOoO, arrayList);
                }
                arrayList.add(oooooooo);
            }
            z = false;
        } catch (Throwable th) {
            try {
                boolean z2 = th instanceof SQLiteBlobTooBigException;
                this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(5, "Query profiles for appId:{} failed", th, str);
                AbstractC6279oOO0oOO0.m16584oOoOoOoO(this.f16444oOooooOooo.f8305OOOoOOOo, th);
                AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(cursorRawQuery);
                z = z2;
            } finally {
                AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(cursorRawQuery);
            }
        }
        if (z) {
            m16392O0oo0O0oo0();
        }
        return map;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final Set m16382O0O0oO0O0o(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        boolean z;
        HashSet hashSet = new HashSet();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT `user_unique_id` FROM " + str + " WHERE _app_id= ?", new String[]{str2});
            while (true) {
                z = false;
                if (!cursorRawQuery.moveToNext()) {
                    break;
                }
                hashSet.add(cursorRawQuery.getString(0));
            }
        } catch (Throwable th) {
            try {
                z = th instanceof SQLiteBlobTooBigException;
                this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(5, "Query uuid set from table:{} for appId:{} failed", th, str, str2);
                AbstractC6279oOO0oOO0.m16584oOoOoOoO(this.f16444oOooooOooo.f8305OOOoOOOo, th);
            } finally {
                AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(cursorRawQuery);
            }
        }
        if (z) {
            m16392O0oo0O0oo0();
        }
        return hashSet;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public synchronized void m16383O0OOoO0OOo() {
        SQLiteDatabase writableDatabase;
        Throwable th;
        try {
            writableDatabase = this.f16443oOooOoOooO.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                for (OO0OOO0O oo0ooo0o : OO0OOO0O.m16450OOo0OOo0().values()) {
                    if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(oo0ooo0o.m16459oOoOoOoO())) {
                        writableDatabase.delete(oo0ooo0o.mo6915O0oo0O0oo0(), null, null);
                    }
                }
                writableDatabase.setTransactionSuccessful();
                AbstractC6307ooO0OooO0O.m16645O0Oo0O0Oo0(writableDatabase);
            } catch (Throwable th2) {
                th = th2;
                try {
                    this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(5, "Clear database failed", th, new Object[0]);
                    AbstractC6279oOO0oOO0.m16584oOoOoOoO(this.f16444oOooooOooo.f8305OOOoOOOo, th);
                } finally {
                    if (writableDatabase != null) {
                        AbstractC6307ooO0OooO0O.m16645O0Oo0O0Oo0(writableDatabase);
                    }
                }
            }
        } catch (Throwable th3) {
            writableDatabase = null;
            th = th3;
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final synchronized void m16384O0Oo0O0Oo0(SQLiteDatabase sQLiteDatabase, C6233Ooo0OOoo0O c6233Ooo0OOoo0O) {
        try {
            sQLiteDatabase.beginTransaction();
        } finally {
            try {
            } finally {
            }
        }
        if (sQLiteDatabase.insert("packV2", null, c6233Ooo0OOoo0O.m16460oOooooOooo(null)) < 0) {
            return;
        }
        List<C6227OoO0oOoO0o> list = c6233Ooo0OOoo0O.f16640Oo0OoOo0Oo;
        if (list != null) {
            for (C6227OoO0oOoO0o c6227OoO0oOoO0o : list) {
                sQLiteDatabase.delete("launch", "_id = ?", new String[]{String.valueOf(c6227OoO0oOoO0o.f16475O000oO000o)});
                LogUtils.sendObject("event_pack", c6227OoO0oOoO0o);
            }
        }
        List<o0000o0000> list2 = c6233Ooo0OOoo0O.f16639Oo0OOOo0OO;
        if (list2 != null) {
            for (o0000o0000 o0000o0000Var : list2) {
                sQLiteDatabase.delete("page", "session_id = ? and page_key = ?", new String[]{String.valueOf(o0000o0000Var.f16478O0OOoO0OOo), AbstractC6307ooO0OooO0O.m16675oOoOoOoO(o0000o0000Var.f16655Oo0OOOo0OO)});
                LogUtils.sendObject("event_pack", o0000o0000Var);
            }
        }
        List<C6209OOOoOOOo> list3 = c6233Ooo0OOoo0O.f16638Oo00oOo00o;
        if (list3 != null) {
            for (C6209OOOoOOOo c6209OOOoOOOo : list3) {
                sQLiteDatabase.delete("custom_event", "_id = ?", new String[]{String.valueOf(c6209OOOoOOOo.f16475O000oO000o)});
                LogUtils.sendObject("event_pack", c6209OOOoOOOo);
            }
        }
        List<C2762oOooOoOooO> list4 = c6233Ooo0OOoo0O.f16637OOoOOOoO;
        if (list4 != null) {
            for (C2762oOooOoOooO c2762oOooOoOooO : list4) {
                sQLiteDatabase.delete("eventv3", "_id = ?", new String[]{String.valueOf(c2762oOooOoOooO.f16475O000oO000o)});
                LogUtils.sendObject("event_pack", c2762oOooOoOooO);
            }
        }
        if (c6233Ooo0OOoo0O.f16642Oo0oOOo0oO != null) {
            sQLiteDatabase.delete("trace", "_app_id= ? ", new String[]{String.valueOf(c6233Ooo0OOoo0O.f16486O0oOoO0oOo)});
            if (!LogUtils.isDisabled()) {
                Iterator it = c6233Ooo0OOoo0O.f16642Oo0oOOo0oO.iterator();
                while (it.hasNext()) {
                    LogUtils.sendObject("event_pack", (O000oO000o) it.next());
                }
            }
        }
        sQLiteDatabase.setTransactionSuccessful();
    }

    /* renamed from: O0OooūO0Oooېū */
    public synchronized void m16385O0OooO0Ooo(String str, String str2) {
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = this.f16443oOooOoOooO.getWritableDatabase();
            writableDatabase.beginTransaction();
            writableDatabase.execSQL("UPDATE launch SET ssid = ? WHERE user_unique_id = ? AND LENGTH(ssid) = 0", new String[]{str2, str});
            writableDatabase.execSQL("UPDATE page SET ssid = ? WHERE user_unique_id = ? AND LENGTH(ssid) = 0", new String[]{str2, str});
            writableDatabase.execSQL("UPDATE eventv3 SET ssid = ? WHERE user_unique_id = ? AND LENGTH(ssid) = 0", new String[]{str2, str});
            writableDatabase.execSQL("UPDATE profile SET ssid = ? WHERE user_unique_id = ? AND LENGTH(ssid) = 0", new String[]{str2, str});
            writableDatabase.execSQL("UPDATE trace SET ssid = ? WHERE user_unique_id = ? AND LENGTH(ssid) = 0", new String[]{str2, str});
            writableDatabase.setTransactionSuccessful();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public synchronized void m16386O0o00O0o00(List list) {
        SQLiteDatabase writableDatabase = null;
        try {
            try {
                writableDatabase = this.f16443oOooOoOooO.getWritableDatabase();
                writableDatabase.beginTransaction();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(Scopes.PROFILE, "_id=?", new String[]{String.valueOf(((oOoOoOoO) it.next()).f16475O000oO000o)});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                try {
                } finally {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void m16387O0o0OO0o0O(JSONObject jSONObject) {
        m16397OOoOOOoO(m16380O000oO000o(jSONObject.optJSONArray("launch")));
        m16397OOoOOOoO(m16380O000oO000o(jSONObject.optJSONArray("terminate")));
        m16397OOoOOOoO(m16380O000oO000o(jSONObject.optJSONArray("event_v3")));
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public synchronized boolean m16388O0o0oO0o0o(String str, JSONObject jSONObject) {
        SQLiteDatabase readableDatabase;
        List list;
        List list2;
        try {
            this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug(5, "Pack events for appId:{} start...", str);
            try {
                readableDatabase = this.f16443oOooOoOooO.getReadableDatabase();
            } catch (Throwable th) {
                this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(5, "Open db failed", th, new Object[0]);
                AbstractC6279oOO0oOO0.m16584oOoOoOoO(this.f16444oOooooOooo.f8305OOOoOOOo, th);
                readableDatabase = null;
            }
            HashSet<String> hashSet = new HashSet();
            if (readableDatabase != null) {
                hashSet.addAll(m16382O0O0oO0O0o(readableDatabase, "launch", str));
                hashSet.addAll(m16382O0O0oO0O0o(readableDatabase, "page", str));
                hashSet.addAll(m16382O0O0oO0O0o(readableDatabase, "eventv3", str));
                hashSet.addAll(m16382O0O0oO0O0o(readableDatabase, "custom_event", str));
            }
            if (hashSet.isEmpty()) {
                return false;
            }
            HashSet hashSet2 = new HashSet();
            try {
                SQLiteDatabase writableDatabase = this.f16443oOooOoOooO.getWritableDatabase();
                for (String str2 : hashSet) {
                    C6233Ooo0OOoo0O c6233Ooo0OOoo0O = new C6233Ooo0OOoo0O();
                    c6233Ooo0OOoo0O.f16486O0oOoO0oOo = str;
                    JSONObject jSONObject2 = new JSONObject();
                    AbstractC6307ooO0OooO0O.m16643O0O0oO0O0o(jSONObject2, jSONObject);
                    jSONObject2.remove("ssid");
                    jSONObject2.put("user_unique_id", AbstractC6307ooO0OooO0O.m16670OoOoOoOo(str2) ? JSONObject.NULL : str2);
                    c6233Ooo0OOoo0O.f16645OoO0OoO0 = jSONObject2;
                    c6233Ooo0OOoo0O.f16640Oo0OoOo0Oo = m16390O0oOOO0oOO(writableDatabase, str, str2);
                    List listM16395OOOoOOOo = m16395OOOoOOOo(writableDatabase, str, str2);
                    ArrayList arrayList = new ArrayList();
                    List listM16398oOOoooOOoo = m16398oOOoooOOoo(listM16395OOOoOOOo, arrayList, this.f16444oOooooOooo.f8293O0OOoO0OOo.f16918oOoOoOoO.isLaunchTerminateEnabled());
                    c6233Ooo0OOoo0O.f16639Oo0OOOo0OO = arrayList;
                    c6233Ooo0OOoo0O.f16641Oo0o0Oo0o0 = listM16398oOOoooOOoo;
                    c6233Ooo0OOoo0O.f16638Oo00oOo00o = m16399oOoOoOoO(writableDatabase, str, str2, c6233Ooo0OOoo0O.m16506Oo00oOo00o());
                    int iM16506Oo00oOo00o = c6233Ooo0OOoo0O.m16506Oo00oOo00o();
                    List list3 = c6233Ooo0OOoo0O.f16638Oo00oOo00o;
                    if (list3 != null) {
                        iM16506Oo00oOo00o -= list3.size();
                    }
                    c6233Ooo0OOoo0O.f16637OOoOOOoO = m16391O0oOoO0oOo(writableDatabase, str, str2, iM16506Oo00oOo00o);
                    List list4 = c6233Ooo0OOoo0O.f16640Oo0OoOo0Oo;
                    if ((list4 != null && !list4.isEmpty()) || (((list = c6233Ooo0OOoo0O.f16641Oo0o0Oo0o0) != null && !list.isEmpty()) || c6233Ooo0OOoo0O.m16505OOoOOOoO(null).length() != 0 || ((list2 = c6233Ooo0OOoo0O.f16638Oo00oOo00o) != null && !list2.isEmpty()))) {
                        c6233Ooo0OOoo0O.m16508Oo0OoOo0Oo();
                        c6233Ooo0OOoo0O.n();
                        if (this.f16444oOooooOooo.m6955O0Oo0O0Oo0(jSONObject2)) {
                            this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug(5, c6233Ooo0OOoo0O.toString(), new Object[0]);
                            hashSet2.add(str2);
                            m16384O0Oo0O0Oo0(writableDatabase, c6233Ooo0OOoo0O);
                        } else {
                            this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.warn(5, "Register to get ssid by temp header failed.", new Object[0]);
                        }
                    }
                }
            } catch (Throwable th2) {
                this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.warn(5, "Pack events for appId:{} failed", th2, str);
                AbstractC6279oOO0oOO0.m16584oOoOoOoO(this.f16444oOooooOooo.f8305OOOoOOOo, th2);
            }
            return !hashSet2.isEmpty();
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0047  */
    /* renamed from: O0oO0űO0oO0ƙű */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m16389O0oO0O0oO0(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
            o00o0Ʃo00o0శƩ.O000oŠO000o͗Š r2 = r7.f16443oOooOoOooO     // Catch: java.lang.Throwable -> L28
            android.database.sqlite.SQLiteDatabase r2 = r2.getReadableDatabase()     // Catch: java.lang.Throwable -> L28
            java.lang.String[] r8 = new java.lang.String[]{r8}     // Catch: java.lang.Throwable -> L28
            java.lang.String r3 = "SELECT * FROM packV2 WHERE _app_id= ? ORDER BY _id DESC LIMIT 8"
            android.database.Cursor r1 = r2.rawQuery(r3, r8)     // Catch: java.lang.Throwable -> L28
            if (r1 != 0) goto L18
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(r1)
            return r0
        L18:
            r8 = r0
        L19:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto L22
            int r8 = r8 + 1
            goto L19
        L22:
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(r1)
            goto L45
        L26:
            r2 = move-exception
            goto L2a
        L28:
            r2 = move-exception
            r8 = r0
        L2a:
            boolean r3 = r2 instanceof android.database.sqlite.SQLiteBlobTooBigException     // Catch: java.lang.Throwable -> L4b
            com.bytedance.bdtracker.oOoooĚoOoooюĚ r4 = r7.f16444oOooooOooo     // Catch: java.lang.Throwable -> L4b
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r4 = r4.f8292O0O0oO0O0o     // Catch: java.lang.Throwable -> L4b
            com.bytedance.applog.log.IAppLogLogger r4 = r4.f16562OoO0OOoO0O     // Catch: java.lang.Throwable -> L4b
            java.lang.String r5 = "Query event packs count failed"
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L4b
            r6 = 5
            r4.error(r6, r5, r2, r0)     // Catch: java.lang.Throwable -> L4b
            com.bytedance.bdtracker.oOoooĚoOoooюĚ r0 = r7.f16444oOooooOooo     // Catch: java.lang.Throwable -> L4b
            o00o0Ʃo00o0శƩ.o0oO0ǁo0oO0Ҋǁ r0 = r0.f8305OOOoOOOo     // Catch: java.lang.Throwable -> L4b
            p186o00o0o00o0.AbstractC6279oOO0oOO0.m16584oOoOoOoO(r0, r2)     // Catch: java.lang.Throwable -> L4b
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(r1)
            r0 = r3
        L45:
            if (r0 == 0) goto L4a
            r7.m16392O0oo0O0oo0()
        L4a:
            return r8
        L4b:
            r8 = move-exception
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.C6198O0oooO0ooo.m16389O0oO0O0oO0(java.lang.String):int");
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final List m16390O0oOOO0oOO(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = str2 == null ? sQLiteDatabase.rawQuery("SELECT * FROM launch WHERE _app_id= ? and user_unique_id is null", new String[]{str}) : sQLiteDatabase.rawQuery("SELECT * FROM launch WHERE _app_id= ? and user_unique_id = ?", new String[]{str, str2});
            while (true) {
                z = false;
                if (!cursorRawQuery.moveToNext()) {
                    break;
                }
                C6227OoO0oOoO0o c6227OoO0oOoO0o = new C6227OoO0oOoO0o();
                c6227OoO0oOoO0o.mo6949oOooOoOooO(cursorRawQuery);
                arrayList.add(c6227OoO0oOoO0o);
                if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(c6227OoO0oOoO0o.f16478O0OOoO0OOo) && m16400oOooOoOooO(sQLiteDatabase, "page", "session_id = ? LIMIT 1", new String[]{c6227OoO0oOoO0o.f16478O0OOoO0OOo}) > 0) {
                    z = true;
                }
                c6227OoO0oOoO0o.f16619Oo0OOOo0OO = !z;
            }
        } catch (Throwable th) {
            try {
                z = th instanceof SQLiteBlobTooBigException;
                this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(5, "Query launch by uuid:{} for appId:{} failed", th, str2, str);
                AbstractC6279oOO0oOO0.m16584oOoOoOoO(this.f16444oOooooOooo.f8305OOOoOOOo, th);
            } finally {
                AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(cursorRawQuery);
            }
        }
        if (z) {
            m16392O0oo0O0oo0();
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x006a  */
    /* renamed from: O0oOoųO0oOoৈų */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List m16391O0oOoO0oOo(android.database.sqlite.SQLiteDatabase r6, java.lang.String r7, java.lang.String r8, int r9) {
        /*
            r5 = this;
            if (r9 > 0) goto L8
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            return r6
        L8:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r8 != 0) goto L20
            java.lang.String r1 = "SELECT * FROM eventv3 WHERE _app_id= ? and user_unique_id is null limit 0, ?"
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L1e
            java.lang.String[] r9 = new java.lang.String[]{r7, r9}     // Catch: java.lang.Throwable -> L1e
            android.database.Cursor r6 = r6.rawQuery(r1, r9)     // Catch: java.lang.Throwable -> L1e
            goto L2e
        L1e:
            r6 = move-exception
            goto L47
        L20:
            java.lang.String r1 = "SELECT * FROM eventv3 WHERE _app_id= ? and user_unique_id = ? limit 0, ?"
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L1e
            java.lang.String[] r9 = new java.lang.String[]{r7, r8, r9}     // Catch: java.lang.Throwable -> L1e
            android.database.Cursor r6 = r6.rawQuery(r1, r9)     // Catch: java.lang.Throwable -> L1e
        L2e:
            boolean r9 = r6.moveToNext()     // Catch: java.lang.Throwable -> L40
            if (r9 == 0) goto L42
            com.bytedance.bdtracker.oOooOęoOooOၑę r9 = new com.bytedance.bdtracker.oOooOęoOooOၑę     // Catch: java.lang.Throwable -> L40
            r9.<init>()     // Catch: java.lang.Throwable -> L40
            r9.mo6949oOooOoOooO(r6)     // Catch: java.lang.Throwable -> L40
            r0.add(r9)     // Catch: java.lang.Throwable -> L40
            goto L2e
        L40:
            r9 = move-exception
            goto L4b
        L42:
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(r6)
            r6 = 0
            goto L68
        L47:
            r9 = 0
            r4 = r9
            r9 = r6
            r6 = r4
        L4b:
            boolean r1 = r9 instanceof android.database.sqlite.SQLiteBlobTooBigException     // Catch: java.lang.Throwable -> L6e
            com.bytedance.bdtracker.oOoooĚoOoooюĚ r2 = r5.f16444oOooooOooo     // Catch: java.lang.Throwable -> L6e
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r2 = r2.f8292O0O0oO0O0o     // Catch: java.lang.Throwable -> L6e
            com.bytedance.applog.log.IAppLogLogger r2 = r2.f16562OoO0OOoO0O     // Catch: java.lang.Throwable -> L6e
            java.lang.String r3 = "Query v3 event by uuid:{} for appId:{} failed"
            java.lang.Object[] r7 = new java.lang.Object[]{r8, r7}     // Catch: java.lang.Throwable -> L6e
            r8 = 5
            r2.error(r8, r3, r9, r7)     // Catch: java.lang.Throwable -> L6e
            com.bytedance.bdtracker.oOoooĚoOoooюĚ r7 = r5.f16444oOooooOooo     // Catch: java.lang.Throwable -> L6e
            o00o0Ʃo00o0శƩ.o0oO0ǁo0oO0Ҋǁ r7 = r7.f8305OOOoOOOo     // Catch: java.lang.Throwable -> L6e
            p186o00o0o00o0.AbstractC6279oOO0oOO0.m16584oOoOoOoO(r7, r9)     // Catch: java.lang.Throwable -> L6e
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(r6)
            r6 = r1
        L68:
            if (r6 == 0) goto L6d
            r5.m16392O0oo0O0oo0()
        L6d:
            return r0
        L6e:
            r7 = move-exception
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.C6198O0oooO0ooo.m16391O0oOoO0oOo(android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, int):java.util.List");
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final void m16392O0oo0O0oo0() {
        try {
            Field declaredField = CursorWindow.class.getDeclaredField("sCursorWindowSize");
            declaredField.setAccessible(true);
            int i = declaredField.getInt(null);
            if (i <= 0 || i > 8388608) {
                this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug("tryIncreaseCursorWindowSize curCursorWindowSize invalid = " + i, new Object[0]);
                return;
            }
            int i2 = i * 2;
            declaredField.setInt(null, i2);
            this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug("tryIncreaseCursorWindowSize set new curCursorWindowSize = " + i2, new Object[0]);
        } catch (Throwable th) {
            this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(5, "tryIncreaseCursorWindowSize", th, new Object[0]);
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public synchronized void m16393O0oooO0ooo(List list) {
        if (list == null) {
            return;
        }
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = this.f16443oOooOoOooO.getWritableDatabase();
            writableDatabase.beginTransaction();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C6233Ooo0OOoo0O c6233Ooo0OOoo0O = (C6233Ooo0OOoo0O) it.next();
                int i = c6233Ooo0OOoo0O.f16643OoO0OOoO0O;
                if (i != 0 && (i <= 0 || Math.abs(System.currentTimeMillis() - c6233Ooo0OOoo0O.f16476O00ooO00oo) <= 2592000000L)) {
                    int i2 = c6233Ooo0OOoo0O.f16643OoO0OOoO0O;
                    if (i2 > 0) {
                        writableDatabase.execSQL("UPDATE packV2 SET _fail= ? WHERE _id= ?", new Object[]{Integer.valueOf(i2), Long.valueOf(c6233Ooo0OOoo0O.f16475O000oO000o)});
                    }
                }
                writableDatabase.execSQL("DELETE FROM packV2 WHERE _id=?", new Object[]{Long.valueOf(c6233Ooo0OOoo0O.f16475O000oO000o)});
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public synchronized void m16394O0ooO0oo(String str, JSONObject jSONObject) {
        SQLiteDatabase writableDatabase;
        List listM16401oOooooOooo;
        this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug(5, "Pack trace events for appId:{} start...", str);
        try {
            writableDatabase = this.f16443oOooOoOooO.getWritableDatabase();
            listM16401oOooooOooo = m16401oOooooOooo(writableDatabase, str);
        } catch (Throwable th) {
            this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(5, "Pack trace events for appId:{} failed", th, str);
            AbstractC6279oOO0oOO0.m16584oOoOoOoO(this.f16444oOooooOooo.f8305OOOoOOOo, th);
        }
        if (listM16401oOooooOooo.isEmpty()) {
            return;
        }
        C6233Ooo0OOoo0O c6233Ooo0OOoo0O = new C6233Ooo0OOoo0O();
        JSONObject jSONObject2 = new JSONObject();
        AbstractC6307ooO0OooO0O.m16643O0O0oO0O0o(jSONObject2, jSONObject);
        jSONObject2.remove("user_unique_id");
        jSONObject2.remove("user_unique_id_type");
        c6233Ooo0OOoo0O.f16645OoO0OoO0 = jSONObject2;
        c6233Ooo0OOoo0O.f16486O0oOoO0oOo = str;
        c6233Ooo0OOoo0O.f16642Oo0oOOo0oO = listM16401oOooooOooo;
        m16384O0Oo0O0Oo0(writableDatabase, c6233Ooo0OOoo0O);
    }

    /* renamed from: OOOoźOOOoօź */
    public final List m16395OOOoOOOo(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = str2 == null ? sQLiteDatabase.rawQuery("SELECT * FROM page WHERE _app_id= ? and user_unique_id is null order by duration desc", new String[]{str}) : sQLiteDatabase.rawQuery("SELECT * FROM page WHERE _app_id= ? and user_unique_id = ? order by duration desc", new String[]{str, str2});
            while (cursorRawQuery.moveToNext()) {
                o0000o0000 o0000o0000Var = new o0000o0000();
                o0000o0000Var.mo6949oOooOoOooO(cursorRawQuery);
                arrayList.add(o0000o0000Var);
            }
            AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(cursorRawQuery);
            z = false;
        } catch (Throwable th) {
            try {
                boolean z2 = th instanceof SQLiteBlobTooBigException;
                this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(5, "Query pages by userId:{} failed", th, str2);
                AbstractC6279oOO0oOO0.m16584oOoOoOoO(this.f16444oOooooOooo.f8305OOOoOOOo, th);
                AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(cursorRawQuery);
                z = z2;
            } catch (Throwable th2) {
                AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(cursorRawQuery);
                throw th2;
            }
        }
        if (z) {
            m16392O0oo0O0oo0();
        }
        return arrayList;
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public synchronized void m16396OOo0OOo0(List list) {
        SQLiteDatabase writableDatabase;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            writableDatabase = this.f16443oOooOoOooO.getWritableDatabase();
        } catch (Throwable th) {
            th = th;
        }
        try {
            writableDatabase.beginTransaction();
            Iterator it = list.iterator();
            ContentValues contentValuesM16460oOooooOooo = null;
            while (it.hasNext()) {
                contentValuesM16460oOooooOooo = ((oOoOoOoO) it.next()).m16460oOooooOooo(contentValuesM16460oOooooOooo);
                writableDatabase.insert(Scopes.PROFILE, null, contentValuesM16460oOooooOooo);
            }
            writableDatabase.setTransactionSuccessful();
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = writableDatabase;
            try {
                try {
                    this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(5, "Save profiles failed", th, new Object[0]);
                    AbstractC6279oOO0oOO0.m16584oOoOoOoO(this.f16444oOooooOooo.f8305OOOoOOOo, th);
                    writableDatabase = sQLiteDatabase;
                } finally {
                    AbstractC6307ooO0OooO0O.m16645O0Oo0O0Oo0(sQLiteDatabase);
                }
            } finally {
            }
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public final void m16397OOoOOOoO(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            InterfaceC6260o0oO0o0oO0 interfaceC6260o0oO0o0oO0 = this.f16444oOooooOooo.f8305OOOoOOOo;
            long jLongValue = jCurrentTimeMillis - l.longValue();
            if (interfaceC6260o0oO0o0oO0 != null) {
                ((C6294oOoooOoo) interfaceC6260o0oO0o0oO0).m16608oOooooOooo(new C6285oOOoooOOoo(jLongValue));
            }
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public final List m16398oOOoooOOoo(List list, List list2, boolean z) {
        Iterator it;
        String strM6963O0oo0O0oo0 = this.f16444oOooooOooo.m6963O0oo0O0oo0();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            o0000o0000 o0000o0000Var = (o0000o0000) it2.next();
            if (!AbstractC6307ooO0OooO0O.m16655O0ooO0oo(o0000o0000Var.f16478O0OOoO0OOo, strM6963O0oo0O0oo0)) {
                String strM16675oOoOoOoO = AbstractC6307ooO0OooO0O.m16675oOoOoOoO(o0000o0000Var.f16478O0OOoO0OOo);
                List arrayList2 = (List) map.get(strM16675oOoOoOoO);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    map.put(strM16675oOoOoOoO, arrayList2);
                }
                arrayList2.add(o0000o0000Var);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            HashMap map2 = new HashMap();
            o0000o0000 o0000o0000Var2 = (o0000o0000) ((List) entry.getValue()).get(0);
            Iterator it3 = ((List) entry.getValue()).iterator();
            long j = 0;
            long j2 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                o0000o0000 o0000o0000Var3 = (o0000o0000) it3.next();
                Integer num = (Integer) map2.get(o0000o0000Var3.f16655Oo0OOOo0OO);
                if (o0000o0000Var3.m16511OOoOOOoO()) {
                    if (num != null) {
                        int iIntValue = num.intValue() - 1;
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        if (iIntValue > 0) {
                            map2.put(o0000o0000Var3.f16655Oo0OOOo0OO, numValueOf);
                        } else {
                            map2.remove(o0000o0000Var3.f16655Oo0OOOo0OO);
                        }
                    } else {
                        o0000o0000Var3.f16653OOoOOOoO = 1000L;
                        if (!o0000o0000Var3.f16663OoOoOOoOoO) {
                            j += 1000;
                        }
                        list2.add(o0000o0000Var3);
                    }
                    it = it3;
                } else {
                    it = it3;
                    long jMax = Math.max(1000L, o0000o0000Var3.f16653OOoOOOoO);
                    o0000o0000Var3.f16653OOoOOOoO = jMax;
                    if (!o0000o0000Var3.f16663OoOoOOoOoO) {
                        j += jMax;
                    }
                    map2.put(o0000o0000Var3.f16655Oo0OOOo0OO, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                    list2.add(o0000o0000Var3);
                }
                long j3 = !o0000o0000Var3.m16511OOoOOOoO() ? o0000o0000Var3.f16476O00ooO00oo : o0000o0000Var3.f16476O00ooO00oo + o0000o0000Var3.f16653OOoOOOoO;
                if (!o0000o0000Var3.f16663OoOoOOoOoO && j3 > j2) {
                    j2 = j3;
                    o0000o0000Var2 = o0000o0000Var3;
                }
                it3 = it;
            }
            C6322oooooooo c6322oooooooo = this.f16444oOooooOooo.f8293O0OOoO0OOo;
            if ((c6322oooooooo == null || !c6322oooooooo.f16915O0oooO0ooo.f16764oOooooOooo.contains("app_terminate")) && z) {
                C6252o0OOo0OO c6252o0OOo0OO = new C6252o0OOo0OO();
                c6252o0OOo0OO.f16478O0OOoO0OOo = (String) entry.getKey();
                c6252o0OOo0OO.f16708OOoOOOoO = j;
                c6252o0OOo0OO.f16476O00ooO00oo = j2;
                c6252o0OOo0OO.f16479O0Oo0O0Oo0 = o0000o0000Var2.f16479O0Oo0O0Oo0;
                c6252o0OOo0OO.f16480O0OooO0Ooo = o0000o0000Var2.f16480O0OooO0Ooo;
                c6252o0OOo0OO.f16481O0o00O0o00 = o0000o0000Var2.f16481O0o00O0o00;
                c6252o0OOo0OO.f16482O0o0OO0o0O = o0000o0000Var2.f16482O0o0OO0o0O;
                c6252o0OOo0OO.f16483O0o0oO0o0o = o0000o0000Var2.f16483O0o0oO0o0o;
                c6252o0OOo0OO.f16709Oo00oOo00o = j2;
                oOOoooOOoo oooooooooo = this.f16444oOooooOooo.f8302O0oo0O0oo0;
                c6252o0OOo0OO.f16477O0O0oO0O0o = oooooooooo != null ? oooooooooo.f8266O00ooO00oo.incrementAndGet() : 1000L;
                c6252o0OOo0OO.f16710Oo0OOOo0OO = null;
                if (!TextUtils.isEmpty(o0000o0000Var2.f16662OoOO0OoOO0)) {
                    c6252o0OOo0OO.f16710Oo0OOOo0OO = o0000o0000Var2.f16662OoOO0OoOO0;
                }
                JSONObject jSONObject = o0000o0000Var2.f16489O0ooO0oo;
                if (jSONObject != null && jSONObject.has("$screen_orientation")) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("$screen_orientation", o0000o0000Var2.f16489O0ooO0oo.optString("$screen_orientation"));
                        c6252o0OOo0OO.f16489O0ooO0oo = jSONObject2;
                    } catch (Throwable th) {
                        this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.warn(5, "JSON handle failed", th);
                    }
                }
                arrayList.add(c6252o0OOo0OO);
            } else {
                this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.debug(5, "Terminate event block", new Object[0]);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x006a  */
    /* renamed from: oOoOŞoOoO๓Ş */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List m16399oOoOoOoO(android.database.sqlite.SQLiteDatabase r6, java.lang.String r7, java.lang.String r8, int r9) {
        /*
            r5 = this;
            if (r9 > 0) goto L8
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            return r6
        L8:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r8 != 0) goto L20
            java.lang.String r1 = "SELECT * FROM custom_event WHERE _app_id= ? and user_unique_id is null limit 0, ?"
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L1e
            java.lang.String[] r9 = new java.lang.String[]{r7, r9}     // Catch: java.lang.Throwable -> L1e
            android.database.Cursor r6 = r6.rawQuery(r1, r9)     // Catch: java.lang.Throwable -> L1e
            goto L2e
        L1e:
            r6 = move-exception
            goto L47
        L20:
            java.lang.String r1 = "SELECT * FROM custom_event WHERE _app_id= ? and user_unique_id = ? limit 0, ?"
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L1e
            java.lang.String[] r9 = new java.lang.String[]{r7, r8, r9}     // Catch: java.lang.Throwable -> L1e
            android.database.Cursor r6 = r6.rawQuery(r1, r9)     // Catch: java.lang.Throwable -> L1e
        L2e:
            boolean r9 = r6.moveToNext()     // Catch: java.lang.Throwable -> L40
            if (r9 == 0) goto L42
            o00o0Ʃo00o0శƩ.OOOoɃOOOoअɃ r9 = new o00o0Ʃo00o0శƩ.OOOoɃOOOoअɃ     // Catch: java.lang.Throwable -> L40
            r9.<init>()     // Catch: java.lang.Throwable -> L40
            r9.mo6949oOooOoOooO(r6)     // Catch: java.lang.Throwable -> L40
            r0.add(r9)     // Catch: java.lang.Throwable -> L40
            goto L2e
        L40:
            r9 = move-exception
            goto L4b
        L42:
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(r6)
            r6 = 0
            goto L68
        L47:
            r9 = 0
            r4 = r9
            r9 = r6
            r6 = r4
        L4b:
            boolean r1 = r9 instanceof android.database.sqlite.SQLiteBlobTooBigException     // Catch: java.lang.Throwable -> L6e
            com.bytedance.bdtracker.oOoooĚoOoooюĚ r2 = r5.f16444oOooooOooo     // Catch: java.lang.Throwable -> L6e
            o00o0Ʃo00o0శƩ.OOo0ŻOOo0૭Ż r2 = r2.f8292O0O0oO0O0o     // Catch: java.lang.Throwable -> L6e
            com.bytedance.applog.log.IAppLogLogger r2 = r2.f16562OoO0OOoO0O     // Catch: java.lang.Throwable -> L6e
            java.lang.String r3 = "Query custom event by uuid:{} for appId:{} failed"
            java.lang.Object[] r7 = new java.lang.Object[]{r8, r7}     // Catch: java.lang.Throwable -> L6e
            r8 = 5
            r2.error(r8, r3, r9, r7)     // Catch: java.lang.Throwable -> L6e
            com.bytedance.bdtracker.oOoooĚoOoooюĚ r7 = r5.f16444oOooooOooo     // Catch: java.lang.Throwable -> L6e
            o00o0Ʃo00o0శƩ.o0oO0ǁo0oO0Ҋǁ r7 = r7.f8305OOOoOOOo     // Catch: java.lang.Throwable -> L6e
            p186o00o0o00o0.AbstractC6279oOO0oOO0.m16584oOoOoOoO(r7, r9)     // Catch: java.lang.Throwable -> L6e
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(r6)
            r6 = r1
        L68:
            if (r6 == 0) goto L6d
            r5.m16392O0oo0O0oo0()
        L6d:
            return r0
        L6e:
            r7 = move-exception
            p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.C6198O0oooO0ooo.m16399oOoOoOoO(android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, int):java.util.List");
    }

    /* renamed from: oOooOęoOooOၑę */
    public final int m16400oOooOoOooO(SQLiteDatabase sQLiteDatabase, String str, String str2, String[] strArr) {
        if (sQLiteDatabase == null) {
            return 0;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT count(1) FROM " + str + " WHERE " + str2, strArr);
        } catch (Throwable th) {
            try {
                this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(5, "Count table:{} failed", th, str);
                AbstractC6279oOO0oOO0.m16584oOoOoOoO(this.f16444oOooooOooo.f8305OOOoOOOo, th);
            } finally {
                AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(cursorRawQuery);
            }
        }
        if (cursorRawQuery.moveToNext()) {
            return cursorRawQuery.getInt(0);
        }
        return 0;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final List m16401oOooooOooo(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM trace WHERE _app_id= ? ", new String[]{str});
            while (cursorRawQuery.moveToNext()) {
                O000oO000o o000oO000o = new O000oO000o();
                o000oO000o.mo6949oOooOoOooO(cursorRawQuery);
                arrayList.add(o000oO000o);
            }
            AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(cursorRawQuery);
            z = false;
        } catch (Throwable th) {
            try {
                boolean z2 = th instanceof SQLiteBlobTooBigException;
                this.f16444oOooooOooo.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(5, "Query trace for appId:{} failed", th, str);
                AbstractC6279oOO0oOO0.m16584oOoOoOoO(this.f16444oOooooOooo.f8305OOOoOOOo, th);
                AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(cursorRawQuery);
                z = z2;
            } catch (Throwable th2) {
                AbstractC6307ooO0OooO0O.m16644O0OOoO0OOo(cursorRawQuery);
                throw th2;
            }
        }
        if (z) {
            m16392O0oo0O0oo0();
        }
        return arrayList;
    }
}
