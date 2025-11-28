package com.bytedance.sdk.openadsdk.core.jq;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.kg.hie;
import com.bytedance.sdk.component.adexpress.kg.rlu;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.bx.kg.rb;
import com.bytedance.sdk.openadsdk.core.gff.fxn;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.hm.sg;
import com.bytedance.sdk.openadsdk.core.ij;
import com.bytedance.sdk.openadsdk.core.ils;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.yws;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.thinkup.expressad.foundation.on.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class dx extends com.bytedance.sdk.openadsdk.core.bh.gff implements com.bytedance.sdk.component.adexpress.dynamic.hm, com.bytedance.sdk.component.adexpress.kg.ckl, com.bytedance.sdk.component.adexpress.kg.tw, fxn.InterfaceC0189fxn, ckl {
    private float afz;
    private float ax;
    private com.bytedance.sdk.openadsdk.core.hm.jq bfa;
    private tw bh;
    boolean bx;
    private com.bytedance.sdk.openadsdk.hm.hm.rb ci;
    protected boolean ckl;
    private final Runnable deg;
    protected AdSlot dgx;
    protected HashSet<String> dx;
    private gff ei;
    private com.bytedance.sdk.component.adexpress.kg.bh fe;
    private com.bytedance.sdk.component.adexpress.kg.xdg fqt;
    private hie.fxn fsb;
    private boolean fxn;
    private float gaw;
    private com.bytedance.sdk.openadsdk.gff.gff gff;
    private float ggo;
    private com.bytedance.sdk.component.adexpress.kg.jq hb;
    protected String hie;
    private TTDislikeDialogAbstract hm;
    private boolean ij;
    private com.bytedance.sdk.openadsdk.core.dgx.gff.kg ils;
    public boolean iwp;
    protected int je;
    protected final Context jq;
    int jz;
    long ke;
    private final ViewTreeObserver.OnScrollChangedListener kee;
    private int kg;
    private List<com.bytedance.sdk.component.adexpress.kg.hie> kwc;
    private com.bytedance.sdk.openadsdk.core.dgx.bh.hm kwn;
    private com.bytedance.sdk.openadsdk.core.dgx.kg.sg ln;
    protected com.bytedance.sdk.component.adexpress.kg.kg mve;
    protected com.bytedance.sdk.openadsdk.core.model.jz mvp;
    private long ncz;
    private final Runnable np;
    private ThemeStatusBroadcastReceiver pjf;
    private final Runnable ps;
    private boolean qhf;
    private final SparseArray<gff.fxn> qn;
    private PAGExpressAdWrapperListener rb;
    public FrameLayout rlu;
    boolean rmu;
    private float rns;
    private String rz;

    /* renamed from: sg */
    private jq f20121sg;
    private sg.fxn swx;
    private String tw;
    protected String ud;
    public com.bytedance.sdk.openadsdk.hm.sg uhw;
    protected ViewGroup ums;
    private int uws;
    private float vts;
    private iwp wc;
    protected com.bytedance.sdk.component.adexpress.kg.gff xdg;
    private bx xtn;
    private String yws;
    private final AtomicBoolean zk;
    public com.bytedance.sdk.component.adexpress.kg.hm<? extends View> zn;
    protected boolean zu;
    private com.bytedance.sdk.component.adexpress.kg.rlu zz;

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.dx$1 */
    public class AnonymousClass1 implements ViewTreeObserver.OnScrollChangedListener {
        public AnonymousClass1() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            dx dxVar = dx.this;
            if (dxVar.rmu && dxVar.jq()) {
                dx.this.ke();
                dx dxVar2 = dx.this;
                dxVar2.removeCallbacks(dxVar2.ps);
                dx dxVar3 = dx.this;
                dxVar3.postDelayed(dxVar3.ps, 500L);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.dx$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!ij.fxn(dx.this, 0, 5, false)) {
                dx.this.bh(8);
            } else {
                dx dxVar = dx.this;
                dxVar.bh(dxVar.getVisibility());
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.dx$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dx.this.bh(0);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.dx$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dx.this.bh(8);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.dx$5 */
    public class AnonymousClass5 implements com.bytedance.sdk.component.adexpress.kg.rb {
        final /* synthetic */ boolean fxn;

        public AnonymousClass5(boolean z) {
            z = z;
        }

        @Override // com.bytedance.sdk.component.adexpress.kg.rb
        public JSONObject fxn() {
            try {
                dx dxVar = dx.this;
                com.bytedance.sdk.openadsdk.core.model.jz jzVar = dxVar.mvp;
                if (jzVar == null) {
                    dxVar.rz = "material is null";
                    return null;
                }
                if (z) {
                    dxVar.wc = new iwp();
                    float f = dx.this.ggo;
                    float f2 = dx.this.ax;
                    dx dxVar2 = dx.this;
                    JSONObject jSONObjectFxn = com.bytedance.sdk.openadsdk.core.jq.fxn.kg.fxn(f, f2, dxVar2.ckl, dxVar2.mvp, dxVar2.hie, dxVar2.wc);
                    dx.this.rz = com.bytedance.sdk.openadsdk.core.jq.fxn.kg.fxn();
                    return jSONObjectFxn;
                }
                if (!com.bytedance.sdk.openadsdk.core.dgx.hm.fxn(jzVar)) {
                    float f3 = dx.this.ggo;
                    float f4 = dx.this.ax;
                    dx dxVar3 = dx.this;
                    JSONObject jSONObjectFxn2 = com.bytedance.sdk.openadsdk.core.jq.fxn.kg.fxn(f3, f4, dxVar3.ckl, dxVar3.mvp);
                    dx.this.gff(jSONObjectFxn2);
                    return jSONObjectFxn2;
                }
                dx.this.wc = new iwp();
                dx dxVar4 = dx.this;
                JSONObject jSONObjectFxn3 = com.bytedance.sdk.openadsdk.core.dgx.hm.fxn(dxVar4.mvp, dxVar4.wc);
                dx.this.rz = com.bytedance.sdk.openadsdk.core.dgx.hm.fxn();
                return jSONObjectFxn3;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.dx$6 */
    public class AnonymousClass6 implements Runnable {
        public AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dx.this.rb(1);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.dx$7 */
    public class AnonymousClass7 implements com.bytedance.sdk.openadsdk.core.dgx.gff.fxn {
        public AnonymousClass7() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.dgx.gff.fxn
        public void fxn(View view, int i, com.bytedance.sdk.component.adexpress.gff gffVar) {
            fxn(view, i, gffVar);
        }
    }

    public dx(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.jz jzVar, AdSlot adSlot, String str) {
        super(context);
        this.fxn = true;
        this.kg = 0;
        this.hie = "embeded_ad";
        this.tw = null;
        this.ckl = false;
        this.rmu = true;
        this.je = -1;
        this.rz = "";
        this.iwp = false;
        this.qhf = true;
        this.jz = -1;
        this.uhw = new com.bytedance.sdk.openadsdk.hm.sg();
        this.ke = 0L;
        this.zk = new AtomicBoolean(false);
        this.kee = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.jq.dx.1
            public AnonymousClass1() {
            }

            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                dx dxVar = dx.this;
                if (dxVar.rmu && dxVar.jq()) {
                    dx.this.ke();
                    dx dxVar2 = dx.this;
                    dxVar2.removeCallbacks(dxVar2.ps);
                    dx dxVar3 = dx.this;
                    dxVar3.postDelayed(dxVar3.ps, 500L);
                }
            }
        };
        this.ps = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.dx.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!ij.fxn(dx.this, 0, 5, false)) {
                    dx.this.bh(8);
                } else {
                    dx dxVar = dx.this;
                    dxVar.bh(dxVar.getVisibility());
                }
            }
        };
        this.deg = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.dx.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                dx.this.bh(0);
            }
        };
        this.np = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.dx.4
            public AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                dx.this.bh(8);
            }
        };
        this.uws = 8;
        this.qn = new SparseArray<>();
        this.gaw = -1.0f;
        this.vts = -1.0f;
        this.afz = -1.0f;
        this.rns = -1.0f;
        this.ncz = 0L;
        this.hie = str;
        this.jq = context;
        this.mvp = jzVar;
        this.dgx = adSlot;
        this.iwp = false;
        sg();
    }

    private boolean ax() {
        return TextUtils.equals(this.hie, "fullscreen_interstitial_ad") || TextUtils.equals(this.hie, "rewarded_video") || TextUtils.equals("open_ad", this.hie) || bx.kg(this.hie) || TextUtils.equals(this.hie, "embeded_ad");
    }

    private void ckl() {
        if (this.mvp.md() == 1 && this.mvp.ew()) {
            com.bytedance.sdk.component.adexpress.kg.bh bhVar = new com.bytedance.sdk.component.adexpress.kg.bh(this.jq, this.zz, new ums(this, this.pjf, this.zz));
            this.fe = bhVar;
            this.kwc.add(bhVar);
            this.fsb = new com.bytedance.sdk.component.adexpress.kg.mvp(this.kwc, this.hb);
            return;
        }
        if (ax()) {
            xdg();
            return;
        }
        try {
            rmu();
            bx bxVar = new bx(this.jq, this.zz, this.pjf, this.ci, this.mvp);
            this.xtn = bxVar;
            com.bytedance.sdk.component.adexpress.kg.xdg xdgVar = new com.bytedance.sdk.component.adexpress.kg.xdg(this.jq, this.zz, bxVar, this);
            this.fqt = xdgVar;
            this.kwc.add(xdgVar);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.dx.fxn("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        }
        com.bytedance.sdk.component.adexpress.kg.bh bhVar2 = new com.bytedance.sdk.component.adexpress.kg.bh(this.jq, this.zz, new ums(this, this.pjf, this.zz));
        this.fe = bhVar2;
        this.kwc.add(bhVar2);
        this.fsb = new com.bytedance.sdk.component.adexpress.kg.mvp(this.kwc, this.hb);
    }

    private void ggo() {
        List<com.bytedance.sdk.component.adexpress.kg.hie> list = this.kwc;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.kg.hie> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public void ke() {
        if (this.zk.get()) {
            this.uhw.fxn(System.currentTimeMillis(), ij.fxn(this));
        }
    }

    private boolean mve() {
        return com.bytedance.sdk.openadsdk.core.model.jz.rb(this.mvp);
    }

    private void rlu() {
        jz.fxn fxnVarHx = this.mvp.hx();
        if (!TextUtils.equals(this.hie, "embeded_ad") || fxnVarHx == null) {
            return;
        }
        String strHie = fxnVarHx.hie();
        if (TextUtils.isEmpty(strHie)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strHie);
            int iOptInt = jSONObject.optInt("width");
            int iOptInt2 = jSONObject.optInt("height");
            if (iOptInt == 0 || iOptInt2 == 0) {
                return;
            }
            this.ax = iOptInt2;
            this.ggo = iOptInt;
        } catch (Exception unused) {
        }
    }

    private void rmu() {
        if (com.bytedance.sdk.openadsdk.core.zu.rb()) {
            return;
        }
        mvp.fxn();
    }

    private void uhw() {
        dx dxVar;
        com.bytedance.sdk.openadsdk.core.dgx.bh.hm hmVar;
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.mvp;
        if (jzVar == null || jzVar.md() != 1 || this.mvp.qn() == 2) {
            com.bytedance.sdk.openadsdk.core.sg.fxn.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.sg.fxn.fxn();
            int i = this.kg;
            if (i != 0) {
                if (i == 3) {
                    com.bytedance.sdk.component.adexpress.dynamic.rb.sg sgVar = new com.bytedance.sdk.component.adexpress.dynamic.rb.sg();
                    Context applicationContext = this.jq.getApplicationContext();
                    com.bytedance.sdk.component.adexpress.kg.rlu rluVar = this.zz;
                    ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = this.pjf;
                    boolean z = this.iwp;
                    com.bytedance.sdk.component.adexpress.kg.kg kgVar = new com.bytedance.sdk.component.adexpress.kg.kg(applicationContext, rluVar, themeStatusBroadcastReceiver, z, sgVar, this, fxnVar, new bh(this.jq, themeStatusBroadcastReceiver, z, sgVar, rluVar, fxnVar));
                    this.mve = kgVar;
                    this.kwc.add(kgVar);
                    return;
                }
                if (i == 7) {
                    com.bytedance.sdk.openadsdk.core.dgx.bh.hm hmVar2 = new com.bytedance.sdk.openadsdk.core.dgx.bh.hm(this.jq, this.mvp, this.iwp, (com.bytedance.sdk.openadsdk.core.dgx.bh.fxn) this.zz, this);
                    this.kwn = hmVar2;
                    com.bytedance.sdk.openadsdk.core.dgx.kg.sg sgVar2 = new com.bytedance.sdk.openadsdk.core.dgx.kg.sg(this.jq, hmVar2, this, this.zz);
                    this.ln = sgVar2;
                    sgVar2.fxn(this);
                    this.kwc.add(this.ln);
                    return;
                }
                if (i != 9) {
                    if (i != 10) {
                        return;
                    }
                    if (!this.ij || (hmVar = this.kwn) == null) {
                        dxVar = this;
                        dxVar.kwn = new com.bytedance.sdk.openadsdk.core.dgx.bh.sg(this.jq, this.mvp, this.iwp, (com.bytedance.sdk.openadsdk.core.dgx.bh.fxn) this.zz, this);
                    } else {
                        hmVar.fxn(this.mvp, this.iwp, (com.bytedance.sdk.openadsdk.core.dgx.bh.fxn) this.zz, this);
                        dxVar = this;
                    }
                    com.bytedance.sdk.openadsdk.core.dgx.kg.sg sgVar3 = new com.bytedance.sdk.openadsdk.core.dgx.kg.sg(dxVar.jq, dxVar.kwn, this, dxVar.zz);
                    dxVar.ln = sgVar3;
                    sgVar3.fxn(this);
                    dxVar.kwc.add(dxVar.ln);
                    return;
                }
            }
            bx bxVar = new bx(this.jq, this.zz, this.pjf, this.ci, this.mvp);
            this.xtn = bxVar;
            com.bytedance.sdk.component.adexpress.kg.xdg xdgVar = new com.bytedance.sdk.component.adexpress.kg.xdg(this.jq, this.zz, bxVar, this);
            this.fqt = xdgVar;
            this.kwc.add(xdgVar);
        }
    }

    private void xdg() {
        this.kg = this.mvp.bfa();
        try {
            rmu();
            uhw();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.dx.fxn("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        }
        boolean z = this.mvp.bgy() == 1;
        this.fxn = z;
        if (z) {
            com.bytedance.sdk.component.adexpress.kg.bh bhVar = new com.bytedance.sdk.component.adexpress.kg.bh(this.jq, this.zz, new ums(this, this.pjf, this.zz));
            this.fe = bhVar;
            this.kwc.add(bhVar);
        }
        Objects.toString(this.kwc);
        this.fsb = new com.bytedance.sdk.component.adexpress.kg.mvp(this.kwc, this.hb);
    }

    private void zn() {
        List<com.bytedance.sdk.component.adexpress.kg.hie> list = this.kwc;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.kg.hie> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void zu() {
        /*
            Method dump skipped, instructions count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jq.dx.zu():void");
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.ckl
    public void a_(int i) {
        com.bytedance.sdk.component.adexpress.kg.jq jqVar = this.hb;
        if (jqVar != null) {
            if (!this.fxn) {
                jqVar.tw();
            }
            this.hb.jq();
            ((rlu) this.hb).dgx();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.rb;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderFail(this, com.bytedance.sdk.openadsdk.core.tw.fxn(i), i);
        }
        iwp iwpVar = this.wc;
        if (iwpVar != null) {
            iwpVar.fxn(this.mvp, this.hie);
        }
    }

    public void bh() {
    }

    public void bx() {
        com.bytedance.sdk.openadsdk.core.dgx.gff.kg kgVar = new com.bytedance.sdk.openadsdk.core.dgx.gff.kg(this.jq, this.mvp);
        this.ils = kgVar;
        kgVar.fxn(this);
        this.ils.fxn(new com.bytedance.sdk.openadsdk.core.dgx.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.core.jq.dx.7
            public AnonymousClass7() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.gff.fxn
            public void fxn(View view, int i, com.bytedance.sdk.component.adexpress.gff gffVar) {
                fxn(view, i, gffVar);
            }
        });
    }

    public void dgx() {
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r13) {
        /*
            r12 = this;
            com.bytedance.sdk.openadsdk.core.jq.tw r0 = r12.bh
            r1 = 0
            if (r0 == 0) goto L1e
            int r2 = r13.getDeviceId()
            r0.kg(r2)
            com.bytedance.sdk.openadsdk.core.jq.tw r0 = r12.bh
            int r2 = r13.getSource()
            r0.fxn(r2)
            com.bytedance.sdk.openadsdk.core.jq.tw r0 = r12.bh
            int r2 = r13.getToolType(r1)
            r0.gff(r2)
        L1e:
            com.bytedance.sdk.openadsdk.core.jq.jq r0 = r12.f20121sg
            if (r0 == 0) goto L3b
            int r2 = r13.getDeviceId()
            r0.kg(r2)
            com.bytedance.sdk.openadsdk.core.jq.jq r0 = r12.f20121sg
            int r2 = r13.getSource()
            r0.fxn(r2)
            com.bytedance.sdk.openadsdk.core.jq.jq r0 = r12.f20121sg
            int r2 = r13.getToolType(r1)
            r0.gff(r2)
        L3b:
            int r0 = r13.getActionMasked()
            if (r0 == 0) goto L9a
            r1 = 3
            r2 = 1
            if (r0 == r2) goto L4b
            r3 = 2
            if (r0 == r3) goto L4f
            if (r0 == r1) goto L4d
            r1 = -1
        L4b:
            r5 = r1
            goto Lb0
        L4d:
            r1 = 4
            goto L4b
        L4f:
            float r0 = r12.afz
            float r1 = r13.getX()
            float r4 = r12.gaw
            float r1 = r1 - r4
            float r1 = java.lang.Math.abs(r1)
            float r0 = r0 + r1
            r12.afz = r0
            float r0 = r12.rns
            float r1 = r13.getY()
            float r4 = r12.vts
            float r1 = r1 - r4
            float r1 = java.lang.Math.abs(r1)
            float r0 = r0 + r1
            r12.rns = r0
            float r0 = r13.getX()
            r12.gaw = r0
            float r0 = r13.getY()
            r12.vts = r0
            long r0 = java.lang.System.currentTimeMillis()
            long r4 = r12.ncz
            long r0 = r0 - r4
            r4 = 200(0xc8, double:9.9E-322)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L98
            float r0 = r12.afz
            r1 = 1090519040(0x41000000, float:8.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L96
            float r0 = r12.rns
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L98
        L96:
            r5 = r2
            goto Lb0
        L98:
            r5 = r3
            goto Lb0
        L9a:
            float r0 = r13.getRawX()
            r12.gaw = r0
            float r0 = r13.getRawY()
            r12.vts = r0
            long r2 = java.lang.System.currentTimeMillis()
            r12.ncz = r2
            com.bytedance.sdk.openadsdk.core.hie.gff.fxn(r13)
            goto L4b
        Lb0:
            android.util.SparseArray<com.bytedance.sdk.openadsdk.core.gff.gff$fxn> r0 = r12.qn
            if (r0 == 0) goto Lce
            int r1 = r13.getActionMasked()
            com.bytedance.sdk.openadsdk.core.gff.gff$fxn r4 = new com.bytedance.sdk.openadsdk.core.gff.gff$fxn
            float r2 = r13.getSize()
            double r6 = (double) r2
            float r2 = r13.getPressure()
            double r8 = (double) r2
            long r10 = java.lang.System.currentTimeMillis()
            r4.<init>(r5, r6, r8, r10)
            r0.put(r1, r4)
        Lce:
            boolean r13 = super.dispatchTouchEvent(r13)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jq.dx.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void dx() {
        try {
            FrameLayout frameLayout = this.rlu;
            if (frameLayout == null || frameLayout.getParent() == null) {
                return;
            }
            removeView(this.rlu);
        } catch (Throwable unused) {
        }
    }

    public void fxn() {
    }

    public com.bytedance.sdk.openadsdk.hm.sg getAdShowTime() {
        return this.uhw;
    }

    public gff getBrandBannerController() {
        return this.ei;
    }

    public tw getClickCreativeListener() {
        return this.bh;
    }

    public jq getClickListener() {
        return this.f20121sg;
    }

    public String getClosedListenerKey() {
        return this.yws;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (hmVar != null) {
            return hmVar.gff();
        }
        return 0;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.ax).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.ggo).intValue();
    }

    public ils getJsObject() {
        bx bxVar = this.xtn;
        if (bxVar != null) {
            return bxVar.xdg();
        }
        return null;
    }

    public int getRenderEngineCacheType() {
        hie hieVarCkl;
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (!(hmVar instanceof bx) || (hieVarCkl = ((bx) hmVar).ckl()) == null) {
            return 0;
        }
        return hieVarCkl.fxn();
    }

    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.core.rmu.hm().jz();
    }

    public String getUgenTemplateErrorReason() {
        return this.rz;
    }

    @Override // com.bytedance.sdk.openadsdk.core.gff.fxn.InterfaceC0189fxn
    public long getVideoProgress() {
        com.bytedance.sdk.openadsdk.core.hm.jq jqVar = this.bfa;
        if (jqVar != null) {
            return jqVar.getVideoProgress();
        }
        return 0L;
    }

    public com.bytedance.sdk.component.jq.bh getWebView() {
        bx bxVar = this.xtn;
        if (bxVar == null) {
            return null;
        }
        return bxVar.fxn();
    }

    public long gff() {
        return 0L;
    }

    public void hie() {
        bx bxVar = this.xtn;
        if (bxVar == null || bxVar.rb() == null) {
            return;
        }
        this.xtn.bh();
    }

    public long hm() {
        return 0L;
    }

    public void iwp() {
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.mvp;
        if (jzVar == null || (hmVarTz = jzVar.tz()) == null || (hmVarFxn = hmVarTz.fxn()) == null) {
            return;
        }
        hmVarFxn.rb(getVideoProgress());
    }

    public void je() {
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (hmVar instanceof bx) {
            if (hmVar == null) {
                return;
            }
            ((bx) hmVar).tw();
            com.bytedance.sdk.component.utils.jq.kg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.dx.6
                public AnonymousClass6() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    dx.this.rb(1);
                }
            }, (this.mvp != null ? r0.iwp().hm() : 5) * 1000);
        } else if (hmVar instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.sg) {
            ((com.bytedance.sdk.openadsdk.core.dgx.bh.sg) hmVar).dgx();
        }
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.mvp;
        if (jzVar != null && (hmVarTz = jzVar.tz()) != null && (hmVarFxn = hmVarTz.fxn()) != null) {
            hmVarFxn.fxn(0L);
        }
        if ((this.zn instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.sg) && com.bytedance.sdk.openadsdk.core.model.rmu.fxn(this.mvp)) {
            fxn(this.zn);
        }
    }

    public boolean jq() {
        return true;
    }

    public boolean jz() {
        return this.zk.get();
    }

    public void kg() {
    }

    public void mvp() {
        try {
            gff gffVar = this.ei;
            if (gffVar != null) {
                gffVar.kg();
            }
            iwp();
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            List<com.bytedance.sdk.component.adexpress.kg.hie> list = this.kwc;
            if (list != null) {
                Iterator<com.bytedance.sdk.component.adexpress.kg.hie> it = list.iterator();
                while (it.hasNext()) {
                    it.next().fxn();
                }
            }
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(this.mvp);
            com.bytedance.sdk.openadsdk.bx.fxn.gff.kg(this.mvp);
            this.gff = null;
            this.hm = null;
            this.dgx = null;
            this.mvp = null;
            this.rb = null;
            this.bh = null;
            this.xdg = null;
            this.f20121sg = null;
            com.bytedance.sdk.openadsdk.core.dgx.gff.kg kgVar = this.ils;
            if (kgVar != null) {
                kgVar.hm();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.fxn("NativeExpressView", "detach error", th);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ke();
        zn();
        getViewTreeObserver().addOnScrollChangedListener(this.kee);
        com.bytedance.sdk.openadsdk.core.jq.kg().fxn(this.yws, this.swx);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.kee);
        com.bytedance.sdk.openadsdk.core.jq.kg().bh(this.yws);
        ggo();
        fxn(8, true, true);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ke();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            onWindowVisibilityChanged(z ? getVisibility() : 8);
        }
        ke();
        com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(this.mvp, z);
        if (z) {
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(this.mvp, 4);
        } else {
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(this.mvp, 8);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        fxn(i, true, false);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.hm
    public void onvideoComplate() {
    }

    public int rb() {
        return 0;
    }

    public void setBackupListener(com.bytedance.sdk.component.adexpress.kg.gff gffVar) {
        this.xdg = gffVar;
        com.bytedance.sdk.component.adexpress.kg.bh bhVar = this.fe;
        if (bhVar != null) {
            bhVar.fxn(gffVar);
        }
    }

    public void setBannerClickClosedListener(sg.fxn fxnVar) {
        this.swx = fxnVar;
    }

    public void setClickCreativeListener(tw twVar) {
        this.bh = twVar;
        if (twVar != null) {
            twVar.fxn((fxn.InterfaceC0189fxn) this);
        }
    }

    public void setClickListener(jq jqVar) {
        this.f20121sg = jqVar;
    }

    public void setClosedListenerKey(String str) {
        this.yws = str;
        gff gffVar = this.ei;
        if (gffVar != null) {
            gffVar.fxn(str);
        }
    }

    public void setDislike(com.bytedance.sdk.openadsdk.gff.gff gffVar) {
        fxn fxnVar;
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (hmVar != null && (hmVar instanceof ums) && (fxnVar = (fxn) hmVar.rb()) != null) {
            fxnVar.setDislikeInner(gffVar);
        }
        gff gffVar2 = this.ei;
        if (gffVar2 != null) {
            gffVar2.fxn(gffVar);
        }
        this.gff = gffVar;
    }

    public void setExpressInteractionListener(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        this.rb = pAGExpressAdWrapperListener;
        gff gffVar = this.ei;
        if (gffVar != null) {
            gffVar.fxn(pAGExpressAdWrapperListener);
        }
    }

    public void setJsbLandingPageOpenListener(com.bytedance.sdk.openadsdk.core.widget.rb rbVar) {
        if (this.xtn != null && getJsObject() != null) {
            getJsObject().fxn(rbVar);
        }
        com.bytedance.sdk.openadsdk.core.dgx.bh.hm hmVar = this.kwn;
        if (hmVar != null) {
            hmVar.fxn(rbVar);
        }
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        fxn fxnVar;
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (hmVar != null && (hmVar instanceof ums) && (fxnVar = (fxn) hmVar.rb()) != null) {
            fxnVar.setDislikeOuter(tTDislikeDialogAbstract);
        }
        gff gffVar = this.ei;
        if (gffVar != null) {
            gffVar.fxn(tTDislikeDialogAbstract);
        }
        this.hm = tTDislikeDialogAbstract;
    }

    public void setSoundMute(boolean z) {
        this.iwp = z;
        com.bytedance.sdk.component.adexpress.kg.kg kgVar = this.mve;
        if (kgVar != null && kgVar.kg() != null) {
            this.mve.kg().setSoundMute(z);
        }
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (hmVar instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.hm) {
            ((com.bytedance.sdk.openadsdk.core.dgx.bh.hm) hmVar).setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.hm
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) throws NumberFormatException {
        try {
            int i3 = Integer.parseInt(String.valueOf(charSequence));
            kg(i3, i);
            com.bytedance.sdk.openadsdk.core.dgx.gff.kg kgVar = this.ils;
            if (kgVar != null) {
                kgVar.fxn(i3);
            }
        } catch (NumberFormatException unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.hm
    public void setTimeUpdate(int i) {
    }

    public void setVastVideoHelper(com.bytedance.sdk.openadsdk.core.hm.jq jqVar) {
        this.bfa = jqVar;
    }

    public void setVideoBusiness(com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
        bx bxVar = this.xtn;
        if (bxVar != null) {
            bxVar.fxn(kgVar);
        }
    }

    public void setVideoFrameChangeListener(com.bytedance.sdk.openadsdk.mvp.sg sgVar) {
        if (this.xtn == null || getJsObject() == null) {
            return;
        }
        getJsObject().fxn(sgVar);
    }

    public void sg() {
        this.dx = new HashSet<>();
        this.pjf = new ThemeStatusBroadcastReceiver();
        AdSlot adSlot = this.dgx;
        if (adSlot != null) {
            this.ggo = adSlot.getExpressViewAcceptedWidth();
            this.ax = this.dgx.getExpressViewAcceptedHeight();
            rlu();
            this.tw = this.dgx.getCodeId();
            if (TextUtils.equals(this.hie, "fullscreen_interstitial_ad")) {
                this.jz = this.mvp.gjo();
            } else if (TextUtils.equals(this.hie, "rewarded_video")) {
                this.jz = this.mvp.rqh();
            } else if (TextUtils.equals(this.hie, "open_ad")) {
                com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.mvp;
                if (jzVar == null || jzVar.kg() < 0) {
                    this.jz = com.bytedance.sdk.openadsdk.core.rmu.hm().ums(this.tw);
                } else {
                    this.jz = this.mvp.kg();
                }
                if (this.jz < 0) {
                    this.jz = 5;
                }
            }
        }
        setBackgroundColor(0);
        if (this.mvp.xa()) {
            this.ei = new gff(this.jq, this, this.mvp, this.hie);
            return;
        }
        zu();
        this.kwc = new ArrayList();
        ckl();
        com.bytedance.sdk.component.adexpress.kg.xdg xdgVar = this.fqt;
        if (xdgVar != null) {
            this.xtn = (bx) xdgVar.kg();
        }
        ils jsObject = getJsObject();
        if (jsObject != null) {
            jsObject.bh(this.hie);
        }
    }

    public boolean tw() {
        return true;
    }

    public void ud() {
        if (this.mvp == null) {
            return;
        }
        this.ke = SystemClock.elapsedRealtime();
        if (this.mvp.xa()) {
            gff gffVar = this.ei;
            if (gffVar == null) {
                a_(106);
                return;
            } else {
                gffVar.fxn((com.bytedance.sdk.component.adexpress.kg.ckl) this);
                this.ei.fxn();
                return;
            }
        }
        this.ci.fxn();
        hie.fxn fxnVar = this.fsb;
        if (fxnVar != null) {
            fxnVar.fxn(this);
        }
        try {
            this.fsb.fxn();
        } catch (Throwable unused) {
        }
    }

    public boolean ums() {
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        return hmVar != null && (hmVar instanceof ums);
    }

    public void bh(int i) {
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (hmVar == null || !(hmVar instanceof bx)) {
            return;
        }
        ((bx) hmVar).fxn(i);
        this.uws = i;
    }

    public void fxn(int i) {
    }

    public void gff(JSONObject jSONObject) {
    }

    public void kg(int i) {
    }

    public void fxn(int i, com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
    }

    public boolean kg(com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
        return true;
    }

    public void rb(int i) {
        if (com.bytedance.sdk.openadsdk.core.model.dx.gff(this.mvp)) {
            com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
            if (hmVar instanceof bx) {
                ((bx) hmVar).kg(i);
            }
        }
    }

    public void fxn(int i, String str) {
    }

    public rb.fxn gff(int i) {
        return new rb.fxn(i);
    }

    public boolean kg(JSONObject jSONObject) {
        return false;
    }

    public void fxn(rlu.fxn fxnVar) {
    }

    public void fxn(String str, JSONObject jSONObject) {
    }

    public void kg(int i, int i2) {
        int iMin;
        if (TextUtils.equals(this.hie, "banner_ad")) {
            return;
        }
        int i3 = this.jz;
        int i4 = ((i2 < i3 || i3 < 0 || !(this.bx || TextUtils.equals(this.hie, "open_ad"))) && !((i == 0 && TextUtils.equals(this.hie, "open_ad")) || rb() == 5)) ? 0 : 1;
        if (i2 <= this.jz) {
            com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.mvp;
            if (jzVar != null && jzVar.zc() != null) {
                iMin = (int) (Math.min(this.jz, this.mvp.zc().bh() * this.mvp.zc().iwp()) - i2);
            } else {
                iMin = this.jz - i2;
            }
        } else {
            iMin = 0;
        }
        com.bytedance.sdk.component.adexpress.kg.kg kgVar = this.mve;
        if (kgVar != null && kgVar.kg() != null) {
            this.mve.kg().setTime(String.valueOf(i), i4, iMin, false);
        }
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (hmVar instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.hm) {
            ((com.bytedance.sdk.openadsdk.core.dgx.bh.hm) hmVar).setTime(String.valueOf(i), i4, iMin, false);
        }
    }

    public void fxn(boolean z, String str) {
    }

    public boolean fxn(JSONObject jSONObject) {
        return false;
    }

    public void fxn(int i, boolean z, boolean z2) {
        this.rmu = z;
        removeCallbacks(this.np);
        removeCallbacks(this.deg);
        if (i == 0) {
            if (z2) {
                this.deg.run();
                return;
            } else {
                postDelayed(this.deg, 50L);
                return;
            }
        }
        if (z2) {
            this.np.run();
        } else {
            postDelayed(this.np, 50L);
        }
    }

    public void kg(int i, String str) throws JSONException {
        ils ilsVarXdg;
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if (hmVar == null || !(hmVar instanceof bx) || (ilsVarXdg = ((bx) hmVar).xdg()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", i);
            jSONObject.put("flag", str);
            ilsVarXdg.fxn("onVideoPaused", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void fxn(View view, int i, com.bytedance.sdk.component.adexpress.gff gffVar) {
        View view2;
        JSONObject jSONObject;
        com.bytedance.sdk.component.utils.dx.fxn("ClickCreativeListener", "trigger Class2 method1", Integer.valueOf(i));
        if (i == -1 || gffVar == null) {
            return;
        }
        HashMap map = new HashMap();
        if (ggo.gff(this.mvp)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 1);
        }
        com.bytedance.sdk.openadsdk.core.model.xdg xdgVar = (com.bytedance.sdk.openadsdk.core.model.xdg) gffVar;
        if (com.bytedance.sdk.openadsdk.core.model.dx.gff(this.mvp)) {
            try {
                JSONObject jSONObject2 = xdgVar.rlu;
                if (jSONObject2 != null) {
                    int iOptInt = jSONObject2.optInt("click_type", 0);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("click_type", iOptInt);
                    map.put("pag_json_data", jSONObject3.toString());
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.gff(th.toString(), new Object[0]);
            }
        }
        tw twVar = this.bh;
        if (twVar != null) {
            twVar.hm(getDynamicShowType());
            this.bh.fxn(map);
        }
        jq jqVar = this.f20121sg;
        if (jqVar != null) {
            jqVar.hm(getDynamicShowType());
            this.f20121sg.fxn(map);
        }
        float f = xdgVar.fxn;
        float f2 = xdgVar.kg;
        float f3 = xdgVar.gff;
        float f4 = xdgVar.hm;
        boolean z = xdgVar.dgx;
        SparseArray<gff.fxn> sparseArray = xdgVar.hie;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.qn;
        }
        SparseArray<gff.fxn> sparseArray2 = sparseArray;
        String str = xdgVar.f20147sg;
        if (view == null) {
            view2 = this;
        } else {
            jSONObjectFxn = view != this ? fxn(view) : null;
            view2 = view;
        }
        xdgVar.tw = i;
        if (jSONObjectFxn != null && xdgVar.jq == null) {
            xdgVar.jq = jSONObjectFxn;
        }
        if (i != 13) {
            switch (i) {
                case 1:
                    FrameLayout frameLayout = this.rlu;
                    if (frameLayout != null) {
                        frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                    }
                    com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.mvp;
                    if (jzVar == null || jzVar.kwn() != 1 || z) {
                        jq jqVar2 = this.f20121sg;
                        if (jqVar2 != null) {
                            jqVar2.fxn(xdgVar);
                            this.f20121sg.fxn(str);
                            this.f20121sg.fxn(view2, f, f2, f3, f4, sparseArray2, z);
                        }
                        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.rb;
                        if (pAGExpressAdWrapperListener != null && !xdgVar.zu) {
                            pAGExpressAdWrapperListener.onAdClicked();
                            break;
                        }
                    }
                    break;
                case 2:
                    if (xdgVar.mvp > 0) {
                        yws.fxn(true);
                    }
                    tw twVar2 = this.bh;
                    if (twVar2 != null) {
                        twVar2.fxn(xdgVar);
                        this.bh.fxn(str);
                        if (com.bytedance.sdk.openadsdk.core.model.dx.gff(this.mvp) && (jSONObject = xdgVar.rlu) != null) {
                            this.bh.hm(jSONObject.optBoolean("is_ceiling_page", false));
                        }
                        this.bh.fxn(view2, f, f2, f3, f4, sparseArray2, z);
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener2 = this.rb;
                    if (pAGExpressAdWrapperListener2 != null && !xdgVar.zu) {
                        pAGExpressAdWrapperListener2.onAdClicked();
                    }
                    yws.fxn(false);
                    com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(this.mvp, 9);
                    break;
                case 3:
                    TTDislikeDialogAbstract tTDislikeDialogAbstract = this.hm;
                    if (tTDislikeDialogAbstract != null) {
                        tTDislikeDialogAbstract.show();
                        break;
                    } else {
                        com.bytedance.sdk.openadsdk.gff.gff gffVar2 = this.gff;
                        if (gffVar2 != null) {
                            gffVar2.fxn();
                            break;
                        } else {
                            TTDelegateActivity.fxn(this.mvp, this.yws);
                            break;
                        }
                    }
                case 4:
                    FrameLayout frameLayout2 = this.rlu;
                    if (frameLayout2 != null) {
                        frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                    }
                    com.bytedance.sdk.openadsdk.core.model.jz jzVar2 = this.mvp;
                    if (jzVar2 == null || jzVar2.kwn() != 1 || z) {
                        qhf.gff(this.mvp);
                        if ("embeded_ad".equals(this.hie) && mve() && !this.zu && qhf.gff(this.mvp)) {
                            tw twVar3 = this.bh;
                            if (twVar3 != null) {
                                twVar3.fxn(xdgVar);
                                this.bh.fxn(str);
                                this.bh.fxn(view2, f, f2, f3, f4, sparseArray2, z);
                            }
                        } else {
                            jq jqVar3 = this.f20121sg;
                            if (jqVar3 != null) {
                                jqVar3.fxn(xdgVar);
                                this.f20121sg.fxn(str);
                                this.f20121sg.fxn(view2, f, f2, f3, f4, sparseArray2, z);
                            }
                        }
                        PAGExpressAdWrapperListener pAGExpressAdWrapperListener3 = this.rb;
                        if (pAGExpressAdWrapperListener3 != null && !xdgVar.zu) {
                            pAGExpressAdWrapperListener3.onAdClicked();
                            break;
                        }
                    }
                    break;
                case 5:
                    fxn(!this.iwp, "dynamicClick");
                    break;
                case 6:
                    fxn();
                    break;
                case 7:
                    TTWebsiteActivity.fxn(this.jq, this.mvp, this.hie);
                    break;
            }
            return;
        }
        int i2 = xdgVar.ckl;
        if (i2 >= 0) {
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("switch", i2);
                fxn(jSONObject4);
            } catch (Throwable unused) {
            }
        }
    }

    public void sg(int i) {
        com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar = this.zn;
        if ((hmVar instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.sg) && i == 4) {
            ((com.bytedance.sdk.openadsdk.core.dgx.bh.sg) hmVar).hie();
        }
    }

    public dx(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.jz jzVar, AdSlot adSlot, String str, boolean z, boolean z2) {
        super(context);
        this.fxn = true;
        this.kg = 0;
        this.hie = "embeded_ad";
        this.tw = null;
        this.ckl = false;
        this.rmu = true;
        this.je = -1;
        this.rz = "";
        this.iwp = false;
        this.qhf = true;
        this.jz = -1;
        this.uhw = new com.bytedance.sdk.openadsdk.hm.sg();
        this.ke = 0L;
        this.zk = new AtomicBoolean(false);
        this.kee = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.jq.dx.1
            public AnonymousClass1() {
            }

            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                dx dxVar = dx.this;
                if (dxVar.rmu && dxVar.jq()) {
                    dx.this.ke();
                    dx dxVar2 = dx.this;
                    dxVar2.removeCallbacks(dxVar2.ps);
                    dx dxVar3 = dx.this;
                    dxVar3.postDelayed(dxVar3.ps, 500L);
                }
            }
        };
        this.ps = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.dx.2
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!ij.fxn(dx.this, 0, 5, false)) {
                    dx.this.bh(8);
                } else {
                    dx dxVar = dx.this;
                    dxVar.bh(dxVar.getVisibility());
                }
            }
        };
        this.deg = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.dx.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                dx.this.bh(0);
            }
        };
        this.np = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.dx.4
            public AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                dx.this.bh(8);
            }
        };
        this.uws = 8;
        this.qn = new SparseArray<>();
        this.gaw = -1.0f;
        this.vts = -1.0f;
        this.afz = -1.0f;
        this.rns = -1.0f;
        this.ncz = 0L;
        this.hie = str;
        this.jq = context;
        this.mvp = jzVar;
        this.dgx = adSlot;
        this.iwp = z;
        this.qhf = z2;
        sg();
    }

    public static JSONObject fxn(View view) throws JSONException {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put("left", iArr[0]);
            jSONObject.put("top", iArr[1]);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void fxn(com.bytedance.sdk.component.adexpress.kg.hm<? extends View> hmVar, com.bytedance.sdk.component.adexpress.kg.zu zuVar) {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar;
        this.zk.set(true);
        this.zn = hmVar;
        hmVar.gff();
        if (this.uws != getWindowVisibility() && tw()) {
            bh(getWindowVisibility());
        }
        if (hmVar.gff() == 3 && (jzVar = this.mvp) != null && jzVar.fe() == 1) {
            this.mvp.tw(0);
        }
        if (hmVar.gff() != 1) {
            View viewRb = hmVar.rb();
            if (viewRb.getParent() != null) {
                ((ViewGroup) viewRb.getParent()).removeView(viewRb);
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < getChildCount(); i++) {
                arrayList.add(getChildAt(i));
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (arrayList.get(i2) instanceof com.bytedance.sdk.component.jq.bh) {
                    removeView((View) arrayList.get(i2));
                }
            }
            if (com.bytedance.sdk.openadsdk.core.model.dx.gff(this.mvp)) {
                addView(hmVar.rb(), new FrameLayout.LayoutParams(-1, -1));
            } else {
                addView(hmVar.rb());
            }
        }
        com.bytedance.sdk.openadsdk.core.model.jz jzVar2 = this.mvp;
        if (jzVar2 != null) {
            com.bytedance.sdk.openadsdk.ckl.gff.fxn(jzVar2.tw(), this.ke, this.hie, hmVar.gff());
        }
        com.bytedance.sdk.component.adexpress.kg.jq jqVar = this.hb;
        if (jqVar != null) {
            ((rlu) jqVar).dgx();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.rb;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderSuccess(this, (float) zuVar.gff(), (float) zuVar.hm());
        }
        if ((this.zn instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.sg) && com.bytedance.sdk.openadsdk.core.model.rmu.fxn(this.mvp)) {
            bx();
        }
        if (kg(zuVar)) {
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(this, this.mvp, gff(getDynamicShowType()));
        }
        iwp iwpVar = this.wc;
        if (iwpVar != null) {
            iwpVar.fxn(this.mvp, this.hie);
        }
    }

    public JSONObject fxn(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.jz jzVar) throws JSONException {
        if (!(this.zn instanceof bx)) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            int renderEngineCacheType = getRenderEngineCacheType();
            if (jzVar != null) {
                if (jzVar.hx() != null && jzVar.hx().mvp()) {
                    jSONObject.put("engine_version", jzVar.hx().dgx());
                } else if (jzVar.jt() != null) {
                    jSONObject.put("engine_version", o.mn);
                } else {
                    jSONObject.put("engine_version", "v1");
                }
            }
            jSONObject.put("engine_type", renderEngineCacheType);
            return jSONObject;
        } catch (Exception e) {
            e.getMessage();
            return jSONObject;
        }
    }

    public void fxn(com.bytedance.sdk.component.adexpress.kg.hm hmVar) {
        if (this.ils == null) {
            return;
        }
        try {
            if (hmVar instanceof com.bytedance.sdk.openadsdk.core.dgx.bh.sg) {
                ViewGroup viewGroup = (ViewGroup) ((com.bytedance.sdk.openadsdk.core.dgx.bh.sg) hmVar).bh().dgx();
                this.ums = viewGroup;
                if (viewGroup != null) {
                    this.ils.kg();
                    View viewGff = this.ils.gff();
                    if (viewGff != null) {
                        ViewGroup viewGroup2 = (ViewGroup) viewGff.getParent();
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(viewGff);
                        }
                        this.ums.addView(viewGff, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, AdSlot adSlot, String str, boolean z, boolean z2) {
        if (jzVar == null) {
            return;
        }
        this.hie = str;
        this.mvp = jzVar;
        this.dgx = adSlot;
        this.iwp = z;
        this.qhf = z2;
        int iBfa = jzVar.bfa();
        this.kg = iBfa;
        if (iBfa != 10) {
            return;
        }
        this.ij = true;
        sg();
        ud();
        this.ij = false;
    }
}
