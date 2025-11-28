package p118Oo0oOOo0oO;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: Oo0oOƆOo0oOࡂƆ.O0OOoŨO0OOoચŨ */
/* loaded from: classes3.dex */
public final class O0OOoO0OOo implements O000oO000o {

    /* renamed from: oOoooĚoOoooюĚ */
    public final ArrayMap f3212oOooooOooo = new CachedHashCodeArrayMap();

    /* renamed from: O00ooťO00ooӂť */
    public static void m2628O00ooO00oo(O0O0oO0O0o o0O0oO0O0o, Object obj, MessageDigest messageDigest) {
        o0O0oO0O0o.m2624O0O0oO0O0o(obj, messageDigest);
    }

    /* renamed from: O000oŠO000o͗Š */
    public O0OOoO0OOo m2629O000oO000o(O0O0oO0O0o o0O0oO0O0o, Object obj) {
        this.f3212oOooooOooo.put(o0O0oO0O0o, obj);
        return this;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public boolean equals(Object obj) {
        if (obj instanceof O0OOoO0OOo) {
            return this.f3212oOooooOooo.equals(((O0OOoO0OOo) obj).f3212oOooooOooo);
        }
        return false;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public int hashCode() {
        return this.f3212oOooooOooo.hashCode();
    }

    /* renamed from: oOOooşoOOooವş */
    public void m2630oOOoooOOoo(O0OOoO0OOo o0OOoO0OOo) {
        this.f3212oOooooOooo.putAll((SimpleArrayMap) o0OOoO0OOo.f3212oOooooOooo);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public Object m2631oOoOoOoO(O0O0oO0O0o o0O0oO0O0o) {
        return this.f3212oOooooOooo.containsKey(o0O0oO0O0o) ? this.f3212oOooooOooo.get(o0O0oO0O0o) : o0O0oO0O0o.m2626oOoOoOoO();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p118Oo0oOOo0oO.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public void mo2618oOooOoOooO(MessageDigest messageDigest) {
        for (int i = 0; i < this.f3212oOooooOooo.getSize(); i++) {
            m2628O00ooO00oo((O0O0oO0O0o) this.f3212oOooooOooo.keyAt(i), this.f3212oOooooOooo.valueAt(i), messageDigest);
        }
    }

    public String toString() {
        return "Options{values=" + this.f3212oOooooOooo + AbstractJsonLexerKt.END_OBJ;
    }
}
