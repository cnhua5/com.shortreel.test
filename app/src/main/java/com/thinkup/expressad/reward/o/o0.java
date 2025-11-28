package com.thinkup.expressad.reward.o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.foundation.o0.on;
import com.thinkup.expressad.foundation.on.o.om;
import com.thinkup.expressad.reward.o.n;
import com.thinkup.expressad.reward.o.oo;
import com.thinkup.expressad.reward.player.TURewardVideoActivity;
import com.thinkup.expressad.video.bt.module.m.m0;
import com.thinkup.expressad.videocommon.m.mm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public final class o0 implements o {
    public static final String m = "Offer list is empty";
    public static final int m0 = 3;
    public static final int mm = 5;
    private static final int mm0 = 9;
    private static final int mmm = 17;
    private static final int mmn = 5000;
    private static final int mmo = 16;
    public static final int mn = 6;
    private static final int mn0 = 30000;
    public static final int mo = 4;
    private static final int mon = 8;
    public static final int n0 = 7;
    public static final String o = "APP ALREADY INSTALLED";
    public static final String o0 = "1";
    public static final int om = 1;
    public static final int on = 2;
    public static final String oo = "1";
    private static final String oom = "RewardMVVideoAdapter";
    private String m00;
    private volatile m m0m;
    private Runnable m0n;
    private m0 m0o;
    private boolean mnn;
    private com.thinkup.expressad.videocommon.oo.o0 mo0;
    private boolean n00;
    private int n0m;
    private int n0n;
    private String nmo;
    private List<com.thinkup.expressad.foundation.o0.o0> nnm;
    private List<com.thinkup.expressad.foundation.o0.o0> nno;
    private int no0;
    private CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> nom;
    private com.thinkup.expressad.foundation.o0.oo noo;
    private String om0;
    private int omm;
    private int omn;
    private String omo;
    private int on0;
    private boolean onm;
    private String onn;
    private int ono;
    private Context oon;
    private boolean moo = false;
    private boolean mom = false;
    public Object n = new Object();
    private CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> mno = new CopyOnWriteArrayList<>();
    private int mnm = 2;
    private String n0o = "";
    private boolean non = false;
    public String no = "";
    public String nm = "";
    public String nn = "";
    private long nm0 = 0;
    private Handler nmm = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.expressad.reward.o.o0.1
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:274:0x01f8  */
        /* JADX WARN: Removed duplicated region for block: B:275:0x01fa  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void handleMessage(android.os.Message r9) {
            /*
                Method dump skipped, instructions count: 1030
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.reward.o.o0.AnonymousClass1.handleMessage(android.os.Message):void");
        }
    };
    boolean o00 = false;
    private long nmn = 0;
    volatile boolean o0o = false;
    volatile boolean o0m = false;
    volatile boolean o0n = false;
    volatile boolean oo0 = false;
    volatile boolean ooo = false;
    private String nn0 = "";
    private boolean nnn = false;

    /* renamed from: com.thinkup.expressad.reward.o.o0$1 */
    public class AnonymousClass1 extends Handler {
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message v) {
            /*
                Method dump skipped, instructions count: 1030
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.reward.o.o0.AnonymousClass1.handleMessage(android.os.Message):void");
        }
    }

    /* renamed from: com.thinkup.expressad.reward.o.o0$3 */
    public class AnonymousClass3 implements n.mo {
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 m;
        final /* synthetic */ int n;
        final /* synthetic */ boolean o;

        /* renamed from: com.thinkup.expressad.reward.o.o0$3$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ com.thinkup.expressad.foundation.oo.n o;

            public AnonymousClass1(com.thinkup.expressad.foundation.oo.n nVar) {
                nVar = nVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String unused = o0.this.om0;
                List unused2 = o0.this.nno;
                boolean unused3 = o0.this.n00;
                if (o0.this.nmm != null) {
                    o0.this.nmm.removeMessages(5);
                }
                if (o0.this.ooo || o0.this.m0m == null) {
                    return;
                }
                o0.this.ooo = true;
                com.thinkup.expressad.foundation.oo.n nVar = nVar;
                if (nVar != null) {
                    nVar.o("errorCode: 3202 errorMessage: temp resource download failed");
                }
                m mVar = o0.this.m0m;
                List unused4 = o0.this.nno;
                mVar.o(nVar);
            }
        }

        /* renamed from: com.thinkup.expressad.reward.o.o0$3$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ com.thinkup.expressad.foundation.oo.n o;

            public AnonymousClass2(com.thinkup.expressad.foundation.oo.n nVar) {
                nVar = nVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String unused = o0.this.om0;
                List unused2 = o0.this.nno;
                boolean unused3 = o0.this.n00;
                if (o0.this.nmm != null) {
                    o0.this.nmm.removeMessages(5);
                }
                if (o0.this.ooo || o0.this.m0m == null) {
                    return;
                }
                o0.this.ooo = true;
                com.thinkup.expressad.foundation.oo.n nVar = nVar;
                if (nVar != null) {
                    nVar.o("errorCode: 3203 errorMessage: tpl temp resource download failed");
                }
                m mVar = o0.this.m0m;
                List unused4 = o0.this.nno;
                mVar.o(nVar);
            }
        }

        public AnonymousClass3(boolean z, com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
            z = z;
            o0Var = o0Var;
            i = i;
        }

        @Override // com.thinkup.expressad.reward.o.n.mo
        public final void o(String str, String str2, String str3) {
        }

        @Override // com.thinkup.expressad.reward.o.n.mo
        public final void o(com.thinkup.expressad.foundation.oo.n nVar) {
            if (nVar != null) {
                nVar.o("errorCode: 3202 errorMessage: temp resource download failed");
            }
            if (!z && o0.this.m0m != null && o0.this.nmm != null) {
                if (o0Var.oo0n() == null || o0Var.oo0n().size() <= 0 || !o0Var.oo0n().contains(1)) {
                    o0.this.nmm.post(new Runnable() { // from class: com.thinkup.expressad.reward.o.o0.3.1
                        final /* synthetic */ com.thinkup.expressad.foundation.oo.n o;

                        public AnonymousClass1(com.thinkup.expressad.foundation.oo.n nVar2) {
                            nVar = nVar2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            String unused = o0.this.om0;
                            List unused2 = o0.this.nno;
                            boolean unused3 = o0.this.n00;
                            if (o0.this.nmm != null) {
                                o0.this.nmm.removeMessages(5);
                            }
                            if (o0.this.ooo || o0.this.m0m == null) {
                                return;
                            }
                            o0.this.ooo = true;
                            com.thinkup.expressad.foundation.oo.n nVar2 = nVar;
                            if (nVar2 != null) {
                                nVar2.o("errorCode: 3202 errorMessage: temp resource download failed");
                            }
                            m mVar = o0.this.m0m;
                            List unused4 = o0.this.nno;
                            mVar.o(nVar);
                        }
                    });
                    return;
                }
                return;
            }
            if (i == 1) {
                if (o0Var.oo0n() != null && o0Var.oo0n().size() > 0) {
                    if (o0Var.oo0n().contains(3)) {
                        return;
                    }
                    if (o0Var.o0m0().equals(o0Var.mo0()) && o0Var.oo0n().contains(2)) {
                        return;
                    }
                }
                if (o0.this.m0m == null || o0.this.nmm == null) {
                    return;
                }
                o0.this.nmm.post(new Runnable() { // from class: com.thinkup.expressad.reward.o.o0.3.2
                    final /* synthetic */ com.thinkup.expressad.foundation.oo.n o;

                    public AnonymousClass2(com.thinkup.expressad.foundation.oo.n nVar2) {
                        nVar = nVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        String unused = o0.this.om0;
                        List unused2 = o0.this.nno;
                        boolean unused3 = o0.this.n00;
                        if (o0.this.nmm != null) {
                            o0.this.nmm.removeMessages(5);
                        }
                        if (o0.this.ooo || o0.this.m0m == null) {
                            return;
                        }
                        o0.this.ooo = true;
                        com.thinkup.expressad.foundation.oo.n nVar2 = nVar;
                        if (nVar2 != null) {
                            nVar2.o("errorCode: 3203 errorMessage: tpl temp resource download failed");
                        }
                        m mVar = o0.this.m0m;
                        List unused4 = o0.this.nno;
                        mVar.o(nVar);
                    }
                });
            }
        }
    }

    /* renamed from: com.thinkup.expressad.reward.o.o0$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ com.thinkup.expressad.foundation.o0.oo o;

        public AnonymousClass5(com.thinkup.expressad.foundation.o0.oo ooVar) {
            this.o = ooVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList<com.thinkup.expressad.foundation.o0.o0> arrayList;
            com.thinkup.expressad.foundation.o0.oo ooVar = this.o;
            if (ooVar == null || (arrayList = ooVar.moo) == null || arrayList.size() <= 0) {
                return;
            }
            o0.o(o0.this, this.o.moo);
        }
    }

    public o0(Context context, String str, String str2) {
        try {
            this.oon = context.getApplicationContext();
            this.om0 = str2;
            this.omo = str;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void mo() {
    }

    private static void n0() {
    }

    private static void nm() {
    }

    private static void nn() {
    }

    private static void no() {
    }

    private static void o00() {
    }

    private void o0m() {
        try {
            if (omo.m(this.om0)) {
                com.thinkup.expressad.reward.m.o.o(this.om0, 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String o0n() {
        try {
            return omo.m(com.thinkup.expressad.reward.m.o.mm) ? com.thinkup.expressad.reward.m.o.mm : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private int o0o() {
        try {
            int iO = omo.m(this.om0) ? com.thinkup.expressad.reward.m.o.o(this.om0) : 0;
            com.thinkup.expressad.videocommon.oo.o0 o0Var = this.mo0;
            if (o0Var != null) {
                if (iO <= o0Var.onm()) {
                    return iO;
                }
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    private static void on() {
    }

    private static String oo0() {
        return "";
    }

    private static void oom() {
    }

    private static /* synthetic */ void oon() {
    }

    private static void ooo() {
        try {
            Map<String, Long> map = om.m0;
            if (map == null || map.size() <= 0) {
                return;
            }
            om.m0.clear();
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.thinkup.expressad.reward.o.o
    public final void m() {
    }

    @Override // com.thinkup.expressad.reward.o.o
    public final boolean o() {
        return false;
    }

    @Override // com.thinkup.expressad.reward.o.o
    public final void o0() {
    }

    private boolean m0() {
        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = this.nom;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return false;
        }
        return n(this.nom, !TextUtils.isEmpty(r0.o0m0()), this.nom.get(0).o0om());
    }

    private void mm() {
        Handler handler = this.nmm;
        if (handler != null) {
            handler.sendEmptyMessage(3);
        }
    }

    private static String mn() {
        return "";
    }

    public final String n(boolean z) {
        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayListO;
        com.thinkup.expressad.foundation.o0.o0 o0Var;
        if (!z) {
            return this.no;
        }
        if (TextUtils.isEmpty(this.nm) && (copyOnWriteArrayListO = com.thinkup.expressad.videocommon.m.n.o().o(this.om0)) != null && copyOnWriteArrayListO.size() > 0 && (o0Var = copyOnWriteArrayListO.get(0)) != null) {
            this.nm = o0Var.noo();
        }
        return this.nm;
    }

    public final boolean om(boolean z) {
        if (z) {
            List<com.thinkup.expressad.foundation.o0.o0> list = this.nnm;
            if (list == null || list.size() <= 0) {
                return false;
            }
            for (com.thinkup.expressad.foundation.o0.o0 o0Var : this.nnm) {
                if (o0Var != null) {
                    o0Var.nm(1);
                    if (o0Var.mm0() != null && !TextUtils.isEmpty(o0Var.mm0().oo())) {
                        mm.o().n(this.om0 + "_" + o0Var.noo() + "_" + o0Var.mm0().oo(), true);
                    }
                }
            }
            return true;
        }
        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = this.nom;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return false;
        }
        Iterator<com.thinkup.expressad.foundation.o0.o0> it = this.nom.iterator();
        while (it.hasNext()) {
            com.thinkup.expressad.foundation.o0.o0 next = it.next();
            if (next != null) {
                next.nm(1);
                if (next.mm0() != null && !TextUtils.isEmpty(next.mm0().oo())) {
                    mm.o().n(this.om0 + "_" + next.noo() + "_" + next.mm0().oo(), true);
                }
            }
        }
        return true;
    }

    public final String oo() {
        return this.om0;
    }

    public final void m(boolean z) {
        this.n00 = z;
    }

    public final void o0(boolean z) {
        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList;
        if (z || (copyOnWriteArrayList = this.nom) == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        com.thinkup.expressad.videocommon.o.o.o();
    }

    public final void on(boolean z) {
        this.nnn = z;
    }

    public final void oo(boolean z) {
        if (z) {
            List<com.thinkup.expressad.foundation.o0.o0> list = this.nnm;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (com.thinkup.expressad.foundation.o0.o0 o0Var : this.nnm) {
                if (o0Var != null) {
                    o0Var.nm(0);
                    if (o0Var.mm0() != null && !TextUtils.isEmpty(o0Var.mm0().oo())) {
                        mm.o().n(this.om0 + "_" + o0Var.noo() + "_" + o0Var.mm0().oo(), false);
                    }
                }
            }
            return;
        }
        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = this.nom;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        Iterator<com.thinkup.expressad.foundation.o0.o0> it = this.nom.iterator();
        while (it.hasNext()) {
            com.thinkup.expressad.foundation.o0.o0 next = it.next();
            if (next != null) {
                next.nm(0);
                if (next.mm0() != null && !TextUtils.isEmpty(next.mm0().oo())) {
                    mm.o().n(this.om0 + "_" + next.noo() + "_" + next.mm0().oo(), false);
                }
            }
        }
    }

    private void m(String str) {
        this.nn = str;
    }

    public final void o(boolean z) {
        this.mnn = z;
    }

    private boolean m(List<com.thinkup.expressad.foundation.o0.o0> list, boolean z, int i) {
        return n(list, z, i);
    }

    private void o(String str) {
        this.n0o = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x0124 A[Catch: all -> 0x000d, TryCatch #6 {all -> 0x000d, blocks: (B:109:0x0005, B:111:0x0009, B:115:0x0012, B:117:0x0016, B:119:0x001c, B:121:0x0023, B:123:0x0029, B:124:0x002c, B:126:0x0032, B:127:0x0043, B:131:0x004e, B:133:0x005a, B:135:0x0068, B:137:0x0070, B:139:0x0078, B:159:0x00fc, B:161:0x010b, B:163:0x0111, B:165:0x0117, B:169:0x0123, B:186:0x0169, B:170:0x0124, B:172:0x012c, B:174:0x0132, B:176:0x013c, B:181:0x0151, B:182:0x0156, B:184:0x0161, B:185:0x0165, B:179:0x0147, B:187:0x016d), top: B:199:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0161 A[Catch: all -> 0x000d, TryCatch #6 {all -> 0x000d, blocks: (B:109:0x0005, B:111:0x0009, B:115:0x0012, B:117:0x0016, B:119:0x001c, B:121:0x0023, B:123:0x0029, B:124:0x002c, B:126:0x0032, B:127:0x0043, B:131:0x004e, B:133:0x005a, B:135:0x0068, B:137:0x0070, B:139:0x0078, B:159:0x00fc, B:161:0x010b, B:163:0x0111, B:165:0x0117, B:169:0x0123, B:186:0x0169, B:170:0x0124, B:172:0x012c, B:174:0x0132, B:176:0x013c, B:181:0x0151, B:182:0x0156, B:184:0x0161, B:185:0x0165, B:179:0x0147, B:187:0x016d), top: B:199:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0165 A[Catch: all -> 0x000d, TryCatch #6 {all -> 0x000d, blocks: (B:109:0x0005, B:111:0x0009, B:115:0x0012, B:117:0x0016, B:119:0x001c, B:121:0x0023, B:123:0x0029, B:124:0x002c, B:126:0x0032, B:127:0x0043, B:131:0x004e, B:133:0x005a, B:135:0x0068, B:137:0x0070, B:139:0x0078, B:159:0x00fc, B:161:0x010b, B:163:0x0111, B:165:0x0117, B:169:0x0123, B:186:0x0169, B:170:0x0124, B:172:0x012c, B:174:0x0132, B:176:0x013c, B:181:0x0151, B:182:0x0156, B:184:0x0161, B:185:0x0165, B:179:0x0147, B:187:0x016d), top: B:199:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.concurrent.CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> o0(com.thinkup.expressad.foundation.o0.oo r9) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.reward.o.o0.o0(com.thinkup.expressad.foundation.o0.oo):java.util.concurrent.CopyOnWriteArrayList");
    }

    private void m(com.thinkup.expressad.foundation.o0.oo ooVar) {
        ArrayList<com.thinkup.expressad.foundation.o0.o0> arrayList;
        try {
            this.noo = ooVar;
            this.noo.om();
            com.thinkup.expressad.foundation.o0.oo ooVar2 = this.noo;
            if (ooVar2 != null && (arrayList = ooVar2.moo) != null) {
                arrayList.size();
            }
            com.thinkup.expressad.foundation.o0.oo ooVar3 = this.noo;
            this.noo = ooVar3;
            CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayListO0 = o0(ooVar3);
            this.noo = this.noo;
            this.noo.moo.size();
            this.nno = copyOnWriteArrayListO0;
            com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass5(this.noo));
            if (copyOnWriteArrayListO0.size() > 0) {
                copyOnWriteArrayListO0.size();
                Handler handler = this.nmm;
                if (handler != null) {
                    handler.sendEmptyMessage(3);
                }
                com.thinkup.expressad.foundation.o0.oo ooVar4 = this.noo;
                if (ooVar4 != null) {
                    String strN = ooVar4.n();
                    if (omo.m(strN)) {
                        com.thinkup.expressad.reward.m.o.mm = strN;
                    }
                }
                m(copyOnWriteArrayListO0);
                if (copyOnWriteArrayListO0.size() > 0) {
                    copyOnWriteArrayListO0.size();
                }
                com.thinkup.expressad.foundation.o0.o0 o0Var = copyOnWriteArrayListO0.get(0);
                this.nom = copyOnWriteArrayListO0;
                m(o0Var);
            } else {
                if (TextUtils.isEmpty(this.nn0)) {
                    this.nn0 = o;
                }
                int i = this.nn0.contains("INSTALL") ? com.thinkup.expressad.foundation.oo.m.ooo : com.thinkup.expressad.foundation.oo.m.o0;
                String str = this.nn0;
                if (this.nmm != null) {
                    if (TextUtils.isEmpty(str)) {
                        str = "load fail exception";
                    }
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 4;
                    messageObtain.obj = str;
                    messageObtain.arg1 = i;
                    messageObtain.arg2 = 3;
                    if (str.contains(on.mo)) {
                        this.nmm.sendMessageAtFrontOfQueue(messageObtain);
                    } else {
                        this.nmm.sendMessage(messageObtain);
                    }
                }
            }
            com.thinkup.expressad.foundation.o0.oo ooVar5 = this.noo;
            if (ooVar5 != null) {
                this.no = ooVar5.om();
            }
        } catch (Throwable th) {
            if (com.thinkup.expressad.m.o) {
                th.printStackTrace();
            }
            CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = this.nom;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.clear();
            }
            List<com.thinkup.expressad.foundation.o0.o0> list = this.nno;
            if (list != null) {
                list.clear();
            }
            this.o0o = false;
            this.o0m = false;
            synchronized (this.n) {
                try {
                    if (this.o0n) {
                        this.o0n = false;
                    }
                    this.ooo = false;
                    this.oo0 = false;
                    o("exception after load success", 0);
                    o0m();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void o(int i) {
        this.mnm = i;
    }

    public final void o(com.thinkup.expressad.videocommon.oo.o0 o0Var) {
        try {
            this.mo0 = o0Var;
            if (o0Var == null || o0Var.n00() * 1000 == com.thinkup.expressad.foundation.on.o.mn0o) {
                return;
            }
            com.thinkup.expressad.foundation.on.o.mn0o = this.mo0.n00() * 1000;
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public boolean n(List<com.thinkup.expressad.foundation.o0.o0> list, boolean z, int i) {
        if (list != null && list.size() > 0) {
            com.thinkup.expressad.foundation.o0.o0 o0Var = list.get(0);
            if (com.thinkup.expressad.videocommon.m.n.o().m(this.om0, this.n00, list.size(), z, i, list)) {
                if (z) {
                    if (o0Var.mm()) {
                        return true;
                    }
                    if (o0Var.oo0n() != null && o0Var.oo0n().size() > 0) {
                        if (o0Var.oo0n().contains(3)) {
                            return true;
                        }
                        if (o0Var.o0m0().equals(o0Var.mo0()) && o0Var.oo0n().contains(2)) {
                            return true;
                        }
                    }
                    if (mm.o().o0(this.om0 + "_" + o0Var.noo() + "_" + o0Var.o0m0())) {
                        return true;
                    }
                } else {
                    if (o0Var != null && o0Var.mm()) {
                        return true;
                    }
                    if ((o0Var == null || o0Var.oo0n() == null || o0Var.oo0n().size() <= 0 || !o0Var.oo0n().contains(1)) && o0Var != null && o0Var.mm0() != null && !TextUtils.isEmpty(o0Var.mm0().oo())) {
                        if (mm.o().o0(this.om0 + "_" + o0Var.noo() + "_" + o0Var.mm0().oo())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: com.thinkup.expressad.reward.o.o0$4 */
    public class AnonymousClass4 implements n.mo {
        final /* synthetic */ boolean m;
        final /* synthetic */ int n;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        public AnonymousClass4(com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z, int i) {
            this.o = o0Var;
            this.m = z;
            this.n = i;
        }

        @Override // com.thinkup.expressad.reward.o.n.mo
        public final void o(String str, String str2, String str3) {
            o0.this.o0m = true;
            if (!o0.this.o0o || o0.this.o0n || o0.this.nmm == null) {
                boolean z = o0.this.o0o;
                boolean z2 = o0.this.o0n;
                return;
            }
            synchronized (o0.this.n) {
                try {
                    if (o0.this.o0n) {
                        return;
                    }
                    o0.this.o0n = true;
                    o0.this.nmm.post(new Runnable() { // from class: com.thinkup.expressad.reward.o.o0.4.1
                        final /* synthetic */ String m;
                        final /* synthetic */ String n;
                        final /* synthetic */ String o;

                        public AnonymousClass1(String str32, String str4, String str22) {
                            str = str32;
                            str = str4;
                            str = str22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            n nVar = n.no.o;
                            boolean z3 = o0.this.non;
                            Handler handler = o0.this.nmm;
                            boolean z4 = o0.this.mnn;
                            boolean z5 = o0.this.n00;
                            String str4 = str;
                            AnonymousClass4.this.o.non();
                            String str5 = str;
                            String str6 = str;
                            String strO0m0 = AnonymousClass4.this.o.o0m0();
                            int i = o0.this.mnm;
                            AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                            nVar.o(z3, handler, z4, z5, str4, str5, str6, strO0m0, i, anonymousClass4.o, o0.this.nom, com.thinkup.expressad.videocommon.m.on.o().m(AnonymousClass4.this.o.o0m0()), str, o0.this.mo0, new n.mm() { // from class: com.thinkup.expressad.reward.o.o0.4.1.1
                                public C05871() {
                                }

                                @Override // com.thinkup.expressad.reward.o.n.mm
                                public final void o() {
                                    o0 o0Var = o0.this;
                                    CopyOnWriteArrayList copyOnWriteArrayList = o0Var.nom;
                                    AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                                    if (!o0Var.o(copyOnWriteArrayList, anonymousClass42.m, anonymousClass42.n)) {
                                        List unused = o0.this.nno;
                                        boolean unused2 = o0.this.n00;
                                        if (o0.this.nmm != null) {
                                            o0.this.nmm.removeMessages(5);
                                        }
                                        if (o0.this.m0m == null || o0.this.ooo) {
                                            return;
                                        }
                                        o0.this.ooo = true;
                                        com.thinkup.expressad.foundation.oo.n nVarO = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.mo, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                        m mVar = o0.this.m0m;
                                        List unused3 = o0.this.nno;
                                        mVar.o(nVarO);
                                        return;
                                    }
                                    String str7 = o0.this.om0;
                                    List unused4 = o0.this.nno;
                                    List list = o0.this.nnm;
                                    boolean unused5 = o0.this.n00;
                                    o0.o(str7, list);
                                    if (o0.this.nmm != null) {
                                        o0.this.nmm.removeMessages(5);
                                    }
                                    if (o0.this.m0m == null || o0.this.oo0) {
                                        return;
                                    }
                                    o0.this.oo0 = true;
                                    TextUtils.isEmpty(o0.this.om0);
                                    m mVar2 = o0.this.m0m;
                                    CopyOnWriteArrayList unused6 = o0.this.nom;
                                    mVar2.o();
                                }

                                @Override // com.thinkup.expressad.reward.o.n.mm
                                public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                                    List unused = o0.this.nno;
                                    boolean unused2 = o0.this.n00;
                                    if (o0.this.nmm != null) {
                                        o0.this.nmm.removeMessages(5);
                                    }
                                    if (o0.this.m0m == null || o0.this.ooo) {
                                        return;
                                    }
                                    o0.this.ooo = true;
                                    m mVar = o0.this.m0m;
                                    List unused3 = o0.this.nno;
                                    mVar.o(nVar2);
                                }
                            });
                        }

                        /* renamed from: com.thinkup.expressad.reward.o.o0$4$1$1 */
                        public class C05871 implements n.mm {
                            public C05871() {
                            }

                            @Override // com.thinkup.expressad.reward.o.n.mm
                            public final void o() {
                                o0 o0Var = o0.this;
                                CopyOnWriteArrayList copyOnWriteArrayList = o0Var.nom;
                                AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                                if (!o0Var.o(copyOnWriteArrayList, anonymousClass42.m, anonymousClass42.n)) {
                                    List unused = o0.this.nno;
                                    boolean unused2 = o0.this.n00;
                                    if (o0.this.nmm != null) {
                                        o0.this.nmm.removeMessages(5);
                                    }
                                    if (o0.this.m0m == null || o0.this.ooo) {
                                        return;
                                    }
                                    o0.this.ooo = true;
                                    com.thinkup.expressad.foundation.oo.n nVarO = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.mo, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                    m mVar = o0.this.m0m;
                                    List unused3 = o0.this.nno;
                                    mVar.o(nVarO);
                                    return;
                                }
                                String str7 = o0.this.om0;
                                List unused4 = o0.this.nno;
                                List list = o0.this.nnm;
                                boolean unused5 = o0.this.n00;
                                o0.o(str7, list);
                                if (o0.this.nmm != null) {
                                    o0.this.nmm.removeMessages(5);
                                }
                                if (o0.this.m0m == null || o0.this.oo0) {
                                    return;
                                }
                                o0.this.oo0 = true;
                                TextUtils.isEmpty(o0.this.om0);
                                m mVar2 = o0.this.m0m;
                                CopyOnWriteArrayList unused6 = o0.this.nom;
                                mVar2.o();
                            }

                            @Override // com.thinkup.expressad.reward.o.n.mm
                            public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                                List unused = o0.this.nno;
                                boolean unused2 = o0.this.n00;
                                if (o0.this.nmm != null) {
                                    o0.this.nmm.removeMessages(5);
                                }
                                if (o0.this.m0m == null || o0.this.ooo) {
                                    return;
                                }
                                o0.this.ooo = true;
                                m mVar = o0.this.m0m;
                                List unused3 = o0.this.nno;
                                mVar.o(nVar2);
                            }
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.thinkup.expressad.reward.o.n.mo
        public final void o(com.thinkup.expressad.foundation.oo.n nVar) {
            if (o0.this.nno.get(0) != null) {
                o0.this.nno.size();
            }
            if (this.o.oo0n() != null && this.o.oo0n().size() > 0) {
                if (this.o.oo0n().contains(3)) {
                    return;
                }
                if (this.o.o0m0().equals(this.o.mo0()) && this.o.oo0n().contains(2)) {
                    return;
                }
            }
            o0.this.o0m = false;
            String unused = o0.this.om0;
            List unused2 = o0.this.nno;
            boolean unused3 = o0.this.n00;
            if (o0.this.nmm != null) {
                o0.this.nmm.removeMessages(5);
            }
            if (o0.this.m0m == null || o0.this.ooo) {
                return;
            }
            o0.this.ooo = true;
            if (nVar != null) {
                nVar.o("errorCode: 3203 errorMessage: tpl temp resource download failed");
            }
            m mVar = o0.this.m0m;
            List unused4 = o0.this.nno;
            mVar.o(nVar);
        }

        /* renamed from: com.thinkup.expressad.reward.o.o0$4$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ String m;
            final /* synthetic */ String n;
            final /* synthetic */ String o;

            public AnonymousClass1(String str32, String str4, String str22) {
                str = str32;
                str = str4;
                str = str22;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n nVar = n.no.o;
                boolean z3 = o0.this.non;
                Handler handler = o0.this.nmm;
                boolean z4 = o0.this.mnn;
                boolean z5 = o0.this.n00;
                String str4 = str;
                AnonymousClass4.this.o.non();
                String str5 = str;
                String str6 = str;
                String strO0m0 = AnonymousClass4.this.o.o0m0();
                int i = o0.this.mnm;
                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                nVar.o(z3, handler, z4, z5, str4, str5, str6, strO0m0, i, anonymousClass4.o, o0.this.nom, com.thinkup.expressad.videocommon.m.on.o().m(AnonymousClass4.this.o.o0m0()), str, o0.this.mo0, new n.mm() { // from class: com.thinkup.expressad.reward.o.o0.4.1.1
                    public C05871() {
                    }

                    @Override // com.thinkup.expressad.reward.o.n.mm
                    public final void o() {
                        o0 o0Var = o0.this;
                        CopyOnWriteArrayList copyOnWriteArrayList = o0Var.nom;
                        AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                        if (!o0Var.o(copyOnWriteArrayList, anonymousClass42.m, anonymousClass42.n)) {
                            List unused = o0.this.nno;
                            boolean unused2 = o0.this.n00;
                            if (o0.this.nmm != null) {
                                o0.this.nmm.removeMessages(5);
                            }
                            if (o0.this.m0m == null || o0.this.ooo) {
                                return;
                            }
                            o0.this.ooo = true;
                            com.thinkup.expressad.foundation.oo.n nVarO = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.mo, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                            m mVar = o0.this.m0m;
                            List unused3 = o0.this.nno;
                            mVar.o(nVarO);
                            return;
                        }
                        String str7 = o0.this.om0;
                        List unused4 = o0.this.nno;
                        List list = o0.this.nnm;
                        boolean unused5 = o0.this.n00;
                        o0.o(str7, list);
                        if (o0.this.nmm != null) {
                            o0.this.nmm.removeMessages(5);
                        }
                        if (o0.this.m0m == null || o0.this.oo0) {
                            return;
                        }
                        o0.this.oo0 = true;
                        TextUtils.isEmpty(o0.this.om0);
                        m mVar2 = o0.this.m0m;
                        CopyOnWriteArrayList unused6 = o0.this.nom;
                        mVar2.o();
                    }

                    @Override // com.thinkup.expressad.reward.o.n.mm
                    public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                        List unused = o0.this.nno;
                        boolean unused2 = o0.this.n00;
                        if (o0.this.nmm != null) {
                            o0.this.nmm.removeMessages(5);
                        }
                        if (o0.this.m0m == null || o0.this.ooo) {
                            return;
                        }
                        o0.this.ooo = true;
                        m mVar = o0.this.m0m;
                        List unused3 = o0.this.nno;
                        mVar.o(nVar2);
                    }
                });
            }

            /* renamed from: com.thinkup.expressad.reward.o.o0$4$1$1 */
            public class C05871 implements n.mm {
                public C05871() {
                }

                @Override // com.thinkup.expressad.reward.o.n.mm
                public final void o() {
                    o0 o0Var = o0.this;
                    CopyOnWriteArrayList copyOnWriteArrayList = o0Var.nom;
                    AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                    if (!o0Var.o(copyOnWriteArrayList, anonymousClass42.m, anonymousClass42.n)) {
                        List unused = o0.this.nno;
                        boolean unused2 = o0.this.n00;
                        if (o0.this.nmm != null) {
                            o0.this.nmm.removeMessages(5);
                        }
                        if (o0.this.m0m == null || o0.this.ooo) {
                            return;
                        }
                        o0.this.ooo = true;
                        com.thinkup.expressad.foundation.oo.n nVarO = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.mo, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                        m mVar = o0.this.m0m;
                        List unused3 = o0.this.nno;
                        mVar.o(nVarO);
                        return;
                    }
                    String str7 = o0.this.om0;
                    List unused4 = o0.this.nno;
                    List list = o0.this.nnm;
                    boolean unused5 = o0.this.n00;
                    o0.o(str7, list);
                    if (o0.this.nmm != null) {
                        o0.this.nmm.removeMessages(5);
                    }
                    if (o0.this.m0m == null || o0.this.oo0) {
                        return;
                    }
                    o0.this.oo0 = true;
                    TextUtils.isEmpty(o0.this.om0);
                    m mVar2 = o0.this.m0m;
                    CopyOnWriteArrayList unused6 = o0.this.nom;
                    mVar2.o();
                }

                @Override // com.thinkup.expressad.reward.o.n.mm
                public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                    List unused = o0.this.nno;
                    boolean unused2 = o0.this.n00;
                    if (o0.this.nmm != null) {
                        o0.this.nmm.removeMessages(5);
                    }
                    if (o0.this.m0m == null || o0.this.ooo) {
                        return;
                    }
                    o0.this.ooo = true;
                    m mVar = o0.this.m0m;
                    List unused3 = o0.this.nno;
                    mVar.o(nVar2);
                }
            }
        }
    }

    public final boolean o(List<com.thinkup.expressad.foundation.o0.o0> list, boolean z, int i) {
        return n(list, z, i);
    }

    private static boolean o(List<com.thinkup.expressad.foundation.o0.o0> list, String str, boolean z, int i) {
        if (list != null && list.size() > 0) {
            com.thinkup.expressad.foundation.o0.o0 o0Var = list.get(0);
            if (com.thinkup.expressad.videocommon.m.n.o().m(str, false, list.size(), z, i, list)) {
                if (z) {
                    if (o0Var.mm()) {
                        return true;
                    }
                    if (o0Var.oo0n() != null && o0Var.oo0n().size() > 0) {
                        if (o0Var.oo0n().contains(3)) {
                            return true;
                        }
                        if (o0Var.o0m0().equals(o0Var.mo0()) && o0Var.oo0n().contains(2)) {
                            return true;
                        }
                    }
                    if (mm.o().o0(str + "_" + o0Var.noo() + "_" + o0Var.o0m0())) {
                        return true;
                    }
                } else {
                    if (o0Var != null && o0Var.mm()) {
                        return true;
                    }
                    if ((o0Var.oo0n() == null || o0Var.oo0n().size() <= 0 || !o0Var.oo0n().contains(1)) && o0Var.mm0() != null && !TextUtils.isEmpty(o0Var.mm0().oo())) {
                        if (mm.o().o0(str + "_" + o0Var.noo() + "_" + o0Var.mm0().oo())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> om() {
        return this.nom;
    }

    /* renamed from: com.thinkup.expressad.reward.o.o0$2 */
    public class AnonymousClass2 implements n.InterfaceC0584n {
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 m;
        final /* synthetic */ int n;
        final /* synthetic */ boolean o;

        /* renamed from: com.thinkup.expressad.reward.o.o0$2$3 */
        public class AnonymousClass3 implements Runnable {
            final /* synthetic */ com.thinkup.expressad.foundation.oo.n m;
            final /* synthetic */ CopyOnWriteArrayList o;

            public AnonymousClass3(CopyOnWriteArrayList copyOnWriteArrayList, com.thinkup.expressad.foundation.oo.n nVar) {
                copyOnWriteArrayList = copyOnWriteArrayList;
                nVar = nVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String unused = o0.this.om0;
                boolean unused2 = o0.this.n00;
                if (o0.this.nmm != null) {
                    o0.this.nmm.removeMessages(5);
                }
                if (o0.this.ooo || o0.this.m0m == null) {
                    return;
                }
                o0.this.ooo = true;
                o0.this.m0m.o(nVar);
            }
        }

        public AnonymousClass2(boolean z, com.thinkup.expressad.foundation.o0.o0 o0Var, int i) {
            this.o = z;
            this.m = o0Var;
            this.n = i;
        }

        @Override // com.thinkup.expressad.reward.o.n.InterfaceC0584n
        public final void o(String str, String str2, String str3, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList) {
            copyOnWriteArrayList.size();
            o0.this.o0o = true;
            if (this.o) {
                if (!o0.this.o0m || o0.this.o0n || o0.this.nmm == null) {
                    boolean z = o0.this.o0m;
                    boolean z2 = o0.this.o0n;
                    return;
                }
                synchronized (o0.this.n) {
                    try {
                        if (o0.this.o0n) {
                            return;
                        }
                        o0.this.o0n = true;
                        o0.this.nmm.post(new Runnable() { // from class: com.thinkup.expressad.reward.o.o0.2.2
                            final /* synthetic */ String m;
                            final /* synthetic */ CopyOnWriteArrayList n;
                            final /* synthetic */ String o;

                            public RunnableC05862(String str32, String str22, CopyOnWriteArrayList copyOnWriteArrayList2) {
                                str = str32;
                                str = str22;
                                copyOnWriteArrayList = copyOnWriteArrayList2;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                n nVar = n.no.o;
                                boolean z3 = o0.this.non;
                                Handler handler = o0.this.nmm;
                                boolean z4 = o0.this.mnn;
                                boolean z5 = o0.this.n00;
                                String str4 = str;
                                AnonymousClass2.this.m.non();
                                String str5 = o0.this.omo;
                                String str6 = str;
                                String strO0m0 = AnonymousClass2.this.m.o0m0();
                                int i = o0.this.mnm;
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                nVar.o(z3, handler, z4, z5, str4, str5, str6, strO0m0, i, anonymousClass2.m, o0.this.nom, com.thinkup.expressad.videocommon.m.on.o().m(AnonymousClass2.this.m.o0m0()), str, o0.this.mo0, new n.mm() { // from class: com.thinkup.expressad.reward.o.o0.2.2.1
                                    public AnonymousClass1() {
                                    }

                                    @Override // com.thinkup.expressad.reward.o.n.mm
                                    public final void o() {
                                        o0 o0Var = o0.this;
                                        CopyOnWriteArrayList copyOnWriteArrayList2 = o0Var.nom;
                                        AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                        if (!o0Var.o(copyOnWriteArrayList2, anonymousClass22.o, anonymousClass22.n)) {
                                            List unused = o0.this.nno;
                                            boolean unused2 = o0.this.n00;
                                            if (o0.this.nmm != null) {
                                                o0.this.nmm.removeMessages(5);
                                            }
                                            if (o0.this.m0m == null || o0.this.ooo) {
                                                return;
                                            }
                                            o0.this.ooo = true;
                                            com.thinkup.expressad.foundation.oo.n nVarO = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.nn, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                            m mVar = o0.this.m0m;
                                            List unused3 = o0.this.nno;
                                            mVar.o(nVarO);
                                            return;
                                        }
                                        String str7 = o0.this.om0;
                                        List list = o0.this.nnm;
                                        boolean unused4 = o0.this.n00;
                                        o0.o(str7, list);
                                        if (o0.this.nmm != null) {
                                            o0.this.nmm.removeMessages(5);
                                        }
                                        if (o0.this.m0m == null || o0.this.oo0) {
                                            return;
                                        }
                                        o0.this.oo0 = true;
                                        m mVar2 = o0.this.m0m;
                                        CopyOnWriteArrayList unused5 = o0.this.nom;
                                        mVar2.o();
                                    }

                                    @Override // com.thinkup.expressad.reward.o.n.mm
                                    public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                                        if (AnonymousClass2.this.m.oo0n() == null || AnonymousClass2.this.m.oo0n().size() <= 0 || !AnonymousClass2.this.m.oo0n().contains(3)) {
                                            List unused = o0.this.nno;
                                            boolean unused2 = o0.this.n00;
                                            if (o0.this.nmm != null) {
                                                o0.this.nmm.removeMessages(5);
                                            }
                                            if (o0.this.m0m == null || o0.this.ooo) {
                                                return;
                                            }
                                            m mVar = o0.this.m0m;
                                            List unused3 = o0.this.nno;
                                            mVar.o(nVar2);
                                        }
                                    }
                                });
                            }

                            /* renamed from: com.thinkup.expressad.reward.o.o0$2$2$1 */
                            public class AnonymousClass1 implements n.mm {
                                public AnonymousClass1() {
                                }

                                @Override // com.thinkup.expressad.reward.o.n.mm
                                public final void o() {
                                    o0 o0Var = o0.this;
                                    CopyOnWriteArrayList copyOnWriteArrayList2 = o0Var.nom;
                                    AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                    if (!o0Var.o(copyOnWriteArrayList2, anonymousClass22.o, anonymousClass22.n)) {
                                        List unused = o0.this.nno;
                                        boolean unused2 = o0.this.n00;
                                        if (o0.this.nmm != null) {
                                            o0.this.nmm.removeMessages(5);
                                        }
                                        if (o0.this.m0m == null || o0.this.ooo) {
                                            return;
                                        }
                                        o0.this.ooo = true;
                                        com.thinkup.expressad.foundation.oo.n nVarO = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.nn, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                                        m mVar = o0.this.m0m;
                                        List unused3 = o0.this.nno;
                                        mVar.o(nVarO);
                                        return;
                                    }
                                    String str7 = o0.this.om0;
                                    List list = o0.this.nnm;
                                    boolean unused4 = o0.this.n00;
                                    o0.o(str7, list);
                                    if (o0.this.nmm != null) {
                                        o0.this.nmm.removeMessages(5);
                                    }
                                    if (o0.this.m0m == null || o0.this.oo0) {
                                        return;
                                    }
                                    o0.this.oo0 = true;
                                    m mVar2 = o0.this.m0m;
                                    CopyOnWriteArrayList unused5 = o0.this.nom;
                                    mVar2.o();
                                }

                                @Override // com.thinkup.expressad.reward.o.n.mm
                                public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                                    if (AnonymousClass2.this.m.oo0n() == null || AnonymousClass2.this.m.oo0n().size() <= 0 || !AnonymousClass2.this.m.oo0n().contains(3)) {
                                        List unused = o0.this.nno;
                                        boolean unused2 = o0.this.n00;
                                        if (o0.this.nmm != null) {
                                            o0.this.nmm.removeMessages(5);
                                        }
                                        if (o0.this.m0m == null || o0.this.ooo) {
                                            return;
                                        }
                                        m mVar = o0.this.m0m;
                                        List unused3 = o0.this.nno;
                                        mVar.o(nVar2);
                                    }
                                }
                            }
                        });
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Iterator<com.thinkup.expressad.foundation.o0.o0> it = copyOnWriteArrayList2.iterator();
            while (it.hasNext()) {
                com.thinkup.expressad.foundation.o0.o0 next = it.next();
                if (next == null || next.mm0() == null || TextUtils.isEmpty(next.mm0().oo()) || next.mm0().oo().contains("cmpt=1") || o0.this.nmm == null) {
                    String str4 = str;
                    String str5 = str22;
                    String str6 = str32;
                    CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList2 = copyOnWriteArrayList2;
                    o0 o0Var = o0.this;
                    if (o0Var.o(o0Var.nom, this.o, this.n)) {
                        copyOnWriteArrayList2.get(0).noo();
                        String str7 = o0.this.om0;
                        List list = o0.this.nnm;
                        boolean unused = o0.this.n00;
                        o0.o(str7, list);
                        if (o0.this.nmm != null) {
                            o0.this.nmm.removeMessages(5);
                        }
                        if (o0.this.m0m != null && !o0.this.oo0) {
                            o0.this.oo0 = true;
                            m mVar = o0.this.m0m;
                            CopyOnWriteArrayList unused2 = o0.this.nom;
                            mVar.o();
                        }
                    } else {
                        copyOnWriteArrayList2.get(0).noo();
                        List unused3 = o0.this.nno;
                        boolean unused4 = o0.this.n00;
                        if (o0.this.nmm != null) {
                            o0.this.nmm.removeMessages(5);
                        }
                        if (o0.this.m0m != null && !o0.this.ooo) {
                            o0.this.ooo = true;
                            com.thinkup.expressad.foundation.oo.n nVarO = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.nn, "errorCode: 3503 errorMessage: have no temp but isReady false");
                            m mVar2 = o0.this.m0m;
                            CopyOnWriteArrayList unused5 = o0.this.nom;
                            mVar2.o(nVarO);
                        }
                    }
                    str = str4;
                    str22 = str5;
                    str32 = str6;
                    copyOnWriteArrayList2 = copyOnWriteArrayList2;
                } else {
                    o0.this.nmm.post(new Runnable() { // from class: com.thinkup.expressad.reward.o.o0.2.1
                        final /* synthetic */ String m;
                        final /* synthetic */ String n;
                        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;
                        final /* synthetic */ String o0;
                        final /* synthetic */ CopyOnWriteArrayList oo;

                        public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 next2, String str8, String str22, String str32, CopyOnWriteArrayList copyOnWriteArrayList22) {
                            o0Var = next2;
                            str = str8;
                            str = str22;
                            str = str32;
                            copyOnWriteArrayList = copyOnWriteArrayList22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            n nVar = n.no.o;
                            boolean z3 = o0.this.non;
                            Handler handler = o0.this.nmm;
                            boolean z4 = o0.this.mnn;
                            boolean z5 = o0.this.n00;
                            String strOo = o0Var.mm0().oo();
                            int i = o0.this.mnm;
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            com.thinkup.expressad.foundation.o0.o0 o0Var2 = anonymousClass2.m;
                            CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList3 = o0.this.nom;
                            String strM = com.thinkup.expressad.videocommon.m.on.o().m(o0Var.mm0().oo());
                            String str8 = str;
                            String str9 = str;
                            String str10 = str;
                            o0Var.non();
                            nVar.o(z3, handler, z4, z5, (WindVaneWebView) null, strOo, i, o0Var2, copyOnWriteArrayList3, strM, str8, str9, str10, o0.this.mo0, new n.mm() { // from class: com.thinkup.expressad.reward.o.o0.2.1.1
                                public C05851() {
                                }

                                @Override // com.thinkup.expressad.reward.o.n.mm
                                public final void o() {
                                    o0 o0Var3 = o0.this;
                                    CopyOnWriteArrayList copyOnWriteArrayList4 = o0Var3.nom;
                                    AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                    if (!o0Var3.o(copyOnWriteArrayList4, anonymousClass22.o, anonymousClass22.n)) {
                                        List unused6 = o0.this.nno;
                                        boolean unused7 = o0.this.n00;
                                        if (o0.this.nmm != null) {
                                            o0.this.nmm.removeMessages(5);
                                        }
                                        if (o0.this.m0m == null || o0.this.ooo) {
                                            return;
                                        }
                                        o0.this.ooo = true;
                                        com.thinkup.expressad.foundation.oo.n nVarO2 = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.nn, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                                        m mVar3 = o0.this.m0m;
                                        CopyOnWriteArrayList unused8 = o0.this.nom;
                                        mVar3.o(nVarO2);
                                        return;
                                    }
                                    String str11 = o0.this.om0;
                                    List list2 = o0.this.nnm;
                                    boolean unused9 = o0.this.n00;
                                    o0.o(str11, list2);
                                    if (o0.this.nmm != null) {
                                        o0.this.nmm.removeMessages(5);
                                    }
                                    if (o0.this.m0m == null || o0.this.oo0) {
                                        return;
                                    }
                                    o0.this.oo0 = true;
                                    TextUtils.isEmpty(o0.this.om0);
                                    m mVar4 = o0.this.m0m;
                                    CopyOnWriteArrayList unused10 = o0.this.nom;
                                    mVar4.o();
                                }

                                @Override // com.thinkup.expressad.reward.o.n.mm
                                public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                                    if (AnonymousClass2.this.m.oo0n() == null || AnonymousClass2.this.m.oo0n().size() <= 0 || !AnonymousClass2.this.m.oo0n().contains(1)) {
                                        List unused6 = o0.this.nno;
                                        boolean unused7 = o0.this.n00;
                                        if (o0.this.nmm != null) {
                                            o0.this.nmm.removeMessages(5);
                                        }
                                        if (o0.this.m0m == null || o0.this.ooo) {
                                            return;
                                        }
                                        m mVar3 = o0.this.m0m;
                                        List unused8 = o0.this.nno;
                                        mVar3.o(nVar2);
                                    }
                                }
                            });
                        }

                        /* renamed from: com.thinkup.expressad.reward.o.o0$2$1$1 */
                        public class C05851 implements n.mm {
                            public C05851() {
                            }

                            @Override // com.thinkup.expressad.reward.o.n.mm
                            public final void o() {
                                o0 o0Var3 = o0.this;
                                CopyOnWriteArrayList copyOnWriteArrayList4 = o0Var3.nom;
                                AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                if (!o0Var3.o(copyOnWriteArrayList4, anonymousClass22.o, anonymousClass22.n)) {
                                    List unused6 = o0.this.nno;
                                    boolean unused7 = o0.this.n00;
                                    if (o0.this.nmm != null) {
                                        o0.this.nmm.removeMessages(5);
                                    }
                                    if (o0.this.m0m == null || o0.this.ooo) {
                                        return;
                                    }
                                    o0.this.ooo = true;
                                    com.thinkup.expressad.foundation.oo.n nVarO2 = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.nn, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                                    m mVar3 = o0.this.m0m;
                                    CopyOnWriteArrayList unused8 = o0.this.nom;
                                    mVar3.o(nVarO2);
                                    return;
                                }
                                String str11 = o0.this.om0;
                                List list2 = o0.this.nnm;
                                boolean unused9 = o0.this.n00;
                                o0.o(str11, list2);
                                if (o0.this.nmm != null) {
                                    o0.this.nmm.removeMessages(5);
                                }
                                if (o0.this.m0m == null || o0.this.oo0) {
                                    return;
                                }
                                o0.this.oo0 = true;
                                TextUtils.isEmpty(o0.this.om0);
                                m mVar4 = o0.this.m0m;
                                CopyOnWriteArrayList unused10 = o0.this.nom;
                                mVar4.o();
                            }

                            @Override // com.thinkup.expressad.reward.o.n.mm
                            public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                                if (AnonymousClass2.this.m.oo0n() == null || AnonymousClass2.this.m.oo0n().size() <= 0 || !AnonymousClass2.this.m.oo0n().contains(1)) {
                                    List unused6 = o0.this.nno;
                                    boolean unused7 = o0.this.n00;
                                    if (o0.this.nmm != null) {
                                        o0.this.nmm.removeMessages(5);
                                    }
                                    if (o0.this.m0m == null || o0.this.ooo) {
                                        return;
                                    }
                                    m mVar3 = o0.this.m0m;
                                    List unused8 = o0.this.nno;
                                    mVar3.o(nVar2);
                                }
                            }
                        }
                    });
                }
            }
        }

        /* renamed from: com.thinkup.expressad.reward.o.o0$2$2 */
        public class RunnableC05862 implements Runnable {
            final /* synthetic */ String m;
            final /* synthetic */ CopyOnWriteArrayList n;
            final /* synthetic */ String o;

            public RunnableC05862(String str32, String str22, CopyOnWriteArrayList copyOnWriteArrayList22) {
                str = str32;
                str = str22;
                copyOnWriteArrayList = copyOnWriteArrayList22;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n nVar = n.no.o;
                boolean z3 = o0.this.non;
                Handler handler = o0.this.nmm;
                boolean z4 = o0.this.mnn;
                boolean z5 = o0.this.n00;
                String str4 = str;
                AnonymousClass2.this.m.non();
                String str5 = o0.this.omo;
                String str6 = str;
                String strO0m0 = AnonymousClass2.this.m.o0m0();
                int i = o0.this.mnm;
                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                nVar.o(z3, handler, z4, z5, str4, str5, str6, strO0m0, i, anonymousClass2.m, o0.this.nom, com.thinkup.expressad.videocommon.m.on.o().m(AnonymousClass2.this.m.o0m0()), str, o0.this.mo0, new n.mm() { // from class: com.thinkup.expressad.reward.o.o0.2.2.1
                    public AnonymousClass1() {
                    }

                    @Override // com.thinkup.expressad.reward.o.n.mm
                    public final void o() {
                        o0 o0Var = o0.this;
                        CopyOnWriteArrayList copyOnWriteArrayList2 = o0Var.nom;
                        AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                        if (!o0Var.o(copyOnWriteArrayList2, anonymousClass22.o, anonymousClass22.n)) {
                            List unused = o0.this.nno;
                            boolean unused2 = o0.this.n00;
                            if (o0.this.nmm != null) {
                                o0.this.nmm.removeMessages(5);
                            }
                            if (o0.this.m0m == null || o0.this.ooo) {
                                return;
                            }
                            o0.this.ooo = true;
                            com.thinkup.expressad.foundation.oo.n nVarO = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.nn, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                            m mVar = o0.this.m0m;
                            List unused3 = o0.this.nno;
                            mVar.o(nVarO);
                            return;
                        }
                        String str7 = o0.this.om0;
                        List list = o0.this.nnm;
                        boolean unused4 = o0.this.n00;
                        o0.o(str7, list);
                        if (o0.this.nmm != null) {
                            o0.this.nmm.removeMessages(5);
                        }
                        if (o0.this.m0m == null || o0.this.oo0) {
                            return;
                        }
                        o0.this.oo0 = true;
                        m mVar2 = o0.this.m0m;
                        CopyOnWriteArrayList unused5 = o0.this.nom;
                        mVar2.o();
                    }

                    @Override // com.thinkup.expressad.reward.o.n.mm
                    public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                        if (AnonymousClass2.this.m.oo0n() == null || AnonymousClass2.this.m.oo0n().size() <= 0 || !AnonymousClass2.this.m.oo0n().contains(3)) {
                            List unused = o0.this.nno;
                            boolean unused2 = o0.this.n00;
                            if (o0.this.nmm != null) {
                                o0.this.nmm.removeMessages(5);
                            }
                            if (o0.this.m0m == null || o0.this.ooo) {
                                return;
                            }
                            m mVar = o0.this.m0m;
                            List unused3 = o0.this.nno;
                            mVar.o(nVar2);
                        }
                    }
                });
            }

            /* renamed from: com.thinkup.expressad.reward.o.o0$2$2$1 */
            public class AnonymousClass1 implements n.mm {
                public AnonymousClass1() {
                }

                @Override // com.thinkup.expressad.reward.o.n.mm
                public final void o() {
                    o0 o0Var = o0.this;
                    CopyOnWriteArrayList copyOnWriteArrayList2 = o0Var.nom;
                    AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                    if (!o0Var.o(copyOnWriteArrayList2, anonymousClass22.o, anonymousClass22.n)) {
                        List unused = o0.this.nno;
                        boolean unused2 = o0.this.n00;
                        if (o0.this.nmm != null) {
                            o0.this.nmm.removeMessages(5);
                        }
                        if (o0.this.m0m == null || o0.this.ooo) {
                            return;
                        }
                        o0.this.ooo = true;
                        com.thinkup.expressad.foundation.oo.n nVarO = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.nn, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                        m mVar = o0.this.m0m;
                        List unused3 = o0.this.nno;
                        mVar.o(nVarO);
                        return;
                    }
                    String str7 = o0.this.om0;
                    List list = o0.this.nnm;
                    boolean unused4 = o0.this.n00;
                    o0.o(str7, list);
                    if (o0.this.nmm != null) {
                        o0.this.nmm.removeMessages(5);
                    }
                    if (o0.this.m0m == null || o0.this.oo0) {
                        return;
                    }
                    o0.this.oo0 = true;
                    m mVar2 = o0.this.m0m;
                    CopyOnWriteArrayList unused5 = o0.this.nom;
                    mVar2.o();
                }

                @Override // com.thinkup.expressad.reward.o.n.mm
                public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                    if (AnonymousClass2.this.m.oo0n() == null || AnonymousClass2.this.m.oo0n().size() <= 0 || !AnonymousClass2.this.m.oo0n().contains(3)) {
                        List unused = o0.this.nno;
                        boolean unused2 = o0.this.n00;
                        if (o0.this.nmm != null) {
                            o0.this.nmm.removeMessages(5);
                        }
                        if (o0.this.m0m == null || o0.this.ooo) {
                            return;
                        }
                        m mVar = o0.this.m0m;
                        List unused3 = o0.this.nno;
                        mVar.o(nVar2);
                    }
                }
            }
        }

        /* renamed from: com.thinkup.expressad.reward.o.o0$2$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ String m;
            final /* synthetic */ String n;
            final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;
            final /* synthetic */ String o0;
            final /* synthetic */ CopyOnWriteArrayList oo;

            public AnonymousClass1(com.thinkup.expressad.foundation.o0.o0 next2, String str8, String str22, String str32, CopyOnWriteArrayList copyOnWriteArrayList22) {
                o0Var = next2;
                str = str8;
                str = str22;
                str = str32;
                copyOnWriteArrayList = copyOnWriteArrayList22;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n nVar = n.no.o;
                boolean z3 = o0.this.non;
                Handler handler = o0.this.nmm;
                boolean z4 = o0.this.mnn;
                boolean z5 = o0.this.n00;
                String strOo = o0Var.mm0().oo();
                int i = o0.this.mnm;
                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                com.thinkup.expressad.foundation.o0.o0 o0Var2 = anonymousClass2.m;
                CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList3 = o0.this.nom;
                String strM = com.thinkup.expressad.videocommon.m.on.o().m(o0Var.mm0().oo());
                String str8 = str;
                String str9 = str;
                String str10 = str;
                o0Var.non();
                nVar.o(z3, handler, z4, z5, (WindVaneWebView) null, strOo, i, o0Var2, copyOnWriteArrayList3, strM, str8, str9, str10, o0.this.mo0, new n.mm() { // from class: com.thinkup.expressad.reward.o.o0.2.1.1
                    public C05851() {
                    }

                    @Override // com.thinkup.expressad.reward.o.n.mm
                    public final void o() {
                        o0 o0Var3 = o0.this;
                        CopyOnWriteArrayList copyOnWriteArrayList4 = o0Var3.nom;
                        AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                        if (!o0Var3.o(copyOnWriteArrayList4, anonymousClass22.o, anonymousClass22.n)) {
                            List unused6 = o0.this.nno;
                            boolean unused7 = o0.this.n00;
                            if (o0.this.nmm != null) {
                                o0.this.nmm.removeMessages(5);
                            }
                            if (o0.this.m0m == null || o0.this.ooo) {
                                return;
                            }
                            o0.this.ooo = true;
                            com.thinkup.expressad.foundation.oo.n nVarO2 = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.nn, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                            m mVar3 = o0.this.m0m;
                            CopyOnWriteArrayList unused8 = o0.this.nom;
                            mVar3.o(nVarO2);
                            return;
                        }
                        String str11 = o0.this.om0;
                        List list2 = o0.this.nnm;
                        boolean unused9 = o0.this.n00;
                        o0.o(str11, list2);
                        if (o0.this.nmm != null) {
                            o0.this.nmm.removeMessages(5);
                        }
                        if (o0.this.m0m == null || o0.this.oo0) {
                            return;
                        }
                        o0.this.oo0 = true;
                        TextUtils.isEmpty(o0.this.om0);
                        m mVar4 = o0.this.m0m;
                        CopyOnWriteArrayList unused10 = o0.this.nom;
                        mVar4.o();
                    }

                    @Override // com.thinkup.expressad.reward.o.n.mm
                    public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                        if (AnonymousClass2.this.m.oo0n() == null || AnonymousClass2.this.m.oo0n().size() <= 0 || !AnonymousClass2.this.m.oo0n().contains(1)) {
                            List unused6 = o0.this.nno;
                            boolean unused7 = o0.this.n00;
                            if (o0.this.nmm != null) {
                                o0.this.nmm.removeMessages(5);
                            }
                            if (o0.this.m0m == null || o0.this.ooo) {
                                return;
                            }
                            m mVar3 = o0.this.m0m;
                            List unused8 = o0.this.nno;
                            mVar3.o(nVar2);
                        }
                    }
                });
            }

            /* renamed from: com.thinkup.expressad.reward.o.o0$2$1$1 */
            public class C05851 implements n.mm {
                public C05851() {
                }

                @Override // com.thinkup.expressad.reward.o.n.mm
                public final void o() {
                    o0 o0Var3 = o0.this;
                    CopyOnWriteArrayList copyOnWriteArrayList4 = o0Var3.nom;
                    AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                    if (!o0Var3.o(copyOnWriteArrayList4, anonymousClass22.o, anonymousClass22.n)) {
                        List unused6 = o0.this.nno;
                        boolean unused7 = o0.this.n00;
                        if (o0.this.nmm != null) {
                            o0.this.nmm.removeMessages(5);
                        }
                        if (o0.this.m0m == null || o0.this.ooo) {
                            return;
                        }
                        o0.this.ooo = true;
                        com.thinkup.expressad.foundation.oo.n nVarO2 = com.thinkup.expressad.foundation.oo.m.o(com.thinkup.expressad.foundation.oo.m.nn, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                        m mVar3 = o0.this.m0m;
                        CopyOnWriteArrayList unused8 = o0.this.nom;
                        mVar3.o(nVarO2);
                        return;
                    }
                    String str11 = o0.this.om0;
                    List list2 = o0.this.nnm;
                    boolean unused9 = o0.this.n00;
                    o0.o(str11, list2);
                    if (o0.this.nmm != null) {
                        o0.this.nmm.removeMessages(5);
                    }
                    if (o0.this.m0m == null || o0.this.oo0) {
                        return;
                    }
                    o0.this.oo0 = true;
                    TextUtils.isEmpty(o0.this.om0);
                    m mVar4 = o0.this.m0m;
                    CopyOnWriteArrayList unused10 = o0.this.nom;
                    mVar4.o();
                }

                @Override // com.thinkup.expressad.reward.o.n.mm
                public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                    if (AnonymousClass2.this.m.oo0n() == null || AnonymousClass2.this.m.oo0n().size() <= 0 || !AnonymousClass2.this.m.oo0n().contains(1)) {
                        List unused6 = o0.this.nno;
                        boolean unused7 = o0.this.n00;
                        if (o0.this.nmm != null) {
                            o0.this.nmm.removeMessages(5);
                        }
                        if (o0.this.m0m == null || o0.this.ooo) {
                            return;
                        }
                        m mVar3 = o0.this.m0m;
                        List unused8 = o0.this.nno;
                        mVar3.o(nVar2);
                    }
                }
            }
        }

        @Override // com.thinkup.expressad.reward.o.n.InterfaceC0584n
        public final void o(CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList, com.thinkup.expressad.foundation.oo.n nVar) {
            o0.this.o0o = false;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.size();
            }
            if (o0.this.m0m == null || o0.this.nmm == null) {
                return;
            }
            o0.this.nmm.post(new Runnable() { // from class: com.thinkup.expressad.reward.o.o0.2.3
                final /* synthetic */ com.thinkup.expressad.foundation.oo.n m;
                final /* synthetic */ CopyOnWriteArrayList o;

                public AnonymousClass3(CopyOnWriteArrayList copyOnWriteArrayList2, com.thinkup.expressad.foundation.oo.n nVar2) {
                    copyOnWriteArrayList = copyOnWriteArrayList2;
                    nVar = nVar2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String unused = o0.this.om0;
                    boolean unused2 = o0.this.n00;
                    if (o0.this.nmm != null) {
                        o0.this.nmm.removeMessages(5);
                    }
                    if (o0.this.ooo || o0.this.m0m == null) {
                        return;
                    }
                    o0.this.ooo = true;
                    o0.this.m0m.o(nVar);
                }
            });
        }
    }

    private void oo(com.thinkup.expressad.foundation.o0.oo ooVar) {
        com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass5(ooVar));
    }

    private void n(com.thinkup.expressad.foundation.o0.oo ooVar) throws Throwable {
        this.noo = ooVar;
        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayListO0 = o0(ooVar);
        this.noo = this.noo;
        this.noo.moo.size();
        this.nno = copyOnWriteArrayListO0;
        com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass5(this.noo));
        if (copyOnWriteArrayListO0.size() > 0) {
            copyOnWriteArrayListO0.size();
            Handler handler = this.nmm;
            if (handler != null) {
                handler.sendEmptyMessage(3);
            }
            com.thinkup.expressad.foundation.o0.oo ooVar2 = this.noo;
            if (ooVar2 != null) {
                String strN = ooVar2.n();
                if (omo.m(strN)) {
                    com.thinkup.expressad.reward.m.o.mm = strN;
                }
            }
            m(copyOnWriteArrayListO0);
            if (copyOnWriteArrayListO0.size() > 0) {
                copyOnWriteArrayListO0.size();
            }
            com.thinkup.expressad.foundation.o0.o0 o0Var = copyOnWriteArrayListO0.get(0);
            this.nom = copyOnWriteArrayListO0;
            m(o0Var);
            return;
        }
        if (TextUtils.isEmpty(this.nn0)) {
            this.nn0 = o;
        }
        int i = this.nn0.contains("INSTALL") ? com.thinkup.expressad.foundation.oo.m.ooo : com.thinkup.expressad.foundation.oo.m.o0;
        String str = this.nn0;
        if (this.nmm != null) {
            if (TextUtils.isEmpty(str)) {
                str = "load fail exception";
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = str;
            messageObtain.arg1 = i;
            messageObtain.arg2 = 3;
            if (str.contains(on.mo)) {
                this.nmm.sendMessageAtFrontOfQueue(messageObtain);
            } else {
                this.nmm.sendMessage(messageObtain);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.content.Context] */
    public final void o(Activity activity, m0 m0Var, String str, String str2, int i, String str3, oom oomVar) {
        try {
            this.m0o = m0Var;
            if (this.oon != null && !omo.o(this.om0)) {
                ?? r5 = this.oon;
                if (activity == null || activity.isFinishing()) {
                    Log.i("thinkup_BaseAdActivity", "Activity is null");
                    activity = r5;
                }
                Intent intent = new Intent(activity, (Class<?>) TURewardVideoActivity.class);
                if (!(activity instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.putExtra(TURewardVideoActivity.o, this.om0);
                intent.putExtra(com.thinkup.expressad.m.omm, this.omo);
                intent.putExtra(TURewardVideoActivity.n, str);
                intent.putExtra(TURewardVideoActivity.o0, i);
                intent.putExtra(TURewardVideoActivity.oo, this.mnn);
                intent.putExtra(TURewardVideoActivity.om, this.n00);
                intent.putExtra(TURewardVideoActivity.n0, str3);
                intent.putExtra(TURewardVideoActivity.no, oomVar);
                CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayListO = com.thinkup.expressad.videocommon.m.n.o().o(this.om0);
                boolean z = false;
                copyOnWriteArrayListO.get(0).noo();
                if (copyOnWriteArrayListO.size() > 0) {
                    copyOnWriteArrayListO.size();
                    com.thinkup.expressad.foundation.o0.o0 o0Var = copyOnWriteArrayListO.get(0);
                    if (o0Var != null) {
                        this.nm = o0Var.noo();
                    }
                    if (o0Var != null && !TextUtils.isEmpty(o0Var.o0m0())) {
                        z = true;
                    }
                } else {
                    m0 m0Var2 = this.m0o;
                    if (m0Var2 != null) {
                        m0Var2.o("load failed");
                        return;
                    }
                }
                intent.putExtra(TURewardVideoActivity.on, z);
                if (this.mnn) {
                    intent.putExtra(TURewardVideoActivity.mo, this.n0m);
                    intent.putExtra(TURewardVideoActivity.mm, this.n0n);
                    intent.putExtra(TURewardVideoActivity.mn, this.no0);
                }
                if (!TextUtils.isEmpty(str2)) {
                    intent.putExtra(TURewardVideoActivity.m, str2);
                }
                oo.o.o.o(this.omo, this.om0, this.mo0);
                try {
                    Activity activityMm0 = o0n.m().mm0();
                    if (activityMm0 != null) {
                        activityMm0.startActivity(intent);
                        return;
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
                intent.addFlags(268435456);
                activity.startActivity(intent);
                return;
            }
            m0 m0Var3 = this.m0o;
            if (m0Var3 != null) {
                m0Var3.o("context or unitid is null");
            }
        } catch (Exception e) {
            e.printStackTrace();
            m0 m0Var4 = this.m0o;
            if (m0Var4 != null) {
                m0Var4.o("show failed, exception is " + e.getMessage());
            }
        }
    }

    private static void n(String str) {
        if (omo.m(str)) {
            com.thinkup.expressad.reward.m.o.mm = str;
        }
    }

    private static boolean n(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var == null) {
            return false;
        }
        try {
            return o0Var.moo() == 2;
        } catch (Throwable th) {
            if (!com.thinkup.expressad.m.o) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private void m(com.thinkup.expressad.foundation.o0.o0 o0Var) throws Throwable {
        boolean zIsEmpty = TextUtils.isEmpty(o0Var.o0m0());
        boolean z = !zIsEmpty;
        int iO0om = o0Var.o0om();
        this.o0o = false;
        this.o0m = false;
        synchronized (this.n) {
            try {
                if (this.o0n) {
                    this.o0n = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.ooo = false;
        this.oo0 = false;
        n.no.o.o(this.oon, z, iO0om, this.n00, this.mnn ? 287 : 94, this.omo, this.om0, o0Var.noo(), this.nom, new AnonymousClass2(z, o0Var, iO0om), new n.mo() { // from class: com.thinkup.expressad.reward.o.o0.3
            final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 m;
            final /* synthetic */ int n;
            final /* synthetic */ boolean o;

            /* renamed from: com.thinkup.expressad.reward.o.o0$3$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ com.thinkup.expressad.foundation.oo.n o;

                public AnonymousClass1(com.thinkup.expressad.foundation.oo.n nVar2) {
                    nVar = nVar2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String unused = o0.this.om0;
                    List unused2 = o0.this.nno;
                    boolean unused3 = o0.this.n00;
                    if (o0.this.nmm != null) {
                        o0.this.nmm.removeMessages(5);
                    }
                    if (o0.this.ooo || o0.this.m0m == null) {
                        return;
                    }
                    o0.this.ooo = true;
                    com.thinkup.expressad.foundation.oo.n nVar2 = nVar;
                    if (nVar2 != null) {
                        nVar2.o("errorCode: 3202 errorMessage: temp resource download failed");
                    }
                    m mVar = o0.this.m0m;
                    List unused4 = o0.this.nno;
                    mVar.o(nVar);
                }
            }

            /* renamed from: com.thinkup.expressad.reward.o.o0$3$2 */
            public class AnonymousClass2 implements Runnable {
                final /* synthetic */ com.thinkup.expressad.foundation.oo.n o;

                public AnonymousClass2(com.thinkup.expressad.foundation.oo.n nVar2) {
                    nVar = nVar2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String unused = o0.this.om0;
                    List unused2 = o0.this.nno;
                    boolean unused3 = o0.this.n00;
                    if (o0.this.nmm != null) {
                        o0.this.nmm.removeMessages(5);
                    }
                    if (o0.this.ooo || o0.this.m0m == null) {
                        return;
                    }
                    o0.this.ooo = true;
                    com.thinkup.expressad.foundation.oo.n nVar2 = nVar;
                    if (nVar2 != null) {
                        nVar2.o("errorCode: 3203 errorMessage: tpl temp resource download failed");
                    }
                    m mVar = o0.this.m0m;
                    List unused4 = o0.this.nno;
                    mVar.o(nVar);
                }
            }

            public AnonymousClass3(boolean z2, com.thinkup.expressad.foundation.o0.o0 o0Var2, int iO0om2) {
                z = z2;
                o0Var = o0Var2;
                i = iO0om2;
            }

            @Override // com.thinkup.expressad.reward.o.n.mo
            public final void o(String str, String str2, String str3) {
            }

            @Override // com.thinkup.expressad.reward.o.n.mo
            public final void o(com.thinkup.expressad.foundation.oo.n nVar2) {
                if (nVar2 != null) {
                    nVar2.o("errorCode: 3202 errorMessage: temp resource download failed");
                }
                if (!z && o0.this.m0m != null && o0.this.nmm != null) {
                    if (o0Var.oo0n() == null || o0Var.oo0n().size() <= 0 || !o0Var.oo0n().contains(1)) {
                        o0.this.nmm.post(new Runnable() { // from class: com.thinkup.expressad.reward.o.o0.3.1
                            final /* synthetic */ com.thinkup.expressad.foundation.oo.n o;

                            public AnonymousClass1(com.thinkup.expressad.foundation.oo.n nVar22) {
                                nVar = nVar22;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                String unused = o0.this.om0;
                                List unused2 = o0.this.nno;
                                boolean unused3 = o0.this.n00;
                                if (o0.this.nmm != null) {
                                    o0.this.nmm.removeMessages(5);
                                }
                                if (o0.this.ooo || o0.this.m0m == null) {
                                    return;
                                }
                                o0.this.ooo = true;
                                com.thinkup.expressad.foundation.oo.n nVar22 = nVar;
                                if (nVar22 != null) {
                                    nVar22.o("errorCode: 3202 errorMessage: temp resource download failed");
                                }
                                m mVar = o0.this.m0m;
                                List unused4 = o0.this.nno;
                                mVar.o(nVar);
                            }
                        });
                        return;
                    }
                    return;
                }
                if (i == 1) {
                    if (o0Var.oo0n() != null && o0Var.oo0n().size() > 0) {
                        if (o0Var.oo0n().contains(3)) {
                            return;
                        }
                        if (o0Var.o0m0().equals(o0Var.mo0()) && o0Var.oo0n().contains(2)) {
                            return;
                        }
                    }
                    if (o0.this.m0m == null || o0.this.nmm == null) {
                        return;
                    }
                    o0.this.nmm.post(new Runnable() { // from class: com.thinkup.expressad.reward.o.o0.3.2
                        final /* synthetic */ com.thinkup.expressad.foundation.oo.n o;

                        public AnonymousClass2(com.thinkup.expressad.foundation.oo.n nVar22) {
                            nVar = nVar22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            String unused = o0.this.om0;
                            List unused2 = o0.this.nno;
                            boolean unused3 = o0.this.n00;
                            if (o0.this.nmm != null) {
                                o0.this.nmm.removeMessages(5);
                            }
                            if (o0.this.ooo || o0.this.m0m == null) {
                                return;
                            }
                            o0.this.ooo = true;
                            com.thinkup.expressad.foundation.oo.n nVar22 = nVar;
                            if (nVar22 != null) {
                                nVar22.o("errorCode: 3203 errorMessage: tpl temp resource download failed");
                            }
                            m mVar = o0.this.m0m;
                            List unused4 = o0.this.nno;
                            mVar.o(nVar);
                        }
                    });
                }
            }
        });
        if (zIsEmpty) {
            return;
        }
        n.no.o.o(this.oon, o0Var2, this.omo, this.om0, o0Var2.noo(), new AnonymousClass4(o0Var2, z2, iO0om2));
    }

    private void n(List<com.thinkup.expressad.foundation.o0.o0> list) {
        this.nnm = list;
    }

    @Override // com.thinkup.expressad.reward.o.o
    public final boolean n() {
        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = this.nom;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return false;
        }
        return n(this.nom, !TextUtils.isEmpty(r0.o0m0()), this.nom.get(0).o0om());
    }

    public final void o(com.thinkup.expressad.foundation.o0.oo ooVar) {
        ArrayList<com.thinkup.expressad.foundation.o0.o0> arrayList;
        this.omn = 1;
        this.ono = 25;
        this.onm = true;
        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = this.nom;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        List<com.thinkup.expressad.foundation.o0.o0> list = this.nno;
        if (list != null) {
            list.clear();
        }
        this.o0o = false;
        this.o0m = false;
        synchronized (this.n) {
            try {
                if (this.o0n) {
                    this.o0n = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.ooo = false;
        this.oo0 = false;
        if (this.oon == null) {
            o("Context is null", 0);
            return;
        }
        if (omo.o(this.om0)) {
            o("UnitId is null", 0);
            return;
        }
        if (this.mo0 == null) {
            o("RewardUnitSetting is null", 0);
            return;
        }
        try {
            Map<String, Long> map = om.m0;
            if (map != null && map.size() > 0) {
                om.m0.clear();
            }
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
        try {
            this.noo = ooVar;
            this.noo.om();
            com.thinkup.expressad.foundation.o0.oo ooVar2 = this.noo;
            if (ooVar2 != null && (arrayList = ooVar2.moo) != null) {
                arrayList.size();
            }
            com.thinkup.expressad.foundation.o0.oo ooVar3 = this.noo;
            this.noo = ooVar3;
            CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayListO0 = o0(ooVar3);
            this.noo = this.noo;
            this.noo.moo.size();
            this.nno = copyOnWriteArrayListO0;
            com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass5(this.noo));
            if (copyOnWriteArrayListO0.size() > 0) {
                copyOnWriteArrayListO0.size();
                Handler handler = this.nmm;
                if (handler != null) {
                    handler.sendEmptyMessage(3);
                }
                com.thinkup.expressad.foundation.o0.oo ooVar4 = this.noo;
                if (ooVar4 != null) {
                    String strN = ooVar4.n();
                    if (omo.m(strN)) {
                        com.thinkup.expressad.reward.m.o.mm = strN;
                    }
                }
                m(copyOnWriteArrayListO0);
                if (copyOnWriteArrayListO0.size() > 0) {
                    copyOnWriteArrayListO0.size();
                }
                com.thinkup.expressad.foundation.o0.o0 o0Var = copyOnWriteArrayListO0.get(0);
                this.nom = copyOnWriteArrayListO0;
                m(o0Var);
            } else {
                if (TextUtils.isEmpty(this.nn0)) {
                    this.nn0 = o;
                }
                int i = this.nn0.contains("INSTALL") ? com.thinkup.expressad.foundation.oo.m.ooo : com.thinkup.expressad.foundation.oo.m.o0;
                String str = this.nn0;
                if (this.nmm != null) {
                    if (TextUtils.isEmpty(str)) {
                        str = "load fail exception";
                    }
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 4;
                    messageObtain.obj = str;
                    messageObtain.arg1 = i;
                    messageObtain.arg2 = 3;
                    if (str.contains(on.mo)) {
                        this.nmm.sendMessageAtFrontOfQueue(messageObtain);
                    } else {
                        this.nmm.sendMessage(messageObtain);
                    }
                }
            }
            com.thinkup.expressad.foundation.o0.oo ooVar5 = this.noo;
            if (ooVar5 != null) {
                this.no = ooVar5.om();
            }
        } catch (Throwable th2) {
            if (com.thinkup.expressad.m.o) {
                th2.printStackTrace();
            }
            CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList2 = this.nom;
            if (copyOnWriteArrayList2 != null) {
                copyOnWriteArrayList2.clear();
            }
            List<com.thinkup.expressad.foundation.o0.o0> list2 = this.nno;
            if (list2 != null) {
                list2.clear();
            }
            this.o0o = false;
            this.o0m = false;
            synchronized (this.n) {
                try {
                    if (this.o0n) {
                        this.o0n = false;
                    }
                    this.ooo = false;
                    this.oo0 = false;
                    o("exception after load success", 0);
                    o0m();
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private static void m(String str, List<com.thinkup.expressad.foundation.o0.o0> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        list.size();
        for (com.thinkup.expressad.foundation.o0.o0 o0Var : list) {
            if (o0Var.mm0() != null && !TextUtils.isEmpty(o0Var.mm0().oo())) {
                com.thinkup.expressad.videocommon.o.m(str + "_" + o0Var.on00() + "_" + o0Var.noo() + "_" + o0Var.mm0().oo());
                com.thinkup.expressad.videocommon.o.m(o0Var.om0(), o0Var);
            }
        }
    }

    private void m(List<com.thinkup.expressad.foundation.o0.o0> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    this.omm += list.size();
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        com.thinkup.expressad.videocommon.oo.o0 o0Var = this.mo0;
        if (o0Var == null || this.omm > o0Var.onm()) {
            this.omm = 0;
        }
        if (omo.m(this.om0)) {
            com.thinkup.expressad.reward.m.o.o(this.om0, this.omm);
        }
    }

    private void o(int i, String str) {
        if (this.nmm != null) {
            if (TextUtils.isEmpty(str)) {
                str = "load fail exception";
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = str;
            messageObtain.arg1 = i;
            messageObtain.arg2 = 3;
            if (str.contains(on.mo)) {
                this.nmm.sendMessageAtFrontOfQueue(messageObtain);
            } else {
                this.nmm.sendMessage(messageObtain);
            }
        }
    }

    private void o(String str, int i) {
        if (this.nmm != null) {
            if (TextUtils.isEmpty(str)) {
                this.nmm.sendEmptyMessage(4);
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = str;
            messageObtain.arg2 = i;
            if (str.contains(on.mo)) {
                this.nmm.sendMessageAtFrontOfQueue(messageObtain);
            } else {
                this.nmm.sendMessage(messageObtain);
            }
        }
    }

    private void o(List<com.thinkup.expressad.foundation.o0.o0> list) {
        if (this.oon == null || list == null || list.size() == 0) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            com.thinkup.expressad.foundation.o0.o0 o0Var = list.get(i);
            if (o0Var != null) {
                com.thinkup.expressad.foundation.m0.oom.o(this.oon, o0Var.on0o());
            }
        }
    }

    private static boolean o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        try {
            if (com.thinkup.expressad.videocommon.o.o.o() == null) {
                return true;
            }
            com.thinkup.expressad.videocommon.o.o.o();
            return com.thinkup.expressad.videocommon.o.o.o(o0Var);
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    @Override // com.thinkup.expressad.reward.o.o
    public final void o(m mVar) {
        this.m0m = mVar;
    }

    private void o(Runnable runnable) {
        this.m0n = runnable;
    }

    private void o(CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList) throws Throwable {
        this.noo = this.noo;
        this.noo.moo.size();
        this.nno = copyOnWriteArrayList;
        com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass5(this.noo));
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            copyOnWriteArrayList.size();
            Handler handler = this.nmm;
            if (handler != null) {
                handler.sendEmptyMessage(3);
            }
            com.thinkup.expressad.foundation.o0.oo ooVar = this.noo;
            if (ooVar != null) {
                String strN = ooVar.n();
                if (omo.m(strN)) {
                    com.thinkup.expressad.reward.m.o.mm = strN;
                }
            }
            m(copyOnWriteArrayList);
            if (copyOnWriteArrayList.size() > 0) {
                copyOnWriteArrayList.size();
            }
            com.thinkup.expressad.foundation.o0.o0 o0Var = copyOnWriteArrayList.get(0);
            this.nom = copyOnWriteArrayList;
            m(o0Var);
            return;
        }
        if (TextUtils.isEmpty(this.nn0)) {
            this.nn0 = o;
        }
        int i = this.nn0.contains("INSTALL") ? com.thinkup.expressad.foundation.oo.m.ooo : com.thinkup.expressad.foundation.oo.m.o0;
        String str = this.nn0;
        if (this.nmm != null) {
            if (TextUtils.isEmpty(str)) {
                str = "load fail exception";
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = str;
            messageObtain.arg1 = i;
            messageObtain.arg2 = 3;
            if (str.contains(on.mo)) {
                this.nmm.sendMessageAtFrontOfQueue(messageObtain);
            } else {
                this.nmm.sendMessage(messageObtain);
            }
        }
    }

    private void o(com.thinkup.expressad.foundation.o0.o0 o0Var, String str, String str2, com.thinkup.expressad.videocommon.oo.o0 o0Var2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String strM = com.thinkup.expressad.videocommon.m.on.o().m(str);
            Message messageObtain = Message.obtain();
            messageObtain.what = 16;
            messageObtain.obj = new Object[]{o0Var, strM, str2, o0Var2, str};
            Handler handler = this.nmm;
            if (handler != null) {
                handler.sendMessage(messageObtain);
            }
        } catch (Exception unused) {
        }
    }

    public final void o(int i, int i2, int i3) {
        this.n0m = i;
        this.n0n = i2;
        this.no0 = i3;
    }

    public static /* synthetic */ void o(String str, List list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.thinkup.expressad.foundation.o0.o0 o0Var = (com.thinkup.expressad.foundation.o0.o0) it.next();
            if (o0Var.mm0() != null && !TextUtils.isEmpty(o0Var.mm0().oo())) {
                com.thinkup.expressad.videocommon.o.m(str + "_" + o0Var.on00() + "_" + o0Var.noo() + "_" + o0Var.mm0().oo());
                com.thinkup.expressad.videocommon.o.m(o0Var.om0(), o0Var);
            }
        }
    }

    public static /* synthetic */ void o(o0 o0Var, List list) {
        if (o0Var.oon == null || list == null || list.size() == 0) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            com.thinkup.expressad.foundation.o0.o0 o0Var2 = (com.thinkup.expressad.foundation.o0.o0) list.get(i);
            if (o0Var2 != null) {
                com.thinkup.expressad.foundation.m0.oom.o(o0Var.oon, o0Var2.on0o());
            }
        }
    }
}
