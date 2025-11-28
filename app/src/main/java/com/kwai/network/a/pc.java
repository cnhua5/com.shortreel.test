package com.kwai.network.a;

import com.ss.texturerender.TextureRenderKeys;

/* loaded from: classes6.dex */
public class pc {
    public final int a;
    public final int b;

    public pc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(9);
        sb.append(this.a);
        sb.append(TextureRenderKeys.KEY_IS_X);
        sb.append(this.b);
        return sb.toString();
    }

    public pc(int i, int i2, int i3) {
        if (i3 % 180 == 0) {
            this.a = i;
            this.b = i2;
        } else {
            this.a = i2;
            this.b = i;
        }
    }
}
