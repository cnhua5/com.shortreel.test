package com.thinkup.core.mg.api;

import androidx.camera.video.AudioStats;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.ooo.o00;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class MgComparedResult {
    private long cpCostTime;
    private double cpPrice;
    private boolean isCompared;
    private boolean isCpTimeout;
    private final boolean isMgWin;
    private final MgAdInfo mgAdInfo;

    private MgComparedResult(boolean z) {
        this(z, null);
    }

    public static MgComparedResult create() {
        return create(null, null, 0L, false);
    }

    public long getCpCostTime() {
        return this.cpCostTime;
    }

    public double getCpPrice() {
        return this.cpPrice;
    }

    public MgAdInfo getMgAdInfo() {
        return this.mgAdInfo;
    }

    public boolean isCompared() {
        return this.isCompared;
    }

    public boolean isCpTimeout() {
        return this.isCpTimeout;
    }

    public boolean isMgWin() {
        return this.isMgWin;
    }

    public String toString() {
        return "MgComparedResult{isMgWin=" + this.isMgWin + ", mgAdInfo=" + this.mgAdInfo + ", cpCostTime=" + this.cpCostTime + AbstractJsonLexerKt.END_OBJ;
    }

    private MgComparedResult(boolean z, MgAdInfo mgAdInfo) {
        this.isMgWin = z;
        this.mgAdInfo = mgAdInfo;
    }

    public static MgComparedResult create(o0mm o0mmVar, MgAdInfo mgAdInfo, long j, boolean z) {
        try {
            double dO = o00.o(o0mmVar);
            boolean z2 = (mgAdInfo != null ? mgAdInfo.getUSDEcpm() : AudioStats.AUDIO_AMPLITUDE_NONE) > dO;
            if (o0mmVar != null && o0mmVar.onnn()) {
                z2 = false;
            }
            if (mgAdInfo != null) {
                mgAdInfo.getCurrency();
            }
            MgComparedResult mgComparedResult = new MgComparedResult(z2, mgAdInfo);
            mgComparedResult.isCompared = MgAdInfo.isMgAdInfoValid(mgAdInfo);
            mgComparedResult.cpCostTime = j;
            mgComparedResult.isCpTimeout = z;
            mgComparedResult.cpPrice = dO;
            return mgComparedResult;
        } catch (Throwable th) {
            th.getMessage();
            return new MgComparedResult(false);
        }
    }
}
