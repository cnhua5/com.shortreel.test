package p031O0oO0O0oO0;

import androidx.webkit.ProxyConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: O0oO0űO0oO0ƙű.O000oŠO000o͗Š */
/* loaded from: classes3.dex */
public class O000oO000o {

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final O000oO000o f626oOoOoOoO = new O000oO000o("COMPOSITION");

    /* renamed from: oOooOęoOooOၑę */
    public final List f627oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public O00ooO00oo f628oOooooOooo;

    public O000oO000o(String... strArr) {
        this.f627oOooOoOooO = Arrays.asList(strArr);
    }

    /* renamed from: O000oŠO000o͗Š */
    public int m525O000oO000o(String str, int i) {
        if (m526O00ooO00oo(str)) {
            return 0;
        }
        if (((String) this.f627oOooOoOooO.get(i)).equals("**")) {
            return (i != this.f627oOooOoOooO.size() - 1 && ((String) this.f627oOooOoOooO.get(i + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    /* renamed from: O00ooťO00ooӂť */
    public final boolean m526O00ooO00oo(String str) {
        return "__container".equals(str);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public boolean m527O0O0oO0O0o(String str, int i) {
        if (m526O00ooO00oo(str)) {
            return true;
        }
        if (i >= this.f627oOooOoOooO.size()) {
            return false;
        }
        return ((String) this.f627oOooOoOooO.get(i)).equals(str) || ((String) this.f627oOooOoOooO.get(i)).equals("**") || ((String) this.f627oOooOoOooO.get(i)).equals(ProxyConfig.MATCH_ALL_SCHEMES);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public boolean m528O0OOoO0OOo(String str, int i) {
        return "__container".equals(str) || i < this.f627oOooOoOooO.size() - 1 || ((String) this.f627oOooOoOooO.get(i)).equals("**");
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public O000oO000o m529O0Oo0O0Oo0(O00ooO00oo o00ooO00oo) {
        O000oO000o o000oO000o = new O000oO000o(this);
        o000oO000o.f628oOooooOooo = o00ooO00oo;
        return o000oO000o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            O000oO000o o000oO000o = (O000oO000o) obj;
            if (!this.f627oOooOoOooO.equals(o000oO000o.f627oOooOoOooO)) {
                return false;
            }
            O00ooO00oo o00ooO00oo = this.f628oOooooOooo;
            O00ooO00oo o00ooO00oo2 = o000oO000o.f628oOooooOooo;
            if (o00ooO00oo != null) {
                return o00ooO00oo.equals(o00ooO00oo2);
            }
            if (o00ooO00oo2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f627oOooOoOooO.hashCode() * 31;
        O00ooO00oo o00ooO00oo = this.f628oOooooOooo;
        return iHashCode + (o00ooO00oo != null ? o00ooO00oo.hashCode() : 0);
    }

    /* renamed from: oOOooşoOOooವş */
    public O00ooO00oo m530oOOoooOOoo() {
        return this.f628oOooooOooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean m531oOoOoOoO(String str, int i) {
        if (i >= this.f627oOooOoOooO.size()) {
            return false;
        }
        boolean z = i == this.f627oOooOoOooO.size() - 1;
        String str2 = (String) this.f627oOooOoOooO.get(i);
        if (!str2.equals("**")) {
            return (z || (i == this.f627oOooOoOooO.size() + (-2) && m533oOooooOooo())) && (str2.equals(str) || str2.equals(ProxyConfig.MATCH_ALL_SCHEMES));
        }
        if (!z && ((String) this.f627oOooOoOooO.get(i + 1)).equals(str)) {
            return i == this.f627oOooOoOooO.size() + (-2) || (i == this.f627oOooOoOooO.size() + (-3) && m533oOooooOooo());
        }
        if (z) {
            return true;
        }
        int i2 = i + 1;
        if (i2 < this.f627oOooOoOooO.size() - 1) {
            return false;
        }
        return ((String) this.f627oOooOoOooO.get(i2)).equals(str);
    }

    /* renamed from: oOooOęoOooOၑę */
    public O000oO000o m532oOooOoOooO(String str) {
        O000oO000o o000oO000o = new O000oO000o(this);
        o000oO000o.f627oOooOoOooO.add(str);
        return o000oO000o;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final boolean m533oOooooOooo() {
        return ((String) this.f627oOooOoOooO.get(r0.size() - 1)).equals("**");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.f627oOooOoOooO);
        sb.append(",resolved=");
        sb.append(this.f628oOooooOooo != null);
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    public O000oO000o(O000oO000o o000oO000o) {
        this.f627oOooOoOooO = new ArrayList(o000oO000o.f627oOooOoOooO);
        this.f628oOooooOooo = o000oO000o.f628oOooooOooo;
    }
}
