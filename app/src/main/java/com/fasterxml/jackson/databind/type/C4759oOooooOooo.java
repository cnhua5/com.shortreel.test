package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.AbstractC4706O0OooO0Ooo;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.fasterxml.jackson.databind.type.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4759oOooooOooo extends oOoOoOoO {
    private static final long serialVersionUID = 1;

    public C4759oOooooOooo(Class cls) {
        this(cls, oOOoooOOoo.m8129oOooOoOooO(), null, null);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static C4759oOooooOooo m8137O0OOoO0OOo(Class cls) {
        return new C4759oOooooOooo(cls, null, null, null, null, null, false);
    }

    @Override // com.fasterxml.jackson.databind.type.oOoOoOoO
    /* renamed from: O00ooťO00ooӂť */
    public String mo8134O00ooO00oo() {
        StringBuilder sb = new StringBuilder();
        sb.append(this._class.getName());
        int iM8130oOoOoOoO = this._bindings.m8130oOoOoOoO();
        if (iM8130oOoOoOoO > 0 && m8133O000oO000o(iM8130oOoOoOoO)) {
            sb.append(Typography.less);
            for (int i = 0; i < iM8130oOoOoOoO; i++) {
                AbstractC4706O0OooO0Ooo abstractC4706O0OooO0OooM8135O0O0oO0O0o = m8135O0O0oO0O0o(i);
                if (i > 0) {
                    sb.append(AbstractJsonLexerKt.COMMA);
                }
                sb.append(abstractC4706O0OooO0OooM8135O0O0oO0O0o.mo8136oOooOoOooO());
            }
            sb.append(Typography.greater);
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C4759oOooooOooo c4759oOooooOooo = (C4759oOooooOooo) obj;
        if (c4759oOooooOooo._class != this._class) {
            return false;
        }
        return this._bindings.equals(c4759oOooooOooo._bindings);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4706O0OooO0Ooo
    /* renamed from: oOoOŞoOoO๓Ş */
    public StringBuilder mo8097oOoOoOoO(StringBuilder sb) {
        oOoOoOoO.m8132oOOoooOOoo(this._class, sb, false);
        int iM8130oOoOoOoO = this._bindings.m8130oOoOoOoO();
        if (iM8130oOoOoOoO > 0) {
            sb.append(Typography.less);
            for (int i = 0; i < iM8130oOoOoOoO; i++) {
                sb = m8135O0O0oO0O0o(i).mo8097oOoOoOoO(sb);
            }
            sb.append(Typography.greater);
        }
        sb.append(';');
        return sb;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(40);
        sb.append("[simple type, class ");
        sb.append(mo8134O00ooO00oo());
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }

    public C4759oOooooOooo(Class cls, oOOoooOOoo oooooooooo, AbstractC4706O0OooO0Ooo abstractC4706O0OooO0Ooo, AbstractC4706O0OooO0Ooo[] abstractC4706O0OooO0OooArr) {
        this(cls, oooooooooo, abstractC4706O0OooO0Ooo, abstractC4706O0OooO0OooArr, null, null, false);
    }

    public C4759oOooooOooo(Class cls, oOOoooOOoo oooooooooo, AbstractC4706O0OooO0Ooo abstractC4706O0OooO0Ooo, AbstractC4706O0OooO0Ooo[] abstractC4706O0OooO0OooArr, Object obj, Object obj2, boolean z) {
        super(cls, oooooooooo, abstractC4706O0OooO0Ooo, abstractC4706O0OooO0OooArr, (oooooooooo == null ? oOOoooOOoo.m8129oOooOoOooO() : oooooooooo).hashCode(), obj, obj2, z);
    }
}
