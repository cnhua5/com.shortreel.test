package com.bytedance.adsdk.kg.rb;

import android.util.JsonReader;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes3.dex */
class swx {
    public static com.bytedance.adsdk.kg.gff.kg.xdg fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "it":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.kg.gff.kg.gff gffVarFxn = tw.fxn(jsonReader, sgVar);
                        if (gffVarFxn != null) {
                            arrayList.add(gffVarFxn);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.kg.gff.kg.xdg(strNextString, arrayList, zNextBoolean);
    }
}
