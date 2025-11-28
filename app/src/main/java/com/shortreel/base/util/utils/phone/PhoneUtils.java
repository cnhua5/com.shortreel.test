package com.shortreel.base.util.utils.phone;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import com.shortreel.drama.work.CoreApplication;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002-.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010!\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010$\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\"\u0010*\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0016\u0010,\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006/"}, d2 = {"Lcom/shortreel/base/util/utils/phone/PhoneUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "O00ooťO00ooӂť", "(Landroid/content/Context;)I", "O000oŠO000o͗Š", "Landroid/app/Activity;", "O0OOoŨO0OOoચŨ", "(Landroid/app/Activity;)I", "O0O0oŦO0O0oࢼŦ", "", "oOoOŞoOoO๓Ş", "(Landroid/app/Activity;)V", "O0Oo0ũO0Oo0ಒũ", "(Landroid/content/Context;)V", "", "dpValue", "oOooOęoOooOၑę", "(F)I", "oOoooĚoOoooюĚ", "(Landroid/content/Context;F)I", "Landroid/content/res/Resources;", "oOOooşoOOooವş", "(Landroid/content/Context;)Landroid/content/res/Resources;", "I", "getWIDTH", "()I", "setWIDTH", "(I)V", "WIDTH", "getHEIGHT", "setHEIGHT", "HEIGHT", "F", "getDENSITY", "()F", "setDENSITY", "(F)V", "DENSITY", "activityContentWidth", "activityContentHeight", "PrintScreenThread", "ScreenCallBack", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PhoneUtils {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public static int activityContentWidth;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public static int activityContentHeight;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public static float DENSITY;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public static int HEIGHT;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final PhoneUtils f13902oOooOoOooO = new PhoneUtils();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public static int WIDTH;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/shortreel/base/util/utils/phone/PhoneUtils$PrintScreenThread;", "Ljava/lang/Runnable;", "", "run", "()V", "Landroid/view/View;", "oOOooşoOOooವş", "Landroid/view/View;", "rootView", "Lcom/shortreel/base/util/utils/phone/PhoneUtils$ScreenCallBack;", "O000oŠO000o͗Š", "Lcom/shortreel/base/util/utils/phone/PhoneUtils$ScreenCallBack;", "callable", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PrintScreenThread implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
        public final ScreenCallBack callable;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
        public final View rootView;

        @Override // java.lang.Runnable
        public void run() {
            if (this.rootView.isHardwareAccelerated()) {
                this.rootView.setLayerType(1, null);
            }
            this.rootView.setDrawingCacheEnabled(true);
            this.rootView.setDrawingCacheBackgroundColor(-1);
            this.rootView.buildDrawingCache();
            this.callable.m12282oOooOoOooO(this.rootView.getDrawingCache());
            this.rootView.setDrawingCacheEnabled(false);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/shortreel/base/util/utils/phone/PhoneUtils$ScreenCallBack;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "oOooOęoOooOၑę", "(Landroid/graphics/Bitmap;)V", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ScreenCallBack {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void m12282oOooOoOooO(Bitmap bitmap);
    }

    private PhoneUtils() {
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final int m12273O000oO000o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f13902oOooOoOooO.m12279O0Oo0O0Oo0(context);
        return HEIGHT;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final int m12274O00ooO00oo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f13902oOooOoOooO.m12279O0Oo0O0Oo0(context);
        return WIDTH;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final int m12275O0O0oO0O0o(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (activityContentHeight == 0) {
            f13902oOooOoOooO.m12281oOoOoOoO(context);
        }
        return activityContentHeight;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final int m12276O0OOoO0OOo(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (activityContentWidth == 0) {
            f13902oOooOoOooO.m12281oOoOoOoO(context);
        }
        return activityContentWidth;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final int m12277oOooOoOooO(float dpValue) {
        return m12278oOooooOooo(null, dpValue);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final int m12278oOooooOooo(Context context, float dpValue) {
        return (int) ((dpValue * (f13902oOooOoOooO.m12280oOOoooOOoo(context).getDisplayMetrics().densityDpi / 160)) + 0.5f);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m12279O0Oo0O0Oo0(Context context) {
        if (WIDTH <= 0 || HEIGHT <= 0) {
            DENSITY = context.getResources().getDisplayMetrics().density;
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            HEIGHT = point.y;
            WIDTH = point.x;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Resources m12280oOOoooOOoo(Context context) {
        if (context == null) {
            Resources resources = CoreApplication.get().getResources();
            Intrinsics.checkNotNull(resources);
            return resources;
        }
        Resources resources2 = context.getResources();
        Intrinsics.checkNotNull(resources2);
        return resources2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m12281oOoOoOoO(Activity context) {
        Display defaultDisplay = context.getWindow().getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        activityContentWidth = point.x;
        activityContentHeight = point.y;
    }
}
