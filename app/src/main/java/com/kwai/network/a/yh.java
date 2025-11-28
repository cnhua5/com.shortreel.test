package com.kwai.network.a;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* loaded from: classes6.dex */
public class yh implements ai<ii> {
    public static final yh a = new yh();

    @Override // com.kwai.network.a.ai
    public ii a(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        float fNextDouble = (float) jsonReader.nextDouble();
        float fNextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z) {
            jsonReader.endArray();
        }
        return new ii((fNextDouble / 100.0f) * f, (fNextDouble2 / 100.0f) * f);
    }
}
