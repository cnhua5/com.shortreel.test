package androidx.room.rxjava3;

import androidx.annotation.RestrictTo;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteConnection;
import io.reactivex.rxjava3.core.AbstractC5881O0o0OO0o0O;
import io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0;
import io.reactivex.rxjava3.core.AbstractC5888OOoOOOoO;
import io.reactivex.rxjava3.core.AbstractC5894oOooooOooo;
import io.reactivex.rxjava3.core.EnumC5893oOooOoOooO;
import io.reactivex.rxjava3.core.InterfaceC5880O0OooO0Ooo;
import io.reactivex.rxjava3.core.InterfaceC5885O0oOoO0oOo;
import io.reactivex.rxjava3.core.InterfaceC5887O0oooO0ooo;
import io.reactivex.rxjava3.core.O0OOoO0OOo;
import io.reactivex.rxjava3.core.O0Oo0O0Oo0;
import io.reactivex.rxjava3.core.O0ooO0oo;
import io.reactivex.rxjava3.core.Oo00oOo00o;
import io.reactivex.rxjava3.core.Oo0OOOo0OO;
import io.reactivex.rxjava3.core.Oo0o0Oo0o0;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.rx3.RxCompletableKt;
import kotlinx.coroutines.rx3.RxConvertKt;
import kotlinx.coroutines.rx3.RxMaybeKt;
import kotlinx.coroutines.rx3.RxSingleKt;
import org.jetbrains.annotations.NotNull;
import p070OOOOoOOOOo.oOoOoOoO;
import p079OOOoOOOo.InterfaceC1097oOooOoOooO;
import p079OOOoOOOo.O000oO000o;
import p080OOOoOOOo.oOooOoOooO;

