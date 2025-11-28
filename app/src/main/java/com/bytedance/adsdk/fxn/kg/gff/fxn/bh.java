package com.bytedance.adsdk.fxn.kg.gff.fxn;

import java.util.Deque;

/* loaded from: classes3.dex */
public abstract class bh {
    public char fxn(int i, String str) {
        if (i >= str.length()) {
            return (char) 26;
        }
        return str.charAt(i);
    }

    public abstract int fxn(String str, int i, Deque<com.bytedance.adsdk.fxn.kg.kg.fxn> deque, com.bytedance.adsdk.fxn.kg.gff.fxn fxnVar);

    public int kg(int i, String str) {
        while (com.bytedance.adsdk.fxn.kg.rb.fxn.fxn(fxn(i, str))) {
            i++;
        }
        return i;
    }
}
