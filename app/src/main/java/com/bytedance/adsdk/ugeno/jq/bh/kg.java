package com.bytedance.adsdk.ugeno.jq.bh;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.adjust.sdk.Constants;
import com.bytedance.adsdk.ugeno.kg.gff;
import com.bytedance.adsdk.ugeno.sg.tw;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class kg extends gff<fxn> {
    protected int bmc;
    private int cj;
    protected String fxn;
    private boolean gb;

    @Deprecated
    private float ib;

    @Deprecated
    private float iqs;
    private float izz;

    @Deprecated
    private TextUtils.TruncateAt jch;
    private float jg;
    private int jt;
    private TextUtils.TruncateAt lu;
    private float mq;
    private float nu;
    private int on;
    private float oox;
    private int op;
    private float opx;
    private int qx;
    private float rhk;
    private float vkm;
    private int zc;

    public kg(Context context) {
        super(context);
        this.bmc = ViewCompat.MEASURED_STATE_MASK;
        this.vkm = 12.0f;
        this.oox = -1.0f;
        this.cj = Integer.MAX_VALUE;
        this.zc = GravityCompat.START;
        this.lu = TextUtils.TruncateAt.END;
        this.opx = -1.0f;
        this.jg = 400.0f;
    }

    private int ckl(String str) {
        str.getClass();
        switch (str) {
            case "center":
                return 17;
            case "center_vertical":
                return 16;
            case "left":
                return 3;
            case "right":
                return 5;
            case "center_horizontal":
                return 1;
            default:
                return 3;
        }
    }

    private void hm() {
        ((fxn) this.rb).setLineSpacing(0.0f, this.opx);
    }

    private void jq() {
        float f = this.opx;
        if (f <= 3.0f) {
            ((fxn) this.rb).setLineSpacing(0.0f, f);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int iRound = Math.round(tw.fxn(this.kg, (f - (this.vkm * 1.2f)) / 2.0f));
            int paddingTop = ((fxn) this.rb).getPaddingTop() + iRound;
            int paddingBottom = ((fxn) this.rb).getPaddingBottom() + iRound;
            T t = this.rb;
            ((fxn) t).setPadding(((fxn) t).getPaddingLeft(), paddingTop, ((fxn) this.rb).getPaddingRight(), paddingBottom);
            ((fxn) this.rb).setLineHeight(Math.round(tw.fxn(this.kg, this.opx)));
        }
    }

    private TextUtils.TruncateAt mvp(String str) {
        str.getClass();
        switch (str) {
            case "center":
                this.jch = TextUtils.TruncateAt.MIDDLE;
                break;
            case "end":
                this.jch = TextUtils.TruncateAt.END;
                break;
            case "start":
                this.jch = TextUtils.TruncateAt.START;
                break;
            default:
                this.jch = null;
                break;
        }
        return this.jch;
    }

    private TextUtils.TruncateAt rlu(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    private int xdg(String str) {
        str.getClass();
        switch (str) {
            case "underline":
                return 8;
            case "strikethrough":
                return 16;
            case "none":
            default:
                return Integer.MAX_VALUE;
        }
    }

    private int zu(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1178781136) {
            return str.equals("italic") ? 2 : 0;
        }
        if (iHashCode != -1039745817) {
            return (iHashCode == 3029637 && str.equals("bold")) ? 1 : 0;
        }
        str.equals(Constants.NORMAL);
        return 0;
    }

    public void dgx(String str) {
        this.fxn = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals(AbstractJsonLexerKt.NULL, str)) {
            this.fxn = "";
        }
        ((fxn) this.rb).setText(this.fxn);
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    /* renamed from: gff, reason: merged with bridge method [inline-methods] */
    public fxn fxn() {
        fxn fxnVar = new fxn(this.kg);
        fxnVar.fxn(this);
        return fxnVar;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException {
        super.kg();
        if (TextUtils.equals(AbstractJsonLexerKt.NULL, this.fxn)) {
            this.fxn = "";
        }
        dgx(this.fxn);
        ((fxn) this.rb).setTextSize(1, this.vkm);
        ((fxn) this.rb).setTextColor(this.bmc);
        ((fxn) this.rb).setLines(this.op);
        ((fxn) this.rb).setMaxLines(this.cj);
        ((fxn) this.rb).setGravity(this.zc);
        ((fxn) this.rb).setIncludeFontPadding(false);
        ((fxn) this.rb).setMinTextSize(tw.fxn(this.kg, this.oox));
        fxn(this.qx);
        if (ci()) {
            fxn(this.lu);
        } else {
            fxn(this.jch);
        }
        if (this.opx > 0.0f) {
            if (ci()) {
                jq();
            } else {
                hm();
            }
        }
        int i = Build.VERSION.SDK_INT;
        ((fxn) this.rb).setBreakStrategy(0);
        if (!ci()) {
            ((fxn) this.rb).setShadowLayer(this.mq, this.iqs, this.ib, this.on);
        } else if (this.gb) {
            if (this.mq <= 0.0f) {
                this.mq = 1.0E-5f;
            }
            ((fxn) this.rb).setShadowLayer(this.mq, this.nu, this.rhk, this.on);
        }
        int i2 = this.jt;
        if (i2 == 1) {
            ((fxn) this.rb).setTypeface(Typeface.DEFAULT, i2);
        } else if (i >= 28) {
            ((fxn) this.rb).setTypeface(Typeface.create(Typeface.DEFAULT, (int) this.jg, i2 == 2));
        } else if (this.jg >= 500.0f) {
            ((fxn) this.rb).setTypeface(Typeface.DEFAULT, 1);
        }
        if (tw.fxn(this.kg, this.vkm) > 0.0f) {
            ((fxn) this.rb).setLetterSpacing(this.izz / tw.fxn(this.kg, this.vkm));
        }
    }

    public void fxn(int i) {
        this.qx = i;
        if (i == Integer.MAX_VALUE) {
            return;
        }
        ((fxn) this.rb).setPaintFlags(i);
    }

    public void fxn(TextUtils.TruncateAt truncateAt) {
        if (truncateAt == null) {
            return;
        }
        ((fxn) this.rb).setEllipsize(truncateAt);
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void fxn(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.fxn(str, str2);
        str.getClass();
        switch (str) {
            case "shadowRadius":
            case "shadowBlur":
                this.mq = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case "shadowColor":
                this.on = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2);
                this.gb = true;
                break;
            case "shadowOffsetX":
                this.nu = tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f));
                break;
            case "shadowOffsetY":
                this.rhk = tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f));
                break;
            case "textAlign":
                this.zc = ckl(str2);
                break;
            case "textColor":
                this.bmc = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2);
                break;
            case "textStyle":
                this.jt = zu(str2);
                break;
            case "textSize":
                this.vkm = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case "textDecoration":
                this.qx = xdg(str2);
                break;
            case "shadowDx":
                this.iqs = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case "shadowDy":
                this.ib = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case "fontWeight":
                float fFxn = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, -1.0f);
                this.jg = fFxn;
                if (fFxn < 1.0f || fFxn > 1000.0f) {
                    this.jg = 400.0f;
                    break;
                }
                break;
            case "lineHeight":
                this.opx = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 1.0f);
                break;
            case "text":
                this.fxn = str2;
                break;
            case "lines":
                this.op = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0);
                break;
            case "ellipsis":
                this.lu = rlu(str2);
                break;
            case "minTextSize":
                this.oox = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, -1.0f);
                break;
            case "maxLines":
                int iFxn = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, Integer.MAX_VALUE);
                this.cj = iFxn > 0 ? iFxn : Integer.MAX_VALUE;
                break;
            case "ellipsize":
                this.jch = mvp(str2);
                break;
            case "letterSpacing":
                this.izz = tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f));
                break;
        }
    }
}
