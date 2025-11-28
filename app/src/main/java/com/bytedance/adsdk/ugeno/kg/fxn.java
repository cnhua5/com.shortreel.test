package com.bytedance.adsdk.ugeno.kg;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.sg.tw;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class fxn<E extends ViewGroup> extends gff {
    protected List<gff<View>> fxn;

    public fxn(Context context) {
        this(context, null);
    }

    public void fxn(gff gffVar) {
        if (gffVar == null) {
            return;
        }
        this.fxn.add(gffVar);
        View viewDgx = gffVar.dgx();
        if (viewDgx != null) {
            ((ViewGroup) this.rb).addView(viewDgx);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public gff gff(String str) {
        gff<T> gffVarBh;
        if (!TextUtils.isEmpty(str) && hie(str) != null) {
            return this;
        }
        for (gff<View> gffVar : this.fxn) {
            if (gffVar != null && (gffVarBh = gffVar.bh(str)) != 0) {
                return gffVarBh;
            }
        }
        return null;
    }

    public C0140fxn hie() {
        return new C0140fxn(this);
    }

    public List<gff<View>> jq() {
        return this.fxn;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException {
        super.kg();
    }

    public fxn(Context context, fxn fxnVar) {
        super(context, fxnVar);
        this.fxn = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public gff kg(String str) {
        gff<T> gffVarRb;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.mvp)) {
            return this;
        }
        for (gff<View> gffVar : this.fxn) {
            if (gffVar != null && (gffVarRb = gffVar.rb(str)) != 0) {
                return gffVarRb;
            }
        }
        return null;
    }

    public void fxn(gff gffVar, ViewGroup.LayoutParams layoutParams) {
        if (gffVar == null) {
            return;
        }
        this.fxn.add(gffVar);
        View viewDgx = gffVar.dgx();
        if (viewDgx != null) {
            ((ViewGroup) this.rb).addView(viewDgx, layoutParams);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public gff fxn(String str) {
        gff<T> gffVarHm;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.dgx)) {
            return this;
        }
        for (gff<View> gffVar : this.fxn) {
            if (gffVar != null && (gffVarHm = gffVar.hm(str)) != 0) {
                return gffVarHm;
            }
        }
        return null;
    }

    /* renamed from: com.bytedance.adsdk.ugeno.kg.fxn$fxn */
    public static class C0140fxn {
        protected float bh;
        protected ViewGroup.LayoutParams bx;
        protected boolean ckl;
        protected float dgx;
        protected boolean dx;
        protected float hie;
        protected boolean iwp;
        protected boolean je;
        protected float jq;
        protected boolean jz;
        protected float mvp;
        protected float rb;
        protected float rlu;
        protected boolean rmu;

        /* renamed from: sg */
        protected float f19934sg;
        protected float tw;
        protected boolean ud;
        protected fxn uhw;
        protected boolean ums;
        protected boolean xdg;
        protected float zu;
        protected float fxn = -2.0f;
        protected float kg = -2.0f;
        protected float gff = 0.0f;
        protected float hm = 0.0f;

        public C0140fxn(fxn fxnVar) {
            this.uhw = fxnVar;
        }

        public void fxn(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            str.getClass();
            switch (str) {
                case "paddingLeft":
                    this.dgx = tw.fxn(context, str2);
                    this.xdg = true;
                    break;
                case "minWidth":
                    this.gff = tw.fxn(context, str2);
                    break;
                case "height":
                    if (!TextUtils.equals(str2, "match_parent")) {
                        if (!TextUtils.equals(str2, "wrap_content")) {
                            this.kg = tw.fxn(context, str2);
                            break;
                        } else {
                            this.kg = -2.0f;
                            break;
                        }
                    } else {
                        this.kg = -1.0f;
                        break;
                    }
                case "margin":
                    this.rb = tw.fxn(context, str2);
                    break;
                case "marginTop":
                    this.tw = tw.fxn(context, str2);
                    this.iwp = true;
                    break;
                case "padding":
                    this.hie = tw.fxn(context, str2);
                    this.ckl = true;
                    break;
                case "marginBottom":
                    this.jq = tw.fxn(context, str2);
                    this.jz = true;
                    break;
                case "minHeight":
                    this.hm = tw.fxn(context, str2);
                    break;
                case "paddingTop":
                    this.mvp = tw.fxn(context, str2);
                    this.je = true;
                    break;
                case "width":
                    if (!TextUtils.equals(str2, "match_parent")) {
                        if (!TextUtils.equals(str2, "wrap_content")) {
                            this.fxn = tw.fxn(context, str2);
                            break;
                        } else {
                            this.fxn = -2.0f;
                            break;
                        }
                    } else {
                        this.fxn = -1.0f;
                        break;
                    }
                case "paddingBottom":
                    this.zu = tw.fxn(context, str2);
                    this.ud = true;
                    break;
                case "paddingRight":
                    this.rlu = tw.fxn(context, str2);
                    this.rmu = true;
                    break;
                case "marginRight":
                    this.f19934sg = tw.fxn(context, str2);
                    this.ums = true;
                    break;
                case "marginLeft":
                    this.bh = tw.fxn(context, str2);
                    this.dx = true;
                    break;
            }
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.fxn + ", mHeight=" + this.kg + ", mMargin=" + this.rb + ", mMarginLeft=" + this.bh + ", mMarginRight=" + this.f19934sg + ", mMarginTop=" + this.tw + ", mMarginBottom=" + this.jq + ", mParams=" + this.bx + AbstractJsonLexerKt.END_OBJ;
        }

        public ViewGroup.LayoutParams fxn() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) this.fxn, (int) this.kg);
            marginLayoutParams.leftMargin = (int) (this.dx ? this.bh : this.rb);
            marginLayoutParams.rightMargin = (int) (this.ums ? this.f19934sg : this.rb);
            marginLayoutParams.topMargin = (int) (this.iwp ? this.tw : this.rb);
            marginLayoutParams.bottomMargin = (int) (this.jz ? this.jq : this.rb);
            return marginLayoutParams;
        }
    }
}
