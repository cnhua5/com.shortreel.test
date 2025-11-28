package androidx.media3.common.audio;

import android.util.Pair;
import androidx.media3.common.audio.DefaultGainProvider;
import androidx.media3.common.audio.GainProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.O0O0oO0O0o;
import com.google.common.collect.C5211OoooOOoooO;
import com.google.common.collect.C5224o0O0Oo0O0O;
import java.util.Map;

/* loaded from: classes.dex */
public final class DefaultGainProvider implements GainProcessor.GainProvider {
    private static final float GAIN_UNSET = -3.4028235E38f;
    private final float defaultGain;
    private final C5224o0O0Oo0O0O gainMap;
    public static final FadeProvider FADE_IN_LINEAR = new FadeProvider() { // from class: androidx.media3.common.audio.O000oŠO000o͗Š
        @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
        public final float getGainFactorAt(long j, long j2) {
            return DefaultGainProvider.m5059oOOoooOOoo(j, j2);
        }
    };
    public static final FadeProvider FADE_OUT_LINEAR = new FadeProvider() { // from class: androidx.media3.common.audio.O00ooťO00ooӂť
        @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
        public final float getGainFactorAt(long j, long j2) {
            return DefaultGainProvider.m5060oOoOoOoO(j, j2);
        }
    };
    public static final FadeProvider FADE_IN_EQUAL_POWER = new FadeProvider() { // from class: androidx.media3.common.audio.O0O0oŦO0O0oࢼŦ
        @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
        public final float getGainFactorAt(long j, long j2) {
            return DefaultGainProvider.m5062oOooooOooo(j, j2);
        }
    };
    public static final FadeProvider FADE_OUT_EQUAL_POWER = new FadeProvider() { // from class: androidx.media3.common.audio.O0OOoŨO0OOoચŨ
        @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
        public final float getGainFactorAt(long j, long j2) {
            return DefaultGainProvider.m5061oOooOoOooO(j, j2);
        }
    };

    public static final class Builder {
        private final float defaultGain;
        private final C5224o0O0Oo0O0O gainMap;

        public Builder(float f) {
            C5224o0O0Oo0O0O c5224o0O0Oo0O0OM11098oOoOoOoO = C5224o0O0Oo0O0O.m11098oOoOoOoO();
            this.gainMap = c5224o0O0Oo0O0OM11098oOoOoOoO;
            this.defaultGain = f;
            c5224o0O0Oo0O0OM11098oOoOoOoO.m11101O00ooO00oo(C5211OoooOOoooO.m11053oOooOoOooO(), new O0O0oO0O0o() { // from class: androidx.media3.common.audio.O0Oo0ũO0Oo0ಒũ
                @Override // com.google.common.base.O0O0oO0O0o
                public final Object apply(Object obj) {
                    return Float.valueOf(-3.4028235E38f);
                }
            });
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static /* synthetic */ Float m5063oOooOoOooO(long j, FadeProvider fadeProvider, long j2, Pair pair) {
            int iIntValue = ((Integer) pair.second).intValue();
            return Float.valueOf(fadeProvider.getGainFactorAt(((Long) pair.first).longValue() - Util.durationUsToSampleCount(j, iIntValue), Util.durationUsToSampleCount(j2, iIntValue)));
        }

        public Builder addFadeAt(final long j, final long j2, final FadeProvider fadeProvider) {
            Assertions.checkArgument(j >= 0);
            Assertions.checkArgument(j2 > 1);
            this.gainMap.m11101O00ooO00oo(C5211OoooOOoooO.m11052oOoOoOoO(Long.valueOf(j), Long.valueOf(j + j2)), new O0O0oO0O0o() { // from class: androidx.media3.common.audio.O0OooūO0Oooېū
                @Override // com.google.common.base.O0O0oO0O0o
                public final Object apply(Object obj) {
                    return DefaultGainProvider.Builder.m5063oOooOoOooO(j, fadeProvider, j2, (Pair) obj);
                }
            });
            return this;
        }

        public DefaultGainProvider build() {
            return new DefaultGainProvider(this.gainMap, this.defaultGain);
        }
    }

    public interface FadeProvider {
        float getGainFactorAt(long j, long j2);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ float m5059oOOoooOOoo(long j, long j2) {
        return j / j2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ float m5060oOoOoOoO(long j, long j2) {
        return (j2 - j) / j2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ float m5061oOooOoOooO(long j, long j2) {
        return (float) Math.cos((j * 1.5707963267948966d) / j2);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ float m5062oOooooOooo(long j, long j2) {
        return (float) Math.sin((j * 1.5707963267948966d) / j2);
    }

    @Override // androidx.media3.common.audio.GainProcessor.GainProvider
    public float getGainFactorAtSamplePosition(long j, int i) {
        Assertions.checkState(i > 0);
        Assertions.checkArgument(j >= 0);
        float fFloatValue = ((Float) ((O0O0oO0O0o) Assertions.checkNotNull((O0O0oO0O0o) this.gainMap.m11105oOOoooOOoo(Long.valueOf(Util.sampleCountToDurationUs(j, i))))).apply(Pair.create(Long.valueOf(j), Integer.valueOf(i)))).floatValue();
        return fFloatValue == -3.4028235E38f ? this.defaultGain : fFloatValue;
    }

    @Override // androidx.media3.common.audio.GainProcessor.GainProvider
    public long isUnityUntil(long j, int i) {
        Assertions.checkState(i > 0);
        Assertions.checkArgument(j >= 0);
        Map.Entry entry = (Map.Entry) Assertions.checkNotNull(this.gainMap.m11100O000oO000o(Long.valueOf(Util.sampleCountToDurationUs(j, i))));
        float fFloatValue = ((Float) ((O0O0oO0O0o) entry.getValue()).apply(Pair.create(Long.valueOf(j), Integer.valueOf(i)))).floatValue();
        if (fFloatValue == 1.0f) {
            return j + 1;
        }
        if (this.defaultGain != 1.0f || fFloatValue != -3.4028235E38f) {
            return -9223372036854775807L;
        }
        if (((C5211OoooOOoooO) entry.getKey()).m11055O0O0oO0O0o()) {
            return Util.durationUsToSampleCount(((Long) ((C5211OoooOOoooO) entry.getKey()).m11057O0OooO0Ooo()).longValue(), i);
        }
        return Long.MIN_VALUE;
    }

    private DefaultGainProvider(C5224o0O0Oo0O0O c5224o0O0Oo0O0O, float f) {
        C5224o0O0Oo0O0O c5224o0O0Oo0O0OM11098oOoOoOoO = C5224o0O0Oo0O0O.m11098oOoOoOoO();
        this.gainMap = c5224o0O0Oo0O0OM11098oOoOoOoO;
        c5224o0O0Oo0O0OM11098oOoOoOoO.m11102O0O0oO0O0o(c5224o0O0Oo0O0O);
        this.defaultGain = f;
    }
}
