package sg.bigo.ads.common.h.b;

import android.content.Context;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.download.core.IDownloadTask;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;

/* loaded from: classes8.dex */
public final class d implements Runnable {
    private final a a;
    private InputStream b;
    private final File c;
    private final Context d;

    public d(Context context, a aVar) {
        this.d = context;
        this.a = aVar;
        sg.bigo.ads.common.h.a aVar2 = aVar.b;
        this.c = new File(aVar2.c, sg.bigo.ads.common.utils.f.c(aVar2.d));
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0079, code lost:
    
        if (r14 <= 0) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0083, code lost:
    
        if (r20.c.length() != r14) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0089, code lost:
    
        if (r20.a.e != r11) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x008b, code lost:
    
        r0 = r20.c;
        r10 = r20.a.b;
        r0.renameTo(new java.io.File(r10.c, r10.d));
        r20.a.e = sg.bigo.ads.common.h.b.h.f;
        r9 = true;
        sg.bigo.ads.common.h.b.f.a().a(r20.a.a);
        a("download is over.");
     */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.h.b.d.a():void");
    }

    private void b(String str) {
        sg.bigo.ads.common.t.a.a(0, IDownloadTask.TAG, str + " , " + this.a.a + " has a error ! " + this.a.toString());
        a aVar = this.a;
        aVar.f = str;
        aVar.e = h.g;
        f.a().a(this.a.a);
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        while (true) {
            sg.bigo.ads.common.u.b.a aVar = new sg.bigo.ads.common.u.b.a(sg.bigo.ads.common.y.a.a(), new sg.bigo.ads.common.u.b.d(this.a.b.b), this.a.b.q, this.d);
            aVar.k = sg.bigo.ads.common.u.a.e.h();
            String str = "bytes=" + this.a.b.g + "-";
            aVar.a(Command.HTTP_HEADER_RANGE, str);
            a("Range = ".concat(String.valueOf(str)));
            sg.bigo.ads.common.u.c<sg.bigo.ads.common.u.c.a> cVarA = sg.bigo.ads.common.u.g.a(aVar);
            T t = cVarA.a;
            if (t != 0) {
                sg.bigo.ads.common.u.c.b bVarA = sg.bigo.ads.common.u.c.b.a(((sg.bigo.ads.common.u.c.a) t).a("Content-Range"));
                long jA = bVarA != null ? bVarA.b : 0L;
                if (jA <= 0) {
                    jA = ((sg.bigo.ads.common.u.c.a) cVarA.a).a();
                }
                this.a.a(jA);
                T t2 = cVarA.a;
                this.b = ((sg.bigo.ads.common.u.c.a) t2).b;
                this.a.b.p = ((sg.bigo.ads.common.u.c.a) t2).a("Content-Type");
                if (!this.c.exists()) {
                    break;
                }
                sg.bigo.ads.common.h.a aVar2 = this.a.b;
                long j = aVar2.g;
                long j2 = bVarA != null ? bVarA.a : 0L;
                if (j > 0 && j == j2) {
                    aVar2.o = true;
                    break;
                }
                a("Delete tmp file.");
                if (!sg.bigo.ads.common.utils.f.a(this.c)) {
                    b("Failed to delete temp file.");
                    return;
                }
                this.a.b(0L);
                if (j2 <= 0) {
                    break;
                }
                sg.bigo.ads.common.utils.g.a((Closeable) this.b);
                this.b = null;
            } else {
                String str2 = "Failed to request url.";
                if (cVarA.b != null) {
                    str2 = "Failed to request url. Error code: " + cVarA.b.a + ", error msg: " + cVarA.b.getMessage();
                }
                b(str2);
                return;
            }
        }
        if (!sg.bigo.ads.common.utils.f.c(this.c)) {
            b("Failed to create temp file.");
            return;
        }
        this.a.e = h.c;
        f.a().a(this.a.a);
        a();
    }

    private void a(String str) {
        sg.bigo.ads.common.t.a.a(0, 3, IDownloadTask.TAG, str + ",taskId=" + this.a.a + ", downloadinfo = " + this.a.toString());
    }
}
