package com.kwai.network.a;

/* loaded from: classes6.dex */
public class bh implements mg {
    public final String a;
    public final a b;
    public final yf c;
    public final yf d;
    public final yf e;

    public enum a {
        Simultaneously,
        Individually;

        public static a a(int i) {
            if (i == 1) {
                return Simultaneously;
            }
            if (i == 2) {
                return Individually;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i);
        }
    }

    public bh(String str, a aVar, yf yfVar, yf yfVar2, yf yfVar3) {
        this.a = str;
        this.b = aVar;
        this.c = yfVar;
        this.d = yfVar2;
        this.e = yfVar3;
    }

    @Override // com.kwai.network.a.mg
    public he a(wd wdVar, ch chVar) {
        return new we(chVar, this);
    }

    public String b() {
        return this.a;
    }

    public yf c() {
        return this.e;
    }

    public yf d() {
        return this.c;
    }

    public a e() {
        return this.b;
    }

    public String toString() {
        return "Trim Path: {start: " + this.c + ", end: " + this.d + ", offset: " + this.e + "}";
    }

    public yf a() {
        return this.d;
    }
}
