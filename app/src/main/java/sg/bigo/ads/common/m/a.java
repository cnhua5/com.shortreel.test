package sg.bigo.ads.common.m;

import sg.bigo.ads.common.utils.q;

/* loaded from: classes8.dex */
public final class a {
    private static final int[] a = {1, 3, 4, 2, 7, 9, 10};
    private static final int[] b = {2, 7, 9, 10};

    public static boolean a() {
        String str;
        String strValueOf;
        String strConcat;
        if (b()) {
            String strB = b.b();
            if (q.a((CharSequence) strB)) {
                sg.bigo.ads.common.t.a.a(0, 3, "GdprHelper", "purposeConsents is empty, so return true");
            } else {
                if (strB.length() < 11) {
                    strConcat = "purposeConsents length < 11, so return false";
                    sg.bigo.ads.common.t.a.a(0, 3, "GdprHelper", strConcat);
                    return false;
                }
                for (int i : a) {
                    if (strB.charAt(i - 1) == '0') {
                        str = "purposeConsents return false ,the checkBit is: ";
                        strValueOf = String.valueOf(i);
                        break;
                    }
                }
            }
            String strD = b.d();
            if (q.a((CharSequence) strD)) {
                sg.bigo.ads.common.t.a.a(0, 3, "GdprHelper", "purposeLegitimateInterests is empty, so return true");
            } else {
                if (strD.length() < 11) {
                    strConcat = "purposeLegitimateInterests length < 11, so return false";
                    sg.bigo.ads.common.t.a.a(0, 3, "GdprHelper", strConcat);
                    return false;
                }
                for (int i2 : b) {
                    if (strD.charAt(i2 - 1) == '0') {
                        str = "purposeLegitimateInterests return false ,the checkBit is: ";
                        strValueOf = String.valueOf(i2);
                        strConcat = str.concat(strValueOf);
                        sg.bigo.ads.common.t.a.a(0, 3, "GdprHelper", strConcat);
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean b() {
        return b.c() == 1;
    }
}
