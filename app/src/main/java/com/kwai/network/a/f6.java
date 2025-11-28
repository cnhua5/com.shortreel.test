package com.kwai.network.a;

import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p272oOOoOO.oOoOoOoO;

/* loaded from: classes6.dex */
public final class f6 {
    public static final HashMap<Integer, oOoOoOoO> a;

    static {
        Pair pair = TuplesKt.to(400, oOoOoOoO.INVALID_REQUEST);
        oOoOoOoO oooooooo = oOoOoOoO.NETWORK_ERROR;
        a = MapsKt.hashMapOf(pair, TuplesKt.to(500, oooooooo), TuplesKt.to(-1, oooooooo));
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final oOoOoOoO a(int i, @Nullable String str) {
        oOoOoOoO it = a.get(Integer.valueOf(i));
        if (it == null) {
            return i > 1000000 ? oOoOoOoO.INTERNAL_ERROR : oOoOoOoO.UNKNOWN;
        }
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.m18116oOooOoOooO() == oOoOoOoO.INVALID_REQUEST.m18116oOooOoOooO() && str != null && str.length() > 0) {
            it.m18115oOoOoOoO(str);
        }
        return it;
    }
}
