package com.thinkup.basead.exoplayer.m;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Nullable;
import java.util.Arrays;

@TargetApi(21)
/* loaded from: classes7.dex */
public final class n {
    public static final n o = new n(new int[]{2}, 2);
    private final int[] m;
    private final int n;

    private n(int[] iArr, int i) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.m = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.m = new int[0];
        }
        this.n = i;
    }

    public static n o(Context context) {
        return o(context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Arrays.equals(this.m, nVar.m) && this.n == nVar.n;
    }

    public final int hashCode() {
        return this.n + (Arrays.hashCode(this.m) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.n + ", supportedEncodings=" + Arrays.toString(this.m) + "]";
    }

    @SuppressLint({"InlinedApi"})
    public static n o(Intent intent) {
        if (intent != null && intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 0) {
            return new n(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 0));
        }
        return o;
    }

    public final boolean o(int i) {
        return Arrays.binarySearch(this.m, i) >= 0;
    }

    private int o() {
        return this.n;
    }
}
