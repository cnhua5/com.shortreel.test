package com.google.android.exoplayer2.util;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.opengl.Matrix;
import androidx.work.Data;
import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public abstract class GlUtil {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final int[] f11997oOooOoOooO = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final int[] f11998oOooooOooo = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int[] f11996oOoOoOoO = {12344};

    public static final class GlException extends Exception {
        public GlException(String str) {
            super(str);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static FloatBuffer m10127O000oO000o(float[] fArr) {
        return (FloatBuffer) m10133oOOoooOOoo(fArr.length).put(fArr).flip();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m10128O00ooO00oo() throws GlException {
        int iM10129O0O0oO0O0o = m10129O0O0oO0O0o();
        m10135oOooOoOooO(36197, iM10129O0O0oO0O0o);
        return iM10129O0O0oO0O0o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m10129O0O0oO0O0o() throws GlException {
        m10134oOoOoOoO(!AbstractC6462OooOoOooOo.m17674oOoOoOoO(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT), "No current context");
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m10136oOooooOooo();
        return iArr[0];
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean m10130O0OOoO0OOo(Context context) {
        String strEglQueryString;
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i < 24) {
            return false;
        }
        if (i >= 26 || !(Constants.REFERRER_API_SAMSUNG.equals(AbstractC6462OooOoOooOo.f17701oOoOoOoO) || "XT1650".equals(AbstractC6462OooOoOooOo.f17700oOOoooOOoo))) {
            return (i >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content");
        }
        return false;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m10131O0Oo0O0Oo0() {
        String strEglQueryString;
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 17 && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_KHR_surfaceless_context");
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static void m10132O0OooO0Ooo(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static FloatBuffer m10133oOOoooOOoo(int i) {
        return ByteBuffer.allocateDirect(i * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m10134oOoOoOoO(boolean z, String str) throws GlException {
        if (!z) {
            throw new GlException(str);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m10135oOooOoOooO(int i, int i2) throws GlException {
        GLES20.glBindTexture(i, i2);
        m10136oOooooOooo();
        GLES20.glTexParameteri(i, Data.MAX_DATA_BYTES, 9729);
        m10136oOooooOooo();
        GLES20.glTexParameteri(i, 10241, 9729);
        m10136oOooooOooo();
        GLES20.glTexParameteri(i, 10242, 33071);
        m10136oOooooOooo();
        GLES20.glTexParameteri(i, 10243, 33071);
        m10136oOooooOooo();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m10136oOooooOooo() throws GlException {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z) {
                sb.append('\n');
            }
            sb.append("glError: ");
            sb.append(GLU.gluErrorString(iGlGetError));
            z = true;
        }
        if (z) {
            throw new GlException(sb.toString());
        }
    }
}
