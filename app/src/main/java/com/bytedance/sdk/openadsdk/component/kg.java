package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.gff.kg;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.jq.jq;
import com.bytedance.sdk.openadsdk.core.jq.tw;
import com.bytedance.sdk.openadsdk.core.model.jz;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg extends gff {
    private boolean ckl;
    private final com.bytedance.sdk.openadsdk.component.bh.kg rlu;
    private com.bytedance.sdk.openadsdk.component.jq.sg xdg;
    private com.bytedance.sdk.openadsdk.component.jq.kg zu;

    /* renamed from: com.bytedance.sdk.openadsdk.component.kg$1 */
    public class AnonymousClass1 implements PAGExpressAdWrapperListener {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
        public void onAdClicked() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
        public void onAdDismissed() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
        public void onAdShow(View view, int i) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
        public void onRenderFail(View view, String str, int i) {
            kg.this.rb.hm();
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
        public void onRenderSuccess(View view, float f, float f2) {
            if (kg.this.zu.ums()) {
                kg.this.ckl = true;
                if (kg.this.xdg != null) {
                    kg kgVar = kg.this;
                    if (kgVar.hm == kgVar.xdg.getParent()) {
                        kg kgVar2 = kg.this;
                        kgVar2.hm.removeView(kgVar2.xdg);
                    }
                }
                kg kgVar3 = kg.this;
                kg.super.fxn((ViewGroup) kgVar3.hm);
                kg.super.fxn();
                kg.super.kg();
                return;
            }
            if (kg.this.kg.ke()) {
                kg.this.rb.gff();
                return;
            }
            kg kgVar4 = kg.this;
            if (!kgVar4.gff) {
                kgVar4.rb.gff();
            } else if (!kgVar4.fxn(kgVar4.zu.getVideoFrameLayout())) {
                kg.this.rb.hm();
            } else {
                kg.this.zu.setVideoManager(kg.this.sg());
                kg.this.rb.gff();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.kg$2 */
    public class AnonymousClass2 implements kg.fxn {
        public AnonymousClass2() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
        public void fxn(View view, int i) {
            kg.this.rb.rb();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.kg$3 */
    public class AnonymousClass3 implements kg.fxn {
        public AnonymousClass3() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
        public void fxn(View view, int i) {
            kg.this.rb.rb();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.kg$4 */
    public class AnonymousClass4 implements com.bytedance.sdk.component.adexpress.kg.gff {
        public AnonymousClass4() {
        }

        @Override // com.bytedance.sdk.component.adexpress.kg.gff
        public boolean fxn(ViewGroup viewGroup, int i) {
            StringBuilder sb = new StringBuilder("isUseBackup() called with: view = [");
            sb.append(viewGroup);
            sb.append("], errCode = [");
            sb.append(i);
            sb.append("]");
            try {
                ((dx) viewGroup).dx();
                new com.bytedance.sdk.openadsdk.component.jq.fxn(kg.this.fxn).fxn((dx) kg.this.zu);
                return true;
            } catch (Exception e) {
                Log.e("AppOpenAdExpressManager", "", e);
                return false;
            }
        }
    }

    public kg(Activity activity, jz jzVar, FrameLayout frameLayout, fxn fxnVar, int i, boolean z, com.bytedance.sdk.openadsdk.component.tw.fxn fxnVar2, com.bytedance.sdk.openadsdk.component.bh.kg kgVar) {
        super(activity, jzVar, frameLayout, fxnVar, i, z, fxnVar2);
        this.rlu = kgVar;
    }

    @Override // com.bytedance.sdk.openadsdk.component.gff
    public void rb() {
        com.bytedance.sdk.openadsdk.component.jq.kg kgVar = this.zu;
        if (kgVar != null) {
            kgVar.je();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.gff
    public void gff() {
        super.gff();
        com.bytedance.sdk.openadsdk.component.jq.kg kgVar = this.zu;
        if (kgVar != null) {
            kgVar.mvp();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.gff
    public int hm() {
        return this.zu.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.component.gff
    public void kg() {
        this.zu.ud();
    }

    @Override // com.bytedance.sdk.openadsdk.component.gff
    public void fxn(ViewGroup viewGroup) {
        Pair<Float, Float> pairFxn = com.bytedance.sdk.openadsdk.core.jq.fxn.fxn.fxn(this.fxn.getWindow(), this.f20079sg);
        com.bytedance.sdk.openadsdk.component.jq.kg kgVar = new com.bytedance.sdk.openadsdk.component.jq.kg(this.fxn, this.kg, new AdSlot.Builder().setCodeId(String.valueOf(this.kg.xs())).setExpressViewAcceptedSize(((Float) pairFxn.first).floatValue(), ((Float) pairFxn.second).floatValue()).build(), "open_ad", this.rb, this.rlu, this.mvp);
        this.zu = kgVar;
        kgVar.setTopListener(this.rb);
        this.zu.setExpressVideoListenerProxy(this.rb);
        this.zu.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.kg.1
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i) {
                kg.this.rb.hm();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f, float f2) {
                if (kg.this.zu.ums()) {
                    kg.this.ckl = true;
                    if (kg.this.xdg != null) {
                        kg kgVar2 = kg.this;
                        if (kgVar2.hm == kgVar2.xdg.getParent()) {
                            kg kgVar22 = kg.this;
                            kgVar22.hm.removeView(kgVar22.xdg);
                        }
                    }
                    kg kgVar3 = kg.this;
                    kg.super.fxn((ViewGroup) kgVar3.hm);
                    kg.super.fxn();
                    kg.super.kg();
                    return;
                }
                if (kg.this.kg.ke()) {
                    kg.this.rb.gff();
                    return;
                }
                kg kgVar4 = kg.this;
                if (!kgVar4.gff) {
                    kgVar4.rb.gff();
                } else if (!kgVar4.fxn(kgVar4.zu.getVideoFrameLayout())) {
                    kg.this.rb.hm();
                } else {
                    kg.this.zu.setVideoManager(kg.this.sg());
                    kg.this.rb.gff();
                }
            }
        });
        this.kg.ckl(1);
        this.hm.addView(this.zu, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.jq.sg sgVar = new com.bytedance.sdk.openadsdk.component.jq.sg(this.fxn);
        this.xdg = sgVar;
        this.hm.addView(sgVar);
        this.jq = this.xdg.getTopDislike();
        this.hie = this.xdg.getTopSkip();
        this.dgx = this.xdg.getTopCountDown();
    }

    @Override // com.bytedance.sdk.openadsdk.component.gff
    public void fxn() {
        jq jqVarFxn = com.bytedance.sdk.openadsdk.component.fxn.kg.fxn(this.kg, this.fxn, this.mvp, this.zu);
        jqVarFxn.fxn(new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.component.kg.2
            public AnonymousClass2() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
            public void fxn(View view, int i) {
                kg.this.rb.rb();
            }
        });
        this.zu.setClickListener(jqVarFxn);
        tw twVarKg = com.bytedance.sdk.openadsdk.component.fxn.kg.kg(this.kg, this.fxn, this.mvp, this.zu);
        this.zu.setClickCreativeListener(twVarKg);
        twVarKg.fxn(new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.component.kg.3
            public AnonymousClass3() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
            public void fxn(View view, int i) {
                kg.this.rb.rb();
            }
        });
        super.bh();
        this.zu.setBackupListener(new com.bytedance.sdk.component.adexpress.kg.gff() { // from class: com.bytedance.sdk.openadsdk.component.kg.4
            public AnonymousClass4() {
            }

            @Override // com.bytedance.sdk.component.adexpress.kg.gff
            public boolean fxn(ViewGroup viewGroup, int i) {
                StringBuilder sb = new StringBuilder("isUseBackup() called with: view = [");
                sb.append(viewGroup);
                sb.append("], errCode = [");
                sb.append(i);
                sb.append("]");
                try {
                    ((dx) viewGroup).dx();
                    new com.bytedance.sdk.openadsdk.component.jq.fxn(kg.this.fxn).fxn((dx) kg.this.zu);
                    return true;
                } catch (Exception e) {
                    Log.e("AppOpenAdExpressManager", "", e);
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.component.gff
    public void fxn(int i, boolean z) {
        super.fxn(i, z);
    }

    @Override // com.bytedance.sdk.openadsdk.component.gff
    public JSONObject fxn(JSONObject jSONObject) {
        return this.zu.fxn(jSONObject, this.kg);
    }

    public void fxn(long j, long j2) {
        com.bytedance.sdk.openadsdk.component.jq.kg kgVar = this.zu;
        if (kgVar != null) {
            kgVar.fxn(j, j2);
        }
    }
}
