package com.google.firebase.installations;

import com.google.firebase.Firebase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p256oOO0oOO0.O000oO000o;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0015\u0010\u0004\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/Firebase;", "LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;", "app", "Lcom/google/firebase/installations/oOooOęoOooOၑę;", "installations", "(Lcom/google/firebase/Firebase;LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;)Lcom/google/firebase/installations/oOooOęoOooOၑę;", "getInstallations", "(Lcom/google/firebase/Firebase;)Lcom/google/firebase/installations/oOooOęoOooOၑę;", "com.google.firebase-firebase-installations"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class InstallationsKt {
    @NotNull
    public static final oOooOoOooO getInstallations(@NotNull Firebase firebase) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        oOooOoOooO ooooooooooM11408O0oOoO0oOo = oOooOoOooO.m11408O0oOoO0oOo();
        Intrinsics.checkNotNullExpressionValue(ooooooooooM11408O0oOoO0oOo, "getInstance(...)");
        return ooooooooooM11408O0oOoO0oOo;
    }

    @NotNull
    public static final oOooOoOooO installations(@NotNull Firebase firebase, @NotNull O000oO000o app) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(app, "app");
        oOooOoOooO ooooooooooM11409O0oo0O0oo0 = oOooOoOooO.m11409O0oo0O0oo0(app);
        Intrinsics.checkNotNullExpressionValue(ooooooooooM11409O0oo0O0oo0, "getInstance(...)");
        return ooooooooooM11409O0oo0O0oo0;
    }
}
