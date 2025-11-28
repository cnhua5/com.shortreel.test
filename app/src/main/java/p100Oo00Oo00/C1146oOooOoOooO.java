package p100Oo00Oo00;

import android.util.SparseArray;
import com.google.android.exoplayer2.C4863o0ooOo0ooO;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.offline.oOOoooOOoo;
import com.google.android.exoplayer2.offline.oOoOoOoO;
import com.google.android.exoplayer2.upstream.cache.oOooOoOooO;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo00ɆOo00θɆ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C1146oOooOoOooO implements O0o00O0o00 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final SparseArray f2719oOoOoOoO = m2140oOoOoOoO();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO.oOoOoOoO f2720oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Executor f2721oOooooOooo;

    public C1146oOooOoOooO(oOooOoOooO.oOoOoOoO oooooooo, Executor executor) {
        this.f2720oOooOoOooO = (oOooOoOooO.oOoOoOoO) AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooo);
        this.f2721oOooooOooo = (Executor) AbstractC6466oOooOoOooO.m17693O000oO000o(executor);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Constructor m2139oOOoooOOoo(Class cls) {
        try {
            return cls.asSubclass(oOoOoOoO.class).getConstructor(C4863o0ooOo0ooO.class, oOooOoOooO.oOoOoOoO.class, Executor.class);
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException("Downloader constructor missing", e);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static SparseArray m2140oOoOoOoO() {
        SparseArray sparseArray = new SparseArray();
        try {
            sparseArray.put(0, m2139oOOoooOOoo(Class.forName("com.google.android.exoplayer2.source.dash.offline.DashDownloader")));
        } catch (ClassNotFoundException unused) {
        }
        try {
            sparseArray.put(2, m2139oOOoooOOoo(Class.forName("com.google.android.exoplayer2.source.hls.offline.HlsDownloader")));
        } catch (ClassNotFoundException unused2) {
        }
        try {
            sparseArray.put(1, m2139oOOoooOOoo(Class.forName("com.google.android.exoplayer2.source.smoothstreaming.offline.SsDownloader")));
        } catch (ClassNotFoundException unused3) {
        }
        return sparseArray;
    }

    @Override // p100Oo00Oo00.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public oOoOoOoO mo2137oOooOoOooO(DownloadRequest downloadRequest) {
        int iM17641o0Ooo0Oo = AbstractC6462OooOoOooOo.m17641o0Ooo0Oo(downloadRequest.f11285O000oO000o, downloadRequest.f11286O00ooO00oo);
        if (iM17641o0Ooo0Oo == 0 || iM17641o0Ooo0Oo == 1 || iM17641o0Ooo0Oo == 2) {
            return m2141oOooooOooo(downloadRequest, iM17641o0Ooo0Oo);
        }
        if (iM17641o0Ooo0Oo == 4) {
            return new oOOoooOOoo(new C4863o0ooOo0ooO.oOoOoOoO().m9336O0Oo0O0Oo0(downloadRequest.f11285O000oO000o).m9341oOooooOooo(downloadRequest.f11289O0Oo0O0Oo0).m9340oOooOoOooO(), this.f2720oOooOoOooO, this.f2721oOooooOooo);
        }
        throw new IllegalArgumentException("Unsupported type: " + iM17641o0Ooo0Oo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOoOoOoO m2141oOooooOooo(DownloadRequest downloadRequest, int i) {
        Constructor constructor = (Constructor) f2719oOoOoOoO.get(i);
        if (constructor == null) {
            throw new IllegalStateException("Module missing for content type " + i);
        }
        try {
            return (oOoOoOoO) constructor.newInstance(new C4863o0ooOo0ooO.oOoOoOoO().m9336O0Oo0O0Oo0(downloadRequest.f11285O000oO000o).m9333O00ooO00oo(downloadRequest.f11287O0O0oO0O0o).m9341oOooooOooo(downloadRequest.f11289O0Oo0O0Oo0).m9340oOooOoOooO(), this.f2720oOooOoOooO, this.f2721oOooooOooo);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to instantiate downloader for content type " + i, e);
        }
    }
}
