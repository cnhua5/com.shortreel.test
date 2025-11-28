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
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* renamed from: O0ooʫO0ooՆʫ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes5.dex */
public final class oOooOoOooO extends TypeAdapter {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final TypeAdapterFactory f1175oOooooOooo = new C0008oOooOoOooO();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final DateFormat f1176oOooOoOooO;

    /* renamed from: O0ooʫO0ooՆʫ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public class C0008oOooOoOooO implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson, TypeToken typeToken) {
            C0008oOooOoOooO c0008oOooOoOooO = null;
            if (typeToken.getRawType() == Date.class) {
                return new oOooOoOooO(c0008oOooOoOooO);
            }
            return null;
        }
    }

    public /* synthetic */ oOooOoOooO(C0008oOooOoOooO c0008oOooOoOooO) {
        this();
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Date read(JsonReader jsonReader) throws IOException {
        Date date;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String strNextString = jsonReader.nextString();
        synchronized (this) {
            TimeZone timeZone = this.f1176oOooOoOooO.getTimeZone();
            try {
                try {
                    date = new Date(this.f1176oOooOoOooO.parse(strNextString).getTime());
                } catch (ParseException e) {
                    throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as SQL Date; at path " + jsonReader.getPreviousPath(), e);
                }
            } finally {
                this.f1176oOooOoOooO.setTimeZone(timeZone);
            }
        }
        return date;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, Date date) throws IOException {
        String str;
        if (date == null) {
            jsonWriter.nullValue();
            return;
        }
        synchronized (this) {
            str = this.f1176oOooOoOooO.format((java.util.Date) date);
        }
        jsonWriter.value(str);
    }

    private oOooOoOooO() {
        this.f1176oOooOoOooO = new SimpleDateFormat("MMM d, yyyy");
    }
}
