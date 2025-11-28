package com.google.android.exoplayer2.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.android.exoplayer2.offline.oOoOoOoO;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.oOooOoOooO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import p034O0oOO0oO.oOooOoOooO;
import p100Oo00Oo00.C1146oOooOoOooO;
import p100Oo00Oo00.C1147oOooooOooo;
import p100Oo00Oo00.InterfaceC1145O0o0oO0o0o;
import p100Oo00Oo00.O0O0oO0O0o;
import p100Oo00Oo00.O0OOoO0OOo;
import p100Oo00Oo00.O0o00O0o00;
import p109Oo0OOo0O.C1162oOooOoOooO;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.offline.oOoooĚoOoooюĚ */
/* loaded from: classes4.dex */
public final class C4901oOooooOooo {

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static final Requirements f11332O0oo0O0oo0 = new Requirements(1);

    /* renamed from: O000oŠO000o͗Š */
    public final C1162oOooOoOooO.oOoOoOoO f11333O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final CopyOnWriteArraySet f11334O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public int f11335O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public int f11336O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public boolean f11337O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public boolean f11338O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public int f11339O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public int f11340O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public int f11341O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public boolean f11342O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public List f11343O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public C1162oOooOoOooO f11344O0oOoO0oOo;

    /* renamed from: oOOooşoOOooವş */
    public final oOoOoOoO f11345oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Handler f11346oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Context f11347oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final InterfaceC1145O0o0oO0o0o f11348oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.offline.oOoooĚoOoooюĚ$O000oŠO000o͗Š */
    public static class O000oO000o extends Thread implements oOoOoOoO.oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š */
        public final com.google.android.exoplayer2.offline.oOoOoOoO f11349O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final O0OOoO0OOo f11350O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final boolean f11351O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public final int f11352O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public volatile oOoOoOoO f11353O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū */
        public volatile boolean f11354O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public Exception f11355O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public long f11356O0o0OO0o0O;

        /* renamed from: oOOooşoOOooವş */
        public final DownloadRequest f11357oOOoooOOoo;

        public /* synthetic */ O000oO000o(DownloadRequest downloadRequest, com.google.android.exoplayer2.offline.oOoOoOoO oooooooo, O0OOoO0OOo o0OOoO0OOo, boolean z, int i, oOoOoOoO oooooooo2, C4902oOooOoOooO c4902oOooOoOooO) {
            this(downloadRequest, oooooooo, o0OOoO0OOo, z, i, oooooooo2);
        }

        /* renamed from: O00ooťO00ooӂť */
        public static int m9595O00ooO00oo(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }

        /* renamed from: O000oŠO000o͗Š */
        public void m9600O000oO000o(boolean z) {
            if (z) {
                this.f11353O0Oo0O0Oo0 = null;
            }
            if (this.f11354O0OooO0Ooo) {
                return;
            }
            this.f11354O0OooO0Ooo = true;
            this.f11349O000oO000o.cancel();
            interrupt();
        }

