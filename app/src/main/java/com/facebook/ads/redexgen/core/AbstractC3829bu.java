package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* renamed from: com.facebook.ads.redexgen.X.bu */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3829bu {
    public static String[] A00 = {"M7M7680JiQXMJzeuHBUdBK3CqcsunIE3", "7YJQc0MEUr6fNb1HoLhvfznehf2fNPi1", "fqXve0BGHc", "EJDyhBK8ScH8NN0H4G45MCvGKFSIU6i3", "lE5hsHUrpnTpaSUAUiDOdKdDJm2EXpBt", "fXhWa5fzMs", "jGMjXmbPjJmsUXbAj46daPhZmilD9JtA", "gy7nSuWAyo"};
    public static final Map<String, WeakReference<C3828bt>> A01 = new HashMap();

    public static int A00() {
        Map<String, WeakReference<C3828bt>> map = A01;
        if (A00[4].charAt(3) != 'h') {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[3] = "KcOG1rzwVGm5OqslsWQoAqhkYEC7FRij";
        strArr[1] = "Dhj4Lprngz6YVn4AutwbBiUWJOZdaDii";
        return map.size();
    }

    public static C3828bt A01(C3917dL c3917dL, AbstractC4192hy abstractC4192hy, int i, InterfaceC3826br interfaceC3826br) throws JSONException {
        C3828bt c3828bt = new C3828bt(c3917dL, abstractC4192hy, c3917dL.A02().A0A(), i);
        c3828bt.A0b(interfaceC3826br);
        c3828bt.A0X();
        A01.put(abstractC4192hy.A17(), new WeakReference<>(c3828bt));
        return c3828bt;
    }

    public static C3828bt A02(String str) {
        WeakReference<C3828bt> weakReference = A01.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void A03(AbstractC4192hy abstractC4192hy, C3828bt c3828bt) {
        A01.put(abstractC4192hy.A17(), new WeakReference<>(c3828bt));
    }

    public static void A04(String str) {
        A01.remove(str);
    }
}
