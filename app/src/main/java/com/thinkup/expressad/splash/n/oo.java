package com.thinkup.expressad.splash.n;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.n0;
import com.thinkup.expressad.foundation.m0.omm;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.splash.n.n;
import com.thinkup.expressad.splash.n.on;
import com.thinkup.expressad.splash.o.m;
import com.thinkup.expressad.splash.view.TUSplashView;
import com.thinkup.expressad.videocommon.m.on;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public final class oo {
    private static String n = "SplashLoadManager";
    private static final int n0 = 1;
    private static final int nm = 3;
    private static final int no = 2;
    com.thinkup.expressad.foundation.o0.o0 m;
    private com.thinkup.expressad.splash.o0.m m0;
    private TUSplashView mm;
    private com.thinkup.expressad.om.n mn;
    private boolean nn;
    private String o0;
    private int o00;
    private int o0m;
    private String o0n;
    private int o0o;
    private long om;
    private on.o0 om0;
    private int omm;
    private String omo;
    private long on;
    private int on0;
    private List<com.thinkup.expressad.foundation.o0.o0> ono;
    private String oo;
    private int oo0;
    private volatile boolean oom;
    private com.thinkup.expressad.videocommon.o0.n oon;
    private boolean ooo;
    private String omn = "";
    private String onm = "";
    private Handler onn = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.expressad.splash.n.oo.1
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                Object obj = message.obj;
                int i2 = message.arg1;
                if (obj instanceof com.thinkup.expressad.foundation.o0.o0) {
                    com.thinkup.expressad.foundation.o0.o0 o0Var = (com.thinkup.expressad.foundation.o0.o0) obj;
                    oo.o(oo.this, com.thinkup.expressad.videocommon.m.on.o().m(o0Var.m()), o0Var, i2);
                    return;
                }
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                Object obj2 = message.obj;
                if (obj2 instanceof com.thinkup.expressad.foundation.o0.o0) {
                    oo ooVar = oo.this;
                    ooVar.m((com.thinkup.expressad.foundation.o0.o0) obj2, ooVar.oo0);
                    return;
                }
                return;
            }
            Object obj3 = message.obj;
            try {
                if (obj3 instanceof Bundle) {
                    int i3 = ((Bundle) obj3).getInt("type");
                    String string = ((Bundle) obj3).getString("msg");
                    com.thinkup.expressad.foundation.o0.o0 o0Var2 = (com.thinkup.expressad.foundation.o0.o0) ((Bundle) obj3).getSerializable("campaignex");
                    com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(i3 == 1 ? com.thinkup.expressad.foundation.oo.m.oo : i3 == 2 ? com.thinkup.expressad.foundation.oo.m.on : com.thinkup.expressad.foundation.oo.m.omn);
                    nVar.o(string);
                    oo ooVar2 = oo.this;
                    String unused = ooVar2.o0n;
                    int unused2 = oo.this.oo0;
                    ooVar2.o(nVar, o0Var2);
                }
            } catch (Exception e) {
                com.thinkup.expressad.foundation.oo.n nVar2 = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.om0);
                nVar2.o((Throwable) e);
                oo ooVar3 = oo.this;
                String unused3 = ooVar3.o0n;
                int unused4 = oo.this.oo0;
                ooVar3.o(nVar2, (com.thinkup.expressad.foundation.o0.o0) null);
            }
        }
    };
    private Runnable m00 = new Runnable() { // from class: com.thinkup.expressad.splash.n.oo.2
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.mn);
            oo ooVar = oo.this;
            String unused = ooVar.o0n;
            int unused2 = oo.this.oo0;
            ooVar.o(nVar, (com.thinkup.expressad.foundation.o0.o0) null);
        }
    };
    boolean o = false;
    private Context mo = o0n.m().on();

    /* renamed from: com.thinkup.expressad.splash.n.oo$1 */
    public class AnonymousClass1 extends Handler {
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                Object obj = message.obj;
                int i2 = message.arg1;
                if (obj instanceof com.thinkup.expressad.foundation.o0.o0) {
                    com.thinkup.expressad.foundation.o0.o0 o0Var = (com.thinkup.expressad.foundation.o0.o0) obj;
                    oo.o(oo.this, com.thinkup.expressad.videocommon.m.on.o().m(o0Var.m()), o0Var, i2);
                    return;
                }
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                Object obj2 = message.obj;
                if (obj2 instanceof com.thinkup.expressad.foundation.o0.o0) {
                    oo ooVar = oo.this;
                    ooVar.m((com.thinkup.expressad.foundation.o0.o0) obj2, ooVar.oo0);
                    return;
                }
                return;
            }
            Object obj3 = message.obj;
            try {
                if (obj3 instanceof Bundle) {
                    int i3 = ((Bundle) obj3).getInt("type");
                    String string = ((Bundle) obj3).getString("msg");
                    com.thinkup.expressad.foundation.o0.o0 o0Var2 = (com.thinkup.expressad.foundation.o0.o0) ((Bundle) obj3).getSerializable("campaignex");
                    com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(i3 == 1 ? com.thinkup.expressad.foundation.oo.m.oo : i3 == 2 ? com.thinkup.expressad.foundation.oo.m.on : com.thinkup.expressad.foundation.oo.m.omn);
                    nVar.o(string);
                    oo ooVar2 = oo.this;
                    String unused = ooVar2.o0n;
                    int unused2 = oo.this.oo0;
                    ooVar2.o(nVar, o0Var2);
                }
            } catch (Exception e) {
                com.thinkup.expressad.foundation.oo.n nVar2 = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.om0);
                nVar2.o((Throwable) e);
                oo ooVar3 = oo.this;
                String unused3 = ooVar3.o0n;
                int unused4 = oo.this.oo0;
                ooVar3.o(nVar2, (com.thinkup.expressad.foundation.o0.o0) null);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.splash.n.oo$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.mn);
            oo ooVar = oo.this;
            String unused = ooVar.o0n;
            int unused2 = oo.this.oo0;
            ooVar.o(nVar, (com.thinkup.expressad.foundation.o0.o0) null);
        }
    }

    /* renamed from: com.thinkup.expressad.splash.n.oo$3 */
    public class AnonymousClass3 implements com.thinkup.expressad.splash.view.o {
        final /* synthetic */ int m;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        public AnonymousClass3(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
            o0Var = o0Var;
            i = i;
        }

        @Override // com.thinkup.expressad.splash.view.o
        public final void m() {
            if (!o0Var.mm() || oo.this.mm == null) {
                return;
            }
            oo.this.mm.setImageReady(false);
            com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.omn);
            oo ooVar = oo.this;
            String unused = ooVar.o0n;
            ooVar.o(nVar, o0Var);
        }

        @Override // com.thinkup.expressad.splash.view.o
        public final void o() {
            if (o0Var.mm() && oo.this.mm != null) {
                oo.this.mm.setImageReady(true);
                oo.m(oo.this, o0Var, i);
            }
            oo.this.m(o0Var, i);
        }
    }

    /* renamed from: com.thinkup.expressad.splash.n.oo$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ int m;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        /* renamed from: com.thinkup.expressad.splash.n.oo$4$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ File o;

            public AnonymousClass1(File file) {
                file = file;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oo ooVar = oo.this;
                String str = "file:////" + file.getAbsolutePath();
                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                oo.o(ooVar, str, anonymousClass4.o, anonymousClass4.m);
            }
        }

        public AnonymousClass4(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
            this.o = o0Var;
            this.m = i;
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
                                String strM = com.thinkup.expressad.foundation.on.n.om.m(com.thinkup.expressad.foundation.on.n.n.THINKUP_700_HTML);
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
                                            com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.no);
                                            oo ooVar = oo.this;
                                            String unused = ooVar.o0n;
                                            ooVar.o(nVar, this.o);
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
                    o0n.m().m(new Runnable() { // from class: com.thinkup.expressad.splash.n.oo.4.1
                        final /* synthetic */ File o;

                        public AnonymousClass1(File file22) {
                            file = file22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            oo ooVar2 = oo.this;
                            String str = "file:////" + file.getAbsolutePath();
                            AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                            oo.o(ooVar2, str, anonymousClass4.o, anonymousClass4.m);
                        }
                    });
                } else {
                    com.thinkup.expressad.foundation.oo.n nVar2 = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.no);
                    oo ooVar2 = oo.this;
                    String unused2 = ooVar2.o0n;
                    ooVar2.o(nVar2, this.o);
                }
            } catch (Exception unused3) {
                com.thinkup.expressad.foundation.oo.n nVar3 = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.no);
                oo ooVar3 = oo.this;
                String unused4 = ooVar3.o0n;
                ooVar3.o(nVar3, this.o);
            }
        }
    }

    public oo(String str, String str2, long j) {
        this.oo = str;
        this.o0 = str2;
        this.on = j;
    }

    private void m0() {
        try {
            int i = this.omm + 1;
            this.omm = i;
            com.thinkup.expressad.om.n nVar = this.mn;
            if (nVar != null && i <= nVar.oo0()) {
                return;
            }
            this.omm = 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void mm() {
    }

    private void mn() {
        this.omm = 0;
    }

    private static void mo() {
    }

    private static void n0() {
    }

    private void no() {
        this.onn.removeCallbacks(this.m00);
    }

    private boolean om() {
        return this.nn;
    }

    private int on() {
        return this.o00;
    }

    /* renamed from: com.thinkup.expressad.splash.n.oo$7 */
    public class AnonymousClass7 implements on.m {
        final /* synthetic */ int m;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        public AnonymousClass7(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
            this.o = o0Var;
            this.m = i;
        }

        @Override // com.thinkup.expressad.splash.n.on.m
        public final void o() {
            if (this.o.oo0()) {
                return;
            }
            oo.n(oo.this, this.o, this.m);
        }

        @Override // com.thinkup.expressad.splash.n.on.m
        public final void o(String str) {
            oo.o(oo.this, str, this.o);
        }

        @Override // com.thinkup.expressad.splash.n.on.m
        public final void o(int i) {
            if (i == 1) {
                oo.n(oo.this, this.o, this.m);
            } else {
                oo.o(oo.this, "readyState 2", this.o);
            }
        }
    }

    private void mo(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        this.oon = new AnonymousClass8(o0Var);
        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(o0Var);
        com.thinkup.expressad.videocommon.m.n.o().o(this.o0, copyOnWriteArrayList, 297, this.oon);
        if (!com.thinkup.expressad.videocommon.m.n.o().o(297, this.o0, o0Var.on0())) {
            com.thinkup.expressad.videocommon.m.n.o().o0(this.o0);
        } else {
            this.mm.setVideoReady(true);
            m(o0Var, i);
        }
    }

    private void om(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        if (o0Var.mm()) {
            return;
        }
        this.om0 = new AnonymousClass5(o0Var, i);
        com.thinkup.expressad.foundation.on.on.o.oo ooVar = new com.thinkup.expressad.foundation.on.on.o.oo();
        ooVar.m();
        ooVar.o();
        ooVar.o(o0Var);
        ooVar.o(o0Var.oo0m() != null ? o0Var.oo0m().o : 0);
        com.thinkup.expressad.videocommon.m.on.o().m(o0Var.m(), (on.o) this.om0);
    }

    private void on(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        if (o0Var.mm()) {
            m.o oVar = new m.o();
            oVar.m(this.o0).o(this.oo).o(this.nn).o(o0Var).o(this.o00).m0(this.on0);
            try {
                if (!TextUtils.isEmpty(o0Var.m())) {
                    Uri uri = Uri.parse(o0Var.m());
                    String queryParameter = uri.getQueryParameter("hdbtn");
                    String queryParameter2 = uri.getQueryParameter("alecfc");
                    String queryParameter3 = uri.getQueryParameter("hdinfo");
                    String queryParameter4 = uri.getQueryParameter("shake_show");
                    String queryParameter5 = uri.getQueryParameter("shake_strength");
                    String queryParameter6 = uri.getQueryParameter("shake_time");
                    String queryParameter7 = uri.getQueryParameter("n_logo");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        oVar.m(Integer.parseInt(queryParameter));
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        oVar.n(Integer.parseInt(queryParameter2));
                    }
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        oVar.o0(Integer.parseInt(queryParameter3));
                    }
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        oVar.oo(Integer.parseInt(queryParameter4));
                    }
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        oVar.om(Integer.parseInt(queryParameter5));
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        oVar.on(Integer.parseInt(queryParameter6));
                    }
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        oVar.mo(Integer.parseInt(queryParameter7) == 0 ? 0 : 1);
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            n unused = n.o.o;
            o.o(this.mm, new com.thinkup.expressad.splash.o.m(oVar), new AnonymousClass6(o0Var, i));
        }
    }

    private void oo(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass4(o0Var, i));
    }

    public final void m(boolean z) {
        this.nn = z;
    }

    public final void n() {
        if (this.m0 != null) {
            this.m0 = null;
        }
        if (this.oon != null) {
            this.oon = null;
        }
        if (this.om0 != null) {
            this.om0 = null;
        }
    }

    public final com.thinkup.expressad.foundation.o0.o0 o0() {
        return this.m;
    }

    private void o0(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        o0.o(this.mm, o0Var, new com.thinkup.expressad.splash.view.o() { // from class: com.thinkup.expressad.splash.n.oo.3
            final /* synthetic */ int m;
            final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

            public AnonymousClass3(com.thinkup.expressad.foundation.o0.o0 o0Var2, int i2) {
                o0Var = o0Var2;
                i = i2;
            }

            @Override // com.thinkup.expressad.splash.view.o
            public final void m() {
                if (!o0Var.mm() || oo.this.mm == null) {
                    return;
                }
                oo.this.mm.setImageReady(false);
                com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.omn);
                oo ooVar = oo.this;
                String unused = ooVar.o0n;
                ooVar.o(nVar, o0Var);
            }

            @Override // com.thinkup.expressad.splash.view.o
            public final void o() {
                if (o0Var.mm() && oo.this.mm != null) {
                    oo.this.mm.setImageReady(true);
                    oo.m(oo.this, o0Var, i);
                }
                oo.this.m(o0Var, i);
            }
        });
    }

    public final void m(int i) {
        this.o00 = i;
    }

    /* renamed from: com.thinkup.expressad.splash.n.oo$6 */
    public class AnonymousClass6 implements com.thinkup.expressad.splash.m.o {
        final /* synthetic */ int m;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        public AnonymousClass6(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
            this.o = o0Var;
            this.m = i;
        }

        @Override // com.thinkup.expressad.splash.m.o
        public final void o(View view) {
            if (oo.this.mm != null) {
                oo.this.mm.setDynamicView(true);
                oo.this.mm.setSplashNativeView(view);
                oo.this.m(this.o, this.m);
            }
        }

        @Override // com.thinkup.expressad.splash.m.o
        public final void o(String str) {
            com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.m0m);
            nVar.o(str);
            oo ooVar = oo.this;
            String unused = ooVar.o0n;
            ooVar.o(nVar, this.o);
        }
    }

    public final String m() {
        return n0.o(this.ono);
    }

    public final void o(int i) {
        this.on0 = i;
    }

    /* renamed from: com.thinkup.expressad.splash.n.oo$5 */
    public class AnonymousClass5 implements on.o0 {
        final /* synthetic */ int m;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        public AnonymousClass5(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
            this.o = o0Var;
            this.m = i;
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = this.o;
            messageObtain.arg1 = this.m;
            oo.this.onn.sendMessage(messageObtain);
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str, String str2) {
            com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.on);
            oo ooVar = oo.this;
            String unused = ooVar.o0n;
            ooVar.o(nVar, this.o);
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.o);
            bundle.putString("msg", str);
            bundle.putInt("type", 2);
            messageObtain.obj = bundle;
            oo.this.onn.sendMessage(messageObtain);
        }
    }

    public void m(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        if (!o0.o(this.mm, o0Var) || this.oom) {
            return;
        }
        no();
        this.m = o0Var;
        this.oom = true;
        com.thinkup.expressad.splash.o0.m mVar = this.m0;
        if (mVar != null) {
            mVar.o(o0Var, i);
        }
    }

    private void m0(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        if (this.mm.isH5Ready()) {
            return;
        }
        this.mm.setH5Ready(true);
        m(o0Var, i);
    }

    public final void o(boolean z) {
        this.o = z;
    }

    /* renamed from: com.thinkup.expressad.splash.n.oo$8 */
    public class AnonymousClass8 implements com.thinkup.expressad.videocommon.o0.n {
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        public AnonymousClass8(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.o = o0Var;
        }

        @Override // com.thinkup.expressad.videocommon.o0.n
        public final void o(String str) {
            oo.this.mm.setVideoReady(true);
            String unused = oo.n;
            Message messageObtain = Message.obtain();
            messageObtain.obj = this.o;
            messageObtain.what = 3;
            oo.this.onn.sendMessage(messageObtain);
        }

        @Override // com.thinkup.expressad.videocommon.o0.n
        public final void o(String str, String str2) {
            oo.this.mm.setVideoReady(false);
            com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.oo);
            nVar.o(str);
            oo ooVar = oo.this;
            String unused = ooVar.o0n;
            int unused2 = oo.this.oo0;
            ooVar.o(nVar, this.o);
            String unused3 = oo.n;
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.o);
            bundle.putString("msg", str);
            bundle.putInt("type", 1);
            messageObtain.obj = bundle;
            messageObtain.what = 2;
            oo.this.onn.sendMessage(messageObtain);
        }
    }

    public final void o(com.thinkup.expressad.om.n nVar) {
        this.mn = nVar;
    }

    public final void o(TUSplashView tUSplashView) {
        this.mm = tUSplashView;
    }

    private void n(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        this.mm.clearResState();
        if (!TextUtils.isEmpty(o0Var.m()) && !o0Var.mm()) {
            this.om0 = new AnonymousClass5(o0Var, i);
            com.thinkup.expressad.foundation.on.on.o.oo ooVar = new com.thinkup.expressad.foundation.on.on.o.oo();
            ooVar.m();
            ooVar.o();
            ooVar.o(o0Var);
            ooVar.o(o0Var.oo0m() != null ? o0Var.oo0m().o : 0);
            com.thinkup.expressad.videocommon.m.on.o().m(o0Var.m(), (on.o) this.om0);
        }
        if (o0Var.mm()) {
            return;
        }
        if (!TextUtils.isEmpty(o0Var.n())) {
            com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass4(o0Var, i));
        }
        if (!TextUtils.isEmpty(o0Var.mnm())) {
            this.oon = new AnonymousClass8(o0Var);
            CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(o0Var);
            com.thinkup.expressad.videocommon.m.n.o().o(this.o0, copyOnWriteArrayList, 297, this.oon);
            if (!com.thinkup.expressad.videocommon.m.n.o().o(297, this.o0, o0Var.on0())) {
                com.thinkup.expressad.videocommon.m.n.o().o0(this.o0);
            } else {
                this.mm.setVideoReady(true);
                m(o0Var, i);
            }
        }
        if (TextUtils.isEmpty(o0Var.onoo())) {
            return;
        }
        o0(o0Var, i);
    }

    public final void o(int i, int i2) {
        this.o0m = i;
        this.o0o = i2;
    }

    public final String o() {
        return this.omn;
    }

    private void m(com.thinkup.expressad.foundation.oo.n nVar, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (this.oom) {
            return;
        }
        no();
        this.oom = true;
        if (nVar != null) {
            nVar.o(o0Var);
        }
        com.thinkup.expressad.splash.o0.m mVar = this.m0;
        if (mVar != null) {
            mVar.o(nVar);
        }
    }

    public final void o(com.thinkup.expressad.foundation.o0.oo ooVar) {
        ArrayList arrayList;
        com.thinkup.expressad.foundation.oo.n nVar;
        ArrayList<com.thinkup.expressad.foundation.o0.o0> arrayList2;
        this.oom = false;
        this.o0n = "";
        this.oo0 = 2;
        com.thinkup.expressad.foundation.o0.o0 o0Var = null;
        if (ooVar == null || ooVar.moo == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            com.thinkup.expressad.foundation.o0.o0 o0Var2 = ooVar.moo.get(0);
            o0Var2.n0(this.o0);
            this.omo = ooVar.n();
            if (o0Var2.mmm() != 99 && (!TextUtils.isEmpty(o0Var2.m()) || !TextUtils.isEmpty(o0Var2.n()))) {
                if (oom.o(o0Var2)) {
                    o0Var2.mn(oom.o(this.mo, o0Var2.on0o()) ? 1 : 2);
                }
                if (n0.o(this.mo, o0Var2)) {
                    arrayList.add(o0Var2);
                } else {
                    this.onm = com.thinkup.expressad.reward.o.o0.o;
                }
            }
        }
        if (arrayList != null && arrayList.size() > 0) {
            m0();
            arrayList.size();
            com.thinkup.expressad.foundation.o0.o0 o0Var3 = (com.thinkup.expressad.foundation.o0.o0) arrayList.get(0);
            if (TextUtils.isEmpty(o0Var3.m()) && (TextUtils.isEmpty(o0Var3.n()) || !o0Var3.n().contains("<MBTPLMARK>"))) {
                o0Var3.o(false);
                o0Var3.m(true);
            } else {
                o0Var3.o(true);
                o0Var3.m(false);
            }
            TUSplashView tUSplashView = this.mm;
            if (tUSplashView != null) {
                tUSplashView.setDynamicView(false);
            }
            if (o0Var3.mm()) {
                o0(o0Var3, 2);
            } else {
                TUSplashView tUSplashView2 = this.mm;
                if (tUSplashView2 != null) {
                    tUSplashView2.setSplashWebview();
                }
            }
            if (o0.o(this.mm, o0Var3)) {
                m(o0Var3, 2);
                return;
            }
            this.mm.clearResState();
            if (!TextUtils.isEmpty(o0Var3.m()) && !o0Var3.mm()) {
                this.om0 = new AnonymousClass5(o0Var3, 2);
                com.thinkup.expressad.foundation.on.on.o.oo ooVar2 = new com.thinkup.expressad.foundation.on.on.o.oo();
                ooVar2.m();
                ooVar2.o();
                ooVar2.o(o0Var3);
                ooVar2.o(o0Var3.oo0m() != null ? o0Var3.oo0m().o : 0);
                com.thinkup.expressad.videocommon.m.on.o().m(o0Var3.m(), (on.o) this.om0);
            }
            if (o0Var3.mm()) {
                return;
            }
            if (!TextUtils.isEmpty(o0Var3.n())) {
                com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass4(o0Var3, 2));
            }
            if (!TextUtils.isEmpty(o0Var3.mnm())) {
                this.oon = new AnonymousClass8(o0Var3);
                CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                copyOnWriteArrayList.add(o0Var3);
                com.thinkup.expressad.videocommon.m.n.o().o(this.o0, copyOnWriteArrayList, 297, this.oon);
                if (!com.thinkup.expressad.videocommon.m.n.o().o(297, this.o0, o0Var3.on0())) {
                    com.thinkup.expressad.videocommon.m.n.o().o0(this.o0);
                } else {
                    this.mm.setVideoReady(true);
                    m(o0Var3, 2);
                }
            }
            if (TextUtils.isEmpty(o0Var3.onoo())) {
                return;
            }
            o0(o0Var3, 2);
            return;
        }
        if (this.onm.contains("INSTALLED")) {
            nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.ooo, com.thinkup.expressad.reward.o.o0.o);
        } else {
            nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.o0);
        }
        if (ooVar != null && (arrayList2 = ooVar.moo) != null && arrayList2.size() != 0) {
            o0Var = ooVar.moo.get(0);
        }
        o(nVar, o0Var);
    }

    private List<com.thinkup.expressad.foundation.o0.o0> m(com.thinkup.expressad.foundation.o0.oo ooVar) {
        if (ooVar == null || ooVar.moo == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        com.thinkup.expressad.foundation.o0.o0 o0Var = ooVar.moo.get(0);
        o0Var.n0(this.o0);
        this.omo = ooVar.n();
        if (o0Var.mmm() != 99 && (!TextUtils.isEmpty(o0Var.m()) || !TextUtils.isEmpty(o0Var.n()))) {
            if (oom.o(o0Var)) {
                o0Var.mn(oom.o(this.mo, o0Var.on0o()) ? 1 : 2);
            }
            if (n0.o(this.mo, o0Var)) {
                arrayList.add(o0Var);
                return arrayList;
            }
            this.onm = com.thinkup.expressad.reward.o.o0.o;
        }
        return arrayList;
    }

    public static /* synthetic */ void m(oo ooVar, com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        if (o0Var.mm()) {
            m.o oVar = new m.o();
            oVar.m(ooVar.o0).o(ooVar.oo).o(ooVar.nn).o(o0Var).o(ooVar.o00).m0(ooVar.on0);
            try {
                if (!TextUtils.isEmpty(o0Var.m())) {
                    Uri uri = Uri.parse(o0Var.m());
                    String queryParameter = uri.getQueryParameter("hdbtn");
                    String queryParameter2 = uri.getQueryParameter("alecfc");
                    String queryParameter3 = uri.getQueryParameter("hdinfo");
                    String queryParameter4 = uri.getQueryParameter("shake_show");
                    String queryParameter5 = uri.getQueryParameter("shake_strength");
                    String queryParameter6 = uri.getQueryParameter("shake_time");
                    String queryParameter7 = uri.getQueryParameter("n_logo");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        oVar.m(Integer.parseInt(queryParameter));
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        oVar.n(Integer.parseInt(queryParameter2));
                    }
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        oVar.o0(Integer.parseInt(queryParameter3));
                    }
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        oVar.oo(Integer.parseInt(queryParameter4));
                    }
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        oVar.om(Integer.parseInt(queryParameter5));
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        oVar.on(Integer.parseInt(queryParameter6));
                    }
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        oVar.mo(Integer.parseInt(queryParameter7) == 0 ? 0 : 1);
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            n unused = n.o.o;
            o.o(ooVar.mm, new com.thinkup.expressad.splash.o.m(oVar), ooVar.new AnonymousClass6(o0Var, i));
        }
    }

    public static /* synthetic */ void n(oo ooVar, com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        if (ooVar.mm.isH5Ready()) {
            return;
        }
        ooVar.mm.setH5Ready(true);
        ooVar.m(o0Var, i);
    }

    private void o(long j) {
        this.onn.postDelayed(this.m00, j);
    }

    public final void o(com.thinkup.expressad.splash.o0.m mVar) {
        this.m0 = mVar;
    }

    private void o(com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        TUSplashView tUSplashView = this.mm;
        if (tUSplashView != null) {
            tUSplashView.setDynamicView(false);
        }
        if (o0Var.mm()) {
            o0(o0Var, i);
        } else {
            TUSplashView tUSplashView2 = this.mm;
            if (tUSplashView2 != null) {
                tUSplashView2.setSplashWebview();
            }
        }
        if (o0.o(this.mm, o0Var)) {
            m(o0Var, i);
            return;
        }
        this.mm.clearResState();
        if (!TextUtils.isEmpty(o0Var.m()) && !o0Var.mm()) {
            this.om0 = new AnonymousClass5(o0Var, i);
            com.thinkup.expressad.foundation.on.on.o.oo ooVar = new com.thinkup.expressad.foundation.on.on.o.oo();
            ooVar.m();
            ooVar.o();
            ooVar.o(o0Var);
            ooVar.o(o0Var.oo0m() != null ? o0Var.oo0m().o : 0);
            com.thinkup.expressad.videocommon.m.on.o().m(o0Var.m(), (on.o) this.om0);
        }
        if (o0Var.mm()) {
            return;
        }
        if (!TextUtils.isEmpty(o0Var.n())) {
            com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass4(o0Var, i));
        }
        if (!TextUtils.isEmpty(o0Var.mnm())) {
            this.oon = new AnonymousClass8(o0Var);
            CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(o0Var);
            com.thinkup.expressad.videocommon.m.n.o().o(this.o0, copyOnWriteArrayList, 297, this.oon);
            if (!com.thinkup.expressad.videocommon.m.n.o().o(297, this.o0, o0Var.on0())) {
                com.thinkup.expressad.videocommon.m.n.o().o0(this.o0);
            } else {
                this.mm.setVideoReady(true);
                m(o0Var, i);
            }
        }
        if (TextUtils.isEmpty(o0Var.onoo())) {
            return;
        }
        o0(o0Var, i);
    }

    public void o(com.thinkup.expressad.foundation.oo.n nVar, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (this.ooo) {
            this.ooo = false;
        } else {
            m(nVar, o0Var);
        }
    }

    private void o(String str, com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        on.n nVar = new on.n();
        nVar.n(this.o0);
        nVar.m(this.oo);
        nVar.o(o0Var);
        nVar.o(str);
        nVar.m(this.nn);
        nVar.o(this.o00);
        nVar.o(this.o);
        on.o.o.o(this.mm, nVar, new AnonymousClass7(o0Var, i));
    }

    private void o(String str, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.mm);
        nVar.o(str);
        o(nVar, o0Var);
    }

    private void o(com.thinkup.expressad.foundation.o0.oo ooVar, int i) {
        ArrayList arrayList;
        com.thinkup.expressad.foundation.oo.n nVar;
        ArrayList<com.thinkup.expressad.foundation.o0.o0> arrayList2;
        com.thinkup.expressad.foundation.o0.o0 o0Var = null;
        if (ooVar == null || ooVar.moo == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            com.thinkup.expressad.foundation.o0.o0 o0Var2 = ooVar.moo.get(0);
            o0Var2.n0(this.o0);
            this.omo = ooVar.n();
            if (o0Var2.mmm() != 99 && (!TextUtils.isEmpty(o0Var2.m()) || !TextUtils.isEmpty(o0Var2.n()))) {
                if (oom.o(o0Var2)) {
                    o0Var2.mn(oom.o(this.mo, o0Var2.on0o()) ? 1 : 2);
                }
                if (n0.o(this.mo, o0Var2)) {
                    arrayList.add(o0Var2);
                } else {
                    this.onm = com.thinkup.expressad.reward.o.o0.o;
                }
            }
        }
        if (arrayList != null && arrayList.size() > 0) {
            m0();
            arrayList.size();
            com.thinkup.expressad.foundation.o0.o0 o0Var3 = (com.thinkup.expressad.foundation.o0.o0) arrayList.get(0);
            if (TextUtils.isEmpty(o0Var3.m()) && (TextUtils.isEmpty(o0Var3.n()) || !o0Var3.n().contains("<MBTPLMARK>"))) {
                o0Var3.o(false);
                o0Var3.m(true);
            } else {
                o0Var3.o(true);
                o0Var3.m(false);
            }
            TUSplashView tUSplashView = this.mm;
            if (tUSplashView != null) {
                tUSplashView.setDynamicView(false);
            }
            if (o0Var3.mm()) {
                o0(o0Var3, i);
            } else {
                TUSplashView tUSplashView2 = this.mm;
                if (tUSplashView2 != null) {
                    tUSplashView2.setSplashWebview();
                }
            }
            if (o0.o(this.mm, o0Var3)) {
                m(o0Var3, i);
                return;
            }
            this.mm.clearResState();
            if (!TextUtils.isEmpty(o0Var3.m()) && !o0Var3.mm()) {
                this.om0 = new AnonymousClass5(o0Var3, i);
                com.thinkup.expressad.foundation.on.on.o.oo ooVar2 = new com.thinkup.expressad.foundation.on.on.o.oo();
                ooVar2.m();
                ooVar2.o();
                ooVar2.o(o0Var3);
                ooVar2.o(o0Var3.oo0m() != null ? o0Var3.oo0m().o : 0);
                com.thinkup.expressad.videocommon.m.on.o().m(o0Var3.m(), (on.o) this.om0);
            }
            if (o0Var3.mm()) {
                return;
            }
            if (!TextUtils.isEmpty(o0Var3.n())) {
                com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass4(o0Var3, i));
            }
            if (!TextUtils.isEmpty(o0Var3.mnm())) {
                this.oon = new AnonymousClass8(o0Var3);
                CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                copyOnWriteArrayList.add(o0Var3);
                com.thinkup.expressad.videocommon.m.n.o().o(this.o0, copyOnWriteArrayList, 297, this.oon);
                if (!com.thinkup.expressad.videocommon.m.n.o().o(297, this.o0, o0Var3.on0())) {
                    com.thinkup.expressad.videocommon.m.n.o().o0(this.o0);
                } else {
                    this.mm.setVideoReady(true);
                    m(o0Var3, i);
                }
            }
            if (TextUtils.isEmpty(o0Var3.onoo())) {
                return;
            }
            o0(o0Var3, i);
            return;
        }
        if (this.onm.contains("INSTALLED")) {
            nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.ooo, com.thinkup.expressad.reward.o.o0.o);
        } else {
            nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.o0);
        }
        if (ooVar != null && (arrayList2 = ooVar.moo) != null && arrayList2.size() != 0) {
            o0Var = ooVar.moo.get(0);
        }
        o(nVar, o0Var);
    }

    public static /* synthetic */ void o(oo ooVar, String str, com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
        on.n nVar = new on.n();
        nVar.n(ooVar.o0);
        nVar.m(ooVar.oo);
        nVar.o(o0Var);
        nVar.o(str);
        nVar.m(ooVar.nn);
        nVar.o(ooVar.o00);
        nVar.o(ooVar.o);
        on.o.o.o(ooVar.mm, nVar, ooVar.new AnonymousClass7(o0Var, i));
    }

    public static /* synthetic */ void o(oo ooVar, String str, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.mm);
        nVar.o(str);
        ooVar.o(nVar, o0Var);
    }
}
