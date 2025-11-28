package com.thinkup.basead.exoplayer;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m.m;
import com.thinkup.basead.exoplayer.m0;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.o.o;
import com.thinkup.basead.exoplayer.om0;
import com.thinkup.basead.exoplayer.oon;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

@TargetApi(16)
/* loaded from: classes7.dex */
public class onm implements m0, oon.on, oon.oo {
    private static final String om0 = "SimpleExoPlayer";
    private final com.thinkup.basead.exoplayer.o.o m00;
    private no m0m;
    private Surface m0n;
    private no m0o;
    private com.thinkup.basead.exoplayer.n.o0 mm0;
    private int mmm;
    private com.thinkup.basead.exoplayer.m.m mmn;
    private com.thinkup.basead.exoplayer.n.o0 mmo;
    private float mn0;
    private com.thinkup.basead.exoplayer.m0.o0n mno;
    private boolean mo0;
    private SurfaceHolder mom;
    private TextureView mon;
    private int moo;
    private final Handler omm;
    private final o omn;
    private final m0 omo;
    private final CopyOnWriteArraySet<com.thinkup.basead.exoplayer.n0.on> on0;
    private final CopyOnWriteArraySet<com.thinkup.basead.exoplayer.n0.m0> onm;
    private final CopyOnWriteArraySet<com.thinkup.basead.exoplayer.m.on> onn;
    private final CopyOnWriteArraySet<com.thinkup.basead.exoplayer.on.om> ono;
    protected final omo[] oon;

    @Deprecated
    public interface m extends com.thinkup.basead.exoplayer.n0.on {
    }

    public final class o implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, com.thinkup.basead.exoplayer.m.on, com.thinkup.basead.exoplayer.n0.m0, com.thinkup.basead.exoplayer.on.om {
        private o() {
        }

