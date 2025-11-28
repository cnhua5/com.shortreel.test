package com.bytedance.sdk.component.bh.fxn.fxn;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.sg;
import com.bytedance.sdk.component.bh.fxn.tw;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class gff implements hm {
    private com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.rb bh;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn dgx;
    private com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.hm fxn;
    private com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.kg gff;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn hie;
    private sg hm;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn jq;
    private com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.fxn kg;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn mvp;
    private com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.bh rb;

    /* renamed from: sg, reason: collision with root package name */
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn f19992sg;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn tw;

    public gff() {
        Context contextBh = tw.sg().bh();
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn()) {
            this.f19992sg = tw.sg().mvp();
            this.fxn = new com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.hm(contextBh, this.f19992sg);
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.rb()) {
            if (tw.sg().hie() != null) {
                this.jq = tw.sg().hie();
            } else {
                this.jq = tw.sg().rlu();
            }
            this.gff = new com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.kg(contextBh, this.jq);
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.kg()) {
            this.tw = tw.sg().rlu();
            this.kg = new com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.fxn(contextBh, this.tw);
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.gff()) {
            this.hie = tw.sg().rlu();
            this.hm = new sg(contextBh, this.hie);
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.hm()) {
            this.dgx = tw.sg().zu();
            this.rb = new com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.bh(contextBh, this.dgx);
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.bh()) {
            this.mvp = tw.sg().ckl();
            this.bh = new com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.rb(contextBh, this.mvp);
        }
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public void fxn(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar, int i) {
        if (fxnVar == null) {
            return;
        }
        try {
            fxnVar.kg(System.currentTimeMillis());
            if (fxnVar.hm() == 0 && fxnVar.rb() == 1) {
                if (com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn()) {
                    this.fxn.fxn(fxnVar);
                    return;
                }
                return;
            }
            if (fxnVar.hm() == 3 && fxnVar.rb() == 2) {
                if (com.bytedance.sdk.component.bh.fxn.kg.fxn.rb()) {
                    this.gff.fxn(fxnVar);
                    return;
                }
                return;
            }
            if (fxnVar.hm() == 0 && fxnVar.rb() == 2) {
                if (com.bytedance.sdk.component.bh.fxn.kg.fxn.kg()) {
                    this.kg.fxn(fxnVar);
                    return;
                }
                return;
            }
            if (fxnVar.hm() == 1 && fxnVar.rb() == 2) {
                if (com.bytedance.sdk.component.bh.fxn.kg.fxn.gff()) {
                    this.hm.fxn(fxnVar);
                }
            } else if (fxnVar.hm() == 1 && fxnVar.rb() == 3) {
                if (com.bytedance.sdk.component.bh.fxn.kg.fxn.hm()) {
                    this.rb.fxn(fxnVar);
                }
            } else if (fxnVar.hm() == 2 && fxnVar.rb() == 3 && com.bytedance.sdk.component.bh.fxn.kg.fxn.bh()) {
                this.bh.fxn(fxnVar);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.ils(), 1);
        }
    }

    public List<com.bytedance.sdk.component.bh.fxn.hm.fxn> kg(com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar, int i) {
        if (fxnVar.hm() == 0 && fxnVar.rb() == 1 && com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn()) {
            if (this.f19992sg.kg() <= i) {
                return null;
            }
            List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn = this.fxn.fxn(this.f19992sg.kg() - i, "_id");
            if (listFxn != null && listFxn.size() != 0) {
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.mve(), 1);
            }
            return listFxn;
        }
        if (fxnVar.hm() == 3 && fxnVar.rb() == 2 && com.bytedance.sdk.component.bh.fxn.kg.fxn.rb()) {
            if (this.jq.kg() > i) {
                return this.gff.fxn(this.jq.kg() - i, "_id");
            }
        } else if (fxnVar.hm() == 0 && fxnVar.rb() == 2 && com.bytedance.sdk.component.bh.fxn.kg.fxn.kg()) {
            if (this.tw.kg() > i) {
                List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn2 = this.kg.fxn(this.tw.kg() - i, "_id");
                if (listFxn2 != null && listFxn2.size() != 0) {
                    com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.zn(), 1);
                }
                return listFxn2;
            }
        } else if (fxnVar.hm() == 1 && fxnVar.rb() == 2 && com.bytedance.sdk.component.bh.fxn.kg.fxn.gff()) {
            if (this.hie.kg() > i) {
                List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn3 = this.hm.fxn(this.hie.kg() - i, "_id");
                if (listFxn3 != null && listFxn3.size() != 0) {
                    com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.ggo(), 1);
                }
                return listFxn3;
            }
        } else if (fxnVar.hm() == 1 && fxnVar.rb() == 3 && com.bytedance.sdk.component.bh.fxn.kg.fxn.hm()) {
            if (this.dgx.kg() > i) {
                List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn4 = this.rb.fxn(this.dgx.kg() - i, "_id");
                if (listFxn4 != null && listFxn4.size() != 0) {
                    com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.ax(), 1);
                }
                return listFxn4;
            }
        } else if (fxnVar.hm() == 2 && fxnVar.rb() == 3 && com.bytedance.sdk.component.bh.fxn.kg.fxn.bh() && this.mvp.kg() > i) {
            return this.bh.fxn(this.mvp.kg() - i, "_id");
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public void fxn(int i, List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list) {
        if (list == null || list.size() == 0 || list.get(0) == null) {
            return;
        }
        com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar = list.get(0);
        if (i == 200 || i == -1) {
            com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn fxnVar2 = com.bytedance.sdk.component.bh.fxn.kg.hm.hm;
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar2.fe(), list.size());
            if (i != 200) {
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(fxnVar2.kwn(), list.size());
            }
            if (fxnVar.hm() == 0 && fxnVar.rb() == 1) {
                if (com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn()) {
                    this.fxn.kg(list);
                    return;
                }
                return;
            }
            if (fxnVar.hm() == 3 && fxnVar.rb() == 2) {
                if (com.bytedance.sdk.component.bh.fxn.kg.fxn.rb()) {
                    this.gff.kg(list);
                    return;
                }
                return;
            }
            if (fxnVar.hm() == 0 && fxnVar.rb() == 2) {
                if (com.bytedance.sdk.component.bh.fxn.kg.fxn.kg()) {
                    this.kg.kg(list);
                    return;
                }
                return;
            }
            if (fxnVar.hm() == 1 && fxnVar.rb() == 2) {
                if (com.bytedance.sdk.component.bh.fxn.kg.fxn.gff()) {
                    this.hm.kg(list);
                }
            } else if (fxnVar.hm() == 1 && fxnVar.rb() == 3) {
                if (com.bytedance.sdk.component.bh.fxn.kg.fxn.hm()) {
                    this.rb.kg(list);
                }
            } else if (fxnVar.hm() == 2 && fxnVar.rb() == 3 && com.bytedance.sdk.component.bh.fxn.kg.fxn.bh()) {
                this.bh.kg(list);
            }
        }
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public List<com.bytedance.sdk.component.bh.fxn.hm.fxn> fxn(int i, int i2, List<String> list) {
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn()) {
            List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn = this.fxn.fxn("_id");
            if (fxn(listFxn, list)) {
                listFxn.size();
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.jz(), 1);
                return listFxn;
            }
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.rb()) {
            List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn2 = this.gff.fxn("_id");
            if (fxn(listFxn2, list)) {
                listFxn2.size();
                return listFxn2;
            }
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.kg()) {
            List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listFxn3 = this.kg.fxn("_id");
            if (fxn(listFxn3, list)) {
                listFxn3.size();
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.bx(), 1);
                return listFxn3;
            }
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.gff()) {
            List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listKg = this.hm.kg("_id");
            if (fxn(listKg, list)) {
                listKg.size();
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.uhw(), 1);
                return listKg;
            }
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.hm()) {
            List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listKg2 = this.rb.kg("_id");
            if (fxn(listKg2, list)) {
                listKg2.size();
                com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.ke(), 1);
                return listKg2;
            }
        }
        if (!com.bytedance.sdk.component.bh.fxn.kg.fxn.bh()) {
            return null;
        }
        List<com.bytedance.sdk.component.bh.fxn.hm.fxn> listKg3 = this.bh.kg("_id");
        if (!fxn(listKg3, list)) {
            return null;
        }
        listKg3.size();
        return listKg3;
    }

    private boolean fxn(List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.bh.fxn.hm.fxn> it = list.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.bh.fxn.hm.fxn next = it.next();
                    if (next != null) {
                        String strGff = next.gff();
                        if (!TextUtils.isEmpty(strGff) && list2.contains(strGff)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public boolean fxn(int i, boolean z) {
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.rb rbVar;
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.bh bhVar;
        sg sgVar;
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.fxn fxnVar;
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.kg kgVar;
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.hm hmVar;
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn() && (hmVar = this.fxn) != null && hmVar.fxn(i)) {
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.zu(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.rb() && (kgVar = this.gff) != null && kgVar.fxn(i)) {
            return true;
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.kg() && (fxnVar = this.kg) != null && fxnVar.fxn(i)) {
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.ckl(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.bh.fxn.kg.fxn.gff() && (sgVar = this.hm) != null && sgVar.fxn(i)) {
            com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.xdg(), 1);
            return true;
        }
        if (!com.bytedance.sdk.component.bh.fxn.kg.fxn.hm() || (bhVar = this.rb) == null || !bhVar.fxn(i)) {
            return com.bytedance.sdk.component.bh.fxn.kg.fxn.bh() && (rbVar = this.bh) != null && rbVar.fxn(i);
        }
        com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.rmu(), 1);
        return true;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.hm
    public void fxn(int i, long j) {
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.hm hmVar = this.fxn;
        if (hmVar != null) {
            hmVar.fxn(i, j);
        }
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.kg kgVar = this.gff;
        if (kgVar != null) {
            kgVar.fxn(i, j);
        }
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.fxn fxnVar = this.kg;
        if (fxnVar != null) {
            fxnVar.fxn(i, j);
        }
        sg sgVar = this.hm;
        if (sgVar != null) {
            sgVar.fxn(i, j);
        }
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.bh bhVar = this.rb;
        if (bhVar != null) {
            bhVar.fxn(i, j);
        }
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.rb rbVar = this.bh;
        if (rbVar != null) {
            rbVar.fxn(i, j);
        }
    }
}
