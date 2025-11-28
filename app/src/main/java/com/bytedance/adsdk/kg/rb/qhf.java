package com.bytedance.adsdk.kg.rb;

import android.util.JsonReader;
import java.io.IOException;

/* loaded from: classes3.dex */
class qhf {
    public static com.bytedance.adsdk.kg.gff.kg.rmu fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.kg.gff.fxn.tw twVarRb = null;
        int iNextInt = 0;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ks":
                    twVarRb = hm.rb(jsonReader, sgVar);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "ind":
                    iNextInt = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.kg.gff.kg.rmu(strNextString, iNextInt, twVarRb, zNextBoolean);
    }
}
