package com.thinkup.expressad.widget.o;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.InputDeviceCompat;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.om0;

/* loaded from: classes7.dex */
public final class o extends Dialog {
    private static final String o = "TUAlertDialog";
    private m m;
    private TextView n;
    private TextView o0;
    private Button om;
    private Button oo;

    public o(Context context, final m mVar) {
        super(context);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(context).inflate(mn.o(context, "thinkup_cm_alertview", "layout"), (ViewGroup) null);
        this.m = mVar;
        if (viewInflate != null) {
            setContentView(viewInflate);
            try {
                this.n = (TextView) viewInflate.findViewById(mn.o(context, "thinkup_video_common_alertview_titleview", "id"));
            } catch (Exception e) {
                e.getMessage();
            }
            try {
                this.o0 = (TextView) viewInflate.findViewById(mn.o(context, "thinkup_video_common_alertview_contentview", "id"));
                this.oo = (Button) viewInflate.findViewById(mn.o(context, "thinkup_video_common_alertview_confirm_button", "id"));
                this.om = (Button) viewInflate.findViewById(mn.o(context, "thinkup_video_common_alertview_cancel_button", "id"));
            } catch (Exception e2) {
                e2.getMessage();
            }
        }
        Button button = this.om;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.widget.o.o.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m mVar2 = mVar;
                    if (mVar2 != null) {
                        mVar2.o();
                    }
                    o.this.cancel();
                    o.this.o();
                }
            });
        }
        Button button2 = this.oo;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.widget.o.o.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m mVar2 = mVar;
                    if (mVar2 != null) {
                        mVar2.m();
                    }
                    o.this.cancel();
                    o.this.o();
                }
            });
        }
        setCanceledOnTouchOutside(false);
        setCancelable(false);
    }

    private void m(String str) {
        TextView textView = this.o0;
        if (textView != null) {
            textView.setText(str);
        }
    }

    private void n(String str) {
        Button button = this.oo;
        if (button != null) {
            button.setText(str);
        }
    }

    private void o0(String str) {
        Button button = this.om;
        if (button != null) {
            button.setText(str);
        }
    }

    private void oo() {
        Context contextOn = o0n.m().on();
        String string = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_warn", "string"));
        String string2 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_desc", "string"));
        String string3 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close", "string"));
        String string4 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_continue_to_play", "string"));
        o(string);
        m(string2);
        n(string3);
        o0(string4);
    }

    public final void o() {
        if (this.m != null) {
            this.m = null;
        }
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

    private void n() {
        Context contextOn = o0n.m().on();
        String string = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_warn", "string"));
        String string2 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_desc", "string"));
        String string3 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close", "string"));
        String string4 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_cancel_close", "string"));
        o(string);
        m(string2);
        n(string3);
        o0(string4);
    }

    private void o(String str) {
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(str);
        }
    }

    private void o0() {
        com.thinkup.expressad.om.m.o();
        com.thinkup.expressad.foundation.m.m.n().om();
        com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
        if (oVarM != null) {
            o(oVarM.ono(), oVarM.onm(), oVarM.onn(), oVarM.m00());
            return;
        }
        Context contextOn = o0n.m().on();
        String string = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_warn", "string"));
        String string2 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_desc", "string"));
        String string3 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close", "string"));
        String string4 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_continue_to_play", "string"));
        o(string);
        m(string2);
        n(string3);
        o0(string4);
    }

    public final void m() {
        try {
            Context contextOn = o0n.m().on();
            String string = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_warn", "string"));
            String string2 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_desc", "string"));
            String string3 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close", "string"));
            String string4 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_cancel_close", "string"));
            o(string);
            m(string2);
            n(string3);
            o0(string4);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void o(String str, String str2, String str3, String str4) {
        o(str);
        m(str2);
        n(str3);
        o0(str4);
    }

    private void o(int i) {
        Context contextOn = o0n.m().on();
        String string = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_warn", "string"));
        String string2 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_warn_tips", "string"));
        String string3 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_warn_close", "string"));
        String string4 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_warn_continue", "string"));
        String string5 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close", "string"));
        String string6 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_cancel", "string"));
        String string7 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_continue", "string"));
        if (i != com.thinkup.expressad.foundation.on.o.mn0m) {
            string = string2;
        }
        o(string);
        if (i != com.thinkup.expressad.foundation.on.o.mn0m) {
            string3 = string4;
        }
        m(string3);
        if (i != com.thinkup.expressad.foundation.on.o.mn0m) {
            string5 = string6;
        }
        n(string5);
        o0(string7);
    }

    public final void o(int i, String str) {
        try {
            String string = om0.m(getContext(), "TU_ConfirmTitle".concat(String.valueOf(str)), "").toString();
            String string2 = om0.m(getContext(), "TU_ConfirmContent".concat(String.valueOf(str)), "").toString();
            String string3 = om0.m(getContext(), "TU_CancelText".concat(String.valueOf(str)), "").toString();
            String string4 = om0.m(getContext(), "TU_ConfirmText".concat(String.valueOf(str)), "").toString();
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3) && TextUtils.isEmpty(string4)) {
                Context contextOn = o0n.m().on();
                String string5 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_warn", "string"));
                String string6 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_warn_tips", "string"));
                String string7 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_warn_close", "string"));
                String string8 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_warn_continue", "string"));
                String string9 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close", "string"));
                String string10 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_cancel", "string"));
                String string11 = contextOn.getString(mn.o(getContext(), "thinkup_cm_dialog_alert_confim_close_continue", "string"));
                if (i != com.thinkup.expressad.foundation.on.o.mn0m) {
                    string5 = string6;
                }
                o(string5);
                if (i != com.thinkup.expressad.foundation.on.o.mn0m) {
                    string7 = string8;
                }
                m(string7);
                if (i != com.thinkup.expressad.foundation.on.o.mn0m) {
                    string9 = string10;
                }
                n(string9);
                o0(string11);
                return;
            }
            o(string, string2, string3, string4);
        } catch (Exception e) {
            e.getMessage();
        }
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
}
