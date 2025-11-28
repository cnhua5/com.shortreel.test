package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.R;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.ckl;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class gff {
    private final fxn fxn;
    private TTAdDislikeToast gff;
    private com.bytedance.sdk.openadsdk.common.ckl kg;

    public gff(fxn fxnVar) {
        this.fxn = fxnVar;
    }

    public boolean gff() {
        return this.fxn.lz;
    }

    public void hm() {
        TTAdDislikeToast tTAdDislikeToast = this.gff;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar) {
        com.bytedance.sdk.openadsdk.activity.tw twVar;
        if (this.fxn.zk.isFinishing()) {
            return;
        }
        if (this.fxn.mvp.get() || ((twVar = this.fxn.gs) != null && twVar.ps().iwp())) {
            if (this.gff == null) {
                this.gff = new TTAdDislikeToast(this.fxn.zk);
                ((FrameLayout) this.fxn.zk.findViewById(R.id.content)).addView(this.gff);
            }
            this.gff.show(TTAdDislikeToast.getDislikeTip());
            this.fxn.mvp.set(true);
            return;
        }
        if (this.kg == null) {
            try {
                kg(kgVar);
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "RewardFullDislikeManager", th);
            }
        }
        com.bytedance.sdk.openadsdk.common.ckl cklVar = this.kg;
        if (cklVar != null) {
            cklVar.fxn();
        }
    }

    public void kg() {
        TTAdDislikeToast tTAdDislikeToast = this.gff;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.onDestroy();
        }
    }

    private void kg(com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar) {
        if (this.kg == null) {
            fxn fxnVar = this.fxn;
            com.bytedance.sdk.openadsdk.common.ckl cklVar = new com.bytedance.sdk.openadsdk.common.ckl(fxnVar.zk, fxnVar.kg);
            this.kg = cklVar;
            cklVar.setCallback(new ckl.fxn() { // from class: com.bytedance.sdk.openadsdk.component.reward.fxn.gff.1
                final /* synthetic */ com.bytedance.sdk.openadsdk.component.reward.kg.kg fxn;

                public AnonymousClass1(com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar2) {
                    kgVar = kgVar2;
                }

                @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                public void fxn(View view) throws JSONException {
                    gff.this.fxn.dgx.set(true);
                    String str = "landing_page";
                    if (!dx.kg(gff.this.fxn.kg) && !dx.hm(gff.this.fxn.kg) && !dx.bh(gff.this.fxn.kg) && !dx.sg(gff.this.fxn.kg)) {
                        if (!gff.this.fxn.hie.get()) {
                            str = "video_player";
                        } else if (ggo.kg(gff.this.fxn.kg)) {
                            str = "playable";
                        } else if (!gff.this.fxn.kg.qu()) {
                            str = "endcard";
                        }
                    }
                    gff.this.kg.setDislikeSource(str);
                    if (gff.this.fxn.bx.rb) {
                        if (gff.this.fxn.mve != null) {
                            gff.this.fxn.mve.fxn(8, false);
                            return;
                        }
                        return;
                    }
                    kgVar.xdg();
                    if (gff.this.fxn.bx.bh()) {
                        gff.this.fxn.bx.ums();
                    }
                    if (gff.this.gff()) {
                        gff.this.fxn.gs.ps().kg(gff.this.fxn.gs, 2);
                    }
                    com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(gff.this.fxn.kg, 8);
                    gff.this.fxn.ke.rb();
                    gff.this.fxn.ke.sg();
                    if (gff.this.fxn.ncz != null) {
                        gff.this.fxn.ncz.kg();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                public void kg(View view) {
                    gff.this.fxn.dgx.set(false);
                    if (gff.this.fxn.bx.rb) {
                        if (gff.this.fxn.mve != null) {
                            gff.this.fxn.mve.fxn(0, true);
                            return;
                        }
                        return;
                    }
                    gff.this.fxn.bx.fxn(kgVar);
                    if (gff.this.fxn.bx.jq()) {
                        gff.this.fxn.bx.dx();
                    }
                    if (gff.this.gff()) {
                        gff.this.fxn.gs.ps().kg(gff.this.fxn.gs, 1);
                    }
                    com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(gff.this.fxn.kg, 4);
                    gff.this.fxn.ke.kg(0);
                    gff.this.fxn.ke.hm();
                    if (gff.this.fxn.ncz != null) {
                        gff.this.fxn.ncz.fxn();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                public void fxn(FilterWord filterWord) {
                    if (gff.this.fxn.mvp.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    gff.this.fxn.mvp.set(true);
                    if (gff.this.fxn.gs != null) {
                        gff.this.fxn.gs.ps().kg(true);
                    }
                    gff.this.hm();
                }
            });
            ((FrameLayout) this.fxn.zk.findViewById(R.id.content)).addView(this.kg);
        }
        if (this.gff == null) {
            this.gff = new TTAdDislikeToast(this.fxn.zk);
            ((FrameLayout) this.fxn.zk.findViewById(R.id.content)).addView(this.gff);
        }
    }

    public void fxn() {
        TTAdDislikeToast tTAdDislikeToast = this.gff;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.hide();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.fxn.gff$1 */
    public class AnonymousClass1 implements ckl.fxn {
        final /* synthetic */ com.bytedance.sdk.openadsdk.component.reward.kg.kg fxn;

        public AnonymousClass1(com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar2) {
            kgVar = kgVar2;
        }

        @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
        public void fxn(View view) throws JSONException {
            gff.this.fxn.dgx.set(true);
            String str = "landing_page";
            if (!dx.kg(gff.this.fxn.kg) && !dx.hm(gff.this.fxn.kg) && !dx.bh(gff.this.fxn.kg) && !dx.sg(gff.this.fxn.kg)) {
                if (!gff.this.fxn.hie.get()) {
                    str = "video_player";
                } else if (ggo.kg(gff.this.fxn.kg)) {
                    str = "playable";
                } else if (!gff.this.fxn.kg.qu()) {
                    str = "endcard";
                }
            }
            gff.this.kg.setDislikeSource(str);
            if (gff.this.fxn.bx.rb) {
                if (gff.this.fxn.mve != null) {
                    gff.this.fxn.mve.fxn(8, false);
                    return;
                }
                return;
            }
            kgVar.xdg();
            if (gff.this.fxn.bx.bh()) {
                gff.this.fxn.bx.ums();
            }
            if (gff.this.gff()) {
                gff.this.fxn.gs.ps().kg(gff.this.fxn.gs, 2);
            }
            com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(gff.this.fxn.kg, 8);
            gff.this.fxn.ke.rb();
            gff.this.fxn.ke.sg();
            if (gff.this.fxn.ncz != null) {
                gff.this.fxn.ncz.kg();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
        public void kg(View view) {
            gff.this.fxn.dgx.set(false);
            if (gff.this.fxn.bx.rb) {
                if (gff.this.fxn.mve != null) {
                    gff.this.fxn.mve.fxn(0, true);
                    return;
                }
                return;
            }
            gff.this.fxn.bx.fxn(kgVar);
            if (gff.this.fxn.bx.jq()) {
                gff.this.fxn.bx.dx();
            }
            if (gff.this.gff()) {
                gff.this.fxn.gs.ps().kg(gff.this.fxn.gs, 1);
            }
            com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(gff.this.fxn.kg, 4);
            gff.this.fxn.ke.kg(0);
            gff.this.fxn.ke.hm();
            if (gff.this.fxn.ncz != null) {
                gff.this.fxn.ncz.fxn();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
        public void fxn(FilterWord filterWord) {
            if (gff.this.fxn.mvp.get() || filterWord == null || filterWord.hasSecondOptions()) {
                return;
            }
            gff.this.fxn.mvp.set(true);
            if (gff.this.fxn.gs != null) {
                gff.this.fxn.gs.ps().kg(true);
            }
            gff.this.hm();
        }
    }
}
