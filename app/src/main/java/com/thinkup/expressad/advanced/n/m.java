package com.thinkup.expressad.advanced.n;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.advanced.js.NativeAdvancedJSBridgeImpl;
import com.thinkup.expressad.advanced.js.NativeAdvancedJsUtils;
import com.thinkup.expressad.advanced.view.TUNativeAdvancedView;
import com.thinkup.expressad.advanced.view.TUNativeAdvancedWebview;
import com.thinkup.expressad.foundation.m0.n0;
import com.thinkup.expressad.foundation.m0.omm;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.on.n.om;
import com.thinkup.expressad.foundation.on.on.o.oo;
import com.thinkup.expressad.videocommon.m.on;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public final class m {
    private static final int mn = 1;
    private static final int n0 = 2;
    private static final int nm = 4;
    private static final int nn = 5;
    private static final int no = 3;
    private static String o = "NativeAdvancedLoadManager";
    private String m;
    private com.thinkup.expressad.om.n m0;
    private com.thinkup.expressad.foundation.o0.o0 mm;
    private List<com.thinkup.expressad.foundation.o0.o0> mo;
    private String n;
    private long o0;
    private int o00;
    private int o0m;
    private int o0n;
    private int o0o;
    private com.thinkup.expressad.videocommon.o0.n om0;
    private on.o0 omm;
    private String omn;
    private on.o0 omo;
    private TUNativeAdvancedView on;
    private int on0;
    private com.thinkup.expressad.advanced.o0.m oo;
    private String oo0;
    private boolean oom;
    private volatile boolean oon;
    private int ooo;
    private String ono = "";
    private Handler onm = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.expressad.advanced.n.m.1
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                Object obj2 = message.obj;
                int i2 = message.arg1;
                if (obj2 == null || !(obj2 instanceof com.thinkup.expressad.foundation.o0.o0)) {
                    return;
                }
                com.thinkup.expressad.foundation.o0.o0 o0Var = (com.thinkup.expressad.foundation.o0.o0) obj2;
                m.o(m.this, on.o().m(o0Var.m()), o0Var, i2);
                return;
            }
            if (i == 2) {
                Object obj3 = message.obj;
                try {
                    if (obj3 instanceof Bundle) {
                        int i3 = ((Bundle) obj3).getInt("type");
                        com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(i3 == 1 ? com.thinkup.expressad.foundation.oo.m.oo : i3 == 2 ? com.thinkup.expressad.foundation.oo.m.m0 : i3 == 3 ? com.thinkup.expressad.foundation.oo.m.on : com.thinkup.expressad.foundation.oo.m.om0);
                        String string = ((Bundle) obj3).getString("msg");
                        com.thinkup.expressad.foundation.o0.o0 o0Var2 = (com.thinkup.expressad.foundation.o0.o0) ((Bundle) obj3).getSerializable("campaignex");
                        nVar.o(string);
                        nVar.o(o0Var2);
                        m mVar = m.this;
                        String unused = mVar.oo0;
                        int unused2 = m.this.ooo;
                        mVar.o(nVar, o0Var2);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    com.thinkup.expressad.foundation.oo.n nVar2 = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.o);
                    nVar2.o((Throwable) e);
                    m mVar2 = m.this;
                    String unused3 = mVar2.oo0;
                    int unused4 = m.this.ooo;
                    mVar2.o(nVar2, (com.thinkup.expressad.foundation.o0.o0) null);
                    return;
                }
            }
            if (i == 3) {
                Object obj4 = message.obj;
                if (obj4 == null || !(obj4 instanceof com.thinkup.expressad.foundation.o0.o0)) {
                    return;
                }
                m mVar3 = m.this;
                mVar3.o((com.thinkup.expressad.foundation.o0.o0) obj4, mVar3.ooo);
                return;
            }
            if (i != 4) {
                if (i == 5 && (obj = message.obj) != null && (obj instanceof com.thinkup.expressad.foundation.o0.o0)) {
                    if (m.this.on != null) {
                        m.this.on.setVideoReady(true);
                    }
                    m mVar4 = m.this;
                    mVar4.o((com.thinkup.expressad.foundation.o0.o0) obj, mVar4.ooo);
                    return;
                }
                return;
            }
            Object obj5 = message.obj;
            if (obj5 == null || !(obj5 instanceof com.thinkup.expressad.foundation.o0.o0)) {
                return;
            }
            if (m.this.on != null) {
                m.this.on.setEndCardReady(true);
            }
            m mVar5 = m.this;
            mVar5.o((com.thinkup.expressad.foundation.o0.o0) obj5, mVar5.ooo);
        }
    };
    private Runnable onn = new Runnable() { // from class: com.thinkup.expressad.advanced.n.m.3
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.mn);
            m mVar = m.this;
            String unused = mVar.oo0;
            int unused2 = m.this.ooo;
            mVar.o(nVar, (com.thinkup.expressad.foundation.o0.o0) null);
        }
    };
    private Context om = o0n.m().on();

    /* renamed from: com.thinkup.expressad.advanced.n.m$1 */
    public class AnonymousClass1 extends Handler {
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                Object obj2 = message.obj;
                int i2 = message.arg1;
                if (obj2 == null || !(obj2 instanceof com.thinkup.expressad.foundation.o0.o0)) {
                    return;
                }
                com.thinkup.expressad.foundation.o0.o0 o0Var = (com.thinkup.expressad.foundation.o0.o0) obj2;
                m.o(m.this, on.o().m(o0Var.m()), o0Var, i2);
                return;
            }
            if (i == 2) {
                Object obj3 = message.obj;
                try {
                    if (obj3 instanceof Bundle) {
                        int i3 = ((Bundle) obj3).getInt("type");
                        com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(i3 == 1 ? com.thinkup.expressad.foundation.oo.m.oo : i3 == 2 ? com.thinkup.expressad.foundation.oo.m.m0 : i3 == 3 ? com.thinkup.expressad.foundation.oo.m.on : com.thinkup.expressad.foundation.oo.m.om0);
                        String string = ((Bundle) obj3).getString("msg");
                        com.thinkup.expressad.foundation.o0.o0 o0Var2 = (com.thinkup.expressad.foundation.o0.o0) ((Bundle) obj3).getSerializable("campaignex");
                        nVar.o(string);
                        nVar.o(o0Var2);
                        m mVar = m.this;
                        String unused = mVar.oo0;
                        int unused2 = m.this.ooo;
                        mVar.o(nVar, o0Var2);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    com.thinkup.expressad.foundation.oo.n nVar2 = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.o);
                    nVar2.o((Throwable) e);
                    m mVar2 = m.this;
                    String unused3 = mVar2.oo0;
                    int unused4 = m.this.ooo;
                    mVar2.o(nVar2, (com.thinkup.expressad.foundation.o0.o0) null);
                    return;
                }
            }
            if (i == 3) {
                Object obj4 = message.obj;
                if (obj4 == null || !(obj4 instanceof com.thinkup.expressad.foundation.o0.o0)) {
                    return;
                }
                m mVar3 = m.this;
                mVar3.o((com.thinkup.expressad.foundation.o0.o0) obj4, mVar3.ooo);
                return;
            }
            if (i != 4) {
                if (i == 5 && (obj = message.obj) != null && (obj instanceof com.thinkup.expressad.foundation.o0.o0)) {
                    if (m.this.on != null) {
                        m.this.on.setVideoReady(true);
                    }
                    m mVar4 = m.this;
                    mVar4.o((com.thinkup.expressad.foundation.o0.o0) obj, mVar4.ooo);
                    return;
                }
                return;
            }
            Object obj5 = message.obj;
            if (obj5 == null || !(obj5 instanceof com.thinkup.expressad.foundation.o0.o0)) {
                return;
            }
            if (m.this.on != null) {
                m.this.on.setEndCardReady(true);
            }
            m mVar5 = m.this;
            mVar5.o((com.thinkup.expressad.foundation.o0.o0) obj5, mVar5.ooo);
        }
    }

    /* renamed from: com.thinkup.expressad.advanced.n.m$10 */
    public class AnonymousClass10 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ TUNativeAdvancedWebview o;

        public AnonymousClass10(TUNativeAdvancedWebview tUNativeAdvancedWebview, String str) {
            this.o = tUNativeAdvancedWebview;
            this.m = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.o.loadUrl(omm.o0(this.m));
        }
    }

    /* renamed from: com.thinkup.expressad.advanced.n.m$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.mn);
            m mVar = m.this;
            String unused = mVar.oo0;
            int unused2 = m.this.ooo;
            mVar.o(nVar, (com.thinkup.expressad.foundation.o0.o0) null);
        }
    }

    /* renamed from: com.thinkup.expressad.advanced.n.m$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ int m = 2;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        /* renamed from: com.thinkup.expressad.advanced.n.m$7$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ File o;

            public AnonymousClass1(File file) {
                file = file;
            }

            @Override // java.lang.Runnable
            public final void run() {
                m mVar = m.this;
                String str = "file:////" + file.getAbsolutePath();
                AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                m.o(mVar, str, anonymousClass7.o, anonymousClass7.m);
            }
        }

        public AnonymousClass7(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.o = o0Var;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            File file;
            File file2;
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    try {
                        file2 = new File(this.o.n());
                        try {
                            if (!file2.exists()) {
                                String strM = om.m(com.thinkup.expressad.foundation.on.n.n.THINKUP_700_HTML);
                                String strO = com.thinkup.expressad.foundation.m0.o0n.o(omm.m(this.o.n()));
                                if (TextUtils.isEmpty(strO)) {
                                    strO = String.valueOf(System.currentTimeMillis());
                                }
                                file = new File(strM, strO.concat(".html"));
                                try {
                                    if (!file.exists()) {
                                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                                        try {
                                            fileOutputStream2.write(("<script>" + com.thinkup.core.common.ooo.omm.o().m() + "</script>" + this.o.n()).getBytes());
                                            fileOutputStream2.flush();
                                            fileOutputStream = fileOutputStream2;
                                        } catch (Exception e) {
                                            e = e;
                                            fileOutputStream = fileOutputStream2;
                                            e.printStackTrace();
                                            this.o.mm("");
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                            file2 = file;
                                            if (!file2.exists()) {
                                            }
                                            String unused = m.o;
                                            com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.no);
                                            m mVar = m.this;
                                            String unused2 = mVar.oo0;
                                            mVar.o(nVar, this.o);
                                        } catch (Throwable th) {
                                            th = th;
                                            fileOutputStream = fileOutputStream2;
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    file2 = file;
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                        } catch (Exception e3) {
                            e = e3;
                            file = file2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e4) {
                    e = e4;
                    file = null;
                }
                if (!file2.exists() && file2.isFile() && file2.canRead()) {
                    this.o.m(file2.getAbsolutePath());
                    String unused3 = m.o;
                    o0n.m().m(new Runnable() { // from class: com.thinkup.expressad.advanced.n.m.7.1
                        final /* synthetic */ File o;

                        public AnonymousClass1(File file22) {
                            file = file22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            m mVar2 = m.this;
                            String str = "file:////" + file.getAbsolutePath();
                            AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                            m.o(mVar2, str, anonymousClass7.o, anonymousClass7.m);
                        }
                    });
                } else {
                    String unused4 = m.o;
                    com.thinkup.expressad.foundation.oo.n nVar2 = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.no);
                    m mVar2 = m.this;
                    String unused22 = mVar2.oo0;
                    mVar2.o(nVar2, this.o);
                }
            } catch (Exception unused5) {
                com.thinkup.expressad.foundation.oo.n nVar3 = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.no);
                m mVar3 = m.this;
                String unused6 = mVar3.oo0;
                mVar3.o(nVar3, this.o);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.advanced.n.m$9 */
    public class AnonymousClass9 extends com.thinkup.expressad.atsignalcommon.m.m {
        final /* synthetic */ int m;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        public AnonymousClass9(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
            this.o = o0Var;
            this.m = i;
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!this.o.oo0()) {
                m.this.on.setH5Ready(true);
                com.thinkup.expressad.advanced.o.o0.o(this.o.noo());
                m.m(m.this, this.o, this.m);
            }
            NativeAdvancedJsUtils.fireOnJSBridgeConnected(webView);
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            m.this.o(this.o, str);
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            sslError.getPrimaryError();
            m.this.o(this.o, "onReceivedSslError:" + sslError.getUrl());
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void readyState(WebView webView, int i) {
            super.readyState(webView, i);
            if (i != 1) {
                m.this.o(this.o, "readyState 2");
                return;
            }
            m.this.on.setH5Ready(true);
            com.thinkup.expressad.advanced.o.o0.o(this.o.noo());
            m.m(m.this, this.o, this.m);
        }
    }

    public m(String str, String str2) {
        this.n = str;
        this.m = str2;
    }

    private static void m0() {
    }

    private void mm() {
        this.onm.removeCallbacks(this.onn);
    }

    private static void mn() {
    }

    private void mo() {
        this.on0 = 0;
    }

    private void om() {
        try {
            int i = this.on0 + 1;
            this.on0 = i;
            com.thinkup.expressad.om.n nVar = this.m0;
            if (nVar != null && i <= nVar.oo0()) {
                return;
            }
            this.on0 = 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String on() {
        return n0.o(this.mo);
    }

    private int oo() {
        return this.o0o;
    }

    private void m(int i) {
        this.o0o = i;
    }

    private void m0(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.om0 = new AnonymousClass2(o0Var);
        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(o0Var);
        com.thinkup.expressad.videocommon.m.n.o().o(this.m, copyOnWriteArrayList, 298, this.om0);
        if (!com.thinkup.expressad.videocommon.m.n.o().o(298, this.m, o0Var.on0())) {
            com.thinkup.expressad.videocommon.m.n.o().o0(this.m);
        } else {
            this.on.setVideoReady(true);
            o(o0Var, 2);
        }
    }

    private void on(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        String strM;
        this.omo = new AnonymousClass8(o0Var);
        oo ooVar = new oo();
        ooVar.o(o0Var);
        if (o0Var != null) {
            i = o0Var.oo0m() != null ? o0Var.oo0m().o : 0;
            strM = o0Var.m();
        } else {
            strM = "";
        }
        ooVar.o(i);
        ooVar.o();
        on.o().m(strM, (on.o) this.omo);
    }

    private void oo(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(o0Var.onoo(), new AnonymousClass6(o0Var));
    }

    public final com.thinkup.expressad.foundation.o0.o0 n() {
        return this.mm;
    }

    /* renamed from: com.thinkup.expressad.advanced.n.m$4 */
    public class AnonymousClass4 implements com.thinkup.expressad.foundation.on.o0.n {
        final /* synthetic */ int m = 2;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        /* renamed from: com.thinkup.expressad.advanced.n.m$4$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                m.this.o(anonymousClass4.o, anonymousClass4.m);
            }
        }

        /* renamed from: com.thinkup.expressad.advanced.n.m$4$2 */
        public class AnonymousClass2 implements Runnable {
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                m.this.o(anonymousClass4.o, anonymousClass4.m);
            }
        }

        public AnonymousClass4(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.o = o0Var;
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            String unused = m.o;
            if (m.this.onm != null) {
                m.this.onm.post(new Runnable() { // from class: com.thinkup.expressad.advanced.n.m.4.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                        m.this.o(anonymousClass4.o, anonymousClass4.m);
                    }
                });
            }
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
            String unused = m.o;
            if (m.this.onm != null) {
                m.this.onm.post(new Runnable() { // from class: com.thinkup.expressad.advanced.n.m.4.2
                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                        m.this.o(anonymousClass4.o, anonymousClass4.m);
                    }
                });
            }
        }
    }

    /* renamed from: com.thinkup.expressad.advanced.n.m$6 */
    public class AnonymousClass6 implements com.thinkup.expressad.foundation.on.o0.n {
        final /* synthetic */ int m = 2;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        /* renamed from: com.thinkup.expressad.advanced.n.m$6$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                m.this.o(anonymousClass6.o, anonymousClass6.m);
            }
        }

        /* renamed from: com.thinkup.expressad.advanced.n.m$6$2 */
        public class AnonymousClass2 implements Runnable {
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                m.this.o(anonymousClass6.o, anonymousClass6.m);
            }
        }

        public AnonymousClass6(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.o = o0Var;
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            String unused = m.o;
            if (m.this.onm != null) {
                m.this.onm.post(new Runnable() { // from class: com.thinkup.expressad.advanced.n.m.6.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        m.this.o(anonymousClass6.o, anonymousClass6.m);
                    }
                });
            }
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
            String unused = m.o;
            if (m.this.onm != null) {
                m.this.onm.post(new Runnable() { // from class: com.thinkup.expressad.advanced.n.m.6.2
                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        m.this.o(anonymousClass6.o, anonymousClass6.m);
                    }
                });
            }
        }
    }

    private void n(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(o0Var.omm(), new AnonymousClass4(o0Var));
    }

    private void o0(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        String strMo0;
        this.omm = new AnonymousClass5(o0Var);
        if (o0Var != null) {
            i = o0Var.oo0m() != null ? o0Var.oo0m().o : 0;
            strMo0 = o0Var.mo0();
        } else {
            strMo0 = "";
        }
        oo ooVar = new oo();
        ooVar.o(o0Var);
        ooVar.o(i);
        on.o().m(strMo0, (on.o) this.omm);
    }

    public final void m() {
        if (this.oo != null) {
            this.oo = null;
        }
        if (this.om0 != null) {
            this.om0 = null;
        }
        if (this.omo != null) {
            this.omo = null;
        }
    }

    /* renamed from: com.thinkup.expressad.advanced.n.m$2 */
    public class AnonymousClass2 implements com.thinkup.expressad.videocommon.o0.n {
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        public AnonymousClass2(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.o = o0Var;
        }

        @Override // com.thinkup.expressad.videocommon.o0.n
        public final void o(String str) {
            String unused = m.o;
            Message messageObtain = Message.obtain();
            messageObtain.obj = this.o;
            messageObtain.what = 5;
            m.this.onm.sendMessage(messageObtain);
        }

        @Override // com.thinkup.expressad.videocommon.o0.n
        public final void o(String str, String str2) {
            String unused = m.o;
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.o);
            bundle.putString("msg", str);
            bundle.putInt("type", 1);
            messageObtain.obj = bundle;
            messageObtain.what = 2;
            m.this.onm.sendMessage(messageObtain);
        }
    }

    private void om(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass7(o0Var));
    }

    public final void o(com.thinkup.expressad.om.n nVar) {
        this.m0 = nVar;
    }

    /* renamed from: com.thinkup.expressad.advanced.n.m$8 */
    public class AnonymousClass8 implements on.o0 {
        final /* synthetic */ int m = 2;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        public AnonymousClass8(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.o = o0Var;
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str) {
            String unused = m.o;
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = this.o;
            messageObtain.arg1 = this.m;
            m.this.onm.sendMessage(messageObtain);
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str, String str2) {
            String unused = m.o;
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.o);
            bundle.putString("msg", str);
            bundle.putInt("type", 3);
            messageObtain.obj = bundle;
            m.this.onm.sendMessage(messageObtain);
        }
    }

    public final void o(TUNativeAdvancedView tUNativeAdvancedView) {
        this.on = tUNativeAdvancedView;
    }

    /* renamed from: com.thinkup.expressad.advanced.n.m$5 */
    public class AnonymousClass5 implements on.o0 {
        final /* synthetic */ int m = 2;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        public AnonymousClass5(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.o = o0Var;
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str) {
            String unused = m.o;
            if (m.this.onm != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = this.o;
                messageObtain.arg1 = this.m;
                m.this.onm.sendMessage(messageObtain);
            }
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str, String str2) {
            String unused = m.o;
            if (m.this.on != null) {
                m.this.on.setEndCardReady(false);
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.o);
            bundle.putString("msg", str);
            bundle.putInt("type", 2);
            messageObtain.obj = bundle;
            m.this.onm.sendMessage(messageObtain);
        }
    }

    public final void o(int i) {
        this.o00 = i;
    }

    public final void o(int i, int i2) {
        this.o0n = i;
        this.o0m = i2;
    }

    private void m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        TUNativeAdvancedView tUNativeAdvancedView = this.on;
        if (tUNativeAdvancedView != null) {
            tUNativeAdvancedView.clearResState();
        }
        if (!TextUtils.isEmpty(o0Var.m())) {
            o0Var.m();
            this.omo = new AnonymousClass8(o0Var);
            oo ooVar = new oo();
            ooVar.o(o0Var);
            int i = o0Var.oo0m() != null ? o0Var.oo0m().o : 0;
            String strM = o0Var.m();
            ooVar.o(i);
            ooVar.o();
            on.o().m(strM, (on.o) this.omo);
        }
        if (!TextUtils.isEmpty(o0Var.n())) {
            o0Var.n();
            com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass7(o0Var));
        }
        if (!TextUtils.isEmpty(o0Var.mnm())) {
            o0Var.mnm();
            this.om0 = new AnonymousClass2(o0Var);
            CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(o0Var);
            com.thinkup.expressad.videocommon.m.n.o().o(this.m, copyOnWriteArrayList, 298, this.om0);
            if (!com.thinkup.expressad.videocommon.m.n.o().o(298, this.m, o0Var.on0())) {
                com.thinkup.expressad.videocommon.m.n.o().o0(this.m);
            } else {
                this.on.setVideoReady(true);
                o(o0Var, 2);
            }
        }
        if (!TextUtils.isEmpty(o0Var.onoo())) {
            o0Var.onoo();
            com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(o0Var.onoo(), new AnonymousClass6(o0Var));
        }
        if (!TextUtils.isEmpty(o0Var.mo0())) {
            o0Var.mo0();
            this.omm = new AnonymousClass5(o0Var);
            int i2 = o0Var.oo0m() != null ? o0Var.oo0m().o : 0;
            String strMo0 = o0Var.mo0();
            oo ooVar2 = new oo();
            ooVar2.o(o0Var);
            ooVar2.o(i2);
            on.o().m(strMo0, (on.o) this.omm);
        }
        if (TextUtils.isEmpty(o0Var.omm())) {
            return;
        }
        o0Var.omm();
        com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(o0Var.omm(), new AnonymousClass4(o0Var));
    }

    private void o(long j) {
        this.onm.postDelayed(this.onn, j);
    }

    public final String o() {
        return this.ono;
    }

    public final void o(com.thinkup.expressad.advanced.o0.m mVar) {
        this.oo = mVar;
    }

    private void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.mm = o0Var;
        if (o0.o(this.on, o0Var)) {
            o(o0Var, 2);
            return;
        }
        TUNativeAdvancedView tUNativeAdvancedView = this.on;
        if (tUNativeAdvancedView != null) {
            tUNativeAdvancedView.clearResState();
        }
        if (!TextUtils.isEmpty(o0Var.m())) {
            o0Var.m();
            this.omo = new AnonymousClass8(o0Var);
            oo ooVar = new oo();
            ooVar.o(o0Var);
            int i = o0Var.oo0m() != null ? o0Var.oo0m().o : 0;
            String strM = o0Var.m();
            ooVar.o(i);
            ooVar.o();
            on.o().m(strM, (on.o) this.omo);
        }
        if (!TextUtils.isEmpty(o0Var.n())) {
            o0Var.n();
            com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass7(o0Var));
        }
        if (!TextUtils.isEmpty(o0Var.mnm())) {
            o0Var.mnm();
            this.om0 = new AnonymousClass2(o0Var);
            CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(o0Var);
            com.thinkup.expressad.videocommon.m.n.o().o(this.m, copyOnWriteArrayList, 298, this.om0);
            if (!com.thinkup.expressad.videocommon.m.n.o().o(298, this.m, o0Var.on0())) {
                com.thinkup.expressad.videocommon.m.n.o().o0(this.m);
            } else {
                this.on.setVideoReady(true);
                o(o0Var, 2);
            }
        }
        if (!TextUtils.isEmpty(o0Var.onoo())) {
            o0Var.onoo();
            com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(o0Var.onoo(), new AnonymousClass6(o0Var));
        }
        if (!TextUtils.isEmpty(o0Var.mo0())) {
            o0Var.mo0();
            this.omm = new AnonymousClass5(o0Var);
            int i2 = o0Var.oo0m() != null ? o0Var.oo0m().o : 0;
            String strMo0 = o0Var.mo0();
            oo ooVar2 = new oo();
            ooVar2.o(o0Var);
            ooVar2.o(i2);
            on.o().m(strMo0, (on.o) this.omm);
        }
        if (TextUtils.isEmpty(o0Var.omm())) {
            return;
        }
        o0Var.omm();
        com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(o0Var.omm(), new AnonymousClass4(o0Var));
    }

    private void m(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        if (this.on.isH5Ready()) {
            o(o0Var, i);
        }
    }

    private List<com.thinkup.expressad.foundation.o0.o0> m(com.thinkup.expressad.foundation.o0.oo ooVar) {
        if (ooVar == null || ooVar.moo == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        com.thinkup.expressad.foundation.o0.o0 o0Var = ooVar.moo.get(0);
        o0Var.n0(this.m);
        this.omn = ooVar.n();
        if (o0Var.mmm() != 99 && (!TextUtils.isEmpty(o0Var.m()) || !TextUtils.isEmpty(o0Var.n()))) {
            if (oom.o(o0Var)) {
                o0Var.mn(oom.o(this.om, o0Var.on0o()) ? 1 : 2);
            }
            if (n0.o(this.om, o0Var)) {
                arrayList.add(o0Var);
            }
        }
        return arrayList;
    }

    public void o(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        if (!o0.o(this.on, o0Var) || this.oon) {
            return;
        }
        mm();
        this.oon = true;
        com.thinkup.expressad.advanced.o0.m mVar = this.oo;
        if (mVar != null) {
            mVar.o(o0Var, i);
        }
    }

    public void o(com.thinkup.expressad.foundation.oo.n nVar, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (nVar != null) {
            nVar.o(o0Var);
        }
        o(nVar);
    }

    public static /* synthetic */ void m(m mVar, com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        if (mVar.on.isH5Ready()) {
            mVar.o(o0Var, i);
        }
    }

    private void o(com.thinkup.expressad.foundation.oo.n nVar) {
        if (this.oon) {
            return;
        }
        mm();
        if (nVar != null) {
            nVar.o();
        }
        this.oon = true;
        com.thinkup.expressad.advanced.o0.m mVar = this.oo;
        if (mVar != null) {
            mVar.o(nVar);
        }
    }

    private void o(String str, com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        TUNativeAdvancedView tUNativeAdvancedView = this.on;
        if (tUNativeAdvancedView == null || tUNativeAdvancedView.getAdvancedNativeWebview() == null) {
            return;
        }
        NativeAdvancedJSBridgeImpl nativeAdvancedJSBridgeImpl = new NativeAdvancedJSBridgeImpl(this.on.getContext(), this.n, this.m);
        ArrayList arrayList = new ArrayList();
        arrayList.add(o0Var);
        nativeAdvancedJSBridgeImpl.setCampaignList(arrayList);
        nativeAdvancedJSBridgeImpl.setAllowSkip(this.o00);
        nativeAdvancedJSBridgeImpl.setCountdownS(this.o0o);
        this.on.setAdvancedNativeJSBridgeImpl(nativeAdvancedJSBridgeImpl);
        System.currentTimeMillis();
        TUNativeAdvancedWebview advancedNativeWebview = this.on.getAdvancedNativeWebview();
        if (advancedNativeWebview == null) {
            o(o0Var, "webview is null");
            return;
        }
        if (advancedNativeWebview.isDestroyed()) {
            o(o0Var, "webview is destroyed");
            return;
        }
        advancedNativeWebview.setWebViewListener(new AnonymousClass9(o0Var, i));
        if (!advancedNativeWebview.isDestroyed()) {
            Handler handler = this.onm;
            if (handler != null) {
                handler.post(new AnonymousClass10(advancedNativeWebview, str));
                return;
            }
            return;
        }
        o(new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.onn), o0Var);
    }

    public void o(com.thinkup.expressad.foundation.o0.o0 o0Var, String str) {
        com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.mm);
        nVar.o(str);
        o(nVar, o0Var);
    }

    public final String o(String str) {
        if (this.mm != null) {
            try {
                com.thinkup.expressad.videocommon.m.o oVarO = com.thinkup.expressad.videocommon.m.n.o().o(this.m, this.mm.on00() + this.mm.mnm() + this.mm.ono());
                if (oVarO != null && oVarO.mn() == 5) {
                    String strOo = oVarO.oo();
                    if (new File(strOo).exists()) {
                        return strOo;
                    }
                }
                return str;
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }
        return "";
    }

    public final void o(com.thinkup.expressad.foundation.o0.oo ooVar) {
        ArrayList arrayList;
        ArrayList<com.thinkup.expressad.foundation.o0.o0> arrayList2;
        com.thinkup.expressad.foundation.o0.o0 o0Var = null;
        if (ooVar == null || ooVar.moo == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            com.thinkup.expressad.foundation.o0.o0 o0Var2 = ooVar.moo.get(0);
            o0Var2.n0(this.m);
            this.omn = ooVar.n();
            if (o0Var2.mmm() != 99 && (!TextUtils.isEmpty(o0Var2.m()) || !TextUtils.isEmpty(o0Var2.n()))) {
                if (oom.o(o0Var2)) {
                    o0Var2.mn(oom.o(this.om, o0Var2.on0o()) ? 1 : 2);
                }
                if (n0.o(this.om, o0Var2)) {
                    arrayList.add(o0Var2);
                }
            }
        }
        if (arrayList != null && arrayList.size() > 0) {
            try {
                int i = this.on0 + 1;
                this.on0 = i;
                com.thinkup.expressad.om.n nVar = this.m0;
                if (nVar == null || i > nVar.oo0()) {
                    this.on0 = 0;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            arrayList.size();
            com.thinkup.expressad.foundation.o0.o0 o0Var3 = (com.thinkup.expressad.foundation.o0.o0) arrayList.get(0);
            if (TextUtils.isEmpty(o0Var3.m()) && (TextUtils.isEmpty(o0Var3.n()) || !o0Var3.n().contains("<MBTPLMARK>"))) {
                o0Var3.o(false);
                o0Var3.m(true);
            } else {
                o0Var3.o(true);
                o0Var3.m(false);
            }
            this.mm = o0Var3;
            if (o0.o(this.on, o0Var3)) {
                o(o0Var3, 2);
                return;
            }
            TUNativeAdvancedView tUNativeAdvancedView = this.on;
            if (tUNativeAdvancedView != null) {
                tUNativeAdvancedView.clearResState();
            }
            if (!TextUtils.isEmpty(o0Var3.m())) {
                o0Var3.m();
                this.omo = new AnonymousClass8(o0Var3);
                oo ooVar2 = new oo();
                ooVar2.o(o0Var3);
                int i2 = o0Var3.oo0m() != null ? o0Var3.oo0m().o : 0;
                String strM = o0Var3.m();
                ooVar2.o(i2);
                ooVar2.o();
                on.o().m(strM, (on.o) this.omo);
            }
            if (!TextUtils.isEmpty(o0Var3.n())) {
                o0Var3.n();
                com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass7(o0Var3));
            }
            if (!TextUtils.isEmpty(o0Var3.mnm())) {
                o0Var3.mnm();
                this.om0 = new AnonymousClass2(o0Var3);
                CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                copyOnWriteArrayList.add(o0Var3);
                com.thinkup.expressad.videocommon.m.n.o().o(this.m, copyOnWriteArrayList, 298, this.om0);
                if (!com.thinkup.expressad.videocommon.m.n.o().o(298, this.m, o0Var3.on0())) {
                    com.thinkup.expressad.videocommon.m.n.o().o0(this.m);
                } else {
                    this.on.setVideoReady(true);
                    o(o0Var3, 2);
                }
            }
            if (!TextUtils.isEmpty(o0Var3.onoo())) {
                o0Var3.onoo();
                com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(o0Var3.onoo(), new AnonymousClass6(o0Var3));
            }
            if (!TextUtils.isEmpty(o0Var3.mo0())) {
                o0Var3.mo0();
                this.omm = new AnonymousClass5(o0Var3);
                int i3 = o0Var3.oo0m() != null ? o0Var3.oo0m().o : 0;
                String strMo0 = o0Var3.mo0();
                oo ooVar3 = new oo();
                ooVar3.o(o0Var3);
                ooVar3.o(i3);
                on.o().m(strMo0, (on.o) this.omm);
            }
            if (TextUtils.isEmpty(o0Var3.omm())) {
                return;
            }
            o0Var3.omm();
            com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(o0Var3.omm(), new AnonymousClass4(o0Var3));
            return;
        }
        com.thinkup.expressad.foundation.oo.n nVar2 = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.m0o);
        if (ooVar != null && (arrayList2 = ooVar.moo) != null && arrayList2.size() != 0) {
            o0Var = ooVar.moo.get(0);
        }
        o(nVar2, o0Var);
    }

    public static /* synthetic */ void o(m mVar, String str, com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        TUNativeAdvancedView tUNativeAdvancedView = mVar.on;
        if (tUNativeAdvancedView == null || tUNativeAdvancedView.getAdvancedNativeWebview() == null) {
            return;
        }
        NativeAdvancedJSBridgeImpl nativeAdvancedJSBridgeImpl = new NativeAdvancedJSBridgeImpl(mVar.on.getContext(), mVar.n, mVar.m);
        ArrayList arrayList = new ArrayList();
        arrayList.add(o0Var);
        nativeAdvancedJSBridgeImpl.setCampaignList(arrayList);
        nativeAdvancedJSBridgeImpl.setAllowSkip(mVar.o00);
        nativeAdvancedJSBridgeImpl.setCountdownS(mVar.o0o);
        mVar.on.setAdvancedNativeJSBridgeImpl(nativeAdvancedJSBridgeImpl);
        System.currentTimeMillis();
        TUNativeAdvancedWebview advancedNativeWebview = mVar.on.getAdvancedNativeWebview();
        if (advancedNativeWebview == null) {
            mVar.o(o0Var, "webview is null");
            return;
        }
        if (advancedNativeWebview.isDestroyed()) {
            mVar.o(o0Var, "webview is destroyed");
            return;
        }
        advancedNativeWebview.setWebViewListener(mVar.new AnonymousClass9(o0Var, i));
        if (!advancedNativeWebview.isDestroyed()) {
            Handler handler = mVar.onm;
            if (handler != null) {
                handler.post(mVar.new AnonymousClass10(advancedNativeWebview, str));
                return;
            }
            return;
        }
        mVar.o(new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.onn), o0Var);
    }
}
