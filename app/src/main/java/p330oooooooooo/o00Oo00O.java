package p330oooooooooo;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* renamed from: oooooȐoooooງȐ.o00OƦo00O॔Ʀ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class o00Oo00O extends SQLiteOpenHelper {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final String f19305O00ooO00oo = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int f19306O0O0oO0O0o = 7;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final oOooOoOooO f19307O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final oOooOoOooO f19308O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final oOooOoOooO f19309O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final oOooOoOooO f19310O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final oOooOoOooO f19311O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final oOooOoOooO f19312O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final oOooOoOooO f19313O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static final List f19314O0oOOO0oOO;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f19315O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f19316oOOoooOOoo;

    /* renamed from: oooooȐoooooງȐ.o00OƦo00O॔Ʀ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        void mo19287oOooOoOooO(SQLiteDatabase sQLiteDatabase);
    }

    static {
        oOooOoOooO oooooooooo = new oOooOoOooO() { // from class: oooooȐoooooງȐ.OooooƞOooooלƞ
            @Override // p330oooooooooo.o00Oo00O.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final void mo19287oOooOoOooO(SQLiteDatabase sQLiteDatabase) throws SQLException {
                o00Oo00O.m19300oOooooOooo(sQLiteDatabase);
            }
        };
        f19307O0OOoO0OOo = oooooooooo;
        oOooOoOooO oooooooooo2 = new oOooOoOooO() { // from class: oooooȐoooooງȐ.OoooOƟOoooOˡƟ
            @Override // p330oooooooooo.o00Oo00O.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final void mo19287oOooOoOooO(SQLiteDatabase sQLiteDatabase) throws SQLException {
                o00Oo00O.m19297O0oO0O0oO0(sQLiteDatabase);
            }
        };
        f19308O0Oo0O0Oo0 = oooooooooo2;
        oOooOoOooO oooooooooo3 = new oOooOoOooO() { // from class: oooooȐoooooງȐ.o0000Ơo0000ୋƠ
            @Override // p330oooooooooo.o00Oo00O.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final void mo19287oOooOoOooO(SQLiteDatabase sQLiteDatabase) throws SQLException {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        f19309O0OooO0Ooo = oooooooooo3;
        oOooOoOooO oooooooooo4 = new oOooOoOooO() { // from class: oooooȐoooooງȐ.o000ơo000ࠦơ
            @Override // p330oooooooooo.o00Oo00O.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final void mo19287oOooOoOooO(SQLiteDatabase sQLiteDatabase) throws SQLException {
                o00Oo00O.m19298O0ooO0oo(sQLiteDatabase);
            }
        };
        f19310O0o00O0o00 = oooooooooo4;
        oOooOoOooO oooooooooo5 = new oOooOoOooO() { // from class: oooooȐoooooງȐ.o000OƢo000OཱƢ
            @Override // p330oooooooooo.o00Oo00O.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final void mo19287oOooOoOooO(SQLiteDatabase sQLiteDatabase) throws SQLException {
                o00Oo00O.m19295O0OooO0Ooo(sQLiteDatabase);
            }
        };
        f19311O0o0OO0o0O = oooooooooo5;
        oOooOoOooO oooooooooo6 = new oOooOoOooO() { // from class: oooooȐoooooງȐ.o000oƣo000o০ƣ
            @Override // p330oooooooooo.o00Oo00O.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final void mo19287oOooOoOooO(SQLiteDatabase sQLiteDatabase) throws SQLException {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
            }
        };
        f19312O0o0oO0o0o = oooooooooo6;
        oOooOoOooO oooooooooo7 = new oOooOoOooO() { // from class: oooooȐoooooງȐ.o00O0ƥo00O0υƥ
            @Override // p330oooooooooo.o00Oo00O.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final void mo19287oOooOoOooO(SQLiteDatabase sQLiteDatabase) throws SQLException {
                o00Oo00O.m19299oOOoooOOoo(sQLiteDatabase);
            }
        };
        f19313O0oO0O0oO0 = oooooooooo7;
        f19314O0oOOO0oOO = Arrays.asList(oooooooooo, oooooooooo2, oooooooooo3, oooooooooo4, oooooooooo5, oooooooooo6, oooooooooo7);
    }

    public o00Oo00O(Context context, String str, int i) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.f19315O000oO000o = false;
        this.f19316oOOoooOOoo = i;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static /* synthetic */ void m19295O0OooO0Ooo(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        sQLiteDatabase.execSQL(f19305O00ooO00oo);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static /* synthetic */ void m19297O0oO0O0oO0(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static /* synthetic */ void m19298O0ooO0oo(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ void m19299oOOoooOOoo(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m19300oOooooOooo(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final void m19301OOOoOOOo(SQLiteDatabase sQLiteDatabase) {
        if (this.f19315O000oO000o) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final void m19302Oo00oOo00o(SQLiteDatabase sQLiteDatabase, int i) {
        m19301OOOoOOOo(sQLiteDatabase);
        m19303Oo0OOOo0OO(sQLiteDatabase, 0, i);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final void m19303Oo0OOOo0OO(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        List list = f19314O0oOOO0oOO;
        if (i2 <= list.size()) {
            while (i < i2) {
                ((oOooOoOooO) f19314O0oOOO0oOO.get(i)).mo19287oOooOoOooO(sQLiteDatabase);
                i++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i + " to " + i2 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f19315O000oO000o = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m19302Oo00oOo00o(sQLiteDatabase, this.f19316oOOoooOOoo);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        m19302Oo00oOo00o(sQLiteDatabase, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        m19301OOOoOOOo(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        m19301OOOoOOOo(sQLiteDatabase);
        m19303Oo0OOOo0OO(sQLiteDatabase, i, i2);
    }
}
