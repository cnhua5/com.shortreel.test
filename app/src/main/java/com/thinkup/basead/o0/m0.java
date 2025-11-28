package com.thinkup.basead.o0;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.nm0;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public final class m0 extends nm0 {
    String m;
    com.thinkup.core.common.mm.n n;
    String o;

    /* renamed from: com.thinkup.basead.o0.m0$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ Dialog o;

        public AnonymousClass1(Dialog dialog) {
            dialog = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            m0 m0Var = m0.this;
            String str = m0Var.m;
            String strOom = ((nm0) m0Var).o0.oom();
            m0 m0Var2 = m0.this;
            com.thinkup.core.common.oo0.oo.o(str, strOom, m0Var2.o, 7, (String) null, 0L, 0L, ((nm0) m0Var2).o0.o0o0(), ((nm0) m0.this).o0.o0oo());
            try {
                dialog.dismiss();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.thinkup.basead.o0.m0$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ Dialog m;
        final /* synthetic */ Context o;

        public AnonymousClass2(Context context, Dialog dialog) {
            context = context;
            dialog = dialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            try {
                m0 m0Var = m0.this;
                String str = m0Var.m;
                String strOom = ((nm0) m0Var).o0.oom();
                m0 m0Var2 = m0.this;
                com.thinkup.core.common.oo0.oo.o(str, strOom, m0Var2.o, 8, (String) null, 0L, 0L, ((nm0) m0Var2).o0.o0o0(), ((nm0) m0.this).o0.o0oo());
                boolean zO = com.thinkup.basead.m.m.o(context, ((nm0) m0.this).o0);
                if (zO) {
                    m0 m0Var3 = m0.this;
                    String str2 = m0Var3.m;
                    String strOom2 = ((nm0) m0Var3).o0.oom();
                    m0 m0Var4 = m0.this;
                    com.thinkup.core.common.oo0.oo.o(str2, strOom2, m0Var4.o, 9, (String) null, 0L, 0L, ((nm0) m0Var4).o0.o0o0(), ((nm0) m0.this).o0.o0oo());
                }
                dialog.dismiss();
                com.thinkup.core.common.mm.n nVar = m0.this.n;
                if (nVar != null) {
                    nVar.o(zO);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public m0(ooo oooVar, String str, String str2, com.thinkup.core.common.mm.n nVar) {
        this.o = str;
        this.m = str2;
        this.o0 = oooVar;
        this.n = nVar;
    }

    @Override // com.thinkup.core.common.on.nm0
    public final void o(Activity activity) {
        try {
            ooo oooVar = this.o0;
            String strOomm = oooVar instanceof nn0 ? ((nn0) oooVar).oomm() : "";
            if (TextUtils.isEmpty(strOomm)) {
                strOomm = this.o0.om0();
            }
            Context contextOn = o0n.m().on();
            View viewInflate = LayoutInflater.from(activity).inflate(o0o.o(contextOn, "myoffer_confirm_dialog", "layout"), (ViewGroup) null, false);
            TextView textView = (TextView) viewInflate.findViewById(o0o.o(contextOn, "myoffer_confirm_msg", "id"));
            TextView textView2 = (TextView) viewInflate.findViewById(o0o.o(contextOn, "myoffer_confirm_give_up", "id"));
            TextView textView3 = (TextView) viewInflate.findViewById(o0o.o(contextOn, "myoffer_confirm_continue", "id"));
            String string = contextOn.getString(o0o.o(o0n.m().on(), "myoffer_confirm_msg", "string"));
            String string2 = contextOn.getString(o0o.o(o0n.m().on(), "myoffer_give_up", "string"));
            String string3 = contextOn.getString(o0o.o(o0n.m().on(), "myoffer_continue", "string"));
            textView.setText(string + "\"" + strOomm + "\"?");
            textView2.setText(string2);
            textView3.setText(string3);
            Dialog dialog = new Dialog(activity, o0o.o(contextOn, "style_full_screen_translucent_dialog", "style"));
            dialog.setContentView(viewInflate);
            dialog.setCancelable(false);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.o0.m0.1
                final /* synthetic */ Dialog o;

                public AnonymousClass1(Dialog dialog2) {
                    dialog = dialog2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m0 m0Var = m0.this;
                    String str = m0Var.m;
                    String strOom = ((nm0) m0Var).o0.oom();
                    m0 m0Var2 = m0.this;
                    com.thinkup.core.common.oo0.oo.o(str, strOom, m0Var2.o, 7, (String) null, 0L, 0L, ((nm0) m0Var2).o0.o0o0(), ((nm0) m0.this).o0.o0oo());
                    try {
                        dialog.dismiss();
                    } catch (Throwable unused) {
                    }
                }
            });
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.o0.m0.2
                final /* synthetic */ Dialog m;
                final /* synthetic */ Context o;

                public AnonymousClass2(Context contextOn2, Dialog dialog2) {
                    context = contextOn2;
                    dialog = dialog2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    try {
                        m0 m0Var = m0.this;
                        String str = m0Var.m;
                        String strOom = ((nm0) m0Var).o0.oom();
                        m0 m0Var2 = m0.this;
                        com.thinkup.core.common.oo0.oo.o(str, strOom, m0Var2.o, 8, (String) null, 0L, 0L, ((nm0) m0Var2).o0.o0o0(), ((nm0) m0.this).o0.o0oo());
                        boolean zO = com.thinkup.basead.m.m.o(context, ((nm0) m0.this).o0);
                        if (zO) {
                            m0 m0Var3 = m0.this;
                            String str2 = m0Var3.m;
                            String strOom2 = ((nm0) m0Var3).o0.oom();
                            m0 m0Var4 = m0.this;
                            com.thinkup.core.common.oo0.oo.o(str2, strOom2, m0Var4.o, 9, (String) null, 0L, 0L, ((nm0) m0Var4).o0.o0o0(), ((nm0) m0.this).o0.o0oo());
                        }
                        dialog.dismiss();
                        com.thinkup.core.common.mm.n nVar = m0.this.n;
                        if (nVar != null) {
                            nVar.o(zO);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
            dialog2.show();
        } catch (Throwable unused) {
        }
    }
}
