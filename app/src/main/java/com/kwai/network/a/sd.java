package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.VisibleForTesting;
import androidx.camera.video.AudioStats;
import com.kwai.network.a.fh;
import com.kwai.network.a.wd;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes6.dex */
public class sd extends ImageView {
    public static final String l = "sd";
    public final yd<ud> a;
    public final yd<Throwable> b;
    public final wd c;
    public String d;

    @RawRes
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public Set<zd> i;

    @Nullable
    public de<ud> j;

    @Nullable
    public ud k;

    public class a implements yd<ud> {
        public a() {
        }

        @Override // com.kwai.network.a.yd
        public void a(ud udVar) {
            sd.this.setComposition(udVar);
        }
    }

    public class b implements yd<Throwable> {
        public b(sd sdVar) {
        }

        @Override // com.kwai.network.a.yd
        public void a(Throwable th) {
            Log.e(sd.l, "Unable to parse composition" + th.getMessage());
        }
    }

    public static class c extends View.BaseSavedState {
        public static final Parcelable.Creator<c> CREATOR = new a();
        public String a;
        public int b;
        public float c;
        public boolean d;
        public String e;
        public int f;
        public int g;

        public static class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            public c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public c[] newArray(int i) {
                return new c[i];
            }
        }

        public c(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
            this.c = parcel.readFloat();
            this.d = parcel.readInt() == 1;
            this.e = parcel.readString();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
            parcel.writeFloat(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public sd(Context context) {
        super(context);
        this.a = new a();
        this.b = new b(this);
        this.c = new wd();
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = new HashSet();
        c();
    }

    private void setCompositionTask(de<ud> deVar) {
        this.k = null;
        this.c.a();
        a();
        this.j = deVar.b(this.a).a(this.b);
    }

    public final void a() {
        de<ud> deVar = this.j;
        if (deVar != null) {
            deVar.d(this.a);
            this.j.c(this.b);
        }
    }

    public final void b() {
        setLayerType((this.h && this.c.c.k) ? 2 : 1, null);
    }

    public final void c() {
        b();
    }

    @MainThread
    public void d() {
        this.c.c();
        b();
    }

    @VisibleForTesting
    public void e() {
        of ofVar = this.c.f;
        if (ofVar != null) {
            ofVar.a();
        }
    }

    @Nullable
    public ud getComposition() {
        return this.k;
    }

    public long getDuration() {
        ud udVar = this.k;
        if (udVar != null) {
            return (long) udVar.a();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.c.c.f;
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.c.g;
    }

    public float getMaxFrame() {
        return this.c.c.b();
    }

    public float getMinFrame() {
        return this.c.c.c();
    }

    @Nullable
    public ee getPerformanceTracker() {
        ud udVar = this.c.b;
        if (udVar != null) {
            return udVar.a;
        }
        return null;
    }

    @FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d)
    public float getProgress() {
        return this.c.c.a();
    }

    public int getRepeatCount() {
        return this.c.c.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.c.c.getRepeatMode();
    }

    public float getScale() {
        return this.c.d;
    }

    public float getSpeed() {
        return this.c.c.c;
    }

    public boolean getUseHardwareAcceleration() {
        return this.h;
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        wd wdVar = this.c;
        if (drawable2 == wdVar) {
            super.invalidateDrawable(wdVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.g && this.f) {
            d();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        wd wdVar = this.c;
        if (wdVar.c.k) {
            wdVar.e.clear();
            wdVar.c.cancel();
            b();
            this.f = true;
        }
        e();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.getSuperState());
        String str = cVar.a;
        this.d = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.d);
        }
        int i = cVar.b;
        this.e = i;
        if (i != 0) {
            setAnimation(i);
        }
        setProgress(cVar.c);
        if (cVar.d) {
            d();
        }
        this.c.g = cVar.e;
        setRepeatMode(cVar.f);
        setRepeatCount(cVar.g);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.a = this.d;
        cVar.b = this.e;
        cVar.c = this.c.c.a();
        wd wdVar = this.c;
        ci ciVar = wdVar.c;
        cVar.d = ciVar.k;
        cVar.e = wdVar.g;
        cVar.f = ciVar.getRepeatMode();
        cVar.g = this.c.c.getRepeatCount();
        return cVar;
    }

    public void setAnimation(@RawRes int i) {
        this.e = i;
        this.d = null;
        setCompositionTask(vd.a(getContext(), i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setCompositionTask(vd.a(new JsonReader(new StringReader(str)), (String) null));
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(vd.b(getContext(), str));
    }

    public void setComposition(@NonNull ud udVar) {
        if (rd.a) {
            Log.v(l, "Set Composition \n" + udVar);
        }
        this.c.setCallback(this);
        this.k = udVar;
        wd wdVar = this.c;
        if (wdVar.b != udVar) {
            wdVar.a();
            wdVar.b = udVar;
            Rect rect = udVar.i;
            List list = Collections.EMPTY_LIST;
            fh fhVar = new fh(list, udVar, "__container", -1L, fh.a.PreComp, -1L, null, list, new ig(new bg(), new bg(), new dg(), new yf(), new ag(), new yf(), new yf()), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, fh.b.None, null);
            ud udVar2 = wdVar.b;
            wdVar.l = new dh(wdVar, fhVar, udVar2.h, udVar2);
            ci ciVar = wdVar.c;
            z = ciVar.j == null;
            ciVar.j = udVar;
            if (z) {
                ciVar.a((int) Math.max(ciVar.h, udVar.j), (int) Math.min(ciVar.i, udVar.k));
            } else {
                ciVar.a((int) udVar.j, (int) udVar.k);
            }
            ciVar.a((int) ciVar.f);
            ciVar.e = System.nanoTime();
            wdVar.c(wdVar.c.getAnimatedFraction());
            wdVar.d = wdVar.d;
            wdVar.e();
            wdVar.e();
            Iterator it = new ArrayList(wdVar.e).iterator();
            while (it.hasNext()) {
                ((wd.k) it.next()).a(udVar);
                it.remove();
            }
            wdVar.e.clear();
            udVar.a.a = wdVar.n;
            z = true;
        }
        b();
        if (getDrawable() != this.c || z) {
            setImageDrawable(null);
            setImageDrawable(this.c);
            requestLayout();
            Iterator<zd> it2 = this.i.iterator();
            while (it2.hasNext()) {
                it2.next().a(udVar);
            }
        }
    }

    public void setFontAssetDelegate(pd pdVar) {
        wd wdVar = this.c;
        wdVar.j = pdVar;
        nf nfVar = wdVar.i;
        if (nfVar != null) {
            nfVar.e = pdVar;
        }
    }

    public void setFrame(int i) {
        this.c.a(i);
    }

    public void setImageAssetDelegate(qd qdVar) {
        wd wdVar = this.c;
        wdVar.h = qdVar;
        of ofVar = wdVar.f;
        if (ofVar != null) {
            ofVar.c = qdVar;
        }
    }

    public void setImageAssetsFolder(String str) {
        this.c.g = str;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        e();
        a();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (drawable != this.c) {
            e();
        }
        a();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        e();
        a();
        super.setImageResource(i);
    }

    public void setMaxFrame(int i) {
        this.c.b(i);
    }

    public void setMaxProgress(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        this.c.a(f);
    }

    public void setMinFrame(int i) {
        this.c.c(i);
    }

    public void setMinProgress(float f) {
        this.c.b(f);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        wd wdVar = this.c;
        wdVar.n = z;
        ud udVar = wdVar.b;
        if (udVar != null) {
            udVar.a.a = z;
        }
    }

    public void setProgress(@FloatRange(from = AudioStats.AUDIO_AMPLITUDE_NONE, to = 1.0d) float f) {
        this.c.c(f);
    }

    public void setRepeatCount(int i) {
        this.c.c.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.c.c.setRepeatMode(i);
    }

    public void setScale(float f) {
        wd wdVar = this.c;
        wdVar.d = f;
        wdVar.e();
        if (getDrawable() == this.c) {
            a(null, false);
            a(this.c, false);
        }
    }

    public void setSpeed(float f) {
        this.c.c.c = f;
    }

    public void setTextDelegate(fe feVar) {
        this.c.k = feVar;
    }

    public final void a(Drawable drawable, boolean z) {
        if (z && drawable != this.c) {
            e();
        }
        a();
        super.setImageDrawable(drawable);
    }

    public void setAnimation(String str) {
        this.d = str;
        this.e = 0;
        setCompositionTask(vd.a(getContext(), str));
    }
}
