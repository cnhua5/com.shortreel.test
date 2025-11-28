package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.yj;

/* loaded from: classes6.dex */
public class ak extends yj {
    @Override // com.kwai.network.a.yj
    public int a() {
        return 1;
    }

    @Override // com.kwai.network.a.yj
    @NonNull
    public yj.a a(@NonNull tl tlVar, @NonNull tl tlVar2) {
        ol olVar;
        tl tlVar3 = new tl();
        int i = tlVar2.a;
        int i2 = tlVar.a;
        float f = (i * 1.0f) / i2;
        int i3 = tlVar2.b;
        int i4 = tlVar.b;
        float f2 = (i3 * 1.0f) / i4;
        if (f > 1.0f && f2 > 1.0f) {
            tlVar3.a = i;
            tlVar3.b = i3;
            olVar = new ol((tlVar.a - i) / 2, (tlVar.b - i3) / 2);
        } else if (f < f2) {
            tlVar3.a = i2;
            int i5 = (int) (i3 / f);
            tlVar3.b = i5;
            olVar = new ol(0, (tlVar.b - i5) / 2);
        } else {
            int i6 = (int) (i / f2);
            tlVar3.a = i6;
            tlVar3.b = i4;
            olVar = new ol((tlVar.a - i6) / 2, 0);
        }
        return new yj.a(tlVar3, olVar);
    }
}
