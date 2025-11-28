package com.thinkup.expressad.foundation.on.o0;

import android.text.TextUtils;
import com.thinkup.expressad.foundation.on.om.n0;
import com.thinkup.expressad.foundation.on.om.om;
import java.io.File;

/* loaded from: classes7.dex */
public final class o0 extends com.thinkup.expressad.foundation.on.m0.o {
    private static final String o = "ImageWorker";
    private String m;
    private boolean m0 = false;
    private o mo;
    private String n;
    private String on;

    public interface o {
        void m(String str, String str2);

        void o(String str, String str2);
    }

    public o0(String str, String str2, String str3) {
        this.m = str;
        this.n = str2;
        this.on = str3;
    }

    private String m0() {
        return this.m;
    }

    private String mm() {
        return this.on;
    }

    private boolean mn() {
        return this.m0;
    }

    private String mo() {
        return this.n;
    }

    private o n0() {
        return this.mo;
    }

    private void nm() {
        try {
            File file = new File(this.on);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (file.exists()) {
                file.delete();
            }
            com.thinkup.expressad.foundation.on.om.m0.o.o(file, this.n, new om<Void>() { // from class: com.thinkup.expressad.foundation.on.o0.o0.1
                @Override // com.thinkup.expressad.foundation.on.om.om, com.thinkup.expressad.foundation.on.om.oo
                public final void o() {
                }

                @Override // com.thinkup.expressad.foundation.on.om.om, com.thinkup.expressad.foundation.on.om.oo
                public final void o(long j, long j2) {
                }

                @Override // com.thinkup.expressad.foundation.on.om.om, com.thinkup.expressad.foundation.on.om.oo
                public final void o(n0 n0Var) {
                    String unused = o0.this.on;
                    o0.this.o0();
                }

                @Override // com.thinkup.expressad.foundation.on.om.om, com.thinkup.expressad.foundation.on.om.oo
                public final void o(com.thinkup.expressad.foundation.on.om.o.o oVar) {
                    o0 o0Var = o0.this;
                    o0Var.m(o0Var.n, "load image from http faild because http return code: " + oVar.o + ".image url is " + o0.this.n);
                }
            });
        } catch (Exception e) {
            m(this.n, e.getMessage());
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        } catch (OutOfMemoryError e2) {
            m(this.n, e2.getMessage());
        }
    }

    private static void no() {
    }

    @Override // com.thinkup.expressad.foundation.on.m0.o
    public final void m() {
    }

    @Override // com.thinkup.expressad.foundation.on.m0.o
    public final void n() {
    }

    public final void o0() {
        if (new File(this.on).length() <= 0) {
            m(this.n, "load image faild.because file[" + this.on + "] is not exist!");
            return;
        }
        String str = this.n;
        String str2 = this.on;
        o oVar = this.mo;
        if (oVar != null) {
            oVar.o(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(String str, String str2) {
        o oVar = this.mo;
        if (oVar != null) {
            oVar.m(str, str2);
        }
    }

    public final void o(boolean z) {
        this.m0 = z;
    }

    public final void o(o oVar) {
        this.mo = oVar;
    }

    private void o(String str, String str2) {
        o oVar = this.mo;
        if (oVar != null) {
            oVar.o(str, str2);
        }
    }

    @Override // com.thinkup.expressad.foundation.on.m0.o
    public final void o() {
        if (!this.m0) {
            if (TextUtils.isEmpty(this.on)) {
                m(this.n, "save path is null.");
                return;
            }
            File file = new File(this.on);
            if (file.exists() && file.length() > 0) {
                o0();
                return;
            } else {
                nm();
                return;
            }
        }
        nm();
    }
}
