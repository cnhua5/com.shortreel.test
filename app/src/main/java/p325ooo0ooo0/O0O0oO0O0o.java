package p325ooo0ooo0;

import android.support.v4.media.session.PlaybackStateCompat;
import com.kuaishou.weapon.p0.bg;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: ooo0ɴooo0นɴ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes5.dex */
public class O0O0oO0O0o implements Closeable {

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final Logger f19157O0OooO0Ooo = Logger.getLogger(O0O0oO0O0o.class.getName());

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f19158O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f19159O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public C6688oOooooOooo f19160O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public C6688oOooooOooo f19161O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final byte[] f19162O0Oo0O0Oo0 = new byte[16];

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final RandomAccessFile f19163oOOoooOOoo;

    /* renamed from: ooo0ɴooo0นɴ.O0O0oŦO0O0oࢼŦ$oOOooşoOOooವş, reason: invalid class name */
    public interface oOOoooOOoo {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo19130oOooOoOooO(InputStream inputStream, int i);
    }

    /* renamed from: ooo0ɴooo0นɴ.O0O0oŦO0O0oࢼŦ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public final class oOoOoOoO extends InputStream {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f19164O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f19166oOOoooOOoo;

        public /* synthetic */ oOoOoOoO(O0O0oO0O0o o0O0oO0O0o, C6688oOooooOooo c6688oOooooOooo, C6687oOooOoOooO c6687oOooOoOooO) {
            this(c6688oOooooOooo);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            O0O0oO0O0o.m19107Oo0oOOo0oO(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.f19164O000oO000o;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            O0O0oO0O0o.this.m19124OooOoOooOo(this.f19166oOOoooOOoo, bArr, i, i2);
            this.f19166oOOoooOOoo = O0O0oO0O0o.this.m19126OoooOOoooO(this.f19166oOOoooOOoo + i2);
            this.f19164O000oO000o -= i2;
            return i2;
        }

        public oOoOoOoO(C6688oOooooOooo c6688oOooooOooo) {
            this.f19166oOOoooOOoo = O0O0oO0O0o.this.m19126OoooOOoooO(c6688oOooooOooo.f19171oOooOoOooO + 4);
            this.f19164O000oO000o = c6688oOooooOooo.f19172oOooooOooo;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f19164O000oO000o == 0) {
                return -1;
            }
            O0O0oO0O0o.this.f19163oOOoooOOoo.seek(this.f19166oOOoooOOoo);
            int i = O0O0oO0O0o.this.f19163oOOoooOOoo.read();
            this.f19166oOOoooOOoo = O0O0oO0O0o.this.m19126OoooOOoooO(this.f19166oOOoooOOoo + 1);
            this.f19164O000oO000o--;
            return i;
        }
    }

    /* renamed from: ooo0ɴooo0นɴ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C6687oOooOoOooO implements oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean f19168oOooOoOooO = true;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ StringBuilder f19169oOooooOooo;

        public C6687oOooOoOooO(StringBuilder sb) {
            this.f19169oOooooOooo = sb;
        }

        @Override // p325ooo0ooo0.O0O0oO0O0o.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public void mo19130oOooOoOooO(InputStream inputStream, int i) {
            if (this.f19168oOooOoOooO) {
                this.f19168oOooOoOooO = false;
            } else {
                this.f19169oOooooOooo.append(", ");
            }
            this.f19169oOooooOooo.append(i);
        }
    }

    /* renamed from: ooo0ɴooo0นɴ.O0O0oŦO0O0oࢼŦ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C6688oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static final C6688oOooooOooo f19170oOoOoOoO = new C6688oOooooOooo(0, 0);

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f19171oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f19172oOooooOooo;

        public C6688oOooooOooo(int i, int i2) {
            this.f19171oOooOoOooO = i;
            this.f19172oOooooOooo = i2;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f19171oOooOoOooO + ", length = " + this.f19172oOooooOooo + "]";
        }
    }

    public O0O0oO0O0o(File file) throws IOException {
        if (!file.exists()) {
            m19106Oo0OOOo0OO(file);
        }
        this.f19163oOOoooOOoo = m19108OoO0OOoO0O(file);
        m19121OoOooOoOoo();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static void m19106Oo0OOOo0OO(File file) throws IOException {
        File file2 = new File(file.getPath() + bg.k);
        RandomAccessFile randomAccessFileM19108OoO0OOoO0O = m19108OoO0OOoO0O(file2);
        try {
            randomAccessFileM19108OoO0OOoO0O.setLength(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
            randomAccessFileM19108OoO0OOoO0O.seek(0L);
            byte[] bArr = new byte[16];
            m19110o000Oo000O(bArr, 4096, 0, 0, 0);
            randomAccessFileM19108OoO0OOoO0O.write(bArr);
            randomAccessFileM19108OoO0OOoO0O.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileM19108OoO0OOoO0O.close();
            throw th;
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static Object m19107Oo0oOOo0oO(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public static RandomAccessFile m19108OoO0OOoO0O(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public static int m19109Ooo00Ooo00(byte[] bArr, int i) {
        return ((bArr[i] & UByte.MAX_VALUE) << 24) + ((bArr[i + 1] & UByte.MAX_VALUE) << 16) + ((bArr[i + 2] & UByte.MAX_VALUE) << 8) + (bArr[i + 3] & UByte.MAX_VALUE);
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public static void m19110o000Oo000O(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            m19111o000o000(bArr, i, i2);
            i += 4;
        }
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public static void m19111o000o000(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m19114O0o00O0o00(byte[] bArr) {
        m19115O0oO0O0oO0(bArr, 0, bArr.length);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public synchronized void m19115O0oO0O0oO0(byte[] bArr, int i, int i2) {
        int iM19126OoooOOoooO;
        try {
            m19107Oo0oOOo0oO(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new IndexOutOfBoundsException();
            }
            m19117OOOoOOOo(i2);
            boolean zM19119Oo0OoOo0Oo = m19119Oo0OoOo0Oo();
            if (zM19119Oo0OoOo0Oo) {
                iM19126OoooOOoooO = 16;
            } else {
                C6688oOooooOooo c6688oOooooOooo = this.f19161O0OOoO0OOo;
                iM19126OoooOOoooO = m19126OoooOOoooO(c6688oOooooOooo.f19171oOooOoOooO + 4 + c6688oOooooOooo.f19172oOooooOooo);
            }
            C6688oOooooOooo c6688oOooooOooo2 = new C6688oOooooOooo(iM19126OoooOOoooO, i2);
            m19111o000o000(this.f19162O0Oo0O0Oo0, 0, i2);
            m19125Oooo0Oooo0(c6688oOooooOooo2.f19171oOooOoOooO, this.f19162O0Oo0O0Oo0, 0, 4);
            m19125Oooo0Oooo0(c6688oOooooOooo2.f19171oOooOoOooO + 4, bArr, i, i2);
            m19129o0000o0000(this.f19158O000oO000o, this.f19159O00ooO00oo + 1, zM19119Oo0OoOo0Oo ? c6688oOooooOooo2.f19171oOooOoOooO : this.f19160O0O0oO0O0o.f19171oOooOoOooO, c6688oOooooOooo2.f19171oOooOoOooO);
            this.f19161O0OOoO0OOo = c6688oOooooOooo2;
            this.f19159O00ooO00oo++;
            if (zM19119Oo0OoOo0Oo) {
                this.f19160O0O0oO0O0o = c6688oOooooOooo2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public synchronized void m19116O0ooO0oo() {
        try {
            m19129o0000o0000(4096, 0, 0, 0);
            this.f19159O00ooO00oo = 0;
            C6688oOooooOooo c6688oOooooOooo = C6688oOooooOooo.f19170oOoOoOoO;
            this.f19160O0O0oO0O0o = c6688oOooooOooo;
            this.f19161O0OOoO0OOo = c6688oOooooOooo;
            if (this.f19158O000oO000o > 4096) {
                m19128OoooOooo(4096);
            }
            this.f19158O000oO000o = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final void m19117OOOoOOOo(int i) throws IOException {
        int i2 = i + 4;
        int iM19122Ooo0OOoo0O = m19122Ooo0OOoo0O();
        if (iM19122Ooo0OOoo0O >= i2) {
            return;
        }
        int i3 = this.f19158O000oO000o;
        do {
            iM19122Ooo0OOoo0O += i3;
            i3 <<= 1;
        } while (iM19122Ooo0OOoo0O < i2);
        m19128OoooOooo(i3);
        C6688oOooooOooo c6688oOooooOooo = this.f19161O0OOoO0OOo;
        int iM19126OoooOOoooO = m19126OoooOOoooO(c6688oOooooOooo.f19171oOooOoOooO + 4 + c6688oOooooOooo.f19172oOooooOooo);
        if (iM19126OoooOOoooO < this.f19160O0O0oO0O0o.f19171oOooOoOooO) {
            FileChannel channel = this.f19163oOOoooOOoo.getChannel();
            channel.position(this.f19158O000oO000o);
            long j = iM19126OoooOOoooO - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i4 = this.f19161O0OOoO0OOo.f19171oOooOoOooO;
        int i5 = this.f19160O0O0oO0O0o.f19171oOooOoOooO;
        if (i4 < i5) {
            int i6 = (this.f19158O000oO000o + i4) - 16;
            m19129o0000o0000(i3, this.f19159O00ooO00oo, i5, i6);
            this.f19161O0OOoO0OOo = new C6688oOooooOooo(i6, this.f19161O0OOoO0OOo.f19172oOooooOooo);
        } else {
            m19129o0000o0000(i3, this.f19159O00ooO00oo, i5, i4);
        }
        this.f19158O000oO000o = i3;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public synchronized void m19118Oo00oOo00o(oOOoooOOoo oooooooooo) {
        int iM19126OoooOOoooO = this.f19160O0O0oO0O0o.f19171oOooOoOooO;
        for (int i = 0; i < this.f19159O00ooO00oo; i++) {
            C6688oOooooOooo c6688oOooooOoooM19120OoOO0OoOO0 = m19120OoOO0OoOO0(iM19126OoooOOoooO);
            oooooooooo.mo19130oOooOoOooO(new oOoOoOoO(this, c6688oOooooOoooM19120OoOO0OoOO0, null), c6688oOooooOoooM19120OoOO0OoOO0.f19172oOooooOooo);
            iM19126OoooOOoooO = m19126OoooOOoooO(c6688oOooooOoooM19120OoOO0OoOO0.f19171oOooOoOooO + 4 + c6688oOooooOoooM19120OoOO0OoOO0.f19172oOooooOooo);
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public synchronized boolean m19119Oo0OoOo0Oo() {
        return this.f19159O00ooO00oo == 0;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final C6688oOooooOooo m19120OoOO0OoOO0(int i) throws IOException {
        if (i == 0) {
            return C6688oOooooOooo.f19170oOoOoOoO;
        }
        this.f19163oOOoooOOoo.seek(i);
        return new C6688oOooooOooo(i, this.f19163oOOoooOOoo.readInt());
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final void m19121OoOooOoOoo() throws IOException {
        this.f19163oOOoooOOoo.seek(0L);
        this.f19163oOOoooOOoo.readFully(this.f19162O0Oo0O0Oo0);
        int iM19109Ooo00Ooo00 = m19109Ooo00Ooo00(this.f19162O0Oo0O0Oo0, 0);
        this.f19158O000oO000o = iM19109Ooo00Ooo00;
        if (iM19109Ooo00Ooo00 <= this.f19163oOOoooOOoo.length()) {
            this.f19159O00ooO00oo = m19109Ooo00Ooo00(this.f19162O0Oo0O0Oo0, 4);
            int iM19109Ooo00Ooo002 = m19109Ooo00Ooo00(this.f19162O0Oo0O0Oo0, 8);
            int iM19109Ooo00Ooo003 = m19109Ooo00Ooo00(this.f19162O0Oo0O0Oo0, 12);
            this.f19160O0O0oO0O0o = m19120OoOO0OoOO0(iM19109Ooo00Ooo002);
            this.f19161O0OOoO0OOo = m19120OoOO0OoOO0(iM19109Ooo00Ooo003);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f19158O000oO000o + ", Actual length: " + this.f19163oOOoooOOoo.length());
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public final int m19122Ooo0OOoo0O() {
        return this.f19158O000oO000o - m19127OooooOoooo();
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public synchronized void m19123Ooo0oOoo0o() {
        try {
            if (m19119Oo0OoOo0Oo()) {
                throw new NoSuchElementException();
            }
            if (this.f19159O00ooO00oo == 1) {
                m19116O0ooO0oo();
            } else {
                C6688oOooooOooo c6688oOooooOooo = this.f19160O0O0oO0O0o;
                int iM19126OoooOOoooO = m19126OoooOOoooO(c6688oOooooOooo.f19171oOooOoOooO + 4 + c6688oOooooOooo.f19172oOooooOooo);
                m19124OooOoOooOo(iM19126OoooOOoooO, this.f19162O0Oo0O0Oo0, 0, 4);
                int iM19109Ooo00Ooo00 = m19109Ooo00Ooo00(this.f19162O0Oo0O0Oo0, 0);
                m19129o0000o0000(this.f19158O000oO000o, this.f19159O00ooO00oo - 1, iM19126OoooOOoooO, this.f19161O0OOoO0OOo.f19171oOooOoOooO);
                this.f19159O00ooO00oo--;
                this.f19160O0O0oO0O0o = new C6688oOooooOooo(iM19126OoooOOoooO, iM19109Ooo00Ooo00);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public final void m19124OooOoOooOo(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iM19126OoooOOoooO = m19126OoooOOoooO(i);
        int i4 = iM19126OoooOOoooO + i3;
        int i5 = this.f19158O000oO000o;
        if (i4 <= i5) {
            this.f19163oOOoooOOoo.seek(iM19126OoooOOoooO);
            this.f19163oOOoooOOoo.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iM19126OoooOOoooO;
        this.f19163oOOoooOOoo.seek(iM19126OoooOOoooO);
        this.f19163oOOoooOOoo.readFully(bArr, i2, i6);
        this.f19163oOOoooOOoo.seek(16L);
        this.f19163oOOoooOOoo.readFully(bArr, i2 + i6, i3 - i6);
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public final void m19125Oooo0Oooo0(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iM19126OoooOOoooO = m19126OoooOOoooO(i);
        int i4 = iM19126OoooOOoooO + i3;
        int i5 = this.f19158O000oO000o;
        if (i4 <= i5) {
            this.f19163oOOoooOOoo.seek(iM19126OoooOOoooO);
            this.f19163oOOoooOOoo.write(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iM19126OoooOOoooO;
        this.f19163oOOoooOOoo.seek(iM19126OoooOOoooO);
        this.f19163oOOoooOOoo.write(bArr, i2, i6);
        this.f19163oOOoooOOoo.seek(16L);
        this.f19163oOOoooOOoo.write(bArr, i2 + i6, i3 - i6);
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public final int m19126OoooOOoooO(int i) {
        int i2 = this.f19158O000oO000o;
        return i < i2 ? i : (i + 16) - i2;
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public int m19127OooooOoooo() {
        if (this.f19159O00ooO00oo == 0) {
            return 16;
        }
        C6688oOooooOooo c6688oOooooOooo = this.f19161O0OOoO0OOo;
        int i = c6688oOooooOooo.f19171oOooOoOooO;
        int i2 = this.f19160O0O0oO0O0o.f19171oOooOoOooO;
        return i >= i2 ? (i - i2) + 4 + c6688oOooooOooo.f19172oOooooOooo + 16 : (((i + 4) + c6688oOooooOooo.f19172oOooooOooo) + this.f19158O000oO000o) - i2;
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public final void m19128OoooOooo(int i) throws IOException {
        this.f19163oOOoooOOoo.setLength(i);
        this.f19163oOOoooOOoo.getChannel().force(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f19163oOOoooOOoo.close();
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final void m19129o0000o0000(int i, int i2, int i3, int i4) throws IOException {
        m19110o000Oo000O(this.f19162O0Oo0O0Oo0, i, i2, i3, i4);
        this.f19163oOOoooOOoo.seek(0L);
        this.f19163oOOoooOOoo.write(this.f19162O0Oo0O0Oo0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append("fileLength=");
        sb.append(this.f19158O000oO000o);
        sb.append(", size=");
        sb.append(this.f19159O00ooO00oo);
        sb.append(", first=");
        sb.append(this.f19160O0O0oO0O0o);
        sb.append(", last=");
        sb.append(this.f19161O0OOoO0OOo);
        sb.append(", element lengths=[");
        try {
            m19118Oo00oOo00o(new C6687oOooOoOooO(sb));
        } catch (IOException e) {
            f19157O0OooO0Ooo.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }
}
