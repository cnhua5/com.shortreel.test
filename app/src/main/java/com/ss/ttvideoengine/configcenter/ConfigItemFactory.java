package com.ss.ttvideoengine.configcenter;

import androidx.annotation.Nullable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* loaded from: classes7.dex */
public class ConfigItemFactory {
    private static final String TAG = "ConfigItemFactory";

    public static boolean isCommonPlayerOption(int i) {
        return i >= 40000 && i < 50000;
    }

    @Nullable
    public ConfigItem createFloatOption(int i, float f) {
        if (isCommonPlayerOption(i)) {
            return new PlayerConfigItem(i, Float.valueOf(f), 3);
        }
        switch (i) {
            case 325:
                return new PlayerConfigItem(303, Float.valueOf(f), 3, -1);
            case 326:
                return new PlayerConfigItem(304, Float.valueOf(f), 3, -1);
            case 327:
                return new PlayerConfigItem(305, Float.valueOf(f), 3, -1);
            case 328:
                return new PlayerConfigItem(306, Float.valueOf(f), 3, -1);
            default:
                switch (i) {
                    case 344:
                        return new PlayerConfigItem(MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, Float.valueOf(f), 3, -1);
                    case 345:
                        return new PlayerConfigItem(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_LUFS, Float.valueOf(f), 3, -1);
                    case 346:
                        return new PlayerConfigItem(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, Float.valueOf(f), 3, -1);
                    case 347:
                        break;
                    case 348:
                        return new PlayerConfigItem(1151, Float.valueOf(f), 3, -1);
                    case 349:
                        return new PlayerConfigItem(1152, Float.valueOf(f), 3, -1);
                    case TTVideoEngineInterface.PLAYER_OPTION_AE_LU_RANG /* 350 */:
                        return new PlayerConfigItem(1153, Float.valueOf(f), 3, -1);
                    case 351:
                        return new PlayerConfigItem(1154, Float.valueOf(f), 3, -1);
                    case 352:
                        return new PlayerConfigItem(1155, Float.valueOf(f), 3, -1);
                    case 353:
                        return new PlayerConfigItem(1156, Float.valueOf(f), 3, -1);
                    case 354:
                        return new PlayerConfigItem(1157, Float.valueOf(f), 3, -1);
                    default:
                        switch (i) {
                            case TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER /* 527 */:
                            case TTVideoEngineInterface.PLAYER_OPTION_ABR_SWITCH_PENALTY_PARAMETER /* 528 */:
                            case TTVideoEngineInterface.PLAYER_OPTION_ABR_BANDWIDTH_PARAMETER /* 529 */:
                                break;
                            default:
                                TTVideoEngineLog.w(TAG, "unknown option key: " + i + ", value: " + f);
                                return null;
                        }
                }
                return new EngineConfigItem(i, Float.valueOf(f), 3);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:200)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @androidx.annotation.Nullable
    public com.ss.ttvideoengine.configcenter.ConfigItem createIntOption(int r12, int r13) {
        /*
            Method dump skipped, instructions count: 4768
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.configcenter.ConfigItemFactory.createIntOption(int, int):com.ss.ttvideoengine.configcenter.ConfigItem");
    }

    @Nullable
    public ConfigItem createLongOption(int i, long j) {
        if (isCommonPlayerOption(i)) {
            return new PlayerConfigItem(i, Long.valueOf(j), 2);
        }
        if (i == 709) {
            return new PlayerConfigItem(668, Long.valueOf(j), 2);
        }
        TTVideoEngineLog.w(TAG, "unknown option key: " + i + ", value: " + j);
        return null;
    }

    @Nullable
    public ConfigItem createStringOption(int i, String str) {
        if (isCommonPlayerOption(i)) {
            return new PlayerConfigItem(i, str, 4);
        }
        if (i == 355) {
            return new PlayerConfigItem(1158, str, 4, -1);
        }
        if (i != 531) {
            if (i == 662) {
                return new PlayerConfigItem(202, str, 4, -1);
            }
            if (i != 1000) {
                if (i == 360) {
                    return new PlayerConfigItem(1161, str, 4, -1);
                }
                if (i == 361) {
                    return new PlayerConfigItem(1162, str, 4, -1);
                }
                switch (i) {
                    case 538:
                    case 539:
                    case 540:
                        break;
                    default:
                        switch (i) {
                            case 545:
                            case 546:
                            case 547:
                                break;
                            default:
                                switch (i) {
                                    case TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_LOAD_CONFIG /* 1410 */:
                                    case TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_RANGE_CONFIG /* 1411 */:
                                    case TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_BUFFER_CONFIG /* 1412 */:
                                        break;
                                    default:
                                        TTVideoEngineLog.w(TAG, "unknown option key: " + i + ", value: " + str);
                                        return null;
                                }
                        }
                }
            }
        }
        return new EngineConfigItem(i, str, 4);
    }
}
