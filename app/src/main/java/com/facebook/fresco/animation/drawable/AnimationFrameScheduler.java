package com.facebook.fresco.animation.drawable;

import android.os.SystemClock;
import kotlin.Metadata;
import p255oOO0oOO0.oOooOoOooO;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\"\u0010\u0018\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001d\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u001cR\"\u0010 \u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\u001cR\u0016\u0010!\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0016\u0010#\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0019R\u0016\u0010$\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0016\u0010%\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0016\u0010&\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\"\u0010*\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\b\"\u0004\b\"\u0010)R\u0016\u0010,\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010'¨\u0006/"}, d2 = {"Lcom/facebook/fresco/animation/drawable/AnimationFrameScheduler;", "", "", "O0Oo0ũO0Oo0ಒũ", "()V", "O0OooūO0Oooېū", "", "oOooOęoOooOၑę", "()I", "", "oOoOŞoOoO๓Ş", "()J", "", "O0OOoŨO0OOoચŨ", "()Z", "O000oŠO000o͗Š", "oOOooşoOOooವş", "LoOO0ǛoOO0ĝǛ/oOooOęoOooOၑę;", "LoOO0ǛoOO0ĝǛ/oOooOęoOooOၑę;", "frameScheduler", "oOoooĚoOoooюĚ", "Z", "O0O0oŦO0O0oࢼŦ", "(Z)V", "running", "J", "getFrameSchedulingDelayMs", "setFrameSchedulingDelayMs", "(J)V", "frameSchedulingDelayMs", "getFrameSchedulingOffsetMs", "setFrameSchedulingOffsetMs", "frameSchedulingOffsetMs", "pauseTimeMs", "O00ooťO00ooӂť", "startMs", "expectedRenderTimeMs", "lastFrameAnimationTimeMs", "lastFrameAnimationTimeDifferenceMs", "I", "getLastDrawnFrameNumber", "(I)V", "lastDrawnFrameNumber", "O0o00ŬO0o00̹Ŭ", "pausedLastDrawnFrameNumber", "O0o0OŮO0o0OࢎŮ", "framesDropped", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AnimationFrameScheduler {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public long pauseTimeMs;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public long startMs;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public long expectedRenderTimeMs;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public long lastFrameAnimationTimeMs;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public long lastFrameAnimationTimeDifferenceMs;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public int lastDrawnFrameNumber;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from kotlin metadata */
    public int pausedLastDrawnFrameNumber;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from kotlin metadata */
    public int framesDropped;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public long frameSchedulingOffsetMs;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public long frameSchedulingDelayMs;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final oOooOoOooO frameScheduler;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public boolean running;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m7379O000oO000o() {
        this.framesDropped++;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m7380O00ooO00oo(int i) {
        this.lastDrawnFrameNumber = i;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m7381O0O0oO0O0o(boolean z) {
        this.running = z;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final boolean m7382O0OOoO0OOo() {
        return this.lastDrawnFrameNumber != -1 && m7385oOOoooOOoo() >= this.expectedRenderTimeMs;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m7383O0Oo0O0Oo0() {
        if (this.running) {
            return;
        }
        long jM7385oOOoooOOoo = m7385oOOoooOOoo();
        long j = jM7385oOOoooOOoo - this.pauseTimeMs;
        this.startMs = j;
        this.expectedRenderTimeMs = j;
        this.lastFrameAnimationTimeMs = jM7385oOOoooOOoo - this.lastFrameAnimationTimeDifferenceMs;
        this.lastDrawnFrameNumber = this.pausedLastDrawnFrameNumber;
        this.running = true;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m7384O0OooO0Ooo() {
        if (this.running) {
            long jM7385oOOoooOOoo = m7385oOOoooOOoo();
            this.pauseTimeMs = jM7385oOOoooOOoo - this.startMs;
            this.lastFrameAnimationTimeDifferenceMs = jM7385oOOoooOOoo - this.lastFrameAnimationTimeMs;
            this.startMs = 0L;
            this.expectedRenderTimeMs = 0L;
            this.lastFrameAnimationTimeMs = -1L;
            this.lastDrawnFrameNumber = -1;
            this.running = false;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long m7385oOOoooOOoo() {
        return SystemClock.uptimeMillis();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long m7386oOoOoOoO() {
        if (!this.running) {
            return -1L;
        }
        long jMo7396oOoOoOoO = this.frameScheduler.mo7396oOoOoOoO(m7385oOOoooOOoo() - this.startMs);
        if (jMo7396oOoOoOoO == -1) {
            this.running = false;
            return -1L;
        }
        long j = jMo7396oOoOoOoO + this.frameSchedulingDelayMs;
        this.expectedRenderTimeMs = this.startMs + j;
        return j;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int m7387oOooOoOooO() {
        long jM7385oOOoooOOoo = this.running ? (m7385oOOoooOOoo() - this.startMs) + this.frameSchedulingOffsetMs : Math.max(this.lastFrameAnimationTimeMs, 0L);
        int iMo7395oOOoooOOoo = this.frameScheduler.mo7395oOOoooOOoo(jM7385oOOoooOOoo, this.lastFrameAnimationTimeMs);
        this.lastFrameAnimationTimeMs = jM7385oOOoooOOoo;
        return iMo7395oOOoooOOoo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from getter */
    public final boolean getRunning() {
        return this.running;
    }
}
