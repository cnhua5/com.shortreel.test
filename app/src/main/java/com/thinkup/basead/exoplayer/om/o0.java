package com.thinkup.basead.exoplayer.om;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.adjust.sdk.Constants;
import com.thinkup.basead.exoplayer.mn.m00;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SuppressLint({"InlinedApi"})
@TargetApi(16)
/* loaded from: classes7.dex */
public final class o0 {
    private static final SparseIntArray m0;
    private static final String mm = "avc2";
    private static final Map<String, Integer> mn;
    private static final String mo = "avc1";
    private static final String n = "OMX.MTK.AUDIO.DECODER.RAW";
    private static final String n0 = "hev1";
    private static final String no = "hvc1";
    private static final String o = "MediaCodecUtil";
    private static final SparseIntArray on;
    private static final String m = "OMX.google.raw.decoder";
    private static final com.thinkup.basead.exoplayer.om.o o0 = com.thinkup.basead.exoplayer.om.o.o(m);
    private static final Pattern oo = Pattern.compile("^\\D?(\\d+)$");
    private static final HashMap<o, List<com.thinkup.basead.exoplayer.om.o>> om = new HashMap<>();
    private static int nm = -1;

    public static class m extends Exception {
        public /* synthetic */ m(Throwable th, byte b) {
            this(th);
        }

