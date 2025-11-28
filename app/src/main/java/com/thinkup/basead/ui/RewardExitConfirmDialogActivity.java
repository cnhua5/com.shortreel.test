package com.thinkup.basead.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class RewardExitConfirmDialogActivity extends Activity {
    public static final int m = 2;
    private static Runnable n = null;
    public static final int o = 1;
    private static String o0 = null;
    private static int oo = 1;
    private Dialog om;

    /* renamed from: com.thinkup.basead.ui.RewardExitConfirmDialogActivity$1, reason: invalid class name */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RewardExitConfirmDialogActivity.this.finish();
            if (RewardExitConfirmDialogActivity.n != null) {
                RewardExitConfirmDialogActivity.n.run();
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.RewardExitConfirmDialogActivity$2, reason: invalid class name */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RewardExitConfirmDialogActivity.this.finish();
        }
    }

    private void m() {
        try {
            View viewInflate = LayoutInflater.from(this).inflate(o0o.o(this, "myoffer_confirm_dialog", "layout"), (ViewGroup) null, false);
            TextView textView = (TextView) viewInflate.findViewById(o0o.o(this, "myoffer_confirm_msg", "id"));
            TextView textView2 = (TextView) viewInflate.findViewById(o0o.o(this, "myoffer_confirm_give_up", "id"));
            TextView textView3 = (TextView) viewInflate.findViewById(o0o.o(this, "myoffer_confirm_continue", "id"));
            textView2.setText(getResources().getString(o0o.o(this, "myoffer_reward_exit_confirm_give_up", "string")));
            if (oo != 2) {
                textView.setText(getResources().getString(o0o.o(this, "myoffer_reward_exit_confirm_msg", "string"), o0));
                textView3.setText(getResources().getString(o0o.o(this, "myoffer_reward_exit_confirm_continue", "string")));
            } else {
                textView.setText(getResources().getString(o0o.o(this, "myoffer_anim_reward_exit_confirm_msg", "string"), o0));
                textView3.setText(getResources().getString(o0o.o(this, "myoffer_anim_reward_exit_confirm_continue", "string")));
            }
            textView2.setOnClickListener(new AnonymousClass1());
            textView3.setOnClickListener(new AnonymousClass2());
            Dialog dialog = new Dialog(this, o0o.o(this, "style_full_screen_translucent_dialog", "style"));
            this.om = dialog;
            dialog.setContentView(viewInflate);
            this.om.setCancelable(false);
            this.om.show();
        } catch (Throwable unused) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            View viewInflate = LayoutInflater.from(this).inflate(o0o.o(this, "myoffer_confirm_dialog", "layout"), (ViewGroup) null, false);
            TextView textView = (TextView) viewInflate.findViewById(o0o.o(this, "myoffer_confirm_msg", "id"));
            TextView textView2 = (TextView) viewInflate.findViewById(o0o.o(this, "myoffer_confirm_give_up", "id"));
            TextView textView3 = (TextView) viewInflate.findViewById(o0o.o(this, "myoffer_confirm_continue", "id"));
            textView2.setText(getResources().getString(o0o.o(this, "myoffer_reward_exit_confirm_give_up", "string")));
            if (oo != 2) {
                textView.setText(getResources().getString(o0o.o(this, "myoffer_reward_exit_confirm_msg", "string"), o0));
                textView3.setText(getResources().getString(o0o.o(this, "myoffer_reward_exit_confirm_continue", "string")));
            } else {
                textView.setText(getResources().getString(o0o.o(this, "myoffer_anim_reward_exit_confirm_msg", "string"), o0));
                textView3.setText(getResources().getString(o0o.o(this, "myoffer_anim_reward_exit_confirm_continue", "string")));
            }
            textView2.setOnClickListener(new AnonymousClass1());
            textView3.setOnClickListener(new AnonymousClass2());
            Dialog dialog = new Dialog(this, o0o.o(this, "style_full_screen_translucent_dialog", "style"));
            this.om = dialog;
            dialog.setContentView(viewInflate);
            this.om.setCancelable(false);
            this.om.show();
        } catch (Throwable unused) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        Dialog dialog = this.om;
        if (dialog != null) {
            dialog.dismiss();
            this.om = null;
        }
        n = null;
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (4 == i) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void o(Context context, String str, Runnable runnable, int i) {
        o0 = str;
        n = runnable;
        oo = i;
        Intent intent = new Intent(context, (Class<?>) RewardExitConfirmDialogActivity.class);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }
}
