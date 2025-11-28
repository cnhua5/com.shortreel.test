package com.google.firebase.sessions;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.datastore.core.MultiProcessDataStoreFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import p011O00oO00o.O0OOoO0OOo;
import p134OoOOOoOO.O0O0oO0O0o;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;
import p256oOO0oOO0.O000oO000o;
import p280oOoOoOoO.InterfaceC6538oOooOoOooO;
import p280oOoOoOoO.InterfaceC6539oOooooOooo;
import p286oOoooOoo.C6553O0oo0O0oo0;
import p286oOoooOoo.C6557Oo0oOOo0oO;
import p286oOoooOoo.C6559oOoOoOoO;
import p286oOoooOoo.oOOoooOOoo;
import p317ooOo0ooOo0.O0Oo0O0Oo0;

@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "LoOooɪoOooӒɪ/oOoOŞoOoO๓Ş;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "oOooOęoOooOၑę", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @NotNull
    private static final oOooOoOooO Companion = new oOooOoOooO(null);

    @Deprecated
    @NotNull
    public static final String LIBRARY_NAME = "fire-sessions";

    @NotNull
    private static final C6557Oo0oOOo0oO appContext;

    @NotNull
    private static final C6557Oo0oOOo0oO backgroundDispatcher;

    @NotNull
    private static final C6557Oo0oOOo0oO blockingDispatcher;

    @NotNull
    private static final C6557Oo0oOOo0oO firebaseApp;

    @NotNull
    private static final C6557Oo0oOOo0oO firebaseInstallationsApi;

    @NotNull
    private static final C6557Oo0oOOo0oO firebaseSessionsComponent;

    @NotNull
    private static final C6557Oo0oOOo0oO transportFactory;

    /* renamed from: com.google.firebase.sessions.FirebaseSessionsRegistrar$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {
        public /* synthetic */ oOooOoOooO(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public oOooOoOooO() {
        }
    }

    static {
        C6557Oo0oOOo0oO c6557Oo0oOOo0oOM18290oOooooOooo = C6557Oo0oOOo0oO.m18290oOooooOooo(Context.class);
        Intrinsics.checkNotNullExpressionValue(c6557Oo0oOOo0oOM18290oOooooOooo, "unqualified(...)");
        appContext = c6557Oo0oOOo0oOM18290oOooooOooo;
        C6557Oo0oOOo0oO c6557Oo0oOOo0oOM18290oOooooOooo2 = C6557Oo0oOOo0oO.m18290oOooooOooo(O000oO000o.class);
        Intrinsics.checkNotNullExpressionValue(c6557Oo0oOOo0oOM18290oOooooOooo2, "unqualified(...)");
        firebaseApp = c6557Oo0oOOo0oOM18290oOooooOooo2;
        C6557Oo0oOOo0oO c6557Oo0oOOo0oOM18290oOooooOooo3 = C6557Oo0oOOo0oO.m18290oOooooOooo(O0O0oO0O0o.class);
        Intrinsics.checkNotNullExpressionValue(c6557Oo0oOOo0oOM18290oOooooOooo3, "unqualified(...)");
        firebaseInstallationsApi = c6557Oo0oOOo0oOM18290oOooooOooo3;
        C6557Oo0oOOo0oO c6557Oo0oOOo0oOM18289oOooOoOooO = C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6538oOooOoOooO.class, CoroutineDispatcher.class);
        Intrinsics.checkNotNullExpressionValue(c6557Oo0oOOo0oOM18289oOooOoOooO, "qualified(...)");
        backgroundDispatcher = c6557Oo0oOOo0oOM18289oOooOoOooO;
        C6557Oo0oOOo0oO c6557Oo0oOOo0oOM18289oOooOoOooO2 = C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6539oOooooOooo.class, CoroutineDispatcher.class);
        Intrinsics.checkNotNullExpressionValue(c6557Oo0oOOo0oOM18289oOooOoOooO2, "qualified(...)");
        blockingDispatcher = c6557Oo0oOOo0oOM18289oOooOoOooO2;
        C6557Oo0oOOo0oO c6557Oo0oOOo0oOM18290oOooooOooo4 = C6557Oo0oOOo0oO.m18290oOooooOooo(O0Oo0O0Oo0.class);
        Intrinsics.checkNotNullExpressionValue(c6557Oo0oOOo0oOM18290oOooooOooo4, "unqualified(...)");
        transportFactory = c6557Oo0oOOo0oOM18290oOooooOooo4;
        C6557Oo0oOOo0oO c6557Oo0oOOo0oOM18290oOooooOooo5 = C6557Oo0oOOo0oO.m18290oOooooOooo(FirebaseSessionsComponent.class);
        Intrinsics.checkNotNullExpressionValue(c6557Oo0oOOo0oOM18290oOooooOooo5, "unqualified(...)");
        firebaseSessionsComponent = c6557Oo0oOOo0oOM18290oOooooOooo5;
        try {
            MultiProcessDataStoreFactory.INSTANCE.getClass();
        } catch (NoClassDefFoundError unused) {
            Log.w("FirebaseSessions", "Your app is experiencing a known issue in the Android Gradle plugin, see https://issuetracker.google.com/328687152\n\nIt affects Java-only apps using AGP version 8.3.2 and under. To avoid the issue, either:\n\n1. Upgrade Android Gradle plugin to 8.4.0+\n   Follow the guide at https://developer.android.com/build/agp-upgrade-assistant\n\n2. Or, add the Kotlin plugin to your app\n   Follow the guide at https://developer.android.com/kotlin/add-kotlin\n\n3. Or, do the technical workaround described in https://issuetracker.google.com/issues/328687152#comment3");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FirebaseSessions getComponents$lambda$0(oOOoooOOoo oooooooooo) {
        return ((FirebaseSessionsComponent) oooooooooo.mo18291O000oO000o(firebaseSessionsComponent)).mo11460oOooOoOooO();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FirebaseSessionsComponent getComponents$lambda$1(oOOoooOOoo oooooooooo) {
        FirebaseSessionsComponent.Builder builderM11637oOooOoOooO = AbstractC5286oOooooOooo.m11637oOooOoOooO();
        Object objMo18291O000oO000o = oooooooooo.mo18291O000oO000o(appContext);
        Intrinsics.checkNotNullExpressionValue(objMo18291O000oO000o, "get(...)");
        FirebaseSessionsComponent.Builder builderMo11465oOoOoOoO = builderM11637oOooOoOooO.mo11465oOoOoOoO((Context) objMo18291O000oO000o);
        Object objMo18291O000oO000o2 = oooooooooo.mo18291O000oO000o(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objMo18291O000oO000o2, "get(...)");
        FirebaseSessionsComponent.Builder builderMo11464oOOoooOOoo = builderMo11465oOoOoOoO.mo11464oOOoooOOoo((CoroutineContext) objMo18291O000oO000o2);
        Object objMo18291O000oO000o3 = oooooooooo.mo18291O000oO000o(blockingDispatcher);
        Intrinsics.checkNotNullExpressionValue(objMo18291O000oO000o3, "get(...)");
        FirebaseSessionsComponent.Builder builderMo11463O00ooO00oo = builderMo11464oOOoooOOoo.mo11463O00ooO00oo((CoroutineContext) objMo18291O000oO000o3);
        Object objMo18291O000oO000o4 = oooooooooo.mo18291O000oO000o(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objMo18291O000oO000o4, "get(...)");
        FirebaseSessionsComponent.Builder builderMo11462O000oO000o = builderMo11463O00ooO00oo.mo11462O000oO000o((O000oO000o) objMo18291O000oO000o4);
        Object objMo18291O000oO000o5 = oooooooooo.mo18291O000oO000o(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objMo18291O000oO000o5, "get(...)");
        FirebaseSessionsComponent.Builder builderMo11467oOooooOooo = builderMo11462O000oO000o.mo11467oOooooOooo((O0O0oO0O0o) objMo18291O000oO000o5);
        InterfaceC6468oOooooOooo interfaceC6468oOooooOoooMo18231O00ooO00oo = oooooooooo.mo18231O00ooO00oo(transportFactory);
        Intrinsics.checkNotNullExpressionValue(interfaceC6468oOooooOoooMo18231O00ooO00oo, "getProvider(...)");
        return builderMo11467oOooooOooo.mo11466oOooOoOooO(interfaceC6468oOooooOoooMo18231O00ooO00oo).build();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<C6559oOoOoOoO> getComponents() {
        return CollectionsKt.listOf((Object[]) new C6559oOoOoOoO[]{C6559oOoOoOoO.m18303oOoOoOoO(FirebaseSessions.class).m18318O0O0oO0O0o(LIBRARY_NAME).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(firebaseSessionsComponent)).m18316O000oO000o(new p286oOoooOoo.O0O0oO0O0o() { // from class: com.google.firebase.sessions.O0oOOŲO0oOOࢲŲ
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOooOęoOooOၑę */
            public final Object mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                return FirebaseSessionsRegistrar.getComponents$lambda$0(oooooooooo);
            }
        }).m18321oOOoooOOoo().m18322oOoOoOoO(), C6559oOoOoOoO.m18303oOoOoOoO(FirebaseSessionsComponent.class).m18318O0O0oO0O0o("fire-sessions-component").m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(appContext)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(backgroundDispatcher)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(blockingDispatcher)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(firebaseApp)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(firebaseInstallationsApi)).m18323oOooooOooo(C6553O0oo0O0oo0.m18262O0o0OO0o0O(transportFactory)).m18316O000oO000o(new p286oOoooOoo.O0O0oO0O0o() { // from class: com.google.firebase.sessions.O0oOoųO0oOoৈų
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOooOęoOooOၑę */
            public final Object mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                return FirebaseSessionsRegistrar.getComponents$lambda$1(oooooooooo);
            }
        }).m18322oOoOoOoO(), O0OOoO0OOo.m88oOooooOooo(LIBRARY_NAME, "3.0.0")});
    }
}
