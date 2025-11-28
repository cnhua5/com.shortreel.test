package com.thinkup.basead.o0;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class o {
    public int m;
    public int m0;
    public long mn;
    public boolean mo;
    public int n;
    public long n0;
    public o nn;
    public float[] no;
    public int o;
    public int o0;
    public int om;
    public int on;
    public int oo;
    public int mm = -1;
    public int nm = 0;

    public static class m {
        public static final int m = 1;
        public static final int n = 2;
        public static final int o = 0;
        public static final int o0 = 3;
        public static final int oo = 4;
    }

    /* renamed from: com.thinkup.basead.o0.o$o, reason: collision with other inner class name */
    public static class C0495o {
        public static final int m = 2;
        public static final int n = 3;
        public static final int o = 1;
    }

    private boolean o() {
        return this.o > 0 || this.m > 0 || this.n > 0 || this.o0 > 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AdClickRecord{clickDownX=");
        sb.append(this.o);
        sb.append(", clickDownY=");
        sb.append(this.m);
        sb.append(", clickUpX=");
        sb.append(this.n);
        sb.append(", clickUpY=");
        sb.append(this.o0);
        sb.append(", clickRelateDownX=");
        sb.append(this.oo);
        sb.append(", clickRelateDownY=");
        sb.append(this.om);
        sb.append(", clickRelateUpX=");
        sb.append(this.on);
        sb.append(", clickRelateUpY=");
        sb.append(this.m0);
        sb.append(", isDeeplinkClick=");
        sb.append(this.mo);
        sb.append(", downloadType=");
        sb.append(this.mm);
        sb.append(", clickDownTimeMs=");
        sb.append(this.mn);
        sb.append(", clickUpTimeMs=");
        sb.append(this.n0);
        sb.append(", trackingClickType=");
        sb.append(this.nm);
        sb.append(", shakeMaxAccValues=");
        sb.append(this.no);
        sb.append(", innerAdClickRecord=[");
        o oVar = this.nn;
        sb.append(oVar == null ? AbstractJsonLexerKt.NULL : oVar.toString());
        sb.append("]}");
        return sb.toString();
    }
}
