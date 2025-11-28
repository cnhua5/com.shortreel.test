package com.ss.texturerender.effect;

import com.bytedance.bmf_mods_lite_api.SharpenApi;
import com.bytedance.bmf_mods_lite_api.bean.OesParams;
import com.ss.texturerender.SharpenBaseWrapper;
import com.ss.texturerender.TextureRenderHelper;
import com.ss.texturerender.TextureRenderLog;

/* loaded from: classes3.dex */
public class BMFAdaptiveSharpenDirectInvokeWrapper extends SharpenBaseWrapper {
    private static final String VIDEO_SHARPEN_CLASS_NAME = "com.bytedance.bmf_mods_lite.Sharpen";
    private int bmflogCount = 0;
    private SharpenApi mSharpenObject;
    private int mTexType;

    public BMFAdaptiveSharpenDirectInvokeWrapper(int i) {
        this.mSharpenObject = null;
        this.mTexType = i;
        TextureRenderLog.i(i, this.LOG_TAG, "new BMFAdaptiveSharpenWrapper");
        try {
            Class<?> clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, VIDEO_SHARPEN_CLASS_NAME);
            if (clzUsingPluginLoader != null) {
                this.mSharpenObject = (SharpenApi) clzUsingPluginLoader.newInstance();
            }
        } catch (Exception e) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "AdaptiveSharpen get fail:" + e.toString());
            this.mSharpenObject = null;
        }
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenOesProcess(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z) {
        if (this.mSharpenObject == null) {
            return -1;
        }
        int iProcessOesTexture = this.mSharpenObject.ProcessOesTexture(i, i2, i3, fArr3, new OesParams(fArr, fArr2, z));
        int i4 = this.bmflogCount;
        if (i4 < 100 || iProcessOesTexture != 0) {
            this.bmflogCount = i4 + 1;
            return iProcessOesTexture;
        }
        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "bmfTextureProcess sharpen oes sucess");
        this.bmflogCount = 0;
        return iProcessOesTexture;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenProcess(int i, int i2, int i3) {
        SharpenApi sharpenApi = this.mSharpenObject;
        if (sharpenApi == null) {
            return -1;
        }
        int iProcessTexture = sharpenApi.ProcessTexture(i, i2, i3);
        int i4 = this.bmflogCount;
        if (i4 < 100 || iProcessTexture != 0) {
            this.bmflogCount = i4 + 1;
            return iProcessTexture;
        }
        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "bmfTextureProcess sharpen sucess");
        this.bmflogCount = 0;
        return iProcessTexture;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int GetAdaptiveSharpenOutput() {
        SharpenApi sharpenApi = this.mSharpenObject;
        if (sharpenApi == null) {
            return -1;
        }
        return sharpenApi.GetResult();
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int InitAdaptiveSharpen(int i, int i2, int i3, int i4, String str, float f, float f2, float f3, boolean z, float f4, float f5) {
        SharpenApi sharpenApi = this.mSharpenObject;
        Integer numValueOf = sharpenApi != null ? Integer.valueOf(sharpenApi.Init(i, i2, i3, i4, str, f, f2, f3, z, f4, f5)) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "bmfSharpTexture init success");
        }
        if (numValueOf == null) {
            return -1;
        }
        return numValueOf.intValue();
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public void ReleaseAdaptiveSharpen() {
        SharpenApi sharpenApi = this.mSharpenObject;
        if (sharpenApi != null) {
            sharpenApi.Free();
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "ReleaseAdaptiveSharpen");
        }
        this.mSharpenObject = null;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenProcess(int i, int i2, int i3, float f, float f2, float f3, boolean z, float f4, float f5) {
        SharpenApi sharpenApi = this.mSharpenObject;
        if (sharpenApi == null) {
            return -1;
        }
        int iProcessTexture = sharpenApi.ProcessTexture(i, i2, i3, f, f2, f3, z, f4, f5);
        int i4 = this.bmflogCount;
        if (i4 >= 100 && iProcessTexture == 0) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "bmfTextureProcess sharpen dy adjust param sucess");
            this.bmflogCount = 0;
            return iProcessTexture;
        }
        this.bmflogCount = i4 + 1;
        return iProcessTexture;
    }

    @Override // com.ss.texturerender.SharpenBaseWrapper
    public int AdaptiveSharpenOesProcess(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, float f, float f2, float f3, boolean z2, float f4, float f5) {
        if (this.mSharpenObject == null) {
            return -1;
        }
        int iProcessOesTexture = this.mSharpenObject.ProcessOesTexture(i, i2, i3, fArr3, f, f2, f3, z2, f4, f5, new OesParams(fArr, fArr2, z));
        int i4 = this.bmflogCount;
        if (i4 >= 100 && iProcessOesTexture == 0) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "bmfTextureProcess sharpen  dy adjust param oes sucess");
            this.bmflogCount = 0;
            return iProcessOesTexture;
        }
        this.bmflogCount = i4 + 1;
        return iProcessOesTexture;
    }
}
