package com.bytedance.adsdk.kg.rb;

import android.util.JsonReader;
import java.io.IOException;

/* loaded from: classes3.dex */
public class dgx {
    private com.bytedance.adsdk.kg.gff.fxn.fxn fxn;
    private com.bytedance.adsdk.kg.gff.fxn.kg gff;
    private com.bytedance.adsdk.kg.gff.fxn.kg hm;
    private com.bytedance.adsdk.kg.gff.fxn.kg kg;
    private com.bytedance.adsdk.kg.gff.fxn.kg rb;

    private void kg(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("v")) {
                strNextString.getClass();
                switch (strNextString) {
                    case "Distance":
                        this.hm = hm.fxn(jsonReader, sgVar);
                        break;
                    case "Opacity":
                        this.kg = hm.fxn(jsonReader, sgVar, false);
                        break;
                    case "Direction":
                        this.gff = hm.fxn(jsonReader, sgVar, false);
                        break;
                    case "Shadow Color":
                        this.fxn = hm.sg(jsonReader, sgVar);
                        break;
                    case "Softness":
                        this.rb = hm.fxn(jsonReader, sgVar);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else if (strNextName.equals("nm")) {
                strNextString = jsonReader.nextString();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    public hie fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        com.bytedance.adsdk.kg.gff.fxn.kg kgVar;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVar2;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVar3;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVar4;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    kg(jsonReader, sgVar);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        com.bytedance.adsdk.kg.gff.fxn.fxn fxnVar = this.fxn;
        if (fxnVar == null || (kgVar = this.kg) == null || (kgVar2 = this.gff) == null || (kgVar3 = this.hm) == null || (kgVar4 = this.rb) == null) {
            return null;
        }
        return new hie(fxnVar, kgVar, kgVar2, kgVar3, kgVar4);
    }
}
