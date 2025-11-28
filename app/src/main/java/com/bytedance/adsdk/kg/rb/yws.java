package com.bytedance.adsdk.kg.rb;

import android.graphics.Path;
import android.util.JsonReader;
import java.io.IOException;
import java.util.Collections;

/* loaded from: classes3.dex */
class yws {
    public static com.bytedance.adsdk.kg.gff.kg.ckl fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        com.bytedance.adsdk.kg.gff.fxn.hm hmVar = null;
        String strNextString = null;
        com.bytedance.adsdk.kg.gff.fxn.fxn fxnVarSg = null;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        int iNextInt = 1;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "fillEnabled":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "c":
                    fxnVarSg = hm.sg(jsonReader, sgVar);
                    break;
                case "o":
                    hmVar = hm.kg(jsonReader, sgVar);
                    break;
                case "r":
                    iNextInt = jsonReader.nextInt();
                    break;
                case "hd":
                    zNextBoolean2 = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (hmVar == null) {
            hmVar = new com.bytedance.adsdk.kg.gff.fxn.hm(Collections.singletonList(new com.bytedance.adsdk.kg.sg.fxn(100)));
        }
        return new com.bytedance.adsdk.kg.gff.kg.ckl(strNextString, zNextBoolean, iNextInt == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, fxnVarSg, hmVar, zNextBoolean2);
    }
}
