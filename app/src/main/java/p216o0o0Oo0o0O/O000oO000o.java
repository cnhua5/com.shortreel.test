package p216o0o0Oo0o0O;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.json.NumberedEnum;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import p209o0Oooo0Ooo.O00ooO00oo;
import p209o0Oooo0Ooo.O0O0oO0O0o;
import p209o0Oooo0Ooo.oOOoooOOoo;
import p209o0Oooo0Ooo.oOoOoOoO;

/* renamed from: o0o0Oʕo0o0Oஶʕ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O000oO000o implements p209o0Oooo0Ooo.O000oO000o, O0O0oO0O0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Map f17347O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final oOOoooOOoo f17348O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean f17349O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Map f17350oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final JsonWriter f17351oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public O000oO000o f17352oOooOoOooO = null;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean f17353oOooooOooo = true;

    public O000oO000o(Writer writer, Map map, Map map2, oOOoooOOoo oooooooooo, boolean z) {
        this.f17351oOoOoOoO = new JsonWriter(writer);
        this.f17350oOOoooOOoo = map;
        this.f17347O000oO000o = map2;
        this.f17348O00ooO00oo = oooooooooo;
        this.f17349O0O0oO0O0o = z;
    }

    @Override // p209o0Oooo0Ooo.O000oO000o
    /* renamed from: O000oŠO000o͗Š */
    public p209o0Oooo0Ooo.O000oO000o mo16881O000oO000o(oOoOoOoO oooooooo, long j) {
        return m17048O0oOOO0oOO(oooooooo.m16891oOooooOooo(), j);
    }

    @Override // p209o0Oooo0Ooo.O000oO000o
    /* renamed from: O00ooťO00ooӂť */
    public p209o0Oooo0Ooo.O000oO000o mo16882O00ooO00oo(oOoOoOoO oooooooo, int i) {
        return m17047O0oO0O0oO0(oooooooo.m16891oOooooOooo(), i);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public O000oO000o m17041O0OOoO0OOo(double d) throws IOException {
        m17058Oo0OoOo0Oo();
        this.f17351oOoOoOoO.value(d);
        return this;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public O000oO000o m17042O0Oo0O0Oo0(int i) throws IOException {
        m17058Oo0OoOo0Oo();
        this.f17351oOoOoOoO.value(i);
        return this;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public O000oO000o m17043O0OooO0Ooo(long j) throws IOException {
        m17058Oo0OoOo0Oo();
        this.f17351oOoOoOoO.value(j);
        return this;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public O000oO000o m17044O0o00O0o00(Object obj, boolean z) {
        if (z && m17053OOOoOOOo(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f17351oOoOoOoO.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f17351oOoOoOoO.value((Number) obj);
            return this;
        }
        int i = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f17351oOoOoOoO.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m17044O0o00O0o00(it.next(), false);
                }
                this.f17351oOoOoOoO.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f17351oOoOoOoO.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m17049O0oOoO0oOo((String) key, entry.getValue());
                    } catch (ClassCastException e) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.f17351oOoOoOoO.endObject();
                return this;
            }
            oOOoooOOoo oooooooooo = (oOOoooOOoo) this.f17350oOOoooOOoo.get(obj.getClass());
            if (oooooooooo != null) {
                return m17055OOoOOOoO(oooooooooo, obj, z);
            }
            O00ooO00oo o00ooO00oo = (O00ooO00oo) this.f17347O000oO000o.get(obj.getClass());
            if (o00ooO00oo != null) {
                o00ooO00oo.mo11630oOooOoOooO(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return m17055OOoOOOoO(this.f17348O00ooO00oo, obj, z);
            }
            if (obj instanceof NumberedEnum) {
                m17042O0Oo0O0Oo0(((NumberedEnum) obj).getNumber());
                return this;
            }
            mo16887oOooooOooo(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return m17051O0oooO0ooo((byte[]) obj);
        }
        this.f17351oOoOoOoO.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i < length) {
                this.f17351oOoOoOoO.value(r6[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                m17043O0OooO0Ooo(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.f17351oOoOoOoO.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.f17351oOoOoOoO.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                m17044O0o00O0o00(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                m17044O0o00O0o00(obj2, false);
            }
        }
        this.f17351oOoOoOoO.endArray();
        return this;
    }

    @Override // p209o0Oooo0Ooo.O0O0oO0O0o
    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public O000oO000o mo16887oOooooOooo(String str) throws IOException {
        m17058Oo0OoOo0Oo();
        this.f17351oOoOoOoO.value(str);
        return this;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public O000oO000o m17046O0o0oO0o0o(String str, double d) throws IOException {
        m17058Oo0OoOo0Oo();
        this.f17351oOoOoOoO.name(str);
        return m17041O0OOoO0OOo(d);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public O000oO000o m17047O0oO0O0oO0(String str, int i) throws IOException {
        m17058Oo0OoOo0Oo();
        this.f17351oOoOoOoO.name(str);
        return m17042O0Oo0O0Oo0(i);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public O000oO000o m17048O0oOOO0oOO(String str, long j) throws IOException {
        m17058Oo0OoOo0Oo();
        this.f17351oOoOoOoO.name(str);
        return m17043O0OooO0Ooo(j);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public O000oO000o m17049O0oOoO0oOo(String str, Object obj) {
        return this.f17349O0O0oO0O0o ? m17057Oo0OOOo0OO(str, obj) : m17056Oo00oOo00o(str, obj);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public O000oO000o m17050O0oo0O0oo0(String str, boolean z) throws IOException {
        m17058Oo0OoOo0Oo();
        this.f17351oOoOoOoO.name(str);
        return mo16886O0O0oO0O0o(z);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public O000oO000o m17051O0oooO0ooo(byte[] bArr) throws IOException {
        m17058Oo0OoOo0Oo();
        if (bArr == null) {
            this.f17351oOoOoOoO.nullValue();
            return this;
        }
        this.f17351oOoOoOoO.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    @Override // p209o0Oooo0Ooo.O0O0oO0O0o
    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public O000oO000o mo16886O0O0oO0O0o(boolean z) throws IOException {
        m17058Oo0OoOo0Oo();
        this.f17351oOoOoOoO.value(z);
        return this;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final boolean m17053OOOoOOOo(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public void m17054OOo0OOo0() {
        m17058Oo0OoOo0Oo();
        this.f17351oOoOoOoO.flush();
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public O000oO000o m17055OOoOOOoO(oOOoooOOoo oooooooooo, Object obj, boolean z) throws IOException {
        if (!z) {
            this.f17351oOoOoOoO.beginObject();
        }
        oooooooooo.mo11630oOooOoOooO(obj, this);
        if (!z) {
            this.f17351oOoOoOoO.endObject();
        }
        return this;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final O000oO000o m17056Oo00oOo00o(String str, Object obj) throws IOException {
        m17058Oo0OoOo0Oo();
        this.f17351oOoOoOoO.name(str);
        if (obj != null) {
            return m17044O0o00O0o00(obj, false);
        }
        this.f17351oOoOoOoO.nullValue();
        return this;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final O000oO000o m17057Oo0OOOo0OO(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        m17058Oo0OoOo0Oo();
        this.f17351oOoOoOoO.name(str);
        return m17044O0o00O0o00(obj, false);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final void m17058Oo0OoOo0Oo() throws IOException {
        if (!this.f17353oOooooOooo) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        O000oO000o o000oO000o = this.f17352oOooOoOooO;
        if (o000oO000o != null) {
            o000oO000o.m17058Oo0OoOo0Oo();
            this.f17352oOooOoOooO.f17353oOooooOooo = false;
            this.f17352oOooOoOooO = null;
            this.f17351oOoOoOoO.endObject();
        }
    }

    @Override // p209o0Oooo0Ooo.O000oO000o
    /* renamed from: oOOooşoOOooವş */
    public p209o0Oooo0Ooo.O000oO000o mo16883oOOoooOOoo(oOoOoOoO oooooooo, double d) {
        return m17046O0o0oO0o0o(oooooooo.m16891oOooooOooo(), d);
    }

    @Override // p209o0Oooo0Ooo.O000oO000o
    /* renamed from: oOoOŞoOoO๓Ş */
    public p209o0Oooo0Ooo.O000oO000o mo16884oOoOoOoO(oOoOoOoO oooooooo, Object obj) {
        return m17049O0oOoO0oOo(oooooooo.m16891oOooooOooo(), obj);
    }

    @Override // p209o0Oooo0Ooo.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public p209o0Oooo0Ooo.O000oO000o mo16885oOooOoOooO(oOoOoOoO oooooooo, boolean z) {
        return m17050O0oo0O0oo0(oooooooo.m16891oOooooOooo(), z);
    }
}
