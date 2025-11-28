package com.bytedance.sdk.component.sg.gff;

/* loaded from: classes3.dex */
public class gff {
    private fxn fxn;
    private kg kg;

    public enum fxn {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    /* renamed from: com.bytedance.sdk.component.sg.gff.gff$gff */
    public static class C0165gff {
        private static final gff fxn = new gff();
    }

    public interface kg {
    }

    public /* synthetic */ gff(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static void fxn(fxn fxnVar) {
        synchronized (gff.class) {
            C0165gff.fxn.fxn = fxnVar;
        }
    }

    private gff() {
        this.fxn = fxn.OFF;
        this.kg = new com.bytedance.sdk.component.sg.gff.kg();
    }
}
