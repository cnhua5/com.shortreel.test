package com.thinkup.core.common.o;

import android.text.TextUtils;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class on {
    private String m;
    private String n;
    private String o;
    private int o0;
    private String oo;

    public final String m() {
        return TextUtils.isEmpty(this.m) ? "" : this.m;
    }

    public final String n() {
        return TextUtils.isEmpty(this.n) ? "" : this.n;
    }

    public final String o() {
        return TextUtils.isEmpty(this.o) ? "" : this.o;
    }

    public final int o0() {
        return this.o0;
    }

    public final String oo() {
        return TextUtils.isEmpty(this.oo) ? "" : this.oo;
    }

    public final String toString() {
        return "AdxOfferTrackingRecordBean{placementId='" + this.o + "', dspId='" + this.m + "', offerId='" + this.n + "', tkType=" + this.o0 + ", extraInfo='" + this.oo + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public final void o0(String str) {
        this.oo = str;
    }

    public final void m(String str) {
        this.m = str;
    }

    public final void n(String str) {
        this.n = str;
    }

    public final void o(String str) {
        this.o = str;
    }

    public final void o(int i) {
        this.o0 = i;
    }
}
