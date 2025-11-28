package com.google.firebase;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;
import p280oOoOoOoO.InterfaceC6538oOooOoOooO;
import p280oOoOoOoO.InterfaceC6539oOooooOooo;
import p280oOoOoOoO.oOoOoOoO;
import p286oOoooOoo.C6553O0oo0O0oo0;
import p286oOoooOoo.C6557Oo0oOOo0oO;
import p286oOoooOoo.C6559oOoOoOoO;
import p286oOoooOoo.O0O0oO0O0o;
import p286oOoooOoo.oOOoooOOoo;

@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "LoOooɪoOooӒɪ/oOoOŞoOoO๓Ş;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFirebase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firebase.kt\ncom/google/firebase/FirebaseCommonKtxRegistrar\n+ 2 Firebase.kt\ncom/google/firebase/FirebaseKt\n*L\n1#1,82:1\n76#2,6:83\n76#2,6:89\n76#2,6:95\n76#2,6:101\n*S KotlinDebug\n*F\n+ 1 Firebase.kt\ncom/google/firebase/FirebaseCommonKtxRegistrar\n*L\n67#1:83,6\n68#1:89,6\n69#1:95,6\n70#1:101,6\n*E\n"})
/* loaded from: classes5.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<C6559oOoOoOoO> getComponents() {
        C6559oOoOoOoO c6559oOoOoOoOM18322oOoOoOoO = C6559oOoOoOoO.m18297O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6538oOooOoOooO.class, CoroutineDispatcher.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6538oOooOoOooO.class, Executor.class))).m18316O000oO000o(new O0O0oO0O0o() { // from class: com.google.firebase.FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$1
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final CoroutineDispatcher mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                Object objMo18291O000oO000o = oooooooooo.mo18291O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6538oOooOoOooO.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objMo18291O000oO000o, "get(...)");
                return ExecutorsKt.from((Executor) objMo18291O000oO000o);
            }
        }).m18322oOoOoOoO();
        Intrinsics.checkNotNullExpressionValue(c6559oOoOoOoOM18322oOoOoOoO, "build(...)");
        C6559oOoOoOoO c6559oOoOoOoOM18322oOoOoOoO2 = C6559oOoOoOoO.m18297O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(oOoOoOoO.class, CoroutineDispatcher.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(C6557Oo0oOOo0oO.m18289oOooOoOooO(oOoOoOoO.class, Executor.class))).m18316O000oO000o(new O0O0oO0O0o() { // from class: com.google.firebase.FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$2
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final CoroutineDispatcher mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                Object objMo18291O000oO000o = oooooooooo.mo18291O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(oOoOoOoO.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objMo18291O000oO000o, "get(...)");
                return ExecutorsKt.from((Executor) objMo18291O000oO000o);
            }
        }).m18322oOoOoOoO();
        Intrinsics.checkNotNullExpressionValue(c6559oOoOoOoOM18322oOoOoOoO2, "build(...)");
        C6559oOoOoOoO c6559oOoOoOoOM18322oOoOoOoO3 = C6559oOoOoOoO.m18297O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6539oOooooOooo.class, CoroutineDispatcher.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6539oOooooOooo.class, Executor.class))).m18316O000oO000o(new O0O0oO0O0o() { // from class: com.google.firebase.FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$3
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final CoroutineDispatcher mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                Object objMo18291O000oO000o = oooooooooo.mo18291O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6539oOooooOooo.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objMo18291O000oO000o, "get(...)");
                return ExecutorsKt.from((Executor) objMo18291O000oO000o);
            }
        }).m18322oOoOoOoO();
        Intrinsics.checkNotNullExpressionValue(c6559oOoOoOoOM18322oOoOoOoO3, "build(...)");
        C6559oOoOoOoO c6559oOoOoOoOM18322oOoOoOoO4 = C6559oOoOoOoO.m18297O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(p280oOoOoOoO.oOOoooOOoo.class, CoroutineDispatcher.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(C6557Oo0oOOo0oO.m18289oOooOoOooO(p280oOoOoOoO.oOOoooOOoo.class, Executor.class))).m18316O000oO000o(new O0O0oO0O0o() { // from class: com.google.firebase.FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$4
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final CoroutineDispatcher mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                Object objMo18291O000oO000o = oooooooooo.mo18291O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(p280oOoOoOoO.oOOoooOOoo.class, Executor.class));
                Intrinsics.checkNotNullExpressionValue(objMo18291O000oO000o, "get(...)");
                return ExecutorsKt.from((Executor) objMo18291O000oO000o);
            }
        }).m18322oOoOoOoO();
        Intrinsics.checkNotNullExpressionValue(c6559oOoOoOoOM18322oOoOoOoO4, "build(...)");
        return CollectionsKt.listOf((Object[]) new C6559oOoOoOoO[]{c6559oOoOoOoOM18322oOoOoOoO, c6559oOoOoOoOM18322oOoOoOoO2, c6559oOoOoOoOM18322oOoOoOoO3, c6559oOoOoOoOM18322oOoOoOoO4});
    }
}
