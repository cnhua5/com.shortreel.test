package com.bytedance.adsdk.ugeno.fxn.kg;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.fxn.rb;
import com.bytedance.adsdk.ugeno.sg.tw;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public class kg extends fxn {

    /* renamed from: com.bytedance.adsdk.ugeno.fxn.kg.kg$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] fxn;

        static {
            int[] iArr = new int[rb.values().length];
            fxn = iArr;
            try {
                iArr[rb.TRANSLATE_X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                fxn[rb.TRANSLATE_Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                fxn[rb.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                fxn[rb.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                fxn[rb.ROTATE_X.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                fxn[rb.ROTATE_Y.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                fxn[rb.ROTATE_Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                fxn[rb.ALPHA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                fxn[rb.BORDER_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public kg(Context context, com.bytedance.adsdk.ugeno.kg.gff gffVar, String str, TreeMap<Float, String> treeMap) {
        super(context, gffVar, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.kg.fxn
    public TypeEvaluator bh() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.kg.fxn
    public void fxn(float f, String str) {
        this.rb.add(Keyframe.ofFloat(f, (this.kg.startsWith(rb.TRANSLATE.fxn()) || this.hm == rb.BORDER_RADIUS) ? tw.fxn(this.fxn, com.bytedance.adsdk.ugeno.sg.gff.fxn(str, 0.0f)) : com.bytedance.adsdk.ugeno.sg.gff.fxn(str, 0.0f)));
    }

    @Override // com.bytedance.adsdk.ugeno.fxn.kg.fxn
    public void kg() {
        float fCkl;
        switch (AnonymousClass1.fxn[this.hm.ordinal()]) {
            case 1:
                fCkl = this.f19925sg.ckl();
                break;
            case 2:
                fCkl = this.f19925sg.xdg();
                break;
            case 3:
                fCkl = this.f19925sg.rmu();
                break;
            case 4:
                fCkl = this.f19925sg.je();
                break;
            case 5:
                fCkl = this.f19925sg.ud();
                if (this.f19925sg.dgx() != null) {
                    this.f19925sg.dgx().setCameraDistance(10000.0f);
                    break;
                }
                break;
            case 6:
                fCkl = this.f19925sg.dx();
                if (this.f19925sg.dgx() != null) {
                    this.f19925sg.dgx().setCameraDistance(10000.0f);
                    break;
                }
                break;
            case 7:
                fCkl = this.f19925sg.ums();
                break;
            case 8:
                fCkl = this.f19925sg.iwp();
                break;
            case 9:
                fCkl = this.f19925sg.jz();
                break;
            default:
                fCkl = 0.0f;
                break;
        }
        this.rb.add(Keyframe.ofFloat(0.0f, fCkl));
    }
}
