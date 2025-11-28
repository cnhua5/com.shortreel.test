package com.thinkup.expressad.videocommon.m;

import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;

/* loaded from: classes7.dex */
public class no {
    private static volatile no o;
    private final com.thinkup.core.common.res.m.n m = com.thinkup.core.common.res.m.n.o();

    private no() {
    }

    public static com.thinkup.core.common.o.nm m(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return com.thinkup.core.common.o.nn.o().o(str);
    }

    public static no o() {
        if (o == null) {
            synchronized (no.class) {
                try {
                    if (o == null) {
                        o = new no();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    public static String o(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return com.thinkup.core.common.res.o0.o(o0n.m().on()).n(4, com.thinkup.core.common.ooo.nn.o(str));
    }
}
