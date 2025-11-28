package com.bytedance.sdk.component.adexpress.dynamic.hm;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.component.adexpress.dynamic.rb.dgx;
import com.thinkup.expressad.foundation.o0.oo0;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class sg {
    private String bh;
    public int fxn;
    public JSONObject gff;
    private bh hm;
    public String kg;
    private rb rb;

    public sg(rb rbVar) {
        this.rb = rbVar;
        this.fxn = rbVar.fxn();
        this.kg = rbVar.gff();
        this.gff = rbVar.rb().afz();
        this.bh = rbVar.hm();
        if (com.bytedance.sdk.component.adexpress.hm.gff() == 1) {
            this.hm = rbVar.sg();
        } else {
            this.hm = rbVar.rb();
        }
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            this.hm = rbVar.rb();
        }
    }

    private boolean fa() {
        return (com.bytedance.sdk.component.adexpress.hm.kg() && (this.rb.kg().contains("logo-union") || this.rb.kg().contains("logounion") || this.rb.kg().contains("logoad"))) || "logo-union".equals(this.rb.kg()) || "logounion".equals(this.rb.kg()) || "logoad".equals(this.rb.kg());
    }

    private boolean ibh() {
        if (com.bytedance.sdk.component.adexpress.hm.kg()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.kg) && this.kg.contains("adx:")) || dgx.kg();
    }

    public String afz() {
        return this.hm.nu();
    }

    public int ax() {
        return this.hm.gff();
    }

    public int bfa() {
        return this.hm.qu();
    }

    public int bgy() {
        return this.hm.an();
    }

    public String bh() {
        return this.fxn == 0 ? !TextUtils.isEmpty(this.kg) ? this.kg : this.gff.optString(com.bytedance.sdk.component.adexpress.hm.sg.gff(com.bytedance.sdk.component.adexpress.hm.fxn())) : "";
    }

    public String bx() {
        return this.hm.qhf();
    }

    public int ci() {
        return this.hm.kg();
    }

    public float ckl() {
        return this.hm.dgx();
    }

    public int deg() {
        return this.hm.zc();
    }

    public String dgx() {
        return this.fxn == 1 ? this.kg : "";
    }

    public boolean dx() {
        return this.hm.jch();
    }

    public String ei() {
        return this.hm.swx();
    }

    public String fe() {
        return this.hm.gb();
    }

    public String fqt() {
        return this.hm.vkm();
    }

    public boolean fsb() {
        return this.hm.bmc();
    }

    public int fxn() {
        return (int) this.hm.zu();
    }

    public double gaw() {
        return this.hm.yws();
    }

    public int gff() {
        return (int) this.hm.ckl();
    }

    public double ggo() {
        return this.hm.tw();
    }

    public String gs() {
        return this.hm.uhw();
    }

    public String hb() {
        return this.hm.ax();
    }

    public String hie() {
        int i = this.fxn;
        return (i == 2 || i == 13) ? this.kg : "";
    }

    public int hm() {
        return (int) this.hm.xdg();
    }

    public int ig() {
        return this.hm.uz();
    }

    public int ij() {
        return this.hm.jq();
    }

    public int ils() {
        return this.hm.hm();
    }

    public boolean iwp() {
        return this.hm.kee();
    }

    public int je() {
        return this.hm.qx();
    }

    public int jq() {
        int iTw = tw();
        if (iTw == 4) {
            return 17;
        }
        return iTw == 3 ? GravityCompat.END : GravityCompat.START;
    }

    public int jz() {
        return this.hm.ps();
    }

    public long ke() {
        return this.hm.ul();
    }

    public boolean kee() {
        return this.hm.fqm();
    }

    public int kg() {
        return (int) this.hm.rmu();
    }

    public String kwc() {
        return this.hm.ggo();
    }

    public boolean kwn() {
        return this.hm.ci();
    }

    public boolean ln() {
        return this.hm.rlu();
    }

    public boolean mcr() {
        return this.hm.bmc();
    }

    public int mve() {
        String strQhf = this.hm.qhf();
        if ("skip-with-time-skip-btn".equals(this.rb.kg()) || "skip".equals(this.rb.kg()) || TextUtils.equals("skip-with-countdowns-skip-btn", this.rb.kg())) {
            return 6;
        }
        if (!"skip-with-time-countdown".equals(this.rb.kg()) && !"skip-with-time".equals(this.rb.kg())) {
            if (this.fxn == 10 && TextUtils.equals(this.hm.wc(), "click")) {
                return 5;
            }
            if (fa() && ibh()) {
                return 0;
            }
            if (fa()) {
                return 7;
            }
            if ("feedback-dislike".equals(this.rb.kg())) {
                return 3;
            }
            if (!TextUtils.isEmpty(strQhf) && !strQhf.equals("none")) {
                if (strQhf.equals("video") || (this.rb.fxn() == 7 && TextUtils.equals(strQhf, Constants.NORMAL))) {
                    return (com.bytedance.sdk.component.adexpress.hm.kg() && this.rb.rb() != null && this.rb.rb().jg()) ? 11 : 4;
                }
                if (strQhf.equals(Constants.NORMAL)) {
                    return 1;
                }
                return (strQhf.equals(oo0.oo0m) || "slide".equals(this.hm.wc())) ? 2 : 0;
            }
        }
        return 0;
    }

    public String mvp() {
        return this.bh;
    }

    public boolean ncz() {
        return this.hm.oot();
    }

    public int np() {
        return this.hm.on();
    }

    public int pjf() {
        return this.hm.hx();
    }

    public int ps() {
        return this.hm.sg();
    }

    public boolean qhf() {
        return this.hm.ncz();
    }

    public double qn() {
        return this.hm.ij();
    }

    public float rb() {
        return this.hm.je();
    }

    public double rlu() throws NumberFormatException {
        if (this.fxn == 11) {
            try {
                return !com.bytedance.sdk.component.adexpress.hm.kg() ? (int) r0 : Double.parseDouble(this.kg);
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    public float rmu() {
        return this.hm.mvp();
    }

    public String rns() {
        return this.hm.yx();
    }

    public int rz() {
        return this.hm.rb();
    }

    public int sg() {
        return fxn(this.hm.iwp());
    }

    public String swx() {
        return this.hm.wc();
    }

    public int tw() {
        String strUms = this.hm.ums();
        if ("left".equals(strUms)) {
            return 17;
        }
        if ("center".equals(strUms)) {
            return 4;
        }
        return "right".equals(strUms) ? 3 : 2;
    }

    public int ud() {
        return this.hm.lu();
    }

    public String uhw() {
        return this.hm.izz();
    }

    public String ums() {
        return this.hm.bx();
    }

    public int uws() {
        return this.hm.ils();
    }

    public int vts() {
        return this.hm.oox();
    }

    public int wc() {
        return this.hm.bgy();
    }

    public int xdg() {
        return fxn(this.hm.ke());
    }

    public int xtn() {
        return this.hm.lz();
    }

    public String yws() {
        return this.hm.hie();
    }

    public int zk() {
        return this.hm.bfa();
    }

    public int zn() {
        return fxn(this.hm.jz());
    }

    public double zu() {
        return this.hm.ud();
    }

    public int zz() {
        return this.hm.rz();
    }

    public static float[] kg(String str) {
        String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",");
        return (strArrSplit == null || strArrSplit.length != 4) ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : new float[]{Float.parseFloat(strArrSplit[0]), Float.parseFloat(strArrSplit[1]), Float.parseFloat(strArrSplit[2]), Float.parseFloat(strArrSplit[3])};
    }

    public void fxn(float f) {
        this.hm.fxn(f);
    }

    public static int fxn(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str)) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        if (str.equals("transparent")) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (str.startsWith("rgba") && (strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",")) != null) {
            try {
                if (strArrSplit.length == 4) {
                    return (((int) ((Float.parseFloat(strArrSplit[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(strArrSplit[0])) << 16) | (((int) Float.parseFloat(strArrSplit[1])) << 8) | ((int) Float.parseFloat(strArrSplit[2]));
                }
            } catch (NumberFormatException unused) {
                return 0;
            }
        }
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public boolean fxn(int i) {
        rb rbVar = this.rb;
        if (rbVar == null) {
            return false;
        }
        if (i == 1) {
            this.hm = rbVar.sg();
        } else {
            this.hm = rbVar.rb();
        }
        return this.hm != null;
    }
}
