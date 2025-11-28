package com.thinkup.expressad.splash.n;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.splash.n.on;
import com.thinkup.expressad.splash.view.TUSplashView;
import java.io.File;

/* loaded from: classes7.dex */
public final class o0 {
    private static int m = 1;
    private static String o = "ResManager";

    /* renamed from: com.thinkup.expressad.splash.n.o0$2 */
    public class AnonymousClass2 implements com.thinkup.expressad.foundation.on.o0.n {
        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
        }
    }

    private static com.thinkup.expressad.foundation.o0.o0 m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (!TextUtils.isEmpty(o0Var.m()) || (!TextUtils.isEmpty(o0Var.n()) && o0Var.n().contains("<MBTPLMARK>"))) {
            o0Var.o(true);
            o0Var.m(false);
            return o0Var;
        }
        o0Var.o(false);
        o0Var.m(true);
        return o0Var;
    }

    public static void o(TUSplashView tUSplashView, com.thinkup.expressad.foundation.o0.o0 o0Var, com.thinkup.expressad.splash.view.o oVar) {
        com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(o0Var.onoo(), new com.thinkup.expressad.foundation.on.o0.n() { // from class: com.thinkup.expressad.splash.n.o0.1
            final /* synthetic */ TUSplashView m;

            public AnonymousClass1(TUSplashView tUSplashView2) {
                tUSplashView = tUSplashView2;
            }

            @Override // com.thinkup.expressad.foundation.on.o0.n
            public final void o(Bitmap bitmap, String str) {
                com.thinkup.expressad.splash.view.o oVar2 = oVar;
                if (oVar2 != null) {
                    oVar2.o();
                }
                TUSplashView tUSplashView2 = tUSplashView;
                if (tUSplashView2 != null) {
                    tUSplashView2.setImageReady(true);
                }
            }

            @Override // com.thinkup.expressad.foundation.on.o0.n
            public final void o(String str, String str2) {
                com.thinkup.expressad.splash.view.o oVar2 = oVar;
                if (oVar2 != null) {
                    oVar2.m();
                }
                TUSplashView tUSplashView2 = tUSplashView;
                if (tUSplashView2 != null) {
                    tUSplashView2.setImageReady(false);
                }
            }
        });
        if (TextUtils.isEmpty(o0Var.ono0())) {
            return;
        }
        com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(o0Var.ono0(), new com.thinkup.expressad.foundation.on.o0.n() { // from class: com.thinkup.expressad.splash.n.o0.2
            @Override // com.thinkup.expressad.foundation.on.o0.n
            public final void o(Bitmap bitmap, String str) {
            }

            @Override // com.thinkup.expressad.foundation.on.o0.n
            public final void o(String str, String str2) {
            }
        });
    }

    /* renamed from: com.thinkup.expressad.splash.n.o0$1 */
    public class AnonymousClass1 implements com.thinkup.expressad.foundation.on.o0.n {
        final /* synthetic */ TUSplashView m;

        public AnonymousClass1(TUSplashView tUSplashView2) {
            tUSplashView = tUSplashView2;
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            com.thinkup.expressad.splash.view.o oVar2 = oVar;
            if (oVar2 != null) {
                oVar2.o();
            }
            TUSplashView tUSplashView2 = tUSplashView;
            if (tUSplashView2 != null) {
                tUSplashView2.setImageReady(true);
            }
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
            com.thinkup.expressad.splash.view.o oVar2 = oVar;
            if (oVar2 != null) {
                oVar2.m();
            }
            TUSplashView tUSplashView2 = tUSplashView;
            if (tUSplashView2 != null) {
                tUSplashView2.setImageReady(false);
            }
        }
    }

    private static void o(TUSplashView tUSplashView, String str, com.thinkup.expressad.foundation.o0.o0 o0Var, String str2, String str3, boolean z, int i, boolean z2) {
        on.n nVar = new on.n();
        nVar.n(str3);
        nVar.m(str2);
        nVar.o(o0Var);
        nVar.o(str);
        nVar.m(z);
        nVar.o(i);
        nVar.o(z2);
        on.o.o.o(tUSplashView, nVar, null);
    }

    private static String o(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return "";
            }
            return "file:///" + file.getAbsolutePath();
        } finally {
            try {
            } catch (Exception e) {
            }
        }
    }

    public static boolean o(TUSplashView tUSplashView, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (tUSplashView == null) {
            return false;
        }
        boolean zIsVideoReady = !TextUtils.isEmpty(o0Var.mnm()) ? tUSplashView.isVideoReady() : true;
        if (zIsVideoReady && !TextUtils.isEmpty(o0Var.m())) {
            zIsVideoReady = tUSplashView.isH5Ready();
        }
        if (zIsVideoReady && TextUtils.isEmpty(o0Var.m()) && !TextUtils.isEmpty(o0Var.n())) {
            zIsVideoReady = tUSplashView.isH5Ready();
        }
        if (TextUtils.isEmpty(o0Var.m()) && TextUtils.isEmpty(o0Var.n())) {
            zIsVideoReady = false;
        }
        if (!o0Var.mm()) {
            return zIsVideoReady;
        }
        if (TextUtils.isEmpty(o0Var.onoo())) {
            return false;
        }
        return tUSplashView.isImageReady();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean o(com.thinkup.expressad.foundation.o0.o0 r7) {
        /*
            java.lang.String r0 = r7.mnm()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L2c
            com.thinkup.expressad.videocommon.m.no.o()
            java.lang.String r0 = r7.mnm()
            java.lang.String r0 = com.thinkup.expressad.videocommon.m.no.o(r0)
            boolean r3 = com.thinkup.expressad.foundation.m0.omo.o(r0)
            if (r3 != 0) goto L2e
            java.io.File r3 = new java.io.File
            r3.<init>(r0)
            long r3 = r3.length()
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L2e
        L2c:
            r0 = r2
            goto L2f
        L2e:
            r0 = r1
        L2f:
            if (r0 == 0) goto L46
            java.lang.String r3 = r7.m()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L46
            java.lang.String r3 = r7.n()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L46
            r0 = r1
        L46:
            boolean r3 = r7.mm()
            if (r3 == 0) goto L6c
            java.lang.String r0 = r7.onoo()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6b
            java.lang.String r7 = r7.onoo()
            java.lang.String r7 = com.thinkup.expressad.foundation.m0.ooo.o(r7)
            android.graphics.Bitmap r7 = com.thinkup.expressad.foundation.on.o0.o.o(r7)
            if (r7 == 0) goto L6b
            boolean r7 = r7.isRecycled()
            if (r7 != 0) goto L6b
            return r2
        L6b:
            return r1
        L6c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.splash.n.o0.o(com.thinkup.expressad.foundation.o0.o0):boolean");
    }
}
