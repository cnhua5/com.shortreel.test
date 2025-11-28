package p313ooOOoooOOo;

import java.util.Arrays;
import p313ooOOoooOOo.AbstractC6650O0oOoO0oOo;
import p317ooOo0ooOo0.O000oO000o;

/* renamed from: ooOOoȂooOOoྔȂ.oOOooşoOOooವş */
/* loaded from: classes4.dex */
public final class oOOoooOOoo extends AbstractC6650O0oOoO0oOo {

    /* renamed from: oOoOŞoOoO๓Ş */
    public final O000oO000o f18911oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final String f18912oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final byte[] f18913oOooooOooo;

    /* renamed from: ooOOoȂooOOoྔȂ.oOOooşoOOooವş$oOoooĚoOoooюĚ */
    public static final class C6654oOooooOooo extends AbstractC6650O0oOoO0oOo.oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş */
        public O000oO000o f18914oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public String f18915oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public byte[] f18916oOooooOooo;

        @Override // p313ooOOoooOOo.AbstractC6650O0oOoO0oOo.oOooOoOooO
        /* renamed from: oOOooşoOOooವş */
        public AbstractC6650O0oOoO0oOo.oOooOoOooO mo18844oOOoooOOoo(O000oO000o o000oO000o) {
            if (o000oO000o == null) {
                throw new NullPointerException("Null priority");
            }
            this.f18914oOoOoOoO = o000oO000o;
            return this;
        }

        @Override // p313ooOOoooOOo.AbstractC6650O0oOoO0oOo.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public AbstractC6650O0oOoO0oOo.oOooOoOooO mo18845oOoOoOoO(byte[] bArr) {
            this.f18916oOooooOooo = bArr;
            return this;
        }

        @Override // p313ooOOoooOOo.AbstractC6650O0oOoO0oOo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public AbstractC6650O0oOoO0oOo mo18846oOooOoOooO() {
            String str = "";
            if (this.f18915oOooOoOooO == null) {
                str = " backendName";
            }
            if (this.f18914oOoOoOoO == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new oOOoooOOoo(this.f18915oOooOoOooO, this.f18916oOooooOooo, this.f18914oOoOoOoO);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p313ooOOoooOOo.AbstractC6650O0oOoO0oOo.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public AbstractC6650O0oOoO0oOo.oOooOoOooO mo18847oOooooOooo(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f18915oOooOoOooO = str;
            return this;
        }
    }

    public /* synthetic */ oOOoooOOoo(String str, byte[] bArr, O000oO000o o000oO000o, oOooOoOooO oooooooooo) {
        this(str, bArr, o000oO000o);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6650O0oOoO0oOo) {
            AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo = (AbstractC6650O0oOoO0oOo) obj;
            if (this.f18912oOooOoOooO.equals(abstractC6650O0oOoO0oOo.mo18843oOooooOooo())) {
                if (Arrays.equals(this.f18913oOooooOooo, abstractC6650O0oOoO0oOo instanceof oOOoooOOoo ? ((oOOoooOOoo) abstractC6650O0oOoO0oOo).f18913oOooooOooo : abstractC6650O0oOoO0oOo.mo18842oOoOoOoO()) && this.f18911oOoOoOoO.equals(abstractC6650O0oOoO0oOo.mo18841oOOoooOOoo())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f18912oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f18913oOooooOooo)) * 1000003) ^ this.f18911oOoOoOoO.hashCode();
    }

    @Override // p313ooOOoooOOo.AbstractC6650O0oOoO0oOo
    /* renamed from: oOOooşoOOooವş */
    public O000oO000o mo18841oOOoooOOoo() {
        return this.f18911oOoOoOoO;
    }

    @Override // p313ooOOoooOOo.AbstractC6650O0oOoO0oOo
    /* renamed from: oOoOŞoOoO๓Ş */
    public byte[] mo18842oOoOoOoO() {
        return this.f18913oOooooOooo;
    }

    @Override // p313ooOOoooOOo.AbstractC6650O0oOoO0oOo
    /* renamed from: oOoooĚoOoooюĚ */
    public String mo18843oOooooOooo() {
        return this.f18912oOooOoOooO;
    }

    public oOOoooOOoo(String str, byte[] bArr, O000oO000o o000oO000o) {
        this.f18912oOooOoOooO = str;
        this.f18913oOooooOooo = bArr;
        this.f18911oOoOoOoO = o000oO000o;
    }
}
