package com.bytedance.sdk.component.tw;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.ckl;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
class kg implements Comparable, Runnable {
    private tw fxn;
    private long gff;
    private Thread hm = null;
    private fxn kg;

    public kg(tw twVar, fxn fxnVar) {
        this.gff = 0L;
        this.fxn = twVar;
        this.kg = fxnVar;
        this.gff = SystemClock.uptimeMillis();
    }

    private void fxn(String str, String str2, long j) {
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof kg) {
            return this.fxn.compareTo(((kg) obj).fxn());
        }
        return 0;
    }

    public boolean equals(Object obj) {
        tw twVar;
        return (obj instanceof kg) && (twVar = this.fxn) != null && twVar.equals(((kg) obj).fxn());
    }

    public int hashCode() {
        return this.fxn.hashCode();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.Runnable
    public void run() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.hm = Thread.currentThread();
        tw twVar = this.fxn;
        if (twVar != null) {
            twVar.run();
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        if (this.kg != null) {
            hm.fxn();
        }
        if (ckl.fxn()) {
            fxn fxnVar = this.kg;
            if (fxnVar != null) {
                fxnVar.fxn();
            }
            tw twVar2 = this.fxn;
            if (twVar2 != null) {
                twVar2.getName();
            }
            String strFxn = this.kg.fxn();
            strFxn.getClass();
            char c = 65535;
            switch (strFxn.hashCode()) {
                case 3107:
                    if (strFxn.equals("ad")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3366:
                    if (strFxn.equals("io")) {
                        c = 1;
                        break;
                    }
                    break;
                case 107332:
                    if (strFxn.equals("log")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3237136:
                    if (strFxn.equals("init")) {
                        c = 3;
                        break;
                    }
                    break;
                case 212371911:
                    if (strFxn.equals("computation")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            String name = AbstractJsonLexerKt.NULL;
            switch (c) {
                case 0:
                case 3:
                    if (jUptimeMillis2 > 2000) {
                        fxn fxnVar2 = this.kg;
                        String strFxn2 = fxnVar2 != null ? fxnVar2.fxn() : AbstractJsonLexerKt.NULL;
                        tw twVar3 = this.fxn;
                        if (twVar3 != null) {
                            name = twVar3.getName();
                        }
                        fxn(strFxn2, name, jUptimeMillis2);
                        break;
                    }
                    break;
                case 1:
                    if (jUptimeMillis2 > 5000) {
                        fxn fxnVar3 = this.kg;
                        String strFxn3 = fxnVar3 != null ? fxnVar3.fxn() : AbstractJsonLexerKt.NULL;
                        tw twVar4 = this.fxn;
                        if (twVar4 != null) {
                            name = twVar4.getName();
                        }
                        fxn(strFxn3, name, jUptimeMillis2);
                        break;
                    }
                    break;
                case 2:
                    if (jUptimeMillis2 > 3000) {
                        fxn fxnVar4 = this.kg;
                        String strFxn4 = fxnVar4 != null ? fxnVar4.fxn() : AbstractJsonLexerKt.NULL;
                        tw twVar5 = this.fxn;
                        if (twVar5 != null) {
                            name = twVar5.getName();
                        }
                        fxn(strFxn4, name, jUptimeMillis2);
                        break;
                    }
                    break;
                case 4:
                    if (jUptimeMillis2 > 1000) {
                        fxn fxnVar5 = this.kg;
                        String strFxn5 = fxnVar5 != null ? fxnVar5.fxn() : AbstractJsonLexerKt.NULL;
                        tw twVar6 = this.fxn;
                        if (twVar6 != null) {
                            name = twVar6.getName();
                        }
                        fxn(strFxn5, name, jUptimeMillis2);
                        break;
                    }
                    break;
            }
        }
    }

    public tw fxn() {
        return this.fxn;
    }
}
