package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.google.common.base.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5161O0oo0O0oo0 {

    /* renamed from: com.google.common.base.O0oo0ŴO0oo0ဉŴ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5162oOooooOooo implements InterfaceC5160O0oOoO0oOo, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends InterfaceC5160O0oOoO0oOo> components;

        @Override // com.google.common.base.InterfaceC5160O0oOoO0oOo
        public boolean apply(Object obj) {
            for (int i = 0; i < this.components.size(); i++) {
                if (!this.components.get(i).apply(obj)) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C5162oOooooOooo) {
                return this.components.equals(((C5162oOooooOooo) obj).components);
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 306654252;
        }

        public String toString() {
            return AbstractC5161O0oo0O0oo0.m10703oOOoooOOoo("and", this.components);
        }

        public C5162oOooooOooo(List list) {
            this.components = list;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m10703oOOoooOOoo(String str, Iterable iterable) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z = true;
        for (Object obj : iterable) {
            if (!z) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static List m10704oOoOoOoO(InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo2) {
        return Arrays.asList(interfaceC5160O0oOoO0oOo, interfaceC5160O0oOoO0oOo2);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static InterfaceC5160O0oOoO0oOo m10706oOooooOooo(InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo2) {
        return new C5162oOooooOooo(m10704oOoOoOoO((InterfaceC5160O0oOoO0oOo) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(interfaceC5160O0oOoO0oOo), (InterfaceC5160O0oOoO0oOo) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(interfaceC5160O0oOoO0oOo2)));
    }
}
