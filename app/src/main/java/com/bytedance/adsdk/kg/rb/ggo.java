package com.bytedance.adsdk.kg.rb;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.kg.gff.kg.hie;
import java.io.IOException;

/* loaded from: classes3.dex */
class ggo {
    public static com.bytedance.adsdk.kg.gff.kg.hie fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar, int i) throws IOException {
        boolean zNextBoolean = false;
        boolean z = i == 3;
        String strNextString = null;
        hie.fxn fxnVarFxn = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn = null;
        com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> rluVarKg = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn2 = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn3 = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn4 = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn5 = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn6 = null;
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
                case "r":
                    kgVarFxn2 = hm.fxn(jsonReader, sgVar, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ir":
                    kgVarFxn3 = hm.fxn(jsonReader, sgVar);
                    break;
                case "is":
                    kgVarFxn5 = hm.fxn(jsonReader, sgVar, false);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "or":
                    kgVarFxn4 = hm.fxn(jsonReader, sgVar);
                    break;
                case "os":
                    kgVarFxn6 = hm.fxn(jsonReader, sgVar, false);
                    break;
                case "pt":
                    kgVarFxn = hm.fxn(jsonReader, sgVar, false);
                    break;
                case "sy":
                    fxnVarFxn = hie.fxn.fxn(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.kg.gff.kg.hie(strNextString, fxnVarFxn, kgVarFxn, rluVarKg, kgVarFxn2, kgVarFxn3, kgVarFxn4, kgVarFxn5, kgVarFxn6, zNextBoolean, z);
    }
}
