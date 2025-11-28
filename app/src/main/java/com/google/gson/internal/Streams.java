package com.google.gson.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* loaded from: classes5.dex */
public final class Streams {
    private Streams() {
        throw new UnsupportedOperationException();
    }

    public static JsonElement parse(JsonReader jsonReader) throws JsonParseException {
        boolean z;
        try {
            try {
                jsonReader.peek();
                z = false;
                try {
                    return TypeAdapters.JSON_ELEMENT.read(jsonReader);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return JsonNull.INSTANCE;
                    }
                    throw new JsonSyntaxException(e);
                }
            } catch (MalformedJsonException e2) {
                throw new JsonSyntaxException(e2);
            } catch (IOException e3) {
                throw new JsonIOException(e3);
            } catch (NumberFormatException e4) {
                throw new JsonSyntaxException(e4);
            }
        } catch (EOFException e5) {
            e = e5;
            z = true;
        }
    }

    public static void write(JsonElement jsonElement, JsonWriter jsonWriter) throws IOException {
        TypeAdapters.JSON_ELEMENT.write(jsonWriter, jsonElement);
    }

    public static Writer writerForAppendable(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new C5315oOooooOooo(appendable);
    }

    /* renamed from: com.google.gson.internal.Streams$oOoooĚoOoooюĚ */
    public static final class C5315oOooooOooo extends Writer {

        /* renamed from: O000oŠO000o͗Š */
        public final oOooOoOooO f13061O000oO000o = new oOooOoOooO();

        /* renamed from: oOOooşoOOooವş */
        public final Appendable f13062oOOoooOOoo;

        /* renamed from: com.google.gson.internal.Streams$oOoooĚoOoooюĚ$oOooOęoOooOၑę */
        public static class oOooOoOooO implements CharSequence {

            /* renamed from: O000oŠO000o͗Š */
            public String f13063O000oO000o;

            /* renamed from: oOOooşoOOooವş */
            public char[] f13064oOOoooOOoo;

            public oOooOoOooO() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f13064oOOoooOOoo[i];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f13064oOOoooOOoo.length;
            }

            /* renamed from: oOooOęoOooOၑę */
            public void m11748oOooOoOooO(char[] cArr) {
                this.f13064oOOoooOOoo = cArr;
                this.f13063O000oO000o = null;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.f13064oOOoooOOoo, i, i2 - i);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f13063O000oO000o == null) {
                    this.f13063O000oO000o = new String(this.f13064oOOoooOOoo);
                }
                return this.f13063O000oO000o;
            }

            public /* synthetic */ oOooOoOooO(oOooOoOooO oooooooooo) {
                this();
            }
        }

        public C5315oOooooOooo(Appendable appendable) {
            this.f13062oOOoooOOoo = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            this.f13061O000oO000o.m11748oOooOoOooO(cArr);
            this.f13062oOOoooOOoo.append(this.f13061O000oO000o, i, i2 + i);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) throws IOException {
            this.f13062oOOoooOOoo.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.f13062oOOoooOOoo.append((char) i);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i, int i2) throws IOException {
            this.f13062oOOoooOOoo.append(charSequence, i, i2);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i, int i2) throws IOException {
            Objects.requireNonNull(str);
            this.f13062oOOoooOOoo.append(str, i, i2 + i);
        }
    }
}
