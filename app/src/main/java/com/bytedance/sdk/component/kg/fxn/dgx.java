package com.bytedance.sdk.component.kg.fxn;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public abstract class dgx implements Cloneable {
    public long bh;
    public List<tw> fxn;
    public TimeUnit gff;
    public long hm;
    public long kg;
    public TimeUnit rb;

    /* renamed from: sg, reason: collision with root package name */
    public TimeUnit f20010sg;

    public dgx(fxn fxnVar) {
        this.kg = fxnVar.kg;
        this.hm = fxnVar.hm;
        this.bh = fxnVar.bh;
        List<tw> list = fxnVar.fxn;
        this.gff = fxnVar.gff;
        this.rb = fxnVar.rb;
        this.f20010sg = fxnVar.f20011sg;
        this.fxn = list;
    }

    public abstract hm fxn();

    public abstract kg fxn(mvp mvpVar);

    public fxn kg() {
        return new fxn(this);
    }

    public static final class fxn {
        public long bh;
        public final List<tw> fxn;
        public TimeUnit gff;
        public long hm;
        public long kg;
        public TimeUnit rb;

        /* renamed from: sg, reason: collision with root package name */
        public TimeUnit f20011sg;

        public fxn() {
            this.fxn = new ArrayList();
            this.kg = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.gff = timeUnit;
            this.hm = 10000L;
            this.rb = timeUnit;
            this.bh = 10000L;
            this.f20011sg = timeUnit;
        }

        public fxn fxn(long j, TimeUnit timeUnit) {
            this.kg = j;
            this.gff = timeUnit;
            return this;
        }

        public fxn gff(long j, TimeUnit timeUnit) {
            this.bh = j;
            this.f20011sg = timeUnit;
            return this;
        }

        public fxn kg(long j, TimeUnit timeUnit) {
            this.hm = j;
            this.rb = timeUnit;
            return this;
        }

        public fxn fxn(tw twVar) {
            this.fxn.add(twVar);
            return this;
        }

        public dgx fxn() {
            return com.bytedance.sdk.component.kg.fxn.fxn.fxn.fxn(this);
        }

        public fxn(String str) {
            this.fxn = new ArrayList();
            this.kg = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.gff = timeUnit;
            this.hm = 10000L;
            this.rb = timeUnit;
            this.bh = 10000L;
            this.f20011sg = timeUnit;
        }

        public fxn(dgx dgxVar) {
            this.fxn = new ArrayList();
            this.kg = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.gff = timeUnit;
            this.hm = 10000L;
            this.rb = timeUnit;
            this.bh = 10000L;
            this.f20011sg = timeUnit;
            this.kg = dgxVar.kg;
            this.gff = dgxVar.gff;
            this.hm = dgxVar.hm;
            this.rb = dgxVar.rb;
            this.bh = dgxVar.bh;
            this.f20011sg = dgxVar.f20010sg;
        }
    }
}
