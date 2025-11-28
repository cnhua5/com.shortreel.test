package com.thinkup.expressad.m0;

import android.text.TextUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.expressad.reward.o.o0;

/* loaded from: classes7.dex */
public final class o {
    public static final int m = 2000;
    private static final int m0 = 700;
    private static final int mm = 900;
    private static final int mo = 800;
    public static final int n = 3000;
    public static final int o = 1000;
    public static final int o0 = 3000;
    public static final int om = 6000;
    private static final int on = 600;
    public static final int oo = 5000;

    private static int o(int i) {
        return i + 900;
    }

    private static int o(int i, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return i;
            }
            if (str.startsWith("errorCode: ") && str.length() > 16) {
                return Integer.parseInt(str.substring(11, 15));
            }
            if (str.equals("do not have sorceList")) {
                return i + 601;
            }
            if (str.equals("Network error,UnknownHostException")) {
                return i + 602;
            }
            if (str.equals("v3 is timeout")) {
                return i + 603;
            }
            if (!str.equals("Current unit is loading!") && !str.equals("current unit is loading")) {
                if (str.equals("Network error,I/O exception response null")) {
                    return i + 605;
                }
                if (str.equals("Network error,ConnectException")) {
                    return i + 606;
                }
                if (str.equals("Network error,socket timeout exception")) {
                    return i + 607;
                }
                if (str.equals("Network error,disconnected network exception")) {
                    return i + 608;
                }
                if (str.equals("Network error,timeout exception")) {
                    return i + 609;
                }
                if (str.startsWith("Network error,please check state code")) {
                    return i + 610;
                }
                if (str.equals("Network error,I/O exception contents null")) {
                    return i + 611;
                }
                if (str.equals("Network unknown error")) {
                    return i + 612;
                }
                if (str.equals("Network error,I/O exception")) {
                    return i + 613;
                }
                if (str.equals("web env is not support")) {
                    return i + 614;
                }
                if (str.equals("Network error,unknown")) {
                    return i + 615;
                }
                if (str.equals("Network error，sslp exception")) {
                    return i + 616;
                }
                if (str.startsWith("Cast exception, return data")) {
                    return i + 617;
                }
                if (str.equals("REQUEST_TIMEOUT")) {
                    return i + 701;
                }
                if (str.startsWith("The server returns an exception")) {
                    return i + 702;
                }
                if (!str.equals(o0.o) && !str.equals("Need show campaign list is NULL!")) {
                    if (str.startsWith("load no ad")) {
                        return i + 704;
                    }
                    if (str.equals("EXCEPTION_UNIT_NOT_FOUND_IN_APP")) {
                        return i + 705;
                    }
                    if (str.equals("EXCEPTION_UNIT_BIDDING_TYPE_ERROR")) {
                        return i + 706;
                    }
                    if (str.equals("No video campaign")) {
                        return i + 707;
                    }
                    if (str.equals("EXCEPTION_RETURN_EMPTY")) {
                        return i + TTVideoEngineInterface.PLAYER_OPTION_ENABLE_TEXTURE_RENDER_NO_RENDER_CHECK;
                    }
                    if (str.equals("EXCEPTION_APP_PLATFORM_ERROR")) {
                        return i + TTVideoEngineInterface.PLAYER_OPTION_SET_PRECISE_PAUSE_PTS;
                    }
                    if (str.equals("EXCEPTION_SERVICE_REQUEST_OS_VERSION_REQUIRED")) {
                        return i + 710;
                    }
                    if (str.equals(com.thinkup.expressad.mbbanner.o.o.n)) {
                        return i + 801;
                    }
                    if (str.equals("resource load timeout is tpl: false")) {
                        return i + 802;
                    }
                    if (str.startsWith("resource download failed")) {
                        return i + 803;
                    }
                    if (str.equals("temp preload success but isReady false")) {
                        return i + 804;
                    }
                    if (str.equals("temp resource download failed")) {
                        return i + 805;
                    }
                    if (str.equals("tpl temp resource download failed")) {
                        return i + 806;
                    }
                    if (str.equals("resource load timeout is tpl: true")) {
                        return i + 807;
                    }
                    if (!str.startsWith("https://") && !str.startsWith("http://")) {
                        return str.equals("mraid resource write fail") ? i + MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME : str.startsWith("data save failed:") ? i + MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STAT_INFO : str.equals("resource load timeout") ? i + MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_STREAM_SESSION_ID : str.startsWith("tpl temp preload failed") ? i + MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_SDK_DNS_IP : i;
                    }
                    return i + 808;
                }
                return i + 703;
            }
            return i + 604;
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }
}
