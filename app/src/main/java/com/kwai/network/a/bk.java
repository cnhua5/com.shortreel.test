package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.yj;

/* loaded from: classes6.dex */
public class bk extends yj {
    @Override // com.kwai.network.a.yj
    public int a() {
        return 2;
    }

    @Override // com.kwai.network.a.yj
    @NonNull
    public yj.a a(@NonNull tl tlVar, @NonNull tl tlVar2) {
        ol olVar;
        tl tlVar3 = new tl();
        int i = tlVar.a;
        int i2 = tlVar.b;
        float f = (i * 1.0f) / i2;
        int i3 = tlVar2.b;
        int i4 = tlVar2.a;
        if (i3 < i4) {
            tlVar3.a = i;
            int i5 = (int) (i3 * ((tlVar.a * 1.0f) / tlVar2.a));
            tlVar3.b = i5;
            olVar = new ol(0, (tlVar.b - i5) / 2);
        } else if (f <= 0.5625f) {
            tlVar3.b = i2;
            int i6 = (int) (i4 * ((tlVar.b * 1.0f) / tlVar2.b));
            tlVar3.a = i6;
            olVar = new ol((tlVar.a - i6) / 2, 0);
        } else {
            tlVar3.a = i;
            int i7 = (int) (i3 * ((tlVar.a * 1.0f) / tlVar2.a));
            tlVar3.b = i7;
            olVar = new ol(0, (tlVar.b - i7) / 2);
        }
        return new yj.a(tlVar3, olVar);
    }
}
