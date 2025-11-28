package com.thinkup.expressad.reward.m;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.expressad.foundation.m0.o00;
import com.thinkup.expressad.foundation.m0.om0;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.foundation.o0.oo;
import com.thinkup.expressad.videocommon.m.m0;
import com.thinkup.expressad.videocommon.m.n0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o implements com.thinkup.basead.om.n.n {
    public static final int m = 8;
    public static final int m0 = 1001002;
    public static String mm = null;
    public static final int n = 9;
    public static String n0 = "";
    public static final int o = 1;
    public static final int o0 = 16;
    private static final String o0n = "RewardVideoController";
    public static final int om = 17;
    public static final int on = 1001001;
    public static final int oo = 18;
    private static final int oo0 = 25;
    private int m0n;
    private boolean mmm;
    m mn;
    private int mo0;
    private int moo;
    private String n0m;
    private Queue<Integer> n0o;
    private CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> nmn;
    private List<com.thinkup.expressad.foundation.o0.o0> nn0;
    private com.thinkup.expressad.videocommon.oo.o om0;
    private volatile n omm;
    private String omn;
    private volatile com.thinkup.expressad.videocommon.o0.o omo;
    private String on0;
    private String onm;
    private String onn;
    private volatile String ono;
    private com.thinkup.expressad.reward.o.o0 oom;
    private com.thinkup.expressad.videocommon.oo.o0 oon;
    private Context ooo;
    private static ConcurrentHashMap<String, Integer> mnn = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, o0> no = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, String> n00 = new ConcurrentHashMap<>();
    private int m00 = 0;
    private int m0m = 2;
    private boolean mom = false;
    private boolean mon = false;
    private boolean mm0 = false;
    private boolean mmo = false;
    private boolean mmn = false;
    private ArrayList<Integer> mn0 = new ArrayList<>(7);
    private boolean mno = false;
    public volatile boolean mo = false;
    private final Object mnm = new Object();
    private com.thinkup.expressad.foundation.n.n n0n = null;
    private volatile boolean no0 = true;
    private volatile boolean noo = false;
    private volatile boolean nom = false;
    private volatile boolean non = false;
    private volatile boolean nm0 = false;
    private volatile boolean nmo = false;
    private volatile boolean nmm = false;
    volatile boolean nm = false;
    volatile boolean nn = false;
    volatile boolean o00 = false;
    volatile boolean o0o = false;
    volatile boolean o0m = false;
    private Handler m0o = new com.thinkup.expressad.reward.m.m(this);

    public class m implements com.thinkup.expressad.reward.o.m {
        private com.thinkup.expressad.reward.o.o0 m;
        private boolean n = true;
        private RunnableC0583o o0;

        public m(com.thinkup.expressad.reward.o.o0 o0Var) {
            this.m = o0Var;
        }

        private Runnable n() {
            return this.o0;
        }

        @Override // com.thinkup.expressad.reward.o.m
        public final void m() {
            RunnableC0583o runnableC0583o = this.o0;
            if (runnableC0583o != null) {
                runnableC0583o.o();
                o.this.m0o.removeCallbacks(this.o0);
            }
            if (o.this.omm != null) {
                n.o(o.this.omm, o.this.ono, o.this.on0);
            }
        }

        public final void o(RunnableC0583o runnableC0583o) {
            this.o0 = runnableC0583o;
        }

        @Override // com.thinkup.expressad.reward.o.m
        public final void o() {
            if (this.o0 != null) {
                o.this.m0o.removeCallbacks(this.o0);
            }
            if (o.this.omm != null) {
                o.this.omm.o(o.this.ono, o.this.on0);
            }
        }

        @Override // com.thinkup.expressad.reward.o.m
        public final void o(com.thinkup.expressad.foundation.oo.n nVar) {
            RunnableC0583o runnableC0583o = this.o0;
            if (runnableC0583o != null) {
                runnableC0583o.o();
                o.this.m0o.removeCallbacks(this.o0);
            }
            com.thinkup.expressad.reward.o.o0 o0Var = this.m;
            if (o0Var != null) {
                o0Var.o((com.thinkup.expressad.reward.o.m) null);
                this.m = null;
            }
            if (o.this.omm != null) {
                o.this.omm.o(nVar != null ? nVar.o() : "unknown reason");
            }
        }
    }

    public final class n {
        private static final String m = "RewardVideoController_Listener";
        private static final int o0 = 0;
        private static final int om = 2;
        private static final int on = 3;
        private static final int oo = 1;
        private volatile AtomicInteger m0;
        private String mm;
        private List<com.thinkup.expressad.foundation.o0.o0> mn;
        private Handler mo;
        private WeakReference<com.thinkup.expressad.videocommon.o0.o> n;
        private boolean n0;

        public /* synthetic */ n(o oVar, com.thinkup.expressad.videocommon.o0.o oVar2, Handler handler, String str, byte b) {
            this(oVar2, handler, str);
        }

        private void n(String str, String str2) {
            WeakReference<com.thinkup.expressad.videocommon.o0.o> weakReference = this.n;
            com.thinkup.expressad.videocommon.o0.o oVar = weakReference != null ? weakReference.get() : null;
            this.m0.get();
            boolean unused = o.this.nom;
            if ((this.m0.get() == 1 || this.m0.get() == 3) && this.mo != null) {
                if (o.this.nom) {
                    this.m0.get();
                    boolean unused2 = o.this.nom;
                    return;
                }
                this.m0.get();
                boolean unused3 = o.this.nom;
                o.m0(o.this);
                if (oVar != null) {
                    Message messageObtain = Message.obtain();
                    Bundle bundle = new Bundle();
                    bundle.putString(com.thinkup.expressad.m.omm, str);
                    bundle.putString("unit_id", str2);
                    bundle.putBoolean("is_cached_campaign", false);
                    messageObtain.setData(bundle);
                    messageObtain.obj = str2;
                    messageObtain.what = 17;
                    this.mo.sendMessage(messageObtain);
                }
            }
        }

        private int o() {
            return this.m0.get();
        }

        private void o0(String str, String str2) {
            this.m0.get();
            boolean unused = o.this.nom;
            WeakReference<com.thinkup.expressad.videocommon.o0.o> weakReference = this.n;
            com.thinkup.expressad.videocommon.o0.o oVar = weakReference != null ? weakReference.get() : null;
            if (this.mo != null) {
                if (o.this.nom) {
                    this.m0.get();
                    boolean unused2 = o.this.nom;
                    return;
                }
                this.m0.get();
                boolean unused3 = o.this.nom;
                o.m0(o.this);
                if (oVar != null) {
                    Message messageObtain = Message.obtain();
                    Bundle bundle = new Bundle();
                    bundle.putString(com.thinkup.expressad.m.omm, str);
                    bundle.putString("unit_id", str2);
                    bundle.putBoolean("is_cached_campaign", true);
                    messageObtain.setData(bundle);
                    messageObtain.obj = str2;
                    messageObtain.what = 17;
                    this.mo.sendMessage(messageObtain);
                }
            }
        }

        public final void m(String str, String str2) {
            Handler handler = this.mo;
            if (handler != null) {
                handler.removeMessages(o.m0);
            }
            this.m0.get();
            boolean unused = o.this.non;
            WeakReference<com.thinkup.expressad.videocommon.o0.o> weakReference = this.n;
            com.thinkup.expressad.videocommon.o0.o oVar = weakReference != null ? weakReference.get() : null;
            if (this.m0.get() == 2 || this.mo == null) {
                return;
            }
            if (this.m0.get() == 1) {
                this.m0.set(3);
            }
            if (o.this.non) {
                this.m0.get();
                boolean unused2 = o.this.non;
                return;
            }
            this.m0.get();
            boolean unused3 = o.this.non;
            o.mm(o.this);
            if (oVar != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(com.thinkup.expressad.m.omm, str);
                bundle.putString("unit_id", str2);
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 9;
                this.mo.sendMessage(messageObtain);
            }
            if (o.this.nm0) {
                this.m0.set(2);
            }
        }

        private n(com.thinkup.expressad.videocommon.o0.o oVar, Handler handler, String str) {
            this.n = new WeakReference<>(oVar);
            this.m0 = new AtomicInteger(0);
            this.mo = handler;
            this.mm = str;
        }

        private void o(int i) {
            this.m0.set(i);
        }

        public final void o(String str, String str2) {
            Handler handler = this.mo;
            if (handler != null) {
                handler.removeMessages(o.m0);
            }
            WeakReference<com.thinkup.expressad.videocommon.o0.o> weakReference = this.n;
            com.thinkup.expressad.videocommon.o0.o oVar = weakReference != null ? weakReference.get() : null;
            this.m0.get();
            boolean unused = o.this.non;
            if (this.m0.get() == 2 || this.mo == null) {
                return;
            }
            this.m0.set(2);
            if (!o.this.non) {
                this.m0.get();
                boolean unused2 = o.this.non;
                o.mm(o.this);
                if (oVar != null) {
                    Message messageObtain = Message.obtain();
                    Bundle bundle = new Bundle();
                    bundle.putString(com.thinkup.expressad.m.omm, str);
                    bundle.putString("unit_id", str2);
                    messageObtain.setData(bundle);
                    messageObtain.obj = str2;
                    messageObtain.what = 9;
                    this.mo.sendMessage(messageObtain);
                    return;
                }
                return;
            }
            this.m0.get();
            boolean unused3 = o.this.non;
        }

        private void n(String str) {
            WeakReference<com.thinkup.expressad.videocommon.o0.o> weakReference = this.n;
            if (weakReference != null) {
                weakReference.get();
            }
            if (this.mo != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 18;
                this.mo.sendMessage(messageObtain);
            }
        }

        private void o0(String str) {
            Handler handler;
            WeakReference<com.thinkup.expressad.videocommon.o0.o> weakReference = this.n;
            com.thinkup.expressad.videocommon.o0.o oVar = weakReference != null ? weakReference.get() : null;
            this.m0.get();
            boolean unused = o.this.nmo;
            if (this.m0.get() == 2 || (handler = this.mo) == null) {
                return;
            }
            if (handler != null) {
                o.nm(o.this);
                if (str.contains("resource load timeout")) {
                    o.n0(o.this);
                }
                if (o.this.nmo && o.this.nm0 && !o.this.non) {
                    this.m0.set(2);
                    if (oVar != null) {
                        this.m0.get();
                        boolean unused2 = o.this.nmo;
                        Message messageObtain = Message.obtain();
                        messageObtain.obj = str;
                        messageObtain.what = 16;
                        this.mo.sendMessage(messageObtain);
                        return;
                    }
                    return;
                }
                return;
            }
            this.m0.get();
            boolean unused3 = o.this.nmo;
        }

        public final void o(String str) {
            Handler handler = this.mo;
            if (handler != null) {
                handler.removeMessages(o.m0);
            }
            this.m0.get();
            boolean unused = o.this.nm0;
            WeakReference<com.thinkup.expressad.videocommon.o0.o> weakReference = this.n;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            if ((this.m0.get() == 1 || this.m0.get() == 3) && this.mo != null) {
                o.n0(o.this);
                if (!o.this.nmm || str.contains("resource load timeout")) {
                    o.nm(o.this);
                }
                if (o.this.non) {
                    this.m0.set(2);
                }
                if (o.this.nm0 && o.this.nmo && !o.this.non) {
                    this.m0.set(2);
                    this.m0.get();
                    boolean unused2 = o.this.nm0;
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = str;
                    messageObtain.what = 16;
                    this.mo.sendMessage(messageObtain);
                    return;
                }
                this.m0.get();
                boolean unused3 = o.this.nm0;
            }
        }

        private void m(String str) {
            this.m0.set(2);
            WeakReference<com.thinkup.expressad.videocommon.o0.o> weakReference = this.n;
            if (weakReference != null) {
                weakReference.get();
            }
            if (this.mo != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 18;
                this.mo.sendMessage(messageObtain);
            }
        }

        public static /* synthetic */ void m(n nVar) {
            nVar.m0.set(1);
        }

        private void o(boolean z) {
            this.n0 = z;
        }

        public static /* synthetic */ void o(n nVar, String str) {
            nVar.m0.set(2);
            WeakReference<com.thinkup.expressad.videocommon.o0.o> weakReference = nVar.n;
            if (weakReference != null) {
                weakReference.get();
            }
            if (nVar.mo != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 18;
                nVar.mo.sendMessage(messageObtain);
            }
        }

        public static /* synthetic */ int o(n nVar) {
            return nVar.m0.get();
        }

        public static /* synthetic */ void o(n nVar, String str, String str2) {
            WeakReference<com.thinkup.expressad.videocommon.o0.o> weakReference = nVar.n;
            com.thinkup.expressad.videocommon.o0.o oVar = weakReference != null ? weakReference.get() : null;
            nVar.m0.get();
            boolean unused = o.this.nom;
            if ((nVar.m0.get() == 1 || nVar.m0.get() == 3) && nVar.mo != null) {
                if (!o.this.nom) {
                    nVar.m0.get();
                    boolean unused2 = o.this.nom;
                    o.m0(o.this);
                    if (oVar != null) {
                        Message messageObtain = Message.obtain();
                        Bundle bundle = new Bundle();
                        bundle.putString(com.thinkup.expressad.m.omm, str);
                        bundle.putString("unit_id", str2);
                        bundle.putBoolean("is_cached_campaign", false);
                        messageObtain.setData(bundle);
                        messageObtain.obj = str2;
                        messageObtain.what = 17;
                        nVar.mo.sendMessage(messageObtain);
                        return;
                    }
                    return;
                }
                nVar.m0.get();
                boolean unused3 = o.this.nom;
            }
        }
    }

    /* renamed from: com.thinkup.expressad.reward.m.o$o, reason: collision with other inner class name */
    public class RunnableC0583o implements Runnable {
        private com.thinkup.expressad.reward.o.o0 m;
        private int n = 1;
        private boolean o0 = true;
        private boolean oo = false;

        public RunnableC0583o(com.thinkup.expressad.reward.o.o0 o0Var) {
            this.m = o0Var;
            if (o0Var != null) {
                o0Var.on(false);
            }
        }

        public final void o() {
            this.oo = true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.oo) {
                return;
            }
            com.thinkup.expressad.reward.o.o0 o0Var = this.m;
            if (o0Var != null) {
                o0Var.on(true);
            }
            o.this.m("v3 is timeout");
        }
    }

    public final class o0 extends com.thinkup.expressad.video.bt.module.m.n {
        private o o0;
        private int om;
        private Handler oo;

        public /* synthetic */ o0(o oVar, o oVar2, Handler handler, byte b) {
            this(oVar2, handler);
        }

        private void o0() {
            o.this.mn0.clear();
            this.o0 = null;
        }

        @Override // com.thinkup.expressad.video.bt.module.m.n, com.thinkup.expressad.video.bt.module.m.m0
        public final void m() {
            try {
                o oVar = this.o0;
                if (oVar == null || oVar.omo == null) {
                    return;
                }
                try {
                    this.o0.omo.o0();
                } catch (Exception e) {
                    if (com.thinkup.expressad.m.o) {
                        e.printStackTrace();
                    }
                }
                this.om = 5;
            } catch (Exception e2) {
                if (com.thinkup.expressad.m.o) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.thinkup.expressad.video.bt.module.m.n, com.thinkup.expressad.video.bt.module.m.m0
        public final void n() {
            try {
                o oVar = this.o0;
                if (oVar == null || oVar.omo == null) {
                    return;
                }
                try {
                    com.thinkup.expressad.videocommon.o0.o unused = this.o0.omo;
                    com.thinkup.expressad.foundation.om.m.o().m("_2", 2);
                } catch (Exception e) {
                    if (com.thinkup.expressad.m.o) {
                        e.printStackTrace();
                    }
                }
                this.om = 6;
            } catch (Exception e2) {
                if (com.thinkup.expressad.m.o) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.thinkup.expressad.video.bt.module.m.n, com.thinkup.expressad.video.bt.module.m.m0
        public final void o() {
            o.this.mo = false;
            try {
                o oVar = this.o0;
                if (oVar != null) {
                    oVar.mno = true;
                    if (this.o0.oom != null) {
                        this.o0.oom.nm = "";
                    }
                    this.m = true;
                    if (this.o0.omo != null) {
                        boolean unused = o.this.mon;
                        this.o0.omo.n();
                        this.om = 2;
                    }
                }
            } catch (Throwable th) {
                if (com.thinkup.expressad.m.o) {
                    th.printStackTrace();
                }
            }
        }

        private o0(o oVar, Handler handler) {
            this.om = 0;
            this.o0 = oVar;
            this.oo = handler;
        }

        @Override // com.thinkup.expressad.video.bt.module.m.n, com.thinkup.expressad.video.bt.module.m.m0
        public final void o(boolean z, com.thinkup.expressad.videocommon.n.n nVar) {
            try {
                o oVar = this.o0;
                if (oVar == null || oVar.omo == null) {
                    return;
                }
                if (nVar == null) {
                    nVar = com.thinkup.expressad.videocommon.n.n.m(this.o0.onn);
                }
                if (o.this.mon) {
                    o.this.o();
                }
                this.o0.omo.o(z, nVar.o(), nVar.m());
                this.om = 7;
                this.o0.mno = false;
                o.this.mn0.clear();
                this.o0 = null;
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.thinkup.expressad.video.bt.module.m.n, com.thinkup.expressad.video.bt.module.m.m0
        public final void o(String str) {
            o.this.mo = false;
            try {
                if (this.o0 != null) {
                    boolean unused = o.this.mon;
                    this.o0.mno = false;
                    this.n = true;
                    if (this.o0.omo != null) {
                        try {
                            if (o.this.nmn != null) {
                                o.this.nmn.size();
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            this.o0.omo.m(str);
                        } catch (Exception e) {
                            if (com.thinkup.expressad.m.o) {
                                e.printStackTrace();
                            }
                        }
                        this.om = 4;
                    }
                }
            } catch (Exception e2) {
                this.om = 0;
                if (com.thinkup.expressad.m.o) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.thinkup.expressad.video.bt.module.m.n, com.thinkup.expressad.video.bt.module.m.m0
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            try {
                o oVar = this.o0;
                if (oVar == null || oVar.omo == null) {
                    return;
                }
                try {
                    boolean unused = o.this.mon;
                    this.o0.omo.o(o0Var);
                } catch (Exception e) {
                    if (com.thinkup.expressad.m.o) {
                        e.printStackTrace();
                    }
                }
            } catch (Exception e2) {
                if (com.thinkup.expressad.m.o) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.thinkup.expressad.video.bt.module.m.n, com.thinkup.expressad.video.bt.module.m.m0
        public final void o(boolean z, int i) {
            try {
                o oVar = this.o0;
                if (oVar == null || oVar.omo == null) {
                    return;
                }
                this.o0.mno = false;
                try {
                    com.thinkup.expressad.videocommon.o0.o unused = this.o0.omo;
                } catch (Exception e) {
                    if (com.thinkup.expressad.m.o) {
                        e.printStackTrace();
                    }
                }
            } catch (Exception e2) {
                if (com.thinkup.expressad.m.o) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public static /* synthetic */ boolean m0(o oVar) {
        oVar.nom = true;
        return true;
    }

    public static /* synthetic */ boolean mm(o oVar) {
        oVar.non = true;
        return true;
    }

    public static /* synthetic */ boolean n0(o oVar) {
        oVar.nm0 = true;
        return true;
    }

    public static /* synthetic */ boolean nm(o oVar) {
        oVar.nmo = true;
        return true;
    }

    private static void no() {
    }

    @Override // com.thinkup.basead.om.n.n
    public boolean isReady() {
        try {
            o0m();
            if (!this.mon) {
                if (this.oom == null) {
                    o0o();
                }
                com.thinkup.expressad.reward.o.o0 o0Var = this.oom;
                if (o0Var != null) {
                    return o0Var.n();
                }
                return false;
            }
        } catch (Throwable th) {
            if (com.thinkup.expressad.m.o) {
                th.printStackTrace();
            }
        }
        return false;
    }

    private void m(boolean z) {
        this.mon = z;
    }

    private void n(boolean z) {
        this.mmn = z;
    }

    private String nm() {
        com.thinkup.expressad.reward.o.o0 o0Var = this.oom;
        return o0Var != null ? o0Var.n(this.mno) : "";
    }

    private static void nn() {
        o00.o();
    }

    private boolean o00() {
        if (this.oom == null) {
            o0o();
        }
        com.thinkup.expressad.reward.o.o0 o0Var = this.oom;
        if (o0Var != null) {
            return o0Var.n();
        }
        return false;
    }

    private boolean o0m() {
        try {
            if (this.n0n != null) {
                return false;
            }
            this.n0n = com.thinkup.expressad.foundation.n.n.o(o0n.m().on());
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static String o0n() {
        return "";
    }

    private void o0o() {
        com.thinkup.expressad.reward.o.o0 o0Var = new com.thinkup.expressad.reward.o.o0(this.ooo, this.ono, this.on0);
        this.oom = o0Var;
        o0Var.o(this.mom);
        this.oom.m(this.mon);
        if (this.mom) {
            this.oom.o(this.m0n, this.mo0, this.moo);
        }
        this.oom.o(this.oon);
    }

    public final com.thinkup.expressad.videocommon.o0.o m0() {
        return this.omo;
    }

    public final CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> mm() {
        return this.nmn;
    }

    public final List<com.thinkup.expressad.foundation.o0.o0> mn() {
        return this.nn0;
    }

    public final n mo() {
        return this.omm;
    }

    public final com.thinkup.expressad.reward.o.o0 n0() {
        return this.oom;
    }

    public final String o0() {
        return this.on0;
    }

    public final boolean om() {
        return this.mom;
    }

    public final boolean on() {
        return this.mon;
    }

    public final String oo() {
        return this.ono;
    }

    private static void m(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (concurrentHashMap = n00) == null || concurrentHashMap.containsKey(str)) {
            return;
        }
        n00.put(str, str2);
    }

    private void n(oo ooVar) {
        try {
            com.thinkup.expressad.reward.o.o0 o0Var = this.oom;
            if (o0Var == null || !this.on0.equals(o0Var.oo())) {
                com.thinkup.expressad.reward.o.o0 o0Var2 = new com.thinkup.expressad.reward.o.o0(this.ooo, this.ono, this.on0);
                this.oom = o0Var2;
                o0Var2.o(this.mom);
                this.oom.m(this.mon);
            }
            if (this.mom) {
                this.oom.o(this.m0n, this.mo0, this.moo);
            }
            this.oom.o(this.m0m);
            this.oom.o(this.oon);
            RunnableC0583o runnableC0583o = new RunnableC0583o(this.oom);
            m mVar = new m(this.oom);
            this.mn = mVar;
            mVar.o(runnableC0583o);
            this.oom.o(this.mn);
            this.oom.o(ooVar);
        } catch (Exception e) {
            m(e.getMessage());
        }
    }

    public final void o(boolean z) {
        this.mom = z;
    }

    public final void o(int i) {
        this.m0m = i;
    }

    private void o(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str)) {
            om0.o(this.ooo, "TU_ConfirmTitle" + this.on0, str.trim());
        }
        if (!TextUtils.isEmpty(str2)) {
            om0.o(this.ooo, "TU_ConfirmContent" + this.on0, str2.trim());
        }
        if (!TextUtils.isEmpty(str4)) {
            om0.o(this.ooo, "TU_CancelText" + this.on0, str4.trim());
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        om0.o(this.ooo, "TU_ConfirmText" + this.on0, str3.trim());
    }

    private void m(oo ooVar) {
        try {
            n(ooVar);
        } catch (Exception e) {
            try {
                m("load mv api error:" + e.getMessage());
            } catch (Exception e2) {
                m(com.thinkup.expressad.foundation.on.m.m.m);
                if (com.thinkup.expressad.m.o) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(String str) {
        if (this.omm != null) {
            this.nmo = true;
            this.omm.o(str);
        }
    }

    private void o(int i, int i2, int i3) throws JSONException {
        this.m0n = i;
        this.mo0 = i2;
        if (i2 == com.thinkup.expressad.foundation.on.o.mnoo) {
            this.moo = i3 < 0 ? 5 : i3;
        }
        if (i2 == com.thinkup.expressad.foundation.on.o.mno0) {
            this.moo = i3 < 0 ? 80 : i3;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ivRewardEnable", 1);
            jSONObject.put("ivRewardMode", i == com.thinkup.expressad.foundation.on.o.mn0m ? 0 : 1);
            jSONObject.put("ivRewardPlayValueMode", i2 == com.thinkup.expressad.foundation.on.o.mno0 ? 0 : 1);
            jSONObject.put("ivRewardPlayValue", i3);
            com.thinkup.expressad.om.m.o();
            com.thinkup.expressad.om.m.oo(this.on0, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    private com.thinkup.expressad.videocommon.n.m m(int i) {
        com.thinkup.expressad.videocommon.oo.o0 o0Var = this.oon;
        com.thinkup.expressad.videocommon.n.m mVar = null;
        if (o0Var != null) {
            int size = o0Var.m0n().size();
            for (int i2 = 0; i2 < size; i2++) {
                if (this.oon.m0n().get(i2).o() == i) {
                    mVar = this.oon.m0n().get(i2);
                }
            }
        }
        return mVar;
    }

    public final boolean n() {
        return this.mmm;
    }

    public final com.thinkup.expressad.videocommon.oo.o0 m() {
        return this.oon;
    }

    public static void o(String str, int i) {
        try {
            if (mnn == null || !omo.m(str)) {
                return;
            }
            mnn.put(str, Integer.valueOf(i));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int o(String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        Integer num;
        try {
            if (!omo.m(str) || (concurrentHashMap = mnn) == null || !concurrentHashMap.containsKey(str) || (num = mnn.get(str)) == null) {
                return 0;
            }
            return num.intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public final void o() {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (!this.mno || (concurrentHashMap = n00) == null || concurrentHashMap.containsKey(nm())) {
            return;
        }
        n00.remove(nm());
    }

    public final void o(com.thinkup.expressad.videocommon.o0.o oVar) {
        this.omo = oVar;
        this.omm = new n(this, oVar, this.m0o, this.on0, (byte) 0);
    }

    public final void o(String str, String str2) {
        try {
            this.ooo = o0n.m().on();
            this.on0 = str2;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            this.ono = str;
            this.om0 = com.thinkup.expressad.videocommon.oo.n.o().m();
            o00.m();
            n0.o().m();
            m0.o().m();
            com.thinkup.expressad.videocommon.oo.n.o().o(this.on0, this.mom);
            o00.m();
            if (this.n0n == null) {
                this.n0n = com.thinkup.expressad.foundation.n.n.o(o0n.m().on());
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void o(oo ooVar) {
        if (ooVar == null) {
            n.o(this.omm, com.thinkup.expressad.foundation.on.m.m.om);
            return;
        }
        if (this.omm != null && n.o(this.omm) == 3) {
            this.no0 = false;
        } else {
            this.no0 = true;
            n.m(this.omm);
        }
        this.mmm = true;
        this.m0o.removeMessages(on);
        this.non = false;
        this.nom = false;
        this.nm0 = false;
        this.nmo = false;
        com.thinkup.expressad.reward.o.n.o();
        try {
            this.oon = com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.on0, this.mom);
            if (!TextUtils.isEmpty(this.ono)) {
                this.oon.m(this.ono);
            }
            int iMno = this.oon.mno() * 1000;
            if (this.m0o != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = m0;
                this.m0o.sendMessageDelayed(messageObtain, iMno);
            }
            this.n0o = this.oon.mmn();
            try {
                n(ooVar);
            } catch (Exception e) {
                try {
                    m("load mv api error:" + e.getMessage());
                } catch (Exception e2) {
                    m(com.thinkup.expressad.foundation.on.m.m.m);
                    if (com.thinkup.expressad.m.o) {
                        e2.printStackTrace();
                    }
                }
            }
        } catch (Exception e3) {
            if (this.omm != null) {
                this.omm.o("load exception");
            }
            if (com.thinkup.expressad.m.o) {
                e3.printStackTrace();
            }
        }
    }

    private static List<com.thinkup.expressad.foundation.o0.o0> o(String str, List<com.thinkup.expressad.foundation.o0.o0> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0 && !TextUtils.isEmpty(str)) {
            for (com.thinkup.expressad.foundation.o0.o0 o0Var : list) {
                if (o0Var != null && str.equals(o0Var.ono())) {
                    arrayList.add(o0Var);
                }
            }
        }
        return arrayList;
    }

    private void o(Activity activity, String str, oom oomVar) {
        byte b = 0;
        try {
            if (this.oom == null) {
                o0o();
            }
            com.thinkup.expressad.reward.o.o0 o0Var = this.oom;
            if (o0Var != null && o0Var.n()) {
                o0 o0Var2 = new o0(this, this, this.m0o, b);
                no.put(this.on0, o0Var2);
                this.oom.o(activity, o0Var2, str, this.omn, this.m0m, this.onm, oomVar);
                this.mo = false;
                return;
            }
            this.mo = false;
            if (this.omo != null) {
                try {
                    this.omo.m("can't show because load is failed");
                } catch (Exception e) {
                    if (com.thinkup.expressad.m.o) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e2) {
            if (com.thinkup.expressad.m.o) {
                e2.getLocalizedMessage();
            }
            if (this.omo != null) {
                try {
                    this.omo.m("show exception");
                } catch (Exception unused) {
                    if (com.thinkup.expressad.m.o) {
                        e2.printStackTrace();
                    }
                }
            }
            this.mo = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(android.app.Activity r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, com.thinkup.core.common.on.oom r15) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.reward.m.o.o(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, com.thinkup.core.common.on.oom):void");
    }

    private static void o(boolean z, boolean z2) {
        try {
            ConcurrentHashMap<String, o0> concurrentHashMap = no;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
            if (z) {
                if (z2) {
                    com.thinkup.expressad.videocommon.o.o(287);
                } else {
                    com.thinkup.expressad.videocommon.o.m(287);
                }
            } else if (z2) {
                com.thinkup.expressad.videocommon.o.o(94);
            } else {
                com.thinkup.expressad.videocommon.o.m(94);
            }
            com.thinkup.expressad.videocommon.o.o();
            com.thinkup.expressad.videocommon.o.m();
        } catch (Throwable unused) {
        }
    }

    private static void o(boolean z, boolean z2, String str) {
        try {
            ConcurrentHashMap<String, o0> concurrentHashMap = no;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
            if (z) {
                if (z2) {
                    com.thinkup.expressad.videocommon.o.o(287);
                } else {
                    com.thinkup.expressad.videocommon.o.m(287);
                }
            } else if (z2) {
                com.thinkup.expressad.videocommon.o.o(94);
            } else {
                com.thinkup.expressad.videocommon.o.m(94);
            }
            com.thinkup.expressad.videocommon.o.n(str);
            com.thinkup.expressad.videocommon.o.m();
        } catch (Throwable unused) {
        }
    }
}
