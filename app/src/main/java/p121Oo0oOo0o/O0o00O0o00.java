package p121Oo0oOo0o;

import com.google.common.base.O000oO000o;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: Oo0oɚOo0oϨɚ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0o00O0o00 implements O0Oo0O0Oo0 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final O0o00O0o00 f3372oOoOoOoO = new O0o00O0o00(Collections.EMPTY_MAP);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f3373oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map f3374oOooooOooo;

    public O0o00O0o00(Map map) {
        this.f3374oOooooOooo = Collections.unmodifiableMap(map);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static byte[] m2748O0O0oO0O0o(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(O000oO000o.f12351oOoOoOoO);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean m2749O0OOoO0OOo(Map map, Map map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!Arrays.equals((byte[]) entry.getValue(), (byte[]) map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static void m2750O0Oo0O0Oo0(HashMap map, List list) {
        for (int i = 0; i < list.size(); i++) {
            map.remove(list.get(i));
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Map m2751oOOoooOOoo(Map map, C1218O0OooO0Ooo c1218O0OooO0Ooo) {
        HashMap map2 = new HashMap(map);
        m2750O0Oo0O0Oo0(map2, c1218O0OooO0Ooo.m2745oOoOoOoO());
        m2752oOoOoOoO(map2, c1218O0OooO0Ooo.m2747oOooooOooo());
        return map2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m2752oOoOoOoO(HashMap map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            map.put((String) entry.getKey(), m2748O0O0oO0O0o(entry.getValue()));
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public O0o00O0o00 m2753O000oO000o(C1218O0OooO0Ooo c1218O0OooO0Ooo) {
        Map mapM2751oOOoooOOoo = m2751oOOoooOOoo(this.f3374oOooooOooo, c1218O0OooO0Ooo);
        return m2749O0OOoO0OOo(this.f3374oOooooOooo, mapM2751oOOoooOOoo) ? this : new O0o00O0o00(mapM2751oOOoooOOoo);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Set m2754O00ooO00oo() {
        return this.f3374oOooooOooo.entrySet();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || O0o00O0o00.class != obj.getClass()) {
            return false;
        }
        return m2749O0OOoO0OOo(this.f3374oOooooOooo, ((O0o00O0o00) obj).f3374oOooooOooo);
    }

    @Override // p121Oo0oOo0o.O0Oo0O0Oo0
    public final String get(String str, String str2) {
        byte[] bArr = (byte[]) this.f3374oOooooOooo.get(str);
        return bArr != null ? new String(bArr, O000oO000o.f12351oOoOoOoO) : str2;
    }

    public int hashCode() {
        if (this.f3373oOooOoOooO == 0) {
            int iHashCode = 0;
            for (Map.Entry entry : this.f3374oOooooOooo.entrySet()) {
                iHashCode += Arrays.hashCode((byte[]) entry.getValue()) ^ ((String) entry.getKey()).hashCode();
            }
            this.f3373oOooOoOooO = iHashCode;
        }
        return this.f3373oOooOoOooO;
    }

    @Override // p121Oo0oOo0o.O0Oo0O0Oo0
    public final long get(String str, long j) {
        byte[] bArr = (byte[]) this.f3374oOooooOooo.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j;
    }
}
