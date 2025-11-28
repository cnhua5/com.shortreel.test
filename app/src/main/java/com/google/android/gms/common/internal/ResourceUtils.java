package com.google.android.gms.common.internal;

import android.net.Uri;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.thinkup.expressad.foundation.m0.mn;

@KeepForSdk
/* loaded from: classes4.dex */
public final class ResourceUtils {
    private static final Uri zza = new Uri.Builder().scheme("android.resource").authority("com.google.android.gms").appendPath(mn.n).build();

    private ResourceUtils() {
    }
}
