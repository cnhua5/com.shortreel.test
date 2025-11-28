package com.thinkup.basead.exoplayer.oo;

import java.lang.reflect.Constructor;

/* loaded from: classes7.dex */
public final class n implements m0 {
    private static final Constructor<? extends oo> o;
    private int m;
    private int n;

    static {
        Constructor<? extends oo> constructor = null;
        try {
            constructor = Class.forName("com.thinkup.expressad.exoplayer.ext.flac.FlacExtractor").asSubclass(oo.class).getConstructor(null);
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        o = constructor;
    }

    private synchronized n m(int i) {
        this.n = i;
        return this;
    }

    private synchronized n o(int i) {
        this.m = i;
        return this;
    }

    @Override // com.thinkup.basead.exoplayer.oo.m0
    public final synchronized oo[] o() {
        oo[] ooVarArr;
        Constructor<? extends oo> constructor = o;
        ooVarArr = new oo[constructor == null ? 2 : 3];
        ooVarArr[0] = new com.thinkup.basead.exoplayer.oo.o.oo(this.n);
        ooVarArr[1] = new com.thinkup.basead.exoplayer.oo.o.on(this.m);
        if (constructor != null) {
            try {
                ooVarArr[2] = constructor.newInstance(null);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        }
        return ooVarArr;
    }
}
