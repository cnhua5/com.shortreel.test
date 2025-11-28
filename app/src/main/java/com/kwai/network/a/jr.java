package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.browser.trusted.sharing.ShareTarget;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.e0;
import com.mbridge.msdk.foundation.download.Command;

/* loaded from: classes6.dex */
public class jr {
    public static final jr b = new jr();
    public final lr a = new lr();

    public final synchronized void a() {
        try {
            or orVarA = this.a.a();
            if (orVarA == null) {
                return;
            }
            nr nrVar = orVarA.c;
            pr prVar = new pr();
            if (nrVar == null) {
                throw null;
            }
            prVar.g = ShareTarget.METHOD_POST;
            prVar.d = nrVar.a();
            String strH = h6.h();
            if (!TextUtils.isEmpty(strH)) {
                prVar.a.put(Command.HTTP_HEADER_USER_AGENT, strH);
            }
            nd.a("AllianceTrackManager", "联盟埋点链接上报的tackUrl.url: " + nrVar.a());
            e0 e0Var = (e0) ServiceManager.get(e0.class);
            if (e0Var == null) {
                return;
            }
            e0Var.a(prVar, new a(String.class, orVarA, nrVar));
        } catch (Throwable th) {
            throw th;
        }
    }

    public class a extends e0.a<String> {
        public final /* synthetic */ or b;
        public final /* synthetic */ nr c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, or orVar, nr nrVar) {
            super(cls);
            this.b = orVar;
            this.c = nrVar;
        }

        @Override // com.kwai.network.a.e0.b
        public void a(e0.c cVar, Exception exc, @NonNull e0.b.a aVar) {
            nd.a("AllianceTrackManager", "联盟埋点链接上报失败 httpCode: \n tackUrl.url: " + this.c.a() + "errorMsg :" + exc.getMessage());
            or orVar = this.b;
            kr krVar = orVar.d;
            if (krVar != null) {
                krVar.a(orVar.a, aVar.a, this.c, exc);
            }
            if (aVar.a == -1) {
                jr.this.a.a(this.b.b, cVar, aVar, exc);
            } else {
                jr.this.a.a("success", this.b.b);
                jr.this.a();
            }
        }

        @Override // com.kwai.network.a.e0.b
        public void a(e0.c cVar, Object obj, @NonNull e0.b.a aVar) {
            String str = (String) obj;
            or orVar = this.b;
            kr krVar = orVar.d;
            if (krVar != null) {
                krVar.a(orVar.a, aVar.a, this.c);
            }
            nd.a("AllianceTrackManager", "联盟埋点链接上报成功 httpCode: " + aVar.a + "\n tackUrl.url: " + this.c.a() + "\n response: " + str);
            jr.this.a.a("success", this.b.b);
            jr.this.a();
        }
    }
}
