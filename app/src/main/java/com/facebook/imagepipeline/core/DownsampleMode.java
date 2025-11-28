package com.facebook.imagepipeline.core;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/facebook/imagepipeline/core/DownsampleMode;", "", "<init>", "(Ljava/lang/String;I)V", "oOOooşoOOooವş", "O000oŠO000o͗Š", "O00ooťO00ooӂť", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DownsampleMode {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final /* synthetic */ DownsampleMode[] f9009O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final /* synthetic */ EnumEntries f9010O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final DownsampleMode f9011oOOoooOOoo = new DownsampleMode("ALWAYS", 0);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final DownsampleMode f9007O000oO000o = new DownsampleMode("AUTO", 1);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final DownsampleMode f9008O00ooO00oo = new DownsampleMode("NEVER", 2);

    static {
        DownsampleMode[] downsampleModeArrM7539oOooOoOooO = m7539oOooOoOooO();
        f9009O0O0oO0O0o = downsampleModeArrM7539oOooOoOooO;
        f9010O0OOoO0OOo = EnumEntriesKt.enumEntries(downsampleModeArrM7539oOooOoOooO);
    }

    public DownsampleMode(String str, int i) {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final /* synthetic */ DownsampleMode[] m7539oOooOoOooO() {
        return new DownsampleMode[]{f9011oOOoooOOoo, f9007O000oO000o, f9008O00ooO00oo};
    }

    public static DownsampleMode valueOf(String str) {
        return (DownsampleMode) Enum.valueOf(DownsampleMode.class, str);
    }

    public static DownsampleMode[] values() {
        return (DownsampleMode[]) f9009O0O0oO0O0o.clone();
    }
}
