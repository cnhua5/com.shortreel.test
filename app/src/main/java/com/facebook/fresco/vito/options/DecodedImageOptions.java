package com.facebook.fresco.vito.options;

import android.graphics.Bitmap;
import android.graphics.PointF;
import com.facebook.fresco.vito.options.EncodedImageOptions;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.DownsampleMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p215o0o0Oo0o0O.O0OOoO0OOo;
import p242oO0OOoO0OO.InterfaceC6486O0OooO0Ooo;
import p259oOOOOoOOOO.C6521oOooooOooo;
import p285oOoooOoo.InterfaceC6543oOooooOooo;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001:\u0001^B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010!\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010'\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010-\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u00103\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u00109\u001a\u0004\u0018\u0001048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u0010?\u001a\u0004\u0018\u00010:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010E\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010K\u001a\u0004\u0018\u00010F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010P\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0017\u0010S\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bQ\u0010M\u001a\u0004\bR\u0010OR\u0019\u0010Y\u001a\u0004\u0018\u00010T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0019\u0010\\\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lcom/facebook/fresco/vito/options/DecodedImageOptions;", "Lcom/facebook/fresco/vito/options/EncodedImageOptions;", "Lcom/facebook/fresco/vito/options/DecodedImageOptions$Builder;", "builder", "<init>", "(Lcom/facebook/fresco/vito/options/DecodedImageOptions$Builder;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "oOoOŞoOoO๓Ş", "(Lcom/facebook/fresco/vito/options/DecodedImageOptions;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lo0o0Oƾo0o0Oĉƾ/O0OOoŨO0OOoચŨ$oOooOęoOooOၑę;", "oOoooĚoOoooюĚ", "()Lo0o0Oƾo0o0Oĉƾ/O0OOoŨO0OOoચŨ$oOooOęoOooOၑę;", "Lcom/facebook/imagepipeline/common/ResizeOptions;", "oOOooşoOOooವş", "Lcom/facebook/imagepipeline/common/ResizeOptions;", "getResizeOptions", "()Lcom/facebook/imagepipeline/common/ResizeOptions;", "resizeOptions", "Lcom/facebook/imagepipeline/core/DownsampleMode;", "O000oŠO000o͗Š", "Lcom/facebook/imagepipeline/core/DownsampleMode;", "getDownsampleOverride", "()Lcom/facebook/imagepipeline/core/DownsampleMode;", "downsampleOverride", "Lcom/facebook/imagepipeline/common/RotationOptions;", "O00ooťO00ooӂť", "Lcom/facebook/imagepipeline/common/RotationOptions;", "getRotationOptions", "()Lcom/facebook/imagepipeline/common/RotationOptions;", "rotationOptions", "LoOooǭoOooୢǭ/oOoooĚoOoooюĚ;", "O0O0oŦO0O0oࢼŦ", "LoOooǭoOooୢǭ/oOoooĚoOoooюĚ;", "getPostprocessor", "()LoOooǭoOooୢǭ/oOoooĚoOoooюĚ;", "postprocessor", "LoOOOOǡoOOOOՔǡ/oOoooĚoOoooюĚ;", "O0OOoŨO0OOoચŨ", "LoOOOOǡoOOOOՔǡ/oOoooĚoOoooюĚ;", "getImageDecodeOptions", "()LoOOOOǡoOOOOՔǡ/oOoooĚoOoooюĚ;", "imageDecodeOptions", "Lcom/facebook/fresco/vito/options/RoundingOptions;", "O0Oo0ũO0Oo0ಒũ", "Lcom/facebook/fresco/vito/options/RoundingOptions;", "getRoundingOptions", "()Lcom/facebook/fresco/vito/options/RoundingOptions;", "roundingOptions", "Lcom/facebook/fresco/vito/options/BorderOptions;", "O0OooūO0Oooېū", "Lcom/facebook/fresco/vito/options/BorderOptions;", "getBorderOptions", "()Lcom/facebook/fresco/vito/options/BorderOptions;", "borderOptions", "LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "O0o00ŬO0o00̹Ŭ", "LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "getActualImageScaleType", "()LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "actualImageScaleType", "Landroid/graphics/PointF;", "O0o0OŮO0o0OࢎŮ", "Landroid/graphics/PointF;", "getActualImageFocusPoint", "()Landroid/graphics/PointF;", "actualImageFocusPoint", "O0o0oůO0o0oͻů", "Z", "getMLocalThumbnailPreviewsEnabled", "()Z", "mLocalThumbnailPreviewsEnabled", "O0oO0űO0oO0ƙű", "getLoadThumbnailOnly", "loadThumbnailOnly", "Landroid/graphics/Bitmap$Config;", "O0oOOŲO0oOOࢲŲ", "Landroid/graphics/Bitmap$Config;", "getBitmapConfig", "()Landroid/graphics/Bitmap$Config;", "bitmapConfig", "O0oOoųO0oOoৈų", "Ljava/lang/Boolean;", "isProgressiveDecodingEnabled", "()Ljava/lang/Boolean;", "Builder", "options_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public class DecodedImageOptions extends EncodedImageOptions {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final DownsampleMode downsampleOverride;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public final RotationOptions rotationOptions;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC6543oOooooOooo postprocessor;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public final C6521oOooooOooo imageDecodeOptions;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public final RoundingOptions roundingOptions;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public final BorderOptions borderOptions;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC6486O0OooO0Ooo actualImageScaleType;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from kotlin metadata */
    public final PointF actualImageFocusPoint;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and from kotlin metadata */
    public final boolean mLocalThumbnailPreviewsEnabled;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and from kotlin metadata */
    public final boolean loadThumbnailOnly;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters and from kotlin metadata */
    public final Bitmap.Config bitmapConfig;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters and from kotlin metadata */
    public final Boolean isProgressiveDecodingEnabled;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final ResizeOptions resizeOptions;

    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010,\u001a\u0004\u0018\u00010%8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u00104\u001a\u0004\u0018\u00010-8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010:\u001a\u0004\u0018\u0001058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u00106\u001a\u0004\b.\u00107\"\u0004\b8\u00109R\"\u0010@\u001a\u00020;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010<\u001a\u0004\b\u001e\u0010=\"\u0004\b>\u0010?R$\u0010G\u001a\u0004\u0018\u00010A8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\b\u0016\u0010D\"\u0004\bE\u0010FR\"\u0010N\u001a\u00020H8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bI\u0010K\"\u0004\bL\u0010MR\"\u0010P\u001a\u00020H8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010J\u001a\u0004\bB\u0010K\"\u0004\bO\u0010MR$\u0010W\u001a\u0004\u0018\u00010Q8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\b&\u0010T\"\u0004\bU\u0010VR$\u0010\\\u001a\u0004\u0018\u00010H8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010X\u001a\u0004\bR\u0010Y\"\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Lcom/facebook/fresco/vito/options/DecodedImageOptions$Builder;", "T", "Lcom/facebook/fresco/vito/options/EncodedImageOptions$Builder;", "<init>", "()V", "Lcom/facebook/imagepipeline/common/ResizeOptions;", "oOOooşoOOooವş", "Lcom/facebook/imagepipeline/common/ResizeOptions;", "O0oOoųO0oOoৈų", "()Lcom/facebook/imagepipeline/common/ResizeOptions;", "setResizeOptions$options_release", "(Lcom/facebook/imagepipeline/common/ResizeOptions;)V", "resizeOptions", "Lcom/facebook/imagepipeline/core/DownsampleMode;", "O000oŠO000o͗Š", "Lcom/facebook/imagepipeline/core/DownsampleMode;", "O0OooūO0Oooېū", "()Lcom/facebook/imagepipeline/core/DownsampleMode;", "setDownsampleOverride$options_release", "(Lcom/facebook/imagepipeline/core/DownsampleMode;)V", "downsampleOverride", "Lcom/facebook/imagepipeline/common/RotationOptions;", "O00ooťO00ooӂť", "Lcom/facebook/imagepipeline/common/RotationOptions;", "O0oo0ŴO0oo0ဉŴ", "()Lcom/facebook/imagepipeline/common/RotationOptions;", "setRotationOptions$options_release", "(Lcom/facebook/imagepipeline/common/RotationOptions;)V", "rotationOptions", "LoOooǭoOooୢǭ/oOoooĚoOoooюĚ;", "O0O0oŦO0O0oࢼŦ", "LoOooǭoOooୢǭ/oOoooĚoOoooюĚ;", "O0oO0űO0oO0ƙű", "()LoOooǭoOooୢǭ/oOoooĚoOoooюĚ;", "setPostprocessor$options_release", "(LoOooǭoOooୢǭ/oOoooĚoOoooюĚ;)V", "postprocessor", "LoOOOOǡoOOOOՔǡ/oOoooĚoOoooюĚ;", "O0OOoŨO0OOoચŨ", "LoOOOOǡoOOOOՔǡ/oOoooĚoOoooюĚ;", "O0o00ŬO0o00̹Ŭ", "()LoOOOOǡoOOOOՔǡ/oOoooĚoOoooюĚ;", "setImageDecodeOptions$options_release", "(LoOOOOǡoOOOOՔǡ/oOoooĚoOoooюĚ;)V", "imageDecodeOptions", "Lcom/facebook/fresco/vito/options/RoundingOptions;", "O0Oo0ũO0Oo0ಒũ", "Lcom/facebook/fresco/vito/options/RoundingOptions;", "O0ooŵO0ooॷŵ", "()Lcom/facebook/fresco/vito/options/RoundingOptions;", "setRoundingOptions$options_release", "(Lcom/facebook/fresco/vito/options/RoundingOptions;)V", "roundingOptions", "Lcom/facebook/fresco/vito/options/BorderOptions;", "Lcom/facebook/fresco/vito/options/BorderOptions;", "()Lcom/facebook/fresco/vito/options/BorderOptions;", "setBorderOptions$options_release", "(Lcom/facebook/fresco/vito/options/BorderOptions;)V", "borderOptions", "LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "()LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "setActualImageScaleType$options_release", "(LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;)V", "actualImageScaleType", "Landroid/graphics/PointF;", "O0o0OŮO0o0OࢎŮ", "Landroid/graphics/PointF;", "()Landroid/graphics/PointF;", "setActualFocusPoint$options_release", "(Landroid/graphics/PointF;)V", "actualFocusPoint", "", "O0o0oůO0o0oͻů", "Z", "()Z", "setLocalThumbnailPreviewsEnabled$options_release", "(Z)V", "localThumbnailPreviewsEnabled", "setLoadThumbnailOnly$options_release", "loadThumbnailOnly", "Landroid/graphics/Bitmap$Config;", "O0oOOŲO0oOOࢲŲ", "Landroid/graphics/Bitmap$Config;", "()Landroid/graphics/Bitmap$Config;", "setBitmapConfig$options_release", "(Landroid/graphics/Bitmap$Config;)V", "bitmapConfig", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setProgressiveDecodingEnabled$options_release", "(Ljava/lang/Boolean;)V", "progressiveDecodingEnabled", "options_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDecodedImageOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DecodedImageOptions.kt\ncom/facebook/fresco/vito/options/DecodedImageOptions$Builder\n*L\n1#1,205:1\n200#1,2:206\n200#1,2:208\n200#1,2:210\n200#1,2:212\n200#1,2:214\n200#1,2:216\n200#1,2:218\n200#1,2:220\n200#1,2:222\n200#1,2:224\n200#1,2:226\n200#1,2:228\n200#1,2:230\n*S KotlinDebug\n*F\n+ 1 DecodedImageOptions.kt\ncom/facebook/fresco/vito/options/DecodedImageOptions$Builder\n*L\n134#1:206,2\n142#1:208,2\n146#1:210,2\n150#1:212,2\n154#1:214,2\n164#1:216,2\n168#1:218,2\n170#1:220,2\n175#1:222,2\n183#1:224,2\n187#1:226,2\n191#1:228,2\n193#1:230,2\n*E\n"})
    public static class Builder<T extends Builder<T>> extends EncodedImageOptions.Builder<T> {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
        public DownsampleMode downsampleOverride;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
        public RotationOptions rotationOptions;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
        public InterfaceC6543oOooooOooo postprocessor;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
        public C6521oOooooOooo imageDecodeOptions;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
        public RoundingOptions roundingOptions;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
        public BorderOptions borderOptions;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from kotlin metadata */
        public InterfaceC6486O0OooO0Ooo actualImageScaleType;

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from kotlin metadata */
        public PointF actualFocusPoint;

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and from kotlin metadata */
        public boolean localThumbnailPreviewsEnabled;

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and from kotlin metadata */
        public boolean loadThumbnailOnly;

        /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters and from kotlin metadata */
        public Bitmap.Config bitmapConfig;

        /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters and from kotlin metadata */
        public Boolean progressiveDecodingEnabled;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
        public ResizeOptions resizeOptions;

        public Builder() {
            InterfaceC6486O0OooO0Ooo CENTER_CROP = InterfaceC6486O0OooO0Ooo.f17963O0Oo0O0Oo0;
            Intrinsics.checkNotNullExpressionValue(CENTER_CROP, "CENTER_CROP");
            this.actualImageScaleType = CENTER_CROP;
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from getter */
        public final PointF getActualFocusPoint() {
            return this.actualFocusPoint;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from getter */
        public final InterfaceC6486O0OooO0Ooo getActualImageScaleType() {
            return this.actualImageScaleType;
        }

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from getter */
        public final Bitmap.Config getBitmapConfig() {
            return this.bitmapConfig;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from getter */
        public final BorderOptions getBorderOptions() {
            return this.borderOptions;
        }

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from getter */
        public final DownsampleMode getDownsampleOverride() {
            return this.downsampleOverride;
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from getter */
        public final C6521oOooooOooo getImageDecodeOptions() {
            return this.imageDecodeOptions;
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from getter */
        public final boolean getLoadThumbnailOnly() {
            return this.loadThumbnailOnly;
        }

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and from getter */
        public final boolean getLocalThumbnailPreviewsEnabled() {
            return this.localThumbnailPreviewsEnabled;
        }

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and from getter */
        public final InterfaceC6543oOooooOooo getPostprocessor() {
            return this.postprocessor;
        }

        /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters and from getter */
        public final Boolean getProgressiveDecodingEnabled() {
            return this.progressiveDecodingEnabled;
        }

        /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters and from getter */
        public final ResizeOptions getResizeOptions() {
            return this.resizeOptions;
        }

        /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and from getter */
        public final RotationOptions getRotationOptions() {
            return this.rotationOptions;
        }

        /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and from getter */
        public final RoundingOptions getRoundingOptions() {
            return this.roundingOptions;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DecodedImageOptions(Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.resizeOptions = builder.getResizeOptions();
        this.downsampleOverride = builder.getDownsampleOverride();
        this.rotationOptions = builder.getRotationOptions();
        this.postprocessor = builder.getPostprocessor();
        this.imageDecodeOptions = builder.getImageDecodeOptions();
        this.roundingOptions = builder.getRoundingOptions();
        this.borderOptions = builder.getBorderOptions();
        this.actualImageScaleType = builder.getActualImageScaleType();
        this.actualImageFocusPoint = builder.getActualFocusPoint();
        this.mLocalThumbnailPreviewsEnabled = builder.getLocalThumbnailPreviewsEnabled();
        this.loadThumbnailOnly = builder.getLoadThumbnailOnly();
        this.bitmapConfig = builder.getBitmapConfig();
        this.isProgressiveDecodingEnabled = builder.getProgressiveDecodingEnabled();
    }

    @Override // com.facebook.fresco.vito.options.EncodedImageOptions
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.areEqual(getClass(), other.getClass())) {
            return false;
        }
        return m7408oOoOoOoO((DecodedImageOptions) other);
    }

    @Override // com.facebook.fresco.vito.options.EncodedImageOptions
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        ResizeOptions resizeOptions = this.resizeOptions;
        int iHashCode2 = (iHashCode + (resizeOptions != null ? resizeOptions.hashCode() : 0)) * 31;
        DownsampleMode downsampleMode = this.downsampleOverride;
        int iHashCode3 = (iHashCode2 + (downsampleMode != null ? downsampleMode.hashCode() : 0)) * 31;
        RotationOptions rotationOptions = this.rotationOptions;
        int iHashCode4 = (iHashCode3 + (rotationOptions != null ? rotationOptions.hashCode() : 0)) * 31;
        InterfaceC6543oOooooOooo interfaceC6543oOooooOooo = this.postprocessor;
        int iHashCode5 = (iHashCode4 + (interfaceC6543oOooooOooo != null ? interfaceC6543oOooooOooo.hashCode() : 0)) * 31;
        C6521oOooooOooo c6521oOooooOooo = this.imageDecodeOptions;
        int iHashCode6 = (iHashCode5 + (c6521oOooooOooo != null ? c6521oOooooOooo.hashCode() : 0)) * 31;
        RoundingOptions roundingOptions = this.roundingOptions;
        int iHashCode7 = (iHashCode6 + (roundingOptions != null ? roundingOptions.hashCode() : 0)) * 31;
        BorderOptions borderOptions = this.borderOptions;
        int iHashCode8 = (((iHashCode7 + (borderOptions != null ? borderOptions.hashCode() : 0)) * 31) + this.actualImageScaleType.hashCode()) * 31;
        PointF pointF = this.actualImageFocusPoint;
        int iHashCode9 = (((((iHashCode8 + (pointF != null ? pointF.hashCode() : 0)) * 31) + (this.mLocalThumbnailPreviewsEnabled ? 1 : 0)) * 31) + (this.loadThumbnailOnly ? 1 : 0)) * 31;
        Bitmap.Config config = this.bitmapConfig;
        int iHashCode10 = (iHashCode9 + (config != null ? config.hashCode() : 0)) * 31;
        Boolean bool = this.isProgressiveDecodingEnabled;
        return iHashCode10 + (bool != null ? bool.hashCode() : 0);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m7408oOoOoOoO(DecodedImageOptions other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (O0OOoO0OOo.m17018oOooOoOooO(this.resizeOptions, other.resizeOptions) && O0OOoO0OOo.m17018oOooOoOooO(this.downsampleOverride, other.downsampleOverride) && O0OOoO0OOo.m17018oOooOoOooO(this.rotationOptions, other.rotationOptions) && O0OOoO0OOo.m17018oOooOoOooO(this.postprocessor, other.postprocessor) && O0OOoO0OOo.m17018oOooOoOooO(this.imageDecodeOptions, other.imageDecodeOptions) && O0OOoO0OOo.m17018oOooOoOooO(this.roundingOptions, other.roundingOptions) && O0OOoO0OOo.m17018oOooOoOooO(this.borderOptions, other.borderOptions) && O0OOoO0OOo.m17018oOooOoOooO(this.actualImageScaleType, other.actualImageScaleType) && O0OOoO0OOo.m17018oOooOoOooO(this.actualImageFocusPoint, other.actualImageFocusPoint) && this.mLocalThumbnailPreviewsEnabled == other.mLocalThumbnailPreviewsEnabled && this.loadThumbnailOnly == other.loadThumbnailOnly && this.isProgressiveDecodingEnabled == other.isProgressiveDecodingEnabled && O0OOoO0OOo.m17018oOooOoOooO(this.bitmapConfig, other.bitmapConfig)) {
            return m7423oOooOoOooO(other);
        }
        return false;
    }

    @Override // com.facebook.fresco.vito.options.EncodedImageOptions
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public O0OOoO0OOo.oOooOoOooO mo7409oOooooOooo() {
        O0OOoO0OOo.oOooOoOooO ooooooooooM17024oOooooOooo = super.mo7409oOooooOooo().m17024oOooooOooo("resizeOptions", this.resizeOptions).m17024oOooooOooo("downsampleOverride", this.downsampleOverride).m17024oOooooOooo("rotationOptions", this.rotationOptions).m17024oOooooOooo("postprocessor", this.postprocessor).m17024oOooooOooo("imageDecodeOptions", this.imageDecodeOptions).m17024oOooooOooo("roundingOptions", this.roundingOptions).m17024oOooooOooo("borderOptions", this.borderOptions).m17024oOooooOooo("actualImageScaleType", this.actualImageScaleType).m17024oOooooOooo("actualImageFocusPoint", this.actualImageFocusPoint).m17022oOoOoOoO("localThumbnailPreviewsEnabled", this.mLocalThumbnailPreviewsEnabled).m17022oOoOoOoO("loadThumbnailOnly", this.loadThumbnailOnly).m17024oOooooOooo("bitmapConfig", this.bitmapConfig).m17024oOooooOooo("progressiveRenderingEnabled", this.isProgressiveDecodingEnabled);
        Intrinsics.checkNotNullExpressionValue(ooooooooooM17024oOooooOooo, "add(...)");
        return ooooooooooM17024oOooooOooo;
    }

    @Override // com.facebook.fresco.vito.options.EncodedImageOptions
    public String toString() {
        return "DecodedImageOptions{" + mo7409oOooooOooo() + "}";
    }
}
