package com.bytedance.adsdk.kg.rb;

import android.util.JsonReader;
import java.io.IOException;

/* loaded from: classes3.dex */
class rb {
    public static com.bytedance.adsdk.kg.gff.kg.fxn fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        com.bytedance.adsdk.kg.gff.kg.fxn fxnVar = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.kg.gff.kg.fxn fxnVarKg = kg(jsonReader, sgVar);
                    if (fxnVarKg != null) {
                        fxnVar = fxnVarKg;
                    }
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        return fxnVar;
    }

    private static com.bytedance.adsdk.kg.gff.kg.fxn kg(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.kg.gff.kg.fxn fxnVar = null;
        while (true) {
            boolean z = false;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                if (strNextName.equals("v")) {
                    if (z) {
                        fxnVar = new com.bytedance.adsdk.kg.gff.kg.fxn(hm.fxn(jsonReader, sgVar));
                    } else {
                        jsonReader.skipValue();
                    }
                } else if (!strNextName.equals("ty")) {
                    jsonReader.skipValue();
                } else if (jsonReader.nextInt() == 0) {
                    z = true;
                }
            }
            jsonReader.endObject();
            return fxnVar;
        }
    }
}
