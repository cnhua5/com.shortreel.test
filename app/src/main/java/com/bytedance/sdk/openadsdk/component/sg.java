package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.component.bh;
import com.bytedance.sdk.openadsdk.core.dx;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.core.model.ci;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.tw;
import com.bytedance.sdk.openadsdk.core.ums;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.utils.swx;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class sg implements mve.fxn {
    private AdSlot bh;
    private final Context fxn;
    private final bh gff;
    private final iwp<com.bytedance.sdk.openadsdk.hm.fxn> kg;

    /* renamed from: sg, reason: collision with root package name */
    private PAGAppOpenAdLoadListener f20102sg;
    private int tw;
    private final AtomicBoolean hm = new AtomicBoolean(false);
    private int rb = 0;
    private volatile int jq = 0;
    private final ci hie = new ci();

    public sg(Context context) {
        if (context != null) {
            this.fxn = context.getApplicationContext();
        } else {
            this.fxn = rmu.fxn();
        }
        this.kg = rmu.gff();
        this.gff = bh.fxn(this.fxn);
    }

    private void gff(final AdSlot adSlot) {
        final swx swxVarKg = swx.kg();
        com.bytedance.sdk.openadsdk.core.model.mve mveVar = new com.bytedance.sdk.openadsdk.core.model.mve();
        mveVar.dgx = this.hie;
        mveVar.hm = 1;
        mveVar.jq = 2;
        this.kg.fxn(adSlot, mveVar, 3, (dx) new ums() { // from class: com.bytedance.sdk.openadsdk.component.sg.1
            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(int i, String str) throws JSONException {
                sg.this.jq = 3;
                sg.this.fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(2, 100, i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
                sg.this.fxn(fxnVar, gffVar, adSlot, swxVarKg);
            }
        });
    }

    private void hm(final AdSlot adSlot) {
        final swx swxVarKg = swx.kg();
        com.bytedance.sdk.openadsdk.core.model.mve mveVar = new com.bytedance.sdk.openadsdk.core.model.mve();
        mveVar.dgx = this.hie;
        mveVar.hm = 1;
        mveVar.jq = 2;
        this.kg.fxn(adSlot, mveVar, 3, new iwp.fxn() { // from class: com.bytedance.sdk.openadsdk.component.sg.2
            @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(int i, String str) throws JSONException {
                sg.this.jq = 3;
                sg.this.fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(2, 100, i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
                sg.this.fxn(fxnVar, gffVar, adSlot, swxVarKg);
            }
        });
    }

    private void kg(@NonNull AdSlot adSlot) {
        this.jq = 1;
        if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
            gff(adSlot);
        } else {
            hm(adSlot);
        }
    }

    public static sg fxn(Context context) {
        return new sg(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg() {
        final swx swxVarKg = swx.kg();
        com.bytedance.sdk.openadsdk.core.model.mve mveVar = new com.bytedance.sdk.openadsdk.core.model.mve();
        mveVar.dgx = this.hie;
        mveVar.hm = 1;
        mveVar.jq = 2;
        this.jq = 1;
        this.kg.fxn(this.bh, mveVar, 3, (dx) new ums() { // from class: com.bytedance.sdk.openadsdk.component.sg.5
            boolean fxn = false;

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
            public String fxn() {
                return sg.this.gff.gff(sg.this.rb);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.dx
            public boolean fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) throws JSONException {
                jz jzVarBh;
                if (fxnVar != null && fxnVar.rb() && (jzVarBh = fxnVar.bh()) != null) {
                    boolean zRb = jz.rb(jzVarBh);
                    if (!jzVarBh.ke() && zRb && TextUtils.isEmpty(sg.this.gff.fxn(jzVarBh))) {
                        this.fxn = false;
                        com.bytedance.sdk.openadsdk.component.hm.fxn.kg(fxnVar.bh());
                    } else {
                        this.fxn = true;
                    }
                    com.bytedance.sdk.openadsdk.core.mvp.gff.hm.fxn(jzVarBh);
                }
                return this.fxn;
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(int i, String str) throws JSONException {
                sg.this.jq = 3;
                sg.this.fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(2, 100, i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
            public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) throws JSONException {
                if (this.fxn) {
                    sg.this.fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(1, 101, fxnVar.bh(), (com.bytedance.sdk.openadsdk.core.model.fxn) null));
                } else {
                    sg sgVar = sg.this;
                    sgVar.fxn(fxnVar, gffVar, sgVar.bh, swxVarKg);
                }
            }
        });
    }

    public void fxn(@NonNull AdSlot adSlot, com.bytedance.sdk.openadsdk.common.bh bhVar, int i) {
        if (bhVar == null) {
            return;
        }
        if (i <= 0) {
            i = 3500;
        }
        this.bh = adSlot;
        this.hie.fxn = !TextUtils.isEmpty(adSlot.getBidAdm());
        if (bhVar instanceof PAGAppOpenAdLoadListener) {
            this.f20102sg = (PAGAppOpenAdLoadListener) bhVar;
        }
        this.rb = fxn(this.bh);
        this.tw = i;
        this.hie.fxn(swx.kg());
        if (this.hie.fxn) {
            kg(this.bh);
        } else {
            new mve(zu.kg().getLooper(), this).sendEmptyMessageDelayed(1, i);
            fxn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gff() throws JSONException {
        jz jzVarHm = this.gff.hm(this.rb);
        if (jzVarHm != null) {
            if (jzVarHm.rrd() == null) {
                jzVarHm.fxn(this.bh);
            }
            com.bytedance.sdk.openadsdk.core.mvp.gff.hm.fxn(jzVarHm);
            boolean zRb = jz.rb(jzVarHm);
            if (!jzVarHm.ke() && zRb) {
                if (TextUtils.isEmpty(this.gff.fxn(jzVarHm))) {
                    fxn(false);
                    com.bytedance.sdk.openadsdk.component.hm.fxn.kg(jzVarHm);
                    return;
                } else {
                    fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(1, 101, jzVarHm, (com.bytedance.sdk.openadsdk.core.model.fxn) null));
                    return;
                }
            }
            fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(1, 101, jzVarHm, (com.bytedance.sdk.openadsdk.core.model.fxn) null));
            return;
        }
        fxn(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(final com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar, AdSlot adSlot, swx swxVar) throws JSONException {
        this.jq = 2;
        if (fxnVar != null && fxnVar.hm() != null && fxnVar.hm().size() != 0) {
            final jz jzVar = fxnVar.hm().get(0);
            long jKwc = jzVar.kwc();
            this.hie.kg = jKwc;
            boolean zSg = jz.sg(jzVar);
            if (jzVar.ke()) {
                fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(1, 100, jzVar, fxnVar));
                return;
            }
            if (!zSg && !jzVar.xir()) {
                if (jz.rb(jzVar)) {
                    int iHie = rmu.hm().hie();
                    if (iHie != 1 && iHie != 3) {
                        fxn(jzVar, adSlot, !this.hie.fxn, fxnVar);
                        if (this.hie.fxn) {
                            com.bytedance.sdk.openadsdk.ckl.gff.fxn(jzVar, swxVar.hm());
                            if (jKwc == 0) {
                                this.hie.fxn(2);
                                fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(1, 100, jzVar, fxnVar));
                                return;
                            } else {
                                zu.kg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.sg.3
                                    @Override // java.lang.Runnable
                                    public void run() throws JSONException {
                                        sg.this.hie.fxn(2);
                                        sg.this.fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(1, 100, jzVar, fxnVar));
                                    }
                                }, jKwc);
                                return;
                            }
                        }
                        return;
                    }
                    ci ciVar = this.hie;
                    ciVar.kg = -1L;
                    ciVar.fxn(3);
                    fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(1, 100, jzVar, fxnVar));
                    fxn(jzVar, adSlot, false, fxnVar);
                    return;
                }
                ci ciVar2 = this.hie;
                ciVar2.kg = -1L;
                ciVar2.fxn(3);
                fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(1, 100, jzVar, fxnVar));
                fxn(jzVar, false, fxnVar);
                return;
            }
            fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(1, 100, jzVar, fxnVar));
            if (jz.rb(jzVar)) {
                fxn(jzVar, adSlot, false, fxnVar);
                return;
            } else {
                fxn(jzVar, false, fxnVar);
                return;
            }
        }
        this.jq = 3;
        fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(2, 100, 20001, tw.fxn(20001)));
        gffVar.fxn(-3);
        gffVar.gff(3);
        com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
    }

    private void fxn() {
        yws.kg(new com.bytedance.sdk.component.tw.tw("tryGetAppOpenAdFromCache") { // from class: com.bytedance.sdk.openadsdk.component.sg.4
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
                    sg.this.kg();
                } else {
                    sg.this.gff();
                }
            }
        });
    }

    private void fxn(boolean z) {
        if (z) {
            this.gff.bh(this.rb);
        }
        kg(this.bh);
    }

    private void fxn(@NonNull final jz jzVar, AdSlot adSlot, final boolean z, final com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        this.gff.fxn(jzVar, adSlot, this.hie, new bh.kg() { // from class: com.bytedance.sdk.openadsdk.component.sg.6
            @Override // com.bytedance.sdk.openadsdk.component.bh.kg
            public void fxn() throws JSONException {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: video load success");
                if (z) {
                    sg.this.jq = 4;
                    com.bytedance.sdk.openadsdk.component.rb.kg kgVar = new com.bytedance.sdk.openadsdk.component.rb.kg(1, 100, jzVar, fxnVar);
                    kgVar.fxn(true);
                    sg.this.fxn(kgVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.bh.kg
            public void fxn(int i, String str) throws JSONException {
                if (z) {
                    sg.this.jq = 5;
                    sg.this.fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(2, 100, 10003, tw.fxn(10003)));
                }
            }
        });
    }

    private void fxn(@NonNull final jz jzVar, final boolean z, final com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        this.gff.fxn(jzVar, this.hie, new bh.fxn() { // from class: com.bytedance.sdk.openadsdk.component.sg.7
            @Override // com.bytedance.sdk.openadsdk.component.bh.fxn
            public void fxn(com.bytedance.sdk.openadsdk.je.fxn.kg kgVar) throws JSONException {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: image load success");
                if (z) {
                    sg.this.jq = 4;
                    com.bytedance.sdk.openadsdk.component.rb.kg kgVar2 = new com.bytedance.sdk.openadsdk.component.rb.kg(1, 100, jzVar, fxnVar);
                    kgVar2.fxn(true);
                    sg.this.fxn(kgVar2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.bh.fxn
            public void fxn() throws JSONException {
                Log.d("TTAppOpenAdLoadManager", "preLoadFail: image load fail");
                if (z) {
                    sg.this.jq = 5;
                    sg.this.fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(2, 100, 10003, tw.fxn(10003)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(com.bytedance.sdk.openadsdk.component.rb.kg kgVar) throws JSONException {
        int iKg = kgVar.kg();
        int iGff = kgVar.gff();
        if (this.hm.get()) {
            return;
        }
        if (iKg != 1) {
            if (iKg == 2 || iKg == 3) {
                PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.f20102sg;
                if (pAGAppOpenAdLoadListener != null) {
                    pAGAppOpenAdLoadListener.onError(kgVar.rb(), kgVar.bh());
                }
                this.hm.set(true);
                if (iKg == 3) {
                    com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(this.jq, this.tw);
                    return;
                }
                return;
            }
            return;
        }
        if (iGff == 100 && !this.hie.fxn) {
            this.gff.fxn(new com.bytedance.sdk.openadsdk.component.rb.fxn(this.rb, kgVar.hm(), kgVar.fxn()));
        }
        if (this.f20102sg != null) {
            this.f20102sg.onAdLoaded(new hm(this.fxn, kgVar.hm(), iGff == 101, this.bh));
        }
        this.hm.set(true);
        if (iGff == 101) {
            com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(kgVar.hm(), this.hie.fxn().hm());
        } else if (iGff == 100) {
            com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(kgVar.hm(), 0, this.hie);
        }
    }

    public int fxn(@NonNull AdSlot adSlot) {
        try {
            return Integer.parseInt(adSlot.getCodeId());
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) throws JSONException {
        if (message.what != 1 || this.hm.get()) {
            return;
        }
        fxn(new com.bytedance.sdk.openadsdk.component.rb.kg(3, 102, 10002, tw.fxn(10002)));
    }
}