@Metadata(d1 = {"\u0000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aS\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aS\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aM\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00160\tH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aM\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\tH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\f2\u0006\u0010\u001d\u001a\u00020\u00022\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0004\b\r\u0010\u001e\u001aM\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001fH\u0007¢\u0006\u0004\b\r\u0010!\u001a/\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00000\u000f2\u0006\u0010\u001d\u001a\u00020\u00022\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0004\b\u0010\u0010\"\u001aM\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001fH\u0007¢\u0006\u0004\b\u0010\u0010#\u001a/\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\b\b\u0000\u0010\u0001*\u00020\u00002\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001fH\u0007¢\u0006\u0004\b\u001b\u0010$\u001a\u001f\u0010&\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'\"\u0014\u0010(\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"", "T", "Landroidx/room/RoomDatabase;", "db", "", "inTransaction", "", "", "tableNames", "Lkotlin/Function1;", "Landroidx/sqlite/SQLiteConnection;", "block", "Lio/reactivex/rxjava3/core/O0OOoŨO0OOoચŨ;", "createFlowable", "(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/reactivex/rxjava3/core/O0OOoŨO0OOoચŨ;", "Lio/reactivex/rxjava3/core/O0oo0ŴO0oo0ဉŴ;", "createObservable", "(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/reactivex/rxjava3/core/O0oo0ŴO0oo0ဉŴ;", "isReadOnly", "Lio/reactivex/rxjava3/core/O0o0OŮO0o0OࢎŮ;", "createMaybe", "(Landroidx/room/RoomDatabase;ZZLkotlin/jvm/functions/Function1;)Lio/reactivex/rxjava3/core/O0o0OŮO0o0OࢎŮ;", "", "Lio/reactivex/rxjava3/core/oOoooĚoOoooюĚ;", "createCompletable", "(Landroidx/room/RoomDatabase;ZZLkotlin/jvm/functions/Function1;)Lio/reactivex/rxjava3/core/oOoooĚoOoooюĚ;", "Lio/reactivex/rxjava3/core/Oo00oƀOo00oરƀ;", "createSingle", "(Landroidx/room/RoomDatabase;ZZLkotlin/jvm/functions/Function1;)Lio/reactivex/rxjava3/core/Oo00oƀOo00oરƀ;", "database", "(Landroidx/room/RoomDatabase;[Ljava/lang/String;)Lio/reactivex/rxjava3/core/O0OOoŨO0OOoચŨ;", "Ljava/util/concurrent/Callable;", "callable", "(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lio/reactivex/rxjava3/core/O0OOoŨO0OOoચŨ;", "(Landroidx/room/RoomDatabase;[Ljava/lang/String;)Lio/reactivex/rxjava3/core/O0oo0ŴO0oo0ဉŴ;", "(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lio/reactivex/rxjava3/core/O0oo0ŴO0oo0ဉŴ;", "(Ljava/util/concurrent/Callable;)Lio/reactivex/rxjava3/core/Oo00oƀOo00oરƀ;", "Ljava/util/concurrent/Executor;", "getExecutor", "(Landroidx/room/RoomDatabase;Z)Ljava/util/concurrent/Executor;", "NOTHING", "Ljava/lang/Object;", "room-rxjava3_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "RxRoom")
/* loaded from: classes3.dex */
public final class RxRoom {

    @JvmField
    @NotNull
    public static final Object NOTHING = new Object();

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.rxjava3.RxRoom$createCompletable$1", f = "RxRoom.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.room.rxjava3.RxRoom$createCompletable$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<SQLiteConnection, Unit> $block;
        final /* synthetic */ RoomDatabase $db;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ boolean $isReadOnly;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(RoomDatabase roomDatabase, boolean z, boolean z2, Function1<? super SQLiteConnection, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$db = roomDatabase;
            this.$isReadOnly = z;
            this.$inTransaction = z2;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$db, this.$isReadOnly, this.$inTransaction, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RoomDatabase roomDatabase = this.$db;
                boolean z = this.$isReadOnly;
                boolean z2 = this.$inTransaction;
                Function1<SQLiteConnection, Unit> function1 = this.$block;
                this.label = 1;
                if (DBUtil.performSuspending(roomDatabase, z, z2, function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "T", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.rxjava3.RxRoom$createMaybe$1", f = "RxRoom.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.room.rxjava3.RxRoom$createMaybe$1, reason: invalid class name and case insensitive filesystem */
    public static final class C23441<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<SQLiteConnection, T> $block;
        final /* synthetic */ RoomDatabase $db;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ boolean $isReadOnly;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C23441(RoomDatabase roomDatabase, boolean z, boolean z2, Function1<? super SQLiteConnection, ? extends T> function1, Continuation<? super C23441> continuation) {
            super(2, continuation);
            this.$db = roomDatabase;
            this.$isReadOnly = z;
            this.$inTransaction = z2;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C23441(this.$db, this.$isReadOnly, this.$inTransaction, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            RoomDatabase roomDatabase = this.$db;
            boolean z = this.$isReadOnly;
            boolean z2 = this.$inTransaction;
            Function1<SQLiteConnection, T> function1 = this.$block;
            this.label = 1;
            Object objPerformSuspending = DBUtil.performSuspending(roomDatabase, z, z2, function1, this);
            return objPerformSuspending == coroutine_suspended ? coroutine_suspended : objPerformSuspending;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((C23441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "T", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.rxjava3.RxRoom$createSingle$1", f = "RxRoom.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.room.rxjava3.RxRoom$createSingle$1, reason: invalid class name and case insensitive filesystem */
    public static final class C23461<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<SQLiteConnection, T> $block;
        final /* synthetic */ RoomDatabase $db;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ boolean $isReadOnly;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C23461(RoomDatabase roomDatabase, boolean z, boolean z2, Function1<? super SQLiteConnection, ? extends T> function1, Continuation<? super C23461> continuation) {
            super(2, continuation);
            this.$db = roomDatabase;
            this.$isReadOnly = z;
            this.$inTransaction = z2;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C23461(this.$db, this.$isReadOnly, this.$inTransaction, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RoomDatabase roomDatabase = this.$db;
                boolean z = this.$isReadOnly;
                boolean z2 = this.$inTransaction;
                Function1<SQLiteConnection, T> function1 = this.$block;
                this.label = 1;
                obj = DBUtil.performSuspending(roomDatabase, z, z2, function1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (obj != null) {
                return obj;
            }
            throw new EmptyResultSetException("Query returned empty result set.");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((C23461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final AbstractC5894oOooooOooo createCompletable(@NotNull RoomDatabase db, boolean z, boolean z2, @NotNull Function1<? super SQLiteConnection, Unit> block) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(block, "block");
        return RxCompletableKt.rxCompletable(db.getQueryContext().minusKey(Job.INSTANCE), new AnonymousClass1(db, z, z2, block, null));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> O0OOoO0OOo createFlowable(@NotNull RoomDatabase db, boolean z, @NotNull String[] tableNames, @NotNull Function1<? super SQLiteConnection, ? extends T> block) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(block, "block");
        O0OOoO0OOo o0OOoO0OOoM13817O0oO0O0oO0 = createObservable(db, z, tableNames, block).m13817O0oO0O0oO0(EnumC5893oOooOoOooO.LATEST);
        Intrinsics.checkNotNullExpressionValue(o0OOoO0OOoM13817O0oO0O0oO0, "toFlowable(...)");
        return o0OOoO0OOoM13817O0oO0O0oO0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.room.InvalidationTracker$Observer, androidx.room.rxjava3.RxRoom$createFlowable$1$observer$1] */
    public static final void createFlowable$lambda$1(final RoomDatabase roomDatabase, final String[] strArr, final O0Oo0O0Oo0 emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final ?? r0 = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.rxjava3.RxRoom$createFlowable$1$observer$1
            @Override // androidx.room.InvalidationTracker.Observer
            public void onInvalidated(Set<String> tables) {
                Intrinsics.checkNotNullParameter(tables, "tables");
                if (emitter.isCancelled()) {
                    return;
                }
                emitter.onNext(RxRoom.NOTHING);
            }
        };
        if (!emitter.isCancelled()) {
            roomDatabase.getInvalidationTracker().addObserver(r0);
            emitter.mo13798oOoOoOoO(oOoOoOoO.m1522O00ooO00oo(new InterfaceC1097oOooOoOooO() { // from class: androidx.room.rxjava3.O000oŠO000o͗Š
                @Override // p079OOOoOOOo.InterfaceC1097oOooOoOooO
                public final void run() {
                    RxRoom.createFlowable$lambda$1$lambda$0(roomDatabase, r0);
                }
            }));
        }
        if (emitter.isCancelled()) {
            return;
        }
        emitter.onNext(NOTHING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createFlowable$lambda$1$lambda$0(RoomDatabase roomDatabase, RxRoom$createFlowable$1$observer$1 rxRoom$createFlowable$1$observer$1) {
        roomDatabase.getInvalidationTracker().removeObserver(rxRoom$createFlowable$1$observer$1);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> AbstractC5881O0o0OO0o0O createMaybe(@NotNull RoomDatabase db, boolean z, boolean z2, @NotNull Function1<? super SQLiteConnection, ? extends T> block) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(block, "block");
        return RxMaybeKt.rxMaybe(db.getQueryContext().minusKey(Job.INSTANCE), new C23441(db, z, z2, block, null));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> AbstractC5886O0oo0O0oo0 createObservable(@NotNull RoomDatabase db, boolean z, @NotNull String[] tableNames, @NotNull Function1<? super SQLiteConnection, ? extends T> block) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(block, "block");
        return RxConvertKt.asObservable(FlowKt.filterNotNull(FlowUtil.createFlow(db, z, tableNames, block)), db.getQueryContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.room.InvalidationTracker$Observer, androidx.room.rxjava3.RxRoom$createObservable$1$observer$1] */
    public static final void createObservable$lambda$3(final RoomDatabase roomDatabase, final String[] strArr, final O0ooO0oo emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final ?? r0 = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.rxjava3.RxRoom$createObservable$1$observer$1
            @Override // androidx.room.InvalidationTracker.Observer
            public void onInvalidated(Set<String> tables) {
                Intrinsics.checkNotNullParameter(tables, "tables");
                emitter.onNext(RxRoom.NOTHING);
            }
        };
        roomDatabase.getInvalidationTracker().addObserver(r0);
        emitter.mo13821oOoOoOoO(oOoOoOoO.m1522O00ooO00oo(new InterfaceC1097oOooOoOooO() { // from class: androidx.room.rxjava3.oOooOęoOooOၑę
            @Override // p079OOOoOOOo.InterfaceC1097oOooOoOooO
            public final void run() {
                RxRoom.createObservable$lambda$3$lambda$2(roomDatabase, r0);
            }
        }));
        emitter.onNext(NOTHING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createObservable$lambda$3$lambda$2(RoomDatabase roomDatabase, RxRoom$createObservable$1$observer$1 rxRoom$createObservable$1$observer$1) {
        roomDatabase.getInvalidationTracker().removeObserver(rxRoom$createObservable$1$observer$1);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> Oo00oOo00o createSingle(@NotNull RoomDatabase db, boolean z, boolean z2, @NotNull Function1<? super SQLiteConnection, ? extends T> block) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(block, "block");
        return RxSingleKt.rxSingle(db.getQueryContext().minusKey(Job.INSTANCE), new C23461(db, z, z2, block, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createSingle$lambda$4(Callable callable, Oo0OOOo0OO emitter) throws Exception {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            Object objCall = callable.call();
            if (objCall == null) {
                throw new EmptyResultSetException("Query returned empty result set.");
            }
            emitter.onSuccess(objCall);
        } catch (EmptyResultSetException e) {
            emitter.mo13827oOooOoOooO(e);
        }
    }

    private static final Executor getExecutor(RoomDatabase roomDatabase, boolean z) {
        return z ? roomDatabase.getTransactionExecutor() : roomDatabase.getQueryExecutor();
    }

    @NotNull
    public static final O0OOoO0OOo createFlowable(@NotNull final RoomDatabase database, @NotNull final String... tableNames) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        O0OOoO0OOo o0OOoO0OOoM13778oOoOoOoO = O0OOoO0OOo.m13778oOoOoOoO(new InterfaceC5880O0OooO0Ooo() { // from class: androidx.room.rxjava3.oOOooşoOOooವş
            @Override // io.reactivex.rxjava3.core.InterfaceC5880O0OooO0Ooo
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final void mo5654oOooOoOooO(O0Oo0O0Oo0 o0Oo0O0Oo0) {
                RxRoom.createFlowable$lambda$1(database, tableNames, o0Oo0O0Oo0);
            }
        }, EnumC5893oOooOoOooO.LATEST);
        Intrinsics.checkNotNullExpressionValue(o0OOoO0OOoM13778oOoOoOoO, "create(...)");
        return o0OOoO0OOoM13778oOoOoOoO;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> Oo00oOo00o createSingle(@NotNull final Callable<? extends T> callable) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Oo00oOo00o oo00oOo00oM13824oOooooOooo = Oo00oOo00o.m13824oOooooOooo(new Oo0o0Oo0o0() { // from class: androidx.room.rxjava3.oOoOŞoOoO๓Ş
            @Override // io.reactivex.rxjava3.core.Oo0o0Oo0o0
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final void mo5655oOooOoOooO(Oo0OOOo0OO oo0OOOo0OO) throws Exception {
                RxRoom.createSingle$lambda$4(callable, oo0OOOo0OO);
            }
        });
        Intrinsics.checkNotNullExpressionValue(oo00oOo00oM13824oOooooOooo, "create(...)");
        return oo00oOo00oM13824oOooooOooo;
    }

    @NotNull
    public static final AbstractC5886O0oo0O0oo0 createObservable(@NotNull final RoomDatabase database, @NotNull final String... tableNames) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        AbstractC5886O0oo0O0oo0 abstractC5886O0oo0O0oo0M13808oOoOoOoO = AbstractC5886O0oo0O0oo0.m13808oOoOoOoO(new InterfaceC5887O0oooO0ooo() { // from class: androidx.room.rxjava3.oOoooĚoOoooюĚ
            @Override // io.reactivex.rxjava3.core.InterfaceC5887O0oooO0ooo
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final void mo5656oOooOoOooO(O0ooO0oo o0ooO0oo) {
                RxRoom.createObservable$lambda$3(database, tableNames, o0ooO0oo);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC5886O0oo0O0oo0M13808oOoOoOoO, "create(...)");
        return abstractC5886O0oo0O0oo0M13808oOoOoOoO;
    }

    @Deprecated(message = "No longer used by generated code.")
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> O0OOoO0OOo createFlowable(@NotNull RoomDatabase database, boolean z, @NotNull String[] tableNames, @NotNull Callable<? extends T> callable) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(callable, "callable");
        AbstractC5888OOoOOOoO abstractC5888OOoOOOoOM1620oOooooOooo = oOooOoOooO.m1620oOooooOooo(getExecutor(database, z));
        Intrinsics.checkNotNullExpressionValue(abstractC5888OOoOOOoOM1620oOooooOooo, "from(...)");
        final AbstractC5881O0o0OO0o0O abstractC5881O0o0OO0o0OM13799oOoOoOoO = AbstractC5881O0o0OO0o0O.m13799oOoOoOoO(callable);
        Intrinsics.checkNotNullExpressionValue(abstractC5881O0o0OO0o0OM13799oOoOoOoO, "fromCallable(...)");
        O0OOoO0OOo o0OOoO0OOoM13781O0O0oO0O0o = createFlowable(database, (String[]) Arrays.copyOf(tableNames, tableNames.length)).m13794Oo00oOo00o(abstractC5888OOoOOOoOM1620oOooooOooo).m13796Oo0OoOo0Oo(abstractC5888OOoOOOoOM1620oOooooOooo).m13784O0o0oO0o0o(abstractC5888OOoOOOoOM1620oOooooOooo).m13781O0O0oO0O0o(new O000oO000o() { // from class: androidx.room.rxjava3.RxRoom.createFlowable.2
            @Override // p079OOOoOOOo.O000oO000o
            public final InterfaceC5885O0oOoO0oOo apply(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return abstractC5881O0o0OO0o0OM13799oOoOoOoO;
            }
        });
        Intrinsics.checkNotNullExpressionValue(o0OOoO0OOoM13781O0O0oO0O0o, "flatMapMaybe(...)");
        return o0OOoO0OOoM13781O0O0oO0O0o;
    }

    @Deprecated(message = "No longer used by generated code.")
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final <T> AbstractC5886O0oo0O0oo0 createObservable(@NotNull RoomDatabase database, boolean z, @NotNull String[] tableNames, @NotNull Callable<? extends T> callable) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(callable, "callable");
        AbstractC5888OOoOOOoO abstractC5888OOoOOOoOM1620oOooooOooo = oOooOoOooO.m1620oOooooOooo(getExecutor(database, z));
        Intrinsics.checkNotNullExpressionValue(abstractC5888OOoOOOoOM1620oOooooOooo, "from(...)");
        final AbstractC5881O0o0OO0o0O abstractC5881O0o0OO0o0OM13799oOoOoOoO = AbstractC5881O0o0OO0o0O.m13799oOoOoOoO(callable);
        Intrinsics.checkNotNullExpressionValue(abstractC5881O0o0OO0o0OM13799oOoOoOoO, "fromCallable(...)");
        AbstractC5886O0oo0O0oo0 abstractC5886O0oo0O0oo0M13819oOOoooOOoo = createObservable(database, (String[]) Arrays.copyOf(tableNames, tableNames.length)).m13816O0o0oO0o0o(abstractC5888OOoOOOoOM1620oOooooOooo).m13818O0oOOO0oOO(abstractC5888OOoOOOoOM1620oOooooOooo).m13811O0OOoO0OOo(abstractC5888OOoOOOoOM1620oOooooOooo).m13819oOOoooOOoo(new O000oO000o() { // from class: androidx.room.rxjava3.RxRoom.createObservable.2
            @Override // p079OOOoOOOo.O000oO000o
            public final InterfaceC5885O0oOoO0oOo apply(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return abstractC5881O0o0OO0o0OM13799oOoOoOoO;
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC5886O0oo0O0oo0M13819oOOoooOOoo, "flatMapMaybe(...)");
        return abstractC5886O0oo0O0oo0M13819oOOoooOOoo;
    }
}
