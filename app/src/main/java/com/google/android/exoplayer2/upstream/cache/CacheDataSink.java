package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.cache.Cache;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p121Oo0oOo0o.C1219O0o0OO0o0O;
import p211o0Ooo0Oo.O0OOoO0OOo;
import p211o0Ooo0Oo.O0o00O0o00;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class CacheDataSink implements O0OOoO0OOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public long f11902O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public File f11903O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public OutputStream f11904O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f11905O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f11906O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public C1219O0o0OO0o0O f11907O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public O0o00O0o00 f11908oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f11909oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Cache f11910oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f11911oOooooOooo;

    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.cache.CacheDataSink$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements O0OOoO0OOo.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public Cache f11913oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public long f11914oOooooOooo = androidx.media3.datasource.cache.CacheDataSink.DEFAULT_FRAGMENT_SIZE;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f11912oOoOoOoO = 20480;

        @Override // p211o0Ooo0Oo.O0OOoO0OOo.oOooOoOooO
        public O0OOoO0OOo createDataSink() {
            return new CacheDataSink((Cache) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11913oOooOoOooO), this.f11914oOooooOooo, this.f11912oOoOoOoO);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOooOoOooO m10063oOooOoOooO(Cache cache) {
            this.f11913oOooOoOooO = cache;
            return this;
        }
    }

    public CacheDataSink(Cache cache, long j, int i) {
        AbstractC6466oOooOoOooO.m17696O0OOoO0OOo(j > 0 || j == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j != -1 && j < 2097152) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f11910oOooOoOooO = (Cache) AbstractC6466oOooOoOooO.m17693O000oO000o(cache);
        this.f11911oOooooOooo = j == -1 ? Long.MAX_VALUE : j;
        this.f11909oOoOoOoO = i;
    }

    @Override // p211o0Ooo0Oo.O0OOoO0OOo
    public void close() throws CacheDataSinkException {
        if (this.f11908oOOoooOOoo == null) {
            return;
        }
        try {
            m10062oOooooOooo();
        } catch (IOException e) {
            throw new CacheDataSinkException(e);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m10060oOoOoOoO(O0o00O0o00 o0o00O0o00) {
        long j = o0o00O0o00.f17159O0OOoO0OOo;
        this.f11903O00ooO00oo = this.f11910oOooOoOooO.startFile((String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(o0o00O0o00.f17160O0Oo0O0Oo0), o0o00O0o00.f17158O0O0oO0O0o + this.f11906O0Oo0O0Oo0, j != -1 ? Math.min(j - this.f11906O0Oo0O0Oo0, this.f11902O000oO000o) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f11903O00ooO00oo);
        if (this.f11909oOoOoOoO > 0) {
            C1219O0o0OO0o0O c1219O0o0OO0o0O = this.f11907O0OooO0Ooo;
            if (c1219O0o0OO0o0O == null) {
                this.f11907O0OooO0Ooo = new C1219O0o0OO0o0O(fileOutputStream, this.f11909oOoOoOoO);
            } else {
                c1219O0o0OO0o0O.m2755oOooooOooo(fileOutputStream);
            }
            this.f11904O0O0oO0O0o = this.f11907O0OooO0Ooo;
        } else {
            this.f11904O0O0oO0O0o = fileOutputStream;
        }
        this.f11905O0OOoO0OOo = 0L;
    }

    @Override // p211o0Ooo0Oo.O0OOoO0OOo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo10061oOooOoOooO(O0o00O0o00 o0o00O0o00) throws CacheDataSinkException {
        AbstractC6466oOooOoOooO.m17693O000oO000o(o0o00O0o00.f17160O0Oo0O0Oo0);
        if (o0o00O0o00.f17159O0OOoO0OOo == -1 && o0o00O0o00.m16904oOOoooOOoo(2)) {
            this.f11908oOOoooOOoo = null;
            return;
        }
        this.f11908oOOoooOOoo = o0o00O0o00;
        this.f11902O000oO000o = o0o00O0o00.m16904oOOoooOOoo(4) ? this.f11911oOooooOooo : Long.MAX_VALUE;
        this.f11906O0Oo0O0Oo0 = 0L;
        try {
            m10060oOoOoOoO(o0o00O0o00);
        } catch (IOException e) {
            throw new CacheDataSinkException(e);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m10062oOooooOooo() throws IOException {
        OutputStream outputStream = this.f11904O0O0oO0O0o;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(this.f11904O0O0oO0O0o);
            this.f11904O0O0oO0O0o = null;
            File file = (File) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f11903O00ooO00oo);
            this.f11903O00ooO00oo = null;
            this.f11910oOooOoOooO.commitFile(file, this.f11905O0OOoO0OOo);
        } catch (Throwable th) {
            AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(this.f11904O0O0oO0O0o);
            this.f11904O0O0oO0O0o = null;
            File file2 = (File) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f11903O00ooO00oo);
            this.f11903O00ooO00oo = null;
            file2.delete();
            throw th;
        }
    }

    @Override // p211o0Ooo0Oo.O0OOoO0OOo
    public void write(byte[] bArr, int i, int i2) throws IOException {
        O0o00O0o00 o0o00O0o00 = this.f11908oOOoooOOoo;
        if (o0o00O0o00 == null) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.f11905O0OOoO0OOo == this.f11902O000oO000o) {
                    m10062oOooooOooo();
                    m10060oOoOoOoO(o0o00O0o00);
                }
                int iMin = (int) Math.min(i2 - i3, this.f11902O000oO000o - this.f11905O0OOoO0OOo);
                ((OutputStream) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f11904O0O0oO0O0o)).write(bArr, i + i3, iMin);
                i3 += iMin;
                long j = iMin;
                this.f11905O0OOoO0OOo += j;
                this.f11906O0Oo0O0Oo0 += j;
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        }
    }
}
