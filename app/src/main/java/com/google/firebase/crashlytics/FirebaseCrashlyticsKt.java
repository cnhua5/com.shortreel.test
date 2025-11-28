package com.google.firebase.crashlytics;

import com.google.firebase.Firebase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p298oo0Ooo0O.O0OOoO0OOo;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a*\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a2\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\n\u0010\u000b\"\u0015\u0010\u000f\u001a\u00020\u0000*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Loo0Oɭoo0Oϵɭ/O0OOoŨO0OOoચŨ;", "Lkotlin/Function1;", "Lcom/google/firebase/crashlytics/KeyValueBuilder;", "", "Lkotlin/ExtensionFunctionType;", "init", "setCustomKeys", "(Loo0Oɭoo0Oϵɭ/O0OOoŨO0OOoચŨ;Lkotlin/jvm/functions/Function1;)V", "", "throwable", "recordException", "(Loo0Oɭoo0Oϵɭ/O0OOoŨO0OOoચŨ;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "Lcom/google/firebase/Firebase;", "getCrashlytics", "(Lcom/google/firebase/Firebase;)Loo0Oɭoo0Oϵɭ/O0OOoŨO0OOoચŨ;", "crashlytics", "com.google.firebase-firebase-crashlytics"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirebaseCrashlyticsKt {
    @NotNull
    public static final O0OOoO0OOo getCrashlytics(@NotNull Firebase firebase) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        O0OOoO0OOo o0OOoO0OOoM18574oOooooOooo = O0OOoO0OOo.m18574oOooooOooo();
        Intrinsics.checkNotNullExpressionValue(o0OOoO0OOoM18574oOooooOooo, "getInstance(...)");
        return o0OOoO0OOoM18574oOooooOooo;
    }

    public static final void recordException(@NotNull O0OOoO0OOo o0OOoO0OOo, @NotNull Throwable throwable, @NotNull Function1<? super KeyValueBuilder, Unit> init) {
        Intrinsics.checkNotNullParameter(o0OOoO0OOo, "<this>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(init, "init");
        KeyValueBuilder keyValueBuilder = new KeyValueBuilder();
        init.invoke(keyValueBuilder);
        o0OOoO0OOo.m18576oOOoooOOoo(throwable, keyValueBuilder.m11352oOooOoOooO());
    }

    public static final void setCustomKeys(@NotNull O0OOoO0OOo o0OOoO0OOo, @NotNull Function1<? super KeyValueBuilder, Unit> init) {
        Intrinsics.checkNotNullParameter(o0OOoO0OOo, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        KeyValueBuilder keyValueBuilder = new KeyValueBuilder();
        init.invoke(keyValueBuilder);
        o0OOoO0OOo.m18575O000oO000o(keyValueBuilder.m11352oOooOoOooO());
    }
}
