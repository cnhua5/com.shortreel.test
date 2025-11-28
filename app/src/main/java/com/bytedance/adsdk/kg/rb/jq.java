package com.bytedance.adsdk.kg.rb;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.kg.gff.kg;
import java.io.IOException;

/* loaded from: classes3.dex */
public class jq implements ei<com.bytedance.adsdk.kg.gff.kg> {
    public static final jq fxn = new jq();

    private jq() {
    }

    @Override // com.bytedance.adsdk.kg.rb.ei
    /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.kg.gff.kg kg(JsonReader jsonReader, float f) throws IOException {
        kg.fxn fxnVar = kg.fxn.CENTER;
        jsonReader.beginObject();
        kg.fxn fxnVar2 = fxnVar;
        String strNextString = null;
        String strNextString2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        int iNextInt = 0;
        int iFxn = 0;
        int iFxn2 = 0;
        boolean zNextBoolean = true;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "f":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "j":
                    int iNextInt2 = jsonReader.nextInt();
                    fxnVar2 = kg.fxn.CENTER;
                    if (iNextInt2 <= fxnVar2.ordinal() && iNextInt2 >= 0) {
                        fxnVar2 = kg.fxn.values()[iNextInt2];
                        break;
                    } else {
                        break;
                    }
                    break;
                case "s":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "t":
                    strNextString = jsonReader.nextString();
                    break;
                case "fc":
                    iFxn = ud.fxn(jsonReader);
                    break;
                case "lh":
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    break;
                case "ls":
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    break;
                case "of":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ps":
                    jsonReader.beginArray();
                    PointF pointF3 = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
                    jsonReader.endArray();
                    pointF = pointF3;
                    break;
                case "sc":
                    iFxn2 = ud.fxn(jsonReader);
                    break;
                case "sw":
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    break;
                case "sz":
                    jsonReader.beginArray();
                    PointF pointF4 = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
                    jsonReader.endArray();
                    pointF2 = pointF4;
                    break;
                case "tr":
                    iNextInt = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.bytedance.adsdk.kg.gff.kg(strNextString, strNextString2, fNextDouble, fxnVar2, iNextInt, fNextDouble2, fNextDouble3, iFxn, iFxn2, fNextDouble4, zNextBoolean, pointF, pointF2);
    }
}
