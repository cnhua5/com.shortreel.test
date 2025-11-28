package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.android.exoplayer2.video.spherical.ViewOnTouchListenerC4968oOooooOooo;
import com.google.android.exoplayer2.video.spherical.oOooOoOooO;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p184o00Oo00O.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p239oO00oO00.InterfaceC6478oOooOoOooO;
import p239oO00oO00.O0OOoO0OOo;

/* loaded from: classes4.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final SensorManager f12043O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Sensor f12044O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final com.google.android.exoplayer2.video.spherical.oOooOoOooO f12045O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final Handler f12046O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final ViewOnTouchListenerC4968oOooooOooo f12047O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final O0OOoO0OOo f12048O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public SurfaceTexture f12049O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public Surface f12050O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean f12051O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean f12052O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean f12053O0oOOO0oOO;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final CopyOnWriteArrayList f12054oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView$oOooOęoOooOၑę, reason: invalid class name */
    public final class oOooOoOooO implements GLSurfaceView.Renderer, ViewOnTouchListenerC4968oOooooOooo.oOooOoOooO, oOooOoOooO.InterfaceC0279oOooOoOooO {

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final float[] f12057O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final float[] f12058O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final float[] f12059O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public float f12060O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public float f12061O0o00O0o00;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final O0OOoO0OOo f12065oOOoooOOoo;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final float[] f12055O000oO000o = new float[16];

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final float[] f12056O00ooO00oo = new float[16];

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public final float[] f12062O0o0OO0o0O = new float[16];

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public final float[] f12063O0o0oO0o0o = new float[16];

        public oOooOoOooO(O0OOoO0OOo o0OOoO0OOo) {
            float[] fArr = new float[16];
            this.f12057O0O0oO0O0o = fArr;
            float[] fArr2 = new float[16];
            this.f12058O0OOoO0OOo = fArr2;
            float[] fArr3 = new float[16];
            this.f12059O0Oo0O0Oo0 = fArr3;
            this.f12065oOOoooOOoo = o0OOoO0OOo;
            GlUtil.m10132O0OooO0Ooo(fArr);
            GlUtil.m10132O0OooO0Ooo(fArr2);
            GlUtil.m10132O0OooO0Ooo(fArr3);
            this.f12061O0o00O0o00 = 3.1415927f;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final float m10175oOooOoOooO(float f) {
            if (f > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f)) * 2.0d);
            }
            return 90.0f;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final void m10176oOooooOooo() {
            Matrix.setRotateM(this.f12058O0OOoO0OOo, 0, -this.f12060O0OooO0Ooo, (float) Math.cos(this.f12061O0o00O0o00), (float) Math.sin(this.f12061O0o00O0o00), 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f12063O0o0oO0o0o, 0, this.f12057O0O0oO0O0o, 0, this.f12059O0Oo0O0Oo0, 0);
                Matrix.multiplyMM(this.f12062O0o0OO0o0O, 0, this.f12058O0OOoO0OOo, 0, this.f12063O0o0oO0o0o, 0);
            }
            Matrix.multiplyMM(this.f12056O00ooO00oo, 0, this.f12055O000oO000o, 0, this.f12062O0o0OO0o0O, 0);
            this.f12065oOOoooOOoo.m17810oOoOoOoO(this.f12056O00ooO00oo, false);
        }

        @Override // com.google.android.exoplayer2.video.spherical.oOooOoOooO.InterfaceC0279oOooOoOooO
        public synchronized void onOrientationChange(float[] fArr, float f) {
            float[] fArr2 = this.f12057O0O0oO0O0o;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f12061O0o00O0o00 = -f;
            m10176oOooooOooo();
        }

        @Override // com.google.android.exoplayer2.video.spherical.ViewOnTouchListenerC4968oOooooOooo.oOooOoOooO
        public synchronized void onScrollChange(PointF pointF) {
            this.f12060O0OooO0Ooo = pointF.y;
            m10176oOooooOooo();
            Matrix.setRotateM(this.f12059O0Oo0O0Oo0, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // com.google.android.exoplayer2.video.spherical.ViewOnTouchListenerC4968oOooooOooo.oOooOoOooO
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return SphericalGLSurfaceView.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
            float f = i / i2;
            Matrix.perspectiveM(this.f12055O000oO000o, 0, m10175oOooOoOooO(f), f, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.m10171O000oO000o(this.f12065oOOoooOOoo.m17809oOOoooOOoo());
        }
    }

    /* renamed from: com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC4967oOooooOooo {
        void onVideoSurfaceCreated(Surface surface);

        void onVideoSurfaceDestroyed(Surface surface);
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m10167O00ooO00oo(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m10169oOooOoOooO(SphericalGLSurfaceView sphericalGLSurfaceView) {
        Surface surface = sphericalGLSurfaceView.f12050O0o0OO0o0O;
        if (surface != null) {
            Iterator it = sphericalGLSurfaceView.f12054oOOoooOOoo.iterator();
            while (it.hasNext()) {
                ((InterfaceC4967oOooooOooo) it.next()).onVideoSurfaceDestroyed(surface);
            }
        }
        m10167O00ooO00oo(sphericalGLSurfaceView.f12049O0o00O0o00, surface);
        sphericalGLSurfaceView.f12049O0o00O0o00 = null;
        sphericalGLSurfaceView.f12050O0o0OO0o0O = null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m10170oOooooOooo(SphericalGLSurfaceView sphericalGLSurfaceView, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = sphericalGLSurfaceView.f12049O0o00O0o00;
        Surface surface = sphericalGLSurfaceView.f12050O0o0OO0o0O;
        Surface surface2 = new Surface(surfaceTexture);
        sphericalGLSurfaceView.f12049O0o00O0o00 = surfaceTexture;
        sphericalGLSurfaceView.f12050O0o0OO0o0O = surface2;
        Iterator it = sphericalGLSurfaceView.f12054oOOoooOOoo.iterator();
        while (it.hasNext()) {
            ((InterfaceC4967oOooooOooo) it.next()).onVideoSurfaceCreated(surface2);
        }
        m10167O00ooO00oo(surfaceTexture2, surface);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m10171O000oO000o(final SurfaceTexture surfaceTexture) {
        this.f12046O0OOoO0OOo.post(new Runnable() { // from class: oO00ɟoO00ගɟ.O0Oo0ũO0Oo0ಒũ
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.m10170oOooooOooo(this.f17825oOOoooOOoo, surfaceTexture);
            }
        });
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m10172O0O0oO0O0o(InterfaceC4967oOooooOooo interfaceC4967oOooooOooo) {
        this.f12054oOOoooOOoo.remove(interfaceC4967oOooooOooo);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m10173O0OOoO0OOo() {
        boolean z = this.f12051O0o0oO0o0o && this.f12052O0oO0O0oO0;
        Sensor sensor = this.f12044O00ooO00oo;
        if (sensor == null || z == this.f12053O0oOOO0oOO) {
            return;
        }
        if (z) {
            this.f12043O000oO000o.registerListener(this.f12045O0O0oO0O0o, sensor, 0);
        } else {
            this.f12043O000oO000o.unregisterListener(this.f12045O0O0oO0O0o);
        }
        this.f12053O0oOOO0oOO = z;
    }

    public InterfaceC6478oOooOoOooO getCameraMotionListener() {
        return this.f12048O0OooO0Ooo;
    }

    public O0Oo0O0Oo0 getVideoFrameMetadataListener() {
        return this.f12048O0OooO0Ooo;
    }

    @Nullable
    public Surface getVideoSurface() {
        return this.f12050O0o0OO0o0O;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m10174oOOoooOOoo(InterfaceC4967oOooooOooo interfaceC4967oOooooOooo) {
        this.f12054oOOoooOOoo.add(interfaceC4967oOooooOooo);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f12046O0OOoO0OOo.post(new Runnable() { // from class: oO00ɟoO00ගɟ.O0OooūO0Oooېū
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.m10169oOooOoOooO(this.f17826oOOoooOOoo);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f12052O0oO0O0oO0 = false;
        m10173O0OOoO0OOo();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f12052O0oO0O0oO0 = true;
        m10173O0OOoO0OOo();
    }

    public void setDefaultStereoMode(int i) {
        this.f12048O0OooO0Ooo.m17807O000oO000o(i);
    }

    public void setUseSensorRotation(boolean z) {
        this.f12051O0o0oO0o0o = z;
        m10173O0OOoO0OOo();
    }

    public SphericalGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12054oOOoooOOoo = new CopyOnWriteArrayList();
        this.f12046O0OOoO0OOo = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) AbstractC6466oOooOoOooO.m17693O000oO000o(context.getSystemService("sensor"));
        this.f12043O000oO000o = sensorManager;
        Sensor defaultSensor = AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f12044O00ooO00oo = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        O0OOoO0OOo o0OOoO0OOo = new O0OOoO0OOo();
        this.f12048O0OooO0Ooo = o0OOoO0OOo;
        oOooOoOooO oooooooooo = new oOooOoOooO(o0OOoO0OOo);
        ViewOnTouchListenerC4968oOooooOooo viewOnTouchListenerC4968oOooooOooo = new ViewOnTouchListenerC4968oOooooOooo(context, oooooooooo, 25.0f);
        this.f12047O0Oo0O0Oo0 = viewOnTouchListenerC4968oOooooOooo;
        this.f12045O0O0oO0O0o = new com.google.android.exoplayer2.video.spherical.oOooOoOooO(((WindowManager) AbstractC6466oOooOoOooO.m17693O000oO000o((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), viewOnTouchListenerC4968oOooooOooo, oooooooooo);
        this.f12051O0o0oO0o0o = true;
        setEGLContextClientVersion(2);
        setRenderer(oooooooooo);
        setOnTouchListener(viewOnTouchListenerC4968oOooooOooo);
    }
}
