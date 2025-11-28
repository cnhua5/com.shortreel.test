package com.bytedance.sdk.openadsdk.core.rlu.kg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff;
import com.bytedance.sdk.component.utils.je;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.ij;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.jq.bx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rlu.kg.gff;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.hm.rb.kg.ckl;
import com.bytedance.sdk.openadsdk.hm.sg;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes4.dex */
public class bh extends com.bytedance.sdk.openadsdk.core.bh.gff implements gff.fxn, mve.fxn, gff.fxn {
    private static final Integer iwp = 0;
    private static final Integer jz = 1;
    private final boolean ax;
    public sg bh;
    private String bx;
    private final Handler ci;
    protected boolean ckl;
    protected boolean dgx;
    private boolean dx;
    private final Runnable ei;
    protected final jz fxn;
    protected FrameLayout gff;
    private long ggo;
    protected ImageView hie;
    protected boolean hm;
    private boolean ij;
    private long ils;
    private ViewGroup je;
    protected ImageView jq;
    private boolean ke;
    private final AtomicBoolean kee;
    protected gff kg;
    private boolean mve;
    protected String mvp;
    private final ViewTreeObserver.OnScrollChangedListener ps;
    private gff.InterfaceC0124gff qhf;
    public boolean rb;
    protected int rlu;
    private final Context rmu;
    private boolean rz;

    /* renamed from: sg */
    protected RelativeLayout f20161sg;
    private View swx;
    protected ImageView tw;
    private boolean ud;
    private boolean uhw;
    private String ums;
    private ViewTreeObserver.OnGlobalLayoutListener wc;
    public kg xdg;
    private final String yws;
    private final AtomicBoolean zk;
    private boolean zn;
    boolean zu;

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.bh$1 */
    public class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            bh.this.je();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            bh.this.je();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.bh$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            bh.this.gff();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.bh$3 */
    public class AnonymousClass3 implements ViewTreeObserver.OnGlobalLayoutListener {
        public AnonymousClass3() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            bh bhVar;
            gff gffVar;
            if (bh.this.je == null || bh.this.je.getViewTreeObserver() == null || (gffVar = (bhVar = bh.this).kg) == null) {
                return;
            }
            gffVar.fxn(bhVar.je.getWidth(), bh.this.je.getHeight());
            bh.this.je.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            bh.this.wc = null;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.bh$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bh bhVar = bh.this;
            bhVar.fxn(bhVar.rz, bh.iwp.intValue());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.bh$5 */
    public class AnonymousClass5 implements View.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            bh.this.ckl();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.bh$6 */
    public class AnonymousClass6 implements ViewTreeObserver.OnScrollChangedListener {
        public AnonymousClass6() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            bh.this.je();
        }
    }

    public interface fxn {
        void fxn(View view, int i);
    }

    public interface kg {
        void fxn(boolean z, long j, long j2, long j3, boolean z2);
    }

    public bh(@NonNull Context context, @NonNull jz jzVar, boolean z, sg sgVar) {
        this(context, jzVar, z, "embeded_ad", false, false, sgVar);
    }

    private boolean ax() {
        return 2 == rmu.hm().kg(this.fxn.xs());
    }

    private void bx() {
        this.rz = mvp();
        yws.fxn(this.ei);
    }

    private boolean ci() {
        return 5 == rmu.hm().kg(this.fxn.xs());
    }

    private void dx() {
        gff gffVar = this.kg;
        if (gffVar == null) {
            return;
        }
        gffVar.hm(this.ud);
        this.kg.fxn((gff.fxn) this);
        this.kg.fxn((gff.fxn) this);
    }

