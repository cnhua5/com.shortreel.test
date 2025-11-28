package p040O0oooO0ooo;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.airbnb.lottie.C2446Oooo0Oooo0;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.ss.ttvideoengine.net.DNSParser;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.thinkup.expressad.video.dynview.o.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p031O0oO0O0oO0.O0OOoO0OOo;
import p031O0oO0O0oO0.oOOoooOOoo;
import p038O0oo0O0oo0.O000oO000o;
import p074OOOoOOOo.oOoOoOoO;
import p081OOo0OOo0.AbstractC1103O0o0oO0o0o;

/* renamed from: O0oooŷO0oooـŷ.Oo00oƀOo00oરƀ */
/* loaded from: classes3.dex */
public abstract class Oo00oOo00o {

    /* renamed from: oOooOęoOooOၑę */
    public static final oOoOoOoO.oOooOoOooO f1069oOooOoOooO = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO(SRStrategy.MEDIAINFO_KEY_WIDTH, CmcdData.STREAMING_FORMAT_HLS, DNSParser.DNS_RESULT_IP, "op", o.n0o, "v", "layers", "assets", "fonts", "chars", "markers");

    /* renamed from: oOoooĚoOoooюĚ */
    public static oOoOoOoO.oOooOoOooO f1070oOooooOooo = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO("id", "layers", SRStrategy.MEDIAINFO_KEY_WIDTH, CmcdData.STREAMING_FORMAT_HLS, "p", t.i);

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final oOoOoOoO.oOooOoOooO f1068oOoOoOoO = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO("list");

    /* renamed from: oOOooşoOOooವş */
    public static final oOoOoOoO.oOooOoOooO f1067oOOoooOOoo = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO("cm", "tm", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE);

