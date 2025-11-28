package com.facebook.ads.redexgen.core;

import android.view.View;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.pu */
/* loaded from: assets/audience_network.dex */
public final class C4641pu<ModelType, StateType> {
    public static byte[] A0A;
    public static final C4641pu A0B;
    public EnumC4642pv A00;
    public EnumC4633pl A01;
    public String A02;
    public boolean A03;
    public final boolean A04;
    public final C4641pu A05;
    public final ModelType A06;
    public final StateType A07;
    public final String A08;
    public final List<ViewpointAction<ModelType, StateType>> A09;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 26);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0A = new byte[]{78, 113, 125, 111, 104, 119, 113, 118, 108, 92, 121, 108, 121, 56, 107, 112, 119, 109, 116, 124, 56, 118, 119, 108, 56, 123, 119, 118, 108, 121, 113, 118, 56, 121, 56, 110, 113, 125, 111, 56, 121, 107, 56, 117, 119, 124, 125, 116, 83, 91, 70, 66, 79};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A03(InterfaceC4632pk interfaceC4632pk) {
        Iterator<ViewpointAction<ModelType, StateType>> it = this.A09.iterator();
        while (it.hasNext()) {
            it.next().A6J(this, interfaceC4632pk);
        }
        EnumC4633pl enumC4633plA9M = interfaceC4632pk.A9M(this);
        this.A01 = enumC4633plA9M;
        if (enumC4633plA9M == EnumC4633pl.A02) {
            this.A03 = true;
        }
    }

    static {
        A02();
        A0B = new C4641pu(null, null, A01(48, 5, 44), A01(48, 5, 44), Collections.emptyList(), A0B, false);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pw != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    /* JADX WARN: Illegal instructions before constructor call */
    public C4641pu(C4643pw<ModelType, StateType> c4643pw) {
        List listEmptyList;
        Object obj = c4643pw.A03;
        Object obj2 = c4643pw.A04;
        String str = c4643pw.A06;
        String str2 = c4643pw.A06;
        if (c4643pw.A01 == null) {
            listEmptyList = Collections.emptyList();
        } else {
            listEmptyList = c4643pw.A01;
        }
        this(obj, obj2, str, str2, listEmptyList, c4643pw.A00, c4643pw.A02);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    public C4641pu(ModelType modeltype, StateType statetype, String str, String str2, List<ViewpointAction<ModelType, StateType>> list, C4641pu c4641pu, boolean z) {
        this.A00 = EnumC4642pv.A02;
        if (!(modeltype instanceof View)) {
            this.A06 = modeltype;
            this.A07 = statetype;
            this.A08 = str;
            this.A02 = str2;
            this.A05 = c4641pu;
            this.A03 = false;
            this.A09 = list;
            this.A04 = z;
            return;
        }
        throw new IllegalArgumentException(A01(0, 48, 2));
    }

    public static <ModelType, StateType> C4643pw<ModelType, StateType> A00(ModelType model, StateType state, String str) {
        return new C4643pw<>(model, state, str);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    public final boolean A04() {
        return this.A03;
    }
}
