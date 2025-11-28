package com.thinkup.expressad.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.OrientationEventListener;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.core.view.InputDeviceCompat;
import com.thinkup.expressad.foundation.om.m;

/* loaded from: classes7.dex */
public abstract class TUBaseActivity extends Activity {
    private static final String o = "TUBaseActivity";
    private OrientationEventListener m;
    private Display n;
    private int o0 = -1;

    /* renamed from: com.thinkup.expressad.activity.TUBaseActivity$2, reason: invalid class name */
    public class AnonymousClass2 extends OrientationEventListener {
        public AnonymousClass2(Context context) {
            super(context, 1);
        }

        @Override // android.view.OrientationEventListener
        public final void onOrientationChanged(int i) {
            int iN = TUBaseActivity.this.n();
            if (iN < 0) {
                iN = 0;
            }
            if (iN == 1 && TUBaseActivity.this.o0 != 1) {
                TUBaseActivity.this.o0 = 1;
                TUBaseActivity.this.o();
                return;
            }
            if (iN == 3 && TUBaseActivity.this.o0 != 2) {
                TUBaseActivity.this.o0 = 2;
                TUBaseActivity.this.o();
            } else if (iN == 0 && TUBaseActivity.this.o0 != 3) {
                TUBaseActivity.this.o0 = 3;
                TUBaseActivity.this.o();
            } else {
                if (iN != 2 || TUBaseActivity.this.o0 == 4) {
                    return;
                }
                TUBaseActivity.this.o0 = 4;
                TUBaseActivity.this.o();
            }
        }
    }

    private void o0() {
        try {
            getWindow().addFlags(67108864);
            getWindow().getDecorView().setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void oo() {
        try {
            finish();
        } catch (Throwable unused) {
        }
    }

    public abstract void o(int i, int i2, int i3, int i4, int i5);

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            getWindow().addFlags(512);
            o0();
            n();
            Window window = getWindow();
            if (window == null || (i = Build.VERSION.SDK_INT) < 28) {
                return;
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (i >= 30) {
                attributes.layoutInDisplayCutoutMode = 3;
            } else {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        OrientationEventListener orientationEventListener = this.m;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
            this.m = null;
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                try {
                    super.onResume();
                } catch (Throwable unused) {
                    finish();
                }
            } catch (Throwable unused2) {
            }
        } else {
            super.onResume();
        }
        if (m.n) {
            return;
        }
        o();
        o0();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        o0();
    }

    private void m() {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        this.m = anonymousClass2;
        if (anonymousClass2.canDetectOrientation()) {
            this.m.enable();
        } else {
            this.m.disable();
            this.m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int n() {
        if (this.n == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.n = getDisplay();
            } else {
                this.n = ((WindowManager) getSystemService("window")).getDefaultDisplay();
            }
        }
        Display display = this.n;
        if (display == null) {
            return -1;
        }
        try {
            return display.getRotation();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final void o() {
        getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.thinkup.expressad.activity.TUBaseActivity.1
            @Override // java.lang.Runnable
            public final void run() {
                int safeInsetRight;
                int safeInsetTop;
                int i;
                DisplayCutout displayCutout;
                try {
                    int i2 = Build.VERSION.SDK_INT;
                    WindowInsets rootWindowInsets = TUBaseActivity.this.getWindow().getDecorView().getRootWindowInsets();
                    int i3 = -1;
                    int i4 = 0;
                    if (rootWindowInsets == null || i2 < 28 || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) {
                        safeInsetRight = 0;
                        safeInsetTop = 0;
                        i = 0;
                    } else {
                        int safeInsetLeft = displayCutout.getSafeInsetLeft();
                        safeInsetRight = displayCutout.getSafeInsetRight();
                        safeInsetTop = displayCutout.getSafeInsetTop();
                        int safeInsetBottom = displayCutout.getSafeInsetBottom();
                        int iN = TUBaseActivity.this.n();
                        if (TUBaseActivity.this.o0 == -1) {
                            TUBaseActivity.this.o0 = iN == 0 ? 3 : iN == 1 ? 1 : iN == 2 ? 4 : iN == 3 ? 2 : -1;
                            int unused = TUBaseActivity.this.o0;
                        }
                        if (iN != 0) {
                            if (iN == 1) {
                                i3 = 90;
                            } else if (iN == 2) {
                                i3 = 180;
                            } else if (iN == 3) {
                                i3 = 270;
                            }
                            i = safeInsetBottom;
                        } else {
                            i = safeInsetBottom;
                            i3 = 0;
                        }
                        i4 = safeInsetLeft;
                    }
                    TUBaseActivity.this.o(i3, i4, safeInsetRight, safeInsetTop, i);
                    if (TUBaseActivity.this.m == null) {
                        TUBaseActivity.o0(TUBaseActivity.this);
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }, 500L);
    }

    public static /* synthetic */ void o0(TUBaseActivity tUBaseActivity) {
        AnonymousClass2 anonymousClass2 = tUBaseActivity.new AnonymousClass2(tUBaseActivity);
        tUBaseActivity.m = anonymousClass2;
        if (anonymousClass2.canDetectOrientation()) {
            tUBaseActivity.m.enable();
        } else {
            tUBaseActivity.m.disable();
            tUBaseActivity.m = null;
        }
    }
}
