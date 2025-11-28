package com.thinkup.basead.m.n;

import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.nn;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes7.dex */
public final class m0 {

    public static class o {
        public int m;
        public int o;
    }

    public static o o(String str) throws IOException, IllegalArgumentException {
        o oVar = null;
        try {
            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                return null;
            }
            o oVar2 = new o();
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(str);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                mediaMetadataRetriever.release();
                oVar2.o = Integer.parseInt(strExtractMetadata);
                oVar2.m = Integer.parseInt(strExtractMetadata2);
                return oVar2;
            } catch (Exception e) {
                e = e;
                oVar = oVar2;
                e.printStackTrace();
                return oVar;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static o o(FileDescriptor fileDescriptor) throws IOException, IllegalArgumentException {
        o oVar = null;
        if (fileDescriptor == null) {
            return null;
        }
        try {
            o oVar2 = new o();
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(fileDescriptor);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                mediaMetadataRetriever.release();
                oVar2.o = Integer.parseInt(strExtractMetadata);
                oVar2.m = Integer.parseInt(strExtractMetadata2);
                return oVar2;
            } catch (Exception e) {
                e = e;
                oVar = oVar2;
                e.printStackTrace();
                return oVar;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static o o(int i, int i2, int i3, int i4) {
        if (i == 0 || i2 == 0) {
            return null;
        }
        o oVar = new o();
        float f = (i * 1.0f) / i2;
        if (f < (i3 * 1.0f) / i4) {
            oVar.m = i4;
            oVar.o = (int) (i4 * f);
            return oVar;
        }
        oVar.o = i3;
        oVar.m = (int) (i3 / f);
        return oVar;
    }

    private static o o(FileDescriptor fileDescriptor, int i, int i2) throws IOException, IllegalArgumentException {
        o oVarO = o(fileDescriptor);
        if (oVarO == null) {
            return null;
        }
        if ((oVarO.o * 1.0f) / oVarO.m < (i * 1.0f) / i2) {
            oVarO.m = i2;
            oVarO.o = (int) Math.ceil(i2 * r0);
            return oVarO;
        }
        oVarO.o = i;
        oVarO.m = (int) Math.ceil(i / r0);
        return oVarO;
    }

    public static void o(final ooo oooVar, oon oonVar) {
        if (oooVar == null) {
            return;
        }
        synchronized (oooVar) {
            try {
                if (!oooVar.n0n() && !TextUtils.isEmpty(oooVar.onn())) {
                    oooVar.no0();
                    if (oooVar.n00() <= 0 && oooVar.n0o() <= 0) {
                        if (oonVar != null && oonVar.onm() == 3 && oooVar.mo0() == 1 && TextUtils.equals(oonVar.mmo(), "2")) {
                            com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.basead.m.n.m0.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    final ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
                                    executorServiceNewFixedThreadPool.submit(new Runnable() { // from class: com.thinkup.basead.m.n.m0.1.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            try {
                                                o oVarO = m0.o(com.thinkup.core.common.res.o0.o(o0n.m().on()).n(4, nn.o(oooVar.onn())));
                                                if (oVarO != null) {
                                                    oooVar.mn(oVarO.o);
                                                    oooVar.n0(oVarO.m);
                                                }
                                            } catch (Throwable unused) {
                                            }
                                            try {
                                                synchronized (executorServiceNewFixedThreadPool) {
                                                    executorServiceNewFixedThreadPool.notifyAll();
                                                }
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                    });
                                    try {
                                        synchronized (executorServiceNewFixedThreadPool) {
                                            executorServiceNewFixedThreadPool.wait(5000L);
                                        }
                                        executorServiceNewFixedThreadPool.shutdownNow();
                                    } catch (Throwable unused) {
                                    }
                                }
                            }, 2);
                        }
                    }
                }
            } finally {
            }
        }
    }
}
