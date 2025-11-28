package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.NumberLimits;
import com.google.gson.internal.TroubleshootingGuide;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.thinkup.core.common.o0.o;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p251oO0ooO0o.C6501oOooooOooo;
import p251oO0ooO0o.oOooOoOooO;

/* loaded from: classes5.dex */
public final class TypeAdapters {
    public static final TypeAdapter<AtomicBoolean> ATOMIC_BOOLEAN;
    public static final TypeAdapterFactory ATOMIC_BOOLEAN_FACTORY;
    public static final TypeAdapter<AtomicInteger> ATOMIC_INTEGER;
    public static final TypeAdapter<AtomicIntegerArray> ATOMIC_INTEGER_ARRAY;
    public static final TypeAdapterFactory ATOMIC_INTEGER_ARRAY_FACTORY;
    public static final TypeAdapterFactory ATOMIC_INTEGER_FACTORY;
    public static final TypeAdapter<BigDecimal> BIG_DECIMAL;
    public static final TypeAdapter<BigInteger> BIG_INTEGER;
    public static final TypeAdapter<BitSet> BIT_SET;
    public static final TypeAdapterFactory BIT_SET_FACTORY;
    public static final TypeAdapter<Boolean> BOOLEAN;
    public static final TypeAdapter<Boolean> BOOLEAN_AS_STRING;
    public static final TypeAdapterFactory BOOLEAN_FACTORY;
    public static final TypeAdapter<Number> BYTE;
    public static final TypeAdapterFactory BYTE_FACTORY;
    public static final TypeAdapter<Calendar> CALENDAR;
    public static final TypeAdapterFactory CALENDAR_FACTORY;
    public static final TypeAdapter<Character> CHARACTER;
    public static final TypeAdapterFactory CHARACTER_FACTORY;
    public static final TypeAdapter<Class> CLASS;
    public static final TypeAdapterFactory CLASS_FACTORY;
    public static final TypeAdapter<Currency> CURRENCY;
    public static final TypeAdapterFactory CURRENCY_FACTORY;
    public static final TypeAdapter<Number> DOUBLE;
    public static final TypeAdapterFactory ENUM_FACTORY;
    public static final TypeAdapter<Number> FLOAT;
    public static final TypeAdapter<InetAddress> INET_ADDRESS;
    public static final TypeAdapterFactory INET_ADDRESS_FACTORY;
    public static final TypeAdapter<Number> INTEGER;
    public static final TypeAdapterFactory INTEGER_FACTORY;
    public static final TypeAdapter<JsonElement> JSON_ELEMENT;
    public static final TypeAdapterFactory JSON_ELEMENT_FACTORY;
    public static final TypeAdapter<LazilyParsedNumber> LAZILY_PARSED_NUMBER;
    public static final TypeAdapter<Locale> LOCALE;
    public static final TypeAdapterFactory LOCALE_FACTORY;
    public static final TypeAdapter<Number> LONG;
    public static final TypeAdapter<Number> SHORT;
    public static final TypeAdapterFactory SHORT_FACTORY;
    public static final TypeAdapter<String> STRING;
    public static final TypeAdapter<StringBuffer> STRING_BUFFER;
    public static final TypeAdapterFactory STRING_BUFFER_FACTORY;
    public static final TypeAdapter<StringBuilder> STRING_BUILDER;
    public static final TypeAdapterFactory STRING_BUILDER_FACTORY;
    public static final TypeAdapterFactory STRING_FACTORY;
    public static final TypeAdapter<URI> URI;
    public static final TypeAdapterFactory URI_FACTORY;
    public static final TypeAdapter<URL> URL;
    public static final TypeAdapterFactory URL_FACTORY;
    public static final TypeAdapter<UUID> UUID;
    public static final TypeAdapterFactory UUID_FACTORY;

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O000oŠO000o͗Š */
    public class O000oO000o extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public Character read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            if (strNextString.length() == 1) {
                return Character.valueOf(strNextString.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + strNextString + "; at " + jsonReader.getPreviousPath());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, Character ch) throws IOException {
            jsonWriter.value(ch == null ? null : String.valueOf(ch));
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O00ooťO00ooӂť */
    public class O00ooO00oo extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public String read(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek != JsonToken.NULL) {
                return jsonTokenPeek == JsonToken.BOOLEAN ? Boolean.toString(jsonReader.nextBoolean()) : jsonReader.nextString();
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, String str) throws IOException {
            jsonWriter.value(str);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0O0oŦO0O0oࢼŦ */
    public class O0O0oO0O0o extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public BigDecimal read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            try {
                return NumberLimits.parseBigDecimal(strNextString);
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as BigDecimal; at path " + jsonReader.getPreviousPath(), e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, BigDecimal bigDecimal) throws IOException {
            jsonWriter.value(bigDecimal);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0OOoŨO0OOoચŨ */
    public class O0OOoO0OOo extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public BigInteger read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            try {
                return NumberLimits.parseBigInteger(strNextString);
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as BigInteger; at path " + jsonReader.getPreviousPath(), e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, BigInteger bigInteger) throws IOException {
            jsonWriter.value(bigInteger);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0Oo0ũO0Oo0ಒũ */
    public class O0Oo0O0Oo0 extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public LazilyParsedNumber read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return new LazilyParsedNumber(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, LazilyParsedNumber lazilyParsedNumber) throws IOException {
            jsonWriter.value(lazilyParsedNumber);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0OooūO0Oooېū */
    public class C5325O0OooO0Ooo extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public StringBuilder read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return new StringBuilder(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, StringBuilder sb) throws IOException {
            jsonWriter.value(sb == null ? null : sb.toString());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0o00ŬO0o00̹Ŭ */
    public class O0o00O0o00 extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public Class read(JsonReader jsonReader) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?\nSee " + TroubleshootingGuide.createUrl("java-lang-class-unsupported"));
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?\nSee " + TroubleshootingGuide.createUrl("java-lang-class-unsupported"));
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0o0OŮO0o0OࢎŮ */
    public class C5326O0o0OO0o0O extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public StringBuffer read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return new StringBuffer(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, StringBuffer stringBuffer) throws IOException {
            jsonWriter.value(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0o0oůO0o0oͻů */
    public class C5327O0o0oO0o0o extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public URL read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            if (strNextString.equals(AbstractJsonLexerKt.NULL)) {
                return null;
            }
            return new URL(strNextString);
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, URL url) throws IOException {
            jsonWriter.value(url == null ? null : url.toExternalForm());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0oO0űO0oO0ƙű */
    public class C5328O0oO0O0oO0 extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public URI read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                String strNextString = jsonReader.nextString();
                if (strNextString.equals(AbstractJsonLexerKt.NULL)) {
                    return null;
                }
                return new URI(strNextString);
            } catch (URISyntaxException e) {
                throw new JsonIOException(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, URI uri) throws IOException {
            jsonWriter.value(uri == null ? null : uri.toASCIIString());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0oOOŲO0oOOࢲŲ */
    public class C5329O0oOOO0oOO extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public InetAddress read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return InetAddress.getByName(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, InetAddress inetAddress) throws IOException {
            jsonWriter.value(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0oOoųO0oOoৈų */
    public class C5330O0oOoO0oOo extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public UUID read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            try {
                return UUID.fromString(strNextString);
            } catch (IllegalArgumentException e) {
                throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as UUID; at path " + jsonReader.getPreviousPath(), e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, UUID uuid) throws IOException {
            jsonWriter.value(uuid == null ? null : uuid.toString());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0oo0ŴO0oo0ဉŴ */
    public class C5331O0oo0O0oo0 extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public Currency read(JsonReader jsonReader) throws IOException {
            String strNextString = jsonReader.nextString();
            try {
                return Currency.getInstance(strNextString);
            } catch (IllegalArgumentException e) {
                throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as Currency; at path " + jsonReader.getPreviousPath(), e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, Currency currency) throws IOException {
            jsonWriter.value(currency.getCurrencyCode());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0oooŷO0oooـŷ */
    public class C5332O0oooO0ooo extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public Locale read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(jsonReader.nextString(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            return (strNextToken2 == null && strNextToken3 == null) ? new Locale(strNextToken) : strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, Locale locale) throws IOException {
            jsonWriter.value(locale == null ? null : locale.toString());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$O0ooŵO0ooॷŵ */
    public class O0ooO0oo extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public Calendar read(JsonReader jsonReader) throws IOException, NumberFormatException {
            int iNextInt;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (jsonReader.peek() != JsonToken.END_OBJECT) {
                String strNextName = jsonReader.nextName();
                iNextInt = jsonReader.nextInt();
                strNextName.getClass();
                switch (strNextName) {
                    case "dayOfMonth":
                        i3 = iNextInt;
                        break;
                    case "minute":
                        i5 = iNextInt;
                        break;
                    case "second":
                        i6 = iNextInt;
                        break;
                    case "year":
                        i = iNextInt;
                        break;
                    case "month":
                        i2 = iNextInt;
                        break;
                    case "hourOfDay":
                        i4 = iNextInt;
                        break;
                }
            }
            jsonReader.endObject();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, Calendar calendar) throws IOException {
            if (calendar == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("year");
            jsonWriter.value(calendar.get(1));
            jsonWriter.name(o.C0542o.mm);
            jsonWriter.value(calendar.get(2));
            jsonWriter.name("dayOfMonth");
            jsonWriter.value(calendar.get(5));
            jsonWriter.name("hourOfDay");
            jsonWriter.value(calendar.get(11));
            jsonWriter.name("minute");
            jsonWriter.value(calendar.get(12));
            jsonWriter.name("second");
            jsonWriter.value(calendar.get(13));
            jsonWriter.endObject();
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$OOOoźOOOoօź */
    public class OOOoOOOo implements TypeAdapterFactory {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ TypeAdapter f13108O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ TypeToken f13109oOOoooOOoo;

        public OOOoOOOo(TypeToken typeToken, TypeAdapter typeAdapter) {
            this.f13109oOOoooOOoo = typeToken;
            this.f13108O000oO000o = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson, TypeToken typeToken) {
            if (typeToken.equals(this.f13109oOOoooOOoo)) {
                return this.f13108O000oO000o;
            }
            return null;
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$OOo0ŻOOo0૭Ż */
    public class OOo0OOo0 implements TypeAdapterFactory {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ TypeAdapter f13110O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ Class f13111oOOoooOOoo;

        public OOo0OOo0(Class cls, TypeAdapter typeAdapter) {
            this.f13111oOOoooOOoo = cls;
            this.f13110O000oO000o = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson, TypeToken typeToken) {
            if (typeToken.getRawType() == this.f13111oOOoooOOoo) {
                return this.f13110O000oO000o;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f13111oOOoooOOoo.getName() + ",adapter=" + this.f13110O000oO000o + "]";
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$OOoOŽOOoOࣗŽ */
    public class C5333OOoOOOoO extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public BitSet read(JsonReader jsonReader) throws IOException, NumberFormatException {
            BitSet bitSet = new BitSet();
            jsonReader.beginArray();
            JsonToken jsonTokenPeek = jsonReader.peek();
            int i = 0;
            while (jsonTokenPeek != JsonToken.END_ARRAY) {
                int i2 = Oo0o0Oo0o0.f13122oOooOoOooO[jsonTokenPeek.ordinal()];
                boolean zNextBoolean = true;
                if (i2 == 1 || i2 == 2) {
                    int iNextInt = jsonReader.nextInt();
                    if (iNextInt == 0) {
                        zNextBoolean = false;
                    } else if (iNextInt != 1) {
                        throw new JsonSyntaxException("Invalid bitset value " + iNextInt + ", expected 0 or 1; at path " + jsonReader.getPreviousPath());
                    }
                } else {
                    if (i2 != 3) {
                        throw new JsonSyntaxException("Invalid bitset value type: " + jsonTokenPeek + "; at path " + jsonReader.getPath());
                    }
                    zNextBoolean = jsonReader.nextBoolean();
                }
                if (zNextBoolean) {
                    bitSet.set(i);
                }
                i++;
                jsonTokenPeek = jsonReader.peek();
            }
            jsonReader.endArray();
            return bitSet;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, BitSet bitSet) throws IOException {
            jsonWriter.beginArray();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                jsonWriter.value(bitSet.get(i) ? 1L : 0L);
            }
            jsonWriter.endArray();
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$Oo00oƀOo00oરƀ */
    public class Oo00oOo00o implements TypeAdapterFactory {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ Class f13112O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final /* synthetic */ TypeAdapter f13113O00ooO00oo;

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ Class f13114oOOoooOOoo;

        public Oo00oOo00o(Class cls, Class cls2, TypeAdapter typeAdapter) {
            this.f13114oOOoooOOoo = cls;
            this.f13112O000oO000o = cls2;
            this.f13113O00ooO00oo = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson, TypeToken typeToken) {
            Class rawType = typeToken.getRawType();
            if (rawType == this.f13114oOOoooOOoo || rawType == this.f13112O000oO000o) {
                return this.f13113O00ooO00oo;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f13112O000oO000o.getName() + "+" + this.f13114oOOoooOOoo.getName() + ",adapter=" + this.f13113O00ooO00oo + "]";
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$Oo0OOƂOo0OOஐƂ */
    public class Oo0OOOo0OO implements TypeAdapterFactory {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ Class f13115O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final /* synthetic */ TypeAdapter f13116O00ooO00oo;

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ Class f13117oOOoooOOoo;

        public Oo0OOOo0OO(Class cls, Class cls2, TypeAdapter typeAdapter) {
            this.f13117oOOoooOOoo = cls;
            this.f13115O000oO000o = cls2;
            this.f13116O00ooO00oo = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson, TypeToken typeToken) {
            Class rawType = typeToken.getRawType();
            if (rawType == this.f13117oOOoooOOoo || rawType == this.f13115O000oO000o) {
                return this.f13116O00ooO00oo;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f13117oOOoooOOoo.getName() + "+" + this.f13115O000oO000o.getName() + ",adapter=" + this.f13116O00ooO00oo + "]";
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$Oo0OoƃOo0Oo෦ƃ */
    public class C5334Oo0OoOo0Oo implements TypeAdapterFactory {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ TypeAdapter f13118O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ Class f13119oOOoooOOoo;

        /* renamed from: com.google.gson.internal.bind.TypeAdapters$Oo0OoƃOo0Oo෦ƃ$oOooOęoOooOၑę */
        public class oOooOoOooO extends TypeAdapter {

            /* renamed from: oOooOęoOooOၑę */
            public final /* synthetic */ Class f13120oOooOoOooO;

            public oOooOoOooO(Class cls) {
                this.f13120oOooOoOooO = cls;
            }

            @Override // com.google.gson.TypeAdapter
            public Object read(JsonReader jsonReader) throws IOException {
                Object obj = C5334Oo0OoOo0Oo.this.f13118O000oO000o.read(jsonReader);
                if (obj == null || this.f13120oOooOoOooO.isInstance(obj)) {
                    return obj;
                }
                throw new JsonSyntaxException("Expected a " + this.f13120oOooOoOooO.getName() + " but was " + obj.getClass().getName() + "; at path " + jsonReader.getPreviousPath());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Object obj) throws IOException {
                C5334Oo0OoOo0Oo.this.f13118O000oO000o.write(jsonWriter, obj);
            }
        }

        public C5334Oo0OoOo0Oo(Class cls, TypeAdapter typeAdapter) {
            this.f13119oOOoooOOoo = cls;
            this.f13118O000oO000o = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public TypeAdapter create(Gson gson, TypeToken typeToken) {
            Class<?> rawType = typeToken.getRawType();
            if (this.f13119oOOoooOOoo.isAssignableFrom(rawType)) {
                return new oOooOoOooO(rawType);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f13119oOOoooOOoo.getName() + ",adapter=" + this.f13118O000oO000o + "]";
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$Oo0o0ƄOo0o0కƄ */
    public static /* synthetic */ class Oo0o0Oo0o0 {

        /* renamed from: oOooOęoOooOၑę */
        public static final /* synthetic */ int[] f13122oOooOoOooO;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f13122oOooOoOooO = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13122oOooOoOooO[JsonToken.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13122oOooOoOooO[JsonToken.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$Oo0oOƆOo0oOࡂƆ */
    public class C5335Oo0oOOo0oO extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public Boolean read(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek != JsonToken.NULL) {
                return jsonTokenPeek == JsonToken.STRING ? Boolean.valueOf(Boolean.parseBoolean(jsonReader.nextString())) : Boolean.valueOf(jsonReader.nextBoolean());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, Boolean bool) throws IOException {
            jsonWriter.value(bool);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$OoO0OƌOoO0Oҏƌ */
    public class OoO0OOoO0O extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                int iNextInt = jsonReader.nextInt();
                if (iNextInt <= 65535 && iNextInt >= -32768) {
                    return Short.valueOf((short) iNextInt);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iNextInt + " to short; at path " + jsonReader.getPreviousPath());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            if (number == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(number.shortValue());
            }
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$OoO0oƋOoO0oǯƋ */
    public class C5336OoO0oOoO0o extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                int iNextInt = jsonReader.nextInt();
                if (iNextInt <= 255 && iNextInt >= -128) {
                    return Byte.valueOf((byte) iNextInt);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iNextInt + " to byte; at path " + jsonReader.getPreviousPath());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            if (number == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(number.byteValue());
            }
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$OoO0ƊOoO0јƊ */
    public class C5337OoO0OoO0 extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public Boolean read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Boolean.valueOf(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, Boolean bool) throws IOException {
            jsonWriter.value(bool == null ? AbstractJsonLexerKt.NULL : bool.toString());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$OoOO0ƏOoOO0ҞƏ */
    public class OoOO0OoOO0 extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Integer.valueOf(jsonReader.nextInt());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            if (number == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(number.intValue());
            }
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$OoOoOƓOoOoOಢƓ */
    public class OoOoOOoOoO extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public AtomicBoolean read(JsonReader jsonReader) {
            return new AtomicBoolean(jsonReader.nextBoolean());
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, AtomicBoolean atomicBoolean) throws IOException {
            jsonWriter.value(atomicBoolean.get());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$OoOoƒOoOoतƒ */
    public class C5338OoOoOoOo extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public AtomicInteger read(JsonReader jsonReader) {
            try {
                return new AtomicInteger(jsonReader.nextInt());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, AtomicInteger atomicInteger) throws IOException {
            jsonWriter.value(atomicInteger.get());
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$oOOooşoOOooವş */
    public class C5339oOOoooOOoo extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Double.valueOf(jsonReader.nextDouble());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            if (number == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(number.doubleValue());
            }
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$oOoOŞoOoO๓Ş */
    public class C5340oOoOoOoO extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Float.valueOf((float) jsonReader.nextDouble());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            if (number == null) {
                jsonWriter.nullValue();
                return;
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
            }
            jsonWriter.value(number);
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$oOooOęoOooOၑę */
    public class C5341oOooOoOooO extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOooOęoOooOၑę */
        public AtomicIntegerArray read(JsonReader jsonReader) throws IOException {
            ArrayList arrayList = new ArrayList();
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                try {
                    arrayList.add(Integer.valueOf(jsonReader.nextInt()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            jsonReader.endArray();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: oOoooĚoOoooюĚ */
        public void write(JsonWriter jsonWriter, AtomicIntegerArray atomicIntegerArray) throws IOException {
            jsonWriter.beginArray();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                jsonWriter.value(atomicIntegerArray.get(i));
            }
            jsonWriter.endArray();
        }
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$oOoooĚoOoooюĚ */
    public class C5342oOooooOooo extends TypeAdapter {
        @Override // com.google.gson.TypeAdapter
        public Number read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            try {
                return Long.valueOf(jsonReader.nextLong());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, Number number) throws IOException {
            if (number == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(number.longValue());
            }
        }
    }

    static {
        TypeAdapter<Class> typeAdapterNullSafe = new O0o00O0o00().nullSafe();
        CLASS = typeAdapterNullSafe;
        CLASS_FACTORY = newFactory(Class.class, typeAdapterNullSafe);
        TypeAdapter<BitSet> typeAdapterNullSafe2 = new C5333OOoOOOoO().nullSafe();
        BIT_SET = typeAdapterNullSafe2;
        BIT_SET_FACTORY = newFactory(BitSet.class, typeAdapterNullSafe2);
        C5335Oo0oOOo0oO c5335Oo0oOOo0oO = new C5335Oo0oOOo0oO();
        BOOLEAN = c5335Oo0oOOo0oO;
        BOOLEAN_AS_STRING = new C5337OoO0OoO0();
        BOOLEAN_FACTORY = newFactory(Boolean.TYPE, Boolean.class, c5335Oo0oOOo0oO);
        C5336OoO0oOoO0o c5336OoO0oOoO0o = new C5336OoO0oOoO0o();
        BYTE = c5336OoO0oOoO0o;
        BYTE_FACTORY = newFactory(Byte.TYPE, Byte.class, c5336OoO0oOoO0o);
        OoO0OOoO0O ooO0OOoO0O = new OoO0OOoO0O();
        SHORT = ooO0OOoO0O;
        SHORT_FACTORY = newFactory(Short.TYPE, Short.class, ooO0OOoO0O);
        OoOO0OoOO0 ooOO0OoOO0 = new OoOO0OoOO0();
        INTEGER = ooOO0OoOO0;
        INTEGER_FACTORY = newFactory(Integer.TYPE, Integer.class, ooOO0OoOO0);
        TypeAdapter<AtomicInteger> typeAdapterNullSafe3 = new C5338OoOoOoOo().nullSafe();
        ATOMIC_INTEGER = typeAdapterNullSafe3;
        ATOMIC_INTEGER_FACTORY = newFactory(AtomicInteger.class, typeAdapterNullSafe3);
        TypeAdapter<AtomicBoolean> typeAdapterNullSafe4 = new OoOoOOoOoO().nullSafe();
        ATOMIC_BOOLEAN = typeAdapterNullSafe4;
        ATOMIC_BOOLEAN_FACTORY = newFactory(AtomicBoolean.class, typeAdapterNullSafe4);
        TypeAdapter<AtomicIntegerArray> typeAdapterNullSafe5 = new C5341oOooOoOooO().nullSafe();
        ATOMIC_INTEGER_ARRAY = typeAdapterNullSafe5;
        ATOMIC_INTEGER_ARRAY_FACTORY = newFactory(AtomicIntegerArray.class, typeAdapterNullSafe5);
        LONG = new C5342oOooooOooo();
        FLOAT = new C5340oOoOoOoO();
        DOUBLE = new C5339oOOoooOOoo();
        O000oO000o o000oO000o = new O000oO000o();
        CHARACTER = o000oO000o;
        CHARACTER_FACTORY = newFactory(Character.TYPE, Character.class, o000oO000o);
        O00ooO00oo o00ooO00oo = new O00ooO00oo();
        STRING = o00ooO00oo;
        BIG_DECIMAL = new O0O0oO0O0o();
        BIG_INTEGER = new O0OOoO0OOo();
        LAZILY_PARSED_NUMBER = new O0Oo0O0Oo0();
        STRING_FACTORY = newFactory(String.class, o00ooO00oo);
        C5325O0OooO0Ooo c5325O0OooO0Ooo = new C5325O0OooO0Ooo();
        STRING_BUILDER = c5325O0OooO0Ooo;
        STRING_BUILDER_FACTORY = newFactory(StringBuilder.class, c5325O0OooO0Ooo);
        C5326O0o0OO0o0O c5326O0o0OO0o0O = new C5326O0o0OO0o0O();
        STRING_BUFFER = c5326O0o0OO0o0O;
        STRING_BUFFER_FACTORY = newFactory(StringBuffer.class, c5326O0o0OO0o0O);
        C5327O0o0oO0o0o c5327O0o0oO0o0o = new C5327O0o0oO0o0o();
        URL = c5327O0o0oO0o0o;
        URL_FACTORY = newFactory(URL.class, c5327O0o0oO0o0o);
        C5328O0oO0O0oO0 c5328O0oO0O0oO0 = new C5328O0oO0O0oO0();
        URI = c5328O0oO0O0oO0;
        URI_FACTORY = newFactory(URI.class, c5328O0oO0O0oO0);
        C5329O0oOOO0oOO c5329O0oOOO0oOO = new C5329O0oOOO0oOO();
        INET_ADDRESS = c5329O0oOOO0oOO;
        INET_ADDRESS_FACTORY = newTypeHierarchyFactory(InetAddress.class, c5329O0oOOO0oOO);
        C5330O0oOoO0oOo c5330O0oOoO0oOo = new C5330O0oOoO0oOo();
        UUID = c5330O0oOoO0oOo;
        UUID_FACTORY = newFactory(UUID.class, c5330O0oOoO0oOo);
        TypeAdapter<Currency> typeAdapterNullSafe6 = new C5331O0oo0O0oo0().nullSafe();
        CURRENCY = typeAdapterNullSafe6;
        CURRENCY_FACTORY = newFactory(Currency.class, typeAdapterNullSafe6);
        O0ooO0oo o0ooO0oo = new O0ooO0oo();
        CALENDAR = o0ooO0oo;
        CALENDAR_FACTORY = newFactoryForMultipleTypes(Calendar.class, GregorianCalendar.class, o0ooO0oo);
        C5332O0oooO0ooo c5332O0oooO0ooo = new C5332O0oooO0ooo();
        LOCALE = c5332O0oooO0ooo;
        LOCALE_FACTORY = newFactory(Locale.class, c5332O0oooO0ooo);
        C6501oOooooOooo c6501oOooooOooo = C6501oOooooOooo.f18034oOooOoOooO;
        JSON_ELEMENT = c6501oOooooOooo;
        JSON_ELEMENT_FACTORY = newTypeHierarchyFactory(JsonElement.class, c6501oOooooOooo);
        ENUM_FACTORY = oOooOoOooO.f18030oOOoooOOoo;
    }

    private TypeAdapters() {
        throw new UnsupportedOperationException();
    }

    public static <TT> TypeAdapterFactory newFactory(TypeToken<TT> typeToken, TypeAdapter<TT> typeAdapter) {
        return new OOOoOOOo(typeToken, typeAdapter);
    }

    public static <TT> TypeAdapterFactory newFactoryForMultipleTypes(Class<TT> cls, Class<? extends TT> cls2, TypeAdapter<? super TT> typeAdapter) {
        return new Oo0OOOo0OO(cls, cls2, typeAdapter);
    }

    public static <T1> TypeAdapterFactory newTypeHierarchyFactory(Class<T1> cls, TypeAdapter<T1> typeAdapter) {
        return new C5334Oo0OoOo0Oo(cls, typeAdapter);
    }

    public static <TT> TypeAdapterFactory newFactory(Class<TT> cls, TypeAdapter<TT> typeAdapter) {
        return new OOo0OOo0(cls, typeAdapter);
    }

    public static <TT> TypeAdapterFactory newFactory(Class<TT> cls, Class<TT> cls2, TypeAdapter<? super TT> typeAdapter) {
        return new Oo00oOo00o(cls, cls2, typeAdapter);
    }
}
