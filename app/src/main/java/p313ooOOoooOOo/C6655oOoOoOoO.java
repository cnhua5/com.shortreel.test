package p313ooOOoooOOo;

import p313ooOOoooOOo.AbstractC6649O0oOOO0oOO;
import p317ooOo0ooOo0.C6673oOooooOooo;
import p317ooOo0ooOo0.O0O0oO0O0o;
import p317ooOo0ooOo0.oOoOoOoO;

/* renamed from: ooOOoȂooOOoྔȂ.oOoOŞoOoO๓Ş */
/* loaded from: classes4.dex */
public final class C6655oOoOoOoO extends AbstractC6649O0oOOO0oOO {

    /* renamed from: O000oŠO000o͗Š */
    public final C6673oOooooOooo f18917O000oO000o;

    /* renamed from: oOOooşoOOooವş */
    public final O0O0oO0O0o f18918oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final oOoOoOoO f18919oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final AbstractC6650O0oOoO0oOo f18920oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final String f18921oOooooOooo;

    /* renamed from: ooOOoȂooOOoྔȂ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ */
    public static final class C6656oOooooOooo extends AbstractC6649O0oOOO0oOO.oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š */
        public C6673oOooooOooo f18922O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public O0O0oO0O0o f18923oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public oOoOoOoO f18924oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public AbstractC6650O0oOoO0oOo f18925oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public String f18926oOooooOooo;

        @Override // p313ooOOoooOOo.AbstractC6649O0oOOO0oOO.oOooOoOooO
        /* renamed from: O000oŠO000o͗Š */
        public AbstractC6649O0oOOO0oOO.oOooOoOooO mo18832O000oO000o(AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo) {
            if (abstractC6650O0oOoO0oOo == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f18925oOooOoOooO = abstractC6650O0oOoO0oOo;
            return this;
        }

        @Override // p313ooOOoooOOo.AbstractC6649O0oOOO0oOO.oOooOoOooO
        /* renamed from: O00ooťO00ooӂť */
        public AbstractC6649O0oOOO0oOO.oOooOoOooO mo18833O00ooO00oo(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f18926oOooooOooo = str;
            return this;
        }

        @Override // p313ooOOoooOOo.AbstractC6649O0oOOO0oOO.oOooOoOooO
        /* renamed from: oOOooşoOOooವş */
        public AbstractC6649O0oOOO0oOO.oOooOoOooO mo18834oOOoooOOoo(O0O0oO0O0o o0O0oO0O0o) {
            if (o0O0oO0O0o == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f18923oOOoooOOoo = o0O0oO0O0o;
            return this;
        }

        @Override // p313ooOOoooOOo.AbstractC6649O0oOOO0oOO.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public AbstractC6649O0oOOO0oOO.oOooOoOooO mo18835oOoOoOoO(oOoOoOoO oooooooo) {
            if (oooooooo == null) {
                throw new NullPointerException("Null event");
            }
            this.f18924oOoOoOoO = oooooooo;
            return this;
        }

        @Override // p313ooOOoooOOo.AbstractC6649O0oOOO0oOO.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public AbstractC6649O0oOOO0oOO mo18836oOooOoOooO() {
            String str = "";
            if (this.f18925oOooOoOooO == null) {
                str = " transportContext";
            }
            if (this.f18926oOooooOooo == null) {
                str = str + " transportName";
            }
            if (this.f18924oOoOoOoO == null) {
                str = str + " event";
            }
            if (this.f18923oOOoooOOoo == null) {
                str = str + " transformer";
            }
            if (this.f18922O000oO000o == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new C6655oOoOoOoO(this.f18925oOooOoOooO, this.f18926oOooooOooo, this.f18924oOoOoOoO, this.f18923oOOoooOOoo, this.f18922O000oO000o);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p313ooOOoooOOo.AbstractC6649O0oOOO0oOO.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public AbstractC6649O0oOOO0oOO.oOooOoOooO mo18837oOooooOooo(C6673oOooooOooo c6673oOooooOooo) {
            if (c6673oOooooOooo == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f18922O000oO000o = c6673oOooooOooo;
            return this;
        }
    }

    public /* synthetic */ C6655oOoOoOoO(AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, String str, oOoOoOoO oooooooo, O0O0oO0O0o o0O0oO0O0o, C6673oOooooOooo c6673oOooooOooo, oOooOoOooO oooooooooo) {
        this(abstractC6650O0oOoO0oOo, str, oooooooo, o0O0oO0O0o, c6673oOooooOooo);
    }

    @Override // p313ooOOoooOOo.AbstractC6649O0oOOO0oOO
    /* renamed from: O000oŠO000o͗Š */
    public O0O0oO0O0o mo18826O000oO000o() {
        return this.f18918oOOoooOOoo;
    }

    @Override // p313ooOOoooOOo.AbstractC6649O0oOOO0oOO
    /* renamed from: O00ooťO00ooӂť */
    public AbstractC6650O0oOoO0oOo mo18827O00ooO00oo() {
        return this.f18920oOooOoOooO;
    }

    @Override // p313ooOOoooOOo.AbstractC6649O0oOOO0oOO
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public String mo18828O0O0oO0O0o() {
        return this.f18921oOooooOooo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6649O0oOOO0oOO) {
            AbstractC6649O0oOOO0oOO abstractC6649O0oOOO0oOO = (AbstractC6649O0oOOO0oOO) obj;
            if (this.f18920oOooOoOooO.equals(abstractC6649O0oOOO0oOO.mo18827O00ooO00oo()) && this.f18921oOooooOooo.equals(abstractC6649O0oOOO0oOO.mo18828O0O0oO0O0o()) && this.f18919oOoOoOoO.equals(abstractC6649O0oOOO0oOO.mo18830oOoOoOoO()) && this.f18918oOOoooOOoo.equals(abstractC6649O0oOOO0oOO.mo18826O000oO000o()) && this.f18917O000oO000o.equals(abstractC6649O0oOOO0oOO.mo18831oOooooOooo())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((this.f18920oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f18921oOooooOooo.hashCode()) * 1000003) ^ this.f18919oOoOoOoO.hashCode()) * 1000003) ^ this.f18918oOOoooOOoo.hashCode()) * 1000003) ^ this.f18917O000oO000o.hashCode();
    }

    @Override // p313ooOOoooOOo.AbstractC6649O0oOOO0oOO
    /* renamed from: oOoOŞoOoO๓Ş */
    public oOoOoOoO mo18830oOoOoOoO() {
        return this.f18919oOoOoOoO;
    }

    @Override // p313ooOOoooOOo.AbstractC6649O0oOOO0oOO
    /* renamed from: oOoooĚoOoooюĚ */
    public C6673oOooooOooo mo18831oOooooOooo() {
        return this.f18917O000oO000o;
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f18920oOooOoOooO + ", transportName=" + this.f18921oOooooOooo + ", event=" + this.f18919oOoOoOoO + ", transformer=" + this.f18918oOOoooOOoo + ", encoding=" + this.f18917O000oO000o + "}";
    }

    public C6655oOoOoOoO(AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, String str, oOoOoOoO oooooooo, O0O0oO0O0o o0O0oO0O0o, C6673oOooooOooo c6673oOooooOooo) {
        this.f18920oOooOoOooO = abstractC6650O0oOoO0oOo;
        this.f18921oOooooOooo = str;
        this.f18919oOoOoOoO = oooooooo;
        this.f18918oOOoooOOoo = o0O0oO0O0o;
        this.f18917O000oO000o = c6673oOooooOooo;
    }
}
