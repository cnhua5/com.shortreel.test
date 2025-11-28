package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public abstract class FieldNamingPolicy implements FieldNamingStrategy {
    public static final FieldNamingPolicy IDENTITY = new C5293oOooOoOooO("IDENTITY", 0);
    public static final FieldNamingPolicy UPPER_CAMEL_CASE = new FieldNamingPolicy("UPPER_CAMEL_CASE", 1) { // from class: com.google.gson.FieldNamingPolicy.oOoooĚoOoooюĚ
        {
            C5293oOooOoOooO c5293oOooOoOooO = null;
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.m11699oOooooOooo(field.getName());
        }
    };
    public static final FieldNamingPolicy UPPER_CAMEL_CASE_WITH_SPACES = new FieldNamingPolicy("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: com.google.gson.FieldNamingPolicy.oOoOŞoOoO๓Ş
        {
            C5293oOooOoOooO c5293oOooOoOooO = null;
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.m11699oOooooOooo(FieldNamingPolicy.m11698oOooOoOooO(field.getName(), ' '));
        }
    };
    public static final FieldNamingPolicy UPPER_CASE_WITH_UNDERSCORES = new FieldNamingPolicy("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: com.google.gson.FieldNamingPolicy.oOOooşoOOooವş
        {
            C5293oOooOoOooO c5293oOooOoOooO = null;
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.m11698oOooOoOooO(field.getName(), '_').toUpperCase(Locale.ENGLISH);
        }
    };
    public static final FieldNamingPolicy LOWER_CASE_WITH_UNDERSCORES = new FieldNamingPolicy("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: com.google.gson.FieldNamingPolicy.O000oŠO000o͗Š
        {
            C5293oOooOoOooO c5293oOooOoOooO = null;
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.m11698oOooOoOooO(field.getName(), '_').toLowerCase(Locale.ENGLISH);
        }
    };
    public static final FieldNamingPolicy LOWER_CASE_WITH_DASHES = new FieldNamingPolicy("LOWER_CASE_WITH_DASHES", 5) { // from class: com.google.gson.FieldNamingPolicy.O00ooťO00ooӂť
        {
            C5293oOooOoOooO c5293oOooOoOooO = null;
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.m11698oOooOoOooO(field.getName(), '-').toLowerCase(Locale.ENGLISH);
        }
    };
    public static final FieldNamingPolicy LOWER_CASE_WITH_DOTS = new FieldNamingPolicy("LOWER_CASE_WITH_DOTS", 6) { // from class: com.google.gson.FieldNamingPolicy.O0O0oŦO0O0oࢼŦ
        {
            C5293oOooOoOooO c5293oOooOoOooO = null;
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.m11698oOooOoOooO(field.getName(), '.').toLowerCase(Locale.ENGLISH);
        }
    };
    private static final /* synthetic */ FieldNamingPolicy[] $VALUES = $values();

    /* renamed from: com.google.gson.FieldNamingPolicy$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public enum C5293oOooOoOooO extends FieldNamingPolicy {
        public C5293oOooOoOooO(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return field.getName();
        }
    }

    private static /* synthetic */ FieldNamingPolicy[] $values() {
        return new FieldNamingPolicy[]{IDENTITY, UPPER_CAMEL_CASE, UPPER_CAMEL_CASE_WITH_SPACES, UPPER_CASE_WITH_UNDERSCORES, LOWER_CASE_WITH_UNDERSCORES, LOWER_CASE_WITH_DASHES, LOWER_CASE_WITH_DOTS};
    }

    private FieldNamingPolicy(String str, int i) {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m11698oOooOoOooO(String str, char c) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m11699oOooooOooo(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char cCharAt = str.charAt(i);
            if (!Character.isLetter(cCharAt)) {
                i++;
            } else if (!Character.isUpperCase(cCharAt)) {
                char upperCase = Character.toUpperCase(cCharAt);
                if (i == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i) + upperCase + str.substring(i + 1);
            }
        }
        return str;
    }

    public static FieldNamingPolicy valueOf(String str) {
        return (FieldNamingPolicy) Enum.valueOf(FieldNamingPolicy.class, str);
    }

    public static FieldNamingPolicy[] values() {
        return (FieldNamingPolicy[]) $VALUES.clone();
    }

    public /* synthetic */ FieldNamingPolicy(String str, int i, C5293oOooOoOooO c5293oOooOoOooO) {
        this(str, i);
    }
}
