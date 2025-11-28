package com.bytedance.adsdk.kg.rb;

import android.util.JsonReader;
import com.bytedance.adsdk.kg.gff.kg.ud;
import java.io.IOException;

/* loaded from: classes3.dex */
class zk {
    public static com.bytedance.adsdk.kg.gff.kg.ud fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        String strNextString = null;
        ud.fxn fxnVarFxn = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn2 = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn3 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "e":
                    kgVarFxn2 = hm.fxn(jsonReader, sgVar, false);
                    break;
                case "m":
                    fxnVarFxn = ud.fxn.fxn(jsonReader.nextInt());
                    break;
                case "o":
                    kgVarFxn3 = hm.fxn(jsonReader, sgVar, false);
                    break;
                case "s":
                    kgVarFxn = hm.fxn(jsonReader, sgVar, false);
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
        return new com.bytedance.adsdk.kg.gff.kg.ud(strNextString, fxnVarFxn, kgVarFxn, kgVarFxn2, kgVarFxn3, zNextBoolean);
    }
}
