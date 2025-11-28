package com.ss.texturerender;

import com.ss.texturerender.effect.EffectConfig;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TextureRenderEventLogger {
    private static final String EVENT_CROP_PARAMS = "tr_crop";
    private static final String EVENT_EFFECT_INIT_ERROR = "tr_eff_init_fail";
    private static final String EVENT_EFFECT_PROCESS_ERROR = "tr_eff_pro_fail";
    private static final String EVENT_EFFECT_SETTING = "tr_eff";
    private static final String EVENT_EFFECT_USING = "tr_use_eff";
    private static final String EVENT_EGL_CONTEXT_BIT_DEPTH = "tr_bit_depth";
    private static final String EVENT_EGL_SURFACE_ERROR = "tr_eglsf";
    private static final String EVENT_ERROR_CODE = "tr_erroc";
    private static final String EVENT_FIRST_FRAME_RENDERED = "tr_sdfirfra";
    private static final String EVENT_HARDWARE_BUFFER_PROCESS_ERROR = "tr_hw_buf_fail";
    private static final String EVENT_HARDWARE_BUFFER_RECT = "tr_hw_buf_rect";
    private static final String EVENT_LAYOUT_MODE = "tr_lymd";
    private static final String EVENT_MIRROR = "tr_mirror";
    private static final String EVENT_ON_FRAME_RECEIVED = "tr_on_frre";
    private static final String EVENT_RENDER_IN_CALLBACK = "tr_rendercb";
    private static final String EVENT_ROTATION = "tr_rotation";
    private static final String EVENT_SAVE_FRAME_COUNT = "tr_safra";
    private static final String EVENT_SOURCE_TYPE = "tr_sorty";
    private static final String EVENT_SR_ASYNC_INIT = "sr_async_init";
    private static final String EVENT_SR_ASYNC_INIT_WITH_SHARE_CONTEXT = "sr_scon_asyinit";
    private static final String EVENT_SR_OUTPUT_SIZE = "sr_tex_size";
    private static final String EVENT_SR_STATUS = "sr_usr_cropen";
    private static final String EVENT_SURFACE_HWC = "tr_hwc";
    private static final String EVENT_SURFACE_SIZE = "tr_sf_bf_size";
    private static final String EVENT_SURFACE_TEXTURE_DATA_SPACE = "tr_data_sp";
    private static final String EVENT_SURFACE_TEXTURE_REUSE = "tr_reuse_sft";
    private static final String EVENT_SURFACE_TEXTURE_SIZE = "tr_off_size";
    private static final String EVENT_SURFACE_VALID = "tr_sfva";
    private static final String EVENT_TEX_COORDS = "tr_tex_coords";
    private static final String EVENT_TEX_SIZE = "tr_tex_size";
    private static final String EVENT_USE_GL3 = "tr_gl3";
    private static final String EVENT_USE_GL_BLIT = "tr_blit";
    private static final String EVENT_USE_TEXEL_FETCH = "tr_texel_fet";
    private static final String EVENT_VIEW_PORT = "tr_vport";
    private final String TAG;
    private float mCropHeight;
    private float mCropWidth;
    private float mCropX;
    private float mCropY;
    private int mEGLContextBitDepth;
    private int mEGLSurfaceError;
    private EffectConfig mEffectConfigSetting;
    private EffectConfig mEffectConfigUsing;
    private int mErrorCode;
    private int mFirstFrameRendered;
    private int mHardwareBufferProcessError;
    private int[] mHardwareBufferRect;
    private int mLayoutMode;
    private int mMirror;
    private int mOnFrameReceived;
    private int mRenderInCallback;
    private int mRotation;
    private int mSRAsyncInit;
    private int mSRAsyncInitWithSharedContext;
    private int mSROutputTexHeight;
    private int mSROutputTexWidth;
    private int mSRStatus;
    private int mSourceType;
    private int mSurfaceHWC;
    private int mSurfaceHeight;
    private int mSurfaceTextureDataSpace;
    private int mSurfaceTextureHeight;
    private int mSurfaceTextureReuse;
    private int mSurfaceTextureWidth;
    private int mSurfaceValid;
    private int mSurfaceWidth;
    private FloatBuffer mTexCoords;
    private int mTexHeight;
    private int mTexWidth;
    private int mUseGL3;
    private int mUseGLBlit;
    private int mUseTexelFetch;
    private int mViewPortHeight;
    private int mViewPortWidth;
    private int mViewPortX;
    private int mViewPortY;
    private int mSaveFrameCount = 0;
    private Map<Integer, List<Integer>> mEffectInitError = new HashMap();
    private Map<Integer, List<Integer>> mEffectProcessError = new HashMap();

    public TextureRenderEventLogger(String str) {
        this.TAG = str;
        resetAllEvents();
    }

    public Map<String, Object> getAllEvents(int i) throws JSONException {
        try {
            HashMap map = new HashMap();
            map.put(EVENT_ERROR_CODE, Integer.valueOf(this.mErrorCode));
            map.put(EVENT_SOURCE_TYPE, Integer.valueOf(this.mSourceType));
            map.put(EVENT_ON_FRAME_RECEIVED, Integer.valueOf(this.mOnFrameReceived));
            map.put(EVENT_RENDER_IN_CALLBACK, Integer.valueOf(this.mRenderInCallback));
            map.put(EVENT_FIRST_FRAME_RENDERED, Integer.valueOf(this.mFirstFrameRendered));
            map.put(EVENT_SAVE_FRAME_COUNT, Integer.valueOf(this.mSaveFrameCount));
            map.put(EVENT_SURFACE_VALID, Integer.valueOf(this.mSurfaceValid));
            map.put(EVENT_SURFACE_HWC, Integer.valueOf(this.mSurfaceHWC));
            map.put(EVENT_SURFACE_SIZE, new int[]{this.mSurfaceWidth, this.mSurfaceHeight});
            map.put(EVENT_SURFACE_TEXTURE_REUSE, Integer.valueOf(this.mSurfaceTextureReuse));
            map.put(EVENT_SURFACE_TEXTURE_SIZE, new int[]{this.mSurfaceTextureWidth, this.mSurfaceTextureHeight});
            map.put(EVENT_SURFACE_TEXTURE_DATA_SPACE, Integer.valueOf(this.mSurfaceTextureDataSpace));
            map.put(EVENT_EGL_SURFACE_ERROR, Integer.valueOf(this.mEGLSurfaceError));
            map.put(EVENT_EGL_CONTEXT_BIT_DEPTH, Integer.valueOf(this.mEGLContextBitDepth));
            map.put(EVENT_USE_GL3, Integer.valueOf(this.mUseGL3));
            map.put(EVENT_VIEW_PORT, new int[]{this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight});
            FloatBuffer floatBuffer = this.mTexCoords;
            if (floatBuffer != null) {
                floatBuffer.position(0);
                float[] fArr = new float[this.mTexCoords.capacity()];
                this.mTexCoords.get(fArr);
                map.put(EVENT_TEX_COORDS, fArr);
            } else {
                map.put(EVENT_TEX_COORDS, new float[0]);
            }
            map.put(EVENT_USE_TEXEL_FETCH, Integer.valueOf(this.mUseTexelFetch));
            map.put(EVENT_USE_GL_BLIT, Integer.valueOf(this.mUseGLBlit));
            map.put(EVENT_TEX_SIZE, new int[]{this.mTexWidth, this.mTexHeight});
            map.put(EVENT_LAYOUT_MODE, Integer.valueOf(this.mLayoutMode));
            map.put(EVENT_ROTATION, Integer.valueOf(this.mRotation));
            map.put(EVENT_MIRROR, Integer.valueOf(this.mMirror));
            map.put(EVENT_CROP_PARAMS, new float[]{this.mCropX, this.mCropY, this.mCropWidth, this.mCropHeight});
            JSONArray jSONArray = new JSONArray();
            EffectConfig effectConfig = this.mEffectConfigSetting;
            if (effectConfig != null) {
                for (Map.Entry<Integer, Integer> entry : effectConfig.getEffectConfigMap().entrySet()) {
                    if (entry.getKey().intValue() != 11) {
                        jSONArray.put(entry.getKey());
                    }
                }
            }
            map.put(EVENT_EFFECT_SETTING, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            EffectConfig effectConfig2 = this.mEffectConfigUsing;
            if (effectConfig2 != null) {
                for (Map.Entry<Integer, Integer> entry2 : effectConfig2.getEffectConfigMap().entrySet()) {
                    if (entry2.getKey().intValue() != 11 && entry2.getValue().intValue() == 1) {
                        jSONArray2.put(entry2.getKey());
                    }
                }
            }
            map.put(EVENT_EFFECT_USING, jSONArray2);
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<Integer, List<Integer>> entry3 : this.mEffectInitError.entrySet()) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator<Integer> it = entry3.getValue().iterator();
                while (it.hasNext()) {
                    jSONArray3.put(it.next());
                }
                jSONObject.put(String.valueOf(entry3.getKey()), jSONArray3);
            }
            map.put(EVENT_EFFECT_INIT_ERROR, jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<Integer, List<Integer>> entry4 : this.mEffectProcessError.entrySet()) {
                JSONArray jSONArray4 = new JSONArray();
                Iterator<Integer> it2 = entry4.getValue().iterator();
                while (it2.hasNext()) {
                    jSONArray4.put(it2.next());
                }
                jSONObject.put(String.valueOf(entry4.getKey()), jSONArray4);
            }
            map.put(EVENT_EFFECT_PROCESS_ERROR, jSONObject2);
            map.put(EVENT_HARDWARE_BUFFER_PROCESS_ERROR, Integer.valueOf(this.mHardwareBufferProcessError));
            int[] iArr = this.mHardwareBufferRect;
            if (iArr == null || iArr.length <= 1) {
                map.put(EVENT_HARDWARE_BUFFER_RECT, new int[0]);
            } else {
                map.put(EVENT_HARDWARE_BUFFER_RECT, iArr);
            }
            map.put(EVENT_SR_ASYNC_INIT, Integer.valueOf(this.mSRAsyncInit));
            map.put(EVENT_SR_ASYNC_INIT_WITH_SHARE_CONTEXT, Integer.valueOf(this.mSRAsyncInitWithSharedContext));
            map.put(EVENT_SR_OUTPUT_SIZE, new int[]{this.mSROutputTexWidth, this.mSROutputTexHeight});
            map.put(EVENT_SR_STATUS, Integer.valueOf(this.mSRStatus));
            return map;
        } catch (Exception e) {
            TextureRenderLog.e(i, this.TAG, "getAllEvents exp = " + e);
            return null;
        }
    }

    public void resetAllEvents() {
        this.mErrorCode = 0;
        this.mSourceType = 0;
        this.mOnFrameReceived = 0;
        this.mRenderInCallback = 0;
        this.mFirstFrameRendered = 0;
        this.mSaveFrameCount = 0;
        this.mSurfaceValid = 0;
        this.mSurfaceHWC = 0;
        this.mSurfaceHeight = 0;
        this.mSurfaceWidth = 0;
        this.mSurfaceTextureReuse = 0;
        this.mSurfaceTextureHeight = 0;
        this.mSurfaceTextureWidth = 0;
        this.mSurfaceTextureDataSpace = 0;
        this.mEGLSurfaceError = 0;
        this.mEGLContextBitDepth = 0;
        this.mUseGL3 = 0;
        this.mViewPortHeight = 0;
        this.mViewPortWidth = 0;
        this.mViewPortY = 0;
        this.mViewPortX = 0;
        this.mTexCoords = null;
        this.mUseTexelFetch = 0;
        this.mUseGLBlit = 0;
        this.mTexHeight = 0;
        this.mTexWidth = 0;
        this.mLayoutMode = 0;
        this.mRotation = 0;
        this.mMirror = 0;
        this.mCropY = 0.0f;
        this.mCropX = 0.0f;
        this.mCropHeight = 1.0f;
        this.mCropWidth = 1.0f;
        this.mEffectConfigSetting = null;
        this.mEffectConfigUsing = null;
        this.mEffectInitError.clear();
        this.mEffectProcessError.clear();
        this.mHardwareBufferProcessError = 0;
        this.mHardwareBufferRect = null;
        this.mSRAsyncInit = 0;
        this.mSRAsyncInitWithSharedContext = 0;
        this.mSROutputTexHeight = 0;
        this.mSROutputTexWidth = 0;
        this.mSRStatus = 0;
    }

    public void setCropParams(float f, float f2, float f3, float f4) {
        this.mCropX = f;
        this.mCropY = f2;
        this.mCropWidth = f3;
        this.mCropHeight = f4;
    }

    public void setEGLContextBitDepth(int i) {
        this.mEGLContextBitDepth = i;
    }

    public void setEGLSurfaceError(int i) {
        this.mEGLSurfaceError = i;
    }

    public void setEffectConfigSetting(EffectConfig effectConfig) {
        this.mEffectConfigSetting = effectConfig;
    }

    public void setEffectConfigUsing(EffectConfig effectConfig) {
        this.mEffectConfigUsing = effectConfig;
    }

    public void setEffectInitError(int i, int i2) {
        if (i <= 0 || i >= 29) {
            return;
        }
        List<Integer> arrayList = this.mEffectInitError.get(Integer.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (!arrayList.contains(Integer.valueOf(i2))) {
            arrayList.add(Integer.valueOf(i2));
        }
        this.mEffectInitError.put(Integer.valueOf(i), arrayList);
    }

    public void setEffectProcessError(int i, int i2) {
        if (i <= 0 || i >= 29) {
            return;
        }
        List<Integer> arrayList = this.mEffectProcessError.get(Integer.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (!arrayList.contains(Integer.valueOf(i2))) {
            arrayList.add(Integer.valueOf(i2));
        }
        this.mEffectProcessError.put(Integer.valueOf(i), arrayList);
    }

    public void setErrorCode(int i) {
        this.mErrorCode = i;
    }

    public void setFirstFrameRendered(int i) {
        this.mFirstFrameRendered = i;
    }

    public void setHardwareBufferProcessError(int i) {
        this.mHardwareBufferProcessError = i;
    }

    public void setHardwareBufferRect(int[] iArr) {
        this.mHardwareBufferRect = iArr;
    }

    public void setLayoutMode(int i) {
        this.mLayoutMode = 0;
    }

    public void setMirror(int i) {
        this.mMirror = i;
    }

    public void setOnFrameReceived(int i) {
        this.mOnFrameReceived = i;
    }

    public void setRenderInCallback(int i) {
        this.mRenderInCallback = i;
    }

    public void setRotation(int i) {
        this.mRotation = i;
    }

    public void setSRAsyncInit(int i) {
        this.mSRAsyncInit = i;
    }

    public void setSRAsyncInitWithSharedContext(int i) {
        this.mSRAsyncInitWithSharedContext = i;
    }

    public void setSROutputTexSize(int i, int i2) {
        this.mSROutputTexWidth = i;
        this.mSROutputTexHeight = i2;
    }

    public void setSRStatus(int i) {
        this.mSRStatus = i;
    }

    public void setSaveFrameCount(int i) {
        this.mSaveFrameCount = i;
    }

    public void setSourceType(int i) {
        this.mSourceType = i;
    }

    public void setSurfaceHWC(int i) {
        this.mSurfaceHWC = i;
    }

    public void setSurfaceSize(int i, int i2) {
        this.mSurfaceWidth = i;
        this.mSurfaceHeight = i2;
    }

    public void setSurfaceTextureDataSpace(int i) {
        this.mSurfaceTextureDataSpace = i;
    }

    public void setSurfaceTextureReuse(int i) {
        this.mSurfaceTextureReuse = i;
    }

    public void setSurfaceTextureSize(int i, int i2) {
        this.mSurfaceTextureWidth = i;
        this.mSurfaceTextureHeight = i2;
    }

    public void setSurfaceValid(int i) {
        this.mSurfaceValid = i;
    }

    public void setTexCoords(FloatBuffer floatBuffer) {
        this.mTexCoords = floatBuffer;
    }

    public void setTexSize(int i, int i2) {
        this.mTexWidth = i;
        this.mTexHeight = i2;
    }

    public void setUseGL3(int i) {
        this.mUseGL3 = i;
    }

    public void setUseGLBlit(int i) {
        this.mUseGLBlit = i;
    }

    public void setUseTexelFetch(int i) {
        if (i == 1) {
            this.mUseTexelFetch++;
        }
    }

    public void setViewPort(int i, int i2, int i3, int i4) {
        this.mViewPortX = i;
        this.mViewPortY = i2;
        this.mViewPortWidth = i3;
        this.mViewPortHeight = i4;
    }
}
