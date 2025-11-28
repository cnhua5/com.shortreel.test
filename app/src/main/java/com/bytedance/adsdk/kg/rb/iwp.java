package com.bytedance.adsdk.kg.rb;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.bytedance.adsdk.kg.gff.gff.rb;
import com.thinkup.expressad.om.o.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class iwp {

    /* renamed from: com.bytedance.adsdk.kg.rb.iwp$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] fxn;

        static {
            int[] iArr = new int[rb.kg.values().length];
            fxn = iArr;
            try {
                iArr[rb.kg.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                fxn[rb.kg.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static com.bytedance.adsdk.kg.gff.gff.rb fxn(com.bytedance.adsdk.kg.sg sgVar) {
        Rect rectHm = sgVar.hm();
        List list = Collections.EMPTY_LIST;
        return new com.bytedance.adsdk.kg.gff.gff.rb(list, sgVar, "__container", -1L, rb.fxn.PRE_COMP, -1L, null, list, new com.bytedance.adsdk.kg.gff.fxn.mvp(), 0, 0, 0, 0.0f, 0.0f, rectHm.width(), rectHm.height(), null, null, list, rb.kg.NONE, null, false, null, null);
    }

    public static com.bytedance.adsdk.kg.gff.gff.rb fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        Float f;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        rb.kg kgVar = rb.kg.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.beginObject();
        rb.kg kgVar2 = kgVar;
        String strNextString = null;
        com.bytedance.adsdk.kg.gff.fxn.mvp mvpVarFxn = null;
        com.bytedance.adsdk.kg.gff.fxn.hie hieVarBh = null;
        com.bytedance.adsdk.kg.gff.fxn.dgx dgxVarFxn = null;
        com.bytedance.adsdk.kg.gff.fxn.kg kgVarFxn = null;
        com.bytedance.adsdk.kg.gff.kg.fxn fxnVarFxn = null;
        hie hieVarFxn = null;
        float fNextDouble = 0.0f;
        float fSg = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        long jNextInt = 0;
        long jNextInt2 = -1;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int color = 0;
        boolean zNextBoolean = false;
        float fNextDouble5 = 1.0f;
        String strNextString2 = "UNSET";
        String strNextString3 = null;
        rb.fxn fxnVar = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "parent":
                    jNextInt2 = jsonReader.nextInt();
                    break;
                case "shapes":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.kg.gff.kg.gff gffVarFxn = tw.fxn(jsonReader, sgVar);
                        if (gffVarFxn != null) {
                            arrayList2.add(gffVarFxn);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case "h":
                    fNextDouble3 = (float) (jsonReader.nextDouble() * com.bytedance.adsdk.kg.bh.bh.fxn());
                    break;
                case "t":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("a")) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                dgxVarFxn = kg.fxn(jsonReader, sgVar);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (!strNextName2.equals("d")) {
                            jsonReader.skipValue();
                        } else {
                            hieVarBh = hm.bh(jsonReader, sgVar);
                        }
                    }
                    jsonReader.endObject();
                    break;
                case "w":
                    fNextDouble2 = (float) (jsonReader.nextDouble() * com.bytedance.adsdk.kg.bh.bh.fxn());
                    break;
                case "cl":
                    strNextString3 = jsonReader.nextString();
                    break;
                case "ef":
                    jsonReader.beginArray();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.getClass();
                            if (strNextName3.equals("nm")) {
                                arrayList3.add(jsonReader.nextString());
                            } else if (!strNextName3.equals("ty")) {
                                jsonReader.skipValue();
                            } else {
                                int iNextInt3 = jsonReader.nextInt();
                                if (iNextInt3 == 29) {
                                    fxnVarFxn = rb.fxn(jsonReader, sgVar);
                                } else if (iNextInt3 == 25) {
                                    hieVarFxn = new dgx().fxn(jsonReader, sgVar);
                                }
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    sgVar.fxn("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList3)));
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ip":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "ks":
                    mvpVarFxn = gff.fxn(jsonReader, sgVar);
                    break;
                case "nm":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "op":
                    fSg = (float) jsonReader.nextDouble();
                    break;
                case "sc":
                    color = Color.parseColor(jsonReader.nextString());
                    break;
                case "sh":
                    iNextInt2 = (int) (jsonReader.nextInt() * com.bytedance.adsdk.kg.bh.bh.fxn());
                    break;
                case "sr":
                    fNextDouble5 = (float) jsonReader.nextDouble();
                    break;
                case "st":
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    break;
                case "sw":
                    iNextInt = (int) (jsonReader.nextInt() * com.bytedance.adsdk.kg.bh.bh.fxn());
                    break;
                case "tm":
                    kgVarFxn = hm.fxn(jsonReader, sgVar, false);
                    break;
                case "tt":
                    int iNextInt4 = jsonReader.nextInt();
                    if (iNextInt4 >= rb.kg.values().length) {
                        sgVar.fxn("Unsupported matte type: ".concat(String.valueOf(iNextInt4)));
                        break;
                    } else {
                        kgVar2 = rb.kg.values()[iNextInt4];
                        int i = AnonymousClass1.fxn[kgVar2.ordinal()];
                        if (i == 1) {
                            sgVar.fxn("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            sgVar.fxn("Unsupported matte type: Luma Inverted");
                        }
                        sgVar.fxn(1);
                        break;
                    }
                case "ty":
                    int iNextInt5 = jsonReader.nextInt();
                    fxnVar = rb.fxn.UNKNOWN;
                    if (iNextInt5 >= fxnVar.ordinal()) {
                        break;
                    } else {
                        fxnVar = rb.fxn.values()[iNextInt5];
                        break;
                    }
                case "ind":
                    jNextInt = jsonReader.nextInt();
                    break;
                case "refId":
                    strNextString = jsonReader.nextString();
                    break;
                case "masksProperties":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList.add(bx.fxn(jsonReader, sgVar));
                    }
                    sgVar.fxn(arrayList.size());
                    jsonReader.endArray();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        ArrayList arrayList4 = new ArrayList();
        if (fNextDouble > 0.0f) {
            f = fValueOf;
            arrayList4.add(new com.bytedance.adsdk.kg.sg.fxn(sgVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fNextDouble)));
        } else {
            f = fValueOf;
        }
        if (fSg <= 0.0f) {
            fSg = sgVar.sg();
        }
        arrayList4.add(new com.bytedance.adsdk.kg.sg.fxn(sgVar, fValueOf2, fValueOf2, null, fNextDouble, Float.valueOf(fSg)));
        arrayList4.add(new com.bytedance.adsdk.kg.sg.fxn(sgVar, f, f, null, fSg, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString2.endsWith(".ai") || m.no0o.equals(strNextString3)) {
            sgVar.fxn("Convert your Illustrator layers to shape layers.");
        }
        return new com.bytedance.adsdk.kg.gff.gff.rb(arrayList2, sgVar, strNextString2, jNextInt, fxnVar, jNextInt2, strNextString, arrayList, mvpVarFxn, iNextInt, iNextInt2, color, fNextDouble5, fNextDouble4, fNextDouble2, fNextDouble3, hieVarBh, dgxVarFxn, arrayList4, kgVar2, kgVarFxn, zNextBoolean, fxnVarFxn, hieVarFxn);
    }
}
