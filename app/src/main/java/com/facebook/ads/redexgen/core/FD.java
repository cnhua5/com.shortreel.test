package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* loaded from: assets/audience_network.dex */
public final class FD extends AbstractC3464Qg implements InterfaceC3655Xu {
    public static String[] A08 = {"biNTtjxa0xULALtZEUOcP", "rMVpYr4hwZgX", "y0rebd1hOaNR", "snwXdVXwO66aPvNuuMD2", "jxkMgVVp1g5", "Dcah1JX", "lglxOXHbCZFpcLf1TWQPAMUDis4zLCZx", "n80A5ryznQOlcAJIvKv7FeLq2ck19EHB"};
    public N3 A00;
    public AbstractC3989eW A01;
    public C3990eX A02;
    public C3990eX A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final C3917dL A06;
    public final C29395h A07;

    public FD(C29395h c29395h, SparseBooleanArray sparseBooleanArray, C3990eX c3990eX, int i, C3917dL c3917dL, N3 n3) {
        super(c29395h);
        this.A06 = c3917dL;
        this.A07 = c29395h;
        this.A05 = sparseBooleanArray;
        this.A02 = c3990eX;
        this.A04 = i;
        this.A00 = n3;
    }

    private void A05(US us, XH xh, String str, C3884cn c3884cn) {
        if (this.A05.get(c3884cn.A02())) {
            return;
        }
        if (this.A03 != null) {
            this.A03.A0V();
            String[] strArr = A08;
            if (strArr[1].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "sEemyGdXpNnP2WRBMWcD";
            strArr2[0] = "kawPFcVLuq3VyedHvbBIc";
            this.A03 = null;
        }
        this.A01 = new FF(this, str, c3884cn, us, c3884cn.A04(), xh);
        this.A03 = new C3990eX(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new FE(this, c3884cn));
    }

    public final void A0p(C3884cn c3884cn, US us, SF sf, XH xh, String str, int i, int i2, int i3) {
        int iA02 = c3884cn.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(iA02));
        this.A07.setupNativeCtaExtension(c3884cn);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i, -2);
        int rightMargin = iA02 == 0 ? i3 : i2;
        if (iA02 < this.A04 - 1) {
            i3 = i2;
        }
        String[] strArr = A08;
        if (strArr[1].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[1] = "ng4t5bAKqCWK";
        strArr2[2] = "n9xBZs9SEWUc";
        marginLayoutParams.setMargins(rightMargin, 0, i3, 0);
        String strA08 = c3884cn.A03().A0H().A08();
        String strA09 = c3884cn.A03().A0H().A09();
        this.A07.setIsVideo(!TextUtils.isEmpty(strA09));
        if (this.A07.A1T()) {
            this.A07.setVideoPlaceholderUrl(strA08);
            this.A07.setVideoUrl(sf.A0T(strA09));
        } else {
            this.A07.setImageUrl(strA08);
        }
        this.A07.setLayoutParams(marginLayoutParams);
        this.A07.setCTAInfo(c3884cn.A03().A0J(), c3884cn.A04());
        this.A07.A1U(c3884cn.A04());
        A05(us, xh, str, c3884cn);
    }

    public final void A0q(C3990eX c3990eX) {
        this.A02 = c3990eX;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3655Xu
    public final void AIV() {
        this.A07.A1O();
    }
}
