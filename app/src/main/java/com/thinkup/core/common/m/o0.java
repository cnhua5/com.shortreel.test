package com.thinkup.core.common.m;

import android.content.Context;
import com.thinkup.core.common.o0.n0;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public final class o0 extends oo {
    private boolean m0;

    public o0(Context context, String str, String str2, long j) {
        super(context, str, str2, j);
    }

    @Override // com.thinkup.core.common.m.om
    public final int m() {
        return 2;
    }

    @Override // com.thinkup.core.common.m.om
    public final n o() {
        boolean z;
        boolean zO = this.m0;
        if (System.currentTimeMillis() - this.on > m.o().om()) {
            zO = o0o.o(this.oo, this.o0);
            n0.o(com.thinkup.core.common.o0.oo.o(this.oo)).o(this.om, zO);
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        return new n(this.o0, this.om, z2, z2 ? System.currentTimeMillis() : this.on, zO);
    }

    public o0(Context context, String str, String str2, long j, boolean z) {
        this(context, str, str2, j);
        this.m0 = z;
    }
}
