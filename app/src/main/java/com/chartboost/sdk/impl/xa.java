package com.chartboost.sdk.impl;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/chartboost/sdk/impl/va;", "b", "(Lcom/chartboost/sdk/impl/va;)Lcom/chartboost/sdk/impl/va;", "", "a", "(Lcom/chartboost/sdk/impl/va;)Ljava/lang/String;", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "MARKET_REGEX", "ChartboostMonetization-9.8.3_productionRelease"}, k = 2, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nUrlProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UrlProcessor.kt\ncom/chartboost/sdk/internal/clickthrough/UrlProcessorKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,9:1\n1#2:10\n*E\n"})
/* loaded from: classes4.dex */
public final class xa {

    @NotNull
    public static final Regex a = new Regex("^market://details\\?id=(.*)$");

    public static final String a(UrlArgs urlArgs) {
        List<String> groupValues;
        MatchResult matchResultMatchEntire = a.matchEntire(urlArgs.getUrl());
        if (matchResultMatchEntire == null || (groupValues = matchResultMatchEntire.getGroupValues()) == null) {
            return null;
        }
        return (String) CollectionsKt.getOrNull(groupValues, 1);
    }

    @NotNull
    public static final UrlArgs b(@NotNull UrlArgs urlArgs) {
        Intrinsics.checkNotNullParameter(urlArgs, "<this>");
        String strA = a(urlArgs);
        if (strA != null) {
            String str = String.format("https://play.google.com/store/apps/details?id=%s", Arrays.copyOf(new Object[]{strA}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
            UrlArgs urlArgsA = UrlArgs.a(urlArgs, str, null, 2, null);
            if (urlArgsA != null) {
                return urlArgsA;
            }
        }
        return urlArgs;
    }
}
