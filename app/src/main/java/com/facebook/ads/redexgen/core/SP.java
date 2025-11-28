package com.facebook.ads.redexgen.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: assets/audience_network.dex */
public abstract class SP {
    public static String[] A00 = {"WfUJfZecOVcHzzrBpx92ELEjWhu2m", "ABQQ5taiOepRv8Mi5iWio7B3aVpn", "lqinWbZDhv0Ny2jUIa5P6Phm3DGMmF2T", "dPu2X3zgdKacWkfyqxYrIyrhes", "b2oe8Nr0EFLLItrmCHMxvIgMHIYOeqfq", CmcdData.STREAMING_FORMAT_HLS, "yKBaB64vFuTn7zYoCnuYBPVEHVJ9GNEq", ""};
    public static final AtomicReference<C3891cu> A01 = new AtomicReference<>();

    public static C3891cu A00() {
        AtomicReference<C3891cu> atomicReference = A01;
        if (A00[2].charAt(13) != '2') {
            throw new RuntimeException();
        }
        A00[3] = IVideoEventLogger.LOG_CALLBACK_TIME;
        return atomicReference.get();
    }

    public static void A01(C3891cu c3891cu) {
        if (c3891cu == null) {
            return;
        }
        AB.A00(A01, null, c3891cu);
    }
}
