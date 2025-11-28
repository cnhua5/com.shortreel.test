package com.ss.ttvideoengine;

import com.ss.texturerender.VideoSurface;
import java.io.Serializable;
import java.nio.ByteBuffer;

/* renamed from: com.ss.ttvideoengine.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C5636O0OooO0Ooo implements VideoSurface.SaveFrameCallback, Serializable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final /* synthetic */ SnapshotListener f14940oOOoooOOoo;

    public /* synthetic */ C5636O0OooO0Ooo(SnapshotListener snapshotListener) {
        this.f14940oOOoooOOoo = snapshotListener;
    }

    @Override // com.ss.texturerender.VideoSurface.SaveFrameCallback
    public final int onFrame(ByteBuffer byteBuffer, int i, int i2) {
        return TTVideoEngineImpl.m13200oOooooOooo(this.f14940oOOoooOOoo, byteBuffer, i, i2);
    }
}
