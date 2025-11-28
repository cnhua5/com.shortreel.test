package com.facebook.fresco.animation.bitmap.preparation.ondemandanimation;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.facebook.fresco.animation.bitmap.BitmapFrameRenderer;
import com.facebook.fresco.animation.bitmap.preparation.loadframe.AnimationLoaderExecutor;
import com.facebook.fresco.animation.bitmap.preparation.loadframe.FpsCompressorInfo;
import com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.BufferFrameLoader;
import com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameResult;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\u0018\u0000 P2\u00020\u0001:\u0002\u0017PB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J1\u0010#\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010!\u001a\u00020\nH\u0003¢\u0006\u0004\b#\u0010$J5\u0010(\u001a\u00020\u00152\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\b-\u0010.J'\u00100\u001a\b\u0012\u0004\u0012\u00020&0%*\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010/\u001a\u00020&H\u0002¢\u0006\u0004\b0\u00101J\u0013\u00102\u001a\u00020\n*\u00020\bH\u0002¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00106R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010;R\u0014\u0010<\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010;R \u0010A\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020>0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010;R\u0016\u0010D\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010CR\u0014\u0010G\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010FR\u0016\u0010H\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010;R\"\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010JR\u001c\u0010O\u001a\b\u0012\u0004\u0012\u00020\n0L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/BufferFrameLoader;", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameLoader;", "LoOOO0ǟoOOO0ࠡǟ/oOooOęoOooOၑę;", "platformBitmapFactory", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;", "bitmapFrameRenderer", "Lcom/facebook/fresco/animation/bitmap/preparation/loadframe/FpsCompressorInfo;", "fpsCompressor", "LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;", "animationInformation", "", "bufferLengthMilliseconds", "<init>", "(LoOOO0ǟoOOO0ࠡǟ/oOooOęoOooOၑę;Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;Lcom/facebook/fresco/animation/bitmap/preparation/loadframe/FpsCompressorInfo;LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;I)V", "frameNumber", "width", "height", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult;", "oOoOŞoOoO๓Ş", "(III)Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult;", "Lkotlin/Function0;", "", "onAnimationLoaded", "oOooOęoOooOၑę", "(IILkotlin/jvm/functions/Function0;)V", "fps", "oOoooĚoOoooюĚ", "(I)V", "targetFrame", "O0Oo0ũO0Oo0ಒũ", "(I)Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult;", "O0o0OŮO0o0OࢎŮ", "(II)V", MetricsSQLiteCacheKt.METRICS_COUNT, "", "O00ooťO00ooӂť", "(IIII)Z", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Landroid/graphics/Bitmap;", "targetBitmap", "O0oO0űO0oO0ƙű", "(Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;III)V", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/AnimationBitmapFrame;", "O0OOoŨO0OOoચŨ", "(I)Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/AnimationBitmapFrame;", "O000oŠO000o͗Š", "(Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;)V", "src", "O0oOOŲO0oOOࢲŲ", "(Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;Landroid/graphics/Bitmap;)Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "O0OooūO0Oooېū", "(LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;)I", "LoOOO0ǟoOOO0ࠡǟ/oOooOęoOooOၑę;", "Lcom/facebook/fresco/animation/bitmap/BitmapFrameRenderer;", "Lcom/facebook/fresco/animation/bitmap/preparation/loadframe/FpsCompressorInfo;", "oOOooşoOOooವş", "LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;", "O0o00ŬO0o00̹Ŭ", "()LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;", "I", "bufferSize", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/BufferFrameLoader$oOooOęoOooOၑę;", "O0O0oŦO0O0oࢼŦ", "Ljava/util/concurrent/ConcurrentHashMap;", "bufferFramesHash", "thresholdFrame", "Z", "isFetching", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/CircularList;", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/CircularList;", "frameSequence", "lastRenderedFrameNumber", "", "Ljava/util/Map;", "compressionFrameMap", "", "O0o0oůO0o0oͻů", "Ljava/util/Set;", "renderableFrameIndexes", "Companion", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBufferFrameLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferFrameLoader.kt\ncom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/BufferFrameLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,252:1\n1#2:253\n1863#3,2:254\n774#3:256\n865#3,2:257\n1863#3,2:259\n1863#3,2:261\n1863#3,2:263\n*S KotlinDebug\n*F\n+ 1 BufferFrameLoader.kt\ncom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/BufferFrameLoader\n*L\n109#1:254,2\n137#1:256\n137#1:257,2\n144#1:259,2\n198#1:261,2\n204#1:263,2\n*E\n"})
/* loaded from: classes4.dex */
public final class BufferFrameLoader implements FrameLoader {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final int bufferLengthMilliseconds;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public final int bufferSize;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public final ConcurrentHashMap bufferFramesHash;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public volatile int thresholdFrame;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public volatile boolean isFetching;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public final CircularList frameSequence;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from kotlin metadata */
    public int lastRenderedFrameNumber;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from kotlin metadata */
    public Map compressionFrameMap;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and from kotlin metadata */
    public Set renderableFrameIndexes;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final p247oO0o0oO0o0.oOooOoOooO animationInformation;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final FpsCompressorInfo fpsCompressor;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final p258oOOO0oOOO0.oOooOoOooO platformBitmapFactory;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final BitmapFrameRenderer bitmapFrameRenderer;

