package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.video.AudioStats;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rlu.hm.fxn;
import com.bytedance.sdk.openadsdk.hm.rb.kg.ckl;
import com.bytedance.sdk.openadsdk.utils.qhf;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ckl {
    com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff bh;
    private long dgx;
    boolean gff;
    private com.bytedance.sdk.openadsdk.hm.sg ggo;
    private final String hie;
    final boolean hm;
    private final fxn iwp;
    private long je;
    private FrameLayout jq;
    private boolean jz;
    private long mvp;
    private boolean rlu;
    private long rmu;

    /* renamed from: sg */
    private final Activity f20085sg;
    private final jz tw;
    private String ud;
    private boolean ums;
    private fxn.InterfaceC0204fxn zn;
    private boolean zu;
    protected boolean fxn = false;
    boolean kg = false;
    protected boolean rb = false;
    private long ckl = -1;
    private int xdg = -1;
    private boolean bx = false;
    private int uhw = 0;
    private float ke = 1.0f;
    private boolean mve = false;
    private HashSet<String> dx = new HashSet<>();

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.ckl$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            ckl.this.ils();
            ckl.this.iwp.mve.fxn(ckl.this.xdg, ckl.this.ud);
        }
    }

    public ckl(fxn fxnVar) {
        this.iwp = fxnVar;
        this.f20085sg = fxnVar.zk;
        this.tw = fxnVar.kg;
        this.hm = fxnVar.hm;
        this.hie = fxnVar.rb;
    }

    private void deg() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar == null || gffVar.dgx() == null) {
            return;
        }
        this.dgx = this.bh.bh();
        if (this.bh.dgx().gff() || !this.bh.dgx().kg()) {
            this.bh.kg();
            this.bh.hm();
            this.fxn = true;
        }
    }

    public void ax() {
        int i = this.uhw;
        if (i == 1 || i == 2) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("switch", 0);
                fxn(jSONObject);
            } catch (Throwable th) {
                dx.fxn("TTAD.RFVideoPlayerMag", "onStopPlaySpeed: ", th);
            }
        }
    }

    public boolean bh() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        return (gffVar == null || gffVar.dgx() == null || !this.bh.dgx().bh()) ? false : true;
    }

    public int bx() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            return gffVar.tw();
        }
        return 0;
    }

    public boolean ci() {
        return this.gff;
    }

    public void ckl() {
        try {
            if (bh()) {
                this.bh.kg();
            }
        } catch (Throwable th) {
            dx.gff("RewardFullVideoPlayerManager onPause throw Exception :" + th.getMessage(), new Object[0]);
        }
    }

    public boolean dgx() {
        return this.fxn;
    }

    public void dx() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.gff();
        }
    }

    public void ei() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.fxn();
        }
    }

    public boolean ggo() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        return gffVar != null && gffVar.dgx() == null;
    }

    public boolean hie() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        return gffVar != null && gffVar.zu();
    }

    public boolean hm() {
        int i;
        return this.mve ? this.bx && this.uhw == 1 : this.bx && ((i = this.uhw) == 2 || i == 1);
    }

    public boolean ij() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar == null || gffVar.dgx() == null) {
            return false;
        }
        return this.bh.dgx().fxn();
    }

    public void ils() {
        try {
            if (bh()) {
                this.rb = true;
                ums();
            }
        } catch (Exception e) {
            dx.gff("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e.getMessage());
        }
    }

    public long iwp() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            return gffVar.jq();
        }
        return 0L;
    }

    public void je() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar == null) {
            return;
        }
        gffVar.hm();
        this.bh = null;
    }

    public boolean jq() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        return (gffVar == null || gffVar.dgx() == null || !this.bh.dgx().sg()) ? false : true;
    }

    public int jz() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            return gffVar.hie();
        }
        return 0;
    }

    public long ke() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            return gffVar.jq();
        }
        return 0L;
    }

    public void kee() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar == null || gffVar.dgx() == null) {
            return;
        }
        this.dgx = this.bh.bh();
        ud();
        fxn(true);
        this.rlu = true;
    }

    public boolean mve() throws JSONException {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            if (gffVar.dgx() != null) {
                com.bykv.vk.openvk.fxn.fxn.fxn.fxn fxnVarDgx = this.bh.dgx();
                if (fxnVarDgx.sg() || fxnVarDgx.tw()) {
                    com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar2 = this.bh;
                    if (gffVar2 instanceof com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) {
                        ((com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) gffVar2).swx();
                    }
                    return true;
                }
            } else if (dgx()) {
                fxn(false);
                com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar3 = this.bh;
                if (gffVar3 instanceof com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) {
                    ((com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) gffVar3).swx();
                }
                return true;
            }
        }
        return false;
    }

    public long mvp() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        return gffVar != null ? gffVar.bh() : this.dgx;
    }

    public boolean ps() {
        return this.rlu;
    }

    public View qhf() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar instanceof com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) {
            return (View) ((com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) gffVar).qhf();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.hm.sg rb() {
        return this.ggo;
    }

    public long rlu() {
        return this.mvp;
    }

    public com.bykv.vk.openvk.fxn.fxn.fxn.fxn rmu() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            return gffVar.dgx();
        }
        return null;
    }

    public void rz() {
        this.bx = false;
        je();
    }

    public boolean sg() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        return gffVar != null && gffVar.rlu();
    }

    public void swx() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar instanceof com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) {
            ((com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) gffVar).yws();
        }
    }

    public com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn tw() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            return gffVar instanceof com.bytedance.sdk.openadsdk.component.reward.gff ? ((com.bytedance.sdk.openadsdk.component.reward.gff) gffVar).rmu() : gffVar.mvp();
        }
        return null;
    }

    public void ud() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.rb();
        }
    }

    public long uhw() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            return gffVar.jq() + this.bh.sg();
        }
        return 0L;
    }

    public void ums() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.kg();
        }
    }

    public void wc() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar instanceof com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) {
            ((com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) gffVar).wc();
        }
    }

    public long xdg() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            return gffVar.sg();
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public double yws() {
        /*
            r5 = this;
            com.bytedance.sdk.openadsdk.core.model.jz r0 = r5.tw
            com.bytedance.sdk.openadsdk.core.model.ums r0 = r0.dx()
            com.bytedance.sdk.openadsdk.core.model.jz r1 = r5.tw
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.dx.hm(r1)
            if (r1 == 0) goto L16
            if (r0 == 0) goto L16
            long r0 = r0.kg()
        L14:
            double r0 = (double) r0
            goto L3b
        L16:
            com.bytedance.sdk.openadsdk.core.model.jz r1 = r5.tw
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.dx.sg(r1)
            if (r1 == 0) goto L25
            if (r0 == 0) goto L25
            long r0 = r0.hm()
            goto L14
        L25:
            com.bytedance.sdk.openadsdk.core.model.jz r0 = r5.tw
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg r0 = r0.zc()
            if (r0 == 0) goto L39
            double r1 = r0.bh()
            int r0 = r0.iwp()
            double r3 = (double) r0
            double r0 = r1 * r3
            goto L3b
        L39:
            r0 = 0
        L3b:
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r2 = r5.iwp
            com.bytedance.sdk.openadsdk.component.reward.dgx r2 = r2.fa
            if (r2 == 0) goto L45
            long r3 = (long) r0
            r2.fxn(r3)
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.fxn.ckl.yws():double");
    }

    public void zk() {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar instanceof com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) {
            ((com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) gffVar).zk();
        }
    }

    public boolean zn() {
        return this.bh != null;
    }

    public long zu() {
        return this.dgx;
    }

    public long fxn() {
        return this.ckl;
    }

    public boolean gff() {
        return this.bx;
    }

    public long kg() {
        return this.rmu;
    }

    private void kg(long j, long j2) throws JSONException {
        int iAbs = (int) Math.abs(this.xdg - j);
        int i = this.xdg;
        if (i < 0 || iAbs > 500 || i > j2 || iAbs >= 500 || this.dx.contains(this.ud)) {
            return;
        }
        if (this.xdg > j) {
            com.bytedance.sdk.openadsdk.core.zu.gff().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.ckl.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    ckl.this.ils();
                    ckl.this.iwp.mve.fxn(ckl.this.xdg, ckl.this.ud);
                }
            }, iAbs);
        } else {
            ils();
            this.iwp.mve.fxn(this.xdg, this.ud);
        }
        this.dx.add(this.ud);
    }

    public void fxn(long j) {
        this.ckl = j;
    }

    public void gff(boolean z) {
        this.gff = z;
    }

    public void fxn(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.hm.sg sgVar) {
        if (this.ums) {
            return;
        }
        this.ums = true;
        this.jq = frameLayout;
        if (this.tw.msi() != null) {
            this.uhw = this.tw.msi().kg();
            this.ke = this.tw.msi().fxn();
        }
        this.ggo = sgVar;
        if (jz.rb(this.tw)) {
            this.mve = true;
            this.bh = new com.bytedance.sdk.openadsdk.core.rlu.hm.fxn(this.f20085sg, this.jq, this.tw, sgVar);
            hm(this.jz);
            fxn.InterfaceC0204fxn interfaceC0204fxn = this.zn;
            if (interfaceC0204fxn != null) {
                ((com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) this.bh).fxn(interfaceC0204fxn);
                return;
            }
            return;
        }
        this.mve = false;
        com.bytedance.sdk.openadsdk.component.reward.gff gffVar = new com.bytedance.sdk.openadsdk.component.reward.gff(this.tw, sgVar);
        this.bh = gffVar;
        fxn.InterfaceC0204fxn interfaceC0204fxn2 = this.zn;
        if (interfaceC0204fxn2 != null) {
            gffVar.fxn(interfaceC0204fxn2);
        }
    }

    public void hm(boolean z) {
        this.jz = z;
        if (this.bh instanceof com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) {
            if (z) {
                ((com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) this.bh).kg(this.tw.zc().iwp());
            } else {
                this.tw.zc().hie(1);
                ((com.bytedance.sdk.openadsdk.core.rlu.hm.fxn) this.bh).kg(1);
            }
        }
    }

    public void kg(long j) {
        this.dgx = j;
    }

    public void kg(boolean z) {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.kg();
            this.zu = z;
        }
    }

    public void kg(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
        if (!mve() || kgVar == null) {
            return;
        }
        kgVar.fxn(zu(), true);
    }

    public void fxn(com.bytedance.sdk.openadsdk.hm.sg sgVar) {
        this.ggo = sgVar;
    }

    public void fxn(long j, long j2) {
        this.mvp = j;
        kg(j, j2);
    }

    public void fxn(int i, String str) {
        this.xdg = i;
        this.ud = str;
    }

    public void fxn(boolean z) {
        this.fxn = z;
    }

    public void fxn(int i, int i2) {
        if (this.bh != null) {
            ckl.fxn fxnVar = new ckl.fxn();
            fxnVar.gff(xdg());
            fxnVar.hm(uhw());
            fxnVar.kg(mvp());
            fxnVar.fxn(i);
            fxnVar.kg(i2);
            com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.hm(this.bh.mvp(), fxnVar);
        }
    }

    public void fxn(gff.fxn fxnVar) {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.fxn(fxnVar);
        }
    }

    public void fxn(boolean z, String str) {
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
        if (gffVar != null) {
            gffVar.fxn(z, str);
        }
    }

    public void fxn(String str, boolean z) {
        if (this.bh != null) {
            long jMvp = mvp();
            if (this.tw.deg()) {
                jMvp = this.iwp.gff();
            }
            long j = jMvp;
            JSONObject jSONObjectFxn = qhf.fxn(this.tw, this.bh.sg(), this.bh.dgx());
            try {
                jSONObjectFxn.put("auto_click", z);
                if (!z) {
                    fxn fxnVar = this.iwp;
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(jSONObjectFxn, fxnVar.hm ? fxnVar.kg.rqh() : fxnVar.kg.gjo(), (int) j);
                }
            } catch (Exception unused) {
            }
            com.bytedance.sdk.openadsdk.hm.gff.fxn(this.tw, this.hie, str, j, jz(), jSONObjectFxn, this.ggo);
            uhw();
            jz();
        }
        wc();
    }

    public boolean fxn(long j, boolean z, Map<String, Object> map, com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar) {
        boolean zFxn;
        boolean z2 = false;
        if (!zn()) {
            return false;
        }
        if (com.bytedance.sdk.openadsdk.core.model.dx.hm(this.iwp.kg) || com.bytedance.sdk.openadsdk.core.model.dx.sg(this.iwp.kg)) {
            return true;
        }
        if (!z || !ggo()) {
            fxn(kgVar);
        }
        try {
            zFxn = fxn(j, this.iwp.pjf);
            try {
                this.rlu = false;
            } catch (Exception e) {
                e = e;
                z2 = zFxn;
                Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e);
                zFxn = z2;
                if (zFxn) {
                    this.iwp.ggo.fxn(map);
                }
                return zFxn;
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (zFxn && !z) {
            this.iwp.ggo.fxn(map);
        }
        return zFxn;
    }

    public void fxn(com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar) {
        if (this.iwp.hie.get()) {
            return;
        }
        fxn fxnVar = this.iwp;
        if (!fxnVar.xtn || ggo.gff(fxnVar.kg)) {
            return;
        }
        if ((!jz.rb(this.iwp.kg) && com.bytedance.sdk.openadsdk.core.rmu.hm().mvp(String.valueOf(this.iwp.bh)) == 1 && this.iwp.mve.hm()) || com.bytedance.sdk.openadsdk.core.model.dx.hm(this.iwp.kg) || com.bytedance.sdk.openadsdk.core.model.dx.sg(this.iwp.kg) || this.rb || !kgVar.bh()) {
            return;
        }
        this.iwp.ps.removeMessages(300);
        Message messageObtain = Message.obtain();
        messageObtain.what = 300;
        this.iwp.ps.sendMessageDelayed(messageObtain, 5000L);
    }

    public boolean fxn(JSONObject jSONObject) {
        int i;
        if (this.bh != null && jSONObject != null && ((i = this.uhw) == 1 || i == 2)) {
            int iOptInt = jSONObject.optInt("switch", 0);
            float fOptDouble = (float) jSONObject.optDouble("speed", AudioStats.AUDIO_AMPLITUDE_NONE);
            this.ke = fOptDouble;
            if (fOptDouble <= 0.0f && this.iwp.kg.msi() != null) {
                this.ke = this.iwp.kg.msi().fxn();
            }
            if (iOptInt == 0) {
                this.ke = 1.0f;
                if (this.bx) {
                    long jCurrentTimeMillis = this.rmu + (System.currentTimeMillis() - this.je);
                    this.rmu = jCurrentTimeMillis;
                    com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.bh;
                    if (gffVar != null) {
                        gffVar.fxn(jCurrentTimeMillis);
                    }
                    com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar = this.iwp.ei;
                    if (kgVar != null) {
                        kgVar.hm(false);
                    }
                }
            } else if (iOptInt == 1 && !this.bx) {
                this.je = System.currentTimeMillis();
                com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar2 = this.iwp.ei;
                if (kgVar2 != null) {
                    kgVar2.hm(true);
                }
            }
            this.bx = iOptInt == 1;
            if (this.uhw == 1) {
                return true;
            }
            com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar2 = this.bh;
            if (gffVar2 == null) {
                return false;
            }
            return gffVar2.fxn(this.ke);
        }
        this.bx = false;
        return false;
    }

    private boolean fxn(long j, boolean z) {
        if (this.bh == null || this.tw.zc() == null) {
            return false;
        }
        String strFxn = CacheDirFactory.getICacheDir(this.tw.yhx()).fxn();
        File file = new File(strFxn, this.tw.zc().zu());
        if (file.exists() && file.length() > 0) {
            this.kg = true;
        }
        com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = jz.fxn(strFxn, this.tw);
        kgVarFxn.kg(this.tw.gq());
        kgVarFxn.kg(this.jq.getWidth());
        kgVarFxn.gff(this.jq.getHeight());
        kgVarFxn.gff(this.tw.yup());
        kgVarFxn.fxn(j);
        kgVarFxn.fxn(z);
        return this.bh.fxn(kgVarFxn);
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
        try {
            this.rb = false;
            if (dgx()) {
                deg();
                kg(kgVar);
            } else if (jq()) {
                dx();
            }
        } catch (Throwable th) {
            dx.gff("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void fxn(boolean z, com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar, boolean z2) {
        if (this.zu || !(!z2 || z || this.rb)) {
            if (jq()) {
                dx();
                Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: continue play");
            } else {
                deg();
                kg(kgVar);
                Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: recreate video player & exec play");
            }
            this.zu = false;
        }
    }

    public void fxn(fxn.InterfaceC0204fxn interfaceC0204fxn) {
        this.zn = interfaceC0204fxn;
    }
}
