package p121Oo0oOo0o;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.common.collect.AbstractC5192Oo0oOOo0oO;
import com.google.common.collect.AbstractC5226o0O0oo0O0o;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6467oOooooOooo;

/* renamed from: Oo0oɚOo0oϨɚ.O0OOoŨO0OOoચŨ */
/* loaded from: classes4.dex */
public class O0OOoO0OOo {

    /* renamed from: O000oŠO000o͗Š */
    public oOoOoOoO f3352O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public oOoOoOoO f3353O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public final SparseBooleanArray f3354oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final SparseBooleanArray f3355oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final HashMap f3356oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final SparseArray f3357oOooooOooo;

    /* renamed from: Oo0oɚOo0oϨɚ.O0OOoŨO0OOoચŨ$oOoOŞoOoO๓Ş */
    public interface oOoOoOoO {
        void delete();

        boolean exists();

        void initialize(long j);

        void load(HashMap map, SparseArray sparseArray);

        /* renamed from: oOooOęoOooOၑę */
        void mo2724oOooOoOooO(O0O0oO0O0o o0O0oO0O0o, boolean z);

        /* renamed from: oOoooĚoOoooюĚ */
        void mo2725oOooooOooo(O0O0oO0O0o o0O0oO0O0o);

        void storeFully(HashMap map);

        void storeIncremental(HashMap map);
    }

    /* renamed from: Oo0oɚOo0oϨɚ.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę */
    public static final class oOooOoOooO implements oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š */
        public static final String[] f3358O000oO000o = {"id", "key", "metadata"};

        /* renamed from: oOOooşoOOooವş */
        public String f3359oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public String f3360oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final p034O0oOO0oO.oOooOoOooO f3361oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final SparseArray f3362oOooooOooo = new SparseArray();

        public oOooOoOooO(p034O0oOO0oO.oOooOoOooO oooooooooo) {
            this.f3361oOooOoOooO = oooooooooo;
        }

