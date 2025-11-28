package p127OoO0oOoO0o;

import java.util.HashMap;
import java.util.Map;
import p118Oo0oOOo0oO.O000oO000o;

/* renamed from: OoO0oƋOoO0oǯƋ.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O0ooO0oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map f3625oOooOoOooO = new HashMap();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map f3626oOooooOooo = new HashMap();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m3030oOOoooOOoo(O000oO000o o000oO000o, C1241O0o0OO0o0O c1241O0o0OO0o0O) {
        Map mapM3033oOooooOooo = m3033oOooooOooo(c1241O0o0OO0o0O.m3012O0oOoO0oOo());
        if (c1241O0o0OO0o0O.equals(mapM3033oOooooOooo.get(o000oO000o))) {
            mapM3033oOooooOooo.remove(o000oO000o);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m3031oOoOoOoO(O000oO000o o000oO000o, C1241O0o0OO0o0O c1241O0o0OO0o0O) {
        m3033oOooooOooo(c1241O0o0OO0o0O.m3012O0oOoO0oOo()).put(o000oO000o, c1241O0o0OO0o0O);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public C1241O0o0OO0o0O m3032oOooOoOooO(O000oO000o o000oO000o, boolean z) {
        return (C1241O0o0OO0o0O) m3033oOooooOooo(z).get(o000oO000o);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map m3033oOooooOooo(boolean z) {
        return z ? this.f3626oOooooOooo : this.f3625oOooOoOooO;
    }
}
