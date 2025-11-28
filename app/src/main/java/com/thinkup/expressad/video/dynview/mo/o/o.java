package com.thinkup.expressad.video.dynview.mo.o;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.thinkup.expressad.foundation.m0.m0;
import com.thinkup.expressad.foundation.m0.o0n;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.video.dynview.n;
import com.thinkup.expressad.video.dynview.on.o;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class o {
    private static volatile o m;
    private View n;
    private final String o = "ChoiceOneDrawBitBg";
    private Bitmap o0;
    private Bitmap oo;

    private o() {
    }

    public final void m() {
        if (this.n != null) {
            this.n = null;
        }
        Bitmap bitmap = this.o0;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.o0.recycle();
            this.o0 = null;
        }
        Bitmap bitmap2 = this.oo;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.oo.recycle();
        this.oo = null;
    }

    public static o o() {
        o oVar;
        if (m != null) {
            return m;
        }
        synchronized (o.class) {
            try {
                if (m == null) {
                    m = new o();
                }
                oVar = m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVar;
    }

    public final void o(Map<String, Bitmap> map, n nVar, View view) {
        if (view == null || nVar == null || map == null || map.size() == 0 || map.size() < 2 || nVar.on() == null || nVar.on().size() < 2) {
            return;
        }
        this.n = view;
        int iOo = nVar.oo();
        float fO0 = nVar.o0();
        float fN = nVar.n();
        try {
            List<o0> listOn = nVar.on();
            String strO = listOn.get(0) != null ? o0n.o(listOn.get(0).onoo()) : "";
            String strO2 = listOn.get(1) != null ? o0n.o(listOn.get(1).onoo()) : "";
            Bitmap bitmap = null;
            Bitmap bitmap2 = (TextUtils.isEmpty(strO) || !map.containsKey(strO)) ? null : map.get(strO);
            if (!TextUtils.isEmpty(strO2) && map.containsKey(strO2)) {
                bitmap = map.get(strO2);
            }
            if (bitmap2 == null || bitmap2.isRecycled() || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            o(iOo, fO0, fN, bitmap2);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private synchronized void o(final int i, final float f, final float f2, final Bitmap bitmap) throws Throwable {
        try {
            try {
            } catch (Exception e) {
                e = e;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
            try {
                com.thinkup.expressad.foundation.on.mo.o.m().execute(new Runnable() { // from class: com.thinkup.expressad.video.dynview.mo.o.o.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            Bitmap bitmapO = m0.o(bitmap);
                            Bitmap bitmapO2 = m0.o(bitmap);
                            final o.C0595o c0595oO = com.thinkup.expressad.video.dynview.on.o.o();
                            c0595oO.o(i).o(bitmapO).m(bitmapO2);
                            if (i == 2) {
                                float f3 = f;
                                float f4 = f2;
                                if (f3 > f4) {
                                    c0595oO.o(f3).m(f2);
                                } else {
                                    c0595oO.o(f4).m(f);
                                }
                            } else {
                                c0595oO.o(f).m(f2);
                            }
                            if (o.this.n != null) {
                                o.this.n.post(new Runnable() { // from class: com.thinkup.expressad.video.dynview.mo.o.o.1.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (o.this.n != null) {
                                            c0595oO.m();
                                            o.this.n.setBackgroundDrawable(c0595oO.m());
                                        }
                                    }
                                });
                            }
                        } catch (Exception e2) {
                            e2.getMessage();
                        }
                    }
                });
            } catch (Exception e2) {
                e = e2;
                e.getMessage();
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }
}
