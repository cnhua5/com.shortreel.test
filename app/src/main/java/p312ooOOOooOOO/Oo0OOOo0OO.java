package p312ooOOOooOOO;

import android.util.SparseArray;

/* renamed from: ooOOOȁooOOOԚȁ.Oo0OOƂOo0OOஐƂ, reason: invalid class name */
/* loaded from: classes4.dex */
public enum Oo0OOOo0OO {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);


    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final SparseArray f18794O0OooO0Ooo;
    private final int value;

    static {
        Oo0OOOo0OO oo0OOOo0OO = DEFAULT;
        Oo0OOOo0OO oo0OOOo0OO2 = UNMETERED_ONLY;
        Oo0OOOo0OO oo0OOOo0OO3 = UNMETERED_OR_DAILY;
        Oo0OOOo0OO oo0OOOo0OO4 = FAST_IF_RADIO_AWAKE;
        Oo0OOOo0OO oo0OOOo0OO5 = NEVER;
        Oo0OOOo0OO oo0OOOo0OO6 = UNRECOGNIZED;
        SparseArray sparseArray = new SparseArray();
        f18794O0OooO0Ooo = sparseArray;
        sparseArray.put(0, oo0OOOo0OO);
        sparseArray.put(1, oo0OOOo0OO2);
        sparseArray.put(2, oo0OOOo0OO3);
        sparseArray.put(3, oo0OOOo0OO4);
        sparseArray.put(4, oo0OOOo0OO5);
        sparseArray.put(-1, oo0OOOo0OO6);
    }

    Oo0OOOo0OO(int i) {
        this.value = i;
    }
}
