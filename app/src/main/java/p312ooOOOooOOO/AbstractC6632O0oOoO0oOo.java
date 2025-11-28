package p312ooOOOooOOO;

import android.util.SparseArray;
import p312ooOOOooOOO.O00ooO00oo;

/* renamed from: ooOOOȁooOOOԚȁ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6632O0oOoO0oOo {

    /* renamed from: ooOOOȁooOOOԚȁ.O0oOoųO0oOoৈų$oOooOęoOooOၑę, reason: invalid class name */
    public static abstract class oOooOoOooO {
        /* renamed from: oOoOŞoOoO๓Ş */
        public abstract oOooOoOooO mo18668oOoOoOoO(EnumC6633oOooooOooo enumC6633oOooooOooo);

        /* renamed from: oOooOęoOooOၑę */
        public abstract AbstractC6632O0oOoO0oOo mo18669oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ */
        public abstract oOooOoOooO mo18670oOooooOooo(AbstractC6635O0oooO0ooo abstractC6635O0oooO0ooo);
    }

    /* renamed from: ooOOOȁooOOOԚȁ.O0oOoųO0oOoৈų$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public enum EnumC6633oOooooOooo {
        NOT_SET(0),
        EVENT_OVERRIDE(5);


        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static final SparseArray f18742O00ooO00oo;
        private final int value;

        static {
            EnumC6633oOooooOooo enumC6633oOooooOooo = NOT_SET;
            EnumC6633oOooooOooo enumC6633oOooooOooo2 = EVENT_OVERRIDE;
            SparseArray sparseArray = new SparseArray();
            f18742O00ooO00oo = sparseArray;
            sparseArray.put(0, enumC6633oOooooOooo);
            sparseArray.put(5, enumC6633oOooooOooo2);
        }

        EnumC6633oOooooOooo(int i) {
            this.value = i;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOooOoOooO m18726oOooOoOooO() {
        return new O00ooO00oo.C6619oOooooOooo();
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract EnumC6633oOooooOooo mo18666oOoOoOoO();

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract AbstractC6635O0oooO0ooo mo18667oOooooOooo();
}
