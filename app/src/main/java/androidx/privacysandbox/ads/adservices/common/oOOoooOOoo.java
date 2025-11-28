package androidx.privacysandbox.ads.adservices.common;

import android.adservices.common.KeyedFrequencyCap;
import j$.time.Duration;
import j$.time.TimeConversions;

/* renamed from: androidx.privacysandbox.ads.adservices.common.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class oOOoooOOoo {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ KeyedFrequencyCap.Builder m5560oOooOoOooO(int i, int i2, Duration duration) {
        return new KeyedFrequencyCap.Builder(i, i2, TimeConversions.convert(duration));
    }
}
