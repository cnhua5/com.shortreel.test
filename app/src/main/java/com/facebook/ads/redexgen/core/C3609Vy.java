package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Vy, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C3609Vy {
    public static String[] A01 = {"0TBfSTrFZZIPTbjcv3YvZ5KQe5wh6M4Z", "Y", "skEIHJjGP8F0E9LHs3c03M6jOmkdnZrb", "lNiM6G1VkMzjPhI0VWbHd", "xoZoqEy9j11lJxTnOEXOmkmQN9dBXrj3", "0lNV7cA9G3CxYQK", "ZSiJ5Be21P36sCEypxWEkyax05PjjigP", "3dFveWP5h629GmfNhsyVO5v38YfKmNKK"};
    public static final ThreadLocal<C3609Vy> A02 = new ThreadLocal<>();
    public final C3592Vh A00 = new C3592Vh();

    public static C3592Vh A00() {
        return A02().A00;
    }

    public static C3592Vh A01(C3608Vx c3608Vx) {
        C3592Vh currentStackTraces = new C3592Vh(A00());
        currentStackTraces.add(c3608Vx);
        return currentStackTraces;
    }

    public static C3609Vy A02() {
        C3609Vy c3609Vy = A02.get();
        if (c3609Vy == null) {
            C3609Vy c3609Vy2 = new C3609Vy();
            A02.set(c3609Vy2);
            return c3609Vy2;
        }
        return c3609Vy;
    }

    public static void A03(AbstractRunnableC3604Vt abstractRunnableC3604Vt) {
        C3592Vh c3592VhA06 = abstractRunnableC3604Vt.A06();
        if (c3592VhA06 != null) {
            C3592Vh createRunnableAsyncStackTrace = A02().A00;
            createRunnableAsyncStackTrace.addAll(c3592VhA06);
        }
    }

    public static void A04(AbstractRunnableC3604Vt abstractRunnableC3604Vt) {
        C3592Vh c3592VhA06 = abstractRunnableC3604Vt.A06();
        if (c3592VhA06 != null) {
            C3592Vh c3592Vh = A02().A00;
            String[] strArr = A01;
            if (strArr[1].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[0] = "6tfOksRsBjIBNQljvPHCCYkD1Hr87lb7";
            c3592Vh.removeAll(c3592VhA06);
        }
    }
}
