package com.bytedance.adsdk.ugeno.fxn.fxn;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class kg extends fxn {
    private Paint bh;
    private int gff;
    private int hm;
    private int rb;

    public kg(com.bytedance.adsdk.ugeno.kg.gff gffVar, JSONObject jSONObject) {
        super(gffVar, jSONObject);
        Paint paint = new Paint();
        this.bh = paint;
        paint.setAntiAlias(true);
    }

    private void gff(Canvas canvas) {
        try {
            if (this.kg.deg() > 0.0f) {
                this.bh.setColor(this.gff);
                this.bh.setAlpha((int) ((1.0f - this.kg.deg()) * 255.0f));
                ((ViewGroup) this.kg.dgx().getParent()).setClipChildren(true);
                canvas.drawCircle(this.hm, this.rb, Math.min(r0, r2) * 2 * this.kg.deg(), this.bh);
            }
        } catch (Throwable th) {
            Log.d("BaseEffectWrapper", "ripple animation error " + th.getMessage());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void fxn(Canvas canvas) {
        gff(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void kg() {
        this.gff = com.bytedance.adsdk.ugeno.sg.fxn.fxn(this.fxn.optString("backgroundColor"), -1);
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.fxn.fxn
    public void fxn(int i, int i2) {
        this.hm = i / 2;
        this.rb = i2 / 2;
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
