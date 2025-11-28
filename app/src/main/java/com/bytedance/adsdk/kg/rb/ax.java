package com.bytedance.adsdk.kg.rb;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* loaded from: classes3.dex */
class ax {
    public static com.bytedance.adsdk.kg.gff.kg.dgx fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> rluVarKg = null;
        com.bytedance.adsdk.kg.gff.fxn.bh bhVarGff = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "p":
                    rluVarKg = fxn.kg(jsonReader, sgVar);
                    break;
                case "r":
                    kgVarFxn = hm.fxn(jsonReader, sgVar);
                    break;
                case "s":
                    bhVarGff = hm.gff(jsonReader, sgVar);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.kg.gff.kg.dgx(strNextString, rluVarKg, bhVarGff, kgVarFxn, zNextBoolean);
    }
}
