package com.bytedance.adsdk.kg.fxn.kg;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class fxn<K, A> {
    protected com.bytedance.adsdk.kg.sg.kg<A> gff;
    private final gff<K> rb;
    final List<InterfaceC0131fxn> fxn = new ArrayList(1);
    private boolean hm = false;
    protected float kg = 0.0f;
    private A bh = null;

    /* renamed from: sg */
    private float f19881sg = -1.0f;
    private float tw = -1.0f;

    /* renamed from: com.bytedance.adsdk.kg.fxn.kg.fxn$fxn */
    public interface InterfaceC0131fxn {
        void fxn();
    }

    public interface gff<T> {
        boolean fxn();

        boolean fxn(float f);

        float gff();

        float hm();

        com.bytedance.adsdk.kg.sg.fxn<T> kg();

        boolean kg(float f);
    }

    public static final class hm<T> implements gff<T> {
        private final List<? extends com.bytedance.adsdk.kg.sg.fxn<T>> fxn;
        private com.bytedance.adsdk.kg.sg.fxn<T> gff = null;
        private float hm = -1.0f;
        private com.bytedance.adsdk.kg.sg.fxn<T> kg = gff(0.0f);

        public hm(List<? extends com.bytedance.adsdk.kg.sg.fxn<T>> list) {
            this.fxn = list;
        }

        private com.bytedance.adsdk.kg.sg.fxn<T> gff(float f) {
            com.bytedance.adsdk.kg.sg.fxn<T> fxnVar = this.fxn.get(r0.size() - 1);
            if (f >= fxnVar.gff()) {
                return fxnVar;
            }
            for (int size = this.fxn.size() - 2; size > 0; size--) {
                com.bytedance.adsdk.kg.sg.fxn<T> fxnVar2 = this.fxn.get(size);
                if (this.kg != fxnVar2 && fxnVar2.fxn(f)) {
                    return fxnVar2;
                }
            }
            return this.fxn.get(0);
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public boolean fxn() {
            return false;
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public float hm() {
            return this.fxn.get(r0.size() - 1).hm();
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public com.bytedance.adsdk.kg.sg.fxn<T> kg() {
            return this.kg;
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public boolean fxn(float f) {
            if (this.kg.fxn(f)) {
                return !this.kg.rb();
            }
            this.kg = gff(f);
            return true;
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public boolean kg(float f) {
            com.bytedance.adsdk.kg.sg.fxn<T> fxnVar = this.gff;
            com.bytedance.adsdk.kg.sg.fxn<T> fxnVar2 = this.kg;
            if (fxnVar == fxnVar2 && this.hm == f) {
                return true;
            }
            this.gff = fxnVar2;
            this.hm = f;
            return false;
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public float gff() {
            return this.fxn.get(0).gff();
        }
    }

    public static final class kg<T> implements gff<T> {
        private kg() {
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public boolean fxn() {
            return true;
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public float gff() {
            return 0.0f;
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public float hm() {
            return 1.0f;
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public com.bytedance.adsdk.kg.sg.fxn<T> kg() {
            throw new IllegalStateException("not implemented");
        }

        public /* synthetic */ kg(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public boolean fxn(float f) {
            return false;
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public boolean kg(float f) {
            throw new IllegalStateException("not implemented");
        }
    }

    public static final class rb<T> implements gff<T> {
        private final com.bytedance.adsdk.kg.sg.fxn<T> fxn;
        private float kg = -1.0f;

        public rb(List<? extends com.bytedance.adsdk.kg.sg.fxn<T>> list) {
            this.fxn = list.get(0);
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public boolean fxn() {
            return false;
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public float gff() {
            return this.fxn.gff();
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public float hm() {
            return this.fxn.hm();
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public com.bytedance.adsdk.kg.sg.fxn<T> kg() {
            return this.fxn;
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public boolean fxn(float f) {
            return !this.fxn.rb();
        }

        @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.gff
        public boolean kg(float f) {
            if (this.kg == f) {
                return true;
            }
            this.kg = f;
            return false;
        }
    }

    public fxn(List<? extends com.bytedance.adsdk.kg.sg.fxn<K>> list) {
        this.rb = fxn(list);
    }

    private float jq() {
        if (this.f19881sg == -1.0f) {
            this.f19881sg = this.rb.gff();
        }
        return this.f19881sg;
    }

    public float bh() {
        if (this.tw == -1.0f) {
            this.tw = this.rb.hm();
        }
        return this.tw;
    }

    public abstract A fxn(com.bytedance.adsdk.kg.sg.fxn<K> fxnVar, float f);

    public void fxn() {
        this.hm = true;
    }

    public com.bytedance.adsdk.kg.sg.fxn<K> gff() {
        com.bytedance.adsdk.kg.rb.fxn("BaseKeyframeAnimation#getCurrentKeyframe");
        com.bytedance.adsdk.kg.sg.fxn<K> fxnVarKg = this.rb.kg();
        com.bytedance.adsdk.kg.rb.kg("BaseKeyframeAnimation#getCurrentKeyframe");
        return fxnVarKg;
    }

    public float hm() {
        if (this.hm) {
            return 0.0f;
        }
        com.bytedance.adsdk.kg.sg.fxn<K> fxnVarGff = gff();
        if (fxnVarGff.rb()) {
            return 0.0f;
        }
        return (this.kg - fxnVarGff.gff()) / (fxnVarGff.hm() - fxnVarGff.gff());
    }

    public void kg() {
        for (int i = 0; i < this.fxn.size(); i++) {
            this.fxn.get(i).fxn();
        }
    }

    public float rb() {
        com.bytedance.adsdk.kg.sg.fxn<K> fxnVarGff = gff();
        if (fxnVarGff == null || fxnVarGff.rb()) {
            return 0.0f;
        }
        return fxnVarGff.gff.getInterpolation(hm());
    }

    public A sg() {
        float fHm = hm();
        if (this.gff == null && this.rb.kg(fHm)) {
            return this.bh;
        }
        com.bytedance.adsdk.kg.sg.fxn<K> fxnVarGff = gff();
        Interpolator interpolator = fxnVarGff.hm;
        A aFxn = (interpolator == null || fxnVarGff.rb == null) ? fxn(fxnVarGff, rb()) : fxn(fxnVarGff, fHm, interpolator.getInterpolation(fHm), fxnVarGff.rb.getInterpolation(fHm));
        this.bh = aFxn;
        return aFxn;
    }

    public float tw() {
        return this.kg;
    }

    public void fxn(InterfaceC0131fxn interfaceC0131fxn) {
        this.fxn.add(interfaceC0131fxn);
    }

    public void fxn(float f) {
        if (this.rb.fxn()) {
            return;
        }
        if (f < jq()) {
            f = jq();
        } else if (f > bh()) {
            f = bh();
        }
        if (f == this.kg) {
            return;
        }
        this.kg = f;
        if (this.rb.fxn(f)) {
            kg();
        }
    }

    public A fxn(com.bytedance.adsdk.kg.sg.fxn<K> fxnVar, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    private static <T> gff<T> fxn(List<? extends com.bytedance.adsdk.kg.sg.fxn<T>> list) {
        if (list.isEmpty()) {
            return new kg();
        }
        if (list.size() == 1) {
            return new rb(list);
        }
        return new hm(list);
    }
}
