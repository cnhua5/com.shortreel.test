package com.bytedance.sdk.component.bh.fxn.fxn;

import com.bytedance.sdk.component.bh.fxn.fxn.kg.sg;
import com.bytedance.sdk.component.bh.fxn.tw;
import java.util.List;
import java.util.Queue;

/* loaded from: classes3.dex */
public class bh implements hm {
    private com.bytedance.sdk.component.bh.fxn.fxn.kg.gff bh;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn dgx;
    rb fxn = tw.sg().hm();
    private com.bytedance.sdk.component.bh.fxn.fxn.kg.fxn gff;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn hie;
    private com.bytedance.sdk.component.bh.fxn.fxn.kg.kg hm;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn jq;
    private com.bytedance.sdk.component.bh.fxn.fxn.kg.rb kg;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn mvp;
    private sg rb;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn rlu;

    /* renamed from: sg, reason: collision with root package name */
    private com.bytedance.sdk.component.bh.fxn.fxn.kg.bh f19989sg;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn tw;
    private Queue<String> zu;

    public bh(Queue<String> queue) {
        this.zu = queue;
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn()) {
            com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVarMvp = tw.sg().mvp();
            this.tw = fxnVarMvp;
            this.kg = new com.bytedance.sdk.component.bh.fxn.fxn.kg.rb(fxnVarMvp, queue);
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.rb()) {
            if (tw.sg().hie() != null) {
                this.hie = tw.sg().hie();
            } else {
                this.hie = tw.sg().rlu();
            }
            this.hm = new com.bytedance.sdk.component.bh.fxn.fxn.kg.kg(this.hie, queue);
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.kg()) {
            com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVarRlu = tw.sg().rlu();
            this.jq = fxnVarRlu;
            this.gff = new com.bytedance.sdk.component.bh.fxn.fxn.kg.fxn(fxnVarRlu, queue);
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.gff()) {
            com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVarRlu2 = tw.sg().rlu();
            this.dgx = fxnVarRlu2;
            this.rb = new sg(fxnVarRlu2, queue);
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.hm()) {
            com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVarZu = tw.sg().zu();
            this.mvp = fxnVarZu;
            this.bh = new com.bytedance.sdk.component.bh.fxn.fxn.kg.gff(fxnVarZu, queue);
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.bh()) {
            com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVarCkl = tw.sg().ckl();
            this.rlu = fxnVarCkl;
            this.f19989sg = new com.bytedance.sdk.component.bh.fxn.fxn.kg.bh(fxnVarCkl, queue);
        }
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public void fxn(int i, long j) {
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public void fxn(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar, int i) {
        try {
            byte bHm = fxnVar.hm();
            byte bRb = fxnVar.rb();
            if (bHm == 0 && bRb == 1 && com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn()) {
                this.kg.fxn(fxnVar);
                return;
            }
            if (bHm == 3 && bRb == 2 && com.bytedance.sdk.component.bh.fxn.kg.fxn.rb()) {
                this.hm.fxn(fxnVar);
                return;
            }
            if (bHm == 0 && bRb == 2 && com.bytedance.sdk.component.bh.fxn.kg.fxn.kg()) {
                this.gff.fxn(fxnVar);
                return;
            }
            if (bHm == 1 && bRb == 2 && com.bytedance.sdk.component.bh.fxn.kg.fxn.gff()) {
                this.rb.fxn(fxnVar);
                return;
            }
            if (bHm == 1 && bRb == 3 && com.bytedance.sdk.component.bh.fxn.kg.fxn.hm()) {
                this.bh.fxn(fxnVar);
            } else if (bHm == 2 && bRb == 3 && com.bytedance.sdk.component.bh.fxn.kg.fxn.bh()) {
                this.f19989sg.fxn(fxnVar);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public void fxn(int i, List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list) {
        if (list == null || list.size() == 0 || list.get(0) == null) {
            return;
        }
        com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar = list.get(0);
        byte bRb = fxnVar.rb();
        byte bHm = fxnVar.hm();
        if (bHm == 0 && bRb == 1 && com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn()) {
            this.kg.fxn(i, list);
            return;
        }
        if (bHm == 3 && bRb == 2 && com.bytedance.sdk.component.bh.fxn.kg.fxn.rb()) {
            this.hm.fxn(i, list);
            return;
        }
        if (bHm == 0 && bRb == 2 && com.bytedance.sdk.component.bh.fxn.kg.fxn.kg()) {
            this.gff.fxn(i, list);
            return;
        }
        if (bHm == 1 && bRb == 2 && com.bytedance.sdk.component.bh.fxn.kg.fxn.gff()) {
            this.rb.fxn(i, list);
            return;
        }
        if (bHm == 1 && bRb == 3 && com.bytedance.sdk.component.bh.fxn.kg.fxn.hm()) {
            this.bh.fxn(i, list);
        } else if (bHm == 2 && bRb == 3 && com.bytedance.sdk.component.bh.fxn.kg.fxn.bh()) {
            this.f19989sg.fxn(i, list);
        }
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public List<com.bytedance.sdk.component.bh.fxn.hm.fxn> fxn(int i, int i2, List<String> list) {
        List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn;
        List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn2;
        List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn3;
        List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn4;
        List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn5;
        List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn6;
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn() && this.kg.kg(i, i2) && (listFxn6 = this.kg.fxn(i, i2)) != null && listFxn6.size() != 0) {
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.je(), 1);
            return listFxn6;
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.rb() && this.hm.kg(i, i2) && (listFxn5 = this.hm.fxn(i, i2)) != null && listFxn5.size() != 0) {
            return listFxn5;
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.kg() && this.gff.kg(i, i2) && (listFxn4 = this.gff.fxn(i, i2)) != null && listFxn4.size() != 0) {
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.ud(), 1);
            return listFxn4;
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.gff() && this.rb.kg(i, i2) && (listFxn3 = this.rb.fxn(i, i2)) != null && listFxn3.size() != 0) {
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.dx(), 1);
            return listFxn3;
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.hm() && this.bh.kg(i, i2) && (listFxn2 = this.bh.fxn(i, i2)) != null && listFxn2.size() != 0) {
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.ums(), 1);
            return listFxn2;
        }
        if (!com.bytedance.sdk.component.bh.fxn.kg.fxn.bh() || !this.f19989sg.kg(i, i2) || (listFxn = this.f19989sg.fxn(i, i2)) == null || listFxn.size() == 0) {
            return null;
        }
        return listFxn;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public boolean fxn(int i, boolean z) {
        com.bytedance.sdk.component.bh.fxn.fxn.kg.bh bhVar;
        com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar;
        com.bytedance.sdk.component.bh.fxn.fxn.kg.gff gffVar;
        com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar2;
        sg sgVar;
        com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar3;
        com.bytedance.sdk.component.bh.fxn.fxn.kg.fxn fxnVar4;
        com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar5;
        com.bytedance.sdk.component.bh.fxn.fxn.kg.kg kgVar;
        com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar6;
        com.bytedance.sdk.component.bh.fxn.fxn.kg.rb rbVar;
        com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar7;
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn() && (rbVar = this.kg) != null && (fxnVar7 = this.tw) != null && rbVar.kg(i, fxnVar7.fxn())) {
            return true;
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.rb() && (kgVar = this.hm) != null && (fxnVar6 = this.hie) != null && kgVar.kg(i, fxnVar6.fxn())) {
            return true;
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.kg() && (fxnVar4 = this.gff) != null && (fxnVar5 = this.jq) != null && fxnVar4.kg(i, fxnVar5.fxn())) {
            return true;
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.gff() && (sgVar = this.rb) != null && (fxnVar3 = this.dgx) != null && sgVar.kg(i, fxnVar3.fxn())) {
            return true;
        }
        if (!com.bytedance.sdk.component.bh.fxn.kg.fxn.hm() || (gffVar = this.bh) == null || (fxnVar2 = this.mvp) == null || !gffVar.kg(i, fxnVar2.fxn())) {
            return com.bytedance.sdk.component.bh.fxn.kg.fxn.bh() && (bhVar = this.f19989sg) != null && (fxnVar = this.rlu) != null && bhVar.kg(i, fxnVar.fxn());
        }
        return true;
    }
}
