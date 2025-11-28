package com.facebook.fresco.vito.options;

import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import com.facebook.fresco.vito.options.DecodedImageOptions;
import com.facebook.imagepipeline.common.Priority;
import com.thinkup.expressad.advanced.js.NativeAdvancedJsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p215o0o0Oo0o0O.O0OOoO0OOo;
import p242oO0OOoO0OO.InterfaceC6486O0OooO0Ooo;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 o2\u00020\u0001:\u0002poB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u000b8GX\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u000b8GX\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010(\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010.\u001a\u0004\u0018\u00010)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u00103\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u00106\u001a\u00020\u000b8GX\u0087\u0004¢\u0006\f\n\u0004\b4\u0010\u001a\u001a\u0004\b5\u0010\rR\u0019\u00109\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b7\u0010\u001f\u001a\u0004\b8\u0010!R\u0019\u0010<\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b:\u0010%\u001a\u0004\b;\u0010'R\u001c\u0010?\u001a\u0004\u0018\u00010\u000b8GX\u0087\u0004¢\u0006\f\n\u0004\b=\u0010\u0015\u001a\u0004\b>\u0010\u0017R\u001a\u0010B\u001a\u00020\u000b8GX\u0087\u0004¢\u0006\f\n\u0004\b@\u0010\u001a\u001a\u0004\bA\u0010\rR\u0019\u0010E\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\bC\u0010%\u001a\u0004\bD\u0010'R\u0019\u0010H\u001a\u0004\u0018\u00010)8\u0006¢\u0006\f\n\u0004\bF\u0010+\u001a\u0004\bG\u0010-R\u0019\u0010K\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bI\u0010\u001f\u001a\u0004\bJ\u0010!R\u0017\u0010N\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bL\u00100\u001a\u0004\bM\u00102R\u0019\u0010T\u001a\u0004\u0018\u00010O8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001a\u0010W\u001a\u00020\u000b8GX\u0087\u0004¢\u0006\f\n\u0004\bU\u0010\u001a\u001a\u0004\bV\u0010\rR\u0019\u0010Z\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bX\u0010\u001f\u001a\u0004\bY\u0010!R\u0019\u0010]\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b[\u0010\u001f\u001a\u0004\b\\\u0010!R\u0014\u0010_\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u00100R\u0017\u0010b\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b`\u0010\u001a\u001a\u0004\ba\u0010\rR\u0014\u0010d\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u00100R\u0014\u0010f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u00100R\u0017\u0010h\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bg\u00100\u001a\u0004\bh\u00102R\u0019\u0010n\u001a\u0004\u0018\u00010i8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m¨\u0006q"}, d2 = {"Lcom/facebook/fresco/vito/options/ImageOptions;", "Lcom/facebook/fresco/vito/options/DecodedImageOptions;", "Lcom/facebook/fresco/vito/options/ImageOptions$Builder;", "builder", "<init>", "(Lcom/facebook/fresco/vito/options/ImageOptions$Builder;)V", "", "otherObject", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lo0o0Oƾo0o0Oĉƾ/O0OOoŨO0OOoચŨ$oOooOęoOooOၑę;", "oOoooĚoOoooюĚ", "()Lo0o0Oƾo0o0Oĉƾ/O0OOoŨO0OOoચŨ$oOooOęoOooOၑę;", "O0oo0ŴO0oo0ဉŴ", "Ljava/lang/Integer;", "getPlaceholderColor", "()Ljava/lang/Integer;", "placeholderColor", "O0ooŵO0ooॷŵ", "I", "getPlaceholderRes", "placeholderRes", "Landroid/graphics/drawable/Drawable;", "O0oooŷO0oooـŷ", "Landroid/graphics/drawable/Drawable;", "getPlaceholderDrawable", "()Landroid/graphics/drawable/Drawable;", "placeholderDrawable", "LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "OOOoźOOOoօź", "LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "getPlaceholderScaleType", "()LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "placeholderScaleType", "Landroid/graphics/PointF;", "OOo0ŻOOo0૭Ż", "Landroid/graphics/PointF;", "getPlaceholderFocusPoint", "()Landroid/graphics/PointF;", "placeholderFocusPoint", "OOoOŽOOoOࣗŽ", "Z", "getPlaceholderApplyRoundingOptions", "()Z", "placeholderApplyRoundingOptions", "Oo00oƀOo00oરƀ", "getProgressRes", "progressRes", "Oo0OOƂOo0OOஐƂ", "getProgressDrawable", "progressDrawable", "Oo0OoƃOo0Oo෦ƃ", "getProgressScaleType", "progressScaleType", "Oo0o0ƄOo0o0కƄ", "getErrorColor", "errorColor", "Oo0oOƆOo0oOࡂƆ", "getErrorRes", "errorRes", "OoO0ƊOoO0јƊ", "getErrorScaleType", "errorScaleType", "OoO0oƋOoO0oǯƋ", "getErrorFocusPoint", "errorFocusPoint", "OoO0OƌOoO0Oҏƌ", "getErrorDrawable", "errorDrawable", "OoOO0ƏOoOO0ҞƏ", "getErrorApplyRoundingOptions", "errorApplyRoundingOptions", "Landroid/graphics/ColorFilter;", "OoOoƒOoOoतƒ", "Landroid/graphics/ColorFilter;", "getActualImageColorFilter", "()Landroid/graphics/ColorFilter;", "actualImageColorFilter", "OoOoOƓOoOoOಢƓ", "getOverlayRes", "overlayRes", "OoOooƔOoOooғƔ", "getOverlayDrawable", "overlayDrawable", "Ooo00ƕOoo00ชƕ", "getBackgroundDrawable", "backgroundDrawable", "Ooo0OƗOoo0OઘƗ", "_resizeToViewport", "Ooo0oƘOoo0oฑƘ", "getFadeDurationMs", "fadeDurationMs", "OooOoƛOooOo߰ƛ", "_autoPlay", "Oooo0ƜOooo0भƜ", "_autoStop", "OoooƝOoooैƝ", "isPerfMediaRemountInstrumentationFix", "Lcom/facebook/fresco/vito/options/ImageOptionsDrawableFactory;", "OooooƞOooooלƞ", "Lcom/facebook/fresco/vito/options/ImageOptionsDrawableFactory;", "getCustomDrawableFactory", "()Lcom/facebook/fresco/vito/options/ImageOptionsDrawableFactory;", "customDrawableFactory", "Companion", "Builder", "options_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ImageOptions extends DecodedImageOptions {

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public static ImageOptions f8830OoooOOoooO;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and from kotlin metadata */
    public final Integer placeholderColor;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters and from kotlin metadata */
    public final Drawable placeholderDrawable;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and from kotlin metadata */
    public final int placeholderRes;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC6486O0OooO0Ooo placeholderScaleType;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters and from kotlin metadata */
    public final PointF placeholderFocusPoint;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters and from kotlin metadata */
    public final boolean placeholderApplyRoundingOptions;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters and from kotlin metadata */
    public final int progressRes;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters and from kotlin metadata */
    public final Drawable progressDrawable;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC6486O0OooO0Ooo progressScaleType;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters and from kotlin metadata */
    public final Integer errorColor;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters and from kotlin metadata */
    public final int errorRes;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters and from kotlin metadata */
    public final Drawable errorDrawable;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters and from kotlin metadata */
    public final PointF errorFocusPoint;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC6486O0OooO0Ooo errorScaleType;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters and from kotlin metadata */
    public final boolean errorApplyRoundingOptions;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters and from kotlin metadata */
    public final int overlayRes;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters and from kotlin metadata */
    public final Drawable overlayDrawable;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters and from kotlin metadata */
    public final ColorFilter actualImageColorFilter;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters and from kotlin metadata */
    public final Drawable backgroundDrawable;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters and from kotlin metadata */
    public final boolean _resizeToViewport;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters and from kotlin metadata */
    public final int fadeDurationMs;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters and from kotlin metadata */
    public final boolean _autoPlay;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters and from kotlin metadata */
    public final boolean _autoStop;

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters and from kotlin metadata */
    public final ImageOptionsDrawableFactory customDrawableFactory;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters and from kotlin metadata */
    public final boolean isPerfMediaRemountInstrumentationFix;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0010¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010$\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010*\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00102\u001a\u0004\u0018\u00010+8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010>\u001a\u00020\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0018\u001a\u0004\b<\u0010\u001a\"\u0004\b=\u0010\u001cR$\u0010B\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b?\u0010\u001f\u001a\u0004\b@\u0010!\"\u0004\bA\u0010#R$\u0010F\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bC\u0010%\u001a\u0004\bD\u0010'\"\u0004\bE\u0010)R$\u0010J\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bG\u0010\u0011\u001a\u0004\bH\u0010\u0013\"\u0004\bI\u0010\u0015R\"\u0010M\u001a\u00020\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\bH\u0010\u0018\u001a\u0004\bK\u0010\u001a\"\u0004\bL\u0010\u001cR$\u0010Q\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bN\u0010%\u001a\u0004\bO\u0010'\"\u0004\bP\u0010)R$\u0010T\u001a\u0004\u0018\u00010+8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010-\u001a\u0004\bR\u0010/\"\u0004\bS\u00101R$\u0010V\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010\u001f\u001a\u0004\bN\u0010!\"\u0004\bU\u0010#R\"\u0010X\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u00105\u001a\u0004\bG\u00107\"\u0004\bW\u00109R$\u0010_\u001a\u0004\u0018\u00010Y8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b,\u0010\\\"\u0004\b]\u0010^R\"\u0010c\u001a\u00020\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b`\u0010\u0018\u001a\u0004\ba\u0010\u001a\"\u0004\bb\u0010\u001cR$\u0010e\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\ba\u0010\u001f\u001a\u0004\b`\u0010!\"\u0004\bd\u0010#R$\u0010h\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bf\u0010\u001f\u001a\u0004\b?\u0010!\"\u0004\bg\u0010#R\"\u0010k\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u00105\u001a\u0004\bi\u00107\"\u0004\bj\u00109R\"\u0010m\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u00105\u001a\u0004\b4\u00107\"\u0004\bl\u00109R\"\u0010o\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u00105\u001a\u0004\b;\u00107\"\u0004\bn\u00109R\"\u0010q\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u00105\u001a\u0004\bf\u00107\"\u0004\bp\u00109R\"\u0010s\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0018\u001a\u0004\bZ\u0010\u001a\"\u0004\br\u0010\u001cR$\u0010y\u001a\u0004\u0018\u00010t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010u\u001a\u0004\bC\u0010v\"\u0004\bw\u0010x¨\u0006z"}, d2 = {"Lcom/facebook/fresco/vito/options/ImageOptions$Builder;", "Lcom/facebook/fresco/vito/options/DecodedImageOptions$Builder;", "<init>", "()V", "LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "placeholderScaleType", "o000oƣo000o০ƣ", "(LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;)Lcom/facebook/fresco/vito/options/ImageOptions$Builder;", "errorScaleType", "OOOoźOOOoօź", "progressScaleType", "o00O0ƥo00O0υƥ", "Lcom/facebook/fresco/vito/options/ImageOptions;", "O0oooŷO0oooـŷ", "()Lcom/facebook/fresco/vito/options/ImageOptions;", "", "O0oo0ŴO0oo0ဉŴ", "Ljava/lang/Integer;", "Ooo0oƘOoo0oฑƘ", "()Ljava/lang/Integer;", "set_placeholderColor$options_release", "(Ljava/lang/Integer;)V", "_placeholderColor", "O0ooŵO0ooॷŵ", "I", "OoooƝOoooैƝ", "()I", "set_placeholderRes$options_release", "(I)V", "_placeholderRes", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "OooOoƛOooOo߰ƛ", "()Landroid/graphics/drawable/Drawable;", "set_placeholderDrawable$options_release", "(Landroid/graphics/drawable/Drawable;)V", "_placeholderDrawable", "LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "OooooƞOooooלƞ", "()LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "set_placeholderScaleType$options_release", "(LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;)V", "_placeholderScaleType", "Landroid/graphics/PointF;", "OOo0ŻOOo0૭Ż", "Landroid/graphics/PointF;", "Oooo0ƜOooo0भƜ", "()Landroid/graphics/PointF;", "set_placeholderFocusPoint$options_release", "(Landroid/graphics/PointF;)V", "_placeholderFocusPoint", "", "OOoOŽOOoOࣗŽ", "Z", "Ooo0OƗOoo0OઘƗ", "()Z", "set_placeholderApplyRoundingOptions$options_release", "(Z)V", "_placeholderApplyRoundingOptions", "Oo00oƀOo00oરƀ", "o0000Ơo0000ୋƠ", "set_progressRes$options_release", "_progressRes", "Oo0OOƂOo0OOஐƂ", "OoooOƟOoooOˡƟ", "set_progressDrawable$options_release", "_progressDrawable", "Oo0OoƃOo0Oo෦ƃ", "o000ơo000ࠦơ", "set_progressScaleType$options_release", "_progressScaleType", "Oo0o0ƄOo0o0కƄ", "Oo0oOƆOo0oOࡂƆ", "set_errorColor$options_release", "_errorColor", "OoO0OƌOoO0Oҏƌ", "set_errorRes$options_release", "_errorRes", "OoO0ƊOoO0јƊ", "OoOO0ƏOoOO0ҞƏ", "set_errorScaleType$options_release", "_errorScaleType", "OoO0oƋOoO0oǯƋ", "set_errorFocusPoint$options_release", "_errorFocusPoint", "set_errorDrawable$options_release", "_errorDrawable", "set_errorApplyRoundingOptions$options_release", "_errorApplyRoundingOptions", "Landroid/graphics/ColorFilter;", "OoOoƒOoOoतƒ", "Landroid/graphics/ColorFilter;", "()Landroid/graphics/ColorFilter;", "set_actualImageColorFilter$options_release", "(Landroid/graphics/ColorFilter;)V", "_actualImageColorFilter", "OoOoOƓOoOoOಢƓ", "OoOooƔOoOooғƔ", "set_overlayRes$options_release", "_overlayRes", "set_overlayDrawable$options_release", "_overlayDrawable", "Ooo00ƕOoo00ชƕ", "set_backgroundDrawable$options_release", "_backgroundDrawable", "o000OƢo000OཱƢ", "set_resizeToViewport$options_release", "_resizeToViewport", "set_autoPlay$options_release", "_autoPlay", "set_autoStop$options_release", "_autoStop", "set_perfMediaRemountInstrumentationFix$options_release", "_perfMediaRemountInstrumentationFix", "set_fadeDurationMs$options_release", "_fadeDurationMs", "Lcom/facebook/fresco/vito/options/ImageOptionsDrawableFactory;", "Lcom/facebook/fresco/vito/options/ImageOptionsDrawableFactory;", "()Lcom/facebook/fresco/vito/options/ImageOptionsDrawableFactory;", "set_customDrawableFactory$options_release", "(Lcom/facebook/fresco/vito/options/ImageOptionsDrawableFactory;)V", "_customDrawableFactory", "options_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageOptions.kt\ncom/facebook/fresco/vito/options/ImageOptions$Builder\n*L\n1#1,475:1\n449#1,2:476\n449#1,2:478\n449#1,2:480\n449#1,2:482\n449#1,2:484\n449#1,2:486\n449#1,2:488\n449#1,2:490\n449#1,2:492\n449#1,2:494\n449#1,2:496\n449#1,2:498\n449#1,2:500\n449#1,2:502\n449#1,2:504\n449#1,2:506\n449#1,2:508\n449#1,2:510\n449#1,2:512\n449#1,2:514\n449#1,2:516\n449#1,2:518\n449#1,2:520\n449#1,2:522\n449#1,2:524\n449#1,2:526\n449#1,2:528\n449#1,2:530\n449#1,2:532\n*S KotlinDebug\n*F\n+ 1 ImageOptions.kt\ncom/facebook/fresco/vito/options/ImageOptions$Builder\n*L\n280#1:476,2\n289#1:478,2\n296#1:480,2\n302#1:482,2\n311#1:484,2\n318#1:486,2\n322#1:488,2\n327#1:490,2\n331#1:492,2\n337#1:494,2\n343#1:496,2\n347#1:498,2\n351#1:500,2\n357#1:502,2\n361#1:504,2\n364#1:506,2\n369#1:508,2\n374#1:510,2\n379#1:512,2\n383#1:514,2\n388#1:516,2\n393#1:518,2\n395#1:520,2\n404#1:522,2\n411#1:524,2\n413#1:526,2\n424#1:528,2\n433#1:530,2\n442#1:532,2\n*E\n"})
    public static final class Builder extends DecodedImageOptions.Builder<Builder> {

        /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and from kotlin metadata */
        public Integer _placeholderColor;

        /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters and from kotlin metadata */
        public Drawable _placeholderDrawable;

        /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and from kotlin metadata */
        public int _placeholderRes;

        /* renamed from: OOOoźOOOoօź, reason: contains not printable characters and from kotlin metadata */
        public InterfaceC6486O0OooO0Ooo _placeholderScaleType;

        /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters and from kotlin metadata */
        public PointF _placeholderFocusPoint;

        /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters and from kotlin metadata */
        public boolean _placeholderApplyRoundingOptions;

        /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters and from kotlin metadata */
        public int _progressRes;

        /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters and from kotlin metadata */
        public Drawable _progressDrawable;

        /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters and from kotlin metadata */
        public InterfaceC6486O0OooO0Ooo _progressScaleType;

        /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters and from kotlin metadata */
        public Integer _errorColor;

        /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters and from kotlin metadata */
        public int _errorRes;

        /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters and from kotlin metadata */
        public Drawable _errorDrawable;

        /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters and from kotlin metadata */
        public PointF _errorFocusPoint;

        /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters and from kotlin metadata */
        public InterfaceC6486O0OooO0Ooo _errorScaleType;

        /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters and from kotlin metadata */
        public boolean _errorApplyRoundingOptions;

        /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters and from kotlin metadata */
        public int _overlayRes;

        /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters and from kotlin metadata */
        public Drawable _overlayDrawable;

        /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters and from kotlin metadata */
        public ColorFilter _actualImageColorFilter;

        /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters and from kotlin metadata */
        public Drawable _backgroundDrawable;

        /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters and from kotlin metadata */
        public boolean _resizeToViewport;

        /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters and from kotlin metadata */
        public boolean _autoPlay;

        /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters and from kotlin metadata */
        public boolean _autoStop = true;

        /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters and from kotlin metadata */
        public boolean _perfMediaRemountInstrumentationFix;

        /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters and from kotlin metadata */
        public ImageOptionsDrawableFactory _customDrawableFactory;

        /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters and from kotlin metadata */
        public int _fadeDurationMs;

        /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
        public ImageOptions m7429O0oooO0ooo() {
            return new ImageOptions(this);
        }

        /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
        public final Builder m7430OOOoOOOo(InterfaceC6486O0OooO0Ooo errorScaleType) {
            this._errorScaleType = errorScaleType;
            return this;
        }

        /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters and from getter */
        public final ColorFilter get_actualImageColorFilter() {
            return this._actualImageColorFilter;
        }

        /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters and from getter */
        public final boolean get_autoPlay() {
            return this._autoPlay;
        }

        /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters and from getter */
        public final boolean get_autoStop() {
            return this._autoStop;
        }

        /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters and from getter */
        public final Drawable get_backgroundDrawable() {
            return this._backgroundDrawable;
        }

        /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters and from getter */
        public final ImageOptionsDrawableFactory get_customDrawableFactory() {
            return this._customDrawableFactory;
        }

        /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters and from getter */
        public final boolean get_errorApplyRoundingOptions() {
            return this._errorApplyRoundingOptions;
        }

        /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters and from getter */
        public final Integer get_errorColor() {
            return this._errorColor;
        }

        /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters and from getter */
        public final int get_errorRes() {
            return this._errorRes;
        }

        /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters and from getter */
        public final PointF get_errorFocusPoint() {
            return this._errorFocusPoint;
        }

        /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters and from getter */
        public final Drawable get_errorDrawable() {
            return this._errorDrawable;
        }

        /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters and from getter */
        public final InterfaceC6486O0OooO0Ooo get_errorScaleType() {
            return this._errorScaleType;
        }

        /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters and from getter */
        public final Drawable get_overlayDrawable() {
            return this._overlayDrawable;
        }

        /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters and from getter */
        public final int get_overlayRes() {
            return this._overlayRes;
        }

        /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters and from getter */
        public final int get_fadeDurationMs() {
            return this._fadeDurationMs;
        }

        /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters and from getter */
        public final boolean get_perfMediaRemountInstrumentationFix() {
            return this._perfMediaRemountInstrumentationFix;
        }

        /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters and from getter */
        public final boolean get_placeholderApplyRoundingOptions() {
            return this._placeholderApplyRoundingOptions;
        }

        /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters and from getter */
        public final Integer get_placeholderColor() {
            return this._placeholderColor;
        }

        /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters and from getter */
        public final Drawable get_placeholderDrawable() {
            return this._placeholderDrawable;
        }

        /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters and from getter */
        public final PointF get_placeholderFocusPoint() {
            return this._placeholderFocusPoint;
        }

        /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters and from getter */
        public final Drawable get_progressDrawable() {
            return this._progressDrawable;
        }

        /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters and from getter */
        public final InterfaceC6486O0OooO0Ooo get_placeholderScaleType() {
            return this._placeholderScaleType;
        }

        /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters and from getter */
        public final int get_placeholderRes() {
            return this._placeholderRes;
        }

        /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters and from getter */
        public final int get_progressRes() {
            return this._progressRes;
        }

        /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters and from getter */
        public final boolean get_resizeToViewport() {
            return this._resizeToViewport;
        }

        /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
        public final Builder m7455o000oo000o(InterfaceC6486O0OooO0Ooo placeholderScaleType) {
            this._placeholderScaleType = placeholderScaleType;
            return this;
        }

        /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters and from getter */
        public final InterfaceC6486O0OooO0Ooo get_progressScaleType() {
            return this._progressScaleType;
        }

        /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
        public final Builder m7457o00O0o00O0(InterfaceC6486O0OooO0Ooo progressScaleType) {
            this._progressScaleType = progressScaleType;
            return this;
        }
    }

    static {
        Builder builder = new Builder();
        InterfaceC6486O0OooO0Ooo interfaceC6486O0OooO0Ooo = InterfaceC6486O0OooO0Ooo.f17962O0OOoO0OOo;
        f8830OoooOOoooO = ((Builder) builder.m7455o000oo000o(interfaceC6486O0OooO0Ooo).m7457o00O0o00O0(interfaceC6486O0OooO0Ooo).m7430OOOoOOOo(interfaceC6486O0OooO0Ooo).m7424O000oO000o(Priority.f8993O00ooO00oo)).m7429O0oooO0ooo();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageOptions(Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.placeholderColor = builder.get_placeholderColor();
        this.placeholderRes = builder.get_placeholderRes();
        this.placeholderDrawable = builder.get_placeholderDrawable();
        this.placeholderScaleType = builder.get_placeholderScaleType();
        this.placeholderFocusPoint = builder.get_placeholderFocusPoint();
        this.placeholderApplyRoundingOptions = builder.get_placeholderApplyRoundingOptions();
        this.progressRes = builder.get_progressRes();
        this.progressDrawable = builder.get_progressDrawable();
        this.progressScaleType = builder.get_progressScaleType();
        this.errorColor = builder.get_errorColor();
        this.errorRes = builder.get_errorRes();
        this.errorScaleType = builder.get_errorScaleType();
        this.errorFocusPoint = builder.get_errorFocusPoint();
        this.errorDrawable = builder.get_errorDrawable();
        this.errorApplyRoundingOptions = builder.get_errorApplyRoundingOptions();
        this.actualImageColorFilter = builder.get_actualImageColorFilter();
        this.overlayRes = builder.get_overlayRes();
        this.overlayDrawable = builder.get_overlayDrawable();
        this.backgroundDrawable = builder.get_backgroundDrawable();
        this._resizeToViewport = builder.get_resizeToViewport();
        this.fadeDurationMs = builder.get_fadeDurationMs();
        this._autoPlay = builder.get_autoPlay();
        this._autoStop = builder.get_autoStop();
        this.isPerfMediaRemountInstrumentationFix = builder.get_perfMediaRemountInstrumentationFix();
        this.customDrawableFactory = builder.get_customDrawableFactory();
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01a4, code lost:
    
        if (r3.errorDrawable == r4.errorDrawable) goto L112;
     */
    @Override // com.facebook.fresco.vito.options.DecodedImageOptions, com.facebook.fresco.vito.options.EncodedImageOptions
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r4) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.fresco.vito.options.ImageOptions.equals(java.lang.Object):boolean");
    }

    @Override // com.facebook.fresco.vito.options.DecodedImageOptions, com.facebook.fresco.vito.options.EncodedImageOptions
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        Integer num = this.placeholderColor;
        int iIntValue = (((iHashCode + (num != null ? num.intValue() : 0)) * 31) + this.placeholderRes) * 31;
        Drawable drawable = this.placeholderDrawable;
        int iHashCode2 = (iIntValue + (drawable != null ? drawable.hashCode() : 0)) * 31;
        InterfaceC6486O0OooO0Ooo interfaceC6486O0OooO0Ooo = this.placeholderScaleType;
        int iHashCode3 = (iHashCode2 + (interfaceC6486O0OooO0Ooo != null ? interfaceC6486O0OooO0Ooo.hashCode() : 0)) * 31;
        PointF pointF = this.placeholderFocusPoint;
        int iHashCode4 = (((iHashCode3 + (pointF != null ? pointF.hashCode() : 0)) * 31) + (this.placeholderApplyRoundingOptions ? 1 : 0)) * 31;
        Integer num2 = this.errorColor;
        int iIntValue2 = (((iHashCode4 + (num2 != null ? num2.intValue() : 0)) * 31) + this.errorRes) * 31;
        InterfaceC6486O0OooO0Ooo interfaceC6486O0OooO0Ooo2 = this.errorScaleType;
        int iHashCode5 = (iIntValue2 + (interfaceC6486O0OooO0Ooo2 != null ? interfaceC6486O0OooO0Ooo2.hashCode() : 0)) * 31;
        PointF pointF2 = this.errorFocusPoint;
        int iHashCode6 = (iHashCode5 + (pointF2 != null ? pointF2.hashCode() : 0)) * 31;
        Drawable drawable2 = this.errorDrawable;
        int iHashCode7 = (((((iHashCode6 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31) + (this.errorApplyRoundingOptions ? 1 : 0)) * 31) + this.overlayRes) * 31;
        Drawable drawable3 = this.overlayDrawable;
        int iHashCode8 = (iHashCode7 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31;
        Drawable drawable4 = this.backgroundDrawable;
        int iHashCode9 = (iHashCode8 + (drawable4 != null ? drawable4.hashCode() : 0)) * 31;
        Drawable drawable5 = this.progressDrawable;
        int iHashCode10 = (iHashCode9 + (drawable5 != null ? drawable5.hashCode() : 0)) * 31;
        InterfaceC6486O0OooO0Ooo interfaceC6486O0OooO0Ooo3 = this.progressScaleType;
        int iHashCode11 = (iHashCode10 + (interfaceC6486O0OooO0Ooo3 != null ? interfaceC6486O0OooO0Ooo3.hashCode() : 0)) * 31;
        ColorFilter colorFilter = this.actualImageColorFilter;
        int iHashCode12 = (((((((((((((iHashCode11 + (colorFilter != null ? colorFilter.hashCode() : 0)) * 31) + (this._resizeToViewport ? 1 : 0)) * 31) + this.fadeDurationMs) * 31) + (this._autoPlay ? 1 : 0)) * 31) + (this._autoStop ? 1 : 0)) * 31) + (this.isPerfMediaRemountInstrumentationFix ? 1 : 0)) * 31) + this.progressRes) * 31;
        ImageOptionsDrawableFactory imageOptionsDrawableFactory = this.customDrawableFactory;
        return iHashCode12 + (imageOptionsDrawableFactory != null ? imageOptionsDrawableFactory.hashCode() : 0);
    }

    @Override // com.facebook.fresco.vito.options.DecodedImageOptions, com.facebook.fresco.vito.options.EncodedImageOptions
    /* renamed from: oOoooĚoOoooюĚ */
    public O0OOoO0OOo.oOooOoOooO mo7409oOooooOooo() {
        O0OOoO0OOo.oOooOoOooO ooooooooooM17024oOooooOooo = super.mo7409oOooooOooo().m17024oOooooOooo("placeholderColor", this.placeholderColor).m17023oOooOoOooO("placeholderRes", this.placeholderRes).m17024oOooooOooo("placeholderDrawable", this.placeholderDrawable).m17024oOooooOooo("placeholderScaleType", this.placeholderScaleType).m17024oOooooOooo("placeholderFocusPoint", this.placeholderFocusPoint).m17022oOoOoOoO("placeholderApplyRoundingOptions", this.placeholderApplyRoundingOptions).m17023oOooOoOooO("progressRes", this.progressRes).m17024oOooooOooo("progressDrawable", this.progressDrawable).m17024oOooooOooo("progressScaleType", this.progressScaleType).m17024oOooooOooo("errorColor", this.errorColor).m17023oOooOoOooO("errorRes", this.errorRes).m17024oOooooOooo("errorScaleType", this.errorScaleType).m17024oOooooOooo("errorFocusPoint", this.errorFocusPoint).m17024oOooooOooo("errorDrawable", this.errorDrawable).m17022oOoOoOoO("errorApplyRoundingOptions", this.errorApplyRoundingOptions).m17024oOooooOooo("actualImageColorFilter", this.actualImageColorFilter).m17023oOooOoOooO("overlayRes", this.overlayRes).m17024oOooooOooo("overlayDrawable", this.overlayDrawable).m17024oOooooOooo("backgroundDrawable", this.backgroundDrawable).m17022oOoOoOoO("resizeToViewport", this._resizeToViewport).m17022oOoOoOoO(NativeAdvancedJsUtils.mn, this._autoPlay).m17022oOoOoOoO("autoStop", this._autoStop).m17022oOoOoOoO("mPerfMediaRemountInstrumentationFix", this.isPerfMediaRemountInstrumentationFix).m17023oOooOoOooO("fadeDurationMs", this.fadeDurationMs).m17024oOooooOooo("customDrawableFactory", this.customDrawableFactory);
        Intrinsics.checkNotNullExpressionValue(ooooooooooM17024oOooooOooo, "add(...)");
        return ooooooooooM17024oOooooOooo;
    }

    @Override // com.facebook.fresco.vito.options.DecodedImageOptions, com.facebook.fresco.vito.options.EncodedImageOptions
    public String toString() {
        return "ImageOptions{" + mo7409oOooooOooo() + "}";
    }
}
