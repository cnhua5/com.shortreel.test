package com.ss.ttvideoengine.log;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class LoggerUtils {
    public static final String KEY_BASE_AUDIO_LENGTH = "bal";
    public static final String KEY_BASE_VIDEO_LENGTH = "bvl";
    public static final String KEY_DECODER_AUDIO_LENGTH = "dal";
    public static final String KEY_DECODER_VIDEO_LENGTH = "dvl";
    public static final String KEY_FORMAT_AUDIO_LENGTH = "fal";
    public static final String KEY_FORMAT_AUDIO_ONLY_LENGTH = "falim";
    public static final String KEY_FORMAT_VIDEO_LENGTH = "fvl";
    public static final String KEY_FORMAT_VIDEO_ONLY_LENGTH = "fvlim";
    public static final int PLAYER_BUFFER_STATE_SIZE = 6;
    private static final int[] caesar_key = {1, 5, -1, 6, -3};

    public static float encryptFloatV1(float f) {
        return (f == Float.MIN_VALUE || f == Float.NaN) ? f : -f;
    }

    public static long encryptIntergerV1(long j) {
        if (j == -2147483648L) {
            return j;
        }
        return (j << 60) | (j >>> 4);
    }

    public static String encryptStringV1(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = "";
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            int i3 = caesar_key[i2 % 5];
            if (cCharAt < 'a' || cCharAt > 'z') {
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    cCharAt = (char) (cCharAt + i3);
                    if (cCharAt < 'A') {
                        cCharAt = (char) (cCharAt + 26);
                    }
                    if (cCharAt <= 'Z') {
                    }
                    i = cCharAt - 26;
                } else if (cCharAt >= '0' && cCharAt <= '9') {
                    cCharAt = (char) (cCharAt + i3);
                    if (cCharAt < '0') {
                        cCharAt = (char) (cCharAt + '\n');
                    }
                    if (cCharAt > '9') {
                        i = cCharAt - '\n';
                    }
                }
                str2 = str2 + cCharAt;
            } else {
                cCharAt = (char) (cCharAt + i3);
                if (cCharAt < 'a') {
                    cCharAt = (char) (cCharAt + 26);
                }
                if (cCharAt <= 'z') {
                    str2 = str2 + cCharAt;
                }
                i = cCharAt - 26;
            }
            cCharAt = (char) i;
            str2 = str2 + cCharAt;
        }
        return str2;
    }

    public static Map<String, Long> parsePlayerBufferString(String str) {
        String[] strArrSplit;
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(";|:")) != null && strArrSplit.length != 0) {
            for (int i = 0; i < strArrSplit.length - 1; i += 2) {
                try {
                    map.put(strArrSplit[i], Long.valueOf(Long.parseLong(strArrSplit[i + 1])));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return map;
    }

    public static Map<String, Long> parsePlayerStringToMap(String str, String str2) {
        String[] strArrSplit;
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(str2)) != null && strArrSplit.length != 0) {
            for (int i = 0; i < strArrSplit.length - 1; i += 2) {
                try {
                    map.put(strArrSplit[i], Long.valueOf(Long.parseLong(strArrSplit[i + 1])));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return map;
    }

    public static void putToMap(Map map, String str, String str2) {
        if (map == null || TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }

    public static void putToMap(Map map, String str, int i) {
        if (map == null || i == Integer.MIN_VALUE) {
            return;
        }
        map.put(str, Integer.valueOf(i));
    }

    public static void putToMap(Map map, String str, long j) {
        if (map == null || j == -2147483648L) {
            return;
        }
        map.put(str, Long.valueOf(j));
    }

    public static void putToMap(Map map, String str, Map map2) {
        if (map == null || map2 == null || map2.isEmpty()) {
            return;
        }
        map.put(str, map2);
    }

    public static void putToMap(Map map, String str, ArrayList arrayList) {
        if (map == null || arrayList == null || arrayList.isEmpty()) {
            return;
        }
        map.put(str, arrayList);
    }

    public static void putToMap(Map map, String str, float f) {
        if (map == null || f == Float.MIN_VALUE || f == Float.NaN) {
            return;
        }
        map.put(str, Float.valueOf(f));
    }

    public static void putToMap(Map map, String str, JSONObject jSONObject) {
        if (map == null || jSONObject == null) {
            return;
        }
        map.put(str, jSONObject);
    }
}
