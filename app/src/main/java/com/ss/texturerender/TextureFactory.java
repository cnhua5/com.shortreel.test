package com.ss.texturerender;

import android.opengl.GLES20;
import android.util.Log;
import androidx.work.Data;
import com.ss.texturerender.Texture;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class TextureFactory implements Texture.OnTextureReturnListener {
    private static final String TAG = "TextureFactory";
    private TextureRenderer mTextureRenderer;
    private ArrayList<ITexture> mTextures = new ArrayList<>();

    public TextureFactory(TextureRenderer textureRenderer) {
        this.mTextureRenderer = textureRenderer;
    }

    private static int loadTexture(int i) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i2 = iArr[0];
        if (i2 == 0) {
            throw new RuntimeException("Error gen texture.");
        }
        if (i2 != 0) {
            GLES20.glBindTexture(i, i2);
            GLES20.glTexParameteri(i, 10242, 33071);
            GLES20.glTexParameteri(i, 10243, 33071);
            if (i == 36197 && DeviceManager.isVRDevice()) {
                GLES20.glTexParameteri(i, 10241, 9728);
                GLES20.glTexParameteri(i, Data.MAX_DATA_BYTES, 9728);
            } else {
                GLES20.glTexParameteri(i, 10241, 9729);
                GLES20.glTexParameteri(i, Data.MAX_DATA_BYTES, 9729);
            }
        }
        return iArr[0];
    }

    public ITexture createTexture(int i, int i2) {
        ITexture texture;
        synchronized (this.mTextures) {
            try {
                if (this.mTextures.size() > 0) {
                    Iterator<ITexture> it = this.mTextures.iterator();
                    while (it.hasNext()) {
                        texture = it.next();
                        if (texture.getTexTarget() == i) {
                            it.remove();
                            Log.d(TAG, "reuse texture:" + texture + " texTarget:" + texture.getTexTarget());
                            break;
                        }
                    }
                    texture = null;
                } else {
                    texture = null;
                }
                if (texture == null) {
                    int iLoadTexture = loadTexture(i);
                    texture = new Texture(iLoadTexture, i, this, i2);
                    Log.i(TAG, "new Texture = " + texture + "id = " + iLoadTexture);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        texture.addRef();
        return texture;
    }

    @Override // com.ss.texturerender.Texture.OnTextureReturnListener
    public void onTextureReturn(ITexture iTexture) {
        synchronized (this.mTextures) {
            try {
                if (((Texture) iTexture).getForbidTextureReuse() > 0) {
                    TextureRenderer textureRenderer = this.mTextureRenderer;
                    if (textureRenderer != null) {
                        TextureRenderLog.i(textureRenderer.texType(), TAG, "release texture = " + iTexture);
                    }
                    ((Texture) iTexture).release();
                } else {
                    TextureRenderer textureRenderer2 = this.mTextureRenderer;
                    if (textureRenderer2 != null) {
                        TextureRenderLog.i(textureRenderer2.texType(), TAG, "add texture = " + iTexture + "size = " + this.mTextures.size());
                    }
                    this.mTextures.add(iTexture);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void release() {
        synchronized (this.mTextures) {
            try {
                Iterator<ITexture> it = this.mTextures.iterator();
                while (it.hasNext()) {
                    ((Texture) it.next()).release();
                    it.remove();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
