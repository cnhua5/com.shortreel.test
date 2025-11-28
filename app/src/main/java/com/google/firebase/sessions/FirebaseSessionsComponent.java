package com.google.firebase.sessions;

import android.content.Context;
import android.util.Log;
import androidx.datastore.DataStoreFile;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.MultiProcessDataStoreFactory;
import androidx.datastore.core.Serializer;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import com.google.firebase.sessions.settings.SessionConfigs;
import com.google.firebase.sessions.settings.SessionConfigsSerializer;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import p134OoOOOoOO.O0O0oO0O0o;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;
import p256oOO0oOO0.O000oO000o;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\ba\u0018\u00002\u00020\u0001:\u0002\n\u000bR\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsComponent;", "", "Lcom/google/firebase/sessions/FirebaseSessions;", "oOooOęoOooOၑę", "()Lcom/google/firebase/sessions/FirebaseSessions;", "firebaseSessions", "Lcom/google/firebase/sessions/SharedSessionRepository;", "oOoooĚoOoooюĚ", "()Lcom/google/firebase/sessions/SharedSessionRepository;", "sharedSessionRepository", "Builder", "MainModule", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FirebaseSessionsComponent {

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\n\u001a\u00020\u0006H'¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H'¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsComponent$Builder;", "", "Landroid/content/Context;", "appContext", "oOoOŞoOoO๓Ş", "(Landroid/content/Context;)Lcom/google/firebase/sessions/FirebaseSessionsComponent$Builder;", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "oOOooşoOOooವş", "(Lkotlin/coroutines/CoroutineContext;)Lcom/google/firebase/sessions/FirebaseSessionsComponent$Builder;", "blockingDispatcher", "O00ooťO00ooӂť", "LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;", "firebaseApp", "O000oŠO000o͗Š", "(LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;)Lcom/google/firebase/sessions/FirebaseSessionsComponent$Builder;", "LOoOOʝOoOOǹʝ/O0O0oŦO0O0oࢼŦ;", "firebaseInstallationsApi", "oOoooĚoOoooюĚ", "(LOoOOʝOoOOǹʝ/O0O0oŦO0O0oࢼŦ;)Lcom/google/firebase/sessions/FirebaseSessionsComponent$Builder;", "Lo0ooʛo0ooؾʛ/oOoooĚoOoooюĚ;", "LooOo0ǾooOo0পǾ/O0Oo0ũO0Oo0ಒũ;", "transportFactoryProvider", "oOooOęoOooOၑę", "(Lo0ooʛo0ooؾʛ/oOoooĚoOoooюĚ;)Lcom/google/firebase/sessions/FirebaseSessionsComponent$Builder;", "Lcom/google/firebase/sessions/FirebaseSessionsComponent;", "build", "()Lcom/google/firebase/sessions/FirebaseSessionsComponent;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Builder {
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        Builder mo11462O000oO000o(O000oO000o firebaseApp);

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        Builder mo11463O00ooO00oo(CoroutineContext blockingDispatcher);

        FirebaseSessionsComponent build();

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        Builder mo11464oOOoooOOoo(CoroutineContext backgroundDispatcher);

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        Builder mo11465oOoOoOoO(Context appContext);

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        Builder mo11466oOooOoOooO(InterfaceC6468oOooooOooo transportFactoryProvider);

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        Builder mo11467oOooooOooo(O0O0oO0O0o firebaseInstallationsApi);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsComponent$MainModule;", "", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface MainModule {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.f12774oOooOoOooO;

        @Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJc\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0014\b\u0002\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\"0!2\u0006\u0010%\u001a\u00020$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsComponent$MainModule$Companion;", "", "<init>", "()V", "Lcom/google/firebase/sessions/TimeProvider;", "O0oOOŲO0oOOࢲŲ", "()Lcom/google/firebase/sessions/TimeProvider;", "Lcom/google/firebase/sessions/UuidGenerator;", "O0oOoųO0oOoৈų", "()Lcom/google/firebase/sessions/UuidGenerator;", "LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;", "firebaseApp", "Lcom/google/firebase/sessions/ApplicationInfo;", "O000oŠO000o͗Š", "(LoOO0ɥoOO0గɥ/O000oŠO000o͗Š;)Lcom/google/firebase/sessions/ApplicationInfo;", "Landroid/content/Context;", "appContext", "Lkotlin/coroutines/CoroutineContext;", "blockingDispatcher", "Landroidx/datastore/core/DataStore;", "Lcom/google/firebase/sessions/settings/SessionConfigs;", "O0Oo0ũO0Oo0ಒũ", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)Landroidx/datastore/core/DataStore;", "Lcom/google/firebase/sessions/SessionDataSerializer;", "sessionDataSerializer", "Lcom/google/firebase/sessions/SessionData;", "O0o0OŮO0o0OࢎŮ", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/sessions/SessionDataSerializer;)Landroidx/datastore/core/DataStore;", "T", "Landroidx/datastore/core/Serializer;", "serializer", "Landroidx/datastore/core/handlers/ReplaceFileCorruptionHandler;", "corruptionHandler", "", "Landroidx/datastore/core/DataMigration;", "migrations", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "O00ooťO00ooӂť", "(Landroidx/datastore/core/Serializer;Landroidx/datastore/core/handlers/ReplaceFileCorruptionHandler;Ljava/util/List;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;)Landroidx/datastore/core/DataStore;", "", "O0OOoŨO0OOoચŨ", "()Z", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public static final /* synthetic */ Companion f12774oOooOoOooO = new Companion();

            private Companion() {
            }

            /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
            public static /* synthetic */ DataStore m11468O0O0oO0O0o(Companion companion, Serializer serializer, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List list, CoroutineScope coroutineScope, Function0 function0, int i, Object obj) {
                if ((i & 4) != 0) {
                    list = CollectionsKt.emptyList();
                }
                return companion.m11478O00ooO00oo(serializer, replaceFileCorruptionHandler, list, coroutineScope, function0);
            }

            /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
            public static final SessionConfigs m11469O0OooO0Ooo(CorruptionException ex) {
                Intrinsics.checkNotNullParameter(ex, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", ex);
                return SessionConfigsSerializer.f12974oOooOoOooO.getDefaultValue();
            }

            /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
            public static final File m11470O0o00O0o00(Context context) {
                return DataStoreFile.dataStoreFile(context, "aqs/sessionConfigsDataStore.data");
            }

            /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
            public static final SessionData m11471O0o0oO0o0o(SessionDataSerializer sessionDataSerializer, CorruptionException ex) {
                Intrinsics.checkNotNullParameter(ex, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", ex);
                return sessionDataSerializer.getDefaultValue();
            }

            /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
            public static final File m11472O0oO0O0oO0(Context context) {
                return DataStoreFile.dataStoreFile(context, "aqs/sessionDataStore.data");
            }

            /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
            public final ApplicationInfo m11477O000oO000o(O000oO000o firebaseApp) {
                Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
                return SessionEvents.f12838oOooOoOooO.m11567oOooooOooo(firebaseApp);
            }

            /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
            public final DataStore m11478O00ooO00oo(Serializer serializer, ReplaceFileCorruptionHandler corruptionHandler, List migrations, CoroutineScope scope, Function0 produceFile) {
                return m11479O0OOoO0OOo() ? MultiProcessDataStoreFactory.INSTANCE.create(serializer, corruptionHandler, migrations, scope, produceFile) : DataStoreFactory.INSTANCE.create(serializer, corruptionHandler, migrations, scope, produceFile);
            }

            /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
            public final boolean m11479O0OOoO0OOo() {
                try {
                    System.loadLibrary("datastore_shared_counter");
                    return true;
                } catch (SecurityException | UnsatisfiedLinkError unused) {
                    return false;
                }
            }

            /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
            public final DataStore m11480O0Oo0O0Oo0(final Context appContext, CoroutineContext blockingDispatcher) {
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
                return m11468O0O0oO0O0o(this, SessionConfigsSerializer.f12974oOooOoOooO, new ReplaceFileCorruptionHandler(new Function1() { // from class: com.google.firebase.sessions.O00ooťO00ooӂť
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FirebaseSessionsComponent.MainModule.Companion.m11469O0OooO0Ooo((CorruptionException) obj);
                    }
                }), null, CoroutineScopeKt.CoroutineScope(blockingDispatcher), new Function0() { // from class: com.google.firebase.sessions.O0O0oŦO0O0oࢼŦ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FirebaseSessionsComponent.MainModule.Companion.m11470O0o00O0o00(appContext);
                    }
                }, 4, null);
            }

            /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
            public final DataStore m11481O0o0OO0o0O(final Context appContext, CoroutineContext blockingDispatcher, final SessionDataSerializer sessionDataSerializer) {
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
                Intrinsics.checkNotNullParameter(sessionDataSerializer, "sessionDataSerializer");
                return m11468O0O0oO0O0o(this, sessionDataSerializer, new ReplaceFileCorruptionHandler(new Function1() { // from class: com.google.firebase.sessions.O0OOoŨO0OOoચŨ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FirebaseSessionsComponent.MainModule.Companion.m11471O0o0oO0o0o(sessionDataSerializer, (CorruptionException) obj);
                    }
                }), null, CoroutineScopeKt.CoroutineScope(blockingDispatcher), new Function0() { // from class: com.google.firebase.sessions.O0Oo0ũO0Oo0ಒũ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FirebaseSessionsComponent.MainModule.Companion.m11472O0oO0O0oO0(appContext);
                    }
                }, 4, null);
            }

            /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
            public final TimeProvider m11482O0oOOO0oOO() {
                return TimeProviderImpl.f12876oOooOoOooO;
            }

            /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
            public final UuidGenerator m11483O0oOoO0oOo() {
                return UuidGeneratorImpl.f12877oOooOoOooO;
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    FirebaseSessions mo11460oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    SharedSessionRepository mo11461oOooooOooo();
}
