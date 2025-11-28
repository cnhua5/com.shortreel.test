package com.bytedance.sdk.openadsdk.core.rlu.hm;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.webkit.ProxyConfig;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.component.utils.jq;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.bx.kg.rb;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mvp.bh;
import com.bytedance.sdk.openadsdk.core.mvp.hm;
import com.bytedance.sdk.openadsdk.core.rlu.hm.gff;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.hm.sg;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;
import com.bytedance.sdk.openadsdk.zu.zu;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class fxn extends com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn {
    private final Runnable deg;
    private boolean ei;
    protected long ij;
    private final int kee;
    private InterfaceC0204fxn np;
    private final AtomicBoolean ps;
    private final sg qhf;
    final gff.kg swx;
    private long wc;
    protected boolean yws;
    private long zk;

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn$1, reason: invalid class name */
    public class AnonymousClass1 implements gff.kg {
        private boolean kg = true;

        public AnonymousClass1() {
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar) {
            hm hmVarFxn;
            if (fxn.this.ps.compareAndSet(false, true)) {
                String unused = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).fxn;
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.1.1
                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo != null) {
                            try {
                                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo.fxn(9);
                            } catch (Exception unused2) {
                            }
                        }
                        fxn.this.deg();
                    }
                });
                com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw.tz();
                if (hmVarTz != null && (hmVarFxn = hmVarTz.fxn()) != null) {
                    long jBh = fxn.this.bh();
                    hmVarFxn.hm(jBh);
                    hmVarFxn.rb(jBh);
                }
                rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw, 5);
                com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw, 5);
                if (fxn.this.np != null) {
                    fxn.this.np.fxn(3);
                }
            }
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void gff(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).fxn;
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void hm(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar) {
            hm hmVarFxn;
            com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw.tz();
            if (hmVarTz != null && (hmVarFxn = hmVarTz.fxn()) != null) {
                hmVarFxn.kg(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).jq);
            }
            rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw, 3);
            if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo != null) {
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo.fxn(0);
            }
            if (fxn.this.np != null) {
                fxn.this.np.fxn(2);
            }
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void kg(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, int i) {
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void rb(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar) {
            rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw, 0);
            if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo != null) {
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo.fxn(1);
            }
            if (fxn.this.np != null) {
                fxn.this.np.fxn(1);
            }
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void kg(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).fxn;
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.removeCallbacks(fxn.this.deg);
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg != null) {
                        ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg.kg();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, long j) throws JSONException {
            String unused = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).fxn;
            if (!((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).dx.get()) {
                fxn.this.zn();
            }
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).uhw = false;
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.removeCallbacks(fxn.this.deg);
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg != null) {
                        ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg.kg();
                    }
                }
            });
            if (!((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).dx.get()) {
                fxn fxnVar2 = fxn.this;
                fxnVar2.ij = j;
                fxnVar2.fxn(fxnVar2.qhf);
                fxn.this.ij();
            }
            if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo != null) {
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo.gff();
            }
            rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw, 0);
            if (fxn.this.np != null) {
                fxn.this.np.fxn(1);
            }
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, com.bykv.vk.openvk.fxn.fxn.fxn.gff.fxn fxnVar2) throws JSONException {
            hm hmVarFxn;
            String unused = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).fxn;
            fxnVar2.fxn();
            fxnVar2.kg();
            fxnVar2.gff();
            if (jz.bh(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw)) {
                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.1.5
                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar3 = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        try {
                            fxnVar3.kg("video_player");
                            fxnVar3.hm(qhf.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw));
                            fxnVar3.fxn(BuildConfig.VERSION_NAME);
                        } catch (Throwable unused2) {
                        }
                        return fxnVar3;
                    }
                });
            }
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.removeCallbacks(fxn.this.deg);
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.1.6
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg != null) {
                        ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg.kg();
                    }
                    if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).zn != null) {
                        ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).zn.kg(fxn.this.zk, com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).jq, ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).rz));
                    }
                }
            });
            fxn.this.fxn(fxnVar2);
            rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw, 6);
            com.bytedance.sdk.openadsdk.bx.fxn.gff.kg(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw);
            if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo != null) {
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo.fxn(14);
            }
            if (fxn.this.np != null) {
                fxn.this.np.fxn(4);
            }
            com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw.tz();
            if (hmVarTz == null || (hmVarFxn = hmVarTz.fxn()) == null) {
                return;
            }
            hmVarFxn.fxn(com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.GENERAL_LINEAR_AD_ERROR);
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, boolean z) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).fxn;
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.removeCallbacks(fxn.this.deg);
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg != null) {
                        ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg.kg();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, int i, int i2) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).fxn;
            jq.fxn().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).bh == null) {
                        return;
                    }
                    try {
                        final float fHm = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).bh.hm();
                        final float fRb = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).bh.rb();
                        if (fHm == 0.0f || fRb == 0.0f) {
                            return;
                        }
                        ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.1.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!fxn.this.np()) {
                                    fxn.this.fxn(fHm, fRb);
                                    return;
                                }
                                if (dx.kg(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw) || ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).bx.bh == 4) {
                                    fxn.this.fxn(true, fHm, fRb);
                                    return;
                                }
                                if (dx.gff(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw)) {
                                    fxn.this.fxn(true, fHm, fRb);
                                    return;
                                }
                                if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw.mcr() == 3) {
                                    fxn.this.fxn(true, fHm, fRb);
                                } else if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw.mcr() == 0) {
                                    fxn.this.gff(fHm, fRb);
                                } else {
                                    fxn.this.kg(fHm, fRb);
                                }
                            }
                        });
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.dx.gff(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).fxn, th.getMessage());
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, int i, int i2, int i3) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).fxn;
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).uhw = true;
            fxn.this.ps();
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.1.9
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg != null) {
                        ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg.rmu();
                    }
                }
            });
            rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw, 3);
            if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo != null) {
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo.fxn(4);
            }
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, int i) {
            String unused = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).fxn;
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).uhw = false;
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.removeCallbacks(fxn.this.deg);
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.1.10
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg != null) {
                        ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg.kg();
                    }
                }
            });
            rb.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw, 0);
            if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo != null) {
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo.fxn(5);
            }
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.fxn.InterfaceC0123fxn
        public void fxn(final com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVar, long j, long j2) throws JSONException {
            long j3;
            long j4;
            hm hmVarFxn;
            if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).jq) < 50) {
                return;
            }
            if (!((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).dx.get()) {
                fxn.this.zn();
            }
            fxn fxnVar2 = fxn.this;
            fxnVar2.fxn(fxnVar2.qhf);
            fxn.this.fxn(j, j2);
            fxn.this.kg(j, j2);
            com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw.tz();
            if (hmVarTz == null || (hmVarFxn = hmVarTz.fxn()) == null) {
                j3 = j;
                j4 = j2;
            } else {
                j3 = j;
                j4 = j2;
                hmVarFxn.fxn(j3, j4, ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).ggo);
            }
            if (!this.kg || j4 - j3 >= 500) {
                return;
            }
            this.kg = false;
            ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).gff.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.1.2
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass1.this.fxn(fxnVar);
                }
            }, 1000L);
        }

        @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.gff.kg
        public void fxn(int i, int i2) throws JSONException {
            fxn.this.ei();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn$fxn, reason: collision with other inner class name */
    public interface InterfaceC0204fxn {
        void fxn(int i);
    }

    public fxn(Context context, ViewGroup viewGroup, jz jzVar, sg sgVar) {
        super(context, jzVar, viewGroup);
        this.wc = 0L;
        this.zk = 0L;
        this.ei = false;
        this.ij = 0L;
        this.yws = false;
        this.ps = new AtomicBoolean(false);
        this.swx = new AnonymousClass1();
        this.deg = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).zn != null) {
                    fxn.this.xdg();
                    ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).zn.fxn();
                }
            }
        };
        this.qhf = sgVar;
        this.kee = jzVar.xs();
        if (jzVar.jv() && this.ke != null) {
            if (this.ggo == null) {
                this.ggo = bh.fxn();
            }
            this.ggo.fxn(this.ke, jzVar);
        }
        com.bytedance.sdk.openadsdk.core.rlu.kg.rb rbVar = new com.bytedance.sdk.openadsdk.core.rlu.kg.rb(context.getApplicationContext(), new zu(context), true, 17, this.tw, this);
        this.f20159sg = rbVar;
        rbVar.fxn(this);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn
    public boolean uhw() {
        return true;
    }

    public void xdg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deg() throws JSONException {
        if (this.f20159sg == null) {
            return;
        }
        this.gff.removeCallbacks(this.deg);
        this.f20159sg.kg();
        this.zk = System.currentTimeMillis() - this.wc;
        if (!this.ei) {
            this.ei = true;
            long j = this.rz;
            kg(j, j);
            long j2 = this.rz;
            this.jq = j2;
            this.hie = j2;
            kg(this.qhf);
        }
        gff.fxn fxnVar = this.zn;
        if (fxnVar != null) {
            fxnVar.fxn(this.zk, com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn(this.jq, this.rz));
        }
        this.zu = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ei() throws JSONException {
        kg(this.qhf);
        this.bx.rb = this.bh.dx();
        if (jz.bh(this.tw)) {
            com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.2
                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    try {
                        fxnVar.kg("video_player");
                        fxnVar.hm(qhf.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).tw));
                        fxnVar.fxn(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return fxnVar;
                }
            });
        }
        ci();
        this.dx.set(false);
        this.ps.set(false);
        fxn(this.qhf);
    }

    private void kee() {
        this.bh.gff(rz());
        this.bh.fxn(this.bx);
        this.wc = System.currentTimeMillis();
        this.f20159sg.gff(8);
        this.f20159sg.gff(0);
        fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).bh == null) {
                    return;
                }
                fxn.this.wc = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg.hm(0);
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).bh.fxn(true, ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).jq, ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).xdg);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean np() {
        return this.tw.tj() == 100.0f;
    }

    private boolean pjf() {
        return qhf() == null || this.bh == null || (!com.bytedance.sdk.openadsdk.core.dgx.hm.fxn(this.tw.bfa()) ? this.tw.hx() != null : this.tw.jt() != null) || this.tw.fa() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ps() {
        int i = this.bx.bh;
        int iYws = (i == 2 || i == 1) ? rmu.hm().yws() * 1000 : i == 4 ? rmu.hm().tw(String.valueOf(this.kee)) : 5000;
        this.gff.removeCallbacks(this.deg);
        this.gff.postDelayed(this.deg, iYws);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void hm() {
        gff gffVar = this.bh;
        if (gffVar == null) {
            return;
        }
        gffVar.mvp();
        this.bh = null;
        com.bytedance.sdk.openadsdk.core.rlu.kg.rb rbVar = this.f20159sg;
        if (rbVar != null) {
            rbVar.jq();
        }
        this.gff.removeCallbacks(this.deg);
        this.gff.removeCallbacksAndMessages(null);
        bh bhVar = this.ggo;
        if (bhVar != null) {
            bhVar.hm();
        }
    }

    public com.bykv.vk.openvk.fxn.fxn.fxn.bh.kg qhf() {
        com.bytedance.sdk.openadsdk.core.rlu.kg.rb rbVar = this.f20159sg;
        if (rbVar != null) {
            return rbVar.rlu();
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void rb() {
        hm();
    }

    public void swx() throws JSONException {
        hm hmVarFxn;
        if (this.ei || !this.dx.get()) {
            return;
        }
        ggo();
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = this.tw.tz();
        if (hmVarTz == null || (hmVarFxn = hmVarTz.fxn()) == null) {
            return;
        }
        hmVarFxn.gff(bh());
    }

    public void wc() {
        bh bhVar = this.ggo;
        if (bhVar != null) {
            bhVar.fxn(2);
        }
    }

    public void yws() {
        this.swx.fxn((com.bykv.vk.openvk.fxn.fxn.fxn.fxn) null, 0, 0);
    }

    public void zk() {
        bh bhVar = this.ggo;
        if (bhVar != null) {
            bhVar.fxn(13);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void gff() throws JSONException {
        hm hmVarFxn;
        com.bytedance.sdk.openadsdk.core.rlu.kg.rb rbVar = this.f20159sg;
        if (rbVar != null) {
            rbVar.fxn();
            this.f20159sg.ckl();
            this.f20159sg.je();
        }
        gff gffVar = this.bh;
        if (gffVar != null) {
            if (gffVar.sg()) {
                if (this.rlu) {
                    if (com.bytedance.sdk.openadsdk.core.jq.iwp()) {
                        this.bh.kg(3);
                        gff gffVar2 = this.bh;
                        gffVar2.fxn(false, gffVar2.rmu(), this.xdg);
                    } else {
                        dx();
                    }
                } else {
                    kg(this.ils);
                }
            } else {
                this.bh.fxn(false, this.jq, this.xdg);
            }
        }
        if (this.ei || !this.dx.get()) {
            return;
        }
        ggo();
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = this.tw.tz();
        if (hmVarTz == null || (hmVarFxn = hmVarTz.fxn()) == null) {
            return;
        }
        hmVarFxn.gff(bh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void kg(float r12, float r13) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.kg(float, float):void");
    }

    public void fxn(boolean z, float f, float f2) {
        try {
            Objects.toString(this.tw.rrd());
            if (!pjf() || z) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f, (int) f2);
                layoutParams.addRule(13);
                if (qhf() != null) {
                    if (qhf() instanceof TextureView) {
                        ((TextureView) qhf()).setLayoutParams(layoutParams);
                    } else if (qhf() instanceof SurfaceView) {
                        ((SurfaceView) qhf()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.ke.getLayoutParams();
                    if (this.ke.getHeight() > 0) {
                        float fMin = Math.min(this.ke.getWidth() / f, this.ke.getHeight() / f2);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (f * fMin);
                            layoutParams.height = (int) (f2 * fMin);
                            if (qhf() instanceof TextureView) {
                                ((TextureView) qhf()).setLayoutParams(layoutParams);
                            } else if (qhf() instanceof SurfaceView) {
                                ((SurfaceView) qhf()).setLayoutParams(layoutParams);
                            }
                            if (this.bx.bh == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.ke.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.fxn(this.fxn, "changeSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gff(float f, float f2) {
        try {
            if (qhf() != null && this.bh != null) {
                boolean z = this.tw.hyg() == 1;
                int[] iArrKg = wc.kg(rmu.fxn());
                fxn(iArrKg[0], iArrKg[1], f, f2, z);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(final long j, final long j2) {
        this.tw.gff(j);
        this.jq = j;
        this.rz = j2;
        final int iFxn = com.bykv.vk.openvk.fxn.fxn.kg.hm.fxn.fxn(j, j2);
        this.gff.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.5
            @Override // java.lang.Runnable
            public void run() {
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg.fxn(j, j2);
                ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).f20159sg.fxn(iFxn);
                try {
                    if (((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).zn != null) {
                        ((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).zn.fxn(j, j2);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.dx.fxn(((com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn) fxn.this).fxn, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.fxn.fxn, com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public boolean fxn(@NonNull com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar) throws JSONException {
        int iGjo;
        View view;
        super.fxn(gffVar);
        if (this.bh != null) {
            return false;
        }
        gffVar.xdg();
        if (TextUtils.isEmpty(gffVar.xdg())) {
            return false;
        }
        gffVar.kg(com.bytedance.sdk.openadsdk.ums.fxn.fxn("player_force_raw_url", 0) == 1);
        kg(gffVar);
        gffVar.hm(1);
        this.yws = !gffVar.xdg().startsWith(ProxyConfig.MATCH_HTTP);
        if (this.ggo != null) {
            if (this.bx.bh == 1) {
                iGjo = this.tw.rqh();
            } else {
                iGjo = this.tw.gjo();
            }
            ViewGroup viewGroup = this.ke;
            if (viewGroup != null && (view = (View) viewGroup.getParent()) != null) {
                try {
                    View viewFindViewById = view.findViewById(xdg.mvp);
                    View viewFindViewById2 = view.findViewById(xdg.ew);
                    bh bhVar = this.ggo;
                    FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                    bhVar.fxn(viewFindViewById2, friendlyObstructionPurpose);
                    this.ggo.fxn(viewFindViewById, friendlyObstructionPurpose);
                } catch (Throwable unused) {
                }
            }
            this.ggo.fxn(iGjo > 0, iGjo / 1000.0f);
        }
        ci();
        if (gffVar.hie() > 0) {
            long jHie = gffVar.hie();
            this.jq = jHie;
            this.hie = Math.max(this.hie, jHie);
        }
        if (this.jq == this.rz) {
            this.jq = 0L;
        }
        com.bytedance.sdk.openadsdk.core.rlu.kg.rb rbVar = this.f20159sg;
        if (rbVar != null) {
            rbVar.fxn();
            this.f20159sg.sg();
            this.f20159sg.gff(gffVar.tw(), gffVar.jq());
            this.f20159sg.gff(this.ke);
        }
        gff gffVar2 = new gff();
        this.bh = gffVar2;
        gffVar2.fxn(this.swx);
        je();
        this.zk = 0L;
        kee();
        return true;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void fxn(boolean z, int i) {
        hm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(float f, float f2) {
        ViewGroup viewGroup;
        try {
            if (qhf() != null && this.bh != null && (viewGroup = this.ke) != null) {
                float width = viewGroup.getWidth();
                float f3 = f / (width * 1.0f);
                float height = this.ke.getHeight();
                if (f3 <= f2 / (1.0f * height)) {
                    width = f * (height / f2);
                } else {
                    height = f2 * (width / f);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                if (qhf() instanceof TextureView) {
                    ((TextureView) qhf()).setLayoutParams(layoutParams);
                } else if (qhf() instanceof SurfaceView) {
                    ((SurfaceView) qhf()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.fxn(this.fxn, "changeVideoSizeSupportInteraction error", th);
        }
    }

    private void fxn(float f, float f2, float f3, float f4, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        if (f3 <= 0.0f || f4 <= 0.0f) {
            try {
                f3 = this.tw.zc().gff();
                f4 = this.tw.zc().kg();
            } catch (Throwable unused) {
                return;
            }
        }
        if (f4 > 0.0f && f3 > 0.0f) {
            if (z) {
                if (f3 < f4) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
            } else if (f3 > f4) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
            }
            layoutParams.addRule(13);
            if (qhf() != null) {
                if (qhf() instanceof TextureView) {
                    ((TextureView) qhf()).setLayoutParams(layoutParams);
                } else if (qhf() instanceof SurfaceView) {
                    ((SurfaceView) qhf()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.ke.getLayoutParams();
                if (!com.bytedance.sdk.component.adexpress.hm.kg.fxn(rmu.fxn()) || this.ke.getHeight() <= 0 || layoutParams2 == null) {
                    return;
                }
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                this.ke.setLayoutParams(layoutParams2);
            }
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn
    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg kgVar, View view) throws JSONException {
        gff gffVar = this.bh;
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
            com.bytedance.sdk.openadsdk.core.rlu.kg.rb rbVar = this.f20159sg;
            if (rbVar != null) {
                rbVar.gff(this.ke);
            }
            rb(this.jq);
            com.bytedance.sdk.openadsdk.core.rlu.kg.rb rbVar2 = this.f20159sg;
            if (rbVar2 != null) {
                rbVar2.kg(false, false);
                return;
            }
            return;
        }
        gff();
        com.bytedance.sdk.openadsdk.core.rlu.kg.rb rbVar3 = this.f20159sg;
        if (rbVar3 != null) {
            rbVar3.kg(false, false);
        }
    }

    public void fxn(InterfaceC0204fxn interfaceC0204fxn) {
        this.np = interfaceC0204fxn;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff
    public void fxn() throws JSONException {
        if (this.bh != null) {
            ei();
            this.bh.jq();
        }
    }
}
