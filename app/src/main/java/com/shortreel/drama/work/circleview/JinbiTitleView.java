package com.shortreel.drama.work.circleview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.utils.EventBusRegisterUtil;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.R$mipmap;
import com.shortreel.drama.R$styleable;
import com.shortreel.drama.databinding.ReelactGoldTitleViewBinding;
import com.shortreel.drama.work.Info.HomeInfoModel;
import io.reactivex.rxjava3.core.AbstractC5886O0oo0O0oo0;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.ThreadMode;
import p070OOOOoOOOOo.C1086oOooooOooo;
import p073OOOOOOOO.AbstractC1090oOooooOooo;
import p080OOOoOOOo.oOooOoOooO;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p103Oo00Oo00.O0OOoO0OOo;
import p103Oo00Oo00.O0Oo0O0Oo0;
import p112Oo0OOo0O.InterfaceC1184oOooOoOooO;
import p212o0Ooo0Oo.InterfaceC6379O0o0OO0o0O;
import p234o0ooo0oo.InterfaceC6471oOooOoOooO;
import p234o0ooo0oo.InterfaceC6472oOooooOooo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;
import p326ooo0ooo0.O0O0oO0O0o;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes6.dex */
public class JinbiTitleView extends ConstraintLayout implements InterfaceViewOnClickListenerC1153O0OooO0Ooo, InterfaceC1184oOooOoOooO, InterfaceC6471oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public ObjectAnimator f14488O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f14489O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public String f14490O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f14491O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public HomeInfoModel f14492O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int[] f14493O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public List f14494O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f14495O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public List f14496O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean f14497O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public Runnable f14498O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public InterfaceC6472oOooooOooo f14499O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean f14500O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public boolean f14501O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public ObjectAnimator f14502O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public int f14503OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public int f14504OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public int f14505OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public p070OOOOoOOOOo.oOoOoOoO f14506Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public C1086oOooooOooo f14507Oo0OOOo0OO;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public ReelactGoldTitleViewBinding f14508oOOoooOOoo;

    /* renamed from: com.shortreel.drama.work.circleview.JinbiTitleView$O000oŠO000o͗Š, reason: invalid class name */
    public class O000oO000o implements Runnable {
        public O000oO000o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (JinbiTitleView.this.f14508oOOoooOOoo != null) {
                JinbiTitleView jinbiTitleView = JinbiTitleView.this;
                jinbiTitleView.m12661OOoOOOoO(jinbiTitleView.f14508oOOoooOOoo.f14309O00ooO00oo);
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.circleview.JinbiTitleView$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo extends AnimatorListenerAdapter {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ ImageView f14510oOOoooOOoo;

        public oOOoooOOoo(JinbiTitleView jinbiTitleView, ImageView imageView) {
            this.f14510oOOoooOOoo = imageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f14510oOOoooOOoo.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f14510oOOoooOOoo.setVisibility(0);
        }
    }

    /* renamed from: com.shortreel.drama.work.circleview.JinbiTitleView$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO extends AnimatorListenerAdapter {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ ImageView f14512oOOoooOOoo;

        public oOoOoOoO(ImageView imageView) {
            this.f14512oOOoooOOoo = imageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f14512oOOoooOOoo.setVisibility(8);
            if (JinbiTitleView.this.f14498O0oOOO0oOO != null) {
                JinbiTitleView.this.f14498O0oOOO0oOO.run();
                JinbiTitleView.this.f14498O0oOOO0oOO = null;
            }
            if (JinbiTitleView.this.f14506Oo00oOo00o != null && !JinbiTitleView.this.f14506Oo00oOo00o.isDisposed()) {
                JinbiTitleView.this.f14506Oo00oOo00o.dispose();
            }
            JinbiTitleView.this.m12667OOo0OOo0("onGetGold");
            JinbiTitleView.this.m12656O0oOOO0oOO();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f14512oOOoooOOoo.setVisibility(0);
        }
    }

    /* renamed from: com.shortreel.drama.work.circleview.JinbiTitleView$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C5494oOooOoOooO implements InterfaceC6472oOooooOooo {
        public C5494oOooOoOooO() {
        }

        @Override // p234o0ooo0oo.InterfaceC6472oOooooOooo
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void mo12670oOoOoOoO(View view, String str) {
            JinbiTitleView.this.m12661OOoOOOoO(view);
        }

        @Override // p234o0ooo0oo.InterfaceC6472oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo12671oOooOoOooO(boolean z) {
            if (JinbiTitleView.this.f14499O0oOoO0oOo != null) {
                JinbiTitleView.this.f14499O0oOoO0oOo.mo12671oOooOoOooO(z);
            }
        }

        @Override // p234o0ooo0oo.InterfaceC6472oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void mo12672oOooooOooo(boolean z) {
            if (JinbiTitleView.this.f14499O0oOoO0oOo != null) {
                JinbiTitleView.this.f14499O0oOoO0oOo.mo12672oOooooOooo(z);
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.circleview.JinbiTitleView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5495oOooooOooo implements Callback {
        public C5495oOooooOooo() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (response == null || response.body() == null) {
                return;
            }
            JinbiTitleView.this.f14492O0Oo0O0Oo0 = (HomeInfoModel) response.body();
            JinbiTitleView.this.m12660OOOoOOOo();
            if (JinbiTitleView.this.f14499O0oOoO0oOo != null) {
                JinbiTitleView.this.f14499O0oOoO0oOo.mo12795oOOoooOOoo(JinbiTitleView.this.f14492O0Oo0O0Oo0);
            }
        }
    }

    public JinbiTitleView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    private void m12655O0oO0O0oO0() {
        if (this.f14496O0o0oO0o0o.size() > 0) {
            Iterator it = this.f14496O0o0oO0o0o.iterator();
            while (it.hasNext()) {
                ((AnimatorSet) it.next()).cancel();
            }
            this.f14496O0o0oO0o0o.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void m12656O0oOOO0oOO() {
        ReelactGoldTitleViewBinding reelactGoldTitleViewBinding = this.f14508oOOoooOOoo;
        if (reelactGoldTitleViewBinding == null) {
            return;
        }
        reelactGoldTitleViewBinding.f14313O0OooO0Ooo.setVisibility(8);
        ObjectAnimator objectAnimator = this.f14502O0ooO0oo;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    private void m12657O0oOoO0oOo(int[] iArr, int[] iArr2, List list) {
        int i = iArr[0] - iArr2[0];
        int i2 = iArr[1] - iArr2[1];
        int i3 = 0;
        while (i3 < list.size()) {
            ImageView imageView = (ImageView) list.get(i3);
            AnimatorSet animatorSetM2184oOoOoOoO = O0OOoO0OOo.m2184oOoOoOoO(imageView, 300L, i, i2, 0, 0);
            animatorSetM2184oOoOoOoO.playTogether(O0OOoO0OOo.m2186oOooooOooo(imageView, 1.0f, 0.5f, 300L));
            animatorSetM2184oOoOoOoO.addListener(i3 == this.f14495O0o0OO0o0O - 1 ? new oOoOoOoO(imageView) : new oOOoooOOoo(this, imageView));
            this.f14496O0o0oO0o0o.add(animatorSetM2184oOoOoOoO);
            i3++;
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    private ImageView m12658O0oo0O0oo0() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setVisibility(4);
        if (this.f14503OOOoOOOo == 0) {
            int iM12277oOooOoOooO = PhoneUtils.m12277oOooOoOooO(50.0f);
            this.f14503OOOoOOOo = iM12277oOooOoOooO;
            this.f14504OOo0OOo0 = iM12277oOooOoOooO;
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(this.f14503OOOoOOOo, this.f14504OOo0OOo0);
        layoutParams.leftToLeft = this.f14508oOOoooOOoo.f14308O000oO000o.getId();
        layoutParams.rightToRight = this.f14508oOOoooOOoo.f14308O000oO000o.getId();
        layoutParams.topToTop = this.f14508oOOoooOOoo.f14308O000oO000o.getId();
        layoutParams.bottomToBottom = this.f14508oOOoooOOoo.f14308O000oO000o.getId();
        addView(imageView, layoutParams);
        imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), R$mipmap.reelact_img_gold_animate));
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public /* synthetic */ void m12659O0ooO0oo(Long l) {
        if (this.f14505OOoOOOoO < this.f14495O0o0OO0o0O) {
            m12663Oo0OoOo0Oo();
        } else {
            m17715oOooooOooo(this.f14506Oo00oOo00o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public void m12660OOOoOOOo() {
        HomeInfoModel homeInfoModel = this.f14492O0Oo0O0Oo0;
        if (homeInfoModel == null || this.f14508oOOoooOOoo == null) {
            return;
        }
        if (homeInfoModel.showWithdraw) {
            setVisibility(0);
            this.f14508oOOoooOOoo.f14318oOoOoOoO.setVisibility(0);
        } else {
            setVisibility(8);
            this.f14508oOOoooOOoo.f14318oOoOoOoO.setVisibility(8);
        }
        this.f14508oOOoooOOoo.f14314O0o00O0o00.setText(this.f14492O0Oo0O0Oo0.balance);
        if (TextUtils.isEmpty(this.f14492O0Oo0O0Oo0.wdTip)) {
            ObjectAnimator objectAnimator = this.f14488O000oO000o;
            if (objectAnimator != null) {
                objectAnimator.pause();
            }
            this.f14508oOOoooOOoo.f14320oOooooOooo.setVisibility(8);
        } else {
            this.f14508oOOoooOOoo.f14320oOooooOooo.setVisibility(0);
            this.f14508oOOoooOOoo.f14315O0o0OO0o0O.setText(Html.fromHtml(this.f14492O0Oo0O0Oo0.wdTip));
            this.f14508oOOoooOOoo.f14315O0o0OO0o0O.setTextSize(1, 12.0f);
        }
        if (!this.f14492O0Oo0O0Oo0.finger1 || MmKvManager.m12199oOoOoOoO("key_withdraw_finger", false)) {
            this.f14508oOOoooOOoo.f14317oOOoooOOoo.setVisibility(8);
        } else {
            this.f14508oOOoooOOoo.f14317oOOoooOOoo.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public void m12661OOoOOOoO(View view) {
        ReelactGoldTitleViewBinding reelactGoldTitleViewBinding = this.f14508oOOoooOOoo;
        if (reelactGoldTitleViewBinding == null) {
            return;
        }
        if (this.f14493O0OooO0Ooo == null) {
            int[] iArr = new int[2];
            this.f14493O0OooO0Ooo = iArr;
            reelactGoldTitleViewBinding.f14308O000oO000o.getLocationInWindow(iArr);
            int[] iArr2 = this.f14493O0OooO0Ooo;
            iArr2[0] = iArr2[0] + (this.f14508oOOoooOOoo.f14308O000oO000o.getWidth() / 2);
            int[] iArr3 = this.f14493O0OooO0Ooo;
            iArr3[1] = iArr3[1] + (this.f14508oOOoooOOoo.f14308O000oO000o.getHeight() / 2);
        }
        if (this.f14494O0o00O0o00 == null) {
            this.f14494O0o00O0o00 = new ArrayList();
            for (int i = 0; i < this.f14495O0o0OO0o0O; i++) {
                this.f14494O0o00O0o00.add(m12658O0oo0O0oo0());
            }
        }
        int[] iArr4 = new int[2];
        view.getLocationInWindow(iArr4);
        iArr4[0] = iArr4[0] + (view.getWidth() / 2);
        iArr4[1] = iArr4[1] + (view.getHeight() / 2);
        m12655O0oO0O0oO0();
        m12657O0oOoO0oOo(iArr4, this.f14493O0OooO0Ooo, this.f14494O0o00O0o00);
        m12662Oo0OOOo0OO();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    private void m12662Oo0OOOo0OO() {
        O0Oo0O0Oo0.m2187oOooOoOooO().m2188O000oO000o();
        this.f14497O0oO0O0oO0 = this.f14496O0o0oO0o0o.size() <= 0;
        this.f14505OOoOOOoO = 0;
        m17715oOooooOooo(this.f14506Oo00oOo00o);
        p070OOOOoOOOOo.oOoOoOoO ooooooooM13813O0OooO0Ooo = AbstractC5886O0oo0O0oo0.m13806O00ooO00oo(0L, 120L, TimeUnit.MILLISECONDS).m13811O0OOoO0OOo(oOooOoOooO.m1617oOOoooOOoo()).m13811O0OOoO0OOo(AbstractC1090oOooooOooo.m1531oOOoooOOoo()).m13813O0OooO0Ooo(new p079OOOoOOOo.oOOoooOOoo() { // from class: o0oo̾o0ooޅ̾.oOOooşoOOooವş
            @Override // p079OOOoOOOo.oOOoooOOoo
            public final void accept(Object obj) {
                this.f17718oOOoooOOoo.m12659O0ooO0oo((Long) obj);
            }
        });
        this.f14506Oo00oOo00o = ooooooooM13813O0OooO0Ooo;
        m17714oOooOoOooO(ooooooooM13813O0OooO0Ooo);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    private void m12663Oo0OoOo0Oo() {
        AnimatorSet animatorSet;
        if (this.f14505OOoOOOoO >= this.f14495O0o0OO0o0O) {
            return;
        }
        if (!this.f14496O0o0oO0o0o.isEmpty() && (animatorSet = (AnimatorSet) this.f14496O0o0oO0o0o.get(this.f14505OOoOOOoO)) != null) {
            animatorSet.start();
        }
        this.f14505OOoOOOoO++;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m12666O0oooO0ooo(InterfaceC6472oOooooOooo interfaceC6472oOooooOooo) {
        this.f14499O0oOoO0oOo = interfaceC6472oOooooOooo;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public void m12667OOo0OOo0(String str) {
        p198o0O0o0O0.oOooOoOooO.m16864oOOoooOOoo((Activity) getContext(), this.f14490O0O0oO0O0o, str, new C5495oOooooOooo());
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public void m12668Oo00oOo00o(String str) {
        ReelactGoldTitleViewBinding reelactGoldTitleViewBinding = this.f14508oOOoooOOoo;
        if (reelactGoldTitleViewBinding == null) {
            return;
        }
        reelactGoldTitleViewBinding.f14316O0o0oO0o0o.setText(str);
        this.f14508oOOoooOOoo.f14313O0OooO0Ooo.setVisibility(0);
        if (this.f14502O0ooO0oo == null) {
            this.f14502O0ooO0oo = O0OOoO0OOo.m2185oOooOoOooO(this.f14508oOOoooOOoo.f14310O0O0oO0O0o, 4000L);
        }
        this.f14502O0ooO0oo.start();
        this.f14508oOOoooOOoo.f14316O0o0oO0o0o.postDelayed(new O000oO000o(), 500L);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public void m12669Oo0o0Oo0o0() {
        ReelactGoldTitleViewBinding reelactGoldTitleViewBinding = this.f14508oOOoooOOoo;
        if (reelactGoldTitleViewBinding != null) {
            reelactGoldTitleViewBinding.f14311O0OOoO0OOo.m12699OoO0oOoO0o();
        }
    }

    @Override // p234o0ooo0oo.InterfaceC6471oOooOoOooO
    public C1086oOooooOooo getCompositeDisposable() {
        if (this.f14507Oo0OOOo0OO == null) {
            this.f14507Oo0OOOo0OO = new C1086oOooooOooo();
        }
        return this.f14507Oo0OOOo0OO;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        BaseLog.m12271oOooooOooo("onAttachedToWindow");
        EventBusRegisterUtil.f13858oOooOoOooO.m12229oOooOoOooO(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ReelactGoldTitleViewBinding reelactGoldTitleViewBinding = this.f14508oOOoooOOoo;
        if (reelactGoldTitleViewBinding != null && view == reelactGoldTitleViewBinding.f14312O0Oo0O0Oo0) {
            boolean z = reelactGoldTitleViewBinding.f14317oOOoooOOoo.getVisibility() == 0;
            StringBuilder sb = new StringBuilder();
            sb.append(z);
            String str = "";
            sb.append("");
            report("click", "money", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("hasClickFinger", sb.toString())}));
            HomeInfoModel homeInfoModel = this.f14492O0Oo0O0Oo0;
            if (homeInfoModel == null) {
                AbstractC6497oOooooOooo.m17938oOoOoOoO((Activity) getContext(), "withdraw", new Object[0]);
                return;
            }
            if (z) {
                str = homeInfoModel.fingerAction;
                MmKvManager.m12192O0o00O0o00("key_withdraw_finger", true);
                this.f14508oOOoooOOoo.f14317oOOoooOOoo.setVisibility(8);
            }
            if (TextUtils.isEmpty(str)) {
                str = this.f14492O0Oo0O0Oo0.wdAction;
            }
            if (!TextUtils.equals(str, "selectWithdrawWay") || TextUtils.isEmpty(this.f14492O0Oo0O0Oo0.balance2)) {
                AbstractC6497oOooooOooo.m17938oOoOoOoO((Activity) getContext(), str, new Object[0]);
            } else {
                O0O0oO0O0o.m19173oOOoooOOoo(getContext(), this.f14492O0Oo0O0Oo0.balance2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BaseLog.m12271oOooooOooo("onDetachedFromWindow");
        this.f14508oOOoooOOoo = null;
        EventBusRegisterUtil.f13858oOooOoOooO.m12230oOooooOooo(this);
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onRewardEvent(RewardDialogEvent rewardDialogEvent) {
        if (this.f14500O0oo0O0oo0) {
            int i = rewardDialogEvent.dialogShow;
            if (i == 1) {
                this.f14501O0oooO0ooo = true;
                setAnimateState(false);
            } else if (i == 2) {
                this.f14501O0oooO0ooo = false;
                setAnimateState(true);
            }
            if (rewardDialogEvent.dialogShow != 1) {
                if (TextUtils.isEmpty(rewardDialogEvent.reward)) {
                    m12667OOo0OOo0("onGetGold");
                } else {
                    m12668Oo00oOo00o(rewardDialogEvent.reward);
                }
            }
        }
    }

    public void setAnimateState(boolean z) {
        ReelactGoldTitleViewBinding reelactGoldTitleViewBinding;
        if (z) {
            ObjectAnimator objectAnimator = this.f14488O000oO000o;
            if (objectAnimator != null) {
                if (this.f14489O00ooO00oo) {
                    objectAnimator.resume();
                } else {
                    objectAnimator.start();
                    this.f14489O00ooO00oo = true;
                }
            }
            m12667OOo0OOo0("onVisible");
        } else {
            ObjectAnimator objectAnimator2 = this.f14488O000oO000o;
            if (objectAnimator2 != null) {
                objectAnimator2.pause();
            }
        }
        if (!this.f14491O0OOoO0OOo || (reelactGoldTitleViewBinding = this.f14508oOOoooOOoo) == null || this.f14501O0oooO0ooo) {
            return;
        }
        reelactGoldTitleViewBinding.f14311O0OOoO0OOo.m12696Oo0OoOo0Oo(z ? 1 : 0, this.f14490O0O0oO0O0o);
    }

    public void setVisible(boolean z) {
        this.f14500O0oo0O0oo0 = z;
        setAnimateState(z);
    }

    public JinbiTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public JinbiTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14495O0o0OO0o0O = 9;
        this.f14496O0o0oO0o0o = new ArrayList();
        this.f14497O0oO0O0oO0 = false;
        this.f14505OOoOOOoO = 0;
        this.f14508oOOoooOOoo = ReelactGoldTitleViewBinding.m12499oOooooOooo(LayoutInflater.from(getContext()), this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.GoldTitleView);
        this.f14491O0OOoO0OOo = typedArrayObtainStyledAttributes.getBoolean(R$styleable.GoldTitleView_isShowTimer, false);
        this.f14490O0O0oO0O0o = typedArrayObtainStyledAttributes.getString(R$styleable.GoldTitleView_scene);
        typedArrayObtainStyledAttributes.recycle();
        viewClick(this.f14508oOOoooOOoo.f14312O0Oo0O0Oo0);
        if (isInEditMode()) {
            this.f14508oOOoooOOoo.f14311O0OOoO0OOo.setVisibility(0);
            return;
        }
        ObjectAnimator objectAnimatorM2183oOOoooOOoo = O0OOoO0OOo.m2183oOOoooOOoo(this.f14508oOOoooOOoo.f14320oOooooOooo, 1500L, 0.0f, PhoneUtils.m12277oOooOoOooO(1.0f), 0.0f, -r5, 0.0f);
        this.f14488O000oO000o = objectAnimatorM2183oOOoooOOoo;
        objectAnimatorM2183oOOoooOOoo.setInterpolator(new LinearInterpolator());
        this.f14488O000oO000o.setRepeatCount(-1);
        this.f14508oOOoooOOoo.f14311O0OOoO0OOo.setJishiqiListener(new C5494oOooOoOooO());
    }
}
