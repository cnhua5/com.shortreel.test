package p126OoO0OOoO0O;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: OoO0OƌOoO0Oҏƌ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0O0oO0O0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f3419oOooOoOooO = new oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Map f3420oOooooOooo = new HashMap();

    /* renamed from: OoO0OƌOoO0Oҏƌ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public oOooOoOooO f3421oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public oOooOoOooO f3422oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Object f3423oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public List f3424oOooooOooo;

        public oOooOoOooO() {
            this(null);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int m2847oOoOoOoO() {
            List list = this.f3424oOooooOooo;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m2848oOooOoOooO(Object obj) {
            if (this.f3424oOooooOooo == null) {
                this.f3424oOooooOooo = new ArrayList();
            }
            this.f3424oOooooOooo.add(obj);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public Object m2849oOooooOooo() {
            int iM2847oOoOoOoO = m2847oOoOoOoO();
            if (iM2847oOoOoOoO > 0) {
                return this.f3424oOooooOooo.remove(iM2847oOoOoOoO - 1);
            }
            return null;
        }

        public oOooOoOooO(Object obj) {
            this.f3421oOOoooOOoo = this;
            this.f3422oOoOoOoO = this;
            this.f3423oOooOoOooO = obj;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m2840O000oO000o(oOooOoOooO oooooooooo) {
        oOooOoOooO oooooooooo2 = oooooooooo.f3421oOOoooOOoo;
        oooooooooo2.f3422oOoOoOoO = oooooooooo.f3422oOoOoOoO;
        oooooooooo.f3422oOoOoOoO.f3421oOOoooOOoo = oooooooooo2;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m2841O0O0oO0O0o(oOooOoOooO oooooooooo) {
        oooooooooo.f3422oOoOoOoO.f3421oOOoooOOoo = oooooooooo;
        oooooooooo.f3421oOOoooOOoo.f3422oOoOoOoO = oooooooooo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Object m2842O00ooO00oo() {
        for (oOooOoOooO oooooooooo = this.f3419oOooOoOooO.f3421oOOoooOOoo; !oooooooooo.equals(this.f3419oOooOoOooO); oooooooooo = oooooooooo.f3421oOOoooOOoo) {
            Object objM2849oOooooOooo = oooooooooo.m2849oOooooOooo();
            if (objM2849oOooooOooo != null) {
                return objM2849oOooooOooo;
            }
            m2840O000oO000o(oooooooooo);
            this.f3420oOooooOooo.remove(oooooooooo.f3423oOooOoOooO);
            ((InterfaceC1228O0o0oO0o0o) oooooooooo.f3423oOooOoOooO).mo2867oOooOoOooO();
        }
        return null;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m2843oOOoooOOoo(InterfaceC1228O0o0oO0o0o interfaceC1228O0o0oO0o0o, Object obj) {
        oOooOoOooO oooooooooo = (oOooOoOooO) this.f3420oOooooOooo.get(interfaceC1228O0o0oO0o0o);
        if (oooooooooo == null) {
            oooooooooo = new oOooOoOooO(interfaceC1228O0o0oO0o0o);
            m2844oOoOoOoO(oooooooooo);
            this.f3420oOooooOooo.put(interfaceC1228O0o0oO0o0o, oooooooooo);
        } else {
            interfaceC1228O0o0oO0o0o.mo2867oOooOoOooO();
        }
        oooooooooo.m2848oOooOoOooO(obj);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m2844oOoOoOoO(oOooOoOooO oooooooooo) {
        m2840O000oO000o(oooooooooo);
        oOooOoOooO oooooooooo2 = this.f3419oOooOoOooO;
        oooooooooo.f3421oOOoooOOoo = oooooooooo2.f3421oOOoooOOoo;
        oooooooooo.f3422oOoOoOoO = oooooooooo2;
        m2841O0O0oO0O0o(oooooooooo);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Object m2845oOooOoOooO(InterfaceC1228O0o0oO0o0o interfaceC1228O0o0oO0o0o) {
        oOooOoOooO oooooooooo = (oOooOoOooO) this.f3420oOooooOooo.get(interfaceC1228O0o0oO0o0o);
        if (oooooooooo == null) {
            oooooooooo = new oOooOoOooO(interfaceC1228O0o0oO0o0o);
            this.f3420oOooooOooo.put(interfaceC1228O0o0oO0o0o, oooooooooo);
        } else {
            interfaceC1228O0o0oO0o0o.mo2867oOooOoOooO();
        }
        m2846oOooooOooo(oooooooooo);
        return oooooooooo.m2849oOooooOooo();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m2846oOooooOooo(oOooOoOooO oooooooooo) {
        m2840O000oO000o(oooooooooo);
        oOooOoOooO oooooooooo2 = this.f3419oOooOoOooO;
        oooooooooo.f3421oOOoooOOoo = oooooooooo2;
        oooooooooo.f3422oOoOoOoO = oooooooooo2.f3422oOoOoOoO;
        m2841O0O0oO0O0o(oooooooooo);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        oOooOoOooO oooooooooo = this.f3419oOooOoOooO.f3422oOoOoOoO;
        boolean z = false;
        while (!oooooooooo.equals(this.f3419oOooOoOooO)) {
            sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
            sb.append(oooooooooo.f3423oOooOoOooO);
            sb.append(AbstractJsonLexerKt.COLON);
            sb.append(oooooooooo.m2847oOoOoOoO());
            sb.append("}, ");
            oooooooooo = oooooooooo.f3422oOoOoOoO;
            z = true;
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
