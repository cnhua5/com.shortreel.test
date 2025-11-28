package p232o0ooo0oo;

import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O;
import com.google.common.base.AbstractC5168oOoOoOoO;
import com.google.common.base.O000oO000o;
import com.kuaishou.weapon.p0.t;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.thinkup.expressad.advanced.js.NativeAdvancedJsUtils;
import com.thinkup.expressad.om.o.m;
import com.thinkup.expressad.video.dynview.o.o;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* renamed from: o0ooɜo0ooșɜ.OooOoƛOooOo߰ƛ */
/* loaded from: classes4.dex */
public abstract class AbstractC6462OooOoOooOo {

    /* renamed from: O000oŠO000o͗Š */
    public static final String f17689O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public static final byte[] f17690O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static final Pattern f17691O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static final Pattern f17692O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static final Pattern f17693O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public static final Pattern f17694O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static HashMap f17695O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static final String[] f17696O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public static final String[] f17697O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public static final int[] f17698O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static final int[] f17699O0oOOO0oOO;

    /* renamed from: oOOooşoOOooವş */
    public static final String f17700oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final String f17701oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public static final int f17702oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public static final String f17703oOooooOooo;

    static {
        int i = Build.VERSION.SDK_INT;
        f17702oOooOoOooO = i;
        String str = Build.DEVICE;
        f17703oOooooOooo = str;
        String str2 = Build.MANUFACTURER;
        f17701oOoOoOoO = str2;
        String str3 = Build.MODEL;
        f17700oOOoooOOoo = str3;
        f17689O000oO000o = str + ", " + str3 + ", " + str2 + ", " + i;
        f17690O00ooO00oo = new byte[0];
        f17691O0O0oO0O0o = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f17692O0OOoO0OOo = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f17693O0Oo0O0Oo0 = Pattern.compile("%([A-Fa-f0-9]{2})");
        f17694O0OooO0Ooo = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f17696O0o0OO0o0O = new String[]{"alb", NativeAdvancedJsUtils.nm, "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", o.mno, "cze", SRStrategy.MEDIAINFO_KEY_CACHE_SIZE, m.o0o0, "nl", "ger", "de", "gre", t.n, "fre", o.n0o, "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", com.thinkup.expressad.foundation.on.on.o.m.omm0, "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", ScarConstants.IN_SIGNAL_KEY, "ms-ind", com.thinkup.expressad.foundation.on.on.o.m.omoo, "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", CmcdConfiguration.KEY_BUFFER_STARVATION, "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", IVideoEventLogger.FEATURE_KEY_SR, "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f17697O0o0oO0o0o = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f17698O0oO0O0oO0 = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f17699O0oOOO0oOO = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, VideoRef.VALUE_VIDEO_REF_FIRST_SUB_VID, 252, 251, 242, 245, 216, 223, 214, 209, MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, IVideoEventLogger.LOGGER_OPTION_ENGINE_CODE_OPTIMIZATION, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266, VideoRef.VALUE_VIDEO_REF_PALLAS_VID_LABELS, VideoRef.VALUE_VIDEO_REF_ORIGINAL_AUDIO_INFO_LIST, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 184, 173, 170, 163, 164, 249, 254, 247, 240, VideoRef.VALUE_VIDEO_REF_HAS_EMBEDED_SUBTITLE, VideoRef.VALUE_VIDEO_REF_FULL_SCREEN_STRATEGY, VideoRef.VALUE_VIDEO_REF_AI_BARRAGE_URL, VideoRef.VALUE_VIDEO_REF_CONST_DEPTH, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_COUNT, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, 204, 203, 230, VideoRef.VALUE_VIDEO_REF_PEAK, VideoRef.VALUE_VIDEO_REF_CATEGORY, VideoRef.VALUE_VIDEO_REF_SUBTITLE_POSITION_X, 250, 253, 244, 243};
    }

    /* renamed from: O000oŠO000o͗Š */
    public static int m17584O000oO000o(long[] jArr, long j, boolean z, boolean z2) {
        int i;
        int i2;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            i2 = ~iBinarySearch;
        } else {
            while (true) {
                i = iBinarySearch + 1;
                if (i >= jArr.length || jArr[i] != j) {
                    break;
                }
                iBinarySearch = i;
            }
            i2 = z ? iBinarySearch : i;
        }
        return z2 ? Math.min(jArr.length - 1, i2) : i2;
    }

