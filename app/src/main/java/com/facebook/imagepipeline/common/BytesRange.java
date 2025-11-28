package com.facebook.imagepipeline.common;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.imagepipeline.common.BytesRange;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/facebook/imagepipeline/common/BytesRange;", "", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "oOooOęoOooOၑę", "I", "from", "oOoooĚoOoooюĚ", TypedValues.TransitionType.S_TO, "Companion", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BytesRange {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final Lazy f8989oOoOoOoO = LazyKt.lazy(new Function0() { // from class: oOOOOǡoOOOOՔǡ.oOooOęoOooOၑę
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BytesRange.m7529oOooooOooo();
        }
    });

    /* renamed from: oOooOęoOooOၑę, reason: from kotlin metadata */
    public final int from;

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public final int androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_TO java.lang.String;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/facebook/imagepipeline/common/BytesRange$Companion;", "", "<init>", "()V", "", "n", "", "oOoooĚoOoooюĚ", "(I)Ljava/lang/String;", "TO_END_OF_CONTENT", "I", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public final String m7531oOooooOooo(int n) {
            return n == Integer.MAX_VALUE ? "" : String.valueOf(n);
        }

        private Companion() {
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static final Pattern m7529oOooooOooo() {
        return Pattern.compile("[-/ ]");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(BytesRange.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.facebook.imagepipeline.common.BytesRange");
        BytesRange bytesRange = (BytesRange) other;
        return this.from == bytesRange.from && this.androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_TO java.lang.String == bytesRange.androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_TO java.lang.String;
    }

    public int hashCode() {
        return (this.from * 31) + this.androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_TO java.lang.String;
    }

    public String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Companion companion = INSTANCE;
        String str = String.format(null, "%s-%s", Arrays.copyOf(new Object[]{companion.m7531oOooooOooo(this.from), companion.m7531oOooooOooo(this.androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_TO java.lang.String)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
