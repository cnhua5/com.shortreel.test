package com.bytedance.sdk.component.fxn;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public class zu {
    public final String bh;
    public final int fxn;
    public final String gff;
    public final String hm;
    public final String kg;
    public final String rb;

    /* renamed from: sg, reason: collision with root package name */
    public final String f20004sg;
    public final String tw;

    public static final class fxn {
        private String bh;
        private String fxn;
        private String gff;
        private String hm;
        private String kg;
        private String rb;

        /* renamed from: sg, reason: collision with root package name */
        private String f20005sg;

        private fxn() {
        }

        public fxn bh(String str) {
            this.bh = str;
            return this;
        }

        public fxn fxn(String str) {
            this.fxn = str;
            return this;
        }

        public fxn gff(String str) {
            this.gff = str;
            return this;
        }

        public fxn hm(String str) {
            this.hm = str;
            return this;
        }

        public fxn kg(String str) {
            this.kg = str;
            return this;
        }

        public fxn rb(String str) {
            this.rb = str;
            return this;
        }

        public fxn sg(String str) {
            this.f20005sg = str;
            return this;
        }

        public zu fxn() {
            return new zu(this);
        }
    }

    public static fxn fxn() {
        return new fxn();
    }

    public String toString() {
        return "methodName: " + this.hm + ", params: " + this.rb + ", callbackId: " + this.bh + ", type: " + this.gff + ", version: " + this.kg + ", ";
    }

    private zu(String str, int i) {
        this.kg = null;
        this.gff = null;
        this.hm = null;
        this.rb = null;
        this.bh = str;
        this.f20004sg = null;
        this.fxn = i;
        this.tw = null;
    }

    public static zu fxn(String str, int i) {
        return new zu(str, i);
    }

    public static boolean fxn(zu zuVar) {
        return zuVar == null || zuVar.fxn != 1 || TextUtils.isEmpty(zuVar.hm) || TextUtils.isEmpty(zuVar.rb);
    }

    private zu(fxn fxnVar) {
        this.kg = fxnVar.fxn;
        this.gff = fxnVar.kg;
        this.hm = fxnVar.gff;
        this.rb = fxnVar.hm;
        this.bh = fxnVar.rb;
        this.f20004sg = fxnVar.bh;
        this.fxn = 1;
        this.tw = fxnVar.f20005sg;
    }
}
