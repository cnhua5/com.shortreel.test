package com.facebook.ads.redexgen.core;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC29947k extends AbstractC4514nW<C29937j, AbstractC29927i, C4332kM> implements InterfaceC4333kN {
    public static byte[] A01;
    public static String[] A02 = {"gN8", "v0q6HziqC5r28rLi1ZsQmD2OK0fgspik", "XftI4eRfVNg33Op0jQPz8O6PbCkMHbWE", "SdzNGuU6dc81VqISrLBD", "AmzsDcSyCxTNGO", "BjhKb3Az99p878kvj1gxEmyEzdFIjRD", "VkdZ1nUYKY17rCLbk1Npuh3A0WHSXOLE", "WDjquUi0atGhsKhHWhKEDeyGOzHRt12i"};
    public final String A00;

    public static String A0L(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] - i3) - 100);
            if (A02[0].length() != 3) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[2] = "7OO3CpMfw2stGNBOXFHDwltwdlKTQaUN";
            strArr[7] = "XdJDd6VP529P2X7c3MAKusUlyNrjc2WF";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0M() {
        if (A02[0].length() != 3) {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[5] = "V56IsTeJwH5mFHCmn3IS5snx7jCRlGG";
        strArr[4] = "owU73l6HwKvTqc";
        A01 = new byte[]{28, 53, 44, 63, 55, 44, 42, 59, 44, 43, -25, 43, 44, 42, 54, 43, 44, -25, 44, 57, 57, 54, 57};
    }

    public abstract J7 A0g(byte[] bArr, int i, boolean z) throws C4332kM;

    static {
        A0M();
    }

    public AbstractC29947k(String str) {
        super(new C29937j[2], new AbstractC29927i[2]);
        this.A00 = str;
        A0d(1024);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.0w] */
    @Override // com.facebook.ads.redexgen.core.AbstractC4514nW
    /* renamed from: A0H, reason: merged with bridge method [inline-methods] */
    public final C28260w A0c() {
        return new AbstractC29927i(this) { // from class: com.facebook.ads.redexgen.X.0w
            public final AbstractC29947k A00;

            {
                this.A00 = this;
            }

            @Override // com.facebook.ads.redexgen.core.AbstractC29927i, com.facebook.ads.redexgen.core.AbstractC4515nX
            public final void A0B() {
                this.A00.A0h(this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC4514nW
    /* renamed from: A0I, reason: merged with bridge method [inline-methods] */
    public final C4332kM A0Y(C29937j c29937j, AbstractC29927i abstractC29927i, boolean z) {
        try {
            ByteBuffer inputData = (ByteBuffer) C3M.A01(c29937j.A02);
            abstractC29927i.A0C(c29937j.A01, A0g(inputData.array(), inputData.limit(), z), c29937j.A00);
            abstractC29927i.A01(Integer.MIN_VALUE);
            return null;
        } catch (C4332kM e) {
            return e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC4514nW
    /* renamed from: A0J, reason: merged with bridge method [inline-methods] */
    public final C4332kM A0Z(Throwable th) {
        return new C4332kM(A0L(0, 23, 99), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC4514nW
    /* renamed from: A0K, reason: merged with bridge method [inline-methods] */
    public final C29937j A0a() {
        return new C29937j();
    }

    public final void A0h(AbstractC29927i abstractC29927i) {
        super.A0f(abstractC29927i);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4333kN
    public final void AIx(long j) {
    }
}
