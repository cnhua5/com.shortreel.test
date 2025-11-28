package com.google.android.exoplayer2.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p034O0oOO0oO.oOooOoOooO;
import p100Oo00Oo00.C1147oOooooOooo;
import p100Oo00Oo00.InterfaceC1145O0o0oO0o0o;
import p100Oo00Oo00.O0OOoO0OOo;
import p100Oo00Oo00.oOoOoOoO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.offline.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4900oOooOoOooO implements InterfaceC1145O0o0oO0o0o {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final String f11324O00ooO00oo = m9558O0Oo0O0Oo0(3, 4);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final String[] f11325O0O0oO0O0o = {"id", "mime_type", VideoThumbInfo.KEY_URI, "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f11326O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Object f11327oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOooOoOooO f11328oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f11329oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f11330oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.offline.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static final class oOooooOooo implements oOoOoOoO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Cursor f11331oOOoooOOoo;

        @Override // p100Oo00Oo00.oOoOoOoO, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f11331oOOoooOOoo.close();
        }

        @Override // p100Oo00Oo00.oOoOoOoO
        public C1147oOooooOooo getDownload() {
            return C4900oOooOoOooO.m9556O0O0oO0O0o(this.f11331oOOoooOOoo);
        }

        @Override // p100Oo00Oo00.oOoOoOoO
        public int getPosition() {
            return this.f11331oOOoooOOoo.getPosition();
        }

        @Override // p100Oo00Oo00.oOoOoOoO
        public boolean moveToPosition(int i) {
            return this.f11331oOOoooOOoo.moveToPosition(i);
        }

        public oOooooOooo(Cursor cursor) {
            this.f11331oOOoooOOoo = cursor;
        }
    }

    public C4900oOooOoOooO(oOooOoOooO oooooooooo) {
        this(oooooooooo, "");
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static C1147oOooooOooo m9556O0O0oO0O0o(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        DownloadRequest.C4898oOooooOooo c4898oOooooOoooM9517O00ooO00oo = new DownloadRequest.C4898oOooooOooo((String) AbstractC6466oOooOoOooO.m17693O000oO000o(cursor.getString(0)), Uri.parse((String) AbstractC6466oOooOoOooO.m17693O000oO000o(cursor.getString(2)))).m9516O000oO000o(cursor.getString(1)).m9517O00ooO00oo(m9561oOoOoOoO(cursor.getString(3)));
        if (blob.length <= 0) {
            blob = null;
        }
        DownloadRequest downloadRequestM9520oOooOoOooO = c4898oOooooOoooM9517O00ooO00oo.m9518oOOoooOOoo(blob).m9521oOooooOooo(cursor.getString(4)).m9519oOoOoOoO(cursor.getBlob(5)).m9520oOooOoOooO();
        O0OOoO0OOo o0OOoO0OOo = new O0OOoO0OOo();
        o0OOoO0OOo.f2713oOooOoOooO = cursor.getLong(13);
        o0OOoO0OOo.f2714oOooooOooo = cursor.getFloat(12);
        int i = cursor.getInt(6);
        return new C1147oOooooOooo(downloadRequestM9520oOooOoOooO, i, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i == 4 ? cursor.getInt(11) : 0, o0OOoO0OOo);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static C1147oOooooOooo m9557O0OOoO0OOo(Cursor cursor) {
        DownloadRequest downloadRequestM9520oOooOoOooO = new DownloadRequest.C4898oOooooOooo((String) AbstractC6466oOooOoOooO.m17693O000oO000o(cursor.getString(0)), Uri.parse((String) AbstractC6466oOooOoOooO.m17693O000oO000o(cursor.getString(2)))).m9516O000oO000o(m9559O0OooO0Ooo(cursor.getString(1))).m9517O00ooO00oo(m9561oOoOoOoO(cursor.getString(3))).m9521oOooooOooo(cursor.getString(4)).m9519oOoOoOoO(cursor.getBlob(5)).m9520oOooOoOooO();
        O0OOoO0OOo o0OOoO0OOo = new O0OOoO0OOo();
        o0OOoO0OOo.f2713oOooOoOooO = cursor.getLong(13);
        o0OOoO0OOo.f2714oOooooOooo = cursor.getFloat(12);
        int i = cursor.getInt(6);
        return new C1147oOooooOooo(downloadRequestM9520oOooOoOooO, i, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i == 4 ? cursor.getInt(11) : 0, o0OOoO0OOo);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static String m9558O0Oo0O0Oo0(int... iArr) {
        if (iArr.length == 0) {
            return "1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("state");
        sb.append(" IN (");
        for (int i = 0; i < iArr.length; i++) {
            if (i > 0) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            sb.append(iArr[i]);
        }
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static String m9559O0OooO0Ooo(String str) {
        return "dash".equals(str) ? "application/dash+xml" : TTVideoEngineInterface.FORMAT_TYPE_HLS.equals(str) ? "application/x-mpegURL" : "ss".equals(str) ? "application/vnd.ms-sstr+xml" : "video/x-unknown";
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m9560oOOoooOOoo(List list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            StreamKey streamKey = (StreamKey) list.get(i);
            sb.append(streamKey.f11315oOOoooOOoo);
            sb.append('.');
            sb.append(streamKey.f11312O000oO000o);
            sb.append('.');
            sb.append(streamKey.f11313O00ooO00oo);
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static List m9561oOoOoOoO(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : AbstractC6462OooOoOooOo.m17661oOO00oOO00(str, ",")) {
                String[] strArrM17661oOO00oOO00 = AbstractC6462OooOoOooOo.m17661oOO00oOO00(str2, "\\.");
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(strArrM17661oOO00oOO00.length == 3);
                arrayList.add(new StreamKey(Integer.parseInt(strArrM17661oOO00oOO00[0]), Integer.parseInt(strArrM17661oOO00oOO00[1]), Integer.parseInt(strArrM17661oOO00oOO00[2])));
            }
        }
        return arrayList;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m9563O000oO000o() {
        synchronized (this.f11327oOOoooOOoo) {
            if (this.f11326O000oO000o) {
                return;
            }
            try {
                int iM692oOooooOooo = p034O0oOO0oO.oOoOoOoO.m692oOooooOooo(this.f11328oOoOoOoO.getReadableDatabase(), 0, this.f11329oOooOoOooO);
                if (iM692oOooooOooo != 3) {
                    SQLiteDatabase writableDatabase = this.f11328oOoOoOoO.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        p034O0oOO0oO.oOoOoOoO.m689oOOoooOOoo(writableDatabase, 0, this.f11329oOooOoOooO, 3);
                        List listM9565O0o00O0o00 = iM692oOooooOooo == 2 ? m9565O0o00O0o00(writableDatabase) : new ArrayList();
                        writableDatabase.execSQL("DROP TABLE IF EXISTS " + this.f11330oOooooOooo);
                        writableDatabase.execSQL("CREATE TABLE " + this.f11330oOooooOooo + " (id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)");
                        Iterator it = listM9565O0o00O0o00.iterator();
                        while (it.hasNext()) {
                            m9566O0o0OO0o0O((C1147oOooooOooo) it.next(), writableDatabase);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                this.f11326O000oO000o = true;
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Cursor m9564O00ooO00oo(String str, String[] strArr) throws DatabaseIOException {
        try {
            return this.f11328oOoOoOoO.getReadableDatabase().query(this.f11330oOooooOooo, f11325O0O0oO0O0o, str, strArr, null, null, "start_time_ms ASC");
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final List m9565O0o00O0o00(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        if (!AbstractC6462OooOoOooOo.m17667oOOOoOOO(sQLiteDatabase, this.f11330oOooooOooo)) {
            return arrayList;
        }
        Cursor cursorQuery = sQLiteDatabase.query(this.f11330oOooooOooo, new String[]{"id", "title", VideoThumbInfo.KEY_URI, "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded"}, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(m9557O0OOoO0OOo(cursorQuery));
            } finally {
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m9566O0o0OO0o0O(C1147oOooooOooo c1147oOooooOooo, SQLiteDatabase sQLiteDatabase) throws SQLException {
        byte[] bArr = c1147oOooooOooo.f2728oOooOoOooO.f11288O0OOoO0OOo;
        if (bArr == null) {
            bArr = AbstractC6462OooOoOooOo.f17690O00ooO00oo;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", c1147oOooooOooo.f2728oOooOoOooO.f11291oOOoooOOoo);
        contentValues.put("mime_type", c1147oOooooOooo.f2728oOooOoOooO.f11286O00ooO00oo);
        contentValues.put(VideoThumbInfo.KEY_URI, c1147oOooooOooo.f2728oOooOoOooO.f11285O000oO000o.toString());
        contentValues.put("stream_keys", m9560oOOoooOOoo(c1147oOooooOooo.f2728oOooOoOooO.f11287O0O0oO0O0o));
        contentValues.put("custom_cache_key", c1147oOooooOooo.f2728oOooOoOooO.f11289O0Oo0O0Oo0);
        contentValues.put("data", c1147oOooooOooo.f2728oOooOoOooO.f11290O0OooO0Ooo);
        contentValues.put("state", Integer.valueOf(c1147oOooooOooo.f2729oOooooOooo));
        contentValues.put("start_time_ms", Long.valueOf(c1147oOooooOooo.f2727oOoOoOoO));
        contentValues.put("update_time_ms", Long.valueOf(c1147oOooooOooo.f2726oOOoooOOoo));
        contentValues.put("content_length", Long.valueOf(c1147oOooooOooo.f2722O000oO000o));
        contentValues.put("stop_reason", Integer.valueOf(c1147oOooooOooo.f2723O00ooO00oo));
        contentValues.put("failure_reason", Integer.valueOf(c1147oOooooOooo.f2724O0O0oO0O0o));
        contentValues.put("percent_downloaded", Float.valueOf(c1147oOooooOooo.m2144oOooooOooo()));
        contentValues.put("bytes_downloaded", Long.valueOf(c1147oOooooOooo.m2143oOooOoOooO()));
        contentValues.put("key_set_id", bArr);
        sQLiteDatabase.replaceOrThrow(this.f11330oOooooOooo, null, contentValues);
    }

    @Override // p100Oo00Oo00.oOOoooOOoo
    public C1147oOooooOooo getDownload(String str) throws DatabaseIOException {
        m9563O000oO000o();
        try {
            Cursor cursorM9564O00ooO00oo = m9564O00ooO00oo("id = ?", new String[]{str});
            try {
                if (cursorM9564O00ooO00oo.getCount() == 0) {
                    cursorM9564O00ooO00oo.close();
                    return null;
                }
                cursorM9564O00ooO00oo.moveToNext();
                C1147oOooooOooo c1147oOooooOoooM9556O0O0oO0O0o = m9556O0O0oO0O0o(cursorM9564O00ooO00oo);
                cursorM9564O00ooO00oo.close();
                return c1147oOooooOoooM9556O0O0oO0O0o;
            } finally {
            }
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // p100Oo00Oo00.oOOoooOOoo
    public oOoOoOoO getDownloads(int... iArr) throws DatabaseIOException {
        m9563O000oO000o();
        return new oOooooOooo(m9564O00ooO00oo(m9558O0Oo0O0Oo0(iArr), null));
    }

    @Override // p100Oo00Oo00.InterfaceC1145O0o0oO0o0o
    /* renamed from: oOooOęoOooOၑę */
    public void mo2138oOooOoOooO(C1147oOooooOooo c1147oOooooOooo) throws SQLException, DatabaseIOException {
        m9563O000oO000o();
        try {
            m9566O0o0OO0o0O(c1147oOooooOooo, this.f11328oOoOoOoO.getWritableDatabase());
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // p100Oo00Oo00.InterfaceC1145O0o0oO0o0o
    public void removeDownload(String str) throws DatabaseIOException {
        m9563O000oO000o();
        try {
            this.f11328oOoOoOoO.getWritableDatabase().delete(this.f11330oOooooOooo, "id = ?", new String[]{str});
        } catch (SQLiteException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // p100Oo00Oo00.InterfaceC1145O0o0oO0o0o
    public void setDownloadingStatesToQueued() throws DatabaseIOException {
        m9563O000oO000o();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 0);
            this.f11328oOoOoOoO.getWritableDatabase().update(this.f11330oOooooOooo, contentValues, "state = 2", null);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // p100Oo00Oo00.InterfaceC1145O0o0oO0o0o
    public void setStatesToRemoving() throws DatabaseIOException {
        m9563O000oO000o();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 5);
            contentValues.put("failure_reason", (Integer) 0);
            this.f11328oOoOoOoO.getWritableDatabase().update(this.f11330oOooooOooo, contentValues, null, null);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // p100Oo00Oo00.InterfaceC1145O0o0oO0o0o
    public void setStopReason(int i) throws DatabaseIOException {
        m9563O000oO000o();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i));
            this.f11328oOoOoOoO.getWritableDatabase().update(this.f11330oOooooOooo, contentValues, f11324O00ooO00oo, null);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    public C4900oOooOoOooO(oOooOoOooO oooooooooo, String str) {
        this.f11329oOooOoOooO = str;
        this.f11328oOoOoOoO = oooooooooo;
        this.f11330oOooooOooo = "ExoPlayerDownloads" + str;
        this.f11327oOOoooOOoo = new Object();
    }

    @Override // p100Oo00Oo00.InterfaceC1145O0o0oO0o0o
    public void setStopReason(String str, int i) throws DatabaseIOException {
        m9563O000oO000o();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i));
            this.f11328oOoOoOoO.getWritableDatabase().update(this.f11330oOooooOooo, contentValues, f11324O00ooO00oo + " AND id = ?", new String[]{str});
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }
}
