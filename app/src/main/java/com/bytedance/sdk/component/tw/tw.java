package com.bytedance.sdk.component.tw;

/* loaded from: classes3.dex */
public abstract class tw implements Comparable<tw>, Runnable {
    private int fxn;
    private String kg;

    public tw(String str, int i) {
        this.fxn = 0;
        this.fxn = i == 0 ? 5 : i;
        this.kg = str;
    }

    public String getName() {
        return this.kg;
    }

    public int getPriority() {
        return this.fxn;
    }

    public void setPriority(int i) {
        this.fxn = i;
    }

    @Override // java.lang.Comparable
    public int compareTo(tw twVar) {
        if (getPriority() < twVar.getPriority()) {
            return 1;
        }
        return getPriority() >= twVar.getPriority() ? -1 : 0;
    }

    public tw(String str) {
        this.fxn = 5;
        this.kg = str;
    }
}
