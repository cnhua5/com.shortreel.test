package com.thinkup.basead.exoplayer.mn;

import android.net.NetworkInfo;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.oo0;
import com.thinkup.basead.exoplayer.mo.oo;
import com.thinkup.basead.exoplayer.o.m;
import com.thinkup.basead.exoplayer.onn;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class mo implements com.thinkup.basead.exoplayer.o.m {
    private static final int m = 3;
    private static final NumberFormat n;
    private static final String o = "EventLogger";

    @Nullable
    private final com.thinkup.basead.exoplayer.mo.oo o0;
    private final onn.m oo = new onn.m();
    private final onn.o om = new onn.o();
    private final long on = SystemClock.elapsedRealtime();

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        n = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    private mo(@Nullable com.thinkup.basead.exoplayer.mo.oo ooVar) {
        this.o0 = ooVar;
    }

    private String mo(m.o oVar) {
        String str = "window=" + oVar.n;
        if (oVar.o0 != null) {
            str = str + ", period=" + oVar.o0.o;
            if (oVar.o0.o()) {
                str = (str + ", adGroup=" + oVar.o0.m) + ", ad=" + oVar.o0.n;
            }
        }
        return o(oVar.o - this.on) + ", " + o(oVar.om) + ", " + str;
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void m() {
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void m0(m.o oVar) {
        o(oVar, "drmKeysRemoved");
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void n() {
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o() {
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o0() {
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void om(m.o oVar, int i) {
        o(oVar, "audioSessionId", Integer.toString(i));
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void on(m.o oVar, int i) {
        o(oVar, "droppedFrames", Integer.toString(i));
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void oo(m.o oVar, int i) {
        o(oVar, "decoderDisabled", om(i));
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void m(m.o oVar, boolean z) {
        o(oVar, com.thinkup.core.express.m.o.oo, Boolean.toString(z));
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void n(m.o oVar) {
        o(oVar, "mediaPeriodCreated");
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, boolean z, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(z);
        sb.append(", ");
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "ENDED" : "READY" : "BUFFERING" : "IDLE");
        o(oVar, "state", sb.toString());
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o0(m.o oVar, int i) {
        o(oVar, "decoderEnabled", om(i));
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void om(m.o oVar) {
        o(oVar, "drmKeysLoaded");
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void on(m.o oVar) {
        o(oVar, "drmKeysRestored");
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void oo(m.o oVar) {
        o(oVar, "mediaPeriodReadingStarted");
    }

    private static String n(int i) {
        if (i == 0) {
            return "OFF";
        }
        if (i == 1) {
            return "ONE";
        }
        if (i != 2) {
            return "?";
        }
        return "ALL";
    }

    private static String om(int i) {
        if (i == 0) {
            return "default";
        }
        if (i == 1) {
            return "audio";
        }
        if (i == 2) {
            return "video";
        }
        if (i == 3) {
            return "text";
        }
        if (i == 4) {
            return "metadata";
        }
        if (i == 5) {
            return "none";
        }
        if (i < 10000) {
            return "?";
        }
        return "custom (" + i + ")";
    }

    private static String oo(int i) {
        if (i == 0) {
            return "PREPARED";
        }
        if (i == 1) {
            return "RESET";
        }
        if (i != 2) {
            return "?";
        }
        return "DYNAMIC";
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void m(m.o oVar) {
        o(oVar, "seekProcessed");
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o0(m.o oVar) {
        o(oVar, "mediaPeriodReleased");
    }

    private static String o0(int i) {
        if (i == 0) {
            return "PERIOD_TRANSITION";
        }
        if (i == 1) {
            return "SEEK";
        }
        if (i == 2) {
            return "SEEK_ADJUSTMENT";
        }
        if (i == 3) {
            return "AD_INSERTION";
        }
        if (i != 4) {
            return "?";
        }
        return "INTERNAL";
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void m(m.o oVar, int i, int i2) {
        o(oVar, "videoSizeChanged", i + ", " + i2);
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void m(m.o oVar, oo0.n nVar) {
        o(oVar, "upstreamDiscarded", com.thinkup.basead.exoplayer.no.n(nVar.n));
    }

    private String m(m.o oVar, String str) {
        return str + " [" + mo(oVar) + "]";
    }

    private String m(m.o oVar, String str, String str2) {
        return str + " [" + mo(oVar) + ", " + str2 + "]";
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void n(m.o oVar, int i) {
        String str;
        if (i == 0) {
            str = "OFF";
        } else if (i == 1) {
            str = "ONE";
        } else if (i != 2) {
            str = "?";
        } else {
            str = "ALL";
        }
        o(oVar, "repeatMode", str);
    }

    private static String m(int i) {
        if (i == 0) {
            return "NO";
        }
        if (i == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i != 4) {
            return "?";
        }
        return "YES";
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, boolean z) {
        o(oVar, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar) {
        o(oVar, "seekStarted");
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, com.thinkup.basead.exoplayer.oom oomVar) {
        o(oVar, "playbackParameters", m00.o("speed=%.2f, pitch=%.2f, skipSilence=%s", Float.valueOf(oomVar.m), Float.valueOf(oomVar.n), Boolean.valueOf(oomVar.o0)));
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void m(m.o oVar, int i) {
        String str;
        if (i == 0) {
            str = "PERIOD_TRANSITION";
        } else if (i == 1) {
            str = "SEEK";
        } else if (i == 2) {
            str = "SEEK_ADJUSTMENT";
        } else if (i == 3) {
            str = "AD_INSERTION";
        } else if (i != 4) {
            str = "?";
        } else {
            str = "INTERNAL";
        }
        o(oVar, "positionDiscontinuity", str);
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, int i) {
        String str;
        int iN = oVar.m.n();
        int iM = oVar.m.m();
        StringBuilder sb = new StringBuilder("timelineChanged [");
        sb.append(mo(oVar));
        sb.append(", periodCount=");
        sb.append(iN);
        sb.append(", windowCount=");
        sb.append(iM);
        sb.append(", reason=");
        if (i == 0) {
            str = "PREPARED";
        } else if (i == 1) {
            str = "RESET";
        } else if (i != 2) {
            str = "?";
        } else {
            str = "DYNAMIC";
        }
        sb.append(str);
        o(sb.toString());
        for (int i2 = 0; i2 < Math.min(iN, 3); i2++) {
            oVar.m.o(i2, this.om, false);
            o("  period [" + o(com.thinkup.basead.exoplayer.m.o(this.om.o0)) + "]");
        }
        if (iN > 3) {
            o("  ...");
        }
        for (int i3 = 0; i3 < Math.min(iM, 3); i3++) {
            oVar.m.o(i3, this.oo, false);
            o("  window [" + o(com.thinkup.basead.exoplayer.m.o(this.oo.mo)) + ", " + this.oo.o0 + ", " + this.oo.oo + "]");
        }
        if (iM > 3) {
            o("  ...");
        }
        o("]");
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, com.thinkup.basead.exoplayer.on onVar) {
        o(m(oVar, "playerFailed"), onVar);
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, com.thinkup.basead.exoplayer.mo.on onVar) {
        int i;
        String str;
        com.thinkup.basead.exoplayer.mo.oo ooVar = this.o0;
        oo.o oVarO = ooVar != null ? ooVar.o() : null;
        if (oVarO == null) {
            o(oVar, "tracksChanged", "[]");
            return;
        }
        o("tracksChanged [" + mo(oVar) + ", ");
        int iO = oVarO.o();
        int i2 = 0;
        while (true) {
            String str2 = "  ]";
            String str3 = "    ]";
            if (i2 >= iO) {
                break;
            }
            com.thinkup.basead.exoplayer.m0.m00 m00VarM = oVarO.m(i2);
            com.thinkup.basead.exoplayer.mo.om omVarO = onVar.o(i2);
            if (m00VarM.m > 0) {
                o("  Renderer:" + i2 + " [");
                int i3 = 0;
                while (i3 < m00VarM.m) {
                    com.thinkup.basead.exoplayer.m0.onn onnVarO = m00VarM.o(i3);
                    int i4 = iO;
                    int i5 = onnVarO.o;
                    String str4 = str2;
                    int iO2 = oVarO.o(i2, i3);
                    String str5 = str3;
                    if (i5 < 2) {
                        str = "N/A";
                    } else if (iO2 == 0) {
                        str = "NO";
                    } else if (iO2 == 8) {
                        str = "YES_NOT_SEAMLESS";
                    } else if (iO2 != 16) {
                        str = "?";
                    } else {
                        str = "YES";
                    }
                    o("    Group:" + i3 + ", adaptive_supported=" + str + " [");
                    int i6 = 0;
                    while (i6 < onnVarO.o) {
                        o("      " + o((omVarO == null || omVarO.om() != onnVarO || omVarO.n(i6) == -1) ? false : true) + " Track:" + i6 + ", " + com.thinkup.basead.exoplayer.no.n(onnVarO.o(i6)) + ", supported=" + m(oVarO.o(i2, i3, i6)));
                        i6++;
                        i3 = i3;
                    }
                    o(str5);
                    i3++;
                    iO = i4;
                    str2 = str4;
                    str3 = str5;
                }
                i = iO;
                String str6 = str2;
                String str7 = str3;
                if (omVarO != null) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= omVarO.on()) {
                            break;
                        }
                        com.thinkup.basead.exoplayer.on.o oVar2 = omVarO.o(i7).om;
                        if (oVar2 != null) {
                            o("    Metadata [");
                            o(oVar2, "      ");
                            o(str7);
                            break;
                        }
                        i7++;
                    }
                }
                o(str6);
            } else {
                i = iO;
            }
            i2++;
            iO = i;
        }
        com.thinkup.basead.exoplayer.m0.m00 m00VarM2 = oVarO.m();
        if (m00VarM2.m > 0) {
            o("  Renderer:None [");
            for (int i8 = 0; i8 < m00VarM2.m; i8++) {
                o("    Group:" + i8 + " [");
                com.thinkup.basead.exoplayer.m0.onn onnVarO2 = m00VarM2.o(i8);
                for (int i9 = 0; i9 < onnVarO2.o; i9++) {
                    o("      " + o(false) + " Track:" + i9 + ", " + com.thinkup.basead.exoplayer.no.n(onnVarO2.o(i9)) + ", supported=" + m(0));
                }
                o("    ]");
            }
            o("  ]");
        }
        o("]");
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, com.thinkup.basead.exoplayer.on.o oVar2) {
        o("metadata [" + mo(oVar) + ", ");
        o(oVar2, "  ");
        o("]");
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, int i, String str) {
        o(oVar, "decoderInitialized", om(i) + ", " + str);
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, int i, com.thinkup.basead.exoplayer.no noVar) {
        o(oVar, "decoderInputFormatChanged", om(i) + ", " + com.thinkup.basead.exoplayer.no.n(noVar));
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, int i, long j, long j2) {
        o(oVar, "audioTrackUnderrun", i + ", " + j + ", " + j2 + "]", (Throwable) null);
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, Surface surface) {
        o(oVar, "renderedFirstFrame", surface.toString());
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, IOException iOException) {
        o(oVar, "loadError", (Exception) iOException);
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, int i, int i2) {
        o(oVar, "viewportSizeChanged", i + ", " + i2);
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, @Nullable NetworkInfo networkInfo) {
        o(oVar, "networkTypeChanged", networkInfo == null ? "none" : networkInfo.toString());
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, oo0.n nVar) {
        o(oVar, "downstreamFormatChanged", com.thinkup.basead.exoplayer.no.n(nVar.n));
    }

    @Override // com.thinkup.basead.exoplayer.o.m
    public final void o(m.o oVar, Exception exc) {
        o(oVar, "drmSessionManagerError", exc);
    }

    private static void o(String str) {
        Log.d(o, str);
    }

    private static void o(String str, Throwable th) {
        Log.e(o, str, th);
    }

    private void o(m.o oVar, String str) {
        o(m(oVar, str));
    }

    private void o(m.o oVar, String str, String str2) {
        o(m(oVar, str, str2));
    }

    private void o(m.o oVar, String str, Throwable th) {
        o(m(oVar, str), th);
    }

    private void o(m.o oVar, String str, String str2, Throwable th) {
        o(m(oVar, str, str2), th);
    }

    private void o(m.o oVar, String str, Exception exc) {
        o(oVar, "internalError", str, exc);
    }

    private static void o(com.thinkup.basead.exoplayer.on.o oVar, String str) {
        for (int i = 0; i < oVar.o(); i++) {
            o(str + oVar.o(i));
        }
    }

    private static String o(long j) {
        return j == -9223372036854775807L ? "?" : n.format(j / 1000.0f);
    }

    private static String o(int i) {
        if (i == 1) {
            return "IDLE";
        }
        if (i == 2) {
            return "BUFFERING";
        }
        if (i == 3) {
            return "READY";
        }
        if (i != 4) {
            return "?";
        }
        return "ENDED";
    }

    private static String o(int i, int i2) {
        if (i < 2) {
            return "N/A";
        }
        if (i2 == 0) {
            return "NO";
        }
        if (i2 == 8) {
            return "YES_NOT_SEAMLESS";
        }
        if (i2 != 16) {
            return "?";
        }
        return "YES";
    }

    private static String o(com.thinkup.basead.exoplayer.mo.om omVar, com.thinkup.basead.exoplayer.m0.onn onnVar, int i) {
        return o((omVar == null || omVar.om() != onnVar || omVar.n(i) == -1) ? false : true);
    }

    private static String o(boolean z) {
        return z ? "[X]" : "[ ]";
    }
}
