package com.bytedance.adsdk.ugeno.fxn.fxn;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class gff extends fxn {
    private View bh;
    private Matrix dgx;
    private String gff;
    private LinearGradient hie;
    private float hm;
    private PorterDuffXfermode jq;
    private float rb;

    /* renamed from: sg */
    private Paint f19921sg;
    private Paint tw;

    public gff(com.bytedance.adsdk.ugeno.kg.gff gffVar, JSONObject jSONObject) {
        super(gffVar, jSONObject);
        this.bh = this.kg.dgx();
        Paint paint = new Paint();
        this.f19921sg = paint;
        paint.setAntiAlias(true);
        this.bh.setLayerType(2, null);
        this.jq = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.tw = new Paint();
        this.dgx = new Matrix();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void gff(Canvas canvas) {
        try {
            if (this.kg.xtn() <= 0.0f) {
                this.f19921sg.setXfermode(this.jq);
                canvas.drawRect(0.0f, 0.0f, this.hm, this.rb, this.f19921sg);
                return;
            }
            int iXtn = (int) (this.hm * this.kg.xtn());
            int iXtn2 = (int) (this.rb * this.kg.xtn());
            this.f19921sg.setXfermode(this.jq);
            String str = this.gff;
            switch (str.hashCode()) {
                case -1383228885:
                    if (str.equals("bottom")) {
                        float f = iXtn2;
                        canvas.drawRect(0.0f, f, this.hm, this.rb, this.f19921sg);
                        this.dgx.setTranslate(0.0f, f);
                        this.hie.setLocalMatrix(this.dgx);
                        this.tw.setShader(this.hie);
                        if (this.kg.xtn() <= 1.0f && this.kg.xtn() > 0.9f) {
                            this.tw.setAlpha((int) (255.0f - (this.kg.xtn() * 255.0f)));
                        }
                        canvas.drawRect(0.0f, 0.0f, this.hm, f, this.tw);
                        break;
                    }
                    break;
                case 115029:
                    if (str.equals("top")) {
                        float f2 = iXtn2;
                        canvas.drawRect(0.0f, 0.0f, this.hm, this.rb - f2, this.f19921sg);
                        this.dgx.setTranslate(0.0f, this.rb - f2);
                        this.hie.setLocalMatrix(this.dgx);
                        this.tw.setShader(this.hie);
                        if (this.kg.xtn() <= 1.0f && this.kg.xtn() > 0.9f) {
                            this.tw.setAlpha((int) (255.0f - (this.kg.xtn() * 255.0f)));
                        }
                        float f3 = this.hm;
                        float f4 = this.rb;
                        canvas.drawRect(f3, f4, 0.0f, f4 - f2, this.tw);
                        break;
                    }
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        float f5 = iXtn;
                        canvas.drawRect(0.0f, 0.0f, this.hm - f5, this.rb, this.f19921sg);
                        this.dgx.setTranslate(this.hm - f5, 0.0f);
                        this.hie.setLocalMatrix(this.dgx);
                        this.tw.setShader(this.hie);
                        if (this.kg.xtn() <= 1.0f && this.kg.xtn() > 0.9f) {
                            this.tw.setAlpha((int) (255.0f - (this.kg.xtn() * 255.0f)));
                        }
                        float f6 = this.hm;
                        canvas.drawRect(f6, this.rb, f6 - f5, 0.0f, this.tw);
                        break;
                    }
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        float f7 = iXtn;
                        canvas.drawRect(f7, 0.0f, this.hm, this.rb, this.f19921sg);
                        this.dgx.setTranslate(f7, this.rb);
                        this.hie.setLocalMatrix(this.dgx);
                        this.tw.setShader(this.hie);
                        if (this.kg.xtn() <= 1.0f && this.kg.xtn() > 0.9f) {
                            this.tw.setAlpha((int) (255.0f - (this.kg.xtn() * 255.0f)));
                        }
                        canvas.drawRect(0.0f, 0.0f, f7, this.rb, this.tw);
                        break;
                    }
                    break;
            }
        } catch (Throwable th) {
            Log.e("BaseEffectWrapper", th.getMessage());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void fxn(Canvas canvas) {
        gff(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void kg() {
        this.gff = this.fxn.optString("direction", "left");
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void fxn(int i, int i2) {
        this.hm = i;
        this.rb = i2;
        String str = this.gff;
        str.getClass();
        switch (str) {
            case "bottom":
                this.hie = new LinearGradient(0.0f, -this.rb, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "top":
                this.hie = new LinearGradient(0.0f, this.rb, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "left":
                this.hie = new LinearGradient(this.hm, 0.0f, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "right":
                this.hie = new LinearGradient(-this.hm, 0.0f, 0.0f, this.rb, 0, -1, Shader.TileMode.CLAMP);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void kg(Canvas canvas) {
        gff(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public List<PropertyValuesHolder> gff() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PropertyValuesHolder.ofFloat("rubIn", 0.0f, 1.0f));
        arrayList.add(PropertyValuesHolder.ofFloat(com.bytedance.adsdk.ugeno.fxn.rb.ALPHA.kg(), 0.0f, 1.0f));
        return arrayList;
    }
}
