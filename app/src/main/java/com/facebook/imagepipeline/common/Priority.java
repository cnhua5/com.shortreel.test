package com.facebook.imagepipeline.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/imagepipeline/common/Priority;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "oOOooşoOOooವş", "O000oŠO000o͗Š", "O00ooťO00ooӂť", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Priority {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final /* synthetic */ Priority[] f8994O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final /* synthetic */ EnumEntries f8995O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Priority f8996oOOoooOOoo = new Priority("LOW", 0);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final Priority f8992O000oO000o = new Priority("MEDIUM", 1);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final Priority f8993O00ooO00oo = new Priority("HIGH", 2);

    static {
        Priority[] priorityArrM7532oOooOoOooO = m7532oOooOoOooO();
        f8994O0O0oO0O0o = priorityArrM7532oOooOoOooO;
        f8995O0OOoO0OOo = EnumEntriesKt.enumEntries(priorityArrM7532oOooOoOooO);
        INSTANCE = new Companion(null);
    }

    public Priority(String str, int i) {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final /* synthetic */ Priority[] m7532oOooOoOooO() {
        return new Priority[]{f8996oOOoooOOoo, f8992O000oO000o, f8993O00ooO00oo};
    }

    public static Priority valueOf(String str) {
        return (Priority) Enum.valueOf(Priority.class, str);
    }

    public static Priority[] values() {
        return (Priority[]) f8994O0O0oO0O0o.clone();
    }
}
