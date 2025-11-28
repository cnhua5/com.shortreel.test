package com.thinkup.basead.exoplayer.mm.o;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mm.o.o;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.oom;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public final class om {
    public static final int o = 131072;

    public static class o {
        public volatile long m;
        public volatile long n = -1;
        public volatile long o;

        private long o() {
            return this.o + this.m;
        }
    }

    private om() {
    }

    private static String o(Uri uri) {
        return uri.toString();
    }

    public static String o(com.thinkup.basead.exoplayer.mm.mn mnVar) {
        String str = mnVar.m0;
        return str != null ? str : mnVar.n.toString();
    }

    private static void o(com.thinkup.basead.exoplayer.mm.mn mnVar, com.thinkup.basead.exoplayer.mm.o.o oVar, o oVar2) {
        String strO = o(mnVar);
        long j = mnVar.oo;
        long jM = mnVar.on;
        com.thinkup.basead.exoplayer.mm.o.o oVar3 = oVar;
        if (jM == -1) {
            jM = oVar3.m(strO);
        }
        oVar2.n = jM;
        oVar2.o = 0L;
        oVar2.m = 0L;
        long j2 = jM;
        while (j2 != 0) {
            long jM2 = oVar3.m(strO, j, j2 != -1 ? j2 : Long.MAX_VALUE);
            if (jM2 > 0) {
                oVar2.o += jM2;
            } else {
                jM2 = -jM2;
                if (jM2 == Long.MAX_VALUE) {
                    return;
                }
            }
            j += jM2;
            if (j2 == -1) {
                jM2 = 0;
            }
            j2 -= jM2;
            oVar3 = oVar;
        }
    }

    private static void o(com.thinkup.basead.exoplayer.mm.mn mnVar, com.thinkup.basead.exoplayer.mm.o.o oVar, com.thinkup.basead.exoplayer.mm.m0 m0Var, @Nullable o oVar2, @Nullable AtomicBoolean atomicBoolean) throws InterruptedException {
        long j;
        long j2;
        n nVar;
        byte[] bArr;
        o oVar3;
        com.thinkup.basead.exoplayer.mm.mn mnVar2 = mnVar;
        com.thinkup.basead.exoplayer.mm.o.o oVar4 = oVar;
        o oVar5 = oVar2;
        n nVar2 = new n(oVar4, m0Var);
        byte[] bArr2 = new byte[131072];
        com.thinkup.basead.exoplayer.mn.o.o(nVar2);
        com.thinkup.basead.exoplayer.mn.o.o(bArr2);
        if (oVar5 != null) {
            String strO = o(mnVar2);
            long j3 = mnVar2.oo;
            long jM = mnVar2.on;
            if (jM == -1) {
                jM = oVar4.m(strO);
            }
            oVar5.n = jM;
            oVar5.o = 0L;
            oVar5.m = 0L;
            long j4 = jM;
            while (true) {
                if (j4 == 0) {
                    j = Long.MAX_VALUE;
                    break;
                }
                long jM2 = oVar4.m(strO, j3, j4 != -1 ? j4 : Long.MAX_VALUE);
                if (jM2 <= 0) {
                    j = Long.MAX_VALUE;
                    jM2 = -jM2;
                    if (jM2 == Long.MAX_VALUE) {
                        break;
                    }
                } else {
                    oVar5.o += jM2;
                }
                j3 += jM2;
                if (j4 == -1) {
                    jM2 = 0;
                }
                j4 -= jM2;
            }
        } else {
            j = Long.MAX_VALUE;
            oVar5 = new o();
        }
        String strO2 = o(mnVar2);
        long j5 = mnVar2.oo;
        long jM3 = mnVar2.on;
        if (jM3 == -1) {
            jM3 = oVar4.m(strO2);
        }
        long j6 = jM3;
        while (j6 != 0) {
            if (atomicBoolean != null && atomicBoolean.get()) {
                throw new InterruptedException();
            }
            long jM4 = oVar4.m(strO2, j5, j6 != -1 ? j6 : j);
            String str = strO2;
            long j7 = j5;
            if (jM4 <= 0) {
                long j8 = -jM4;
                n nVar3 = nVar2;
                oVar3 = oVar5;
                byte[] bArr3 = bArr2;
                long jO = o(mnVar2, j7, j8, nVar3, bArr3, (oom) null, oVar3);
                j2 = j7;
                nVar = nVar3;
                bArr = bArr3;
                if (jO < j8) {
                    return;
                } else {
                    jM4 = j8;
                }
            } else {
                j2 = j7;
                nVar = nVar2;
                bArr = bArr2;
                oVar3 = oVar5;
            }
            j5 = j2 + jM4;
            if (j6 == -1) {
                jM4 = 0;
            }
            j6 -= jM4;
            bArr2 = bArr;
            oVar5 = oVar3;
            strO2 = str;
            oVar4 = oVar;
            nVar2 = nVar;
            mnVar2 = mnVar;
        }
    }

    private static void o(com.thinkup.basead.exoplayer.mm.mn mnVar, com.thinkup.basead.exoplayer.mm.o.o oVar, n nVar, byte[] bArr, oom oomVar, @Nullable o oVar2, @Nullable AtomicBoolean atomicBoolean) throws InterruptedException {
        long j;
        o oVar3;
        com.thinkup.basead.exoplayer.mm.mn mnVar2 = mnVar;
        com.thinkup.basead.exoplayer.mm.o.o oVar4 = oVar;
        com.thinkup.basead.exoplayer.mn.o.o(nVar);
        com.thinkup.basead.exoplayer.mn.o.o(bArr);
        if (oVar2 != null) {
            String strO = o(mnVar2);
            long j2 = mnVar2.oo;
            long jM = mnVar2.on;
            if (jM == -1) {
                jM = oVar4.m(strO);
            }
            oVar2.n = jM;
            oVar2.o = 0L;
            oVar2.m = 0L;
            long j3 = jM;
            while (true) {
                if (j3 == 0) {
                    j = Long.MAX_VALUE;
                    break;
                }
                long jM2 = oVar4.m(strO, j2, j3 != -1 ? j3 : Long.MAX_VALUE);
                if (jM2 <= 0) {
                    j = Long.MAX_VALUE;
                    jM2 = -jM2;
                    if (jM2 == Long.MAX_VALUE) {
                        break;
                    }
                } else {
                    oVar2.o += jM2;
                }
                j2 += jM2;
                if (j3 == -1) {
                    jM2 = 0;
                }
                j3 -= jM2;
            }
            oVar3 = oVar2;
        } else {
            j = Long.MAX_VALUE;
            oVar3 = new o();
        }
        String strO2 = o(mnVar2);
        long j4 = mnVar2.oo;
        long jM3 = mnVar2.on;
        if (jM3 == -1) {
            jM3 = oVar4.m(strO2);
        }
        long j5 = jM3;
        while (j5 != 0) {
            if (atomicBoolean != null && atomicBoolean.get()) {
                throw new InterruptedException();
            }
            long jM4 = oVar4.m(strO2, j4, j5 != -1 ? j5 : j);
            String str = strO2;
            long j6 = j4;
            if (jM4 <= 0) {
                long j7 = -jM4;
                if (o(mnVar2, j6, j7, nVar, bArr, oomVar, oVar3) < j7) {
                    return;
                } else {
                    jM4 = j7;
                }
            }
            j4 = j6 + jM4;
            if (j5 == -1) {
                jM4 = 0;
            }
            j5 -= jM4;
            mnVar2 = mnVar;
            oVar4 = oVar;
            strO2 = str;
        }
    }

    private static long o(com.thinkup.basead.exoplayer.mm.mn mnVar, long j, long j2, com.thinkup.basead.exoplayer.mm.m0 m0Var, byte[] bArr, oom oomVar, o oVar) {
        int length;
        com.thinkup.basead.exoplayer.mm.mn mnVar2 = mnVar;
        while (true) {
            if (oomVar != null) {
                oomVar.m();
            }
            try {
                try {
                    if (!Thread.interrupted()) {
                        com.thinkup.basead.exoplayer.mm.mn mnVar3 = new com.thinkup.basead.exoplayer.mm.mn(mnVar2.n, mnVar2.o0, j, (mnVar2.om + j) - mnVar2.oo, -1L, mnVar2.m0, mnVar2.mo | 2);
                        try {
                            long jO = m0Var.o(mnVar3);
                            if (oVar.n == -1 && jO != -1) {
                                oVar.n = mnVar3.oo + jO;
                            }
                            long j3 = 0;
                            while (true) {
                                if (j3 == j2) {
                                    break;
                                }
                                if (!Thread.interrupted()) {
                                    if (j2 != -1) {
                                        length = (int) Math.min(bArr.length, j2 - j3);
                                    } else {
                                        length = bArr.length;
                                    }
                                    int iO = m0Var.o(bArr, 0, length);
                                    if (iO != -1) {
                                        long j4 = iO;
                                        j3 += j4;
                                        oVar.m += j4;
                                    } else if (oVar.n == -1) {
                                        oVar.n = mnVar3.oo + j3;
                                    }
                                } else {
                                    throw new InterruptedException();
                                }
                            }
                            m00.o(m0Var);
                            return j3;
                        } catch (oom.o unused) {
                            mnVar2 = mnVar3;
                        }
                    } else {
                        throw new InterruptedException();
                    }
                } catch (Throwable th) {
                    m00.o(m0Var);
                    throw th;
                }
            } catch (oom.o unused2) {
            }
            m00.o(m0Var);
        }
    }

    private static void o(com.thinkup.basead.exoplayer.mm.o.o oVar, String str) {
        Iterator<oo> it = oVar.o(str).iterator();
        while (it.hasNext()) {
            try {
                oVar.m(it.next());
            } catch (o.C0469o unused) {
            }
        }
    }
}
