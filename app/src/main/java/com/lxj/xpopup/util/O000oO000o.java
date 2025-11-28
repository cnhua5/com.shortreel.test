package com.lxj.xpopup.util;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.provider.Settings;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BubbleAttachPopupView;
import com.lxj.xpopup.core.PositionPopupView;
import com.lxj.xpopup.impl.FullScreenPopupView;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import p311ooOO0ooOO0.O0OOoO0OOo;

/* renamed from: com.lxj.xpopup.util.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class O000oO000o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int f13602oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int f13603oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final char[] f13601oOoOoOoO = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final char[] f13600oOOoooOOoo = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: com.lxj.xpopup.util.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements Runnable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ BasePopupView f13604oOOoooOOoo;

        public oOooOoOooO(BasePopupView basePopupView) {
            this.f13604oOOoooOOoo = basePopupView;
        }

        @Override // java.lang.Runnable
        public void run() {
            O000oO000o.m12076Oo0OoOo0Oo(O000oO000o.f13603oOooooOooo, this.f13604oOOoooOOoo);
        }
    }

    /* renamed from: com.lxj.xpopup.util.O000oŠO000o͗Š$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class RunnableC5479oOooooOooo implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ Object f13605O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ Context f13606oOOoooOOoo;

        public RunnableC5479oOooooOooo(O0OOoO0OOo o0OOoO0OOo, Context context, Object obj) {
            this.f13606oOOoooOOoo = context;
            this.f13605O000oO000o = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw null;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m12056O000oO000o(final ViewGroup viewGroup, final int i, final int i2, final int i3, final int i4, final Runnable runnable) {
        viewGroup.post(new Runnable() { // from class: com.lxj.xpopup.util.oOoOŞoOoO๓Ş
            @Override // java.lang.Runnable
            public final void run() {
                O000oO000o.m12086oOooooOooo(viewGroup, i, i3, i2, i4, runnable);
            }
        });
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static Activity m12057O00ooO00oo(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static BitmapDrawable m12058O0O0oO0O0o(Context context, int i, int i2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, m12062O0o00O0o00(context, 1.5f), Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColor(i2);
        canvas.drawRect(0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), paint);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
        bitmapDrawable.setGravity(80);
        return bitmapDrawable;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static Drawable m12059O0OOoO0OOo(int i, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(f);
        return gradientDrawable;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static Drawable m12060O0Oo0O0Oo0(int i, float f, float f2, float f3, float f4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
        return gradientDrawable;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static StateListDrawable m12061O0OooO0Ooo(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_focused}, drawable2);
        stateListDrawable.addState(new int[0], drawable);
        return stateListDrawable;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static int m12062O0o00O0o00(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static void m12063O0o0OO0o0O(ArrayList arrayList, ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof EditText) && childAt.getVisibility() == 0) {
                arrayList.add((EditText) childAt);
            } else if (childAt instanceof ViewGroup) {
                m12063O0o0OO0o0O(arrayList, (ViewGroup) childAt);
            }
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static int m12064O0o0oO0o0o(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        return point.y;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static int m12065O0oO0O0oO0(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        return point.x;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static int m12066O0oOOO0oOO(Window window) {
        View decorView;
        if (window == null || (decorView = window.getDecorView()) == null) {
            return 0;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int iAbs = Math.abs(decorView.getBottom() - rect.bottom);
        if (iAbs > m12067O0oOoO0oOo(window)) {
            return iAbs - f13602oOooOoOooO;
        }
        f13602oOooOoOooO = iAbs;
        return 0;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static int m12067O0oOoO0oOo(Window window) {
        if (!m12073OOoOOOoO(window)) {
            return 0;
        }
        if (window != null) {
            View viewFindViewById = window.findViewById(R.id.navigationBarBackground);
            if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
                return viewFindViewById.getHeight();
            }
            return 0;
        }
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static int m12068O0oo0O0oo0(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return point.y;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static boolean m12069O0oooO0ooo(View view) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke;
        Field declaredField;
        try {
            Method declaredMethod = Class.forName("android.view.View").getDeclaredMethod("getListenerInfo", null);
            if (!declaredMethod.isAccessible()) {
                declaredMethod.setAccessible(true);
            }
            objInvoke = declaredMethod.invoke(view, null);
            declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnKeyListener");
            if (!declaredField.isAccessible()) {
                declaredField.setAccessible(true);
            }
        } catch (Exception unused) {
        }
        return declaredField.get(objInvoke) != null;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static int m12070O0ooO0oo(Window window) {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static boolean m12071OOOoOOOo(float f, float f2, Rect rect) {
        return f >= ((float) rect.left) && f <= ((float) rect.right) && f2 >= ((float) rect.top) && f2 <= ((float) rect.bottom);
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static boolean m12072OOo0OOo0(Context context) {
        return TextUtils.getLayoutDirectionFromLocale(context.getResources().getConfiguration().getLocales().get(0)) == 1;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static boolean m12073OOoOOOoO(Window window) {
        ViewGroup viewGroup;
        boolean z;
        if (window == null || (viewGroup = (ViewGroup) window.getDecorView()) == null) {
            return false;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            int id = childAt.getId();
            if (id != -1) {
                try {
                    if ("navigationBarBackground".equals(window.getContext().getResources().getResourceEntryName(id)) && childAt.getVisibility() == 0) {
                        z = true;
                        break;
                    }
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        z = false;
        if (!z) {
            return z;
        }
        if (AbstractC5481oOooOoOooO.m12121O0OooO0Ooo() && Build.VERSION.SDK_INT < 29) {
            try {
                return Settings.Global.getInt(window.getContext().getContentResolver(), "navigationbar_hide_bar_enabled") == 0;
            } catch (Exception unused2) {
            }
        }
        return (viewGroup.getSystemUiVisibility() & 2) == 0;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static void m12074Oo00oOo00o(BasePopupView basePopupView) {
        if ((basePopupView instanceof PositionPopupView) || (basePopupView instanceof AttachPopupView) || (basePopupView instanceof BubbleAttachPopupView)) {
            return;
        }
        if ((basePopupView instanceof FullScreenPopupView) && basePopupView.getPopupContentView().hasTransientState()) {
            return;
        }
        basePopupView.getPopupContentView().animate().translationY(0.0f).setInterpolator(new LinearInterpolator()).setDuration(100L).start();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static void m12075Oo0OOOo0OO(int i, BasePopupView basePopupView) {
        f13603oOooooOooo = i;
        basePopupView.post(new oOooOoOooO(basePopupView));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0  */
    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m12076Oo0OoOo0Oo(int r7, com.lxj.xpopup.core.BasePopupView r8) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.util.O000oO000o.m12076Oo0OoOo0Oo(int, com.lxj.xpopup.core.BasePopupView):void");
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public static Bitmap m12077Oo0o0Oo0o0(Context context, Bitmap bitmap, float f, boolean z) throws Throwable {
        RenderScript renderScriptCreate;
        if (!z) {
            bitmap = bitmap.copy(bitmap.getConfig(), true);
        }
        try {
            renderScriptCreate = RenderScript.create(context);
            try {
                renderScriptCreate.setMessageHandler(new RenderScript.RSMessageHandler());
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
                ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                scriptIntrinsicBlurCreate.setRadius(f);
                scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
                allocationCreateTyped.copyTo(bitmap);
                renderScriptCreate.destroy();
                return bitmap;
            } catch (Throwable th) {
                th = th;
                if (renderScriptCreate != null) {
                    renderScriptCreate.destroy();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            renderScriptCreate = null;
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static void m12078Oo0oOOo0oO(Context context, O0OOoO0OOo o0OOoO0OOo, Object obj) {
        Executors.newSingleThreadExecutor().execute(new RunnableC5479oOooooOooo(o0OOoO0OOo, context, obj));
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public static void m12079OoO0OOoO0O(View view, int i, int i2) {
        if (i > 0 || i2 > 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (i > 0) {
                layoutParams.width = i;
            }
            if (i2 > 0) {
                layoutParams.height = i2;
            }
            view.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public static void m12080OoO0oOoO0o(View view, boolean z) {
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public static void m12081OoO0OoO0(EditText editText, int i) {
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public static Bitmap m12082OoOO0OoOO0(View view, int i, int i2) {
        Bitmap bitmapCreateBitmap;
        if (view == null) {
            return null;
        }
        boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
        boolean zWillNotCacheDrawing = view.willNotCacheDrawing();
        view.setDrawingCacheEnabled(true);
        view.setWillNotCacheDrawing(false);
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache == null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.buildDrawingCache();
            Bitmap drawingCache2 = view.getDrawingCache();
            if (drawingCache2 != null) {
                int width = drawingCache2.getWidth();
                if (i <= 0) {
                    i = drawingCache2.getHeight();
                }
                bitmapCreateBitmap = Bitmap.createBitmap(drawingCache2, 0, 0, width, i);
            } else {
                int measuredWidth = view.getMeasuredWidth();
                if (i <= 0) {
                    i = view.getMeasuredHeight();
                }
                bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, i, Bitmap.Config.ARGB_8888);
                view.draw(new Canvas(bitmapCreateBitmap));
            }
        } else {
            int width2 = drawingCache.getWidth();
            if (i <= 0) {
                i = drawingCache.getHeight();
            }
            bitmapCreateBitmap = Bitmap.createBitmap(drawingCache, 0, 0, width2, i);
        }
        view.destroyDrawingCache();
        view.setWillNotCacheDrawing(zWillNotCacheDrawing);
        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, view.getMeasuredWidth() / i2, view.getMeasuredHeight() / i2, true);
        if (!bitmapCreateBitmap.isRecycled() && bitmapCreateBitmap != bitmapCreateScaledBitmap) {
            bitmapCreateBitmap.recycle();
        }
        return bitmapCreateScaledBitmap;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m12085oOooOoOooO(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m12086oOooooOooo(ViewGroup viewGroup, int i, int i2, int i3, int i4, final Runnable runnable) {
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
        int measuredWidth = viewGroup.getMeasuredWidth();
        if (i > 0) {
            if (measuredWidth > i) {
                layoutParams.width = Math.min(measuredWidth, i);
            }
            if (layoutParams2.width == -1) {
                int iMin = Math.min(measuredWidth, i);
                layoutParams2.width = iMin;
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    layoutParams2.width = (iMin - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
                }
            }
            if (i2 > 0) {
                layoutParams.width = Math.min(i2, i);
                layoutParams2.width = Math.min(i2, i);
            }
        } else if (i2 > 0) {
            layoutParams.width = i2;
            layoutParams2.width = i2;
        }
        if (i3 > 0) {
            int measuredHeight = viewGroup.getMeasuredHeight();
            if (measuredHeight > i3) {
                layoutParams.height = Math.min(measuredHeight, i3);
            }
            if (i4 > 0) {
                layoutParams.height = Math.min(i4, i3);
                layoutParams2.height = Math.min(i4, i3);
            }
        } else if (i4 > 0) {
            layoutParams.height = i4;
            layoutParams2.height = i4;
        }
        childAt.setLayoutParams(layoutParams2);
        viewGroup.setLayoutParams(layoutParams);
        viewGroup.post(new Runnable() { // from class: com.lxj.xpopup.util.oOOooşoOOooವş
            @Override // java.lang.Runnable
            public final void run() {
                O000oO000o.m12085oOooOoOooO(runnable);
            }
        });
    }
}
