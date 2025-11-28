package com.bytedance.adsdk.kg;

import android.graphics.Bitmap;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class hie {
    private final String bh;
    private Bitmap dgx;
    private final int fxn;
    private final String gff;
    private final JSONArray hie;
    private final String hm;
    private final int[][] jq;
    private final int kg;
    private final String rb;

    /* renamed from: sg, reason: collision with root package name */
    private final List<fxn> f19901sg;
    private final String tw;

    public static class fxn {
        public int bh;
        public int fxn;
        public String gff;
        public String hm;
        public int kg;
        public int rb;

        /* renamed from: sg, reason: collision with root package name */
        public String f19902sg;
    }

    public hie(int i, int i2, String str, String str2, String str3, String str4, List<fxn> list, String str5, int[][] iArr, JSONArray jSONArray) {
        this.fxn = i;
        this.kg = i2;
        this.gff = str;
        this.hm = str2;
        this.rb = str3;
        this.bh = str4;
        this.f19901sg = list;
        this.tw = str5;
        this.jq = iArr;
        this.hie = jSONArray;
    }

    public int[][] bh() {
        return this.jq;
    }

    public Bitmap dgx() {
        return this.dgx;
    }

    public int fxn() {
        return this.fxn;
    }

    public List<fxn> gff() {
        return this.f19901sg;
    }

    public String hie() {
        return this.rb;
    }

    public String hm() {
        return this.bh;
    }

    public String jq() {
        return this.hm;
    }

    public int kg() {
        return this.kg;
    }

    public String rb() {
        return this.tw;
    }

    public JSONArray sg() {
        return this.hie;
    }

    public String tw() {
        return this.gff;
    }

    public void fxn(Bitmap bitmap) {
        this.dgx = bitmap;
    }
}
