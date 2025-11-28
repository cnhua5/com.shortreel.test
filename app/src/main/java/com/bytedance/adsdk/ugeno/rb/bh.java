package com.bytedance.adsdk.ugeno.rb;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.kg.fxn;
import com.bytedance.adsdk.ugeno.rb.rb;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class bh extends com.bytedance.adsdk.ugeno.kg.fxn<rb> {
    private int bmc;
    private int cj;
    private int jt;
    private int oox;
    private int vkm;

    public static class fxn extends fxn.C0140fxn {
        public float ax;
        public int ci;
        public int ggo;
        public int ij;
        public int ils;
        public int ke;
        public float mve;
        public int rz;
        public float zn;

        public fxn(com.bytedance.adsdk.ugeno.kg.fxn fxnVar) {
            super(fxnVar);
            this.ke = 1;
            this.mve = 0.0f;
            this.zn = 0.0f;
            this.ggo = -1;
            this.ax = -1.0f;
            this.ci = -1;
            this.rz = -1;
            this.ils = ViewCompat.MEASURED_SIZE_MASK;
            this.ij = ViewCompat.MEASURED_SIZE_MASK;
        }

        private float gff(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        private float hm(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return -1.0f;
            }
        }

        private float kg(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:4:0x0010  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private int rb(java.lang.String r8) {
            /*
                r7 = this;
                r8.getClass()
                int r0 = r8.hashCode()
                r1 = 4
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                r6 = -1
                switch(r0) {
                    case -1881872635: goto L3e;
                    case -1720785339: goto L33;
                    case -1364013995: goto L28;
                    case 1384876188: goto L1d;
                    case 1744442261: goto L12;
                    default: goto L10;
                }
            L10:
                r8 = r6
                goto L48
            L12:
                java.lang.String r0 = "flex_end"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L1b
                goto L10
            L1b:
                r8 = r1
                goto L48
            L1d:
                java.lang.String r0 = "flex_start"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L26
                goto L10
            L26:
                r8 = r2
                goto L48
            L28:
                java.lang.String r0 = "center"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L31
                goto L10
            L31:
                r8 = r3
                goto L48
            L33:
                java.lang.String r0 = "baseline"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L3c
                goto L10
            L3c:
                r8 = r4
                goto L48
            L3e:
                java.lang.String r0 = "stretch"
                boolean r8 = r8.equals(r0)
                if (r8 != 0) goto L47
                goto L10
            L47:
                r8 = r5
            L48:
                switch(r8) {
                    case 0: goto L50;
                    case 1: goto L4f;
                    case 2: goto L4e;
                    case 3: goto L4d;
                    case 4: goto L4c;
                    default: goto L4b;
                }
            L4b:
                return r6
            L4c:
                return r4
            L4d:
                return r5
            L4e:
                return r3
            L4f:
                return r2
            L50:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.rb.bh.fxn.rb(java.lang.String):int");
        }

        @Override // com.bytedance.adsdk.ugeno.kg.fxn.C0140fxn
        public String toString() {
            return "LayoutParams{mWidth=" + this.fxn + ", mHeight=" + this.kg + ", mMargin=" + this.rb + ", mMarginLeft=" + this.bh + ", mMarginRight=" + this.f19934sg + ", mMarginTop=" + this.tw + ", mMarginBottom=" + this.jq + ", mParams=" + this.bx + ", mOrder=" + this.ke + ", mFlexGrow=" + this.mve + ", mFlexShrink=" + this.zn + ", mAlignSelf=" + this.ggo + ", mFlexBasisPercent=" + this.ax + ", mMinWidth=" + this.ci + ", mMinHeight=" + this.rz + ", mMaxWidth=" + this.ils + ", mMaxHeight=" + this.ij + "} " + super.toString();
        }

        @Override // com.bytedance.adsdk.ugeno.kg.fxn.C0140fxn
        public void fxn(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.fxn(context, str, str2);
            str.getClass();
            switch (str) {
                case "flexBasisPercent":
                    this.ax = hm(str2);
                    break;
                case "order":
                    this.ke = fxn(str2);
                    break;
                case "flexShrink":
                    this.zn = gff(str2);
                    break;
                case "flexGrow":
                    this.mve = kg(str2);
                    break;
                case "alignSelf":
                    this.ggo = rb(str2);
                    break;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.kg.fxn.C0140fxn
        /* renamed from: kg, reason: merged with bridge method [inline-methods] */
        public rb.fxn fxn() {
            rb.fxn fxnVar = new rb.fxn((int) this.fxn, (int) this.kg);
            ((ViewGroup.MarginLayoutParams) fxnVar).leftMargin = (int) this.bh;
            ((ViewGroup.MarginLayoutParams) fxnVar).rightMargin = (int) this.f19934sg;
            ((ViewGroup.MarginLayoutParams) fxnVar).topMargin = (int) this.tw;
            ((ViewGroup.MarginLayoutParams) fxnVar).bottomMargin = (int) this.jq;
            fxnVar.gff(this.ke);
            fxnVar.hm(this.ggo);
            fxnVar.fxn(this.mve);
            fxnVar.kg(this.zn);
            fxnVar.gff(this.ax);
            return fxnVar;
        }

        private int fxn(String str) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return 1;
            }
        }
    }

    public bh(Context context) {
        super(context);
    }

    private int ckl(String str) {
        switch (str.hashCode()) {
            case -1881872635:
                str.equals("stretch");
                return 5;
            case -1364013995:
                return str.equals("center") ? 2 : 5;
            case -932331738:
                return str.equals("space_around") ? 4 : 5;
            case 1384876188:
                return str.equals("flex_start") ? 0 : 5;
            case 1682480591:
                return str.equals("space_between") ? 3 : 5;
            case 1744442261:
                return str.equals("flex_end") ? 1 : 5;
            default:
                return 5;
        }
    }

    private int mvp(String str) {
        str.getClass();
        return !str.equals("wrap") ? 0 : 1;
    }

    private int rlu(String str) {
        str.getClass();
        switch (str) {
            case "center":
                return 2;
            case "space_around":
                return 4;
            case "space_between":
                return 3;
            case "flex_end":
                return 1;
            default:
                return 0;
        }
    }

    private int zu(String str) {
        switch (str.hashCode()) {
            case -1881872635:
                str.equals("stretch");
                return 4;
            case -1720785339:
                return str.equals("baseline") ? 3 : 4;
            case -1364013995:
                return str.equals("center") ? 2 : 4;
            case 1384876188:
                return str.equals("flex_start") ? 0 : 4;
            case 1744442261:
                return str.equals("flex_end") ? 1 : 4;
            default:
                return 4;
        }
    }

    public int dgx(String str) {
        str.getClass();
        switch (str) {
            case "column_reverse":
                return 3;
            case "column":
                return 2;
            case "row_reverse":
                return 1;
            default:
                return 0;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    /* renamed from: gff, reason: merged with bridge method [inline-methods] */
    public rb fxn() {
        rb rbVar = new rb(this.kg);
        rbVar.fxn(this);
        return rbVar;
    }

    @Override // com.bytedance.adsdk.ugeno.kg.fxn
    public fxn.C0140fxn hie() {
        return new fxn(this);
    }

    @Override // com.bytedance.adsdk.ugeno.kg.fxn, com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException {
        super.kg();
        ((rb) this.rb).setFlexDirection(this.bmc);
        ((rb) this.rb).setFlexWrap(this.vkm);
        ((rb) this.rb).setJustifyContent(this.oox);
        ((rb) this.rb).setAlignItems(this.jt);
        ((rb) this.rb).setAlignContent(this.cj);
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void fxn(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.fxn(str, str2);
        str.getClass();
        switch (str) {
            case "alignItems":
                this.jt = zu(str2);
                break;
            case "flexDirection":
                this.bmc = dgx(str2);
                break;
            case "alignContent":
                this.cj = ckl(str2);
                break;
            case "flexWrap":
                this.vkm = mvp(str2);
                break;
            case "justifyContent":
                this.oox = rlu(str2);
                break;
        }
    }
}
