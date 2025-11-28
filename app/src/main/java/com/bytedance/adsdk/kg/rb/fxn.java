package com.bytedance.adsdk.kg.rb;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class fxn {
    public static com.bytedance.adsdk.kg.gff.fxn.rb fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(ke.fxn(jsonReader, sgVar));
            }
            jsonReader.endArray();
            ums.fxn(arrayList);
        } else {
            arrayList.add(new com.bytedance.adsdk.kg.sg.fxn(ud.kg(jsonReader, com.bytedance.adsdk.kg.bh.bh.fxn())));
        }
        return new com.bytedance.adsdk.kg.gff.fxn.rb(arrayList);
    }

    public static com.bytedance.adsdk.kg.gff.fxn.rlu<PointF, PointF> kg(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        jsonReader.beginObject();
        com.bytedance.adsdk.kg.gff.fxn.rb rbVarFxn = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn2 = null;
        boolean z = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "k":
                    rbVarFxn = fxn(jsonReader, sgVar);
                    break;
                case "x":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        kgVarFxn = hm.fxn(jsonReader, sgVar);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                case "y":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        kgVarFxn2 = hm.fxn(jsonReader, sgVar);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            sgVar.fxn("Lottie doesn't support expressions.");
        }
        return rbVarFxn != null ? rbVarFxn : new com.bytedance.adsdk.kg.gff.fxn.jq(kgVarFxn, kgVarFxn2);
    }
}
