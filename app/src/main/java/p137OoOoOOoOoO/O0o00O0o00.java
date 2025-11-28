package p137OoOoOOoOoO;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.Command;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: OoOoOƓOoOoOಢƓ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O0o00O0o00 implements O0Oo0O0Oo0 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public volatile Map f3913oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Map f3914oOoOoOoO;

    /* renamed from: OoOoOƓOoOoOಢƓ.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final Map f3915O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final String f3916oOOoooOOoo;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean f3918oOooOoOooO = true;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public Map f3919oOooooOooo = f3915O000oO000o;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public boolean f3917oOoOoOoO = true;

        static {
            String strM3284oOooooOooo = m3284oOooooOooo();
            f3916oOOoooOOoo = strM3284oOooooOooo;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strM3284oOooooOooo)) {
                map.put(Command.HTTP_HEADER_USER_AGENT, Collections.singletonList(new C1283oOooooOooo(strM3284oOooooOooo)));
            }
            f3915O000oO000o = Collections.unmodifiableMap(map);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static String m3284oOooooOooo() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char cCharAt = property.charAt(i);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public O0o00O0o00 m3285oOooOoOooO() {
            this.f3918oOooOoOooO = true;
            return new O0o00O0o00(this.f3919oOooooOooo);
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O0o00ŬO0o00̹Ŭ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1283oOooooOooo implements InterfaceC1282O0OooO0Ooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f3920oOooOoOooO;

        public C1283oOooooOooo(String str) {
            this.f3920oOooOoOooO = str;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C1283oOooooOooo) {
                return this.f3920oOooOoOooO.equals(((C1283oOooooOooo) obj).f3920oOooOoOooO);
            }
            return false;
        }

        public int hashCode() {
            return this.f3920oOooOoOooO.hashCode();
        }

        @Override // p137OoOoOOoOoO.InterfaceC1282O0OooO0Ooo
        /* renamed from: oOooOęoOooOၑę */
        public String mo3281oOooOoOooO() {
            return this.f3920oOooOoOooO;
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f3920oOooOoOooO + '\'' + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public O0o00O0o00(Map map) {
        this.f3914oOoOoOoO = Collections.unmodifiableMap(map);
    }

    public boolean equals(Object obj) {
        if (obj instanceof O0o00O0o00) {
            return this.f3914oOoOoOoO.equals(((O0o00O0o00) obj).f3914oOoOoOoO);
        }
        return false;
    }

    public int hashCode() {
        return this.f3914oOoOoOoO.hashCode();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Map m3282oOoOoOoO() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f3914oOoOoOoO.entrySet()) {
            String strM3283oOooooOooo = m3283oOooooOooo((List) entry.getValue());
            if (!TextUtils.isEmpty(strM3283oOooooOooo)) {
                map.put((String) entry.getKey(), strM3283oOooooOooo);
            }
        }
        return map;
    }

    @Override // p137OoOoOOoOoO.O0Oo0O0Oo0
    /* renamed from: oOooOęoOooOၑę */
    public Map mo3280oOooOoOooO() {
        if (this.f3913oOOoooOOoo == null) {
            synchronized (this) {
                try {
                    if (this.f3913oOOoooOOoo == null) {
                        this.f3913oOOoooOOoo = Collections.unmodifiableMap(m3282oOoOoOoO());
                    }
                } finally {
                }
            }
        }
        return this.f3913oOOoooOOoo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String m3283oOooooOooo(List list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String strMo3281oOooOoOooO = ((InterfaceC1282O0OooO0Ooo) list.get(i)).mo3281oOooOoOooO();
            if (!TextUtils.isEmpty(strMo3281oOooOoOooO)) {
                sb.append(strMo3281oOooOoOooO);
                if (i != list.size() - 1) {
                    sb.append(AbstractJsonLexerKt.COMMA);
                }
            }
        }
        return sb.toString();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f3914oOoOoOoO + AbstractJsonLexerKt.END_OBJ;
    }
}
