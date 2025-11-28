package com.thinkup.core.common.no.m.o.oo;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.webkit.ProxyConfig;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.api.TUCustomRuleKeys;
import com.thinkup.core.common.no.n.oon;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.UByte;

/* loaded from: classes7.dex */
final class o0 {
    static final Map<com.thinkup.core.common.no.n.om, Integer> m;
    private static final int n = 15;
    static final n[] o;
    private static final int o0 = 31;
    private static final int om = 127;
    private static final int oo = 63;

    public static final class m {
        private static final int m0 = 16384;
        private static final int on = 4096;
        int m;
        private final boolean mm;
        private int mn;
        private final com.thinkup.core.common.no.n.n mo;
        n[] n;
        private boolean n0;
        int o;
        int o0;
        int om;
        int oo;

        public m(com.thinkup.core.common.no.n.n nVar) {
            this(nVar, (byte) 0);
        }

        private int m(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.n.length;
                while (true) {
                    length--;
                    i2 = this.o0;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.n[length].nm;
                    i -= i4;
                    this.om -= i4;
                    this.oo--;
                    i3++;
                }
                n[] nVarArr = this.n;
                System.arraycopy(nVarArr, i2 + 1, nVarArr, i2 + 1 + i3, this.oo);
                n[] nVarArr2 = this.n;
                int i5 = this.o0;
                Arrays.fill(nVarArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.o0 += i3;
            }
            return i3;
        }

        private void o() {
            Arrays.fill(this.n, (Object) null);
            this.o0 = this.n.length - 1;
            this.oo = 0;
            this.om = 0;
        }

        private m(com.thinkup.core.common.no.n.n nVar, byte b) {
            this.mn = Integer.MAX_VALUE;
            n[] nVarArr = new n[8];
            this.n = nVarArr;
            this.o0 = nVarArr.length - 1;
            this.oo = 0;
            this.om = 0;
            this.o = 4096;
            this.m = 4096;
            this.mm = true;
            this.mo = nVar;
        }

        private void o(n nVar) {
            int i = nVar.nm;
            int i2 = this.m;
            if (i > i2) {
                o();
                return;
            }
            m((this.om + i) - i2);
            int i3 = this.oo + 1;
            n[] nVarArr = this.n;
            if (i3 > nVarArr.length) {
                n[] nVarArr2 = new n[nVarArr.length * 2];
                System.arraycopy(nVarArr, 0, nVarArr2, nVarArr.length, nVarArr.length);
                this.o0 = this.n.length - 1;
                this.n = nVarArr2;
            }
            int i4 = this.o0;
            this.o0 = i4 - 1;
            this.n[i4] = nVar;
            this.oo++;
            this.om += i;
        }