        @Override // com.thinkup.basead.exoplayer.n0.m0
        public final void m(com.thinkup.basead.exoplayer.n.o0 o0Var) {
            Iterator it = onm.this.onm.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.n0.m0) it.next()).m(o0Var);
            }
            onm.this.m0o = null;
            onm.this.mm0 = null;
        }

        @Override // com.thinkup.basead.exoplayer.m.on
        public final void n(com.thinkup.basead.exoplayer.n.o0 o0Var) {
            onm.this.mmo = o0Var;
            Iterator it = onm.this.onn.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.m.on) it.next()).n(o0Var);
            }
        }

        @Override // com.thinkup.basead.exoplayer.n0.m0
        public final void o(com.thinkup.basead.exoplayer.n.o0 o0Var) {
            onm.this.mm0 = o0Var;
            Iterator it = onm.this.onm.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.n0.m0) it.next()).o(o0Var);
            }
        }

        @Override // com.thinkup.basead.exoplayer.m.on
        public final void o0(com.thinkup.basead.exoplayer.n.o0 o0Var) {
            Iterator it = onm.this.onn.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.m.on) it.next()).o0(o0Var);
            }
            onm.this.m0m = null;
            onm.this.mmo = null;
            onm.this.mmm = 0;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            onm.this.o(new Surface(surfaceTexture), true);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            onm.this.o((Surface) null, true);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            onm.this.o(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            onm.this.o((Surface) null, false);
        }

        public /* synthetic */ o(onm onmVar, byte b) {
            this();
        }

        @Override // com.thinkup.basead.exoplayer.n0.m0
        public final void o(String str, long j, long j2) {
            Iterator it = onm.this.onm.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.n0.m0) it.next()).o(str, j, j2);
            }
        }

        @Override // com.thinkup.basead.exoplayer.m.on
        public final void m(String str, long j, long j2) {
            Iterator it = onm.this.onn.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.m.on) it.next()).m(str, j, j2);
            }
        }

        @Override // com.thinkup.basead.exoplayer.n0.m0
        public final void o(no noVar) {
            onm.this.m0o = noVar;
            Iterator it = onm.this.onm.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.n0.m0) it.next()).o(noVar);
            }
        }

        @Override // com.thinkup.basead.exoplayer.m.on
        public final void m(no noVar) {
            onm.this.m0m = noVar;
            Iterator it = onm.this.onn.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.m.on) it.next()).m(noVar);
            }
        }

        @Override // com.thinkup.basead.exoplayer.n0.m0
        public final void o(int i, long j) {
            Iterator it = onm.this.onm.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.n0.m0) it.next()).o(i, j);
            }
        }

        @Override // com.thinkup.basead.exoplayer.n0.m0
        public final void o(int i, int i2, int i3, float f) {
            Iterator it = onm.this.on0.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.n0.on) it.next()).o(i, i2);
            }
            Iterator it2 = onm.this.onm.iterator();
            while (it2.hasNext()) {
                ((com.thinkup.basead.exoplayer.n0.m0) it2.next()).o(i, i2, i3, f);
            }
        }

        @Override // com.thinkup.basead.exoplayer.n0.m0
        public final void o(Surface surface) {
            if (onm.this.m0n == surface) {
                Iterator it = onm.this.on0.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
            Iterator it2 = onm.this.onm.iterator();
            while (it2.hasNext()) {
                ((com.thinkup.basead.exoplayer.n0.m0) it2.next()).o(surface);
            }
        }

        @Override // com.thinkup.basead.exoplayer.m.on
        public final void o(int i) {
            onm.this.mmm = i;
            Iterator it = onm.this.onn.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.m.on) it.next()).o(i);
            }
        }

        @Override // com.thinkup.basead.exoplayer.m.on
        public final void o(int i, long j, long j2) {
            Iterator it = onm.this.onn.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.m.on) it.next()).o(i, j, j2);
            }
        }

        @Override // com.thinkup.basead.exoplayer.on.om
        public final void o(com.thinkup.basead.exoplayer.on.o oVar) {
            Iterator it = onm.this.ono.iterator();
            while (it.hasNext()) {
                ((com.thinkup.basead.exoplayer.on.om) it.next()).o(oVar);
            }
        }
    }

    public onm(on0 on0Var, com.thinkup.basead.exoplayer.mo.m0 m0Var, o00 o00Var, @Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> onVar) {
        new o.C0473o();
        this(on0Var, m0Var, o00Var, onVar, (byte) 0);
    }

    private float mm0() {
        return this.mn0;
    }

    private no mmm() {
        return this.m0m;
    }

    private int mmn() {
        return this.mmm;
    }

    private no mmo() {
        return this.m0o;
    }

    private com.thinkup.basead.exoplayer.n.o0 mn0() {
        return this.mm0;
    }

    private void mnm() {
        TextureView textureView = this.mon;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.omn) {
                Log.w(om0, "SurfaceTextureListener already unset or replaced.");
            } else {
                this.mon.setSurfaceTextureListener(null);
            }
            this.mon = null;
        }
        SurfaceHolder surfaceHolder = this.mom;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.omn);
            this.mom = null;
        }
    }

    private com.thinkup.basead.exoplayer.n.o0 mno() {
        return this.mmo;
    }

    private com.thinkup.basead.exoplayer.o.o mom() {
        return this.m00;
    }

    private com.thinkup.basead.exoplayer.m.m mon() {
        return this.mmn;
    }

    @Deprecated
    private int moo() {
        return m00.om(this.mmn.o0);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final oon.on m() {
        return this;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final boolean m0() {
        return this.omo.m0();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final onn m00() {
        return this.omo.m00();
    }

    @Override // com.thinkup.basead.exoplayer.oon.on
    public final int m0m() {
        return this.moo;
    }

    @Override // com.thinkup.basead.exoplayer.oon.on
    public final void m0n() {
        o((Surface) null);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final Object m0o() {
        return this.omo.m0o();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void mm() {
        this.m00.o();
        this.omo.mm();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final oom mn() {
        return this.omo.mn();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final boolean mo() {
        return this.omo.mo();
    }

    public final boolean mo0() {
        return o0() == 3 && om();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final oon.oo n() {
        return this;
    }

    @Override // com.thinkup.basead.exoplayer.oon
    @Nullable
    public final Object n0() {
        return this.omo.n0();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void nm() {
        this.omo.nm();
        mnm();
        Surface surface = this.m0n;
        if (surface != null) {
            if (this.mo0) {
                surface.release();
            }
            this.m0n = null;
        }
        com.thinkup.basead.exoplayer.m0.o0n o0nVar = this.mno;
        if (o0nVar != null) {
            o0nVar.o(this.m00);
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int nn() {
        return this.omo.nn();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void no() {
        n(false);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int o00() {
        return this.omo.o00();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int o0m() {
        return this.omo.o0m();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final long o0n() {
        try {
            return this.omo.o0n();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int o0o() {
        return this.omo.o0o();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final boolean om() {
        return this.omo.om();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final boolean om0() {
        return this.omo.om0();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int omm() {
        return this.omo.omm();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int omn() {
        return this.omo.omn();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final boolean omo() {
        return this.omo.omo();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int on() {
        return this.omo.on();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final long on0() {
        return this.omo.on0();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final com.thinkup.basead.exoplayer.m0.m00 onm() {
        return this.omo.onm();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final com.thinkup.basead.exoplayer.mo.on onn() {
        return this.omo.onn();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int ono() {
        return this.omo.ono();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final long oo0() {
        return this.omo.oo0();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int oom() {
        return this.omo.oom();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final boolean oon() {
        return this.omo.oon();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final long ooo() {
        return this.omo.ooo();
    }

    public onm(on0 on0Var, com.thinkup.basead.exoplayer.mo.m0 m0Var, o00 o00Var, @Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> onVar, byte b) {
        this(on0Var, m0Var, o00Var, onVar, com.thinkup.basead.exoplayer.mn.n.o);
    }

    @Deprecated
    private void oo(int i) {
        com.thinkup.basead.exoplayer.m.m mVarO = new m.o().m(m00.o0(i)).o(m00.oo(i)).o();
        this.mmn = mVarO;
        for (omo omoVar : this.oon) {
            if (omoVar.o() == 1) {
                this.omo.o(omoVar).o(3).o(mVarO).mo();
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon.on
    public final void o0(int i) {
        this.moo = i;
        for (omo omoVar : this.oon) {
            if (omoVar.o() == 2) {
                this.omo.o(omoVar).o(4).o(Integer.valueOf(i)).mo();
            }
        }
    }

    private onm(on0 on0Var, com.thinkup.basead.exoplayer.mo.m0 m0Var, o00 o00Var, @Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> onVar, com.thinkup.basead.exoplayer.mn.n nVar) {
        o oVar = new o(this, (byte) 0);
        this.omn = oVar;
        this.on0 = new CopyOnWriteArraySet<>();
        this.ono = new CopyOnWriteArraySet<>();
        CopyOnWriteArraySet<com.thinkup.basead.exoplayer.n0.m0> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        this.onm = copyOnWriteArraySet;
        CopyOnWriteArraySet<com.thinkup.basead.exoplayer.m.on> copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
        this.onn = copyOnWriteArraySet2;
        Handler handler = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        this.omm = handler;
        omo[] omoVarArrO = on0Var.o(handler, oVar, oVar, oVar, onVar);
        this.oon = omoVarArrO;
        this.mn0 = 1.0f;
        this.mmm = 0;
        this.mmn = com.thinkup.basead.exoplayer.m.m.o;
        this.moo = 1;
        mm mmVar = new mm(omoVarArrO, m0Var, o00Var, nVar);
        this.omo = mmVar;
        com.thinkup.basead.exoplayer.o.o oVarO = o.C0473o.o(mmVar, nVar);
        this.m00 = oVarO;
        o((oon.n) oVarO);
        copyOnWriteArraySet.add(oVarO);
        copyOnWriteArraySet2.add(oVarO);
        o((com.thinkup.basead.exoplayer.on.om) oVarO);
        if (onVar instanceof com.thinkup.basead.exoplayer.o0.o0) {
            ((com.thinkup.basead.exoplayer.o0.o0) onVar).o(handler, oVarO);
        }
    }

    @Deprecated
    private void n(com.thinkup.basead.exoplayer.on.om omVar) {
        this.ono.retainAll(Collections.singleton(this.m00));
        if (omVar != null) {
            o(omVar);
        }
    }

    @Deprecated
    private void n(com.thinkup.basead.exoplayer.n0.m0 m0Var) {
        this.onm.remove(m0Var);
    }

    @Override // com.thinkup.basead.exoplayer.oon.on
    public final void m(Surface surface) {
        if (surface == null || surface != this.m0n) {
            return;
        }
        o((Surface) null);
    }

    @Deprecated
    private void n(com.thinkup.basead.exoplayer.m.on onVar) {
        this.onn.remove(onVar);
    }

    @Override // com.thinkup.basead.exoplayer.oon.on
    public final void o(Surface surface) {
        mnm();
        o(surface, false);
    }

    @Override // com.thinkup.basead.exoplayer.oon.on
    public final void m(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null || surfaceHolder != this.mom) {
            return;
        }
        o((SurfaceHolder) null);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void n(boolean z) {
        this.omo.n(z);
        com.thinkup.basead.exoplayer.m0.o0n o0nVar = this.mno;
        if (o0nVar != null) {
            o0nVar.o(this.m00);
            this.mno = null;
            this.m00.m();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x001a  */
    @Override // com.thinkup.basead.exoplayer.oon.on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(android.view.SurfaceHolder r2) {
        /*
            r1 = this;
            r1.mnm()
            r1.mom = r2
            if (r2 != 0) goto L8
            goto L1a
        L8:
            com.thinkup.basead.exoplayer.onm$o r0 = r1.omn
            r2.addCallback(r0)
            android.view.Surface r2 = r2.getSurface()
            if (r2 == 0) goto L1a
            boolean r0 = r2.isValid()
            if (r0 == 0) goto L1a
            goto L1b
        L1a:
            r2 = 0
        L1b:
            r0 = 0
            r1.o(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.onm.o(android.view.SurfaceHolder):void");
    }

    @Override // com.thinkup.basead.exoplayer.oon.on
    public final void m(SurfaceView surfaceView) {
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        if (holder == null || holder != this.mom) {
            return;
        }
        o((SurfaceHolder) null);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int o0() {
        return this.omo.o0();
    }

    @Deprecated
    private void o0(com.thinkup.basead.exoplayer.on.om omVar) {
        this.ono.remove(omVar);
    }

    @Override // com.thinkup.basead.exoplayer.oon.on
    public final void m(TextureView textureView) {
        if (textureView == null || textureView != this.mon) {
            return;
        }
        o((TextureView) null);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final int n(int i) {
        return this.omo.n(i);
    }

    @Override // com.thinkup.basead.exoplayer.oon.on
    public final void o(SurfaceView surfaceView) {
        o(surfaceView == null ? null : surfaceView.getHolder());
    }

    private void m(com.thinkup.basead.exoplayer.o.m mVar) {
        this.m00.m(mVar);
    }

    @Override // com.thinkup.basead.exoplayer.oon.on
    public final void o(TextureView textureView) {
        mnm();
        this.mon = textureView;
        Surface surface = null;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != null) {
                Log.w(om0, "Replacing existing SurfaceTextureListener.");
            }
            textureView.setSurfaceTextureListener(this.omn);
            SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
            if (surfaceTexture != null) {
                surface = new Surface(surfaceTexture);
            }
        }
        o(surface, true);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final on oo() {
        return this.omo.oo();
    }

    @Override // com.thinkup.basead.exoplayer.oon.on
    public final void m(com.thinkup.basead.exoplayer.n0.on onVar) {
        this.on0.remove(onVar);
    }

    @Deprecated
    private void m(m mVar) {
        m((com.thinkup.basead.exoplayer.n0.on) mVar);
    }

    private void m(com.thinkup.basead.exoplayer.on.om omVar) {
        this.ono.remove(omVar);
    }

    @Deprecated
    private void m(com.thinkup.basead.exoplayer.n0.m0 m0Var) {
        this.onm.add(m0Var);
    }

    @Deprecated
    private void m(com.thinkup.basead.exoplayer.m.on onVar) {
        this.onn.add(onVar);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void m(oon.n nVar) {
        this.omo.m(nVar);
    }

    private void o(com.thinkup.basead.exoplayer.o.m mVar) {
        this.m00.o(mVar);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void m(boolean z) {
        this.omo.m(z);
    }

    private void o(com.thinkup.basead.exoplayer.m.m mVar) {
        this.mmn = mVar;
        for (omo omoVar : this.oon) {
            if (omoVar.o() == 1) {
                this.omo.o(omoVar).o(3).o(mVar).mo();
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void m(int i) {
        this.m00.o();
        this.omo.m(i);
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final void m(m0.n... nVarArr) {
        this.omo.m(nVarArr);
    }

    public final void o(float f) {
        this.mn0 = f;
        for (omo omoVar : this.oon) {
            if (omoVar.o() == 1) {
                this.omo.o(omoVar).o(2).o(Float.valueOf(f)).mo();
            }
        }
    }

    @TargetApi(23)
    @Deprecated
    private void o(@Nullable PlaybackParams playbackParams) {
        oom oomVar;
        if (playbackParams != null) {
            playbackParams.allowDefaults();
            oomVar = new oom(playbackParams.getSpeed(), playbackParams.getPitch());
        } else {
            oomVar = null;
        }
        o(oomVar);
    }

    @Override // com.thinkup.basead.exoplayer.oon.on
    public final void o(com.thinkup.basead.exoplayer.n0.on onVar) {
        this.on0.add(onVar);
    }

    @Deprecated
    private void o(m mVar) {
        this.on0.clear();
        if (mVar != null) {
            o((com.thinkup.basead.exoplayer.n0.on) mVar);
        }
    }

    private void o(com.thinkup.basead.exoplayer.on.om omVar) {
        this.ono.add(omVar);
    }

    @Deprecated
    private void o(com.thinkup.basead.exoplayer.n0.m0 m0Var) {
        this.onm.retainAll(Collections.singleton(this.m00));
        if (m0Var != null) {
            this.onm.add(m0Var);
        }
    }

    @Deprecated
    private void o(com.thinkup.basead.exoplayer.m.on onVar) {
        this.onn.retainAll(Collections.singleton(this.m00));
        if (onVar != null) {
            this.onn.add(onVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final Looper o() {
        return this.omo.o();
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void o(oon.n nVar) {
        this.omo.o(nVar);
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final void o(com.thinkup.basead.exoplayer.m0.o0n o0nVar) {
        o(o0nVar, true, true);
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final void o(com.thinkup.basead.exoplayer.m0.o0n o0nVar, boolean z, boolean z2) {
        com.thinkup.basead.exoplayer.m0.o0n o0nVar2 = this.mno;
        if (o0nVar2 != o0nVar) {
            if (o0nVar2 != null) {
                o0nVar2.o(this.m00);
                this.m00.m();
            }
            o0nVar.o(this.omm, this.m00);
            this.mno = o0nVar;
        }
        this.omo.o(o0nVar, z, z2);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void o(boolean z) {
        this.omo.o(z);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void o(int i) {
        this.omo.o(i);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void o(long j) {
        this.m00.o();
        this.omo.o(j);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void o(int i, long j) {
        this.m00.o();
        this.omo.o(i, j);
    }

    @Override // com.thinkup.basead.exoplayer.oon
    public final void o(@Nullable oom oomVar) {
        this.omo.o(oomVar);
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final void o(@Nullable ono onoVar) {
        this.omo.o(onoVar);
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final void o(m0.n... nVarArr) {
        this.omo.o(nVarArr);
    }

    @Override // com.thinkup.basead.exoplayer.m0
    public final om0 o(om0.m mVar) {
        return this.omo.o(mVar);
    }

    private static m0 o(omo[] omoVarArr, com.thinkup.basead.exoplayer.mo.m0 m0Var, o00 o00Var, com.thinkup.basead.exoplayer.mn.n nVar) {
        return new mm(omoVarArr, m0Var, o00Var, nVar);
    }

    public void o(Surface surface, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (omo omoVar : this.oon) {
            if (omoVar.o() == 2) {
                arrayList.add(this.omo.o(omoVar).o(1).o(surface).mo());
            }
        }
        Surface surface2 = this.m0n;
        if (surface2 != null && surface2 != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((om0) it.next()).mn();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                this.omo.n(false);
            }
            if (this.mo0) {
                this.m0n.release();
            }
        }
        this.m0n = surface;
        this.mo0 = z;
    }
}
