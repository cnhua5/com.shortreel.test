package com.bytedance.adsdk.kg.rb;

import android.util.JsonReader;
import java.io.IOException;
import java.util.List;

/* loaded from: classes3.dex */
public class hm {
    public static com.bytedance.adsdk.kg.gff.fxn.hie bh(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        return new com.bytedance.adsdk.kg.gff.fxn.hie(fxn(jsonReader, com.bytedance.adsdk.kg.bh.bh.fxn(), sgVar, jq.fxn));
    }

    public static com.bytedance.adsdk.kg.gff.fxn.kg fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        return fxn(jsonReader, sgVar, true);
    }

    public static com.bytedance.adsdk.kg.gff.fxn.bh gff(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        return new com.bytedance.adsdk.kg.gff.fxn.bh(ums.fxn(jsonReader, sgVar, com.bytedance.adsdk.kg.bh.bh.fxn(), zn.fxn, true));
    }

    public static com.bytedance.adsdk.kg.gff.fxn.sg hm(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        return new com.bytedance.adsdk.kg.gff.fxn.sg(fxn(jsonReader, sgVar, ils.fxn));
    }

    public static com.bytedance.adsdk.kg.gff.fxn.hm kg(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        return new com.bytedance.adsdk.kg.gff.fxn.hm(fxn(jsonReader, sgVar, je.fxn));
    }

    public static com.bytedance.adsdk.kg.gff.fxn.tw rb(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        return new com.bytedance.adsdk.kg.gff.fxn.tw(fxn(jsonReader, com.bytedance.adsdk.kg.bh.bh.fxn(), sgVar, ij.fxn));
    }

    public static com.bytedance.adsdk.kg.gff.fxn.fxn sg(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar) throws IOException {
        return new com.bytedance.adsdk.kg.gff.fxn.fxn(fxn(jsonReader, sgVar, sg.fxn));
    }

    public static com.bytedance.adsdk.kg.gff.fxn.kg fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar, boolean z) throws IOException {
        return new com.bytedance.adsdk.kg.gff.fxn.kg(fxn(jsonReader, z ? com.bytedance.adsdk.kg.bh.bh.fxn() : 1.0f, sgVar, mvp.fxn));
    }

    public static com.bytedance.adsdk.kg.gff.fxn.gff fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar, int i) throws IOException {
        return new com.bytedance.adsdk.kg.gff.fxn.gff(fxn(jsonReader, sgVar, new ckl(i)));
    }

    private static <T> List<com.bytedance.adsdk.kg.sg.fxn<T>> fxn(JsonReader jsonReader, com.bytedance.adsdk.kg.sg sgVar, ei<T> eiVar) throws IOException {
        return ums.fxn(jsonReader, sgVar, 1.0f, eiVar, false);
    }

    private static <T> List<com.bytedance.adsdk.kg.sg.fxn<T>> fxn(JsonReader jsonReader, float f, com.bytedance.adsdk.kg.sg sgVar, ei<T> eiVar) throws IOException {
        return ums.fxn(jsonReader, sgVar, f, eiVar, false);
    }
}
