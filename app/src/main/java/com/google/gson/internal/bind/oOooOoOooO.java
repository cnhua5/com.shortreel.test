package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* renamed from: com.google.gson.internal.bind.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes5.dex */
public final class oOooOoOooO extends TypeAdapter {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Type f13123oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Gson f13124oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final TypeAdapter f13125oOooooOooo;

    public oOooOoOooO(Gson gson, TypeAdapter typeAdapter, Type type) {
        this.f13124oOooOoOooO = gson;
        this.f13125oOooooOooo = typeAdapter;
        this.f13123oOoOoOoO = type;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Type m11810oOooOoOooO(Type type, Object obj) {
        return obj != null ? ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type : type;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m11811oOooooOooo(TypeAdapter typeAdapter) {
        TypeAdapter serializationDelegate;
        while ((typeAdapter instanceof SerializationDelegatingTypeAdapter) && (serializationDelegate = ((SerializationDelegatingTypeAdapter) typeAdapter).getSerializationDelegate()) != typeAdapter) {
            typeAdapter = serializationDelegate;
        }
        return typeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter;
    }

    @Override // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader) {
        return this.f13125oOooooOooo.read(jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Object obj) throws IOException {
        TypeAdapter adapter = this.f13125oOooooOooo;
        Type typeM11810oOooOoOooO = m11810oOooOoOooO(this.f13123oOoOoOoO, obj);
        if (typeM11810oOooOoOooO != this.f13123oOoOoOoO) {
            adapter = this.f13124oOooOoOooO.getAdapter(TypeToken.get(typeM11810oOooOoOooO));
            if ((adapter instanceof ReflectiveTypeAdapterFactory.Adapter) && !m11811oOooooOooo(this.f13125oOooooOooo)) {
                adapter = this.f13125oOooooOooo;
            }
        }
        adapter.write(jsonWriter, obj);
    }
}
