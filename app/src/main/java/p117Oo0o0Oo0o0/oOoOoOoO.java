package p117Oo0o0Oo0o0;

import androidx.camera.video.AudioStats;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p140OoOoOoOo.C1312O0OooO0Ooo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: Oo0o0ȳOo0o0ۋȳ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOoOoOoO extends TagPayloadReader {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long[] f3185oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long[] f3186oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long f3187oOooooOooo;

    public oOoOoOoO() {
        super(new C1312O0OooO0Ooo());
        this.f3187oOooooOooo = -9223372036854775807L;
        this.f3186oOoOoOoO = new long[0];
        this.f3185oOOoooOOoo = new long[0];
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static Boolean m2596O0O0oO0O0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        return Boolean.valueOf(c6454Oo0oOOo0oO.m17514OoOooOoOoo() == 1);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static Object m2597O0OOoO0OOo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        if (i == 0) {
            return m2599O0OooO0Ooo(c6454Oo0oOOo0oO);
        }
        if (i == 1) {
            return m2596O0O0oO0O0o(c6454Oo0oOOo0oO);
        }
        if (i == 2) {
            return m2603O0oO0O0oO0(c6454Oo0oOOo0oO);
        }
        if (i == 3) {
            return m2601O0o0OO0o0O(c6454Oo0oOOo0oO);
        }
        if (i == 8) {
            return m2600O0o00O0o00(c6454Oo0oOOo0oO);
        }
        if (i == 10) {
            return m2602O0o0oO0o0o(c6454Oo0oOOo0oO);
        }
        if (i != 11) {
            return null;
        }
        return m2598O0Oo0O0Oo0(c6454Oo0oOOo0oO);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static Date m2598O0Oo0O0Oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        Date date = new Date((long) m2599O0OooO0Ooo(c6454Oo0oOOo0oO).doubleValue());
        c6454Oo0oOOo0oO.m17530o00Oo00O(2);
        return date;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static Double m2599O0OooO0Ooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        return Double.valueOf(Double.longBitsToDouble(c6454Oo0oOOo0oO.m17508Oo0oOOo0oO()));
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static HashMap m2600O0o00O0o00(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17519OooOoOooOo = c6454Oo0oOOo0oO.m17519OooOoOooOo();
        HashMap map = new HashMap(iM17519OooOoOooOo);
        for (int i = 0; i < iM17519OooOoOooOo; i++) {
            String strM2603O0oO0O0oO0 = m2603O0oO0O0oO0(c6454Oo0oOOo0oO);
            Object objM2597O0OOoO0OOo = m2597O0OOoO0OOo(c6454Oo0oOOo0oO, m2604O0oOOO0oOO(c6454Oo0oOOo0oO));
            if (objM2597O0OOoO0OOo != null) {
                map.put(strM2603O0oO0O0oO0, objM2597O0OOoO0OOo);
            }
        }
        return map;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static HashMap m2601O0o0OO0o0O(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        HashMap map = new HashMap();
        while (true) {
            String strM2603O0oO0O0oO0 = m2603O0oO0O0oO0(c6454Oo0oOOo0oO);
            int iM2604O0oOOO0oOO = m2604O0oOOO0oOO(c6454Oo0oOOo0oO);
            if (iM2604O0oOOO0oOO == 9) {
                return map;
            }
            Object objM2597O0OOoO0OOo = m2597O0OOoO0OOo(c6454Oo0oOOo0oO, iM2604O0oOOO0oOO);
            if (objM2597O0OOoO0OOo != null) {
                map.put(strM2603O0oO0O0oO0, objM2597O0OOoO0OOo);
            }
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static ArrayList m2602O0o0oO0o0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17519OooOoOooOo = c6454Oo0oOOo0oO.m17519OooOoOooOo();
        ArrayList arrayList = new ArrayList(iM17519OooOoOooOo);
        for (int i = 0; i < iM17519OooOoOooOo; i++) {
            Object objM2597O0OOoO0OOo = m2597O0OOoO0OOo(c6454Oo0oOOo0oO, m2604O0oOOO0oOO(c6454Oo0oOOo0oO));
            if (objM2597O0OOoO0OOo != null) {
                arrayList.add(objM2597O0OOoO0OOo);
            }
        }
        return arrayList;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static String m2603O0oO0O0oO0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        c6454Oo0oOOo0oO.m17530o00Oo00O(iM17523OoooOooo);
        return new String(c6454Oo0oOOo0oO.m17486O000oO000o(), iM17487O00ooO00oo, iM17523OoooOooo);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static int m2604O0oOOO0oOO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        return c6454Oo0oOOo0oO.m17514OoOooOoOoo();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public long[] m2605O000oO000o() {
        return this.f3185oOOoooOOoo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long[] m2606O00ooO00oo() {
        return this.f3186oOoOoOoO;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long m2607oOOoooOOoo() {
        return this.f3187oOooooOooo;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean mo2608oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j) {
        if (m2604O0oOOO0oOO(c6454Oo0oOOo0oO) != 2 || !"onMetaData".equals(m2603O0oO0O0oO0(c6454Oo0oOOo0oO)) || c6454Oo0oOOo0oO.m17533oOooOoOooO() == 0 || m2604O0oOOO0oOO(c6454Oo0oOOo0oO) != 8) {
            return false;
        }
        HashMap mapM2600O0o00O0o00 = m2600O0o00O0o00(c6454Oo0oOOo0oO);
        Object obj = mapM2600O0o00O0o00.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > AudioStats.AUDIO_AMPLITUDE_NONE) {
                this.f3187oOooooOooo = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapM2600O0o00O0o00.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f3186oOoOoOoO = new long[size];
                this.f3185oOOoooOOoo = new long[size];
                for (int i = 0; i < size; i++) {
                    Object obj5 = list.get(i);
                    Object obj6 = list2.get(i);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f3186oOoOoOoO = new long[0];
                        this.f3185oOOoooOOoo = new long[0];
                        break;
                    }
                    this.f3186oOoOoOoO[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f3185oOOoooOOoo[i] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean mo2609oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        return true;
    }
}
