package com.bytedance.adsdk.kg.rb;

import android.util.JsonReader;
import java.io.IOException;

/* loaded from: classes3.dex */
public class kg {
    public static com.bytedance.adsdk.kg.gff.fxn.dgx fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.kg.gff.fxn.dgx dgxVarKg = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("a")) {
                dgxVarKg = kg(jsonReader, sgVar);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return dgxVarKg == null ? new com.bytedance.adsdk.kg.gff.fxn.dgx(null, null, null, null) : dgxVarKg;
    }

    private static com.bytedance.adsdk.kg.gff.fxn.dgx kg(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.kg.gff.fxn.fxn fxnVarSg = null;
        com.bytedance.adsdk.kg.gff.fxn.fxn fxnVarSg2 = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "t":
                    kgVarFxn2 = hm.fxn(jsonReader, sgVar);
                    break;
                case "fc":
                    fxnVarSg = hm.sg(jsonReader, sgVar);
                    break;
                case "sc":
                    fxnVarSg2 = hm.sg(jsonReader, sgVar);
                    break;
                case "sw":
                    kgVarFxn = hm.fxn(jsonReader, sgVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.kg.gff.fxn.dgx(fxnVarSg, fxnVarSg2, kgVarFxn, kgVarFxn2);
    }
}
