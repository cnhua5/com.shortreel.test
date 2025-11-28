package com.applovin.impl;

import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.model.VideoRef;

/* loaded from: classes3.dex */
public abstract class u6 {
    public static String a(Integer num) {
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 2) {
            return "SFBX CMP";
        }
        if (iIntValue == 3) {
            return "Liveramp CMP";
        }
        if (iIntValue == 5) {
            return "UserCentrics CMP";
        }
        if (iIntValue == 6) {
            return "Sourcepoint Dialogue CMP";
        }
        if (iIntValue == 7) {
            return "Didomi CMP";
        }
        if (iIntValue == 27) {
            return "Associated Newspapers Ltd CMP";
        }
        if (iIntValue == 28) {
            return "Onetrust / Cookiepro CMP";
        }
        if (iIntValue == 104) {
            return "AdOcean CMP";
        }
        if (iIntValue == 105) {
            return "Dailymotion CMP";
        }
        if (iIntValue == 302) {
            return "Gravito CMP";
        }
        if (iIntValue == 303) {
            return "Impala CMP";
        }
        if (iIntValue == 414) {
            return "MBEX LTD CMP";
        }
        if (iIntValue == 415) {
            return "Match Group LLC CMP";
        }
        switch (iIntValue) {
            case 10:
                break;
            case 14:
                break;
            case 21:
                break;
            case 31:
                break;
            case 35:
                break;
            case 59:
                break;
            case 68:
                break;
            case 72:
                break;
            case 76:
                break;
            case 79:
                break;
            case 84:
                break;
            case 90:
                break;
            case 123:
                break;
            case 125:
                break;
            case 134:
                break;
            case 167:
                break;
            case 171:
                break;
            case 198:
                break;
            case 212:
                break;
            case 231:
                break;
            case VideoRef.VALUE_VIDEO_REF_PALLAS_VID_LABELS /* 237 */:
                break;
            case 246:
                break;
            case 258:
                break;
            case 260:
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_REQ_FINSIH_TIME /* 273 */:
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN /* 280 */:
                break;
            case 300:
                break;
            case 306:
                break;
            case 309:
                break;
            case 318:
                break;
            case 327:
                break;
            case 329:
                break;
            case 340:
                break;
            case 345:
                break;
            case 348:
                break;
            case 355:
                break;
            case 371:
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DEMUXER_STALL_500 /* 385 */:
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500 /* 387 */:
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_MILLISECOND /* 397 */:
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_BYTEVC1_SW_FORBIDDEN /* 399 */:
                break;
            case 409:
                break;
            case 421:
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_h266 /* 432 */:
                break;
            case 436:
                break;
            default:
                switch (iIntValue) {
                }
        }
        return null;
    }
}
