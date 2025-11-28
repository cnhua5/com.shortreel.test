package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.video.AudioStats;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import p081OOo0OOo0.AbstractC1103O0o0oO0o0o;
import p081OOo0OOo0.O000oO000o;

/* loaded from: classes3.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static final String f6949O0oo0O0oo0 = "LottieAnimationView";

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static final InterfaceC2449OoooOooo f6950O0ooO0oo = new InterfaceC2449OoooOooo() { // from class: com.airbnb.lottie.O0O0oŦO0O0oࢼŦ
        @Override // com.airbnb.lottie.InterfaceC2449OoooOooo
        public final void onResult(Object obj) {
            LottieAnimationView.m5912oOooooOooo((Throwable) obj);
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final InterfaceC2449OoooOooo f6951O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public InterfaceC2449OoooOooo f6952O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f6953O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final C2442Ooo0OOoo0O f6954O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public String f6955O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f6956O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f6957O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean f6958O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean f6959O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final Set f6960O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final Set f6961O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public C2451o000oo000o f6962O0oOoO0oOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterfaceC2449OoooOooo f6963oOOoooOOoo;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new oOooOoOooO();

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f6964O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public float f6965O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public boolean f6966O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public String f6967O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public int f6968O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public int f6969O0OooO0Ooo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public String f6970oOOoooOOoo;

        /* renamed from: com.airbnb.lottie.LottieAnimationView$SavedState$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, O0Oo0O0Oo0 o0Oo0O0Oo0) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f6970oOOoooOOoo);
            parcel.writeFloat(this.f6965O00ooO00oo);
            parcel.writeInt(this.f6966O0O0oO0O0o ? 1 : 0);
            parcel.writeString(this.f6967O0OOoO0OOo);
            parcel.writeInt(this.f6968O0Oo0O0Oo0);
            parcel.writeInt(this.f6969O0OooO0Ooo);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f6970oOOoooOOoo = parcel.readString();
            this.f6965O00ooO00oo = parcel.readFloat();
            this.f6966O0O0oO0O0o = parcel.readInt() == 1;
            this.f6967O0OOoO0OOo = parcel.readString();
            this.f6968O0Oo0O0Oo0 = parcel.readInt();
            this.f6969O0OooO0Ooo = parcel.readInt();
        }
    }

    /* renamed from: com.airbnb.lottie.LottieAnimationView$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO implements InterfaceC2449OoooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final WeakReference f6971oOooOoOooO;

        public oOoOoOoO(LottieAnimationView lottieAnimationView) {
            this.f6971oOooOoOooO = new WeakReference(lottieAnimationView);
        }

        @Override // com.airbnb.lottie.InterfaceC2449OoooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onResult(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f6971oOooOoOooO.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setComposition(c2427O0OooO0Ooo);
        }
    }

    /* renamed from: com.airbnb.lottie.LottieAnimationView$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* renamed from: com.airbnb.lottie.LottieAnimationView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C2426oOooooOooo implements InterfaceC2449OoooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final WeakReference f6979oOooOoOooO;

        public C2426oOooooOooo(LottieAnimationView lottieAnimationView) {
            this.f6979oOooOoOooO = new WeakReference(lottieAnimationView);
        }

        @Override // com.airbnb.lottie.InterfaceC2449OoooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f6979oOooOoOooO.get();
            if (lottieAnimationView == null) {
                return;
            }
            if (lottieAnimationView.f6953O0O0oO0O0o != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.f6953O0O0oO0O0o);
            }
            (lottieAnimationView.f6952O00ooO00oo == null ? LottieAnimationView.f6950O0ooO0oo : lottieAnimationView.f6952O00ooO00oo).onResult(th);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.f6963oOOoooOOoo = new oOoOoOoO(this);
        this.f6951O000oO000o = new C2426oOooooOooo(this);
        this.f6953O0O0oO0O0o = 0;
        this.f6954O0OOoO0OOo = new C2442Ooo0OOoo0O();
        this.f6957O0o00O0o00 = false;
        this.f6958O0o0OO0o0O = false;
        this.f6959O0o0oO0o0o = true;
        this.f6960O0oO0O0oO0 = new HashSet();
        this.f6961O0oOOO0oOO = new HashSet();
        m5921O0oOOO0oOO(null, R$attr.lottieAnimationViewStyle);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ o000o000 m5910oOoOoOoO(LottieAnimationView lottieAnimationView, int i) {
        return lottieAnimationView.f6959O0o0oO0o0o ? AbstractC2434O0oooO0ooo.m5986Oo0OOOo0OO(lottieAnimationView.getContext(), i) : AbstractC2434O0oooO0ooo.m5987Oo0OoOo0Oo(lottieAnimationView.getContext(), i, null);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ o000o000 m5911oOooOoOooO(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.f6959O0o0oO0o0o ? AbstractC2434O0oooO0ooo.m5974O0o0OO0o0O(lottieAnimationView.getContext(), str) : AbstractC2434O0oooO0ooo.m5975O0o0oO0o0o(lottieAnimationView.getContext(), str, null);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m5912oOooooOooo(Throwable th) {
        if (!AbstractC1103O0o0oO0o0o.m1693O0o00O0o00(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        O000oO000o.m1625oOOoooOOoo("Unable to load composition.", th);
    }

    private void setCompositionTask(C2451o000oo000o c2451o000oo000o) {
        o000o000 o000o000VarM6118O000oO000o = c2451o000oo000o.m6118O000oO000o();
        C2442Ooo0OOoo0O c2442Ooo0OOoo0O = this.f6954O0OOoO0OOo;
        if (o000o000VarM6118O000oO000o != null && c2442Ooo0OOoo0O == getDrawable() && c2442Ooo0OOoo0O.m6039Ooo00Ooo00() == o000o000VarM6118O000oO000o.m6129oOooooOooo()) {
            return;
        }
        this.f6960O0oO0O0oO0.add(oOooOoOooO.SET_ANIMATION);
        m5917O0o00O0o00();
        m5916O0OooO0Ooo();
        this.f6962O0oOoO0oOo = c2451o000oo000o.m6126oOOoooOOoo(this.f6963oOOoooOOoo).m6127oOoOoOoO(this.f6951O000oO000o);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m5913O0O0oO0O0o(Animator.AnimatorListener animatorListener) {
        this.f6954O0OOoO0OOo.m6021O0oo0O0oo0(animatorListener);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean m5914O0OOoO0OOo(InterfaceC2447OoooOOoooO interfaceC2447OoooOOoooO) {
        C2427O0OooO0Ooo composition = getComposition();
        if (composition != null) {
            interfaceC2447OoooOOoooO.mo6115oOooOoOooO(composition);
        }
        return this.f6961O0oOOO0oOO.add(interfaceC2447OoooOOoooO);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m5915O0Oo0O0Oo0(p031O0oO0O0oO0.O000oO000o o000oO000o, Object obj, p085OOoOOOoO.oOoOoOoO oooooooo) {
        this.f6954O0OOoO0OOo.m6023O0ooO0oo(o000oO000o, obj, oooooooo);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m5916O0OooO0Ooo() {
        C2451o000oo000o c2451o000oo000o = this.f6962O0oOoO0oOo;
        if (c2451o000oo000o != null) {
            c2451o000oo000o.m6124O0o00O0o00(this.f6963oOOoooOOoo);
            this.f6962O0oOoO0oOo.m6123O0OooO0Ooo(this.f6951O000oO000o);
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m5917O0o00O0o00() {
        this.f6954O0OOoO0OOo.m6025OOo0OOo0();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m5918O0o0OO0o0O(boolean z) {
        this.f6954O0OOoO0OOo.m6030Oo0o0Oo0o0(EnumC2444Ooo0oOoo0o.MergePathsApi19, z);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final C2451o000oo000o m5919O0o0oO0o0o(final String str) {
        return isInEditMode() ? new C2451o000oo000o(new Callable() { // from class: com.airbnb.lottie.O00ooťO00ooӂť
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieAnimationView.m5911oOooOoOooO(this.f6992oOOoooOOoo, str);
            }
        }, true) : this.f6959O0o0oO0o0o ? AbstractC2434O0oooO0ooo.m5972O0OooO0Ooo(getContext(), str) : AbstractC2434O0oooO0ooo.m5973O0o00O0o00(getContext(), str, null);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final C2451o000oo000o m5920O0oO0O0oO0(final int i) {
        return isInEditMode() ? new C2451o000oo000o(new Callable() { // from class: com.airbnb.lottie.O0OOoŨO0OOoચŨ
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieAnimationView.m5910oOoOoOoO(this.f6994oOOoooOOoo, i);
            }
        }, true) : this.f6959O0o0oO0o0o ? AbstractC2434O0oooO0ooo.m5984OOoOOOoO(getContext(), i) : AbstractC2434O0oooO0ooo.m5985Oo00oOo00o(getContext(), i, null);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m5921O0oOOO0oOO(AttributeSet attributeSet, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i, 0);
        this.f6959O0o0oO0o0o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_rawRes);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_fileName);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_url);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_rawRes, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_fileName);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_url)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.f6958O0o0OO0o0O = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false)) {
            this.f6954O0OOoO0OOo.m6094oOOooOOo(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatCount, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_speed)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_speed, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_clipToCompositionBounds)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_clipToCompositionBounds, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_clipTextToBoundingBox)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_clipTextToBoundingBox, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_defaultFontFileExtension)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_defaultFontFileExtension));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
        m5929Oo00oOo00o(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_progress, 0.0f), typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_progress));
        m5918O0o0OO0o0O(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_applyOpacityToLayers, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_applyShadowToLayers, true));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_colorFilter)) {
            m5915O0Oo0O0Oo0(new p031O0oO0O0oO0.O000oO000o("**"), o0000o0000.f7157Ooo0oOoo0o, new p085OOoOOOoO.oOoOoOoO(new C2452o00OOo00OO(AppCompatResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_renderMode)) {
            int i2 = R$styleable.LottieAnimationView_lottie_renderMode;
            o00Oo00O o00oo00o = o00Oo00O.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i2, o00oo00o.ordinal());
            if (iOrdinal >= o00Oo00O.values().length) {
                iOrdinal = o00oo00o.ordinal();
            }
            setRenderMode(o00Oo00O.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_asyncUpdates)) {
            int i3 = R$styleable.LottieAnimationView_lottie_asyncUpdates;
            EnumC2456oOooOoOooO enumC2456oOooOoOooO = EnumC2456oOooOoOooO.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i3, enumC2456oOooOoOooO.ordinal());
            if (iOrdinal2 >= o00Oo00O.values().length) {
                iOrdinal2 = enumC2456oOooOoOooO.ordinal();
            }
            setAsyncUpdates(EnumC2456oOooOoOooO.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_useCompositionFrameRate)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_useCompositionFrameRate, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean m5922O0oOoO0oOo() {
        return this.f6954O0OOoO0OOo.m6058o0O0oo0O0o();
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public void m5923O0oo0O0oo0() {
        this.f6958O0o0OO0o0O = false;
        this.f6954O0OOoO0OOo.m6063o0Oo0o0Oo0();
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m5924O0oooO0ooo() {
        this.f6960O0oO0O0oO0.add(oOooOoOooO.PLAY_OPTION);
        this.f6954O0OOoO0OOo.m6067o0o00o0o00();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public void m5925O0ooO0oo() {
        this.f6960O0oO0O0oO0.add(oOooOoOooO.PLAY_OPTION);
        this.f6954O0OOoO0OOo.m6066o0Ooo0Oo();
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public void m5926OOOoOOOo(InputStream inputStream, String str) {
        setCompositionTask(AbstractC2434O0oooO0ooo.m5977O0oOOO0oOO(inputStream, str));
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public void m5927OOo0OOo0(String str, String str2) {
        m5926OOOoOOOo(new ByteArrayInputStream(str.getBytes()), str2);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m5928OOoOOOoO() {
        boolean zM5922O0oOoO0oOo = m5922O0oOoO0oOo();
        setImageDrawable(null);
        setImageDrawable(this.f6954O0OOoO0OOo);
        if (zM5922O0oOoO0oOo) {
            this.f6954O0OOoO0OOo.m6067o0o00o0o00();
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final void m5929Oo00oOo00o(float f, boolean z) {
        if (z) {
            this.f6960O0oO0O0oO0.add(oOooOoOooO.SET_PROGRESS);
        }
        this.f6954O0OOoO0OOo.m6091oOOOooOOOo(f);
    }

    public EnumC2456oOooOoOooO getAsyncUpdates() {
        return this.f6954O0OOoO0OOo.m6032OoO0OOoO0O();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.f6954O0OOoO0OOo.m6035OoOO0OoOO0();
    }

    public boolean getClipTextToBoundingBox() {
        return this.f6954O0OOoO0OOo.m6036OoOoOOoOoO();
    }

    public boolean getClipToCompositionBounds() {
        return this.f6954O0OOoO0OOo.m6037OoOooOoOoo();
    }

    @Nullable
    public C2427O0OooO0Ooo getComposition() {
        Drawable drawable = getDrawable();
        C2442Ooo0OOoo0O c2442Ooo0OOoo0O = this.f6954O0OOoO0OOo;
        if (drawable == c2442Ooo0OOoo0O) {
            return c2442Ooo0OOoo0O.m6039Ooo00Ooo00();
        }
        return null;
    }

    public long getDuration() {
        C2427O0OooO0Ooo composition = getComposition();
        if (composition != null) {
            return (long) composition.m5963oOOoooOOoo();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f6954O0OOoO0OOo.m6042OooOoOooOo();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f6954O0OOoO0OOo.m6046OoooOooo();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f6954O0OOoO0OOo.m6044OoooOOoooO();
    }

    public float getMaxFrame() {
        return this.f6954O0OOoO0OOo.m6050o000o000();
    }

    public float getMinFrame() {
        return this.f6954O0OOoO0OOo.m6048o000Oo000O();
    }

    @Nullable
    public o00O0o00O0 getPerformanceTracker() {
        return this.f6954O0OOoO0OOo.m6049o000oo000o();
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float getProgress() {
        return this.f6954O0OOoO0OOo.m6051o00O0o00O0();
    }

    public o00Oo00O getRenderMode() {
        return this.f6954O0OOoO0OOo.m6054o00Oo00O();
    }

    public int getRepeatCount() {
        return this.f6954O0OOoO0OOo.m6052o00OOo00OO();
    }

    public int getRepeatMode() {
        return this.f6954O0OOoO0OOo.m6053o00Ooo00Oo();
    }

    public float getSpeed() {
        return this.f6954O0OOoO0OOo.m6055o00o0o00o0();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof C2442Ooo0OOoo0O) && ((C2442Ooo0OOoo0O) drawable).m6054o00Oo00O() == o00Oo00O.SOFTWARE) {
            this.f6954O0OOoO0OOo.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        C2442Ooo0OOoo0O c2442Ooo0OOoo0O = this.f6954O0OOoO0OOo;
        if (drawable2 == c2442Ooo0OOoo0O) {
            super.invalidateDrawable(c2442Ooo0OOoo0O);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f6958O0o0OO0o0O) {
            return;
        }
        this.f6954O0OOoO0OOo.m6066o0Ooo0Oo();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f6955O0Oo0O0Oo0 = savedState.f6970oOOoooOOoo;
        Set set = this.f6960O0oO0O0oO0;
        oOooOoOooO oooooooooo = oOooOoOooO.SET_ANIMATION;
        if (!set.contains(oooooooooo) && !TextUtils.isEmpty(this.f6955O0Oo0O0Oo0)) {
            setAnimation(this.f6955O0Oo0O0Oo0);
        }
        this.f6956O0OooO0Ooo = savedState.f6964O000oO000o;
        if (!this.f6960O0oO0O0oO0.contains(oooooooooo) && (i = this.f6956O0OooO0Ooo) != 0) {
            setAnimation(i);
        }
        if (!this.f6960O0oO0O0oO0.contains(oOooOoOooO.SET_PROGRESS)) {
            m5929Oo00oOo00o(savedState.f6965O00ooO00oo, false);
        }
        if (!this.f6960O0oO0O0oO0.contains(oOooOoOooO.PLAY_OPTION) && savedState.f6966O0O0oO0O0o) {
            m5925O0ooO0oo();
        }
        if (!this.f6960O0oO0O0oO0.contains(oOooOoOooO.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.f6967O0OOoO0OOo);
        }
        if (!this.f6960O0oO0O0oO0.contains(oOooOoOooO.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f6968O0Oo0O0Oo0);
        }
        if (this.f6960O0oO0O0oO0.contains(oOooOoOooO.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.f6969O0OooO0Ooo);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f6970oOOoooOOoo = this.f6955O0Oo0O0Oo0;
        savedState.f6964O000oO000o = this.f6956O0OooO0Ooo;
        savedState.f6965O00ooO00oo = this.f6954O0OOoO0OOo.m6051o00O0o00O0();
        savedState.f6966O0O0oO0O0o = this.f6954O0OOoO0OOo.m6059o0OO0o0OO0();
        savedState.f6967O0OOoO0OOo = this.f6954O0OOoO0OOo.m6046OoooOooo();
        savedState.f6968O0Oo0O0Oo0 = this.f6954O0OOoO0OOo.m6053o00Ooo00Oo();
        savedState.f6969O0OooO0Ooo = this.f6954O0OOoO0OOo.m6052o00OOo00OO();
        return savedState;
    }

    public void setAnimation(@RawRes int i) {
        this.f6956O0OooO0Ooo = i;
        this.f6955O0Oo0O0Oo0 = null;
        setCompositionTask(m5920O0oO0O0oO0(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        m5927OOo0OOo0(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f6959O0o0oO0o0o ? AbstractC2434O0oooO0ooo.m5988Oo0o0Oo0o0(getContext(), str) : AbstractC2434O0oooO0ooo.m5989Oo0oOOo0oO(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.f6954O0OOoO0OOo.m6068o0o0Oo0o0O(z);
    }

    public void setApplyingShadowToLayersEnabled(boolean z) {
        this.f6954O0OOoO0OOo.m6070o0oO0o0oO0(z);
    }

    public void setAsyncUpdates(EnumC2456oOooOoOooO enumC2456oOooOoOooO) {
        this.f6954O0OOoO0OOo.m6072o0oOo0oO(enumC2456oOooOoOooO);
    }

    public void setCacheComposition(boolean z) {
        this.f6959O0o0oO0o0o = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        this.f6954O0OOoO0OOo.m6071o0oOOo0oOO(z);
    }

    public void setClipToCompositionBounds(boolean z) {
        this.f6954O0OOoO0OOo.m6073o0oo0o0oo0(z);
    }

    public void setComposition(@NonNull C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        if (O000oO000o.f6989oOooOoOooO) {
            Log.v(f6949O0oo0O0oo0, "Set Composition \n" + c2427O0OooO0Ooo);
        }
        this.f6954O0OOoO0OOo.setCallback(this);
        this.f6957O0o00O0o00 = true;
        boolean zM6075o0ooo0oo = this.f6954O0OOoO0OOo.m6075o0ooo0oo(c2427O0OooO0Ooo);
        if (this.f6958O0o0OO0o0O) {
            this.f6954O0OOoO0OOo.m6066o0Ooo0Oo();
        }
        this.f6957O0o00O0o00 = false;
        if (getDrawable() != this.f6954O0OOoO0OOo || zM6075o0ooo0oo) {
            if (!zM6075o0ooo0oo) {
                m5928OOoOOOoO();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it = this.f6961O0oOOO0oOO.iterator();
            while (it.hasNext()) {
                ((InterfaceC2447OoooOOoooO) it.next()).mo6115oOooOoOooO(c2427O0OooO0Ooo);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.f6954O0OOoO0OOo.m6074o0ooOo0ooO(str);
    }

    public void setFailureListener(@Nullable InterfaceC2449OoooOooo interfaceC2449OoooOooo) {
        this.f6952O00ooO00oo = interfaceC2449OoooOooo;
    }

    public void setFallbackResource(@DrawableRes int i) {
        this.f6953O0O0oO0O0o = i;
    }

    public void setFontAssetDelegate(AbstractC2457oOooooOooo abstractC2457oOooooOooo) {
        this.f6954O0OOoO0OOo.m6079oO0O0oO0O0(abstractC2457oOooooOooo);
    }

    public void setFontMap(@Nullable Map<String, Typeface> map) {
        this.f6954O0OOoO0OOo.m6076oO000oO000(map);
    }

    public void setFrame(int i) {
        this.f6954O0OOoO0OOo.m6077oO00OoO00O(i);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.f6954O0OOoO0OOo.m6080oO0OOoO0OO(z);
    }

    public void setImageAssetDelegate(InterfaceC2455oOoOoOoO interfaceC2455oOoOoOoO) {
        this.f6954O0OOoO0OOo.m6078oO00ooO00o(interfaceC2455oOoOoOoO);
    }

    public void setImageAssetsFolder(String str) {
        this.f6954O0OOoO0OOo.m6103ooO00ooO00(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f6956O0OooO0Ooo = 0;
        this.f6955O0Oo0O0Oo0 = null;
        m5916O0OooO0Ooo();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f6956O0OooO0Ooo = 0;
        this.f6955O0Oo0O0Oo0 = null;
        m5916O0OooO0Ooo();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        this.f6956O0OooO0Ooo = 0;
        this.f6955O0Oo0O0Oo0 = null;
        m5916O0OooO0Ooo();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.f6954O0OOoO0OOo.m6081oO0OooO0Oo(z);
    }

    public void setMaxFrame(int i) {
        this.f6954O0OOoO0OOo.m6082oO0o0oO0o0(i);
    }

    public void setMaxProgress(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        this.f6954O0OOoO0OOo.m6083oO0oOoO0oO(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.f6954O0OOoO0OOo.m6086oOO00oOO00(str);
    }

    public void setMinFrame(int i) {
        this.f6954O0OOoO0OOo.m6088oOO0oOO0(i);
    }

    public void setMinProgress(float f) {
        this.f6954O0OOoO0OOo.m6089oOOO0oOOO0(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.f6954O0OOoO0OOo.m6092oOOOoOOO(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.f6954O0OOoO0OOo.m6090oOOOOoOOOO(z);
    }

    public void setProgress(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        m5929Oo00oOo00o(f, true);
    }

    public void setRenderMode(o00Oo00O o00oo00o) {
        this.f6954O0OOoO0OOo.m6093oOOo0oOOo0(o00oo00o);
    }

    public void setRepeatCount(int i) {
        this.f6960O0oO0O0oO0.add(oOooOoOooO.SET_REPEAT_COUNT);
        this.f6954O0OOoO0OOo.m6094oOOooOOo(i);
    }

    public void setRepeatMode(int i) {
        this.f6960O0oO0O0oO0.add(oOooOoOooO.SET_REPEAT_MODE);
        this.f6954O0OOoO0OOo.m6095oOo00oOo00(i);
    }

    public void setSafeMode(boolean z) {
        this.f6954O0OOoO0OOo.m6096oOo0OoOo0O(z);
    }

    public void setSpeed(float f) {
        this.f6954O0OOoO0OOo.m6097oOoOOoOoOO(f);
    }

    public void setTextDelegate(AbstractC2453o00Ooo00Oo abstractC2453o00Ooo00Oo) {
        this.f6954O0OOoO0OOo.m6098oOoo0oOoo0(abstractC2453o00Ooo00Oo);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.f6954O0OOoO0OOo.m6099oOoooOoo(z);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        C2442Ooo0OOoo0O c2442Ooo0OOoo0O;
        if (!this.f6957O0o00O0o00 && drawable == (c2442Ooo0OOoo0O = this.f6954O0OOoO0OOo) && c2442Ooo0OOoo0O.m6058o0O0oo0O0o()) {
            m5923O0oo0O0oo0();
        } else if (!this.f6957O0o00O0o00 && (drawable instanceof C2442Ooo0OOoo0O)) {
            C2442Ooo0OOoo0O c2442Ooo0OOoo0O2 = (C2442Ooo0OOoo0O) drawable;
            if (c2442Ooo0OOoo0O2.m6058o0O0oo0O0o()) {
                c2442Ooo0OOoo0O2.m6063o0Oo0o0Oo0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.f6954O0OOoO0OOo.m6085oO0ooO0o(str);
    }

    public void setMinFrame(String str) {
        this.f6954O0OOoO0OOo.m6087oOO0OoOO0O(str);
    }

    public void setAnimation(String str) {
        this.f6955O0Oo0O0Oo0 = str;
        this.f6956O0OooO0Ooo = 0;
        setCompositionTask(m5919O0o0oO0o0o(str));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6963oOOoooOOoo = new oOoOoOoO(this);
        this.f6951O000oO000o = new C2426oOooooOooo(this);
        this.f6953O0O0oO0O0o = 0;
        this.f6954O0OOoO0OOo = new C2442Ooo0OOoo0O();
        this.f6957O0o00O0o00 = false;
        this.f6958O0o0OO0o0O = false;
        this.f6959O0o0oO0o0o = true;
        this.f6960O0oO0O0oO0 = new HashSet();
        this.f6961O0oOOO0oOO = new HashSet();
        m5921O0oOOO0oOO(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6963oOOoooOOoo = new oOoOoOoO(this);
        this.f6951O000oO000o = new C2426oOooooOooo(this);
        this.f6953O0O0oO0O0o = 0;
        this.f6954O0OOoO0OOo = new C2442Ooo0OOoo0O();
        this.f6957O0o00O0o00 = false;
        this.f6958O0o0OO0o0O = false;
        this.f6959O0o0oO0o0o = true;
        this.f6960O0oO0O0oO0 = new HashSet();
        this.f6961O0oOOO0oOO = new HashSet();
        m5921O0oOOO0oOO(attributeSet, i);
    }
}
