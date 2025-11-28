package p239oO00oO00;

import android.opengl.GLES20;
import android.util.Log;
import com.google.android.exoplayer2.util.C4965oOooooOooo;
import com.google.android.exoplayer2.util.GlUtil;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import p239oO00oO00.oOOoooOOoo;

/* renamed from: oO00ɟoO00ගɟ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O00ooO00oo {

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final float[] f17792O0OooO0Ooo = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final float[] f17793O0o00O0o00 = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final float[] f17794O0o0OO0o0O = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final float[] f17795O0o0oO0o0o = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final float[] f17796O0oO0O0oO0 = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f17797O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f17798O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f17799O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f17800O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f17801O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public C4965oOooooOooo f17802oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public oOooOoOooO f17803oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f17804oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public oOooOoOooO f17805oOooooOooo;

    /* renamed from: oO00ɟoO00ගɟ.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f17806oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final FloatBuffer f17807oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f17808oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final FloatBuffer f17809oOooooOooo;

        public oOooOoOooO(oOOoooOOoo.C6477oOooooOooo c6477oOooooOooo) {
            this.f17808oOooOoOooO = c6477oOooooOooo.m17815oOooOoOooO();
            this.f17809oOooooOooo = GlUtil.m10127O000oO000o(c6477oOooooOooo.f17833oOoOoOoO);
            this.f17807oOoOoOoO = GlUtil.m10127O000oO000o(c6477oOooooOooo.f17832oOOoooOOoo);
            int i = c6477oOooooOooo.f17835oOooooOooo;
            if (i == 1) {
                this.f17806oOOoooOOoo = 5;
            } else if (i != 2) {
                this.f17806oOOoooOOoo = 4;
            } else {
                this.f17806oOOoooOOoo = 6;
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m17798oOoOoOoO(oOOoooOOoo oooooooooo) {
        oOOoooOOoo.oOooOoOooO oooooooooo2 = oooooooooo.f17829oOooOoOooO;
        oOOoooOOoo.oOooOoOooO oooooooooo3 = oooooooooo.f17830oOooooOooo;
        return oooooooooo2.m17814oOooooOooo() == 1 && oooooooooo2.m17813oOooOoOooO(0).f17834oOooOoOooO == 0 && oooooooooo3.m17814oOooooOooo() == 1 && oooooooooo3.m17813oOooOoOooO(0).f17834oOooOoOooO == 0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m17799oOOoooOOoo(oOOoooOOoo oooooooooo) {
        if (m17798oOoOoOoO(oooooooooo)) {
            this.f17804oOooOoOooO = oooooooooo.f17828oOoOoOoO;
            oOooOoOooO oooooooooo2 = new oOooOoOooO(oooooooooo.f17829oOooOoOooO.m17813oOooOoOooO(0));
            this.f17805oOooooOooo = oooooooooo2;
            if (!oooooooooo.f17827oOOoooOOoo) {
                oooooooooo2 = new oOooOoOooO(oooooooooo.f17830oOooooOooo.m17813oOooOoOooO(0));
            }
            this.f17803oOoOoOoO = oooooooooo2;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m17800oOooOoOooO(int i, float[] fArr, boolean z) {
        oOooOoOooO oooooooooo = z ? this.f17803oOoOoOoO : this.f17805oOooooOooo;
        if (oooooooooo == null) {
            return;
        }
        int i2 = this.f17804oOooOoOooO;
        GLES20.glUniformMatrix3fv(this.f17798O00ooO00oo, 1, false, i2 == 1 ? z ? f17794O0o0OO0o0O : f17793O0o00O0o00 : i2 == 2 ? z ? f17796O0oO0O0oO0 : f17795O0o0oO0o0o : f17792O0OooO0Ooo, 0);
        GLES20.glUniformMatrix4fv(this.f17797O000oO000o, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        GLES20.glUniform1i(this.f17801O0Oo0O0Oo0, 0);
        try {
            GlUtil.m10136oOooooOooo();
        } catch (GlUtil.GlException e) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e);
        }
        GLES20.glVertexAttribPointer(this.f17799O0O0oO0O0o, 3, 5126, false, 12, (Buffer) oooooooooo.f17809oOooooOooo);
        try {
            GlUtil.m10136oOooooOooo();
        } catch (GlUtil.GlException e2) {
            Log.e("ProjectionRenderer", "Failed to load position data", e2);
        }
        GLES20.glVertexAttribPointer(this.f17800O0OOoO0OOo, 2, 5126, false, 8, (Buffer) oooooooooo.f17807oOoOoOoO);
        try {
            GlUtil.m10136oOooooOooo();
        } catch (GlUtil.GlException e3) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e3);
        }
        GLES20.glDrawArrays(oooooooooo.f17806oOOoooOOoo, 0, oooooooooo.f17808oOooOoOooO);
        try {
            GlUtil.m10136oOooooOooo();
        } catch (GlUtil.GlException e4) {
            Log.e("ProjectionRenderer", "Failed to render", e4);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m17801oOooooOooo() {
        try {
            C4965oOooooOooo c4965oOooooOooo = new C4965oOooooOooo("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f17802oOOoooOOoo = c4965oOooooOooo;
            this.f17797O000oO000o = c4965oOooooOooo.m10155O0OooO0Ooo("uMvpMatrix");
            this.f17798O00ooO00oo = this.f17802oOOoooOOoo.m10155O0OooO0Ooo("uTexMatrix");
            this.f17799O0O0oO0O0o = this.f17802oOOoooOOoo.m10153O000oO000o("aPosition");
            this.f17800O0OOoO0OOo = this.f17802oOOoooOOoo.m10153O000oO000o("aTexCoords");
            this.f17801O0Oo0O0Oo0 = this.f17802oOOoooOOoo.m10155O0OooO0Ooo("uTexture");
        } catch (GlUtil.GlException e) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e);
        }
    }
}
