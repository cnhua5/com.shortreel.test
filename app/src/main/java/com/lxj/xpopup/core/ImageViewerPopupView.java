package com.lxj.xpopup.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeTransform;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.util.O000oO000o;
import com.lxj.xpopup.util.XPermission;
import com.lxj.xpopup.widget.BlankView;
import com.lxj.xpopup.widget.HackyViewPager;
import com.lxj.xpopup.widget.PhotoViewContainer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class ImageViewerPopupView extends BasePopupView implements p311ooOO0ooOO0.oOOoooOOoo, View.OnClickListener {

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public FrameLayout f13485Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public PhotoViewContainer f13486Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public BlankView f13487Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public TextView f13488Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public ArgbEvaluator f13489OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public HackyViewPager f13490OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public TextView f13491OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public List f13492OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public Rect f13493OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public ImageView f13494OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public int f13495OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public PhotoView f13496Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public boolean f13497Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public int f13498Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public int f13499OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public int f13500Oooo0Oooo0;

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public boolean f13501OoooOOoooO;

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public boolean f13502OooooOoooo;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public boolean f13503OoooOooo;

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public View f13504o0000o0000;

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public int f13505o000o000;

    public class PhotoViewAdapter extends PagerAdapter implements ViewPager.OnPageChangeListener {
        public PhotoViewAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            if (imageViewerPopupView.f13501OoooOOoooO) {
                return 100000;
            }
            return imageViewerPopupView.f13492OoOO0OoOO0.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            if (imageViewerPopupView.f13501OoooOOoooO) {
                i %= imageViewerPopupView.f13492OoOO0OoOO0.size();
            }
            m12016oOooooOooo(viewGroup.getContext());
            m12015oOoOoOoO(viewGroup.getContext());
            ImageViewerPopupView.this.getClass();
            ImageViewerPopupView.this.f13492OoOO0OoOO0.get(i);
            PhotoView photoView = ImageViewerPopupView.this.f13496Ooo00Ooo00;
            throw null;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return obj == view;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final ProgressBar m12015oOoOoOoO(Context context) {
            ProgressBar progressBar = new ProgressBar(context);
            progressBar.setIndeterminate(true);
            int iM12062O0o00O0o00 = O000oO000o.m12062O0o00O0o00(ImageViewerPopupView.this.f13485Oo0OOOo0OO.getContext(), 40.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM12062O0o00O0o00, iM12062O0o00O0o00);
            layoutParams.gravity = 17;
            progressBar.setLayoutParams(layoutParams);
            progressBar.setVisibility(8);
            return progressBar;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final FrameLayout m12016oOooooOooo(Context context) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            imageViewerPopupView.f13495OoOoOoOo = i;
            imageViewerPopupView.m12012o000oo000o();
            ImageViewerPopupView.this.getClass();
        }
    }

    /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo implements XPermission.oOooOoOooO {
        public oOOoooOOoo() {
        }

        @Override // com.lxj.xpopup.util.XPermission.oOooOoOooO
        public void onDenied() {
        }

        @Override // com.lxj.xpopup.util.XPermission.oOooOoOooO
        public void onGranted() {
            Context context = ImageViewerPopupView.this.getContext();
            ImageViewerPopupView.this.getClass();
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            O000oO000o.m12078Oo0oOOo0oO(context, null, imageViewerPopupView.f13492OoOO0OoOO0.get(imageViewerPopupView.getRealPosition()));
        }
    }

    /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements Runnable {

        /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO extends TransitionListenerAdapter {
            public oOooOoOooO() {
            }

            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition) {
                ImageViewerPopupView.this.f13490OoO0oOoO0o.setScaleX(1.0f);
                ImageViewerPopupView.this.f13490OoO0oOoO0o.setScaleY(1.0f);
                ImageViewerPopupView.this.f13496Ooo00Ooo00.setScaleX(1.0f);
                ImageViewerPopupView.this.f13496Ooo00Ooo00.setScaleY(1.0f);
                ImageViewerPopupView.this.f13487Oo0o0Oo0o0.setVisibility(4);
                ImageViewerPopupView.this.f13496Ooo00Ooo00.setTranslationX(r3.f13493OoOoOOoOoO.left);
                ImageViewerPopupView.this.f13496Ooo00Ooo00.setTranslationY(r3.f13493OoOoOOoOoO.top);
                ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
                O000oO000o.m12079OoO0OOoO0O(imageViewerPopupView.f13496Ooo00Ooo00, imageViewerPopupView.f13493OoOoOOoOoO.width(), ImageViewerPopupView.this.f13493OoOoOOoOoO.height());
            }

            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition) {
                super.onTransitionStart(transition);
                ImageViewerPopupView.this.mo11971O0oooO0ooo();
            }
        }

        /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
        public class C5468oOooooOooo extends AnimatorListenerAdapter {
            public C5468oOooooOooo() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                View view = ImageViewerPopupView.this.f13504o0000o0000;
                if (view != null) {
                    view.setVisibility(4);
                }
            }
        }

        public oOoOoOoO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TransitionManager.beginDelayedTransition((ViewGroup) ImageViewerPopupView.this.f13496Ooo00Ooo00.getParent(), new TransitionSet().setDuration(ImageViewerPopupView.this.getAnimationDuration()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator()).addListener((Transition.TransitionListener) new oOooOoOooO()));
            ImageViewerPopupView.this.f13496Ooo00Ooo00.setScaleX(1.0f);
            ImageViewerPopupView.this.f13496Ooo00Ooo00.setScaleY(1.0f);
            ImageViewerPopupView.this.f13496Ooo00Ooo00.setTranslationX(r0.f13493OoOoOOoOoO.left);
            ImageViewerPopupView.this.f13496Ooo00Ooo00.setTranslationY(r0.f13493OoOoOOoOoO.top);
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            imageViewerPopupView.f13496Ooo00Ooo00.setScaleType(imageViewerPopupView.f13494OoOooOoOoo.getScaleType());
            ImageViewerPopupView imageViewerPopupView2 = ImageViewerPopupView.this;
            O000oO000o.m12079OoO0OOoO0O(imageViewerPopupView2.f13496Ooo00Ooo00, imageViewerPopupView2.f13493OoOoOOoOoO.width(), ImageViewerPopupView.this.f13493OoOoOOoOoO.height());
            ImageViewerPopupView.this.m12010o0000o0000(0);
            View view = ImageViewerPopupView.this.f13504o0000o0000;
            if (view != null) {
                view.animate().alpha(0.0f).setDuration(ImageViewerPopupView.this.getAnimationDuration()).setListener(new C5468oOooooOooo()).start();
            }
        }
    }

    /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class RunnableC5469oOooOoOooO implements Runnable {

        /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public class C0338oOooOoOooO extends TransitionListenerAdapter {
            public C0338oOooOoOooO() {
            }

            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition) {
                ImageViewerPopupView.this.f13490OoO0oOoO0o.setVisibility(0);
                ImageViewerPopupView.this.f13496Ooo00Ooo00.setVisibility(4);
                ImageViewerPopupView.this.m12012o000oo000o();
                ImageViewerPopupView.this.f13486Oo0OoOo0Oo.isReleasing = false;
            }
        }

        public RunnableC5469oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TransitionManager.beginDelayedTransition((ViewGroup) ImageViewerPopupView.this.f13496Ooo00Ooo00.getParent(), new TransitionSet().setDuration(ImageViewerPopupView.this.getAnimationDuration()).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()).setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator()).addListener((Transition.TransitionListener) new C0338oOooOoOooO()));
            ImageViewerPopupView.this.f13496Ooo00Ooo00.setTranslationY(0.0f);
            ImageViewerPopupView.this.f13496Ooo00Ooo00.setTranslationX(0.0f);
            ImageViewerPopupView.this.f13496Ooo00Ooo00.setScaleType(ImageView.ScaleType.FIT_CENTER);
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            O000oO000o.m12079OoO0OOoO0O(imageViewerPopupView.f13496Ooo00Ooo00, imageViewerPopupView.f13486Oo0OoOo0Oo.getWidth(), ImageViewerPopupView.this.f13486Oo0OoOo0Oo.getHeight());
            ImageViewerPopupView imageViewerPopupView2 = ImageViewerPopupView.this;
            imageViewerPopupView2.m12010o0000o0000(imageViewerPopupView2.f13505o000o000);
            View view = ImageViewerPopupView.this.f13504o0000o0000;
            if (view != null) {
                view.animate().alpha(1.0f).setDuration(ImageViewerPopupView.this.getAnimationDuration()).start();
            }
        }
    }

    /* renamed from: com.lxj.xpopup.core.ImageViewerPopupView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5470oOooooOooo implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ int f13513O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ int f13515oOOoooOOoo;

        public C5470oOooooOooo(int i, int i2) {
            this.f13515oOOoooOOoo = i;
            this.f13513O000oO000o = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            imageViewerPopupView.f13486Oo0OoOo0Oo.setBackgroundColor(((Integer) imageViewerPopupView.f13489OoO0OOoO0O.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(this.f13515oOOoooOOoo), Integer.valueOf(this.f13513O000oO000o))).intValue());
        }
    }

    public ImageViewerPopupView(@NonNull Context context) {
        super(context);
        this.f13489OoO0OOoO0O = new ArgbEvaluator();
        this.f13492OoOO0OoOO0 = new ArrayList();
        this.f13493OoOoOOoOoO = null;
        this.f13497Ooo0OOoo0O = true;
        this.f13498Ooo0oOoo0o = Color.parseColor("#f1f1f1");
        this.f13499OooOoOooOo = -1;
        this.f13500Oooo0Oooo0 = -1;
        this.f13503OoooOooo = true;
        this.f13502OooooOoooo = true;
        this.f13501OoooOOoooO = false;
        this.f13505o000o000 = Color.rgb(32, 36, 46);
        this.f13485Oo0OOOo0OO = (FrameLayout) findViewById(R$id.container);
        if (getImplLayoutId() > 0) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f13485Oo0OOOo0OO, false);
            this.f13504o0000o0000 = viewInflate;
            viewInflate.setVisibility(4);
            this.f13504o0000o0000.setAlpha(0.0f);
            this.f13485Oo0OOOo0OO.addView(this.f13504o0000o0000);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public void mo11968O0oOOO0oOO() {
        super.mo11968O0oOOO0oOO();
        HackyViewPager hackyViewPager = this.f13490OoO0oOoO0o;
        hackyViewPager.removeOnPageChangeListener((PhotoViewAdapter) hackyViewPager.getAdapter());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public void mo11970O0oo0O0oo0() {
        if (this.f13403O0Oo0O0Oo0 != p305oo0oo0.O000oO000o.Show) {
            return;
        }
        this.f13403O0Oo0O0Oo0 = p305oo0oo0.O000oO000o.Dismissing;
        mo11974OOo0OOo0();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OOo0ŻOOo0૭Ż */
    public void mo11974OOo0OOo0() {
        if (this.f13494OoOooOoOoo != null) {
            this.f13488Oo0oOOo0oO.setVisibility(4);
            this.f13491OoO0OoO0.setVisibility(4);
            this.f13490OoO0oOoO0o.setVisibility(4);
            this.f13486Oo0OoOo0Oo.isReleasing = true;
            this.f13496Ooo00Ooo00.setVisibility(0);
            this.f13496Ooo00Ooo00.post(new oOoOoOoO());
            return;
        }
        this.f13486Oo0OoOo0Oo.setBackgroundColor(0);
        mo11971O0oooO0ooo();
        this.f13490OoO0oOoO0o.setVisibility(4);
        this.f13487Oo0o0Oo0o0.setVisibility(4);
        View view = this.f13504o0000o0000;
        if (view != null) {
            view.setAlpha(0.0f);
            this.f13504o0000o0000.setVisibility(4);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: Oo00oƀOo00oરƀ */
    public void mo11975Oo00oOo00o() {
        if (this.f13494OoOooOoOoo != null) {
            this.f13486Oo0OoOo0Oo.isReleasing = true;
            View view = this.f13504o0000o0000;
            if (view != null) {
                view.setVisibility(0);
            }
            this.f13496Ooo00Ooo00.setVisibility(0);
            m11973OOOoOOOo();
            this.f13496Ooo00Ooo00.post(new RunnableC5469oOooOoOooO());
            return;
        }
        this.f13486Oo0OoOo0Oo.setBackgroundColor(this.f13505o000o000);
        this.f13490OoO0oOoO0o.setVisibility(0);
        m12012o000oo000o();
        this.f13486Oo0OoOo0Oo.isReleasing = false;
        m11973OOOoOOOo();
        View view2 = this.f13504o0000o0000;
        if (view2 != null) {
            view2.setAlpha(1.0f);
            this.f13504o0000o0000.setVisibility(0);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoO0ƊOoO0јƊ */
    public void mo11953OoO0OoO0() throws Resources.NotFoundException {
        super.mo11953OoO0OoO0();
        this.f13488Oo0oOOo0oO = (TextView) findViewById(R$id.tv_pager_indicator);
        this.f13491OoO0OoO0 = (TextView) findViewById(R$id.tv_save);
        this.f13487Oo0o0Oo0o0 = (BlankView) findViewById(R$id.placeholderView);
        PhotoViewContainer photoViewContainer = (PhotoViewContainer) findViewById(R$id.photoViewContainer);
        this.f13486Oo0OoOo0Oo = photoViewContainer;
        photoViewContainer.setOnDragChangeListener(this);
        this.f13490OoO0oOoO0o = (HackyViewPager) findViewById(R$id.pager);
        PhotoViewAdapter photoViewAdapter = new PhotoViewAdapter();
        this.f13490OoO0oOoO0o.setAdapter(photoViewAdapter);
        this.f13490OoO0oOoO0o.setCurrentItem(this.f13495OoOoOoOo);
        this.f13490OoO0oOoO0o.setVisibility(4);
        m12009OoooOOoooO();
        this.f13490OoO0oOoO0o.setOffscreenPageLimit(2);
        this.f13490OoO0oOoO0o.addOnPageChangeListener(photoViewAdapter);
        if (!this.f13502OooooOoooo) {
            this.f13488Oo0oOOo0oO.setVisibility(8);
        }
        if (this.f13503OoooOooo) {
            this.f13491OoO0OoO0.setOnClickListener(this);
        } else {
            this.f13491OoO0OoO0.setVisibility(8);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOoƒOoOoतƒ */
    public void mo11985OoOoOoOo() {
        super.mo11985OoOoOoOo();
        this.f13494OoOooOoOoo = null;
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public final void m12009OoooOOoooO() {
        if (this.f13494OoOooOoOoo == null) {
            return;
        }
        if (this.f13496Ooo00Ooo00 == null) {
            PhotoView photoView = new PhotoView(getContext());
            this.f13496Ooo00Ooo00 = photoView;
            photoView.setEnabled(false);
            this.f13486Oo0OoOo0Oo.addView(this.f13496Ooo00Ooo00);
            this.f13496Ooo00Ooo00.setScaleType(this.f13494OoOooOoOoo.getScaleType());
            this.f13496Ooo00Ooo00.setTranslationX(this.f13493OoOoOOoOoO.left);
            this.f13496Ooo00Ooo00.setTranslationY(this.f13493OoOoOOoOoO.top);
            O000oO000o.m12079OoO0OOoO0O(this.f13496Ooo00Ooo00, this.f13493OoOoOOoOoO.width(), this.f13493OoOoOOoOoO.height());
        }
        this.f13496Ooo00Ooo00.setTag(Integer.valueOf(getRealPosition()));
        m12011o000Oo000O();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public final int getInnerLayoutId() {
        return R$layout._xpopup_image_viewer_popup_view;
    }

    public int getRealPosition() {
        return this.f13501OoooOOoooO ? this.f13495OoOoOoOo % this.f13492OoOO0OoOO0.size() : this.f13495OoOoOoOo;
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final void m12010o0000o0000(int i) {
        int color = ((ColorDrawable) this.f13486Oo0OoOo0Oo.getBackground()).getColor();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new C5470oOooooOooo(color, i));
        valueAnimatorOfFloat.setDuration(getAnimationDuration()).setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.start();
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public final void m12011o000Oo000O() {
        this.f13487Oo0o0Oo0o0.setVisibility(this.f13497Ooo0OOoo0O ? 0 : 4);
        if (this.f13497Ooo0OOoo0O) {
            int i = this.f13498Ooo0oOoo0o;
            if (i != -1) {
                this.f13487Oo0o0Oo0o0.color = i;
            }
            int i2 = this.f13500Oooo0Oooo0;
            if (i2 != -1) {
                this.f13487Oo0o0Oo0o0.radius = i2;
            }
            int i3 = this.f13499OooOoOooOo;
            if (i3 != -1) {
                this.f13487Oo0o0Oo0o0.strokeColor = i3;
            }
            O000oO000o.m12079OoO0OOoO0O(this.f13487Oo0o0Oo0o0, this.f13493OoOoOOoOoO.width(), this.f13493OoOoOOoOoO.height());
            this.f13487Oo0o0Oo0o0.setTranslationX(this.f13493OoOoOOoOoO.left);
            this.f13487Oo0o0Oo0o0.setTranslationY(this.f13493OoOoOOoOoO.top);
            this.f13487Oo0o0Oo0o0.invalidate();
        }
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public final void m12012o000oo000o() {
        if (this.f13492OoOO0OoOO0.size() > 1) {
            int realPosition = getRealPosition();
            this.f13488Oo0oOOo0oO.setText((realPosition + 1) + "/" + this.f13492OoOO0OoOO0.size());
        }
        if (this.f13503OoooOooo) {
            this.f13491OoO0OoO0.setVisibility(0);
        }
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public void m12013o000o000() {
        XPermission.m12094O0o0oO0o0o(getContext(), "STORAGE").m12099O0o0OO0o0O(new oOOoooOOoo()).m12111Oo0OoOo0Oo();
    }

    @Override // p311ooOO0ooOO0.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo12014oOooooOooo(int i, float f, float f2) {
        float f3 = 1.0f - f2;
        this.f13488Oo0oOOo0oO.setAlpha(f3);
        View view = this.f13504o0000o0000;
        if (view != null) {
            view.setAlpha(f3);
        }
        if (this.f13503OoooOooo) {
            this.f13491OoO0OoO0.setAlpha(f3);
        }
        this.f13486Oo0OoOo0Oo.setBackgroundColor(((Integer) this.f13489OoO0OOoO0O.evaluate(f2 * 0.8f, Integer.valueOf(this.f13505o000o000), 0)).intValue());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f13491OoO0OoO0) {
            m12013o000o000();
        }
    }

    @Override // p311ooOO0ooOO0.oOOoooOOoo
    public void onRelease() {
        mo11970O0oo0O0oo0();
    }
}
