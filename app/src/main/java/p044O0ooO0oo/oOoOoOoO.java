package p044O0ooO0oo;

import android.util.Pair;
import androidx.camera.video.AudioStats;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import p140OoOoOoOo.C1323Oo0oOOo0oO;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: O0ooȷO0ooऑȷ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOoOoOoO implements O0O0oO0O0o {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f1166oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long[] f1167oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long[] f1168oOooooOooo;

    public oOoOoOoO(long[] jArr, long[] jArr2, long j) {
        this.f1167oOooOoOooO = jArr;
        this.f1168oOooooOooo = jArr2;
        this.f1166oOoOoOoO = j == -9223372036854775807L ? AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(jArr2[jArr2.length - 1]) : j;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static oOoOoOoO m962oOooOoOooO(long j, MlltFrame mlltFrame, long j2) {
        int length = mlltFrame.f10634O0OOoO0OOo.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += mlltFrame.f10632O00ooO00oo + mlltFrame.f10634O0OOoO0OOo[i3];
            j3 += mlltFrame.f10633O0O0oO0O0o + mlltFrame.f10635O0Oo0O0Oo0[i3];
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new oOoOoOoO(jArr, jArr2, j2);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Pair m963oOooooOooo(long j, long[] jArr, long[] jArr2) {
        int iM17588O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17588O0Oo0O0Oo0(jArr, j, true, true);
        long j2 = jArr[iM17588O0Oo0O0Oo0];
        long j3 = jArr2[iM17588O0Oo0O0Oo0];
        int i = iM17588O0Oo0O0Oo0 + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? AudioStats.AUDIO_AMPLITUDE_NONE : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // p044O0ooO0oo.O0O0oO0O0o
    public long getDataEndPosition() {
        return -1L;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public long getDurationUs() {
        return this.f1166oOoOoOoO;
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public Oo0o0Oo0o0.oOooOoOooO getSeekPoints(long j) {
        Pair pairM963oOooooOooo = m963oOooooOooo(AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(AbstractC6462OooOoOooOo.m17596O0oo0O0oo0(j, 0L, this.f1166oOoOoOoO)), this.f1168oOooooOooo, this.f1167oOooOoOooO);
        return new Oo0o0Oo0o0.oOooOoOooO(new C1323Oo0oOOo0oO(AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(((Long) pairM963oOooooOooo.first).longValue()), ((Long) pairM963oOooooOooo.second).longValue()));
    }

    @Override // p044O0ooO0oo.O0O0oO0O0o
    public long getTimeUs(long j) {
        return AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(((Long) m963oOooooOooo(j, this.f1167oOooOoOooO, this.f1168oOooooOooo).second).longValue());
    }

    @Override // p140OoOoOoOo.Oo0o0Oo0o0
    public boolean isSeekable() {
        return true;
    }
}
