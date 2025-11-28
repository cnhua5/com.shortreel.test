package com.ss.texturerender.effect;

import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class EffectConfig {
    public static boolean sEnableEGLCheckSupportGL3V = false;
    public static boolean sTRUseVBO = false;
    private final String LOG_TAG;
    private int mEGLBitDepth;
    private ConcurrentHashMap<Integer, Integer> mEffectOpenMap;
    private int mTexType;
    private int openRenderDirectly;
    private boolean openSR;
    private boolean openSharpen;
    private boolean openTile;

    public EffectConfig(int i) {
        this.openSR = false;
        this.openSharpen = false;
        this.openTile = false;
        this.openRenderDirectly = 0;
        this.mEffectOpenMap = new ConcurrentHashMap<>();
        this.mTexType = -1;
        this.mEGLBitDepth = 8;
        this.LOG_TAG = TextureRenderLog.getLogTag(this);
        this.mTexType = i;
    }

    public int getEGLBitDepth() {
        return this.mEGLBitDepth;
    }

    public ConcurrentHashMap<Integer, Integer> getEffectConfigMap() {
        return this.mEffectOpenMap;
    }

    public boolean getEffectOpen(int i) {
        Integer num = this.mEffectOpenMap.get(Integer.valueOf(i));
        return num != null && num.intValue() == 1;
    }

    public boolean hasFboEffect() {
        for (Map.Entry<Integer, Integer> entry : this.mEffectOpenMap.entrySet()) {
            if (entry.getKey().intValue() != 1 && entry.getKey().intValue() != 5) {
                return true;
            }
        }
        return false;
    }

    public int isOpenRenderDirectly() {
        return this.openRenderDirectly;
    }

    public boolean isOpenSR() {
        return this.openSR;
    }

    public boolean isOpenSharpen() {
        return this.openSharpen;
    }

    public boolean isOpenTile() {
        return this.openTile;
    }

    public boolean isSubSet(EffectConfig effectConfig) {
        boolean zIsAsyncRelaseSurfaceTexture;
        boolean enableBmfOrLensAsyncInit;
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null) {
            enableBmfOrLensAsyncInit = manager.getEnableBmfOrLensAsyncInit();
            zIsAsyncRelaseSurfaceTexture = manager.isAsyncRelaseSurfaceTexture();
        } else {
            zIsAsyncRelaseSurfaceTexture = false;
            enableBmfOrLensAsyncInit = false;
        }
        boolean effectOpen = effectConfig.getEffectOpen(8);
        boolean effectOpen2 = getEffectOpen(8);
        if ((zIsAsyncRelaseSurfaceTexture || enableBmfOrLensAsyncInit) && this.mTexType == 0 && (effectOpen2 || effectOpen)) {
            return false;
        }
        if (enableBmfOrLensAsyncInit && this.mTexType == 0 && effectOpen == effectOpen2 && !effectOpen) {
            return true;
        }
        if (effectConfig.openSR && !this.openSR) {
            return false;
        }
        if (effectConfig.openSharpen && !this.openSharpen) {
            return false;
        }
        if (effectConfig.getEffectOpen(14) && !getEffectOpen(14)) {
            return false;
        }
        if (!effectConfig.getEffectOpen(16) || getEffectOpen(16)) {
            return effectConfig.openSharpen || effectConfig.openSR || effectConfig.getEffectOpen(14) || effectConfig.getEffectOpen(16) || !(this.openSR || this.openSharpen || getEffectOpen(14) || getEffectOpen(16));
        }
        return false;
    }

    public void reset() {
        this.mEffectOpenMap.clear();
        this.openSR = false;
        this.openSharpen = false;
    }

    public void setEGLBitDepth(int i) {
        this.mEGLBitDepth = i;
    }

    public EffectConfig setEffectOpen(int i, int i2) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "setEffectOpen effect:" + i + ",isOpen:" + i2);
        if (i == 1) {
            this.openSharpen = i2 == 1;
        }
        if (i == 5) {
            this.openSR = i2 == 1;
        }
        this.mEffectOpenMap.put(Integer.valueOf(i), Integer.valueOf(i2));
        return this;
    }

    public EffectConfig setOpenRenderDirectly(int i) {
        this.openRenderDirectly = i;
        return this;
    }

    public EffectConfig setOpenSR(boolean z) {
        this.openSR = z;
        this.mEffectOpenMap.put(5, Integer.valueOf(z ? 1 : 0));
        return this;
    }

    public EffectConfig setOpenSharpen(boolean z) {
        this.openSharpen = z;
        this.mEffectOpenMap.put(1, Integer.valueOf(z ? 1 : 0));
        return this;
    }

    public EffectConfig setOpenTile(boolean z) {
        this.openTile = z;
        return this;
    }

    public void setTexType(int i) {
        this.mTexType = i;
    }

    public int texType() {
        return this.mTexType;
    }

    public String toString() {
        return this.LOG_TAG + "[opengSR:" + this.openSR + " opengSharpen:" + this.openSharpen + " config:" + this.mEffectOpenMap.toString() + "]";
    }

    public EffectConfig() {
        this(-1);
    }
}
