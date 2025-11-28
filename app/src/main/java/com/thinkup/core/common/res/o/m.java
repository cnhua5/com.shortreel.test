package com.thinkup.core.common.res.o;

import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.nn;
import com.thinkup.core.common.res.o0;
import com.thinkup.core.common.res.oo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Map;

/* loaded from: classes7.dex */
public final class m extends com.thinkup.core.common.res.image.m {
    o m;
    String n;
    oo o;

    public interface o {
        void o(oo ooVar);

        void o(oo ooVar, String str);
    }

    public m(oo ooVar) {
        super(ooVar.m0);
        this.o = ooVar;
        this.n = o0.o(o0n.m().on()).n(ooVar.on, nn.o(ooVar.m0));
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void m() {
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void n() {
        o oVar = this.m;
        if (oVar != null) {
            oVar.o(this.o);
        }
    }

    @Override // com.thinkup.core.common.res.image.m
    public final Map<String, String> o() {
        return null;
    }

    private void o(o oVar) {
        this.m = oVar;
    }

    @Override // com.thinkup.core.common.res.image.m
    public final boolean o(InputStream inputStream) {
        if (TextUtils.isEmpty(this.n)) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            String strO = o0.o(o0n.m().on()).o(this.o.on);
            if (TextUtils.isEmpty(strO)) {
                return false;
            }
            File file = new File(strO);
            if (!file.exists()) {
                file.mkdirs();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(this.n);
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    fileOutputStream2.write(bArr, 0, i);
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                try {
                    th.printStackTrace();
                    if (fileOutputStream == null) {
                        return false;
                    }
                    try {
                        fileOutputStream.close();
                        return false;
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                        return false;
                    }
                } catch (Throwable th4) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th5) {
                            th5.printStackTrace();
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void o(com.thinkup.core.common.ooo.m.o0 o0Var) {
        com.thinkup.core.common.ooo.m.m.o().o(o0Var, 4);
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void o(String str, String str2) {
        o oVar = this.m;
        if (oVar != null) {
            oVar.o(this.o, str2);
        }
    }
}
