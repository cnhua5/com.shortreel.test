package com.kwai.network.a;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.kwai.network.a.cm;
import com.kwai.network.a.jn;

/* loaded from: classes6.dex */
public class yn extends zn implements hk {
    public cm.a a;
    public Surface b;
    public final sk c;
    public final nk d;
    public final pk e;
    public final mk f;
    public final lk g;
    public final qk h;
    public final rk i;

    public yn(Context context) {
        super(context);
        this.c = new sk(this);
        this.d = new nk();
        this.e = new pk();
        this.f = new mk();
        this.g = new lk();
        this.h = new qk();
        this.i = new rk();
    }

    public int getLoopingCount() {
        return this.f.c;
    }

    @Override // com.kwai.network.a.zn, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jn jnVar = this.c.b;
        if (jnVar != null) {
            jnVar.release();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        sk skVar = this.c;
        cm.a aVar = this.a;
        String str = aVar.j;
        String str2 = aVar.k;
        jn jnVar = skVar.b;
        if (jnVar != null) {
            jnVar.a(str, str2);
        }
        sk skVar2 = this.c;
        pk pkVar = this.e;
        jn jnVar2 = skVar2.b;
        if (jnVar2 != null) {
            jnVar2.a((jn.d) pkVar);
        }
        sk skVar3 = this.c;
        nk nkVar = this.d;
        jn jnVar3 = skVar3.b;
        if (jnVar3 != null) {
            jnVar3.a(nkVar);
        }
        sk skVar4 = this.c;
        qk qkVar = this.h;
        jn jnVar4 = skVar4.b;
        if (jnVar4 != null) {
            jnVar4.a(qkVar);
        }
        sk skVar5 = this.c;
        rk rkVar = this.i;
        jn jnVar5 = skVar5.b;
        if (jnVar5 != null) {
            jnVar5.a(rkVar);
        }
        sk skVar6 = this.c;
        mk mkVar = this.f;
        jn jnVar6 = skVar6.b;
        if (jnVar6 != null) {
            jnVar6.a(mkVar);
        }
        sk skVar7 = this.c;
        lk lkVar = this.g;
        jn jnVar7 = skVar7.b;
        if (jnVar7 != null) {
            jnVar7.a(lkVar);
        }
        sk skVar8 = this.c;
        pk pkVar2 = this.e;
        jn jnVar8 = skVar8.b;
        if (jnVar8 != null) {
            jnVar8.a((jn.g) pkVar2);
        }
        Surface surface = new Surface(surfaceTexture);
        this.b = surface;
        this.c.a(surface);
        sk skVar9 = this.c;
        skVar9.getClass();
        try {
            jn jnVar9 = skVar9.b;
            if (jnVar9 != null) {
                jnVar9.d();
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(skVar9.d, "media prepareAsync failed", (Throwable) e);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        if (surface != null) {
            this.c.a(surface);
        }
    }

    public void setAutoPlay(boolean z) {
        this.h.b = z;
    }

    public void setDispatchEventService(@Nullable zk zkVar) {
        this.f.a = zkVar;
        this.e.a = zkVar;
        this.c.c = zkVar;
    }

    public void setLogService(@Nullable in inVar) {
        this.c.d = inVar;
    }
}
