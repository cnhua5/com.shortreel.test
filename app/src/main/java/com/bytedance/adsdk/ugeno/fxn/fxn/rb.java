package com.bytedance.adsdk.ugeno.fxn.fxn;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class rb extends fxn {
    private float bh;
    private Path dgx;
    private float gff;
    private Path hie;
    private float hm;
    private boolean jq;
    private Path mvp;
    private Paint rb;
    private PorterDuffXfermode rlu;

    /* renamed from: sg */
    private String f19923sg;
    private boolean tw;

    public rb(com.bytedance.adsdk.ugeno.kg.gff gffVar, JSONObject jSONObject) {
        super(gffVar, jSONObject);
        this.tw = true;
        this.jq = true;
        Paint paint = new Paint();
        this.rb = paint;
        paint.setAntiAlias(true);
        this.kg.dgx().setLayerType(2, null);
        this.rlu = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.hie = new Path();
        this.dgx = new Path();
        this.mvp = new Path();
        this.rb.setXfermode(this.rlu);
    }

    private void gff(Canvas canvas) {
        int iPjf;
        int iPjf2;
        if (this.kg.pjf() <= 0.0f) {
            this.rb.setXfermode(this.rlu);
            canvas.drawRect(0.0f, 0.0f, this.gff, this.hm, this.rb);
            return;
        }
        iPjf = (int) (this.gff * this.kg.pjf());
        iPjf2 = (int) (this.hm * this.kg.pjf());
        this.rb.setXfermode(this.rlu);
        String str = this.f19923sg;
        str.getClass();
        switch (str) {
            case "bottom":
                canvas.drawRect(0.0f, iPjf2, this.gff, this.hm, this.rb);
                break;
            case "center":
                this.hie.reset();
                this.dgx.reset();
                this.mvp.reset();
                Path.Direction direction = Path.Direction.CW;
                this.hie.addCircle(this.gff / 2.0f, this.hm / 2.0f, iPjf, direction);
                Path path = this.dgx;
                float f = this.gff;
                path.addRect(f / 2.0f, 0.0f, f, this.hm, direction);
                Path path2 = this.dgx;
                Path path3 = this.hie;
                Path.Op op = Path.Op.DIFFERENCE;
                path2.op(path3, op);
                this.mvp.addRect(0.0f, 0.0f, this.gff / 2.0f, this.hm, direction);
                this.mvp.op(this.hie, op);
                canvas.drawPath(this.dgx, this.rb);
                canvas.drawPath(this.mvp, this.rb);
                break;
            case "top":
                canvas.drawRect(0.0f, 0.0f, this.gff, this.hm - iPjf2, this.rb);
                break;
            case "left":
                canvas.drawRect(0.0f, 0.0f, this.gff - iPjf, this.hm, this.rb);
                break;
            case "right":
                canvas.drawRect(iPjf, 0.0f, this.gff, this.hm, this.rb);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void fxn(Canvas canvas) {
        gff(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void kg() {
        this.bh = (float) this.fxn.optDouble("start", AudioStats.AUDIO_AMPLITUDE_NONE);
        this.f19923sg = this.fxn.optString("direction", "center");
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void fxn(int i, int i2) {
        if (i > 0 && this.tw) {
            this.gff = i;
            this.tw = false;
        }
        if (i2 <= 0 || !this.jq) {
            return;
        }
        this.hm = i2;
        this.jq = false;
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void kg(Canvas canvas) {
        gff(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public List<PropertyValuesHolder> gff() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(hm(), this.bh, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