    /* renamed from: O00ooťO00ooӂť */
    public static int m17585O00ooO00oo(List list, Comparable comparable, boolean z, boolean z2) {
        int i;
        int i2;
        int iBinarySearch = Collections.binarySearch(list, comparable);
        if (iBinarySearch < 0) {
            i2 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i = iBinarySearch - 1;
                if (i < 0 || ((Comparable) list.get(i)).compareTo(comparable) != 0) {
                    break;
                }
                iBinarySearch = i;
            }
            i2 = z ? iBinarySearch : i;
        }
        return z2 ? Math.max(0, i2) : i2;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static int m17586O0O0oO0O0o(O0ooO0oo o0ooO0oo, long j, boolean z, boolean z2) {
        int i;
        int iM17417oOoOoOoO = o0ooO0oo.m17417oOoOoOoO() - 1;
        int i2 = 0;
        while (i2 <= iM17417oOoOoOoO) {
            int i3 = (i2 + iM17417oOoOoOoO) >>> 1;
            if (o0ooO0oo.m17419oOooooOooo(i3) < j) {
                i2 = i3 + 1;
            } else {
                iM17417oOoOoOoO = i3 - 1;
            }
        }
        if (z && (i = iM17417oOoOoOoO + 1) < o0ooO0oo.m17417oOoOoOoO() && o0ooO0oo.m17419oOooooOooo(i) == j) {
            return i;
        }
        if (z2 && iM17417oOoOoOoO == -1) {
            return 0;
        }
        return iM17417oOoOoOoO;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static int m17587O0OOoO0OOo(int[] iArr, int i, boolean z, boolean z2) {
        int i2;
        int i3;
        int iBinarySearch = Arrays.binarySearch(iArr, i);
        if (iBinarySearch < 0) {
            i3 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i2 = iBinarySearch - 1;
                if (i2 < 0 || iArr[i2] != i) {
                    break;
                }
                iBinarySearch = i2;
            }
            i3 = z ? iBinarySearch : i2;
        }
        return z2 ? Math.max(0, i3) : i3;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static int m17588O0Oo0O0Oo0(long[] jArr, long j, boolean z, boolean z2) {
        int i;
        int i2;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            i2 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i = iBinarySearch - 1;
                if (i < 0 || jArr[i] != j) {
                    break;
                }
                iBinarySearch = i;
            }
            i2 = z ? iBinarySearch : i;
        }
        return z2 ? Math.max(0, i2) : i2;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static int m17591O0o0OO0o0O(int i, int i2) {
        return ((i + i2) - 1) / i2;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static void m17592O0o0oO0o0o(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static int m17593O0oO0O0oO0(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static float m17594O0oOOO0oOO(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static int m17595O0oOoO0oOo(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i, i3));
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static long m17596O0oo0O0oo0(long j, long j2, long j3) {
        return Math.max(j2, Math.min(j, j3));
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static int m17597O0oooO0ooo(byte[] bArr, int i, int i2, int i3) {
        while (i < i2) {
            i3 = f17699O0oOOO0oOO[i3 ^ (bArr[i] & 255)];
            i++;
        }
        return i3;
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static int m17598O0ooO0oo(byte[] bArr, int i, int i2, int i3) {
        while (i < i2) {
            i3 = f17698O0oO0O0oO0[((i3 >>> 24) ^ (bArr[i] & 255)) & 255] ^ (i3 << 8);
            i++;
        }
        return i3;
    }

    /* renamed from: OOOoźOOOoօź */
    public static Handler m17599OOOoOOOo(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static Handler m17600OOo0OOo0() {
        return m17601OOoOOOoO(null);
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public static Handler m17601OOoOOOoO(Handler.Callback callback) {
        return m17599OOOoOOOo((Looper) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(Looper.myLooper()), callback);
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public static Handler m17602Oo00oOo00o() {
        return m17603Oo0OOOo0OO(null);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public static Handler m17603Oo0OOOo0OO(Handler.Callback callback) {
        return m17599OOOoOOOo(m17616Ooo0oOoo0o(), callback);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static HashMap m17604Oo0OoOo0Oo() throws MissingResourceException {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap map = new HashMap(iSOLanguages.length + f17696O0o0OO0o0O.length);
        int i = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = f17696O0o0OO0o0O;
            if (i >= strArr.length) {
                return map;
            }
            map.put(strArr[i], strArr[i + 1]);
            i += 2;
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public static String m17605Oo0o0Oo0o0(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public static String m17606Oo0oOOo0oO(byte[] bArr) {
        return new String(bArr, O000oO000o.f12351oOoOoOoO);
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public static int m17607OoO0OOoO0O(int i) {
        if (i == 12) {
            return 743676;
        }
        switch (i) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            default:
                return 0;
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public static int m17608OoO0oOoO0o(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public static String m17609OoO0OoO0(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, O000oO000o.f12351oOoOoOoO);
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public static InterfaceC4909oo0Ooo0O.C4911oOooooOooo m17610OoOO0OoOO0(InterfaceC4909oo0Ooo0O interfaceC4909oo0Ooo0O, InterfaceC4909oo0Ooo0O.C4911oOooooOooo c4911oOooooOooo) {
        boolean zIsPlayingAd = interfaceC4909oo0Ooo0O.isPlayingAd();
        boolean zIsCurrentMediaItemSeekable = interfaceC4909oo0Ooo0O.isCurrentMediaItemSeekable();
        boolean zHasPreviousMediaItem = interfaceC4909oo0Ooo0O.hasPreviousMediaItem();
        boolean zHasNextMediaItem = interfaceC4909oo0Ooo0O.hasNextMediaItem();
        boolean zIsCurrentMediaItemLive = interfaceC4909oo0Ooo0O.isCurrentMediaItemLive();
        boolean zIsCurrentMediaItemDynamic = interfaceC4909oo0Ooo0O.isCurrentMediaItemDynamic();
        boolean zM9723OOo0OOo0 = interfaceC4909oo0Ooo0O.getCurrentTimeline().m9723OOo0OOo0();
        boolean z = false;
        InterfaceC4909oo0Ooo0O.C4911oOooooOooo.oOooOoOooO ooooooooooM9651oOOoooOOoo = new InterfaceC4909oo0Ooo0O.C4911oOooooOooo.oOooOoOooO().m9654oOooooOooo(c4911oOooooOooo).m9651oOOoooOOoo(4, !zIsPlayingAd).m9651oOOoooOOoo(5, zIsCurrentMediaItemSeekable && !zIsPlayingAd).m9651oOOoooOOoo(6, zHasPreviousMediaItem && !zIsPlayingAd).m9651oOOoooOOoo(7, !zM9723OOo0OOo0 && (zHasPreviousMediaItem || !zIsCurrentMediaItemLive || zIsCurrentMediaItemSeekable) && !zIsPlayingAd).m9651oOOoooOOoo(8, zHasNextMediaItem && !zIsPlayingAd).m9651oOOoooOOoo(9, !zM9723OOo0OOo0 && (zHasNextMediaItem || (zIsCurrentMediaItemLive && zIsCurrentMediaItemDynamic)) && !zIsPlayingAd).m9651oOOoooOOoo(10, !zIsPlayingAd).m9651oOOoooOOoo(11, zIsCurrentMediaItemSeekable && !zIsPlayingAd);
        if (zIsCurrentMediaItemSeekable && !zIsPlayingAd) {
            z = true;
        }
        return ooooooooooM9651oOOoooOOoo.m9651oOOoooOOoo(12, z).m9650O000oO000o();
    }

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public static String m17611OoOoOOoOoO(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < objArr.length; i++) {
            sb.append(objArr[i].getClass().getSimpleName());
            if (i < objArr.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    /* renamed from: OoOooƔOoOooғƔ */
    public static String m17612OoOooOoOoo(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return AbstractC5168oOoOoOoO.m10736O00ooO00oo(networkCountryIso);
            }
        }
        return AbstractC5168oOoOoOoO.m10736O00ooO00oo(Locale.getDefault().getCountry());
    }

    /* renamed from: OoOoƒOoOoतƒ */
    public static int m17613OoOoOoOo(ByteBuffer byteBuffer, int i) {
        int i2 = byteBuffer.getInt(i);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i2 : Integer.reverseBytes(i2);
    }

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public static Point m17614Ooo00Ooo00(Context context) {
        DisplayManager displayManager;
        Display display = (f17702oOooOoOooO < 17 || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : displayManager.getDisplay(0);
        if (display == null) {
            display = ((WindowManager) AbstractC6466oOooOoOooO.m17693O000oO000o((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return m17615Ooo0OOoo0O(context, display);
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public static Point m17615Ooo0OOoo0O(Context context, Display display) throws NumberFormatException {
        if (display.getDisplayId() == 0 && m17646o0oOOo0oOO(context)) {
            String strM17634o0OO0o0OO0 = f17702oOooOoOooO < 28 ? m17634o0OO0o0OO0("sys.display-size") : m17634o0OO0o0OO0("vendor.display-size");
            if (!TextUtils.isEmpty(strM17634o0OO0o0OO0)) {
                try {
                    String[] strArrM17661oOO00oOO00 = m17661oOO00oOO00(strM17634o0OO0o0OO0.trim(), TextureRenderKeys.KEY_IS_X);
                    if (strArrM17661oOO00oOO00.length == 2) {
                        int i = Integer.parseInt(strArrM17661oOO00oOO00[0]);
                        int i2 = Integer.parseInt(strArrM17661oOO00oOO00[1]);
                        if (i > 0 && i2 > 0) {
                            return new Point(i, i2);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("Util", "Invalid display size: " + strM17634o0OO0o0OO0);
            }
            if ("Sony".equals(f17701oOoOoOoO) && f17700oOOoooOOoo.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        int i3 = f17702oOooOoOooO;
        if (i3 >= 23) {
            m17621OoooOooo(display, point);
        } else if (i3 >= 17) {
            m17618Oooo0Oooo0(display, point);
        } else {
            m17617OooOoOooOo(display, point);
        }
        return point;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public static Looper m17616Ooo0oOoo0o() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    /* renamed from: OooOoƛOooOo߰ƛ */
    public static void m17617OooOoOooOo(Display display, Point point) {
        display.getSize(point);
    }

    /* renamed from: Oooo0ƜOooo0भƜ */
    public static void m17618Oooo0Oooo0(Display display, Point point) {
        display.getRealSize(point);
    }

    /* renamed from: OoooOƟOoooOˡƟ */
    public static int m17619OoooOOoooO(String str) throws NumberFormatException {
        String[] strArrM17661oOO00oOO00;
        int length;
        int i = 0;
        if (str == null || (length = (strArrM17661oOO00oOO00 = m17661oOO00oOO00(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrM17661oOO00oOO00[length - 1];
        boolean z = length >= 3 && "neg".equals(strArrM17661oOO00oOO00[length - 2]);
        try {
            i = Integer.parseInt((String) AbstractC6466oOooOoOooO.m17693O000oO000o(str2));
            if (z) {
                return -i;
            }
        } catch (NumberFormatException unused) {
        }
        return i;
    }

    /* renamed from: OooooƞOooooלƞ */
    public static int m17620OooooOoooo(int i) {
        if (i == 2 || i == 4) {
            return PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION;
        }
        if (i == 10) {
            return PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
        }
        if (i == 7) {
            return PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION;
        }
        if (i == 8) {
            return 6003;
        }
        switch (i) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
            default:
                switch (i) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR;
                }
        }
    }

    /* renamed from: OoooƝOoooैƝ */
    public static void m17621OoooOooo(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    /* renamed from: o0000Ơo0000ୋƠ */
    public static String m17622o0000o0000(int i) {
        if (i == 0) {
            return "NO";
        }
        if (i == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    /* renamed from: o000OƢo000OཱƢ */
    public static String m17623o000Oo000O(Locale locale) {
        return locale.toLanguageTag();
    }

    /* renamed from: o000oƣo000o০ƣ */
    public static long m17624o000oo000o(long j, float f) {
        return f == 1.0f ? j : Math.round(j * f);
    }

    /* renamed from: o000ơo000ࠦơ */
    public static String m17625o000o000(Locale locale) {
        return f17702oOooOoOooO >= 21 ? m17623o000Oo000O(locale) : locale.toString();
    }

    /* renamed from: o00O0ƥo00O0υƥ */
    public static long m17626o00O0o00O0(long j) {
        return j == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j;
    }

    /* renamed from: o00OOƧo00OOਹƧ */
    public static C4857o0o0o0o0 m17627o00OOo00OO(int i, int i2, int i3) {
        return new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo("audio/raw").m9245Ooo0OOoo0O(i2).m9268o0Oo0o0Oo0(i3).m9275oo000oo000(i).m9242OoOoOOoOoO();
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ */
    public static int m17628o00Ooo00Oo(int i, int i2) {
        if (i != 2) {
            if (i == 3) {
                return i2;
            }
            if (i != 4) {
                if (i != 268435456) {
                    if (i == 536870912) {
                        return i2 * 3;
                    }
                    if (i != 805306368) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            return i2 * 4;
        }
        return i2 * 2;
    }

    /* renamed from: o00OƦo00O॔Ʀ */
    public static int m17629o00Oo00O(int i) {
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 2;
        }
        if (i != 24) {
            return i != 32 ? 0 : 805306368;
        }
        return 536870912;
    }

    /* renamed from: o00o0Ʃo00o0శƩ */
    public static long m17630o00o0o00o0(long j, float f) {
        return f == 1.0f ? j : Math.round(j / f);
    }

    /* renamed from: o00ooƬo00ooญƬ */
    public static int m17631o00ooo00oo(int i) {
        if (i == 13) {
            return 1;
        }
        switch (i) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    /* renamed from: o0O0OƱo0O0OĦƱ */
    public static String[] m17632o0O0Oo0O0O() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return f17702oOooOoOooO >= 24 ? m17633o0O0oo0O0o(configuration) : new String[]{m17625o000o000(configuration.locale)};
    }

    /* renamed from: o0O0oƲo0O0oၜƲ */
    public static String[] m17633o0O0oo0O0o(Configuration configuration) {
        return m17661oOO00oOO00(configuration.getLocales().toLanguageTags(), ",");
    }

    /* renamed from: o0OO0ƴo0OO0आƴ */
    public static String m17634o0OO0o0OO0(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e) {
            AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("Util", "Failed to read system property " + str, e);
            return null;
        }
    }

    /* renamed from: o0OOOƶo0OOOདƶ */
    public static byte[] m17635o0OOOo0OOO(String str) {
        return str.getBytes(O000oO000o.f12351oOoOoOoO);
    }

    /* renamed from: o0OOoƷo0OOoݡƷ */
    public static int m17636o0OOoo0OOo(Uri uri) {
        int iM17638o0Oo0o0Oo0;
        String scheme = uri.getScheme();
        if (scheme != null && AbstractC5168oOoOoOoO.m10739oOooOoOooO("rtsp", scheme)) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iM17638o0Oo0o0Oo0 = m17638o0Oo0o0Oo0(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iM17638o0Oo0o0Oo0;
        }
        Matcher matcher = f17694O0OooO0Ooo.matcher((CharSequence) AbstractC6466oOooOoOooO.m17693O000oO000o(uri.getPath()));
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            if (strGroup.contains("format=mpd-time-csf")) {
                return 0;
            }
            if (strGroup.contains("format=m3u8-aapl")) {
                return 2;
            }
        }
        return 1;
    }

    /* renamed from: o0OOƵo0OOཱྀƵ */
    public static String m17637o0OOo0OO(int i) {
        switch (i) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return "metadata";
            case 6:
                return "camera motion";
            default:
                if (i < 10000) {
                    return "?";
                }
                return "custom (" + i + ")";
        }
    }

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ */
    public static int m17638o0Oo0o0Oo0(String str) {
        String strM10735O000oO000o = AbstractC5168oOoOoOoO.m10735O000oO000o(str);
        strM10735O000oO000o.getClass();
        switch (strM10735O000oO000o) {
            case "ism":
            case "isml":
                return 1;
            case "mpd":
                return 0;
            case "m3u8":
                return 2;
            default:
                return 4;
        }
    }

    /* renamed from: o0OoOƺo0OoOပƺ */
    public static boolean m17639o0OoOo0OoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, C6454Oo0oOOo0oO c6454Oo0oOOo0oO2, Inflater inflater) {
        if (c6454Oo0oOOo0oO.m17533oOooOoOooO() <= 0) {
            return false;
        }
        if (c6454Oo0oOOo0oO2.m17534oOooooOooo() < c6454Oo0oOOo0oO.m17533oOooOoOooO()) {
            c6454Oo0oOOo0oO2.m17532oOoOoOoO(c6454Oo0oOOo0oO.m17533oOooOoOooO() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17487O00ooO00oo(), c6454Oo0oOOo0oO.m17533oOooOoOooO());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(c6454Oo0oOOo0oO2.m17486O000oO000o(), iInflate, c6454Oo0oOOo0oO2.m17534oOooooOooo() - iInflate);
                if (!inflater.finished()) {
                    if (inflater.needsDictionary() || inflater.needsInput()) {
                        break;
                    }
                    if (iInflate == c6454Oo0oOOo0oO2.m17534oOooooOooo()) {
                        c6454Oo0oOOo0oO2.m17532oOoOoOoO(c6454Oo0oOOo0oO2.m17534oOooooOooo() * 2);
                    }
                } else {
                    c6454Oo0oOOo0oO2.m17526o000oo000o(iInflate);
                    inflater.reset();
                    return true;
                }
            } catch (DataFormatException unused) {
                return false;
            } finally {
                inflater.reset();
            }
        }
        return false;
    }

    /* renamed from: o0Oooƻo0OooԹƻ */
    public static String m17640o0Oooo0Ooo(int i) {
        return Integer.toString(i, 36);
    }

    /* renamed from: o0Ooƹo0Ooൕƹ */
    public static int m17641o0Ooo0Oo(Uri uri, String str) {
        if (str == null) {
            return m17636o0OOoo0OOo(uri);
        }
        switch (str) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    /* renamed from: o0o00Ƽo0o00ҸƼ */
    public static boolean m17642o0o00o0o00(Context context) {
        return f17702oOooOoOooO >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    /* renamed from: o0o0Oƾo0o0Oĉƾ */
    public static boolean m17643o0o0Oo0o0O(int i) {
        return i == 3 || i == 2 || i == 268435456 || i == 536870912 || i == 805306368 || i == 4;
    }

    /* renamed from: o0o0ƽo0o0Ȋƽ */
    public static boolean m17644o0o0o0o0(int i) {
        return i == 536870912 || i == 805306368 || i == 4;
    }

    /* renamed from: o0oO0ǁo0oO0Ҋǁ */
    public static boolean m17645o0oO0o0oO0(int i) {
        return i == 10 || i == 13;
    }

    /* renamed from: o0oOOǃo0oOO࣒ǃ */
    public static boolean m17646o0oOOo0oOO(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* renamed from: o0oOǂo0oOЪǂ */
    public static boolean m17647o0oOo0oO(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || "file".equals(scheme);
    }

    /* renamed from: o0oo0ǅo0oo0࣪ǅ */
    public static int m17648o0oo0o0oo0(int[] iArr, int i) {
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (iArr[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: o0ooOǇo0ooO݁Ǉ */
    public static long m17649o0ooOo0ooO(long j) {
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j * 1000;
    }

    /* renamed from: o0ooǆo0ooӗǆ */
    public static String m17650o0ooo0oo(String str) {
        int i = 0;
        while (true) {
            String[] strArr = f17697O0o0oO0o0o;
            if (i >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i])) {
                return strArr[i + 1] + str.substring(strArr[i].length());
            }
            i += 2;
        }
    }

    /* renamed from: oO000ǋoO000ٷǋ */
    public static String m17651oO000oO000(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strM10735O000oO000o = AbstractC5168oOoOoOoO.m10735O000oO000o(str);
        String str2 = m17663oOO0oOO0(strM10735O000oO000o, "-")[0];
        if (f17695O0o00O0o00 == null) {
            f17695O0o00O0o00 = m17604Oo0OoOo0Oo();
        }
        String str3 = (String) f17695O0o00O0o00.get(str2);
        if (str3 != null) {
            strM10735O000oO000o = str3 + strM10735O000oO000o.substring(str2.length());
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || o.mno.equals(str2)) ? m17650o0ooo0oo(strM10735O000oO000o) : strM10735O000oO000o;
    }

    /* renamed from: oO00OǍoO00O߾Ǎ */
    public static Object[] m17652oO00OoO00O(Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + objArr2.length);
        System.arraycopy(objArr2, 0, objArrCopyOf, objArr.length, objArr2.length);
        return objArrCopyOf;
    }

    /* renamed from: oO00oǏoO00oӊǏ */
    public static Object[] m17653oO00ooO00o(Object[] objArr, int i, int i2) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i >= 0);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i2 <= objArr.length);
        return Arrays.copyOfRange(objArr, i, i2);
    }

    /* renamed from: oO0O0ǊoO0O0ѰǊ */
    public static ExecutorService m17654oO0O0oO0O0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: o0ooɜo0ooșɜ.Ooo0oƘOoo0oฑƘ
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return AbstractC6462OooOoOooOo.m17675oOooOoOooO(str, runnable);
            }
        });
    }

    /* renamed from: oO0OOǎoO0OOĚǎ */
    public static Object[] m17655oO0OOoO0OO(Object[] objArr, int i) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i <= objArr.length);
        return Arrays.copyOf(objArr, i);
    }

    /* renamed from: oO0OoǓoO0Oo̯Ǔ */
    public static boolean m17656oO0OooO0Oo(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    /* renamed from: oO0o0ǔoO0o0Цǔ */
    public static long m17657oO0o0oO0o0(long j, long j2, long j3) {
        if (j3 >= j2 && j3 % j2 == 0) {
            return j / (j3 / j2);
        }
        if (j3 < j2 && j2 % j3 == 0) {
            return j * (j2 / j3);
        }
        return (long) (j * (j2 / j3));
    }

    /* renamed from: oO0oOǖoO0oOฒǖ */
    public static void m17658oO0oOoO0oO(Throwable th) throws Throwable {
        m17659oO0oooO0oo(th);
    }

    /* renamed from: oO0oǕoO0oՏǕ */
    public static void m17660oO0ooO0o(long[] jArr, long j, long j2) {
        int i = 0;
        if (j2 >= j && j2 % j == 0) {
            long j3 = j2 / j;
            while (i < jArr.length) {
                jArr[i] = jArr[i] / j3;
                i++;
            }
            return;
        }
        if (j2 >= j || j % j2 != 0) {
            double d = j / j2;
            while (i < jArr.length) {
                jArr[i] = (long) (jArr[i] * d);
                i++;
            }
            return;
        }
        long j4 = j / j2;
        while (i < jArr.length) {
            jArr[i] = jArr[i] * j4;
            i++;
        }
    }

    /* renamed from: oOO00ǚoOO00ྰǚ */
    public static String[] m17661oOO00oOO00(String str, String str2) {
        return str.split(str2, -1);
    }

    /* renamed from: oOO0OǜoOO0Oβǜ */
    public static ComponentName m17662oOO0OoOO0O(Context context, Intent intent) {
        return f17702oOooOoOooO >= 26 ? context.startForegroundService(intent) : context.startService(intent);
    }

    /* renamed from: oOO0ǛoOO0ĝǛ */
    public static String[] m17663oOO0oOO0(String str, String str2) {
        return str.split(str2, 2);
    }

    /* renamed from: oOOO0ǟoOOO0ࠡǟ */
    public static long m17664oOOO0oOOO0(long j, long j2, long j3) {
        long j4 = j - j2;
        return ((j ^ j4) & (j2 ^ j)) < 0 ? j3 : j4;
    }

    /* renamed from: oOOOOǡoOOOOՔǡ */
    public static byte[] m17665oOOOOoOOOO(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    /* renamed from: oOOOoǢoOOOoӿǢ */
    public static long m17666oOOOooOOOo(int i, int i2) {
        return m17668oOOo0oOOo0(i2) | (m17668oOOo0oOOo0(i) << 32);
    }

    /* renamed from: oOOOǠoOOOྺǠ */
    public static boolean m17667oOOOoOOO(SQLiteDatabase sQLiteDatabase, String str) {
        return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
    }

    /* renamed from: oOOo0ǣoOOo0̞ǣ */
    public static long m17668oOOo0oOOo0(int i) {
        return i & 4294967295L;
    }

    /* renamed from: oOOooşoOOooವş */
    public static int m17669oOOoooOOoo(List list, Comparable comparable, boolean z, boolean z2) {
        int i;
        int i2;
        int iBinarySearch = Collections.binarySearch(list, comparable);
        if (iBinarySearch < 0) {
            i2 = ~iBinarySearch;
        } else {
            int size = list.size();
            while (true) {
                i = iBinarySearch + 1;
                if (i >= size || ((Comparable) list.get(i)).compareTo(comparable) != 0) {
                    break;
                }
                iBinarySearch = i;
            }
            i2 = z ? iBinarySearch : i;
        }
        return z2 ? Math.min(list.size() - 1, i2) : i2;
    }

    /* renamed from: oOOoǤoOOoʬǤ */
    public static CharSequence m17670oOOooOOo(CharSequence charSequence, int i) {
        return charSequence.length() <= i ? charSequence : charSequence.subSequence(0, i);
    }

    /* renamed from: oOo00ǦoOo00ႎǦ */
    public static String m17671oOo00oOo00(String str) {
        int length = str.length();
        int iEnd = 0;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) == '%') {
                i++;
            }
        }
        if (i == 0) {
            return str;
        }
        int i3 = length - (i * 2);
        StringBuilder sb = new StringBuilder(i3);
        Matcher matcher = f17693O0Oo0O0Oo0.matcher(str);
        while (i > 0 && matcher.find()) {
            char c = (char) Integer.parseInt((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1)), 16);
            sb.append((CharSequence) str, iEnd, matcher.start());
            sb.append(c);
            iEnd = matcher.end();
            i--;
        }
        if (iEnd < length) {
            sb.append((CharSequence) str, iEnd, length);
        }
        if (sb.length() != i3) {
            return null;
        }
        return sb.toString();
    }

    /* renamed from: oOo0OǨoOo0OకǨ */
    public static long m17672oOo0OoOo0O(long j) {
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j / 1000;
    }

    /* renamed from: oOoOOǫoOoOOͧǫ */
    public static void m17673oOoOOoOoOO(Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static boolean m17674oOoOoOoO(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ Thread m17675oOooOoOooO(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static long m17676oOooooOooo(long j, long j2, long j3) {
        long j4 = j + j2;
        return ((j ^ j4) & (j2 ^ j4)) < 0 ? j3 : j4;
    }

    /* renamed from: oo000ưoo000ວư */
    public static String[] m17677oo000oo000() {
        String[] strArrM17632o0O0Oo0O0O = m17632o0O0Oo0O0O();
        for (int i = 0; i < strArrM17632o0O0Oo0O0O.length; i++) {
            strArrM17632o0O0Oo0O0O[i] = m17651oO000oO000(strArrM17632o0O0Oo0O0O[i]);
        }
        return strArrM17632o0O0Oo0O0O;
    }

    /* renamed from: ooO00ǒooO00Οǒ */
    public static boolean m17678ooO00ooO00(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static Object m17589O0OooO0Ooo(Object obj) {
        return obj;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static Object[] m17590O0o00O0o00(Object[] objArr) {
        return objArr;
    }

    /* renamed from: oO0ooǗoO0ooԍǗ */
    public static void m17659oO0oooO0oo(Throwable th) throws Throwable {
        throw th;
    }
}
