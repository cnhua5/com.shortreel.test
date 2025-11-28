package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.dgx;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.core.jz;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.kg;
import com.bytedance.sdk.openadsdk.core.zn;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.uhw;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static String ckl;
    private static com.bytedance.sdk.openadsdk.fxn.rb.fxn iwp;
    private static String je;
    private static String rmu;
    private static String ud;
    private static String xdg;
    private String dx;
    protected int mvp;
    protected int rlu;
    private boolean uhw;
    private String ums;
    protected com.bytedance.sdk.openadsdk.fxn.rb.fxn zu;
    private final AtomicBoolean jz = new AtomicBoolean(false);
    private int bx = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ax() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.hm.rb.kg.ckl$fxn r0 = new com.bytedance.sdk.openadsdk.hm.rb.kg.ckl$fxn
            r0.<init>()
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.kg
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            long r1 = r1.mvp()
            r0.kg(r1)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.kg
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            long r1 = r1.uhw()
            r0.hm(r1)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.kg
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            long r1 = r1.xdg()
            r0.gff(r1)
            r1 = 3
            r0.gff(r1)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.kg
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            int r1 = r1.bx()
            r0.hm(r1)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.kg
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            long r1 = r1.kg()
            r0.fxn(r1)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.kg
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            com.bykv.vk.openvk.fxn.fxn.fxn.kg.fxn r1 = r1.tw()
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r2 = r3.kg
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r2 = r2.bx
            com.bytedance.sdk.openadsdk.hm.sg r2 = r2.rb()
            com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(r1, r0, r2)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.kg
            int r0 = r0.bh
            com.bytedance.sdk.openadsdk.core.mve.gff(r0)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.kg
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r0 = r0.bx
            java.lang.String r1 = "skip"
            r2 = 0
            r0.fxn(r1, r2)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.kg
            boolean r1 = r0.gff
            if (r1 == 0) goto La1
            com.bytedance.sdk.openadsdk.core.model.jz r0 = r0.kg
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.dx.gff(r0)
            r1 = 4
            r2 = 1
            if (r0 == 0) goto L8a
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.kg
            com.bytedance.sdk.openadsdk.component.reward.view.hie r0 = r0.mve
            com.bytedance.sdk.openadsdk.component.reward.view.hm r0 = r0.fxn()
            if (r0 == 0) goto L86
            int r0 = r0.hm
            if (r0 != 0) goto L86
            r3.finish()
            goto L8d
        L86:
            r3.fxn(r2, r1)
            goto L8d
        L8a:
            r3.fxn(r2, r1)
        L8d:
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.kg
            com.bytedance.sdk.openadsdk.core.model.jz r0 = r0.kg
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.dx.fxn(r0)
            if (r0 == 0) goto La4
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.kg
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.xdg
            boolean r0 = r0.get()
            if (r0 != 0) goto La4
        La1:
            r3.finish()
        La4:
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.kg
            com.bytedance.sdk.openadsdk.core.model.jz r0 = r0.kg
            com.bytedance.sdk.openadsdk.core.model.hm r0 = r0.tz()
            if (r0 == 0) goto Lc2
            com.bytedance.sdk.openadsdk.core.mvp.hm r0 = r0.fxn()
            if (r0 == 0) goto Lc2
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r1 = r3.kg
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r1.bx
            long r1 = r1.mvp()
            r0.bh(r1)
            r0.rb(r1)
        Lc2:
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.kg
            com.bytedance.sdk.openadsdk.core.model.jz r0 = r0.kg
            r1 = 5
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.ax():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ci() {
        dx.fxn("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.fxn.rb.fxn fxnVar = this.zu;
        if (fxnVar != null) {
            fxnVar.onAdClicked();
        }
    }

    private void ij() {
        dgx dgxVar;
        if (this.f20044sg) {
            return;
        }
        this.f20044sg = true;
        dx.fxn("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar != null && (dgxVar = fxnVar.fa) != null) {
            dgxVar.hm();
        }
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.fxn.rb.fxn fxnVar2 = this.zu;
        if (fxnVar2 != null) {
            fxnVar2.kg();
        }
    }

    private JSONObject rz() {
        JSONObject jSONObject = new JSONObject();
        int iKe = (int) this.kg.bx.ke();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("reward_name", this.kg.kg.zz());
            jSONObject.put("reward_amount", this.kg.kg.uws());
            jSONObject.put("network", je.gff(getApplicationContext()));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int iFqm = this.kg.kg.fqm();
            String strHm = "unKnow";
            if (iFqm == 2) {
                strHm = qhf.kg();
            } else if (iFqm == 1) {
                strHm = qhf.hm();
            }
            jSONObject.put("user_agent", strHm);
            JSONObject jSONObjectWj = this.kg.kg.wj();
            jSONObjectWj.put("gaid", com.bytedance.sdk.openadsdk.ud.fxn.kg.fxn.fxn().kg());
            jSONObject.put("extra", jSONObjectWj);
            jSONObject.put("media_extra", this.dx);
            jSONObject.put("video_duration", this.kg.kg.zc().bh());
            jSONObject.put("play_start_ts", this.mvp);
            jSONObject.put("play_end_ts", this.rlu);
            jSONObject.put("duration", iKe);
            jSONObject.put("user_id", this.ums);
            jSONObject.put("trans_id", uhw.fxn().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            dx.fxn("TTAD.RVA", "", th);
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void bx() {
        ggo();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean dx() {
        return true;
    }

    public void finalize() throws Throwable {
        super.finalize();
        iwp = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.kg != null) {
            com.bytedance.sdk.openadsdk.bh.kg.fxn().fxn("videoForceBreak", this.kg.kg);
        }
        ij();
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(String str, JSONObject jSONObject) {
    }

    public void ggo() {
        gff(0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void hie() {
        com.bytedance.sdk.openadsdk.component.reward.view.hm hmVarFxn;
        super.hie();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null || (hmVarFxn = fxnVar.mve.fxn()) == null) {
            return;
        }
        hmVarFxn.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.rb() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2
            @Override // com.bytedance.sdk.openadsdk.core.widget.rb
            public void fxn() {
                TTRewardVideoActivity.this.ci();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void je() {
        ggo();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public FrameLayout ke() {
        return this.kg.qhf.bh();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar;
        jz jzVar;
        super.onCreate(bundle);
        try {
            if (ckl == null) {
                ckl = com.bytedance.sdk.component.utils.jz.fxn(this, "tt_reward_msg");
                xdg = com.bytedance.sdk.component.utils.jz.fxn(this, "tt_msgPlayable");
                rmu = com.bytedance.sdk.component.utils.jz.fxn(this, "tt_negtiveBtnBtnText");
                je = com.bytedance.sdk.component.utils.jz.fxn(this, "tt_postiveBtnText");
                ud = com.bytedance.sdk.component.utils.jz.fxn(this, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            dx.gff("TTAD.RVA", th.getMessage());
        }
        if (bundle == null || (fxnVar = this.kg) == null || (jzVar = fxnVar.kg) == null || !jzVar.yws()) {
            return;
        }
        this.jz.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ij();
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("recycleRes");
        }
        this.zu = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        dgx dgxVar;
        super.onPause();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null || (dgxVar = fxnVar.fa) == null) {
            return;
        }
        dgxVar.fxn();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        dgx dgxVar;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null || (dgxVar = fxnVar.fa) == null) {
            return;
        }
        dgxVar.kg();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar;
        if (bundle == null) {
            bundle = new Bundle();
        }
        iwp = this.zu;
        if (this.jz.get() && (fxnVar = this.kg) != null) {
            fxnVar.kg.ij();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void qhf() {
        gff(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void swx() {
        ci();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void tw() {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.fxn.rb.fxn fxnVar = this.zu;
            if (fxnVar != null) {
                fxnVar.fxn();
            }
        }
        if (iwp()) {
            this.kg.mve.rlu();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void ud() {
        final View viewHie = this.kg.qhf.hie();
        if (viewHie != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTRewardVideoActivity.this.kg.ils.dx() && TTRewardVideoActivity.this.kg.hie.get()) {
                        boolean zRlu = TTRewardVideoActivity.this.kg.ij.rlu();
                        TTRewardVideoActivity.this.kg.ils.bh(zRlu);
                        TTRewardVideoActivity.this.kg.qhf.bh(8);
                        View view2 = viewHie;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.bh.hm) {
                            ((com.bytedance.sdk.openadsdk.core.bh.hm) view2).setImageResource(com.bytedance.sdk.component.utils.jz.hm(TTRewardVideoActivity.this.kg.kee, "tt_close_btn"));
                        }
                        TTRewardVideoActivity.this.kg.ps.sendEmptyMessageDelayed(600, 5000L);
                        if (!jz.gff(TTRewardVideoActivity.this.kg.kg)) {
                            return;
                        }
                        if (jz.gff(TTRewardVideoActivity.this.kg.kg) && zRlu) {
                            return;
                        }
                    }
                    TTRewardVideoActivity.this.kg.ils.ums();
                    TTRewardVideoActivity.this.kg.ij.dgx();
                    TTRewardVideoActivity.this.kg.ggo.bh();
                    if (ggo.hm(TTRewardVideoActivity.this.kg.kg)) {
                        TTRewardVideoActivity.this.kg(true, true);
                    } else {
                        TTRewardVideoActivity.this.finish();
                    }
                }
            };
            viewHie.setOnClickListener(onClickListener);
            viewHie.setTag(viewHie.getId(), onClickListener);
        }
        this.kg.yws.fxn(new com.bytedance.sdk.openadsdk.component.reward.top.kg() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void fxn(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.kg(ggo.gff(tTRewardVideoActivity.kg.kg), false);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void gff(View view) {
                View view2 = viewHie;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void hm(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void kg(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.kg.ci.fxn(tTRewardVideoActivity.gff);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void fxn(View view, String str) {
                com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
                com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
                com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = TTRewardVideoActivity.this.gff;
                if (kgVar != null && kgVar.hm() != null) {
                    TTRewardVideoActivity.this.gff.hm().fxn(TTRewardVideoActivity.this.kg.pjf);
                }
                TTRewardVideoActivity.this.kg.pjf = !r3.pjf;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(TTRewardVideoActivity.this.kg.pjf);
                sb.append(" mLastVolume=");
                sb.append(TTRewardVideoActivity.this.kg.rz.fxn());
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = TTRewardVideoActivity.this.kg;
                fxnVar.bx.fxn(fxnVar.pjf, str);
                if (!ggo.ckl(TTRewardVideoActivity.this.kg.kg) || TTRewardVideoActivity.this.kg.hie.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = TTRewardVideoActivity.this.kg;
                    fxnVar2.ils.rb(fxnVar2.pjf);
                    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = TTRewardVideoActivity.this.kg;
                    fxnVar3.ke.kg(fxnVar3.pjf);
                    jz jzVar = TTRewardVideoActivity.this.kg.kg;
                    if (jzVar == null || (hmVarTz = jzVar.tz()) == null || (hmVarFxn = hmVarTz.fxn()) == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar4 = TTRewardVideoActivity.this.kg;
                    if (fxnVar4.pjf) {
                        hmVarFxn.tw(fxnVar4.bx.mvp());
                    } else {
                        hmVarFxn.jq(fxnVar4.bx.mvp());
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void uhw() {
        this.rlu = (int) (System.currentTimeMillis() / 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean ums() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void zz() {
        ci();
        this.kg.kg.pq();
        this.kg.kg.gff(true);
        if (jz.rb(this.kg.kg)) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
            jz jzVar = fxnVar.kg;
            com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, fxnVar.rb, jzVar.cxi());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(final boolean z, boolean z2) {
        if (!z2 && this.uhw && this.kg.hie.get() && ggo.tw(this.kg.kg)) {
            this.kg.ke.tw();
            return;
        }
        if (!rmu.hm().sg(String.valueOf(this.kg.bh))) {
            if (!z2 && this.kg.hie.get() && ggo.tw(this.kg.kg)) {
                this.kg.ke.tw();
                return;
            } else if (z) {
                finish();
                return;
            } else {
                ax();
                return;
            }
        }
        if (this.jz.get()) {
            if (this.kg.hie.get() && ggo.tw(this.kg.kg)) {
                this.kg.ke.tw();
                return;
            } else if (z) {
                finish();
                return;
            } else {
                ax();
                return;
            }
        }
        if (ggo.tw(this.kg.kg) && this.kg.ils.tw().getVisibility() == 0) {
            this.kg.ke.tw();
            return;
        }
        this.kg.dx.set(true);
        this.kg.bx.ums();
        if (z) {
            this.kg.ke.rb();
        }
        final com.bytedance.sdk.openadsdk.core.widget.kg kgVar = new com.bytedance.sdk.openadsdk.core.widget.kg(this);
        this.gff.rlu = kgVar;
        if (z) {
            kgVar.fxn(xdg).kg(ud).gff(rmu);
        } else {
            kgVar.fxn(ckl).kg(je).gff(rmu);
        }
        this.gff.rlu.fxn(new kg.InterfaceC0209kg() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.kg.InterfaceC0209kg
            public void fxn() {
                TTRewardVideoActivity.this.kg.bx.dx();
                if (z) {
                    TTRewardVideoActivity.this.kg.ke.kg(1000);
                }
                kgVar.dismiss();
                TTRewardVideoActivity.this.kg.dx.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kg.InterfaceC0209kg
            public void kg() {
                kgVar.dismiss();
                TTRewardVideoActivity.this.uhw = true;
                TTRewardVideoActivity.this.kg.dx.set(false);
                TTRewardVideoActivity.this.kg.ke.gff(Integer.MAX_VALUE);
                if (!z || !ggo.bh(TTRewardVideoActivity.this.kg.kg)) {
                    TTRewardVideoActivity.this.ax();
                } else if (ggo.tw(TTRewardVideoActivity.this.kg.kg)) {
                    TTRewardVideoActivity.this.kg.ke.tw();
                } else {
                    TTRewardVideoActivity.this.kg.ggo.bh();
                    TTRewardVideoActivity.this.finish();
                }
            }
        }).show();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void gff() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar;
        super.gff();
        if (this.jz.get() || (fxnVar = this.kg) == null) {
            return;
        }
        fxnVar.fa = new dgx(new dgx.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.dgx.fxn
            public void fxn() {
                if (TTRewardVideoActivity.this.jz.get() || TTRewardVideoActivity.this.uhw) {
                    return;
                }
                TTRewardVideoActivity.this.gff(1);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void hm() {
        this.kg.yws.fxn(null, TTAdDislikeToast.getSkipText());
        this.kg.yws.rb(true);
    }

    public void gff(final int i) {
        if (this.jz.get() || this.uhw) {
            return;
        }
        this.jz.set(true);
        dgx dgxVar = this.kg.fa;
        if (dgxVar != null) {
            dgxVar.gff();
        }
        if (rmu.hm().ckl(String.valueOf(this.kg.bh))) {
            fxn(true, this.kg.kg.uws(), this.kg.kg.zz(), 0, "", i);
        } else {
            rmu.gff().fxn(rz(), new iwp.kg() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.8
                @Override // com.bytedance.sdk.openadsdk.core.iwp.kg
                public void fxn(int i2, String str) {
                    TTRewardVideoActivity.this.fxn(false, 0, "", i2, str, i);
                }

                @Override // com.bytedance.sdk.openadsdk.core.iwp.kg
                public void fxn(jz.kg kgVar) {
                    boolean z = kgVar.kg;
                    TTRewardVideoActivity.this.fxn(kgVar.kg, kgVar.gff.fxn(), kgVar.gff.kg(), 0, "", i);
                }
            });
        }
    }

    public void fxn(String str) {
        fxn(str, false, 0, "", 0, "");
    }

    private void fxn(final String str, final boolean z, final int i, final String str2, final int i2, final String str3) {
        yws.gff(new com.bytedance.sdk.component.tw.tw("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.fxn(0).executeRewardVideoCallback(TTRewardVideoActivity.this.kg.np, str, z, i, str2, i2, str3);
                } catch (Throwable th) {
                    dx.gff("TTAD.RVA", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            this.zu = zn.fxn().kg();
        }
        if (this.zu != null || bundle == null) {
            return;
        }
        this.zu = iwp;
        iwp = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fxn(@NonNull Intent intent) {
        super.fxn(intent);
        this.dx = intent.getStringExtra("media_extra");
        this.ums = intent.getStringExtra("user_id");
    }

    public void gff(long j, long j2) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        boolean z = false;
        if (fxnVar != null) {
            if (fxnVar.kg.gaw() >= 0 && this.kg.kg.fp() >= 0) {
                z = true;
            }
            if (z) {
                j2 = this.kg.kg.fp();
            }
        }
        long j3 = j + (this.kg.fsb * 1000);
        if (z) {
            kg(j3, j2);
            return;
        }
        if (this.bx == -1) {
            this.bx = rmu.hm().uhw(String.valueOf(this.kg.bh)).bh;
        }
        if (j2 <= 0) {
            return;
        }
        if (j2 >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS && j3 >= 27000) {
            ggo();
        } else if ((j3 * 100) / j2 >= this.bx) {
            ggo();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fxn(long j, long j2) {
        int i = (int) (j / 1000);
        int iRqh = this.kg.kg.rqh();
        boolean z = iRqh >= 0;
        gff(j, j2);
        if (this.bh > 0) {
            this.kg.yws.hm(true);
            if (z && i >= iRqh) {
                this.kg.fxn(true);
                this.kg.yws.fxn(String.valueOf(this.bh), TTAdDislikeToast.getSkipText());
                this.kg.yws.rb(true);
                return;
            }
            this.kg.yws.fxn(String.valueOf(this.bh), null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fxn(boolean z, boolean z2) {
        this.mvp = (int) (System.currentTimeMillis() / 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(final boolean z, final int i, final String str, final int i2, final String str2, final int i3) {
        dx.fxn("BVA", "invoke callback onRewardVerify: " + z + ", " + i + ", " + str + ", " + i2 + ", " + str2 + "; " + this);
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("onRewardVerify", z, i, str, i2, str2);
            dgx.fxn(this.kg.kg, z, i3);
        } else {
            yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.7
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.fxn.rb.fxn fxnVar = TTRewardVideoActivity.this.zu;
                    if (fxnVar != null) {
                        fxnVar.fxn(z, i, str, i2, str2);
                        dgx.fxn(TTRewardVideoActivity.this.kg.kg, z, i3);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void kg(int i) {
        if (i == 10000) {
            ggo();
        }
    }

    public void kg(long j, long j2) {
        if (j2 <= 0) {
            return;
        }
        if (this.bx == -1) {
            this.bx = Math.min(100, this.kg.kg.gaw());
        }
        if (((j / 1000.0f) / j2) * 100.0f >= this.bx) {
            ggo();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void kg(boolean z) {
        if (z) {
            ggo();
            return;
        }
        if ((1.0d - (this.bh / this.kg.bx.yws())) * 100.0d >= rmu.hm().uhw(String.valueOf(this.kg.bh)).bh) {
            ggo();
        }
    }
}
