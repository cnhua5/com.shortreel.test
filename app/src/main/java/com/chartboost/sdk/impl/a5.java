package com.chartboost.sdk.impl;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.InterfaceC4786O0oooO0ooo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/google/android/exoplayer2/O0oooŷO0oooـŷ;", "", "b", "(Lcom/google/android/exoplayer2/O0oooŷO0oooـŷ;)I", "a", "ChartboostMonetization-9.8.3_productionRelease"}, k = 2, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class a5 {
    public static final int a(@NotNull InterfaceC4786O0oooO0ooo interfaceC4786O0oooO0ooo) {
        Intrinsics.checkNotNullParameter(interfaceC4786O0oooO0ooo, "<this>");
        C4857o0o0o0o0 videoFormat = interfaceC4786O0oooO0ooo.getVideoFormat();
        if (videoFormat != null) {
            return videoFormat.f10926OOo0OOo0;
        }
        return 1;
    }

    public static final int b(@NotNull InterfaceC4786O0oooO0ooo interfaceC4786O0oooO0ooo) {
        Intrinsics.checkNotNullParameter(interfaceC4786O0oooO0ooo, "<this>");
        C4857o0o0o0o0 videoFormat = interfaceC4786O0oooO0ooo.getVideoFormat();
        if (videoFormat != null) {
            return videoFormat.f10925OOOoOOOo;
        }
        return 1;
    }
}
