package com.kwai.network.a;

import android.util.Log;

/* loaded from: classes6.dex */
public class od implements md {
    @Override // com.kwai.network.a.md
    public void a(String str, String str2) {
        if (nd.a) {
            Log.i(str, str2);
        }
    }

    @Override // com.kwai.network.a.md
    public void b(String str, String str2) {
        if (nd.a) {
            Log.e(str, str2);
        }
    }

    @Override // com.kwai.network.a.md
    public void c(String str, String str2) {
        if (nd.a) {
            Log.w(str, str2);
        }
    }

    @Override // com.kwai.network.a.md
    public void d(String str, String str2) {
        if (nd.a && ld.b()) {
            Log.d(str, str2);
        }
    }

    @Override // com.kwai.network.a.md
    public void a(Throwable th) {
        if (nd.a && ld.b() && th != null) {
            th.printStackTrace();
        }
    }
}
