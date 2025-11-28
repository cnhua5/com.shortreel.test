package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.foundation.tools.FastKV;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes6.dex */
class y0 implements FastKV.b<Set<String>> {
    static final y0 a = new y0();

    private y0() {
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<String> a(byte[] bArr, int i, int i2) {
        int i3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i2 > 0) {
            a0 a0Var = new a0(bArr, i);
            int i4 = i + i2;
            while (true) {
                i3 = a0Var.b;
                if (i3 >= i4) {
                    break;
                }
                linkedHashSet.add(a0Var.e(a0Var.g()));
            }
            if (i3 != i4) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    public byte[] a(Set<String> set) {
        if (set.isEmpty()) {
            return new byte[0];
        }
        int size = set.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int iF = 0;
        int i = 0;
        for (String str : set) {
            if (str == null) {
                iF += 5;
                iArr[i] = -1;
            } else {
                int iB = a0.b(str);
                strArr[i] = str;
                iArr[i] = iB;
                iF += a0.f(iB) + iB;
            }
            i++;
        }
        a0 a0Var = new a0(iF);
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = iArr[i2];
            a0Var.h(i3);
            if (i3 >= 0) {
                a0Var.c(strArr[i2]);
            }
        }
        return a0Var.a;
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    public String a() {
        return "StringSet";
    }
}
