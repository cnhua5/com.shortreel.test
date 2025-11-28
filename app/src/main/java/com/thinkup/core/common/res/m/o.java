package com.thinkup.core.common.res.m;

import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.nn;
import com.thinkup.core.common.res.o0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class o extends com.thinkup.core.common.res.image.m {
    public com.thinkup.core.common.res.m.m m;
    public n mn;
    public List<m> n;
    int n0;
    private final int nm;
    private int nn;
    private final int no;
    final String o;
    private int o00;
    private String o0m;
    private boolean o0n;
    private long o0o;
    private final long oo0;
    private MediaMetadataRetriever oom;
    private Object oon;
    private long ooo;

    public static abstract class m {
        public abstract void o(C0555o c0555o);

        public abstract void o(String str, String str2);

        public abstract boolean o(int i, long j, long j2);
    }

    public static abstract class n {
        public abstract void o();

        public abstract void o(String str, String str2);
    }

    /* renamed from: com.thinkup.core.common.res.m.o$o, reason: collision with other inner class name */
    public class C0555o {
        long m;
        long n;
        long o;
        int o0;

        public C0555o(long j, long j2, long j3, int i) {
            this.o = j;
            this.m = j2;
            this.n = j3;
            this.o0 = i;
        }

        public final long m() {
            return this.m;
        }

        public final long n() {
            return this.n;
        }

        public final long o() {
            return this.o;
        }

        public final int o0() {
            return this.o0;
        }
    }

    public o(String str) {
        super(str);
        this.o = o.class.getSimpleName();
        this.no = 0;
        this.nm = 1;
        this.oo0 = 512000L;
        this.oon = new Object();
        this.n0 = -1;
        this.n = new ArrayList();
        this.m = new com.thinkup.core.common.res.m.m();
        this.o00 = 0;
        this.o0o = 0L;
        this.o0n = false;
        this.ooo = 0L;
        this.nn = 0;
    }

    private int m0() {
        return this.nn;
    }

    private boolean mm() {
        int i = this.o00;
        if (i != 100) {
            return this.nn == 0 && i < 100;
        }
        o(i, this.o0o);
        m(this.o00, this.o0o);
        return false;
    }

    private synchronized void mn() {
        this.n.clear();
    }

    private void mo() {
        String strO = o0.o(o0n.m().on()).o(4);
        if (TextUtils.isEmpty(strO)) {
            m("", "without saveDirectory");
            return;
        }
        File file = new File(strO);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.o0m = o0.o(o0n.m().on()).n(4, nn.o(this.o0));
        File file2 = new File(this.o0m);
        if (file2.exists()) {
            this.o0o = file2.length();
        }
    }

    private void n0() {
        long j;
        MediaMetadataRetriever mediaMetadataRetriever;
        if (this.ooo > 0 && this.oom == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
            this.oom = mediaMetadataRetriever2;
            int i = this.m.o;
            try {
                try {
                    mediaMetadataRetriever2.setDataSource(this.o0m);
                    j = Long.parseLong(this.oom.extractMetadata(9));
                    if (j > 0) {
                        try {
                            int i2 = (int) (((this.ooo + 500) * 100) / j);
                            i = i2 > 100 ? 100 : i2;
                            com.thinkup.core.common.res.m.m mVar = this.m;
                            if (mVar.o < i) {
                                mVar.o = i;
                            }
                        } catch (Throwable unused) {
                            mediaMetadataRetriever = this.oom;
                            mediaMetadataRetriever.release();
                            o(new C0555o(this.ooo, j, System.currentTimeMillis() - jCurrentTimeMillis, i));
                            int i3 = this.m.o;
                        }
                    }
                    mediaMetadataRetriever = this.oom;
                } catch (Throwable unused2) {
                    j = -1;
                }
                mediaMetadataRetriever.release();
            } catch (Throwable unused3) {
            }
            o(new C0555o(this.ooo, j, System.currentTimeMillis() - jCurrentTimeMillis, i));
            int i32 = this.m.o;
        }
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void m() {
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void n() {
        this.nn = 0;
    }

    @Override // com.thinkup.core.common.res.image.m
    public final Map<String, String> o() {
        return null;
    }

    public final void om() {
        mm();
        this.o0n = true;
        if (mm()) {
            mo();
            this.nn = 1;
            o0();
        }
    }

    public final void on() {
        this.o0n = false;
        this.nn = 0;
    }

    public final void oo() {
        mm();
        if (mm()) {
            mo();
            this.nn = 1;
            o0();
        }
    }

    private boolean m(int i) {
        synchronized (this.oon) {
            try {
                if (this.o0n) {
                    return true;
                }
                if (this.mm < 512000) {
                    return true;
                }
                com.thinkup.core.common.res.m.m mVar = this.m;
                int i2 = mVar.n;
                if (i2 == 2 && i >= mVar.o) {
                    return false;
                }
                if (i2 == 1) {
                    return true;
                }
                List<m> list = this.n;
                return list == null || list.size() != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(com.thinkup.core.common.res.m.m mVar) {
        synchronized (this.oon) {
            try {
                int i = mVar.o;
                int i2 = mVar.n;
                long j = mVar.o0;
                com.thinkup.core.common.res.m.m mVar2 = this.m;
                if (mVar2.o < i) {
                    mVar2.o = i;
                }
                if (j > this.ooo) {
                    this.ooo = j;
                }
                if (Build.VERSION.SDK_INT <= 24) {
                    mVar2.n = 1;
                } else if (mVar2.n != 1) {
                    mVar2.n = i2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void o(m mVar) {
        if (!this.n.contains(mVar)) {
            this.n.add(mVar);
        }
    }

    private void m(int i, long j) {
        if (i == 100) {
            com.thinkup.core.common.o.nn.o().o(this.o0, this.o0m, this.mm, j, i, true);
            n nVar = this.mn;
            if (nVar != null) {
                nVar.o();
            }
        }
    }

    private void o(n nVar) {
        this.mn = nVar;
    }

    private synchronized void m(String str, String str2) {
        try {
            this.nn = 0;
            Iterator<m> it = this.n.iterator();
            while (it.hasNext()) {
                it.next().o(str, str2);
            }
            mn();
            n nVar = this.mn;
            if (nVar != null) {
                nVar.o(str, str2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void o(int i) {
        this.nn = i;
    }

    private synchronized void o(int i, long j) {
        try {
            if (this.n0 != i) {
                this.n0 = i;
            }
            com.thinkup.core.common.o.nn.o().o(this.o0, this.o0m, this.mm, j, i, false);
            Iterator<m> it = this.n.iterator();
            boolean z = false;
            if (this.mm > 512000 || i == 100) {
                boolean z2 = false;
                while (it.hasNext()) {
                    if (it.next().o(i, j, this.mm)) {
                        z2 = i != 100;
                        it.remove();
                    }
                }
                z = z2;
            }
            if (z) {
                com.thinkup.core.common.o.nn.o().o(this.o0, this.o0m, this.mm, j, i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:92:0x0120
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:131)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    @Override // com.thinkup.core.common.res.image.m
    public final boolean o(java.io.InputStream r24) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.res.m.o.o(java.io.InputStream):boolean");
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void o(com.thinkup.core.common.ooo.m.o0 o0Var) {
        com.thinkup.core.common.ooo.m.m.o().o(o0Var, 4);
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void o(String str, String str2) {
        m(str, str2);
    }

    private synchronized void o(C0555o c0555o) {
        long j = c0555o.m;
        Iterator<m> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().o(c0555o);
        }
    }
}
