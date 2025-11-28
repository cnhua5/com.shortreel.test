package com.ss.ttm.player;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.view.Display;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class TTFeatureUtils {
    private TTFeatureUtils() {
    }

    public static List<MediaCodecInfo> getHevcHdrSupportedDecoder() {
        ArrayList arrayList = new ArrayList();
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
            if (supportHevcHdrDecode(mediaCodecInfo)) {
                arrayList.add(mediaCodecInfo);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static int[] getSupportHDRTypes(Context context) {
        Display display = ((DisplayManager) context.getSystemService("display")).getDisplay(0);
        if (display == null) {
            return null;
        }
        return display.getHdrCapabilities().getSupportedHdrTypes();
    }

    public static boolean isDeviceSupportHevcHDR(Context context) {
        List<MediaCodecInfo> hevcHdrSupportedDecoder = getHevcHdrSupportedDecoder();
        int[] supportHDRTypes = getSupportHDRTypes(context);
        return (supportHDRTypes == null || supportHDRTypes.length <= 0 || hevcHdrSupportedDecoder == null || hevcHdrSupportedDecoder.isEmpty()) ? false : true;
    }

    private static boolean supportHevcHdrDecode(MediaCodecInfo mediaCodecInfo) {
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        if (mediaCodecInfo.isEncoder()) {
            return false;
        }
        for (String str : mediaCodecInfo.getSupportedTypes()) {
            if (str.equalsIgnoreCase("video/hevc") && (capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str)) != null) {
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                    int i = codecProfileLevel.profile;
                    boolean z = i == 4096;
                    if (z) {
                        return true;
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        z = i == 8192;
                    }
                    if (z) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
