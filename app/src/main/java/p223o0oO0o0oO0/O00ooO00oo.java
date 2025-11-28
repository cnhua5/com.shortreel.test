package p223o0oO0o0oO0;

import androidx.camera.video.AudioStats;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p209o0Oooo0Ooo.O000oO000o;
import p209o0Oooo0Ooo.oOOoooOOoo;
import p209o0Oooo0Ooo.oOoOoOoO;
import p223o0oO0o0oO0.oOOoooOOoo;

/* renamed from: o0oO0ʗo0oO0ȩʗ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O00ooO00oo implements O000oO000o {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final Charset f17471O00ooO00oo = Charset.forName("UTF-8");

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final oOoOoOoO f17472O0O0oO0O0o = oOoOoOoO.m16889oOooOoOooO("key").m16893oOooooOooo(C6420oOooOoOooO.m17284oOooooOooo().m17285oOoOoOoO(1).m17286oOooOoOooO()).m16892oOooOoOooO();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final oOoOoOoO f17473O0OOoO0OOo = oOoOoOoO.m16889oOooOoOooO("value").m16893oOooooOooo(C6420oOooOoOooO.m17284oOooooOooo().m17285oOoOoOoO(2).m17286oOooOoOooO()).m16892oOooOoOooO();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final oOOoooOOoo f17474O0Oo0O0Oo0 = new oOOoooOOoo() { // from class: o0oO0ʗo0oO0ȩʗ.O000oŠO000o͗Š
        @Override // p209o0Oooo0Ooo.InterfaceC6360oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public final void mo11630oOooOoOooO(Object obj, Object obj2) {
            O00ooO00oo.m17259oOooooOooo((Map.Entry) obj, (p209o0Oooo0Ooo.O000oO000o) obj2);
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final O0Oo0O0Oo0 f17475O000oO000o = new O0Oo0O0Oo0(this);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOOoooOOoo f17476oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Map f17477oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public OutputStream f17478oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map f17479oOooooOooo;

    /* renamed from: o0oO0ʗo0oO0ȩʗ.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f17480oOooOoOooO;

        static {
            int[] iArr = new int[oOOoooOOoo.oOooOoOooO.values().length];
            f17480oOooOoOooO = iArr;
            try {
                iArr[oOOoooOOoo.oOooOoOooO.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17480oOooOoOooO[oOOoooOOoo.oOooOoOooO.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17480oOooOoOooO[oOOoooOOoo.oOooOoOooO.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public O00ooO00oo(OutputStream outputStream, Map map, Map map2, p209o0Oooo0Ooo.oOOoooOOoo oooooooooo) {
        this.f17478oOooOoOooO = outputStream;
        this.f17479oOooooOooo = map;
        this.f17477oOoOoOoO = map2;
        this.f17476oOOoooOOoo = oooooooooo;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static ByteBuffer m17256O0oOoO0oOo(int i) {
        return ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static oOOoooOOoo m17257OOo0OOo0(oOoOoOoO oooooooo) {
        oOOoooOOoo oooooooooo = (oOOoooOOoo) oooooooo.m16890oOoOoOoO(oOOoooOOoo.class);
        if (oooooooooo != null) {
            return oooooooooo;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static int m17258OOoOOOoO(oOoOoOoO oooooooo) {
        oOOoooOOoo oooooooooo = (oOOoooOOoo) oooooooo.m16890oOoOoOoO(oOOoooOOoo.class);
        if (oooooooooo != null) {
            return oooooooooo.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m17259oOooooOooo(Map.Entry entry, O000oO000o o000oO000o) {
        o000oO000o.mo16884oOoOoOoO(f17472O0O0oO0O0o, entry.getKey());
        o000oO000o.mo16884oOoOoOoO(f17473O0OOoO0OOo, entry.getValue());
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public O000oO000o m17260O0O0oO0O0o(oOoOoOoO oooooooo, double d, boolean z) throws IOException {
        if (z && d == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return this;
        }
        m17273Oo00oOo00o((m17258OOoOOOoO(oooooooo) << 3) | 1);
        this.f17478oOooOoOooO.write(m17256O0oOoO0oOo(8).putDouble(d).array());
        return this;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public O000oO000o m17261O0OOoO0OOo(oOoOoOoO oooooooo, float f, boolean z) throws IOException {
        if (z && f == 0.0f) {
            return this;
        }
        m17273Oo00oOo00o((m17258OOoOOOoO(oooooooo) << 3) | 5);
        this.f17478oOooOoOooO.write(m17256O0oOoO0oOo(4).putFloat(f).array());
        return this;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public O000oO000o m17262O0Oo0O0Oo0(oOoOoOoO oooooooo, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    m17273Oo00oOo00o((m17258OOoOOOoO(oooooooo) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f17471O00ooO00oo);
                    m17273Oo00oOo00o(bytes.length);
                    this.f17478oOooOoOooO.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m17262O0Oo0O0Oo0(oooooooo, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    m17271O0ooO0oo(f17474O0Oo0O0Oo0, oooooooo, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return m17260O0O0oO0O0o(oooooooo, ((Double) obj).doubleValue(), z);
                }
                if (obj instanceof Float) {
                    return m17261O0OOoO0OOo(oooooooo, ((Float) obj).floatValue(), z);
                }
                if (obj instanceof Number) {
                    return m17266O0o0oO0o0o(oooooooo, ((Number) obj).longValue(), z);
                }
                if (obj instanceof Boolean) {
                    return m17268O0oOOO0oOO(oooooooo, ((Boolean) obj).booleanValue(), z);
                }
                if (!(obj instanceof byte[])) {
                    p209o0Oooo0Ooo.oOOoooOOoo oooooooooo = (p209o0Oooo0Ooo.oOOoooOOoo) this.f17479oOooooOooo.get(obj.getClass());
                    if (oooooooooo != null) {
                        return m17271O0ooO0oo(oooooooooo, oooooooo, obj, z);
                    }
                    p209o0Oooo0Ooo.O00ooO00oo o00ooO00oo = (p209o0Oooo0Ooo.O00ooO00oo) this.f17477oOoOoOoO.get(obj.getClass());
                    return o00ooO00oo != null ? m17270O0oooO0ooo(o00ooO00oo, oooooooo, obj, z) : obj instanceof oOoOoOoO ? mo16882O00ooO00oo(oooooooo, ((oOoOoOoO) obj).getNumber()) : obj instanceof Enum ? mo16882O00ooO00oo(oooooooo, ((Enum) obj).ordinal()) : m17271O0ooO0oo(this.f17476oOOoooOOoo, oooooooo, obj, z);
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    m17273Oo00oOo00o((m17258OOoOOOoO(oooooooo) << 3) | 2);
                    m17273Oo00oOo00o(bArr.length);
                    this.f17478oOooOoOooO.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // p209o0Oooo0Ooo.O000oO000o
    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public O00ooO00oo mo16882O00ooO00oo(oOoOoOoO oooooooo, int i) {
        return m17264O0o00O0o00(oooooooo, i, true);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public O00ooO00oo m17264O0o00O0o00(oOoOoOoO oooooooo, int i, boolean z) throws IOException {
        if (!z || i != 0) {
            oOOoooOOoo ooooooooooM17257OOo0OOo0 = m17257OOo0OOo0(oooooooo);
            int i2 = oOooOoOooO.f17480oOooOoOooO[ooooooooooM17257OOo0OOo0.intEncoding().ordinal()];
            if (i2 == 1) {
                m17273Oo00oOo00o(ooooooooooM17257OOo0OOo0.tag() << 3);
                m17273Oo00oOo00o(i);
                return this;
            }
            if (i2 == 2) {
                m17273Oo00oOo00o(ooooooooooM17257OOo0OOo0.tag() << 3);
                m17273Oo00oOo00o((i << 1) ^ (i >> 31));
                return this;
            }
            if (i2 == 3) {
                m17273Oo00oOo00o((ooooooooooM17257OOo0OOo0.tag() << 3) | 5);
                this.f17478oOooOoOooO.write(m17256O0oOoO0oOo(4).putInt(i).array());
                return this;
            }
        }
        return this;
    }

    @Override // p209o0Oooo0Ooo.O000oO000o
    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public O00ooO00oo mo16881O000oO000o(oOoOoOoO oooooooo, long j) {
        return m17266O0o0oO0o0o(oooooooo, j, true);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public O00ooO00oo m17266O0o0oO0o0o(oOoOoOoO oooooooo, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            oOOoooOOoo ooooooooooM17257OOo0OOo0 = m17257OOo0OOo0(oooooooo);
            int i = oOooOoOooO.f17480oOooOoOooO[ooooooooooM17257OOo0OOo0.intEncoding().ordinal()];
            if (i == 1) {
                m17273Oo00oOo00o(ooooooooooM17257OOo0OOo0.tag() << 3);
                m17274Oo0OOOo0OO(j);
                return this;
            }
            if (i == 2) {
                m17273Oo00oOo00o(ooooooooooM17257OOo0OOo0.tag() << 3);
                m17274Oo0OOOo0OO((j >> 63) ^ (j << 1));
                return this;
            }
            if (i == 3) {
                m17273Oo00oOo00o((ooooooooooM17257OOo0OOo0.tag() << 3) | 1);
                this.f17478oOooOoOooO.write(m17256O0oOoO0oOo(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    @Override // p209o0Oooo0Ooo.O000oO000o
    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public O00ooO00oo mo16885oOooOoOooO(oOoOoOoO oooooooo, boolean z) {
        return m17268O0oOOO0oOO(oooooooo, z, true);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public O00ooO00oo m17268O0oOOO0oOO(oOoOoOoO oooooooo, boolean z, boolean z2) {
        return m17264O0o00O0o00(oooooooo, z ? 1 : 0, z2);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final long m17269O0oo0O0oo0(p209o0Oooo0Ooo.oOOoooOOoo oooooooooo, Object obj) throws IOException {
        C6421oOooooOooo c6421oOooooOooo = new C6421oOooooOooo();
        try {
            OutputStream outputStream = this.f17478oOooOoOooO;
            this.f17478oOooOoOooO = c6421oOooooOooo;
            try {
                oooooooooo.mo11630oOooOoOooO(obj, this);
                this.f17478oOooOoOooO = outputStream;
                long jM17287oOooooOooo = c6421oOooooOooo.m17287oOooooOooo();
                c6421oOooooOooo.close();
                return jM17287oOooooOooo;
            } catch (Throwable th) {
                this.f17478oOooOoOooO = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c6421oOooooOooo.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final O00ooO00oo m17270O0oooO0ooo(p209o0Oooo0Ooo.O00ooO00oo o00ooO00oo, oOoOoOoO oooooooo, Object obj, boolean z) {
        this.f17475O000oO000o.m17282oOoOoOoO(oooooooo, z);
        o00ooO00oo.mo11630oOooOoOooO(obj, this.f17475O000oO000o);
        return this;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final O00ooO00oo m17271O0ooO0oo(p209o0Oooo0Ooo.oOOoooOOoo oooooooooo, oOoOoOoO oooooooo, Object obj, boolean z) throws IOException {
        long jM17269O0oo0O0oo0 = m17269O0oo0O0oo0(oooooooooo, obj);
        if (z && jM17269O0oo0O0oo0 == 0) {
            return this;
        }
        m17273Oo00oOo00o((m17258OOoOOOoO(oooooooo) << 3) | 2);
        m17274Oo0OOOo0OO(jM17269O0oo0O0oo0);
        oooooooooo.mo11630oOooOoOooO(obj, this);
        return this;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public O00ooO00oo m17272OOOoOOOo(Object obj) {
        if (obj == null) {
            return this;
        }
        p209o0Oooo0Ooo.oOOoooOOoo oooooooooo = (p209o0Oooo0Ooo.oOOoooOOoo) this.f17479oOooooOooo.get(obj.getClass());
        if (oooooooooo != null) {
            oooooooooo.mo11630oOooOoOooO(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final void m17273Oo00oOo00o(int i) throws IOException {
        while ((i & (-128)) != 0) {
            this.f17478oOooOoOooO.write((i & 127) | 128);
            i >>>= 7;
        }
        this.f17478oOooOoOooO.write(i & 127);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final void m17274Oo0OOOo0OO(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.f17478oOooOoOooO.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.f17478oOooOoOooO.write(((int) j) & 127);
    }

    @Override // p209o0Oooo0Ooo.O000oO000o
    /* renamed from: oOOooşoOOooವş */
    public O000oO000o mo16883oOOoooOOoo(oOoOoOoO oooooooo, double d) {
        return m17260O0O0oO0O0o(oooooooo, d, true);
    }

    @Override // p209o0Oooo0Ooo.O000oO000o
    /* renamed from: oOoOŞoOoO๓Ş */
    public O000oO000o mo16884oOoOoOoO(oOoOoOoO oooooooo, Object obj) {
        return m17262O0Oo0O0Oo0(oooooooo, obj, true);
    }
}
