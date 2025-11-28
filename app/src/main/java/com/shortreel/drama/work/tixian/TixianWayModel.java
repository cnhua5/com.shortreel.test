package com.shortreel.drama.work.tixian;

import androidx.annotation.Keep;
import com.shortreel.drama.R$mipmap;

@Keep
/* loaded from: classes6.dex */
public class TixianWayModel {
    public static final int WAY_Algar = 6;
    public static final int WAY_Claro = 7;
    public static final int WAY_PayPal = 2;
    public static final int WAY_Pix = 3;
    public static final int WAY_aMe = 4;
    public static final int WAY_mercado_page = 5;
    public static final int WAY_nextel = 8;
    public static final int WAY_payBank = 0;
    public static final int WAY_picPay = 1;
    public boolean isSelect;
    public int way;

    public TixianWayModel(int i) {
        this.way = i;
    }

    public int getResId() {
        switch (this.way) {
            case 0:
                return R$mipmap.reelact_img_pay_0;
            case 1:
                return R$mipmap.reelact_img_pay_1;
            case 2:
                return R$mipmap.reelact_img_pay_2;
            case 3:
                return R$mipmap.reelact_img_pay_3;
            case 4:
                return R$mipmap.reelact_img_pay_4;
            case 5:
                return R$mipmap.reelact_img_pay_5;
            case 6:
                return R$mipmap.reelact_img_pay_6;
            case 7:
                return R$mipmap.reelact_img_pay_7;
            case 8:
                return R$mipmap.reelact_img_pay_8;
            default:
                return 0;
        }
    }

    public TixianWayModel(int i, boolean z) {
        this.way = i;
        this.isSelect = z;
    }
}
