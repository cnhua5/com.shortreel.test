package com.bytedance.adsdk.kg;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.kg.sg;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class bh extends ImageView {
    private static final String fxn = "bh";
    private static final dgx<Throwable> kg = new dgx<Throwable>() { // from class: com.bytedance.adsdk.kg.bh.1
        @Override // com.bytedance.adsdk.kg.dgx
        public void fxn(Throwable th) {
            com.bytedance.adsdk.kg.bh.bh.fxn(th);
        }
    };
    private fxn ax;
    private int bh;
    private int bx;
    private rlu<sg> ckl;
    private boolean dgx;
    private long dx;
    private final dgx<sg> gff;
    private kg ggo;
    private boolean hie;
    private final dgx<Throwable> hm;
    private int iwp;
    private int je;
    private int jq;
    private int jz;
    private String ke;
    private JSONArray mve;
    private boolean mvp;
    private dgx<Throwable> rb;
    private final Set<hm> rlu;
    private final Handler rmu;

    /* renamed from: sg, reason: collision with root package name */
    private final jq f19864sg;
    private String tw;
    private Handler ud;
    private int uhw;
    private com.bytedance.adsdk.kg.gff.gff.gff ums;
    private sg xdg;
    private final Runnable zn;
    private final Set<Object> zu;

    /* renamed from: com.bytedance.adsdk.kg.bh$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] fxn;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            fxn = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                fxn[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                fxn[ImageView.ScaleType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                fxn[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface fxn {
    }

    public static class gff extends View.BaseSavedState {
        public static final Parcelable.Creator<gff> CREATOR = new Parcelable.Creator<gff>() { // from class: com.bytedance.adsdk.kg.bh.gff.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public gff createFromParcel(Parcel parcel) {
                return new gff(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
            public gff[] newArray(int i) {
                return new gff[i];
            }
        };
        int bh;
        String fxn;
        float gff;
        boolean hm;
        int kg;
        String rb;

        /* renamed from: sg, reason: collision with root package name */
        int f19866sg;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.fxn);
            parcel.writeFloat(this.gff);
            parcel.writeInt(this.hm ? 1 : 0);
            parcel.writeString(this.rb);
            parcel.writeInt(this.bh);
            parcel.writeInt(this.f19866sg);
        }

        public gff(Parcelable parcelable) {
            super(parcelable);
        }

        private gff(Parcel parcel) {
            super(parcel);
            this.fxn = parcel.readString();
            this.gff = parcel.readFloat();
            this.hm = parcel.readInt() == 1;
            this.rb = parcel.readString();
            this.bh = parcel.readInt();
            this.f19866sg = parcel.readInt();
        }
    }

    public enum hm {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public interface kg {
    }

    public bh(Context context) {
        super(context);
        this.gff = new dgx<sg>() { // from class: com.bytedance.adsdk.kg.bh.6
            @Override // com.bytedance.adsdk.kg.dgx
            public void fxn(sg sgVar) {
                bh.this.setComposition(sgVar);
            }
        };
        this.hm = new dgx<Throwable>() { // from class: com.bytedance.adsdk.kg.bh.7
            @Override // com.bytedance.adsdk.kg.dgx
            public void fxn(Throwable th) {
                if (bh.this.bh != 0) {
                    bh bhVar = bh.this;
                    bhVar.setImageResource(bhVar.bh);
                }
                (bh.this.rb == null ? bh.kg : bh.this.rb).fxn(th);
            }
        };
        this.bh = 0;
        this.f19864sg = new jq();
        this.hie = false;
        this.dgx = false;
        this.mvp = true;
        this.rlu = new HashSet();
        this.zu = new HashSet();
        this.rmu = new Handler(Looper.getMainLooper());
        this.je = 0;
        this.dx = 0L;
        this.zn = new Runnable() { // from class: com.bytedance.adsdk.kg.bh.4
            @Override // java.lang.Runnable
            public void run() {
                Log.i("TMe", "--==--- timer callback, timer: " + bh.this.iwp + ", " + bh.this.jz);
                if (bh.this.iwp > bh.this.jz) {
                    bh.je(bh.this);
                    com.bytedance.adsdk.kg.gff.gff.gff gffVar = bh.this.ums;
                    StringBuilder sb = new StringBuilder();
                    sb.append(bh.this.iwp);
                    gffVar.fxn(sb.toString());
                    bh.this.invalidate();
                    bh.this.ckl();
                    return;
                }
                if (bh.this.bx < 0 || bh.this.uhw < 0) {
                    Log.i("TMe", "--==--- timer end, frame invalid: " + bh.this.bx + "," + bh.this.uhw);
                } else {
                    Log.i("TMe", "--==--- timer end, play anim, startframe: " + bh.this.bx);
                    bh.this.fxn();
                    bh bhVar = bh.this;
                    bhVar.setFrame(bhVar.bx);
                    bh.this.fxn(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.kg.bh.4.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (bh.this.getFrame() < bh.this.uhw - 1 || bh.this.getFrame() >= bh.this.uhw + 2) {
                                return;
                            }
                            Log.i("TMe", "--==--- timer end, play anim, endframe: " + bh.this.uhw);
                            bh.this.kg(this);
                            bh.this.bh();
                        }
                    });
                }
                if ((!TextUtils.isEmpty(bh.this.ke) || (bh.this.mve != null && bh.this.mve.length() > 0)) && bh.this.ggo != null) {
                    kg unused = bh.this.ggo;
                    String unused2 = bh.this.ke;
                    JSONArray unused3 = bh.this.mve;
                }
            }
        };
        tw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public sg.fxn getGlobalConfig() {
        sg sgVarKe;
        jq jqVar = this.f19864sg;
        if (jqVar == null || (sgVarKe = jqVar.ke()) == null) {
            return null;
        }
        return sgVarKe.dgx();
    }

    private sg.kg getGlobalEvent() {
        sg sgVarKe;
        jq jqVar = this.f19864sg;
        if (jqVar == null || (sgVarKe = jqVar.ke()) == null) {
            return null;
        }
        return sgVarKe.hie();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPlayDelayedELExpressTimeS() {
        sg sgVarKe;
        jq jqVar = this.f19864sg;
        if (jqVar == null || (sgVarKe = jqVar.ke()) == null) {
            return null;
        }
        return sgVarKe.jq();
    }

    public static /* synthetic */ int je(bh bhVar) {
        int i = bhVar.iwp;
        bhVar.iwp = i - 1;
        return i;
    }

    public static /* synthetic */ int rb(bh bhVar) {
        int i = bhVar.je;
        bhVar.je = i + 1;
        return i;
    }

    private void setCompositionTask(rlu<sg> rluVar) {
        this.rlu.add(hm.SET_ANIMATION);
        rmu();
        rlu();
        this.ckl = rluVar.fxn(this.gff).gff(this.hm);
    }

    public boolean getClipToCompositionBounds() {
        return this.f19864sg.gff();
    }

    public sg getComposition() {
        return this.xdg;
    }

    public long getDuration() {
        sg sgVar = this.xdg;
        if (sgVar != null) {
            return (long) sgVar.rb();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f19864sg.ud();
    }

    public String getImageAssetsFolder() {
        return this.f19864sg.hm();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f19864sg.rb();
    }

    public float getMaxFrame() {
        return this.f19864sg.ckl();
    }

    public float getMinFrame() {
        return this.f19864sg.zu();
    }

    public je getPerformanceTracker() {
        return this.f19864sg.tw();
    }

    public float getProgress() {
        return this.f19864sg.ggo();
    }

    public ud getRenderMode() {
        return this.f19864sg.bh();
    }

    public int getRepeatCount() {
        return this.f19864sg.ums();
    }

    public int getRepeatMode() {
        return this.f19864sg.dx();
    }

    public float getSpeed() {
        return this.f19864sg.xdg();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof jq) && ((jq) drawable).bh() == ud.SOFTWARE) {
            this.f19864sg.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        jq jqVar = this.f19864sg;
        if (drawable2 == jqVar) {
            super.invalidateDrawable(jqVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.dgx) {
            return;
        }
        this.f19864sg.dgx();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xdg();
        Handler handler = this.ud;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        gff();
        kg();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof gff)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        gff gffVar = (gff) parcelable;
        super.onRestoreInstanceState(gffVar.getSuperState());
        this.tw = gffVar.fxn;
        Set<hm> set = this.rlu;
        hm hmVar = hm.SET_ANIMATION;
        if (!set.contains(hmVar) && !TextUtils.isEmpty(this.tw)) {
            setAnimation(this.tw);
        }
        this.jq = gffVar.kg;
        if (!this.rlu.contains(hmVar) && (i = this.jq) != 0) {
            setAnimation(i);
        }
        if (!this.rlu.contains(hm.SET_PROGRESS)) {
            fxn(gffVar.gff, false);
        }
        if (!this.rlu.contains(hm.PLAY_OPTION) && gffVar.hm) {
            fxn();
        }
        if (!this.rlu.contains(hm.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(gffVar.rb);
        }
        if (!this.rlu.contains(hm.SET_REPEAT_MODE)) {
            setRepeatMode(gffVar.bh);
        }
        if (this.rlu.contains(hm.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(gffVar.f19866sg);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        gff gffVar = new gff(super.onSaveInstanceState());
        gffVar.fxn = this.tw;
        gffVar.kg = this.jq;
        gffVar.gff = this.f19864sg.ggo();
        gffVar.hm = this.f19864sg.jz();
        gffVar.rb = this.f19864sg.hm();
        gffVar.bh = this.f19864sg.dx();
        gffVar.f19866sg = this.f19864sg.ums();
        return gffVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int[][] iArr;
        com.bytedance.adsdk.kg.gff.gff.fxn fxnVarFxn = fxn(motionEvent);
        if (fxnVarFxn == null) {
            if (getGlobalConfig() == null || getGlobalConfig().fxn != 1) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        String strJq = fxnVarFxn.jq();
        if (fxnVarFxn instanceof com.bytedance.adsdk.kg.gff.gff.kg) {
            if (getGlobalConfig() == null || getGlobalConfig().fxn != 1) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        if (strJq != null && strJq.startsWith("CSJCLOSE")) {
            xdg();
        }
        hie hieVarFxn = fxn(fxnVarFxn.rb());
        if (hieVarFxn != null && motionEvent.getAction() == 1) {
            fxn(strJq, hieVarFxn.rb(), hieVarFxn.sg());
            int[][] iArrBh = hieVarFxn.bh();
            if (iArrBh != null) {
                fxn(iArrBh);
            } else if (getGlobalEvent() != null && (iArr = getGlobalEvent().kg) != null) {
                fxn(iArr);
            }
        }
        if (strJq == null || !strJq.startsWith("CSJNTP")) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setAnimation(int i) {
        this.jq = i;
        this.tw = null;
        setCompositionTask(fxn(i));
    }

    public void setAnimationFromJson(String str) {
        fxn(str, (String) null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.mvp ? tw.fxn(getContext(), str) : tw.fxn(getContext(), str, (String) null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.f19864sg.rb(z);
    }

    public void setCacheComposition(boolean z) {
        this.mvp = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.f19864sg.fxn(z);
    }

    public void setComposition(sg sgVar) {
        if (rb.fxn) {
            Log.v(fxn, "Set Composition \n".concat(String.valueOf(sgVar)));
        }
        this.f19864sg.setCallback(this);
        this.xdg = sgVar;
        this.hie = true;
        boolean zFxn = this.f19864sg.fxn(sgVar, getContext().getApplicationContext());
        this.hie = false;
        if (getDrawable() != this.f19864sg || zFxn) {
            if (!zFxn) {
                je();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<Object> it = this.zu.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.f19864sg.sg(str);
    }

    public void setFailureListener(dgx<Throwable> dgxVar) {
        this.rb = dgxVar;
    }

    public void setFallbackResource(int i) {
        this.bh = i;
    }

    public void setFontAssetDelegate(com.bytedance.adsdk.kg.gff gffVar) {
        this.f19864sg.fxn(gffVar);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.f19864sg.fxn(map);
    }

    public void setFrame(int i) {
        this.f19864sg.gff(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.f19864sg.sg(z);
    }

    public void setImageAssetDelegate(com.bytedance.adsdk.kg.hm hmVar) {
        this.f19864sg.fxn(hmVar);
    }

    public void setImageAssetsFolder(String str) {
        this.f19864sg.fxn(str);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        rlu();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        rlu();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        rlu();
        super.setImageResource(i);
    }

    public void setLottieAnimListener(fxn fxnVar) {
        this.ax = fxnVar;
    }

    public void setLottieClicklistener(kg kgVar) {
        this.ggo = kgVar;
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.f19864sg.kg(z);
    }

    public void setMaxFrame(int i) {
        this.f19864sg.kg(i);
    }

    public void setMaxProgress(float f) {
        this.f19864sg.kg(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.f19864sg.hm(str);
    }

    public void setMinFrame(int i) {
        this.f19864sg.fxn(i);
    }

    public void setMinProgress(float f) {
        this.f19864sg.fxn(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.f19864sg.hm(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.f19864sg.gff(z);
    }

    public void setProgress(float f) {
        fxn(f, true);
    }

    public void setRenderMode(ud udVar) {
        this.f19864sg.fxn(udVar);
    }

    public void setRepeatCount(int i) {
        this.rlu.add(hm.SET_REPEAT_COUNT);
        this.f19864sg.rb(i);
    }

    public void setRepeatMode(int i) {
        this.rlu.add(hm.SET_REPEAT_MODE);
        this.f19864sg.hm(i);
    }

    public void setSafeMode(boolean z) {
        this.f19864sg.bh(z);
    }

    public void setSpeed(float f) {
        this.f19864sg.gff(f);
    }

    public void setTextDelegate(dx dxVar) {
        this.f19864sg.fxn(dxVar);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.f19864sg.tw(z);
    }

    public void setView(View view) {
        this.f19864sg.fxn(view);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        jq jqVar;
        if (!this.hie && drawable == (jqVar = this.f19864sg) && jqVar.iwp()) {
            bh();
        } else if (!this.hie && (drawable instanceof jq)) {
            jq jqVar2 = (jq) drawable;
            if (jqVar2.iwp()) {
                jqVar2.zn();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ckl() {
        this.rmu.postDelayed(this.zn, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dgx() {
        final sg.fxn globalConfig = getGlobalConfig();
        if (globalConfig == null || globalConfig.rb <= 0) {
            return;
        }
        if (TextUtils.isEmpty(globalConfig.bh) && globalConfig.f19907sg == null) {
            return;
        }
        int maxFrame = globalConfig.rb;
        if (maxFrame > getMaxFrame()) {
            maxFrame = (int) getMaxFrame();
        }
        final float maxFrame2 = maxFrame / getMaxFrame();
        fxn(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.kg.bh.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (!(animatedValue instanceof Float) || ((Float) animatedValue).floatValue() < maxFrame2) {
                    return;
                }
                bh.this.kg(this);
                if (bh.this.ggo != null) {
                    kg unused = bh.this.ggo;
                }
            }
        });
    }

    private void gff(Matrix matrix, float f, float f2, float f3, float f4) {
        matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
    }

    private void hie() {
        fxn(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.kg.bh.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) throws NumberFormatException {
                int i;
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (!(animatedValue instanceof Float) || ((Float) animatedValue).floatValue() < 0.98f) {
                    return;
                }
                bh.rb(bh.this);
                sg.fxn globalConfig = bh.this.getGlobalConfig();
                if (globalConfig != null && (i = globalConfig.hm) > 0 && i > bh.this.je) {
                    bh.this.zu();
                    bh.this.fxn();
                    bh.this.setProgress(0.0f);
                } else {
                    bh.this.kg(this);
                    if (bh.this.ax != null) {
                        fxn unused = bh.this.ax;
                    }
                }
            }
        });
    }

    private void hm(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 >= f || f4 >= f2) {
            if (f3 / f4 >= f / f2) {
                float f5 = f / f3;
                matrix.preScale(f5, f5);
                matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
                return;
            } else {
                float f6 = f2 / f4;
                matrix.preScale(f6, f6);
                matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
                return;
            }
        }
        if (f3 / f4 >= f / f2) {
            float f7 = f / f3;
            matrix.preScale(f7, f7);
            matrix.postTranslate(0.0f, (f2 - (f4 * f7)) / 2.0f);
        } else {
            float f8 = f2 / f4;
            matrix.preScale(f8, f8);
            matrix.postTranslate((f - (f3 * f8)) / 2.0f, 0.0f);
        }
    }

    private void je() {
        boolean zHm = hm();
        setImageDrawable(null);
        setImageDrawable(this.f19864sg);
        if (zHm) {
            this.f19864sg.rlu();
        }
    }

    private void jq() {
        fxn(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.kg.bh.8
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) throws NumberFormatException {
                bh.this.kg(this);
                bh.this.zu();
                bh.this.dgx();
            }
        });
    }

    private void kg(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = this.f19864sg.getBounds().width();
        float fHeight = this.f19864sg.getBounds().height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = AnonymousClass5.fxn[getScaleType().ordinal()];
        if (i == 1) {
            fxn(matrix, width, height, fWidth, fHeight);
        } else if (i == 2) {
            kg(matrix, width, height, fWidth, fHeight);
        } else if (i == 3) {
            gff(matrix, width, height, fWidth, fHeight);
        } else if (i == 4) {
            hm(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF, rectF2);
    }

    private void mvp() {
        fxn(new Animator.AnimatorListener() { // from class: com.bytedance.adsdk.kg.bh.11
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                dx dxVarBx;
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - bh.this.dx;
                bh.this.kg(this);
                String playDelayedELExpressTimeS = bh.this.getPlayDelayedELExpressTimeS();
                if (!TextUtils.isEmpty(playDelayedELExpressTimeS) && (dxVarBx = bh.this.f19864sg.bx()) != null) {
                    try {
                        int i = Integer.parseInt(dxVarBx.fxn(playDelayedELExpressTimeS)) * 1000;
                        if (bh.this.dx > 0) {
                            long jElapsedRealtime2 = (bh.this.dx + i) - SystemClock.elapsedRealtime();
                            Log.i("TMe", "--==-- lottie delayed time: ".concat(String.valueOf(jElapsedRealtime2)));
                            if (jElapsedRealtime2 > 0) {
                                bh.this.bh();
                                bh.this.setVisibility(8);
                                if (bh.this.ud == null) {
                                    bh.this.ud = new Handler(Looper.getMainLooper());
                                }
                                bh.this.ud.removeCallbacksAndMessages(null);
                                bh.this.ud.postDelayed(new Runnable() { // from class: com.bytedance.adsdk.kg.bh.11.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Log.i("TMe", "--==-- lottie real start play");
                                        bh.this.setVisibility(0);
                                        bh.this.fxn();
                                        bh.this.fxn(jElapsedRealtime);
                                    }
                                }, jElapsedRealtime2);
                                return;
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
                bh.this.fxn(jElapsedRealtime);
            }
        });
    }

    private void rlu() {
        rlu<sg> rluVar = this.ckl;
        if (rluVar != null) {
            rluVar.kg(this.gff);
            this.ckl.hm(this.hm);
        }
    }

    private void rmu() {
        this.xdg = null;
        this.f19864sg.hie();
    }

    private void tw() {
        setSaveEnabled(false);
        this.mvp = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        fxn(0.0f, false);
        fxn(false, getContext().getApplicationContext());
        setIgnoreDisabledSystemAnimations(false);
        this.f19864sg.fxn(Boolean.valueOf(com.bytedance.adsdk.kg.bh.bh.fxn(getContext()) != 0.0f));
        jq();
        hie();
        mvp();
    }

    private void xdg() {
        this.rmu.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zu() throws NumberFormatException {
        jq jqVar;
        int i;
        int i2;
        final int i3;
        if (this.xdg == null || (jqVar = this.f19864sg) == null) {
            return;
        }
        dx dxVarBx = jqVar.bx();
        sg.gff gffVarTw = this.xdg.tw();
        if (gffVarTw == null || dxVarBx == null) {
            return;
        }
        final int i4 = gffVarTw.fxn;
        if (i4 < 0) {
            Log.i("TMe", "--==--- timer fail, ke is invalid: ".concat(String.valueOf(i4)));
            return;
        }
        int[] iArr = gffVarTw.rb;
        final int i5 = -1;
        if (iArr == null || iArr.length < 2) {
            i = -1;
            i2 = -1;
        } else {
            i2 = iArr[0];
            i = iArr[1];
        }
        String strFxn = dxVarBx.fxn(gffVarTw.gff);
        String strFxn2 = dxVarBx.fxn(gffVarTw.hm);
        try {
            i3 = Integer.parseInt(strFxn);
            try {
                i5 = Integer.parseInt(strFxn2);
            } catch (NumberFormatException unused) {
            }
        } catch (NumberFormatException unused2) {
            i3 = -1;
        }
        Log.i("TMe", "--==--- prepare timer, startS: " + i3 + ", lenS: " + i5);
        if (TextUtils.isEmpty(gffVarTw.kg)) {
            Log.i("TMe", "--==--- timer fail, id is invalid: " + gffVarTw.kg);
            return;
        }
        Log.i("TMe", "--==--- timer, id:" + gffVarTw.kg);
        com.bytedance.adsdk.kg.gff.gff.gff gffVarGff = gff(gffVarTw.kg);
        if (gffVarGff != null) {
            Log.i("TMe", "--==--- timer success");
            this.ke = gffVarTw.bh;
            this.mve = gffVarTw.f19908sg;
            this.ums = gffVarGff;
            this.iwp = i3;
            this.jz = i3 - i5;
            this.bx = i2;
            this.uhw = i;
            StringBuilder sb = new StringBuilder();
            sb.append(this.iwp);
            gffVarGff.fxn(sb.toString());
            fxn(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.kg.bh.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (bh.this.getFrame() < i4 - 1 || bh.this.getFrame() >= i4 + 2) {
                        return;
                    }
                    Log.i("TMe", "--==--- enter timer point, frame: " + bh.this.getFrame());
                    bh.this.kg(this);
                    if (i3 < 0 || i5 < 0) {
                        Log.i("TMe", "--==--- enter timer callback, NOT start timer");
                    } else {
                        Log.i("TMe", "--==--- enter timer callback, start timer");
                        bh.this.ckl();
                    }
                    bh.this.bh();
                }
            });
        }
    }

    public void bh() {
        this.dgx = false;
        this.f19864sg.zn();
    }

    public void rb() {
        this.rlu.add(hm.PLAY_OPTION);
        this.f19864sg.mve();
    }

    public void setMaxFrame(String str) {
        this.f19864sg.gff(str);
    }

    public void setMinFrame(String str) {
        this.f19864sg.kg(str);
    }

    private com.bytedance.adsdk.kg.gff.gff.gff gff(String str) {
        com.bytedance.adsdk.kg.gff.gff.kg kgVarKg;
        jq jqVar = this.f19864sg;
        if (jqVar == null || (kgVarKg = jqVar.kg()) == null) {
            return null;
        }
        return fxn(kgVarKg, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(long j) {
        Map<String, Object> map;
        sg.fxn globalConfig = getGlobalConfig();
        if (this.ax != null) {
            HashMap map2 = new HashMap();
            map2.put("duration", Long.valueOf(j));
            if (globalConfig == null || (map = globalConfig.kg) == null || map.isEmpty()) {
                return;
            }
            map2.putAll(globalConfig.kg);
        }
    }

    public void setAnimation(String str) {
        this.tw = str;
        this.jq = 0;
        setCompositionTask(kg(str));
    }

    public void gff() {
        this.f19864sg.je();
    }

    private hie fxn(String str) {
        jq jqVar;
        sg sgVarKe;
        Map<String, hie> mapXdg;
        if (TextUtils.isEmpty(str) || (jqVar = this.f19864sg) == null || (sgVarKe = jqVar.ke()) == null || (mapXdg = sgVarKe.xdg()) == null) {
            return null;
        }
        return mapXdg.get(str);
    }

    public boolean hm() {
        return this.f19864sg.iwp();
    }

    private void kg(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 < f && f4 < f2) {
            matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
            return;
        }
        if (f3 / f4 >= f / f2) {
            float f5 = f / f3;
            matrix.preScale(f5, f5);
            matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
        } else {
            float f6 = f2 / f4;
            matrix.preScale(f6, f6);
            matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
        }
    }

    private void fxn(int[][] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        try {
            int[] iArr2 = iArr[0];
            int i = iArr2[0];
            final int i2 = iArr2[1];
            if (i < 0 || i2 < 0) {
                return;
            }
            Log.i("TMe", "--==--- inel enter, play anim, startframe: ".concat(String.valueOf(i)));
            xdg();
            fxn();
            setFrame(i);
            fxn(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.kg.bh.12
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (bh.this.getFrame() < i2 - 1 || bh.this.getFrame() >= i2 + 2) {
                        return;
                    }
                    Log.i("TMe", "--==--- inel enter, play anim end, endframe: " + i2 + ", realFrame: " + bh.this.getFrame());
                    bh.this.kg(this);
                    bh.this.bh();
                }
            });
        } catch (Throwable unused) {
        }
    }

    private rlu<sg> kg(final String str) {
        if (isInEditMode()) {
            return new rlu<>(new Callable<mvp<sg>>() { // from class: com.bytedance.adsdk.kg.bh.2
                @Override // java.util.concurrent.Callable
                /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
                public mvp<sg> call() throws Exception {
                    return bh.this.mvp ? tw.gff(bh.this.getContext(), str) : tw.gff(bh.this.getContext(), str, null);
                }
            }, true);
        }
        return this.mvp ? tw.kg(getContext(), str) : tw.kg(getContext(), str, (String) null);
    }

    public void kg(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f19864sg.kg(animatorUpdateListener);
    }

    private void fxn(String str, String str2, JSONArray jSONArray) {
        sg.kg globalEvent = getGlobalEvent();
        if (globalEvent != null && str != null) {
            if (TextUtils.isEmpty(str2) && !str.contains("CSJNO")) {
                str2 = globalEvent.fxn;
            }
            if ((jSONArray == null || jSONArray.length() <= 0) && !str.contains("CSJLELNO")) {
                jSONArray = globalEvent.gff;
            }
        }
        if (!TextUtils.isEmpty(str2) || jSONArray == null) {
            return;
        }
        jSONArray.length();
    }

    public void kg() {
        this.f19864sg.rmu();
    }

    public void kg(Animator.AnimatorListener animatorListener) {
        this.f19864sg.kg(animatorListener);
    }

    private com.bytedance.adsdk.kg.gff.gff.fxn fxn(MotionEvent motionEvent) {
        com.bytedance.adsdk.kg.gff.gff.kg kgVarKg;
        jq jqVar = this.f19864sg;
        if (jqVar == null || (kgVarKg = jqVar.kg()) == null) {
            return null;
        }
        return fxn(kgVarKg, motionEvent);
    }

    private com.bytedance.adsdk.kg.gff.gff.fxn fxn(com.bytedance.adsdk.kg.gff.gff.kg kgVar, MotionEvent motionEvent) {
        com.bytedance.adsdk.kg.gff.gff.fxn fxnVarFxn;
        for (com.bytedance.adsdk.kg.gff.gff.fxn fxnVar : kgVar.mvp()) {
            if (fxnVar instanceof com.bytedance.adsdk.kg.gff.gff.kg) {
                if (fxnVar.tw() && fxnVar.bh() > 0.0f) {
                    RectF rectF = new RectF();
                    fxnVar.fxn(rectF, fxnVar.hm(), true);
                    if (rectF.width() >= 3.0f && rectF.height() >= 3.0f && (fxnVarFxn = fxn((com.bytedance.adsdk.kg.gff.gff.kg) fxnVar, motionEvent)) != null) {
                        return fxnVarFxn;
                    }
                }
            } else if (fxnVar.tw() && fxnVar.bh() > 0.0f) {
                RectF rectF2 = new RectF();
                jq jqVar = this.f19864sg;
                if (jqVar != null && jqVar.sg()) {
                    fxnVar.fxn(rectF2, fxnVar.hm(), true);
                    RectF rectFAx = this.f19864sg.ax();
                    if (rectFAx != null) {
                        fxn(rectF2, rectFAx);
                    }
                } else {
                    RectF rectF3 = new RectF();
                    fxnVar.fxn(rectF3, fxnVar.hm(), true);
                    kg(rectF2, rectF3);
                }
                if (fxn(motionEvent, rectF2)) {
                    return fxnVar;
                }
            }
        }
        return null;
    }

    private boolean fxn(MotionEvent motionEvent, RectF rectF) {
        if (motionEvent != null && rectF != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x >= rectF.left && x <= rectF.right && y >= rectF.top && y <= rectF.bottom) {
                return true;
            }
        }
        return false;
    }

    private void fxn(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = rectF2.width();
        float fHeight = rectF2.height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = AnonymousClass5.fxn[getScaleType().ordinal()];
        if (i == 1) {
            fxn(matrix, width, height, fWidth, fHeight);
        } else if (i == 2) {
            kg(matrix, width, height, fWidth, fHeight);
        } else if (i == 3) {
            gff(matrix, width, height, fWidth, fHeight);
        } else if (i == 4) {
            hm(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF);
    }

    private void fxn(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 / f4 >= f / f2) {
            float f5 = f2 / f4;
            matrix.preScale(f5, f5);
            matrix.postTranslate(-(((f3 * f5) - f) / 2.0f), 0.0f);
        } else {
            float f6 = f / f3;
            matrix.preScale(f6, f6);
            matrix.postTranslate(0.0f, -(((f4 * f6) - f2) / 2.0f));
        }
    }

    public void fxn(boolean z, Context context) {
        this.f19864sg.fxn(z, context);
    }

    private rlu<sg> fxn(final int i) {
        if (isInEditMode()) {
            return new rlu<>(new Callable<mvp<sg>>() { // from class: com.bytedance.adsdk.kg.bh.13
                @Override // java.util.concurrent.Callable
                /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
                public mvp<sg> call() throws Exception {
                    return bh.this.mvp ? tw.kg(bh.this.getContext(), i) : tw.kg(bh.this.getContext(), i, (String) null);
                }
            }, true);
        }
        return this.mvp ? tw.fxn(getContext(), i) : tw.fxn(getContext(), i, (String) null);
    }

    public void fxn(String str, String str2) {
        fxn(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void fxn(InputStream inputStream, String str) {
        setCompositionTask(tw.fxn(inputStream, str));
    }

    private com.bytedance.adsdk.kg.gff.gff.gff fxn(com.bytedance.adsdk.kg.gff.gff.kg kgVar, String str) {
        for (com.bytedance.adsdk.kg.gff.gff.fxn fxnVar : kgVar.mvp()) {
            if (fxnVar instanceof com.bytedance.adsdk.kg.gff.gff.kg) {
                com.bytedance.adsdk.kg.gff.gff.gff gffVarFxn = fxn((com.bytedance.adsdk.kg.gff.gff.kg) fxnVar, str);
                if (gffVarFxn != null) {
                    return gffVarFxn;
                }
            } else if (TextUtils.equals(str, fxnVar.jq()) && (fxnVar instanceof com.bytedance.adsdk.kg.gff.gff.gff)) {
                return (com.bytedance.adsdk.kg.gff.gff.gff) fxnVar;
            }
        }
        return null;
    }

    public void fxn() {
        if (this.dx == 0) {
            this.dx = SystemClock.elapsedRealtime();
        }
        this.rlu.add(hm.PLAY_OPTION);
        this.f19864sg.dgx();
    }

    public void fxn(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f19864sg.fxn(animatorUpdateListener);
    }

    public void fxn(Animator.AnimatorListener animatorListener) {
        this.f19864sg.fxn(animatorListener);
    }

    public void fxn(boolean z) {
        this.f19864sg.rb(z ? -1 : 0);
    }

    public Bitmap fxn(String str, Bitmap bitmap) {
        return this.f19864sg.fxn(str, bitmap);
    }

    private void fxn(float f, boolean z) {
        if (z) {
            this.rlu.add(hm.SET_PROGRESS);
        }
        this.f19864sg.hm(f);
    }
}
