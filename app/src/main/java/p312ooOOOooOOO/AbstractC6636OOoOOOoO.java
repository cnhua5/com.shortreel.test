package p312ooOOOooOOO;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.io.Reader;

/* renamed from: ooOOOȁooOOOԚȁ.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6636OOoOOOoO {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static AbstractC6636OOoOOOoO m18736oOooOoOooO(long j) {
        return new C6626O0o0OO0o0O(j);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static AbstractC6636OOoOOOoO m18737oOooooOooo(Reader reader) throws IOException {
        JsonReader jsonReader = new JsonReader(reader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    return jsonReader.peek() == JsonToken.STRING ? m18736oOooOoOooO(Long.parseLong(jsonReader.nextString())) : m18736oOooOoOooO(jsonReader.nextLong());
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract long mo18716oOoOoOoO();
}