        /* renamed from: O00ooťO00ooӂť */
        public static void m2726O00ooO00oo(SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public static String m2727O0OOoO0OOo(String str) {
            return "ExoPlayerCacheIndex" + str;
        }

        /* renamed from: oOOooşoOOooವş */
        public static void m2728oOOoooOOoo(p034O0oOO0oO.oOooOoOooO oooooooooo, String str) throws DatabaseIOException {
            try {
                String strM2727O0OOoO0OOo = m2727O0OOoO0OOo(str);
                SQLiteDatabase writableDatabase = oooooooooo.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    p034O0oOO0oO.oOoOoOoO.m690oOoOoOoO(writableDatabase, 1, str);
                    m2726O00ooO00oo(writableDatabase, strM2727O0OOoO0OOo);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        /* renamed from: O000oŠO000o͗Š */
        public final void m2729O000oO000o(SQLiteDatabase sQLiteDatabase, int i) {
            sQLiteDatabase.delete((String) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3359oOOoooOOoo), "id = ?", new String[]{Integer.toString(i)});
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final Cursor m2730O0O0oO0O0o() {
            return this.f3361oOooOoOooO.getReadableDatabase().query((String) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3359oOOoooOOoo), f3358O000oO000o, null, null, null, null, null);
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public final void m2731O0Oo0O0Oo0(SQLiteDatabase sQLiteDatabase) throws SQLException, DatabaseIOException {
            p034O0oOO0oO.oOoOoOoO.m689oOOoooOOoo(sQLiteDatabase, 1, (String) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3360oOoOoOoO), 1);
            m2726O00ooO00oo(sQLiteDatabase, (String) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3359oOOoooOOoo));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.f3359oOOoooOOoo + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        public void delete() throws DatabaseIOException {
            m2728oOOoooOOoo(this.f3361oOooOoOooO, (String) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3360oOoOoOoO));
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        public boolean exists() throws DatabaseIOException {
            try {
                return p034O0oOO0oO.oOoOoOoO.m692oOooooOooo(this.f3361oOooOoOooO.getReadableDatabase(), 1, (String) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3360oOoOoOoO)) != -1;
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        public void initialize(long j) {
            String hexString = Long.toHexString(j);
            this.f3360oOoOoOoO = hexString;
            this.f3359oOOoooOOoo = m2727O0OOoO0OOo(hexString);
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        public void load(HashMap map, SparseArray sparseArray) throws DatabaseIOException {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f3362oOooooOooo.size() == 0);
            try {
                if (p034O0oOO0oO.oOoOoOoO.m692oOooooOooo(this.f3361oOooOoOooO.getReadableDatabase(), 1, (String) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3360oOoOoOoO)) != 1) {
                    SQLiteDatabase writableDatabase = this.f3361oOooOoOooO.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        m2731O0Oo0O0Oo0(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorM2730O0O0oO0O0o = m2730O0O0oO0O0o();
                while (cursorM2730O0O0oO0O0o.moveToNext()) {
                    try {
                        O0O0oO0O0o o0O0oO0O0o = new O0O0oO0O0o(cursorM2730O0O0oO0O0o.getInt(0), (String) AbstractC6466oOooOoOooO.m17693O000oO000o(cursorM2730O0O0oO0O0o.getString(1)), O0OOoO0OOo.m2707O0oo0O0oo0(new DataInputStream(new ByteArrayInputStream(cursorM2730O0O0oO0O0o.getBlob(2)))));
                        map.put(o0O0oO0O0o.f3349oOooooOooo, o0O0oO0O0o);
                        sparseArray.put(o0O0oO0O0o.f3348oOooOoOooO, o0O0oO0O0o.f3349oOooooOooo);
                    } finally {
                    }
                }
                cursorM2730O0O0oO0O0o.close();
            } catch (SQLiteException e) {
                map.clear();
                sparseArray.clear();
                throw new DatabaseIOException(e);
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public final void m2732oOoOoOoO(SQLiteDatabase sQLiteDatabase, O0O0oO0O0o o0O0oO0O0o) throws IOException, SQLException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            O0OOoO0OOo.m2708OOOoOOOo(o0O0oO0O0o.m2698oOOoooOOoo(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(o0O0oO0O0o.f3348oOooOoOooO));
            contentValues.put("key", o0O0oO0O0o.f3349oOooooOooo);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f3359oOOoooOOoo), null, contentValues);
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public void mo2724oOooOoOooO(O0O0oO0O0o o0O0oO0O0o, boolean z) {
            if (z) {
                this.f3362oOooooOooo.delete(o0O0oO0O0o.f3348oOooOoOooO);
            } else {
                this.f3362oOooooOooo.put(o0O0oO0O0o.f3348oOooOoOooO, null);
            }
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo2725oOooooOooo(O0O0oO0O0o o0O0oO0O0o) {
            this.f3362oOooooOooo.put(o0O0oO0O0o.f3348oOooOoOooO, o0O0oO0O0o);
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        public void storeFully(HashMap map) throws DatabaseIOException {
            try {
                SQLiteDatabase writableDatabase = this.f3361oOooOoOooO.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    m2731O0Oo0O0Oo0(writableDatabase);
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        m2732oOoOoOoO(writableDatabase, (O0O0oO0O0o) it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f3362oOooooOooo.clear();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        public void storeIncremental(HashMap map) throws DatabaseIOException {
            if (this.f3362oOooooOooo.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f3361oOooOoOooO.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i = 0; i < this.f3362oOooooOooo.size(); i++) {
                    try {
                        O0O0oO0O0o o0O0oO0O0o = (O0O0oO0O0o) this.f3362oOooooOooo.valueAt(i);
                        if (o0O0oO0O0o == null) {
                            m2729O000oO000o(writableDatabase, this.f3362oOooooOooo.keyAt(i));
                        } else {
                            m2732oOoOoOoO(writableDatabase, o0O0oO0O0o);
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f3362oOooooOooo.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }
    }

    public O0OOoO0OOo(p034O0oOO0oO.oOooOoOooO oooooooooo, File file, byte[] bArr, boolean z, boolean z2) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o((oooooooooo == null && file == null) ? false : true);
        this.f3356oOooOoOooO = new HashMap();
        this.f3357oOooooOooo = new SparseArray();
        this.f3355oOoOoOoO = new SparseBooleanArray();
        this.f3354oOOoooOOoo = new SparseBooleanArray();
        oOooOoOooO oooooooooo2 = oooooooooo != null ? new oOooOoOooO(oooooooooo) : null;
        C1217oOooooOooo c1217oOooooOooo = file != null ? new C1217oOooooOooo(new File(file, "cached_content_index.exi"), bArr, z) : null;
        if (oooooooooo2 == null || (c1217oOooooOooo != null && z2)) {
            this.f3352O000oO000o = (oOoOoOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(c1217oOooooOooo);
            this.f3353O00ooO00oo = oooooooooo2;
        } else {
            this.f3352O000oO000o = oooooooooo2;
            this.f3353O00ooO00oo = c1217oOooooOooo;
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static Cipher m2704O0Oo0O0Oo0() {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static int m2705O0o0OO0o0O(SparseArray sparseArray) {
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i < size && i == sparseArray.keyAt(i)) {
            i++;
        }
        return i;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static boolean m2706O0oOOO0oOO(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static O0o00O0o00 m2707O0oo0O0oo0(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0) {
                throw new IOException("Invalid value size: " + i3);
            }
            int iMin = Math.min(i3, 10485760);
            byte[] bArrCopyOf = AbstractC6462OooOoOooOo.f17690O00ooO00oo;
            int i4 = 0;
            while (i4 != i3) {
                int i5 = i4 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                dataInputStream.readFully(bArrCopyOf, i4, iMin);
                iMin = Math.min(i3 - i5, 10485760);
                i4 = i5;
            }
            map.put(utf, bArrCopyOf);
        }
        return new O0o00O0o00(map);
    }

    /* renamed from: OOOoźOOOoօź */
    public static void m2708OOOoOOOo(O0o00O0o00 o0o00O0o00, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry> setM2754O00ooO00oo = o0o00O0o00.m2754O00ooO00oo();
        dataOutputStream.writeInt(setM2754O00ooO00oo.size());
        for (Map.Entry entry : setM2754O00ooO00oo) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public void m2712O000oO000o(String str, C1218O0OooO0Ooo c1218O0OooO0Ooo) {
        O0O0oO0O0o o0O0oO0O0oM2718O0o0oO0o0o = m2718O0o0oO0o0o(str);
        if (o0O0oO0O0oM2718O0o0oO0o0o.m2701oOooooOooo(c1218O0OooO0Ooo)) {
            this.f3352O000oO000o.mo2725oOooooOooo(o0O0oO0O0oM2718O0o0oO0o0o);
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public int m2713O00ooO00oo(String str) {
        return m2718O0o0oO0o0o(str).f3348oOooOoOooO;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public O0O0oO0O0o m2714O0O0oO0O0o(String str) {
        return (O0O0oO0O0o) this.f3356oOooOoOooO.get(str);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public Collection m2715O0OOoO0OOo() {
        return Collections.unmodifiableCollection(this.f3356oOooOoOooO.values());
    }

    /* renamed from: O0OooūO0Oooېū */
    public O0Oo0O0Oo0 m2716O0OooO0Ooo(String str) {
        O0O0oO0O0o o0O0oO0O0oM2714O0O0oO0O0o = m2714O0O0oO0O0o(str);
        return o0O0oO0O0oM2714O0O0oO0O0o != null ? o0O0oO0O0oM2714O0O0oO0O0o.m2698oOOoooOOoo() : O0o00O0o00.f3372oOoOoOoO;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public String m2717O0o00O0o00(int i) {
        return (String) this.f3357oOooooOooo.get(i);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public O0O0oO0O0o m2718O0o0oO0o0o(String str) {
        O0O0oO0O0o o0O0oO0O0o = (O0O0oO0O0o) this.f3356oOooOoOooO.get(str);
        return o0O0oO0O0o == null ? m2723oOOoooOOoo(str) : o0O0oO0O0o;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public void m2719O0oO0O0oO0(long j) {
        oOoOoOoO oooooooo;
        this.f3352O000oO000o.initialize(j);
        oOoOoOoO oooooooo2 = this.f3353O00ooO00oo;
        if (oooooooo2 != null) {
            oooooooo2.initialize(j);
        }
        if (this.f3352O000oO000o.exists() || (oooooooo = this.f3353O00ooO00oo) == null || !oooooooo.exists()) {
            this.f3352O000oO000o.load(this.f3356oOooOoOooO, this.f3357oOooooOooo);
        } else {
            this.f3353O00ooO00oo.load(this.f3356oOooOoOooO, this.f3357oOooooOooo);
            this.f3352O000oO000o.storeFully(this.f3356oOooOoOooO);
        }
        oOoOoOoO oooooooo3 = this.f3353O00ooO00oo;
        if (oooooooo3 != null) {
            oooooooo3.delete();
            this.f3353O00ooO00oo = null;
        }
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public void m2720O0oOoO0oOo(String str) {
        O0O0oO0O0o o0O0oO0O0o = (O0O0oO0O0o) this.f3356oOooOoOooO.get(str);
        if (o0O0oO0O0o != null && o0O0oO0O0o.m2691O0O0oO0O0o() && o0O0oO0O0o.m2693O0Oo0O0Oo0()) {
            this.f3356oOooOoOooO.remove(str);
            int i = o0O0oO0O0o.f3348oOooOoOooO;
            boolean z = this.f3354oOOoooOOoo.get(i);
            this.f3352O000oO000o.mo2724oOooOoOooO(o0O0oO0O0o, z);
            if (z) {
                this.f3357oOooooOooo.remove(i);
                this.f3354oOOoooOOoo.delete(i);
            } else {
                this.f3357oOooooOooo.put(i, null);
                this.f3355oOoOoOoO.put(i, true);
            }
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public void m2721O0oooO0ooo() {
        this.f3352O000oO000o.storeIncremental(this.f3356oOooOoOooO);
        int size = this.f3355oOoOoOoO.size();
        for (int i = 0; i < size; i++) {
            this.f3357oOooooOooo.remove(this.f3355oOoOoOoO.keyAt(i));
        }
        this.f3355oOoOoOoO.clear();
        this.f3354oOOoooOOoo.clear();
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public void m2722O0ooO0oo() {
        AbstractC5226o0O0oo0O0o it = AbstractC5192Oo0oOOo0oO.m10947O0o0OO0o0O(this.f3356oOooOoOooO.keySet()).iterator();
        while (it.hasNext()) {
            m2720O0oOoO0oOo((String) it.next());
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public final O0O0oO0O0o m2723oOOoooOOoo(String str) {
        int iM2705O0o0OO0o0O = m2705O0o0OO0o0O(this.f3357oOooooOooo);
        O0O0oO0O0o o0O0oO0O0o = new O0O0oO0O0o(iM2705O0o0OO0o0O, str);
        this.f3356oOooOoOooO.put(str, o0O0oO0O0o);
        this.f3357oOooooOooo.put(iM2705O0o0OO0o0O, str);
        this.f3354oOOoooOOoo.put(iM2705O0o0OO0o0O, true);
        this.f3352O000oO000o.mo2725oOooooOooo(o0O0oO0O0o);
        return o0O0oO0O0o;
    }

    /* renamed from: Oo0oɚOo0oϨɚ.O0OOoŨO0OOoચŨ$oOoooĚoOoooюĚ */
    public static class C1217oOooooOooo implements oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š */
        public final C6467oOooooOooo f3363O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public boolean f3364O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public C1219O0o0OO0o0O f3365O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş */
        public final SecureRandom f3366oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public final SecretKeySpec f3367oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final boolean f3368oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final Cipher f3369oOooooOooo;

        public C1217oOooooOooo(File file, byte[] bArr, boolean z) {
            Cipher cipherM2704O0Oo0O0Oo0;
            SecretKeySpec secretKeySpec;
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o((bArr == null && z) ? false : true);
            if (bArr != null) {
                AbstractC6466oOooOoOooO.m17701oOooOoOooO(bArr.length == 16);
                try {
                    cipherM2704O0Oo0O0Oo0 = O0OOoO0OOo.m2704O0Oo0O0Oo0();
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                    throw new IllegalStateException(e);
                }
            } else {
                AbstractC6466oOooOoOooO.m17701oOooOoOooO(!z);
                cipherM2704O0Oo0O0Oo0 = null;
                secretKeySpec = null;
            }
            this.f3368oOooOoOooO = z;
            this.f3369oOooooOooo = cipherM2704O0Oo0O0Oo0;
            this.f3367oOoOoOoO = secretKeySpec;
            this.f3366oOOoooOOoo = z ? new SecureRandom() : null;
            this.f3363O000oO000o = new C6467oOooooOooo(file);
        }

        /* renamed from: O000oŠO000o͗Š */
        public final boolean m2733O000oO000o(HashMap map, SparseArray sparseArray) throws Throwable {
            if (!this.f3363O000oO000o.m17706oOoOoOoO()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f3363O000oO000o.m17705oOOoooOOoo());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int i = dataInputStream2.readInt();
                    if (i >= 0 && i <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (this.f3369oOooooOooo == null) {
                                AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(dataInputStream2);
                                return false;
                            }
                            byte[] bArr = new byte[16];
                            dataInputStream2.readFully(bArr);
                            try {
                                this.f3369oOooooOooo.init(2, (Key) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f3367oOoOoOoO), new IvParameterSpec(bArr));
                                dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f3369oOooooOooo));
                            } catch (InvalidAlgorithmParameterException e) {
                                e = e;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e2) {
                                e = e2;
                                throw new IllegalStateException(e);
                            }
                        } else if (this.f3368oOooOoOooO) {
                            this.f3364O00ooO00oo = true;
                        }
                        int i2 = dataInputStream2.readInt();
                        int iM2737oOoOoOoO = 0;
                        for (int i3 = 0; i3 < i2; i3++) {
                            O0O0oO0O0o o0O0oO0O0oM2736oOOoooOOoo = m2736oOOoooOOoo(i, dataInputStream2);
                            map.put(o0O0oO0O0oM2736oOOoooOOoo.f3349oOooooOooo, o0O0oO0O0oM2736oOOoooOOoo);
                            sparseArray.put(o0O0oO0O0oM2736oOOoooOOoo.f3348oOooOoOooO, o0O0oO0O0oM2736oOOoooOOoo.f3349oOooooOooo);
                            iM2737oOoOoOoO += m2737oOoOoOoO(o0O0oO0O0oM2736oOOoooOOoo, i);
                        }
                        int i4 = dataInputStream2.readInt();
                        boolean z = dataInputStream2.read() == -1;
                        if (i4 == iM2737oOoOoOoO && z) {
                            AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(dataInputStream2);
                            return true;
                        }
                        AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(dataInputStream2);
                        return false;
                    }
                    AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }

        /* renamed from: O00ooťO00ooӂť */
        public final void m2734O00ooO00oo(O0O0oO0O0o o0O0oO0O0o, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(o0O0oO0O0o.f3348oOooOoOooO);
            dataOutputStream.writeUTF(o0O0oO0O0o.f3349oOooooOooo);
            O0OOoO0OOo.m2708OOOoOOOo(o0O0oO0O0o.m2698oOOoooOOoo(), dataOutputStream);
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final void m2735O0O0oO0O0o(HashMap map) throws Throwable {
            Closeable closeable = null;
            try {
                OutputStream outputStreamM17704O00ooO00oo = this.f3363O000oO000o.m17704O00ooO00oo();
                C1219O0o0OO0o0O c1219O0o0OO0o0O = this.f3365O0O0oO0O0o;
                if (c1219O0o0OO0o0O == null) {
                    this.f3365O0O0oO0O0o = new C1219O0o0OO0o0O(outputStreamM17704O00ooO00oo);
                } else {
                    c1219O0o0OO0o0O.m2755oOooooOooo(outputStreamM17704O00ooO00oo);
                }
                C1219O0o0OO0o0O c1219O0o0OO0o0O2 = this.f3365O0O0oO0O0o;
                DataOutputStream dataOutputStream = new DataOutputStream(c1219O0o0OO0o0O2);
                try {
                    dataOutputStream.writeInt(2);
                    dataOutputStream.writeInt(this.f3368oOooOoOooO ? 1 : 0);
                    if (this.f3368oOooOoOooO) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f3366oOOoooOOoo)).nextBytes(bArr);
                        dataOutputStream.write(bArr);
                        try {
                            ((Cipher) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f3369oOooooOooo)).init(1, (Key) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f3367oOoOoOoO), new IvParameterSpec(bArr));
                            dataOutputStream.flush();
                            dataOutputStream = new DataOutputStream(new CipherOutputStream(c1219O0o0OO0o0O2, this.f3369oOooooOooo));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream.writeInt(map.size());
                    int iM2737oOoOoOoO = 0;
                    for (O0O0oO0O0o o0O0oO0O0o : map.values()) {
                        m2734O00ooO00oo(o0O0oO0O0o, dataOutputStream);
                        iM2737oOoOoOoO += m2737oOoOoOoO(o0O0oO0O0o, 2);
                    }
                    dataOutputStream.writeInt(iM2737oOoOoOoO);
                    this.f3363O000oO000o.m17708oOooooOooo(dataOutputStream);
                    AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(null);
                } catch (Throwable th) {
                    th = th;
                    closeable = dataOutputStream;
                    AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(closeable);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        public void delete() {
            this.f3363O000oO000o.m17707oOooOoOooO();
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        public boolean exists() {
            return this.f3363O000oO000o.m17706oOoOoOoO();
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        public void load(HashMap map, SparseArray sparseArray) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f3364O00ooO00oo);
            if (m2733O000oO000o(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f3363O000oO000o.m17707oOooOoOooO();
        }

        /* renamed from: oOOooşoOOooವş */
        public final O0O0oO0O0o m2736oOOoooOOoo(int i, DataInputStream dataInputStream) throws IOException {
            O0o00O0o00 o0o00O0o00M2707O0oo0O0oo0;
            int i2 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i < 2) {
                long j = dataInputStream.readLong();
                C1218O0OooO0Ooo c1218O0OooO0Ooo = new C1218O0OooO0Ooo();
                C1218O0OooO0Ooo.m2740O0O0oO0O0o(c1218O0OooO0Ooo, j);
                o0o00O0o00M2707O0oo0O0oo0 = O0o00O0o00.f3372oOoOoOoO.m2753O000oO000o(c1218O0OooO0Ooo);
            } else {
                o0o00O0o00M2707O0oo0O0oo0 = O0OOoO0OOo.m2707O0oo0O0oo0(dataInputStream);
            }
            return new O0O0oO0O0o(i2, utf, o0o00O0o00M2707O0oo0O0oo0);
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public final int m2737oOoOoOoO(O0O0oO0O0o o0O0oO0O0o, int i) {
            int i2;
            int iHashCode;
            int iHashCode2 = (o0O0oO0O0o.f3348oOooOoOooO * 31) + o0O0oO0O0o.f3349oOooooOooo.hashCode();
            if (i < 2) {
                long jM2738oOooOoOooO = O0Oo0O0Oo0.m2738oOooOoOooO(o0O0oO0O0o.m2698oOOoooOOoo());
                i2 = iHashCode2 * 31;
                iHashCode = (int) (jM2738oOooOoOooO ^ (jM2738oOooOoOooO >>> 32));
            } else {
                i2 = iHashCode2 * 31;
                iHashCode = o0O0oO0O0o.m2698oOOoooOOoo().hashCode();
            }
            return i2 + iHashCode;
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public void mo2724oOooOoOooO(O0O0oO0O0o o0O0oO0O0o, boolean z) {
            this.f3364O00ooO00oo = true;
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo2725oOooooOooo(O0O0oO0O0o o0O0oO0O0o) {
            this.f3364O00ooO00oo = true;
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        public void storeFully(HashMap map) throws Throwable {
            m2735O0O0oO0O0o(map);
            this.f3364O00ooO00oo = false;
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        public void storeIncremental(HashMap map) throws Throwable {
            if (this.f3364O00ooO00oo) {
                storeFully(map);
            }
        }

        @Override // p121Oo0oOo0o.O0OOoO0OOo.oOoOoOoO
        public void initialize(long j) {
        }
    }
}
