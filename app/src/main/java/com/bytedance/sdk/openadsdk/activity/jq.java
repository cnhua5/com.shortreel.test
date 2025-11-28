package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.kg;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.rlu;
import com.bytedance.sdk.openadsdk.utils.jq;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.zu;
import com.bytedance.sdk.openadsdk.zu.dgx;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class jq extends gff {
    public zu bh;
    private rb ckl;
    private com.bytedance.sdk.openadsdk.core.bh.gff dgx;
    private com.bytedance.sdk.openadsdk.core.bh.gff hie;
    private boolean je;
    private dgx jq;
    private com.bytedance.sdk.openadsdk.core.bh.tw mvp;
    private kg.AbstractC0172kg rlu;
    private int rmu;

    /* renamed from: sg */
    private final List<tw> f20052sg;
    private com.bytedance.sdk.openadsdk.component.reward.top.gff tw;
    private tw xdg;
    private int zu;

    /* renamed from: com.bytedance.sdk.openadsdk.activity.jq$1 */
    public class AnonymousClass1 implements jq.fxn {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.utils.jq.fxn
        public View fxn() {
            if (jq.this.tw != null) {
                return jq.this.tw.getCloseButton();
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.utils.jq.fxn
        public void kg() {
            if (jq.this.tw != null) {
                jq.this.tw.setSkipInvisiable();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.jq$2 */
    public class AnonymousClass2 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;
        final /* synthetic */ int kg;

        public AnonymousClass2(long j, int i) {
            j = j;
            i = i;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            return com.bytedance.sdk.openadsdk.hm.gff.fxn(i);
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public jq(Activity activity, jz jzVar, kg kgVar) {
        super(activity, jzVar, kgVar);
        this.f20052sg = new ArrayList();
        this.je = false;
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(activity);
        this.hie = gffVar;
        if (Build.VERSION.SDK_INT >= 35) {
            gffVar.setFitsSystemWindows(true);
        }
        activity.setContentView(this.hie);
    }

    private void gff(tw twVar) {
        try {
            this.mvp.setText(this.fxn.getString(com.bytedance.sdk.component.utils.jz.kg(rmu.fxn(), "tt_multiple_ad_indicator"), Integer.valueOf(twVar.dgx + 1), Integer.valueOf(this.zu)));
            this.mvp.setVisibility(0);
        } catch (Throwable th) {
            dx.fxn("SeqSwitchLayoutManager", "updateCurrentAdIndex: ", th);
        }
    }

    private void hm(tw twVar) {
        dgx dgxVar = this.jq;
        if (dgxVar != null) {
            wc.sg(dgxVar);
            this.jq = null;
        }
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar = this.tw;
        if (gffVar != null) {
            wc.sg(gffVar);
            wc.sg(this.tw.getITopLayout());
            this.tw = null;
        }
        kg.AbstractC0172kg abstractC0172kg = this.rlu;
        if (abstractC0172kg != null) {
            abstractC0172kg.gff();
        }
        if (twVar instanceof sg) {
            ((sg) twVar).kwc();
        }
        zu zuVar = this.bh;
        if (zuVar != null) {
            zuVar.gff();
        }
    }

    private void iwp() {
        boolean zRlu = rlu.jt().rlu(String.valueOf(this.kg.xs()));
        int iKg = this.hm.gff() ? kg(0, zRlu) : 0;
        if (this.f20052sg.isEmpty() && !ggo.gff(this.kg)) {
            int i = iKg + 1;
            this.f20052sg.add(fxn(this.hm, this.kg, iKg, i, true));
            iKg = i;
        }
        fxn(iKg, zRlu);
    }

    private void jz() {
        this.bh = com.bytedance.sdk.openadsdk.utils.jq.fxn(this.fxn, new jq.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.jq.1
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.jq.fxn
            public View fxn() {
                if (jq.this.tw != null) {
                    return jq.this.tw.getCloseButton();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.jq.fxn
            public void kg() {
                if (jq.this.tw != null) {
                    jq.this.tw.setSkipInvisiable();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x011e A[PHI: r11
  0x011e: PHI (r11v3 int) = (r11v2 int), (r11v4 int), (r11v2 int), (r11v2 int) binds: [B:80:0x00b7, B:94:0x0108, B:84:0x00c7, B:85:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int kg(int r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.jq.kg(int, boolean):int");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public rb ckl() {
        rb rbVar = this.ckl;
        if (rbVar != null) {
            return rbVar;
        }
        tw twVar = this.xdg;
        int i = twVar != null ? twVar.hie : -1;
        int size = this.f20052sg.size() - 1;
        while (true) {
            if (size <= i) {
                break;
            }
            tw twVar2 = this.f20052sg.get(size);
            if (twVar2 instanceof rb) {
                rb rbVar2 = (rb) twVar2;
                if (rbVar2.fxn) {
                    this.ckl = rbVar2;
                    break;
                }
            }
            size--;
        }
        return this.ckl;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public int dgx() {
        return this.rmu;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void dx() {
        kg.AbstractC0172kg abstractC0172kg = this.rlu;
        if (abstractC0172kg != null) {
            abstractC0172kg.jq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void hie() {
        super.hie();
        tw twVar = this.xdg;
        if (twVar != null) {
            twVar.ums();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public int jq() {
        kg.AbstractC0172kg abstractC0172kg = this.rlu;
        if (abstractC0172kg != null) {
            return abstractC0172kg.fxn();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public tw mvp() {
        return this.xdg;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public boolean rb() {
        if (this.f20052sg.isEmpty()) {
            return false;
        }
        List<tw> list = this.f20052sg;
        tw twVar = list.get(list.size() - 1);
        return (twVar instanceof rb) && ((rb) twVar).fxn;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public com.bytedance.sdk.openadsdk.component.reward.top.gff rlu() {
        return this.tw;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void sg() {
        super.sg();
        tw twVar = this.xdg;
        if (twVar != null) {
            twVar.rlu();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void tw() {
        super.tw();
        tw twVar = this.xdg;
        if (twVar != null) {
            twVar.hm();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void ud() {
        kg.AbstractC0172kg abstractC0172kg = this.rlu;
        if (abstractC0172kg != null) {
            abstractC0172kg.tw();
        }
    }

    public int ums() {
        tw twVar = this.xdg;
        if (twVar != null) {
            return twVar.hie;
        }
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public List<jz> xdg() {
        return this.kg.qm();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public tw zu() {
        tw twVar = this.xdg;
        if (twVar == null) {
            return null;
        }
        int i = twVar.hie;
        while (true) {
            i++;
            if (i >= this.f20052sg.size()) {
                return null;
            }
            tw twVar2 = this.f20052sg.get(i);
            if (twVar2 instanceof fxn) {
                return twVar2;
            }
            if ((twVar2 instanceof rb) && ggo.gff(twVar2.bh) && twVar2.xdg) {
                return twVar2;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn() {
        super.fxn();
        iwp();
    }

    private static tw fxn(kg kgVar, jz jzVar, int i, int i2, boolean z) {
        boolean zXap = jzVar.xap();
        AdSlot adSlotRrd = jzVar.rrd();
        if (adSlotRrd != null) {
            zXap = adSlotRrd.getDurationSlotType() == 7;
        }
        if (zXap) {
            return new sg(kgVar, jzVar, i, i2, z);
        }
        return new bh(kgVar, jzVar, i, i2, z);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void gff() {
        super.gff();
        tw twVar = this.xdg;
        if (twVar != null) {
            twVar.zu();
        }
        kg.AbstractC0172kg abstractC0172kg = this.rlu;
        if (abstractC0172kg != null) {
            abstractC0172kg.fxn(-1);
        }
        zu zuVar = this.bh;
        if (zuVar != null) {
            zuVar.kg();
        }
    }

    private void fxn(int i, boolean z) {
        if (ckl() == null && this.hm.gff()) {
            jz();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(Bundle bundle) {
        super.fxn(bundle);
        this.dgx = new com.bytedance.sdk.openadsdk.core.bh.gff(this.fxn);
        this.hie.addView(this.dgx, new FrameLayout.LayoutParams(-1, -1));
        this.jq = new dgx(this.fxn);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, wc.kg(this.fxn, 2.0f));
        layoutParams.gravity = 80;
        this.hie.addView(this.jq, layoutParams);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(this.fxn);
        this.mvp = twVar;
        twVar.setTextColor(-1);
        this.mvp.setTextSize(15.0f);
        this.mvp.setShadowLayer(1.0f, 0.0f, 1.0f, ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = wc.kg(this.fxn, 60.0f);
        layoutParams2.rightMargin = wc.kg(this.fxn, 16.0f);
        layoutParams2.gravity = 8388661;
        this.hie.addView(this.mvp, layoutParams2);
        com.bytedance.sdk.openadsdk.component.reward.top.gff gffVar = new com.bytedance.sdk.openadsdk.component.reward.top.gff(this.fxn);
        this.tw = gffVar;
        this.hie.addView(gffVar, new FrameLayout.LayoutParams(-1, -2));
        this.tw.fxn(this.kg);
        this.tw.setShowDislike(true);
        fxn(null, null, new kg.rb(1, null));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void hm() {
        super.hm();
        tw twVar = this.xdg;
        if (twVar != null) {
            twVar.pjf();
        }
        int iUms = ums();
        for (tw twVar2 : this.f20052sg) {
            if (twVar2.hie >= iUms) {
                twVar2.dx();
            }
        }
        kg.AbstractC0172kg abstractC0172kg = this.rlu;
        if (abstractC0172kg != null) {
            abstractC0172kg.gff();
        }
        zu zuVar = this.bh;
        if (zuVar != null) {
            zuVar.gff();
        }
        tw twVar3 = this.xdg;
        if (twVar3 != null && !twVar3.jz() && !this.kg.xir()) {
            com.bytedance.sdk.openadsdk.core.zu.kg().post(new kg.gff(this.kg));
        }
        this.xdg = null;
    }

    private void kg(tw twVar, tw twVar2, kg.rb rbVar) {
        jz jzVar;
        if (this.rlu == null) {
            if (twVar2 instanceof bh) {
                this.rlu = new kg.fxn(this.hm, this.kg, this.tw);
            } else {
                this.rlu = new kg.hm(this.hm, this.kg, this.tw);
            }
        }
        this.rlu.kg();
        int iKg = kg(twVar2);
        boolean z = twVar2 instanceof rb;
        if (z && !((rb) twVar2).fxn && !twVar2.xdg && (jzVar = twVar2.bh) != null && jzVar.gaz()) {
            this.rlu.hm();
        } else {
            this.rlu.fxn(iKg, twVar2.bh);
            boolean z2 = twVar2 instanceof rb;
            if (z2 && ((rb) twVar2).fxn) {
                hm(twVar);
            } else if (twVar2.bh.vak()) {
                boolean z3 = false;
                boolean z4 = (twVar2 instanceof fxn) && com.bytedance.sdk.openadsdk.core.model.dx.rb(twVar2.bh);
                if (z2 && (twVar2.xdg || com.bytedance.sdk.openadsdk.core.model.dx.bh(twVar2.bh))) {
                    z3 = true;
                }
                if (z4 || z3) {
                    this.rlu.fxn(twVar2);
                }
            } else if (twVar2.xdg) {
                this.rlu.fxn(twVar2.bh, twVar2.rmu);
            } else if (z2) {
                this.rlu.gff(twVar2.bh.us().hm());
            }
        }
        zu zuVar = this.bh;
        if (zuVar != null && twVar == null) {
            zuVar.fxn(iKg * 1000);
        }
        if (twVar2 instanceof fxn) {
            this.rmu++;
            fxn(0.0f);
            if (com.bytedance.sdk.openadsdk.core.model.dx.rb(twVar2.bh)) {
                this.mvp.setVisibility(8);
                return;
            } else {
                gff(twVar2);
                return;
            }
        }
        if (z) {
            if (((rb) twVar2).fxn) {
                this.mvp.setVisibility(8);
                return;
            }
            if (twVar2.xdg && ggo.gff(twVar2.bh)) {
                this.rmu++;
            }
            if (!twVar2.xdg && !com.bytedance.sdk.openadsdk.core.model.dx.bh(twVar2.bh)) {
                gff(twVar2);
            } else {
                this.mvp.setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(tw twVar, tw twVar2, kg.rb rbVar) {
        tw twVar3 = this.xdg;
        if ((twVar3 == null || twVar3 == twVar) && !com.bytedance.sdk.component.utils.kg.fxn(this.fxn)) {
            ums();
            if (twVar2 == null) {
                tw twVar4 = this.xdg;
                int i = twVar4 != null ? twVar4.hie + 1 : 0;
                if (i < this.f20052sg.size()) {
                    twVar2 = this.f20052sg.get(i);
                }
                if (twVar2 == null) {
                    this.hm.hm();
                    return;
                }
            }
            tw twVar5 = this.xdg;
            if (twVar5 != null) {
                if (twVar5 == twVar2) {
                    return;
                }
                twVar5.zu();
                this.xdg.hm();
                com.bytedance.sdk.openadsdk.component.reward.view.jq jqVarFxn = this.xdg.fxn();
                if (jqVarFxn != null) {
                    this.dgx.removeView(jqVarFxn);
                }
                this.xdg.dx();
                this.xdg.mvp = false;
                if (this.hm.kg()) {
                    tw twVar6 = this.xdg;
                    if (twVar6 instanceof fxn) {
                        int i2 = twVar6.hie + 1;
                        tw twVar7 = i2 < this.f20052sg.size() ? this.f20052sg.get(i2) : null;
                        if ((twVar7 instanceof rb) && twVar7 != twVar2) {
                            com.bytedance.sdk.openadsdk.component.reward.view.jq jqVarFxn2 = twVar7.fxn();
                            if (jqVarFxn2 != null && jqVarFxn2.getParent() != null && (jqVarFxn2.getParent() instanceof ViewGroup)) {
                                ((ViewGroup) jqVarFxn2.getParent()).removeView(jqVarFxn2);
                            }
                            twVar7.dx();
                        }
                    }
                }
            }
            if (com.bytedance.sdk.component.utils.kg.fxn(this.fxn)) {
                return;
            }
            twVar2.mvp = true;
            tw twVar8 = this.xdg;
            this.xdg = twVar2;
            kg(twVar8, twVar2, rbVar);
            twVar2.kg(this.fxn, rbVar);
            com.bytedance.sdk.openadsdk.component.reward.view.jq jqVarFxn3 = twVar2.fxn();
            if (jqVarFxn3 != null) {
                ViewParent parent = jqVarFxn3.getParent();
                if (parent != null) {
                    if (parent == this.dgx) {
                        jqVarFxn3.setVisibility(0);
                    } else if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(jqVarFxn3);
                    }
                }
                if (jqVarFxn3.getParent() == null) {
                    this.dgx.addView(jqVarFxn3, new ViewGroup.LayoutParams(-1, -1));
                }
            }
            for (int i3 = twVar8 != null ? twVar8.hie : 0; i3 < this.f20052sg.size(); i3++) {
                this.f20052sg.get(i3).fxn(twVar8, this.xdg, rbVar);
            }
            this.hm.kg(this.xdg);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int kg(com.bytedance.sdk.openadsdk.activity.tw r8) {
        /*
            r7 = this;
            int r8 = r8.hie
            r0 = 0
        L3:
            java.util.List<com.bytedance.sdk.openadsdk.activity.tw> r1 = r7.f20052sg
            int r1 = r1.size()
            if (r8 >= r1) goto L9b
            java.util.List<com.bytedance.sdk.openadsdk.activity.tw> r1 = r7.f20052sg
            java.lang.Object r1 = r1.get(r8)
            com.bytedance.sdk.openadsdk.activity.tw r1 = (com.bytedance.sdk.openadsdk.activity.tw) r1
            boolean r2 = r1 instanceof com.bytedance.sdk.openadsdk.activity.rb
            if (r2 == 0) goto L1e
            r2 = r1
            com.bytedance.sdk.openadsdk.activity.rb r2 = (com.bytedance.sdk.openadsdk.activity.rb) r2
            boolean r2 = r2.fxn
            if (r2 != 0) goto L9b
        L1e:
            boolean r2 = r1.xdg
            com.bytedance.sdk.openadsdk.core.model.jz r3 = r1.bh
            boolean r3 = com.bytedance.sdk.openadsdk.core.model.dx.bh(r3)
            com.bytedance.sdk.openadsdk.core.model.jz r4 = r1.bh
            boolean r4 = com.bytedance.sdk.openadsdk.core.model.dx.rb(r4)
            com.bytedance.sdk.openadsdk.core.model.jz r5 = r1.bh
            com.bytedance.sdk.openadsdk.core.model.bx r5 = r5.fxn()
            if (r5 == 0) goto L39
            int r5 = r5.gff()
            goto L3b
        L39:
            r5 = 10
        L3b:
            boolean r6 = r1 instanceof com.bytedance.sdk.openadsdk.activity.fxn
            if (r6 == 0) goto L59
            if (r4 == 0) goto L43
        L41:
            int r0 = r0 + r5
            goto L97
        L43:
            com.bytedance.sdk.openadsdk.core.model.jz r1 = r1.bh
            com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg r1 = r1.zc()
            if (r1 == 0) goto L53
            double r2 = (double) r0
            double r0 = r1.bh()
            double r2 = r2 + r0
            int r0 = (int) r2
            goto L97
        L53:
            long r0 = (long) r0
            r2 = 10
            long r0 = r0 + r2
            int r0 = (int) r0
            goto L97
        L59:
            boolean r4 = r1 instanceof com.bytedance.sdk.openadsdk.activity.rb
            if (r4 == 0) goto L97
            if (r3 == 0) goto L60
            goto L41
        L60:
            if (r2 == 0) goto L7a
            com.bytedance.sdk.openadsdk.core.model.jz r2 = r1.bh
            boolean r2 = r2.vak()
            if (r2 == 0) goto L6b
            goto L41
        L6b:
            com.bytedance.sdk.openadsdk.core.model.jz r2 = r1.bh
            int r2 = com.bytedance.sdk.openadsdk.core.model.ggo.dx(r2)
            com.bytedance.sdk.openadsdk.core.model.jz r1 = r1.bh
            int r1 = com.bytedance.sdk.openadsdk.core.model.ggo.bx(r1)
            int r2 = r2 + r1
            int r0 = r0 + r2
            goto L97
        L7a:
            com.bytedance.sdk.openadsdk.activity.kg r2 = r7.hm
            boolean r2 = r2.kg()
            if (r2 == 0) goto L97
            com.bytedance.sdk.openadsdk.core.model.jz r2 = r1.bh
            if (r2 == 0) goto L97
            boolean r2 = r2.gaz()
            if (r2 != 0) goto L97
            com.bytedance.sdk.openadsdk.core.model.jz r1 = r1.bh
            com.bytedance.sdk.openadsdk.core.model.ke r1 = r1.us()
            int r1 = r1.hm()
            int r0 = r0 + r1
        L97:
            int r8 = r8 + 1
            goto L3
        L9b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.jq.kg(com.bytedance.sdk.openadsdk.activity.tw):int");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(int i, int i2) {
        super.fxn(i, i2);
        if (i >= 0) {
            if (TextUtils.isEmpty(this.gff)) {
                this.mvp.setText(this.fxn.getString(com.bytedance.sdk.component.utils.jz.kg(rmu.fxn(), "tt_multiple_playable_wait_tips"), Integer.valueOf(i)));
            } else {
                this.mvp.setText(String.format(this.gff, Integer.valueOf(i)));
            }
            this.mvp.setVisibility(0);
            return;
        }
        this.mvp.setVisibility(8);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void kg() {
        super.kg();
        tw twVar = this.xdg;
        if (twVar != null) {
            twVar.gff();
        }
        kg.AbstractC0172kg abstractC0172kg = this.rlu;
        if (abstractC0172kg != null) {
            abstractC0172kg.kg(-1);
        }
        zu zuVar = this.bh;
        if (zuVar != null) {
            zuVar.fxn();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(float f) {
        dgx dgxVar = this.jq;
        if (dgxVar == null) {
            return;
        }
        dgxVar.setProgress(f);
        if (f == 0.0f && this.jq.getVisibility() == 0) {
            this.jq.setVisibility(4);
        } else {
            if (f <= 0.0f || this.jq.getVisibility() == 0) {
                return;
            }
            this.jq.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void kg(tw twVar, int i) {
        kg.AbstractC0172kg abstractC0172kg = this.rlu;
        if (abstractC0172kg == null) {
            return;
        }
        if (i == 2) {
            abstractC0172kg.fxn(i);
            zu zuVar = this.bh;
            if (zuVar != null) {
                zuVar.kg();
                return;
            }
            return;
        }
        if (i == 1) {
            abstractC0172kg.kg(i);
            zu zuVar2 = this.bh;
            if (zuVar2 != null) {
                zuVar2.fxn();
                return;
            }
            return;
        }
        if (i == 3 || i == 4) {
            try {
                this.xdg.ke().bx.ax();
            } catch (Throwable th) {
                dx.gff("SeqSwitchLayoutManager", th);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(int i) {
        kg.AbstractC0172kg abstractC0172kg = this.rlu;
        if (abstractC0172kg != null) {
            if (i == 2) {
                abstractC0172kg.fxn(2);
            } else if (i == 1) {
                abstractC0172kg.kg(1);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(tw twVar, kg.rb rbVar) {
        tw twVar2 = this.xdg;
        if (twVar2 == null || twVar2 == twVar) {
            if (twVar2 != null && (twVar2 instanceof fxn)) {
                long jRlu = (twVar2.ke() == null || this.xdg.ke().bx == null) ? 0L : this.xdg.ke().bx.rlu();
                int i = this.xdg.dgx + 1;
                long jCurrentTimeMillis = System.currentTimeMillis();
                tw twVar3 = this.xdg;
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jCurrentTimeMillis, twVar3.bh, twVar3.b_(), "dislike_skip", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.jq.2
                    final /* synthetic */ long fxn;
                    final /* synthetic */ int kg;

                    public AnonymousClass2(long jRlu2, int i2) {
                        j = jRlu2;
                        i = i2;
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject fxn() {
                        return com.bytedance.sdk.openadsdk.hm.gff.fxn(i);
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject kg() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("duration", j);
                        } catch (Throwable unused) {
                        }
                        return jSONObject;
                    }
                });
            }
            tw twVarZu = zu();
            if (twVarZu == null) {
                twVarZu = ckl();
            }
            fxn(this.xdg, twVarZu, rbVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(tw twVar, boolean z, boolean z2, boolean z3, int i) {
        rb rbVarCkl;
        tw twVar2 = this.xdg;
        if ((twVar2 == null || twVar2 == twVar) && (rbVarCkl = ckl()) != null) {
            kg.rb rbVar = new kg.rb(i, twVar != null ? twVar.ke() : null);
            rbVar.fxn.putBoolean("isSkip", z);
            rbVar.fxn.putBoolean("force", z2);
            rbVar.fxn.putBoolean("isFromLandingPage", z3);
            fxn(this.xdg, rbVarCkl, rbVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(fxn fxnVar, boolean z) {
        kg.AbstractC0172kg abstractC0172kg;
        super.fxn(fxnVar, z);
        if (fxnVar == null || fxnVar != this.xdg || (abstractC0172kg = this.rlu) == null) {
            return;
        }
        abstractC0172kg.kg(z);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(tw twVar) {
        kg.AbstractC0172kg abstractC0172kg;
        super.fxn(twVar);
        if (twVar == null) {
            return;
        }
        dx.fxn("SeqSwitchLayoutManager", "onPlayableLoadingDismiss [scene=]" + twVar + ",isActive=" + twVar.mvp);
        if (twVar.mvp && (abstractC0172kg = this.rlu) != null) {
            abstractC0172kg.bh();
        }
        tw twVarZu = zu();
        if (twVarZu instanceof fxn) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVarKe = twVarZu.ke();
            if (fxnVarKe == null || !com.bytedance.sdk.openadsdk.core.model.dx.rb(fxnVarKe.kg)) {
                ((fxn) twVarZu).iwp();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(tw twVar, boolean z) {
        kg.AbstractC0172kg abstractC0172kg;
        super.fxn(twVar, z);
        if (twVar == null) {
            return;
        }
        dx.fxn("SeqSwitchLayoutManager", "setIsHappenInteraction [scene=]" + twVar + ",isActive=" + twVar.mvp + ",isHappenInteraction=" + z);
        if (!twVar.mvp || (abstractC0172kg = this.rlu) == null) {
            return;
        }
        abstractC0172kg.fxn(z);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(View view) {
        super.fxn(view);
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.dgx.addView(view, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(View view, boolean z) {
        super.fxn(view, z);
        if (view.getParent() == null && this.dgx != null) {
            view.setVisibility(4);
            int childCount = this.dgx.getChildCount();
            if (z) {
                this.dgx.addView(view, 0);
            } else {
                this.dgx.addView(view, childCount - 1);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public boolean fxn(tw twVar, int i) {
        return i == this.f20052sg.size() - 1 && this.f20052sg.get(i) != null && (this.f20052sg.get(i) instanceof rb);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(boolean z) {
        super.fxn(z);
        tw twVar = this.xdg;
        if (twVar != null) {
            twVar.gff(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(Activity activity) {
        super.fxn(activity);
        tw twVar = this.xdg;
        if (twVar != null) {
            twVar.fxn(activity);
        }
    }
}
