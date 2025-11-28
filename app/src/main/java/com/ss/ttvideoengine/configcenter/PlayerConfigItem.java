package com.ss.ttvideoengine.configcenter;

/* loaded from: classes7.dex */
public class PlayerConfigItem extends ConfigItem {
    public static final int STAGE_NONE = -1;
    public static final int STAGE_PLAYER_CREATE = 0;
    public static final int STAGE_PLAYER_REUSE = 1;
    protected int batchExecuteStage;

    public PlayerConfigItem(int i, Object obj, int i2) {
        super(i, obj, 0, i2, 1);
        this.batchExecuteStage = 0;
    }

    public PlayerConfigItem(int i, Object obj, int i2, int i3) {
        super(i, obj, 0, i2, 1);
        this.batchExecuteStage = i3;
    }
}
