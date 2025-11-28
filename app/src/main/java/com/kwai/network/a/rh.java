package com.kwai.network.a;

import android.util.JsonReader;

/* loaded from: classes6.dex */
public class rh implements ai<Float> {
    public static final rh a = new rh();

    @Override // com.kwai.network.a.ai
    public Float a(JsonReader jsonReader, float f) {
        return Float.valueOf(aa.b(jsonReader) * f);
    }
}
