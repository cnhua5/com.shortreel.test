package com.thinkup.core.common.ooo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Toast;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.thinkup.core.common.ooo.o.om;

/* loaded from: classes7.dex */
public final class mon {
    private static final Object m = new Object();
    private static TypedValue n = null;
    private static boolean o = false;

    /* renamed from: com.thinkup.core.common.ooo.mon$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ int m;
        final /* synthetic */ View n;
        final /* synthetic */ View o;

        public AnonymousClass1(View view, int i, View view2) {
            view = view;
            i = i;
            view = view2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Rect rect = new Rect();
            view.getHitRect(rect);
            int i = rect.top;
            int i2 = i;
            rect.top = i - i2;
            rect.bottom += i2;
            rect.left -= i2;
            rect.right += i2;
            view.setTouchDelegate(new TouchDelegate(rect, view));
        }
    }

    /* renamed from: com.thinkup.core.common.ooo.mon$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ float m;
        final /* synthetic */ View n;
        final /* synthetic */ View o;

        public AnonymousClass2(View view, float f, View view2) {
            view = view;
            f = f;
            view = view2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Rect rect = new Rect();
            view.getHitRect(rect);
            int iWidth = ((int) (rect.width() * (f - 1.0f))) / 2;
            int iHeight = ((int) (rect.height() * (f - 1.0f))) / 2;
            int i = rect.top;
            if (i - iHeight < 0) {
                rect.top = 0;
            } else {
                rect.top = i - iHeight;
            }
            if (rect.bottom + iHeight > view.getHeight()) {
                rect.bottom = view.getHeight();
            } else {
                rect.bottom += iHeight;
            }
            int i2 = rect.left;
            if (i2 - iWidth < 0) {
                rect.left = 0;
            } else {
                rect.left = i2 - iWidth;
            }
            if (rect.right + iWidth > view.getWidth()) {
                rect.right = view.getWidth();
            } else {
                rect.right += iWidth;
            }
            view.setTouchDelegate(new TouchDelegate(rect, view));
        }
    }

    /* renamed from: com.thinkup.core.common.ooo.mon$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ ViewGroup o;

        public AnonymousClass3(ViewGroup viewGroup) {
            viewGroup = viewGroup;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Rect rect = new Rect();
            viewGroup.getGlobalVisibleRect(rect);
            int iWidth = rect.width() * rect.height();
            DisplayMetrics displayMetrics = viewGroup.getContext().getResources().getDisplayMetrics();
            if (iWidth / (displayMetrics.widthPixels * displayMetrics.heightPixels) >= 0.8f) {
                return;
            }
            Context contextOn = com.thinkup.core.common.n.o0n.m().on();
            try {
                String string = contextOn.getString(o0o.o(contextOn, "splash_ad_container_error", "string"));
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                Toast.makeText(contextOn, string, 1).show();
            } catch (Throwable unused) {
            }
        }
    }

    private static boolean m(View view, float f) {
        if (view != null) {
            Rect rect = new Rect();
            if (view.getLocalVisibleRect(rect) && rect.top >= 0 && rect.bottom <= view.getHeight() && rect.height() > view.getHeight() * f) {
                return true;
            }
        }
        return false;
    }

    private static void o(View view, int i) {
        View view2 = (View) view.getParent();
        if (view2 != null) {
            view2.post(new Runnable() { // from class: com.thinkup.core.common.ooo.mon.1
                final /* synthetic */ int m;
                final /* synthetic */ View n;
                final /* synthetic */ View o;

                public AnonymousClass1(View view3, int i2, View view22) {
                    view = view3;
                    i = i2;
                    view = view22;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    view.getHitRect(rect);
                    int i2 = rect.top;
                    int i22 = i;
                    rect.top = i2 - i22;
                    rect.bottom += i22;
                    rect.left -= i22;
                    rect.right += i22;
                    view.setTouchDelegate(new TouchDelegate(rect, view));
                }
            });
        }
    }

    public static void o(View view, float f) {
        View view2 = (View) view.getParent();
        if (view2 != null) {
            view2.post(new Runnable() { // from class: com.thinkup.core.common.ooo.mon.2
                final /* synthetic */ float m;
                final /* synthetic */ View n;
                final /* synthetic */ View o;

                public AnonymousClass2(View view3, float f2, View view22) {
                    view = view3;
                    f = f2;
                    view = view22;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    view.getHitRect(rect);
                    int iWidth = ((int) (rect.width() * (f - 1.0f))) / 2;
                    int iHeight = ((int) (rect.height() * (f - 1.0f))) / 2;
                    int i = rect.top;
                    if (i - iHeight < 0) {
                        rect.top = 0;
                    } else {
                        rect.top = i - iHeight;
                    }
                    if (rect.bottom + iHeight > view.getHeight()) {
                        rect.bottom = view.getHeight();
                    } else {
                        rect.bottom += iHeight;
                    }
                    int i2 = rect.left;
                    if (i2 - iWidth < 0) {
                        rect.left = 0;
                    } else {
                        rect.left = i2 - iWidth;
                    }
                    if (rect.right + iWidth > view.getWidth()) {
                        rect.right = view.getWidth();
                    } else {
                        rect.right += iWidth;
                    }
                    view.setTouchDelegate(new TouchDelegate(rect, view));
                }
            });
        }
    }

    private static Path o(int i, int i2, int i3) {
        Path path = new Path();
        float f = i;
        path.moveTo(f, 0.0f);
        float f2 = i2 - i;
        path.lineTo(f2, 0.0f);
        float f3 = i2;
        path.quadTo(f3, 0.0f, f3, f);
        float f4 = i3 - i;
        path.lineTo(f3, f4);
        float f5 = i3;
        path.quadTo(f3, f5, f2, f5);
        path.lineTo(f, f5);
        path.quadTo(0.0f, f5, 0.0f, f4);
        path.lineTo(0.0f, f);
        path.quadTo(0.0f, 0.0f, f, 0.0f);
        path.close();
        return path;
    }

    public static void o(Canvas canvas, int i, int i2, int i3) {
        try {
            Paint paint = new Paint(1);
            paint.setColor(-1);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            Path path = new Path();
            float f = i3;
            path.moveTo(f, 0.0f);
            float f2 = i - i3;
            path.lineTo(f2, 0.0f);
            float f3 = i;
            path.quadTo(f3, 0.0f, f3, f);
            float f4 = i2 - i3;
            path.lineTo(f3, f4);
            float f5 = i2;
            path.quadTo(f3, f5, f2, f5);
            path.lineTo(f, f5);
            path.quadTo(0.0f, f5, 0.0f, f4);
            path.lineTo(0.0f, f);
            path.quadTo(0.0f, 0.0f, f, 0.0f);
            path.close();
            canvas2.drawPath(path, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void o(Canvas canvas, int i, int i2, RectF rectF) {
        try {
            Paint paint = new Paint(1);
            paint.setColor(-1);
            paint.setStyle(Paint.Style.FILL);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap).drawArc(rectF, 0.0f, 180.0f, true, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static int[] o(int i, int i2, float f) {
        if (f > i / i2) {
            i2 = (int) Math.ceil(r0 / f);
        } else {
            i = (int) Math.ceil(r1 * f);
        }
        return new int[]{i, i2};
    }

    public static void o(View view) {
        if (view != null) {
            try {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(view);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void o(boolean z) {
        o = z;
    }

    public static boolean o(View view, om.m mVar) {
        return o(view, mVar, 80);
    }

    public static boolean o(View view, om.m mVar, int i) {
        if (view != null && view.getParent() != null && mVar != null) {
            Object parent = view.getParent();
            if ((parent instanceof View) && mVar.o((View) parent, view, i, 0) && !o) {
                return true;
            }
        }
        return false;
    }

    public static Drawable o(@NonNull Context context, @DrawableRes int i) {
        if (context == null) {
            return null;
        }
        return context.getDrawable(i);
    }

    public static void o(View view, int i, int i2) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
        }
    }

    public static void o(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        try {
            viewGroup.postDelayed(new Runnable() { // from class: com.thinkup.core.common.ooo.mon.3
                final /* synthetic */ ViewGroup o;

                public AnonymousClass3(ViewGroup viewGroup2) {
                    viewGroup = viewGroup2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    viewGroup.getGlobalVisibleRect(rect);
                    int iWidth = rect.width() * rect.height();
                    DisplayMetrics displayMetrics = viewGroup.getContext().getResources().getDisplayMetrics();
                    if (iWidth / (displayMetrics.widthPixels * displayMetrics.heightPixels) >= 0.8f) {
                        return;
                    }
                    Context contextOn = com.thinkup.core.common.n.o0n.m().on();
                    try {
                        String string = contextOn.getString(o0o.o(contextOn, "splash_ad_container_error", "string"));
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        Toast.makeText(contextOn, string, 1).show();
                    } catch (Throwable unused) {
                    }
                }
            }, 500L);
        } catch (Throwable unused) {
        }
    }
}
