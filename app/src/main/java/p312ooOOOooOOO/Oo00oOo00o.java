package p312ooOOOooOOO;

import android.util.SparseArray;
import p312ooOOOooOOO.C6627O0o0oO0o0o;

/* renamed from: ooOOOȁooOOOԚȁ.Oo00oƀOo00oરƀ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class Oo00oOo00o {

    /* renamed from: ooOOOȁooOOOԚȁ.Oo00oƀOo00oરƀ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public enum oOoOoOoO {
        MOBILE(0),
        WIFI(1),
        MOBILE_MMS(2),
        MOBILE_SUPL(3),
        MOBILE_DUN(4),
        MOBILE_HIPRI(5),
        WIMAX(6),
        BLUETOOTH(7),
        DUMMY(8),
        ETHERNET(9),
        MOBILE_FOTA(10),
        MOBILE_IMS(11),
        MOBILE_CBS(12),
        WIFI_P2P(13),
        MOBILE_IA(14),
        MOBILE_EMERGENCY(15),
        PROXY(16),
        VPN(17),
        NONE(-1);


        /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
        public static final SparseArray f18763Oo00oOo00o;
        private final int value;

        static {
            oOoOoOoO oooooooo = MOBILE;
            oOoOoOoO oooooooo2 = WIFI;
            oOoOoOoO oooooooo3 = MOBILE_MMS;
            oOoOoOoO oooooooo4 = MOBILE_SUPL;
            oOoOoOoO oooooooo5 = MOBILE_DUN;
            oOoOoOoO oooooooo6 = MOBILE_HIPRI;
            oOoOoOoO oooooooo7 = WIMAX;
            oOoOoOoO oooooooo8 = BLUETOOTH;
            oOoOoOoO oooooooo9 = DUMMY;
            oOoOoOoO oooooooo10 = ETHERNET;
            oOoOoOoO oooooooo11 = MOBILE_FOTA;
            oOoOoOoO oooooooo12 = MOBILE_IMS;
            oOoOoOoO oooooooo13 = MOBILE_CBS;
            oOoOoOoO oooooooo14 = WIFI_P2P;
            oOoOoOoO oooooooo15 = MOBILE_IA;
            oOoOoOoO oooooooo16 = MOBILE_EMERGENCY;
            oOoOoOoO oooooooo17 = PROXY;
            oOoOoOoO oooooooo18 = VPN;
            oOoOoOoO oooooooo19 = NONE;
            SparseArray sparseArray = new SparseArray();
            f18763Oo00oOo00o = sparseArray;
            sparseArray.put(0, oooooooo);
            sparseArray.put(1, oooooooo2);
            sparseArray.put(2, oooooooo3);
            sparseArray.put(3, oooooooo4);
            sparseArray.put(4, oooooooo5);
            sparseArray.put(5, oooooooo6);
            sparseArray.put(6, oooooooo7);
            sparseArray.put(7, oooooooo8);
            sparseArray.put(8, oooooooo9);
            sparseArray.put(9, oooooooo10);
            sparseArray.put(10, oooooooo11);
            sparseArray.put(11, oooooooo12);
            sparseArray.put(12, oooooooo13);
            sparseArray.put(13, oooooooo14);
            sparseArray.put(14, oooooooo15);
            sparseArray.put(15, oooooooo16);
            sparseArray.put(16, oooooooo17);
            sparseArray.put(17, oooooooo18);
            sparseArray.put(-1, oooooooo19);
        }

        oOoOoOoO(int i) {
            this.value = i;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static oOoOoOoO m18739oOooOoOooO(int i) {
            return (oOoOoOoO) f18763Oo00oOo00o.get(i);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int m18740oOooooOooo() {
            return this.value;
        }
    }

    /* renamed from: ooOOOȁooOOOԚȁ.Oo00oƀOo00oરƀ$oOooOęoOooOၑę, reason: invalid class name */
    public static abstract class oOooOoOooO {
        /* renamed from: oOoOŞoOoO๓Ş */
        public abstract oOooOoOooO mo18719oOoOoOoO(oOoOoOoO oooooooo);

        /* renamed from: oOooOęoOooOၑę */
        public abstract Oo00oOo00o mo18720oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ */
        public abstract oOooOoOooO mo18721oOooooOooo(EnumC6637oOooooOooo enumC6637oOooooOooo);
    }

    /* renamed from: ooOOOȁooOOOԚȁ.Oo00oƀOo00oરƀ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public enum EnumC6637oOooooOooo {
        UNKNOWN_MOBILE_SUBTYPE(0),
        GPRS(1),
        EDGE(2),
        UMTS(3),
        CDMA(4),
        EVDO_0(5),
        EVDO_A(6),
        RTT(7),
        HSDPA(8),
        HSUPA(9),
        HSPA(10),
        IDEN(11),
        EVDO_B(12),
        LTE(13),
        EHRPD(14),
        HSPAP(15),
        GSM(16),
        TD_SCDMA(17),
        IWLAN(18),
        LTE_CA(19),
        COMBINED(100);


        /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
        public static final SparseArray f18786Oo0OoOo0Oo;
        private final int value;

        static {
            EnumC6637oOooooOooo enumC6637oOooooOooo = UNKNOWN_MOBILE_SUBTYPE;
            EnumC6637oOooooOooo enumC6637oOooooOooo2 = GPRS;
            EnumC6637oOooooOooo enumC6637oOooooOooo3 = EDGE;
            EnumC6637oOooooOooo enumC6637oOooooOooo4 = UMTS;
            EnumC6637oOooooOooo enumC6637oOooooOooo5 = CDMA;
            EnumC6637oOooooOooo enumC6637oOooooOooo6 = EVDO_0;
            EnumC6637oOooooOooo enumC6637oOooooOooo7 = EVDO_A;
            EnumC6637oOooooOooo enumC6637oOooooOooo8 = RTT;
            EnumC6637oOooooOooo enumC6637oOooooOooo9 = HSDPA;
            EnumC6637oOooooOooo enumC6637oOooooOooo10 = HSUPA;
            EnumC6637oOooooOooo enumC6637oOooooOooo11 = HSPA;
            EnumC6637oOooooOooo enumC6637oOooooOooo12 = IDEN;
            EnumC6637oOooooOooo enumC6637oOooooOooo13 = EVDO_B;
            EnumC6637oOooooOooo enumC6637oOooooOooo14 = LTE;
            EnumC6637oOooooOooo enumC6637oOooooOooo15 = EHRPD;
            EnumC6637oOooooOooo enumC6637oOooooOooo16 = HSPAP;
            EnumC6637oOooooOooo enumC6637oOooooOooo17 = GSM;
            EnumC6637oOooooOooo enumC6637oOooooOooo18 = TD_SCDMA;
            EnumC6637oOooooOooo enumC6637oOooooOooo19 = IWLAN;
            EnumC6637oOooooOooo enumC6637oOooooOooo20 = LTE_CA;
            SparseArray sparseArray = new SparseArray();
            f18786Oo0OoOo0Oo = sparseArray;
            sparseArray.put(0, enumC6637oOooooOooo);
            sparseArray.put(1, enumC6637oOooooOooo2);
            sparseArray.put(2, enumC6637oOooooOooo3);
            sparseArray.put(3, enumC6637oOooooOooo4);
            sparseArray.put(4, enumC6637oOooooOooo5);
            sparseArray.put(5, enumC6637oOooooOooo6);
            sparseArray.put(6, enumC6637oOooooOooo7);
            sparseArray.put(7, enumC6637oOooooOooo8);
            sparseArray.put(8, enumC6637oOooooOooo9);
            sparseArray.put(9, enumC6637oOooooOooo10);
            sparseArray.put(10, enumC6637oOooooOooo11);
            sparseArray.put(11, enumC6637oOooooOooo12);
            sparseArray.put(12, enumC6637oOooooOooo13);
            sparseArray.put(13, enumC6637oOooooOooo14);
            sparseArray.put(14, enumC6637oOooooOooo15);
            sparseArray.put(15, enumC6637oOooooOooo16);
            sparseArray.put(16, enumC6637oOooooOooo17);
            sparseArray.put(17, enumC6637oOooooOooo18);
            sparseArray.put(18, enumC6637oOooooOooo19);
            sparseArray.put(19, enumC6637oOooooOooo20);
        }

        EnumC6637oOooooOooo(int i) {
            this.value = i;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static EnumC6637oOooooOooo m18741oOooOoOooO(int i) {
            return (EnumC6637oOooooOooo) f18786Oo0OoOo0Oo.get(i);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int m18742oOooooOooo() {
            return this.value;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOooOoOooO m18738oOooOoOooO() {
        return new C6627O0o0oO0o0o.C6628oOooooOooo();
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract oOoOoOoO mo18717oOoOoOoO();

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract EnumC6637oOooooOooo mo18718oOooooOooo();
}
