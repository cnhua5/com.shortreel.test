package com.bytedance.adsdk.kg.rb;

import android.util.JsonReader;
import java.io.IOException;

/* loaded from: classes3.dex */
class ci {
    public static com.bytedance.adsdk.kg.gff.kg.mvp fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn2 = null;
        com.bytedance.adsdk.kg.gff.fxn.mvp mvpVarFxn = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "c":
                    kgVarFxn = hm.fxn(jsonReader, sgVar, false);
                    break;
                case "o":
                    kgVarFxn2 = hm.fxn(jsonReader, sgVar, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "tr":
                    mvpVarFxn = gff.fxn(jsonReader, sgVar);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.kg.gff.kg.mvp(strNextString, kgVarFxn, kgVarFxn2, mvpVarFxn, zNextBoolean);
    }
}
