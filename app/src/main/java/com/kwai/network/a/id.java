package com.kwai.network.a;

import android.opengl.GLES10;

/* loaded from: classes6.dex */
public final class id {
    public static pc a;

    static {
        int[] iArr = new int[1];
        GLES10.glGetIntegerv(3379, iArr, 0);
        int iMax = Math.max(iArr[0], 2048);
        a = new pc(iMax, iMax);
    }

    public static int a(pc pcVar, pc pcVar2, sc scVar, boolean z) {
        int iMax;
        int i = pcVar.a;
        int i2 = pcVar.b;
        int i3 = pcVar2.a;
        int i4 = pcVar2.b;
        int iOrdinal = scVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                iMax = 1;
            } else if (z) {
                int i5 = i / 2;
                int i6 = i2 / 2;
                iMax = 1;
                while (i5 / iMax > i3 && i6 / iMax > i4) {
                    iMax *= 2;
                }
            } else {
                iMax = Math.min(i / i3, i2 / i4);
            }
        } else if (z) {
            int i7 = i / 2;
            int i8 = i2 / 2;
            iMax = 1;
            while (true) {
                if (i7 / iMax <= i3 && i8 / iMax <= i4) {
                    break;
                }
                iMax *= 2;
            }
        } else {
            iMax = Math.max(i / i3, i2 / i4);
        }
        int i9 = iMax >= 1 ? iMax : 1;
        pc pcVar3 = a;
        int i10 = pcVar3.a;
        int i11 = pcVar3.b;
        while (true) {
            if (i / i9 <= i10 && i2 / i9 <= i11) {
                return i9;
            }
            i9 = z ? i9 * 2 : i9 + 1;
        }
    }

    public static float b(pc pcVar, pc pcVar2, sc scVar, boolean z) {
        int i = pcVar.a;
        int i2 = pcVar.b;
        int i3 = pcVar2.a;
        int i4 = pcVar2.b;
        float f = i;
        float f2 = f / i3;
        float f3 = i2;
        float f4 = f3 / i4;
        if ((scVar != sc.FIT_INSIDE || f2 < f4) && (scVar != sc.CROP || f2 >= f4)) {
            i3 = (int) (f / f4);
        } else {
            i4 = (int) (f3 / f2);
        }
        if ((z || i3 >= i || i4 >= i2) && (!z || i3 == i || i4 == i2)) {
            return 1.0f;
        }
        return i3 / f;
    }

    public static int a(pc pcVar) {
        int i = pcVar.a;
        int i2 = pcVar.b;
        pc pcVar2 = a;
        return Math.max((int) Math.ceil(i / pcVar2.a), (int) Math.ceil(i2 / pcVar2.b));
    }

    public static pc a(cd cdVar, pc pcVar) {
        int iE = cdVar.e();
        if (iE <= 0) {
            iE = pcVar.a;
        }
        int iF = cdVar.f();
        if (iF <= 0) {
            iF = pcVar.b;
        }
        return new pc(iE, iF);
    }
}
