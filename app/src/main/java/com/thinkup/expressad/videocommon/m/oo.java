package com.thinkup.expressad.videocommon.m;

import android.webkit.URLUtil;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.videocommon.m.om;
import com.thinkup.expressad.videocommon.m.on;

/* loaded from: classes7.dex */
public final class oo {
    private static final String m = "DownLoadUtils";
    private static final int n = 20000;
    public static final String o = "<thinkuploadend></thinkuploadend>";
    private static final int o0 = 30000;

    public static void o(final String str, final String str2, final on.n nVar) {
        try {
            if (!omo.o(str) && URLUtil.isNetworkUrl(str)) {
                om.o.o.o(new com.thinkup.expressad.foundation.on.m0.o() { // from class: com.thinkup.expressad.videocommon.m.oo.1
                    @Override // com.thinkup.expressad.foundation.on.m0.o
                    public final void m() {
                    }

                    @Override // com.thinkup.expressad.foundation.on.m0.o
                    public final void n() {
                    }

                    /* JADX WARN: Removed duplicated region for block: B:42:0x008c A[Catch: all -> 0x0071, TRY_ENTER, TryCatch #1 {all -> 0x0071, blocks: (B:32:0x006d, B:36:0x0075, B:42:0x008c, B:44:0x0091), top: B:75:0x0002 }] */
                    /* JADX WARN: Removed duplicated region for block: B:44:0x0091 A[Catch: all -> 0x0071, TRY_LEAVE, TryCatch #1 {all -> 0x0071, blocks: (B:32:0x006d, B:36:0x0075, B:42:0x008c, B:44:0x0091), top: B:75:0x0002 }] */
                    /* JADX WARN: Removed duplicated region for block: B:48:0x0099 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:46:0x0095, B:48:0x0099, B:51:0x00a3, B:53:0x00a7), top: B:74:0x0095 }] */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:46:0x0095, B:48:0x0099, B:51:0x00a3, B:53:0x00a7), top: B:74:0x0095 }] */
                    /* JADX WARN: Removed duplicated region for block: B:70:0x00d7 A[Catch: all -> 0x00d3, TRY_LEAVE, TryCatch #4 {all -> 0x00d3, blocks: (B:66:0x00cf, B:70:0x00d7), top: B:78:0x00cf }] */
                    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // com.thinkup.expressad.foundation.on.m0.o
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final void o() throws java.lang.Throwable {
                        /*
                            Method dump skipped, instructions count: 226
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.videocommon.m.oo.AnonymousClass1.o():void");
                    }
                });
                return;
            }
            nVar.o("url is error");
        } catch (Throwable th) {
            if (com.thinkup.expressad.m.o) {
                th.printStackTrace();
            }
        }
    }
}