    /* renamed from: com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.BufferFrameLoader$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final AbstractC6435oOooOoOooO f8675oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean f8676oOooooOooo;

        public oOooOoOooO(AbstractC6435oOooOoOooO bitmapRef) {
            Intrinsics.checkNotNullParameter(bitmapRef, "bitmapRef");
            this.f8675oOooOoOooO = bitmapRef;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final void m7359oOoOoOoO(boolean z) {
            this.f8676oOooooOooo = z;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final AbstractC6435oOooOoOooO m7360oOooOoOooO() {
            return this.f8675oOooOoOooO;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean m7361oOooooOooo() {
            return !this.f8676oOooooOooo && this.f8675oOooOoOooO.mo17334O0ooO0oo();
        }
    }

    public BufferFrameLoader(p258oOOO0oOOO0.oOooOoOooO platformBitmapFactory, BitmapFrameRenderer bitmapFrameRenderer, FpsCompressorInfo fpsCompressor, p247oO0o0oO0o0.oOooOoOooO animationInformation, int i) {
        Intrinsics.checkNotNullParameter(platformBitmapFactory, "platformBitmapFactory");
        Intrinsics.checkNotNullParameter(bitmapFrameRenderer, "bitmapFrameRenderer");
        Intrinsics.checkNotNullParameter(fpsCompressor, "fpsCompressor");
        Intrinsics.checkNotNullParameter(animationInformation, "animationInformation");
        this.platformBitmapFactory = platformBitmapFactory;
        this.bitmapFrameRenderer = bitmapFrameRenderer;
        this.fpsCompressor = fpsCompressor;
        this.animationInformation = animationInformation;
        this.bufferLengthMilliseconds = i;
        int iCoerceAtLeast = RangesKt.coerceAtLeast((m7351O0OooO0Ooo(getAnimationInformation()) * i) / 1000, 1);
        this.bufferSize = iCoerceAtLeast;
        this.bufferFramesHash = new ConcurrentHashMap();
        this.frameSequence = new CircularList(getAnimationInformation().mo7270oOoOoOoO());
        this.lastRenderedFrameNumber = -1;
        this.compressionFrameMap = MapsKt.emptyMap();
        this.renderableFrameIndexes = SetsKt.emptySet();
        mo7358oOooooOooo(m7351O0OooO0Ooo(getAnimationInformation()));
        this.thresholdFrame = (int) (iCoerceAtLeast * 0.5f);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static /* synthetic */ boolean m7344O0O0oO0O0o(BufferFrameLoader bufferFrameLoader, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        return bufferFrameLoader.m7348O00ooO00oo(i, i2, i3, i4);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final void m7345O0o0oO0o0o(BufferFrameLoader this$0, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        while (true) {
            BufferFrameLoader bufferFrameLoader = this$0;
            int i3 = i;
            int i4 = i2;
            if (m7344O0O0oO0O0o(bufferFrameLoader, RangesKt.coerceAtLeast(this$0.lastRenderedFrameNumber, 0), i3, i4, 0, 8, null)) {
                bufferFrameLoader.isFetching = false;
                return;
            } else {
                this$0 = bufferFrameLoader;
                i = i3;
                i2 = i4;
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m7347O000oO000o(AbstractC6435oOooOoOooO abstractC6435oOooOoOooO) {
        if (abstractC6435oOooOoOooO.mo17334O0ooO0oo()) {
            new Canvas((Bitmap) abstractC6435oOooOoOooO.m17344O0oO0O0oO0()).drawColor(0, PorterDuff.Mode.CLEAR);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final boolean m7348O00ooO00oo(int targetFrame, int width, int height, int count) {
        int iIntValue;
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooOM7360oOooOoOooO;
        List listM7362oOOoooOOoo = this.frameSequence.m7362oOOoooOOoo(targetFrame, this.bufferSize);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM7362oOOoooOOoo) {
            if (this.renderableFrameIndexes.contains(Integer.valueOf(((Number) obj).intValue()))) {
                arrayList.add(obj);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        Set setKeySet = this.bufferFramesHash.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayDeque arrayDeque = new ArrayDeque(SetsKt.minus(setKeySet, (Iterable) set));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            if (this.bufferFramesHash.get(Integer.valueOf(iIntValue2)) == null) {
                int i = this.lastRenderedFrameNumber;
                if (i != -1 && !set.contains(Integer.valueOf(i))) {
                    return false;
                }
                Integer num = (Integer) arrayDeque.pollFirst();
                int iIntValue3 = num != null ? num.intValue() : -1;
                oOooOoOooO oooooooooo = (oOooOoOooO) this.bufferFramesHash.get(Integer.valueOf(iIntValue3));
                AbstractC6435oOooOoOooO abstractC6435oOooOoOooOMo17333O0Oo0O0Oo0 = (oooooooooo == null || (abstractC6435oOooOoOooOM7360oOooOoOooO = oooooooooo.m7360oOooOoOooO()) == null) ? null : abstractC6435oOooOoOooOM7360oOooOoOooO.mo17333O0Oo0O0Oo0();
                if (abstractC6435oOooOoOooOMo17333O0Oo0O0Oo0 == null) {
                    AbstractC6435oOooOoOooO abstractC6435oOooOoOooOM18058oOooOoOooO = this.platformBitmapFactory.m18058oOooOoOooO(width, height);
                    Intrinsics.checkNotNullExpressionValue(abstractC6435oOooOoOooOM18058oOooOoOooO, "createBitmap(...)");
                    oooooooooo = new oOooOoOooO(abstractC6435oOooOoOooOM18058oOooOoOooO);
                    abstractC6435oOooOoOooOMo17333O0Oo0O0Oo0 = oooooooooo.m7360oOooOoOooO().clone();
                }
                oooooooooo.m7359oOoOoOoO(true);
                try {
                    m7354O0oO0O0oO0(abstractC6435oOooOoOooOMo17333O0Oo0O0Oo0, iIntValue2, width, height);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(abstractC6435oOooOoOooOMo17333O0Oo0O0Oo0, null);
                    this.bufferFramesHash.remove(Integer.valueOf(iIntValue3));
                    oooooooooo.m7359oOoOoOoO(false);
                    this.bufferFramesHash.put(Integer.valueOf(iIntValue2), oooooooooo);
                } finally {
                }
            }
        }
        if (arrayList.isEmpty()) {
            iIntValue = (int) (this.bufferSize * 0.5f);
        } else {
            int size = arrayList.size();
            iIntValue = ((Number) arrayList.get(RangesKt.coerceIn((int) (size * 0.5f), 0, size - 1))).intValue();
        }
        this.thresholdFrame = iIntValue;
        return true;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final AnimationBitmapFrame m7349O0OOoO0OOo(int targetFrame) {
        AnimationBitmapFrame animationBitmapFrame;
        Iterator<Integer> it = new IntRange(0, this.frameSequence.getSize()).iterator();
        do {
            animationBitmapFrame = null;
            if (!it.hasNext()) {
                break;
            }
            int iM7364oOooOoOooO = this.frameSequence.m7364oOooOoOooO(targetFrame - ((IntIterator) it).nextInt());
            oOooOoOooO oooooooooo = (oOooOoOooO) this.bufferFramesHash.get(Integer.valueOf(iM7364oOooOoOooO));
            if (oooooooooo != null) {
                if (!oooooooooo.m7361oOooooOooo()) {
                    oooooooooo = null;
                }
                if (oooooooooo != null) {
                    animationBitmapFrame = new AnimationBitmapFrame(iM7364oOooOoOooO, oooooooooo.m7360oOooOoOooO());
                }
            }
        } while (animationBitmapFrame == null);
        return animationBitmapFrame;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final FrameResult m7350O0Oo0O0Oo0(int targetFrame) {
        AnimationBitmapFrame animationBitmapFrameM7349O0OOoO0OOo = m7349O0OOoO0OOo(targetFrame);
        if (animationBitmapFrameM7349O0OOoO0OOo == null) {
            return new FrameResult(null, FrameResult.FrameType.f8685O00ooO00oo);
        }
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooOClone = animationBitmapFrameM7349O0OOoO0OOo.getBitmap().clone();
        Intrinsics.checkNotNullExpressionValue(abstractC6435oOooOoOooOClone, "clone(...)");
        this.lastRenderedFrameNumber = animationBitmapFrameM7349O0OOoO0OOo.getFrameNumber();
        return new FrameResult(abstractC6435oOooOoOooOClone, FrameResult.FrameType.f8684O000oO000o);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final int m7351O0OooO0Ooo(p247oO0o0oO0o0.oOooOoOooO oooooooooo) {
        return (int) RangesKt.coerceAtLeast(TimeUnit.SECONDS.toMillis(1L) / (oooooooooo.mo7271oOooOoOooO() / oooooooooo.mo7270oOoOoOoO()), 1L);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from getter */
    public p247oO0o0oO0o0.oOooOoOooO getAnimationInformation() {
        return this.animationInformation;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m7353O0o0OO0o0O(final int width, final int height) {
        if (this.isFetching) {
            return;
        }
        this.isFetching = true;
        AnimationLoaderExecutor.f8649oOooOoOooO.m7328oOooooOooo(new Runnable() { // from class: oO0ooǗoO0ooԍǗ.oOOooşoOOooವş
            @Override // java.lang.Runnable
            public final void run() {
                BufferFrameLoader.m7345O0o0oO0o0o(this.f18027oOOoooOOoo, width, height);
            }
        });
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m7354O0oO0O0oO0(AbstractC6435oOooOoOooO targetBitmap, int targetFrame, int width, int height) {
        AbstractC6435oOooOoOooO bitmap;
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooOMo17333O0Oo0O0Oo0;
        AnimationBitmapFrame animationBitmapFrameM7349O0OOoO0OOo = m7349O0OOoO0OOo(targetFrame);
        if (animationBitmapFrameM7349O0OOoO0OOo != null && (bitmap = animationBitmapFrameM7349O0OOoO0OOo.getBitmap()) != null && (abstractC6435oOooOoOooOMo17333O0Oo0O0Oo0 = bitmap.mo17333O0Oo0O0Oo0()) != null) {
            try {
                int frameNumber = animationBitmapFrameM7349O0OOoO0OOo.getFrameNumber();
                if (frameNumber < targetFrame) {
                    Object objM17344O0oO0O0oO0 = abstractC6435oOooOoOooOMo17333O0Oo0O0Oo0.m17344O0oO0O0oO0();
                    Intrinsics.checkNotNullExpressionValue(objM17344O0oO0O0oO0, "get(...)");
                    m7355O0oOOO0oOO(targetBitmap, (Bitmap) objM17344O0oO0O0oO0);
                    Iterator<Integer> it = new IntRange(frameNumber + 1, targetFrame).iterator();
                    while (it.hasNext()) {
                        int iNextInt = ((IntIterator) it).nextInt();
                        BitmapFrameRenderer bitmapFrameRenderer = this.bitmapFrameRenderer;
                        Object objM17344O0oO0O0oO02 = targetBitmap.m17344O0oO0O0oO0();
                        Intrinsics.checkNotNullExpressionValue(objM17344O0oO0O0oO02, "get(...)");
                        bitmapFrameRenderer.mo7292oOooOoOooO(iNextInt, (Bitmap) objM17344O0oO0O0oO02);
                    }
                    CloseableKt.closeFinally(abstractC6435oOooOoOooOMo17333O0Oo0O0Oo0, null);
                    return;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(abstractC6435oOooOoOooOMo17333O0Oo0O0Oo0, null);
            } finally {
            }
        }
        m7347O000oO000o(targetBitmap);
        Iterator<Integer> it2 = new IntRange(0, targetFrame).iterator();
        while (it2.hasNext()) {
            int iNextInt2 = ((IntIterator) it2).nextInt();
            BitmapFrameRenderer bitmapFrameRenderer2 = this.bitmapFrameRenderer;
            Object objM17344O0oO0O0oO03 = targetBitmap.m17344O0oO0O0oO0();
            Intrinsics.checkNotNullExpressionValue(objM17344O0oO0O0oO03, "get(...)");
            bitmapFrameRenderer2.mo7292oOooOoOooO(iNextInt2, (Bitmap) objM17344O0oO0O0oO03);
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final AbstractC6435oOooOoOooO m7355O0oOOO0oOO(AbstractC6435oOooOoOooO abstractC6435oOooOoOooO, Bitmap bitmap) {
        if (abstractC6435oOooOoOooO.mo17334O0ooO0oo() && !Intrinsics.areEqual(abstractC6435oOooOoOooO.m17344O0oO0O0oO0(), bitmap)) {
            Canvas canvas = new Canvas((Bitmap) abstractC6435oOooOoOooO.m17344O0oO0O0oO0());
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        return abstractC6435oOooOoOooO;
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameLoader
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public FrameResult mo7356oOoOoOoO(int frameNumber, int width, int height) {
        Integer num = (Integer) this.compressionFrameMap.get(Integer.valueOf(frameNumber));
        if (num == null) {
            return m7350O0Oo0O0Oo0(frameNumber);
        }
        int iIntValue = num.intValue();
        this.lastRenderedFrameNumber = iIntValue;
        oOooOoOooO oooooooooo = (oOooOoOooO) this.bufferFramesHash.get(num);
        if (oooooooooo == null || !oooooooooo.m7361oOooooOooo()) {
            oooooooooo = null;
        }
        if (oooooooooo == null) {
            m7353O0o0OO0o0O(width, height);
            return m7350O0Oo0O0Oo0(iIntValue);
        }
        if (this.frameSequence.m7363oOoOoOoO(this.thresholdFrame, iIntValue, this.bufferSize)) {
            m7353O0o0OO0o0O(width, height);
        }
        return new FrameResult(oooooooooo.m7360oOooOoOooO().clone(), FrameResult.FrameType.f8688oOOoooOOoo);
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameLoader
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo7357oOooOoOooO(int width, int height, Function0 onAnimationLoaded) {
        Intrinsics.checkNotNullParameter(onAnimationLoaded, "onAnimationLoaded");
        m7353O0o0OO0o0O(width, height);
        onAnimationLoaded.invoke();
    }

    @Override // com.facebook.fresco.animation.bitmap.preparation.ondemandanimation.FrameLoader
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo7358oOooooOooo(int fps) {
        Map mapM7329oOooOoOooO = this.fpsCompressor.m7329oOooOoOooO(getAnimationInformation().mo7271oOooOoOooO() * RangesKt.coerceAtLeast(getAnimationInformation().mo7265O0OOoO0OOo(), 1), getAnimationInformation().mo7270oOoOoOoO(), RangesKt.coerceAtMost(fps, m7351O0OooO0Ooo(getAnimationInformation())));
        this.compressionFrameMap = mapM7329oOooOoOooO;
        this.renderableFrameIndexes = CollectionsKt.toSet(mapM7329oOooOoOooO.values());
    }
}