    /* renamed from: O000oŠO000o͗Š */
    public static void m866O000oO000o(oOoOoOoO oooooooo, C2427O0OooO0Ooo c2427O0OooO0Ooo, List list, LongSparseArray longSparseArray) {
        oooooooo.mo1562oOOoooOOoo();
        int i = 0;
        while (oooooooo.mo1538O0oO0O0oO0()) {
            O000oO000o o000oO000oM864oOooOoOooO = AbstractC0981OOoOOOoO.m864oOooOoOooO(oooooooo, c2427O0OooO0Ooo);
            if (o000oO000oM864oOooOoOooO.m699O0O0oO0O0o() == O000oO000o.oOooOoOooO.IMAGE) {
                i++;
            }
            list.add(o000oO000oM864oOooOoOooO);
            longSparseArray.put(o000oO000oM864oOooOoOooO.m697O000oO000o(), o000oO000oM864oOooOoOooO);
            if (i > 4) {
                p081OOo0OOo0.O000oO000o.m1626oOoOoOoO("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        oooooooo.mo1536O0OooO0Ooo();
    }

    /* renamed from: O00ooťO00ooӂť */
    public static void m867O00ooO00oo(oOoOoOoO oooooooo, List list) {
        oooooooo.mo1562oOOoooOOoo();
        while (oooooooo.mo1538O0oO0O0oO0()) {
            oooooooo.mo1535O0Oo0O0Oo0();
            float fMo1540OOOoOOOo = 0.0f;
            String strMo1543Oo0OoOo0Oo = null;
            float fMo1540OOOoOOOo2 = 0.0f;
            while (oooooooo.mo1538O0oO0O0oO0()) {
                int iMo1545OoOooOoOoo = oooooooo.mo1545OoOooOoOoo(f1067oOOoooOOoo);
                if (iMo1545OoOooOoOoo == 0) {
                    strMo1543Oo0OoOo0Oo = oooooooo.mo1543Oo0OoOo0Oo();
                } else if (iMo1545OoOooOoOoo == 1) {
                    fMo1540OOOoOOOo = (float) oooooooo.mo1540OOOoOOOo();
                } else if (iMo1545OoOooOoOoo != 2) {
                    oooooooo.mo1546Ooo00Ooo00();
                    oooooooo.mo1547Ooo0OOoo0O();
                } else {
                    fMo1540OOOoOOOo2 = (float) oooooooo.mo1540OOOoOOOo();
                }
            }
            oooooooo.mo1537O0o00O0o00();
            list.add(new O0OOoO0OOo(strMo1543Oo0OoOo0Oo, fMo1540OOOoOOOo, fMo1540OOOoOOOo2));
        }
        oooooooo.mo1536O0OooO0Ooo();
    }

    /* renamed from: oOOooşoOOooವş */
    public static void m868oOOoooOOoo(oOoOoOoO oooooooo, Map map) {
        oooooooo.mo1535O0Oo0O0Oo0();
        while (oooooooo.mo1538O0oO0O0oO0()) {
            if (oooooooo.mo1545OoOooOoOoo(f1068oOoOoOoO) != 0) {
                oooooooo.mo1546Ooo00Ooo00();
                oooooooo.mo1547Ooo0OOoo0O();
            } else {
                oooooooo.mo1562oOOoooOOoo();
                while (oooooooo.mo1538O0oO0O0oO0()) {
                    p031O0oO0O0oO0.oOoOoOoO ooooooooM838oOooOoOooO = AbstractC0976O0oO0O0oO0.m838oOooOoOooO(oooooooo);
                    map.put(ooooooooM838oOooOoOooO.m547oOooooOooo(), ooooooooM838oOooOoOooO);
                }
                oooooooo.mo1536O0OooO0Ooo();
            }
        }
        oooooooo.mo1537O0o00O0o00();
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static void m869oOoOoOoO(oOoOoOoO oooooooo, C2427O0OooO0Ooo c2427O0OooO0Ooo, SparseArrayCompat sparseArrayCompat) {
        oooooooo.mo1562oOOoooOOoo();
        while (oooooooo.mo1538O0oO0O0oO0()) {
            oOOoooOOoo ooooooooooM837oOooOoOooO = AbstractC0975O0o0oO0o0o.m837oOooOoOooO(oooooooo, c2427O0OooO0Ooo);
            sparseArrayCompat.put(ooooooooooM837oOooOoOooO.hashCode(), ooooooooooM837oOooOoOooO);
        }
        oooooooo.mo1536O0OooO0Ooo();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:47:0x0044. Please report as an issue. */
    /* renamed from: oOooOęoOooOၑę */
    public static C2427O0OooO0Ooo m870oOooOoOooO(oOoOoOoO oooooooo) {
        float f;
        oOoOoOoO oooooooo2 = oooooooo;
        float fM1687O000oO000o = AbstractC1103O0o0oO0o0o.m1687O000oO000o();
        LongSparseArray longSparseArray = new LongSparseArray();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat();
        C2427O0OooO0Ooo c2427O0OooO0Ooo = new C2427O0OooO0Ooo();
        oooooooo2.mo1535O0Oo0O0Oo0();
        float fMo1540OOOoOOOo = 0.0f;
        float fMo1540OOOoOOOo2 = 0.0f;
        float fMo1540OOOoOOOo3 = 0.0f;
        int iMo1540OOOoOOOo = 0;
        int iMo1540OOOoOOOo2 = 0;
        while (oooooooo2.mo1538O0oO0O0oO0()) {
            switch (oooooooo2.mo1545OoOooOoOoo(f1069oOooOoOooO)) {
                case 0:
                    f = fM1687O000oO000o;
                    iMo1540OOOoOOOo2 = (int) oooooooo.mo1540OOOoOOOo();
                    oooooooo2 = oooooooo;
                    fM1687O000oO000o = f;
                    break;
                case 1:
                    f = fM1687O000oO000o;
                    iMo1540OOOoOOOo = (int) oooooooo.mo1540OOOoOOOo();
                    oooooooo2 = oooooooo;
                    fM1687O000oO000o = f;
                    break;
                case 2:
                    f = fM1687O000oO000o;
                    fMo1540OOOoOOOo = (float) oooooooo.mo1540OOOoOOOo();
                    oooooooo2 = oooooooo;
                    fM1687O000oO000o = f;
                    break;
                case 3:
                    f = fM1687O000oO000o;
                    fMo1540OOOoOOOo2 = ((float) oooooooo.mo1540OOOoOOOo()) - 0.01f;
                    oooooooo2 = oooooooo;
                    fM1687O000oO000o = f;
                    break;
                case 4:
                    f = fM1687O000oO000o;
                    fMo1540OOOoOOOo3 = (float) oooooooo.mo1540OOOoOOOo();
                    oooooooo2 = oooooooo;
                    fM1687O000oO000o = f;
                    break;
                case 5:
                    String[] strArrSplit = oooooooo2.mo1543Oo0OoOo0Oo().split("\\.");
                    if (!AbstractC1103O0o0oO0o0o.m1692O0OooO0Ooo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c2427O0OooO0Ooo.m5965oOooOoOooO("Lottie only supports bodymovin >= 4.4.0");
                    }
                    oooooooo2 = oooooooo;
                    break;
                case 6:
                    m866O000oO000o(oooooooo2, c2427O0OooO0Ooo, arrayList, longSparseArray);
                    oooooooo2 = oooooooo;
                    break;
                case 7:
                    m871oOooooOooo(oooooooo2, c2427O0OooO0Ooo, map, map2);
                    oooooooo2 = oooooooo;
                    break;
                case 8:
                    m868oOOoooOOoo(oooooooo2, map3);
                    oooooooo2 = oooooooo;
                    break;
                case 9:
                    m869oOoOoOoO(oooooooo2, c2427O0OooO0Ooo, sparseArrayCompat);
                    oooooooo2 = oooooooo;
                    break;
                case 10:
                    m867O00ooO00oo(oooooooo2, arrayList2);
                    oooooooo2 = oooooooo;
                    break;
                default:
                    oooooooo2.mo1546Ooo00Ooo00();
                    oooooooo2.mo1547Ooo0OOoo0O();
                    oooooooo2 = oooooooo;
                    break;
            }
        }
        float f2 = fM1687O000oO000o;
        c2427O0OooO0Ooo.m5958O0oooO0ooo(new Rect(0, 0, (int) (iMo1540OOOoOOOo2 * f2), (int) (iMo1540OOOoOOOo * f2)), fMo1540OOOoOOOo, fMo1540OOOoOOOo2, fMo1540OOOoOOOo3, arrayList, longSparseArray, map, map2, AbstractC1103O0o0oO0o0o.m1687O000oO000o(), sparseArrayCompat, map3, arrayList2, iMo1540OOOoOOOo2, iMo1540OOOoOOOo);
        return c2427O0OooO0Ooo;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static void m871oOooooOooo(oOoOoOoO oooooooo, C2427O0OooO0Ooo c2427O0OooO0Ooo, Map map, Map map2) {
        oooooooo.mo1562oOOoooOOoo();
        while (oooooooo.mo1538O0oO0O0oO0()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            oooooooo.mo1535O0Oo0O0Oo0();
            int iMo1541Oo00oOo00o = 0;
            int iMo1541Oo00oOo00o2 = 0;
            String strMo1543Oo0OoOo0Oo = null;
            String strMo1543Oo0OoOo0Oo2 = null;
            String strMo1543Oo0OoOo0Oo3 = null;
            while (oooooooo.mo1538O0oO0O0oO0()) {
                int iMo1545OoOooOoOoo = oooooooo.mo1545OoOooOoOoo(f1070oOooooOooo);
                if (iMo1545OoOooOoOoo == 0) {
                    strMo1543Oo0OoOo0Oo = oooooooo.mo1543Oo0OoOo0Oo();
                } else if (iMo1545OoOooOoOoo == 1) {
                    oooooooo.mo1562oOOoooOOoo();
                    while (oooooooo.mo1538O0oO0O0oO0()) {
                        O000oO000o o000oO000oM864oOooOoOooO = AbstractC0981OOoOOOoO.m864oOooOoOooO(oooooooo, c2427O0OooO0Ooo);
                        longSparseArray.put(o000oO000oM864oOooOoOooO.m697O000oO000o(), o000oO000oM864oOooOoOooO);
                        arrayList.add(o000oO000oM864oOooOoOooO);
                    }
                    oooooooo.mo1536O0OooO0Ooo();
                } else if (iMo1545OoOooOoOoo == 2) {
                    iMo1541Oo00oOo00o = oooooooo.mo1541Oo00oOo00o();
                } else if (iMo1545OoOooOoOoo == 3) {
                    iMo1541Oo00oOo00o2 = oooooooo.mo1541Oo00oOo00o();
                } else if (iMo1545OoOooOoOoo == 4) {
                    strMo1543Oo0OoOo0Oo2 = oooooooo.mo1543Oo0OoOo0Oo();
                } else if (iMo1545OoOooOoOoo != 5) {
                    oooooooo.mo1546Ooo00Ooo00();
                    oooooooo.mo1547Ooo0OOoo0O();
                } else {
                    strMo1543Oo0OoOo0Oo3 = oooooooo.mo1543Oo0OoOo0Oo();
                }
            }
            oooooooo.mo1537O0o00O0o00();
            if (strMo1543Oo0OoOo0Oo2 != null) {
                C2446Oooo0Oooo0 c2446Oooo0Oooo0 = new C2446Oooo0Oooo0(iMo1541Oo00oOo00o, iMo1541Oo00oOo00o2, strMo1543Oo0OoOo0Oo, strMo1543Oo0OoOo0Oo2, strMo1543Oo0OoOo0Oo3);
                map2.put(c2446Oooo0Oooo0.m6108O000oO000o(), c2446Oooo0Oooo0);
            } else {
                map.put(strMo1543Oo0OoOo0Oo, arrayList);
            }
        }
        oooooooo.mo1536O0OooO0Ooo();
    }
}
