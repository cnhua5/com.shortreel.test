package com.thinkup.expressad.videocommon.m;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.thinkup.core.common.res.m.o;
import com.thinkup.expressad.foundation.on.om.o0.m;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public class o implements Serializable {
    protected static final String m = "CampaignDownLoadTask";
    private static final int m0 = 1;
    private static final int mm = 3;
    private static final int mn = 4;
    private static final int mo = 2;
    private static final int n0 = 5;
    private static final String no = "errorMsg";
    public static final String o = "2000077";
    private static final long o0 = -510642107992871538L;
    private static final int o00 = 10010;
    private static final int om = 2000;
    private static final int oo = 1;
    private long m0m;
    private String m0n;
    private Context m0o;
    private com.thinkup.expressad.videocommon.o0.n mmm;
    private com.thinkup.expressad.videocommon.o0.n mmn;
    private long mmo;
    private String mnn;
    private String mom;
    nm n;
    private m.o n00;
    private boolean nn;
    private int no0;
    private String o0m;
    private String o0n;
    private int o0o;
    private ExecutorService om0;
    private Class omm;
    private Object omn;
    private o00 omo;
    private Class on0;
    private com.thinkup.expressad.foundation.o0.o0 onm;
    private String onn;
    private Object ono;
    private Runnable oo0;
    private o0 oon;
    private boolean on = false;
    private int nm = 1;
    private volatile int ooo = 0;
    private CopyOnWriteArrayList<o0> oom = new CopyOnWriteArrayList<>();
    private boolean m00 = false;
    private long mo0 = 0;
    private int moo = 0;
    private boolean mon = false;
    private boolean mm0 = false;
    private int mn0 = 100;
    private boolean mno = false;
    private boolean mnm = false;
    private int n0o = 1;
    private o0 n0m = new o0() { // from class: com.thinkup.expressad.videocommon.m.o.1
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.videocommon.m.o0
        public final void o(long j, int i) {
            if (o.this.m00) {
                return;
            }
            o.o(o.this, j, i);
        }
    };
    private Handler n0n = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.expressad.videocommon.m.o.2
        public AnonymousClass2(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                o oVar = o.this;
                o.o(oVar, oVar.mo0, o.this.ooo);
                return;
            }
            if (i == 2) {
                if (o.this.ooo != 2) {
                    o.this.ooo = 2;
                    o oVar2 = o.this;
                    o.o(oVar2, oVar2.mo0, o.this.ooo);
                    return;
                }
                return;
            }
            if (i == 3) {
                if (o.this.ooo == 4 || o.this.ooo == 2 || o.this.ooo == 5) {
                    return;
                }
                o.this.ooo = 4;
                o oVar3 = o.this;
                o.o(oVar3, oVar3.mo0, o.this.ooo);
                return;
            }
            if (i == 4) {
                o.this.ooo = 5;
                o.o0(o.this);
                o oVar4 = o.this;
                o.o(oVar4, oVar4.mo0, o.this.ooo);
                return;
            }
            if (i == 5) {
                o.this.m0();
            } else if (i == 10010 && message.obj != null) {
                o.o0n();
            }
        }
    };

    /* renamed from: com.thinkup.expressad.videocommon.m.o$1 */
    public class AnonymousClass1 implements o0 {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.videocommon.m.o0
        public final void o(long j, int i) {
            if (o.this.m00) {
                return;
            }
            o.o(o.this, j, i);
        }
    }

    /* renamed from: com.thinkup.expressad.videocommon.m.o$2 */
    public class AnonymousClass2 extends Handler {
        public AnonymousClass2(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                o oVar = o.this;
                o.o(oVar, oVar.mo0, o.this.ooo);
                return;
            }
            if (i == 2) {
                if (o.this.ooo != 2) {
                    o.this.ooo = 2;
                    o oVar2 = o.this;
                    o.o(oVar2, oVar2.mo0, o.this.ooo);
                    return;
                }
                return;
            }
            if (i == 3) {
                if (o.this.ooo == 4 || o.this.ooo == 2 || o.this.ooo == 5) {
                    return;
                }
                o.this.ooo = 4;
                o oVar3 = o.this;
                o.o(oVar3, oVar3.mo0, o.this.ooo);
                return;
            }
            if (i == 4) {
                o.this.ooo = 5;
                o.o0(o.this);
                o oVar4 = o.this;
                o.o(oVar4, oVar4.mo0, o.this.ooo);
                return;
            }
            if (i == 5) {
                o.this.m0();
            } else if (i == 10010 && message.obj != null) {
                o.o0n();
            }
        }
    }

    /* renamed from: com.thinkup.expressad.videocommon.m.o$3 */
    public class AnonymousClass3 extends o.m {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.core.common.res.m.o.m
        public final void o(o.C0555o c0555o) {
        }

        @Override // com.thinkup.core.common.res.m.o.m
        public final boolean o(int i, long j, long j2) {
            if (o.this.m0m != j2) {
                o.this.m0m = j2;
            }
            o oVar = o.this;
            o.o(oVar, j, oVar.ooo);
            if (i >= o.this.mn0) {
                o.this.on();
                o.this.o0o();
                return true;
            }
            if (o.this.ooo != 2 && o.this.ooo != 4) {
                return false;
            }
            int i2 = o.this.ooo == 4 ? 3 : 2;
            Message messageObtain = Message.obtain();
            messageObtain.what = i2;
            o.this.n0n.sendMessage(messageObtain);
            return true;
        }

        @Override // com.thinkup.core.common.res.m.o.m
        public final void o(String str, String str2) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            o.o(o.this, "errorCode:" + str + ",errorMsg:" + str2);
        }
    }

    public o(Context context, com.thinkup.expressad.foundation.o0.o0 o0Var, ExecutorService executorService, String str) {
        this.nn = false;
        if (context == null && o0Var == null) {
            return;
        }
        this.mmo = System.currentTimeMillis();
        this.m0o = com.thinkup.expressad.foundation.m.m.n().oo();
        this.onm = o0Var;
        this.onn = str;
        this.om0 = executorService;
        if (o0Var != null) {
            this.m0n = o0Var.mnm();
        }
        this.mnn = com.thinkup.expressad.foundation.m0.o00.o0(this.m0n);
        no.o();
        this.mom = no.o(this.m0n);
        this.nn = false;
        try {
            if (!TextUtils.isEmpty(this.m0n) && this.nm != 3) {
                om0();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static /* synthetic */ boolean o0(o oVar) {
        oVar.on = false;
        return false;
    }

    public static /* synthetic */ void o0n() {
        com.thinkup.expressad.foundation.m.m.n().oo();
    }

    private void om0() {
        com.thinkup.core.common.o.nm nmVarO;
        no.o();
        this.mom = no.o(this.m0n);
        File file = new File(this.mom);
        if (file.length() > 0) {
            this.mo0 = file.length();
        } else {
            this.mo0 = 0L;
        }
        if (this.m0m != 0 || (nmVarO = com.thinkup.core.common.o.nn.o().o(this.m0n)) == null) {
            return;
        }
        this.m0m = nmVarO.o0();
    }

    private static void omm() {
    }

    private void omn() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            if (this.omm == null || this.omn == null) {
                int i = com.thinkup.expressad.reward.m.o.o;
                this.omm = com.thinkup.expressad.reward.m.o.class;
                this.omn = com.thinkup.expressad.reward.m.o.class.newInstance();
                this.omm.getMethod("insertExcludeId", String.class, com.thinkup.expressad.foundation.o0.o0.class).invoke(this.omn, this.onn, this.onm);
            }
            if (this.on0 != null && this.ono != null) {
                return;
            }
            Class<?> cls = Class.forName("com.thinkup.expressad.atnative.controller.NativeController");
            this.on0 = cls;
            this.ono = cls.newInstance();
            this.on0.getMethod("insertExcludeId", String.class, com.thinkup.expressad.foundation.o0.o0.class).invoke(this.ono, this.onn, this.onm);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private o0 omo() {
        return this.n0m;
    }

    private static void on0() {
    }

    private static void onm() {
        com.thinkup.expressad.foundation.m.m.n().oo();
    }

    private String onn() {
        if (this.onm == null || TextUtils.isEmpty(this.onn) || TextUtils.isEmpty(this.onm.noo()) || TextUtils.isEmpty(this.onm.mnm())) {
            return "";
        }
        return "key=2000077&unit_id=" + this.onn + "&request_id=" + this.onm.noo() + "&request_id_notice=" + this.onm.non() + "&package_name=" + com.thinkup.expressad.foundation.m.m.n().m() + "&app_id=" + com.thinkup.expressad.foundation.m.m.n().om() + "&video_url=" + URLEncoder.encode(this.onm.mnm()) + "&process_size=" + this.mo0 + "&file_size=" + this.m0m + "&ready_rate=" + this.mn0 + "&cd_rate=" + this.o0o + "&cid=" + this.onm.on00() + "&type=" + this.ooo;
    }

    private void ono() {
        String str;
        Message messageObtain = Message.obtain();
        messageObtain.what = 10010;
        if (this.onm == null || TextUtils.isEmpty(this.onn) || TextUtils.isEmpty(this.onm.noo()) || TextUtils.isEmpty(this.onm.mnm())) {
            str = "";
        } else {
            str = "key=2000077&unit_id=" + this.onn + "&request_id=" + this.onm.noo() + "&request_id_notice=" + this.onm.non() + "&package_name=" + com.thinkup.expressad.foundation.m.m.n().m() + "&app_id=" + com.thinkup.expressad.foundation.m.m.n().om() + "&video_url=" + URLEncoder.encode(this.onm.mnm()) + "&process_size=" + this.mo0 + "&file_size=" + this.m0m + "&ready_rate=" + this.mn0 + "&cd_rate=" + this.o0o + "&cid=" + this.onm.on00() + "&type=" + this.ooo;
        }
        messageObtain.obj = str;
        this.n0n.sendMessage(messageObtain);
    }

    private void oo0() {
        try {
            if (!TextUtils.isEmpty(this.m0n) && this.nm != 3) {
                om0();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void oom() {
        if (this.mno) {
            return;
        }
        this.mno = true;
        com.thinkup.expressad.videocommon.o0.n nVar = this.mmm;
        if (nVar != null) {
            nVar.o(this.m0n);
        }
        com.thinkup.expressad.videocommon.o0.n nVar2 = this.mmn;
        if (nVar2 != null) {
            nVar2.o(this.m0n);
        }
    }

    private boolean oon() {
        return this.m00;
    }

    private void ooo() {
        if (this.n == null) {
            nm nmVar = new nm(this.m0n, this.mn0, this.n0o);
            this.n = nmVar;
            nmVar.o(new o.m() { // from class: com.thinkup.expressad.videocommon.m.o.3
                public AnonymousClass3() {
                }

                @Override // com.thinkup.core.common.res.m.o.m
                public final void o(o.C0555o c0555o) {
                }

                @Override // com.thinkup.core.common.res.m.o.m
                public final boolean o(int i, long j, long j2) {
                    if (o.this.m0m != j2) {
                        o.this.m0m = j2;
                    }
                    o oVar = o.this;
                    o.o(oVar, j, oVar.ooo);
                    if (i >= o.this.mn0) {
                        o.this.on();
                        o.this.o0o();
                        return true;
                    }
                    if (o.this.ooo != 2 && o.this.ooo != 4) {
                        return false;
                    }
                    int i2 = o.this.ooo == 4 ? 3 : 2;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i2;
                    o.this.n0n.sendMessage(messageObtain);
                    return true;
                }

                @Override // com.thinkup.core.common.res.m.o.m
                public final void o(String str, String str2) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
                    o.o(o.this, "errorCode:" + str + ",errorMsg:" + str2);
                }
            });
        }
    }

    public final void m0() {
        if (TextUtils.isEmpty(this.m0n)) {
            return;
        }
        if (this.ooo == 5) {
            oom();
            return;
        }
        if (this.nm == 3) {
            on();
            return;
        }
        if (this.mn0 == 0) {
            on();
            return;
        }
        om0();
        ooo();
        if (this.n != null) {
            this.ooo = 1;
            this.m00 = true;
            this.n.o();
        }
    }

    public final void mm() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        omn();
        this.ooo = 4;
    }

    public final int mn() {
        return this.ooo;
    }

    public final void mo() {
        om0();
        ooo();
        if (this.n != null) {
            this.ooo = 1;
            this.m00 = true;
            this.n.m();
        }
    }

    public final void n0() {
        this.ooo = 0;
    }

    public final com.thinkup.expressad.foundation.o0.o0 nm() {
        return this.onm;
    }

    public final void nn() {
        if (this.oom != null) {
            this.oom = null;
        }
    }

    public final String no() {
        if (this.nm == 3) {
            return "";
        }
        File file = new File(this.mom);
        try {
            return file.length() > 0 ? file.canRead() ? file.length() > 0 ? "" : "file length is 0 " : "file can not read " : "file is not exist ";
        } catch (Throwable th) {
            String message = th.getMessage();
            if (com.thinkup.expressad.m.o) {
                th.printStackTrace();
            }
            return message;
        }
    }

    public final long o00() {
        return this.mo0;
    }

    public final String o0m() {
        return this.o0m;
    }

    public final void o0o() {
        String str;
        Message messageObtain = Message.obtain();
        messageObtain.what = 10010;
        if (this.onm == null || TextUtils.isEmpty(this.onn) || TextUtils.isEmpty(this.onm.noo()) || TextUtils.isEmpty(this.onm.mnm())) {
            str = "";
        } else {
            str = "key=2000077&unit_id=" + this.onn + "&request_id=" + this.onm.noo() + "&request_id_notice=" + this.onm.non() + "&package_name=" + com.thinkup.expressad.foundation.m.m.n().m() + "&app_id=" + com.thinkup.expressad.foundation.m.m.n().om() + "&video_url=" + URLEncoder.encode(this.onm.mnm()) + "&process_size=" + this.mo0 + "&file_size=" + this.m0m + "&ready_rate=" + this.mn0 + "&cd_rate=" + this.o0o + "&cid=" + this.onm.on00() + "&type=" + this.ooo;
        }
        messageObtain.obj = str;
        this.n0n.sendMessage(messageObtain);
    }

    public final void m(int i) {
        this.o0o = i;
    }

    public final void n(int i) {
        this.n0o = i;
    }

    public final boolean o0() {
        return this.mm0;
    }

    public final long om() {
        return this.m0m;
    }

    public final void on() {
        Message messageObtain = Message.obtain();
        this.ooo = 5;
        messageObtain.what = 4;
        this.n0n.sendMessage(messageObtain);
    }

    public final String oo() {
        return this.mom;
    }

    public final boolean m() {
        return this.mnm;
    }

    public final long n() {
        return this.mmo;
    }

    public final void o0(int i) {
        this.mn0 = i;
    }

    public final void oo(int i) {
        this.no0 = i;
    }

    @SuppressLint({"MissingPermission"})
    private void n(String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        this.moo++;
        try {
            Context context = this.m0o;
            if (context != null) {
                Object systemService = context.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null && connectivityManager.getActiveNetworkInfo() != null) {
                    if (!connectivityManager.getActiveNetworkInfo().isAvailable()) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (this.moo <= 1) {
            this.n0n.sendEmptyMessageDelayed(5, 2000L);
            return;
        }
        omn();
        com.thinkup.expressad.videocommon.o0.n nVar = this.mmm;
        if (nVar != null) {
            nVar.o(str, this.m0n);
        }
        com.thinkup.expressad.videocommon.o0.n nVar2 = this.mmn;
        if (nVar2 != null) {
            nVar2.o(str, this.m0n);
        }
        this.ooo = 4;
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        this.n0n.sendMessage(messageObtain);
    }

    public final void m(boolean z) {
        this.mm0 = z;
    }

    public final void o(int i) {
        this.nm = i;
    }

    private void m(String str) {
        com.thinkup.expressad.videocommon.o0.n nVar = this.mmm;
        if (nVar != null) {
            nVar.o(str, this.m0n);
        }
        com.thinkup.expressad.videocommon.o0.n nVar2 = this.mmn;
        if (nVar2 != null) {
            nVar2.o(str, this.m0n);
        }
        this.ooo = 4;
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        this.n0n.sendMessage(messageObtain);
    }

    public final String o() {
        return this.m0n;
    }

    public final void o(boolean z) {
        if (!z) {
            this.nn = false;
        }
        this.mnm = z;
    }

    private static double o(double d, double d2, int i) throws IllegalAccessException {
        if (i >= 0) {
            return new BigDecimal(Double.toString(d)).divide(new BigDecimal(Double.toString(d2)), i, 4).doubleValue();
        }
        throw new IllegalAccessException("Accuracy cannot be less than 0");
    }

    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.onm = o0Var;
    }

    private void m(com.thinkup.expressad.videocommon.o0.n nVar) {
        this.mmn = nVar;
    }

    public final void o(com.thinkup.expressad.videocommon.o0.n nVar) {
        this.mmm = nVar;
    }

    private void m(o0 o0Var) {
        CopyOnWriteArrayList<o0> copyOnWriteArrayList = this.oom;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(o0Var);
        }
    }

    public final void o(o0 o0Var) {
        this.oon = o0Var;
    }

    private void o(long j, int i) {
        this.mo0 = j;
        int i2 = this.mn0;
        if (100 * j >= i2 * this.m0m && !this.mno && i != 4) {
            if (i2 == 100 && i != 5) {
                this.ooo = 5;
                return;
            }
            oom();
        }
        if (this.m00) {
            CopyOnWriteArrayList<o0> copyOnWriteArrayList = this.oom;
            if (copyOnWriteArrayList != null) {
                Iterator<o0> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    o0 next = it.next();
                    if (next != null) {
                        next.o(j, i);
                    }
                }
            }
            if (this.oon != null) {
                if (this.ooo == 5 || this.ooo == 4 || this.ooo == 2 || this.ooo == 6) {
                    this.oon.o(j, i);
                    this.oon = null;
                }
            }
        }
    }

    public final void o(String str) {
        this.o0m = str;
    }

    public static /* synthetic */ void o(o oVar, long j, int i) {
        oVar.mo0 = j;
        int i2 = oVar.mn0;
        if (100 * j >= i2 * oVar.m0m && !oVar.mno && i != 4) {
            if (i2 == 100 && i != 5) {
                oVar.ooo = 5;
                return;
            }
            oVar.oom();
        }
        if (oVar.m00) {
            CopyOnWriteArrayList<o0> copyOnWriteArrayList = oVar.oom;
            if (copyOnWriteArrayList != null) {
                Iterator<o0> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    o0 next = it.next();
                    if (next != null) {
                        next.o(j, i);
                    }
                }
            }
            if (oVar.oon != null) {
                if (oVar.ooo == 5 || oVar.ooo == 4 || oVar.ooo == 2 || oVar.ooo == 6) {
                    oVar.oon.o(j, i);
                    oVar.oon = null;
                }
            }
        }
    }

    public static /* synthetic */ void o(o oVar, String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        oVar.moo++;
        try {
            Context context = oVar.m0o;
            if (context != null) {
                Object systemService = context.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null && connectivityManager.getActiveNetworkInfo() != null) {
                    if (!connectivityManager.getActiveNetworkInfo().isAvailable()) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (oVar.moo <= 1) {
            oVar.n0n.sendEmptyMessageDelayed(5, 2000L);
            return;
        }
        oVar.omn();
        com.thinkup.expressad.videocommon.o0.n nVar = oVar.mmm;
        if (nVar != null) {
            nVar.o(str, oVar.m0n);
        }
        com.thinkup.expressad.videocommon.o0.n nVar2 = oVar.mmn;
        if (nVar2 != null) {
            nVar2.o(str, oVar.m0n);
        }
        oVar.ooo = 4;
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        oVar.n0n.sendMessage(messageObtain);
    }
}