        private void m() {
            int i = this.m;
            int i2 = this.om;
            if (i < i2) {
                if (i == 0) {
                    o();
                } else {
                    m(i2 - i);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void o(java.util.List<com.thinkup.core.common.no.m.o.oo.n> r14) {
            /*
                Method dump skipped, instructions count: 236
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.oo.o0.m.o(java.util.List):void");
        }

        private void o(int i, int i2, int i3) {
            if (i < i2) {
                this.mo.n0(i | i3);
                return;
            }
            this.mo.n0(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.mo.n0(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.mo.n0(i4);
        }

        private void o(com.thinkup.core.common.no.n.om omVar) {
            if (this.mm) {
                mn.o();
                if (mn.o(omVar) < omVar.mm()) {
                    com.thinkup.core.common.no.n.n nVar = new com.thinkup.core.common.no.n.n();
                    mn.o();
                    mn.o(omVar, nVar);
                    com.thinkup.core.common.no.n.om omVarOo0 = nVar.oo0();
                    o(omVarOo0.mm(), 127, 128);
                    this.mo.o0(omVarOo0);
                    return;
                }
            }
            o(omVar.mm(), 127, 0);
            this.mo.o0(omVar);
        }

        public final void o(int i) {
            this.o = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.m;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.mn = Math.min(this.mn, iMin);
            }
            this.n0 = true;
            this.m = iMin;
            int i3 = this.om;
            if (iMin < i3) {
                if (iMin == 0) {
                    o();
                } else {
                    m(i3 - iMin);
                }
            }
        }
    }

    public static final class o {
        int m;
        private int m0;
        int n;
        n[] o;
        int o0;
        private final com.thinkup.core.common.no.n.oo om;
        private final int on;
        private final List<n> oo;

        public o(oon oonVar, byte b) {
            this(oonVar);
        }

        private int m0() {
            return this.om.mn() & UByte.MAX_VALUE;
        }

        private com.thinkup.core.common.no.n.om mo() {
            int iM0 = m0();
            boolean z = (iM0 & 128) == 128;
            int iO = o(iM0, 127);
            return z ? com.thinkup.core.common.no.n.om.o(mn.o().o(this.om.m0(iO))) : this.om.o0(iO);
        }

        private int n() {
            return this.m0;
        }

        private int o(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.o.length;
                while (true) {
                    length--;
                    i2 = this.m;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.o[length].nm;
                    i -= i4;
                    this.o0 -= i4;
                    this.n--;
                    i3++;
                }
                n[] nVarArr = this.o;
                System.arraycopy(nVarArr, i2 + 1, nVarArr, i2 + 1 + i3, this.n);
                this.m += i3;
            }
            return i3;
        }

        private void o0() {
            int i = this.m0;
            int i2 = this.o0;
            if (i < i2) {
                if (i == 0) {
                    oo();
                } else {
                    o(i2 - i);
                }
            }
        }

        private void om() throws IOException {
            this.oo.add(new n(o0.o(mo()), mo()));
        }

        private void on() {
            o(new n(o0.o(mo()), mo()));
        }

        private void oo() {
            Arrays.fill(this.o, (Object) null);
            this.m = this.o.length - 1;
            this.n = 0;
            this.o0 = 0;
        }

        public final List<n> m() {
            ArrayList arrayList = new ArrayList(this.oo);
            this.oo.clear();
            return arrayList;
        }

        private o(oon oonVar) {
            this.oo = new ArrayList();
            this.o = new n[8];
            this.m = r0.length - 1;
            this.n = 0;
            this.o0 = 0;
            this.on = 4096;
            this.m0 = 4096;
            this.om = com.thinkup.core.common.no.n.nm.o(oonVar);
        }

        private int n(int i) {
            return this.m + 1 + i;
        }

        private void m(int i) throws IOException {
            if (on(i)) {
                this.oo.add(o0.o[i]);
                return;
            }
            int iN = n(i - o0.o.length);
            if (iN >= 0) {
                n[] nVarArr = this.o;
                if (iN < nVarArr.length) {
                    this.oo.add(nVarArr[iN]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private void o0(int i) throws IOException {
            this.oo.add(new n(om(i), mo()));
        }

        private com.thinkup.core.common.no.n.om om(int i) throws IOException {
            if (on(i)) {
                return o0.o[i].n0;
            }
            int iN = n(i - o0.o.length);
            if (iN >= 0) {
                n[] nVarArr = this.o;
                if (iN < nVarArr.length) {
                    return nVarArr[iN].n0;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private static boolean on(int i) {
            return i >= 0 && i <= o0.o.length - 1;
        }

        private void oo(int i) {
            o(new n(om(i), mo()));
        }

        public final void o() throws IOException {
            while (!this.om.on()) {
                byte bMn = this.om.mn();
                int i = bMn & UByte.MAX_VALUE;
                if (i == 128) {
                    throw new IOException("index == 0");
                }
                if ((bMn & 128) == 128) {
                    int iO = o(i, 127);
                    int i2 = iO - 1;
                    if (on(i2)) {
                        this.oo.add(o0.o[i2]);
                    } else {
                        int iN = n(i2 - o0.o.length);
                        if (iN >= 0) {
                            n[] nVarArr = this.o;
                            if (iN < nVarArr.length) {
                                this.oo.add(nVarArr[iN]);
                            }
                        }
                        throw new IOException("Header index too large " + iO);
                    }
                } else if (i == 64) {
                    o(new n(o0.o(mo()), mo()));
                } else if ((bMn & com.thinkup.core.common.o0m.o.n.m) == 64) {
                    o(new n(om(o(i, 63) - 1), mo()));
                } else if ((bMn & 32) == 32) {
                    int iO2 = o(i, 31);
                    this.m0 = iO2;
                    if (iO2 >= 0 && iO2 <= this.on) {
                        o0();
                    } else {
                        throw new IOException("Invalid dynamic table size update " + this.m0);
                    }
                } else if (i != 16 && i != 0) {
                    this.oo.add(new n(om(o(i, 15) - 1), mo()));
                } else {
                    this.oo.add(new n(o0.o(mo()), mo()));
                }
            }
        }

        private void o(n nVar) {
            this.oo.add(nVar);
            int i = nVar.nm;
            int i2 = this.m0;
            if (i > i2) {
                oo();
                return;
            }
            o((this.o0 + i) - i2);
            int i3 = this.n + 1;
            n[] nVarArr = this.o;
            if (i3 > nVarArr.length) {
                n[] nVarArr2 = new n[nVarArr.length * 2];
                System.arraycopy(nVarArr, 0, nVarArr2, nVarArr.length, nVarArr.length);
                this.m = this.o.length - 1;
                this.o = nVarArr2;
            }
            int i4 = this.m;
            this.m = i4 - 1;
            this.o[i4] = nVar;
            this.n++;
            this.o0 += i;
        }

        private int o(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int iM0 = m0();
                if ((iM0 & 128) == 0) {
                    return i2 + (iM0 << i4);
                }
                i2 += (iM0 & 127) << i4;
                i4 += 7;
            }
        }
    }

    static {
        n nVar = new n(n.mn, "");
        com.thinkup.core.common.no.n.om omVar = n.m0;
        n nVar2 = new n(omVar, ShareTarget.METHOD_GET);
        n nVar3 = new n(omVar, ShareTarget.METHOD_POST);
        com.thinkup.core.common.no.n.om omVar2 = n.mo;
        n nVar4 = new n(omVar2, "/");
        n nVar5 = new n(omVar2, "/index.html");
        com.thinkup.core.common.no.n.om omVar3 = n.mm;
        n nVar6 = new n(omVar3, ProxyConfig.MATCH_HTTP);
        n nVar7 = new n(omVar3, "https");
        com.thinkup.core.common.no.n.om omVar4 = n.on;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7, new n(omVar4, "200"), new n(omVar4, "204"), new n(omVar4, "206"), new n(omVar4, "304"), new n(omVar4, "400"), new n(omVar4, "404"), new n(omVar4, "500"), new n("accept-charset", ""), new n("accept-encoding", "gzip, deflate"), new n("accept-language", ""), new n("accept-ranges", ""), new n("accept", ""), new n("access-control-allow-origin", ""), new n(TUCustomRuleKeys.AGE, ""), new n("allow", ""), new n("authorization", ""), new n("cache-control", ""), new n("content-disposition", ""), new n("content-encoding", ""), new n("content-language", ""), new n("content-length", ""), new n("content-location", ""), new n("content-range", ""), new n("content-type", ""), new n("cookie", ""), new n("date", ""), new n(DownloadModel.ETAG, ""), new n("expect", ""), new n("expires", ""), new n("from", ""), new n(TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST, ""), new n("if-match", ""), new n("if-modified-since", ""), new n("if-none-match", ""), new n("if-range", ""), new n("if-unmodified-since", ""), new n("last-modified", ""), new n("link", ""), new n("location", ""), new n("max-forwards", ""), new n("proxy-authenticate", ""), new n("proxy-authorization", ""), new n("range", ""), new n("referer", ""), new n("refresh", ""), new n("retry-after", ""), new n("server", ""), new n("set-cookie", ""), new n("strict-transport-security", ""), new n("transfer-encoding", ""), new n("user-agent", ""), new n("vary", ""), new n("via", ""), new n("www-authenticate", "")};
        o = nVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(nVarArr.length);
        int i = 0;
        while (true) {
            n[] nVarArr2 = o;
            if (i >= nVarArr2.length) {
                m = Collections.unmodifiableMap(linkedHashMap);
                return;
            } else {
                if (!linkedHashMap.containsKey(nVarArr2[i].n0)) {
                    linkedHashMap.put(nVarArr2[i].n0, Integer.valueOf(i));
                }
                i++;
            }
        }
    }

    private o0() {
    }

    private static Map<com.thinkup.core.common.no.n.om, Integer> o() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(o.length);
        int i = 0;
        while (true) {
            n[] nVarArr = o;
            if (i >= nVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(nVarArr[i].n0)) {
                linkedHashMap.put(nVarArr[i].n0, Integer.valueOf(i));
            }
            i++;
        }
    }

    public static com.thinkup.core.common.no.n.om o(com.thinkup.core.common.no.n.om omVar) throws IOException {
        int iMm = omVar.mm();
        for (int i = 0; i < iMm; i++) {
            byte bM = omVar.m(i);
            if (bM >= 65 && bM <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + omVar.o());
            }
        }
        return omVar;
    }
}
