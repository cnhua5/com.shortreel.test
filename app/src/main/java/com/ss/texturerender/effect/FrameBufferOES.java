package com.ss.texturerender.effect;

import android.annotation.TargetApi;
import android.opengl.GLES20;
import com.ss.texturerender.TexGLUtils;

@TargetApi(15)
/* loaded from: classes3.dex */
public class FrameBufferOES extends FrameBuffer {
    public FrameBufferOES() {
        this.mFboID = TexGLUtils.createFbo();
        this.mFrameBufferTarget = 36160;
    }

    @Override // com.ss.texturerender.effect.FrameBuffer
    public void bind() {
        GLES20.glBindFramebuffer(36160, this.mFboID);
    }

    @Override // com.ss.texturerender.effect.FrameBuffer
    public int bindTexture(int i) {
        bind();
        GLES20.glFramebufferTexture2D(36160, 36064, 36197, i, 0);
        return GLES20.glCheckFramebufferStatus(36160) != 36053 ? -1 : 0;
    }

    @Override // com.ss.texturerender.effect.FrameBuffer
    public void release() {
        int i = this.mFboID;
        if (i > 0) {
            TexGLUtils.deleteFbo(i);
        }
    }

    @Override // com.ss.texturerender.effect.FrameBuffer
    public void unBind() {
        GLES20.glBindFramebuffer(36160, 0);
    }

    @Override // com.ss.texturerender.effect.FrameBuffer
    public void unbindTexture() {
        GLES20.glFramebufferTexture2D(36160, 36064, 36197, 0, 0);
        unBind();
    }
}
