package com.thinkup.expressad.splash.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.omo;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.shake.MBShakeView;

/* loaded from: classes7.dex */
public class TUSplashNativeView extends BaseTUSplashNativeView {

    /* renamed from: com.thinkup.expressad.splash.view.TUSplashNativeView$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (TUSplashNativeView.this.o00.oono() != null) {
                String strN = TUSplashNativeView.this.o00.oono().n();
                if (TextUtils.isEmpty(strN)) {
                    return;
                }
                omo.o(TUSplashNativeView.this.getContext(), strN);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.splash.view.TUSplashNativeView$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.thinkup.expressad.foundation.o0.m mVarOono = TUSplashNativeView.this.o00.oono();
            if (mVarOono != null) {
                omo.o(o0n.m().on(), mVarOono.o());
            }
        }
    }

    /* renamed from: com.thinkup.expressad.splash.view.TUSplashNativeView$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TUSplashNativeView tUSplashNativeView = TUSplashNativeView.this;
            if (tUSplashNativeView.n0) {
                if (tUSplashNativeView.nn.getSplashJSBridgeImpl() != null && TUSplashNativeView.this.nn.getSplashJSBridgeImpl().getSplashBridgeListener() != null) {
                    TUSplashNativeView.this.nn.getSplashJSBridgeImpl().getSplashBridgeListener().n();
                }
                TUSplashNativeView.this.o.setVisibility(4);
                TUSplashNativeView.this.o.setEnabled(false);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.splash.view.TUSplashNativeView$4 */
    public class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TUSplashNativeView.this.o(0);
        }
    }

    /* renamed from: com.thinkup.expressad.splash.view.TUSplashNativeView$5 */
    public class AnonymousClass5 extends com.thinkup.core.express.n.m {
        public AnonymousClass5(int i, int i2) {
            super(i, i2);
        }

        @Override // com.thinkup.core.express.n.m
        public final void o() {
            TUSplashNativeView tUSplashNativeView = TUSplashNativeView.this;
            if (tUSplashNativeView.nm || tUSplashNativeView.no || !tUSplashNativeView.isShown()) {
                return;
            }
            TUSplashNativeView.this.o(4);
        }
    }

    public TUSplashNativeView(Context context) {
        super(context);
    }

    @Override // com.thinkup.expressad.splash.view.BaseTUSplashNativeView
    public final void m() {
        if (this.mo == 1) {
            MBShakeView mBShakeView = new MBShakeView(getContext());
            this.o0o = mBShakeView;
            mBShakeView.initView(this.o00.nomm);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            this.o0o.setLayoutParams(layoutParams);
            addView(this.o0o);
            this.on.setVisibility(4);
            this.on.setEnabled(false);
            this.o0o.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.splash.view.TUSplashNativeView.4
                public AnonymousClass4() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TUSplashNativeView.this.o(0);
                }
            });
            this.o0m = new com.thinkup.core.express.n.m(this.mm, this.mn * 1000) { // from class: com.thinkup.expressad.splash.view.TUSplashNativeView.5
                public AnonymousClass5(int i, int i2) {
                    super(i, i2);
                }

                @Override // com.thinkup.core.express.n.m
                public final void o() {
                    TUSplashNativeView tUSplashNativeView = TUSplashNativeView.this;
                    if (tUSplashNativeView.nm || tUSplashNativeView.no || !tUSplashNativeView.isShown()) {
                        return;
                    }
                    TUSplashNativeView.this.o(4);
                }
            };
        }
    }

    @Override // com.thinkup.expressad.splash.view.BaseTUSplashNativeView
    public final void o() {
        if (this.o00.oono() == null || this.m0 != 0) {
            this.m.setVisibility(8);
        } else {
            com.thinkup.expressad.foundation.o0.m mVarOono = this.o00.oono();
            StringBuilder sb = new StringBuilder();
            sb.append(getContext().getString(mn.o(getContext(), "thinkup_cm_app_info_app_name", "string")));
            sb.append(mVarOono.m());
            sb.append("\n");
            sb.append(getContext().getString(mn.o(getContext(), "thinkup_cm_app_info_version", "string")));
            sb.append(mVarOono.oo());
            sb.append("\n");
            sb.append(getContext().getString(mn.o(getContext(), "thinkup_cm_app_info_publish", "string")));
            sb.append(mVarOono.om());
            sb.append("\n");
            sb.append(getContext().getString(mn.o(getContext(), "thinkup_cm_app_info_update_time", "string")));
            sb.append(mVarOono.o0());
            this.n.setText(sb);
        }
        this.o0.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.splash.view.TUSplashNativeView.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (TUSplashNativeView.this.o00.oono() != null) {
                    String strN = TUSplashNativeView.this.o00.oono().n();
                    if (TextUtils.isEmpty(strN)) {
                        return;
                    }
                    omo.o(TUSplashNativeView.this.getContext(), strN);
                }
            }
        });
        AnonymousClass2 anonymousClass2 = new View.OnClickListener() { // from class: com.thinkup.expressad.splash.view.TUSplashNativeView.2
            public AnonymousClass2() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.thinkup.expressad.foundation.o0.m mVarOono2 = TUSplashNativeView.this.o00.oono();
                if (mVarOono2 != null) {
                    omo.o(o0n.m().on(), mVarOono2.o());
                }
            }
        };
        TextView textView = this.oo;
        if (textView != null) {
            textView.setOnClickListener(anonymousClass2);
        }
        TextView textView2 = this.om;
        if (textView2 != null) {
            textView2.setOnClickListener(anonymousClass2);
        }
        this.o.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.splash.view.TUSplashNativeView.3
            public AnonymousClass3() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TUSplashNativeView tUSplashNativeView = TUSplashNativeView.this;
                if (tUSplashNativeView.n0) {
                    if (tUSplashNativeView.nn.getSplashJSBridgeImpl() != null && TUSplashNativeView.this.nn.getSplashJSBridgeImpl().getSplashBridgeListener() != null) {
                        TUSplashNativeView.this.nn.getSplashJSBridgeImpl().getSplashBridgeListener().n();
                    }
                    TUSplashNativeView.this.o.setVisibility(4);
                    TUSplashNativeView.this.o.setEnabled(false);
                }
            }
        });
    }

    public TUSplashNativeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TUSplashNativeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public TUSplashNativeView(Context context, TUSplashView tUSplashView, com.thinkup.expressad.splash.o.m mVar) {
        super(context, tUSplashView, mVar);
    }
}
