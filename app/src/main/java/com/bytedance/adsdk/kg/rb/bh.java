package com.bytedance.adsdk.kg.rb;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* loaded from: classes3.dex */
class bh {
    public static com.bytedance.adsdk.kg.gff.kg.kg fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar, int i) throws IOException {
        boolean z = i == 3;
        boolean zNextBoolean = false;
        String strNextString = null;
        com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> rluVarKg = null;
        com.bytedance.adsdk.kg.gff.fxn.bh bhVarGff = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "d":
                    if (jsonReader.nextInt() != 3) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case "p":
                    rluVarKg = fxn.kg(jsonReader, sgVar);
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
        return new com.bytedance.adsdk.kg.gff.kg.kg(strNextString, rluVarKg, bhVarGff, z, zNextBoolean);
    }
}
