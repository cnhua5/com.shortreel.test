package com.bytedance.sdk.openadsdk.core.rlu.kg;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.WorkerThread;
import com.bykv.vk.openvk.fxn.fxn.fxn.fxn;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.component.utils.jq;
import com.bytedance.sdk.component.utils.ke;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.jq.bx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rlu.kg.bh;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.hm.rb.kg.ckl;
import com.bytedance.sdk.openadsdk.hm.sg;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.bytedance.sdk.openadsdk.zu.rlu;
import com.bytedance.sdk.openadsdk.zu.zu;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class gff extends com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn {
    private int deg;
    private boolean ei;
    private final Runnable fe;
    private int fqt;
    private int fsb;
    private boolean hb;
    private long ij;
    private WeakReference<gff.hm> kee;
    private final fxn.InterfaceC0123fxn kwc;
    private int kwn;
    private final ke.fxn ln;
    private int np;
    private sg pjf;
    private WeakReference<fxn> ps;
    private final String qhf;
    private final boolean swx;
    private final boolean wc;
    private kg xtn;
    private long yws;
    private final boolean zk;

    public interface fxn {
        void bh();

        void fxn(int i);
    }

    public gff(Context context, ViewGroup viewGroup, jz jzVar, String str, boolean z, boolean z2, boolean z3, sg sgVar) {
        super(context, jzVar, viewGroup);
        this.ij = 0L;
        this.yws = 0L;
        this.ei = true;
        this.deg = 0;
        this.np = 0;
        this.kwc = new fxn.InterfaceC0123fxn() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.1
            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar) {
                com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.1.1
                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        try {
                            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw, 5);
                            com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw, 5);
                            if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo != null) {
                                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo.fxn(9);
                            }
                        } catch (Exception unused) {
                        }
                        gff.this.zk();
                    }
                });
                com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw.tz();
                if (hmVarTz == null || (hmVarFxn = hmVarTz.fxn()) == null) {
                    return;
                }
                hmVarFxn.hm(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).jq);
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void gff(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar) {
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void hm(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar) {
                com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
                com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw.tz();
                if (hmVarTz != null && (hmVarFxn = hmVarTz.fxn()) != null) {
                    hmVarFxn.kg(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).jq);
                }
                com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw, 3);
                if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo != null) {
                    ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo.fxn(0);
                }
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void kg(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, int i) {
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void rb(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar) {
                com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
                com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw.tz();
                if (hmVarTz != null && (hmVarFxn = hmVarTz.fxn()) != null) {
                    hmVarFxn.gff(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).jq);
                }
                if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo != null) {
                    ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo.fxn(1);
                }
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void kg(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar) throws JSONException {
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).gff.removeCallbacks(gff.this.fe);
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (gff.this.kee != null && gff.this.kee.get() != null) {
                            gff.this.kee.get();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg != null) {
                            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg.kg();
                        }
                    }
                });
                if (gff.this.swx) {
                    return;
                }
                gff gffVar = gff.this;
                gffVar.fxn(gffVar.pjf);
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, long j) throws JSONException {
                if (!((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ums.get()) {
                    gff.this.zn();
                }
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).uhw = false;
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).gff.removeCallbacks(gff.this.fe);
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg != null) {
                            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg.kg();
                        }
                        if (!((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ckl || gff.this.ps == null || gff.this.ps.get() == null) {
                            return;
                        }
                        ((fxn) gff.this.ps.get()).bh();
                    }
                });
                gff.this.ij();
                com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw, 0);
                if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo != null) {
                    ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo.gff();
                }
                gff gffVar = gff.this;
                gffVar.fxn(gffVar.pjf);
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, final com.bykv.vk.openvk.fxn.fxn.fxn.gff.fxn fxnVar2) throws JSONException {
                com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
                if (jz.bh(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw)) {
                    com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.1.5
                        @Override // com.bytedance.sdk.openadsdk.rmu.hm
                        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                            try {
                                fxnVar3.kg("video_player");
                                fxnVar3.hm(qhf.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw));
                                fxnVar3.fxn(BuildConfig.VERSION_NAME);
                            } catch (Throwable unused) {
                            }
                            return fxnVar3;
                        }
                    });
                }
                String unused = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).fxn;
                fxnVar2.fxn();
                fxnVar2.kg();
                fxnVar2.gff();
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        int iFxn = fxnVar2.fxn();
                        int iKg = fxnVar2.kg();
                        if (!gff.this.mve() || iKg == -1004) {
                            if (gff.this.hm(iFxn, iKg)) {
                                String unused2 = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).fxn;
                                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw, (WeakReference<Context>) null, false);
                                gff.this.kg(true);
                                gff.this.rb();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg != null) {
                                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg.kg();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).zn != null) {
                                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).zn.kg(gff.this.yws, com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).jq, ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).rz));
                            }
                            if (gff.this.kee == null || gff.this.kee.get() == null || gff.this.mve()) {
                                return;
                            }
                            ((gff.hm) gff.this.kee.get()).fxn(iFxn, iKg);
                        }
                    }
                });
                gff.this.fxn(fxnVar2);
                com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw.tz();
                if (hmVarTz != null && (hmVarFxn = hmVarTz.fxn()) != null) {
                    hmVarFxn.fxn(com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.GENERAL_LINEAR_AD_ERROR);
                }
                com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw, 6);
                com.bytedance.sdk.openadsdk.bx.fxn.gff.kg(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw);
                if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo != null) {
                    ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo.fxn(14);
                }
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, boolean z4) {
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg != null) {
                            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg.kg();
                        }
                    }
                });
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, int i, int i2) {
                jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        gff.this.kee();
                    }
                });
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, int i, int i2, int i3) {
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).uhw = true;
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg != null) {
                            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg.rmu();
                            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).gff.postDelayed(gff.this.fe, 8000L);
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw, 2);
                if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo != null) {
                    ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo.fxn(4);
                }
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, int i) {
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).uhw = false;
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).gff.removeCallbacks(gff.this.fe);
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.1.10
                    @Override // java.lang.Runnable
                    public void run() {
                        ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg.kg();
                    }
                });
                com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw, 0);
                if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo != null) {
                    ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ggo.fxn(5);
                }
            }

            @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
            public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, final long j, final long j2) throws JSONException {
                if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).jq) < 50) {
                    return;
                }
                if (!((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).ums.get()) {
                    gff.this.zn();
                }
                gff gffVar = gff.this;
                gffVar.fxn(gffVar.pjf);
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        gff.this.fxn(j, j2);
                        gff.this.kg(j, j2);
                    }
                });
            }
        };
        this.fqt = 0;
        this.fe = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg != null) {
                    ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).tw, (WeakReference<Context>) null, false);
                    ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg.kg();
                    gff.this.kg(true);
                    String unused = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).fxn;
                }
            }
        };
        this.ln = new ke.fxn() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.6
            @Override // com.bytedance.sdk.component.utils.ke.fxn
            @WorkerThread
            public void fxn(Context context2, Intent intent, boolean z4, final int i) {
                yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        gff.this.bh(i);
                    }
                });
            }
        };
        this.hb = false;
        this.kwn = je.gff(context);
        fxn(z);
        this.qhf = str;
        try {
            this.deg = viewGroup.getWidth();
            this.np = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        fxn(context);
        this.swx = true;
        this.wc = z2;
        this.zk = z3;
        if (sgVar != null) {
            this.pjf = sgVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hm(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    private void ei() throws JSONException {
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            if (!gffVar.sg()) {
                this.bh.fxn(false, this.jq, this.xdg);
            } else if (this.rlu) {
                dx();
            } else {
                kg(this.ils);
            }
        }
        if (this.dx.get()) {
            ggo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kee() {
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar;
        int i;
        int i2;
        try {
            if (ps() != null && (gffVar = this.bh) != null && this.ke != null) {
                int iHm = gffVar.hm();
                int iRb = this.bh.rb();
                final int width = this.ke.getWidth();
                final int height = this.ke.getHeight();
                if (width > 0 && height > 0 && iRb > 0 && iHm > 0) {
                    if (iHm == iRb) {
                        i2 = width > height ? height : width;
                        i = i2;
                    } else if (iHm > iRb) {
                        i2 = (int) ((width * 1.0d) / ((iHm * 1.0f) / iRb));
                        i = width;
                    } else {
                        i = (int) ((height * 1.0d) / ((iRb * 1.0f) / iHm));
                        i2 = height;
                    }
                    if (i2 <= height && i2 > 0) {
                        height = i2;
                    }
                    if (i <= width && i > 0) {
                        width = i;
                    }
                    this.gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.5
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                                layoutParams.addRule(13);
                                if (gff.this.ps() instanceof TextureView) {
                                    ((TextureView) gff.this.ps()).setLayoutParams(layoutParams);
                                    String unused = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).fxn;
                                } else if (gff.this.ps() instanceof SurfaceView) {
                                    ((SurfaceView) gff.this.ps()).setLayoutParams(layoutParams);
                                    String unused2 = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).fxn;
                                }
                            } catch (Throwable unused3) {
                                String unused4 = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).fxn;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            Objects.toString(this.dgx);
            Objects.toString(ps());
        } catch (Throwable th) {
            th.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bykv.vk.openvk.fxn.fxn.fxn.bh.kg ps() {
        rb rbVar;
        if (this.dgx.getResources().getConfiguration().orientation != 1 || (rbVar = this.f20159sg) == null) {
            return null;
        }
        return rbVar.rlu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zk() throws JSONException {
        this.fqt++;
        rb rbVar = this.f20159sg;
        if (rbVar == null) {
            return;
        }
        rbVar.kg();
        gff.fxn fxnVar = this.zn;
        if (fxnVar != null) {
            fxnVar.fxn(this.yws, com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn(this.jq, this.rz));
        }
        this.yws = System.currentTimeMillis() - this.ij;
        if (this.ei) {
            this.f20159sg.fxn(this.tw, (WeakReference<Context>) null, true);
        }
        if (!this.iwp) {
            this.iwp = true;
            long j = this.rz;
            kg(j, j);
            long j2 = this.rz;
            this.jq = j2;
            this.hie = j2;
            kg(this.pjf);
        }
        if (!this.ckl && this.ud) {
            rb(this.f20159sg, null);
        }
        this.zu = true;
    }

    public void bh(boolean z) {
        this.ei = z;
    }

    public void qhf() throws JSONException {
        if (this.bh != null) {
            kg(false);
            ci();
            this.dx.set(false);
            this.iwp = false;
            fxn(this.pjf);
            this.bh.jq();
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void rb() {
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.mvp();
            this.bh = null;
        }
        if (this.ei) {
            if ("embeded_ad".equals(this.qhf)) {
                this.f20159sg.dx();
            } else {
                this.f20159sg.fxn(this.tw, (WeakReference<Context>) null, true);
            }
            this.gff.removeCallbacksAndMessages(null);
            this.mvp.clear();
            if (this.ckl) {
                yws();
            }
        }
    }

    public void sg(boolean z) {
        rb rbVar = this.f20159sg;
        if (rbVar != null) {
            rbVar.fxn();
        }
        rb rbVar2 = this.f20159sg;
        if (rbVar2 != null && z) {
            rbVar2.je();
        }
        ei();
    }

    public void swx() {
        com.bytedance.sdk.openadsdk.core.mvp.bh bhVar = this.ggo;
        if (bhVar != null) {
            bhVar.fxn(13);
        }
    }

    public int wc() {
        return this.fsb;
    }

    public void xdg() {
        if (this.hb || !this.jz) {
            return;
        }
        Context applicationContext = rmu.fxn().getApplicationContext();
        this.hb = true;
        ke.fxn(this.ln, applicationContext);
    }

    public void yws() {
        if (this.hb && this.jz) {
            this.hb = false;
            ke.fxn(this.ln);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bh(int i) {
        rb(i);
        if (i == 4) {
            this.rmu = false;
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void hm() {
        fxn(true, 3);
    }

    private void gff(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar) {
        gffVar.hm(0);
        this.bh.fxn(gffVar);
        this.ij = System.currentTimeMillis();
        this.f20159sg.gff(8);
        this.f20159sg.gff(0);
        fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).bh == null) {
                    return;
                }
                gff.this.ij = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).f20159sg.hm(0);
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).bh.fxn(true, ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).jq, ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) gff.this).xdg);
            }
        });
        if (this.ckl) {
            xdg();
        }
    }

    public void hm(int i) {
        this.fsb = i;
    }

    public void kg(int i, int i2) {
        fxn(i, i2);
        rb rbVar = this.f20159sg;
        if (rbVar == null || i <= 0 || i2 <= 0) {
            return;
        }
        rbVar.gff(i, i2);
        this.f20159sg.fxn(i, i2);
        kee();
    }

    public void fxn(final bh.fxn fxnVar) {
        rb rbVar;
        if (!this.ckl || (rbVar = this.f20159sg) == null) {
            return;
        }
        rbVar.fxn(new bh.fxn() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.gff.2
            @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.bh.fxn
            public void fxn(View view, int i) {
                bh.fxn fxnVar2 = fxnVar;
                if (fxnVar2 != null) {
                    fxnVar2.fxn(view, i);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(long j, long j2) {
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
        this.tw.gff(j);
        this.jq = j;
        this.rz = j2;
        this.f20159sg.fxn(j, j2);
        this.f20159sg.fxn(com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn(j, j2));
        try {
            gff.fxn fxnVar = this.zn;
            if (fxnVar != null) {
                fxnVar.fxn(j, j2);
            }
        } catch (Throwable th) {
            dx.fxn(this.fxn, "onProgressUpdate error: ", th);
        }
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = this.tw.tz();
        if (hmVarTz == null || (hmVarFxn = hmVarTz.fxn()) == null) {
            return;
        }
        hmVarFxn.fxn(j, j2, this.ggo);
    }

    public void fxn(PAGNativeAd pAGNativeAd) {
        rb rbVar;
        if (!this.ckl || (rbVar = this.f20159sg) == null) {
            return;
        }
        rbVar.fxn(pAGNativeAd);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void gff() {
        rb rbVar = this.f20159sg;
        if (rbVar != null) {
            rbVar.fxn();
        }
        rb rbVar2 = this.f20159sg;
        if (rbVar2 != null) {
            rbVar2.je();
        }
        ei();
    }

    private void rb(int i) {
        if (this.kwn == i) {
            return;
        }
        this.kwn = i;
        if (i != 4 && i != 0) {
            this.je = false;
        }
        if (!this.je && !rlu() && this.wc) {
            gff(2, i);
        }
        WeakReference<fxn> weakReference = this.ps;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ps.get().fxn(this.kwn);
    }

    public void fxn(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        this.deg = i;
        this.np = i2;
    }

    public void fxn(kg kgVar) {
        this.xtn = kgVar;
    }

    private void fxn(Context context) {
        ViewGroup rluVar;
        gff gffVar;
        if (this.ckl) {
            rluVar = new zu(context);
        } else {
            rluVar = new rlu(context);
        }
        ViewGroup viewGroup = rluVar;
        if (this.ckl) {
            gffVar = this;
            gffVar.f20159sg = new rb(context, viewGroup, true, 17, this.tw, gffVar, iwp());
        } else {
            gffVar = this;
            gffVar.f20159sg = new hm(context, viewGroup, true, 17, gffVar.tw, gffVar, false);
        }
        gffVar.f20159sg.fxn(this);
    }

    private boolean gff(int i, int i2) {
        if (i2 == 0) {
            kg();
            this.rmu = true;
            rb rbVar = this.f20159sg;
            if (rbVar != null) {
                rbVar.fxn(this.tw, (WeakReference<Context>) null, false);
            }
        }
        if (i2 != 4 && i2 != 0) {
            rb rbVar2 = this.f20159sg;
            if (rbVar2 != null) {
                rbVar2.fxn();
            }
            kg();
            this.rmu = true;
            this.je = false;
            rb rbVar3 = this.f20159sg;
            if (rbVar3 != null) {
                return rbVar3.fxn(i, this.tw.zc(), this.zk);
            }
        } else if (i2 == 4) {
            this.rmu = false;
            rb rbVar4 = this.f20159sg;
            if (rbVar4 != null) {
                rbVar4.ckl();
            }
        }
        return true;
    }

    public com.bytedance.sdk.openadsdk.core.mvp.bh fxn(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (!this.tw.jv()) {
            return null;
        }
        if (this.ggo == null) {
            this.ggo = com.bytedance.sdk.openadsdk.core.mvp.bh.fxn();
        }
        this.ggo.fxn(view, this.tw);
        if (list != null && list.size() > 0) {
            for (Pair<View, FriendlyObstructionPurpose> pair : list) {
                if (pair != null) {
                    Object obj = pair.second;
                    this.ggo.fxn((View) pair.first, obj == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) obj);
                }
            }
        }
        return this.ggo;
    }

    public void gff(int i) {
        rb(i);
        if (i == 4) {
            this.rmu = false;
            gff();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn
    public void fxn(gff.hm hmVar) {
        this.kee = new WeakReference<>(hmVar);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void fxn() {
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.jq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn, com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public boolean fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar) {
        super.fxn(gffVar);
        if (this.bh != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
            return true;
        }
        if (TextUtils.isEmpty(gffVar.xdg())) {
            return false;
        }
        kg(false);
        gffVar.xdg();
        gffVar.kg(com.bytedance.sdk.openadsdk.ums.fxn.fxn("player_force_raw_url", 0) == 1);
        int i = this.fsb + 1;
        this.fsb = i;
        gffVar.rb = i;
        kg(gffVar);
        ci();
        com.bytedance.sdk.openadsdk.core.mvp.bh bhVar = this.ggo;
        if (bhVar != null) {
            bhVar.fxn(false, 0.0f);
        }
        if (!bx.kg(this.qhf) || this.jq <= 0) {
            this.jq = gffVar.hie();
        }
        if (bx.kg(this.qhf) && this.jq == this.rz) {
            this.jq = 0L;
        }
        if (gffVar.hie() <= 0) {
            this.iwp = false;
            this.dx.set(false);
        } else {
            long jHie = gffVar.hie();
            this.jq = jHie;
            this.hie = Math.max(this.hie, jHie);
        }
        rb rbVar = this.f20159sg;
        if (rbVar != null) {
            rbVar.fxn();
            if (this.fqt == 0) {
                this.f20159sg.sg();
            }
            this.f20159sg.gff(gffVar.tw(), gffVar.jq());
            this.f20159sg.gff(this.ke);
            this.f20159sg.fxn(gffVar.tw(), gffVar.jq());
        }
        if (this.bh == null) {
            com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar2 = new com.bytedance.sdk.openadsdk.core.rlu.hm.gff();
            this.bh = gffVar2;
            gffVar2.fxn(this.kwc);
        }
        je();
        this.yws = 0L;
        try {
            gff(gffVar);
            return true;
        } catch (Exception e) {
            fxn(new com.bykv.vk.openvk.fxn.fxn.fxn.gff.fxn(-10, 0, e.getMessage()));
            dx.gff(this.fxn, "[video] invoke NativeVideoController#playVideo cause exception :".concat(String.valueOf(e)));
            return false;
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void fxn(boolean z, int i) {
        if (!this.iwp && this.dx.get()) {
            if (z) {
                fxn(i, false);
                this.iwp = false;
            } else {
                ax();
            }
        }
        rb();
        com.bytedance.sdk.openadsdk.core.mvp.bh bhVar = this.ggo;
        if (bhVar != null) {
            bhVar.hm();
        }
    }

    public final void fxn(int i, boolean z) {
        if (z || this.ci) {
            if (z) {
                this.ci = false;
            }
            if (this.iwp || !this.dx.get()) {
                return;
            }
            ckl.fxn fxnVar = new ckl.fxn();
            fxnVar.kg(bh());
            fxnVar.hm(jq());
            fxnVar.gff(sg());
            fxnVar.gff(i);
            fxnVar.hm(tw());
            com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(this.f20159sg, fxnVar, this.pjf);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, View view) {
        com.bytedance.sdk.openadsdk.core.rlu.hm.gff gffVar = this.bh;
        if (gffVar == null) {
            return;
        }
        if (gffVar.bh()) {
            kg();
            this.f20159sg.kg(true, false);
            this.f20159sg.bh();
            return;
        }
        if (!this.bh.sg()) {
            rb rbVar = this.f20159sg;
            if (rbVar != null) {
                rbVar.gff(this.ke);
            }
            rb(this.jq);
            rb rbVar2 = this.f20159sg;
            if (rbVar2 != null) {
                rbVar2.kg(false, false);
                return;
            }
            return;
        }
        sg(false);
        rb rbVar3 = this.f20159sg;
        if (rbVar3 != null) {
            rbVar3.kg(false, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn
    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, View view, boolean z) {
        gff(!this.ud);
        if (this.dgx instanceof Activity) {
            rb rbVar = this.f20159sg;
            if (rbVar != null) {
                rbVar.kg(this.ke);
                this.f20159sg.gff(false);
            }
            fxn(1);
            WeakReference<gff.kg> weakReference = this.mve;
            gff.kg kgVar2 = weakReference != null ? weakReference.get() : null;
            if (kgVar2 != null) {
                kgVar2.fxn(this.ud);
            }
        }
    }

    public void fxn(fxn fxnVar) {
        this.ps = new WeakReference<>(fxnVar);
    }
}
