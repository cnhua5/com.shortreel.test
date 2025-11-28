package p215o0o0Oo0o0O;

import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: o0o0Oƾo0o0Oĉƾ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0OOoO0OOo {

    /* renamed from: o0o0Oƾo0o0Oĉƾ.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean f17339oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public C0692oOooOoOooO f17340oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f17341oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final C0692oOooOoOooO f17342oOooooOooo;

        /* renamed from: o0o0Oƾo0o0Oĉƾ.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public static final class C0692oOooOoOooO {

            /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
            public C0692oOooOoOooO f17343oOoOoOoO;

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public String f17344oOooOoOooO;

            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
            public Object f17345oOooooOooo;

            public C0692oOooOoOooO() {
            }
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final oOooOoOooO m17020O000oO000o(String str, Object obj) {
            C0692oOooOoOooO c0692oOooOoOooOM17021oOOoooOOoo = m17021oOOoooOOoo();
            c0692oOooOoOooOM17021oOOoooOOoo.f17345oOooooOooo = obj;
            c0692oOooOoOooOM17021oOOoooOOoo.f17344oOooOoOooO = (String) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(str);
            return this;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final C0692oOooOoOooO m17021oOOoooOOoo() {
            C0692oOooOoOooO c0692oOooOoOooO = new C0692oOooOoOooO();
            this.f17340oOoOoOoO.f17343oOoOoOoO = c0692oOooOoOooO;
            this.f17340oOoOoOoO = c0692oOooOoOooO;
            return c0692oOooOoOooO;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public oOooOoOooO m17022oOoOoOoO(String str, boolean z) {
            return m17020O000oO000o(str, String.valueOf(z));
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOooOoOooO m17023oOooOoOooO(String str, int i) {
            return m17020O000oO000o(str, String.valueOf(i));
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public oOooOoOooO m17024oOooooOooo(String str, Object obj) {
            return m17020O000oO000o(str, obj);
        }

        public String toString() {
            boolean z = this.f17339oOOoooOOoo;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.f17341oOooOoOooO);
            sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
            String str = "";
            for (C0692oOooOoOooO c0692oOooOoOooO = this.f17342oOooooOooo.f17343oOoOoOoO; c0692oOooOoOooO != null; c0692oOooOoOooO = c0692oOooOoOooO.f17343oOoOoOoO) {
                Object obj = c0692oOooOoOooO.f17345oOooooOooo;
                if (!z || obj != null) {
                    sb.append(str);
                    String str2 = c0692oOooOoOooO.f17344oOooOoOooO;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                }
            }
            sb.append(AbstractJsonLexerKt.END_OBJ);
            return sb.toString();
        }

        public oOooOoOooO(String str) {
            C0692oOooOoOooO c0692oOooOoOooO = new C0692oOooOoOooO();
            this.f17342oOooooOooo = c0692oOooOoOooO;
            this.f17340oOoOoOoO = c0692oOooOoOooO;
            this.f17339oOOoooOOoo = false;
            this.f17341oOooOoOooO = (String) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(str);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m17018oOooOoOooO(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static oOooOoOooO m17019oOooooOooo(Object obj) {
        return new oOooOoOooO(obj.getClass().getSimpleName());
    }
}
