package com.ss.texturerender.effect;

import android.os.Bundle;
import android.util.SparseArray;
import androidx.annotation.RequiresApi;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.base.EGLExt;

@RequiresApi(api = 26)
/* loaded from: classes3.dex */
public class HardwareBufferEglPoolFilter extends AbsEffect {
    private static final int HARDWARE_EGL_POOL_SIZE = 30;
    private SparseArray<EffectTexture> mEffectTextures;
    private long mHardwareBufferEglPoolPtr;
    private float[] mRect;

    public HardwareBufferEglPoolFilter(int i) {
        super(i, 24);
        this.mEffectTextures = new SparseArray<>();
        this.mRect = new float[]{0.0f, 0.0f, 1.0f, 1.0f};
        this.mHardwareBufferEglPoolPtr = 0L;
    }

    private boolean rectChanged(EffectTexture effectTexture) {
        Bundle rect = effectTexture.getRect();
        return (rect != null && rect.getFloat(TextureRenderKeys.KEY_IS_X) == this.mRect[0] && rect.getFloat(TextureRenderKeys.KEY_IS_Y) == this.mRect[1] && rect.getFloat("width") == this.mRect[2] && rect.getFloat("height") == this.mRect[3]) ? false : true;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int i;
        int i2;
        int i3;
        if (effectTexture != null && effectTexture.getSourceType() == 3) {
            if (this.mHardwareBufferEglPoolPtr == 0) {
                this.mHardwareBufferEglPoolPtr = EGLExt.createHardwareBufferEglPool(30);
            }
            if (effectTexture.getHardwareBuffer() != null && !effectTexture.getHardwareBuffer().isClosed()) {
                int orCreateTextureByHardwareBuffer = EGLExt.getOrCreateTextureByHardwareBuffer(this.mHardwareBufferEglPoolPtr, effectTexture.getHardwareBuffer(), effectTexture.getWidth(), effectTexture.getHeight(), 36197);
                if (orCreateTextureByHardwareBuffer <= 0) {
                    TextureRenderLog.e(this.mTexType, this.LOG_TAG, "getOrCreateTextureByHardwareBuffer fail,ret:" + orCreateTextureByHardwareBuffer);
                    VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                    if (videoSurfaceTexture != null) {
                        videoSurfaceTexture.getEventLogger().setHardwareBufferProcessError(TexGLUtils.checkGLError(this.mTexType, "HardwareBuffer process failed"));
                    }
                    return effectTexture;
                }
                int width = effectTexture.getWidth();
                int height = effectTexture.getHeight();
                int[] rect = this.mSurfaceTexture.getRect();
                if (rect == null || rect.length != 4) {
                    i = width;
                    i2 = 0;
                    i3 = 0;
                } else {
                    i2 = rect[0];
                    int i4 = rect[1];
                    i = rect[2];
                    int i5 = rect[3];
                    i3 = i4;
                    height = i5;
                }
                int width2 = effectTexture.getWidth();
                int height2 = effectTexture.getHeight();
                float[] fArr = this.mRect;
                float f = width2;
                fArr[0] = (i2 * 1.0f) / f;
                float f2 = ((height2 - height) - i3) * 1.0f;
                float f3 = height2;
                fArr[1] = f2 / f3;
                fArr[2] = (i * 1.0f) / f;
                fArr[3] = (height * 1.0f) / f3;
                EffectTexture effectTexture2 = this.mEffectTextures.get(orCreateTextureByHardwareBuffer);
                if (effectTexture2 != null && effectTexture2.getWidth() == effectTexture.getWidth() && effectTexture2.getHeight() == effectTexture.getHeight() && effectTexture2.getTexTarget() == 36197 && !rectChanged(effectTexture2)) {
                    return effectTexture2;
                }
                Bundle bundle = new Bundle();
                bundle.putFloat(TextureRenderKeys.KEY_IS_X, this.mRect[0]);
                bundle.putFloat(TextureRenderKeys.KEY_IS_Y, this.mRect[1]);
                bundle.putFloat("width", this.mRect[2]);
                bundle.putFloat("height", this.mRect[3]);
                EffectTexture effectTexture3 = new EffectTexture(null, orCreateTextureByHardwareBuffer, effectTexture.getWidth(), effectTexture.getHeight(), 36197, effectTexture.getInternalFormat(), effectTexture.getFormat(), effectTexture.getType(), bundle);
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "create effectTexture:" + effectTexture3 + " rect:" + bundle);
                this.mEffectTextures.put(orCreateTextureByHardwareBuffer, effectTexture3);
                return effectTexture3;
            }
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "getOrCreateTextureByHardwareBuffer fail, invalid HardwareBuffer");
        }
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release");
        long j = this.mHardwareBufferEglPoolPtr;
        if (j != 0) {
            EGLExt.destroyHardwareBufferEglPool(j);
        }
        this.mEffectTextures.clear();
        return super.release();
    }
}
