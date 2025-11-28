package com.kwai.network.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;

/* loaded from: classes6.dex */
public class eh extends ch {
    public final Paint w;
    public final Rect x;
    public final Rect y;

    @Nullable
    public xe<ColorFilter, ColorFilter> z;

    public eh(wd wdVar, fh fhVar) {
        super(wdVar, fhVar);
        this.w = new Paint(3);
        this.x = new Rect();
        this.y = new Rect();
    }

    @Override // com.kwai.network.a.ch, com.kwai.network.a.uf
    public <T> void a(T t, @Nullable hi<T> hiVar) {
        this.u.a(t, hiVar);
        if (t == ae.x) {
            this.z = hiVar == null ? null : new mf(hiVar);
        }
    }

    @Override // com.kwai.network.a.ch
    public void b(@NonNull Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmapG = g();
        if (bitmapG == null || bitmapG.isRecycled()) {
            return;
        }
        float fA = ei.a();
        this.w.setAlpha(i);
        xe<ColorFilter, ColorFilter> xeVar = this.z;
        if (xeVar != null) {
            this.w.setColorFilter(xeVar.f());
        }
        canvas.save();
        canvas.concat(matrix);
        this.x.set(0, 0, bitmapG.getWidth(), bitmapG.getHeight());
        this.y.set(0, 0, (int) (bitmapG.getWidth() * fA), (int) (bitmapG.getHeight() * fA));
        canvas.drawBitmap(bitmapG, this.x, this.y, this.w);
        canvas.restore();
    }

    @Nullable
    public final Bitmap g() {
        of ofVar;
        xd xdVar;
        String str;
        Bitmap bitmapDecodeStream;
        String str2 = this.o.g;
        wd wdVar = this.n;
        if (wdVar.getCallback() == null) {
            ofVar = null;
        } else {
            of ofVar2 = wdVar.f;
            if (ofVar2 != null) {
                Drawable.Callback callback = wdVar.getCallback();
                Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
                if ((context != null || ofVar2.a != null) && !ofVar2.a.equals(context)) {
                    wdVar.f.a();
                    wdVar.f = null;
                }
            }
            if (wdVar.f == null) {
                wdVar.f = new of(wdVar.getCallback(), wdVar.g, wdVar.h, wdVar.b.d);
            }
            ofVar = wdVar.f;
        }
        if (ofVar == null || (xdVar = ofVar.d.get(str2)) == null) {
            return null;
        }
        Bitmap bitmap = xdVar.c;
        if (bitmap != null) {
            return bitmap;
        }
        qd qdVar = ofVar.c;
        if (qdVar != null) {
            Bitmap bitmapA = qdVar.a(xdVar);
            if (bitmapA != null) {
                ofVar.a(str2, bitmapA);
            }
            return bitmapA;
        }
        String str3 = xdVar.b;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (str3.startsWith("data:") && str3.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                bitmapDecodeStream = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                return ofVar.a(str2, bitmapDecodeStream);
            } catch (IllegalArgumentException e) {
                e = e;
                str = "data URL did not have correct base64 format.";
                Log.w("LOTTIE", str, e);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(ofVar.b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            bitmapDecodeStream = BitmapFactory.decodeStream(ofVar.a.getAssets().open(ofVar.b + str3), null, options);
            return ofVar.a(str2, bitmapDecodeStream);
        } catch (IOException e2) {
            e = e2;
            str = "Unable to open asset.";
            Log.w("LOTTIE", str, e);
            return null;
        }
        return null;
    }

    @Override // com.kwai.network.a.ch, com.kwai.network.a.je
    public void a(RectF rectF, Matrix matrix) {
        this.m.set(matrix);
        this.m.preConcat(this.u.a());
        if (g() != null) {
            rectF.set(rectF.left, rectF.top, Math.min(rectF.right, r6.getWidth()), Math.min(rectF.bottom, r6.getHeight()));
            this.m.mapRect(rectF);
        }
    }
}
