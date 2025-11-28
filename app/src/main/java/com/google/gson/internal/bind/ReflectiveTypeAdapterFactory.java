package com.google.gson.internal.bind;

import androidx.camera.video.AudioStats;
import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.ReflectionAccessFilterHelper;
import com.google.gson.internal.TroubleshootingGuide;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {
    private final ConstructorConstructor constructorConstructor;
    private final Excluder excluder;
    private final FieldNamingStrategy fieldNamingPolicy;
    private final JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    private final List<ReflectionAccessFilter> reflectionFilters;

    public static abstract class Adapter<T, A> extends TypeAdapter<T> {
        private final O000oO000o fieldsData;

        public Adapter(O000oO000o o000oO000o) {
            this.fieldsData = o000oO000o;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public abstract void mo11758oOoOoOoO(Object obj, JsonReader jsonReader, oOoOoOoO oooooooo);

        /* renamed from: oOooOęoOooOၑę */
        public abstract Object mo11759oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ */
        public abstract Object mo11760oOooooOooo(Object obj);

        @Override // com.google.gson.TypeAdapter
        public T read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Object objMo11759oOooOoOooO = mo11759oOooOoOooO();
            Map map = this.fieldsData.f13083oOooOoOooO;
            try {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    oOoOoOoO oooooooo = (oOoOoOoO) map.get(jsonReader.nextName());
                    if (oooooooo == null) {
                        jsonReader.skipValue();
                    } else {
                        mo11758oOoOoOoO(objMo11759oOooOoOooO, jsonReader, oooooooo);
                    }
                }
                jsonReader.endObject();
                return (T) mo11760oOooooOooo(objMo11759oOooOoOooO);
            } catch (IllegalAccessException e) {
                throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(e);
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, T t) throws IOException {
            if (t == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            try {
                Iterator it = this.fieldsData.f13084oOooooOooo.iterator();
                while (it.hasNext()) {
                    ((oOoOoOoO) it.next()).mo11765oOoOoOoO(jsonWriter, t);
                }
                jsonWriter.endObject();
            } catch (IllegalAccessException e) {
                throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(e);
            }
        }
    }

    /* renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$O000oŠO000o͗Š */
    public static class O000oO000o {

        /* renamed from: oOoOŞoOoO๓Ş */
        public static final O000oO000o f13082oOoOoOoO = new O000oO000o(Collections.EMPTY_MAP, Collections.EMPTY_LIST);

        /* renamed from: oOooOęoOooOၑę */
        public final Map f13083oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final List f13084oOooooOooo;

        public O000oO000o(Map map, List list) {
            this.f13083oOooOoOooO = map;
            this.f13084oOooooOooo = list;
        }
    }

    /* renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$O00ooťO00ooӂť */
    public static final class O00ooO00oo extends Adapter {

        /* renamed from: oOOooşoOOooವş */
        public static final Map f13085oOOoooOOoo = m11761O00ooO00oo();

        /* renamed from: oOoOŞoOoO๓Ş */
        public final Map f13086oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final Constructor f13087oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final Object[] f13088oOooooOooo;

        public O00ooO00oo(Class cls, O000oO000o o000oO000o, boolean z) throws JsonIOException, SecurityException {
            super(o000oO000o);
            this.f13086oOoOoOoO = new HashMap();
            Constructor canonicalRecordConstructor = ReflectionHelper.getCanonicalRecordConstructor(cls);
            this.f13087oOooOoOooO = canonicalRecordConstructor;
            if (z) {
                ReflectiveTypeAdapterFactory.checkAccessible(null, canonicalRecordConstructor);
            } else {
                ReflectionHelper.makeAccessible(canonicalRecordConstructor);
            }
            String[] recordComponentNames = ReflectionHelper.getRecordComponentNames(cls);
            for (int i = 0; i < recordComponentNames.length; i++) {
                this.f13086oOoOoOoO.put(recordComponentNames[i], Integer.valueOf(i));
            }
            Class<?>[] parameterTypes = this.f13087oOooOoOooO.getParameterTypes();
            this.f13088oOooooOooo = new Object[parameterTypes.length];
            for (int i2 = 0; i2 < parameterTypes.length; i2++) {
                this.f13088oOooooOooo[i2] = f13085oOOoooOOoo.get(parameterTypes[i2]);
            }
        }

        /* renamed from: O00ooťO00ooӂť */
        public static Map m11761O00ooO00oo() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: O000oŠO000o͗Š */
        public Object mo11760oOooooOooo(Object[] objArr) {
            try {
                return this.f13087oOooOoOooO.newInstance(objArr);
            } catch (IllegalAccessException e) {
                throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(e);
            } catch (IllegalArgumentException e2) {
                e = e2;
                throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.constructorToString(this.f13087oOooOoOooO) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e3) {
                e = e3;
                throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.constructorToString(this.f13087oOooOoOooO) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.constructorToString(this.f13087oOooOoOooO) + "' with args " + Arrays.toString(objArr), e4.getCause());
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void mo11758oOoOoOoO(Object[] objArr, JsonReader jsonReader, oOoOoOoO oooooooo) {
            Integer num = (Integer) this.f13086oOoOoOoO.get(oooooooo.f13090oOoOoOoO);
            if (num != null) {
                oooooooo.mo11766oOooOoOooO(jsonReader, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + ReflectionHelper.constructorToString(this.f13087oOooOoOooO) + "' for field with name '" + oooooooo.f13090oOoOoOoO + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: oOOooşoOOooವş */
        public Object[] mo11759oOooOoOooO() {
            return (Object[]) this.f13088oOooooOooo.clone();
        }
    }

    /* renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$oOOooşoOOooವş */
    public static final class oOOoooOOoo extends Adapter {

        /* renamed from: oOooOęoOooOၑę */
        public final ObjectConstructor f13089oOooOoOooO;

        public oOOoooOOoo(ObjectConstructor objectConstructor, O000oO000o o000oO000o) {
            super(o000oO000o);
            this.f13089oOooOoOooO = objectConstructor;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo11758oOoOoOoO(Object obj, JsonReader jsonReader, oOoOoOoO oooooooo) {
            oooooooo.mo11767oOooooOooo(jsonReader, obj);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: oOooOęoOooOၑę */
        public Object mo11759oOooOoOooO() {
            return this.f13089oOooOoOooO.construct();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: oOoooĚoOoooюĚ */
        public Object mo11760oOooooOooo(Object obj) {
            return obj;
        }
    }

    /* renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$oOoOŞoOoO๓Ş */
    public static abstract class oOoOoOoO {

        /* renamed from: oOoOŞoOoO๓Ş */
        public final String f13090oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final String f13091oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final Field f13092oOooooOooo;

        public oOoOoOoO(String str, Field field) {
            this.f13091oOooOoOooO = str;
            this.f13092oOooooOooo = field;
            this.f13090oOoOoOoO = field.getName();
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public abstract void mo11765oOoOoOoO(JsonWriter jsonWriter, Object obj);

        /* renamed from: oOooOęoOooOၑę */
        public abstract void mo11766oOooOoOooO(JsonReader jsonReader, int i, Object[] objArr);

        /* renamed from: oOoooĚoOoooюĚ */
        public abstract void mo11767oOooooOooo(JsonReader jsonReader, Object obj);
    }

    /* renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$oOooOęoOooOၑę */
    public class C5322oOooOoOooO extends TypeAdapter {
        public C5322oOooOoOooO() {
        }

        @Override // com.google.gson.TypeAdapter
        public Object read(JsonReader jsonReader) throws IOException {
            jsonReader.skipValue();
            return null;
        }

        public String toString() {
            return "AnonymousOrNonStaticLocalClassAdapter";
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, Object obj) throws IOException {
            jsonWriter.nullValue();
        }
    }

    /* renamed from: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$oOoooĚoOoooюĚ */
    public class C5323oOooooOooo extends oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ Method f13094O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final /* synthetic */ TypeAdapter f13095O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final /* synthetic */ TypeAdapter f13096O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public final /* synthetic */ boolean f13097O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public final /* synthetic */ boolean f13098O0Oo0O0Oo0;

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ boolean f13100oOOoooOOoo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5323oOooooOooo(String str, Field field, boolean z, Method method, TypeAdapter typeAdapter, TypeAdapter typeAdapter2, boolean z2, boolean z3) {
            super(str, field);
            this.f13100oOOoooOOoo = z;
            this.f13094O000oO000o = method;
            this.f13095O00ooO00oo = typeAdapter;
            this.f13096O0O0oO0O0o = typeAdapter2;
            this.f13097O0OOoO0OOo = z2;
            this.f13098O0Oo0O0Oo0 = z3;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.oOoOoOoO
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo11765oOoOoOoO(JsonWriter jsonWriter, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            Object objInvoke;
            if (this.f13100oOOoooOOoo) {
                Method method = this.f13094O000oO000o;
                if (method == null) {
                    ReflectiveTypeAdapterFactory.checkAccessible(obj, this.f13092oOooooOooo);
                } else {
                    ReflectiveTypeAdapterFactory.checkAccessible(obj, method);
                }
            }
            Method method2 = this.f13094O000oO000o;
            if (method2 != null) {
                try {
                    objInvoke = method2.invoke(obj, null);
                } catch (InvocationTargetException e) {
                    throw new JsonIOException("Accessor " + ReflectionHelper.getAccessibleObjectDescription(this.f13094O000oO000o, false) + " threw exception", e.getCause());
                }
            } else {
                objInvoke = this.f13092oOooooOooo.get(obj);
            }
            if (objInvoke == obj) {
                return;
            }
            jsonWriter.name(this.f13091oOooOoOooO);
            this.f13095O00ooO00oo.write(jsonWriter, objInvoke);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public void mo11766oOooOoOooO(JsonReader jsonReader, int i, Object[] objArr) throws IOException {
            Object obj = this.f13096O0O0oO0O0o.read(jsonReader);
            if (obj != null || !this.f13097O0OOoO0OOo) {
                objArr[i] = obj;
                return;
            }
            throw new JsonParseException("null is not allowed as value for record component '" + this.f13090oOoOoOoO + "' of primitive type; at path " + jsonReader.getPath());
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.oOoOoOoO
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo11767oOooooOooo(JsonReader jsonReader, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
            Object obj2 = this.f13096O0O0oO0O0o.read(jsonReader);
            if (obj2 == null && this.f13097O0OOoO0OOo) {
                return;
            }
            if (this.f13100oOOoooOOoo) {
                ReflectiveTypeAdapterFactory.checkAccessible(obj, this.f13092oOooooOooo);
            } else if (this.f13098O0Oo0O0Oo0) {
                throw new JsonIOException("Cannot set value of 'static final' " + ReflectionHelper.getAccessibleObjectDescription(this.f13092oOooooOooo, false));
            }
            this.f13092oOooooOooo.set(obj, obj2);
        }
    }

    public ReflectiveTypeAdapterFactory(ConstructorConstructor constructorConstructor, FieldNamingStrategy fieldNamingStrategy, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List<ReflectionAccessFilter> list) {
        this.constructorConstructor = constructorConstructor;
        this.fieldNamingPolicy = fieldNamingStrategy;
        this.excluder = excluder;
        this.jsonAdapterFactory = jsonAdapterAnnotationTypeAdapterFactory;
        this.reflectionFilters = list;
    }

    public static <M extends AccessibleObject & Member> void checkAccessible(Object obj, M m) {
        if (Modifier.isStatic(m.getModifiers())) {
            obj = null;
        }
        if (ReflectionAccessFilterHelper.canAccess(m, obj)) {
            return;
        }
        throw new JsonIOException(ReflectionHelper.getAccessibleObjectDescription(m, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    private oOoOoOoO createBoundField(Gson gson, Field field, Method method, String str, TypeToken<?> typeToken, boolean z, boolean z2) {
        boolean z3;
        TypeAdapter oooooooooo;
        boolean zIsPrimitive = Primitives.isPrimitive(typeToken.getRawType());
        int modifiers = field.getModifiers();
        boolean z4 = false;
        if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
            z3 = false;
            z4 = true;
        } else {
            z3 = false;
        }
        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
        TypeAdapter typeAdapterM11752oOooOoOooO = jsonAdapter != null ? this.jsonAdapterFactory.m11752oOooOoOooO(this.constructorConstructor, gson, typeToken, jsonAdapter, false) : null;
        boolean z5 = typeAdapterM11752oOooOoOooO == null ? z3 : true;
        if (typeAdapterM11752oOooOoOooO == null) {
            typeAdapterM11752oOooOoOooO = gson.getAdapter(typeToken);
        }
        TypeAdapter typeAdapter = typeAdapterM11752oOooOoOooO;
        if (z) {
            oooooooooo = z5 ? typeAdapter : new oOooOoOooO(gson, typeAdapter, typeToken.getType());
        } else {
            oooooooooo = typeAdapter;
        }
        return new C5323oOooooOooo(str, field, z2, method, oooooooooo, typeAdapter, zIsPrimitive, z4);
    }

    private static IllegalArgumentException createDuplicateFieldException(Class<?> cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + ReflectionHelper.fieldToString(field) + " and " + ReflectionHelper.fieldToString(field2) + "\nSee " + TroubleshootingGuide.createUrl("duplicate-fields"));
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x012c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.O000oO000o getBoundFields(com.google.gson.Gson r20, com.google.gson.reflect.TypeToken<?> r21, java.lang.Class<?> r22, boolean r23, boolean r24) throws com.google.gson.JsonIOException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.getBoundFields(com.google.gson.Gson, com.google.gson.reflect.TypeToken, java.lang.Class, boolean, boolean):com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$O000oŠO000o͗Š");
    }

    private List<String> getFieldNames(Field field) {
        String strTranslateName;
        List<String> listAlternateNames;
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            strTranslateName = this.fieldNamingPolicy.translateName(field);
            listAlternateNames = this.fieldNamingPolicy.alternateNames(field);
        } else {
            String strValue = serializedName.value();
            List<String> listAsList = Arrays.asList(serializedName.alternate());
            strTranslateName = strValue;
            listAlternateNames = listAsList;
        }
        if (listAlternateNames.isEmpty()) {
            return Collections.singletonList(strTranslateName);
        }
        ArrayList arrayList = new ArrayList(listAlternateNames.size() + 1);
        arrayList.add(strTranslateName);
        arrayList.addAll(listAlternateNames);
        return arrayList;
    }

    private boolean includeField(Field field, boolean z) {
        return !this.excluder.excludeField(field, z);
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        if (ReflectionHelper.isAnonymousOrNonStaticLocal(rawType)) {
            return new C5322oOooOoOooO();
        }
        ReflectionAccessFilter.FilterResult filterResult = ReflectionAccessFilterHelper.getFilterResult(this.reflectionFilters, rawType);
        if (filterResult != ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
            boolean z = filterResult == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE;
            return ReflectionHelper.isRecord(rawType) ? new O00ooO00oo(rawType, getBoundFields(gson, typeToken, rawType, z, true), z) : new oOOoooOOoo(this.constructorConstructor.get(typeToken, true), getBoundFields(gson, typeToken, rawType, z, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + rawType + ". Register a TypeAdapter for this type or adjust the access filter.");
    }
}
