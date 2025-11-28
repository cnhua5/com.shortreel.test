package com.bytedance.sdk.openadsdk.hm.rb.kg;

import com.bytedance.sdk.openadsdk.core.model.jz;

/* loaded from: classes4.dex */
public class ckl {
    private long fxn;
    private int gff;
    private com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff hm;
    private String kg;
    private jz rb;

    public static class fxn {
        private int bh;
        private int hie;
        private int jq;
        private com.bykv.vk.openvk.fxn.fxn.fxn.gff.fxn mvp;

        /* renamed from: sg, reason: collision with root package name */
        private int f20204sg;
        private int tw;
        private long fxn = 0;
        private long kg = 0;
        private long gff = 0;
        private long hm = 0;
        private boolean rb = false;
        private boolean dgx = false;

        private void zu() {
            long j = this.gff;
            if (j > 0) {
                long j2 = this.fxn;
                if (j2 > j) {
                    long j3 = j2 % j;
                    this.fxn = j3;
                    if (j3 == 0) {
                        this.fxn = j;
                    }
                }
            }
        }

        public int bh() {
            return this.f20204sg;
        }

        public boolean dgx() {
            return this.dgx;
        }

        public long fxn() {
            return this.hm;
        }

        public long gff() {
            return this.kg;
        }

        public int hie() {
            return this.hie;
        }

        public long hm() {
            return this.gff;
        }

        public int jq() {
            return this.jq;
        }

        public long kg() {
            return this.fxn;
        }

        public boolean mvp() {
            return this.rb;
        }

        public int rb() {
            return this.bh;
        }

        public com.bykv.vk.openvk.fxn.fxn.fxn.gff.fxn rlu() {
            return this.mvp;
        }

        public int sg() {
            long j = this.gff;
            if (j <= 0) {
                return 0;
            }
            return Math.min((int) ((this.fxn * 100) / j), 100);
        }

        public int tw() {
            return this.tw;
        }

        public void fxn(long j) {
            this.hm = j;
        }

        public void gff(long j) {
            this.kg = j;
        }

        public void hm(long j) {
            this.gff = j;
            zu();
        }

        public void kg(long j) {
            this.fxn = j;
            zu();
        }

        public void fxn(int i) {
            this.bh = i;
        }

        public void gff(int i) {
            this.tw = i;
        }

        public void fxn(boolean z) {
            this.rb = z;
        }

        public void hm(int i) {
            this.hie = i;
        }

        public void kg(int i) {
            this.f20204sg = i;
        }

        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.fxn fxnVar) {
            this.mvp = fxnVar;
        }
    }

    public ckl(long j, String str, int i, com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, jz jzVar) {
        this.fxn = j;
        this.kg = str;
        this.gff = i;
        this.hm = gffVar;
        this.rb = jzVar;
    }

    public long fxn() {
        return this.fxn;
    }

    public int gff() {
        return this.gff;
    }

    public com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff hm() {
        return this.hm;
    }

    public String kg() {
        return this.kg;
    }

    public jz rb() {
        return this.rb;
    }
}
