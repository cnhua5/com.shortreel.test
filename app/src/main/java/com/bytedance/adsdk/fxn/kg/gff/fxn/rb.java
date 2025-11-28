package com.bytedance.adsdk.fxn.kg.gff.fxn;

import java.util.Deque;

/* loaded from: classes3.dex */
public class rb extends bh {
    @Override // com.bytedance.adsdk.fxn.kg.gff.fxn.bh
    public int fxn(String str, int i, Deque<com.bytedance.adsdk.fxn.kg.kg.fxn> deque, com.bytedance.adsdk.fxn.kg.gff.fxn fxnVar) {
        char cFxn;
        int i2 = i;
        while (true) {
            cFxn = fxn(i2, str);
            if (!com.bytedance.adsdk.fxn.kg.rb.fxn.kg(cFxn) && !com.bytedance.adsdk.fxn.kg.rb.fxn.gff(cFxn)) {
                break;
            }
            i2++;
        }
        if (cFxn != '(') {
            return fxnVar.fxn(str, i, deque);
        }
        deque.push(new com.bytedance.adsdk.fxn.kg.kg.fxn.hie(str.substring(i, i2)));
        return i2 + 1;
    }
}
