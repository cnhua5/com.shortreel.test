package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p211o0Ooo0Oo.O000oO000o;
import p211o0Ooo0Oo.O0o00O0o00;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class FileDataSource extends O000oO000o {

    /* renamed from: O000oŠO000o͗Š */
    public RandomAccessFile f11855O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public Uri f11856O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public long f11857O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public boolean f11858O0OOoO0OOo;

    public static class FileDataSourceException extends DataSourceException {
        public FileDataSourceException(Throwable th, int i) {
            super(th, i);
        }

        public FileDataSourceException(String str, Throwable th, int i) {
            super(str, th, i);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.FileDataSource$oOooOęoOooOၑę */
    public static final class oOooOoOooO {
        @DoNotInline
        /* renamed from: oOoooĚoOoooюĚ */
        public static boolean m10028oOooooOooo(@Nullable Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.FileDataSource$oOoooĚoOoooюĚ */
    public static final class C4958oOooooOooo implements InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public InterfaceC6373Oo0OoOo0Oo f11859oOooOoOooO;

        @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public FileDataSource createDataSource() {
            FileDataSource fileDataSource = new FileDataSource();
            InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo = this.f11859oOooOoOooO;
            if (interfaceC6373Oo0OoOo0Oo != null) {
                fileDataSource.mo9787oOooooOooo(interfaceC6373Oo0OoOo0Oo);
            }
            return fileDataSource;
        }
    }

    public FileDataSource() {
        super(false);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static RandomAccessFile m10026O0O0oO0O0o(Uri uri) throws FileDataSourceException {
        try {
            return new RandomAccessFile((String) AbstractC6466oOooOoOooO.m17693O000oO000o(uri.getPath()), "r");
        } catch (FileNotFoundException e) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(e, (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 21 || !oOooOoOooO.m10028oOooooOooo(e.getCause())) ? 2005 : 2006);
            }
            throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e, 1004);
        } catch (SecurityException e2) {
            throw new FileDataSourceException(e2, 2006);
        } catch (RuntimeException e3) {
            throw new FileDataSourceException(e3, 2000);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() {
        this.f11856O00ooO00oo = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f11855O000oO000o;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new FileDataSourceException(e, 2000);
            }
        } finally {
            this.f11855O000oO000o = null;
            if (this.f11858O0OOoO0OOo) {
                this.f11858O0OOoO0OOo = false;
                m16898oOOoooOOoo();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        return this.f11856O00ooO00oo;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00) throws IOException {
        Uri uri = o0o00O0o00.f17165oOooOoOooO;
        this.f11856O00ooO00oo = uri;
        m16896O000oO000o(o0o00O0o00);
        RandomAccessFile randomAccessFileM10026O0O0oO0O0o = m10026O0O0oO0O0o(uri);
        this.f11855O000oO000o = randomAccessFileM10026O0O0oO0O0o;
        try {
            randomAccessFileM10026O0O0oO0O0o.seek(o0o00O0o00.f17158O0O0oO0O0o);
            long length = o0o00O0o00.f17159O0OOoO0OOo;
            if (length == -1) {
                length = this.f11855O000oO000o.length() - o0o00O0o00.f17158O0O0oO0O0o;
            }
            this.f11857O0O0oO0O0o = length;
            if (length < 0) {
                throw new FileDataSourceException(null, null, 2008);
            }
            this.f11858O0OOoO0OOo = true;
            m16897O00ooO00oo(o0o00O0o00);
            return this.f11857O0O0oO0O0o;
        } catch (IOException e) {
            throw new FileDataSourceException(e, 2000);
        }
    }

    @Override // p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.f11857O0O0oO0O0o == 0) {
            return -1;
        }
        try {
            int i3 = ((RandomAccessFile) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f11855O000oO000o)).read(bArr, i, (int) Math.min(this.f11857O0O0oO0O0o, i2));
            if (i3 > 0) {
                this.f11857O0O0oO0O0o -= i3;
                m16899oOoOoOoO(i3);
            }
            return i3;
        } catch (IOException e) {
            throw new FileDataSourceException(e, 2000);
        }
    }
}
