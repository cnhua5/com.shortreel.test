package p251oO0ooO0o;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* renamed from: oO0oʪoO0oϼʪ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOooOoOooO extends TypeAdapter {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final TypeAdapterFactory f18030oOOoooOOoo = new C0703oOooOoOooO();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Map f18031oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map f18032oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map f18033oOooooOooo;

    /* renamed from: oO0oʪoO0oϼʪ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public class C0703oOooOoOooO implements TypeAdapterFactory {
        @Override // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson, TypeToken typeToken) {
            Class rawType = typeToken.getRawType();
            C0703oOooOoOooO c0703oOooOoOooO = null;
            if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                return null;
            }
            if (!rawType.isEnum()) {
                rawType = rawType.getSuperclass();
            }
            return new oOooOoOooO(rawType, c0703oOooOoOooO);
        }
    }

    public /* synthetic */ oOooOoOooO(Class cls, C0703oOooOoOooO c0703oOooOoOooO) {
        this(cls);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Enum read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String strNextString = jsonReader.nextString();
        Enum r0 = (Enum) this.f18032oOooOoOooO.get(strNextString);
        return r0 == null ? (Enum) this.f18033oOooooOooo.get(strNextString) : r0;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, Enum r3) throws IOException {
        jsonWriter.value(r3 == null ? null : (String) this.f18031oOoOoOoO.get(r3));
    }

    public oOooOoOooO(Class cls) throws SecurityException {
        this.f18032oOooOoOooO = new HashMap();
        this.f18033oOooooOooo = new HashMap();
        this.f18031oOoOoOoO = new HashMap();
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            int i = 0;
            for (Field field : declaredFields) {
                if (field.isEnumConstant()) {
                    declaredFields[i] = field;
                    i++;
                }
            }
            Field[] fieldArr = (Field[]) Arrays.copyOf(declaredFields, i);
            AccessibleObject.setAccessible(fieldArr, true);
            for (Field field2 : fieldArr) {
                Enum r4 = (Enum) field2.get(null);
                String strName = r4.name();
                String string = r4.toString();
                SerializedName serializedName = (SerializedName) field2.getAnnotation(SerializedName.class);
                if (serializedName != null) {
                    strName = serializedName.value();
                    for (String str : serializedName.alternate()) {
                        this.f18032oOooOoOooO.put(str, r4);
                    }
                }
                this.f18032oOooOoOooO.put(strName, r4);
                this.f18033oOooooOooo.put(string, r4);
                this.f18031oOoOoOoO.put(r4, strName);
            }
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }
}
