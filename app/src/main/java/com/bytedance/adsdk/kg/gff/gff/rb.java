package com.bytedance.adsdk.kg.gff.gff;

import com.bytedance.adsdk.kg.gff.fxn.dgx;
import com.bytedance.adsdk.kg.gff.fxn.mvp;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class rb {
    private final long bh;
    private final com.bytedance.adsdk.kg.rb.hie bx;
    private final float ckl;
    private final int dgx;
    private final List<com.bytedance.adsdk.kg.sg.fxn<Float>> dx;
    private final List<com.bytedance.adsdk.kg.gff.kg.gff> fxn;
    private final String gff;
    private final int hie;
    private final long hm;
    private final boolean iwp;
    private final dgx je;
    private final mvp jq;
    private final com.bytedance.adsdk.kg.gff.kg.fxn jz;
    private final com.bytedance.adsdk.kg.sg kg;
    private final int mvp;
    private final fxn rb;
    private final float rlu;
    private final com.bytedance.adsdk.kg.gff.fxn.hie rmu;

    /* renamed from: sg, reason: collision with root package name */
    private final String f19891sg;
    private final List<com.bytedance.adsdk.kg.gff.kg.tw> tw;
    private final com.bytedance.adsdk.kg.gff.fxn.kg ud;
    private final kg ums;
    private final float xdg;
    private final float zu;

    public enum fxn {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum kg {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public rb(List<com.bytedance.adsdk.kg.gff.kg.gff> list, com.bytedance.adsdk.kg.sg sgVar, String str, long j, fxn fxnVar, long j2, String str2, List<com.bytedance.adsdk.kg.gff.kg.tw> list2, mvp mvpVar, int i, int i2, int i3, float f, float f2, float f3, float f4, com.bytedance.adsdk.kg.gff.fxn.hie hieVar, dgx dgxVar, List<com.bytedance.adsdk.kg.sg.fxn<Float>> list3, kg kgVar, com.bytedance.adsdk.kg.gff.fxn.kg kgVar2, boolean z, com.bytedance.adsdk.kg.gff.kg.fxn fxnVar2, com.bytedance.adsdk.kg.rb.hie hieVar2) {
        this.fxn = list;
        this.kg = sgVar;
        this.gff = str;
        this.hm = j;
        this.rb = fxnVar;
        this.bh = j2;
        this.f19891sg = str2;
        this.tw = list2;
        this.jq = mvpVar;
        this.hie = i;
        this.dgx = i2;
        this.mvp = i3;
        this.rlu = f;
        this.zu = f2;
        this.ckl = f3;
        this.xdg = f4;
        this.rmu = hieVar;
        this.je = dgxVar;
        this.dx = list3;
        this.ums = kgVar;
        this.ud = kgVar2;
        this.iwp = z;
        this.jz = fxnVar2;
        this.bx = hieVar2;
    }

    public String bh() {
        return this.gff;
    }

    public com.bytedance.adsdk.kg.rb.hie bx() {
        return this.bx;
    }

    public mvp ckl() {
        return this.jq;
    }

    public fxn dgx() {
        return this.rb;
    }

    public dgx dx() {
        return this.je;
    }

    public com.bytedance.adsdk.kg.sg fxn() {
        return this.kg;
    }

    public float gff() {
        return this.zu / this.kg.rmu();
    }

    public List<com.bytedance.adsdk.kg.gff.kg.tw> hie() {
        return this.tw;
    }

    public List<com.bytedance.adsdk.kg.sg.fxn<Float>> hm() {
        return this.dx;
    }

    public boolean iwp() {
        return this.iwp;
    }

    public int je() {
        return this.hie;
    }

    public float jq() {
        return this.xdg;
    }

    public com.bytedance.adsdk.kg.gff.kg.fxn jz() {
        return this.jz;
    }

    public float kg() {
        return this.rlu;
    }

    public kg mvp() {
        return this.ums;
    }

    public long rb() {
        return this.hm;
    }

    public long rlu() {
        return this.bh;
    }

    public int rmu() {
        return this.dgx;
    }

    public String sg() {
        return this.f19891sg;
    }

    public String toString() {
        return fxn("");
    }

    public float tw() {
        return this.ckl;
    }

    public com.bytedance.adsdk.kg.gff.fxn.hie ud() {
        return this.rmu;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg ums() {
        return this.ud;
    }

    public int xdg() {
        return this.mvp;
    }

    public List<com.bytedance.adsdk.kg.gff.kg.gff> zu() {
        return this.fxn;
    }

    public String fxn(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(bh());
        sb.append("\n");
        rb rbVarFxn = this.kg.fxn(rlu());
        if (rbVarFxn != null) {
            sb.append("\t\tParents: ");
            sb.append(rbVarFxn.bh());
            rb rbVarFxn2 = this.kg.fxn(rbVarFxn.rlu());
            while (rbVarFxn2 != null) {
                sb.append("->");
                sb.append(rbVarFxn2.bh());
                rbVarFxn2 = this.kg.fxn(rbVarFxn2.rlu());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!hie().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(hie().size());
            sb.append("\n");
        }
        if (je() != 0 && rmu() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(je()), Integer.valueOf(rmu()), Integer.valueOf(xdg())));
        }
        if (!this.fxn.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (com.bytedance.adsdk.kg.gff.kg.gff gffVar : this.fxn) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(gffVar);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
