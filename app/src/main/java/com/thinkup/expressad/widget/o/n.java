package com.thinkup.expressad.widget.o;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.InputDeviceCompat;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.oom;

/* loaded from: classes7.dex */
public final class n extends Dialog {
    private static final String o = "TUFeedBackDialog";
    private m m;
    private int m0;
    private TextView n;
    private LinearLayout o0;
    private Button om;
    private int on;
    private Button oo;

    /* renamed from: com.thinkup.expressad.widget.o.n$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (n.this.m != null) {
                n.this.m.o();
            }
            n.this.dismiss();
        }
    }

    /* renamed from: com.thinkup.expressad.widget.o.n$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (n.this.m != null) {
                n.this.m.m();
            }
            n.this.dismiss();
        }
    }

    /* renamed from: com.thinkup.expressad.widget.o.n$3 */
    public class AnonymousClass3 implements DialogInterface.OnCancelListener {
        public AnonymousClass3() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            if (n.this.m != null) {
                n.this.m.m();
            }
        }
    }

    public n(Context context, m mVar) {
        super(context);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(context).inflate(mn.o(context, "thinkup_cm_feedbackview", "layout"), (ViewGroup) null);
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        if (getContext().getResources().getConfiguration().orientation == 1) {
            this.m0 = displayMetrics.widthPixels;
            this.on = displayMetrics.heightPixels;
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = (int) (this.on * 0.8f);
            attributes.gravity = 80;
            getWindow().setAttributes(attributes);
        } else {
            this.m0 = displayMetrics.heightPixels;
            this.on = displayMetrics.widthPixels;
            WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
            attributes2.width = (int) (this.on * 0.5f);
            attributes2.height = -1;
            attributes2.gravity = 17;
            getWindow().setAttributes(attributes2);
        }
        this.m = mVar;
        if (viewInflate != null) {
            setContentView(viewInflate);
            try {
                this.n = (TextView) viewInflate.findViewById(mn.o(context, "thinkup_video_common_alertview_titleview", "id"));
            } catch (Exception e) {
                e.getMessage();
            }
            try {
                this.o0 = (LinearLayout) viewInflate.findViewById(mn.o(context, "thinkup_video_common_alertview_contentview", "id"));
                this.oo = (Button) viewInflate.findViewById(mn.o(context, "thinkup_video_common_alertview_confirm_button", "id"));
                this.om = (Button) viewInflate.findViewById(mn.o(context, "thinkup_video_common_alertview_cancel_button", "id"));
            } catch (Exception e2) {
                e2.getMessage();
            }
        }
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        Button button = this.om;
        if (button != null) {
            button.setOnClickListener(new AnonymousClass1());
        }
        Button button2 = this.oo;
        if (button2 != null) {
            button2.setOnClickListener(new AnonymousClass2());
        }
        setOnCancelListener(new AnonymousClass3());
    }

    private void m() {
        if (this.m != null) {
            this.m = null;
        }
    }

    private m n() {
        return this.m;
    }

    private void o0() {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        if (getContext().getResources().getConfiguration().orientation != 1) {
            this.m0 = displayMetrics.heightPixels;
            this.on = displayMetrics.widthPixels;
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = (int) (this.on * 0.5f);
            attributes.height = -1;
            attributes.gravity = 17;
            getWindow().setAttributes(attributes);
            return;
        }
        this.m0 = displayMetrics.widthPixels;
        this.on = displayMetrics.heightPixels;
        WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
        attributes2.width = -1;
        attributes2.height = (int) (this.on * 0.8f);
        attributes2.gravity = 80;
        getWindow().setAttributes(attributes2);
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        try {
            getWindow().setFlags(8, 8);
            super.show();
            Window window = getWindow();
            if (window != null) {
                window.setFlags(1024, 1024);
                int i = Build.VERSION.SDK_INT;
                window.addFlags(67108864);
                window.getDecorView().setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);
                if (i >= 28) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    if (i >= 30) {
                        attributes.layoutInDisplayCutoutMode = 3;
                    } else {
                        attributes.layoutInDisplayCutoutMode = 1;
                    }
                    window.setAttributes(attributes);
                }
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setLayout(-1, -1);
                window.setGravity(17);
            }
            getWindow().clearFlags(8);
        } catch (Exception e) {
            e.getMessage();
            super.show();
        }
    }

    private void o() {
        Button button = this.om;
        if (button != null) {
            button.setOnClickListener(new AnonymousClass1());
        }
        Button button2 = this.oo;
        if (button2 != null) {
            button2.setOnClickListener(new AnonymousClass2());
        }
        setOnCancelListener(new AnonymousClass3());
    }

    public final void n(String str) {
        Button button = this.om;
        if (button != null) {
            button.setText(str);
        }
    }

    public final void m(String str) {
        Button button = this.oo;
        if (button != null) {
            button.setText(str);
        }
    }

    public final void o(boolean z) {
        Button button = this.om;
        if (button != null) {
            button.setClickable(z);
        }
    }

    public final void o(m mVar) {
        this.m = mVar;
    }

    public final void o(String str) {
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void o(ViewGroup viewGroup) {
        LinearLayout linearLayout = this.o0;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewGroup);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.leftMargin = oom.m(o0n.m().on(), 38.0f);
            layoutParams.rightMargin = oom.m(o0n.m().on(), 38.0f);
            layoutParams.topMargin = oom.m(o0n.m().on(), 20.0f);
            layoutParams.bottomMargin = oom.m(o0n.m().on(), 24.0f);
            this.o0.addView(viewGroup, layoutParams);
        }
    }

    private void o(String str, ViewGroup viewGroup, String str2, String str3) {
        o(str);
        o(viewGroup);
        m(str2);
        n(str3);
    }

    private static void o(Window window) {
        if (window != null) {
            window.setFlags(1024, 1024);
            int i = Build.VERSION.SDK_INT;
            window.addFlags(67108864);
            window.getDecorView().setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);
            if (i >= 28) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (i >= 30) {
                    attributes.layoutInDisplayCutoutMode = 3;
                } else {
                    attributes.layoutInDisplayCutoutMode = 1;
                }
                window.setAttributes(attributes);
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
            window.setGravity(17);
        }
    }

    private static boolean o(Context context) {
        return context.getResources().getConfiguration().orientation == 1;
    }
}
