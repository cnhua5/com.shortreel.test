package com.facebook.fresco.animation.frame;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p255oOO0oOO0.oOooOoOooO;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/facebook/fresco/animation/frame/DropFramesFrameScheduler;", "LoOO0ǛoOO0ĝǛ/oOooOęoOooOၑę;", "LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;", "animationInformation", "<init>", "(LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;)V", "", "animationTimeMs", "lastFrameTimeMs", "", "oOOooşoOOooವş", "(JJ)I", "oOooOęoOooOၑę", "()J", "frameNumber", "oOoooĚoOoooюĚ", "(I)J", "oOoOŞoOoO๓Ş", "(J)J", "", "O00ooťO00ooӂť", "()Z", "timeInCurrentLoopMs", "O000oŠO000o͗Š", "(J)I", "LoO0o0ǔoO0o0Цǔ/oOooOęoOooOၑę;", "J", "_loopDurationMs", "Companion", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DropFramesFrameScheduler implements oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final p247oO0o0oO0o0.oOooOoOooO animationInformation;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public long _loopDurationMs;

    public DropFramesFrameScheduler(p247oO0o0oO0o0.oOooOoOooO animationInformation) {
        Intrinsics.checkNotNullParameter(animationInformation, "animationInformation");
        this.animationInformation = animationInformation;
        this._loopDurationMs = -1L;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int m7393O000oO000o(long timeInCurrentLoopMs) {
        int i = 0;
        long jMo7266O0Oo0O0Oo0 = 0;
        while (true) {
            jMo7266O0Oo0O0Oo0 += this.animationInformation.mo7266O0Oo0O0Oo0(i);
            int i2 = i + 1;
            if (timeInCurrentLoopMs < jMo7266O0Oo0O0Oo0) {
                return i;
            }
            i = i2;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean m7394O00ooO00oo() {
        return this.animationInformation.mo7265O0OOoO0OOo() == 0;
    }

    @Override // p255oOO0oOO0.oOooOoOooO
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int mo7395oOOoooOOoo(long animationTimeMs, long lastFrameTimeMs) {
        long jMo7397oOooOoOooO = mo7397oOooOoOooO();
        if (jMo7397oOooOoOooO == 0) {
            return m7393O000oO000o(0L);
        }
        if (m7394O00ooO00oo() || animationTimeMs / jMo7397oOooOoOooO < this.animationInformation.mo7265O0OOoO0OOo()) {
            return m7393O000oO000o(animationTimeMs % jMo7397oOooOoOooO);
        }
        return -1;
    }

    @Override // p255oOO0oOO0.oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long mo7396oOoOoOoO(long animationTimeMs) {
        long jMo7397oOooOoOooO = mo7397oOooOoOooO();
        long jMo7266O0Oo0O0Oo0 = 0;
        if (jMo7397oOooOoOooO == 0) {
            return -1L;
        }
        if (!m7394O00ooO00oo() && animationTimeMs / jMo7397oOooOoOooO >= this.animationInformation.mo7265O0OOoO0OOo()) {
            return -1L;
        }
        long j = animationTimeMs % jMo7397oOooOoOooO;
        int iMo7270oOoOoOoO = this.animationInformation.mo7270oOoOoOoO();
        for (int i = 0; i < iMo7270oOoOoOoO && jMo7266O0Oo0O0Oo0 <= j; i++) {
            jMo7266O0Oo0O0Oo0 += this.animationInformation.mo7266O0Oo0O0Oo0(i);
        }
        return animationTimeMs + (jMo7266O0Oo0O0Oo0 - j);
    }

    @Override // p255oOO0oOO0.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long mo7397oOooOoOooO() {
        long j = this._loopDurationMs;
        if (j != -1) {
            return j;
        }
        this._loopDurationMs = 0L;
        int iMo7270oOoOoOoO = this.animationInformation.mo7270oOoOoOoO();
        for (int i = 0; i < iMo7270oOoOoOoO; i++) {
            this._loopDurationMs += this.animationInformation.mo7266O0Oo0O0Oo0(i);
        }
        return this._loopDurationMs;
    }

    @Override // p255oOO0oOO0.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long mo7398oOooooOooo(int frameNumber) {
        long jMo7266O0Oo0O0Oo0 = 0;
        for (int i = 0; i < frameNumber; i++) {
            jMo7266O0Oo0O0Oo0 += this.animationInformation.mo7266O0Oo0O0Oo0(frameNumber);
        }
        return jMo7266O0Oo0O0Oo0;
    }
}
