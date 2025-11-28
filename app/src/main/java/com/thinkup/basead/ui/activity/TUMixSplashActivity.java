package com.thinkup.basead.ui.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.FrameLayout;
import com.thinkup.basead.ui.BaseATActivity;
import com.thinkup.core.basead.m.o;
import com.thinkup.core.basead.o;
import com.thinkup.core.common.mn.om.o.o;
import com.thinkup.core.common.n.o0n;

/* loaded from: classes7.dex */
public class TUMixSplashActivity extends BaseATActivity {
    private String nn;
    private FrameLayout o00;

    public static void m(Activity activity, o oVar) {
        if (oVar == null) {
            return;
        }
        Context contextOn = o0n.m().on();
        if (activity == null || activity.isFinishing()) {
            Log.i("thinkup_BaseATActivity", "Activity is null");
        } else {
            contextOn = activity;
        }
        Intent intent = new Intent(contextOn, (Class<?>) TUMixSplashActivity.class);
        intent.putExtra(o.C0526o.o0, oVar.o0);
        if (!(contextOn instanceof Activity)) {
            intent.addFlags(268435456);
        }
        contextOn.startActivity(intent);
        if (activity == null || activity.isFinishing()) {
            return;
        }
        activity.overridePendingTransition(0, 0);
    }

    @Override // com.thinkup.basead.ui.BaseATActivity
    public final void o(Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(this);
        this.o00 = frameLayout;
        setContentView(frameLayout);
        try {
            this.nn = getIntent().getStringExtra(o.C0526o.o0);
            o.InterfaceC0529o interfaceC0529oN = com.thinkup.basead.mixad.o.o().n(this.nn);
            if (interfaceC0529oN != null) {
                interfaceC0529oN.o(this, this.o00);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.thinkup.basead.ui.BaseATActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    private void o() {
        this.nn = getIntent().getStringExtra(o.C0526o.o0);
    }

    private void m() {
        o.InterfaceC0529o interfaceC0529oN = com.thinkup.basead.mixad.o.o().n(this.nn);
        if (interfaceC0529oN != null) {
            interfaceC0529oN.o(this, this.o00);
        }
    }
}
