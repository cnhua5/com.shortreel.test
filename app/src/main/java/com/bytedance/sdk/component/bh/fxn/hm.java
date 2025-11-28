package com.bytedance.sdk.component.bh.fxn;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ums;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public class hm {
    public static final hm fxn = new hm();

    /* renamed from: com.bytedance.sdk.component.bh.fxn.hm$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.bh.fxn.gff.fxn.fxn();
        }
    }

    /* renamed from: com.bytedance.sdk.component.bh.fxn.hm$2 */
    public class AnonymousClass2 extends com.bytedance.sdk.component.bh.fxn.rb.rb {
        final /* synthetic */ rb fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, rb rbVar) {
            super(str);
            rbVar = rbVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            hm.this.fxn(rbVar.bh());
        }
    }

    /* renamed from: com.bytedance.sdk.component.bh.fxn.hm$3 */
    public class AnonymousClass3 extends com.bytedance.sdk.component.bh.fxn.rb.rb {
        final /* synthetic */ rb fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, rb rbVar) {
            super(str);
            rbVar = rbVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            hm.this.kg(rbVar.bh());
        }
    }

    /* renamed from: com.bytedance.sdk.component.bh.fxn.hm$4 */
    public class AnonymousClass4 extends com.bytedance.sdk.component.bh.fxn.rb.rb {
        final /* synthetic */ com.bytedance.sdk.component.bh.fxn.hm.fxn fxn;
        final /* synthetic */ rb kg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(String str, com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar, rb rbVar) {
            super(str);
            fxnVar = fxnVar;
            rbVar = rbVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            hm.this.fxn(fxnVar, rbVar.bh());
        }
    }

    /* renamed from: com.bytedance.sdk.component.bh.fxn.hm$5 */
    public class AnonymousClass5 extends com.bytedance.sdk.component.bh.fxn.rb.rb {
        final /* synthetic */ String bh;
        final /* synthetic */ String fxn;
        final /* synthetic */ boolean gff;
        final /* synthetic */ rb hm;
        final /* synthetic */ List kg;
        final /* synthetic */ int rb;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(String str, String str2, List list, boolean z, rb rbVar, int i, String str3) {
            super(str);
            str = str2;
            list = list;
            z = z;
            rbVar = rbVar;
            i = i;
            str = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            hm.this.fxn(str, (List<String>) list, z, rbVar.bh(), i, str);
        }
    }

    /* renamed from: com.bytedance.sdk.component.bh.fxn.hm$6 */
    public class AnonymousClass6 extends com.bytedance.sdk.component.bh.fxn.rb.rb {
        final /* synthetic */ String fxn;
        final /* synthetic */ boolean gff;
        final /* synthetic */ rb kg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(String str, String str2, rb rbVar, boolean z) {
            super(str);
            str = str2;
            rbVar = rbVar;
            z = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            hm.this.fxn(str, rbVar.bh(), z);
        }
    }

    private boolean gff() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    private void kg(fxn fxnVar, Context context) {
        gff.fxn(context, "context == null");
        gff.fxn(fxnVar, "AdLogConfig == null");
        gff.fxn(fxnVar.hm(), "AdLogDepend ==null");
    }

    public void fxn(fxn fxnVar, Context context) {
        kg(fxnVar, context);
        tw.sg().fxn(context);
        tw.sg().fxn(fxnVar.hie());
        tw.sg().kg(fxnVar.sg());
        tw.sg().gff(fxnVar.tw());
        tw.sg().fxn(fxnVar.kg());
        tw.sg().hm(fxnVar.jq());
        tw.sg().rb(fxnVar.bh());
        tw.sg().fxn(fxnVar.fxn() == null ? com.bytedance.sdk.component.bh.fxn.fxn.fxn.rb.fxn : fxnVar.fxn());
        tw.sg().kg(fxnVar.dgx());
        tw.sg().fxn(fxnVar.hm());
        tw.sg().fxn(fxnVar.gff());
        tw.sg().fxn(fxnVar.rb());
        com.bytedance.sdk.component.bh.fxn.kg.gff.gff.fxn(fxnVar.rlu());
        com.bytedance.sdk.component.bh.fxn.kg.gff.gff.kg(fxnVar.mvp());
        fxn(fxnVar);
    }

    public void kg() {
        rb rbVarXdg = tw.sg().xdg();
        if (rbVarXdg == null || tw.sg().bh() == null || rbVarXdg.hm() == null) {
            return;
        }
        if (tw.sg().kg()) {
            if (fxn(tw.sg().bh(), rbVarXdg)) {
                tw.sg().dgx();
                return;
            } else if (gff()) {
                rbVarXdg.hm().execute(new com.bytedance.sdk.component.bh.fxn.rb.rb("stop") { // from class: com.bytedance.sdk.component.bh.fxn.hm.3
                    final /* synthetic */ rb fxn;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(String str, rb rbVarXdg2) {
                        super(str);
                        rbVar = rbVarXdg2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        hm.this.kg(rbVar.bh());
                    }
                });
                return;
            } else {
                kg(rbVarXdg2.bh());
                return;
            }
        }
        tw.sg().dgx();
    }

    public void kg(int i) {
        if (i == 0) {
            com.bytedance.sdk.component.bh.fxn.kg.kg.fxn.kg();
        } else if (i == 1) {
            com.bytedance.sdk.component.bh.fxn.kg.kg.kg.kg();
        }
    }

    private void kg(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar) {
        rb rbVarXdg = tw.sg().xdg();
        if (fxnVar == null || rbVarXdg == null || tw.sg().bh() == null || rbVarXdg.hm() == null) {
            return;
        }
        if (tw.sg().kg()) {
            if (fxn(tw.sg().bh(), rbVarXdg)) {
                tw.sg().fxn(fxnVar);
                return;
            }
            gff();
            if (gff()) {
                rbVarXdg.hm().execute(new com.bytedance.sdk.component.bh.fxn.rb.rb("dispatchEvent") { // from class: com.bytedance.sdk.component.bh.fxn.hm.4
                    final /* synthetic */ com.bytedance.sdk.component.bh.fxn.hm.fxn fxn;
                    final /* synthetic */ rb kg;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(String str, com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar2, rb rbVarXdg2) {
                        super(str);
                        fxnVar = fxnVar2;
                        rbVar = rbVarXdg2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        hm.this.fxn(fxnVar, rbVar.bh());
                    }
                });
                return;
            } else {
                fxn(fxnVar2, rbVarXdg2.bh());
                return;
            }
        }
        tw.sg().fxn(fxnVar2);
    }

    private void fxn(fxn fxnVar) {
        Executor executorRb;
        if (Looper.myLooper() != Looper.getMainLooper() && com.bytedance.sdk.component.bh.fxn.gff.fxn.kg()) {
            com.bytedance.sdk.component.bh.fxn.gff.fxn.fxn();
            return;
        }
        rb rbVarHm = fxnVar.hm();
        if (rbVarHm == null || !com.bytedance.sdk.component.bh.fxn.gff.fxn.kg() || (executorRb = rbVarHm.rb()) == null) {
            return;
        }
        executorRb.execute(new Runnable() { // from class: com.bytedance.sdk.component.bh.fxn.hm.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.bh.fxn.gff.fxn.fxn();
            }
        });
    }

    public void fxn(boolean z) {
        tw.sg().fxn(z);
    }

    private boolean fxn(Context context, rb rbVar) {
        if (context == null || rbVar == null) {
            return false;
        }
        if (rbVar.bh() == 2) {
            return true;
        }
        if (rbVar.bh() == 1) {
            return rbVar.zu();
        }
        try {
            return ums.fxn(context);
        } catch (Throwable th) {
            th.getMessage();
            return true;
        }
    }

    public void fxn() {
        rb rbVarXdg = tw.sg().xdg();
        if (rbVarXdg == null || tw.sg().bh() == null || rbVarXdg.hm() == null) {
            return;
        }
        if (tw.sg().kg()) {
            if (fxn(tw.sg().bh(), rbVarXdg)) {
                tw.sg().jq();
                return;
            } else if (gff()) {
                rbVarXdg.hm().execute(new com.bytedance.sdk.component.bh.fxn.rb.rb("start") { // from class: com.bytedance.sdk.component.bh.fxn.hm.2
                    final /* synthetic */ rb fxn;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(String str, rb rbVarXdg2) {
                        super(str);
                        rbVar = rbVarXdg2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        hm.this.fxn(rbVar.bh());
                    }
                });
                return;
            } else {
                fxn(rbVarXdg2.bh());
                return;
            }
        }
        tw.sg().jq();
    }

    public void fxn(int i) {
        if (i == 0) {
            com.bytedance.sdk.component.bh.fxn.kg.kg.fxn.fxn();
        } else if (i == 1) {
            com.bytedance.sdk.component.bh.fxn.kg.kg.kg.fxn();
        }
    }

    public void fxn(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar) {
        kg(fxnVar);
    }

    public void fxn(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar, int i) {
        if (i == 0) {
            com.bytedance.sdk.component.bh.fxn.kg.kg.fxn.fxn(fxnVar);
        } else if (i == 1) {
            com.bytedance.sdk.component.bh.fxn.kg.kg.kg.fxn(fxnVar);
        }
    }

    public void fxn(String str, List<String> list, boolean z, Map<String, String> map, int i, String str2) {
        rb rbVarXdg = tw.sg().xdg();
        if (rbVarXdg == null || tw.sg().bh() == null || rbVarXdg.hm() == null || !rbVarXdg.tw()) {
            return;
        }
        if (rbVarXdg.bh() == 1) {
            if (list == null || list.isEmpty()) {
                return;
            }
        } else if (rbVarXdg.bh() == 0 && (TextUtils.isEmpty(str) || list == null || list.isEmpty())) {
            return;
        }
        if (tw.sg().kg() && !fxn(tw.sg().bh(), rbVarXdg)) {
            if (gff()) {
                rbVarXdg.hm().execute(new com.bytedance.sdk.component.bh.fxn.rb.rb("trackFailed") { // from class: com.bytedance.sdk.component.bh.fxn.hm.5
                    final /* synthetic */ String bh;
                    final /* synthetic */ String fxn;
                    final /* synthetic */ boolean gff;
                    final /* synthetic */ rb hm;
                    final /* synthetic */ List kg;
                    final /* synthetic */ int rb;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass5(String str3, String str4, List list2, boolean z2, rb rbVarXdg2, int i2, String str22) {
                        super(str3);
                        str = str4;
                        list = list2;
                        z = z2;
                        rbVar = rbVarXdg2;
                        i = i2;
                        str = str22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        hm.this.fxn(str, (List<String>) list, z, rbVar.bh(), i, str);
                    }
                });
                return;
            } else {
                fxn(str4, list2, z2, rbVarXdg2.bh(), i2, str22);
                return;
            }
        }
        tw.sg().fxn(str4, list2, z2, map, i2, str22);
    }

    public void fxn(String str, List<String> list, boolean z, int i, int i2, String str2) {
        if (i == 0) {
            com.bytedance.sdk.component.bh.fxn.kg.kg.fxn.fxn(str, list, z);
        } else if (i == 1) {
            com.bytedance.sdk.component.bh.fxn.kg.kg.kg.fxn(str, list, z, i2, str2);
        }
    }

    public void fxn(String str, boolean z) {
        rb rbVarXdg = tw.sg().xdg();
        if (rbVarXdg == null || tw.sg().bh() == null || rbVarXdg.hm() == null || !rbVarXdg.tw() || (rbVarXdg.bh() == 0 && TextUtils.isEmpty(str))) {
            return;
        }
        if (tw.sg().kg() && !fxn(tw.sg().bh(), rbVarXdg)) {
            if (gff()) {
                rbVarXdg.hm().execute(new com.bytedance.sdk.component.bh.fxn.rb.rb("trackFailed") { // from class: com.bytedance.sdk.component.bh.fxn.hm.6
                    final /* synthetic */ String fxn;
                    final /* synthetic */ boolean gff;
                    final /* synthetic */ rb kg;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass6(String str2, String str3, rb rbVarXdg2, boolean z2) {
                        super(str2);
                        str = str3;
                        rbVar = rbVarXdg2;
                        z = z2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        hm.this.fxn(str, rbVar.bh(), z);
                    }
                });
                return;
            } else {
                fxn(str3, rbVarXdg2.bh(), z2);
                return;
            }
        }
        tw.sg().fxn(str3, z2);
    }

    public void fxn(String str, int i, boolean z) {
        if (i == 0) {
            com.bytedance.sdk.component.bh.fxn.kg.kg.fxn.fxn(str);
        } else if (i == 1) {
            com.bytedance.sdk.component.bh.fxn.kg.kg.kg.fxn(str, z);
        }
    }
}
