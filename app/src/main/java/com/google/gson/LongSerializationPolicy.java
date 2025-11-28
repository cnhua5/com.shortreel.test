package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public abstract class LongSerializationPolicy {
    public static final LongSerializationPolicy DEFAULT = new oOooOoOooO("DEFAULT", 0);
    public static final LongSerializationPolicy STRING = new LongSerializationPolicy("STRING", 1) { // from class: com.google.gson.LongSerializationPolicy.oOoooĚoOoooюĚ
        {
            oOooOoOooO oooooooooo = null;
        }

        @Override // com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long l) {
            return l == null ? JsonNull.INSTANCE : new JsonPrimitive(l.toString());
        }
    };
    private static final /* synthetic */ LongSerializationPolicy[] $VALUES = $values();

    /* renamed from: com.google.gson.LongSerializationPolicy$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO extends LongSerializationPolicy {
        public oOooOoOooO(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long l) {
            return l == null ? JsonNull.INSTANCE : new JsonPrimitive(l);
        }
    }

    private static /* synthetic */ LongSerializationPolicy[] $values() {
        return new LongSerializationPolicy[]{DEFAULT, STRING};
    }

    private LongSerializationPolicy(String str, int i) {
    }

    public static LongSerializationPolicy valueOf(String str) {
        return (LongSerializationPolicy) Enum.valueOf(LongSerializationPolicy.class, str);
    }

    public static LongSerializationPolicy[] values() {
        return (LongSerializationPolicy[]) $VALUES.clone();
    }

    public abstract JsonElement serialize(Long l);

    public /* synthetic */ LongSerializationPolicy(String str, int i, oOooOoOooO oooooooooo) {
        this(str, i);
    }
}
