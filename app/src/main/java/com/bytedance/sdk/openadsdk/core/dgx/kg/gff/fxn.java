package com.bytedance.sdk.openadsdk.core.dgx.kg.gff;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.adsdk.ugeno.hm;
import com.bytedance.adsdk.ugeno.kg.gff;
import com.bytedance.adsdk.ugeno.yoga.kg.gff;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes4.dex */
public class fxn extends FrameLayout {
    private final RecyclerView fxn;
    private final C0188fxn gff;
    private hm hm;
    private final List<gff> kg;

    public static class kg extends RecyclerView.ViewHolder {
        private final ViewGroup fxn;

        public kg(@NonNull View view) {
            super(view);
            this.fxn = (ViewGroup) view;
        }

        public void fxn(gff gffVar) {
            View viewDgx = gffVar.dgx();
            ViewParent parent = viewDgx.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(viewDgx);
            }
            this.fxn.removeAllViews();
            this.fxn.addView(viewDgx, new gff.fxn(gffVar.yws(), gffVar.swx()));
        }
    }

    public fxn(@NonNull Context context) {
        super(context);
        this.kg = new CopyOnWriteArrayList();
        C0188fxn c0188fxn = new C0188fxn();
        this.gff = c0188fxn;
        RecyclerView recyclerView = new RecyclerView(context);
        this.fxn = recyclerView;
        addView(recyclerView);
        recyclerView.setAdapter(c0188fxn);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        hm hmVar = this.hm;
        if (hmVar != null) {
            hmVar.sg();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hm hmVar = this.hm;
        if (hmVar != null) {
            hmVar.tw();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hm hmVar = this.hm;
        if (hmVar != null) {
            hmVar.bh();
        }
        super.onLayout(z, i, i2, i3, i4);
        hm hmVar2 = this.hm;
        if (hmVar2 != null) {
            hmVar2.fxn(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        hm hmVar = this.hm;
        if (hmVar != null) {
            int[] iArrFxn = hmVar.fxn(i, i2);
            super.onMeasure(iArrFxn[0], iArrFxn[1]);
        } else {
            super.onMeasure(i, i2);
        }
        hm hmVar2 = this.hm;
        if (hmVar2 != null) {
            hmVar2.rb();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        hm hmVar = this.hm;
        if (hmVar != null) {
            hmVar.kg(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setOrientation(int i) {
        if (i == 1) {
            this.fxn.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        } else {
            this.fxn.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
    }

    public void fxn(com.bytedance.adsdk.ugeno.kg.gff<View> gffVar) {
        if (gffVar == null) {
            return;
        }
        this.kg.add(gffVar);
        C0188fxn c0188fxn = this.gff;
        if (c0188fxn != null) {
            c0188fxn.notifyDataSetChanged();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.dgx.kg.gff.fxn$fxn, reason: collision with other inner class name */
    public class C0188fxn extends RecyclerView.Adapter<kg> {
        private C0188fxn() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public kg onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            com.bytedance.adsdk.ugeno.yoga.kg.gff gffVar = new com.bytedance.adsdk.ugeno.yoga.kg.gff(viewGroup.getContext());
            com.bytedance.adsdk.ugeno.kg.gff gffVar2 = (com.bytedance.adsdk.ugeno.kg.gff) fxn.this.kg.get(i);
            gffVar.setLayoutParams(new ViewGroup.LayoutParams(gffVar2.yws(), gffVar2.swx()));
            return new kg(gffVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return fxn.this.kg.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull kg kgVar, int i) {
            kgVar.fxn((com.bytedance.adsdk.ugeno.kg.gff) fxn.this.kg.get(i));
        }
    }

    public void fxn(hm hmVar) {
        this.hm = hmVar;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.dgx.kg.gff.kg kgVar) {
        ViewGroup.LayoutParams layoutParams = this.fxn.getLayoutParams();
        layoutParams.width = kgVar.yws();
        layoutParams.height = kgVar.swx();
        this.fxn.setLayoutParams(layoutParams);
    }
}
