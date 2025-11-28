package com.thinkup.core.common.o0m;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.n.oo0;

/* loaded from: classes7.dex */
public final class n {
    private final String m;
    private final int n;
    private final Context o;
    private final int o0;

    public static class o {
        private String m;
        private int n;
        private Context o;
        private int o0;

        public final o m(int i) {
            this.o0 = i;
            return this;
        }

        public final o o(Context context) {
            this.o = context;
            return this;
        }

        private void m() {
            if (TextUtils.isEmpty(this.m) || !this.m.equalsIgnoreCase(oo0.m.on)) {
                return;
            }
            this.n = 0;
        }

        public final o o(String str) {
            this.m = str;
            return this;
        }

        public final o o(int i) {
            this.n = i;
            return this;
        }

        public final n o() {
            if (!TextUtils.isEmpty(this.m) && this.m.equalsIgnoreCase(oo0.m.on)) {
                this.n = 0;
            }
            return new n(this.o, this.m, this.n, this.o0, (byte) 0);
        }
    }

    public /* synthetic */ n(Context context, String str, int i, int i2, byte b) {
        this(context, str, i, i2);
    }

    public final String m() {
        return this.m;
    }

    public final int n() {
        return this.n;
    }

    public final Context o() {
        return this.o;
    }

    public final int o0() {
        return this.o0;
    }

    private n(Context context, String str, int i, int i2) {
        this.o = context;
        this.m = str;
        this.n = i;
        this.o0 = i2;
    }
}
