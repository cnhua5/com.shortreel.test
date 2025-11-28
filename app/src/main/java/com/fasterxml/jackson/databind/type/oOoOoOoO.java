package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.AbstractC4706O0OooO0Ooo;

/* renamed from: com.fasterxml.jackson.databind.type.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOoOoOoO extends AbstractC4706O0OooO0Ooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final oOOoooOOoo f9832O000oO000o = oOOoooOOoo.m8129oOooOoOooO();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final AbstractC4706O0OooO0Ooo[] f9833O00ooO00oo = new AbstractC4706O0OooO0Ooo[0];
    private static final long serialVersionUID = 1;
    protected final oOOoooOOoo _bindings;
    protected final AbstractC4706O0OooO0Ooo _superClass;
    protected final AbstractC4706O0OooO0Ooo[] _superInterfaces;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public volatile transient String f9834oOOoooOOoo;

    public oOoOoOoO(Class cls, oOOoooOOoo oooooooooo, AbstractC4706O0OooO0Ooo abstractC4706O0OooO0Ooo, AbstractC4706O0OooO0Ooo[] abstractC4706O0OooO0OooArr, int i, Object obj, Object obj2, boolean z) {
        super(cls, i, obj, obj2, z);
        this._bindings = oooooooooo == null ? f9832O000oO000o : oooooooooo;
        this._superClass = abstractC4706O0OooO0Ooo;
        this._superInterfaces = abstractC4706O0OooO0OooArr;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static StringBuilder m8132oOOoooOOoo(Class cls, StringBuilder sb, boolean z) {
        if (!cls.isPrimitive()) {
            sb.append('L');
            String name = cls.getName();
            int length = name.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = name.charAt(i);
                if (cCharAt == '.') {
                    cCharAt = '/';
                }
                sb.append(cCharAt);
            }
            if (z) {
                sb.append(';');
            }
            return sb;
        }
        if (cls == Boolean.TYPE) {
            sb.append('Z');
            return sb;
        }
        if (cls == Byte.TYPE) {
            sb.append('B');
            return sb;
        }
        if (cls == Short.TYPE) {
            sb.append('S');
            return sb;
        }
        if (cls == Character.TYPE) {
            sb.append('C');
            return sb;
        }
        if (cls == Integer.TYPE) {
            sb.append('I');
            return sb;
        }
        if (cls == Long.TYPE) {
            sb.append('J');
            return sb;
        }
        if (cls == Float.TYPE) {
            sb.append('F');
            return sb;
        }
        if (cls == Double.TYPE) {
            sb.append('D');
            return sb;
        }
        if (cls == Void.TYPE) {
            sb.append('V');
            return sb;
        }
        throw new IllegalStateException("Unrecognized primitive type: " + cls.getName());
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean m8133O000oO000o(int i) {
        return this._class.getTypeParameters().length == i;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public abstract String mo8134O00ooO00oo();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public AbstractC4706O0OooO0Ooo m8135O0O0oO0O0o(int i) {
        return this._bindings.m8131oOooooOooo(i);
    }

    @Override // p297oo0Ooo0O.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String mo8136oOooOoOooO() {
        String str = this.f9834oOOoooOOoo;
        return str == null ? mo8134O00ooO00oo() : str;
    }
}
