package com.shortreel.drama.work.circleview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.shortreel.base.util.utils.EventBusRegisterUtil;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.R$mipmap;
import com.shortreel.drama.R$styleable;
import com.shortreel.drama.databinding.ReelactGoldTitleRenwuViewBinding;
import com.shortreel.drama.work.Info.HomeInfoModel;
import io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.ThreadMode;
import p070OOOOoOOOOo.C1086oOooooOooo;
import p073OOOOOOOO.AbstractC1090oOooooOooo;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p103Oo00Oo00.O0OOoO0OOo;
import p103Oo00Oo00.O0Oo0O0Oo0;
import p112Oo0OOo0O.InterfaceC1184oOooOoOooO;
import p198o0O0o0O0.oOooOoOooO;
import p212o0Ooo0Oo.InterfaceC6379O0o0OO0o0O;
import p234o0ooo0oo.InterfaceC6471oOooOoOooO;
import p234o0ooo0oo.InterfaceC6472oOooooOooo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes6.dex */
public class GoldTitleRenwuView extends ConstraintLayout implements InterfaceViewOnClickListenerC1153O0OooO0Ooo, InterfaceC1184oOooOoOooO, InterfaceC6471oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String f14466O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public HomeInfoModel f14467O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int[] f14468O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public List f14469O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f14470O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public List f14471O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f14472O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public Runnable f14473O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public InterfaceC6472oOooooOooo f14474O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean f14475O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public ObjectAnimator f14476O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f14477O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f14478O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public p070OOOOoOOOOo.oOoOoOoO f14479O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f14480O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public C1086oOooooOooo f14481OOOoOOOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public ReelactGoldTitleRenwuViewBinding f14482oOOoooOOoo;

    /* renamed from: com.shortreel.drama.work.circleview.GoldTitleRenwuView$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo implements Runnable {
        public oOOoooOOoo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (GoldTitleRenwuView.this.f14482oOOoooOOoo != null) {
                GoldTitleRenwuView goldTitleRenwuView = GoldTitleRenwuView.this;
                goldTitleRenwuView.m12642OOoOOOoO(goldTitleRenwuView.f14482oOOoooOOoo.f14305oOoOoOoO);
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.circleview.GoldTitleRenwuView$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO extends AnimatorListenerAdapter {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ ImageView f14484oOOoooOOoo;

        public oOoOoOoO(GoldTitleRenwuView goldTitleRenwuView, ImageView imageView) {
            this.f14484oOOoooOOoo = imageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f14484oOOoooOOoo.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f14484oOOoooOOoo.setVisibility(0);
        }
    }

    /* renamed from: com.shortreel.drama.work.circleview.GoldTitleRenwuView$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C5492oOooOoOooO implements Callback {
        public C5492oOooOoOooO() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (response == null || response.body() == null) {
                return;
            }
            GoldTitleRenwuView.this.f14467O00ooO00oo = (HomeInfoModel) response.body();
            GoldTitleRenwuView.this.m12641OOOoOOOo();
            if (GoldTitleRenwuView.this.f14474O0o0oO0o0o != null) {
                GoldTitleRenwuView.this.f14474O0o0oO0o0o.mo12795oOOoooOOoo(GoldTitleRenwuView.this.f14467O00ooO00oo);
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.circleview.GoldTitleRenwuView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5493oOooooOooo extends AnimatorListenerAdapter {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ ImageView f14487oOOoooOOoo;

        public C5493oOooooOooo(ImageView imageView) {
            this.f14487oOOoooOOoo = imageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f14487oOOoooOOoo.setVisibility(8);
            if (GoldTitleRenwuView.this.f14473O0o0OO0o0O != null) {
                GoldTitleRenwuView.this.f14473O0o0OO0o0O.run();
                GoldTitleRenwuView.this.f14473O0o0OO0o0O = null;
            }
            if (GoldTitleRenwuView.this.f14479O0oooO0ooo != null && !GoldTitleRenwuView.this.f14479O0oooO0ooo.isDisposed()) {
                GoldTitleRenwuView.this.f14479O0oooO0ooo.dispose();
            }
            GoldTitleRenwuView.this.m12633OOo0OOo0("onGetGold");
            GoldTitleRenwuView.this.m12637O0oOoO0oOo();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f14487oOOoooOOoo.setVisibility(0);
        }
    }

    public GoldTitleRenwuView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public void m12633OOo0OOo0(String str) {
        oOooOoOooO.m16864oOOoooOOoo((Activity) getContext(), this.f14466O000oO000o, str, new C5492oOooOoOooO());
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m12636O0oOOO0oOO() {
        if (this.f14471O0OooO0Ooo.size() > 0) {
            Iterator it = this.f14471O0OooO0Ooo.iterator();
            while (it.hasNext()) {
                ((AnimatorSet) it.next()).cancel();
            }
            this.f14471O0OooO0Ooo.clear();
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m12637O0oOoO0oOo() {
        ReelactGoldTitleRenwuViewBinding reelactGoldTitleRenwuViewBinding = this.f14482oOOoooOOoo;
        if (reelactGoldTitleRenwuViewBinding == null) {
            return;
        }
        reelactGoldTitleRenwuViewBinding.f14300O000oO000o.setVisibility(8);
        ObjectAnimator objectAnimator = this.f14476O0oOOO0oOO;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m12638O0oo0O0oo0(int[] iArr, int[] iArr2, List list) {
        int i = iArr[0] - iArr2[0];
        int i2 = iArr[1] - iArr2[1];
        int i3 = 0;
        while (i3 < list.size()) {
            ImageView imageView = (ImageView) list.get(i3);
            AnimatorSet animatorSetM2184oOoOoOoO = O0OOoO0OOo.m2184oOoOoOoO(imageView, 300L, i, i2, 0, 0);
            animatorSetM2184oOoOoOoO.playTogether(O0OOoO0OOo.m2186oOooooOooo(imageView, 1.0f, 0.5f, 300L));
            animatorSetM2184oOoOoOoO.addListener(i3 == this.f14470O0Oo0O0Oo0 - 1 ? new C5493oOooooOooo(imageView) : new oOoOoOoO(this, imageView));
            this.f14471O0OooO0Ooo.add(animatorSetM2184oOoOoOoO);
            i3++;
        }
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final /* synthetic */ void m12639O0oooO0ooo(Long l) {
        if (this.f14480O0ooO0oo < this.f14470O0Oo0O0Oo0) {
            m12645Oo0OoOo0Oo();
        } else {
            m17715oOooooOooo(this.f14479O0oooO0ooo);
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final ImageView m12640O0ooO0oo() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setVisibility(4);
        if (this.f14477O0oOoO0oOo == 0) {
            int iM12277oOooOoOooO = PhoneUtils.m12277oOooOoOooO(50.0f);
            this.f14477O0oOoO0oOo = iM12277oOooOoOooO;
            this.f14478O0oo0O0oo0 = iM12277oOooOoOooO;
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(this.f14477O0oOoO0oOo, this.f14478O0oo0O0oo0);
        layoutParams.leftToLeft = this.f14482oOOoooOOoo.f14307oOooooOooo.getId();
        layoutParams.rightToRight = this.f14482oOOoooOOoo.f14307oOooooOooo.getId();
        layoutParams.topToTop = this.f14482oOOoooOOoo.f14307oOooooOooo.getId();
        layoutParams.bottomToBottom = this.f14482oOOoooOOoo.f14307oOooooOooo.getId();
        addView(imageView, layoutParams);
        imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), R$mipmap.reelact_img_gold_animate));
        return imageView;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final void m12641OOOoOOOo() {
        ReelactGoldTitleRenwuViewBinding reelactGoldTitleRenwuViewBinding;
        HomeInfoModel homeInfoModel = this.f14467O00ooO00oo;
        if (homeInfoModel == null || (reelactGoldTitleRenwuViewBinding = this.f14482oOOoooOOoo) == null) {
            return;
        }
        reelactGoldTitleRenwuViewBinding.f14301O00ooO00oo.setText(homeInfoModel.balance);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m12642OOoOOOoO(View view) {
        ReelactGoldTitleRenwuViewBinding reelactGoldTitleRenwuViewBinding = this.f14482oOOoooOOoo;
        if (reelactGoldTitleRenwuViewBinding == null) {
            return;
        }
        if (this.f14468O0O0oO0O0o == null) {
            int[] iArr = new int[2];
            this.f14468O0O0oO0O0o = iArr;
            reelactGoldTitleRenwuViewBinding.f14307oOooooOooo.getLocationInWindow(iArr);
            int[] iArr2 = this.f14468O0O0oO0O0o;
            iArr2[0] = iArr2[0] + (this.f14482oOOoooOOoo.f14307oOooooOooo.getWidth() / 2);
            int[] iArr3 = this.f14468O0O0oO0O0o;
            iArr3[1] = iArr3[1] + (this.f14482oOOoooOOoo.f14307oOooooOooo.getHeight() / 2);
        }
        if (this.f14469O0OOoO0OOo == null) {
            this.f14469O0OOoO0OOo = new ArrayList();
            for (int i = 0; i < this.f14470O0Oo0O0Oo0; i++) {
                this.f14469O0OOoO0OOo.add(m12640O0ooO0oo());
            }
        }
        int[] iArr4 = new int[2];
        view.getLocationInWindow(iArr4);
        iArr4[0] = iArr4[0] + (view.getWidth() / 2);
        iArr4[1] = iArr4[1] + (view.getHeight() / 2);
        m12636O0oOOO0oOO();
        m12638O0oo0O0oo0(iArr4, this.f14468O0O0oO0O0o, this.f14469O0OOoO0OOo);
        m12644Oo0OOOo0OO();
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final void m12643Oo00oOo00o(String str) {
        ReelactGoldTitleRenwuViewBinding reelactGoldTitleRenwuViewBinding = this.f14482oOOoooOOoo;
        if (reelactGoldTitleRenwuViewBinding == null) {
            return;
        }
        reelactGoldTitleRenwuViewBinding.f14303O0OOoO0OOo.setText(str);
        this.f14482oOOoooOOoo.f14300O000oO000o.setVisibility(0);
        if (this.f14476O0oOOO0oOO == null) {
            this.f14476O0oOOO0oOO = O0OOoO0OOo.m2185oOooOoOooO(this.f14482oOOoooOOoo.f14304oOOoooOOoo, 4000L);
        }
        this.f14476O0oOOO0oOO.start();
        this.f14482oOOoooOOoo.f14303O0OOoO0OOo.postDelayed(new oOOoooOOoo(), 500L);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final void m12644Oo0OOOo0OO() {
        O0Oo0O0Oo0.m2187oOooOoOooO().m2188O000oO000o();
        this.f14472O0o00O0o00 = this.f14471O0OooO0Ooo.size() <= 0;
        this.f14480O0ooO0oo = 0;
        m17715oOooooOooo(this.f14479O0oooO0ooo);
        p070OOOOoOOOOo.oOoOoOoO ooooooooM13813O0OooO0Ooo = AbstractC5886O0oo0O0oo0.m13806O00ooO00oo(0L, 120L, TimeUnit.MILLISECONDS).m13811O0OOoO0OOo(p080OOOoOOOo.oOooOoOooO.m1617oOOoooOOoo()).m13811O0OOoO0OOo(AbstractC1090oOooooOooo.m1531oOOoooOOoo()).m13813O0OooO0Ooo(new p079OOOoOOOo.oOOoooOOoo() { // from class: o0oo̾o0ooޅ̾.oOoOŞoOoO๓Ş
            @Override // p079OOOoOOOo.oOOoooOOoo
            public final void accept(Object obj) {
                this.f17719oOOoooOOoo.m12639O0oooO0ooo((Long) obj);
            }
        });
        this.f14479O0oooO0ooo = ooooooooM13813O0OooO0Ooo;
        m17714oOooOoOooO(ooooooooM13813O0OooO0Ooo);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final void m12645Oo0OoOo0Oo() {
        AnimatorSet animatorSet;
        if (this.f14480O0ooO0oo >= this.f14470O0Oo0O0Oo0) {
            return;
        }
        if (!this.f14471O0OooO0Ooo.isEmpty() && (animatorSet = (AnimatorSet) this.f14471O0OooO0Ooo.get(this.f14480O0ooO0oo)) != null) {
            animatorSet.start();
        }
        this.f14480O0ooO0oo++;
    }

    @Override // p234o0ooo0oo.InterfaceC6471oOooOoOooO
    public C1086oOooooOooo getCompositeDisposable() {
        if (this.f14481OOOoOOOo == null) {
            this.f14481OOOoOOOo = new C1086oOooooOooo();
        }
        return this.f14481OOOoOOOo;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        BaseLog.m12271oOooooOooo("onAttachedToWindow");
        EventBusRegisterUtil.f13858oOooOoOooO.m12229oOooOoOooO(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ReelactGoldTitleRenwuViewBinding reelactGoldTitleRenwuViewBinding = this.f14482oOOoooOOoo;
        if (reelactGoldTitleRenwuViewBinding != null && view == reelactGoldTitleRenwuViewBinding.f14301O00ooO00oo) {
            report("click", "money", null);
            AbstractC6497oOooooOooo.m17938oOoOoOoO((Activity) getContext(), "withdraw", new Object[0]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BaseLog.m12271oOooooOooo("onDetachedFromWindow");
        this.f14482oOOoooOOoo = null;
        EventBusRegisterUtil.f13858oOooOoOooO.m12230oOooooOooo(this);
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onRewardEvent(RewardDialogEvent rewardDialogEvent) {
        if (this.f14475O0oO0O0oO0) {
            if (TextUtils.isEmpty(rewardDialogEvent.reward)) {
                m12633OOo0OOo0("onGetGold");
            } else {
                m12643Oo00oOo00o(rewardDialogEvent.reward);
            }
        }
    }

    public void setVisible(boolean z) {
        this.f14475O0oO0O0oO0 = z;
        if (z) {
            m12633OOo0OOo0("onVisible");
        }
    }

    public GoldTitleRenwuView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GoldTitleRenwuView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14470O0Oo0O0Oo0 = 9;
        this.f14471O0OooO0Ooo = new ArrayList();
        this.f14472O0o00O0o00 = false;
        this.f14480O0ooO0oo = 0;
        this.f14482oOOoooOOoo = ReelactGoldTitleRenwuViewBinding.m12497oOooooOooo(LayoutInflater.from(getContext()), this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.GoldTitleView);
        this.f14466O000oO000o = typedArrayObtainStyledAttributes.getString(R$styleable.GoldTitleView_scene);
        typedArrayObtainStyledAttributes.recycle();
        viewClick(this.f14482oOOoooOOoo.f14301O00ooO00oo);
        isInEditMode();
    }
}
