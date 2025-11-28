package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.base.InterfaceC5165OOoOOOoO;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.common.collect.OoOooƔOoOooғƔ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5199OoOooOoOoo {

    /* renamed from: com.google.common.collect.OoOooƔOoOooғƔ$O000oŠO000o͗Š, reason: invalid class name */
    public static abstract class O000oO000o {

        /* renamed from: com.google.common.collect.OoOooƔOoOooғƔ$O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO extends oOOoooOOoo {

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final /* synthetic */ int f12477oOooOoOooO;

            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
            public final /* synthetic */ O000oO000o f12478oOooooOooo;

            public oOooOoOooO(O000oO000o o000oO000o, int i) {
                this.f12477oOooOoOooO = i;
                this.f12478oOooooOooo = o000oO000o;
            }

            @Override // com.google.common.collect.AbstractC5199OoOooOoOoo.oOOoooOOoo
            /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
            public OoO0OOoO0O mo11010O000oO000o() {
                return Ooo00Ooo00.m11039oOooooOooo(this.f12478oOooooOooo.mo11007oOoOoOoO(), new oOoOoOoO(this.f12477oOooOoOooO));
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public abstract Map mo11007oOoOoOoO();

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOOoooOOoo m11008oOooOoOooO() {
            return m11009oOooooOooo(2);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public oOOoooOOoo m11009oOooooOooo(int i) {
            AbstractC5172O0OooO0Ooo.m10763oOooooOooo(i, "expectedValuesPerKey");
            return new oOooOoOooO(this, i);
        }
    }

    /* renamed from: com.google.common.collect.OoOooƔOoOooғƔ$oOOooşoOOooವş, reason: invalid class name */
    public static abstract class oOOoooOOoo extends AbstractC5199OoOooOoOoo {
        public oOOoooOOoo() {
            super(null);
        }

        /* renamed from: O000oŠO000o͗Š */
        public abstract OoO0OOoO0O mo11010O000oO000o();
    }

    /* renamed from: com.google.common.collect.OoOooƔOoOooғƔ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements InterfaceC5165OOoOOOoO, Serializable {
        private final int expectedValuesPerKey;

        public oOoOoOoO(int i) {
            this.expectedValuesPerKey = AbstractC5172O0OooO0Ooo.m10763oOooooOooo(i, "expectedValuesPerKey");
        }

        @Override // com.google.common.base.InterfaceC5165OOoOOOoO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public List get() {
            return new ArrayList(this.expectedValuesPerKey);
        }
    }

    /* renamed from: com.google.common.collect.OoOooƔOoOooғƔ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C5200oOooOoOooO extends O000oO000o {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ int f12479oOooOoOooO;

        public C5200oOooOoOooO(int i) {
            this.f12479oOooOoOooO = i;
        }

        @Override // com.google.common.collect.AbstractC5199OoOooOoOoo.O000oO000o
        /* renamed from: oOoOŞoOoO๓Ş */
        public Map mo11007oOoOoOoO() {
            return AbstractC5212OooooOoooo.m11059oOoOoOoO(this.f12479oOooOoOooO);
        }
    }

    /* renamed from: com.google.common.collect.OoOooƔOoOooғƔ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5201oOooooOooo extends O000oO000o {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ Comparator f12480oOooOoOooO;

        public C5201oOooooOooo(Comparator comparator) {
            this.f12480oOooOoOooO = comparator;
        }

        @Override // com.google.common.collect.AbstractC5199OoOooOoOoo.O000oO000o
        /* renamed from: oOoOŞoOoO๓Ş */
        public Map mo11007oOoOoOoO() {
            return new TreeMap(this.f12480oOooOoOooO);
        }
    }

    public /* synthetic */ AbstractC5199OoOooOoOoo(C5200oOooOoOooO c5200oOooOoOooO) {
        this();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static O000oO000o m11003oOOoooOOoo(Comparator comparator) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(comparator);
        return new C5201oOooooOooo(comparator);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static O000oO000o m11004oOoOoOoO() {
        return m11003oOOoooOOoo(AbstractC5213OoooOooo.m11062oOoOoOoO());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O000oO000o m11005oOooOoOooO() {
        return m11006oOooooOooo(8);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static O000oO000o m11006oOooooOooo(int i) {
        AbstractC5172O0OooO0Ooo.m10763oOooooOooo(i, "expectedKeys");
        return new C5200oOooOoOooO(i);
    }

    public AbstractC5199OoOooOoOoo() {
    }
}
