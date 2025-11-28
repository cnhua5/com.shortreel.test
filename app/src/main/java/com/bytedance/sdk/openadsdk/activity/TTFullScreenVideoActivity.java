package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.mve;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.zn;
import com.bytedance.sdk.openadsdk.hm.rb.kg.ckl;
import com.bytedance.sdk.openadsdk.utils.yws;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static com.bytedance.sdk.openadsdk.fxn.gff.kg rlu;
    private com.bytedance.sdk.openadsdk.fxn.gff.kg mvp;
    private boolean zu;

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.core.widget.rb {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.rb
        public void fxn() {
            TTFullScreenVideoActivity.this.ggo();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity$2 */
    public class AnonymousClass2 extends com.bytedance.sdk.component.tw.tw {
        final /* synthetic */ String fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2) {
            super(str);
            str = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                TTFullScreenVideoActivity.this.fxn(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.kg.np, str);
            } catch (Throwable th) {
                dx.gff("TTAD.FSVA", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        final /* synthetic */ View fxn;

        public AnonymousClass3(View view) {
            view = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TTFullScreenVideoActivity.this.kg.ils.dx() && TTFullScreenVideoActivity.this.kg.hie.get()) {
                boolean zRlu = TTFullScreenVideoActivity.this.kg.ij.rlu();
                TTFullScreenVideoActivity.this.kg.ils.bh(zRlu);
                TTFullScreenVideoActivity.this.kg.qhf.bh(8);
                View view2 = view;
                if (view2 instanceof com.bytedance.sdk.openadsdk.core.bh.hm) {
                    ((com.bytedance.sdk.openadsdk.core.bh.hm) view2).setImageResource(jz.hm(TTFullScreenVideoActivity.this.kg.kee, "tt_close_btn"));
                }
                TTFullScreenVideoActivity.this.kg.ps.sendEmptyMessageDelayed(600, 5000L);
                if (!com.bytedance.sdk.openadsdk.core.model.jz.gff(TTFullScreenVideoActivity.this.kg.kg)) {
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.jz.gff(TTFullScreenVideoActivity.this.kg.kg) && zRlu) {
                    return;
                }
            }
            TTFullScreenVideoActivity.this.kg.ils.ums();
            TTFullScreenVideoActivity.this.kg.ij.dgx();
            TTFullScreenVideoActivity.this.kg.ggo.bh();
            TTFullScreenVideoActivity.this.finish();
        }
    }

    private void ax() {
        if (this.f20044sg) {
            return;
        }
        this.f20044sg = true;
        dx.fxn("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.fxn.gff.kg kgVar = this.mvp;
        if (kgVar != null) {
            kgVar.kg();
        }
    }

    public void ggo() {
        dx.fxn("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.fxn.gff.kg kgVar = this.mvp;
        if (kgVar != null) {
            kgVar.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean dx() {
        return false;
    }

    public void finalize() throws Throwable {
        super.finalize();
        rlu = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.kg != null) {
            com.bytedance.sdk.openadsdk.bh.kg.fxn().fxn("videoForceBreak", this.kg.kg);
        }
        try {
            ax();
        } catch (Exception unused) {
        }
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(String str, JSONObject jSONObject) {
    }

    public void gff(int i) {
        int iGjo = this.kg.kg.gjo();
        if (!rmu.hm().rb(String.valueOf(this.kg.bh)) || (!com.bytedance.sdk.openadsdk.core.model.jz.rb(this.kg.kg) && !this.kg.gff)) {
            if (i >= iGjo) {
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
                if (!fxnVar.zz) {
                    fxnVar.fxn(true);
                }
                hm();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.kg;
        if (!fxnVar2.zz) {
            fxnVar2.fxn(true);
        }
        if (i > iGjo) {
            hm();
        } else {
            hm(iGjo - i);
            this.kg.yws.rb(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void hie() {
        com.bytedance.sdk.openadsdk.component.reward.view.hm hmVarFxn;
        super.hie();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null || (hmVarFxn = fxnVar.mve.fxn()) == null) {
            return;
        }
        hmVarFxn.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.rb() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.1
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.rb
            public void fxn() {
                TTFullScreenVideoActivity.this.ggo();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void hm() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.kg
            com.bytedance.sdk.openadsdk.core.model.jz r0 = r0.kg
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.jz.rb(r0)
            r1 = 0
            if (r0 != 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.kg
            boolean r2 = r0.gff
            if (r2 != 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.fxn.mvp r0 = r0.yws
            java.lang.String r2 = "X"
            r0.fxn(r1, r2)
            goto L24
        L19:
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.kg
            com.bytedance.sdk.openadsdk.component.reward.fxn.mvp r0 = r0.yws
            java.lang.String r2 = com.bytedance.sdk.openadsdk.common.TTAdDislikeToast.getSkipText()
            r0.fxn(r1, r2)
        L24:
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r3.kg
            com.bytedance.sdk.openadsdk.component.reward.fxn.mvp r0 = r0.yws
            r1 = 1
            r0.rb(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.hm():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public FrameLayout ke() {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        return (kgVar == null || !(kgVar instanceof com.bytedance.sdk.openadsdk.component.reward.kg.tw)) ? this.kg.qhf.bh() : ((com.bytedance.sdk.openadsdk.component.reward.kg.tw) kgVar).ggo();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void kg(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null || com.bytedance.sdk.openadsdk.core.model.jz.rb(fxnVar.kg)) {
            return;
        }
        com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarZc = this.kg.kg.zc();
        if (kgVarZc == null) {
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVar = new com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg();
            kgVar.fxn(10.0d);
            this.kg.kg.fxn(kgVar);
        } else if (kgVarZc.bh() <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            kgVarZc.fxn(10.0d);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ax();
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("recycleRes");
        }
        this.mvp = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        rlu = this.mvp;
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
        if (fxnVar == null || !kg(fxnVar.kg) || fxn(this.kg.kg)) {
            return;
        }
        if (this.zu) {
            this.zu = false;
            finish();
        } else if (this.kg.ils.mve()) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void qhf() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void swx() {
        if (this.kg.kg.tj() != 100.0f) {
            this.zu = true;
        }
        ggo();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void tw() {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.fxn.gff.kg kgVar = this.mvp;
            if (kgVar != null) {
                kgVar.fxn();
            }
        }
        if (iwp()) {
            this.kg.mve.rlu();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void ud() {
        View viewHie = this.kg.qhf.hie();
        if (viewHie != null) {
            AnonymousClass3 anonymousClass3 = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.3
                final /* synthetic */ View fxn;

                public AnonymousClass3(View viewHie2) {
                    view = viewHie2;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTFullScreenVideoActivity.this.kg.ils.dx() && TTFullScreenVideoActivity.this.kg.hie.get()) {
                        boolean zRlu = TTFullScreenVideoActivity.this.kg.ij.rlu();
                        TTFullScreenVideoActivity.this.kg.ils.bh(zRlu);
                        TTFullScreenVideoActivity.this.kg.qhf.bh(8);
                        View view2 = view;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.bh.hm) {
                            ((com.bytedance.sdk.openadsdk.core.bh.hm) view2).setImageResource(jz.hm(TTFullScreenVideoActivity.this.kg.kee, "tt_close_btn"));
                        }
                        TTFullScreenVideoActivity.this.kg.ps.sendEmptyMessageDelayed(600, 5000L);
                        if (!com.bytedance.sdk.openadsdk.core.model.jz.gff(TTFullScreenVideoActivity.this.kg.kg)) {
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.core.model.jz.gff(TTFullScreenVideoActivity.this.kg.kg) && zRlu) {
                            return;
                        }
                    }
                    TTFullScreenVideoActivity.this.kg.ils.ums();
                    TTFullScreenVideoActivity.this.kg.ij.dgx();
                    TTFullScreenVideoActivity.this.kg.ggo.bh();
                    TTFullScreenVideoActivity.this.finish();
                }
            };
            viewHie2.setOnClickListener(anonymousClass3);
            viewHie2.setTag(viewHie2.getId(), anonymousClass3);
        }
        this.kg.yws.fxn(new com.bytedance.sdk.openadsdk.component.reward.top.kg() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.4
            final /* synthetic */ View fxn;

            public AnonymousClass4(View viewHie2) {
                view = viewHie2;
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void fxn(View view) {
                com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
                com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
                com.bytedance.sdk.openadsdk.component.reward.view.hm hmVarFxn2;
                if (ggo.bh(TTFullScreenVideoActivity.this.kg.kg) || (ggo.rb(TTFullScreenVideoActivity.this.kg.kg) && TTFullScreenVideoActivity.this.kg.ke.rb(com.bytedance.sdk.openadsdk.component.reward.fxn.tw.kg))) {
                    if (ggo.tw(TTFullScreenVideoActivity.this.kg.kg)) {
                        TTFullScreenVideoActivity.this.kg.ke.tw();
                        return;
                    }
                    View view2 = view;
                    if (view2 != null) {
                        view2.performClick();
                        return;
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                        return;
                    }
                }
                if (com.bytedance.sdk.openadsdk.core.model.dx.fxn(TTFullScreenVideoActivity.this.kg.kg) && !TTFullScreenVideoActivity.this.kg.xdg.get()) {
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                ckl.fxn fxnVar = new ckl.fxn();
                fxnVar.kg(TTFullScreenVideoActivity.this.kg.bx.mvp());
                fxnVar.hm(TTFullScreenVideoActivity.this.kg.bx.uhw());
                fxnVar.gff(TTFullScreenVideoActivity.this.kg.bx.xdg());
                fxnVar.gff(3);
                fxnVar.hm(TTFullScreenVideoActivity.this.kg.bx.bx());
                fxnVar.fxn(TTFullScreenVideoActivity.this.kg.bx.kg());
                com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(TTFullScreenVideoActivity.this.kg.bx.tw(), fxnVar, TTFullScreenVideoActivity.this.kg.bx.rb());
                mve.gff(TTFullScreenVideoActivity.this.kg.bh);
                TTFullScreenVideoActivity.this.kg.bx.fxn("skip", false);
                TTFullScreenVideoActivity.this.kg.yws.hm(false);
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = TTFullScreenVideoActivity.this.kg;
                if (!fxnVar2.gff || (com.bytedance.sdk.openadsdk.core.model.dx.gff(fxnVar2.kg) && (hmVarFxn2 = TTFullScreenVideoActivity.this.kg.mve.fxn()) != null && hmVarFxn2.hm == 0)) {
                    TTFullScreenVideoActivity.this.finish();
                } else {
                    TTFullScreenVideoActivity.this.fxn(true, 4);
                }
                com.bytedance.sdk.openadsdk.core.model.jz jzVar = TTFullScreenVideoActivity.this.kg.kg;
                if (jzVar != null && (hmVarTz = jzVar.tz()) != null && (hmVarFxn = hmVarTz.fxn()) != null) {
                    hmVarFxn.bh(TTFullScreenVideoActivity.this.kg.bx.mvp());
                    hmVarFxn.rb(TTFullScreenVideoActivity.this.kg.bx.mvp());
                }
                com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(TTFullScreenVideoActivity.this.kg.kg, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void gff(View view) {
                View view2 = view;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void hm(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void kg(View view) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                tTFullScreenVideoActivity.kg.ci.fxn(tTFullScreenVideoActivity.gff);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void fxn(View view, String str) {
                com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
                com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                tTFullScreenVideoActivity.kg.pjf = !r0.pjf;
                com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = tTFullScreenVideoActivity.gff;
                if (kgVar != null && kgVar.hm() != null) {
                    TTFullScreenVideoActivity.this.gff.hm().fxn(TTFullScreenVideoActivity.this.kg.pjf);
                }
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = TTFullScreenVideoActivity.this.kg;
                fxnVar.bx.fxn(fxnVar.pjf, str);
                if (!ggo.ckl(TTFullScreenVideoActivity.this.kg.kg) || TTFullScreenVideoActivity.this.kg.hie.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = TTFullScreenVideoActivity.this.kg;
                    fxnVar2.ils.rb(fxnVar2.pjf);
                    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = TTFullScreenVideoActivity.this.kg;
                    fxnVar3.ke.kg(fxnVar3.pjf);
                    com.bytedance.sdk.openadsdk.core.model.jz jzVar = TTFullScreenVideoActivity.this.kg.kg;
                    if (jzVar == null || (hmVarTz = jzVar.tz()) == null || (hmVarFxn = hmVarTz.fxn()) == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar4 = TTFullScreenVideoActivity.this.kg;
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
    public boolean ums() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void zz() {
        ggo();
        this.kg.kg.pq();
        this.kg.kg.gff(true);
        if (com.bytedance.sdk.openadsdk.core.model.jz.rb(this.kg.kg)) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.kg;
            com.bytedance.sdk.openadsdk.core.model.jz jzVar = fxnVar.kg;
            com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, fxnVar.rb, jzVar.cxi());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void kg(boolean z) {
    }

    private void fxn(String str) {
        yws.gff(new com.bytedance.sdk.component.tw.tw("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.2
            final /* synthetic */ String fxn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(String str2, String str3) {
                super(str2);
                str = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.fxn(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.kg.np, str);
                } catch (Throwable th) {
                    dx.gff("TTAD.FSVA", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    private boolean kg(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (jzVar == null) {
            return false;
        }
        return rmu.hm().ud(String.valueOf(this.kg.bh));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fxn(@NonNull Intent intent) {
        super.fxn(intent);
        this.kg.uws = intent.getBooleanExtra("is_verity_playable", false);
    }

    private void hm(int i) {
        this.kg.yws.fxn(null, String.format(jz.fxn(rmu.fxn(), "tt_skip_ad_time_text"), Integer.valueOf(i)));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            this.mvp = zn.fxn().gff();
        }
        if (this.mvp != null || bundle == null) {
            return;
        }
        this.mvp = rlu;
        rlu = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fxn(long j, long j2) {
        gff((int) (j / 1000));
        int i = this.bh;
        if (i >= 0) {
            this.kg.yws.fxn(String.valueOf(i), null);
        }
    }

    private boolean fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        return jzVar == null || jzVar.tj() == 100.0f;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity$4 */
    public class AnonymousClass4 implements com.bytedance.sdk.openadsdk.component.reward.top.kg {
        final /* synthetic */ View fxn;

        public AnonymousClass4(View viewHie2) {
            view = viewHie2;
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void fxn(View view) {
            com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
            com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
            com.bytedance.sdk.openadsdk.component.reward.view.hm hmVarFxn2;
            if (ggo.bh(TTFullScreenVideoActivity.this.kg.kg) || (ggo.rb(TTFullScreenVideoActivity.this.kg.kg) && TTFullScreenVideoActivity.this.kg.ke.rb(com.bytedance.sdk.openadsdk.component.reward.fxn.tw.kg))) {
                if (ggo.tw(TTFullScreenVideoActivity.this.kg.kg)) {
                    TTFullScreenVideoActivity.this.kg.ke.tw();
                    return;
                }
                View view2 = view;
                if (view2 != null) {
                    view2.performClick();
                    return;
                } else {
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
            }
            if (com.bytedance.sdk.openadsdk.core.model.dx.fxn(TTFullScreenVideoActivity.this.kg.kg) && !TTFullScreenVideoActivity.this.kg.xdg.get()) {
                TTFullScreenVideoActivity.this.finish();
                return;
            }
            ckl.fxn fxnVar = new ckl.fxn();
            fxnVar.kg(TTFullScreenVideoActivity.this.kg.bx.mvp());
            fxnVar.hm(TTFullScreenVideoActivity.this.kg.bx.uhw());
            fxnVar.gff(TTFullScreenVideoActivity.this.kg.bx.xdg());
            fxnVar.gff(3);
            fxnVar.hm(TTFullScreenVideoActivity.this.kg.bx.bx());
            fxnVar.fxn(TTFullScreenVideoActivity.this.kg.bx.kg());
            com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.fxn(TTFullScreenVideoActivity.this.kg.bx.tw(), fxnVar, TTFullScreenVideoActivity.this.kg.bx.rb());
            mve.gff(TTFullScreenVideoActivity.this.kg.bh);
            TTFullScreenVideoActivity.this.kg.bx.fxn("skip", false);
            TTFullScreenVideoActivity.this.kg.yws.hm(false);
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = TTFullScreenVideoActivity.this.kg;
            if (!fxnVar2.gff || (com.bytedance.sdk.openadsdk.core.model.dx.gff(fxnVar2.kg) && (hmVarFxn2 = TTFullScreenVideoActivity.this.kg.mve.fxn()) != null && hmVarFxn2.hm == 0)) {
                TTFullScreenVideoActivity.this.finish();
            } else {
                TTFullScreenVideoActivity.this.fxn(true, 4);
            }
            com.bytedance.sdk.openadsdk.core.model.jz jzVar = TTFullScreenVideoActivity.this.kg.kg;
            if (jzVar != null && (hmVarTz = jzVar.tz()) != null && (hmVarFxn = hmVarTz.fxn()) != null) {
                hmVarFxn.bh(TTFullScreenVideoActivity.this.kg.bx.mvp());
                hmVarFxn.rb(TTFullScreenVideoActivity.this.kg.bx.mvp());
            }
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(TTFullScreenVideoActivity.this.kg.kg, 5);
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void gff(View view) {
            View view2 = view;
            if (view2 != null) {
                view2.performClick();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void hm(View view) {
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void kg(View view) {
            TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
            tTFullScreenVideoActivity.kg.ci.fxn(tTFullScreenVideoActivity.gff);
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void fxn(View view, String str) {
            com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
            com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
            TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
            tTFullScreenVideoActivity.kg.pjf = !r0.pjf;
            com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = tTFullScreenVideoActivity.gff;
            if (kgVar != null && kgVar.hm() != null) {
                TTFullScreenVideoActivity.this.gff.hm().fxn(TTFullScreenVideoActivity.this.kg.pjf);
            }
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = TTFullScreenVideoActivity.this.kg;
            fxnVar.bx.fxn(fxnVar.pjf, str);
            if (!ggo.ckl(TTFullScreenVideoActivity.this.kg.kg) || TTFullScreenVideoActivity.this.kg.hie.get()) {
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = TTFullScreenVideoActivity.this.kg;
                fxnVar2.ils.rb(fxnVar2.pjf);
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = TTFullScreenVideoActivity.this.kg;
                fxnVar3.ke.kg(fxnVar3.pjf);
                com.bytedance.sdk.openadsdk.core.model.jz jzVar = TTFullScreenVideoActivity.this.kg.kg;
                if (jzVar == null || (hmVarTz = jzVar.tz()) == null || (hmVarFxn = hmVarTz.fxn()) == null) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar4 = TTFullScreenVideoActivity.this.kg;
                if (fxnVar4.pjf) {
                    hmVarFxn.tw(fxnVar4.bx.mvp());
                } else {
                    hmVarFxn.jq(fxnVar4.bx.mvp());
                }
            }
        }
    }
}
