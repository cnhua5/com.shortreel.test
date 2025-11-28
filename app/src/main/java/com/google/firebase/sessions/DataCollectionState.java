package com.google.firebase.sessions;

import com.google.firebase.encoders.json.NumberedEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/google/firebase/sessions/DataCollectionState;", "Lcom/google/firebase/encoders/json/NumberedEnum;", "", "", "number", "<init>", "(Ljava/lang/String;II)V", "I", "getNumber", "()I", "oOOooşoOOooವş", "O000oŠO000o͗Š", "O00ooťO00ooӂť", "O0O0oŦO0O0oࢼŦ", "O0OOoŨO0OOoચŨ", "O0Oo0ũO0Oo0ಒũ", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DataCollectionState extends Enum<DataCollectionState> implements NumberedEnum {

    /* renamed from: O0OooūO0Oooېū */
    public static final /* synthetic */ DataCollectionState[] f12761O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static final /* synthetic */ EnumEntries f12762O0o00O0o00;
    private final int number;

    /* renamed from: oOOooşoOOooವş */
    public static final DataCollectionState f12763oOOoooOOoo = new DataCollectionState("COLLECTION_UNKNOWN", 0, 0);

    /* renamed from: O000oŠO000o͗Š */
    public static final DataCollectionState f12756O000oO000o = new DataCollectionState("COLLECTION_SDK_NOT_INSTALLED", 1, 1);

    /* renamed from: O00ooťO00ooӂť */
    public static final DataCollectionState f12757O00ooO00oo = new DataCollectionState("COLLECTION_ENABLED", 2, 2);

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static final DataCollectionState f12758O0O0oO0O0o = new DataCollectionState("COLLECTION_DISABLED", 3, 3);

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final DataCollectionState f12759O0OOoO0OOo = new DataCollectionState("COLLECTION_DISABLED_REMOTE", 4, 4);

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final DataCollectionState f12760O0Oo0O0Oo0 = new DataCollectionState("COLLECTION_SAMPLED", 5, 5);

    static {
        DataCollectionState[] dataCollectionStateArrM11450oOooOoOooO = m11450oOooOoOooO();
        f12761O0OooO0Ooo = dataCollectionStateArrM11450oOooOoOooO;
        f12762O0o00O0o00 = EnumEntriesKt.enumEntries(dataCollectionStateArrM11450oOooOoOooO);
    }

    public DataCollectionState(String str, int i, int i2) {
        super(str, i);
        this.number = i2;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static final /* synthetic */ DataCollectionState[] m11450oOooOoOooO() {
        return new DataCollectionState[]{f12763oOOoooOOoo, f12756O000oO000o, f12757O00ooO00oo, f12758O0O0oO0O0o, f12759O0OOoO0OOo, f12760O0Oo0O0Oo0};
    }

    public static DataCollectionState valueOf(String str) {
        return (DataCollectionState) Enum.valueOf(DataCollectionState.class, str);
    }

    public static DataCollectionState[] values() {
        return (DataCollectionState[]) f12761O0OooO0Ooo.clone();
    }

    @Override // com.google.firebase.encoders.json.NumberedEnum
    public int getNumber() {
        return this.number;
    }
}
