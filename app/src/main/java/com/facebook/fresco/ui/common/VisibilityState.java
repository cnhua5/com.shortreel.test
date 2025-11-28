package com.facebook.fresco.ui.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/facebook/fresco/ui/common/VisibilityState;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "O000oŠO000o͗Š", "O00ooťO00ooӂť", "O0O0oŦO0O0oࢼŦ", "ui-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class VisibilityState {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final VisibilityState f8775O000oO000o = new VisibilityState("UNKNOWN", 0, -1);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final VisibilityState f8776O00ooO00oo = new VisibilityState("VISIBLE", 1, 1);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final VisibilityState f8777O0O0oO0O0o = new VisibilityState("INVISIBLE", 2, 2);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final /* synthetic */ VisibilityState[] f8778O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final /* synthetic */ EnumEntries f8779O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final VisibilityState[] f8780oOOoooOOoo;
    private final int value;

    static {
        VisibilityState[] visibilityStateArrM7407oOooOoOooO = m7407oOooOoOooO();
        f8778O0OOoO0OOo = visibilityStateArrM7407oOooOoOooO;
        f8779O0Oo0O0Oo0 = EnumEntriesKt.enumEntries(visibilityStateArrM7407oOooOoOooO);
        INSTANCE = new Companion(null);
        f8780oOOoooOOoo = values();
    }

    public VisibilityState(String str, int i, int i2) {
        this.value = i2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final /* synthetic */ VisibilityState[] m7407oOooOoOooO() {
        return new VisibilityState[]{f8775O000oO000o, f8776O00ooO00oo, f8777O0O0oO0O0o};
    }

    public static VisibilityState valueOf(String str) {
        return (VisibilityState) Enum.valueOf(VisibilityState.class, str);
    }

    public static VisibilityState[] values() {
        return (VisibilityState[]) f8778O0OOoO0OOo.clone();
    }
}
