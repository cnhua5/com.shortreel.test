package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;

/* loaded from: classes3.dex */
public class GLSelectiveGaussianBlurFilterOptMerge extends GLDefaultFilter {
    private float mEdgeSize;
    private int mEdgeSizeLoc;
    private int mGaussBlurTexLoc;
    private EffectTexture mGaussianBlurTex;
    public int mHeightFit;
    private int mHeightFitLoc;
    private int mHeightFitLocV;
    protected float[] mLayoutCoord;
    private int mLayoutCoordLoc;
    private int mMiddleLoc;
    private float mOffsetPixelInGauBlurTex;
    private int mOffsetPixelLoc;
    protected int mSurfaceHeight;
    protected int mSurfaceWidth;
    private final String selectiveGaussianBlurMergeShader;
    private final String selectiveGaussianBlurVertexMergeShader;

    public GLSelectiveGaussianBlurFilterOptMerge(int i) {
        super(i, 15);
        this.selectiveGaussianBlurVertexMergeShader = "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec2 mapTex1Coord;\nvarying vec4 mapTex2Coord;\nuniform vec4 layoutCoord;//x,y,w,h\nuniform int heightFitV;//SurfaceRatio > TexRatio\nuniform float middle;\nuniform float offsetPixel; \nvarying float middleF;\nvarying vec4 boxlbrt;\n\nvoid main() {\n\tgl_Position =  aPosition;\n\tvTextureCoord = aTextureCoord.xy;\n\tmapTex1Coord = vec2((vTextureCoord.x - layoutCoord.x) / layoutCoord.z, (vTextureCoord.y - layoutCoord.y) / layoutCoord.w);\n\tvec4 gauTexCoord = vec4(aTextureCoord.xy,aTextureCoord.xy);\n\tif (heightFitV == 1) {\n\t\tgauTexCoord.y = vTextureCoord.y / layoutCoord.y * middle - offsetPixel;\n\t\tgauTexCoord.w = (vTextureCoord.y - layoutCoord.y - layoutCoord.w) / (1.0 - layoutCoord.y - layoutCoord.w) * (1.0 - middle) + middle + offsetPixel;\n\t}\n\tboxlbrt = vec4(layoutCoord.x, layoutCoord.y,layoutCoord.x + layoutCoord.z, layoutCoord.y + layoutCoord.w);\n\tmapTex2Coord = gauTexCoord;\n}";
        this.selectiveGaussianBlurMergeShader = "precision mediump float;     \nvarying vec2 vTextureCoord;     \nuniform sampler2D sTexture;     \nuniform sampler2D sTextureGauBlur;    \nuniform float edgeSize; //gaublur gradient length     \nuniform int heightFit;     \nvarying vec2 mapTex1Coord;\nvarying vec4 mapTex2Coord;\nvarying vec4 boxlbrt;\nfloat gaussPersent(float v, float middleValude, float edge) { \n    return smoothstep(0.0, edge, abs(v - middleValude)); \n} \n// return 1 if v inside the box, return 0 otherwise     \nfloat insideBox(vec2 v, vec2 bottomLeft, vec2 topRight) {     \n    vec2 s = step(bottomLeft, v) - (vec2(1.0,1.0) - step(v, topRight)); \n    return s.x * s.y;           \n}    \nvoid main() {  \n \tif (heightFit == 1)\n    {   \n        if (insideBox(vTextureCoord, vec2(boxlbrt.xy), vec2(boxlbrt.zw)) > 0.5) {   \n            gl_FragColor = texture2D(sTexture, mapTex1Coord); \n            return;\n        } else {   \n             if (mapTex1Coord.y < 0.0) {   \n                vec4 gauColor = texture2D(sTextureGauBlur, vec2(mapTex2Coord.x, mapTex2Coord.y)); \n                vec4 originalColor = texture2D(sTexture, mapTex1Coord); \n                float gauPersent = gaussPersent(mapTex1Coord.y,0.0,edgeSize); \n                gl_FragColor = gauPersent * gauColor + (1.0 - gauPersent) * originalColor; \n                return;   \n            } else if (mapTex1Coord.y >= 1.0) {   \n                vec4 gauColor = texture2D(sTextureGauBlur, vec2(mapTex2Coord.z, mapTex2Coord.w));  \n                vec4 originalColor = texture2D(sTexture, mapTex1Coord); \n                float gauPersent = gaussPersent(mapTex1Coord.y,1.0,edgeSize); \n                gl_FragColor = gauPersent * gauColor + (1.0 - gauPersent) * originalColor; \n                return;   \n            }              \n        }   \n    } else {\n    \t gl_FragColor = texture2D(sTexture, vTextureCoord);             \n    }        \n}\n";
        this.mEdgeSize = 20.0f;
        this.mLayoutCoord = null;
        this.mGaussianBlurTex = null;
        this.mHeightFit = 0;
        this.mLayoutCoordLoc = -1;
        this.mEdgeSizeLoc = -1;
        this.mHeightFitLoc = -1;
        this.mGaussBlurTexLoc = -1;
        this.mOffsetPixelInGauBlurTex = 1.0f;
        this.mOffsetPixelLoc = -1;
        this.mSurfaceHeight = -1;
        this.mSurfaceWidth = -1;
        this.mHeightFitLocV = -1;
        this.mMiddleLoc = -1;
        this.mOrder = 6;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLGaussianBlurFilterMerge");
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        return i != 11000 ? i != 11001 ? super.getStringOption(i) : "precision mediump float;     \nvarying vec2 vTextureCoord;     \nuniform sampler2D sTexture;     \nuniform sampler2D sTextureGauBlur;    \nuniform float edgeSize; //gaublur gradient length     \nuniform int heightFit;     \nvarying vec2 mapTex1Coord;\nvarying vec4 mapTex2Coord;\nvarying vec4 boxlbrt;\nfloat gaussPersent(float v, float middleValude, float edge) { \n    return smoothstep(0.0, edge, abs(v - middleValude)); \n} \n// return 1 if v inside the box, return 0 otherwise     \nfloat insideBox(vec2 v, vec2 bottomLeft, vec2 topRight) {     \n    vec2 s = step(bottomLeft, v) - (vec2(1.0,1.0) - step(v, topRight)); \n    return s.x * s.y;           \n}    \nvoid main() {  \n \tif (heightFit == 1)\n    {   \n        if (insideBox(vTextureCoord, vec2(boxlbrt.xy), vec2(boxlbrt.zw)) > 0.5) {   \n            gl_FragColor = texture2D(sTexture, mapTex1Coord); \n            return;\n        } else {   \n             if (mapTex1Coord.y < 0.0) {   \n                vec4 gauColor = texture2D(sTextureGauBlur, vec2(mapTex2Coord.x, mapTex2Coord.y)); \n                vec4 originalColor = texture2D(sTexture, mapTex1Coord); \n                float gauPersent = gaussPersent(mapTex1Coord.y,0.0,edgeSize); \n                gl_FragColor = gauPersent * gauColor + (1.0 - gauPersent) * originalColor; \n                return;   \n            } else if (mapTex1Coord.y >= 1.0) {   \n                vec4 gauColor = texture2D(sTextureGauBlur, vec2(mapTex2Coord.z, mapTex2Coord.w));  \n                vec4 originalColor = texture2D(sTexture, mapTex1Coord); \n                float gauPersent = gaussPersent(mapTex1Coord.y,1.0,edgeSize); \n                gl_FragColor = gauPersent * gauColor + (1.0 - gauPersent) * originalColor; \n                return;   \n            }              \n        }   \n    } else {\n    \t gl_FragColor = texture2D(sTexture, vTextureCoord);             \n    }        \n}\n" : "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec2 mapTex1Coord;\nvarying vec4 mapTex2Coord;\nuniform vec4 layoutCoord;//x,y,w,h\nuniform int heightFitV;//SurfaceRatio > TexRatio\nuniform float middle;\nuniform float offsetPixel; \nvarying float middleF;\nvarying vec4 boxlbrt;\n\nvoid main() {\n\tgl_Position =  aPosition;\n\tvTextureCoord = aTextureCoord.xy;\n\tmapTex1Coord = vec2((vTextureCoord.x - layoutCoord.x) / layoutCoord.z, (vTextureCoord.y - layoutCoord.y) / layoutCoord.w);\n\tvec4 gauTexCoord = vec4(aTextureCoord.xy,aTextureCoord.xy);\n\tif (heightFitV == 1) {\n\t\tgauTexCoord.y = vTextureCoord.y / layoutCoord.y * middle - offsetPixel;\n\t\tgauTexCoord.w = (vTextureCoord.y - layoutCoord.y - layoutCoord.w) / (1.0 - layoutCoord.y - layoutCoord.w) * (1.0 - middle) + middle + offsetPixel;\n\t}\n\tboxlbrt = vec4(layoutCoord.x, layoutCoord.y,layoutCoord.x + layoutCoord.z, layoutCoord.y + layoutCoord.w);\n\tmapTex2Coord = gauTexCoord;\n}";
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        this.mInTextureTarget = 3553;
        this.mEdgeSize = bundle.getFloat(TextureRenderKeys.KEY_IS_EDGE_SIZE, 0.01f);
        this.mOffsetPixelInGauBlurTex = bundle.getFloat(TextureRenderKeys.KEY_IS_DYGAU_OFFSET_PIX, 1.0f);
        if (this.mLayoutCoord == null) {
            this.mLayoutCoord = new float[4];
        }
        int iInit = super.init(bundle);
        if (iInit == 0) {
            this.mLayoutCoordLoc = GLES20.glGetUniformLocation(this.mProgram, "layoutCoord");
            this.mEdgeSizeLoc = GLES20.glGetUniformLocation(this.mProgram, "edgeSize");
            this.mHeightFitLoc = GLES20.glGetUniformLocation(this.mProgram, "heightFit");
            this.mGaussBlurTexLoc = GLES20.glGetUniformLocation(this.mProgram, "sTextureGauBlur");
            this.mOffsetPixelLoc = GLES20.glGetUniformLocation(this.mProgram, "offsetPixel");
            this.mHeightFitLocV = GLES20.glGetUniformLocation(this.mProgram, "heightFitV");
            this.mMiddleLoc = GLES20.glGetUniformLocation(this.mProgram, "middle");
        }
        GLES20.glUseProgram(this.mProgram);
        return iInit;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameAfter() {
        GLES20.glBindTexture(this.mInTextureTarget, 0);
        return super.onDrawFrameAfter();
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        int i = this.mHeightFitLoc;
        if (i >= 0) {
            GLES20.glUniform1i(i, this.mHeightFit);
        }
        if (this.mGaussBlurTexLoc >= 0) {
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(this.mInTextureTarget, this.mGaussianBlurTex.getTexID());
            GLES20.glUniform1i(this.mGaussBlurTexLoc, 1);
        }
        int i2 = this.mLayoutCoordLoc;
        if (i2 >= 0) {
            float[] fArr = this.mLayoutCoord;
            GLES20.glUniform4f(i2, fArr[0], fArr[1], fArr[2], fArr[3]);
        }
        int i3 = this.mEdgeSizeLoc;
        if (i3 >= 0) {
            GLES20.glUniform1f(i3, this.mEdgeSize / this.mSurfaceHeight);
        }
        if (this.mOffsetPixelLoc >= 0) {
            EffectTexture effectTexture = this.mGaussianBlurTex;
            GLES20.glUniform1f(this.mOffsetPixelLoc, (effectTexture == null || this.mHeightFit != 1 || effectTexture.getHeight() == 0) ? 0.0f : (1.0f / this.mGaussianBlurTex.getHeight()) * this.mOffsetPixelInGauBlurTex);
        }
        GLES20.glUniform1i(this.mHeightFitLocV, this.mHeightFit);
        float[] fArr2 = this.mLayoutCoord;
        float f = fArr2[3];
        GLES20.glUniform1f(this.mMiddleLoc, 1.0f - f > 0.0f ? fArr2[1] / (1.0f - f) : 0.0f);
        return super.onDrawFrameBefore();
    }

    public void setGaussianBlurTexture(EffectTexture effectTexture) {
        this.mGaussianBlurTex = effectTexture;
    }

    public void setLayoutCoord(float[] fArr) {
        this.mLayoutCoord = fArr;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int updateRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int i = this.mSurfaceWidth;
        this.mViewPortWidth = i;
        int i2 = this.mSurfaceHeight;
        this.mViewPortHeight = i2;
        this.mViewPortY = 0;
        this.mViewPortX = 0;
        this.mOutTexHeight = i2;
        this.mOutTexWidth = i;
        return 0;
    }

    public void updateSurfaceViewPortSize(int i, int i2) {
        this.mSurfaceWidth = i;
        this.mSurfaceHeight = i2;
    }
}