    private void ggo() {
        if (this.kg == null || rz()) {
            return;
        }
        if ((!uhw() || com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_is_update_flag", false)) && uhw()) {
            long jJq = this.kg.jq();
            long jSg = this.kg.sg() + jJq;
            boolean zFxn = com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_native_video_complete", false);
            long jFxn = com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_current_play_position", 0L);
            long jFxn2 = com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_total_play_duration", jSg);
            long jFxn3 = com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_duration", jJq);
            com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_is_update_flag", Boolean.FALSE);
            this.kg.kg(zFxn);
            this.kg.kg(jFxn);
            this.kg.gff(jFxn2);
            this.kg.hm(jFxn3);
        }
    }

    private void hm() {
        fxn(0L, 0);
        this.qhf = null;
    }

    private void ils() {
        wc.rb(this.jq);
        wc.rb(this.f20161sg);
    }

    private void iwp() {
        this.xdg = null;
        if (this.kg != null && !rz()) {
            this.kg.yws();
        }
        dgx();
        fxn(false);
        jz();
    }

    public void je() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Handler handler = this.ci;
        if (handler == null || jElapsedRealtime - this.ils <= 500) {
            return;
        }
        this.ils = jElapsedRealtime;
        handler.sendEmptyMessageDelayed(1, 500L);
    }

    private void jz() {
        if (!this.zk.get()) {
            this.zk.set(true);
            gff gffVar = this.kg;
            if (gffVar != null) {
                gffVar.fxn(true, 3);
            }
        }
        this.kee.set(false);
    }

    private boolean ke() {
        if (rz() || !uhw()) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_is_from_detail_page", false) || com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
    }

    private void mve() {
        if (rz() || !uhw()) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_native_video_data", "key_video_is_from_detail_page", bool);
    }

