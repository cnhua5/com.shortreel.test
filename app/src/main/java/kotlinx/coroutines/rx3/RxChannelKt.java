package kotlinx.coroutines.rx3;

import io.reactivex.rxjava3.core.InterfaceC5885O0oOoO0oOo;
import io.reactivex.rxjava3.core.OOOoOOOo;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a*\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0001H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a*\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0005H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0006\u001a9\u0010\n\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u00012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0086Hø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\n\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0086Hø\u0001\u0000¢\u0006\u0004\b\n\u0010\f\u0082\u0002\u0004\n\u0002\b9¨\u0006\r"}, d2 = {"T", "Lio/reactivex/rxjava3/core/O0oOoųO0oOoৈų;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "openSubscription", "(Lio/reactivex/rxjava3/core/O0oOoųO0oOoৈų;)Lkotlinx/coroutines/channels/ReceiveChannel;", "Lio/reactivex/rxjava3/core/OOOoźOOOoօź;", "(Lio/reactivex/rxjava3/core/OOOoźOOOoօź;)Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlin/Function1;", "", "action", "collect", "(Lio/reactivex/rxjava3/core/O0oOoųO0oOoৈų;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lio/reactivex/rxjava3/core/OOOoźOOOoօź;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-rx3"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRxChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxChannel.kt\nkotlinx/coroutines/rx3/RxChannelKt\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,87:1\n160#2:88\n94#2,3:89\n161#2,2:92\n101#2:94\n97#2,3:95\n94#2,3:98\n161#2,2:101\n101#2:103\n97#2,3:104\n160#2:107\n94#2,3:108\n161#2,2:111\n101#2:113\n97#2,3:114\n160#2:117\n94#2,3:118\n161#2,2:121\n101#2:123\n97#2,3:124\n*S KotlinDebug\n*F\n+ 1 RxChannel.kt\nkotlinx/coroutines/rx3/RxChannelKt\n*L\n44#1:88\n44#1:89,3\n44#1:92,2\n44#1:94\n44#1:95,3\n44#1:98,3\n44#1:101,2\n44#1:103\n44#1:104,3\n52#1:107\n52#1:108,3\n52#1:111,2\n52#1:113\n52#1:114,3\n52#1:117\n52#1:118,3\n52#1:121,2\n52#1:123\n52#1:124,3\n*E\n"})
/* loaded from: classes8.dex */
public final class RxChannelKt {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @DebugMetadata(c = "kotlinx.coroutines.rx3.RxChannelKt", f = "RxChannel.kt", i = {0, 0}, l = {92}, m = "collect", n = {"action", "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    /* renamed from: kotlinx.coroutines.rx3.RxChannelKt$collect$1, reason: invalid class name */
    public static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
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
            return RxChannelKt.collect((InterfaceC5885O0oOoO0oOo) null, (Function1) null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @DebugMetadata(c = "kotlinx.coroutines.rx3.RxChannelKt", f = "RxChannel.kt", i = {0, 0}, l = {92}, m = "collect", n = {"action", "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    /* renamed from: kotlinx.coroutines.rx3.RxChannelKt$collect$2, reason: invalid class name */
    public static final class AnonymousClass2<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RxChannelKt.collect((OOOoOOOo) null, (Function1) null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:26:0x0064, B:28:0x006c, B:31:0x0079), top: B:44:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079 A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #1 {all -> 0x0076, blocks: (B:26:0x0064, B:28:0x006c, B:31:0x0079), top: B:44:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0060 -> B:14:0x0037). Please report as a decompilation issue!!! */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object collect(@org.jetbrains.annotations.NotNull io.reactivex.rxjava3.core.InterfaceC5885O0oOoO0oOo r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.rx3.RxChannelKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.rx3.RxChannelKt$collect$1 r0 = (kotlinx.coroutines.rx3.RxChannelKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.rx3.RxChannelKt$collect$1 r0 = new kotlinx.coroutines.rx3.RxChannelKt$collect$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r5 = r0.L$2
            kotlinx.coroutines.channels.ChannelIterator r5 = (kotlinx.coroutines.channels.ChannelIterator) r5
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6
            java.lang.Object r2 = r0.L$0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L39
            r4 = r0
            r0 = r6
            r6 = r2
        L37:
            r2 = r4
            goto L64
        L39:
            r5 = move-exception
            goto L8f
        L3b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L43:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.channels.ReceiveChannel r5 = openSubscription(r5)
            kotlinx.coroutines.channels.ChannelIterator r7 = r5.iterator()     // Catch: java.lang.Throwable -> L8b
            r4 = r7
            r7 = r5
            r5 = r4
        L51:
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L88
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L88
            r0.L$2 = r5     // Catch: java.lang.Throwable -> L88
            r0.label = r3     // Catch: java.lang.Throwable -> L88
            java.lang.Object r2 = r5.hasNext(r0)     // Catch: java.lang.Throwable -> L88
            if (r2 != r1) goto L60
            return r1
        L60:
            r4 = r0
            r0 = r7
            r7 = r2
            goto L37
        L64:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L76
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L76
            if (r7 == 0) goto L79
            java.lang.Object r7 = r5.next()     // Catch: java.lang.Throwable -> L76
            r6.invoke(r7)     // Catch: java.lang.Throwable -> L76
            r7 = r0
            r0 = r2
            goto L51
        L76:
            r5 = move-exception
            r6 = r0
            goto L8f
        L79:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L76
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            r5 = 0
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r0, r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L88:
            r5 = move-exception
            r6 = r7
            goto L8f
        L8b:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L8f:
            throw r5     // Catch: java.lang.Throwable -> L90
        L90:
            r7 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx3.RxChannelKt.collect(io.reactivex.rxjava3.core.O0oOoųO0oOoৈų, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final <T> Object collect$$forInline(InterfaceC5885O0oOoO0oOo interfaceC5885O0oOoO0oOo, Function1<? super T, Unit> function1, Continuation<? super Unit> continuation) {
        ReceiveChannel receiveChannelOpenSubscription = openSubscription(interfaceC5885O0oOoO0oOo);
        try {
            ChannelIterator it = receiveChannelOpenSubscription.iterator();
            while (true) {
                InlineMarker.mark(3);
                InlineMarker.mark(0);
                Object objHasNext = it.hasNext(null);
                InlineMarker.mark(1);
                if (!((Boolean) objHasNext).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannelOpenSubscription, null);
                    InlineMarker.finallyEnd(1);
                    return Unit.INSTANCE;
                }
                function1.invoke((Object) it.next());
            }
        } finally {
        }
    }

    @PublishedApi
    @NotNull
    public static final <T> ReceiveChannel<T> openSubscription(@NotNull InterfaceC5885O0oOoO0oOo interfaceC5885O0oOoO0oOo) {
        SubscriptionChannel subscriptionChannel = new SubscriptionChannel();
        interfaceC5885O0oOoO0oOo.mo13802oOooOoOooO(subscriptionChannel);
        return subscriptionChannel;
    }

    @PublishedApi
    @NotNull
    public static final <T> ReceiveChannel<T> openSubscription(@NotNull OOOoOOOo oOOoOOOo) {
        SubscriptionChannel subscriptionChannel = new SubscriptionChannel();
        oOOoOOOo.mo13820oOooOoOooO(subscriptionChannel);
        return subscriptionChannel;
    }

    private static final <T> Object collect$$forInline(OOOoOOOo oOOoOOOo, Function1<? super T, Unit> function1, Continuation<? super Unit> continuation) {
        ReceiveChannel receiveChannelOpenSubscription = openSubscription(oOOoOOOo);
        try {
            ChannelIterator it = receiveChannelOpenSubscription.iterator();
            while (true) {
                InlineMarker.mark(3);
                InlineMarker.mark(0);
                Object objHasNext = it.hasNext(null);
                InlineMarker.mark(1);
                if (!((Boolean) objHasNext).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannelOpenSubscription, null);
                    InlineMarker.finallyEnd(1);
                    return Unit.INSTANCE;
                }
                function1.invoke((Object) it.next());
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:26:0x0064, B:28:0x006c, B:31:0x0079), top: B:44:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079 A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #1 {all -> 0x0076, blocks: (B:26:0x0064, B:28:0x006c, B:31:0x0079), top: B:44:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0060 -> B:14:0x0037). Please report as a decompilation issue!!! */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object collect(@org.jetbrains.annotations.NotNull io.reactivex.rxjava3.core.OOOoOOOo r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.rx3.RxChannelKt.AnonymousClass2
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.rx3.RxChannelKt$collect$2 r0 = (kotlinx.coroutines.rx3.RxChannelKt.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.rx3.RxChannelKt$collect$2 r0 = new kotlinx.coroutines.rx3.RxChannelKt$collect$2
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r5 = r0.L$2
            kotlinx.coroutines.channels.ChannelIterator r5 = (kotlinx.coroutines.channels.ChannelIterator) r5
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.channels.ReceiveChannel r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6
            java.lang.Object r2 = r0.L$0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L39
            r4 = r0
            r0 = r6
            r6 = r2
        L37:
            r2 = r4
            goto L64
        L39:
            r5 = move-exception
            goto L8f
        L3b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L43:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.channels.ReceiveChannel r5 = openSubscription(r5)
            kotlinx.coroutines.channels.ChannelIterator r7 = r5.iterator()     // Catch: java.lang.Throwable -> L8b
            r4 = r7
            r7 = r5
            r5 = r4
        L51:
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L88
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L88
            r0.L$2 = r5     // Catch: java.lang.Throwable -> L88
            r0.label = r3     // Catch: java.lang.Throwable -> L88
            java.lang.Object r2 = r5.hasNext(r0)     // Catch: java.lang.Throwable -> L88
            if (r2 != r1) goto L60
            return r1
        L60:
            r4 = r0
            r0 = r7
            r7 = r2
            goto L37
        L64:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L76
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L76
            if (r7 == 0) goto L79
            java.lang.Object r7 = r5.next()     // Catch: java.lang.Throwable -> L76
            r6.invoke(r7)     // Catch: java.lang.Throwable -> L76
            r7 = r0
            r0 = r2
            goto L51
        L76:
            r5 = move-exception
            r6 = r0
            goto L8f
        L79:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L76
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            r5 = 0
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r0, r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L88:
            r5 = move-exception
            r6 = r7
            goto L8f
        L8b:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L8f:
            throw r5     // Catch: java.lang.Throwable -> L90
        L90:
            r7 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r6, r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx3.RxChannelKt.collect(io.reactivex.rxjava3.core.OOOoźOOOoօź, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
