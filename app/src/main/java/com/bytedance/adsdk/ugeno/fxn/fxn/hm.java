package com.bytedance.adsdk.ugeno.fxn.fxn;

import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.sg.fxn;
import com.bytedance.adsdk.ugeno.sg.tw;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class hm extends fxn {
    private static final float ckl;
    private static final float rmu;
    private static final float xdg;
    private static final float zu;
    private fxn.C0141fxn bh;
    private int dgx;
    private int gff;
    private int hie;
    private Paint hm;
    private float je;
    private float jq;
    private boolean mvp;
    private Path rb;
    private Path rlu;

    /* renamed from: sg */
    private int f19922sg;
    private int tw;

    static {
        float radians = (float) Math.toRadians(30.0d);
        zu = radians;
        ckl = (float) Math.tan(radians);
        xdg = (float) Math.cos(radians);
        rmu = (float) Math.sin(radians);
    }

    public hm(com.bytedance.adsdk.ugeno.kg.gff gffVar, JSONObject jSONObject) {
        super(gffVar, jSONObject);
        this.mvp = true;
        Paint paint = new Paint();
        this.hm = paint;
        paint.setAntiAlias(true);
        this.rb = new Path();
        this.jq = this.kg.jz();
        this.rlu = new Path();
    }

    private void gff(Canvas canvas) {
        LinearGradient linearGradient;
        try {
            if (this.kg.np() > 0.0f) {
                int i = this.hie;
                float f = ckl;
                float fNp = (i + (i * f)) * this.kg.np();
                this.rlu.reset();
                this.rlu.moveTo(fNp, 0.0f);
                int i2 = this.dgx;
                float f2 = fNp - (i2 * f);
                this.rlu.lineTo(f2, i2);
                this.rlu.lineTo(f2 + this.gff, this.dgx);
                this.rlu.lineTo(this.gff + fNp, 0.0f);
                this.rlu.close();
                float f3 = this.je;
                float f4 = xdg * f3;
                float f5 = f3 * rmu;
                if (!this.mvp || this.bh == null) {
                    int i3 = this.tw;
                    linearGradient = new LinearGradient(fNp, 0.0f, fNp + f4, f5, new int[]{i3, this.f19922sg, i3}, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    linearGradient = new LinearGradient(fNp, 0.0f, fNp + f4, f5, this.bh.kg, (float[]) null, Shader.TileMode.CLAMP);
                }
                this.hm.setShader(linearGradient);
                Path path = this.rb;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                canvas.drawPath(this.rlu, this.hm);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    @SuppressLint({"DrawAllocation"})
    public void fxn(Canvas canvas) {
        gff(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void kg() {
        this.gff = (int) tw.fxn(this.kg.dgx().getContext(), this.fxn.optInt("shineWidth", 30));
        String strOptString = this.fxn.optString("backgroundColor", "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))");
        String str = TextUtils.isEmpty(strOptString) ? "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))" : strOptString;
        if (str.startsWith("linear")) {
            this.bh = com.bytedance.adsdk.ugeno.sg.fxn.kg(str);
        } else {
            int iFxn = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str);
            this.f19922sg = iFxn;
            this.tw = com.bytedance.adsdk.ugeno.sg.fxn.fxn(iFxn, 32);
            this.mvp = false;
        }
        this.je = xdg * this.gff;
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void fxn(int i, int i2) {
        this.hie = i;
        this.dgx = i2;
        try {
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            Path path = this.rb;
            float f = this.jq;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void kg(Canvas canvas) {
        gff(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public List<PropertyValuesHolder> gff() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(hm(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
