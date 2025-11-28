package com.google.firebase;

import android.content.Context;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import java.lang.annotation.Annotation;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p256oOO0oOO0.O000oO000o;
import p256oOO0oOO0.O0o00O0o00;
import p286oOoooOoo.C6553O0oo0O0oo0;
import p286oOoooOoo.C6557Oo0oOOo0oO;
import p286oOoooOoo.C6559oOoOoOoO;
import p286oOoooOoo.O0O0oO0O0o;
import p286oOoooOoo.oOOoooOOoo;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\f\u001a)\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\r\u001a\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\"\n\b\u0000\u0010\u000f\u0018\u0001*\u00020\u000eH\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0004\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0015\u0010\u000b\u001a\u00020\n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/google/firebase/Firebase;", "", "name", "LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;", "app", "(Lcom/google/firebase/Firebase;Ljava/lang/String;)LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;", "Landroid/content/Context;", "context", MobileAdsBridgeBase.initializeMethodName, "(Lcom/google/firebase/Firebase;Landroid/content/Context;)LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;", "LoOO0ɥoOO0గɥ/O0o00ŬO0o00̹Ŭ;", "options", "(Lcom/google/firebase/Firebase;Landroid/content/Context;LoOO0ɥoOO0గɥ/O0o00ŬO0o00̹Ŭ;)LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;", "(Lcom/google/firebase/Firebase;Landroid/content/Context;LoOO0ɥoOO0గɥ/O0o00ŬO0o00̹Ŭ;Ljava/lang/String;)LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;", "", "T", "LoOooɪoOooӒɪ/oOoOŞoOoO๓Ş;", "Lkotlinx/coroutines/CoroutineDispatcher;", "coroutineDispatcher", "()LoOooɪoOooӒɪ/oOoOŞoOoO๓Ş;", "getApp", "(Lcom/google/firebase/Firebase;)LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;", "getOptions", "(Lcom/google/firebase/Firebase;)LoOO0ɥoOO0గɥ/O0o00ŬO0o00̹Ŭ;", "com.google.firebase-firebase-common"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirebaseKt {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* renamed from: com.google.firebase.FirebaseKt$coroutineDispatcher$1 */
    public static final class AnonymousClass1<T> implements O0O0oO0O0o {

        /* renamed from: oOooOęoOooOၑę */
        public static final AnonymousClass1 f12664oOooOoOooO = ;

        @Override // p286oOoooOoo.O0O0oO0O0o
        /* renamed from: oOoooĚoOoooюĚ */
        public final CoroutineDispatcher mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
            Intrinsics.reifiedOperationMarker(4, "T");
            Object objMo18291O000oO000o = oooooooooo.mo18291O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(Annotation.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objMo18291O000oO000o, "get(...)");
            return ExecutorsKt.from((Executor) objMo18291O000oO000o);
        }
    }

    @NotNull
    public static final O000oO000o app(@NotNull Firebase firebase, @NotNull String name) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        O000oO000o o000oO000oM18015O0oO0O0oO0 = O000oO000o.m18015O0oO0O0oO0(name);
        Intrinsics.checkNotNullExpressionValue(o000oO000oM18015O0oO0O0oO0, "getInstance(...)");
        return o000oO000oM18015O0oO0O0oO0;
    }

    private static final /* synthetic */ <T extends Annotation> C6559oOoOoOoO coroutineDispatcher() {
        Intrinsics.reifiedOperationMarker(4, "T");
        C6559oOoOoOoO.C6560oOooooOooo c6560oOooooOoooM18297O000oO000o = C6559oOoOoOoO.m18297O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(Annotation.class, CoroutineDispatcher.class));
        Intrinsics.reifiedOperationMarker(4, "T");
        C6559oOoOoOoO.C6560oOooooOooo c6560oOooooOoooM18323oOooooOooo = c6560oOooooOoooM18297O000oO000o.m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(C6557Oo0oOOo0oO.m18289oOooOoOooO(Annotation.class, Executor.class)));
        Intrinsics.needClassReification();
        C6559oOoOoOoO c6559oOoOoOoOM18322oOoOoOoO = c6560oOooooOoooM18323oOooooOooo.m18316O000oO000o(AnonymousClass1.f12664oOooOoOooO).m18322oOoOoOoO();
        Intrinsics.checkNotNullExpressionValue(c6559oOoOoOoOM18322oOoOoOoO, "build(...)");
        return c6559oOoOoOoOM18322oOoOoOoO;
    }

    @NotNull
    public static final O000oO000o getApp(@NotNull Firebase firebase) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        O000oO000o o000oO000oM18014O0o0oO0o0o = O000oO000o.m18014O0o0oO0o0o();
        Intrinsics.checkNotNullExpressionValue(o000oO000oM18014O0o0oO0o0o, "getInstance(...)");
        return o000oO000oM18014O0o0oO0o0o;
    }

    @NotNull
    public static final O0o00O0o00 getOptions(@NotNull Firebase firebase) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        O0o00O0o00 o0o00O0o00M18030O0oOoO0oOo = getApp(Firebase.f12659oOooOoOooO).m18030O0oOoO0oOo();
        Intrinsics.checkNotNullExpressionValue(o0o00O0o00M18030O0oOoO0oOo, "getOptions(...)");
        return o0o00O0o00M18030O0oOoO0oOo;
    }

    @Nullable
    public static final O000oO000o initialize(@NotNull Firebase firebase, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return O000oO000o.m18016O0oooO0ooo(context);
    }

    @NotNull
    public static final O000oO000o initialize(@NotNull Firebase firebase, @NotNull Context context, @NotNull O0o00O0o00 options) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        O000oO000o o000oO000oM18017OOOoOOOo = O000oO000o.m18017OOOoOOOo(context, options);
        Intrinsics.checkNotNullExpressionValue(o000oO000oM18017OOOoOOOo, "initializeApp(...)");
        return o000oO000oM18017OOOoOOOo;
    }

    @NotNull
    public static final O000oO000o initialize(@NotNull Firebase firebase, @NotNull Context context, @NotNull O0o00O0o00 options, @NotNull String name) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(name, "name");
        O000oO000o o000oO000oM18018OOo0OOo0 = O000oO000o.m18018OOo0OOo0(context, options, name);
        Intrinsics.checkNotNullExpressionValue(o000oO000oM18018OOo0OOo0, "initializeApp(...)");
        return o000oO000oM18018OOo0OOo0;
    }
}
