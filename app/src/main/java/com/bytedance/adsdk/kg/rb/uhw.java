package com.bytedance.adsdk.kg.rb;

import android.util.JsonReader;
import com.bytedance.adsdk.kg.gff.kg.jq;
import java.io.IOException;

/* loaded from: classes3.dex */
class uhw {
    public static com.bytedance.adsdk.kg.gff.kg.jq fxn(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        jq.fxn fxnVarFxn = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mm":
                    fxnVarFxn = jq.fxn.fxn(jsonReader.nextInt());
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.kg.gff.kg.jq(strNextString, fxnVarFxn, zNextBoolean);
    }
}
