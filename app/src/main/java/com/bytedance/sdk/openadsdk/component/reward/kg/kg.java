package com.bytedance.sdk.openadsdk.component.reward.kg;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.rlu;
import com.bytedance.sdk.openadsdk.component.reward.fxn.ckl;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.hie;
import com.bytedance.sdk.openadsdk.component.reward.view.jq;
import com.bytedance.sdk.openadsdk.component.reward.view.mvp;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.je;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.dgx;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;
import com.bytedance.sdk.openadsdk.utils.zu;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public abstract class kg extends com.bytedance.sdk.openadsdk.component.reward.kg.fxn {
    private com.bytedance.sdk.openadsdk.mvp.bh ckl;
    protected String dgx;
    protected com.bytedance.sdk.openadsdk.core.gff.rb mvp;
    public com.bytedance.sdk.openadsdk.core.widget.kg rlu;
    public LinearLayout zu;

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.kg.kg$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            kg.this.fxn.qhf.hie().performClick();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.kg.kg$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (kg.this.fxn.rz.fxn() > 0) {
                kg.this.fxn.rz.fxn(false);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.kg.kg$3 */
    public static class AnonymousClass3 implements View.OnLayoutChangeListener {
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.bh.hm kg;

        public AnonymousClass3(com.bytedance.sdk.openadsdk.core.bh.hm hmVar) {
            hmVar = hmVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int height = view.getHeight();
            if (height <= 0) {
                return;
            }
            View viewFindViewById = fxnVar.wc.findViewById(520093757);
            if (viewFindViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).bottomMargin = height;
                }
            }
            View viewFindViewById2 = fxnVar.wc.findViewById(xdg.wh);
            if (viewFindViewById2 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
                if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = height;
                }
            }
            View viewFindViewById3 = fxnVar.wc.findViewById(xdg.tyi);
            if (viewFindViewById3 != null) {
                ViewGroup.LayoutParams layoutParams3 = viewFindViewById3.getLayoutParams();
                if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams3).bottomMargin = height;
                }
            }
            com.bytedance.sdk.openadsdk.core.bh.hm hmVar = hmVar;
            if (hmVar != null) {
                ViewGroup.LayoutParams layoutParams4 = hmVar.getLayoutParams();
                if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = height;
                    hmVar.setLayoutParams(layoutParams4);
                }
            }
        }
    }

    public interface fxn {
        void fxn(boolean z);
    }

    public kg(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        super(fxnVar);
    }

    public abstract boolean bh();

    public void bx() {
        this.mvp = this.fxn.ggo.gff();
    }

    public void ckl() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        if (!fxnVar.f20087sg && fxnVar.hm()) {
            this.fxn.yws.rb();
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.fxn;
            if (fxnVar2.bfa && (fxnVar2.gs instanceof com.bytedance.sdk.openadsdk.activity.fxn)) {
                return;
            }
            fxnVar2.qhf.bh(0);
        }
    }

    public void dgx() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        fxnVar.zn.fxn(fxnVar.hm);
        this.fxn.qhf.kg();
        this.fxn.swx.fxn();
        if (!this.fxn.kg.ew()) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.fxn;
            if (fxnVar2.f20087sg && TextUtils.isEmpty(jz.fxn(fxnVar2.kee, this.kg))) {
                mvp();
            }
            this.fxn.ils.fxn();
            this.fxn.ij.fxn();
        }
        this.fxn.ke.bh();
        this.fxn.yws.fxn();
        if (ggo.bh(this.fxn.kg)) {
            this.fxn.qhf.hm();
            wc.fxn((View) this.fxn.ils.tw(), 4);
        }
        if (dx.hm(this.fxn.kg) || dx.kg(this.fxn.kg) || dx.sg(this.fxn.kg)) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.fxn;
        fxnVar3.qhf.fxn(wc.kg(fxnVar3.kee, fxnVar3.ln), wc.kg(this.fxn.kee, r2.kwn));
        this.fxn.uhw.fxn();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar4 = this.fxn;
        if (fxnVar4.vts) {
            fxnVar4.qhf.fxn(0);
        }
    }

    public void dx() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        if (fxnVar == null) {
            return;
        }
        mvp mvpVar = fxnVar.qhf;
        if (mvpVar != null) {
            mvpVar.xdg();
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.fxn;
        boolean z = fxnVar2.pjf;
        fxnVar2.rz.fxn();
        DeviceUtils.sg();
        this.fxn.ils.ckl();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.fxn;
        if (fxnVar3.pjf) {
            fxnVar3.zk.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.kg.kg.2
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (kg.this.fxn.rz.fxn() > 0) {
                        kg.this.fxn.rz.fxn(false);
                    }
                }
            });
        }
    }

    public abstract void fxn(FrameLayout frameLayout);

    @Override // com.bytedance.sdk.openadsdk.component.reward.kg.fxn
    public void fxn(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar, mve mveVar) {
        super.fxn(kgVar, mveVar);
        if (this.fxn.kg.bh()) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
            if (fxnVar.rns) {
                fxnVar.ils.fxn(false);
            }
        }
    }

    public View hie() {
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar;
        if (this.kg.fa() != 5) {
            sgVar = new com.bytedance.sdk.openadsdk.core.bh.sg(this.fxn.zk);
            sgVar.setId(xdg.au);
        } else {
            sgVar = null;
        }
        Objects.toString(sgVar);
        return sgVar;
    }

    public fxn hm() {
        return null;
    }

    public void iwp() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.tw twVar;
        com.bytedance.sdk.openadsdk.component.reward.fxn.mvp mvpVar;
        if (!this.fxn.ke.hie() && rmu.hm().dx(String.valueOf(this.fxn.bh)) == 1) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
            int iMy = fxnVar.hm ? ggo.gff(fxnVar.kg) ? this.fxn.kg.my() : this.fxn.kg.rqh() : ggo.gff(fxnVar.kg) ? this.fxn.kg.my() : this.fxn.kg.gjo();
            mvp mvpVar2 = this.fxn.qhf;
            if (mvpVar2 != null && mvpVar2.jq()) {
                mvp mvpVar3 = this.fxn.qhf;
                if (mvpVar3 != null) {
                    mvpVar3.hie().performClick();
                    return;
                }
                return;
            }
            if ((!this.fxn.hie.get() || ggo.gff(this.fxn.kg)) && iMy != -1) {
                ckl cklVar = this.fxn.bx;
                if (((cklVar == null || cklVar.rlu() < iMy * 1000) && ((twVar = this.fxn.ke) == null || !twVar.fxn(iMy))) || (mvpVar = this.fxn.yws) == null) {
                    return;
                }
                mvpVar.hm();
            }
        }
    }

    public void je() {
        int i;
        if (this.fxn.hie.get()) {
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
            if (!fxnVar.f20087sg && fxnVar.ums.getAndSet(false) && ((i = this.fxn.tw) >= 0 || i == -1)) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.fxn;
                messageObtain.arg1 = fxnVar2.tw;
                fxnVar2.ps.sendMessage(messageObtain);
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.fxn;
        if (fxnVar3.jq <= 0 || !fxnVar3.iwp.getAndSet(false)) {
            return;
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 900;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar4 = this.fxn;
        messageObtain2.arg1 = fxnVar4.jq;
        fxnVar4.ps.sendMessage(messageObtain2);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View jq() {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.kg.kg.jq():android.view.View");
    }

    public void jz() {
        this.fxn.yws.gff();
        this.fxn.yws.rb(true);
    }

    public void ke() {
        gff();
        if (!this.fxn.kg.ew() && zn()) {
            mve();
        }
        if (zn()) {
            this.fxn.swx.kg();
        }
        if (dx.hm(this.fxn.kg) || dx.sg(this.fxn.kg)) {
            this.hie.sendEmptyMessageDelayed(500, 100L);
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        fxnVar.qhf.fxn(fxnVar.fe == 100.0f);
        bx();
        sg();
    }

    public void kg(boolean z) {
        hie hieVar = this.fxn.mve;
        if (hieVar != null && !z) {
            hieVar.bh();
        }
        mvp mvpVar = this.fxn.qhf;
        if (mvpVar != null) {
            mvpVar.zu();
        }
        this.fxn.bx.rz();
        if (!rb()) {
            this.fxn.hie.get();
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.xdg xdgVar = this.fxn.ils;
        if (xdgVar != null) {
            xdgVar.dgx();
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.tw twVar = this.fxn.ke;
        if (twVar != null) {
            twVar.hm(com.bytedance.sdk.openadsdk.component.reward.fxn.tw.fxn);
        }
        mvp mvpVar2 = this.fxn.qhf;
        if (mvpVar2 != null) {
            mvpVar2.mvp();
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.rb rbVar = this.fxn.swx;
        if (rbVar != null) {
            rbVar.gff();
        }
        zu zuVar = this.fxn.ncz;
        if (zuVar != null) {
            zuVar.gff();
        }
    }

    public final void mve() {
        if (this.fxn.zk.isFinishing()) {
            return;
        }
        this.fxn.ils.hie();
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        String str = fxnVar.hm ? "reward_endcard" : "fullscreen_endcard";
        fxnVar.ils.fxn(this.ckl, str, fxnVar.ei);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.fxn;
        if (fxnVar2.ibh) {
            fxnVar2.ke.fxn(fxnVar2.pjf);
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar3 = this.fxn;
        fxnVar3.ils.fxn(str, fxnVar3.ei);
        this.fxn.ils.rb();
    }

    public void mvp() {
        LinearLayout linearLayout = (LinearLayout) this.fxn.wc.findViewById(xdg.rlu);
        this.zu = linearLayout;
        wc.fxn((View) linearLayout, 8);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        fxnVar.gaw = new rlu(fxnVar.zk, fxnVar.kg, "landingpage_endcard");
        this.fxn.gaw.gff().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.kg.kg.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                kg.this.fxn.qhf.hie().performClick();
            }
        });
        this.zu.addView(this.fxn.gaw.rb(), new LinearLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.fxn;
        fxnVar2.ils.fxn(fxnVar2.gaw);
    }

    public abstract boolean rb();

    public void rlu() {
    }

    public void rmu() {
        if (this.fxn.gs != null || ((!ggo.kg(this.kg) && !ggo.gff(this.kg)) || (ggo.tw(this.kg) && this.fxn.ils.ggo() && !this.fxn.ils.rz()))) {
            je();
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        if (fxnVar == null) {
            return;
        }
        zu zuVar = fxnVar.ncz;
        if (zuVar != null) {
            zuVar.fxn();
        }
        this.fxn.fxn();
    }

    public abstract void sg();

    public RFEndCardBackUpLayout tw() {
        return new RFEndCardBackUpLayout(this.fxn.kee);
    }

    public void ud() {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.fxn;
        if (fxnVar == null) {
            return;
        }
        fxnVar.xtn = false;
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.fxn;
        boolean z = fxnVar2.xtn;
        boolean z2 = fxnVar2.pjf;
        if (!fxnVar2.dgx.get()) {
            this.fxn.bx.ckl();
        }
        xdg();
        this.fxn.ils.xdg();
        this.fxn.ke.sg();
        this.fxn.iwp.set(true);
        if (this.fxn.hie.get()) {
            this.fxn.ums.set(true);
        }
        zu zuVar = this.fxn.ncz;
        if (zuVar != null) {
            zuVar.kg();
        }
        this.fxn.kg();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void uhw() {
        /*
            r4 = this;
            boolean r0 = r4.bh()
            if (r0 != 0) goto L16
            boolean r0 = r4 instanceof com.bytedance.sdk.openadsdk.component.reward.kg.sg
            if (r0 != 0) goto Le
            boolean r0 = r4 instanceof com.bytedance.sdk.openadsdk.component.reward.kg.tw
            if (r0 == 0) goto L16
        Le:
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r4.fxn
            com.bytedance.sdk.openadsdk.component.reward.fxn.hie r0 = r0.ggo
            r0.kg()
            return
        L16:
            com.bytedance.sdk.openadsdk.core.rlu.hm.kg r0 = r4.jq
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r1 = r4.rb
            long r1 = r1.zu()
            r3 = 0
            boolean r0 = r0.fxn(r1, r3)
            if (r0 != 0) goto L4f
            com.bytedance.sdk.component.utils.mve r0 = r4.hie
            r1 = 300(0x12c, float:4.2E-43)
            r0.removeMessages(r1)
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r4.fxn
            boolean r1 = r0.bfa
            if (r1 == 0) goto L3e
            com.bytedance.sdk.openadsdk.activity.tw r0 = r0.gs
            boolean r1 = r0 instanceof com.bytedance.sdk.openadsdk.activity.fxn
            if (r1 == 0) goto L3e
            com.bytedance.sdk.openadsdk.activity.fxn r0 = (com.bytedance.sdk.openadsdk.activity.fxn) r0
            r0.uhw()
            goto L4f
        L3e:
            int r0 = com.bytedance.sdk.openadsdk.hm.kg.C0218kg.fxn
            r4.fxn(r0)
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r0 = r4.rb
            boolean r1 = r0.ij()
            r1 = r1 ^ 1
            r2 = 4
            r0.fxn(r1, r2)
        L4f:
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r4.fxn
            if (r0 == 0) goto L6e
            com.bytedance.sdk.openadsdk.core.model.jz r1 = r0.kg
            if (r1 == 0) goto L6e
            com.bytedance.sdk.openadsdk.utils.zu r0 = r0.ncz
            if (r0 == 0) goto L6e
            boolean r0 = r1.obr()
            if (r0 == 0) goto L6e
            com.bytedance.sdk.openadsdk.component.reward.fxn.fxn r0 = r4.fxn
            com.bytedance.sdk.openadsdk.utils.zu r1 = r0.ncz
            com.bytedance.sdk.openadsdk.component.reward.fxn.ckl r0 = r0.bx
            long r2 = r0.ke()
            r1.fxn(r2)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.kg.kg.uhw():void");
    }

    public void ums() {
        kg(false);
    }

    public void xdg() {
        this.hie.removeMessages(300);
    }

    public boolean zn() {
        return true;
    }

    public void zu() {
        com.bytedance.sdk.openadsdk.core.widget.kg kgVar = this.rlu;
        if (kgVar == null || !kgVar.isShowing()) {
            return;
        }
        this.rlu.dismiss();
    }

    public void fxn(jq jqVar) {
        fxn(jqVar, this.fxn);
    }

    public void fxn(boolean z, boolean z2, boolean z3, int i) {
        this.fxn.swx.fxn(z, z2, z3, this, i);
    }

    public void fxn(int i) {
        this.rb.ud();
        fxn(false, true, false, i);
        if (this.fxn.hm) {
            this.jq.kg(10000);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:218:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(android.os.Message r13) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.kg.kg.fxn(android.os.Message):void");
    }

    private void fxn(long j, long j2) {
        long j3 = j2 - j;
        Activity activity = this.fxn.zk;
        if (activity instanceof TTRewardVideoActivity) {
            ((TTRewardVideoActivity) activity).gff(j3, j2);
        }
    }

    public static void fxn(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar;
        Context context = frameLayout.getContext();
        if (fxnVar.rns) {
            com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
            gffVar.setId(xdg.hie);
            frameLayout.addView(gffVar, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayoutFxn = fxn(context);
            String strFxn = "";
            if (jz.rb(fxnVar.kg)) {
                com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVarZc = fxnVar.kg.zc();
                if (kgVarZc != null) {
                    strFxn = kgVarZc.hie();
                }
            } else {
                List<je> listMq = fxnVar.kg.mq();
                if (listMq != null && !listMq.isEmpty()) {
                    strFxn = listMq.get(0).fxn();
                }
            }
            if (TextUtils.isEmpty(strFxn)) {
                hmVar = null;
            } else {
                hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
                int i = xdg.jv;
                hmVar.setId(i);
                hmVar.setTag(i, strFxn);
                hmVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
                frameLayoutFxn.addView(hmVar);
            }
            gffVar.addView(frameLayoutFxn);
            gffVar.addView(new dgx(context), new FrameLayout.LayoutParams(-1, -1));
            View rbVar = new com.bytedance.sdk.openadsdk.component.reward.view.rb(context);
            rbVar.setId(xdg.mvp);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            frameLayout.addView(rbVar, layoutParams);
            rbVar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.kg.kg.3
                final /* synthetic */ com.bytedance.sdk.openadsdk.core.bh.hm kg;

                public AnonymousClass3(com.bytedance.sdk.openadsdk.core.bh.hm hmVar2) {
                    hmVar = hmVar2;
                }

                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i22, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int height = view.getHeight();
                    if (height <= 0) {
                        return;
                    }
                    View viewFindViewById = fxnVar.wc.findViewById(520093757);
                    if (viewFindViewById != null) {
                        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = height;
                        }
                    }
                    View viewFindViewById2 = fxnVar.wc.findViewById(xdg.wh);
                    if (viewFindViewById2 != null) {
                        ViewGroup.LayoutParams layoutParams22 = viewFindViewById2.getLayoutParams();
                        if (layoutParams22 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams22).bottomMargin = height;
                        }
                    }
                    View viewFindViewById3 = fxnVar.wc.findViewById(xdg.tyi);
                    if (viewFindViewById3 != null) {
                        ViewGroup.LayoutParams layoutParams3 = viewFindViewById3.getLayoutParams();
                        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams3).bottomMargin = height;
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.bh.hm hmVar2 = hmVar;
                    if (hmVar2 != null) {
                        ViewGroup.LayoutParams layoutParams4 = hmVar2.getLayoutParams();
                        if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = height;
                            hmVar.setLayoutParams(layoutParams4);
                        }
                    }
                }
            });
            com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
            rbVar2.setId(xdg.rlu);
            rbVar2.setOrientation(1);
            rbVar2.setVisibility(8);
            frameLayout.addView(rbVar2, new FrameLayout.LayoutParams(-1, -1));
        }
        if (fxnVar.deg) {
            View bhVar = new com.bytedance.sdk.component.jq.bh(context, true);
            bhVar.setId(xdg.zu);
            bhVar.setLayerType(2, null);
            bhVar.setVisibility(4);
            if (!fxnVar.dpn && dx.bh(fxnVar.kg)) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                layoutParams2.topMargin = wc.kg(fxnVar.kee, 58.0f);
                frameLayout.addView(bhVar, layoutParams2);
            } else {
                frameLayout.addView(bhVar, new FrameLayout.LayoutParams(-1, -1));
            }
            View frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(xdg.ckl);
            frameLayout2.setVisibility(4);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            if (ggo.kg(fxnVar.kg)) {
                View gffVar2 = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
                gffVar2.setId(xdg.jpi);
                gffVar2.setVisibility(4);
                frameLayout.addView(gffVar2, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    public static FrameLayout fxn(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        gffVar.setId(xdg.dgx);
        gffVar.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        gffVar.setLayoutParams(layoutParams);
        return gffVar;
    }
}
