package com.bytedance.sdk.openadsdk.core.dgx.bh;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.ckl;
import com.bytedance.adsdk.ugeno.core.mvp;
import com.bytedance.adsdk.ugeno.core.xdg;
import com.bytedance.adsdk.ugeno.hm.bh;
import com.bytedance.sdk.component.adexpress.kg.zu;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.jq.dx;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.xdg;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.rlu;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.thinkup.expressad.om.o.m;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm implements ckl, xdg, com.bytedance.sdk.component.adexpress.dynamic.hm, com.bytedance.sdk.component.adexpress.kg.hm<View> {
    private static float ax = 0.0f;
    private static float ci = 0.0f;
    private static float ggo = 0.0f;
    private static long mve = 0;
    protected static int ums = 24;
    private static float zn;
    protected fxn bh;
    protected JSONObject bx;
    protected float ckl;
    protected mvp fxn;
    protected com.bytedance.adsdk.ugeno.kg.gff<View> gff;
    protected zu hie;
    protected JSONObject hm;
    private dx ils;
    protected String iwp;
    protected long je;
    protected com.bytedance.sdk.openadsdk.core.jq.ckl jq;
    private boolean ke;
    protected Context kg;
    protected com.bytedance.adsdk.ugeno.kg.gff mvp;
    protected jz rb;
    protected com.bytedance.adsdk.ugeno.kg.gff rlu;
    protected float rmu;
    private rb rz;

    /* renamed from: sg, reason: collision with root package name */
    protected FrameLayout f20104sg;
    protected com.bytedance.sdk.component.adexpress.kg.tw tw;
    protected long ud;
    private com.bytedance.sdk.component.adexpress.kg.sg uhw;
    protected float xdg;
    protected float zu;
    protected boolean dx = true;
    public SparseArray<gff.fxn> jz = new SparseArray<>();
    private String ij = "";
    private final com.bytedance.sdk.component.tw.tw yws = new com.bytedance.sdk.component.tw.tw("ugen_render_template") { // from class: com.bytedance.sdk.openadsdk.core.dgx.bh.hm.1
        @Override // java.lang.Runnable
        public void run() {
            hm hmVar = hm.this;
            hmVar.hm = hmVar.fxn();
            if (hm.this.ils != null) {
                hm hmVar2 = hm.this;
                hmVar2.ij = hmVar2.ils.getUgenTemplateErrorReason();
            } else {
                hm.this.ij = "expressView is null";
            }
            com.bytedance.sdk.openadsdk.core.zu.gff().post(hm.this.swx);
        }
    };
    private final Runnable swx = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgx.bh.hm.2
        @Override // java.lang.Runnable
        public void run() throws JSONException {
            if (hm.this.uhw != null) {
                hm hmVar = hm.this;
                hmVar.kg(hmVar.uhw);
            }
        }
    };
    private boolean qhf = false;
    protected AtomicBoolean dgx = new AtomicBoolean(false);

    static {
        if (rmu.fxn() != null) {
            ums = rmu.kg();
        }
    }

    public hm(Context context, jz jzVar, boolean z, fxn fxnVar, ViewGroup viewGroup) {
        this.kg = context;
        this.ke = z;
        this.fxn = new mvp(context);
        this.rb = jzVar;
        this.bh = fxnVar;
        this.f20104sg = new FrameLayout(context);
        if (viewGroup instanceof dx) {
            this.ils = (dx) viewGroup;
        }
        this.iwp = fxnVar.hm();
        JSONObject jSONObjectKg = kg();
        this.bx = jSONObjectKg;
        this.rz = new rb(this.kg, this.rb, this.iwp, jSONObjectKg);
    }

    private void jq() throws JSONException {
        com.bytedance.adsdk.ugeno.kg.gff<T> gffVarHm;
        if (this.gff == null) {
            return;
        }
        if (this.rb.cjr() && (gffVarHm = this.gff.hm("tvskip")) != 0) {
            gffVarHm.gff(8);
        }
        com.bytedance.adsdk.ugeno.kg.gff<T> gffVarHm2 = this.gff.hm("skip");
        if (gffVarHm2 != 0 && (gffVarHm2 instanceof com.bytedance.adsdk.ugeno.jq.hm.gff)) {
            if (!rlu.jt().rlu(String.valueOf(this.rb.xs())) || this.rb.fe() == 5 || this.rb.fe() == 6 || this.rb.va() == 3) {
                ((com.bytedance.adsdk.ugeno.jq.hm.gff) gffVarHm2).mvp("local://tt_close_btn");
                gffVarHm2.kg();
            }
        }
    }

    public com.bytedance.adsdk.ugeno.kg.gff bh() {
        com.bytedance.adsdk.ugeno.kg.gff<View> gffVar = this.gff;
        if (gffVar == null) {
            return null;
        }
        return gffVar.rb("PlayableComponent");
    }

    public void fxn(long j, long j2) {
    }

    public int hm() throws JSONException {
        this.fxn.fxn((ckl) this);
        this.fxn.fxn((xdg) this);
        com.bytedance.adsdk.ugeno.kg.gff<View> gffVarFxn = this.fxn.fxn(this.hm);
        this.gff = gffVarFxn;
        rb rbVar = this.rz;
        if (rbVar != null && gffVarFxn != null) {
            rbVar.fxn(gffVarFxn);
        }
        this.bh.rz().kg();
        this.bh.rz().gff();
        this.fxn.kg(this.bx);
        return 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.hm
    public void onvideoComplate() {
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hm
    public View rb() {
        return this.f20104sg;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.hm
    public void setSoundMute(boolean z) throws JSONException {
        com.bytedance.adsdk.ugeno.kg.gff<T> gffVarHm;
        com.bytedance.adsdk.ugeno.kg.gff<View> gffVar = this.gff;
        if (gffVar == null || (gffVarHm = gffVar.hm("mute")) == 0) {
            return;
        }
        if (z) {
            ((com.bytedance.adsdk.ugeno.jq.hm.gff) gffVarHm).mvp("local://tt_reward_full_mute");
        } else {
            ((com.bytedance.adsdk.ugeno.jq.hm.gff) gffVarHm).mvp("local://tt_reward_full_unmute");
        }
        gffVarHm.kg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.hm
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        if (this.gff == null) {
            return;
        }
        boolean z2 = i == 1;
        fxn(charSequence, z2, i2, z);
        kg(charSequence, z2, i2, z);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.hm
    public void setTimeUpdate(int i) {
    }

    public com.bytedance.adsdk.ugeno.kg.gff sg() {
        return null;
    }

    public com.bytedance.adsdk.ugeno.kg.gff tw() {
        com.bytedance.adsdk.ugeno.kg.gff<View> gffVar = this.gff;
        if (gffVar == null) {
            return null;
        }
        return gffVar.hm("video");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(com.bytedance.sdk.component.adexpress.kg.sg sgVar) throws JSONException {
        this.bh.rz().fxn();
        if (this.hm == null) {
            sgVar.fxn(133, "ugen template is null real reason is " + this.ij);
            return;
        }
        if (this.bx == null) {
            sgVar.fxn(133, "ugen data is null");
            return;
        }
        int iHm = hm();
        if (this.fxn.fxn()) {
            List<String> listKg = this.fxn.kg();
            if (listKg == null) {
                sgVar.fxn(138, "unknow widget");
                return;
            }
            sgVar.fxn(138, "unknow widget;" + listKg.toString());
            return;
        }
        if (iHm != 0) {
            sgVar.fxn(iHm, "ugen render fail");
            return;
        }
        if (this.gff == null) {
            sgVar.fxn(138, "ugen render error");
            return;
        }
        kg kgVar = new kg();
        this.hie = kgVar;
        kgVar.fxn(true);
        this.hie.fxn(gff());
        setSoundMute(this.ke);
        jq();
        com.bytedance.adsdk.ugeno.kg.gff gffVarTw = tw();
        this.mvp = gffVarTw;
        if (gffVarTw != null && (gffVarTw instanceof com.bytedance.sdk.openadsdk.core.dgx.kg.hm.kg)) {
            ((kg) this.hie).fxn((FrameLayout) ((com.bytedance.sdk.openadsdk.core.dgx.kg.hm.kg) gffVarTw).hm());
        }
        rb rbVar = this.rz;
        if (rbVar != null) {
            rbVar.fxn();
        }
        com.bytedance.adsdk.ugeno.kg.gff gffVarBh = bh();
        this.rlu = gffVarBh;
        if (gffVarBh != null && (gffVarBh instanceof com.bytedance.adsdk.ugeno.jq.kg.kg)) {
            ((kg) this.hie).kg((FrameLayout) gffVarBh.dgx());
        }
        if (ggo.gff(this.rb)) {
            com.bytedance.adsdk.ugeno.kg.gff gffVarSg = sg();
            if (gffVarSg instanceof com.bytedance.sdk.openadsdk.core.dgx.kg.kg.kg) {
                ((kg) this.hie).gff(((com.bytedance.sdk.openadsdk.core.dgx.kg.kg.kg) gffVarSg).hm());
            }
        }
        int iYws = this.gff.yws();
        int iSwx = this.gff.swx();
        this.f20104sg.removeAllViews();
        this.f20104sg.addView(this.gff.dgx(), new FrameLayout.LayoutParams(iYws, iSwx));
        float fGgo = this.bh.ggo();
        float fAx = this.bh.ax();
        float fKg = wc.kg(this.kg, fGgo);
        float fKg2 = wc.kg(this.kg, fAx);
        if (gff() != 7) {
            this.f20104sg.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        } else if (fAx <= 0.0f) {
            this.f20104sg.setLayoutParams(new FrameLayout.LayoutParams((int) fKg, -2));
        } else {
            this.f20104sg.setLayoutParams(new FrameLayout.LayoutParams((int) fKg, (int) fKg2));
        }
        if (fAx <= 0.0f || fGgo <= 0.0f) {
            this.f20104sg.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int iGff = wc.gff(this.kg, this.f20104sg.getMeasuredWidth());
            int iGff2 = wc.gff(this.kg, this.f20104sg.getMeasuredHeight());
            this.hie.fxn(iGff);
            this.hie.kg(iGff2);
        } else {
            this.hie.fxn(fGgo);
            this.hie.kg(fAx);
        }
        if (this.dgx.get()) {
            sgVar.fxn(137, "ugen render timeout");
        } else {
            this.fxn.fxn(this.gff, "renderDidFinish", new Object[0]);
            sgVar.fxn(this.f20104sg, this.hie);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.ckl
    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, bh.fxn fxnVar) {
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hm
    public int gff() {
        return this.rb.bfa();
    }

    public void fxn(jz jzVar, boolean z, fxn fxnVar, ViewGroup viewGroup) {
        this.rb = jzVar;
        this.bh = fxnVar;
        this.iwp = fxnVar.hm();
        this.bx = kg();
        if (viewGroup instanceof dx) {
            this.ils = (dx) viewGroup;
        }
        this.ke = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.kg.hm
    public void fxn(com.bytedance.sdk.component.adexpress.kg.sg sgVar) {
        this.uhw = sgVar;
        yws.kg(this.yws);
    }

    public JSONObject fxn() {
        return this.bh.gff();
    }

    public void fxn(boolean z) {
        this.dgx.set(z);
    }

    public void fxn(com.bytedance.sdk.component.adexpress.kg.tw twVar) {
        this.tw = twVar;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.jq.ckl cklVar) {
        this.jq = cklVar;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.widget.rb rbVar) {
        rb rbVar2 = this.rz;
        if (rbVar2 != null) {
            rbVar2.fxn(rbVar);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.ckl
    public void fxn(com.bytedance.adsdk.ugeno.core.rlu rluVar, ckl.kg kgVar, ckl.fxn fxnVar) {
        if (rluVar == null) {
            return;
        }
        if (rluVar.kg() == 1 || rluVar.kg() == 4) {
            fxn(rluVar);
        }
        if (rluVar.kg() == 10) {
            fxn(rluVar.gff());
        }
        if (kgVar == null || rluVar.hm() == null) {
            return;
        }
        kgVar.fxn(rluVar.hm());
    }

    private void fxn(JSONObject jSONObject) {
        com.bytedance.adsdk.ugeno.kg.gff<T> gffVarHm;
        if (this.gff == null || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("nodeId");
        if (TextUtils.isEmpty(strOptString2) || (gffVarHm = this.gff.hm(strOptString2)) == 0) {
            return;
        }
        if (TextUtils.equals(strOptString, "onShow")) {
            gffVarHm.gff(0);
        } else if (TextUtils.equals(strOptString, "onDismiss")) {
            gffVarHm.gff(8);
        }
    }

    private void fxn(com.bytedance.adsdk.ugeno.core.rlu rluVar) {
        int i;
        JSONObject jSONObjectHm;
        boolean zFxn;
        int i2;
        String str;
        rb rbVar;
        rb rbVar2;
        rb rbVar3;
        if (this.tw == null) {
            return;
        }
        String strOptString = rluVar.gff().optString("type");
        if ("swiperLeft".equals(strOptString) && (rbVar3 = this.rz) != null) {
            rbVar3.kg();
            return;
        }
        if ("swiperRight".equals(strOptString) && (rbVar2 = this.rz) != null) {
            rbVar2.gff();
            return;
        }
        i = 2;
        if (!"swiperClick".equals(strOptString) || (rbVar = this.rz) == null) {
            jSONObjectHm = null;
            zFxn = false;
            i2 = 0;
        } else {
            zFxn = rbVar.fxn(rluVar);
            jSONObjectHm = this.rz.hm();
            i2 = 2;
        }
        strOptString.getClass();
        switch (strOptString) {
            case "privacy":
                i = 7;
                break;
            case "feedback":
                i = 3;
                break;
            case "mute":
                i = 5;
                break;
            case "skip":
                i = 6;
                break;
            case "video":
                i = 4;
                break;
            case "creative":
                break;
            default:
                i = i2;
                break;
        }
        com.bytedance.adsdk.ugeno.kg.gff gffVarFxn = rluVar.fxn();
        xdg.fxn fxnVarFxn = new xdg.fxn().hm(this.zu).gff(this.ckl).kg(this.xdg).fxn(this.rmu).kg(this.je).fxn(this.ud).fxn(this.jz).fxn(rluVar.kg() != 1 || this.dx);
        if (gffVarFxn == null) {
            str = "";
        } else {
            str = gffVarFxn.ij() + "_" + gffVarFxn.ils();
        }
        this.tw.fxn(rluVar.fxn().dgx(), i, fxnVarFxn.fxn(str).kg(zFxn).kg(jSONObjectHm).fxn());
    }

    public JSONObject kg() {
        return this.bh.ci();
    }

    private void kg(CharSequence charSequence, boolean z, int i, boolean z2) {
        com.bytedance.adsdk.ugeno.kg.gff<T> gffVarHm;
        View viewDgx;
        com.bytedance.adsdk.ugeno.kg.gff<View> gffVar = this.gff;
        if (gffVar == null || (gffVarHm = gffVar.hm("skip")) == 0 || (viewDgx = gffVarHm.dgx()) == null) {
            return;
        }
        int i2 = 0;
        if (!z && !z2) {
            i2 = 8;
        }
        viewDgx.setVisibility(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    @Override // com.bytedance.adsdk.ugeno.core.xdg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(com.bytedance.adsdk.ugeno.kg.gff r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.dgx.bh.hm.fxn(com.bytedance.adsdk.ugeno.kg.gff, android.view.MotionEvent):void");
    }

    private void fxn(CharSequence charSequence, boolean z, int i, boolean z2) throws NumberFormatException {
        com.bytedance.adsdk.ugeno.kg.gff<T> gffVarHm;
        int i2;
        com.bytedance.adsdk.ugeno.kg.gff<View> gffVar = this.gff;
        if (gffVar == null || (gffVarHm = gffVar.hm(m.non0)) == 0) {
            return;
        }
        View viewDgx = gffVarHm.dgx();
        if (viewDgx instanceof TextView) {
            try {
                i2 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                com.bytedance.sdk.component.utils.dx.gff("UGenRender", "parse duration exception", charSequence);
                i2 = 0;
            }
            if (!z2 && i2 > 0 && !this.qhf) {
                viewDgx.setVisibility(0);
                if (!z && this.bh.fxn() && com.bytedance.sdk.component.adexpress.hm.bh.kg(this.bh.hm())) {
                    ((TextView) viewDgx).setText(String.format(com.bytedance.sdk.component.utils.jz.fxn(com.bytedance.sdk.component.adexpress.hm.fxn(), "tt_reward_full_skip"), Integer.valueOf(i)));
                    return;
                }
                if (!"open_ad".equals(this.bh.hm()) && this.bh.fxn()) {
                    this.qhf = true;
                    viewDgx.setVisibility(8);
                    return;
                } else {
                    ((TextView) viewDgx).setText(((Object) charSequence) + "s");
                    return;
                }
            }
            viewDgx.setVisibility(8);
        }
    }
}
