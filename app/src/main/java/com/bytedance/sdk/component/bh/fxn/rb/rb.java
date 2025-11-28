package com.bytedance.sdk.component.bh.fxn.rb;

import java.util.UUID;

/* loaded from: classes3.dex */
public abstract class rb implements Comparable<rb>, Runnable {
    private String gff;
    private int fxn = 5;
    private String kg = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    public rb(String str) {
        this.gff = str;
    }

    public void fxn(int i) {
        this.fxn = i;
    }

    public int fxn() {
        return this.fxn;
    }

    @Override // java.lang.Comparable
    /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
    public int compareTo(rb rbVar) {
        if (fxn() < rbVar.fxn()) {
            return 1;
        }
        return fxn() >= rbVar.fxn() ? -1 : 0;
    }
}
