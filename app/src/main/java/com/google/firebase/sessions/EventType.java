package com.google.firebase.sessions;

import com.google.firebase.encoders.json.NumberedEnum;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/EventType;", "Lcom/google/firebase/encoders/json/NumberedEnum;", "", "", "number", "<init>", "(Ljava/lang/String;II)V", "I", "getNumber", "()I", "oOOooşoOOooವş", "O000oŠO000o͗Š", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventType extends Enum<EventType> implements NumberedEnum {

    /* renamed from: O00ooťO00ooӂť */
    public static final /* synthetic */ EventType[] f12769O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static final /* synthetic */ EnumEntries f12770O0O0oO0O0o;
    private final int number;

    /* renamed from: oOOooşoOOooವş */
    public static final EventType f12771oOOoooOOoo = new EventType("EVENT_TYPE_UNKNOWN", 0, 0);

    /* renamed from: O000oŠO000o͗Š */
    public static final EventType f12768O000oO000o = new EventType("SESSION_START", 1, 1);

    static {
        EventType[] eventTypeArrM11457oOooOoOooO = m11457oOooOoOooO();
        f12769O00ooO00oo = eventTypeArrM11457oOooOoOooO;
        f12770O0O0oO0O0o = EnumEntriesKt.enumEntries(eventTypeArrM11457oOooOoOooO);
    }

    public EventType(String str, int i, int i2) {
        super(str, i);
        this.number = i2;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static final /* synthetic */ EventType[] m11457oOooOoOooO() {
        return new EventType[]{f12771oOOoooOOoo, f12768O000oO000o};
    }

    public static EventType valueOf(String str) {
        return (EventType) Enum.valueOf(EventType.class, str);
    }

    public static EventType[] values() {
        return (EventType[]) f12769O00ooO00oo.clone();
    }

    @Override // com.google.firebase.encoders.json.NumberedEnum
    public int getNumber() {
        return this.number;
    }
}
