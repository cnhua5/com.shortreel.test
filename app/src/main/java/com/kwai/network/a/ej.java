package com.kwai.network.a;

import android.annotation.SuppressLint;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class ej implements bj {
    public Object[] a;
    public final String b;

    public ej(ArrayList<Object> arrayList, String str) {
        this.a = arrayList.toArray(new Object[arrayList.size()]);
        this.b = str;
    }

    @Override // com.kwai.network.a.bj
    @SuppressLint({"MethodCyclomaticComplexity"})
    public Object a(aj ajVar, Object obj) {
        int i;
        Object obj2;
        Object objA;
        Object[] objArr = this.a;
        Object[] objArr2 = new Object[objArr.length];
        int i2 = 0;
        for (Object obj3 : objArr) {
            if (obj3 instanceof dj) {
                dj djVar = (dj) obj3;
                int i3 = djVar.d;
                if (i2 < i3) {
                    throw new IllegalArgumentException("arg error " + djVar + ": " + this.b);
                }
                Object objA2 = null;
                if (i3 == 0) {
                    objA = null;
                } else {
                    if (i3 == 1) {
                        i2--;
                        obj2 = objArr2[i2];
                    } else if (i3 == 2) {
                        objA2 = objArr2[i2 - 1];
                        i2 -= 2;
                        obj2 = objArr2[i2];
                    } else if (djVar == dj.u) {
                        Object objA3 = objArr2[i2 - 1];
                        if (objA3 instanceof mj) {
                            mj mjVar = (mj) objA3;
                            objA3 = mjVar.a(ajVar, mjVar.a);
                        }
                        Object objA4 = objArr2[i2 - 2];
                        if (objA4 instanceof mj) {
                            mj mjVar2 = (mj) objA4;
                            objA4 = mjVar2.a(ajVar, mjVar2.a);
                        }
                        int i4 = i2 - 3;
                        Object objA5 = objArr2[i4];
                        if (objA5 instanceof mj) {
                            mj mjVar3 = (mj) objA5;
                            objA5 = mjVar3.a(ajVar, mjVar3.a);
                        }
                        if (aa.i(objA5)) {
                            objA3 = objA4;
                        }
                        i2 -= 2;
                        objArr2[i4] = objA3;
                    } else {
                        if (!(djVar instanceof cj)) {
                            throw new IllegalArgumentException("argc>2 not supported " + djVar + ", " + this.b);
                        }
                        Object[] objArr3 = new Object[i3];
                        while (i3 > 0) {
                            i3--;
                            i2--;
                            Object obj4 = objArr2[i2];
                            objArr3[i3] = obj4;
                            if (i3 > 0 || (djVar.e & 4) == 0) {
                                if (obj4 instanceof mj) {
                                    mj mjVar4 = (mj) obj4;
                                    objArr3[i3] = mjVar4.a(ajVar, mjVar4.a);
                                }
                            }
                        }
                        Object objA6 = ((cj) djVar).a(ajVar, objArr3);
                        i = i2 + 1;
                        objArr2[i2] = objA6;
                        i2 = i;
                    }
                    Object obj5 = objA2;
                    objA2 = obj2;
                    objA = obj5;
                }
                if ((djVar.e & 4) == 0 && (objA2 instanceof mj)) {
                    mj mjVar5 = (mj) objA2;
                    objA2 = mjVar5.a(ajVar, mjVar5.a);
                }
                if (objA instanceof mj) {
                    mj mjVar6 = (mj) objA;
                    objA = mjVar6.a(ajVar, mjVar6.a);
                }
                Object objA7 = djVar.a(ajVar, objA2, objA);
                i = i2 + 1;
                objArr2[i2] = objA7;
                i2 = i;
            } else {
                objArr2[i2] = obj3;
                i2++;
            }
        }
        if (i2 != 1) {
            throw new IllegalArgumentException("syntax error " + this.b);
        }
        Object obj6 = objArr2[0];
        if (!(obj6 instanceof mj)) {
            return obj6;
        }
        mj mjVar7 = (mj) obj6;
        return mjVar7.a(ajVar, mjVar7.a);
    }

    public String toString() {
        return String.valueOf(this.a);
    }
}
