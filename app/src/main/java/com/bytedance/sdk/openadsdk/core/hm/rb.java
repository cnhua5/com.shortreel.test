package com.bytedance.sdk.openadsdk.core.hm;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.bytedance.sdk.openadsdk.core.hm.bh;
import com.bytedance.sdk.openadsdk.core.model.iwp;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class rb {
    private final bh.kg bh;
    private iwp fxn;
    private bh kg;

    /* renamed from: sg, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f20116sg;
    private final bh.fxn tw;
    private List<fxn> gff = new ArrayList();
    private final String hm = "BannerSwiperManager";
    private int rb = -1;

    public rb(iwp iwpVar, Context context, int i, int i2) {
        bh.kg kgVar = new bh.kg() { // from class: com.bytedance.sdk.openadsdk.core.hm.rb.1
            @Override // com.bytedance.sdk.openadsdk.core.hm.bh.kg
            public void fxn(boolean z) {
                try {
                    if (z) {
                        rb.this.hm();
                    } else {
                        rb.this.gff();
                    }
                } catch (Throwable unused) {
                }
            }
        };
        this.bh = kgVar;
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.hm.rb.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) throws Resources.NotFoundException {
                rb.this.rb();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) throws Resources.NotFoundException {
                if (rb.this.gff != null && !rb.this.gff.isEmpty()) {
                    for (int i3 = 0; i3 < rb.this.gff.size(); i3++) {
                        ((fxn) rb.this.gff.get(i3)).bh();
                    }
                }
                rb.this.rb = -1;
                if (rb.this.kg != null) {
                    rb.this.kg.hm();
                }
            }
        };
        this.f20116sg = onAttachStateChangeListener;
        bh.fxn fxnVar = new bh.fxn() { // from class: com.bytedance.sdk.openadsdk.core.hm.rb.3
            @Override // com.bytedance.sdk.openadsdk.core.hm.bh.fxn
            public void fxn(boolean z) {
                if (z) {
                    rb.this.hm();
                } else {
                    rb.this.gff();
                }
            }
        };
        this.tw = fxnVar;
        this.fxn = iwpVar;
        bh bhVar = new bh(context);
        this.kg = bhVar;
        bhVar.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.kg.setSwiperWindowFocusChangedListener(kgVar);
        this.kg.setSwiperVisibleChangeListener(fxnVar);
        fxn(context, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gff() {
        bh bhVar;
        iwp iwpVar = this.fxn;
        if (iwpVar != null && iwpVar.kg() == 1 && (bhVar = this.kg) != null) {
            bhVar.bh();
        }
        if (this.rb >= 0) {
            kg(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hm() {
        bh bhVar;
        iwp iwpVar = this.fxn;
        if (iwpVar != null && iwpVar.kg() == 1 && (bhVar = this.kg) != null) {
            bhVar.rb();
        }
        int i = this.rb;
        if (i >= 0) {
            fxn(i);
            kg(this.rb);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rb() throws Resources.NotFoundException {
        if (this.fxn == null) {
            this.fxn = new iwp();
        }
        this.kg.fxn(TextUtils.equals(this.fxn.fxn(), "vertical") ? 1 : 0).fxn(TtmlNode.TEXT_EMPHASIS_MARK_DOT).gff(false).hm(this.fxn.hm() == 1).fxn(this.fxn.kg() == 1).gff(this.fxn.jq()).rb(this.fxn.hie() == 1).hm(this.fxn.tw()).kg(this.fxn.gff() == 1).tw(this.fxn.rb()).jq(this.fxn.bh()).sg(this.fxn.sg());
        this.kg.setOnPageChangeListener(new com.bytedance.adsdk.ugeno.bh.gff() { // from class: com.bytedance.sdk.openadsdk.core.hm.rb.4
            @Override // com.bytedance.adsdk.ugeno.bh.gff
            public void fxn(boolean z, int i, float f, int i2) {
            }

            @Override // com.bytedance.adsdk.ugeno.bh.gff
            public void fxn(boolean z, int i, int i2, boolean z2, boolean z3) {
                rb.this.gff(i);
                rb.this.rb = i;
                rb.this.fxn(i);
                rb.this.kg(i);
            }

            @Override // com.bytedance.adsdk.ugeno.bh.gff
            public void fxn(boolean z, int i) {
                if (i == 1 || i == 2) {
                    rb.this.kg(-1);
                } else if (i == 0) {
                    rb rbVar = rb.this;
                    rbVar.fxn(rbVar.rb);
                }
            }
        });
        kg(this.gff);
        this.kg.gff();
    }

    public void fxn(Context context, float f, float f2) {
        int iKg = wc.kg(context, f);
        int iKg2 = wc.kg(context, f2);
        ViewGroup.LayoutParams layoutParams = this.kg.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iKg, iKg2);
        }
        layoutParams.width = iKg;
        layoutParams.height = iKg2;
        this.kg.setLayoutParams(layoutParams);
    }

    public void kg(int i) {
        fxn fxnVar;
        for (int i2 = 0; i2 < this.gff.size(); i2++) {
            try {
                if (i2 != i && (fxnVar = this.gff.get(i2)) != null) {
                    fxnVar.jq();
                }
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gff(int i) {
        fxn fxnVar;
        try {
            int i2 = this.rb;
            if (i2 != -1 && i2 != i && (fxnVar = this.gff.get(i2)) != null) {
                fxnVar.hm();
                fxnVar.tw();
            }
            fxn fxnVar2 = this.gff.get(i);
            if (fxnVar2 != null) {
                fxnVar2.rb();
            }
        } catch (Throwable unused) {
        }
    }

    private void kg(List<fxn> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            this.kg.fxn((bh) list.get(i).fxn());
        }
    }

    public void fxn(List<fxn> list) {
        this.gff = list;
    }

    public View kg() {
        return this.kg;
    }

    public void fxn(final int i) {
        fxn fxnVar;
        try {
            final int size = this.gff.size();
            if (i < size && (fxnVar = this.gff.get(i)) != null) {
                fxnVar.fxn(new com.bytedance.sdk.openadsdk.fxn.fxn.kg() { // from class: com.bytedance.sdk.openadsdk.core.hm.rb.5
                    @Override // com.bytedance.sdk.openadsdk.fxn.fxn.kg
                    public void fxn() {
                        int i2 = i + 1;
                        if (i2 >= size) {
                            return;
                        }
                        rb.this.fxn(i2);
                    }
                });
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void fxn() {
        if (this.kg != null) {
            try {
                List<fxn> list = this.gff;
                if (list != null && !list.isEmpty()) {
                    for (int i = 0; i < this.gff.size(); i++) {
                        this.gff.get(i).sg();
                    }
                }
                this.rb = -1;
                this.kg.hm();
                this.kg.setSwiperWindowFocusChangedListener(null);
                this.kg.setSwiperVisibleChangeListener(null);
                this.kg.removeOnAttachStateChangeListener(this.f20116sg);
                this.kg = null;
            } catch (Throwable unused) {
            }
        }
    }
}
