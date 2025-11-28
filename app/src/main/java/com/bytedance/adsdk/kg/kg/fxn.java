package com.bytedance.adsdk.kg.kg;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.adsdk.kg.gff;
import com.bytedance.adsdk.kg.gff.sg;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class fxn {
    private final AssetManager hm;
    private gff rb;
    private final sg<String> fxn = new sg<>();
    private final Map<sg<String>, Typeface> kg = new HashMap();
    private final Map<String, Typeface> gff = new HashMap();
    private String bh = ".ttf";

    public fxn(Drawable.Callback callback, gff gffVar) {
        this.rb = gffVar;
        if (callback instanceof View) {
            this.hm = ((View) callback).getContext().getAssets();
        } else {
            this.hm = null;
        }
    }

    private Typeface kg(com.bytedance.adsdk.kg.gff.gff gffVar) {
        Typeface typefaceCreateFromAsset;
        String strFxn = gffVar.fxn();
        Typeface typeface = this.gff.get(strFxn);
        if (typeface != null) {
            return typeface;
        }
        String strGff = gffVar.gff();
        String strKg = gffVar.kg();
        gff gffVar2 = this.rb;
        if (gffVar2 != null) {
            typefaceCreateFromAsset = gffVar2.fxn(strFxn, strGff, strKg);
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = this.rb.fxn(strFxn);
            }
        } else {
            typefaceCreateFromAsset = null;
        }
        gff gffVar3 = this.rb;
        if (gffVar3 != null && typefaceCreateFromAsset == null) {
            String strKg2 = gffVar3.kg(strFxn, strGff, strKg);
            if (strKg2 == null) {
                strKg2 = this.rb.kg(strFxn);
            }
            if (strKg2 != null) {
                try {
                    typefaceCreateFromAsset = Typeface.createFromAsset(this.hm, strKg2);
                } catch (Throwable unused) {
                    typefaceCreateFromAsset = Typeface.DEFAULT;
                }
            }
        }
        if (gffVar.hm() != null) {
            return gffVar.hm();
        }
        if (typefaceCreateFromAsset == null) {
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(this.hm, "fonts/" + strFxn + this.bh);
            } catch (Throwable unused2) {
                typefaceCreateFromAsset = Typeface.DEFAULT;
            }
        }
        this.gff.put(strFxn, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    public void fxn(gff gffVar) {
        this.rb = gffVar;
    }

    public void fxn(String str) {
        this.bh = str;
    }

    public Typeface fxn(com.bytedance.adsdk.kg.gff.gff gffVar) {
        this.fxn.fxn(gffVar.fxn(), gffVar.gff());
        Typeface typeface = this.kg.get(this.fxn);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceFxn = fxn(kg(gffVar), gffVar.gff());
        this.kg.put(this.fxn, typefaceFxn);
        return typefaceFxn;
    }

    private Typeface fxn(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
