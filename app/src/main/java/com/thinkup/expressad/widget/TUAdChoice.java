package com.thinkup.expressad.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.omo;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.o0.n;
import com.thinkup.expressad.om.m;
import com.thinkup.expressad.out.oo;

/* loaded from: classes7.dex */
public class TUAdChoice extends TUImageView {
    private static final String o = "MBAdChoice";
    private String m;
    private String n;
    private String o0;
    private final Context oo;

    /* renamed from: com.thinkup.expressad.widget.TUAdChoice$1, reason: invalid class name */
    public class AnonymousClass1 implements n {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            TUAdChoice.this.setImageBitmap(bitmap);
        }
    }

    public TUAdChoice(Context context) {
        super(context);
        this.m = "";
        this.n = "";
        this.o0 = "";
        this.oo = context;
        o();
    }

    private void m(o0 o0Var, com.thinkup.expressad.om.o oVar) {
        if (o0Var == null) {
            if (oVar != null) {
                this.m = oVar.m0m();
                return;
            }
            return;
        }
        o0.o oVarOon = o0Var.oon();
        if (oVarOon != null) {
            this.m = oVarOon.n();
        }
        if (!TextUtils.isEmpty(this.m) || oVar == null) {
            return;
        }
        this.m = oVar.m0m();
    }

    private void n(o0 o0Var, com.thinkup.expressad.om.o oVar) {
        if (o0Var == null) {
            if (oVar != null) {
                this.o0 = oVar.mo0();
                return;
            }
            return;
        }
        String strM0 = o0Var.m0();
        this.o0 = strM0;
        if (TextUtils.isEmpty(strM0)) {
            o0.o oVarOon = o0Var.oon();
            if (oVarOon != null) {
                this.o0 = oVarOon.m();
            }
            if (!TextUtils.isEmpty(this.o0) || oVar == null) {
                return;
            }
            this.o0 = oVar.mo0();
        }
    }

    private void o() {
        setScaleType(ImageView.ScaleType.FIT_CENTER);
        setClickable(true);
    }

    @Override // android.view.View
    public boolean performClick() {
        if (TextUtils.isEmpty(this.o0)) {
            return true;
        }
        omo.o(o0n.m().on(), this.o0);
        return true;
    }

    public void setCampaign(oo ooVar) {
        if (ooVar instanceof o0) {
            o0 o0Var = (o0) ooVar;
            m.o();
            com.thinkup.expressad.foundation.m.m.n().om();
            com.thinkup.expressad.om.o oVarM = m.m();
            String strM0 = o0Var.m0();
            this.o0 = strM0;
            if (TextUtils.isEmpty(strM0)) {
                o0.o oVarOon = o0Var.oon();
                if (oVarOon != null) {
                    this.o0 = oVarOon.m();
                }
                if (TextUtils.isEmpty(this.o0) && oVarM != null) {
                    this.o0 = oVarM.mo0();
                }
            }
            o0.o oVarOon2 = o0Var.oon();
            if (oVarOon2 != null) {
                this.m = oVarOon2.n();
            }
            if (TextUtils.isEmpty(this.m) && oVarM != null) {
                this.m = oVarM.m0m();
            }
            o0.o oVarOon3 = o0Var.oon();
            if (oVarOon3 != null) {
                this.n = oVarOon3.o0();
            }
            if (TextUtils.isEmpty(this.n) && oVarM != null) {
                this.n = oVarM.m0n();
            }
            boolean z = (TextUtils.isEmpty(this.m) || TextUtils.isEmpty(this.o0) || TextUtils.isEmpty(this.n)) ? false : true;
            setImageUrl(this.m);
            if (!z || this.oo == null) {
                return;
            }
            com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(this.m, new AnonymousClass1());
        }
    }

    private boolean o(o0 o0Var) {
        m.o();
        com.thinkup.expressad.foundation.m.m.n().om();
        com.thinkup.expressad.om.o oVarM = m.m();
        if (o0Var != null) {
            String strM0 = o0Var.m0();
            this.o0 = strM0;
            if (TextUtils.isEmpty(strM0)) {
                o0.o oVarOon = o0Var.oon();
                if (oVarOon != null) {
                    this.o0 = oVarOon.m();
                }
                if (TextUtils.isEmpty(this.o0) && oVarM != null) {
                    this.o0 = oVarM.mo0();
                }
            }
        } else if (oVarM != null) {
            this.o0 = oVarM.mo0();
        }
        if (o0Var != null) {
            o0.o oVarOon2 = o0Var.oon();
            if (oVarOon2 != null) {
                this.m = oVarOon2.n();
            }
            if (TextUtils.isEmpty(this.m) && oVarM != null) {
                this.m = oVarM.m0m();
            }
        } else if (oVarM != null) {
            this.m = oVarM.m0m();
        }
        if (o0Var != null) {
            o0.o oVarOon3 = o0Var.oon();
            if (oVarOon3 != null) {
                this.n = oVarOon3.o0();
            }
            if (TextUtils.isEmpty(this.n) && oVarM != null) {
                this.n = oVarM.m0n();
            }
        } else if (oVarM != null) {
            this.n = oVarM.m0n();
        }
        boolean z = (TextUtils.isEmpty(this.m) || TextUtils.isEmpty(this.o0) || TextUtils.isEmpty(this.n)) ? false : true;
        setImageUrl(this.m);
        return z;
    }

    private void m() {
        if (this.oo != null) {
            com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(this.m, new AnonymousClass1());
        }
    }

    public TUAdChoice(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = "";
        this.n = "";
        this.o0 = "";
        this.oo = context;
        o();
    }

    private void n() {
        if (TextUtils.isEmpty(this.o0)) {
            return;
        }
        omo.o(o0n.m().on(), this.o0);
    }

    public TUAdChoice(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = "";
        this.n = "";
        this.o0 = "";
        this.oo = context;
        o();
    }

    private void o(o0 o0Var, com.thinkup.expressad.om.o oVar) {
        if (o0Var == null) {
            if (oVar != null) {
                this.n = oVar.m0n();
                return;
            }
            return;
        }
        o0.o oVarOon = o0Var.oon();
        if (oVarOon != null) {
            this.n = oVarOon.o0();
        }
        if (!TextUtils.isEmpty(this.n) || oVar == null) {
            return;
        }
        this.n = oVar.m0n();
    }
}
