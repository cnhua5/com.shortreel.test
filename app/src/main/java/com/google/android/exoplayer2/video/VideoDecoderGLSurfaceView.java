package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.Nullable;
import com.airbnb.lottie.O0ooO0oo;
import com.google.android.exoplayer2.util.C4965oOooooOooo;
import com.google.android.exoplayer2.util.GlUtil;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p039O0ooOO0ooO.O0Oo0O0Oo0;
import p184o00Oo00O.O0OOoO0OOo;

/* loaded from: classes4.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements O0OOoO0OOo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOooOoOooO f12028oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements GLSurfaceView.Renderer {

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public static final float[] f12029O0o0oO0o0o = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
        public static final float[] f12030O0oO0O0oO0 = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
        public static final float[] f12031O0oOOO0oOO = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
        public static final String[] f12032O0oOoO0oOo = {"y_tex", "u_tex", "v_tex"};

        /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
        public static final FloatBuffer f12033O0oo0O0oo0 = GlUtil.m10127O000oO000o(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final int[] f12034O000oO000o = new int[3];

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final int[] f12035O00ooO00oo = new int[3];

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final int[] f12036O0O0oO0O0o = new int[3];

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final int[] f12037O0OOoO0OOo = new int[3];

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final AtomicReference f12038O0Oo0O0Oo0 = new AtomicReference();

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final FloatBuffer[] f12039O0OooO0Ooo = new FloatBuffer[3];

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public C4965oOooooOooo f12040O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public int f12041O0o0OO0o0O;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final GLSurfaceView f12042oOOoooOOoo;

        public oOooOoOooO(GLSurfaceView gLSurfaceView) {
            this.f12042oOOoooOOoo = gLSurfaceView;
            for (int i = 0; i < 3; i++) {
                int[] iArr = this.f12036O0O0oO0O0o;
                this.f12037O0OOoO0OOo[i] = -1;
                iArr[i] = -1;
            }
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m10165oOooOoOooO(O0Oo0O0Oo0 o0Oo0O0Oo0) {
            O0ooO0oo.m6003oOooOoOooO(this.f12038O0Oo0O0Oo0.getAndSet(o0Oo0O0Oo0));
            this.f12042oOOoooOOoo.requestRender();
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final void m10166oOooooOooo() {
            try {
                GLES20.glGenTextures(3, this.f12034O000oO000o, 0);
                for (int i = 0; i < 3; i++) {
                    GLES20.glUniform1i(this.f12040O0o00O0o00.m10155O0OooO0Ooo(f12032O0oOoO0oOo[i]), i);
                    GLES20.glActiveTexture(33984 + i);
                    GlUtil.m10135oOooOoOooO(3553, this.f12034O000oO000o[i]);
                }
                GlUtil.m10136oOooooOooo();
            } catch (GlUtil.GlException e) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures", e);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            O0ooO0oo.m6003oOooOoOooO(this.f12038O0Oo0O0Oo0.getAndSet(null));
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            try {
                C4965oOooooOooo c4965oOooooOooo = new C4965oOooooOooo("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
                this.f12040O0o00O0o00 = c4965oOooooOooo;
                GLES20.glVertexAttribPointer(c4965oOooooOooo.m10153O000oO000o("in_pos"), 2, 5126, false, 0, (Buffer) f12033O0oo0O0oo0);
                this.f12035O00ooO00oo[0] = this.f12040O0o00O0o00.m10153O000oO000o("in_tc_y");
                this.f12035O00ooO00oo[1] = this.f12040O0o00O0o00.m10153O000oO000o("in_tc_u");
                this.f12035O00ooO00oo[2] = this.f12040O0o00O0o00.m10153O000oO000o("in_tc_v");
                this.f12041O0o0OO0o0O = this.f12040O0o00O0o00.m10155O0OooO0Ooo("mColorConversion");
                GlUtil.m10136oOooooOooo();
                m10166oOooooOooo();
                GlUtil.m10136oOooooOooo();
            } catch (GlUtil.GlException e) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e);
            }
        }
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    public void setOutputBuffer(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        this.f12028oOOoooOOoo.m10165oOooOoOooO(o0Oo0O0Oo0);
    }

    public VideoDecoderGLSurfaceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        oOooOoOooO oooooooooo = new oOooOoOooO(this);
        this.f12028oOOoooOOoo = oooooooooo;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(oooooooooo);
        setRenderMode(0);
    }

    @Deprecated
    public O0OOoO0OOo getVideoDecoderOutputBufferRenderer() {
        return this;
    }
}
