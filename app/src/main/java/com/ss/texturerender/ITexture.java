package com.ss.texturerender;

/* loaded from: classes3.dex */
public interface ITexture extends IRef {
    int getTexTarget();

    int lock();

    int tryLock(int i);

    void unlock();
}
