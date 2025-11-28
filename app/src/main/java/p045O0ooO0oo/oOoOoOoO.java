package p045O0ooO0oo;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;

/* renamed from: O0ooʫO0ooՆʫ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOoOoOoO extends TypeAdapter {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final TypeAdapterFactory f1173oOooooOooo = new oOooOoOooO();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final TypeAdapter f1174oOooOoOooO;

    /* renamed from: O0ooʫO0ooՆʫ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson, TypeToken typeToken) {
            oOooOoOooO oooooooooo = null;
            if (typeToken.getRawType() == Timestamp.class) {
                return new oOoOoOoO(gson.getAdapter(Date.class), oooooooooo);
            }
            return null;
        }
    }

    public /* synthetic */ oOoOoOoO(TypeAdapter typeAdapter, oOooOoOooO oooooooooo) {
        this(typeAdapter);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Timestamp read(JsonReader jsonReader) {
        Date date = (Date) this.f1174oOooOoOooO.read(jsonReader);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, Timestamp timestamp) throws IOException {
        this.f1174oOooOoOooO.write(jsonWriter, timestamp);
    }

    public oOoOoOoO(TypeAdapter typeAdapter) {
        this.f1174oOooOoOooO = typeAdapter;
    }
}
