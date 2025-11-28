package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.activity.kg;
import com.bytedance.sdk.openadsdk.component.reward.view.hie;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.kg;
import com.bytedance.sdk.openadsdk.utils.qhf;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rb extends tw implements mve.fxn {
    private static String dx;
    private static String hm;
    private static String iwp;
    private static String rb;
    private static String ums;
    private int ax;
    private int bx;
    private boolean ci;
    public boolean fxn;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.kg.kg gff;
    private JSONObject ggo;
    private Bundle jz;
    private boolean ke;
    protected final mve kg;
    private boolean mve;
    private boolean rz;
    private kg.rb uhw;
    private long zn;

    /* renamed from: com.bytedance.sdk.openadsdk.activity.rb$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ View fxn;

        public AnonymousClass1(View view) {
            view = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (rb.this.jq.ils.dx()) {
                boolean zRlu = rb.this.jq.ij.rlu();
                rb.this.jq.ils.bh(zRlu);
                rb.this.jq.qhf.bh(8);
                View view2 = view;
                if (view2 instanceof com.bytedance.sdk.openadsdk.core.bh.hm) {
                    ((com.bytedance.sdk.openadsdk.core.bh.hm) view2).setImageResource(jz.hm(rb.this.jq.kee, "tt_close_btn"));
                }
                rb.this.jq.ps.sendEmptyMessageDelayed(600, 5000L);
                if (!com.bytedance.sdk.openadsdk.core.model.jz.gff(rb.this.jq.kg)) {
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.jz.gff(rb.this.jq.kg) && zRlu) {
                    return;
                }
            }
            rb.this.jq.ils.ums();
            rb.this.jq.ij.dgx();
            rb.this.jq.ggo.bh();
            if (ggo.hm(rb.this.jq.kg) && rb.this.fxn(true, true, (Runnable) null)) {
                return;
            }
            rb.this.np();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.rb$3 */
    public class AnonymousClass3 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        public AnonymousClass3() {
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() {
            if (rb.this.ggo != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("scene_type", rb.this.jq.fxn);
                    return jSONObject;
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", rb.this.zn);
                jSONObject.put("percent", rb.this.ax);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.rb$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            rb.this.rz();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.rb$5 */
    public class AnonymousClass5 implements kg.InterfaceC0209kg {
        final /* synthetic */ boolean fxn;
        final /* synthetic */ Runnable gff;
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.widget.kg kg;

        public AnonymousClass5(boolean z, com.bytedance.sdk.openadsdk.core.widget.kg kgVar, Runnable runnable) {
            z = z;
            kgVar = kgVar;
            runnable = runnable;
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.kg.InterfaceC0209kg
        public void fxn() {
            if (z) {
                rb.this.jq.ke.kg(1000);
            }
            kgVar.dismiss();
            rb.this.jq.dx.set(false);
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.kg.InterfaceC0209kg
        public void kg() {
            kgVar.dismiss();
            rb.this.f20056sg.jq().putBoolean("user_has_give_up_reward", true);
            rb.this.jq.dx.set(false);
            rb.this.jq.ke.gff(Integer.MAX_VALUE);
            Runnable runnable = runnable;
            if (runnable != null) {
                runnable.run();
            } else if (!z) {
                rb.this.ggo();
            } else {
                rb.this.jq.ggo.bh();
                rb.this.np();
            }
        }
    }

    public rb(kg kgVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i, int i2, boolean z, boolean z2, boolean z3) {
        super(kgVar, jzVar, i, i2, z2);
        this.kg = new mve(Looper.getMainLooper(), this);
        boolean z4 = false;
        this.bx = 0;
        this.rz = true;
        this.xdg = z;
        this.rlu = kgVar.kg();
        this.ci = z && ggo.gff(jzVar);
        this.fxn = z3;
        if (this.xdg && ggo.gff(jzVar)) {
            z4 = true;
        }
        this.ci = z4;
        fxn(jzVar, this.jz);
    }

    private boolean ci() {
        if (this.jq.hie.get() && this.jq.f20087sg) {
            return false;
        }
        if (this.bh.bh()) {
            return this.jq.hie.get();
        }
        return true;
    }

    private void gaw() {
        try {
            iwp();
        } catch (Throwable unused) {
            np();
        }
        uhw();
        if (!dx.bh(this.bh) || this.fxn) {
            return;
        }
        qn();
    }

    public boolean ggo() {
        if ((!this.rlu && !this.xdg) || zk()) {
            return false;
        }
        try {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), this.bh, this.jq.rb, "skip", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.rb.3
                public AnonymousClass3() {
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject fxn() {
                    if (rb.this.ggo != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("scene_type", rb.this.jq.fxn);
                            return jSONObject;
                        } catch (Throwable unused) {
                        }
                    }
                    return null;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject kg() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("duration", rb.this.zn);
                        jSONObject.put("percent", rb.this.ax);
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        } catch (Throwable unused) {
        }
        this.f20056sg.fxn(this, true, false, false, 4);
        return true;
    }

    private void iwp() {
        if (this.mve) {
            return;
        }
        this.mve = true;
        if (!this.fxn) {
            this.jq.mcr = this.f20056sg.ud();
        }
        this.jq.wc.fxn(this.gff);
        this.gff.fxn(this, this.kg);
        this.gff.dgx();
    }

    public void rz() {
        kg.rb rbVar = new kg.rb(7, this.jq);
        rbVar.hm = this.jq.pjf;
        this.f20056sg.kg(this, rbVar);
    }

    private void uhw() {
        if (this.ke) {
            return;
        }
        this.ke = true;
        if (com.bytedance.sdk.openadsdk.ums.fxn.fxn("ivrv_new_arch_endcard_view_add_at_first", 0) == 1) {
            if (this.rlu) {
                this.f20056sg.fxn(fxn(), zk());
            } else {
                this.f20056sg.fxn(fxn());
            }
        }
        this.gff.ke();
    }

    private void zn() {
        View viewHie = this.jq.qhf.hie();
        if (viewHie != null) {
            AnonymousClass1 anonymousClass1 = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.rb.1
                final /* synthetic */ View fxn;

                public AnonymousClass1(View viewHie2) {
                    view = viewHie2;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (rb.this.jq.ils.dx()) {
                        boolean zRlu = rb.this.jq.ij.rlu();
                        rb.this.jq.ils.bh(zRlu);
                        rb.this.jq.qhf.bh(8);
                        View view2 = view;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.bh.hm) {
                            ((com.bytedance.sdk.openadsdk.core.bh.hm) view2).setImageResource(jz.hm(rb.this.jq.kee, "tt_close_btn"));
                        }
                        rb.this.jq.ps.sendEmptyMessageDelayed(600, 5000L);
                        if (!com.bytedance.sdk.openadsdk.core.model.jz.gff(rb.this.jq.kg)) {
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.core.model.jz.gff(rb.this.jq.kg) && zRlu) {
                            return;
                        }
                    }
                    rb.this.jq.ils.ums();
                    rb.this.jq.ij.dgx();
                    rb.this.jq.ggo.bh();
                    if (ggo.hm(rb.this.jq.kg) && rb.this.fxn(true, true, (Runnable) null)) {
                        return;
                    }
                    rb.this.np();
                }
            };
            viewHie2.setOnClickListener(anonymousClass1);
            viewHie2.setTag(viewHie2.getId(), anonymousClass1);
        }
        this.jq.yws.fxn(new com.bytedance.sdk.openadsdk.component.reward.top.kg() { // from class: com.bytedance.sdk.openadsdk.activity.rb.2
            final /* synthetic */ View fxn;

            public AnonymousClass2(View viewHie2) {
                view = viewHie2;
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void fxn(View view) {
                rb rbVar = rb.this;
                if (rbVar.fxn(ggo.gff(rbVar.jq.kg), false, (Runnable) null) || rb.this.ggo()) {
                    return;
                }
                if (!ggo.rb(rb.this.jq.kg)) {
                    if (!dx.fxn(rb.this.jq.kg) || rb.this.jq.xdg.get()) {
                        rb.this.np();
                        return;
                    } else {
                        rb.this.np();
                        return;
                    }
                }
                if (ggo.tw(rb.this.jq.kg)) {
                    rb.this.jq.ke.tw();
                    return;
                }
                View view2 = view;
                if (view2 != null) {
                    view2.performClick();
                } else {
                    rb.this.np();
                }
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
                Log.e("TTAD.EndCardScene", "onPlayableChangeNext: click");
                rb rbVar = rb.this;
                rbVar.fxn(rbVar.jq);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void kg(View view) {
                rb.this.c_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void fxn(View view, String str) {
                rb.this.fxn(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public boolean a_() {
        return this.jq.hm;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public String b_() {
        return this.jq.rb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void bh() {
        com.bytedance.sdk.component.utils.dx.fxn("TTAD.EndCardScene", "onPlayableLoadingDismiss()---" + this.hie + ",scene = " + this);
        kg kgVar = this.f20056sg;
        if (kgVar != null) {
            kgVar.fxn(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public String bx() {
        return this.jq.np;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void c_() {
        this.jq.ci.fxn(this.gff);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public final void ckl() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public boolean d_() {
        return this.jq.pjf;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void dx() {
        super.dx();
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        if (kgVar == null) {
            return;
        }
        kgVar.ums();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public boolean fxn(long j, boolean z) {
        return false;
    }

    public void hie() {
        if (zk()) {
            return;
        }
        kg.rb rbVar = new kg.rb(8, this.jq);
        rbVar.hm = this.jq.pjf;
        kg kgVar = this.f20056sg;
        if (kgVar != null) {
            kgVar.fxn(this, rbVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void hm(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void ils() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void je() {
        kwc();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public boolean jz() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        return fxnVar != null && fxnVar.bx.ci();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public com.bytedance.sdk.openadsdk.component.reward.fxn.fxn ke() {
        return this.jq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void mvp() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public final void rlu() {
        super.rlu();
        if (this.jq == null || com.bytedance.sdk.component.utils.kg.fxn(deg())) {
            return;
        }
        this.jq.ils.ke();
        com.bytedance.sdk.openadsdk.utils.hm.fxn(deg(), this.jq.kg);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public final void rmu() {
        if (this.jq.zu.getAndSet(true)) {
            return;
        }
        this.jq.ggo.fxn();
    }

    public final void sg() {
        if (this.f20056sg == null) {
            return;
        }
        this.jq.swx.fxn(this.uhw.fxn.getBoolean("isSkip", false), this.uhw.fxn.getBoolean("force", false), this.uhw.fxn.getBoolean("isFromLandingPage", false), this.gff, this.uhw.kg);
    }

    public boolean ud() {
        return this.jq.ils.zn();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void ums() {
        super.ums();
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        if (kgVar != null) {
            kgVar.iwp();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public final View xdg() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public final void zu() {
        super.zu();
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        if (kgVar == null) {
            return;
        }
        kgVar.ud();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public final void gff() {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar;
        super.gff();
        if (this.jq == null || (kgVar = this.gff) == null) {
            return;
        }
        kgVar.rmu();
        this.jq.xtn = true;
        if (ci()) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
            fxnVar.yws.fxn(fxnVar.kg.ly());
        }
        this.jq.qhf.ckl();
        this.jq.ils.rmu();
        this.jq.ke.hm();
        if (this.gff.kg()) {
            this.jq.bx.fxn(this.gff);
            this.jq.bx.fxn(false, this, this.bx != 0);
        }
        this.bx++;
        hie hieVar = this.jq.mve;
        if (hieVar != null) {
            hieVar.sg();
        }
        this.jq.zn.fxn(this.kg);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void kg(boolean z) {
        if (!z || this.jq.bfa) {
            return;
        }
        kwc();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void hm() {
        super.hm();
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        if (kgVar == null) {
            return;
        }
        kgVar.dx();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public final void fxn(Activity activity, Bundle bundle) {
        this.jz = bundle;
        super.fxn(activity, bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public final com.bytedance.sdk.openadsdk.component.reward.view.jq fxn() {
        return this.jq.wc;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void fxn(Activity activity, kg.rb rbVar) {
        kg kgVar;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar;
        this.uhw = rbVar;
        Intent intent = activity.getIntent();
        this.ckl = intent.getStringExtra("media_extra");
        this.zu = intent.getStringExtra("user_id");
        try {
            if (ums == null) {
                ums = jz.fxn(this.jq.kee, "tt_reward_msg");
                hm = jz.fxn(this.jq.kee, "tt_msgPlayable");
                dx = jz.fxn(this.jq.kee, "tt_negtiveBtnBtnText");
                iwp = jz.fxn(this.jq.kee, "tt_postiveBtnText");
                rb = jz.fxn(this.jq.kee, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.gff("TTAD.EndCardScene", th.getMessage());
        }
        if (rbVar != null && (fxnVar = rbVar.gff) != null) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.jq;
            fxnVar2.qn = fxnVar.qn;
            fxnVar2.pjf = fxnVar.pjf;
            if ((this.rlu || this.xdg) && !zk()) {
                this.jq.mvp.set(fxnVar.mvp.get());
            }
            if (!this.ci) {
                this.jq.rlu.set(fxnVar.rlu.get());
                this.jq.zu.set(fxnVar.zu.get());
            }
            this.jq.bx.fxn(fxnVar.bx.rb());
            fxn(this.jq, fxnVar);
        }
        if (this.rlu || this.xdg) {
            try {
                iwp();
            } catch (Throwable unused) {
                np();
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.jq;
        if (fxnVar3 != null && (kgVar = this.f20056sg) != null) {
            fxnVar3.fa = kgVar.fxn;
        }
        uhw();
        zn();
        sg();
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.rb$2 */
    public class AnonymousClass2 implements com.bytedance.sdk.openadsdk.component.reward.top.kg {
        final /* synthetic */ View fxn;

        public AnonymousClass2(View viewHie2) {
            view = viewHie2;
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void fxn(View view) {
            rb rbVar = rb.this;
            if (rbVar.fxn(ggo.gff(rbVar.jq.kg), false, (Runnable) null) || rb.this.ggo()) {
                return;
            }
            if (!ggo.rb(rb.this.jq.kg)) {
                if (!dx.fxn(rb.this.jq.kg) || rb.this.jq.xdg.get()) {
                    rb.this.np();
                    return;
                } else {
                    rb.this.np();
                    return;
                }
            }
            if (ggo.tw(rb.this.jq.kg)) {
                rb.this.jq.ke.tw();
                return;
            }
            View view2 = view;
            if (view2 != null) {
                view2.performClick();
            } else {
                rb.this.np();
            }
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
            Log.e("TTAD.EndCardScene", "onPlayableChangeNext: click");
            rb rbVar = rb.this;
            rbVar.fxn(rbVar.jq);
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void kg(View view) {
            rb.this.c_();
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void fxn(View view, String str) {
            rb.this.fxn(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void gff(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.hie hieVar;
        long j = this.rz ? this.jq.qn : 0L;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar != null && (hieVar = fxnVar.ggo) != null) {
            hieVar.kg(z);
            this.jq.ggo.gff(z);
            if (z && j > 0) {
                this.jq.qn = j;
            }
        }
        if (z) {
            this.rz = false;
        }
    }

    private void fxn(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar, com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2) {
        if (!this.rlu || zk() || fxnVar == null || fxnVar2 == null) {
            return;
        }
        try {
            this.zn = fxnVar2.bx.rlu();
            if (this.bh.deg()) {
                this.zn = fxnVar2.gff();
            }
            this.ax = fxnVar2.bx.jz();
            this.ggo = qhf.fxn(this.bh, fxnVar2.bx.xdg(), fxnVar2.bx.rmu());
        } catch (Throwable unused) {
        }
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, Bundle bundle) {
        Activity activityDeg = deg();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = new com.bytedance.sdk.openadsdk.component.reward.fxn.fxn(activityDeg, this.kg, jzVar, this, 2);
        this.jq = fxnVar;
        fxnVar.ibh = this.xdg;
        boolean z = this.fxn;
        fxnVar.dpn = z;
        fxnVar.lz = fxnVar.bfa && !z;
        fxnVar.bfa = this.f20056sg.gff();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.jq;
        fxnVar2.bgy = this.rlu;
        fxnVar2.ig = this.f20056sg.fxn();
        if (!this.fxn) {
            this.jq.mcr = this.f20056sg.ud();
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.jq;
        fxnVar3.gs = this;
        fxnVar3.rz = this.f20056sg.rmu();
        com.bytedance.sdk.openadsdk.component.reward.fxn.kg.fxn(this.jq, activityDeg.getIntent(), bundle);
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVarFxn = com.bytedance.sdk.openadsdk.component.reward.kg.bh.fxn(this.jq);
        this.gff = kgVarFxn;
        this.jq.afz = kgVarFxn;
        Objects.toString(this.gff);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void fxn(String str) {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        if (kgVar != null && kgVar.hm() != null) {
            this.gff.hm().fxn(this.jq.pjf);
        }
        this.jq.pjf = !r0.pjf;
        StringBuilder sb = new StringBuilder("will set is Mute ");
        sb.append(this.jq.pjf);
        sb.append(" mLastVolume=");
        sb.append(this.jq.rz.fxn());
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        fxnVar.bx.fxn(fxnVar.pjf, str);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.jq;
        fxnVar2.ils.rb(fxnVar2.pjf);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.jq;
        fxnVar3.ke.kg(fxnVar3.pjf);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void fxn(Activity activity) {
        super.fxn(activity);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.jq;
        if (fxnVar == null) {
            return;
        }
        fxnVar.zn.fxn();
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public final void fxn(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.kg.kg kgVar = this.gff;
        if (kgVar == null) {
            return;
        }
        kgVar.fxn(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(String str, JSONObject jSONObject) {
        if (str == null || !"skipToNextAd".equals(str) || this.f20056sg == null || zk()) {
            return;
        }
        if (this.f20056sg.dx() == null && fxn(ggo.gff(this.jq.kg), false, (Runnable) new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.rb.4
            public AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                rb.this.rz();
            }
        })) {
            return;
        }
        rz();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.kg
    public void fxn(boolean z) {
        kg kgVar = this.f20056sg;
        if (kgVar != null) {
            kgVar.fxn(this, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.tw
    public void fxn(tw twVar, tw twVar2, kg.rb rbVar) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar;
        super.fxn(twVar, twVar2, rbVar);
        com.bytedance.sdk.component.utils.dx.fxn("TTAD.EndCardScene", "【onActiveSceneChanged】" + this.hie + ",scene = " + this + ",newScene = " + twVar2 + ",oldScene = " + twVar + ",isPlayable = " + this.xdg);
        boolean z = this.hie == twVar2.hie + 1;
        if (twVar != null && (fxnVar = this.jq) != null) {
            fxnVar.pjf = rbVar.hm;
        }
        if (z) {
            com.bytedance.sdk.component.utils.dx.fxn("TTAD.EndCardScene", "preload index =" + this.hie + ",new index =" + twVar2.hie + ",isPlayableProxy = " + this.xdg);
            gaw();
        }
        if (twVar == null && this.fxn) {
            com.bytedance.sdk.component.utils.dx.fxn("TTAD.EndCardScene", "preload agg-endcard =" + this.hie + ",new index =" + twVar2.hie + ",isPlayableProxy = " + this.xdg);
            gaw();
        }
    }

    public boolean fxn(boolean z, boolean z2, Runnable runnable) {
        if (!this.jq.hm || this.f20056sg.jq().getBoolean("reward_verify", false) || this.f20056sg.rlu()) {
            return false;
        }
        if (!z2 && this.f20056sg.jq().getBoolean("user_has_give_up_reward", false)) {
            return false;
        }
        if (!rmu.hm().sg(String.valueOf(this.jq.bh))) {
            if (!z2) {
                return false;
            }
            if (runnable == null && z) {
                np();
                return true;
            }
        }
        this.jq.dx.set(true);
        if (z) {
            this.jq.ke.rb();
        }
        com.bytedance.sdk.openadsdk.core.widget.kg kgVar = new com.bytedance.sdk.openadsdk.core.widget.kg(this.jq.zk);
        this.gff.rlu = kgVar;
        if (z) {
            kgVar.fxn(hm).kg(rb).gff(dx);
        } else {
            kgVar.fxn(ums).kg(iwp).gff(dx);
        }
        this.gff.rlu.fxn(new kg.InterfaceC0209kg() { // from class: com.bytedance.sdk.openadsdk.activity.rb.5
            final /* synthetic */ boolean fxn;
            final /* synthetic */ Runnable gff;
            final /* synthetic */ com.bytedance.sdk.openadsdk.core.widget.kg kg;

            public AnonymousClass5(boolean z3, com.bytedance.sdk.openadsdk.core.widget.kg kgVar2, Runnable runnable2) {
                z = z3;
                kgVar = kgVar2;
                runnable = runnable2;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kg.InterfaceC0209kg
            public void fxn() {
                if (z) {
                    rb.this.jq.ke.kg(1000);
                }
                kgVar.dismiss();
                rb.this.jq.dx.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kg.InterfaceC0209kg
            public void kg() {
                kgVar.dismiss();
                rb.this.f20056sg.jq().putBoolean("user_has_give_up_reward", true);
                rb.this.jq.dx.set(false);
                rb.this.jq.ke.gff(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                } else if (!z) {
                    rb.this.ggo();
                } else {
                    rb.this.jq.ggo.bh();
                    rb.this.np();
                }
            }
        }).show();
        return true;
    }
}
