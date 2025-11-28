package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.component.reward.dgx;
import com.bytedance.sdk.openadsdk.component.reward.fxn.dgx;
import com.bytedance.sdk.openadsdk.component.reward.rlu;
import com.bytedance.sdk.openadsdk.core.model.bx;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg {
    private static com.bytedance.sdk.openadsdk.fxn.gff.kg gff;
    private static com.bytedance.sdk.openadsdk.fxn.rb.fxn kg;
    private final com.bytedance.sdk.openadsdk.mvp.jq bh;
    private Bundle ckl;
    private com.bytedance.sdk.openadsdk.activity.gff dgx;
    private boolean dx;
    public dgx fxn;
    private final boolean hie;
    private final jz hm;
    private Runnable je;
    private final boolean jq;
    private final boolean mvp;
    private Activity rlu;
    private boolean rmu;

    /* renamed from: sg, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.fxn.rb.fxn f20053sg;
    private com.bytedance.sdk.openadsdk.fxn.gff.kg tw;
    private boolean xdg;
    private int zu;
    private final Bundle rb = new Bundle();
    private final dgx.kg ud = new dgx.kg();

    public static class fxn extends AbstractC0172kg {
        public fxn(kg kgVar, jz jzVar, com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar) {
            super(kgVar, jzVar, gffVar);
        }

        @Override // com.bytedance.sdk.openadsdk.activity.kg.AbstractC0172kg
        public int fxn(jz jzVar) {
            if (jzVar != null) {
                return jzVar.yvh();
            }
            return 5;
        }
    }

    public static class gff implements Runnable {
        private final jz fxn;

        public gff(jz jzVar) {
            this.fxn = jzVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.fxn.xir()) {
                return;
            }
            if (this.fxn.xap()) {
                rlu.fxn(rmu.fxn()).fxn(this.fxn.rrd());
            } else {
                com.bytedance.sdk.openadsdk.component.reward.rb.fxn(rmu.fxn()).fxn(this.fxn.rrd());
            }
        }
    }

    public static class hm extends AbstractC0172kg {
        private boolean dgx;
        private int hie;
        private final int jq;

        public hm(kg kgVar, jz jzVar, com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar) {
            super(kgVar, jzVar, gffVar);
            if (jzVar == null) {
                this.jq = 100;
            } else if (jzVar.gaw() >= 0) {
                this.jq = Math.min(100, jzVar.gaw());
            } else {
                this.jq = rmu.hm().uhw(String.valueOf(jzVar.xs())).bh;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.activity.kg.AbstractC0172kg
        public int fxn(jz jzVar) {
            if (jzVar != null) {
                return jzVar.nc();
            }
            return 30;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.kg.AbstractC0172kg, android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (!this.dgx && this.hm <= this.hie) {
                this.dgx = true;
                tw twVarTw = this.fxn.tw();
                if (twVarTw != null) {
                    twVarTw.kwc();
                }
            }
            super.handleMessage(message);
            return true;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.kg.AbstractC0172kg
        public void fxn(int i, jz jzVar) {
            boolean z = this.rb == 0;
            int i2 = this.hm;
            super.fxn(i, jzVar);
            if (!z) {
                if (this.gff < i2) {
                    this.hie = (int) ((1.0f - (this.jq / 100.0f)) * this.hm);
                    return;
                }
                return;
            }
            if (this.rb == 1) {
                this.hie = 3;
            } else {
                this.hie = (int) ((1.0f - (this.jq / 100.0f)) * this.gff);
            }
            com.bytedance.sdk.openadsdk.component.reward.dgx dgxVar = this.fxn.fxn;
            if (dgxVar != null) {
                dgxVar.fxn(this.hm);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.kg$kg, reason: collision with other inner class name */
    public static abstract class AbstractC0172kg implements Handler.Callback {
        private int ax;
        private boolean bx;
        private int ci;
        private boolean ckl;
        private final Context dgx;
        private int dx;
        private boolean ei;
        protected final kg fxn;
        protected float gff;
        private final com.bytedance.sdk.openadsdk.component.reward.top.gff hie;
        protected int hm;
        private boolean ij;
        private boolean ils;
        private int iwp;
        private int je;
        private int jz;
        private int ke;
        private boolean kee;
        protected jz kg;
        private boolean mve;
        private int qhf;
        protected int rb;
        private boolean rlu;
        private int rz;
        private int swx;
        private int ud;
        private boolean uhw;
        private int ums;
        private int wc;
        private float xdg;
        private boolean yws;
        private boolean zk;
        private int zn;
        private boolean zu;
        private final Handler jq = new Handler(Looper.getMainLooper(), this);
        private final int mvp = 1000;
        protected int bh = -1;
        private int rmu = 1000;
        private boolean ggo = false;

        /* renamed from: sg, reason: collision with root package name */
        boolean f20055sg = false;
        public int tw = -1;

        public AbstractC0172kg(kg kgVar, jz jzVar, com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar) {
            this.fxn = kgVar;
            this.kg = jzVar;
            this.hie = gffVar;
            this.dgx = gffVar.getContext();
            this.hm = fxn(jzVar);
        }

        private void dgx() {
            if (this.fxn.ggo()) {
                this.hie.showSkipButton();
                this.rlu = true;
            } else {
                this.zu = true;
                this.hie.showCloseButton();
            }
            this.hie.setShowPlayableNextAd(false, this.kg);
        }

        private void hie() {
            int i = this.bh;
            if (i > 0) {
                this.bh = i - 1;
            }
            if (this.bh == 0 && this.ckl) {
                this.ckl = false;
                kg kgVar = this.fxn;
                if (kgVar == null || kgVar.tw() == null) {
                    return;
                }
                tw twVarTw = this.fxn.tw();
                if (twVarTw instanceof com.bytedance.sdk.openadsdk.activity.rb) {
                    ((com.bytedance.sdk.openadsdk.activity.rb) twVarTw).hie();
                }
            }
        }

        private void hm(int i) {
            if (this.bh > 0 && this.ckl && i == 3) {
                this.rb = i;
                fxn(i, 1000);
            }
        }

        private void mvp() {
            com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar;
            if (this.mve || this.rlu || this.zu || (gffVar = this.hie) == null) {
                return;
            }
            gffVar.setShowEndCardNextAd(true, this.kg);
        }

        private void rb(int i) {
            if (this.kee && i == 4) {
                this.rb = i;
                fxn(i, 1000);
            }
        }

        private void rlu() {
            int i = this.ci;
            int i2 = this.swx;
            boolean z = this.ei;
            int i3 = this.wc;
            int i4 = this.qhf;
            if (i < i2 || z) {
                return;
            }
            if (i3 >= i4) {
                this.zk = false;
            } else {
                this.wc = i3 + 1;
                zu();
            }
        }

        private void zu() {
            tw twVarTw;
            this.ei = true;
            this.ci = 0;
            kg kgVar = this.fxn;
            if (kgVar == null || (twVarTw = kgVar.tw()) == null || twVarTw.uws()) {
                return;
            }
            mvp();
        }

        public void bh() {
            this.uhw = true;
        }

        public int fxn() {
            return this.hm;
        }

        public abstract int fxn(jz jzVar);

        public void gff() {
            this.jq.removeMessages(this.rb);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i == 1 || i == 2) {
                fxn(message);
            } else if (i == 3) {
                if (this.bh > 0) {
                    hie();
                    if (this.bh >= 0) {
                        fxn(message.what, 1000);
                    }
                }
            } else if (i == 4) {
                if (this.kee) {
                    rb();
                    if (this.kee && !this.mve) {
                        fxn(message.what, 1000);
                    }
                }
            } else if (i == 5 && this.zk) {
                sg();
                if (this.zk && !this.mve) {
                    fxn(message.what, 1000);
                }
            }
            return true;
        }

        public void jq() {
            if (this.zk) {
                this.ei = true;
            }
        }

        public void kg() {
            this.kee = false;
            this.zk = false;
            this.f20055sg = false;
            this.zn = 0;
            this.tw = -1;
            this.ei = false;
            this.qhf = 0;
            this.ci = 0;
            this.ax = 0;
            this.bx = false;
            this.wc = 0;
            this.ggo = false;
            com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar = this.hie;
            if (gffVar != null) {
                gffVar.setShowPlayableNextAd(false, this.kg);
            }
        }

        public void sg() {
            if (this.uhw && this.zk && !this.mve) {
                int i = this.ax;
                int i2 = this.ci;
                boolean z = this.bx;
                int i3 = i + 1;
                this.ax = i3;
                this.ci = i2 + 1;
                if (z && i3 >= this.rz) {
                    mvp();
                }
                if (this.ij || this.ils) {
                    rlu();
                }
            }
        }

        public void tw() {
            if (this.zk) {
                mvp();
                this.ei = false;
            }
        }

        public void fxn(boolean z) {
            this.bx = z;
            this.ci = 0;
            if (z) {
                int i = this.ums;
                int i2 = this.ud;
                this.je = i - i2;
                this.jz = i2;
                this.iwp = i;
            }
        }

        public void gff(int i) {
            this.bh = i;
            if (i > 0) {
                this.ckl = true;
                if (this.hm <= 0 || this.rlu) {
                    hm(3);
                }
            }
        }

        public void hm() {
            if (this.rlu || this.zu) {
                return;
            }
            fxn(-1);
            this.ggo = true;
            com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar = this.hie;
            if (gffVar != null) {
                gffVar.setSkipText("");
                this.hie.setShowEndCardNextAd(true, this.kg);
            }
        }

        public void rb() {
            if (this.uhw && this.kee) {
                if (this.zu) {
                    this.kee = false;
                }
                if (this.mve) {
                    return;
                }
                int i = this.ke;
                boolean z = this.bx;
                int i2 = i + 1;
                this.ke = i2;
                if (z) {
                    this.iwp = this.ums;
                } else {
                    this.iwp = this.je + this.ud;
                }
                if (i2 >= this.je) {
                    if (!this.f20055sg) {
                        this.zn++;
                        this.f20055sg = true;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("click_countdown_remaining", this.hm);
                            jSONObject.put("hint_sequence", this.zn);
                            com.bytedance.sdk.openadsdk.hm.gff.hm(this.kg, this.fxn.tw().b_(), jSONObject);
                        } catch (Throwable unused) {
                        }
                    }
                    com.bytedance.sdk.openadsdk.activity.gff gffVar = this.fxn.dgx;
                    int i3 = this.jz;
                    this.jz = i3 - 1;
                    gffVar.fxn(i3, this.hm);
                } else {
                    this.f20055sg = false;
                    this.fxn.dgx.fxn(-1, this.hm);
                }
                if (this.bx && this.ke >= this.dx) {
                    boolean z2 = this.rlu;
                    boolean z3 = this.zu;
                    if (!z2 && !z3) {
                        this.hie.setShowPlayableNextAd(true, this.kg);
                    }
                }
                if (this.ke < this.iwp || this.fxn.tw() == null) {
                    return;
                }
                tw twVarTw = this.fxn.tw();
                if (twVarTw instanceof com.bytedance.sdk.openadsdk.activity.rb) {
                    this.jq.removeMessages(4);
                    ((com.bytedance.sdk.openadsdk.activity.rb) twVarTw).hie();
                }
            }
        }

        public void fxn(int i) {
            int i2 = this.rb;
            if (i != -1) {
                this.tw = i;
            }
            this.jq.removeMessages(i2);
        }

        private void fxn(@NonNull Message message) {
            if (this.hm > 0) {
                com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar = this.hie;
                StringBuilder sb = new StringBuilder();
                int i = this.hm;
                this.hm = i - 1;
                sb.append(i);
                sb.append("s");
                gffVar.setSkipText(sb.toString());
                hie();
                rb();
                if (this.hm >= 0) {
                    fxn(message.what, this.rmu);
                }
                sg();
                return;
            }
            hm(3);
            rb(4);
            fxn(5, true);
            dgx();
        }

        public void kg(int i) {
            if (this.tw != 2 || i == 1) {
                if (i != -1) {
                    this.tw = i;
                }
                if (this.jq.hasMessages(this.rb) || this.ggo) {
                    return;
                }
                kg kgVar = this.fxn;
                if (kgVar == null || kgVar.tw() == null || this.fxn.tw().ke() == null || !this.fxn.tw().ke().dgx.get()) {
                    int i2 = this.hm;
                    boolean z = this.rlu;
                    int i3 = this.rb;
                    if (i3 == 1 || i3 == 2) {
                        if (i2 < 0 || z || this.zu) {
                            return;
                        }
                        this.jq.sendEmptyMessageDelayed(i3, this.rmu);
                        return;
                    }
                    if (i3 == 3) {
                        hm(3);
                    } else if (i3 == 4) {
                        rb(4);
                    } else if (i3 == 5) {
                        fxn(5, true);
                    }
                }
            }
        }

        private void fxn(int i, int i2) {
            if (this.ggo) {
                return;
            }
            this.jq.removeMessages(i);
            this.jq.sendEmptyMessageDelayed(i, i2);
        }

        private void fxn(int i, boolean z) {
            if (this.zk && i == 5) {
                this.rb = i;
                if (z) {
                    fxn(i, 1000);
                } else {
                    this.jq.sendEmptyMessage(i);
                }
            }
        }

        public void kg(boolean z) {
            if (z) {
                this.rmu = (int) (1000.0f / this.xdg);
            } else {
                this.rmu = 1000;
            }
        }

        public void fxn(jz jzVar, boolean z) {
            this.je = ggo.dx(jzVar);
            this.ud = ggo.bx(jzVar);
            this.dx = ggo.uhw(jzVar);
            this.ums = ggo.ke(jzVar);
            this.jz = this.ud;
            this.uhw = false;
            this.bx = false;
            this.ke = 0;
            this.kee = true;
            com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar = this.hie;
            if (gffVar != null) {
                gffVar.setShowPlayableNextAd(false, jzVar);
            }
            this.mve = z;
            if (this.hm <= 0 || this.rlu) {
                rb(4);
            }
        }

        public void fxn(int i, jz jzVar) {
            if (jzVar != null && jzVar.msi() != null) {
                this.xdg = jzVar.msi().fxn();
                this.kg = jzVar;
            }
            int i2 = this.hm;
            boolean z = this.rlu;
            boolean z2 = this.zu;
            int i3 = this.rb;
            if (z || z2) {
                return;
            }
            float f = i;
            this.gff = f;
            if (f <= i2) {
                this.rb = 2;
                this.hm = (int) f;
            } else if (i3 == 0) {
                this.rb = 1;
            }
            int i4 = this.rb;
            if (i3 == i4 && this.jq.hasMessages(i4)) {
                return;
            }
            this.jq.removeCallbacksAndMessages(null);
            this.jq.sendEmptyMessage(this.rb);
        }

        public void fxn(tw twVar) {
            jz jzVar;
            bx bxVarFxn;
            if (twVar == null || (jzVar = twVar.bh) == null || (bxVarFxn = jzVar.fxn()) == null) {
                return;
            }
            this.rz = bxVarFxn.gff();
            this.mve = twVar.rmu;
            this.qhf = bxVarFxn.fxn();
            this.yws = twVar.xdg;
            this.swx = bxVarFxn.kg();
            this.ils = dx.bh(twVar.bh);
            this.ij = dx.rb(twVar.bh);
            this.zk = true;
            if ((this.hm <= 0 || this.rlu) && !this.jq.hasMessages(5)) {
                fxn(5, false);
            }
        }
    }

    public static class rb {
        public final Bundle fxn = new Bundle();
        public final com.bytedance.sdk.openadsdk.component.reward.fxn.fxn gff;
        public boolean hm;
        public final int kg;
        public boolean rb;

        public rb(int i, com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
            this.kg = i;
            this.gff = fxnVar;
        }

        public String toString() {
            return super.toString();
        }
    }

    public kg(Activity activity, jz jzVar) {
        this.hm = jzVar;
        this.rlu = activity;
        this.bh = new com.bytedance.sdk.openadsdk.mvp.jq(activity.getApplicationContext());
        boolean zWc = jzVar.wc();
        this.jq = zWc;
        boolean z = false;
        this.hie = zWc && 39 == jzVar.fe();
        if (zWc && 40 == jzVar.fe()) {
            z = true;
        }
        this.mvp = z;
        int iFe = jzVar.fe();
        if (iFe == 43 || iFe == 44) {
            this.dgx = new com.bytedance.sdk.openadsdk.activity.hm(this.rlu, jzVar, this);
        } else {
            this.dgx = new jq(this.rlu, jzVar, this);
        }
        this.dgx.fxn();
        zn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ggo() {
        return this.dgx.rb();
    }

    private void zn() {
        if (this.hm.xap()) {
            this.fxn = new com.bytedance.sdk.openadsdk.component.reward.dgx(new dgx.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.kg.1
                @Override // com.bytedance.sdk.openadsdk.component.reward.dgx.fxn
                public void fxn() {
                    tw twVarTw;
                    if (kg.this.jq().getBoolean("reward_verify", false) || kg.this.rlu() || kg.this.jq().getBoolean("user_has_give_up_reward", false) || (twVarTw = kg.this.tw()) != null) {
                        return;
                    }
                    twVarTw.hm(1);
                }
            });
        }
    }

    public void bh() {
        this.dgx.hie();
    }

    public void bx() {
        this.dgx.je();
    }

    public boolean ckl() {
        return this.xdg;
    }

    public void dgx() {
        com.bytedance.sdk.openadsdk.fxn.rb.fxn fxnVar = this.f20053sg;
        if (fxnVar != null) {
            fxnVar.kg();
            return;
        }
        com.bytedance.sdk.openadsdk.fxn.gff.kg kgVar = this.tw;
        if (kgVar != null) {
            kgVar.kg();
        }
    }

    public tw dx() {
        return this.dgx.zu();
    }

    public void hie() {
        com.bytedance.sdk.openadsdk.fxn.rb.fxn fxnVar = this.f20053sg;
        if (fxnVar != null) {
            fxnVar.onAdClicked();
            return;
        }
        com.bytedance.sdk.openadsdk.fxn.gff.kg kgVar = this.tw;
        if (kgVar != null) {
            kgVar.onAdClicked();
        }
    }

    public void hm(TTAdActivity tTAdActivity) {
        this.zu = 5;
        this.dgx.tw();
    }

    public boolean iwp() {
        return this.dx;
    }

    public boolean je() {
        return this.dgx.bh();
    }

    public Bundle jq() {
        return this.rb;
    }

    public List<jz> jz() {
        return this.dgx.xdg();
    }

    public void ke() {
        this.dgx.dx();
    }

    public int mve() {
        return this.dgx.jq();
    }

    public void mvp() {
        if (ckl()) {
            return;
        }
        xdg();
        com.bytedance.sdk.openadsdk.fxn.rb.fxn fxnVar = this.f20053sg;
        if (fxnVar != null) {
            fxnVar.fxn();
        } else {
            com.bytedance.sdk.openadsdk.fxn.gff.kg kgVar = this.tw;
            if (kgVar != null) {
                kgVar.fxn();
            }
        }
        Runnable runnable = this.je;
        if (runnable != null) {
            runnable.run();
            this.je = null;
        }
    }

    public void rb(TTAdActivity tTAdActivity) {
        this.zu = 6;
        this.dgx.hm();
        this.ud.fxn(tTAdActivity);
        this.rlu = null;
    }

    public boolean rlu() {
        return this.rmu;
    }

    public com.bytedance.sdk.openadsdk.mvp.jq rmu() {
        return this.bh;
    }

    public int sg() {
        return this.dgx.dgx();
    }

    public tw tw() {
        return this.dgx.mvp();
    }

    public com.bytedance.sdk.openadsdk.component.reward.top.gff ud() {
        return this.dgx.rlu();
    }

    public void uhw() {
        this.dgx.ud();
    }

    public boolean ums() {
        return this.dgx instanceof com.bytedance.sdk.openadsdk.activity.hm;
    }

    public void xdg() {
        this.xdg = true;
        this.dgx.rmu();
    }

    public void zu() {
        this.rmu = true;
        com.bytedance.sdk.openadsdk.component.reward.dgx dgxVar = this.fxn;
        if (dgxVar != null) {
            dgxVar.gff();
        }
    }

    public boolean fxn() {
        return this.mvp;
    }

    public boolean gff() {
        return this.jq;
    }

    public boolean kg() {
        if (this.hm != null && this.jq) {
            return this.hie || this.mvp;
        }
        return false;
    }

    public boolean fxn(jz jzVar) {
        return (jzVar == null || dx.mvp(jzVar) || jzVar.vak() || jzVar.us() == null || jzVar.us().hm() <= 0) ? false : true;
    }

    public void gff(TTAdActivity tTAdActivity) {
        this.zu = 4;
        this.dgx.gff();
        com.bytedance.sdk.openadsdk.component.reward.dgx dgxVar = this.fxn;
        if (dgxVar != null) {
            dgxVar.fxn();
        }
    }

    public void hm() {
        Activity activity = this.rlu;
        if (activity != null) {
            activity.finish();
        }
    }

    public void kg(TTAdActivity tTAdActivity) {
        this.zu = 3;
        this.dgx.kg();
        com.bytedance.sdk.openadsdk.component.reward.dgx dgxVar = this.fxn;
        if (dgxVar != null) {
            dgxVar.kg();
        }
        this.ud.fxn(tTAdActivity, this.hm.hyg(), this.hm.tj());
    }

    public Activity rb() {
        com.bytedance.sdk.openadsdk.activity.gff gffVar = this.dgx;
        if (gffVar == null) {
            return this.rlu;
        }
        return gffVar.fxn;
    }

    public void fxn(TTAdActivity tTAdActivity, Bundle bundle, com.bytedance.sdk.openadsdk.fxn.rb.fxn fxnVar, com.bytedance.sdk.openadsdk.fxn.gff.kg kgVar) {
        this.ckl = bundle;
        this.zu = 1;
        this.f20053sg = fxnVar;
        this.tw = kgVar;
        if (fxnVar == null && bundle != null) {
            this.f20053sg = kg;
            kg = null;
        }
        if (kgVar == null && bundle != null) {
            this.tw = gff;
            gff = null;
        }
        this.dgx.fxn(bundle);
    }

    public void kg(tw twVar) {
        twVar.fxn(this.rlu, this.ckl);
        int i = this.zu;
        if (i == 2) {
            twVar.rlu();
            return;
        }
        if (i == 3) {
            twVar.rlu();
            twVar.gff();
            twVar.gff(true);
        } else if (i == 4) {
            twVar.gff(false);
            twVar.zu();
        } else {
            if (i != 5) {
                return;
            }
            twVar.hm();
        }
    }

    public void fxn(TTAdActivity tTAdActivity) {
        this.zu = 2;
        this.dgx.sg();
    }

    public void fxn(boolean z) {
        this.dgx.fxn(z);
    }

    public void fxn(TTAdActivity tTAdActivity, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.kg.fxn(this.hm, tTAdActivity != null ? tTAdActivity.getIntent() : null, bundle);
        com.bytedance.sdk.openadsdk.fxn.rb.fxn fxnVar = this.f20053sg;
        if (fxnVar != null) {
            kg = fxnVar;
            return;
        }
        com.bytedance.sdk.openadsdk.fxn.gff.kg kgVar = this.tw;
        if (kgVar != null) {
            gff = kgVar;
        }
    }

    public void kg(tw twVar, rb rbVar) {
        this.dgx.fxn(twVar, rbVar);
    }

    public void kg(boolean z) {
        this.dx = z;
    }

    public void kg(tw twVar, int i) {
        this.dgx.kg(twVar, i);
    }

    public void fxn(tw twVar, rb rbVar) {
        this.dgx.fxn(twVar, null, rbVar);
    }

    public void fxn(Activity activity) {
        this.dgx.fxn(activity);
    }

    public void fxn(final tw twVar, final boolean z, final int i, final String str, final int i2, final String str2) {
        Activity activity;
        if (!this.xdg) {
            this.je = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.kg.2
                @Override // java.lang.Runnable
                public void run() {
                    kg.this.fxn(twVar, z, i, str, i2, str2);
                }
            };
            return;
        }
        if (rlu()) {
            return;
        }
        zu();
        if (this.f20053sg == null || (activity = this.rlu) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.kg.3
            @Override // java.lang.Runnable
            public void run() {
                kg.this.f20053sg.fxn(z, i, str, i2, str2);
            }
        });
        if (gff()) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), twVar.bh, twVar.b_(), z ? "reward_success" : "reward_fail");
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.activity.fxn fxnVar, boolean z) {
        this.dgx.fxn(fxnVar, z);
    }

    public void fxn(tw twVar) {
        com.bytedance.sdk.openadsdk.activity.gff gffVar = this.dgx;
        if (gffVar == null) {
            return;
        }
        gffVar.fxn(twVar);
    }

    public void fxn(tw twVar, boolean z) {
        com.bytedance.sdk.openadsdk.activity.gff gffVar = this.dgx;
        if (gffVar == null) {
            return;
        }
        gffVar.fxn(twVar, z);
    }

    public void fxn(View view) {
        this.dgx.fxn(view);
    }

    public void fxn(View view, boolean z) {
        this.dgx.fxn(view, z);
    }

    public boolean fxn(tw twVar, int i) {
        return this.dgx.fxn(twVar, i);
    }

    public void fxn(float f) {
        this.dgx.fxn(f);
    }

    public void fxn(Map<String, Object> map, tw twVar, float f, float f2) {
        this.dgx.fxn(map, twVar, f, f2);
    }

    public void fxn(int i) {
        this.dgx.fxn(i);
    }

    public void fxn(tw twVar, boolean z, boolean z2, boolean z3, int i) {
        this.dgx.fxn(twVar, z, z2, z3, i);
    }
}
