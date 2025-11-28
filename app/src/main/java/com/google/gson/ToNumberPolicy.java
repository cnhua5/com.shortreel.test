package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.NumberLimits;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public abstract class ToNumberPolicy implements ToNumberStrategy {
    public static final ToNumberPolicy DOUBLE = new C5300oOooOoOooO("DOUBLE", 0);
    public static final ToNumberPolicy LAZILY_PARSED_NUMBER = new ToNumberPolicy("LAZILY_PARSED_NUMBER", 1) { // from class: com.google.gson.ToNumberPolicy.oOoooĚoOoooюĚ
        {
            C5300oOooOoOooO c5300oOooOoOooO = null;
        }

        @Override // com.google.gson.ToNumberStrategy
        public Number readNumber(JsonReader jsonReader) {
            return new LazilyParsedNumber(jsonReader.nextString());
        }
    };
    public static final ToNumberPolicy LONG_OR_DOUBLE = new ToNumberPolicy("LONG_OR_DOUBLE", 2) { // from class: com.google.gson.ToNumberPolicy.oOoOŞoOoO๓Ş
        {
            C5300oOooOoOooO c5300oOooOoOooO = null;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Number m11709oOooOoOooO(String str, JsonReader jsonReader) throws MalformedJsonException, NumberFormatException {
            try {
                Double dValueOf = Double.valueOf(str);
                if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                    if (!jsonReader.isLenient()) {
                        throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + jsonReader.getPreviousPath());
                    }
                }
                return dValueOf;
            } catch (NumberFormatException e) {
                throw new JsonParseException("Cannot parse " + str + "; at path " + jsonReader.getPreviousPath(), e);
            }
        }

        @Override // com.google.gson.ToNumberStrategy
        public Number readNumber(JsonReader jsonReader) throws IOException {
            String strNextString = jsonReader.nextString();
            if (strNextString.indexOf(46) >= 0) {
                return m11709oOooOoOooO(strNextString, jsonReader);
            }
            try {
                return Long.valueOf(Long.parseLong(strNextString));
            } catch (NumberFormatException unused) {
                return m11709oOooOoOooO(strNextString, jsonReader);
            }
        }
    };
    public static final ToNumberPolicy BIG_DECIMAL = new ToNumberPolicy("BIG_DECIMAL", 3) { // from class: com.google.gson.ToNumberPolicy.oOOooşoOOooವş
        {
            C5300oOooOoOooO c5300oOooOoOooO = null;
        }

        @Override // com.google.gson.ToNumberStrategy
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BigDecimal readNumber(JsonReader jsonReader) throws IOException {
            String strNextString = jsonReader.nextString();
            try {
                return NumberLimits.parseBigDecimal(strNextString);
            } catch (NumberFormatException e) {
                throw new JsonParseException("Cannot parse " + strNextString + "; at path " + jsonReader.getPreviousPath(), e);
            }
        }
    };
    private static final /* synthetic */ ToNumberPolicy[] $VALUES = $values();

    /* renamed from: com.google.gson.ToNumberPolicy$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public enum C5300oOooOoOooO extends ToNumberPolicy {
        public C5300oOooOoOooO(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.ToNumberStrategy
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Double readNumber(JsonReader jsonReader) {
            return Double.valueOf(jsonReader.nextDouble());
        }
    }

    private static /* synthetic */ ToNumberPolicy[] $values() {
        return new ToNumberPolicy[]{DOUBLE, LAZILY_PARSED_NUMBER, LONG_OR_DOUBLE, BIG_DECIMAL};
    }

    private ToNumberPolicy(String str, int i) {
    }

    public static ToNumberPolicy valueOf(String str) {
        return (ToNumberPolicy) Enum.valueOf(ToNumberPolicy.class, str);
    }

    public static ToNumberPolicy[] values() {
        return (ToNumberPolicy[]) $VALUES.clone();
    }

    public /* synthetic */ ToNumberPolicy(String str, int i, C5300oOooOoOooO c5300oOooOoOooO) {
        this(str, i);
    }
}
