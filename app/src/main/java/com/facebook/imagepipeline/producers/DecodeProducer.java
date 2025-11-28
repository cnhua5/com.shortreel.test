package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.facebook.imagepipeline.decoder.ImageDecoder;
import com.facebook.imagepipeline.producers.DecodeProducer;
import com.facebook.imagepipeline.producers.O0O0oO0O0o;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.oOooOoOooO;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import com.facebook.imagepipeline.transcoder.DownsampleUtil;
import com.facebook.imageutils.BitmapUtil;
import com.ss.texturerender.TextureRenderKeys;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p215o0o0Oo0o0O.InterfaceC6390O0o0OO0o0O;
import p215o0o0Oo0o0O.O00ooO00oo;
import p224o0oOOo0oOO.InterfaceC6422oOooOoOooO;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;
import p230o0ooOo0ooO.oOoOoOoO;
import p259oOOOOoOOOO.C6521oOooooOooo;
import p267oOOooOOo.C6523oOooooOooo;
import p273oOo00oOo00.C6528O0OooO0Ooo;
import p273oOo00oOo00.O000oO000o;
import p273oOo00oOo00.O0OOoO0OOo;
import p273oOo00oOo00.O0o00O0o00;
import p273oOo00oOo00.oOOoooOOoo;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 A2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0004B\t\u0011AJ+\u0010\t\u001a\u00020\b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010 \u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010$\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b\u0017\u0010#R\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b%\u0010#R\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u00018\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u00107\u001a\u0004\u0018\u0001038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b(\u00106R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020!088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b.\u0010;R\u0017\u0010>\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b\u0011\u0010@¨\u0006C"}, d2 = {"Lcom/facebook/imagepipeline/producers/DecodeProducer;", "Lcom/facebook/imagepipeline/producers/Producer;", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "LoOo00ǦoOo00ႎǦ/oOOooşoOOooವş;", "Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;", "consumer", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "context", "", "oOooOęoOooOၑę", "(Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;Lcom/facebook/imagepipeline/producers/ProducerContext;)V", "Lo0oOOǃo0oOO࣒ǃ/oOooOęoOooOၑę;", "Lo0oOOǃo0oOO࣒ǃ/oOooOęoOooOၑę;", "getByteArrayPool", "()Lo0oOOǃo0oOO࣒ǃ/oOooOęoOooOၑę;", "byteArrayPool", "Ljava/util/concurrent/Executor;", "oOoooĚoOoooюĚ", "Ljava/util/concurrent/Executor;", "O000oŠO000o͗Š", "()Ljava/util/concurrent/Executor;", "executor", "Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "oOoOŞoOoO๓Ş", "Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "O00ooťO00ooӂť", "()Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "imageDecoder", "Lcom/facebook/imagepipeline/core/DownsampleMode;", "oOOooşoOOooವş", "Lcom/facebook/imagepipeline/core/DownsampleMode;", "()Lcom/facebook/imagepipeline/core/DownsampleMode;", "downsampleMode", "", "Z", "()Z", "downsampleEnabledForNetwork", "getDecodeCancellationEnabled", "decodeCancellationEnabled", "LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "O0O0oŦO0O0oࢼŦ", "Lcom/facebook/imagepipeline/producers/Producer;", "getInputProducer", "()Lcom/facebook/imagepipeline/producers/Producer;", "inputProducer", "", "O0OOoŨO0OOoચŨ", "I", "getMaxBitmapDimension", "()I", "maxBitmapDimension", "Ljava/lang/Runnable;", "O0Oo0ũO0Oo0ಒũ", "Ljava/lang/Runnable;", "()Ljava/lang/Runnable;", "reclaimMemoryRunnable", "Lo0o0Oƾo0o0Oĉƾ/O0o0OŮO0o0OࢎŮ;", "O0OooūO0Oooېū", "Lo0o0Oƾo0o0Oĉƾ/O0o0OŮO0o0OࢎŮ;", "()Lo0o0Oƾo0o0Oĉƾ/O0o0OŮO0o0OࢎŮ;", "recoverFromDecoderOOM", "LoOOOoǢoOOOoӿǢ/oOooOęoOooOၑę;", "closeableReferenceFactory", "LoOOOoǢoOOOoӿǢ/oOooOęoOooOၑę;", "()LoOOOoǢoOOOoӿǢ/oOooOęoOooOၑę;", "Companion", "ProgressiveDecoder", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDecodeProducer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DecodeProducer.kt\ncom/facebook/imagepipeline/producers/DecodeProducer\n+ 2 FrescoSystrace.kt\ncom/facebook/imagepipeline/systrace/FrescoSystrace\n*L\n1#1,550:1\n40#2,9:551\n*S KotlinDebug\n*F\n+ 1 DecodeProducer.kt\ncom/facebook/imagepipeline/producers/DecodeProducer\n*L\n68#1:551,9\n*E\n"})
/* loaded from: classes4.dex */
public final class DecodeProducer implements Producer<AbstractC6435oOooOoOooO> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final boolean downsampleEnabledForNetwork;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public final boolean decodeCancellationEnabled;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public final Producer inputProducer;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public final int maxBitmapDimension;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public final Runnable reclaimMemoryRunnable;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC6390O0o0OO0o0O recoverFromDecoderOOM;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final DownsampleMode downsampleMode;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final ImageDecoder imageDecoder;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC6422oOooOoOooO byteArrayPool;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final Executor executor;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u0014\u0010\u0017\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\rR\u0014\u0010\u0019\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/facebook/imagepipeline/producers/DecodeProducer$Companion;", "", "<init>", "()V", "LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "encodedImage", "LoOOOOǡoOOOOՔǡ/oOoooĚoOoooюĚ;", "imageDecodeOptions", "", "oOoooĚoOoooюĚ", "(LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;LoOOOOǡoOOOOՔǡ/oOoooĚoOoooюĚ;)Z", "", "PRODUCER_NAME", "Ljava/lang/String;", "", "DECODE_EXCEPTION_MESSAGE_NUM_HEADER_BYTES", "I", "MAX_BITMAP_SIZE", "EXTRA_BITMAP_SIZE", "EXTRA_HAS_GOOD_QUALITY", "EXTRA_IS_FINAL", "EXTRA_IMAGE_FORMAT_NAME", "EXTRA_BITMAP_BYTES", "ENCODED_IMAGE_SIZE", "REQUESTED_IMAGE_SIZE", "SAMPLE_SIZE", "NON_FATAL_DECODE_ERROR", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean m7693oOooooOooo(O0OOoO0OOo encodedImage, C6521oOooooOooo imageDecodeOptions) {
            return (((long) encodedImage.getWidth()) * ((long) encodedImage.getHeight())) * ((long) BitmapUtil.m7857O0O0oO0O0o(imageDecodeOptions.f18139O0OOoO0OOo)) > 104857600;
        }

        private Companion() {
        }
    }

    public abstract class ProgressiveDecoder extends DelegatingConsumer {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final O0Oo0O0Oo0 f9146O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final C6521oOooooOooo f9147O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public boolean f9148O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final O0O0oO0O0o f9149O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public int f9150O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final /* synthetic */ DecodeProducer f9151O0OooO0Ooo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final String f9152oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final ProducerContext f9153oOoOoOoO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProgressiveDecoder(final DecodeProducer decodeProducer, oOOoooOOoo consumer, ProducerContext producerContext, final boolean z, final int i) {
            super(consumer);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext, "producerContext");
            this.f9151O0OooO0Ooo = decodeProducer;
            this.f9153oOoOoOoO = producerContext;
            this.f9152oOOoooOOoo = "ProgressiveDecoder";
            this.f9146O000oO000o = producerContext.mo7745O0OooO0Ooo();
            C6521oOooooOooo c6521oOooooOoooM7822O0O0oO0O0o = producerContext.mo7746O0o00O0o00().m7822O0O0oO0O0o();
            Intrinsics.checkNotNullExpressionValue(c6521oOooooOoooM7822O0O0oO0O0o, "getImageDecodeOptions(...)");
            this.f9147O00ooO00oo = c6521oOooooOoooM7822O0O0oO0O0o;
            this.f9149O0OOoO0OOo = new O0O0oO0O0o(decodeProducer.getExecutor(), new O0O0oO0O0o.oOOoooOOoo() { // from class: com.facebook.imagepipeline.producers.O000oŠO000o͗Š
                @Override // com.facebook.imagepipeline.producers.O0O0oO0O0o.oOOoooOOoo
                /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
                public final void mo7726oOooOoOooO(O0OOoO0OOo o0OOoO0OOo, int i2) throws Throwable {
                    DecodeProducer.ProgressiveDecoder.m7695O0oO0O0oO0(this.f9173oOooOoOooO, decodeProducer, i, o0OOoO0OOo, i2);
                }
            }, c6521oOooooOoooM7822O0O0oO0O0o.f18147oOooOoOooO);
            producerContext.mo7747O0ooO0oo(new BaseProducerContextCallbacks() { // from class: com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder.1
                @Override // com.facebook.imagepipeline.producers.BaseProducerContextCallbacks, com.facebook.imagepipeline.producers.ProducerContextCallbacks
                /* renamed from: oOooOęoOooOၑę */
                public void mo7682oOooOoOooO() {
                    if (z) {
                        ProgressiveDecoder.this.m7702OOo0OOo0();
                    }
                }
            });
        }

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
        public static final void m7695O0oO0O0oO0(ProgressiveDecoder this$0, DecodeProducer this$1, int i, O0OOoO0OOo o0OOoO0OOo, int i2) throws Throwable {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (o0OOoO0OOo != null) {
                com.facebook.imagepipeline.request.oOooOoOooO ooooooooooMo7746O0o00O0o00 = this$0.f9153oOoOoOoO.mo7746O0o00O0o00();
                this$0.f9153oOoOoOoO.mo7399O0Oo0O0Oo0("image_format", o0OOoO0OOo.m18131Oo0OOOo0OO().getName());
                Uri uriM7833O0oooO0ooo = ooooooooooMo7746O0o00O0o00.m7833O0oooO0ooo();
                o0OOoO0OOo.m18145o000oo000o(uriM7833O0oooO0ooo != null ? uriM7833O0oooO0ooo.toString() : null);
                DownsampleMode downsampleModeM7821O00ooO00oo = ooooooooooMo7746O0o00O0o00.m7821O00ooO00oo();
                if (downsampleModeM7821O00ooO00oo == null) {
                    downsampleModeM7821O00ooO00oo = this$1.getDownsampleMode();
                }
                boolean zM7771O0o00O0o00 = AbstractC4665oOooOoOooO.m7771O0o00O0o00(i2, 16);
                if ((downsampleModeM7821O00ooO00oo == DownsampleMode.f9011oOOoooOOoo || (downsampleModeM7821O00ooO00oo == DownsampleMode.f9007O000oO000o && !zM7771O0o00O0o00)) && (this$1.getDownsampleEnabledForNetwork() || !oOoOoOoO.m17353O0OooO0Ooo(ooooooooooMo7746O0o00O0o00.m7833O0oooO0ooo()))) {
                    RotationOptions rotationOptionsM7832O0oo0O0oo0 = ooooooooooMo7746O0o00O0o00.m7832O0oo0O0oo0();
                    Intrinsics.checkNotNullExpressionValue(rotationOptionsM7832O0oo0O0oo0, "getRotationOptions(...)");
                    o0OOoO0OOo.m18144o000Oo000O(DownsampleUtil.m7853oOooooOooo(rotationOptionsM7832O0oo0O0oo0, ooooooooooMo7746O0o00O0o00.m7830O0oOOO0oOO(), o0OOoO0OOo, i));
                }
                if (this$0.f9153oOoOoOoO.mo7752oOOoooOOoo().getExperiments().getDownsampleIfLargeBitmap()) {
                    this$0.m7707Oo0o0Oo0o0(o0OOoO0OOo);
                }
                this$0.m7697O0oOoO0oOo(o0OOoO0OOo, i2, this$0.f9150O0Oo0O0Oo0);
            }
        }

        @Override // com.facebook.imagepipeline.producers.DelegatingConsumer, com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO
        /* renamed from: O00ooťO00ooӂť */
        public void mo7593O00ooO00oo() {
            m7702OOo0OOo0();
        }

        @Override // com.facebook.imagepipeline.producers.DelegatingConsumer, com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void mo7594O0O0oO0O0o(Throwable t) {
            Intrinsics.checkNotNullParameter(t, "t");
            m7703OOoOOOoO(t);
        }

        @Override // com.facebook.imagepipeline.producers.DelegatingConsumer, com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public void mo7596O0Oo0O0Oo0(float f) {
            super.mo7596O0Oo0O0Oo0(f * 0.99f);
        }

        /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
        public final void m7697O0oOoO0oOo(O0OOoO0OOo o0OOoO0OOo, int i, int i2) throws Throwable {
            O0o00O0o00 o0o00O0o00;
            String str;
            long j;
            oOOoooOOoo ooooooooooM7705Oo0OOOo0OO;
            int i3 = i;
            if ((o0OOoO0OOo.m18131Oo0OOOo0OO() != DefaultImageFormats.JPEG && AbstractC4665oOooOoOooO.m7770O000oO000o(i3)) || this.f9148O0O0oO0O0o || !O0OOoO0OOo.m18123OoooOooo(o0OOoO0OOo)) {
                return;
            }
            if (Intrinsics.areEqual(o0OOoO0OOo.m18131Oo0OOOo0OO(), DefaultImageFormats.GIF) && DecodeProducer.INSTANCE.m7693oOooooOooo(o0OOoO0OOo, this.f9147O00ooO00oo)) {
                IllegalStateException illegalStateException = new IllegalStateException("Image is too big to attempt decoding: w = " + o0OOoO0OOo.getWidth() + ", h = " + o0OOoO0OOo.getHeight() + ", pixel config = " + this.f9147O00ooO00oo.f18139O0OOoO0OOo + ", max bitmap size = 104857600");
                this.f9146O000oO000o.mo7617O0Oo0O0Oo0(this.f9153oOoOoOoO, "DecodeProducer", illegalStateException, null);
                m7703OOoOOOoO(illegalStateException);
                return;
            }
            ImageFormat imageFormatM18131Oo0OOOo0OO = o0OOoO0OOo.m18131Oo0OOOo0OO();
            Intrinsics.checkNotNullExpressionValue(imageFormatM18131Oo0OOOo0OO, "getImageFormat(...)");
            String name = imageFormatM18131Oo0OOOo0OO.getName();
            String str2 = "unknown";
            String str3 = name == null ? "unknown" : name;
            String str4 = o0OOoO0OOo.getWidth() + TextureRenderKeys.KEY_IS_X + o0OOoO0OOo.getHeight();
            String strValueOf = String.valueOf(o0OOoO0OOo.m18135OoOO0OoOO0());
            boolean zM7772oOOoooOOoo = AbstractC4665oOooOoOooO.m7772oOOoooOOoo(i3);
            boolean z = zM7772oOOoooOOoo && !AbstractC4665oOooOoOooO.m7771O0o00O0o00(i3, 8);
            boolean zM7771O0o00O0o00 = AbstractC4665oOooOoOooO.m7771O0o00O0o00(i3, 4);
            ResizeOptions resizeOptionsM7830O0oOOO0oOO = this.f9153oOoOoOoO.mo7746O0o00O0o00().m7830O0oOOO0oOO();
            if (resizeOptionsM7830O0oOOO0oOO != null) {
                str2 = resizeOptionsM7830O0oOOO0oOO.width + TextureRenderKeys.KEY_IS_X + resizeOptionsM7830O0oOOO0oOO.height;
            }
            try {
                long jM7731O00ooO00oo = this.f9149O0OOoO0OOo.m7731O00ooO00oo();
                String string = this.f9153oOoOoOoO.mo7746O0o00O0o00().m7833O0oooO0ooo().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                int iM18136OoOooOoOoo = (z || zM7771O0o00O0o00) ? o0OOoO0OOo.m18136OoOooOoOoo() : mo7700O0ooO0oo(o0OOoO0OOo);
                O0o00O0o00 o0o00O0o00Mo7701OOOoOOOo = (z || zM7771O0o00O0o00) ? C6528O0OooO0Ooo.f18215oOOoooOOoo : mo7701OOOoOOOo();
                this.f9146O000oO000o.mo7621oOooooOooo(this.f9153oOoOoOoO, "DecodeProducer");
                try {
                    Intrinsics.checkNotNull(o0o00O0o00Mo7701OOOoOOOo);
                    ooooooooooM7705Oo0OOOo0OO = m7705Oo0OOOo0OO(o0OOoO0OOo, iM18136OoOooOoOoo, o0o00O0o00Mo7701OOOoOOOo);
                } catch (DecodeException e) {
                    o0o00O0o00 = o0o00O0o00Mo7701OOOoOOOo;
                    str = str2;
                    j = jM7731O00ooO00oo;
                    try {
                        try {
                            O0OOoO0OOo encodedImage = e.getEncodedImage();
                            p222o0oO0o0oO0.oOooOoOooO.m17241O0oooO0ooo(this.f9152oOOoooOOoo, "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", e.getMessage(), string, encodedImage.m18130Oo00oOo00o(10), Integer.valueOf(encodedImage.m18136OoOooOoOoo()));
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            O0OOoO0OOo.m18121O0Oo0O0Oo0(o0OOoO0OOo);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        ooooooooooM7705Oo0OOOo0OO = null;
                        Intrinsics.checkNotNull(o0o00O0o00);
                        this.f9146O000oO000o.mo7617O0Oo0O0Oo0(this.f9153oOoOoOoO, "DecodeProducer", e, m7698O0oo0O0oo0(ooooooooooM7705Oo0OOOo0OO, j, o0o00O0o00, zM7772oOOoooOOoo, str3, str4, str, strValueOf));
                        m7703OOoOOOoO(e);
                        O0OOoO0OOo.m18121O0Oo0O0Oo0(o0OOoO0OOo);
                    }
                } catch (Exception e3) {
                    e = e3;
                    o0o00O0o00 = o0o00O0o00Mo7701OOOoOOOo;
                    str = str2;
                    j = jM7731O00ooO00oo;
                    ooooooooooM7705Oo0OOOo0OO = null;
                    Intrinsics.checkNotNull(o0o00O0o00);
                    this.f9146O000oO000o.mo7617O0Oo0O0Oo0(this.f9153oOoOoOoO, "DecodeProducer", e, m7698O0oo0O0oo0(ooooooooooM7705Oo0OOOo0OO, j, o0o00O0o00, zM7772oOOoooOOoo, str3, str4, str, strValueOf));
                    m7703OOoOOOoO(e);
                    O0OOoO0OOo.m18121O0Oo0O0Oo0(o0OOoO0OOo);
                }
                try {
                    if (o0OOoO0OOo.m18135OoOO0OoOO0() != 1) {
                        i3 |= 16;
                    }
                    this.f9146O000oO000o.mo7616O0OOoO0OOo(this.f9153oOoOoOoO, "DecodeProducer", m7698O0oo0O0oo0(ooooooooooM7705Oo0OOOo0OO, jM7731O00ooO00oo, o0o00O0o00Mo7701OOOoOOOo, zM7772oOOoooOOoo, str3, str4, str2, strValueOf));
                    m7711OoO0OoO0(o0OOoO0OOo, ooooooooooM7705Oo0OOOo0OO, i2);
                    m7704Oo00oOo00o(ooooooooooM7705Oo0OOOo0OO, i3);
                    O0OOoO0OOo.m18121O0Oo0O0Oo0(o0OOoO0OOo);
                } catch (Exception e4) {
                    e = e4;
                    o0o00O0o00 = o0o00O0o00Mo7701OOOoOOOo;
                    str = str2;
                    j = jM7731O00ooO00oo;
                    Intrinsics.checkNotNull(o0o00O0o00);
                    this.f9146O000oO000o.mo7617O0Oo0O0Oo0(this.f9153oOoOoOoO, "DecodeProducer", e, m7698O0oo0O0oo0(ooooooooooM7705Oo0OOOo0OO, j, o0o00O0o00, zM7772oOOoooOOoo, str3, str4, str, strValueOf));
                    m7703OOoOOOoO(e);
                    O0OOoO0OOo.m18121O0Oo0O0Oo0(o0OOoO0OOo);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
        public final Map m7698O0oo0O0oo0(oOOoooOOoo oooooooooo, long j, O0o00O0o00 o0o00O0o00, boolean z, String str, String str2, String str3, String str4) {
            Map extras;
            Object obj;
            String string = null;
            if (!this.f9146O000oO000o.mo7614O00ooO00oo(this.f9153oOoOoOoO, "DecodeProducer")) {
                return null;
            }
            String strValueOf = String.valueOf(j);
            String strValueOf2 = String.valueOf(o0o00O0o00.mo18149oOooOoOooO());
            String strValueOf3 = String.valueOf(z);
            if (oooooooooo != null && (extras = oooooooooo.getExtras()) != null && (obj = extras.get("non_fatal_decode_error")) != null) {
                string = obj.toString();
            }
            if (!(oooooooooo instanceof O000oO000o)) {
                String str5 = string;
                HashMap map = new HashMap(7);
                map.put("queueTime", strValueOf);
                map.put("hasGoodQuality", strValueOf2);
                map.put("isFinal", strValueOf3);
                map.put("encodedImageSize", str2);
                map.put("imageFormat", str);
                map.put("requestedImageSize", str3);
                map.put("sampleSize", str4);
                if (str5 != null) {
                    map.put("non_fatal_decode_error", str5);
                }
                return O00ooO00oo.m17016oOooOoOooO(map);
            }
            String str6 = string;
            Bitmap bitmapMo18150OoOoOoOo = ((O000oO000o) oooooooooo).mo18150OoOoOoOo();
            Intrinsics.checkNotNullExpressionValue(bitmapMo18150OoOoOoOo, "getUnderlyingBitmap(...)");
            String str7 = bitmapMo18150OoOoOoOo.getWidth() + TextureRenderKeys.KEY_IS_X + bitmapMo18150OoOoOoOo.getHeight();
            HashMap map2 = new HashMap(8);
            map2.put("bitmapSize", str7);
            map2.put("queueTime", strValueOf);
            map2.put("hasGoodQuality", strValueOf2);
            map2.put("isFinal", strValueOf3);
            map2.put("encodedImageSize", str2);
            map2.put("imageFormat", str);
            map2.put("requestedImageSize", str3);
            map2.put("sampleSize", str4);
            int byteCount = bitmapMo18150OoOoOoOo.getByteCount();
            StringBuilder sb = new StringBuilder();
            sb.append(byteCount);
            map2.put("byteCount", sb.toString());
            if (str6 != null) {
                map2.put("non_fatal_decode_error", str6);
            }
            return O00ooO00oo.m17016oOooOoOooO(map2);
        }

        /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
        public final int m7699O0oooO0ooo() {
            return this.f9150O0Oo0O0Oo0;
        }

        /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
        public abstract int mo7700O0ooO0oo(O0OOoO0OOo o0OOoO0OOo);

        /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
        public abstract O0o00O0o00 mo7701OOOoOOOo();

        /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
        public final void m7702OOo0OOo0() {
            m7706Oo0OoOo0Oo(true);
            getConsumer().mo7769oOooooOooo();
        }

        /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
        public final void m7703OOoOOOoO(Throwable th) {
            m7706Oo0OoOo0Oo(true);
            getConsumer().onFailure(th);
        }

        /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
        public final void m7704Oo00oOo00o(oOOoooOOoo oooooooooo, int i) {
            this.f9151O0OooO0Ooo.m7691oOooooOooo();
            throw null;
        }

        /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
        public final oOOoooOOoo m7705Oo0OOOo0OO(O0OOoO0OOo o0OOoO0OOo, int i, O0o00O0o00 o0o00O0o00) {
            boolean z = this.f9151O0OooO0Ooo.getReclaimMemoryRunnable() != null && ((Boolean) this.f9151O0OooO0Ooo.getRecoverFromDecoderOOM().get()).booleanValue();
            try {
                return this.f9151O0OooO0Ooo.getImageDecoder().mo7599oOooOoOooO(o0OOoO0OOo, i, o0o00O0o00, this.f9147O00ooO00oo);
            } catch (OutOfMemoryError e) {
                if (!z) {
                    throw e;
                }
                Runnable reclaimMemoryRunnable = this.f9151O0OooO0Ooo.getReclaimMemoryRunnable();
                if (reclaimMemoryRunnable != null) {
                    reclaimMemoryRunnable.run();
                }
                System.gc();
                return this.f9151O0OooO0Ooo.getImageDecoder().mo7599oOooOoOooO(o0OOoO0OOo, i, o0o00O0o00, this.f9147O00ooO00oo);
            }
        }

        /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
        public final void m7706Oo0OoOo0Oo(boolean z) {
            synchronized (this) {
                if (z) {
                    if (!this.f9148O0O0oO0O0o) {
                        getConsumer().mo7767oOoOoOoO(1.0f);
                        this.f9148O0O0oO0O0o = true;
                        Unit unit = Unit.INSTANCE;
                        this.f9149O0OOoO0OOo.m7737oOoOoOoO();
                    }
                }
            }
        }

        /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
        public final void m7707Oo0o0Oo0o0(O0OOoO0OOo o0OOoO0OOo) {
            if (o0OOoO0OOo.m18131Oo0OOOo0OO() != DefaultImageFormats.JPEG) {
                return;
            }
            o0OOoO0OOo.m18144o000Oo000O(DownsampleUtil.m7851oOoOoOoO(o0OOoO0OOo, BitmapUtil.m7857O0O0oO0O0o(this.f9147O00ooO00oo.f18139O0OOoO0OOo), 104857600));
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO
        /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo7595O0OOoO0OOo(O0OOoO0OOo o0OOoO0OOo, int i) {
            if (!FrescoSystrace.m7845oOOoooOOoo()) {
                boolean zM7772oOOoooOOoo = AbstractC4665oOooOoOooO.m7772oOOoooOOoo(i);
                if (zM7772oOOoooOOoo) {
                    if (o0OOoO0OOo == null) {
                        boolean zAreEqual = Intrinsics.areEqual(this.f9153oOoOoOoO.mo7401Oo0OoOo0Oo("cached_value_found"), Boolean.TRUE);
                        if (!this.f9153oOoOoOoO.mo7752oOOoooOOoo().getExperiments().getCancelDecodeOnCacheMiss() || this.f9153oOoOoOoO.mo7751Oo0oOOo0oO() == oOooOoOooO.oOoOoOoO.FULL_FETCH || zAreEqual) {
                            m7703OOoOOOoO(new ExceptionWithNoStacktrace("Encoded image is null."));
                            return;
                        }
                    } else if (!o0OOoO0OOo.m18140Oooo0Oooo0()) {
                        m7703OOoOOOoO(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                        return;
                    }
                }
                if (mo7709OoO0OOoO0O(o0OOoO0OOo, i)) {
                    boolean zM7771O0o00O0o00 = AbstractC4665oOooOoOooO.m7771O0o00O0o00(i, 4);
                    if (zM7772oOOoooOOoo || zM7771O0o00O0o00 || this.f9153oOoOoOoO.mo7749Oo00oOo00o()) {
                        this.f9149O0OOoO0OOo.m7733O0OOoO0OOo();
                        return;
                    }
                    return;
                }
                return;
            }
            FrescoSystrace.m7846oOooOoOooO("DecodeProducer#onNewResultImpl");
            try {
                boolean zM7772oOOoooOOoo2 = AbstractC4665oOooOoOooO.m7772oOOoooOOoo(i);
                if (zM7772oOOoooOOoo2) {
                    if (o0OOoO0OOo == null) {
                        boolean zAreEqual2 = Intrinsics.areEqual(this.f9153oOoOoOoO.mo7401Oo0OoOo0Oo("cached_value_found"), Boolean.TRUE);
                        if (this.f9153oOoOoOoO.mo7752oOOoooOOoo().getExperiments().getCancelDecodeOnCacheMiss()) {
                            if (this.f9153oOoOoOoO.mo7751Oo0oOOo0oO() != oOooOoOooO.oOoOoOoO.FULL_FETCH) {
                                if (zAreEqual2) {
                                }
                            }
                        }
                        m7703OOoOOOoO(new ExceptionWithNoStacktrace("Encoded image is null."));
                        FrescoSystrace.m7847oOooooOooo();
                        return;
                    }
                    if (!o0OOoO0OOo.m18140Oooo0Oooo0()) {
                        m7703OOoOOOoO(new ExceptionWithNoStacktrace("Encoded image is not valid."));
                        FrescoSystrace.m7847oOooooOooo();
                        return;
                    }
                }
                if (!mo7709OoO0OOoO0O(o0OOoO0OOo, i)) {
                    FrescoSystrace.m7847oOooooOooo();
                    return;
                }
                boolean zM7771O0o00O0o002 = AbstractC4665oOooOoOooO.m7771O0o00O0o00(i, 4);
                if (zM7772oOOoooOOoo2 || zM7771O0o00O0o002 || this.f9153oOoOoOoO.mo7749Oo00oOo00o()) {
                    this.f9149O0OOoO0OOo.m7733O0OOoO0OOo();
                }
                Unit unit = Unit.INSTANCE;
                FrescoSystrace.m7847oOooooOooo();
            } catch (Throwable th) {
                FrescoSystrace.m7847oOooooOooo();
                throw th;
            }
        }

        /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
        public boolean mo7709OoO0OOoO0O(O0OOoO0OOo o0OOoO0OOo, int i) {
            return this.f9149O0OOoO0OOo.m7735O0o00O0o00(o0OOoO0OOo, i);
        }

        /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
        public final void m7710OoO0oOoO0o(int i) {
            this.f9150O0Oo0O0Oo0 = i;
        }

        /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
        public final void m7711OoO0OoO0(O0OOoO0OOo o0OOoO0OOo, oOOoooOOoo oooooooooo, int i) {
            this.f9153oOoOoOoO.mo7399O0Oo0O0Oo0("encoded_width", Integer.valueOf(o0OOoO0OOo.getWidth()));
            this.f9153oOoOoOoO.mo7399O0Oo0O0Oo0("encoded_height", Integer.valueOf(o0OOoO0OOo.getHeight()));
            this.f9153oOoOoOoO.mo7399O0Oo0O0Oo0("encoded_size", Integer.valueOf(o0OOoO0OOo.m18136OoOooOoOoo()));
            this.f9153oOoOoOoO.mo7399O0Oo0O0Oo0("image_color_space", o0OOoO0OOo.m18128O0ooO0oo());
            if (oooooooooo instanceof p273oOo00oOo00.oOoOoOoO) {
                this.f9153oOoOoOoO.mo7399O0Oo0O0Oo0("bitmap_config", String.valueOf(((p273oOo00oOo00.oOoOoOoO) oooooooooo).mo18150OoOoOoOo().getConfig()));
            }
            if (oooooooooo != null) {
                oooooooooo.mo7400O0oO0O0oO0(this.f9153oOoOoOoO.getExtras());
            }
            this.f9153oOoOoOoO.mo7399O0Oo0O0Oo0("last_scan_num", Integer.valueOf(i));
        }
    }

    /* renamed from: com.facebook.imagepipeline.producers.DecodeProducer$oOooOęoOooOၑę, reason: invalid class name */
    public final class oOooOoOooO extends ProgressiveDecoder {

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public final /* synthetic */ DecodeProducer f9156O0o00O0o00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oOooOoOooO(DecodeProducer decodeProducer, oOOoooOOoo consumer, ProducerContext producerContext, boolean z, int i) {
            super(decodeProducer, consumer, producerContext, z, i);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext, "producerContext");
            this.f9156O0o00O0o00 = decodeProducer;
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        /* renamed from: O0ooŵO0ooॷŵ */
        public int mo7700O0ooO0oo(O0OOoO0OOo encodedImage) {
            Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
            return encodedImage.m18136OoOooOoOoo();
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        /* renamed from: OOOoźOOOoօź */
        public O0o00O0o00 mo7701OOOoOOOo() {
            O0o00O0o00 o0o00O0o00M18148oOooooOooo = C6528O0OooO0Ooo.m18148oOooooOooo(0, false, false);
            Intrinsics.checkNotNullExpressionValue(o0o00O0o00M18148oOooooOooo, "of(...)");
            return o0o00O0o00M18148oOooooOooo;
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        /* renamed from: OoO0OƌOoO0Oҏƌ */
        public synchronized boolean mo7709OoO0OOoO0O(O0OOoO0OOo o0OOoO0OOo, int i) {
            return AbstractC4665oOooOoOooO.m7770O000oO000o(i) ? false : super.mo7709OoO0OOoO0O(o0OOoO0OOo, i);
        }
    }

    /* renamed from: com.facebook.imagepipeline.producers.DecodeProducer$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public final class C4659oOooooOooo extends ProgressiveDecoder {

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public final C6523oOooooOooo f9157O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public final /* synthetic */ DecodeProducer f9158O0o0OO0o0O;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4659oOooooOooo(DecodeProducer decodeProducer, oOOoooOOoo consumer, ProducerContext producerContext, C6523oOooooOooo progressiveJpegParser, p267oOOooOOo.oOooOoOooO progressiveJpegConfig, boolean z, int i) {
            super(decodeProducer, consumer, producerContext, z, i);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext, "producerContext");
            Intrinsics.checkNotNullParameter(progressiveJpegParser, "progressiveJpegParser");
            Intrinsics.checkNotNullParameter(progressiveJpegConfig, "progressiveJpegConfig");
            this.f9158O0o0OO0o0O = decodeProducer;
            this.f9157O0o00O0o00 = progressiveJpegParser;
            m7710OoO0oOoO0o(0);
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        /* renamed from: O0ooŵO0ooॷŵ */
        public int mo7700O0ooO0oo(O0OOoO0OOo encodedImage) {
            Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
            return this.f9157O0o00O0o00.m18087oOoOoOoO();
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        /* renamed from: OOOoźOOOoօź */
        public O0o00O0o00 mo7701OOOoOOOo() {
            this.f9157O0o00O0o00.m18086oOOoooOOoo();
            throw null;
        }

        @Override // com.facebook.imagepipeline.producers.DecodeProducer.ProgressiveDecoder
        /* renamed from: OoO0OƌOoO0Oҏƌ */
        public synchronized boolean mo7709OoO0OOoO0O(O0OOoO0OOo o0OOoO0OOo, int i) {
            if (o0OOoO0OOo == null) {
                return false;
            }
            try {
                boolean zMo7709OoO0OOoO0O = super.mo7709OoO0OOoO0O(o0OOoO0OOo, i);
                if (AbstractC4665oOooOoOooO.m7770O000oO000o(i) || AbstractC4665oOooOoOooO.m7771O0o00O0o00(i, 8)) {
                    if (!AbstractC4665oOooOoOooO.m7771O0o00O0o00(i, 4) && O0OOoO0OOo.m18123OoooOooo(o0OOoO0OOo) && o0OOoO0OOo.m18131Oo0OOOo0OO() == DefaultImageFormats.JPEG) {
                        if (!this.f9157O0o00O0o00.m18085O00ooO00oo(o0OOoO0OOo)) {
                            return false;
                        }
                        if (this.f9157O0o00O0o00.m18086oOOoooOOoo() <= m7699O0oooO0ooo()) {
                            return false;
                        }
                        m7699O0oooO0ooo();
                        throw null;
                    }
                }
                return zMo7709OoO0OOoO0O;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from getter */
    public final Executor getExecutor() {
        return this.executor;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from getter */
    public final ImageDecoder getImageDecoder() {
        return this.imageDecoder;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from getter */
    public final Runnable getReclaimMemoryRunnable() {
        return this.reclaimMemoryRunnable;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from getter */
    public final InterfaceC6390O0o0OO0o0O getRecoverFromDecoderOOM() {
        return this.recoverFromDecoderOOM;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from getter */
    public final DownsampleMode getDownsampleMode() {
        return this.downsampleMode;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from getter */
    public final boolean getDownsampleEnabledForNetwork() {
        return this.downsampleEnabledForNetwork;
    }

    @Override // com.facebook.imagepipeline.producers.Producer
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo7690oOooOoOooO(oOOoooOOoo consumer, ProducerContext context) {
        DecodeProducer decodeProducer;
        ProducerContext producerContext;
        oOOoooOOoo c4659oOooooOooo;
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7846oOooOoOooO("DecodeProducer#produceResults");
            try {
                com.facebook.imagepipeline.request.oOooOoOooO ooooooooooMo7746O0o00O0o00 = context.mo7746O0o00O0o00();
                this.inputProducer.mo7690oOooOoOooO((oOoOoOoO.m17353O0OooO0Ooo(ooooooooooMo7746O0o00O0o00.m7833O0oooO0ooo()) || ImageRequestBuilder.m7774O0oooO0ooo(ooooooooooMo7746O0o00O0o00.m7833O0oooO0ooo())) ? new C4659oOooooOooo(this, consumer, context, new C6523oOooooOooo(this.byteArrayPool), null, this.decodeCancellationEnabled, this.maxBitmapDimension) : new oOooOoOooO(this, consumer, context, this.decodeCancellationEnabled, this.maxBitmapDimension), context);
                Unit unit = Unit.INSTANCE;
                FrescoSystrace.m7847oOooooOooo();
                return;
            } catch (Throwable th) {
                FrescoSystrace.m7847oOooooOooo();
                throw th;
            }
        }
        com.facebook.imagepipeline.request.oOooOoOooO ooooooooooMo7746O0o00O0o002 = context.mo7746O0o00O0o00();
        if (oOoOoOoO.m17353O0OooO0Ooo(ooooooooooMo7746O0o00O0o002.m7833O0oooO0ooo()) || ImageRequestBuilder.m7774O0oooO0ooo(ooooooooooMo7746O0o00O0o002.m7833O0oooO0ooo())) {
            decodeProducer = this;
            producerContext = context;
            c4659oOooooOooo = new C4659oOooooOooo(decodeProducer, consumer, producerContext, new C6523oOooooOooo(decodeProducer.byteArrayPool), null, decodeProducer.decodeCancellationEnabled, decodeProducer.maxBitmapDimension);
        } else {
            c4659oOooooOooo = new oOooOoOooO(this, consumer, context, this.decodeCancellationEnabled, this.maxBitmapDimension);
            decodeProducer = this;
            producerContext = context;
        }
        decodeProducer.inputProducer.mo7690oOooOoOooO(c4659oOooooOooo, producerContext);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final p260oOOOooOOOo.oOooOoOooO m7691oOooooOooo() {
        return null;
    }
}
