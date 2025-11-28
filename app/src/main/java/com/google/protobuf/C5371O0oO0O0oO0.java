package com.google.protobuf;

/* renamed from: com.google.protobuf.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C5371O0oO0O0oO0 implements InterfaceC5379Oo0OoOo0Oo {
    private static final C5371O0oO0O0oO0 instance = new C5371O0oO0O0oO0();

    private C5371O0oO0O0oO0() {
    }

    public static C5371O0oO0O0oO0 getInstance() {
        return instance;
    }

    @Override // com.google.protobuf.InterfaceC5379Oo0OoOo0Oo
    public boolean isSupported(Class<?> cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // com.google.protobuf.InterfaceC5379Oo0OoOo0Oo
    public Oo0OOOo0OO messageInfoFor(Class<?> cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (Oo0OOOo0OO) GeneratedMessageLite.getDefaultInstance(cls.asSubclass(GeneratedMessageLite.class)).buildMessageInfo();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e);
        }
    }
}