        @Override // com.google.android.exoplayer2.offline.oOoOoOoO.oOooOoOooO
        public void onProgress(long j, long j2, float f) {
            this.f11350O00ooO00oo.f2713oOooOoOooO = j2;
            this.f11350O00ooO00oo.f2714oOooooOooo = f;
            if (j != this.f11356O0o0OO0o0O) {
                this.f11356O0o0OO0o0O = j;
                oOoOoOoO oooooooo = this.f11353O0Oo0O0Oo0;
                if (oooooooo != null) {
                    oooooooo.obtainMessage(10, (int) (j >> 32), (int) j, this).sendToTarget();
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, IOException {
            try {
                if (this.f11351O0O0oO0O0o) {
                    this.f11349O000oO000o.remove();
                } else {
                    long j = -1;
                    int i = 0;
                    while (!this.f11354O0OooO0Ooo) {
                        try {
                            this.f11349O000oO000o.mo9552oOooOoOooO(this);
                            break;
                        } catch (IOException e) {
                            if (!this.f11354O0OooO0Ooo) {
                                long j2 = this.f11350O00ooO00oo.f2713oOooOoOooO;
                                if (j2 != j) {
                                    i = 0;
                                    j = j2;
                                }
                                i++;
                                if (i > this.f11352O0OOoO0OOo) {
                                    throw e;
                                }
                                Thread.sleep(m9595O00ooO00oo(i));
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e2) {
                this.f11355O0o00O0o00 = e2;
            }
            oOoOoOoO oooooooo = this.f11353O0Oo0O0Oo0;
            if (oooooooo != null) {
                oooooooo.obtainMessage(9, this).sendToTarget();
            }
        }

        public O000oO000o(DownloadRequest downloadRequest, com.google.android.exoplayer2.offline.oOoOoOoO oooooooo, O0OOoO0OOo o0OOoO0OOo, boolean z, int i, oOoOoOoO oooooooo2) {
            this.f11357oOOoooOOoo = downloadRequest;
            this.f11349O000oO000o = oooooooo;
            this.f11350O00ooO00oo = o0OOoO0OOo;
            this.f11351O0O0oO0O0o = z;
            this.f11352O0OOoO0OOo = i;
            this.f11353O0Oo0O0Oo0 = oooooooo2;
            this.f11356O0o0OO0o0O = -1L;
        }
    }

    /* renamed from: com.google.android.exoplayer2.offline.oOoooĚoOoooюĚ$oOoOŞoOoO๓Ş */
    public static final class oOoOoOoO extends Handler {

        /* renamed from: O000oŠO000o͗Š */
        public final Handler f11358O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final ArrayList f11359O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final HashMap f11360O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public int f11361O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public boolean f11362O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū */
        public int f11363O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public int f11364O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public int f11365O0o0OO0o0O;

        /* renamed from: O0o0oůO0o0oͻů */
        public boolean f11366O0o0oO0o0o;

        /* renamed from: oOOooşoOOooವş */
        public final O0o00O0o00 f11367oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public final InterfaceC1145O0o0oO0o0o f11368oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public boolean f11369oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final HandlerThread f11370oOooooOooo;

        public oOoOoOoO(HandlerThread handlerThread, InterfaceC1145O0o0oO0o0o interfaceC1145O0o0oO0o0o, O0o00O0o00 o0o00O0o00, Handler handler, int i, int i2, boolean z) {
            super(handlerThread.getLooper());
            this.f11370oOooooOooo = handlerThread;
            this.f11368oOoOoOoO = interfaceC1145O0o0oO0o0o;
            this.f11367oOOoooOOoo = o0o00O0o00;
            this.f11358O000oO000o = handler;
            this.f11363O0OooO0Ooo = i;
            this.f11364O0o00O0o00 = i2;
            this.f11362O0Oo0O0Oo0 = z;
            this.f11359O00ooO00oo = new ArrayList();
            this.f11360O0O0oO0O0o = new HashMap();
        }

        /* renamed from: O000oŠO000o͗Š */
        public static C1147oOooooOooo m9601O000oO000o(C1147oOooooOooo c1147oOooooOooo, int i, int i2) {
            return new C1147oOooooOooo(c1147oOooooOooo.f2728oOooOoOooO, i, c1147oOooooOooo.f2727oOoOoOoO, System.currentTimeMillis(), c1147oOooooOooo.f2722O000oO000o, i2, 0, c1147oOooooOooo.f2725O0OOoO0OOo);
        }

        /* renamed from: oOOooşoOOooವş */
        public static int m9602oOOoooOOoo(C1147oOooooOooo c1147oOooooOooo, C1147oOooooOooo c1147oOooooOooo2) {
            return AbstractC6462OooOoOooOo.m17593O0oO0O0oO0(c1147oOooooOooo.f2727oOoOoOoO, c1147oOooooOooo2.f2727oOoOoOoO);
        }

        /* renamed from: O00ooťO00ooӂť */
        public final C1147oOooooOooo m9604O00ooO00oo(String str, boolean z) {
            int iM9605O0O0oO0O0o = m9605O0O0oO0O0o(str);
            if (iM9605O0O0oO0O0o != -1) {
                return (C1147oOooooOooo) this.f11359O00ooO00oo.get(iM9605O0O0oO0O0o);
            }
            if (!z) {
                return null;
            }
            try {
                return this.f11368oOoOoOoO.getDownload(str);
            } catch (IOException e) {
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DownloadManager", "Failed to load download: " + str, e);
                return null;
            }
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final int m9605O0O0oO0O0o(String str) {
            for (int i = 0; i < this.f11359O00ooO00oo.size(); i++) {
                if (((C1147oOooooOooo) this.f11359O00ooO00oo.get(i)).f2728oOooOoOooO.f11291oOOoooOOoo.equals(str)) {
                    return i;
                }
            }
            return -1;
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public final void m9606O0OOoO0OOo(int i) throws IOException {
            this.f11361O0OOoO0OOo = i;
            p100Oo00Oo00.oOoOoOoO downloads = null;
            try {
                try {
                    this.f11368oOoOoOoO.setDownloadingStatesToQueued();
                    downloads = this.f11368oOoOoOoO.getDownloads(0, 1, 2, 5, 7);
                    while (downloads.moveToNext()) {
                        this.f11359O00ooO00oo.add(downloads.getDownload());
                    }
                } catch (IOException e) {
                    AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DownloadManager", "Failed to load index.", e);
                    this.f11359O00ooO00oo.clear();
                }
                this.f11358O000oO000o.obtainMessage(0, new ArrayList(this.f11359O00ooO00oo)).sendToTarget();
                m9627OoO0OoO0();
            } finally {
                AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(downloads);
            }
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public final void m9607O0Oo0O0Oo0(O000oO000o o000oO000o, long j) {
            C1147oOooooOooo c1147oOooooOooo = (C1147oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(m9604O00ooO00oo(o000oO000o.f11357oOOoooOOoo.f11291oOOoooOOoo, false));
            if (j == c1147oOooooOooo.f2722O000oO000o || j == -1) {
                return;
            }
            m9611O0o0oO0o0o(new C1147oOooooOooo(c1147oOooooOooo.f2728oOooOoOooO, c1147oOooooOooo.f2729oOooooOooo, c1147oOooooOooo.f2727oOoOoOoO, System.currentTimeMillis(), j, c1147oOooooOooo.f2723O00ooO00oo, c1147oOooooOooo.f2724O0O0oO0O0o, c1147oOooooOooo.f2725O0OOoO0OOo));
        }

        /* renamed from: O0OooūO0Oooېū */
        public final void m9608O0OooO0Ooo(C1147oOooooOooo c1147oOooooOooo, Exception exc) {
            C1147oOooooOooo c1147oOooooOooo2 = new C1147oOooooOooo(c1147oOooooOooo.f2728oOooOoOooO, exc == null ? 3 : 4, c1147oOooooOooo.f2727oOoOoOoO, System.currentTimeMillis(), c1147oOooooOooo.f2722O000oO000o, c1147oOooooOooo.f2723O00ooO00oo, exc == null ? 0 : 1, c1147oOooooOooo.f2725O0OOoO0OOo);
            this.f11359O00ooO00oo.remove(m9605O0O0oO0O0o(c1147oOooooOooo2.f2728oOooOoOooO.f11291oOOoooOOoo));
            try {
                this.f11368oOoOoOoO.mo2138oOooOoOooO(c1147oOooooOooo2);
            } catch (IOException e) {
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DownloadManager", "Failed to update index.", e);
            }
            this.f11358O000oO000o.obtainMessage(2, new C0272oOooooOooo(c1147oOooooOooo2, false, new ArrayList(this.f11359O00ooO00oo), exc)).sendToTarget();
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public final void m9609O0o00O0o00(C1147oOooooOooo c1147oOooooOooo) {
            if (c1147oOooooOooo.f2729oOooooOooo == 7) {
                int i = c1147oOooooOooo.f2723O00ooO00oo;
                m9612O0oO0O0oO0(c1147oOooooOooo, i == 0 ? 0 : 1, i);
                m9627OoO0OoO0();
            } else {
                this.f11359O00ooO00oo.remove(m9605O0O0oO0O0o(c1147oOooooOooo.f2728oOooOoOooO.f11291oOOoooOOoo));
                try {
                    this.f11368oOoOoOoO.removeDownload(c1147oOooooOooo.f2728oOooOoOooO.f11291oOOoooOOoo);
                } catch (IOException unused) {
                    AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("DownloadManager", "Failed to remove from database");
                }
                this.f11358O000oO000o.obtainMessage(2, new C0272oOooooOooo(c1147oOooooOooo, true, new ArrayList(this.f11359O00ooO00oo), null)).sendToTarget();
            }
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public final void m9610O0o0OO0o0O(O000oO000o o000oO000o) {
            String str = o000oO000o.f11357oOOoooOOoo.f11291oOOoooOOoo;
            this.f11360O0O0oO0O0o.remove(str);
            boolean z = o000oO000o.f11351O0O0oO0O0o;
            if (z) {
                this.f11366O0o0oO0o0o = false;
            } else {
                int i = this.f11365O0o0OO0o0O - 1;
                this.f11365O0o0OO0o0O = i;
                if (i == 0) {
                    removeMessages(11);
                }
            }
            if (o000oO000o.f11354O0OooO0Ooo) {
                m9627OoO0OoO0();
                return;
            }
            Exception exc = o000oO000o.f11355O0o00O0o00;
            if (exc != null) {
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DownloadManager", "Task failed: " + o000oO000o.f11357oOOoooOOoo + ", " + z, exc);
            }
            C1147oOooooOooo c1147oOooooOooo = (C1147oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(m9604O00ooO00oo(str, false));
            int i2 = c1147oOooooOooo.f2729oOooooOooo;
            if (i2 == 2) {
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!z);
                m9608O0OooO0Ooo(c1147oOooooOooo, exc);
            } else {
                if (i2 != 5 && i2 != 7) {
                    throw new IllegalStateException();
                }
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(z);
                m9609O0o00O0o00(c1147oOooooOooo);
            }
            m9627OoO0OoO0();
        }

        /* renamed from: O0o0oůO0o0oͻů */
        public final C1147oOooooOooo m9611O0o0oO0o0o(C1147oOooooOooo c1147oOooooOooo) {
            int i = c1147oOooooOooo.f2729oOooooOooo;
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o((i == 3 || i == 4) ? false : true);
            int iM9605O0O0oO0O0o = m9605O0O0oO0O0o(c1147oOooooOooo.f2728oOooOoOooO.f11291oOOoooOOoo);
            if (iM9605O0O0oO0O0o == -1) {
                this.f11359O00ooO00oo.add(c1147oOooooOooo);
                Collections.sort(this.f11359O00ooO00oo, new O0O0oO0O0o());
            } else {
                boolean z = c1147oOooooOooo.f2727oOoOoOoO != ((C1147oOooooOooo) this.f11359O00ooO00oo.get(iM9605O0O0oO0O0o)).f2727oOoOoOoO;
                this.f11359O00ooO00oo.set(iM9605O0O0oO0O0o, c1147oOooooOooo);
                if (z) {
                    Collections.sort(this.f11359O00ooO00oo, new O0O0oO0O0o());
                }
            }
            try {
                this.f11368oOoOoOoO.mo2138oOooOoOooO(c1147oOooooOooo);
            } catch (IOException e) {
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DownloadManager", "Failed to update index.", e);
            }
            this.f11358O000oO000o.obtainMessage(2, new C0272oOooooOooo(c1147oOooooOooo, false, new ArrayList(this.f11359O00ooO00oo), null)).sendToTarget();
            return c1147oOooooOooo;
        }

        /* renamed from: O0oO0űO0oO0ƙű */
        public final C1147oOooooOooo m9612O0oO0O0oO0(C1147oOooooOooo c1147oOooooOooo, int i, int i2) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o((i == 3 || i == 4) ? false : true);
            return m9611O0o0oO0o0o(m9601O000oO000o(c1147oOooooOooo, i, i2));
        }

        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public final void m9613O0oOOO0oOO() {
            Iterator it = this.f11360O0O0oO0O0o.values().iterator();
            while (it.hasNext()) {
                ((O000oO000o) it.next()).m9600O000oO000o(true);
            }
            try {
                this.f11368oOoOoOoO.setDownloadingStatesToQueued();
            } catch (IOException e) {
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DownloadManager", "Failed to update index.", e);
            }
            this.f11359O00ooO00oo.clear();
            this.f11370oOooooOooo.quit();
            synchronized (this) {
                this.f11369oOooOoOooO = true;
                notifyAll();
            }
        }

        /* renamed from: O0oOoųO0oOoৈų */
        public final void m9614O0oOoO0oOo() {
            ArrayList arrayList = new ArrayList();
            try {
                p100Oo00Oo00.oOoOoOoO downloads = this.f11368oOoOoOoO.getDownloads(3, 4);
                while (downloads.moveToNext()) {
                    try {
                        arrayList.add(downloads.getDownload());
                    } finally {
                    }
                }
                downloads.close();
            } catch (IOException unused) {
                AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("DownloadManager", "Failed to load downloads.");
            }
            for (int i = 0; i < this.f11359O00ooO00oo.size(); i++) {
                ArrayList arrayList2 = this.f11359O00ooO00oo;
                arrayList2.set(i, m9601O000oO000o((C1147oOooooOooo) arrayList2.get(i), 5, 0));
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.f11359O00ooO00oo.add(m9601O000oO000o((C1147oOooooOooo) arrayList.get(i2), 5, 0));
            }
            Collections.sort(this.f11359O00ooO00oo, new O0O0oO0O0o());
            try {
                this.f11368oOoOoOoO.setStatesToRemoving();
            } catch (IOException e) {
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DownloadManager", "Failed to update index.", e);
            }
            ArrayList arrayList3 = new ArrayList(this.f11359O00ooO00oo);
            for (int i3 = 0; i3 < this.f11359O00ooO00oo.size(); i3++) {
                this.f11358O000oO000o.obtainMessage(2, new C0272oOooooOooo((C1147oOooooOooo) this.f11359O00ooO00oo.get(i3), false, arrayList3, null)).sendToTarget();
            }
            m9627OoO0OoO0();
        }

        /* renamed from: O0oo0ŴO0oo0ဉŴ */
        public final void m9615O0oo0O0oo0(String str) {
            C1147oOooooOooo c1147oOooooOoooM9604O00ooO00oo = m9604O00ooO00oo(str, true);
            if (c1147oOooooOoooM9604O00ooO00oo != null) {
                m9612O0oO0O0oO0(c1147oOooooOoooM9604O00ooO00oo, 5, 0);
                m9627OoO0OoO0();
            } else {
                AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("DownloadManager", "Failed to remove nonexistent download: " + str);
            }
        }

        /* renamed from: O0oooŷO0oooـŷ */
        public final void m9616O0oooO0ooo(int i) {
            this.f11363O0OooO0Ooo = i;
            m9627OoO0OoO0();
        }

        /* renamed from: O0ooŵO0ooॷŵ */
        public final void m9617O0ooO0oo(boolean z) {
            this.f11362O0Oo0O0Oo0 = z;
            m9627OoO0OoO0();
        }

        /* renamed from: OOOoźOOOoօź */
        public final void m9618OOOoOOOo(int i) {
            this.f11364O0o00O0o00 = i;
        }

        /* renamed from: OOo0ŻOOo0૭Ż */
        public final void m9619OOo0OOo0(int i) {
            this.f11361O0OOoO0OOo = i;
            m9627OoO0OoO0();
        }

        /* renamed from: OOoOŽOOoOࣗŽ */
        public final void m9620OOoOOOoO(C1147oOooooOooo c1147oOooooOooo, int i) {
            if (i == 0) {
                if (c1147oOooooOooo.f2729oOooooOooo == 1) {
                    m9612O0oO0O0oO0(c1147oOooooOooo, 0, 0);
                }
            } else if (i != c1147oOooooOooo.f2723O00ooO00oo) {
                int i2 = c1147oOooooOooo.f2729oOooooOooo;
                if (i2 == 0 || i2 == 2) {
                    i2 = 1;
                }
                m9611O0o0oO0o0o(new C1147oOooooOooo(c1147oOooooOooo.f2728oOooOoOooO, i2, c1147oOooooOooo.f2727oOoOoOoO, System.currentTimeMillis(), c1147oOooooOooo.f2722O000oO000o, i, 0, c1147oOooooOooo.f2725O0OOoO0OOo));
            }
        }

        /* renamed from: Oo00oƀOo00oરƀ */
        public final void m9621Oo00oOo00o(String str, int i) {
            if (str == null) {
                for (int i2 = 0; i2 < this.f11359O00ooO00oo.size(); i2++) {
                    m9620OOoOOOoO((C1147oOooooOooo) this.f11359O00ooO00oo.get(i2), i);
                }
                try {
                    this.f11368oOoOoOoO.setStopReason(i);
                } catch (IOException e) {
                    AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DownloadManager", "Failed to set manual stop reason", e);
                }
            } else {
                C1147oOooooOooo c1147oOooooOoooM9604O00ooO00oo = m9604O00ooO00oo(str, false);
                if (c1147oOooooOoooM9604O00ooO00oo != null) {
                    m9620OOoOOOoO(c1147oOooooOoooM9604O00ooO00oo, i);
                } else {
                    try {
                        this.f11368oOoOoOoO.setStopReason(str, i);
                    } catch (IOException e2) {
                        AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DownloadManager", "Failed to set manual stop reason: " + str, e2);
                    }
                }
            }
            m9627OoO0OoO0();
        }

        /* renamed from: Oo0OOƂOo0OOஐƂ */
        public final void m9622Oo0OOOo0OO(O000oO000o o000oO000o, C1147oOooooOooo c1147oOooooOooo, int i) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!o000oO000o.f11351O0O0oO0O0o);
            if (!m9628oOoOoOoO() || i >= this.f11363O0OooO0Ooo) {
                m9612O0oO0O0oO0(c1147oOooooOooo, 0, 0);
                o000oO000o.m9600O000oO000o(false);
            }
        }

        /* renamed from: Oo0OoƃOo0Oo෦ƃ */
        public final O000oO000o m9623Oo0OoOo0Oo(O000oO000o o000oO000o, C1147oOooooOooo c1147oOooooOooo) {
            if (o000oO000o != null) {
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!o000oO000o.f11351O0O0oO0O0o);
                o000oO000o.m9600O000oO000o(false);
                return o000oO000o;
            }
            if (!m9628oOoOoOoO() || this.f11365O0o0OO0o0O >= this.f11363O0OooO0Ooo) {
                return null;
            }
            C1147oOooooOooo c1147oOooooOoooM9612O0oO0O0oO0 = m9612O0oO0O0oO0(c1147oOooooOooo, 2, 0);
            O000oO000o o000oO000o2 = new O000oO000o(c1147oOooooOoooM9612O0oO0O0oO0.f2728oOooOoOooO, this.f11367oOOoooOOoo.mo2137oOooOoOooO(c1147oOooooOoooM9612O0oO0O0oO0.f2728oOooOoOooO), c1147oOooooOoooM9612O0oO0O0oO0.f2725O0OOoO0OOo, false, this.f11364O0o00O0o00, this);
            this.f11360O0O0oO0O0o.put(c1147oOooooOoooM9612O0oO0O0oO0.f2728oOooOoOooO.f11291oOOoooOOoo, o000oO000o2);
            int i = this.f11365O0o0OO0o0O;
            this.f11365O0o0OO0o0O = i + 1;
            if (i == 0) {
                sendEmptyMessageDelayed(11, 5000L);
            }
            o000oO000o2.start();
            return o000oO000o2;
        }

        /* renamed from: Oo0o0ƄOo0o0కƄ */
        public final void m9624Oo0o0Oo0o0(O000oO000o o000oO000o, C1147oOooooOooo c1147oOooooOooo) {
            if (o000oO000o != null) {
                if (o000oO000o.f11351O0O0oO0O0o) {
                    return;
                }
                o000oO000o.m9600O000oO000o(false);
            } else {
                if (this.f11366O0o0oO0o0o) {
                    return;
                }
                O000oO000o o000oO000o2 = new O000oO000o(c1147oOooooOooo.f2728oOooOoOooO, this.f11367oOOoooOOoo.mo2137oOooOoOooO(c1147oOooooOooo.f2728oOooOoOooO), c1147oOooooOooo.f2725O0OOoO0OOo, true, this.f11364O0o00O0o00, this);
                this.f11360O0O0oO0O0o.put(c1147oOooooOooo.f2728oOooOoOooO.f11291oOOoooOOoo, o000oO000o2);
                this.f11366O0o0oO0o0o = true;
                o000oO000o2.start();
            }
        }

        /* renamed from: Oo0oOƆOo0oOࡂƆ */
        public final void m9625Oo0oOOo0oO(O000oO000o o000oO000o) {
            if (o000oO000o != null) {
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!o000oO000o.f11351O0O0oO0O0o);
                o000oO000o.m9600O000oO000o(false);
            }
        }

        /* renamed from: OoO0oƋOoO0oǯƋ */
        public final void m9626OoO0oOoO0o() {
            for (int i = 0; i < this.f11359O00ooO00oo.size(); i++) {
                C1147oOooooOooo c1147oOooooOooo = (C1147oOooooOooo) this.f11359O00ooO00oo.get(i);
                if (c1147oOooooOooo.f2729oOooooOooo == 2) {
                    try {
                        this.f11368oOoOoOoO.mo2138oOooOoOooO(c1147oOooooOooo);
                    } catch (IOException e) {
                        AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DownloadManager", "Failed to update index.", e);
                    }
                }
            }
            sendEmptyMessageDelayed(11, 5000L);
        }

        /* renamed from: OoO0ƊOoO0јƊ */
        public final void m9627OoO0OoO0() {
            int i = 0;
            for (int i2 = 0; i2 < this.f11359O00ooO00oo.size(); i2++) {
                C1147oOooooOooo c1147oOooooOooo = (C1147oOooooOooo) this.f11359O00ooO00oo.get(i2);
                O000oO000o o000oO000oM9623Oo0OoOo0Oo = (O000oO000o) this.f11360O0O0oO0O0o.get(c1147oOooooOooo.f2728oOooOoOooO.f11291oOOoooOOoo);
                int i3 = c1147oOooooOooo.f2729oOooooOooo;
                if (i3 == 0) {
                    o000oO000oM9623Oo0OoOo0Oo = m9623Oo0OoOo0Oo(o000oO000oM9623Oo0OoOo0Oo, c1147oOooooOooo);
                } else if (i3 == 1) {
                    m9625Oo0oOOo0oO(o000oO000oM9623Oo0OoOo0Oo);
                } else if (i3 == 2) {
                    AbstractC6466oOooOoOooO.m17693O000oO000o(o000oO000oM9623Oo0OoOo0Oo);
                    m9622Oo0OOOo0OO(o000oO000oM9623Oo0OoOo0Oo, c1147oOooooOooo, i);
                } else {
                    if (i3 != 5 && i3 != 7) {
                        throw new IllegalStateException();
                    }
                    m9624Oo0o0Oo0o0(o000oO000oM9623Oo0OoOo0Oo, c1147oOooooOooo);
                }
                if (o000oO000oM9623Oo0OoOo0Oo != null && !o000oO000oM9623Oo0OoOo0Oo.f11351O0O0oO0O0o) {
                    i++;
                }
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws IOException {
            int i = 0;
            switch (message.what) {
                case 0:
                    m9606O0OOoO0OOo(message.arg1);
                    i = 1;
                    this.f11358O000oO000o.obtainMessage(1, i, this.f11360O0O0oO0O0o.size()).sendToTarget();
                    return;
                case 1:
                    m9617O0ooO0oo(message.arg1 != 0);
                    i = 1;
                    this.f11358O000oO000o.obtainMessage(1, i, this.f11360O0O0oO0O0o.size()).sendToTarget();
                    return;
                case 2:
                    m9619OOo0OOo0(message.arg1);
                    i = 1;
                    this.f11358O000oO000o.obtainMessage(1, i, this.f11360O0O0oO0O0o.size()).sendToTarget();
                    return;
                case 3:
                    m9621Oo00oOo00o((String) message.obj, message.arg1);
                    i = 1;
                    this.f11358O000oO000o.obtainMessage(1, i, this.f11360O0O0oO0O0o.size()).sendToTarget();
                    return;
                case 4:
                    m9616O0oooO0ooo(message.arg1);
                    i = 1;
                    this.f11358O000oO000o.obtainMessage(1, i, this.f11360O0O0oO0O0o.size()).sendToTarget();
                    return;
                case 5:
                    m9618OOOoOOOo(message.arg1);
                    i = 1;
                    this.f11358O000oO000o.obtainMessage(1, i, this.f11360O0O0oO0O0o.size()).sendToTarget();
                    return;
                case 6:
                    m9629oOooooOooo((DownloadRequest) message.obj, message.arg1);
                    i = 1;
                    this.f11358O000oO000o.obtainMessage(1, i, this.f11360O0O0oO0O0o.size()).sendToTarget();
                    return;
                case 7:
                    m9615O0oo0O0oo0((String) message.obj);
                    i = 1;
                    this.f11358O000oO000o.obtainMessage(1, i, this.f11360O0O0oO0O0o.size()).sendToTarget();
                    return;
                case 8:
                    m9614O0oOoO0oOo();
                    i = 1;
                    this.f11358O000oO000o.obtainMessage(1, i, this.f11360O0O0oO0O0o.size()).sendToTarget();
                    return;
                case 9:
                    m9610O0o0OO0o0O((O000oO000o) message.obj);
                    this.f11358O000oO000o.obtainMessage(1, i, this.f11360O0O0oO0O0o.size()).sendToTarget();
                    return;
                case 10:
                    m9607O0Oo0O0Oo0((O000oO000o) message.obj, AbstractC6462OooOoOooOo.m17666oOOOooOOOo(message.arg1, message.arg2));
                    return;
                case 11:
                    m9626OoO0oOoO0o();
                    return;
                case 12:
                    m9613O0oOOO0oOO();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public final boolean m9628oOoOoOoO() {
            return !this.f11362O0Oo0O0Oo0 && this.f11361O0OOoO0OOo == 0;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public final void m9629oOooooOooo(DownloadRequest downloadRequest, int i) {
            C1147oOooooOooo c1147oOooooOoooM9604O00ooO00oo = m9604O00ooO00oo(downloadRequest.f11291oOOoooOOoo, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c1147oOooooOoooM9604O00ooO00oo != null) {
                m9611O0o0oO0o0o(C4901oOooooOooo.m9567O0oO0O0oO0(c1147oOooooOoooM9604O00ooO00oo, downloadRequest, i, jCurrentTimeMillis));
            } else {
                m9611O0o0oO0o0o(new C1147oOooooOooo(downloadRequest, i == 0 ? 0 : 1, jCurrentTimeMillis, jCurrentTimeMillis, -1L, i, 0));
            }
            m9627OoO0OoO0();
        }
    }

    /* renamed from: com.google.android.exoplayer2.offline.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ */
    public static final class C0272oOooooOooo {

        /* renamed from: oOOooşoOOooವş */
        public final Exception f11371oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public final List f11372oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final C1147oOooooOooo f11373oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final boolean f11374oOooooOooo;

        public C0272oOooooOooo(C1147oOooooOooo c1147oOooooOooo, boolean z, List list, Exception exc) {
            this.f11373oOooOoOooO = c1147oOooooOooo;
            this.f11374oOooooOooo = z;
            this.f11372oOoOoOoO = list;
            this.f11371oOOoooOOoo = exc;
        }
    }

    public C4901oOooooOooo(Context context, oOooOoOooO oooooooooo, Cache cache, InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO interfaceC0276oOooOoOooO, Executor executor) {
        this(context, new C4900oOooOoOooO(oooooooooo), new C1146oOooOoOooO(new oOooOoOooO.oOoOoOoO().m10097O000oO000o(cache).m10099O0O0oO0O0o(interfaceC0276oOooOoOooO), executor));
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static C1147oOooooOooo m9567O0oO0O0oO0(C1147oOooooOooo c1147oOooooOooo, DownloadRequest downloadRequest, int i, long j) {
        int i2 = c1147oOooooOooo.f2729oOooooOooo;
        long j2 = (i2 == 5 || c1147oOooooOooo.m2142oOoOoOoO()) ? j : c1147oOooooOooo.f2727oOoOoOoO;
        int i3 = 7;
        if (i2 != 5 && i2 != 7) {
            i3 = i != 0 ? 1 : 0;
        }
        return new C1147oOooooOooo(c1147oOooooOooo.f2728oOooOoOooO.m9513oOooOoOooO(downloadRequest), i3, j2, j, -1L, i, 0);
    }

    /* renamed from: O000oŠO000o͗Š */
    public List m9570O000oO000o() {
        return this.f11343O0oOOO0oOO;
    }

    /* renamed from: O00ooťO00ooӂť */
    public p100Oo00Oo00.oOOoooOOoo m9571O00ooO00oo() {
        return this.f11348oOooooOooo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public boolean m9572O0O0oO0O0o() {
        return this.f11338O0OooO0Ooo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public int m9573O0OOoO0OOo() {
        return this.f11341O0o0oO0o0o;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public Requirements m9574O0Oo0O0Oo0() {
        return this.f11344O0oOoO0oOo.m2282O00ooO00oo();
    }

    /* renamed from: O0OooūO0Oooېū */
    public final boolean m9575O0OooO0Ooo(Message message) {
        int i = message.what;
        if (i == 0) {
            m9581O0oo0O0oo0((List) message.obj);
        } else if (i == 1) {
            m9583O0ooO0oo(message.arg1, message.arg2);
        } else {
            if (i != 2) {
                throw new IllegalStateException();
            }
            m9580O0oOoO0oOo((C0272oOooooOooo) message.obj);
        }
        return true;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public boolean m9576O0o00O0o00() {
        return this.f11336O0OOoO0OOo == 0 && this.f11335O0O0oO0O0o == 0;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public boolean m9577O0o0OO0o0O() {
        return this.f11337O0Oo0O0Oo0;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public boolean m9578O0o0oO0o0o() {
        return this.f11342O0oO0O0oO0;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final void m9579O0oOOO0oOO() {
        Iterator it = this.f11334O00ooO00oo.iterator();
        while (it.hasNext()) {
            ((oOOoooOOoo) it.next()).onWaitingForRequirementsChanged(this, this.f11342O0oO0O0oO0);
        }
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public final void m9580O0oOoO0oOo(C0272oOooooOooo c0272oOooooOooo) {
        this.f11343O0oOOO0oOO = Collections.unmodifiableList(c0272oOooooOooo.f11372oOoOoOoO);
        C1147oOooooOooo c1147oOooooOooo = c0272oOooooOooo.f11373oOooOoOooO;
        boolean zM9592OoO0OoO0 = m9592OoO0OoO0();
        if (c0272oOooooOooo.f11374oOooooOooo) {
            Iterator it = this.f11334O00ooO00oo.iterator();
            while (it.hasNext()) {
                ((oOOoooOOoo) it.next()).onDownloadRemoved(this, c1147oOooooOooo);
            }
        } else {
            Iterator it2 = this.f11334O00ooO00oo.iterator();
            while (it2.hasNext()) {
                ((oOOoooOOoo) it2.next()).onDownloadChanged(this, c1147oOooooOooo, c0272oOooooOooo.f11371oOOoooOOoo);
            }
        }
        if (zM9592OoO0OoO0) {
            m9579O0oOOO0oOO();
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final void m9581O0oo0O0oo0(List list) {
        this.f11337O0Oo0O0Oo0 = true;
        this.f11343O0oOOO0oOO = Collections.unmodifiableList(list);
        boolean zM9592OoO0OoO0 = m9592OoO0OoO0();
        Iterator it = this.f11334O00ooO00oo.iterator();
        while (it.hasNext()) {
            ((oOOoooOOoo) it.next()).onInitialized(this);
        }
        if (zM9592OoO0OoO0) {
            m9579O0oOOO0oOO();
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public final void m9582O0oooO0ooo(C1162oOooOoOooO c1162oOooOoOooO, int i) {
        Requirements requirementsM2282O00ooO00oo = c1162oOooOoOooO.m2282O00ooO00oo();
        if (this.f11341O0o0oO0o0o != i) {
            this.f11341O0o0oO0o0o = i;
            this.f11335O0O0oO0O0o++;
            this.f11345oOOoooOOoo.obtainMessage(2, i, 0).sendToTarget();
        }
        boolean zM9592OoO0OoO0 = m9592OoO0OoO0();
        Iterator it = this.f11334O00ooO00oo.iterator();
        while (it.hasNext()) {
            ((oOOoooOOoo) it.next()).onRequirementsStateChanged(this, requirementsM2282O00ooO00oo, i);
        }
        if (zM9592OoO0OoO0) {
            m9579O0oOOO0oOO();
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public final void m9583O0ooO0oo(int i, int i2) {
        this.f11335O0O0oO0O0o -= i;
        this.f11336O0OOoO0OOo = i2;
        if (m9576O0o00O0o00()) {
            Iterator it = this.f11334O00ooO00oo.iterator();
            while (it.hasNext()) {
                ((oOOoooOOoo) it.next()).onIdle(this);
            }
        }
    }

    /* renamed from: OOOoźOOOoօź */
    public void m9584OOOoOOOo() {
        m9588Oo0OOOo0OO(true);
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public void m9585OOo0OOo0() {
        this.f11335O0O0oO0O0o++;
        this.f11345oOOoooOOoo.obtainMessage(8).sendToTarget();
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public void m9586OOoOOOoO(String str) {
        this.f11335O0O0oO0O0o++;
        this.f11345oOOoooOOoo.obtainMessage(7, str).sendToTarget();
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public void m9587Oo00oOo00o() {
        m9588Oo0OOOo0OO(false);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public final void m9588Oo0OOOo0OO(boolean z) {
        if (this.f11338O0OooO0Ooo == z) {
            return;
        }
        this.f11338O0OooO0Ooo = z;
        this.f11335O0O0oO0O0o++;
        this.f11345oOOoooOOoo.obtainMessage(1, z ? 1 : 0, 0).sendToTarget();
        boolean zM9592OoO0OoO0 = m9592OoO0OoO0();
        Iterator it = this.f11334O00ooO00oo.iterator();
        while (it.hasNext()) {
            ((oOOoooOOoo) it.next()).onDownloadsPausedChanged(this, z);
        }
        if (zM9592OoO0OoO0) {
            m9579O0oOOO0oOO();
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public void m9589Oo0OoOo0Oo(int i) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i > 0);
        if (this.f11339O0o00O0o00 == i) {
            return;
        }
        this.f11339O0o00O0o00 = i;
        this.f11335O0O0oO0O0o++;
        this.f11345oOOoooOOoo.obtainMessage(4, i, 0).sendToTarget();
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public void m9590Oo0o0Oo0o0(Requirements requirements) {
        if (requirements.equals(this.f11344O0oOoO0oOo.m2282O00ooO00oo())) {
            return;
        }
        this.f11344O0oOoO0oOo.m2286O0OooO0Ooo();
        C1162oOooOoOooO c1162oOooOoOooO = new C1162oOooOoOooO(this.f11347oOooOoOooO, this.f11333O000oO000o, requirements);
        this.f11344O0oOoO0oOo = c1162oOooOoOooO;
        m9582O0oooO0ooo(this.f11344O0oOoO0oOo, c1162oOooOoOooO.m2285O0Oo0O0Oo0());
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public void m9591Oo0oOOo0oO(String str, int i) {
        this.f11335O0O0oO0O0o++;
        this.f11345oOOoooOOoo.obtainMessage(3, i, 0, str).sendToTarget();
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public final boolean m9592OoO0OoO0() {
        boolean z;
        if (this.f11338O0OooO0Ooo || this.f11341O0o0oO0o0o == 0) {
            z = false;
        } else {
            for (int i = 0; i < this.f11343O0oOOO0oOO.size(); i++) {
                if (((C1147oOooooOooo) this.f11343O0oOOO0oOO.get(i)).f2729oOooooOooo == 0) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        boolean z2 = this.f11342O0oO0O0oO0 != z;
        this.f11342O0oO0O0oO0 = z;
        return z2;
    }

    /* renamed from: oOOooşoOOooವş */
    public void m9593oOOoooOOoo(oOOoooOOoo oooooooooo) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooooo);
        this.f11334O00ooO00oo.add(oooooooooo);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public void m9594oOoOoOoO(DownloadRequest downloadRequest, int i) {
        this.f11335O0O0oO0O0o++;
        this.f11345oOOoooOOoo.obtainMessage(6, i, 0, downloadRequest).sendToTarget();
    }

    public C4901oOooooOooo(Context context, InterfaceC1145O0o0oO0o0o interfaceC1145O0o0oO0o0o, O0o00O0o00 o0o00O0o00) {
        this.f11347oOooOoOooO = context.getApplicationContext();
        this.f11348oOooooOooo = interfaceC1145O0o0oO0o0o;
        this.f11339O0o00O0o00 = 3;
        this.f11340O0o0OO0o0O = 5;
        this.f11338O0OooO0Ooo = true;
        this.f11343O0oOOO0oOO = Collections.EMPTY_LIST;
        this.f11334O00ooO00oo = new CopyOnWriteArraySet();
        Handler handlerM17603Oo0OOOo0OO = AbstractC6462OooOoOooOo.m17603Oo0OOOo0OO(new Handler.Callback() { // from class: Oo00ɆOo00θɆ.O000oŠO000o͗Š
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f2711oOOoooOOoo.m9575O0OooO0Ooo(message);
            }
        });
        this.f11346oOoOoOoO = handlerM17603Oo0OOOo0OO;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadManager");
        handlerThread.start();
        oOoOoOoO oooooooo = new oOoOoOoO(handlerThread, interfaceC1145O0o0oO0o0o, o0o00O0o00, handlerM17603Oo0OOOo0OO, this.f11339O0o00O0o00, this.f11340O0o0OO0o0O, this.f11338O0OooO0Ooo);
        this.f11345oOOoooOOoo = oooooooo;
        C1162oOooOoOooO.oOoOoOoO oooooooo2 = new C1162oOooOoOooO.oOoOoOoO() { // from class: Oo00ɆOo00θɆ.O00ooťO00ooӂť
            @Override // p109Oo0OOo0O.C1162oOooOoOooO.oOoOoOoO
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final void mo2136oOooOoOooO(C1162oOooOoOooO c1162oOooOoOooO, int i) {
                this.f2712oOooOoOooO.m9582O0oooO0ooo(c1162oOooOoOooO, i);
            }
        };
        this.f11333O000oO000o = oooooooo2;
        C1162oOooOoOooO c1162oOooOoOooO = new C1162oOooOoOooO(context, oooooooo2, f11332O0oo0O0oo0);
        this.f11344O0oOoO0oOo = c1162oOooOoOooO;
        int iM2285O0Oo0O0Oo0 = c1162oOooOoOooO.m2285O0Oo0O0Oo0();
        this.f11341O0o0oO0o0o = iM2285O0Oo0O0Oo0;
        this.f11335O0O0oO0O0o = 1;
        oooooooo.obtainMessage(0, iM2285O0Oo0O0Oo0, 0).sendToTarget();
    }

    /* renamed from: com.google.android.exoplayer2.offline.oOoooĚoOoooюĚ$oOOooşoOOooವş */
    public interface oOOoooOOoo {
        void onDownloadChanged(C4901oOooooOooo c4901oOooooOooo, C1147oOooooOooo c1147oOooooOooo, Exception exc);

        default void onDownloadsPausedChanged(C4901oOooooOooo c4901oOooooOooo, boolean z) {
        }

        default void onIdle(C4901oOooooOooo c4901oOooooOooo) {
        }

        default void onInitialized(C4901oOooooOooo c4901oOooooOooo) {
        }

        default void onRequirementsStateChanged(C4901oOooooOooo c4901oOooooOooo, Requirements requirements, int i) {
        }

        default void onWaitingForRequirementsChanged(C4901oOooooOooo c4901oOooooOooo, boolean z) {
        }

        default void onDownloadRemoved(C4901oOooooOooo c4901oOooooOooo, C1147oOooooOooo c1147oOooooOooo) {
        }
    }
}
