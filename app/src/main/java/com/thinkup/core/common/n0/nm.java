package com.thinkup.core.common.n0;

import android.text.TextUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public class nm extends m {
    private static final String o = "nm";
    private volatile boolean m0;
    private final o0o n;
    private volatile boolean on;
    private final Object m = new Object();
    private final AtomicInteger o0 = new AtomicInteger(0);
    private final List<o> oo = new ArrayList();
    private final int om = 2;

    public static class o {
        String m;
        AdError n;
        int o;

        public o(int i, String str, AdError adError) {
            this.o = i;
            this.m = str;
            this.n = adError;
        }
    }

    public nm(o0o o0oVar) {
        this.n = o0oVar;
    }

    private void m() {
        if (this.n == null || this.on) {
            return;
        }
        this.on = true;
        StringBuilder sb = new StringBuilder();
        AdError errorCode = null;
        for (o oVar : new ArrayList(this.oo)) {
            if (oVar != null) {
                if (TextUtils.isEmpty(sb.toString())) {
                    sb.append(oVar.m);
                } else {
                    sb.append(",");
                    sb.append(oVar.m);
                }
                errorCode = oVar.n;
            }
        }
        this.oo.clear();
        if (errorCode == null) {
            errorCode = ErrorCode.getErrorCode(ErrorCode.exception, "", "");
        }
        this.n.onLoadError(0, sb.toString(), errorCode);
    }

    private void o(int i, Object obj) {
        this.m0 = true;
        if (this.n == null || this.on) {
            return;
        }
        this.on = true;
        this.n.onLoadFinish(i, obj);
    }

    @Override // com.thinkup.core.common.n0.o0o
    public void onLoadError(int i, String str, AdError adError) {
        synchronized (this.m) {
            try {
                this.oo.add(new o(i, str, adError));
                if (this.o0.incrementAndGet() == this.om && this.n != null && !this.on) {
                    this.on = true;
                    StringBuilder sb = new StringBuilder();
                    AdError errorCode = null;
                    for (o oVar : new ArrayList(this.oo)) {
                        if (oVar != null) {
                            if (TextUtils.isEmpty(sb.toString())) {
                                sb.append(oVar.m);
                            } else {
                                sb.append(",");
                                sb.append(oVar.m);
                            }
                            errorCode = oVar.n;
                        }
                    }
                    this.oo.clear();
                    if (errorCode == null) {
                        errorCode = ErrorCode.getErrorCode(ErrorCode.exception, "", "");
                    }
                    this.n.onLoadError(0, sb.toString(), errorCode);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.thinkup.core.common.n0.o0o
    public void onLoadFinish(int i, Object obj) {
        synchronized (this.m) {
            try {
                this.m0 = true;
                if (this.n != null && !this.on) {
                    this.on = true;
                    this.n.onLoadFinish(i, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean o() {
        boolean z;
        synchronized (this.m) {
            z = this.m0;
        }
        return z;
    }
}
