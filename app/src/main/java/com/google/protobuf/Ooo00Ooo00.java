package com.google.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.google.protobuf.Ooo00ƕOoo00ชƕ */
/* loaded from: classes4.dex */
public final class Ooo00Ooo00 {
    private static final Ooo00Ooo00 INSTANCE = new Ooo00Ooo00();
    private final ConcurrentMap<Class<?>, InterfaceC5393OoooOooo> schemaCache = new ConcurrentHashMap();
    private final InterfaceC5392OooooOoooo schemaFactory = new OOOoOOOo();

    private Ooo00Ooo00() {
    }

    public static Ooo00Ooo00 getInstance() {
        return INSTANCE;
    }

    public int getTotalSchemaSize() {
        int schemaSize = 0;
        for (InterfaceC5393OoooOooo interfaceC5393OoooOooo : this.schemaCache.values()) {
            if (interfaceC5393OoooOooo instanceof C5380Oo0oOOo0oO) {
                schemaSize += ((C5380Oo0oOOo0oO) interfaceC5393OoooOooo).getSchemaSize();
            }
        }
        return schemaSize;
    }

    public <T> boolean isInitialized(T t) {
        return schemaFor((Ooo00Ooo00) t).isInitialized(t);
    }

    public <T> void makeImmutable(T t) {
        schemaFor((Ooo00Ooo00) t).makeImmutable(t);
    }

    public <T> void mergeFrom(T t, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo) throws IOException {
        mergeFrom(t, interfaceC5387OooOoOooOo, ExtensionRegistryLite.getEmptyRegistry());
    }

    public InterfaceC5393OoooOooo registerSchema(Class<?> cls, InterfaceC5393OoooOooo interfaceC5393OoooOooo) {
        Internal.checkNotNull(cls, "messageType");
        Internal.checkNotNull(interfaceC5393OoooOooo, "schema");
        return this.schemaCache.putIfAbsent(cls, interfaceC5393OoooOooo);
    }

    public InterfaceC5393OoooOooo registerSchemaOverride(Class<?> cls, InterfaceC5393OoooOooo interfaceC5393OoooOooo) {
        Internal.checkNotNull(cls, "messageType");
        Internal.checkNotNull(interfaceC5393OoooOooo, "schema");
        return this.schemaCache.put(cls, interfaceC5393OoooOooo);
    }

    public <T> InterfaceC5393OoooOooo schemaFor(Class<T> cls) {
        InterfaceC5393OoooOooo interfaceC5393OoooOoooRegisterSchema;
        Internal.checkNotNull(cls, "messageType");
        InterfaceC5393OoooOooo interfaceC5393OoooOoooCreateSchema = this.schemaCache.get(cls);
        return (interfaceC5393OoooOoooCreateSchema != null || (interfaceC5393OoooOoooRegisterSchema = registerSchema(cls, (interfaceC5393OoooOoooCreateSchema = this.schemaFactory.createSchema(cls)))) == null) ? interfaceC5393OoooOoooCreateSchema : interfaceC5393OoooOoooRegisterSchema;
    }

    public <T> void writeTo(T t, Writer writer) throws IOException {
        schemaFor((Ooo00Ooo00) t).writeTo(t, writer);
    }

    public <T> void mergeFrom(T t, InterfaceC5387OooOoOooOo interfaceC5387OooOoOooOo, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        schemaFor((Ooo00Ooo00) t).mergeFrom(t, interfaceC5387OooOoOooOo, extensionRegistryLite);
    }

    public <T> InterfaceC5393OoooOooo schemaFor(T t) {
        return schemaFor((Class) t.getClass());
    }
}
