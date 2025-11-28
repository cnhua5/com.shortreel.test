package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.EnumC4692oOooOoOooO;
import java.io.Serializable;

/* renamed from: com.fasterxml.jackson.databind.introspect.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC4736O0oo0O0oo0 {

    /* renamed from: com.fasterxml.jackson.databind.introspect.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements InterfaceC4736O0oo0O0oo0, Serializable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final oOooOoOooO f9771O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final oOooOoOooO f9772oOOoooOOoo;
        private static final long serialVersionUID = 1;
        protected final EnumC4692oOooOoOooO _creatorMinLevel;
        protected final EnumC4692oOooOoOooO _fieldMinLevel;
        protected final EnumC4692oOooOoOooO _getterMinLevel;
        protected final EnumC4692oOooOoOooO _isGetterMinLevel;
        protected final EnumC4692oOooOoOooO _setterMinLevel;

        static {
            EnumC4692oOooOoOooO enumC4692oOooOoOooO = EnumC4692oOooOoOooO.PUBLIC_ONLY;
            EnumC4692oOooOoOooO enumC4692oOooOoOooO2 = EnumC4692oOooOoOooO.ANY;
            f9772oOOoooOOoo = new oOooOoOooO(enumC4692oOooOoOooO, enumC4692oOooOoOooO, enumC4692oOooOoOooO2, enumC4692oOooOoOooO2, enumC4692oOooOoOooO);
            f9771O000oO000o = new oOooOoOooO(enumC4692oOooOoOooO, enumC4692oOooOoOooO, enumC4692oOooOoOooO, enumC4692oOooOoOooO, enumC4692oOooOoOooO);
        }

        public oOooOoOooO(EnumC4692oOooOoOooO enumC4692oOooOoOooO, EnumC4692oOooOoOooO enumC4692oOooOoOooO2, EnumC4692oOooOoOooO enumC4692oOooOoOooO3, EnumC4692oOooOoOooO enumC4692oOooOoOooO4, EnumC4692oOooOoOooO enumC4692oOooOoOooO5) {
            this._getterMinLevel = enumC4692oOooOoOooO;
            this._isGetterMinLevel = enumC4692oOooOoOooO2;
            this._setterMinLevel = enumC4692oOooOoOooO3;
            this._creatorMinLevel = enumC4692oOooOoOooO4;
            this._fieldMinLevel = enumC4692oOooOoOooO5;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static oOooOoOooO m8123oOooOoOooO() {
            return f9772oOOoooOOoo;
        }

        public String toString() {
            return String.format("[Visibility: getter=%s,isGetter=%s,setter=%s,creator=%s,field=%s]", this._getterMinLevel, this._isGetterMinLevel, this._setterMinLevel, this._creatorMinLevel, this._fieldMinLevel);
        }
    }
}
