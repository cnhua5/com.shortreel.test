package com.ss.texturerender;

import android.content.Context;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.os.Bundle;
import android.view.Surface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.modeldownload.ModelDownloadInfo;
import com.ss.texturerender.modeldownload.ModelDownloadTaskEnum;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes3.dex */
public class TextureRenderManager {
    public static final int TEX_EXT = 2;
    public static final int TEX_LIVE = 1;
    public static final int TEX_OVERLAY = 4;
    public static final int TEX_PICOVR = 8;
    public static final int TEX_VOD = 0;
    private static TextureRenderManager mManager;
    private Context mContext;
    private boolean mAsyncRelaseSurfaceTexture = false;
    private boolean mEnableSetTRThreadPriority = false;
    private int mTRThreadPriority = 0;
    private int mUpdateSurfaceWaitTimeOut = 100;
    private boolean mEnableBmfOrLensAsyncInit = false;
    private final String TAG = TextureRenderLog.getLogTag(this);
    private List<TextureRenderer> mRenderers = new ArrayList();
    private ReentrantLock mListLock = new ReentrantLock();
    private ReadWriteLock mRwLock = new ReentrantReadWriteLock();
    private Map<ModelDownloadTaskEnum, ModelDownloadInfo> mModelDownloadTaskMap = new HashMap();
    private String mTextureError = null;

    private TextureRenderManager() {
    }

    private VideoSurface genRenderSurface(EffectConfig effectConfig, int i) {
        return genRenderSurface(effectConfig, i, null, null, false);
    }

