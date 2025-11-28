package p040O0oooO0ooo;

import android.graphics.Path;
import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.Collections;
import p032O0oOOO0oOO.O00ooO00oo;
import p032O0oOOO0oOO.oOOoooOOoo;
import p033O0oOoO0oOo.O000oO000o;
import p033O0oOoO0oOo.O0O0oO0O0o;
import p074OOOoOOOo.oOoOoOoO;
import p085OOoOOOoO.C1117oOooOoOooO;

/* renamed from: O0oooŷO0oooـŷ.O0oOoųO0oOoৈų */
/* loaded from: classes3.dex */
public abstract class AbstractC0978O0oOoO0oOo {

    /* renamed from: oOooOęoOooOၑę */
    public static final oOoOoOoO.oOooOoOooO f1050oOooOoOooO = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO("nm", "g", "o", IVideoEventLogger.LOG_CALLBACK_TIME, "s", "e", "r", "hd");

    /* renamed from: oOoooĚoOoooюĚ */
    public static final oOoOoOoO.oOooOoOooO f1051oOooooOooo = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO("p", "k");

    /* renamed from: oOooOęoOooOၑę */
    public static O000oO000o m844oOooOoOooO(oOoOoOoO oooooooo, C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        oOOoooOOoo oooooooooo = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strMo1543Oo0OoOo0Oo = null;
        O0O0oO0O0o o0O0oO0O0o = null;
        p032O0oOOO0oOO.oOoOoOoO ooooooooM890O0O0oO0O0o = null;
        O00ooO00oo o00ooO00ooM892O0Oo0O0Oo0 = null;
        O00ooO00oo o00ooO00ooM892O0Oo0O0Oo02 = null;
        boolean zMo1539O0ooO0oo = false;
        while (oooooooo.mo1538O0oO0O0oO0()) {
            switch (oooooooo.mo1545OoOooOoOoo(f1050oOooOoOooO)) {
                case 0:
                    strMo1543Oo0OoOo0Oo = oooooooo.mo1543Oo0OoOo0Oo();
                    break;
                case 1:
                    oooooooo.mo1535O0Oo0O0Oo0();
                    int iMo1541Oo00oOo00o = -1;
                    while (oooooooo.mo1538O0oO0O0oO0()) {
                        int iMo1545OoOooOoOoo = oooooooo.mo1545OoOooOoOoo(f1051oOooooOooo);
                        if (iMo1545OoOooOoOoo == 0) {
                            iMo1541Oo00oOo00o = oooooooo.mo1541Oo00oOo00o();
                        } else if (iMo1545OoOooOoOoo != 1) {
                            oooooooo.mo1546Ooo00Ooo00();
                            oooooooo.mo1547Ooo0OOoo0O();
                        } else {
                            ooooooooM890O0O0oO0O0o = AbstractC0993oOOoooOOoo.m890O0O0oO0O0o(oooooooo, c2427O0OooO0Ooo, iMo1541Oo00oOo00o);
                        }
                    }
                    oooooooo.mo1537O0o00O0o00();
                    break;
                case 2:
                    oooooooooo = AbstractC0993oOOoooOOoo.m891O0OOoO0OOo(oooooooo, c2427O0OooO0Ooo);
                    break;
                case 3:
                    o0O0oO0O0o = oooooooo.mo1541Oo00oOo00o() == 1 ? O0O0oO0O0o.LINEAR : O0O0oO0O0o.RADIAL;
                    break;
                case 4:
                    o00ooO00ooM892O0Oo0O0Oo0 = AbstractC0993oOOoooOOoo.m892O0Oo0O0Oo0(oooooooo, c2427O0OooO0Ooo);
                    break;
                case 5:
                    o00ooO00ooM892O0Oo0O0Oo02 = AbstractC0993oOOoooOOoo.m892O0Oo0O0Oo0(oooooooo, c2427O0OooO0Ooo);
                    break;
                case 6:
                    fillType = oooooooo.mo1541Oo00oOo00o() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zMo1539O0ooO0oo = oooooooo.mo1539O0ooO0oo();
                    break;
                default:
                    oooooooo.mo1546Ooo00Ooo00();
                    oooooooo.mo1547Ooo0OOoo0O();
                    break;
            }
        }
        if (oooooooooo == null) {
            oooooooooo = new oOOoooOOoo(Collections.singletonList(new C1117oOooOoOooO(100)));
        }
        return new O000oO000o(strMo1543Oo0OoOo0Oo, o0O0oO0O0o, fillType, ooooooooM890O0O0oO0O0o, oooooooooo, o00ooO00ooM892O0Oo0O0Oo0, o00ooO00ooM892O0Oo0O0Oo02, null, null, zMo1539O0ooO0oo);
    }
}
