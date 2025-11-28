package com.google.common.base;

import com.google.common.base.Oo00oOo00o;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* renamed from: com.google.common.base.Oo00oƀOo00oરƀ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class Oo00oOo00o {

    /* renamed from: com.google.common.base.Oo00oƀOo00oરƀ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements InterfaceC5165OOoOOOoO, Serializable {
        private static final long serialVersionUID = 0;
        final Object instance;

        public oOoOoOoO(Object obj) {
            this.instance = obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof oOoOoOoO) {
                return Objects.equals(this.instance, ((oOoOoOoO) obj).instance);
            }
            return false;
        }

        @Override // com.google.common.base.InterfaceC5165OOoOOOoO
        public Object get() {
            return this.instance;
        }

        public int hashCode() {
            return Objects.hash(this.instance);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.instance + ")";
        }
    }

    /* renamed from: com.google.common.base.Oo00oƀOo00oરƀ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements InterfaceC5165OOoOOOoO, Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public volatile transient boolean f12375O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public transient Object f12376O00ooO00oo;
        final InterfaceC5165OOoOOOoO delegate;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public transient Object f12377oOOoooOOoo = new Object();

        public oOooOoOooO(InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO) {
            this.delegate = (InterfaceC5165OOoOOOoO) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(interfaceC5165OOoOOOoO);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f12377oOOoooOOoo = new Object();
        }

        @Override // com.google.common.base.InterfaceC5165OOoOOOoO
        public Object get() {
            if (!this.f12375O000oO000o) {
                synchronized (this.f12377oOOoooOOoo) {
                    try {
                        if (!this.f12375O000oO000o) {
                            Object obj = this.delegate.get();
                            this.f12376O00ooO00oo = obj;
                            this.f12375O000oO000o = true;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return AbstractC5154O0OooO0Ooo.m10673oOooOoOooO(this.f12376O00ooO00oo);
        }

        public String toString() {
            Object obj;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (this.f12375O000oO000o) {
                obj = "<supplier that returned " + this.f12376O00ooO00oo + ">";
            } else {
                obj = this.delegate;
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    /* renamed from: com.google.common.base.Oo00oƀOo00oરƀ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5166oOooooOooo implements InterfaceC5165OOoOOOoO {

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public static final InterfaceC5165OOoOOOoO f12378O0O0oO0O0o = new InterfaceC5165OOoOOOoO() { // from class: com.google.common.base.Oo0OOƂOo0OOஐƂ
            @Override // com.google.common.base.InterfaceC5165OOoOOOoO
            public final Object get() {
                return Oo00oOo00o.C5166oOooooOooo.m10727oOooOoOooO();
            }
        };

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public volatile InterfaceC5165OOoOOOoO f12379O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public Object f12380O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Object f12381oOOoooOOoo = new Object();

        public C5166oOooooOooo(InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO) {
            this.f12379O000oO000o = (InterfaceC5165OOoOOOoO) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(interfaceC5165OOoOOOoO);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static /* synthetic */ Void m10727oOooOoOooO() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.base.InterfaceC5165OOoOOOoO
        public Object get() {
            InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO = this.f12379O000oO000o;
            InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO2 = f12378O0O0oO0O0o;
            if (interfaceC5165OOoOOOoO != interfaceC5165OOoOOOoO2) {
                synchronized (this.f12381oOOoooOOoo) {
                    try {
                        if (this.f12379O000oO000o != interfaceC5165OOoOOOoO2) {
                            Object obj = this.f12379O000oO000o.get();
                            this.f12380O00ooO00oo = obj;
                            this.f12379O000oO000o = interfaceC5165OOoOOOoO2;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return AbstractC5154O0OooO0Ooo.m10673oOooOoOooO(this.f12380O00ooO00oo);
        }

        public String toString() {
            Object obj = this.f12379O000oO000o;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (obj == f12378O0O0oO0O0o) {
                obj = "<supplier that returned " + this.f12380O00ooO00oo + ">";
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static InterfaceC5165OOoOOOoO m10725oOooOoOooO(InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO) {
        return ((interfaceC5165OOoOOOoO instanceof C5166oOooooOooo) || (interfaceC5165OOoOOOoO instanceof oOooOoOooO)) ? interfaceC5165OOoOOOoO : interfaceC5165OOoOOOoO instanceof Serializable ? new oOooOoOooO(interfaceC5165OOoOOOoO) : new C5166oOooooOooo(interfaceC5165OOoOOOoO);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static InterfaceC5165OOoOOOoO m10726oOooooOooo(Object obj) {
        return new oOoOoOoO(obj);
    }
}
