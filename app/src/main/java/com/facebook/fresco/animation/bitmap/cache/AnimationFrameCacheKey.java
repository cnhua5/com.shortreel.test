package com.facebook.fresco.animation.bitmap.cache;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p208o0Oooo0Ooo.oOooOoOooO;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/cache/AnimationFrameCacheKey;", "Lo0Oooƻo0OooԹƻ/oOooOęoOooOၑę;", "", "o", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "oOooOęoOooOၑę", "Z", "deepEquals", "", "oOoooĚoOoooюĚ", "Ljava/lang/String;", "animationUriString", "Companion", "animated-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AnimationFrameCacheKey implements oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final boolean deepEquals;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final String animationUriString;

    public boolean equals(Object o) {
        if (!this.deepEquals) {
            return super.equals(o);
        }
        if (this == o) {
            return true;
        }
        if (o == null || !Intrinsics.areEqual(AnimationFrameCacheKey.class, o.getClass())) {
            return false;
        }
        return Intrinsics.areEqual(this.animationUriString, ((AnimationFrameCacheKey) o).animationUriString);
    }

    public int hashCode() {
        return !this.deepEquals ? super.hashCode() : this.animationUriString.hashCode();
    }
}
