package com.bytedance.adsdk.kg.fxn.fxn;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.adsdk.kg.fxn.kg.fxn;

/* loaded from: classes3.dex */
public class ckl implements dgx, rlu, fxn.InterfaceC0131fxn {
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, PointF> bh;
    private boolean dgx;
    private final String gff;
    private final boolean hm;
    private final com.bytedance.adsdk.kg.jq rb;

    /* renamed from: sg, reason: collision with root package name */
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, PointF> f19870sg;
    private final com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> tw;
    private final Path fxn = new Path();
    private final RectF kg = new RectF();
    private final kg jq = new kg();
    private com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> hie = null;

    public ckl(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar, com.bytedance.adsdk.kg.gff.kg.dgx dgxVar) {
        this.gff = dgxVar.fxn();
        this.hm = dgxVar.rb();
        this.rb = jqVar;
        com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> fxnVarFxn = dgxVar.hm().fxn();
        this.bh = fxnVarFxn;
        com.bytedance.adsdk.kg.fxn.kg.fxn<PointF, PointF> fxnVarFxn2 = dgxVar.gff().fxn();
        this.f19870sg = fxnVarFxn2;
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVarFxn3 = dgxVar.kg().fxn();
        this.tw = fxnVarFxn3;
        fxnVar.fxn(fxnVarFxn);
        fxnVar.fxn(fxnVarFxn2);
        fxnVar.fxn(fxnVarFxn3);
        fxnVarFxn.fxn(this);
        fxnVarFxn2.fxn(this);
        fxnVarFxn3.fxn(this);
    }

    private void kg() {
        this.dgx = false;
        this.rb.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.kg.fxn.kg.fxn.InterfaceC0131fxn
    public void fxn() {
        kg();
    }

    @Override // com.bytedance.adsdk.kg.fxn.fxn.rlu
    public Path hm() {
        com.bytedance.adsdk.kg.fxn.kg.fxn<Float, Float> fxnVar;
        if (this.dgx) {
            return this.fxn;
        }
        this.fxn.reset();
        if (this.hm) {
            this.dgx = true;
            return this.fxn;
        }
        PointF pointFSg = this.f19870sg.sg();
        float f = pointFSg.x / 2.0f;
        float f2 = pointFSg.y / 2.0f;
        com.bytedance.adsdk.kg.fxn.kg.fxn<?, Float> fxnVar2 = this.tw;
        float fJq = fxnVar2 == null ? 0.0f : ((com.bytedance.adsdk.kg.fxn.kg.hm) fxnVar2).jq();
        if (fJq == 0.0f && (fxnVar = this.hie) != null) {
            fJq = Math.min(fxnVar.sg().floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fJq > fMin) {
            fJq = fMin;
        }
        PointF pointFSg2 = this.bh.sg();
        this.fxn.moveTo(pointFSg2.x + f, (pointFSg2.y - f2) + fJq);
        this.fxn.lineTo(pointFSg2.x + f, (pointFSg2.y + f2) - fJq);
        if (fJq > 0.0f) {
            RectF rectF = this.kg;
            float f3 = pointFSg2.x;
            float f4 = fJq * 2.0f;
            float f5 = pointFSg2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.fxn.arcTo(this.kg, 0.0f, 90.0f, false);
        }
        this.fxn.lineTo((pointFSg2.x - f) + fJq, pointFSg2.y + f2);
        if (fJq > 0.0f) {
            RectF rectF2 = this.kg;
            float f6 = pointFSg2.x;
            float f7 = pointFSg2.y;
            float f8 = fJq * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.fxn.arcTo(this.kg, 90.0f, 90.0f, false);
        }
        this.fxn.lineTo(pointFSg2.x - f, (pointFSg2.y - f2) + fJq);
        if (fJq > 0.0f) {
            RectF rectF3 = this.kg;
            float f9 = pointFSg2.x;
            float f10 = pointFSg2.y;
            float f11 = fJq * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.fxn.arcTo(this.kg, 180.0f, 90.0f, false);
        }
        this.fxn.lineTo((pointFSg2.x + f) - fJq, pointFSg2.y - f2);
        if (fJq > 0.0f) {
            RectF rectF4 = this.kg;
            float f12 = pointFSg2.x;
            float f13 = fJq * 2.0f;
            float f14 = pointFSg2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.fxn.arcTo(this.kg, 270.0f, 90.0f, false);
        }
        this.fxn.close();
        this.jq.fxn(this.fxn);
        this.dgx = true;
        return this.fxn;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // com.bytedance.adsdk.kg.fxn.fxn.gff
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(java.util.List<com.bytedance.adsdk.kg.fxn.fxn.gff> r5, java.util.List<com.bytedance.adsdk.kg.fxn.fxn.gff> r6) {
        /*
            r4 = this;
            r6 = 0
        L1:
            int r0 = r5.size()
            if (r6 >= r0) goto L34
            java.lang.Object r0 = r5.get(r6)
            com.bytedance.adsdk.kg.fxn.fxn.gff r0 = (com.bytedance.adsdk.kg.fxn.fxn.gff) r0
            boolean r1 = r0 instanceof com.bytedance.adsdk.kg.fxn.fxn.ums
            if (r1 == 0) goto L25
            r1 = r0
            com.bytedance.adsdk.kg.fxn.fxn.ums r1 = (com.bytedance.adsdk.kg.fxn.fxn.ums) r1
            com.bytedance.adsdk.kg.gff.kg.ud$fxn r2 = r1.kg()
            com.bytedance.adsdk.kg.gff.kg.ud$fxn r3 = com.bytedance.adsdk.kg.gff.kg.ud.fxn.SIMULTANEOUSLY
            if (r2 != r3) goto L25
            com.bytedance.adsdk.kg.fxn.fxn.kg r0 = r4.jq
            r0.fxn(r1)
            r1.fxn(r4)
            goto L31
        L25:
            boolean r1 = r0 instanceof com.bytedance.adsdk.kg.fxn.fxn.rmu
            if (r1 == 0) goto L31
            com.bytedance.adsdk.kg.fxn.fxn.rmu r0 = (com.bytedance.adsdk.kg.fxn.fxn.rmu) r0
            com.bytedance.adsdk.kg.fxn.kg.fxn r0 = r0.kg()
            r4.hie = r0
        L31:
            int r6 = r6 + 1
            goto L1
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.kg.fxn.fxn.ckl.fxn(java.util.List, java.util.List):void");
    }
}
