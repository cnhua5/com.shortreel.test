package p330oooooooooo;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.thinkup.core.express.m.o;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p010O00oO00o.InterfaceC0851oOooOoOooO;
import p313ooOOoooOOo.AbstractC6650O0oOoO0oOo;
import p313ooOOoooOOo.O0OOoO0OOo;
import p313ooOOoooOOo.O0Oo0O0Oo0;
import p317ooOo0ooOo0.C6673oOooooOooo;
import p317ooOo0ooOo0.O000oO000o;
import p324ooo0ooo0.C6684oOooOoOooO;
import p324ooo0ooo0.C6685oOooooOooo;
import p324ooo0ooo0.O00ooO00oo;
import p324ooo0ooo0.oOoOoOoO;
import p332oooooooo.oOooOoOooO;

/* renamed from: oooooȐoooooງȐ.Oooo0ƜOooo0भƜ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6718Oooo0Oooo0 implements InterfaceC6727oOOoooOOoo, oOooOoOooO, InterfaceC6728oOoOoOoO {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final C6673oOooooOooo f19289O0Oo0O0Oo0 = C6673oOooooOooo.m18980oOooooOooo("proto");

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final InterfaceC0851oOooOoOooO f19290O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final InterfaceC0851oOooOoOooO f19291O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final O000oO000o f19292O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final p144OoOoOoOo.oOooOoOooO f19293O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final o00Oo00O f19294oOOoooOOoo;

    /* renamed from: oooooȐoooooງȐ.Oooo0ƜOooo0भƜ$oOOooşoOOooವş, reason: invalid class name */
    public interface oOOoooOOoo {
        /* renamed from: oOooOęoOooOၑę */
        Object mo19227oOooOoOooO();
    }

    /* renamed from: oooooȐoooooງȐ.Oooo0ƜOooo0भƜ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f19295oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final String f19296oOooooOooo;

        public oOoOoOoO(String str, String str2) {
            this.f19295oOooOoOooO = str;
            this.f19296oOooooOooo = str2;
        }
    }

    /* renamed from: oooooȐoooooງȐ.Oooo0ƜOooo0भƜ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC6720oOooooOooo {
        Object apply(Object obj);
    }

    public C6718Oooo0Oooo0(InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO, InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO2, O000oO000o o000oO000o, o00Oo00O o00oo00o, p144OoOoOoOo.oOooOoOooO oooooooooo) {
        this.f19294oOOoooOOoo = o00oo00o;
        this.f19290O000oO000o = interfaceC0851oOooOoOooO;
        this.f19291O00ooO00oo = interfaceC0851oOooOoOooO2;
        this.f19292O0O0oO0O0o = o000oO000o;
        this.f19293O0OOoO0OOo = oooooooooo;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static /* synthetic */ O00ooO00oo m19228O0o00O0o00(long j, Cursor cursor) {
        cursor.moveToNext();
        return O00ooO00oo.m19039oOoOoOoO().m19042oOoOoOoO(cursor.getLong(0)).m19044oOooooOooo(j).m19043oOooOoOooO();
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static /* synthetic */ List m19229O0oO0O0oO0(C6718Oooo0Oooo0 c6718Oooo0Oooo0, AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, SQLiteDatabase sQLiteDatabase) {
        List listM19279o0Ooo0Oo = c6718Oooo0Oooo0.m19279o0Ooo0Oo(sQLiteDatabase, abstractC6650O0oOoO0oOo, c6718Oooo0Oooo0.f19292O0O0oO0O0o.mo19195oOOoooOOoo());
        for (O000oO000o o000oO000o : O000oO000o.values()) {
            if (o000oO000o != abstractC6650O0oOoO0oOo.mo18841oOOoooOOoo()) {
                int iMo19195oOOoooOOoo = c6718Oooo0Oooo0.f19292O0O0oO0O0o.mo19195oOOoooOOoo() - listM19279o0Ooo0Oo.size();
                if (iMo19195oOOoooOOoo <= 0) {
                    break;
                }
                listM19279o0Ooo0Oo.addAll(c6718Oooo0Oooo0.m19279o0Ooo0Oo(sQLiteDatabase, abstractC6650O0oOoO0oOo.m18840O00ooO00oo(o000oO000o), iMo19195oOOoooOOoo));
            }
        }
        return c6718Oooo0Oooo0.m19277o0Oo0o0Oo0(listM19279o0Ooo0Oo, c6718Oooo0Oooo0.m19278o0OoOo0OoO(sQLiteDatabase, listM19279o0Ooo0Oo));
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static /* synthetic */ List m19230O0ooO0oo(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(AbstractC6650O0oOoO0oOo.m18838oOooOoOooO().mo18847oOooooOooo(cursor.getString(1)).mo18844oOOoooOOoo(p015O0O0oO0O0o.oOooOoOooO.m113oOooooOooo(cursor.getInt(2))).mo18845oOoOoOoO(m19253o0Oooo0Ooo(cursor.getString(3))).mo18846oOooOoOooO());
        }
        return arrayList;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static /* synthetic */ Object m19231OOOoOOOo(C6718Oooo0Oooo0 c6718Oooo0Oooo0, Cursor cursor) {
        c6718Oooo0Oooo0.getClass();
        while (cursor.moveToNext()) {
            c6718Oooo0Oooo0.mo19261O0OooO0Ooo(cursor.getInt(0), oOoOoOoO.EnumC6683oOooooOooo.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static /* synthetic */ SQLiteDatabase m19232Oo00oOo00o(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static /* synthetic */ Object m19233Oo0OOOo0OO(C6718Oooo0Oooo0 c6718Oooo0Oooo0, Cursor cursor) {
        c6718Oooo0Oooo0.getClass();
        while (cursor.moveToNext()) {
            c6718Oooo0Oooo0.mo19261O0OooO0Ooo(cursor.getInt(0), oOoOoOoO.EnumC6683oOooooOooo.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static /* synthetic */ Object m19234Oo0OoOo0Oo(final C6718Oooo0Oooo0 c6718Oooo0Oooo0, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        c6718Oooo0Oooo0.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        m19255o0oOOo0oOO(sQLiteDatabase.rawQuery(str2, null), new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.OOoOŽOOoOࣗŽ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19231OOOoOOOo(this.f19270oOooOoOooO, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static /* synthetic */ Boolean m19235Oo0oOOo0oO(C6718Oooo0Oooo0 c6718Oooo0Oooo0, AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, SQLiteDatabase sQLiteDatabase) {
        Long lM19276o0OOo0OO = c6718Oooo0Oooo0.m19276o0OOo0OO(sQLiteDatabase, abstractC6650O0oOoO0oOo);
        return lM19276o0OOo0OO == null ? Boolean.FALSE : (Boolean) m19255o0oOOo0oOO(c6718Oooo0Oooo0.m19286oo000oo000().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM19276o0OOo0OO.toString()}), new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.OOo0ŻOOo0૭Ż
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public static /* synthetic */ Object m19236OoO0OOoO0O(long j, AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{abstractC6650O0oOoO0oOo.mo18843oOooooOooo(), String.valueOf(p015O0O0oO0O0o.oOooOoOooO.m112oOooOoOooO(abstractC6650O0oOoO0oOo.mo18841oOOoooOOoo()))}) < 1) {
            contentValues.put("backend_name", abstractC6650O0oOoO0oOo.mo18843oOooooOooo());
            contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(p015O0O0oO0O0o.oOooOoOooO.m112oOooOoOooO(abstractC6650O0oOoO0oOo.mo18841oOOoooOOoo())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public static /* synthetic */ byte[] m19237OoOO0OoOO0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public static /* synthetic */ List m19238OoOooOoOoo(SQLiteDatabase sQLiteDatabase) {
        return (List) m19255o0oOOo0oOO(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.Ooo0oƘOoo0oฑƘ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19230O0ooO0oo((Cursor) obj);
            }
        });
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public static /* synthetic */ C6684oOooOoOooO m19239Ooo00Ooo00(C6718Oooo0Oooo0 c6718Oooo0Oooo0, Map map, C6684oOooOoOooO.C0719oOooOoOooO c0719oOooOoOooO, Cursor cursor) {
        c6718Oooo0Oooo0.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            oOoOoOoO.EnumC6683oOooooOooo enumC6683oOooooOoooM19267o00OOo00OO = c6718Oooo0Oooo0.m19267o00OOo00OO(cursor.getInt(1));
            long j = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(p324ooo0ooo0.oOoOoOoO.m19051oOoOoOoO().m19054oOoOoOoO(enumC6683oOooooOoooM19267o00OOo00OO).m19056oOooooOooo(j).m19055oOooOoOooO());
        }
        c6718Oooo0Oooo0.m19280o0o00o0o00(c0719oOooOoOooO, map);
        return c0719oOooOoOooO.m19063O000oO000o(c6718Oooo0Oooo0.m19273o0OO0o0OO0()).m19064oOOoooOOoo(c6718Oooo0Oooo0.m19271o0O0Oo0O0O()).m19065oOoOoOoO((String) c6718Oooo0Oooo0.f19293O0OOoO0OOo.get()).m19067oOooooOooo();
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public static /* synthetic */ Long m19241Ooo0oOoo0o(C6718Oooo0Oooo0 c6718Oooo0Oooo0, O0Oo0O0Oo0 o0Oo0O0Oo0, AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, SQLiteDatabase sQLiteDatabase) {
        if (c6718Oooo0Oooo0.m19275o0OOoo0OOo()) {
            c6718Oooo0Oooo0.mo19261O0OooO0Ooo(1L, oOoOoOoO.EnumC6683oOooooOooo.CACHE_FULL, o0Oo0O0Oo0.mo18797O0oO0O0oO0());
            return -1L;
        }
        long jM19269o00o0o00o0 = c6718Oooo0Oooo0.m19269o00o0o00o0(sQLiteDatabase, abstractC6650O0oOoO0oOo);
        int iMo19193O000oO000o = c6718Oooo0Oooo0.f19292O0O0oO0O0o.mo19193O000oO000o();
        byte[] bArrM18785oOooOoOooO = o0Oo0O0Oo0.mo18788O000oO000o().m18785oOooOoOooO();
        boolean z = bArrM18785oOooOoOooO.length <= iMo19193O000oO000o;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jM19269o00o0o00o0));
        contentValues.put("transport_name", o0Oo0O0Oo0.mo18797O0oO0O0oO0());
        contentValues.put("timestamp_ms", Long.valueOf(o0Oo0O0Oo0.mo18789O00ooO00oo()));
        contentValues.put("uptime_ms", Long.valueOf(o0Oo0O0Oo0.mo18798O0oOOO0oOO()));
        contentValues.put("payload_encoding", o0Oo0O0Oo0.mo18788O000oO000o().m18786oOooooOooo().m18981oOooOoOooO());
        contentValues.put("code", o0Oo0O0Oo0.mo18800oOOoooOOoo());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put(o.mn, Boolean.valueOf(z));
        contentValues.put("payload", z ? bArrM18785oOooOoOooO : new byte[0]);
        contentValues.put("product_id", o0Oo0O0Oo0.mo18795O0o0OO0o0O());
        contentValues.put("pseudonymous_id", o0Oo0O0Oo0.mo18796O0o0oO0o0o());
        contentValues.put("experiment_ids_clear_blob", o0Oo0O0Oo0.mo18790O0O0oO0O0o());
        contentValues.put("experiment_ids_encrypted_blob", o0Oo0O0Oo0.mo18791O0OOoO0OOo());
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z) {
            int iCeil = (int) Math.ceil(bArrM18785oOooOoOooO.length / iMo19193O000oO000o);
            for (int i = 1; i <= iCeil; i++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrM18785oOooOoOooO, (i - 1) * iMo19193O000oO000o, Math.min(i * iMo19193O000oO000o, bArrM18785oOooOoOooO.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : o0Oo0O0Oo0.m18794O0o00O0o00().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public static /* synthetic */ Object m19242OooOoOooOo(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public static /* synthetic */ Long m19243Oooo0Oooo0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public static /* synthetic */ Object m19244OoooOOoooO(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new oOoOoOoO(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public static /* synthetic */ Object m19245OooooOoooo(String str, oOoOoOoO.EnumC6683oOooooOooo enumC6683oOooooOooo, long j, SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (((Boolean) m19255o0oOOo0oOO(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(enumC6683oOooooOooo.getNumber())}), new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.Oo0OoƃOo0Oo෦ƃ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(enumC6683oOooooOooo.getNumber())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(enumC6683oOooooOooo.getNumber()));
        contentValues.put("events_dropped_count", Long.valueOf(j));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public static /* synthetic */ Object m19246OoooOooo(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public static /* synthetic */ Integer m19247o0000o0000(final C6718Oooo0Oooo0 c6718Oooo0Oooo0, long j, SQLiteDatabase sQLiteDatabase) {
        c6718Oooo0Oooo0.getClass();
        String[] strArr = {String.valueOf(j)};
        m19255o0oOOo0oOO(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.O0oooŷO0oooـŷ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19233Oo0OOOo0OO(this.f19262oOooOoOooO, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public static /* synthetic */ Object m19248o000Oo000O(C6718Oooo0Oooo0 c6718Oooo0Oooo0, SQLiteDatabase sQLiteDatabase) {
        c6718Oooo0Oooo0.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c6718Oooo0Oooo0.f19290O000oO000o.getTime()).execute();
        return null;
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public static /* synthetic */ C6684oOooOoOooO m19249o000oo000o(final C6718Oooo0Oooo0 c6718Oooo0Oooo0, String str, final Map map, final C6684oOooOoOooO.C0719oOooOoOooO c0719oOooOoOooO, SQLiteDatabase sQLiteDatabase) {
        c6718Oooo0Oooo0.getClass();
        return (C6684oOooOoOooO) m19255o0oOOo0oOO(sQLiteDatabase.rawQuery(str, new String[0]), new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.Oo0oOƆOo0oOࡂƆ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19239Ooo00Ooo00(this.f19276oOooOoOooO, map, c0719oOooOoOooO, (Cursor) obj);
            }
        });
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public static /* synthetic */ Object m19250o000o000(C6718Oooo0Oooo0 c6718Oooo0Oooo0, List list, AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, Cursor cursor) {
        c6718Oooo0Oooo0.getClass();
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            boolean z = cursor.getInt(7) != 0;
            O0Oo0O0Oo0.oOooOoOooO ooooooooooMo18813O0oOOO0oOO = O0Oo0O0Oo0.m18787oOooOoOooO().mo18812O0oO0O0oO0(cursor.getString(1)).mo18807O0Oo0O0Oo0(cursor.getLong(2)).mo18813O0oOOO0oOO(cursor.getLong(3));
            if (z) {
                ooooooooooMo18813O0oOOO0oOO.mo18806O0OOoO0OOo(new O0OOoO0OOo(m19254o0oO0o0oO0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                ooooooooooMo18813O0oOOO0oOO.mo18806O0OOoO0OOo(new O0OOoO0OOo(m19254o0oO0o0oO0(cursor.getString(4)), c6718Oooo0Oooo0.m19282o0o0o0o0(j)));
            }
            if (!cursor.isNull(6)) {
                ooooooooooMo18813O0oOOO0oOO.mo18805O0O0oO0O0o(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                ooooooooooMo18813O0oOOO0oOO.mo18810O0o0OO0o0O(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                ooooooooooMo18813O0oOOO0oOO.mo18811O0o0oO0o0o(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                ooooooooooMo18813O0oOOO0oOO.mo18808O0OooO0Ooo(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                ooooooooooMo18813O0oOOO0oOO.mo18809O0o00O0o00(cursor.getBlob(11));
            }
            list.add(O0o00O0o00.m19223oOooOoOooO(j, abstractC6650O0oOoO0oOo, ooooooooooMo18813O0oOOO0oOO.mo18814oOOoooOOoo()));
        }
        return null;
    }

    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public static /* synthetic */ Long m19251o00O0o00O0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public static /* synthetic */ O00ooO00oo m19252o00Oo00O(final long j, SQLiteDatabase sQLiteDatabase) {
        return (O00ooO00oo) m19255o0oOOo0oOO(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.OoO0OƌOoO0Oҏƌ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19228O0o00O0o00(j, (Cursor) obj);
            }
        });
    }

    /* renamed from: o0Oooƻo0OooԹƻ, reason: contains not printable characters */
    public static byte[] m19253o0Oooo0Ooo(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    /* renamed from: o0oO0ǁo0oO0Ҋǁ, reason: contains not printable characters */
    public static C6673oOooooOooo m19254o0oO0o0oO0(String str) {
        return str == null ? f19289O0Oo0O0Oo0 : C6673oOooooOooo.m18980oOooooOooo(str);
    }

    /* renamed from: o0oOOǃo0oOO࣒ǃ, reason: contains not printable characters */
    public static Object m19255o0oOOo0oOO(Cursor cursor, InterfaceC6720oOooooOooo interfaceC6720oOooooOooo) {
        try {
            return interfaceC6720oOooooOooo.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* renamed from: o0oOǂo0oOЪǂ, reason: contains not printable characters */
    public static String m19256o0oOo0oO(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((O0o00O0o00) it.next()).mo19225oOoOoOoO());
            if (it.hasNext()) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // p330oooooooooo.InterfaceC6727oOOoooOOoo
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public O0o00O0o00 mo19257O000oO000o(final AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, final O0Oo0O0Oo0 o0Oo0O0Oo0) {
        p323ooo0oooo0o.oOooOoOooO.m19030oOoOoOoO("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", abstractC6650O0oOoO0oOo.mo18841oOOoooOOoo(), o0Oo0O0Oo0.mo18797O0oO0O0oO0(), abstractC6650O0oOoO0oOo.mo18843oOooooOooo());
        long jLongValue = ((Long) m19274o0OOOo0OOO(new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.Ooo00ƕOoo00ชƕ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19241Ooo0oOoo0o(this.f19282oOooOoOooO, o0Oo0O0Oo0, abstractC6650O0oOoO0oOo, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return O0o00O0o00.m19223oOooOoOooO(jLongValue, abstractC6650O0oOoO0oOo, o0Oo0O0Oo0);
    }

    @Override // p330oooooooooo.InterfaceC6727oOOoooOOoo
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void mo19258O0O0oO0O0o(final AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, final long j) {
        m19274o0OOOo0OOO(new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.O0oOoųO0oOoৈų
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19236OoO0OOoO0O(j, abstractC6650O0oOoO0oOo, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p330oooooooooo.InterfaceC6727oOOoooOOoo
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long mo19259O0OOoO0OOo(AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo) {
        return ((Long) m19255o0oOOo0oOO(m19286oo000oo000().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{abstractC6650O0oOoO0oOo.mo18843oOooooOooo(), String.valueOf(p015O0O0oO0O0o.oOooOoOooO.m112oOooOoOooO(abstractC6650O0oOoO0oOo.mo18841oOOoooOOoo()))}), new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.OoOooƔOoOooғƔ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19251o00O0o00O0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // p330oooooooooo.InterfaceC6728oOoOoOoO
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public C6684oOooOoOooO mo19260O0Oo0O0Oo0() {
        final C6684oOooOoOooO.C0719oOooOoOooO c0719oOooOoOooOM19057O000oO000o = C6684oOooOoOooO.m19057O000oO000o();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (C6684oOooOoOooO) m19274o0OOOo0OOO(new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.OOOoźOOOoօź
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19249o000oo000o(this.f19268oOooOoOooO, str, map, c0719oOooOoOooOM19057O000oO000o, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p330oooooooooo.InterfaceC6728oOoOoOoO
    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void mo19261O0OooO0Ooo(final long j, final oOoOoOoO.EnumC6683oOooooOooo enumC6683oOooooOooo, final String str) {
        m19274o0OOOo0OOO(new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.O0ooŵO0ooॷŵ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19245OooooOoooo(str, enumC6683oOooooOooo, j, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p330oooooooooo.InterfaceC6727oOOoooOOoo
    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public Iterable mo19262O0o0oO0o0o(final AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo) {
        return (Iterable) m19274o0OOOo0OOO(new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.O0o0oůO0o0oͻů
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19229O0oO0O0oO0(this.f19255oOooOoOooO, abstractC6650O0oOoO0oOo, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p330oooooooooo.InterfaceC6727oOOoooOOoo
    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void mo19263O0oOOO0oOO(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            m19286oo000oo000().compileStatement("DELETE FROM events WHERE _id in " + m19256o0oOo0oO(iterable)).execute();
        }
    }

    @Override // p330oooooooooo.InterfaceC6727oOOoooOOoo
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public Iterable mo19264O0oo0O0oo0() {
        return (Iterable) m19274o0OOOo0OOO(new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.OoOoOƓOoOoOಢƓ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19238OoOooOoOoo((SQLiteDatabase) obj);
            }
        });
    }

    @Override // p330oooooooooo.InterfaceC6727oOOoooOOoo
    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public void mo19265Oo0o0Oo0o0(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m19256o0oOo0oO(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            m19274o0OOOo0OOO(new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.OooOoƛOooOo߰ƛ
                @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
                public final Object apply(Object obj) {
                    return C6718Oooo0Oooo0.m19234Oo0OoOo0Oo(this.f19287oOooOoOooO, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // p330oooooooooo.InterfaceC6727oOOoooOOoo
    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public boolean mo19266OoO0OoO0(final AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo) {
        return ((Boolean) m19274o0OOOo0OOO(new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.O0oOOŲO0oOOࢲŲ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19235Oo0oOOo0oO(this.f19257oOooOoOooO, abstractC6650O0oOoO0oOo, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f19294oOOoooOOoo.close();
    }

    public final long getPageSize() {
        return m19286oo000oo000().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public final oOoOoOoO.EnumC6683oOooooOooo m19267o00OOo00OO(int i) {
        oOoOoOoO.EnumC6683oOooooOooo enumC6683oOooooOooo = oOoOoOoO.EnumC6683oOooooOooo.REASON_UNKNOWN;
        if (i == enumC6683oOooooOooo.getNumber()) {
            return enumC6683oOooooOooo;
        }
        oOoOoOoO.EnumC6683oOooooOooo enumC6683oOooooOooo2 = oOoOoOoO.EnumC6683oOooooOooo.MESSAGE_TOO_OLD;
        if (i == enumC6683oOooooOooo2.getNumber()) {
            return enumC6683oOooooOooo2;
        }
        oOoOoOoO.EnumC6683oOooooOooo enumC6683oOooooOooo3 = oOoOoOoO.EnumC6683oOooooOooo.CACHE_FULL;
        if (i == enumC6683oOooooOooo3.getNumber()) {
            return enumC6683oOooooOooo3;
        }
        oOoOoOoO.EnumC6683oOooooOooo enumC6683oOooooOooo4 = oOoOoOoO.EnumC6683oOooooOooo.PAYLOAD_TOO_BIG;
        if (i == enumC6683oOooooOooo4.getNumber()) {
            return enumC6683oOooooOooo4;
        }
        oOoOoOoO.EnumC6683oOooooOooo enumC6683oOooooOooo5 = oOoOoOoO.EnumC6683oOooooOooo.MAX_RETRIES_REACHED;
        if (i == enumC6683oOooooOooo5.getNumber()) {
            return enumC6683oOooooOooo5;
        }
        oOoOoOoO.EnumC6683oOooooOooo enumC6683oOooooOooo6 = oOoOoOoO.EnumC6683oOooooOooo.INVALID_PAYLOD;
        if (i == enumC6683oOooooOooo6.getNumber()) {
            return enumC6683oOooooOooo6;
        }
        oOoOoOoO.EnumC6683oOooooOooo enumC6683oOooooOooo7 = oOoOoOoO.EnumC6683oOooooOooo.SERVER_ERROR;
        if (i == enumC6683oOooooOooo7.getNumber()) {
            return enumC6683oOooooOooo7;
        }
        p323ooo0oooo0o.oOooOoOooO.m19032oOooooOooo("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i));
        return enumC6683oOooooOooo;
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public final void m19268o00Ooo00Oo(final SQLiteDatabase sQLiteDatabase) {
        m19281o0o0Oo0o0O(new oOOoooOOoo() { // from class: oooooȐoooooງȐ.O0o0OŮO0o0OࢎŮ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.oOOoooOOoo
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final Object mo19227oOooOoOooO() {
                return C6718Oooo0Oooo0.m19242OooOoOooOo(sQLiteDatabase);
            }
        }, new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.Oo00oƀOo00oરƀ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19246OoooOooo((Throwable) obj);
            }
        });
    }

    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public final long m19269o00o0o00o0(SQLiteDatabase sQLiteDatabase, AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo) {
        Long lM19276o0OOo0OO = m19276o0OOo0OO(sQLiteDatabase, abstractC6650O0oOoO0oOo);
        if (lM19276o0OOo0OO != null) {
            return lM19276o0OOo0OO.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", abstractC6650O0oOoO0oOo.mo18843oOooooOooo());
        contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(p015O0O0oO0O0o.oOooOoOooO.m112oOooOoOooO(abstractC6650O0oOoO0oOo.mo18841oOOoooOOoo())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (abstractC6650O0oOoO0oOo.mo18842oOoOoOoO() != null) {
            contentValues.put("extras", Base64.encodeToString(abstractC6650O0oOoO0oOo.mo18842oOoOoOoO(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public long m19270o00ooo00oo() {
        return m19272o0O0oo0O0o() * getPageSize();
    }

    /* renamed from: o0O0OƱo0O0OĦƱ, reason: contains not printable characters */
    public final C6685oOooooOooo m19271o0O0Oo0O0O() {
        return C6685oOooooOooo.m19068oOooooOooo().m19071oOooooOooo(p324ooo0ooo0.O000oO000o.m19033oOoOoOoO().m19038oOooooOooo(m19270o00ooo00oo()).m19036oOoOoOoO(O000oO000o.f19249oOooOoOooO.mo19194O00ooO00oo()).m19037oOooOoOooO()).m19070oOooOoOooO();
    }

    /* renamed from: o0O0oƲo0O0oၜƲ, reason: contains not printable characters */
    public final long m19272o0O0oo0O0o() {
        return m19286oo000oo000().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    /* renamed from: o0OO0ƴo0OO0आƴ, reason: contains not printable characters */
    public final O00ooO00oo m19273o0OO0o0OO0() {
        final long time = this.f19290O000oO000o.getTime();
        return (O00ooO00oo) m19274o0OOOo0OOO(new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.OoO0oƋOoO0oǯƋ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19252o00Oo00O(time, (SQLiteDatabase) obj);
            }
        });
    }

    /* renamed from: o0OOOƶo0OOOདƶ, reason: contains not printable characters */
    public Object m19274o0OOOo0OOO(InterfaceC6720oOooooOooo interfaceC6720oOooooOooo) {
        SQLiteDatabase sQLiteDatabaseM19286oo000oo000 = m19286oo000oo000();
        sQLiteDatabaseM19286oo000oo000.beginTransaction();
        try {
            Object objApply = interfaceC6720oOooooOooo.apply(sQLiteDatabaseM19286oo000oo000);
            sQLiteDatabaseM19286oo000oo000.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseM19286oo000oo000.endTransaction();
        }
    }

    /* renamed from: o0OOoƷo0OOoݡƷ, reason: contains not printable characters */
    public final boolean m19275o0OOoo0OOo() {
        return m19272o0O0oo0O0o() * getPageSize() >= this.f19292O0O0oO0O0o.mo19194O00ooO00oo();
    }

    /* renamed from: o0OOƵo0OOཱྀƵ, reason: contains not printable characters */
    public final Long m19276o0OOo0OO(SQLiteDatabase sQLiteDatabase, AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(abstractC6650O0oOoO0oOo.mo18843oOooooOooo(), String.valueOf(p015O0O0oO0O0o.oOooOoOooO.m112oOooOoOooO(abstractC6650O0oOoO0oOo.mo18841oOOoooOOoo()))));
        if (abstractC6650O0oOoO0oOo.mo18842oOoOoOoO() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(abstractC6650O0oOoO0oOo.mo18842oOoOoOoO(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) m19255o0oOOo0oOO(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.O0oO0űO0oO0ƙű
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19243Oooo0Oooo0((Cursor) obj);
            }
        });
    }

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ, reason: contains not printable characters */
    public final List m19277o0Oo0o0Oo0(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            O0o00O0o00 o0o00O0o00 = (O0o00O0o00) listIterator.next();
            if (map.containsKey(Long.valueOf(o0o00O0o00.mo19225oOoOoOoO()))) {
                O0Oo0O0Oo0.oOooOoOooO ooooooooooM18799O0oOoO0oOo = o0o00O0o00.mo19226oOooooOooo().m18799O0oOoO0oOo();
                for (oOoOoOoO oooooooo : (Set) map.get(Long.valueOf(o0o00O0o00.mo19225oOoOoOoO()))) {
                    ooooooooooM18799O0oOoO0oOo.m18815oOoOoOoO(oooooooo.f19295oOooOoOooO, oooooooo.f19296oOooooOooo);
                }
                listIterator.set(O0o00O0o00.m19223oOooOoOooO(o0o00O0o00.mo19225oOoOoOoO(), o0o00O0o00.mo19224oOOoooOOoo(), ooooooooooM18799O0oOoO0oOo.mo18814oOOoooOOoo()));
            }
        }
        return list;
    }

    /* renamed from: o0OoOƺo0OoOပƺ, reason: contains not printable characters */
    public final Map m19278o0OoOo0OoO(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < list.size(); i++) {
            sb.append(((O0o00O0o00) list.get(i)).mo19225oOoOoOoO());
            if (i < list.size() - 1) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
        }
        sb.append(')');
        m19255o0oOOo0oOO(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.Oo0o0ƄOo0o0కƄ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19244OoooOOoooO(map, (Cursor) obj);
            }
        });
        return map;
    }

    /* renamed from: o0Ooƹo0Ooൕƹ, reason: contains not printable characters */
    public final List m19279o0Ooo0Oo(SQLiteDatabase sQLiteDatabase, final AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, int i) {
        final ArrayList arrayList = new ArrayList();
        Long lM19276o0OOo0OO = m19276o0OOo0OO(sQLiteDatabase, abstractC6650O0oOoO0oOo);
        if (lM19276o0OOo0OO == null) {
            return arrayList;
        }
        m19255o0oOOo0oOO(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", o.mn, "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lM19276o0OOo0OO.toString()}, null, null, null, String.valueOf(i)), new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.Oo0OOƂOo0OOஐƂ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19250o000o000(this.f19272oOooOoOooO, arrayList, abstractC6650O0oOoO0oOo, (Cursor) obj);
            }
        });
        return arrayList;
    }

    /* renamed from: o0o00Ƽo0o00ҸƼ, reason: contains not printable characters */
    public final void m19280o0o00o0o00(C6684oOooOoOooO.C0719oOooOoOooO c0719oOooOoOooO, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c0719oOooOoOooO.m19066oOooOoOooO(p324ooo0ooo0.oOOoooOOoo.m19045oOoOoOoO().m19048oOoOoOoO((String) entry.getKey()).m19050oOooooOooo((List) entry.getValue()).m19049oOooOoOooO());
        }
    }

    /* renamed from: o0o0Oƾo0o0Oĉƾ, reason: contains not printable characters */
    public final Object m19281o0o0Oo0o0O(oOOoooOOoo oooooooooo, InterfaceC6720oOooooOooo interfaceC6720oOooooOooo) {
        long time = this.f19291O00ooO00oo.getTime();
        while (true) {
            try {
                return oooooooooo.mo19227oOooOoOooO();
            } catch (SQLiteDatabaseLockedException e) {
                if (this.f19291O00ooO00oo.getTime() >= this.f19292O0O0oO0O0o.mo19197oOooooOooo() + time) {
                    return interfaceC6720oOooooOooo.apply(e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* renamed from: o0o0ƽo0o0Ȋƽ, reason: contains not printable characters */
    public final byte[] m19282o0o0o0o0(long j) {
        return (byte[]) m19255o0oOOo0oOO(m19286oo000oo000().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num"), new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.OoO0ƊOoO0јƊ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19237OoOO0OoOO0((Cursor) obj);
            }
        });
    }

    @Override // p332oooooooo.oOooOoOooO
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Object mo19283oOOoooOOoo(oOooOoOooO.InterfaceC0722oOooOoOooO interfaceC0722oOooOoOooO) {
        SQLiteDatabase sQLiteDatabaseM19286oo000oo000 = m19286oo000oo000();
        m19268o00Ooo00Oo(sQLiteDatabaseM19286oo000oo000);
        try {
            Object objExecute = interfaceC0722oOooOoOooO.execute();
            sQLiteDatabaseM19286oo000oo000.setTransactionSuccessful();
            return objExecute;
        } finally {
            sQLiteDatabaseM19286oo000oo000.endTransaction();
        }
    }

    @Override // p330oooooooooo.InterfaceC6727oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int mo19284oOooOoOooO() {
        final long time = this.f19290O000oO000o.getTime() - this.f19292O0O0oO0O0o.mo19196oOoOoOoO();
        return ((Integer) m19274o0OOOo0OOO(new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.Ooo0OƗOoo0OઘƗ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19247o0000o0000(this.f19284oOooOoOooO, time, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // p330oooooooooo.InterfaceC6728oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo19285oOooooOooo() {
        m19274o0OOOo0OOO(new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.O0oo0ŴO0oo0ဉŴ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19248o000Oo000O(this.f19261oOooOoOooO, (SQLiteDatabase) obj);
            }
        });
    }

    /* renamed from: oo000ưoo000ວư, reason: contains not printable characters */
    public SQLiteDatabase m19286oo000oo000() {
        final o00Oo00O o00oo00o = this.f19294oOOoooOOoo;
        Objects.requireNonNull(o00oo00o);
        return (SQLiteDatabase) m19281o0o0Oo0o0O(new oOOoooOOoo() { // from class: oooooȐoooooງȐ.OoOO0ƏOoOO0ҞƏ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.oOOoooOOoo
            /* renamed from: oOooOęoOooOၑę */
            public final Object mo19227oOooOoOooO() {
                return o00oo00o.getWritableDatabase();
            }
        }, new InterfaceC6720oOooooOooo() { // from class: oooooȐoooooງȐ.OoOoƒOoOoतƒ
            @Override // p330oooooooooo.C6718Oooo0Oooo0.InterfaceC6720oOooooOooo
            public final Object apply(Object obj) {
                return C6718Oooo0Oooo0.m19232Oo00oOo00o((Throwable) obj);
            }
        });
    }
}