    private void rb() {
        addView(fxn(this.rmu));
        ud();
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.bh.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                bh.this.je();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                bh.this.je();
            }
        });
    }

    private boolean rz() {
        return this.dx;
    }

    private void ud() {
        this.kg = new gff(this.rmu, this.gff, this.fxn, this.mvp, !rz(), this.ke, this.mve, this.bh);
        dx();
        if (this.wc == null) {
            this.wc = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.bh.3
                public AnonymousClass3() {
                }

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    bh bhVar;
                    gff gffVar;
                    if (bh.this.je == null || bh.this.je.getViewTreeObserver() == null || (gffVar = (bhVar = bh.this).kg) == null) {
                        return;
                    }
                    gffVar.fxn(bhVar.je.getWidth(), bh.this.je.getHeight());
                    bh.this.je.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    bh.this.wc = null;
                }
            };
            this.je.getViewTreeObserver().addOnGlobalLayoutListener(this.wc);
        }
    }

    private boolean uhw() {
        jz jzVar = this.fxn;
        if (jzVar == null) {
            return false;
        }
        return jzVar.htt();
    }

    private void ums() {
        gff gffVar = this.kg;
        if (gffVar == null) {
            ud();
        } else if (gffVar != null && !rz()) {
            this.kg.xdg();
        }
        if (this.kg == null || !this.zk.get()) {
            return;
        }
        this.zk.set(false);
        kg();
        if (!tw()) {
            if (this.kg.rlu()) {
                this.kg.rlu();
                kg(true);
                return;
            } else {
                sg();
                wc.fxn((View) this.f20161sg, 0);
                return;
            }
        }
        wc.fxn((View) this.f20161sg, 8);
        ImageView imageView = this.jq;
        if (imageView != null) {
            wc.fxn((View) imageView, 8);
        }
        jz jzVar = this.fxn;
        if (jzVar == null || jzVar.zc() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = jz.fxn(CacheDirFactory.getICacheDir(this.fxn.yhx()).gff(), this.fxn);
        kgVarFxn.kg(this.fxn.gq());
        kgVarFxn.kg(this.je.getWidth());
        kgVarFxn.gff(this.je.getHeight());
        kgVarFxn.gff(this.fxn.yup());
        kgVarFxn.fxn(0L);
        kgVarFxn.fxn(jq());
        fxn(kgVarFxn);
        this.kg.fxn(kgVarFxn);
        this.kg.kg(false);
    }

    private void zn() {
        this.ci.removeMessages(1);
        zu.gff().removeCallbacks(this.ei);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.gff.fxn
    public void bh() {
        gff.InterfaceC0124gff interfaceC0124gff = this.qhf;
        if (interfaceC0124gff != null) {
            interfaceC0124gff.e_();
        }
    }

    public void ckl() {
        if (je.gff(rmu.fxn()) != 0 && mvp()) {
            if (this.kg.dgx() != null) {
                if (this.kg.dgx().sg()) {
                    fxn(true, jz.intValue());
                    kg();
                    Handler handler = this.ci;
                    if (handler != null) {
                        handler.sendEmptyMessageDelayed(1, 500L);
                        return;
                    }
                    return;
                }
                if (this.kg.dgx().kg() && !this.ckl) {
                    hie();
                    if (this.kg != null) {
                        this.kg.qhf();
                        return;
                    }
                    return;
                }
            }
            if (tw() || this.kee.get()) {
                return;
            }
            this.kee.set(true);
            ils();
            jz jzVar = this.fxn;
            if (jzVar != null && jzVar.zc() != null) {
                ils();
                this.fxn.zc();
                com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = jz.fxn(CacheDirFactory.getICacheDir(this.fxn.yhx()).gff(), this.fxn);
                kgVarFxn.kg(this.fxn.gq());
                kgVarFxn.kg(this.je.getWidth());
                kgVarFxn.gff(this.je.getHeight());
                kgVarFxn.gff(this.fxn.yup());
                kgVarFxn.fxn(this.ggo);
                kgVarFxn.fxn(jq());
                kgVarFxn.fxn(CacheDirFactory.getICacheDir(this.fxn.yhx()).gff());
                fxn(kgVarFxn);
                this.kg.fxn(kgVarFxn);
            }
            Handler handler2 = this.ci;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(1, 500L);
            }
            fxn(false);
        }
    }

    public void dgx() {
        rb rbVarMvp;
        gff gffVar = this.kg;
        if (gffVar == null || (rbVarMvp = gffVar.mvp()) == null) {
            return;
        }
        rbVarMvp.fxn();
        View viewGff = rbVarMvp.gff();
        if (viewGff != null) {
            viewGff.setVisibility(8);
            if (viewGff.getParent() != null) {
                ((ViewGroup) viewGff.getParent()).removeView(viewGff);
            }
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
    public void fxn() {
    }

    public double getCurrentPlayTime() {
        return this.kg != null ? (r0.bh() * 1.0d) / 1000.0d : AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    public gff getNativeVideoController() {
        return this.kg;
    }

    public void hie() {
        gff gffVar = this.kg;
        if (gffVar != null) {
            rb rbVarMvp = gffVar.mvp();
            if (rbVarMvp != null) {
                rbVarMvp.fxn();
            }
            ils();
        }
    }

    public boolean jq() {
        return this.hm;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
    public void kg(long j, int i) {
    }

    public boolean mvp() {
        return ij.fxn(this, 50, bx.kg(this.mvp) ? 1 : 5, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ums();
        if (this.ckl) {
            getViewTreeObserver().addOnScrollChangedListener(this.ps);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        iwp();
        if (this.ckl) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnScrollChangedListener(this.ps);
            }
            ViewGroup viewGroup = this.je;
            if (viewGroup == null || this.wc == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver2 = viewGroup.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnGlobalLayoutListener(this.wc);
                this.wc = null;
            }
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        ums();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        kg kgVar;
        gff gffVar;
        if (!this.dx && (kgVar = this.xdg) != null && (gffVar = this.kg) != null) {
            kgVar.fxn(gffVar.rlu(), this.kg.jq(), this.kg.ils(), this.kg.bh(), this.ud);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        iwp();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        gff gffVar;
        gff gffVar2;
        gff gffVar3;
        gff gffVar4;
        if ("open_ad".equals(this.mvp)) {
            zn();
            return;
        }
        this.uhw = z;
        super.onWindowFocusChanged(z);
        com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(this.fxn, z);
        ggo();
        if (this.ckl) {
            if (ke() && (gffVar4 = this.kg) != null && gffVar4.rlu()) {
                mve();
                wc.fxn((View) this.f20161sg, 8);
                kg(true);
                hm();
                return;
            }
            kg();
            if (!rz() && tw() && (gffVar2 = this.kg) != null && !gffVar2.jz()) {
                if (this.ci != null) {
                    if (z && (gffVar3 = this.kg) != null && !gffVar3.rlu()) {
                        this.ci.obtainMessage(1).sendToTarget();
                        return;
                    } else {
                        zn();
                        fxn(false, iwp.intValue());
                        return;
                    }
                }
                return;
            }
            if (tw()) {
                return;
            }
            if (!z && (gffVar = this.kg) != null && gffVar.dgx() != null && this.kg.dgx().bh()) {
                zn();
                fxn(false, iwp.intValue());
            } else if (z) {
                this.ci.obtainMessage(1).sendToTarget();
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        gff gffVar;
        jz jzVar;
        gff gffVar2;
        gff gffVar3;
        super.onWindowVisibilityChanged(i);
        ggo();
        if (ke() && (gffVar3 = this.kg) != null && gffVar3.rlu()) {
            mve();
            wc.fxn((View) this.f20161sg, 8);
            kg(true);
            hm();
            return;
        }
        kg();
        if (rz() || !tw() || (gffVar = this.kg) == null || gffVar.jz() || (jzVar = this.fxn) == null) {
            return;
        }
        if (this.zn && jzVar.zc() != null) {
            this.fxn.zc();
            com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = jz.fxn(CacheDirFactory.getICacheDir(this.fxn.yhx()).gff(), this.fxn);
            kgVarFxn.kg(this.fxn.gq());
            kgVarFxn.kg(this.je.getWidth());
            kgVarFxn.gff(this.je.getHeight());
            kgVarFxn.gff(this.fxn.yup());
            kgVarFxn.fxn(this.ggo);
            kgVarFxn.fxn(jq());
            fxn(kgVarFxn);
            this.kg.fxn(kgVarFxn);
            this.zn = false;
            wc.fxn((View) this.f20161sg, 8);
        }
        if (i != 0 || !this.ckl || this.ci == null || (gffVar2 = this.kg) == null || gffVar2.rlu()) {
            return;
        }
        this.ci.obtainMessage(1).sendToTarget();
    }

    public boolean rlu() {
        boolean z = false;
        if (je.gff(rmu.fxn()) == 0) {
            return false;
        }
        if (this.kg.dgx() != null && this.kg.dgx().bh()) {
            fxn(false, iwp.intValue());
            Handler handler = this.ci;
            z = true;
            if (handler != null) {
                handler.removeMessages(1);
            }
        }
        return z;
    }

    public void setAdCreativeClickListener(fxn fxnVar) {
        gff gffVar = this.kg;
        if (gffVar != null) {
            gffVar.fxn(fxnVar);
        }
    }

    public void setControllerStatusCallBack(kg kgVar) {
        this.xdg = kgVar;
    }

    public void setIsAutoPlay(boolean z) {
        if (this.ij) {
            return;
        }
        int iKg = rmu.hm().kg(this.fxn.xs());
        if (z && iKg != 4 && (!je.rb(this.rmu) ? !(!je.bh(this.rmu) ? je.hm(this.rmu) : ax() || ci()) : !ax())) {
            z = false;
        }
        this.ud = z;
        gff gffVar = this.kg;
        if (gffVar != null) {
            gffVar.hm(z);
        }
        if (this.ud) {
            wc.fxn((View) this.f20161sg, 8);
        } else {
            sg();
            RelativeLayout relativeLayout = this.f20161sg;
            if (relativeLayout != null) {
                wc.fxn((View) relativeLayout, 0);
                jz jzVar = this.fxn;
                if (jzVar != null && jzVar.zc() != null) {
                    com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.fxn.zc().hie(), this.fxn.zc().gff(), this.fxn.zc().kg(), this.tw, this.fxn);
                }
            }
        }
        this.ij = true;
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z) {
        this.dgx = z;
    }

    public void setNeedSelfManagerVideo(boolean z) {
        this.ckl = z;
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd pAGNativeAd) {
        gff gffVar = this.kg;
        if (gffVar != null) {
            gffVar.fxn(pAGNativeAd);
        }
    }

    public void setVideoAdInteractionListener(gff.InterfaceC0124gff interfaceC0124gff) {
        this.qhf = interfaceC0124gff;
    }

    public void setVideoAdLoadListener(gff.hm hmVar) {
        gff gffVar = this.kg;
        if (gffVar != null) {
            gffVar.fxn(hmVar);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.ums = str;
    }

    public void setVideoPlayCallback(com.bytedance.sdk.openadsdk.core.rlu.kg.kg kgVar) {
        gff gffVar = this.kg;
        if (gffVar != null) {
            gffVar.fxn(kgVar);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 4 || i == 8) {
            jz();
        }
    }

    public void sg() {
        View view;
        if (this.rmu == null || (view = this.swx) == null || view.getParent() == null || this.fxn == null || this.f20161sg != null) {
            return;
        }
        ViewParent parent = this.swx.getParent();
        RelativeLayout relativeLayoutKg = kg(this.rmu);
        if (parent != null && (parent instanceof ViewGroup)) {
            fxn(relativeLayoutKg, (ViewGroup) parent, this.swx);
        }
        this.f20161sg = relativeLayoutKg;
        if (this.dgx) {
            wc.fxn((View) this.hie, 0);
        }
        if (this.fxn.zc() != null && this.fxn.zc().hie() != null) {
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.fxn.zc().hie(), this.fxn.zc().gff(), this.fxn.zc().kg(), this.tw, this.fxn);
        }
        ImageView imageView = this.hie;
        if (imageView != null) {
            imageView.setClickable(true);
            this.hie.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.bh.2
                public AnonymousClass2() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    bh.this.gff();
                }
            });
        }
    }

    public boolean tw() {
        return this.ud;
    }

    public void xdg() {
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
        jz jzVar = this.fxn;
        if (jzVar == null || (hmVarTz = jzVar.tz()) == null || (hmVarFxn = hmVarTz.fxn()) == null) {
            return;
        }
        hmVarFxn.rb(this.ggo);
    }

    public void zu() {
        if (getNativeVideoController() == null || getNativeVideoController() == null) {
            return;
        }
        gff nativeVideoController = getNativeVideoController();
        nativeVideoController.fxn(nativeVideoController.mvp(), this);
    }

    public bh(@NonNull Context context, @NonNull jz jzVar, String str, boolean z, boolean z2, sg sgVar) {
        this(context, jzVar, false, str, z, z2, sgVar);
    }

    public void gff() {
        if (rlu()) {
            return;
        }
        ckl();
    }

    public bh(@NonNull Context context, @NonNull jz jzVar, sg sgVar) {
        this(context, jzVar, false, sgVar);
    }

    public void kg() {
        jz jzVar = this.fxn;
        if (jzVar == null) {
            return;
        }
        int iXs = jzVar.xs();
        int iKg = rmu.hm().kg(iXs);
        int iGff = je.gff(rmu.fxn());
        if (iKg == 1) {
            this.ud = qhf.hm(iGff);
        } else if (iKg == 2) {
            this.ud = qhf.rb(iGff) || qhf.hm(iGff) || qhf.bh(iGff);
        } else if (iKg == 3) {
            this.ud = false;
        } else if (iKg == 4) {
            this.zu = true;
        } else if (iKg == 5) {
            this.ud = qhf.hm(iGff) || qhf.bh(iGff);
        }
        if (!this.dx) {
            if (!this.rb || !bx.kg(this.mvp)) {
                this.hm = rmu.hm().kg(String.valueOf(iXs));
            }
        } else {
            this.hm = false;
        }
        if ("open_ad".equals(this.mvp)) {
            this.ud = true;
            this.hm = true;
        }
        if (bx.kg(this.mvp)) {
            this.hm = true;
        }
        gff gffVar = this.kg;
        if (gffVar != null) {
            gffVar.hm(this.ud);
        }
        this.rb = true;
    }

    public bh(@NonNull Context context, @NonNull jz jzVar, boolean z, String str, boolean z2, boolean z3, sg sgVar) {
        super(context);
        this.ud = true;
        this.hm = true;
        this.dx = false;
        this.rb = false;
        this.uhw = true;
        this.ke = false;
        this.mve = true;
        this.dgx = true;
        this.mvp = "embeded_ad";
        this.rlu = 50;
        this.zn = true;
        this.ax = false;
        this.ci = new mve(zu.kg().getLooper(), this);
        this.ij = false;
        this.yws = Build.MODEL;
        this.zu = false;
        this.ckl = true;
        this.zk = new AtomicBoolean(false);
        this.ei = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.bh.4
            public AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                bh bhVar = bh.this;
                bhVar.fxn(bhVar.rz, bh.iwp.intValue());
            }
        };
        this.kee = new AtomicBoolean(false);
        this.ps = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.bh.6
            public AnonymousClass6() {
            }

            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                bh.this.je();
            }
        };
        try {
            if (jzVar.cjr()) {
                this.bx = CacheDirFactory.getICacheDir(0).kg();
            }
        } catch (Throwable unused) {
        }
        if (sgVar != null) {
            this.bh = sgVar;
        }
        this.mvp = str;
        this.rmu = context;
        this.fxn = jzVar;
        this.dx = z;
        setContentDescription("NativeVideoTsView");
        this.ke = z2;
        this.mve = z3;
        kg();
        rb();
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
    public void fxn(long j, int i) {
        gff.InterfaceC0124gff interfaceC0124gff = this.qhf;
        if (interfaceC0124gff != null) {
            interfaceC0124gff.h_();
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
    public void fxn(long j, long j2) {
        gff.InterfaceC0124gff interfaceC0124gff = this.qhf;
        if (interfaceC0124gff != null) {
            interfaceC0124gff.fxn(j, j2);
        }
    }

    private View fxn(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        new FrameLayout.LayoutParams(-1, -1).gravity = 17;
        frameLayout.setVisibility(8);
        this.je = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams);
        frameLayout.addView(frameLayout2);
        this.gff = frameLayout2;
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.swx = view;
        return frameLayout;
    }

    private RelativeLayout kg(Context context) {
        com.bytedance.sdk.openadsdk.core.bh.sg sgVar = new com.bytedance.sdk.openadsdk.core.bh.sg(context);
        sgVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        sgVar.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        hmVar.setLayoutParams(layoutParams);
        hmVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.tw = hmVar;
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar2 = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        hmVar2.setLayoutParams(layoutParams2);
        hmVar2.setVisibility(8);
        hmVar2.setBackground(com.bytedance.sdk.component.utils.jz.gff(context, "tt_new_play_video"));
        this.hie = hmVar2;
        sgVar.addView(hmVar);
        sgVar.addView(hmVar2);
        return sgVar;
    }

    private void fxn(View view, ViewGroup viewGroup, View view2) {
        int iIndexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }

    public boolean fxn(long j, boolean z, boolean z2) {
        boolean zFxn = false;
        this.je.setVisibility(0);
        this.ggo = j;
        if (!rz()) {
            return true;
        }
        this.kg.fxn(false);
        jz jzVar = this.fxn;
        if (jzVar != null && jzVar.zc() != null) {
            com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = jz.fxn(CacheDirFactory.getICacheDir(this.fxn.yhx()).gff(), this.fxn);
            kgVarFxn.kg(this.fxn.gq());
            kgVarFxn.kg(this.je.getWidth());
            kgVarFxn.gff(this.je.getHeight());
            kgVarFxn.gff(this.fxn.yup());
            kgVarFxn.fxn(j);
            kgVarFxn.fxn(jq());
            fxn(kgVarFxn);
            if (z2) {
                this.kg.kg(kgVarFxn);
                return true;
            }
            zFxn = this.kg.fxn(kgVarFxn);
        }
        if (((j > 0 && !z && !z2) || (j > 0 && z)) && this.kg != null) {
            ckl.fxn fxnVar = new ckl.fxn();
            fxnVar.kg(this.kg.bh());
            fxnVar.hm(this.kg.jq());
            fxnVar.gff(this.kg.sg());
            com.bytedance.sdk.openadsdk.hm.rb.fxn.fxn.kg(this.kg.mvp(), fxnVar);
        }
        return zFxn;
    }

    public void kg(boolean z) {
        gff gffVar = this.kg;
        if (gffVar != null) {
            gffVar.kg(z);
            rb rbVarMvp = this.kg.mvp();
            if (rbVarMvp != null) {
                rbVarMvp.kg();
                View viewGff = rbVarMvp.gff();
                if (viewGff != null) {
                    if (viewGff.getParent() != null) {
                        ((ViewGroup) viewGff.getParent()).removeView(viewGff);
                    }
                    viewGff.setVisibility(0);
                    addView(viewGff);
                    rbVarMvp.fxn((rb) this.fxn, new WeakReference<>(this.rmu), false);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) {
        if (message.what == 1) {
            bx();
        }
    }

    public void fxn(boolean z, int i) {
        if (this.fxn == null || this.kg == null) {
            return;
        }
        boolean zKe = ke();
        mve();
        if (zKe && this.kg.rlu()) {
            this.kg.rlu();
            kg(true);
            hm();
            return;
        }
        if (z && this.uhw && !this.kg.rlu() && !this.kg.jz()) {
            if (this.kg.dgx() != null && this.kg.dgx().sg()) {
                if (this.ud || i == 1) {
                    gff gffVar = this.kg;
                    if (gffVar != null) {
                        fxn(gffVar.bx(), "changeVideoStatus");
                    }
                    if ("ALP-AL00".equals(this.yws)) {
                        this.kg.gff();
                    } else {
                        if (!jq.kg().ckl()) {
                            zKe = true;
                        }
                        this.kg.sg(zKe);
                    }
                    fxn(false);
                    gff.InterfaceC0124gff interfaceC0124gff = this.qhf;
                    if (interfaceC0124gff != null) {
                        interfaceC0124gff.g_();
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.ud && this.kg.dgx() == null) {
                if (!this.zk.get()) {
                    this.zk.set(true);
                }
                this.kee.set(false);
                ums();
                return;
            }
            return;
        }
        if (this.kg.dgx() == null || !this.kg.dgx().bh()) {
            return;
        }
        this.kg.kg();
        fxn(true);
        gff.InterfaceC0124gff interfaceC0124gff2 = this.qhf;
        if (interfaceC0124gff2 != null) {
            interfaceC0124gff2.f_();
        }
    }

    public void fxn(boolean z, String str) {
        if (bx.kg(this.mvp)) {
            z = true;
        }
        this.hm = z;
        gff gffVar = this.kg;
        if (gffVar != null) {
            gffVar.fxn(z, str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.kg.gff.fxn
    public void fxn(int i) {
        kg();
    }

    public void fxn(boolean z) {
        if (this.jq == null) {
            this.jq = new ImageView(getContext());
            if (jq.kg().xdg() != null) {
                this.jq.setImageBitmap(jq.kg().xdg());
            } else {
                this.jq.setImageResource(com.bytedance.sdk.component.utils.jz.hm(rmu.fxn(), "tt_new_play_video"));
            }
            this.jq.setScaleType(ImageView.ScaleType.FIT_XY);
            int iKg = wc.kg(getContext(), this.rlu);
            int iKg2 = wc.kg(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iKg, iKg);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = iKg2;
            layoutParams.bottomMargin = iKg2;
            this.je.addView(this.jq, layoutParams);
            this.jq.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.bh.5
                public AnonymousClass5() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    bh.this.ckl();
                }
            });
        }
        if (z) {
            this.jq.setVisibility(0);
        } else {
            this.jq.setVisibility(8);
        }
    }

    public com.bytedance.sdk.openadsdk.core.mvp.bh fxn(List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (this.kg != null) {
            return this.kg.fxn(this, list);
        }
        return null;
    }

    private void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar) {
        try {
            if (this.fxn.cjr()) {
                gffVar.fxn(this.bx);
            }
        } catch (Throwable unused) {
        }
    }
}
