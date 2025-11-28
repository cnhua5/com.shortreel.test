package com.google.android.exoplayer2.util;

import android.opengl.GLES20;
import com.google.android.exoplayer2.util.GlUtil;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4965oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Map f12006O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Map f12007oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C0278oOooooOooo[] f12008oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f12009oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO[] f12010oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.util.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f12011oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f12012oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f12013oOooooOooo;

        public oOooOoOooO(String str, int i, int i2) {
            this.f12012oOooOoOooO = str;
            this.f12013oOooooOooo = i;
            this.f12011oOoOoOoO = i2;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static oOooOoOooO m10156oOooOoOooO(int i, int i2) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i, 35722, iArr, 0);
            int i3 = iArr[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveAttrib(i, i2, i3, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, C4965oOooooOooo.m10147O0OOoO0OOo(bArr));
            return new oOooOoOooO(str, i2, C4965oOooooOooo.m10146O00ooO00oo(i, str));
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
    public static final class C0278oOooooOooo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final float[] f12014oOOoooOOoo = new float[16];

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f12015oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f12016oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f12017oOooooOooo;

        public C0278oOooooOooo(String str, int i, int i2) {
            this.f12016oOooOoOooO = str;
            this.f12017oOooooOooo = i;
            this.f12015oOoOoOoO = i2;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static C0278oOooooOooo m10157oOooOoOooO(int i, int i2) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i3 = iArr[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveUniform(i, i2, i3, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, C4965oOooooOooo.m10147O0OOoO0OOo(bArr));
            return new C0278oOooooOooo(str, C4965oOooooOooo.m10148O0Oo0O0Oo0(i, str), iArr2[0]);
        }
    }

    public C4965oOooooOooo(String str, String str2) throws GlUtil.GlException {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f12009oOooOoOooO = iGlCreateProgram;
        GlUtil.m10136oOooooOooo();
        m10149oOOoooOOoo(iGlCreateProgram, 35633, str);
        m10149oOOoooOOoo(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GlUtil.m10134oOoOoOoO(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f12007oOOoooOOoo = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f12010oOooooOooo = new oOooOoOooO[iArr2[0]];
        for (int i = 0; i < iArr2[0]; i++) {
            oOooOoOooO ooooooooooM10156oOooOoOooO = oOooOoOooO.m10156oOooOoOooO(this.f12009oOooOoOooO, i);
            this.f12010oOooooOooo[i] = ooooooooooM10156oOooOoOooO;
            this.f12007oOOoooOOoo.put(ooooooooooM10156oOooOoOooO.f12012oOooOoOooO, ooooooooooM10156oOooOoOooO);
        }
        this.f12006O000oO000o = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f12009oOooOoOooO, 35718, iArr3, 0);
        this.f12008oOoOoOoO = new C0278oOooooOooo[iArr3[0]];
        for (int i2 = 0; i2 < iArr3[0]; i2++) {
            C0278oOooooOooo c0278oOooooOoooM10157oOooOoOooO = C0278oOooooOooo.m10157oOooOoOooO(this.f12009oOooOoOooO, i2);
            this.f12008oOoOoOoO[i2] = c0278oOooooOoooM10157oOooOoOooO;
            this.f12006O000oO000o.put(c0278oOooooOoooM10157oOooOoOooO.f12016oOooOoOooO, c0278oOooooOoooM10157oOooOoOooO);
        }
        GlUtil.m10136oOooooOooo();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m10146O00ooO00oo(int i, String str) {
        return GLES20.glGetAttribLocation(i, str);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static int m10147O0OOoO0OOo(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] == 0) {
                return i;
            }
        }
        return bArr.length;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static int m10148O0Oo0O0Oo0(int i, String str) {
        return GLES20.glGetUniformLocation(i, str);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m10149oOOoooOOoo(int i, int i2, String str) throws GlUtil.GlException {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        GlUtil.m10134oOoOoOoO(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: " + str);
        GLES20.glAttachShader(i, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        GlUtil.m10136oOooooOooo();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int m10153O000oO000o(String str) throws GlUtil.GlException {
        int iM10154O0O0oO0O0o = m10154O0O0oO0O0o(str);
        GLES20.glEnableVertexAttribArray(iM10154O0O0oO0O0o);
        GlUtil.m10136oOooooOooo();
        return iM10154O0O0oO0O0o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int m10154O0O0oO0O0o(String str) {
        return m10146O00ooO00oo(this.f12009oOooOoOooO, str);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int m10155O0OooO0Ooo(String str) {
        return m10148O0Oo0O0Oo0(this.f12009oOooOoOooO, str);
    }
}