        private m(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    public interface n {
        boolean m();

        int o();

        MediaCodecInfo o(int i);

        boolean o(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);
    }

    public static final class o {
        public final boolean m;
        public final String o;

        public o(String str, boolean z) {
            this.o = str;
            this.m = z;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == o.class) {
                o oVar = (o) obj;
                if (TextUtils.equals(this.o, oVar.o) && this.m == oVar.m) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            String str = this.o;
            return (((str == null ? 0 : str.hashCode()) + 31) * 31) + (this.m ? 1231 : 1237);
        }
    }

    /* renamed from: com.thinkup.basead.exoplayer.om.o0$o0, reason: collision with other inner class name */
    public static final class C0478o0 implements n {
        private C0478o0() {
        }

        @Override // com.thinkup.basead.exoplayer.om.o0.n
        public final boolean m() {
            return false;
        }

        @Override // com.thinkup.basead.exoplayer.om.o0.n
        public final int o() {
            return MediaCodecList.getCodecCount();
        }

        public /* synthetic */ C0478o0(byte b) {
            this();
        }

        @Override // com.thinkup.basead.exoplayer.om.o0.n
        public final MediaCodecInfo o(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // com.thinkup.basead.exoplayer.om.o0.n
        public final boolean o(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "video/avc".equals(str);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        on = sparseIntArray;
        sparseIntArray.put(66, 1);
        sparseIntArray.put(77, 2);
        sparseIntArray.put(88, 4);
        sparseIntArray.put(100, 8);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        m0 = sparseIntArray2;
        sparseIntArray2.put(10, 1);
        sparseIntArray2.put(11, 4);
        sparseIntArray2.put(12, 8);
        sparseIntArray2.put(13, 16);
        sparseIntArray2.put(20, 32);
        sparseIntArray2.put(21, 64);
        sparseIntArray2.put(22, 128);
        sparseIntArray2.put(30, 256);
        sparseIntArray2.put(31, 512);
        sparseIntArray2.put(32, 1024);
        sparseIntArray2.put(40, 2048);
        sparseIntArray2.put(41, 4096);
        sparseIntArray2.put(42, 8192);
        sparseIntArray2.put(50, 16384);
        sparseIntArray2.put(51, 32768);
        sparseIntArray2.put(52, 65536);
        HashMap map = new HashMap();
        mn = map;
        map.put("L30", 1);
        map.put("L60", 4);
        map.put("L63", 16);
        map.put("L90", 64);
        map.put("L93", 256);
        map.put("L120", 1024);
        map.put("L123", 4096);
        map.put("L150", 16384);
        map.put("L153", 65536);
        map.put("L156", 262144);
        map.put("L180", 1048576);
        map.put("L183", 4194304);
        map.put("L186", 16777216);
        map.put("H30", 2);
        map.put("H60", 8);
        map.put("H63", 32);
        map.put("H90", 128);
        map.put("H93", 512);
        map.put("H120", 2048);
        map.put("H123", 8192);
        map.put("H150", 32768);
        map.put("H153", 131072);
        map.put("H156", 524288);
        map.put("H180", 2097152);
        map.put("H183", 8388608);
        map.put("H186", 33554432);
    }

    private o0() {
    }

    private static void m(String str, boolean z) {
        try {
            n(str, z);
        } catch (m e) {
            Log.e(o, "Codec warming failed", e);
        }
    }

    private static synchronized List<com.thinkup.basead.exoplayer.om.o> n(String str, boolean z) {
        try {
            o oVar = new o(str, z);
            HashMap<o, List<com.thinkup.basead.exoplayer.om.o>> map = om;
            List<com.thinkup.basead.exoplayer.om.o> list = map.get(oVar);
            if (list != null) {
                return list;
            }
            int i = m00.o;
            byte b = 0;
            n ooVar = i >= 21 ? new oo(z) : new C0478o0(b);
            ArrayList<com.thinkup.basead.exoplayer.om.o> arrayListO = o(oVar, ooVar, str);
            if (z && arrayListO.isEmpty() && 21 <= i && i <= 23) {
                ooVar = new C0478o0(b);
                arrayListO = o(oVar, ooVar, str);
                if (!arrayListO.isEmpty()) {
                    Log.w(o, "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + arrayListO.get(0).n);
                }
            }
            if ("audio/eac3-joc".equals(str)) {
                arrayListO.addAll(o(new o("audio/eac3", oVar.m), ooVar, str));
            }
            o(arrayListO);
            List<com.thinkup.basead.exoplayer.om.o> listUnmodifiableList = Collections.unmodifiableList(arrayListO);
            map.put(oVar, listUnmodifiableList);
            return listUnmodifiableList;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static int o(int i) {
        if (i == 1 || i == 2) {
            return 25344;
        }
        switch (i) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            default:
                return -1;
        }
    }

    @TargetApi(21)
    public static final class oo implements n {
        private MediaCodecInfo[] m;
        private final int o;

        public oo(boolean z) {
            this.o = z ? 1 : 0;
        }

        private void n() {
            if (this.m == null) {
                this.m = new MediaCodecList(this.o).getCodecInfos();
            }
        }

        @Override // com.thinkup.basead.exoplayer.om.o0.n
        public final boolean m() {
            return true;
        }

        @Override // com.thinkup.basead.exoplayer.om.o0.n
        public final int o() {
            n();
            return this.m.length;
        }

        @Override // com.thinkup.basead.exoplayer.om.o0.n
        public final MediaCodecInfo o(int i) {
            n();
            return this.m[i];
        }

        @Override // com.thinkup.basead.exoplayer.om.o0.n
        public final boolean o(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported("secure-playback");
        }
    }

    public static com.thinkup.basead.exoplayer.om.o o() {
        return o0;
    }

    public static int m() {
        if (nm == -1) {
            int iMax = 0;
            com.thinkup.basead.exoplayer.om.o oVarO = o("video/avc", false);
            if (oVarO != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrO = oVarO.o();
                int length = codecProfileLevelArrO.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i = codecProfileLevelArrO[iMax].level;
                    int i2 = 25344;
                    if (i != 1 && i != 2) {
                        i2 = 414720;
                        switch (i) {
                            case 8:
                            case 16:
                            case 32:
                                i2 = 101376;
                                break;
                            case 64:
                                i2 = 202752;
                                break;
                            case 128:
                            case 256:
                                break;
                            case 512:
                                i2 = 921600;
                                break;
                            case 1024:
                                i2 = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i2 = 2097152;
                                break;
                            case 8192:
                                i2 = 2228224;
                                break;
                            case 16384:
                                i2 = 5652480;
                                break;
                            case 32768:
                            case 65536:
                                i2 = 9437184;
                                break;
                            default:
                                i2 = -1;
                                break;
                        }
                    }
                    iMax2 = Math.max(i2, iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, m00.o >= 21 ? 345600 : 172800);
            }
            nm = iMax;
        }
        return nm;
    }

    @Nullable
    public static com.thinkup.basead.exoplayer.om.o o(String str, boolean z) {
        List<com.thinkup.basead.exoplayer.om.o> listN = n(str, z);
        if (listN.isEmpty()) {
            return null;
        }
        return listN.get(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> o(java.lang.String r9) {
        /*
            r0 = 0
            if (r9 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "\\."
            java.lang.String[] r1 = r9.split(r1)
            r2 = 0
            r3 = r1[r2]
            r3.getClass()
            int r4 = r3.hashCode()
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = -1
            switch(r4) {
                case 3006243: goto L3e;
                case 3006244: goto L33;
                case 3199032: goto L28;
                case 3214780: goto L1d;
                default: goto L1b;
            }
        L1b:
            r2 = r8
            goto L47
        L1d:
            java.lang.String r2 = "hvc1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L26
            goto L1b
        L26:
            r2 = r5
            goto L47
        L28:
            java.lang.String r2 = "hev1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L31
            goto L1b
        L31:
            r2 = r6
            goto L47
        L33:
            java.lang.String r2 = "avc2"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L3c
            goto L1b
        L3c:
            r2 = r7
            goto L47
        L3e:
            java.lang.String r4 = "avc1"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L47
            goto L1b
        L47:
            switch(r2) {
                case 0: goto Lc1;
                case 1: goto Lc1;
                case 2: goto L4b;
                case 3: goto L4b;
                default: goto L4a;
            }
        L4a:
            return r0
        L4b:
            int r2 = r1.length
            r3 = 4
            java.lang.String r4 = "Ignoring malformed HEVC codec string: "
            java.lang.String r8 = "MediaCodecUtil"
            if (r2 >= r3) goto L5b
            java.lang.String r9 = r4.concat(r9)
            android.util.Log.w(r8, r9)
            return r0
        L5b:
            java.util.regex.Pattern r2 = com.thinkup.basead.exoplayer.om.o0.oo
            r3 = r1[r7]
            java.util.regex.Matcher r2 = r2.matcher(r3)
            boolean r3 = r2.matches()
            if (r3 != 0) goto L71
            java.lang.String r9 = r4.concat(r9)
            android.util.Log.w(r8, r9)
            return r0
        L71:
            java.lang.String r9 = r2.group(r7)
            java.lang.String r3 = "1"
            boolean r3 = r3.equals(r9)
            if (r3 == 0) goto L7f
            r6 = r7
            goto L87
        L7f:
            java.lang.String r3 = "2"
            boolean r3 = r3.equals(r9)
            if (r3 == 0) goto Lb3
        L87:
            java.util.Map<java.lang.String, java.lang.Integer> r9 = com.thinkup.basead.exoplayer.om.o0.mn
            r1 = r1[r5]
            java.lang.Object r9 = r9.get(r1)
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r9 != 0) goto La9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown HEVC level string: "
            r9.<init>(r1)
            java.lang.String r1 = r2.group(r7)
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            android.util.Log.w(r8, r9)
            return r0
        La9:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            r0.<init>(r1, r9)
            return r0
        Lb3:
            java.lang.String r1 = "Unknown HEVC profile string: "
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.String r9 = r1.concat(r9)
            android.util.Log.w(r8, r9)
            return r0
        Lc1:
            android.util.Pair r9 = m(r9, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.om.o0.o(java.lang.String):android.util.Pair");
    }

    private static boolean m(String str) {
        if (m00.o > 22) {
            return false;
        }
        String str2 = m00.o0;
        if ("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) {
            return "OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str);
        }
        return false;
    }

    private static Pair<Integer, Integer> m(String str, String[] strArr) {
        Integer numValueOf;
        Integer numValueOf2;
        if (strArr.length < 2) {
            Log.w(o, "Ignoring malformed AVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                numValueOf2 = Integer.valueOf(Integer.parseInt(strArr[1].substring(0, 2), 16));
                numValueOf = Integer.valueOf(Integer.parseInt(strArr[1].substring(4), 16));
            } else if (strArr.length >= 3) {
                Integer numValueOf3 = Integer.valueOf(Integer.parseInt(strArr[1]));
                numValueOf = Integer.valueOf(Integer.parseInt(strArr[2]));
                numValueOf2 = numValueOf3;
            } else {
                Log.w(o, "Ignoring malformed AVC codec string: ".concat(String.valueOf(str)));
                return null;
            }
            int i = on.get(numValueOf2.intValue(), -1);
            if (i == -1) {
                Log.w(o, "Unknown AVC profile: ".concat(String.valueOf(numValueOf2)));
                return null;
            }
            int i2 = m0.get(numValueOf.intValue(), -1);
            if (i2 == -1) {
                Log.w(o, "Unknown AVC level: ".concat(String.valueOf(numValueOf)));
                return null;
            }
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        } catch (NumberFormatException unused) {
            Log.w(o, "Ignoring malformed AVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.ArrayList<com.thinkup.basead.exoplayer.om.o> o(com.thinkup.basead.exoplayer.om.o0.o r19, com.thinkup.basead.exoplayer.om.o0.n r20, java.lang.String r21) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.om.o0.o(com.thinkup.basead.exoplayer.om.o0$o, com.thinkup.basead.exoplayer.om.o0$n, java.lang.String):java.util.ArrayList");
    }

    private static boolean o(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i = m00.o;
        if (i < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i < 18 && "OMX.SEC.MP3.Decoder".equals(str)) {
            return false;
        }
        if (i < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = m00.m;
            if ("a70".equals(str3) || ("Xiaomi".equals(m00.n) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = m00.m;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = m00.m;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && Constants.REFERRER_API_SAMSUNG.equals(m00.n))) {
            String str6 = m00.m;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i <= 19 && "OMX.SEC.vp8.dec".equals(str) && Constants.REFERRER_API_SAMSUNG.equals(m00.n)) {
            String str7 = m00.m;
            if (str7.startsWith(com.thinkup.expressad.foundation.on.o.mno) || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i <= 19 && m00.m.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return ("audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    private static void o(List<com.thinkup.basead.exoplayer.om.o> list) {
        if (m00.o < 26) {
            if (list.size() <= 1 || !n.equals(list.get(0).n)) {
                return;
            }
            for (int i = 1; i < list.size(); i++) {
                com.thinkup.basead.exoplayer.om.o oVar = list.get(i);
                if (m.equals(oVar.n)) {
                    list.remove(i);
                    list.add(0, oVar);
                    return;
                }
            }
        }
    }

    private static Pair<Integer, Integer> o(String str, String[] strArr) {
        int i;
        if (strArr.length < 4) {
            Log.w(o, "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        Matcher matcher = oo.matcher(strArr[1]);
        if (!matcher.matches()) {
            Log.w(o, "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i = 1;
        } else {
            if (!"2".equals(strGroup)) {
                Log.w(o, "Unknown HEVC profile string: ".concat(String.valueOf(strGroup)));
                return null;
            }
            i = 2;
        }
        Integer num = mn.get(strArr[3]);
        if (num == null) {
            Log.w(o, "Unknown HEVC level string: " + matcher.group(1));
            return null;
        }
        return new Pair<>(Integer.valueOf(i), num);
    }
}
