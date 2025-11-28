package com.bytedance.adsdk.kg.gff.kg;

import android.graphics.Paint;
import com.bytedance.adsdk.kg.fxn.fxn.dx;
import java.util.List;

/* loaded from: classes3.dex */
public class je implements gff {
    private final com.bytedance.adsdk.kg.gff.fxn.kg bh;
    private final String fxn;
    private final List<com.bytedance.adsdk.kg.gff.fxn.kg> gff;
    private final boolean hie;
    private final com.bytedance.adsdk.kg.gff.fxn.fxn hm;
    private final float jq;
    private final com.bytedance.adsdk.kg.gff.fxn.kg kg;
    private final com.bytedance.adsdk.kg.gff.fxn.hm rb;

    /* renamed from: sg */
    private final fxn f19899sg;
    private final kg tw;

    /* renamed from: com.bytedance.adsdk.kg.gff.kg.je$1 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] fxn;
        static final /* synthetic */ int[] kg;

        static {
            int[] iArr = new int[kg.values().length];
            kg = iArr;
            try {
                iArr[kg.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                kg[kg.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                kg[kg.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[fxn.values().length];
            fxn = iArr2;
            try {
                iArr2[fxn.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                fxn[fxn.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                fxn[fxn.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum fxn {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap fxn() {
            int i = AnonymousClass1.fxn[ordinal()];
            return i != 1 ? i != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public enum kg {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join fxn() {
            int i = AnonymousClass1.kg[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public je(String str, com.bytedance.adsdk.kg.gff.fxn.kg kgVar, List<com.bytedance.adsdk.kg.gff.fxn.kg> list, com.bytedance.adsdk.kg.gff.fxn.fxn fxnVar, com.bytedance.adsdk.kg.gff.fxn.hm hmVar, com.bytedance.adsdk.kg.gff.fxn.kg kgVar2, fxn fxnVar2, kg kgVar3, float f, boolean z) {
        this.fxn = str;
        this.kg = kgVar;
        this.gff = list;
        this.hm = fxnVar;
        this.rb = hmVar;
        this.bh = kgVar2;
        this.f19899sg = fxnVar2;
        this.tw = kgVar3;
        this.jq = f;
        this.hie = z;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg bh() {
        return this.kg;
    }

    @Override // com.bytedance.adsdk.kg.gff.kg.gff
    public com.bytedance.adsdk.kg.fxn.fxn.gff fxn(com.bytedance.adsdk.kg.jq jqVar, com.bytedance.adsdk.kg.sg sgVar, com.bytedance.adsdk.kg.gff.gff.fxn fxnVar) {
        return new dx(jqVar, fxnVar, this);
    }

    public com.bytedance.adsdk.kg.gff.fxn.hm gff() {
        return this.rb;
    }

    public boolean hie() {
        return this.hie;
    }

    public com.bytedance.adsdk.kg.gff.fxn.kg hm() {
        return this.bh;
    }

    public float jq() {
        return this.jq;
    }

    public com.bytedance.adsdk.kg.gff.fxn.fxn kg() {
        return this.hm;
    }

    public List<com.bytedance.adsdk.kg.gff.fxn.kg> rb() {
        return this.gff;
    }

    public fxn sg() {
        return this.f19899sg;
    }

    public kg tw() {
        return this.tw;
    }

    public String fxn() {
        return this.fxn;
    }
}
