package com.kwai.network.a;

import com.kwai.network.library.customLogger.intenal.CustomEventRation;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class ra {
    public static CustomEventRation a;

    @NotNull
    public static final ra c = new ra();
    public static final HashMap<String, Double> b = new HashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:43:0x004b  */
    @androidx.annotation.FloatRange(from = androidx.camera.video.AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float a(@org.jetbrains.annotations.NotNull java.lang.String r11, @androidx.annotation.FloatRange(from = androidx.camera.video.AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float r12) {
        /*
            r10 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.kwai.network.library.customLogger.intenal.CustomEventRation r0 = com.kwai.network.a.ra.a
            if (r0 == 0) goto L14
            java.util.HashMap r0 = r0.f13334oOOoooOOoo
            if (r0 == 0) goto L14
            java.lang.Object r0 = r0.get(r11)
            java.lang.Double r0 = (java.lang.Double) r0
            goto L15
        L14:
            r0 = 0
        L15:
            r1 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r3 = 0
            java.lang.String r5 = "CustomLoggerConfig"
            java.lang.String r6 = " ration:"
            if (r0 == 0) goto L4b
            double r7 = r0.doubleValue()
            int r9 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r9 < 0) goto L4b
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 > 0) goto L4b
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r1 = "getRationByKey eventID:"
            r12.append(r1)
            r12.append(r11)
            r12.append(r6)
            r12.append(r0)
            java.lang.String r11 = r12.toString()
            com.kwai.network.a.nd.a(r5, r11)
            double r11 = r0.doubleValue()
        L49:
            float r11 = (float) r11
            return r11
        L4b:
            java.util.HashMap<java.lang.String, java.lang.Double> r0 = com.kwai.network.a.ra.b
            java.lang.Object r0 = r0.get(r11)
            java.lang.Double r0 = (java.lang.Double) r0
            r7 = 32
            if (r0 == 0) goto L85
            double r8 = r0.doubleValue()
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 < 0) goto L85
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 > 0) goto L85
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r1 = "getLocalRationByKey eventID:"
            r12.append(r1)
            r12.append(r11)
            r12.append(r6)
            r12.append(r0)
            r12.append(r7)
            java.lang.String r11 = r12.toString()
            com.kwai.network.a.nd.a(r5, r11)
            double r11 = r0.doubleValue()
            goto L49
        L85:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "getDefaultRatio eventID:"
            r0.append(r1)
            r0.append(r11)
            r0.append(r6)
            r0.append(r12)
            r0.append(r7)
            java.lang.String r11 = r0.toString()
            com.kwai.network.a.nd.a(r5, r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.ra.a(java.lang.String, float):float");
    }
}
