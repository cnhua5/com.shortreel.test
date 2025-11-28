package p045O0ooO0oo;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* renamed from: O0ooʫO0ooՆʫ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1013oOooooOooo extends TypeAdapter {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final TypeAdapterFactory f1177oOooooOooo = new oOooOoOooO();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final DateFormat f1178oOooOoOooO;

    /* renamed from: O0ooʫO0ooՆʫ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson, TypeToken typeToken) {
            oOooOoOooO oooooooooo = null;
            if (typeToken.getRawType() == Time.class) {
                return new C1013oOooooOooo(oooooooooo);
            }
            return null;
        }
    }

    public /* synthetic */ C1013oOooooOooo(oOooOoOooO oooooooooo) {
        this();
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Time read(JsonReader jsonReader) throws IOException {
        Time time;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String strNextString = jsonReader.nextString();
        synchronized (this) {
            TimeZone timeZone = this.f1178oOooOoOooO.getTimeZone();
            try {
                try {
                    time = new Time(this.f1178oOooOoOooO.parse(strNextString).getTime());
                } catch (ParseException e) {
                    throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as SQL Time; at path " + jsonReader.getPreviousPath(), e);
                }
            } finally {
                this.f1178oOooOoOooO.setTimeZone(timeZone);
            }
        }
        return time;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, Time time) throws IOException {
        String str;
        if (time == null) {
            jsonWriter.nullValue();
            return;
        }
        synchronized (this) {
            str = this.f1178oOooOoOooO.format((Date) time);
        }
        jsonWriter.value(str);
    }

    private C1013oOooooOooo() {
        this.f1178oOooOoOooO = new SimpleDateFormat("hh:mm:ss a");
    }
}
