package p251oO0ooO0o;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;

/* renamed from: oO0oʪoO0oϼʪ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C6501oOooooOooo extends TypeAdapter {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final C6501oOooooOooo f18034oOooOoOooO = new C6501oOooooOooo();

    /* renamed from: oO0oʪoO0oϼʪ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f18035oOooOoOooO;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f18035oOooOoOooO = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18035oOooOoOooO[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18035oOooOoOooO[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18035oOooOoOooO[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18035oOooOoOooO[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18035oOooOoOooO[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private C6501oOooooOooo() {
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, JsonElement jsonElement) throws IOException {
        if (jsonElement == null || jsonElement.isJsonNull()) {
            jsonWriter.nullValue();
            return;
        }
        if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
            if (asJsonPrimitive.isNumber()) {
                jsonWriter.value(asJsonPrimitive.getAsNumber());
                return;
            } else if (asJsonPrimitive.isBoolean()) {
                jsonWriter.value(asJsonPrimitive.getAsBoolean());
                return;
            } else {
                jsonWriter.value(asJsonPrimitive.getAsString());
                return;
            }
        }
        if (jsonElement.isJsonArray()) {
            jsonWriter.beginArray();
            Iterator<JsonElement> it = jsonElement.getAsJsonArray().iterator();
            while (it.hasNext()) {
                write(jsonWriter, it.next());
            }
            jsonWriter.endArray();
            return;
        }
        if (!jsonElement.isJsonObject()) {
            throw new IllegalArgumentException("Couldn't write " + jsonElement.getClass());
        }
        jsonWriter.beginObject();
        for (Map.Entry<String, JsonElement> entry : jsonElement.getAsJsonObject().entrySet()) {
            jsonWriter.name(entry.getKey());
            write(jsonWriter, entry.getValue());
        }
        jsonWriter.endObject();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final JsonElement m17946oOoOoOoO(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
        int i = oOooOoOooO.f18035oOooOoOooO[jsonToken.ordinal()];
        if (i == 1) {
            jsonReader.beginArray();
            return new JsonArray();
        }
        if (i != 2) {
            return null;
        }
        jsonReader.beginObject();
        return new JsonObject();
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public JsonElement read(JsonReader jsonReader) throws IOException {
        if (jsonReader instanceof JsonTreeReader) {
            return ((JsonTreeReader) jsonReader).m11753O0Oo0O0Oo0();
        }
        JsonToken jsonTokenPeek = jsonReader.peek();
        JsonElement jsonElementM17946oOoOoOoO = m17946oOoOoOoO(jsonReader, jsonTokenPeek);
        if (jsonElementM17946oOoOoOoO == null) {
            return m17948oOooooOooo(jsonReader, jsonTokenPeek);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jsonReader.hasNext()) {
                String strNextName = jsonElementM17946oOoOoOoO instanceof JsonObject ? jsonReader.nextName() : null;
                JsonToken jsonTokenPeek2 = jsonReader.peek();
                JsonElement jsonElementM17946oOoOoOoO2 = m17946oOoOoOoO(jsonReader, jsonTokenPeek2);
                boolean z = jsonElementM17946oOoOoOoO2 != null;
                if (jsonElementM17946oOoOoOoO2 == null) {
                    jsonElementM17946oOoOoOoO2 = m17948oOooooOooo(jsonReader, jsonTokenPeek2);
                }
                if (jsonElementM17946oOoOoOoO instanceof JsonArray) {
                    ((JsonArray) jsonElementM17946oOoOoOoO).add(jsonElementM17946oOoOoOoO2);
                } else {
                    ((JsonObject) jsonElementM17946oOoOoOoO).add(strNextName, jsonElementM17946oOoOoOoO2);
                }
                if (z) {
                    arrayDeque.addLast(jsonElementM17946oOoOoOoO);
                    jsonElementM17946oOoOoOoO = jsonElementM17946oOoOoOoO2;
                }
            } else {
                if (jsonElementM17946oOoOoOoO instanceof JsonArray) {
                    jsonReader.endArray();
                } else {
                    jsonReader.endObject();
                }
                if (arrayDeque.isEmpty()) {
                    return jsonElementM17946oOoOoOoO;
                }
                jsonElementM17946oOoOoOoO = (JsonElement) arrayDeque.removeLast();
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final JsonElement m17948oOooooOooo(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
        int i = oOooOoOooO.f18035oOooOoOooO[jsonToken.ordinal()];
        if (i == 3) {
            return new JsonPrimitive(jsonReader.nextString());
        }
        if (i == 4) {
            return new JsonPrimitive(new LazilyParsedNumber(jsonReader.nextString()));
        }
        if (i == 5) {
            return new JsonPrimitive(Boolean.valueOf(jsonReader.nextBoolean()));
        }
        if (i == 6) {
            jsonReader.nextNull();
            return JsonNull.INSTANCE;
        }
        throw new IllegalStateException("Unexpected token: " + jsonToken);
    }
}
