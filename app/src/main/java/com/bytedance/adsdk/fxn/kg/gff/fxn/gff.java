package com.bytedance.adsdk.fxn.kg.gff.fxn;

import com.bytedance.adsdk.fxn.kg.kg.fxn.iwp;
import java.util.Deque;

/* loaded from: classes3.dex */
public class gff extends bh {
    @Override // com.bytedance.adsdk.fxn.kg.gff.fxn.bh
    public int fxn(String str, int i, Deque<com.bytedance.adsdk.fxn.kg.kg.fxn> deque, com.bytedance.adsdk.fxn.kg.gff.fxn fxnVar) {
        char cFxn = fxn(i, str);
        return (com.bytedance.adsdk.fxn.kg.rb.fxn.kg(cFxn) || cFxn == '$') ? fxn(str, i, deque) : fxnVar.fxn(str, i, deque);
    }

    private int fxn(String str, int i, Deque<com.bytedance.adsdk.fxn.kg.kg.fxn> deque) {
        int i2;
        int i3 = 0;
        while (true) {
            i2 = i3 + i;
            char cFxn = fxn(i2, str);
            if (!com.bytedance.adsdk.fxn.kg.rb.fxn.kg(cFxn) && !com.bytedance.adsdk.fxn.kg.rb.fxn.gff(cFxn) && '.' != cFxn && '[' != cFxn && ']' != cFxn && '_' != cFxn && '-' != cFxn && '$' != cFxn) {
                break;
            }
            i3++;
        }
        String strSubstring = str.substring(i, i2);
        if (com.bytedance.adsdk.fxn.kg.hm.fxn.fxn(strSubstring) != null) {
            deque.push(new com.bytedance.adsdk.fxn.kg.kg.fxn.sg(strSubstring));
            return i2;
        }
        deque.push(new iwp(strSubstring));
        return i2;
    }
}
