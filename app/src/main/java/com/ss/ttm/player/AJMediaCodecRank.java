package com.ss.ttm.player;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import java.util.Map;
import java.util.TreeMap;

@TargetApi(16)
/* loaded from: classes7.dex */
public class AJMediaCodecRank {
    public static final int RANK_ACCEPTABLE = 70;
    public static final int RANK_CODEC2_ACCEPTABLE = 150;
    public static final int RANK_CODEC2_TESTED = 200;
    public static final int RANK_IMPL_AMBIGUOUS = 40;
    public static final int RANK_LOWLATENCY_ACCEPTABLE = 150;
    public static final int RANK_NO_CAPS = 60;
    public static final int RANK_SOFTWARE = 20;
    public static final int RANK_TESTED = 100;
    private static final String TAG = "AJMediaCodecRank";
    private static Map<String, Integer> mTestHWCodecs;
    public String mCodecType;
    public MediaCodecInfo mMediaCodecInfo;
    public int mRank = 0;

    private static Map<String, Integer> getTestHWcodecs() {
        Map<String, Integer> map = mTestHWCodecs;
        if (map != null) {
            return map;
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        mTestHWCodecs = treeMap;
        treeMap.put("OMX.qcom.video.decoder.avc", 100);
        mTestHWCodecs.put("OMX.qcom.video.decoder.hevc", 100);
        mTestHWCodecs.put("OMX.qcom.video.decoder.hevcswvdec", 20);
        mTestHWCodecs.put("OMX.MTK.VIDEO.DECODER.HEVC", 100);
        mTestHWCodecs.put("OMX.MTK.VIDEO.DECODER.AVC", 100);
        mTestHWCodecs.put("OMX.Nvidia.h264.decode", 100);
        mTestHWCodecs.put("OMX.Intel.hw_vd.h264", 100);
        mTestHWCodecs.put("OMX.Intel.VideoDecoder.AVC", 99);
        mTestHWCodecs.put("OMX.SEC.avc.dec", 100);
        mTestHWCodecs.put("OMX.SEC.AVC.Decoder", 99);
        mTestHWCodecs.put("OMX.SEC.avcdec", 98);
        mTestHWCodecs.put("OMX.SEC.avc.sw.dec", 20);
        mTestHWCodecs.put("OMX.SEC.hevc.sw.dec", 20);
        mTestHWCodecs.put("OMX.Exynos.avc.dec", 100);
        mTestHWCodecs.put("OMX.Exynos.AVC.Decoder", 99);
        mTestHWCodecs.put("OMX.TI.DUCATI1.VIDEO.DECODER", 100);
        mTestHWCodecs.put("OMX.rk.video_decoder.avc", 100);
        mTestHWCodecs.put("OMX.amlogic.avc.decoder.awesome", 100);
        mTestHWCodecs.put("OMX.MARVELL.VIDEO.HW.CODA7542DECODER", 100);
        mTestHWCodecs.put("OMX.brcm.video.h264.hw.decoder", 40);
        mTestHWCodecs.put("OMX.k3.video.decoder.avc", 40);
        mTestHWCodecs.put("OMX.IMG.MSVDX.Decoder.AVC", 100);
        mTestHWCodecs.put("OMX.hisi.video.decoder.avc", 100);
        mTestHWCodecs.put("OMX.hisi.video.decoder.hevc", 100);
        mTestHWCodecs.put("OMX.MARVELL.VIDEO.H264DECODER", 20);
        mTestHWCodecs.put("OMX.sprd.soft.h264.decoder", 20);
        mTestHWCodecs.put("OMX.google.aac.decoder", 100);
        mTestHWCodecs.put("OMX.google.h264.decoder", 70);
        mTestHWCodecs.put("OMX.google.hevc.decoder", 70);
        mTestHWCodecs.put("c2.android.h264.decoder", 70);
        mTestHWCodecs.put("c2.android.hevc.decoder", 70);
        return mTestHWCodecs;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.ss.ttm.player.AJMediaCodecRank setupRank(android.media.MediaCodecInfo r6, java.lang.String r7, int r8, int r9) {
        /*
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = r6.getName()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto Lf
            return r0
        Lf:
            java.util.Map r0 = getTestHWcodecs()
            java.lang.Object r0 = r0.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L20
            int r8 = r0.intValue()
            goto L59
        L20:
            r0 = 60
            android.media.MediaCodecInfo$CodecCapabilities r2 = r6.getCapabilitiesForType(r7)     // Catch: java.lang.Exception -> L58
            if (r2 == 0) goto L58
            r2 = 48
            r3 = 0
            int r2 = com.ss.ttm.player.TTPlayerConfiger.getValue(r2, r3)     // Catch: java.lang.Exception -> L58
            r3 = 70
            r4 = 150(0x96, float:2.1E-43)
            r5 = 1
            if (r2 == r5) goto L38
            if (r8 != r5) goto L42
        L38:
            java.lang.String r8 = "c2."
            boolean r8 = r1.startsWith(r8)     // Catch: java.lang.Exception -> L58
            if (r8 == 0) goto L42
            r8 = r4
            goto L43
        L42:
            r8 = r3
        L43:
            if (r9 <= 0) goto L55
            boolean r8 = com.ss.ttm.player.MediaCodecHelper.decoderSupportsAndroidRLowLatency(r6, r7)     // Catch: java.lang.Exception -> L58
            if (r8 != 0) goto L53
            java.lang.String r8 = ".low_latency"
            boolean r8 = r1.endsWith(r8)     // Catch: java.lang.Exception -> L58
            if (r8 == 0) goto L56
        L53:
            r3 = r4
            goto L56
        L55:
            r3 = r8
        L56:
            r8 = r3
            goto L59
        L58:
            r8 = r0
        L59:
            com.ss.ttm.player.AJMediaCodecRank r9 = new com.ss.ttm.player.AJMediaCodecRank
            r9.<init>()
            r9.mMediaCodecInfo = r6
            r9.mCodecType = r7
            r9.mRank = r8
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJMediaCodecRank.setupRank(android.media.MediaCodecInfo, java.lang.String, int, int):com.ss.ttm.player.AJMediaCodecRank");
    }
}
