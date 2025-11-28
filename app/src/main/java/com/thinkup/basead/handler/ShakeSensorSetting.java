package com.thinkup.basead.handler;

import com.thinkup.core.common.on.oon;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class ShakeSensorSetting {
    long m;
    private int n;
    List<Double> o;
    private int o0;
    private long oo;

    public ShakeSensorSetting(oon oonVar) {
        this.o0 = 0;
        this.oo = 0L;
        this.n = oonVar.ooon();
        this.o0 = oonVar.oomm();
        this.o = oonVar.oomo();
        this.m = oonVar.oom0();
        this.oo = oonVar.n0o();
    }

    public long getShakeDetectDurationTime() {
        return this.m;
    }

    public int getShakeStrength() {
        return this.o0;
    }

    public List<Double> getShakeStrengthList() {
        return this.o;
    }

    public long getShakeTimeMs() {
        return this.oo;
    }

    public int getShakeWay() {
        return this.n;
    }

    public String toString() {
        return "ShakeSensorSetting{shakeWay=" + this.n + ", shakeStrength=" + this.o0 + ", shakeStrengthList=" + this.o + ", shakeDetectDurationTime=" + this.m + ", shakeTimeMs=" + this.oo + AbstractJsonLexerKt.END_OBJ;
    }
}