    public static synchronized TextureRenderManager getManager() {
        try {
            if (mManager == null) {
                mManager = new TextureRenderManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mManager;
    }

    private TextureRenderer getRenderer(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig) {
        TextureRenderer textureRenderer;
        TextureRenderer next;
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (true) {
            textureRenderer = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.texType() == i) {
                if (next.getState() >= 1) {
                    break;
                }
                TextureRenderLog.i(next.texType(), this.TAG, "remove render =" + next + " state = " + next.getState());
                next.release();
                it.remove();
            }
        }
        if (next == null) {
            TextureRenderer textureRendererCreateRender = RenderFactory.createRender(effectConfig, i, eGLContext, eGLConfig, false);
            if (textureRendererCreateRender.getState() != -1) {
                this.mRenderers.add(textureRendererCreateRender);
                TextureRenderLog.i(textureRendererCreateRender.texType(), this.TAG, "add render = " + textureRendererCreateRender + ", effectconfig= " + effectConfig + ", texType =" + i + ",size = " + this.mRenderers.size());
                textureRenderer = textureRendererCreateRender;
            } else {
                this.mTextureError = textureRendererCreateRender.getErrorReason();
                textureRendererCreateRender.release();
            }
        } else {
            textureRenderer = next;
        }
        this.mListLock.unlock();
        return textureRenderer;
    }

    private void releaseRenderers() {
        if (this.mRenderers.size() == 0) {
            return;
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        while (it.hasNext()) {
            TextureRenderer next = it.next();
            int iTexType = next.texType();
            TextureRenderLog.i(iTexType, this.TAG, "render = " + next + ", call release");
            next.release();
            it.remove();
            TextureRenderLog.i(iTexType, this.TAG, "release : remove render =" + next + "size = " + this.mRenderers.size());
        }
        this.mListLock.unlock();
    }

    public synchronized void asyncInitSR(int i, int i2, String str, String str2, String str3) {
        if (isSRRenderAvaiable(i)) {
            return;
        }
        VideoSurface videoSurfaceGenAvaiableSurface = genAvaiableSurface(true, i);
        if (videoSurfaceGenAvaiableSurface != null) {
            videoSurfaceGenAvaiableSurface.setSuperResolutionInitConfig(i2, str, str2, str3);
            videoSurfaceGenAvaiableSurface.release();
        }
    }

    public boolean clearSurface(Surface surface, boolean z) {
        return clearSurface(surface, z, null, null);
    }

    public synchronized VideoSurface genAvaiableSurface(EffectConfig effectConfig, int i) {
        return genAvaiableSurface(effectConfig, i, (EGLContext) null, (EGLConfig) null);
    }

    public Context getContext() {
        return this.mContext;
    }

    public boolean getEnableBmfOrLensAsyncInit() {
        return this.mEnableBmfOrLensAsyncInit;
    }

    public boolean getEnableSetTRThreadPriority() {
        return this.mEnableSetTRThreadPriority;
    }

    public ModelDownloadInfo getModelDownloadInfo(ModelDownloadTaskEnum modelDownloadTaskEnum) {
        this.mRwLock.readLock().lock();
        ModelDownloadInfo modelDownloadInfo = null;
        try {
            Map<ModelDownloadTaskEnum, ModelDownloadInfo> map = this.mModelDownloadTaskMap;
            if (map != null && map.containsKey(modelDownloadTaskEnum)) {
                modelDownloadInfo = this.mModelDownloadTaskMap.get(modelDownloadTaskEnum);
            }
        } finally {
            try {
                return modelDownloadInfo;
            } finally {
            }
        }
        return modelDownloadInfo;
    }

    public String getTextureError() {
        return this.mTextureError;
    }

    public int getTrThreadPriority() {
        return this.mTRThreadPriority;
    }

    public int getUpdateSurfaceWaitTimeOut() {
        return this.mUpdateSurfaceWaitTimeOut;
    }

    public boolean isAsyncRelaseSurfaceTexture() {
        return this.mAsyncRelaseSurfaceTexture;
    }

    public synchronized boolean isEffectAvailable(EffectConfig effectConfig, int i) {
        try {
            boolean z = false;
            if (this.mRenderers.size() == 0) {
                return false;
            }
            this.mListLock.lock();
            Iterator<TextureRenderer> it = this.mRenderers.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TextureRenderer next = it.next();
                if (next.getEffectConfig().isSubSet(effectConfig) && next.texType() == i && (next.texType() & 4) == 0) {
                    z = true;
                    break;
                }
            }
            this.mListLock.unlock();
            return z;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean isSRRenderAvaiable(int i) {
        try {
            boolean z = false;
            if (this.mRenderers.size() == 0) {
                return false;
            }
            this.mListLock.lock();
            Iterator<TextureRenderer> it = this.mRenderers.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TextureRenderer next = it.next();
                if (next.getEffectConfig().isOpenSR() && next.texType() == i && (next.texType() & 4) == 0) {
                    z = true;
                    break;
                }
            }
            this.mListLock.unlock();
            return z;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void release() {
        releaseRenderers();
        mManager = null;
    }

    public void releaseAllEffectNodes() {
        if (this.mRenderers.size() == 0) {
            return;
        }
        this.mListLock.lock();
        Iterator<TextureRenderer> it = this.mRenderers.iterator();
        Bundle bundle = new Bundle();
        bundle.putInt("action", 32);
        bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 29);
        TextureRenderer next = null;
        while (it.hasNext()) {
            next = it.next();
            TextureRenderLog.i(next.texType(), this.TAG, "render = " + next + ", call release nodes");
            next.sendMessage(36, bundle);
        }
        TextureRenderLog.i(-1, this.TAG, "releaseAllEffectNodes end," + next + "size = " + this.mRenderers.size());
        this.mListLock.unlock();
    }

    public void setAsyncRelaseSurfaceTexture(boolean z) {
        this.mAsyncRelaseSurfaceTexture = z;
    }

    public void setContext(Context context) {
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
    }

    public void setEnableBmfOrLensAsyncInit(boolean z) {
        this.mEnableBmfOrLensAsyncInit = z;
    }

    public void setEnableSetTRThreadPriority(boolean z) {
        this.mEnableSetTRThreadPriority = z;
    }

    public void setModelDownloadInfo(ModelDownloadTaskEnum modelDownloadTaskEnum, int i, float f, int i2) {
        this.mRwLock.writeLock().lock();
        try {
            if (this.mModelDownloadTaskMap != null) {
                this.mModelDownloadTaskMap.put(modelDownloadTaskEnum, new ModelDownloadInfo(i, f, i2));
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public void setTrThreadPriority(int i) {
        this.mTRThreadPriority = i;
    }

    public void setUpdateSurfaceWaitTimeOut(int i) {
        this.mUpdateSurfaceWaitTimeOut = i;
    }

    public void setVRDeviceType(int i) {
        DeviceManager.setDeviceType(i);
    }

    private VideoSurface genRenderSurface(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig) {
        return genRenderSurface(effectConfig, i, null, null, false);
    }

    public boolean clearSurface(Surface surface, boolean z, EGLContext eGLContext, EGLConfig eGLConfig) {
        if (surface == null) {
            TextureRenderLog.e(-1, this.TAG, "invalid parameter");
            return false;
        }
        TextureRenderer renderer = getRenderer(new EffectConfig(2), 2, eGLContext, eGLConfig);
        if (renderer != null) {
            return renderer.clearSurface(surface, z);
        }
        TextureRenderLog.e(-1, this.TAG, "couldn't get a renderer return");
        return false;
    }

    public synchronized VideoSurface genAvaiableSurface(EffectConfig effectConfig, int i, boolean z) {
        return genAvaiableSurface(effectConfig, i, null, null, z);
    }

    private VideoSurface genRenderSurface(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig, boolean z) {
        TextureRenderer textureRendererCreateRender = RenderFactory.createRender(effectConfig, i, eGLContext, eGLConfig, z);
        TextureRenderLog.i(textureRendererCreateRender.texType(), this.TAG, "new TextureRenderer use:" + textureRendererCreateRender);
        if (textureRendererCreateRender.getState() != -1) {
            VideoSurface videoSurfaceGenOffscreenSurface = textureRendererCreateRender.genOffscreenSurface();
            if (videoSurfaceGenOffscreenSurface == null) {
                this.mTextureError = textureRendererCreateRender.getErrorReason();
                textureRendererCreateRender.release();
                return null;
            }
            this.mListLock.lock();
            this.mRenderers.add(textureRendererCreateRender);
            TextureRenderLog.i(textureRendererCreateRender.texType(), this.TAG, "add render = " + textureRendererCreateRender + ", effectconfig= " + effectConfig + ", texType =" + i + ",size = " + this.mRenderers.size());
            this.mListLock.unlock();
            return videoSurfaceGenOffscreenSurface;
        }
        this.mTextureError = textureRendererCreateRender.getErrorReason();
        textureRendererCreateRender.release();
        return null;
    }

    public synchronized VideoSurface genAvaiableSurface(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig) {
        return genAvaiableSurface(effectConfig, i, null, null, false);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:127:0x0138
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public synchronized com.ss.texturerender.VideoSurface genAvaiableSurface(com.ss.texturerender.effect.EffectConfig r11, int r12, android.opengl.EGLContext r13, android.opengl.EGLConfig r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.TextureRenderManager.genAvaiableSurface(com.ss.texturerender.effect.EffectConfig, int, android.opengl.EGLContext, android.opengl.EGLConfig, boolean):com.ss.texturerender.VideoSurface");
    }

    public synchronized void asyncInitSR(int i, int i2, String str, String str2, String str3, int i3, int i4) {
        asyncInitSR(i, i2, str, str2, str3, i3, i4, null);
    }

    public synchronized void asyncInitSR(int i, int i2, String str, String str2, String str3, int i3, int i4, String str4) {
        if (isSRRenderAvaiable(i)) {
            return;
        }
        VideoSurface videoSurfaceGenAvaiableSurface = genAvaiableSurface(true, i);
        if (videoSurfaceGenAvaiableSurface != null) {
            videoSurfaceGenAvaiableSurface.setSuperResolutionInitConfig(i2, str, str2, str3, i3, i4, str4);
            videoSurfaceGenAvaiableSurface.release();
        }
    }

    public synchronized VideoSurface genAvaiableSurface(boolean z, int i) {
        EffectConfig effectConfig;
        effectConfig = new EffectConfig(i);
        effectConfig.setOpenSR(z);
        return genAvaiableSurface(effectConfig, i);
    }

    public synchronized VideoSurface genAvaiableSurface(boolean z, int i, EGLContext eGLContext, EGLConfig eGLConfig) {
        EffectConfig effectConfig;
        effectConfig = new EffectConfig(i);
        effectConfig.setOpenSR(z);
        return genAvaiableSurface(effectConfig, i, eGLContext, eGLConfig);
    }
}
