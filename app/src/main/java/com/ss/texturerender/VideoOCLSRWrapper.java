package com.ss.texturerender;

import android.os.Bundle;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class VideoOCLSRWrapper extends VideoOCLSRBaseWrapper {
    private static final int HEIGHT_DEFAULT = 720;
    private static final String VIDEO_OCLSR_CLASS_NAME = "com.ss.lens.algorithm.VideoOCLSR";
    private static final int WIDTH_DEFAULT = 1440;
    private int mTexType;
    private Object mSRObject = null;
    private Method mInitMethod = null;
    private Method mInitMethodMax = null;
    private Method mInitMethodMaxMalisync = null;
    private Method mInitWithLicenseMethod = null;
    private Method mProcessOesMethod = null;
    private Method mProcessMethod = null;
    private Method mGetOutputMethod = null;
    private Method mReleaseMethod = null;

    public VideoOCLSRWrapper(int i) {
        this.mTexType = i;
        TextureRenderLog.i(i, this.LOG_TAG, "new VideoOCLSRWrapper");
        _initObjAndMethod();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void _initObjAndMethod() {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoOCLSRWrapper._initObjAndMethod():void");
    }

    private Object _invokeMethod(Method method, Object obj, Object... objArr) {
        if (method == null || obj == null) {
            return null;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (Exception e) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, e.toString());
            return null;
        }
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int GetVideoOclSrOutput() {
        if (this.mSRObject == null || this.mGetOutputMethod == null) {
            _initObjAndMethod();
        }
        Object obj_invokeMethod = _invokeMethod(this.mGetOutputMethod, this.mSRObject, new Object[0]);
        if (obj_invokeMethod == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoAsyncOclSr(String str, int i, boolean z, boolean z2, int i2, int i3, String str2, int i4, int i5, int i6, String str3, String str4, Bundle bundle) {
        return InitVideoOclSr(str, i, z, i2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean InitVideoOclSr(java.lang.String r10, int r11, boolean r12, java.lang.String r13, int r14, int r15, int r16, java.lang.String r17, java.lang.String r18) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.mSRObject
            if (r0 == 0) goto L8
            java.lang.reflect.Method r0 = r9.mInitWithLicenseMethod
            if (r0 != 0) goto Lb
        L8:
            r9._initObjAndMethod()
        Lb:
            java.lang.Object r0 = r9.mSRObject
            if (r0 == 0) goto L65
            java.lang.reflect.Method r1 = r9.mInitWithLicenseMethod
            if (r1 == 0) goto L50
            int r0 = r9.mTexType
            java.lang.String r1 = r9.LOG_TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "mInitWithLicenseMethod "
            r2.append(r3)
            r2.append(r13)
            java.lang.String r2 = r2.toString()
            com.ss.texturerender.TextureRenderLog.i(r0, r1, r2)
            java.lang.reflect.Method r0 = r9.mInitWithLicenseMethod
            java.lang.Object r1 = r9.mSRObject
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r12)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r11 = 720(0x2d0, float:1.009E-42)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r11)
            r11 = 1440(0x5a0, float:2.018E-42)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r11)
            r2 = r10
            r6 = r13
            java.lang.Object[] r10 = new java.lang.Object[]{r2, r3, r4, r5, r6, r7, r8}
            java.lang.Object r10 = r9._invokeMethod(r0, r1, r10)
            goto L66
        L50:
            java.lang.reflect.Method r13 = r9.mInitMethod
            if (r13 == 0) goto L65
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r11, r12}
            java.lang.Object r10 = r9._invokeMethod(r13, r0, r10)
            goto L66
        L65:
            r10 = 0
        L66:
            if (r10 == 0) goto L72
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L72
            r10 = 1
            return r10
        L72:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoOCLSRWrapper.InitVideoOclSr(java.lang.String, int, boolean, java.lang.String, int, int, int, java.lang.String, java.lang.String):boolean");
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public void ReleaseVideoOclSr() {
        Method method;
        Object obj = this.mSRObject;
        if (obj != null && (method = this.mReleaseMethod) != null) {
            _invokeMethod(method, obj, new Object[0]);
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "ReleaseVideoOclSr");
        }
        this.mSRObject = null;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrOesProcess(int i, int i2, int i3, float[] fArr, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, int i10, Bundle bundle) {
        if (this.mSRObject == null || this.mProcessOesMethod == null) {
            _initObjAndMethod();
        }
        Object obj_invokeMethod = _invokeMethod(this.mProcessOesMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fArr, Boolean.valueOf(z));
        if (obj_invokeMethod != null) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "lensTextureProcess sucess");
        }
        if (obj_invokeMethod == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrProcess(int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, int i10, Bundle bundle) {
        if (this.mSRObject == null || this.mProcessMethod == null) {
            _initObjAndMethod();
        }
        Object obj_invokeMethod = _invokeMethod(this.mProcessMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z));
        if (obj_invokeMethod != null) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "lensTextureProcess sucess");
        }
        if (obj_invokeMethod == null) {
            return -1;
        }
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean glSrInit(String str, int i, boolean z, int i2, int i3) {
        return InitVideoOclSr(str, i, z, i3, i2);
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i, boolean z, int i2, int i3) {
        if (this.mSRObject == null || this.mInitMethodMax == null) {
            _initObjAndMethod();
        }
        Object obj_invokeMethod = _invokeMethod(this.mInitMethodMax, this.mSRObject, str, Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2), Integer.valueOf(i3));
        return obj_invokeMethod != null && ((Boolean) obj_invokeMethod).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c2  */
    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean InitVideoOclSr(java.lang.String r1, int r2, boolean r3, boolean r4, int r5, int r6, java.lang.String r7, int r8, int r9, int r10, java.lang.String r11, java.lang.String r12) {
        /*
            r0 = this;
            java.lang.Object r8 = r0.mSRObject
            if (r8 == 0) goto L8
            java.lang.reflect.Method r8 = r0.mInitWithLicenseMethod
            if (r8 != 0) goto Lb
        L8:
            r0._initObjAndMethod()
        Lb:
            java.lang.Object r8 = r0.mSRObject
            if (r8 == 0) goto Lc2
            java.lang.reflect.Method r9 = r0.mInitWithLicenseMethod
            if (r9 == 0) goto L4f
            int r8 = r0.mTexType
            java.lang.String r9 = r0.LOG_TAG
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "mInitWithLicenseMethod "
            r10.append(r11)
            r10.append(r7)
            java.lang.String r10 = r10.toString()
            com.ss.texturerender.TextureRenderLog.i(r8, r9, r10)
            java.lang.reflect.Method r8 = r0.mInitWithLicenseMethod
            java.lang.Object r9 = r0.mSRObject
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r10 = r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r5 = r7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7}
            java.lang.Object r1 = r0._invokeMethod(r8, r9, r1)
            goto Lc3
        L4f:
            r10 = r6
            java.lang.reflect.Method r9 = r0.mInitMethodMaxMalisync
            if (r9 == 0) goto L75
            r6 = r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r2 = r4
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r6)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            r5 = r2
            r2 = r1
            java.lang.Object[] r1 = new java.lang.Object[]{r2, r3, r4, r5, r6, r7}
            java.lang.Object r1 = r0._invokeMethod(r9, r8, r1)
            goto Lc3
        L75:
            r6 = r3
            java.lang.reflect.Method r3 = r0.mInitMethodMax
            if (r3 == 0) goto La0
            int r3 = r0.mTexType
            java.lang.String r4 = r0.LOG_TAG
            java.lang.String r7 = "mInitMethodMaxMalisync null, use mInitMethodMax"
            com.ss.texturerender.TextureRenderLog.i(r3, r4, r7)
            java.lang.reflect.Method r3 = r0.mInitMethodMax
            java.lang.Object r4 = r0.mSRObject
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r6, r5, r7}
            java.lang.Object r1 = r0._invokeMethod(r3, r4, r1)
            goto Lc3
        La0:
            java.lang.reflect.Method r3 = r0.mInitMethod
            if (r3 == 0) goto Lc2
            int r3 = r0.mTexType
            java.lang.String r4 = r0.LOG_TAG
            java.lang.String r5 = "mInitMethodMaxMalisync/mInitMethodMax null,use mInitMethod"
            com.ss.texturerender.TextureRenderLog.i(r3, r4, r5)
            java.lang.reflect.Method r3 = r0.mInitMethod
            java.lang.Object r4 = r0.mSRObject
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r6)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r5}
            java.lang.Object r1 = r0._invokeMethod(r3, r4, r1)
            goto Lc3
        Lc2:
            r1 = 0
        Lc3:
            if (r1 == 0) goto Lcf
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Lcf
            r1 = 1
            return r1
        Lcf:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoOCLSRWrapper.InitVideoOclSr(java.lang.String, int, boolean, boolean, int, int, java.lang.String, int, int, int, java.lang.String, java.lang.String):boolean");
    }
}
