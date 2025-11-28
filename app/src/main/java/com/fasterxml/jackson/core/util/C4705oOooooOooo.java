package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.InterfaceC4695O0o0OO0o0O;
import com.fasterxml.jackson.core.O0o00O0o00;
import com.fasterxml.jackson.core.io.O0OOoO0OOo;
import java.io.Serializable;

/* renamed from: com.fasterxml.jackson.core.util.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4705oOooooOooo implements O0o00O0o00, Serializable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final O0OOoO0OOo f9569oOOoooOOoo = new O0OOoO0OOo(" ");
    private static final long serialVersionUID = 1;
    protected String _arrayEmptySeparator;
    protected InterfaceC0262oOooooOooo _arrayIndenter;
    protected String _arrayValueSeparator;
    protected String _objectEmptySeparator;
    protected String _objectEntrySeparator;
    protected String _objectFieldValueSeparatorWithSpaces;
    protected InterfaceC0262oOooooOooo _objectIndenter;
    protected InterfaceC4695O0o0OO0o0O _rootSeparator;
    protected O0Oo0O0Oo0 _separators;

    @Deprecated
    protected boolean _spacesInObjectEntries;

    /* renamed from: com.fasterxml.jackson.core.util.oOoooĚoOoooюĚ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO implements InterfaceC0262oOooooOooo, Serializable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final oOoOoOoO f9570oOOoooOOoo = new oOoOoOoO();
    }

    /* renamed from: com.fasterxml.jackson.core.util.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final oOooOoOooO f9571O000oO000o = new oOooOoOooO();
    }

    /* renamed from: com.fasterxml.jackson.core.util.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
    public interface InterfaceC0262oOooooOooo {
    }

    public C4705oOooooOooo() {
        this(O0o00O0o00.f9508oOooooOooo);
    }

    public C4705oOooooOooo(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        this._arrayIndenter = oOooOoOooO.f9571O000oO000o;
        this._objectIndenter = C4704oOooOoOooO.f9568O00ooO00oo;
        this._spacesInObjectEntries = true;
        this._separators = o0Oo0O0Oo0;
        this._rootSeparator = o0Oo0O0Oo0.m8085O0OooO0Ooo() == null ? null : new O0OOoO0OOo(o0Oo0O0Oo0.m8085O0OooO0Ooo());
        this._objectFieldValueSeparatorWithSpaces = o0Oo0O0Oo0.m8084O0Oo0O0Oo0().m8089oOooOoOooO(o0Oo0O0Oo0.m8083O0OOoO0OOo());
        this._objectEntrySeparator = o0Oo0O0Oo0.m8082O0O0oO0O0o().m8089oOooOoOooO(o0Oo0O0Oo0.m8081O00ooO00oo());
        this._objectEmptySeparator = o0Oo0O0Oo0.m8080O000oO000o();
        this._arrayValueSeparator = o0Oo0O0Oo0.m8086oOOoooOOoo().m8089oOooOoOooO(o0Oo0O0Oo0.m8087oOoOoOoO());
        this._arrayEmptySeparator = o0Oo0O0Oo0.m8088oOooooOooo();
    }
}
