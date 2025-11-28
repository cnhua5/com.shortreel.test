package com.thinkup.expressad.n;

import com.thinkup.core.common.ooo.m.o0;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Map;

/* loaded from: classes7.dex */
public final class m extends com.thinkup.core.common.res.image.m {
    String o;

    private m(String str, String str2) {
        super(str);
        this.o = str2;
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void m() {
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void n() {
    }

    @Override // com.thinkup.core.common.res.image.m
    public final Map<String, String> o() {
        return null;
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void o(String str, String str2) {
    }

    @Override // com.thinkup.core.common.res.image.m
    public final boolean o(InputStream inputStream) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(this.o);
            byte[] bArr = new byte[2048];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileOutputStream.close();
                    return true;
                }
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void o(o0 o0Var) {
        com.thinkup.core.common.ooo.m.m.o().o(o0Var, 2);
    }
}
