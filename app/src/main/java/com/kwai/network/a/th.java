package com.kwai.network.a;

import android.util.JsonReader;

/* loaded from: classes6.dex */
public class th implements ai<Integer> {
    public static final th a = new th();

    @Override // com.kwai.network.a.ai
    public Integer a(JsonReader jsonReader, float f) {
        return Integer.valueOf(Math.round(aa.b(jsonReader) * f));
    }
}
