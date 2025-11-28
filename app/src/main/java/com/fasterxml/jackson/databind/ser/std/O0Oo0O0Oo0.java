package com.fasterxml.jackson.databind.ser.std;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.fasterxml.jackson.core.O0OOoO0OOo;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.ser.std.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0Oo0O0Oo0 {

    /* renamed from: com.fasterxml.jackson.databind.ser.std.O0Oo0ũO0Oo0ಒũ$O000oŠO000o͗Š, reason: invalid class name */
    public static class O000oO000o extends AbstractC4746oOooOoOooO {
        public O000oO000o(Class cls) {
            super(cls, O0OOoO0OOo.INT, TypedValues.Custom.S_INT);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.O0Oo0ũO0Oo0ಒũ$O00ooťO00ooӂť, reason: invalid class name */
    public static class O00ooO00oo extends AbstractC4746oOooOoOooO {
        public O00ooO00oo(Class cls) {
            super(cls, O0OOoO0OOo.LONG, TypedValues.Custom.S_INT);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.O0Oo0ũO0Oo0ಒũ$O0O0oŦO0O0oࢼŦ, reason: invalid class name */
    public static class O0O0oO0O0o extends AbstractC4746oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final O0O0oO0O0o f9800O000oO000o = new O0O0oO0O0o();

        public O0O0oO0O0o() {
            super(Short.class, O0OOoO0OOo.INT, TypedValues.Custom.S_INT);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.O0Oo0ũO0Oo0ಒũ$oOOooşoOOooವş, reason: invalid class name */
    public static class oOOoooOOoo extends AbstractC4746oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final oOOoooOOoo f9801O000oO000o = new oOOoooOOoo();

        public oOOoooOOoo() {
            super(Number.class, O0OOoO0OOo.INT, TypedValues.Custom.S_INT);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.O0Oo0ũO0Oo0ಒũ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO extends AbstractC4746oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final oOoOoOoO f9802O000oO000o = new oOoOoOoO();

        public oOoOoOoO() {
            super(Float.class, O0OOoO0OOo.FLOAT, "number");
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC4746oOooOoOooO extends O0o00O0o00 {
        protected final boolean _isInt;
        protected final O0OOoO0OOo _numberType;
        protected final String _schemaType;

        public AbstractC4746oOooOoOooO(Class cls, O0OOoO0OOo o0OOoO0OOo, String str) {
            super(cls, false);
            this._numberType = o0OOoO0OOo;
            this._schemaType = str;
            this._isInt = o0OOoO0OOo == O0OOoO0OOo.INT || o0OOoO0OOo == O0OOoO0OOo.LONG || o0OOoO0OOo == O0OOoO0OOo.BIG_INTEGER;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C4747oOooooOooo extends AbstractC4746oOooOoOooO {
        public C4747oOooooOooo(Class cls) {
            super(cls, O0OOoO0OOo.DOUBLE, "number");
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m8125oOooOoOooO(Map map) {
        map.put(Integer.class.getName(), new O000oO000o(Integer.class));
        Class cls = Integer.TYPE;
        map.put(cls.getName(), new O000oO000o(cls));
        map.put(Long.class.getName(), new O00ooO00oo(Long.class));
        Class cls2 = Long.TYPE;
        map.put(cls2.getName(), new O00ooO00oo(cls2));
        String name = Byte.class.getName();
        oOOoooOOoo oooooooooo = oOOoooOOoo.f9801O000oO000o;
        map.put(name, oooooooooo);
        map.put(Byte.TYPE.getName(), oooooooooo);
        String name2 = Short.class.getName();
        O0O0oO0O0o o0O0oO0O0o = O0O0oO0O0o.f9800O000oO000o;
        map.put(name2, o0O0oO0O0o);
        map.put(Short.TYPE.getName(), o0O0oO0O0o);
        map.put(Double.class.getName(), new C4747oOooooOooo(Double.class));
        Class cls3 = Double.TYPE;
        map.put(cls3.getName(), new C4747oOooooOooo(cls3));
        String name3 = Float.class.getName();
        oOoOoOoO oooooooo = oOoOoOoO.f9802O000oO000o;
        map.put(name3, oooooooo);
        map.put(Float.TYPE.getName(), oooooooo);
    }
}
