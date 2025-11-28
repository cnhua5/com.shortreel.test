package kotlinx.coroutines.rx3;

import io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0;
import io.reactivex.rxjava3.core.InterfaceC5885O0oOoO0oOo;
import io.reactivex.rxjava3.core.InterfaceC5890Oo0OoOo0Oo;
import io.reactivex.rxjava3.core.InterfaceC5891Oo0oOOo0oO;
import io.reactivex.rxjava3.core.O00ooO00oo;
import io.reactivex.rxjava3.core.OOOoOOOo;
import io.reactivex.rxjava3.core.OOo0OOo0;
import io.reactivex.rxjava3.core.oOOoooOOoo;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p070OOOOoOOOOo.oOoOoOoO;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0004*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a'\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0004*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0005H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0007\u001a-\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u00052\u0006\u0010\t\u001a\u00028\u0000H\u0087@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\r\u001a%\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a-\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u000e2\u0006\u0010\t\u001a\u00028\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0004*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0010\u001a3\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0010\u001a%\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0010\u001a\u001f\u0010\u001c\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a;\u0010 \u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0004*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b \u0010!\u0082\u0002\u0004\n\u0002\b9¨\u0006\""}, d2 = {"Lio/reactivex/rxjava3/core/O00ooťO00ooӂť;", "", "await", "(Lio/reactivex/rxjava3/core/O00ooťO00ooӂť;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lio/reactivex/rxjava3/core/O0oOoųO0oOoৈų;", "awaitSingleOrNull", "(Lio/reactivex/rxjava3/core/O0oOoųO0oOoৈų;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitSingle", "default", "awaitOrDefault", "(Lio/reactivex/rxjava3/core/O0oOoųO0oOoৈų;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/reactivex/rxjava3/core/Oo0oOƆOo0oOࡂƆ;", "(Lio/reactivex/rxjava3/core/Oo0oOƆOo0oOࡂƆ;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/reactivex/rxjava3/core/OOOoźOOOoօź;", "awaitFirst", "(Lio/reactivex/rxjava3/core/OOOoźOOOoօź;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitFirstOrDefault", "(Lio/reactivex/rxjava3/core/OOOoźOOOoօź;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitFirstOrNull", "Lkotlin/Function0;", "defaultValue", "awaitFirstOrElse", "(Lio/reactivex/rxjava3/core/OOOoźOOOoօź;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitLast", "Lkotlinx/coroutines/CancellableContinuation;", "LOOOOoΊOOOOoඋΊ/oOoOŞoOoO๓Ş;", "d", "disposeOnCancellation", "(Lkotlinx/coroutines/CancellableContinuation;LOOOOoΊOOOOoඋΊ/oOoOŞoOoO๓Ş;)V", "Lkotlinx/coroutines/rx3/Mode;", "mode", "awaitOne", "(Lio/reactivex/rxjava3/core/OOOoźOOOoօź;Lkotlinx/coroutines/rx3/Mode;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-rx3"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRxAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxAwait.kt\nkotlinx/coroutines/rx3/RxAwaitKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,274:1\n426#2,11:275\n426#2,11:286\n426#2,11:297\n426#2,11:308\n*S KotlinDebug\n*F\n+ 1 RxAwait.kt\nkotlinx/coroutines/rx3/RxAwaitKt\n*L\n21#1:275,11\n40#1:286,11\n117#1:297,11\n219#1:308,11\n*E\n"})
/* loaded from: classes8.dex */
public final class RxAwaitKt {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.rx3.RxAwaitKt", f = "RxAwait.kt", i = {0}, l = {174}, m = "awaitFirstOrElse", n = {"defaultValue"}, s = {"L$0"})
    /* renamed from: kotlinx.coroutines.rx3.RxAwaitKt$awaitFirstOrElse$1, reason: invalid class name */
    public static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RxAwaitKt.awaitFirstOrElse(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.rx3.RxAwaitKt", f = "RxAwait.kt", i = {0}, l = {105}, m = "awaitOrDefault", n = {"default"}, s = {"L$0"})
    /* renamed from: kotlinx.coroutines.rx3.RxAwaitKt$awaitOrDefault$1, reason: invalid class name and case insensitive filesystem */
    public static final class C61091<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C61091(Continuation<? super C61091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RxAwaitKt.awaitOrDefault(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.rx3.RxAwaitKt", f = "RxAwait.kt", i = {}, l = {59}, m = "awaitSingle", n = {}, s = {})
    /* renamed from: kotlinx.coroutines.rx3.RxAwaitKt$awaitSingle$1, reason: invalid class name and case insensitive filesystem */
    public static final class C61101<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C61101(Continuation<? super C61101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RxAwaitKt.awaitSingle((InterfaceC5885O0oOoO0oOo) null, this);
        }
    }

    @Nullable
    public static final <T> Object awaitFirst(@NotNull OOOoOOOo oOOoOOOo, @NotNull Continuation<? super T> continuation) {
        Object objAwaitOne$default = awaitOne$default(oOOoOOOo, Mode.FIRST, null, continuation, 2, null);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objAwaitOne$default;
    }

    @Nullable
    public static final <T> Object awaitFirstOrDefault(@NotNull OOOoOOOo oOOoOOOo, T t, @NotNull Continuation<? super T> continuation) {
        Object objAwaitOne = awaitOne(oOOoOOOo, Mode.FIRST_OR_DEFAULT, t, continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objAwaitOne;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object awaitFirstOrElse(@org.jetbrains.annotations.NotNull io.reactivex.rxjava3.core.OOOoOOOo r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<? extends T> r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r9) {
        /*
            boolean r0 = r9 instanceof kotlinx.coroutines.rx3.RxAwaitKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r9
            kotlinx.coroutines.rx3.RxAwaitKt$awaitFirstOrElse$1 r0 = (kotlinx.coroutines.rx3.RxAwaitKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            kotlinx.coroutines.rx3.RxAwaitKt$awaitFirstOrElse$1 r0 = new kotlinx.coroutines.rx3.RxAwaitKt$awaitFirstOrElse$1
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L30
            java.lang.Object r7 = r4.L$0
            r8 = r7
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4d
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r2
            kotlinx.coroutines.rx3.Mode r2 = kotlinx.coroutines.rx3.Mode.FIRST_OR_DEFAULT
            r4.L$0 = r8
            r4.label = r9
            r3 = 0
            r5 = 2
            r6 = 0
            r1 = r7
            java.lang.Object r9 = awaitOne$default(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L4d
            return r0
        L4d:
            if (r9 != 0) goto L54
            java.lang.Object r7 = r8.invoke()
            return r7
        L54:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx3.RxAwaitKt.awaitFirstOrElse(io.reactivex.rxjava3.core.OOOoźOOOoօź, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public static final <T> Object awaitFirstOrNull(@NotNull OOOoOOOo oOOoOOOo, @NotNull Continuation<? super T> continuation) {
        return awaitOne$default(oOOoOOOo, Mode.FIRST_OR_DEFAULT, null, continuation, 2, null);
    }

    @Nullable
    public static final <T> Object awaitLast(@NotNull OOOoOOOo oOOoOOOo, @NotNull Continuation<? super T> continuation) {
        Object objAwaitOne$default = awaitOne$default(oOOoOOOo, Mode.LAST, null, continuation, 2, null);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objAwaitOne$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object awaitOne(OOOoOOOo oOOoOOOo, final Mode mode, final T t, Continuation<? super T> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        oOOoOOOo.mo13820oOooOoOooO(new OOo0OOo0() { // from class: kotlinx.coroutines.rx3.RxAwaitKt$awaitOne$2$1
            private boolean seenValue;
            private oOoOoOoO subscription;
            private T value;

            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Mode.values().length];
                    try {
                        iArr[Mode.FIRST.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Mode.FIRST_OR_DEFAULT.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Mode.LAST.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[Mode.SINGLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // io.reactivex.rxjava3.core.OOo0OOo0
            public void onComplete() {
                if (this.seenValue) {
                    if (cancellableContinuationImpl.isActive()) {
                        Continuation continuation2 = cancellableContinuationImpl;
                        Result.Companion companion = Result.INSTANCE;
                        continuation2.resumeWith(Result.m14000constructorimpl(this.value));
                        return;
                    }
                    return;
                }
                if (mode == Mode.FIRST_OR_DEFAULT) {
                    Continuation continuation3 = cancellableContinuationImpl;
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation3.resumeWith(Result.m14000constructorimpl(t));
                } else if (cancellableContinuationImpl.isActive()) {
                    Continuation continuation4 = cancellableContinuationImpl;
                    Result.Companion companion3 = Result.INSTANCE;
                    continuation4.resumeWith(Result.m14000constructorimpl(ResultKt.createFailure(new NoSuchElementException("No value received via onNext for " + mode))));
                }
            }

            @Override // io.reactivex.rxjava3.core.OOo0OOo0
            public void onError(Throwable e) {
                Continuation continuation2 = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m14000constructorimpl(ResultKt.createFailure(e)));
            }

            @Override // io.reactivex.rxjava3.core.OOo0OOo0
            public void onNext(T t2) {
                int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
                oOoOoOoO oooooooo = null;
                if (i == 1 || i == 2) {
                    if (this.seenValue) {
                        return;
                    }
                    this.seenValue = true;
                    cancellableContinuationImpl.resumeWith(Result.m14000constructorimpl(t2));
                    oOoOoOoO oooooooo2 = this.subscription;
                    if (oooooooo2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subscription");
                    } else {
                        oooooooo = oooooooo2;
                    }
                    oooooooo.dispose();
                    return;
                }
                if (i != 3 && i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (mode != Mode.SINGLE || !this.seenValue) {
                    this.value = t2;
                    this.seenValue = true;
                    return;
                }
                if (cancellableContinuationImpl.isActive()) {
                    Continuation continuation2 = cancellableContinuationImpl;
                    Result.Companion companion = Result.INSTANCE;
                    continuation2.resumeWith(Result.m14000constructorimpl(ResultKt.createFailure(new IllegalArgumentException("More than one onNext value for " + mode))));
                }
                oOoOoOoO oooooooo3 = this.subscription;
                if (oooooooo3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subscription");
                } else {
                    oooooooo = oooooooo3;
                }
                oooooooo.dispose();
            }

            @Override // io.reactivex.rxjava3.core.OOo0OOo0
            public void onSubscribe(final oOoOoOoO sub) {
                this.subscription = sub;
                cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.rx3.RxAwaitKt$awaitOne$2$1$onSubscribe$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable th) {
                        sub.dispose();
                    }
                });
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static /* synthetic */ Object awaitOne$default(OOOoOOOo oOOoOOOo, Mode mode, Object obj, Continuation continuation, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        return awaitOne(oOOoOOOo, mode, obj, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Deprecated in favor of awaitSingleOrNull()", replaceWith = @kotlin.ReplaceWith(expression = "this.awaitSingleOrNull() ?: default", imports = {}))
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object awaitOrDefault(io.reactivex.rxjava3.core.InterfaceC5885O0oOoO0oOo r4, java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.rx3.RxAwaitKt.C61091
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.rx3.RxAwaitKt$awaitOrDefault$1 r0 = (kotlinx.coroutines.rx3.RxAwaitKt.C61091) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.rx3.RxAwaitKt$awaitOrDefault$1 r0 = new kotlinx.coroutines.rx3.RxAwaitKt$awaitOrDefault$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = awaitSingleOrNull(r4, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            if (r6 != 0) goto L44
            return r5
        L44:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx3.RxAwaitKt.awaitOrDefault(io.reactivex.rxjava3.core.O0oOoųO0oOoৈų, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object awaitSingle(@org.jetbrains.annotations.NotNull io.reactivex.rxjava3.core.InterfaceC5885O0oOoO0oOo r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r5) {
        /*
            boolean r0 = r5 instanceof kotlinx.coroutines.rx3.RxAwaitKt.C61101
            if (r0 == 0) goto L13
            r0 = r5
            kotlinx.coroutines.rx3.RxAwaitKt$awaitSingle$1 r0 = (kotlinx.coroutines.rx3.RxAwaitKt.C61101) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.rx3.RxAwaitKt$awaitSingle$1 r0 = new kotlinx.coroutines.rx3.RxAwaitKt$awaitSingle$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3d
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            java.lang.Object r5 = awaitSingleOrNull(r4, r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            if (r5 == 0) goto L40
            return r5
        L40:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx3.RxAwaitKt.awaitSingle(io.reactivex.rxjava3.core.O0oOoųO0oOoৈų, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public static final <T> Object awaitSingleOrNull(@NotNull InterfaceC5885O0oOoO0oOo interfaceC5885O0oOoO0oOo, @NotNull Continuation<? super T> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        interfaceC5885O0oOoO0oOo.mo13802oOooOoOooO(new InterfaceC5883O0oO0O0oO0() { // from class: kotlinx.coroutines.rx3.RxAwaitKt$awaitSingleOrNull$2$1
            @Override // io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0
            public void onComplete() {
                cancellableContinuationImpl.resumeWith(Result.m14000constructorimpl(null));
            }

            @Override // io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0
            public void onError(Throwable error) {
                Continuation continuation2 = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m14000constructorimpl(ResultKt.createFailure(error)));
            }

            @Override // io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0
            public void onSubscribe(oOoOoOoO d) {
                RxAwaitKt.disposeOnCancellation(cancellableContinuationImpl, d);
            }

            @Override // io.reactivex.rxjava3.core.InterfaceC5883O0oO0O0oO0
            public void onSuccess(T t) {
                cancellableContinuationImpl.resumeWith(Result.m14000constructorimpl(t));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final void disposeOnCancellation(@NotNull CancellableContinuation<?> cancellableContinuation, @NotNull final oOoOoOoO oooooooo) {
        cancellableContinuation.invokeOnCancellation(new Function1() { // from class: kotlinx.coroutines.rx3.O000oŠO000o͗Š
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RxAwaitKt.disposeOnCancellation$lambda$3(oooooooo, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit disposeOnCancellation$lambda$3(oOoOoOoO oooooooo, Throwable th) {
        oooooooo.dispose();
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Object await(@NotNull O00ooO00oo o00ooO00oo, @NotNull Continuation<? super Unit> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        o00ooO00oo.mo13773oOooOoOooO(new oOOoooOOoo() { // from class: kotlinx.coroutines.rx3.RxAwaitKt$await$2$1
            @Override // io.reactivex.rxjava3.core.oOOoooOOoo
            public void onComplete() {
                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m14000constructorimpl(Unit.INSTANCE));
            }

            @Override // io.reactivex.rxjava3.core.oOOoooOOoo
            public void onError(Throwable e) {
                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m14000constructorimpl(ResultKt.createFailure(e)));
            }

            @Override // io.reactivex.rxjava3.core.oOOoooOOoo
            public void onSubscribe(oOoOoOoO d) {
                RxAwaitKt.disposeOnCancellation(cancellableContinuationImpl, d);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    @Nullable
    public static final <T> Object awaitSingle(@NotNull OOOoOOOo oOOoOOOo, @NotNull Continuation<? super T> continuation) {
        Object objAwaitOne$default = awaitOne$default(oOOoOOOo, Mode.SINGLE, null, continuation, 2, null);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objAwaitOne$default;
    }

    @Nullable
    public static final <T> Object await(@NotNull InterfaceC5891Oo0oOOo0oO interfaceC5891Oo0oOOo0oO, @NotNull Continuation<? super T> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        interfaceC5891Oo0oOOo0oO.mo13826oOooOoOooO(new InterfaceC5890Oo0OoOo0Oo() { // from class: kotlinx.coroutines.rx3.RxAwaitKt$await$5$1
            @Override // io.reactivex.rxjava3.core.InterfaceC5890Oo0OoOo0Oo
            public void onError(Throwable error) {
                Continuation continuation2 = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m14000constructorimpl(ResultKt.createFailure(error)));
            }

            @Override // io.reactivex.rxjava3.core.InterfaceC5890Oo0OoOo0Oo
            public void onSubscribe(oOoOoOoO d) {
                RxAwaitKt.disposeOnCancellation(cancellableContinuationImpl, d);
            }

            @Override // io.reactivex.rxjava3.core.InterfaceC5890Oo0OoOo0Oo
            public void onSuccess(T t) {
                cancellableContinuationImpl.resumeWith(Result.m14000constructorimpl(t));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
