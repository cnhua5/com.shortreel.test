package com.thinkup.core.common.m;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.thinkup.core.common.ooo.no;

/* loaded from: classes7.dex */
public final class m0 extends oo {
    o m0;

    public interface o {
        void o(PackageInfo packageInfo);
    }

    public m0(Context context, String str, o oVar) {
        super(context, str, "", 0L);
        this.m0 = oVar;
    }

    @Override // com.thinkup.core.common.m.om
    public final int m() {
        return 3;
    }

    @Override // com.thinkup.core.common.m.om
    public final n o() {
        PackageInfo packageInfoM = !TextUtils.isEmpty(this.o0) ? no.m(this.oo, this.o0) : null;
        o oVar = this.m0;
        if (oVar != null) {
            oVar.o(packageInfoM);
        }
        return null;
    }

    private m0(Context context, String str, String str2, long j) {
        super(context, str, str2, j);
    }
}
