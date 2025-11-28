package com.kwai.network.a;

import android.graphics.Bitmap;
import androidx.annotation.DrawableRes;
import com.kwai.network.a.b0;
import com.kwai.network.a.dc;

/* loaded from: classes6.dex */
public class lt implements b0 {

    public static class a implements b0.a {
        public int a;
        public int b;

        @DrawableRes
        public int c = 0;

        @DrawableRes
        public int d = 0;
        public Bitmap.Config e;

        public final String a(Object obj) {
            if (obj instanceof String) {
                return (String) obj;
            }
            throw new IllegalArgumentException("unsupport object except String!");
        }

        public static boolean a(byte[] bArr) {
            return bArr.length > 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70;
        }

        public void a(String str) {
            if (str == null) {
                return;
            }
            if (this.e == null) {
                this.e = Bitmap.Config.ARGB_8888;
            }
            dc.a aVarA = new dc.a().a(this.e);
            aVarA.i = true;
            aVarA.h = true;
            ec.a().a(str, new pc(this.a, this.b), new dc(aVarA), new kt(this, null, str));
        }
    }

    @Override // com.kwai.network.a.b0
    public b0.a get() {
        return new a();
    }
}
