package com.thinkup.core.common.m;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.common.ooo.no;

/* loaded from: classes7.dex */
public final class on extends oo {
    public on(Context context, String str, String str2, long j) {
        super(context, str, str2, j);
    }

    @Override // com.thinkup.core.common.m.om
    public final int m() {
        return 1;
    }

    @Override // com.thinkup.core.common.m.om
    public final n o() {
        String strN;
        boolean z;
        if (System.currentTimeMillis() - this.on > m.o().om()) {
            strN = no.o(this.oo, this.o0);
            m00.m(this.oo, oo0.m.o, "det" + this.om, strN);
            m00.o(this.oo, oo0.m.o, "det_time_" + this.om, System.currentTimeMillis());
            z = true;
        } else {
            strN = m00.n(this.oo, oo0.m.o, "det" + this.om, "");
            z = false;
        }
        return new n(this.o0, this.om, z, z ? System.currentTimeMillis() : this.on, !TextUtils.isEmpty(r10), strN);
    }
}
