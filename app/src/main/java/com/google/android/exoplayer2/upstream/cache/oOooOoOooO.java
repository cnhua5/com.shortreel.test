package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import com.google.android.exoplayer2.upstream.O0O0oO0O0o;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.File;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;
import p121Oo0oOo0o.C1218O0OooO0Ooo;
import p121Oo0oOo0o.O000oO000o;
import p121Oo0oOo0o.O0Oo0O0Oo0;
import p121Oo0oOo0o.oOOoooOOoo;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p211o0Ooo0Oo.O0OOoO0OOo;
import p211o0Ooo0Oo.O0o00O0o00;
import p211o0Ooo0Oo.Oo0OOOo0OO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.upstream.cache.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOooOoOooO implements InterfaceC4963oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOOoooOOoo f11929O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final boolean f11930O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean f11931O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final boolean f11932O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Uri f11933O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public O0o00O0o00 f11934O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public O0o00O0o00 f11935O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public InterfaceC4963oOooOoOooO f11936O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public long f11937O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public long f11938O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public long f11939O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public O000oO000o f11940O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean f11941O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public long f11942O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public boolean f11943O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public long f11944OOOoOOOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO f11945oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO f11946oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Cache f11947oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO f11948oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.upstream.cache.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public boolean f11949O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO f11950O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public int f11951O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public int f11952O0OOoO0OOo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public O0OOoO0OOo.oOooOoOooO f11954oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public Cache f11955oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO f11956oOooooOooo = new FileDataSource.C4958oOooooOooo();

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public oOOoooOOoo f11953oOOoooOOoo = oOOoooOOoo.f3379oOooOoOooO;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public oOoOoOoO m10097O000oO000o(Cache cache) {
            this.f11955oOooOoOooO = cache;
            return this;
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public oOoOoOoO m10098O00ooO00oo(O0OOoO0OOo.oOooOoOooO oooooooooo) {
            this.f11954oOoOoOoO = oooooooooo;
            this.f11949O000oO000o = oooooooooo == null;
            return this;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public oOoOoOoO m10099O0O0oO0O0o(InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO interfaceC0276oOooOoOooO) {
            this.f11950O00ooO00oo = interfaceC0276oOooOoOooO;
            return this;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public PriorityTaskManager m10100oOOoooOOoo() {
            return null;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final oOooOoOooO m10101oOoOoOoO(InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO, int i, int i2) {
            O0OOoO0OOo o0OOoO0OOoCreateDataSink;
            Cache cache = (Cache) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11955oOooOoOooO);
            if (this.f11949O000oO000o || interfaceC4963oOooOoOooO == null) {
                o0OOoO0OOoCreateDataSink = null;
            } else {
                O0OOoO0OOo.oOooOoOooO oooooooooo = this.f11954oOoOoOoO;
                o0OOoO0OOoCreateDataSink = oooooooooo != null ? oooooooooo.createDataSink() : new CacheDataSink.oOooOoOooO().m10063oOooOoOooO(cache).createDataSink();
            }
            return new oOooOoOooO(cache, interfaceC4963oOooOoOooO, this.f11956oOooooOooo.createDataSource(), o0OOoO0OOoCreateDataSink, this.f11953oOOoooOOoo, i, null, i2, null);
        }

        @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public oOooOoOooO createDataSource() {
            InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO interfaceC0276oOooOoOooO = this.f11950O00ooO00oo;
            return m10101oOoOoOoO(interfaceC0276oOooOoOooO != null ? interfaceC0276oOooOoOooO.createDataSource() : null, this.f11952O0OOoO0OOo, this.f11951O0O0oO0O0o);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public oOooOoOooO m10103oOooooOooo() {
            InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO interfaceC0276oOooOoOooO = this.f11950O00ooO00oo;
            return m10101oOoOoOoO(interfaceC0276oOooOoOooO != null ? interfaceC0276oOooOoOooO.createDataSource() : null, this.f11952O0OOoO0OOo | 1, -1000);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.cache.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public interface oOooooOooo {
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static Uri m10083O00ooO00oo(Cache cache, String str, Uri uri) {
        Uri uriM2739oOooooOooo = O0Oo0O0Oo0.m2739oOooooOooo(cache.getContentMetadata(str));
        return uriM2739oOooooOooo != null ? uriM2739oOooooOooo : uri;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public oOOoooOOoo m10084O000oO000o() {
        return this.f11929O000oO000o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m10085O0O0oO0O0o(Throwable th) {
        if (m10087O0Oo0O0Oo0() || (th instanceof Cache.CacheException)) {
            this.f11941O0oo0O0oo0 = true;
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final boolean m10086O0OOoO0OOo() {
        return this.f11936O0o0OO0o0O == this.f11945oOOoooOOoo;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final boolean m10087O0Oo0O0Oo0() {
        return this.f11936O0o0OO0o0O == this.f11948oOooooOooo;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final boolean m10088O0OooO0Ooo() {
        return !m10087O0Oo0O0Oo0();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final boolean m10089O0o00O0o00() {
        return this.f11936O0o0OO0o0O == this.f11946oOoOoOoO;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m10090O0o0OO0o0O() {
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m10091O0o0oO0o0o(int i) {
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m10092O0oO0O0oO0(O0o00O0o00 o0o00O0o00, boolean z) throws InterruptedIOException {
        O000oO000o o000oO000oStartReadWrite;
        long jMin;
        O0o00O0o00 o0o00O0o00M16916oOooOoOooO;
        InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO;
        String str = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(o0o00O0o00.f17160O0Oo0O0Oo0);
        if (this.f11943O0ooO0oo) {
            o000oO000oStartReadWrite = null;
        } else if (this.f11930O00ooO00oo) {
            try {
                o000oO000oStartReadWrite = this.f11947oOooOoOooO.startReadWrite(str, this.f11938O0oO0O0oO0, this.f11939O0oOOO0oOO);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            o000oO000oStartReadWrite = this.f11947oOooOoOooO.startReadWriteNonBlocking(str, this.f11938O0oO0O0oO0, this.f11939O0oOOO0oOO);
        }
        if (o000oO000oStartReadWrite == null) {
            interfaceC4963oOooOoOooO = this.f11945oOOoooOOoo;
            o0o00O0o00M16916oOooOoOooO = o0o00O0o00.m16905oOooOoOooO().m16910O0OOoO0OOo(this.f11938O0oO0O0oO0).m16909O0O0oO0O0o(this.f11939O0oOOO0oOO).m16916oOooOoOooO();
        } else if (o000oO000oStartReadWrite.f3331O0O0oO0O0o) {
            Uri uriFromFile = Uri.fromFile((File) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(o000oO000oStartReadWrite.f3332O0OOoO0OOo));
            long j = o000oO000oStartReadWrite.f3329O000oO000o;
            long j2 = this.f11938O0oO0O0oO0 - j;
            long jMin2 = o000oO000oStartReadWrite.f3330O00ooO00oo - j2;
            long j3 = this.f11939O0oOOO0oOO;
            if (j3 != -1) {
                jMin2 = Math.min(jMin2, j3);
            }
            o0o00O0o00M16916oOooOoOooO = o0o00O0o00.m16905oOooOoOooO().m16911O0Oo0O0Oo0(uriFromFile).m16913O0o00O0o00(j).m16910O0OOoO0OOo(j2).m16909O0O0oO0O0o(jMin2).m16916oOooOoOooO();
            interfaceC4963oOooOoOooO = this.f11948oOooooOooo;
        } else {
            if (o000oO000oStartReadWrite.m2679oOoOoOoO()) {
                jMin = this.f11939O0oOOO0oOO;
            } else {
                jMin = o000oO000oStartReadWrite.f3330O00ooO00oo;
                long j4 = this.f11939O0oOOO0oOO;
                if (j4 != -1) {
                    jMin = Math.min(jMin, j4);
                }
            }
            o0o00O0o00M16916oOooOoOooO = o0o00O0o00.m16905oOooOoOooO().m16910O0OOoO0OOo(this.f11938O0oO0O0oO0).m16909O0O0oO0O0o(jMin).m16916oOooOoOooO();
            interfaceC4963oOooOoOooO = this.f11946oOoOoOoO;
            if (interfaceC4963oOooOoOooO == null) {
                interfaceC4963oOooOoOooO = this.f11945oOOoooOOoo;
                this.f11947oOooOoOooO.mo10057oOoOoOoO(o000oO000oStartReadWrite);
                o000oO000oStartReadWrite = null;
            }
        }
        this.f11944OOOoOOOo = (this.f11943O0ooO0oo || interfaceC4963oOooOoOooO != this.f11945oOOoooOOoo) ? Long.MAX_VALUE : this.f11938O0oO0O0oO0 + 102400;
        if (z) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(m10086O0OOoO0OOo());
            if (interfaceC4963oOooOoOooO == this.f11945oOOoooOOoo) {
                return;
            }
            try {
                m10096oOoOoOoO();
            } catch (Throwable th) {
                if (((O000oO000o) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(o000oO000oStartReadWrite)).m2681oOooooOooo()) {
                    this.f11947oOooOoOooO.mo10057oOoOoOoO(o000oO000oStartReadWrite);
                }
                throw th;
            }
        }
        if (o000oO000oStartReadWrite != null && o000oO000oStartReadWrite.m2681oOooooOooo()) {
            this.f11940O0oOoO0oOo = o000oO000oStartReadWrite;
        }
        this.f11936O0o0OO0o0O = interfaceC4963oOooOoOooO;
        this.f11935O0o00O0o00 = o0o00O0o00M16916oOooOoOooO;
        this.f11937O0o0oO0o0o = 0L;
        long jMo9786oOooOoOooO = interfaceC4963oOooOoOooO.mo9786oOooOoOooO(o0o00O0o00M16916oOooOoOooO);
        C1218O0OooO0Ooo c1218O0OooO0Ooo = new C1218O0OooO0Ooo();
        if (o0o00O0o00M16916oOooOoOooO.f17159O0OOoO0OOo == -1 && jMo9786oOooOoOooO != -1) {
            this.f11939O0oOOO0oOO = jMo9786oOooOoOooO;
            C1218O0OooO0Ooo.m2740O0O0oO0O0o(c1218O0OooO0Ooo, this.f11938O0oO0O0oO0 + jMo9786oOooOoOooO);
        }
        if (m10088O0OooO0Ooo()) {
            Uri uri = interfaceC4963oOooOoOooO.getUri();
            this.f11933O0Oo0O0Oo0 = uri;
            C1218O0OooO0Ooo.m2741O0OOoO0OOo(c1218O0OooO0Ooo, o0o00O0o00.f17165oOooOoOooO.equals(uri) ? null : this.f11933O0Oo0O0Oo0);
        }
        if (m10089O0o00O0o00()) {
            this.f11947oOooOoOooO.mo10058oOooOoOooO(str, c1218O0OooO0Ooo);
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m10093O0oOOO0oOO(String str) {
        this.f11939O0oOOO0oOO = 0L;
        if (m10089O0o00O0o00()) {
            C1218O0OooO0Ooo c1218O0OooO0Ooo = new C1218O0OooO0Ooo();
            C1218O0OooO0Ooo.m2740O0O0oO0O0o(c1218O0OooO0Ooo, this.f11938O0oO0O0oO0);
            this.f11947oOooOoOooO.mo10058oOooOoOooO(str, c1218O0OooO0Ooo);
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final int m10094O0oOoO0oOo(O0o00O0o00 o0o00O0o00) {
        if (this.f11931O0O0oO0O0o && this.f11941O0oo0O0oo0) {
            return 0;
        }
        return (this.f11932O0OOoO0OOo && o0o00O0o00.f17159O0OOoO0OOo == -1) ? 1 : -1;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() {
        this.f11934O0OooO0Ooo = null;
        this.f11933O0Oo0O0Oo0 = null;
        this.f11938O0oO0O0oO0 = 0L;
        m10090O0o0OO0o0O();
        try {
            m10096oOoOoOoO();
        } catch (Throwable th) {
            m10085O0O0oO0O0o(th);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Map getResponseHeaders() {
        return m10088O0OooO0Ooo() ? this.f11945oOOoooOOoo.getResponseHeaders() : Collections.EMPTY_MAP;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        return this.f11933O0Oo0O0Oo0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Cache m10095oOOoooOOoo() {
        return this.f11947oOooOoOooO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m10096oOoOoOoO() {
        InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO = this.f11936O0o0OO0o0O;
        if (interfaceC4963oOooOoOooO == null) {
            return;
        }
        try {
            interfaceC4963oOooOoOooO.close();
        } finally {
            this.f11935O0o00O0o00 = null;
            this.f11936O0o0OO0o0O = null;
            O000oO000o o000oO000o = this.f11940O0oOoO0oOo;
            if (o000oO000o != null) {
                this.f11947oOooOoOooO.mo10057oOoOoOoO(o000oO000o);
                this.f11940O0oOoO0oOo = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00) {
        try {
            String strMo2764oOooOoOooO = this.f11929O000oO000o.mo2764oOooOoOooO(o0o00O0o00);
            O0o00O0o00 o0o00O0o00M16916oOooOoOooO = o0o00O0o00.m16905oOooOoOooO().m16908O00ooO00oo(strMo2764oOooOoOooO).m16916oOooOoOooO();
            this.f11934O0OooO0Ooo = o0o00O0o00M16916oOooOoOooO;
            this.f11933O0Oo0O0Oo0 = m10083O00ooO00oo(this.f11947oOooOoOooO, strMo2764oOooOoOooO, o0o00O0o00M16916oOooOoOooO.f17165oOooOoOooO);
            this.f11938O0oO0O0oO0 = o0o00O0o00.f17158O0O0oO0O0o;
            int iM10094O0oOoO0oOo = m10094O0oOoO0oOo(o0o00O0o00);
            boolean z = iM10094O0oOoO0oOo != -1;
            this.f11943O0ooO0oo = z;
            if (z) {
                m10091O0o0oO0o0o(iM10094O0oOoO0oOo);
            }
            if (this.f11943O0ooO0oo) {
                this.f11939O0oOOO0oOO = -1L;
            } else {
                long jM2738oOooOoOooO = O0Oo0O0Oo0.m2738oOooOoOooO(this.f11947oOooOoOooO.getContentMetadata(strMo2764oOooOoOooO));
                this.f11939O0oOOO0oOO = jM2738oOooOoOooO;
                if (jM2738oOooOoOooO != -1) {
                    long j = jM2738oOooOoOooO - o0o00O0o00.f17158O0O0oO0O0o;
                    this.f11939O0oOOO0oOO = j;
                    if (j < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            }
            long jMin = o0o00O0o00.f17159O0OOoO0OOo;
            if (jMin != -1) {
                long j2 = this.f11939O0oOOO0oOO;
                if (j2 != -1) {
                    jMin = Math.min(j2, jMin);
                }
                this.f11939O0oOOO0oOO = jMin;
            }
            long j3 = this.f11939O0oOOO0oOO;
            if (j3 > 0 || j3 == -1) {
                m10092O0oO0O0oO0(o0o00O0o00M16916oOooOoOooO, false);
            }
            long j4 = o0o00O0o00.f17159O0OOoO0OOo;
            return j4 != -1 ? j4 : this.f11939O0oOOO0oOO;
        } catch (Throwable th) {
            m10085O0O0oO0O0o(th);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo9787oOooooOooo(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC6373Oo0OoOo0Oo);
        this.f11948oOooooOooo.mo9787oOooooOooo(interfaceC6373Oo0OoOo0Oo);
        this.f11945oOOoooOOoo.mo9787oOooooOooo(interfaceC6373Oo0OoOo0Oo);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (r17.f11937O0o0oO0o0o < r13) goto L29;
     */
    @Override // p211o0Ooo0Oo.O00ooO00oo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int read(byte[] r18, int r19, int r20) {
        /*
            r17 = this;
            r1 = r17
            r0 = r20
            r2 = 0
            if (r0 != 0) goto L8
            return r2
        L8:
            long r3 = r1.f11939O0oOOO0oOO
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = -1
            if (r3 != 0) goto L12
            return r4
        L12:
            o0Ooəo0Ooٷə.O0o00ŬO0o00̹Ŭ r3 = r1.f11934O0OooO0Ooo
            java.lang.Object r3 = p232o0ooo0oo.AbstractC6466oOooOoOooO.m17693O000oO000o(r3)
            o0Ooəo0Ooٷə.O0o00ŬO0o00̹Ŭ r3 = (p211o0Ooo0Oo.O0o00O0o00) r3
            o0Ooəo0Ooٷə.O0o00ŬO0o00̹Ŭ r7 = r1.f11935O0o00O0o00
            java.lang.Object r7 = p232o0ooo0oo.AbstractC6466oOooOoOooO.m17693O000oO000o(r7)
            o0Ooəo0Ooٷə.O0o00ŬO0o00̹Ŭ r7 = (p211o0Ooo0Oo.O0o00O0o00) r7
            long r8 = r1.f11938O0oO0O0oO0     // Catch: java.lang.Throwable -> L2f
            long r10 = r1.f11944OOOoOOOo     // Catch: java.lang.Throwable -> L2f
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 < 0) goto L31
            r8 = 1
            r1.m10092O0oO0O0oO0(r3, r8)     // Catch: java.lang.Throwable -> L2f
            goto L31
        L2f:
            r0 = move-exception
            goto L9d
        L31:
            com.google.android.exoplayer2.upstream.oOooOęoOooOၑę r8 = r1.f11936O0o0OO0o0O     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = p232o0ooo0oo.AbstractC6466oOooOoOooO.m17693O000oO000o(r8)     // Catch: java.lang.Throwable -> L2f
            com.google.android.exoplayer2.upstream.oOooOęoOooOၑę r8 = (com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO) r8     // Catch: java.lang.Throwable -> L2f
            r9 = r18
            r10 = r19
            int r8 = r8.read(r9, r10, r0)     // Catch: java.lang.Throwable -> L2f
            r11 = -1
            if (r8 == r4) goto L66
            boolean r0 = r1.m10087O0Oo0O0Oo0()     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L51
            long r2 = r1.f11942O0oooO0ooo     // Catch: java.lang.Throwable -> L2f
            long r4 = (long) r8     // Catch: java.lang.Throwable -> L2f
            long r2 = r2 + r4
            r1.f11942O0oooO0ooo = r2     // Catch: java.lang.Throwable -> L2f
        L51:
            long r2 = r1.f11938O0oO0O0oO0     // Catch: java.lang.Throwable -> L2f
            long r4 = (long) r8     // Catch: java.lang.Throwable -> L2f
            long r2 = r2 + r4
            r1.f11938O0oO0O0oO0 = r2     // Catch: java.lang.Throwable -> L2f
            long r2 = r1.f11937O0o0oO0o0o     // Catch: java.lang.Throwable -> L2f
            long r2 = r2 + r4
            r1.f11937O0o0oO0o0o = r2     // Catch: java.lang.Throwable -> L2f
            long r2 = r1.f11939O0oOOO0oOO     // Catch: java.lang.Throwable -> L2f
            int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r0 == 0) goto L91
            long r2 = r2 - r4
            r1.f11939O0oOOO0oOO = r2     // Catch: java.lang.Throwable -> L2f
            return r8
        L66:
            boolean r4 = r1.m10088O0OooO0Ooo()     // Catch: java.lang.Throwable -> L2f
            if (r4 == 0) goto L85
            long r13 = r7.f17159O0OOoO0OOo     // Catch: java.lang.Throwable -> L2f
            int r4 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r4 == 0) goto L79
            r15 = r5
            long r5 = r1.f11937O0o0oO0o0o     // Catch: java.lang.Throwable -> L2f
            int r4 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r4 >= 0) goto L86
        L79:
            java.lang.String r0 = r3.f17160O0Oo0O0Oo0     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r0 = p232o0ooo0oo.AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L2f
            r1.m10093O0oOOO0oOO(r0)     // Catch: java.lang.Throwable -> L2f
            return r8
        L85:
            r15 = r5
        L86:
            long r4 = r1.f11939O0oOOO0oOO     // Catch: java.lang.Throwable -> L2f
            int r6 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r6 > 0) goto L92
            int r4 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r4 != 0) goto L91
            goto L92
        L91:
            return r8
        L92:
            r1.m10096oOoOoOoO()     // Catch: java.lang.Throwable -> L2f
            r1.m10092O0oO0O0oO0(r3, r2)     // Catch: java.lang.Throwable -> L2f
            int r0 = r17.read(r18, r19, r20)     // Catch: java.lang.Throwable -> L2f
            return r0
        L9d:
            r1.m10085O0O0oO0O0o(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.oOooOoOooO.read(byte[], int, int):int");
    }

    public oOooOoOooO(Cache cache, InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO, InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO2, O0OOoO0OOo o0OOoO0OOo, oOOoooOOoo oooooooooo, int i, PriorityTaskManager priorityTaskManager, int i2, oOooooOooo oooooooooo2) {
        this.f11947oOooOoOooO = cache;
        this.f11948oOooooOooo = interfaceC4963oOooOoOooO2;
        this.f11929O000oO000o = oooooooooo == null ? oOOoooOOoo.f3379oOooOoOooO : oooooooooo;
        this.f11930O00ooO00oo = (i & 1) != 0;
        this.f11931O0O0oO0O0o = (i & 2) != 0;
        this.f11932O0OOoO0OOo = (i & 4) != 0;
        if (interfaceC4963oOooOoOooO != null) {
            this.f11945oOOoooOOoo = interfaceC4963oOooOoOooO;
            this.f11946oOoOoOoO = o0OOoO0OOo != null ? new Oo0OOOo0OO(interfaceC4963oOooOoOooO, o0OOoO0OOo) : null;
        } else {
            this.f11945oOOoooOOoo = O0O0oO0O0o.f11884oOooOoOooO;
            this.f11946oOoOoOoO = null;
        }
    }
}
