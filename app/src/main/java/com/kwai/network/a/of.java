package com.kwai.network.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public class of {
    public static final Object e = new Object();
    public final Context a;
    public String b;

    @Nullable
    public qd c;
    public final Map<String, xd> d;

    public of(Drawable.Callback callback, String str, qd qdVar, Map<String, xd> map) {
        this.b = str;
        if (!TextUtils.isEmpty(str)) {
            if (this.b.charAt(r4.length() - 1) != '/') {
                this.b += '/';
            }
        }
        if (callback instanceof View) {
            this.a = ((View) callback).getContext();
            this.d = map;
            a(qdVar);
        } else {
            Log.w("LOTTIE", "LottieDrawable must be inside of a view for images to work.");
            this.d = new HashMap();
            this.a = null;
        }
    }

    public void a(@Nullable qd qdVar) {
        this.c = qdVar;
    }

    public final Bitmap a(String str, @Nullable Bitmap bitmap) {
        synchronized (e) {
            this.d.get(str).c = bitmap;
        }
        return bitmap;
    }

    public void a() {
        synchronized (e) {
            try {
                Iterator<Map.Entry<String, xd>> it = this.d.entrySet().iterator();
                while (it.hasNext()) {
                    xd value = it.next().getValue();
                    Bitmap bitmap = value.c;
                    if (bitmap != null) {
                        bitmap.recycle();
                        value.c = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
