package com.bytedance.adsdk.ugeno.bh;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.adjust.sdk.Constants;
import com.bytedance.adsdk.ugeno.tw.gff;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public abstract class fxn<T> extends FrameLayout implements gff.hm {
    private static final Interpolator mve = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.bh.fxn.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private int bh;
    private C0132fxn bx;
    private boolean ckl;
    private float dgx;
    private int dx;
    protected List<T> fxn;
    protected Context gff;
    private final Runnable ggo;
    private String hie;
    private int hm;
    private FrameLayout iwp;
    private int je;
    private int jq;
    private com.bytedance.adsdk.ugeno.bh.fxn.fxn jz;
    private Scroller ke;
    protected com.bytedance.adsdk.ugeno.tw.gff kg;
    private boolean mvp;
    private int rb;
    private boolean rlu;
    private boolean rmu;

    /* renamed from: sg, reason: collision with root package name */
    private int f19910sg;
    private int tw;
    private int ud;
    private com.bytedance.adsdk.ugeno.bh.gff uhw;
    private int ums;
    private boolean xdg;
    private final Runnable zn;
    private boolean zu;

    /* renamed from: com.bytedance.adsdk.ugeno.bh.fxn$fxn, reason: collision with other inner class name */
    public class C0132fxn extends com.bytedance.adsdk.ugeno.tw.kg {
        public C0132fxn() {
        }

        @Override // com.bytedance.adsdk.ugeno.tw.kg
        public int fxn(Object obj) {
            return -2;
        }

        @Override // com.bytedance.adsdk.ugeno.tw.kg
        public boolean fxn(View view, Object obj) {
            return view == obj;
        }

        @Override // com.bytedance.adsdk.ugeno.tw.kg
        public int fxn() {
            if (fxn.this.zu) {
                return 1024;
            }
            return fxn.this.fxn.size();
        }

        @Override // com.bytedance.adsdk.ugeno.tw.kg
        public Object fxn(ViewGroup viewGroup, int i) {
            View viewFxn = fxn.this.fxn(i, hm.fxn(fxn.this.zu, i, fxn.this.fxn.size()));
            viewGroup.addView(viewFxn);
            return viewFxn;
        }

        @Override // com.bytedance.adsdk.ugeno.tw.kg
        public void fxn(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // com.bytedance.adsdk.ugeno.tw.kg
        public float fxn(int i) {
            if (fxn.this.dgx <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / fxn.this.dgx;
        }
    }

    public class gff extends com.bytedance.adsdk.ugeno.tw.gff {
        public gff(Context context) {
            super(context);
        }

        private MotionEvent fxn(MotionEvent motionEvent) {
            float width = getWidth();
            float height = getHeight();
            motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
            return motionEvent;
        }

        @Override // com.bytedance.adsdk.ugeno.tw.gff, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
            if (!fxn.this.ckl) {
                return false;
            }
            try {
                if (fxn.this.ums != 1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(fxn(motionEvent));
                fxn(motionEvent);
                return zOnInterceptTouchEvent;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.tw.gff, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!fxn.this.ckl) {
                return false;
            }
            try {
                return fxn.this.ums == 1 ? super.onTouchEvent(fxn(motionEvent)) : super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
    }

    public class kg extends Scroller {
        public kg(Context context, Interpolator interpolator) {
            super(context, interpolator);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, fxn.this.bh);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, fxn.this.bh);
        }
    }

    public fxn(Context context) {
        super(context);
        this.fxn = new CopyOnWriteArrayList();
        this.hm = 2000;
        this.rb = 500;
        this.bh = 500;
        this.f19910sg = 0;
        this.tw = -1;
        this.jq = -1;
        this.hie = Constants.NORMAL;
        this.dgx = 1.0f;
        this.mvp = true;
        this.rlu = true;
        this.zu = true;
        this.ckl = true;
        this.je = 0;
        this.ud = 0;
        this.dx = 0;
        this.ums = 0;
        this.zn = new Runnable() { // from class: com.bytedance.adsdk.ugeno.bh.fxn.2
            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                int currentItem = fxn.this.kg.getCurrentItem() + 1;
                if (fxn.this.zu) {
                    if (currentItem >= 1024) {
                        fxn.this.kg.fxn(512, false);
                        return;
                    } else {
                        fxn.this.kg.fxn(currentItem, true);
                        return;
                    }
                }
                com.bytedance.adsdk.ugeno.tw.kg adapter = fxn.this.kg.getAdapter();
                if (adapter != null) {
                    if (currentItem >= adapter.fxn()) {
                        fxn.this.kg.fxn(0, false);
                    } else {
                        fxn.this.kg.fxn(currentItem, true);
                    }
                }
            }
        };
        this.ggo = new Runnable() { // from class: com.bytedance.adsdk.ugeno.bh.fxn.3
            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                if (fxn.this.rlu) {
                    int currentItem = fxn.this.kg.getCurrentItem() + 1;
                    if (fxn.this.zu) {
                        if (currentItem >= 1024) {
                            fxn.this.kg.fxn(512, false);
                        } else {
                            fxn.this.kg.fxn(currentItem, true);
                        }
                        fxn fxnVar = fxn.this;
                        fxnVar.postDelayed(fxnVar.ggo, fxn.this.hm);
                        return;
                    }
                    com.bytedance.adsdk.ugeno.tw.kg adapter = fxn.this.kg.getAdapter();
                    if (adapter != null) {
                        if (currentItem >= adapter.fxn()) {
                            fxn.this.kg.fxn(0, false);
                            fxn fxnVar2 = fxn.this;
                            fxnVar2.postDelayed(fxnVar2.ggo, fxn.this.hm);
                        } else {
                            fxn.this.kg.fxn(currentItem, true);
                            fxn fxnVar3 = fxn.this;
                            fxnVar3.postDelayed(fxnVar3.ggo, fxn.this.hm);
                        }
                    }
                }
            }
        };
        this.gff = context;
        this.iwp = new FrameLayout(context);
        this.kg = fxn();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.iwp.addView(this.kg, layoutParams);
        addView(this.iwp);
    }

    @Override // com.bytedance.adsdk.ugeno.tw.gff.hm
    public void dgx(int i) {
        int i2;
        if (this.uhw != null) {
            int iFxn = hm.fxn(this.zu, i, this.fxn.size());
            i2 = i;
            this.uhw.fxn(this.zu, iFxn, i2, iFxn == 0, iFxn == this.fxn.size() - 1);
        } else {
            i2 = i;
        }
        if (this.mvp) {
            this.jz.fxn(i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.rlu) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                if (!this.xdg) {
                    rb();
                }
            } else if (action == 0) {
                bh();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public com.bytedance.adsdk.ugeno.tw.kg getAdapter() {
        return this.kg.getAdapter();
    }

    public int getCurrentItem() {
        return this.kg.getCurrentItem();
    }

    public com.bytedance.adsdk.ugeno.tw.gff getViewPager() {
        return this.kg;
    }

    public abstract View hie(int i);

    public fxn jq(int i) throws Resources.NotFoundException {
        this.jq = i;
        fxn(this.hie, this.f19910sg, this.tw, i, true);
        return this;
    }

    @Override // com.bytedance.adsdk.ugeno.tw.gff.hm
    public void mvp(int i) {
        if (i == 1 && this.xdg) {
            bh();
        }
        com.bytedance.adsdk.ugeno.bh.gff gffVar = this.uhw;
        if (gffVar != null) {
            gffVar.fxn(this.zu, i);
        }
    }

    public void rlu(int i) throws Resources.NotFoundException {
        fxn(this.hie, this.f19910sg, this.tw, this.jq, true);
        if (this.bx == null) {
            this.bx = new C0132fxn();
            this.kg.fxn((gff.hm) this);
            this.kg.setAdapter(this.bx);
        }
        if (this.zu) {
            if (i >= 1024) {
                this.kg.fxn(512, false);
                return;
            } else {
                this.kg.fxn(i, true);
                return;
            }
        }
        if (i < 0 || i >= this.fxn.size()) {
            return;
        }
        this.kg.fxn(i, true);
    }

    public void setOnPageChangeListener(com.bytedance.adsdk.ugeno.bh.gff gffVar) {
        this.uhw = gffVar;
    }

    public void setTwoItems(boolean z) {
        this.rmu = z;
    }

    public fxn bh(int i) {
        this.jz.setUnSelectedColor(i);
        return this;
    }

    public com.bytedance.adsdk.ugeno.tw.gff fxn() {
        return new gff(getContext());
    }

    public fxn gff(float f) {
        this.jz.setIndicatorX(f);
        return this;
    }

    public fxn hm(float f) {
        this.jz.setIndicatorY(f);
        return this;
    }

    public fxn kg(float f) {
        this.jz.setIndicatorHeight((int) f);
        return this;
    }

    public fxn rb(int i) {
        this.jz.setSelectedColor(i);
        return this;
    }

    public fxn sg(int i) throws Resources.NotFoundException {
        this.f19910sg = i;
        fxn(this.hie, i, this.tw, this.jq, true);
        return this;
    }

    public fxn<T> tw(int i) throws Resources.NotFoundException {
        this.tw = i;
        fxn(this.hie, this.f19910sg, i, this.jq, true);
        return this;
    }

    public void bh() {
        removeCallbacks(this.ggo);
    }

    public fxn fxn(String str) {
        if (TextUtils.equals(str, "rectangle")) {
            this.jz = new com.bytedance.adsdk.ugeno.bh.fxn.gff(this.gff);
        } else {
            this.jz = new com.bytedance.adsdk.ugeno.bh.fxn.kg(this.gff);
        }
        addView(this.jz, new FrameLayout.LayoutParams(-2, -2));
        return this;
    }

    public fxn gff(int i) {
        this.bh = i;
        if (this.ke == null) {
            this.ke = new kg(this.gff, mve);
        }
        this.kg.setScroller(this.ke);
        return this;
    }

    public fxn hm(int i) {
        this.hm = i;
        rb();
        return this;
    }

    public fxn kg() {
        this.jz.fxn();
        return this;
    }

    public fxn rb(float f) {
        this.dgx = f;
        return this;
    }

    private boolean sg() {
        return this.fxn.size() <= 2 && this.zu;
    }

    public fxn kg(String str) {
        this.jz.setIndicatorDirection(str);
        return this;
    }

    public fxn rb(boolean z) {
        this.xdg = z;
        return this;
    }

    public fxn hm(boolean z) throws Resources.NotFoundException {
        this.jz.setLoop(z);
        if (this.zu != z) {
            int iFxn = hm.fxn(z, this.kg.getCurrentItem(), this.fxn.size());
            this.zu = z;
            C0132fxn c0132fxn = this.bx;
            if (c0132fxn != null) {
                c0132fxn.gff();
                this.kg.setCurrentItem(iFxn);
            }
        }
        return this;
    }

    public fxn kg(int i) {
        this.rb = i;
        return this;
    }

    public void rb() {
        removeCallbacks(this.ggo);
        postDelayed(this.ggo, this.hm);
    }

    public fxn kg(boolean z) {
        this.ckl = z;
        return this;
    }

    public fxn fxn(float f) {
        this.jz.setIndicatorWidth((int) f);
        return this;
    }

    public fxn gff(boolean z) {
        this.mvp = z;
        return this;
    }

    public fxn fxn(int i) {
        this.ums = i;
        return this;
    }

    public fxn gff(String str) throws Resources.NotFoundException {
        this.hie = str;
        fxn(str, this.f19910sg, this.tw, this.jq, true);
        return this;
    }

    public fxn fxn(boolean z) {
        this.rlu = z;
        rb();
        return this;
    }

    public void gff() throws Resources.NotFoundException {
        int i;
        fxn(this.hie, this.f19910sg, this.tw, this.jq, true);
        if (this.bx == null) {
            this.bx = new C0132fxn();
            this.kg.fxn((gff.hm) this);
            this.kg.setAdapter(this.bx);
        }
        int i2 = this.je;
        if (i2 < 0 || i2 >= this.fxn.size()) {
            this.je = 0;
        }
        if (this.zu) {
            i = this.je + 512;
        } else {
            i = this.je;
        }
        this.kg.fxn(i, true);
        if (!this.zu) {
            dgx(i);
        }
        if (this.rlu) {
            rb();
        }
    }

    public void fxn(String str, int i, int i2, int i3, boolean z) throws Resources.NotFoundException {
        C0132fxn c0132fxn = this.bx;
        if (c0132fxn != null) {
            c0132fxn.gff();
        }
        this.kg.setPageMargin(i);
        if (i2 > 0 || i3 > 0) {
            if (this.ums == 1) {
                this.kg.setPadding(0, i2 + i, 0, i3 + i);
            } else {
                this.kg.setPadding(i2 + i, 0, i3 + i, 0);
            }
            this.iwp.setClipChildren(false);
            this.kg.setClipChildren(false);
            this.kg.setClipToPadding(false);
        }
        if (this.ums == 1) {
            com.bytedance.adsdk.ugeno.bh.kg.hm hmVar = new com.bytedance.adsdk.ugeno.bh.kg.hm();
            hmVar.fxn(str);
            this.kg.fxn(true, (gff.rb) hmVar);
            this.kg.setOverScrollMode(2);
        } else if (TextUtils.equals(str, "linear")) {
            this.kg.fxn(false, (gff.rb) new com.bytedance.adsdk.ugeno.bh.kg.gff());
        } else if (TextUtils.equals(str, "cube")) {
            this.kg.fxn(false, (gff.rb) new com.bytedance.adsdk.ugeno.bh.kg.fxn());
        } else if (TextUtils.equals(str, "fade")) {
            this.kg.fxn(false, (gff.rb) new com.bytedance.adsdk.ugeno.bh.kg.kg());
        } else {
            this.kg.fxn(false, (gff.rb) null);
        }
        this.kg.setOffscreenPageLimit((int) this.dgx);
    }

    public void hm() throws Resources.NotFoundException {
        bh();
        if (this.bx != null) {
            this.kg.kg((gff.hm) this);
            this.kg.setAdapter(null);
            this.bx = null;
            this.kg.removeAllViews();
            this.fxn.clear();
            this.jz.gff();
        }
    }

    public View fxn(int i, int i2) {
        if (this.fxn.size() == 0) {
            return new View(getContext());
        }
        View viewHie = hie(i2);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (viewHie instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (sg()) {
            viewHie.setTag("two_items_tag");
        }
        if (viewHie.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewHie.getParent()).removeView(viewHie);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(viewHie, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        if (sg()) {
            frameLayout.setTag(Integer.valueOf(i));
        }
        return frameLayout;
    }

    public fxn<T> fxn(T t) {
        if (t != null) {
            this.fxn.add(t);
            if (this.mvp) {
                this.jz.kg();
            }
        }
        C0132fxn c0132fxn = this.bx;
        if (c0132fxn != null) {
            c0132fxn.gff();
            this.jz.fxn(this.je, this.kg.getCurrentItem());
        }
        return this;
    }

    @Override // com.bytedance.adsdk.ugeno.tw.gff.hm
    public void fxn(int i, float f, int i2) {
        com.bytedance.adsdk.ugeno.bh.gff gffVar = this.uhw;
        if (gffVar != null) {
            boolean z = this.zu;
            gffVar.fxn(z, hm.fxn(z, i, this.fxn.size()), f, i2);
        }
        if (sg()) {
            fxn(i, findViewWithTag(Integer.valueOf(i)));
            if (f > 0.0f) {
                int i3 = i + 1;
                fxn(i3, findViewWithTag(Integer.valueOf(i3)));
            }
        }
    }

    private void fxn(int i, View view) {
        View viewFindViewWithTag;
        if ((view instanceof ViewGroup) && (viewFindViewWithTag = view.findViewWithTag("two_items_tag")) == null) {
            T t = this.fxn.get(hm.fxn(true, i, this.fxn.size()));
            if (t == null) {
                return;
            }
            if (t instanceof com.bytedance.adsdk.ugeno.kg.gff) {
                viewFindViewWithTag = ((com.bytedance.adsdk.ugeno.kg.gff) t).dgx();
            } else if (t instanceof View) {
                viewFindViewWithTag = (View) t;
            }
            if (viewFindViewWithTag == null) {
                return;
            }
            if (viewFindViewWithTag.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
            }
            ((ViewGroup) view).addView(viewFindViewWithTag);
        }
    }
}
