package com.facebook.fresco.animation.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.camera.video.AudioStats;
import com.applovin.sdk.AppLovinEventTypes;
import com.facebook.drawable.base.DrawableWithCaches;
import com.facebook.drawee.drawable.DrawableProperties;
import com.facebook.fresco.animation.backend.oOooOoOooO;
import com.facebook.fresco.animation.frame.DropFramesFrameScheduler;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p255oOO0oOO0.oOooOoOooO;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 e2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002feB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\n2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b)\u0010\u0013J\u0017\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0011H\u0014¢\u0006\u0004\b+\u0010,R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u00109\u001a\u00020\b2\u0006\u00105\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u0010R\u0016\u0010;\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00107R\u0016\u0010=\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00107R\u0016\u0010@\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00107R\u0016\u0010D\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00107R\u0016\u0010F\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010?R\u0016\u0010H\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00107R\u0016\u0010J\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u00107R\u0016\u0010L\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010?R\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010T\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R(\u0010a\u001a\u0004\u0018\u00010\u00042\b\u0010a\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bb\u0010c\"\u0004\bd\u0010\u0007¨\u0006g"}, d2 = {"Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Animatable;", "Lcom/facebook/drawable/base/DrawableWithCaches;", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;", "_animationBackend", "<init>", "(Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;)V", "", "targetAnimationTimeMs", "", "oOOooşoOOooವş", "(J)V", "oOoOŞoOoO๓Ş", "()V", "oOoooĚoOoooюĚ", "()J", "", "getIntrinsicWidth", "()I", "getIntrinsicHeight", "start", "stop", "", "isRunning", "()Z", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", AppLovinEventTypes.USER_COMPLETED_LEVEL, "onLevelChange", "(I)Z", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;", "LoOO0ǛoOO0ĝǛ/oOooOęoOooOၑę;", "O000oŠO000o͗Š", "LoOO0ǛoOO0ĝǛ/oOooOęoOooOၑę;", "frameScheduler", "O00ooťO00ooӂť", "Z", "_isRunning", "value", "O0O0oŦO0O0oࢼŦ", "J", "getStartTimeMs", "startTimeMs", "O0OOoŨO0OOoચŨ", "lastFrameAnimationTimeMs", "O0Oo0ũO0Oo0ಒũ", "expectedRenderTimeMs", "O0OooūO0Oooېū", "I", "lastDrawnFrameNumber", "O0o00ŬO0o00̹Ŭ", "pausedStartTimeMsDifference", "O0o0OŮO0o0OࢎŮ", "pausedLastFrameAnimationTimeMsDifference", "O0o0oůO0o0oͻů", "pausedLastDrawnFrameNumber", "O0oO0űO0oO0ƙű", "frameSchedulingDelayMs", "O0oOOŲO0oOOࢲŲ", "frameSchedulingOffsetMs", "O0oOoųO0oOoৈų", "_droppedFrames", "Lcom/facebook/fresco/animation/drawable/AnimationListener;", "O0oo0ŴO0oo0ဉŴ", "Lcom/facebook/fresco/animation/drawable/AnimationListener;", "animationListener", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2$DrawListener;", "O0ooŵO0ooॷŵ", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2$DrawListener;", "drawListener", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę$oOooOęoOooOၑę;", "O0oooŷO0oooـŷ", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę$oOooOęoOooOၑę;", "animationBackendListener", "Lcom/facebook/drawee/drawable/DrawableProperties;", "OOOoźOOOoօź", "Lcom/facebook/drawee/drawable/DrawableProperties;", "drawableProperties", "Ljava/lang/Runnable;", "OOo0ŻOOo0૭Ż", "Ljava/lang/Runnable;", "invalidateRunnable", "animationBackend", "oOooOęoOooOၑę", "()Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;", "setAnimationBackend", "Companion", "DrawListener", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public class AnimatedDrawable2 extends Drawable implements Animatable, DrawableWithCaches {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static final Class f8690OOoOOOoO = AnimatedDrawable2.class;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static final AnimationListener f8691Oo00oOo00o = new BaseAnimationListener();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public oOooOoOooO frameScheduler;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public volatile boolean _isRunning;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public long startTimeMs;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public long lastFrameAnimationTimeMs;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public long expectedRenderTimeMs;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public int lastDrawnFrameNumber;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from kotlin metadata */
    public long pausedStartTimeMsDifference;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from kotlin metadata */
    public long pausedLastFrameAnimationTimeMsDifference;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and from kotlin metadata */
    public int pausedLastDrawnFrameNumber;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and from kotlin metadata */
    public long frameSchedulingDelayMs;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters and from kotlin metadata */
    public long frameSchedulingOffsetMs;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters and from kotlin metadata */
    public int _droppedFrames;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and from kotlin metadata */
    public volatile AnimationListener animationListener;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters and from kotlin metadata */
    public final oOooOoOooO.InterfaceC0258oOooOoOooO animationBackendListener;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and from kotlin metadata */
    public volatile DrawListener drawListener;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters and from kotlin metadata */
    public DrawableProperties drawableProperties;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters and from kotlin metadata */
    public final Runnable invalidateRunnable;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public com.facebook.fresco.animation.backend.oOooOoOooO _animationBackend;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2$Companion;", "", "<init>", "()V", "Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;", "animationBackend", "LoOO0ǛoOO0ĝǛ/oOooOęoOooOၑę;", "oOoooĚoOoooюĚ", "(Lcom/facebook/fresco/animation/backend/oOooOęoOooOၑę;)LoOO0ǛoOO0ĝǛ/oOooOęoOooOၑę;", "Ljava/lang/Class;", "TAG", "Ljava/lang/Class;", "Lcom/facebook/fresco/animation/drawable/AnimationListener;", "NO_OP_LISTENER", "Lcom/facebook/fresco/animation/drawable/AnimationListener;", "", "DEFAULT_FRAME_SCHEDULING_DELAY_MS", "I", "DEFAULT_FRAME_SCHEDULING_OFFSET_MS", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final p255oOO0oOO0.oOooOoOooO m7377oOooooOooo(com.facebook.fresco.animation.backend.oOooOoOooO animationBackend) {
            if (animationBackend == null) {
                return null;
            }
            return new DropFramesFrameScheduler(animationBackend);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001Jo\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2$DrawListener;", "", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "animatedDrawable", "LoOO0ǛoOO0ĝǛ/oOooOęoOooOၑę;", "frameScheduler", "", "frameNumberToDraw", "", "frameDrawn", "isAnimationRunning", "", "animationStartTimeMs", "animationTimeMs", "lastFrameAnimationTimeMs", "actualRenderTimeStartMs", "actualRenderTimeEndMs", "startRenderTimeForNextFrameMs", "scheduledRenderTimeForNextFrameMs", "", "oOooOęoOooOၑę", "(Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;LoOO0ǛoOO0ĝǛ/oOooOęoOooOၑę;IZZJJJJJJJ)V", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface DrawListener {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo7378oOooOoOooO(AnimatedDrawable2 animatedDrawable, p255oOO0oOO0.oOooOoOooO frameScheduler, int frameNumberToDraw, boolean frameDrawn, boolean isAnimationRunning, long animationStartTimeMs, long animationTimeMs, long lastFrameAnimationTimeMs, long actualRenderTimeStartMs, long actualRenderTimeEndMs, long startRenderTimeForNextFrameMs, long scheduledRenderTimeForNextFrameMs);
    }

    @JvmOverloads
    public AnimatedDrawable2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        long j;
        long j2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this._animationBackend == null || this.frameScheduler == null) {
            return;
        }
        long jM7375oOooooOooo = m7375oOooooOooo();
        long jMax = this._isRunning ? (jM7375oOooooOooo - this.startTimeMs) + this.frameSchedulingOffsetMs : (long) Math.max(this.lastFrameAnimationTimeMs, AudioStats.AUDIO_AMPLITUDE_NONE);
        p255oOO0oOO0.oOooOoOooO oooooooooo = this.frameScheduler;
        Intrinsics.checkNotNull(oooooooooo);
        int iMo7395oOOoooOOoo = oooooooooo.mo7395oOOoooOOoo(jMax, this.lastFrameAnimationTimeMs);
        if (iMo7395oOOoooOOoo == -1) {
            com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo2 = this._animationBackend;
            Intrinsics.checkNotNull(oooooooooo2);
            iMo7395oOOoooOOoo = oooooooooo2.mo7270oOoOoOoO() - 1;
            this.animationListener.mo7389oOOoooOOoo(this);
            this._isRunning = false;
        } else if (iMo7395oOOoooOOoo == 0 && this.lastDrawnFrameNumber != -1 && jM7375oOooooOooo >= this.expectedRenderTimeMs) {
            this.animationListener.mo7390oOoOoOoO(this);
        }
        com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo3 = this._animationBackend;
        Intrinsics.checkNotNull(oooooooooo3);
        boolean zMo7268O0o00O0o00 = oooooooooo3.mo7268O0o00O0o00(this, canvas, iMo7395oOOoooOOoo);
        if (zMo7268O0o00O0o00) {
            this.animationListener.mo7392oOooooOooo(this, iMo7395oOOoooOOoo);
            this.lastDrawnFrameNumber = iMo7395oOOoooOOoo;
        }
        if (!zMo7268O0o00O0o00) {
            m7373oOoOoOoO();
        }
        long jM7375oOooooOooo2 = m7375oOooooOooo();
        long j3 = -1;
        if (this._isRunning) {
            p255oOO0oOO0.oOooOoOooO oooooooooo4 = this.frameScheduler;
            Intrinsics.checkNotNull(oooooooooo4);
            long jMo7396oOoOoOoO = oooooooooo4.mo7396oOoOoOoO(jM7375oOooooOooo2 - this.startTimeMs);
            if (jMo7396oOoOoOoO != -1) {
                j3 = this.frameSchedulingDelayMs + jMo7396oOoOoOoO;
                m7372oOOoooOOoo(j3);
            } else {
                this.animationListener.mo7389oOOoooOOoo(this);
                this._isRunning = false;
            }
            j2 = j3;
            j = jMo7396oOoOoOoO;
        } else {
            j = -1;
            j2 = -1;
        }
        DrawListener drawListener = this.drawListener;
        if (drawListener != null) {
            int i = iMo7395oOOoooOOoo;
            p255oOO0oOO0.oOooOoOooO oooooooooo5 = this.frameScheduler;
            if (oooooooooo5 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            drawListener.mo7378oOooOoOooO(this, oooooooooo5, i, zMo7268O0o00O0o00, this._isRunning, this.startTimeMs, jMax, this.lastFrameAnimationTimeMs, jM7375oOooooOooo, jM7375oOooooOooo2, j, j2);
        }
        this.lastFrameAnimationTimeMs = jMax;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo = this._animationBackend;
        return oooooooooo != null ? oooooooooo.mo7269oOOoooOOoo() : super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo = this._animationBackend;
        return oooooooooo != null ? oooooooooo.mo7272oOooooOooo() : super.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this._isRunning;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m7372oOOoooOOoo(long targetAnimationTimeMs) {
        long j = this.startTimeMs + targetAnimationTimeMs;
        this.expectedRenderTimeMs = j;
        scheduleSelf(this.invalidateRunnable, j);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m7373oOoOoOoO() {
        this._droppedFrames++;
        if (p222o0oO0o0oO0.oOooOoOooO.m17233O0OooO0Ooo(2)) {
            p222o0oO0o0oO0.oOooOoOooO.m17234O0o00O0o00(f8690OOoOOOoO, "Dropped a frame. Count: %s", Integer.valueOf(this._droppedFrames));
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from getter */
    public final com.facebook.fresco.animation.backend.oOooOoOooO get_animationBackend() {
        return this._animationBackend;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long m7375oOooooOooo() {
        return SystemClock.uptimeMillis();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo = this._animationBackend;
        if (oooooooooo != null) {
            oooooooooo.mo7262O000oO000o(bounds);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int level) {
        if (this._isRunning) {
            return false;
        }
        long j = level;
        if (this.lastFrameAnimationTimeMs == j) {
            return false;
        }
        this.lastFrameAnimationTimeMs = j;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        if (this.drawableProperties == null) {
            this.drawableProperties = new DrawableProperties();
        }
        DrawableProperties drawableProperties = this.drawableProperties;
        Intrinsics.checkNotNull(drawableProperties);
        drawableProperties.m7223oOooooOooo(alpha);
        com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo = this._animationBackend;
        if (oooooooooo != null) {
            oooooooooo.mo7267O0OooO0Ooo(alpha);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.drawableProperties == null) {
            this.drawableProperties = new DrawableProperties();
        }
        DrawableProperties drawableProperties = this.drawableProperties;
        Intrinsics.checkNotNull(drawableProperties);
        drawableProperties.m7221oOoOoOoO(colorFilter);
        com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo = this._animationBackend;
        if (oooooooooo != null) {
            oooooooooo.mo7263O00ooO00oo(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo;
        if (this._isRunning || (oooooooooo = this._animationBackend) == null) {
            return;
        }
        Intrinsics.checkNotNull(oooooooooo);
        if (oooooooooo.mo7270oOoOoOoO() <= 1) {
            return;
        }
        this._isRunning = true;
        long jM7375oOooooOooo = m7375oOooooOooo();
        long j = jM7375oOooooOooo - this.pausedStartTimeMsDifference;
        this.startTimeMs = j;
        this.expectedRenderTimeMs = j;
        this.lastFrameAnimationTimeMs = jM7375oOooooOooo - this.pausedLastFrameAnimationTimeMsDifference;
        this.lastDrawnFrameNumber = this.pausedLastDrawnFrameNumber;
        invalidateSelf();
        this.animationListener.mo7391oOooOoOooO(this);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this._isRunning) {
            long jM7375oOooooOooo = m7375oOooooOooo();
            this.pausedStartTimeMsDifference = jM7375oOooooOooo - this.startTimeMs;
            this.pausedLastFrameAnimationTimeMsDifference = jM7375oOooooOooo - this.lastFrameAnimationTimeMs;
            this.pausedLastDrawnFrameNumber = this.lastDrawnFrameNumber;
            this._isRunning = false;
            this.startTimeMs = 0L;
            this.expectedRenderTimeMs = 0L;
            this.lastFrameAnimationTimeMs = -1L;
            this.lastDrawnFrameNumber = -1;
            unscheduleSelf(this.invalidateRunnable);
            this.animationListener.mo7389oOOoooOOoo(this);
        }
    }

    public /* synthetic */ AnimatedDrawable2(com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : oooooooooo);
    }

    public AnimatedDrawable2(com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo) {
        this._animationBackend = oooooooooo;
        this.frameSchedulingDelayMs = 8L;
        this.animationListener = f8691Oo00oOo00o;
        oOooOoOooO.InterfaceC0258oOooOoOooO interfaceC0258oOooOoOooO = new oOooOoOooO.InterfaceC0258oOooOoOooO() { // from class: oOO00ǚoOO00ྰǚ.oOooOęoOooOၑę
        };
        this.animationBackendListener = interfaceC0258oOooOoOooO;
        this.invalidateRunnable = new Runnable() { // from class: com.facebook.fresco.animation.drawable.AnimatedDrawable2$invalidateRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                this.f8710oOOoooOOoo.unscheduleSelf(this);
                this.f8710oOOoooOOoo.invalidateSelf();
            }
        };
        this.frameScheduler = INSTANCE.m7377oOooooOooo(this._animationBackend);
        com.facebook.fresco.animation.backend.oOooOoOooO oooooooooo2 = this._animationBackend;
        if (oooooooooo2 != null) {
            oooooooooo2.mo7264O0O0oO0O0o(interfaceC0258oOooOoOooO);
        }
    }
}
