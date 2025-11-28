package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.bytedance.adsdk.ugeno.core.mvp;
import com.bytedance.adsdk.ugeno.hm.bh;
import com.bytedance.adsdk.ugeno.hm.jq;
import com.bytedance.adsdk.ugeno.sg.tw;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class kg extends com.bytedance.adsdk.ugeno.kg.fxn<com.bytedance.adsdk.ugeno.bh.kg> implements com.bytedance.adsdk.ugeno.bh.gff {
    private int asy;
    private int bmc;
    private float cj;
    private boolean ctw;
    private int gb;
    private float ib;
    private String iqs;
    private float izz;
    private float jch;
    private boolean jg;
    private float jt;
    private float lu;
    private float mq;
    private JSONArray nu;
    private int on;
    private boolean oox;
    private String op;
    private float opx;
    private int pek;
    private float qx;
    private float rhk;
    private boolean rp;
    private boolean ta;
    private int ul;
    private boolean um;
    private boolean vkm;
    private String zc;

    public kg(Context context) {
        super(context);
        this.bmc = 0;
        this.vkm = true;
        this.oox = true;
        this.jt = 500.0f;
        this.cj = 2000.0f;
        this.op = "slide";
        this.zc = TtmlNode.TEXT_EMPHASIS_MARK_DOT;
        this.qx = 8.0f;
        this.jch = 8.0f;
        this.lu = 50.0f;
        this.opx = 90.0f;
        this.jg = false;
        this.on = Color.parseColor("#666666");
        this.gb = Color.parseColor("#ffffff");
        this.iqs = "row";
        this.ib = 1.0f;
        this.rhk = 0.0f;
        this.mq = 0.0f;
        this.izz = 0.0f;
        this.ul = 0;
        this.pek = 0;
        this.um = true;
        this.ta = false;
        this.ctw = true;
        float fFxn = tw.fxn(this.kg, 8.0f);
        this.qx = fFxn;
        this.jch = fFxn;
    }

    private void fe() throws JSONException {
        for (int i = 0; i < ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn.size(); i++) {
            com.bytedance.adsdk.ugeno.kg.gff<View> gffVar = ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn.get(i);
            if (gffVar != null) {
                mvp mvpVar = new mvp(this.kg);
                fxn(mvpVar);
                mvpVar.fxn(this.yx);
                ((com.bytedance.adsdk.ugeno.bh.kg) this.rb).fxn((com.bytedance.adsdk.ugeno.bh.kg) mvpVar.fxn(gffVar.ax(), this.hm, (JSONObject) null));
            }
        }
    }

    private void fqt() {
        List<com.bytedance.adsdk.ugeno.kg.gff<View>> list = ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn;
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.adsdk.ugeno.kg.gff<View> gffVar = ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn.get(0);
        if (this.nu == null) {
            return;
        }
        for (int i = 0; i < this.nu.length(); i++) {
            mvp mvpVar = new mvp(this.kg);
            fxn(mvpVar);
            mvpVar.fxn(this.yx);
            try {
                JSONObject jSONObjectOptJSONObject = this.nu.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        this.hm.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.hm.put("$item", jSONObjectOptJSONObject);
                    }
                    ((com.bytedance.adsdk.ugeno.bh.kg) this.rb).fxn((com.bytedance.adsdk.ugeno.bh.kg) mvpVar.fxn(gffVar.ax(), this.hm, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private int ln() {
        if (this.ul == 1) {
            List<com.bytedance.adsdk.ugeno.kg.gff<View>> list = ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
        JSONArray jSONArray = this.nu;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    private void sg(int i) {
        if (this.hx == null) {
            return;
        }
        if (this.asy == 0 && i == ln() - 1) {
            this.hx.fxn("SwiperView://reloop", 1);
            Log.d("BaseSwiper", "onPageSelected: reloop monitor FIRST_TO_LAST");
        }
        if (this.asy == ln() - 1 && i == 0) {
            this.hx.fxn("SwiperView://reloop", 0);
            Log.d("BaseSwiper", "onPageSelected: reloop monitor LAST_TO_FIRST");
        }
    }

    private void tw(int i) {
        jq jqVar = this.hx;
        if (jqVar == null) {
            return;
        }
        jqVar.fxn("SwiperView://slide", Integer.valueOf(this.asy), Integer.valueOf(i), Integer.valueOf(!this.rp ? 1 : 0));
    }

    public void gff() throws Resources.NotFoundException {
        ((com.bytedance.adsdk.ugeno.bh.kg) this.rb).rlu(((com.bytedance.adsdk.ugeno.bh.kg) this.rb).getCurrentItem() + 1);
    }

    public void hm() throws Resources.NotFoundException {
        ((com.bytedance.adsdk.ugeno.bh.kg) this.rb).rlu(((com.bytedance.adsdk.ugeno.bh.kg) this.rb).getCurrentItem() - 1);
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public View fxn() {
        com.bytedance.adsdk.ugeno.bh.kg kgVar = new com.bytedance.adsdk.ugeno.bh.kg(this.kg);
        this.rb = kgVar;
        kgVar.fxn((hm) this);
        return this.rb;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.fxn, com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException, Resources.NotFoundException {
        super.kg();
        ((com.bytedance.adsdk.ugeno.bh.kg) this.rb).gff((int) this.jt).rb(this.ta).fxn(this.zc).fxn(this.qx).kg(this.jch).gff(this.lu).hm(this.opx).kg(this.iqs).fxn(this.bmc).kg().hm(this.vkm).fxn(this.oox).kg((int) this.jt).hm((int) this.cj).kg(this.um).gff(this.jg).bh(this.on).rb(this.gb).tw((int) this.mq).jq((int) this.izz).sg((int) this.rhk).rb(this.ib).gff(this.op).rlu(this.pek);
        ((com.bytedance.adsdk.ugeno.bh.kg) this.rb).setOnPageChangeListener(this);
        if (this.ul == 1) {
            fe();
        } else {
            fqt();
        }
        ((com.bytedance.adsdk.ugeno.bh.kg) this.rb).gff();
    }

    @Override // com.bytedance.adsdk.ugeno.kg.fxn
    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar) {
        if (gffVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn.add(gffVar);
    }

    @Override // com.bytedance.adsdk.ugeno.kg.fxn
    public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, ViewGroup.LayoutParams layoutParams) {
        if (gffVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.kg.fxn) this).fxn.add(gffVar);
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void fxn(String str, String str2) {
        super.fxn(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        switch (str) {
            case "startIndex":
                this.pek = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0);
                break;
            case "indicatorColor":
                this.on = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2, this.on);
                break;
            case "indicatorStyle":
                this.zc = str2;
                break;
            case "indicatorWidth":
                this.qx = tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 8.0f));
                break;
            case "indicatorHeight":
                this.jch = tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 8.0f));
                break;
            case "nextMargin":
                this.izz = tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f));
                break;
            case "driveMode":
                this.ul = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0);
                break;
            case "effect":
                this.op = str2;
                break;
            case "direction":
                if (TextUtils.equals(str2, "vertical")) {
                    this.bmc = 1;
                    break;
                } else {
                    this.bmc = 0;
                    break;
                }
            case "disableOnInteraction":
                this.ta = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, false);
                break;
            case "indicator":
                this.jg = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, false);
                break;
            case "indicatorX":
                this.lu = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 50.0f);
                break;
            case "indicatorY":
                this.opx = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 90.0f);
                break;
            case "previousMargin":
                this.mq = tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f));
                break;
            case "loop":
                this.vkm = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, true);
                break;
            case "delay":
                this.cj = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 2000.0f);
                break;
            case "speed":
                this.jt = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 500.0f);
                break;
            case "indicatorDirection":
                this.iqs = str2;
                break;
            case "allowTouchMove":
                this.um = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, true);
                break;
            case "pageCount":
                this.ib = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 1.0f);
                break;
            case "pageMargin":
                this.rhk = tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.gb = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2, this.gb);
                break;
            case "autoplay":
                this.oox = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, true);
                break;
            case "dataList":
                this.nu = com.bytedance.adsdk.ugeno.sg.kg.fxn(str2, (JSONArray) null);
                break;
        }
    }

    public void fxn(int i) throws Resources.NotFoundException {
        if (((com.bytedance.adsdk.ugeno.bh.kg) this.rb).getCurrentItem() != i) {
            ((com.bytedance.adsdk.ugeno.bh.kg) this.rb).rlu(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.bh.gff
    public void fxn(boolean z, int i, float f, int i2) {
        Log.d("BaseSwiper", "onPageScrolled: loop=" + z + "; position=" + i + "; positionOffset=" + f + "; positionOffsetPixels=" + i2);
        fxn(z, i, f);
    }

    @Override // com.bytedance.adsdk.ugeno.bh.gff
    public void fxn(boolean z, int i, int i2, boolean z2, boolean z3) {
        if (this.asy != i) {
            sg(i);
            tw(i);
            this.asy = i;
        }
        Log.d("BaseSwiper", "onPageSelected: loop=" + z + "; position=" + i + "; loopPosition=" + i2 + "; isFirst=" + z2 + "; isLast=" + z3);
    }

    @Override // com.bytedance.adsdk.ugeno.bh.gff
    public void fxn(boolean z, int i) {
        if (i == 0) {
            if (!z) {
                this.ctw = true;
            }
            this.rp = false;
        } else if (i == 1) {
            this.rp = true;
        }
        Log.d("BaseSwiper", "onPageScrollStateChanged: loop=" + z + "; state=" + i);
    }

    private void fxn(boolean z, int i, float f) {
        if (this.hx != null && !z && i == ln() - 1 && f == 0.0f && this.ctw) {
            this.hx.fxn("SwiperView://finish", new Object[0]);
            Log.d("BaseSwiper", "onPageScrolled: finish monitor");
            this.ctw = false;
        }
    }

    private void fxn(mvp mvpVar) {
        if (this.ta) {
            mvpVar.fxn(new com.bytedance.adsdk.ugeno.core.rb() { // from class: com.bytedance.adsdk.ugeno.kg.1
                @Override // com.bytedance.adsdk.ugeno.core.rb
                public void fxn(com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, List<bh.fxn> list) {
                    if ((TextUtils.equals(str, "tap") || TextUtils.equals(str, "slide") || TextUtils.equals(str, "touchStart") || TextUtils.equals(str, "touchEnd")) && ((com.bytedance.adsdk.ugeno.kg.gff) kg.this).rb != null) {
                        ((com.bytedance.adsdk.ugeno.bh.kg) ((com.bytedance.adsdk.ugeno.kg.gff) kg.this).rb).bh();
                    }
                }
            });
        }
    }
}
