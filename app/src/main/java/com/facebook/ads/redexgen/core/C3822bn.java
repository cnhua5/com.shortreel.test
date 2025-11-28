package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.bn */
/* loaded from: assets/audience_network.dex */
public final class C3822bn implements InterfaceC3516Sh {
    public static byte[] A04;
    public Context A00;
    public final InterfaceC3515Sg A02;
    public final AtomicBoolean A03 = new AtomicBoolean(false);
    public C3513Se A01 = A00();

    static {
        A03();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 81);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{113, 101, 122, 106, 102, 112, 97, 97, 124, 123, 114, 102, 106, 126, 112, 108};
    }

    public C3822bn(Context context, InterfaceC3515Sg interfaceC3515Sg) {
        this.A00 = context;
        this.A02 = interfaceC3515Sg;
    }

    private C3513Se A00() {
        return C3513Se.A00(AbstractC3589Ve.A00(this.A00).getString(A01(0, 16, 100), null));
    }

    private void A02() {
        this.A02.ABw(new C3879ci(this));
    }

    public final void A04(String[] strArr, Integer num, Integer num2) {
        C3513Se c3513Se = new C3513Se(strArr, num, num2);
        C3513Se newSettings = this.A01;
        if (c3513Se.equals(newSettings)) {
            return;
        }
        this.A01 = c3513Se;
        this.A03.set(true);
        SharedPreferences.Editor editorEdit = AbstractC3589Ve.A00(this.A00).edit();
        C3513Se newSettings2 = this.A01;
        editorEdit.putString(A01(0, 16, 100), newSettings2.A07()).apply();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3516Sh
    public final C3513Se A7c() {
        A02();
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3516Sh
    public final boolean AAY() {
        A02();
        if (this.A01 == null) {
            return false;
        }
        Set<String> setA0a = U7.A0a(this.A00);
        String identifier = this.A01.A07();
        Iterator<String> it = setA0a.iterator();
        while (it.hasNext()) {
            if (identifier.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3516Sh
    public final boolean AJC() {
        A02();
        return this.A03.getAndSet(false);
    }
}
