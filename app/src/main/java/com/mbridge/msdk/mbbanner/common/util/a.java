package com.mbridge.msdk.mbbanner.common.util;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.p0;

/* loaded from: classes6.dex */
public class a {
    private static final String c = "a";
    private final Handler a = new Handler(Looper.getMainLooper());
    private boolean b;

    /* renamed from: com.mbridge.msdk.mbbanner.common.util.a$a, reason: collision with other inner class name */
    public class RunnableC0378a implements Runnable {
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b a;
        final /* synthetic */ String b;
        final /* synthetic */ CampaignUnit c;

        public RunnableC0378a(com.mbridge.msdk.mbbanner.common.listener.b bVar, String str, CampaignUnit campaignUnit) {
            this.a = bVar;
            this.b = str;
            this.c = campaignUnit;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.mbbanner.common.listener.b bVar = this.a;
            if (bVar != null) {
                bVar.a(this.b, this.c, a.this.b);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b a;
        final /* synthetic */ com.mbridge.msdk.foundation.error.b b;

        public b(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
            this.a = bVar;
            this.b = bVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) {
                this.b.a(a.this.b);
                this.a.a(this.b);
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;

        public c(com.mbridge.msdk.mbbanner.common.listener.b bVar, String str, int i) {
            this.a = bVar;
            this.b = str;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.mbbanner.common.listener.b bVar = this.a;
            if (bVar != null) {
                bVar.a(this.b, this.c, a.this.b);
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b a;
        final /* synthetic */ com.mbridge.msdk.foundation.error.b b;

        public d(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
            this.a = bVar;
            this.b = bVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) {
                this.b.a(a.this.b);
                this.a.b(this.b);
            }
        }
    }

    public void b(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
        p0.b(c, "postResourceFail unitId=" + bVar2);
        this.a.post(new d(bVar, bVar2));
    }

    public void a(boolean z) {
        this.b = z;
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b bVar, CampaignUnit campaignUnit, String str) {
        p0.b(c, "postCampaignSuccess unitId=" + str);
        this.a.post(new RunnableC0378a(bVar, str, campaignUnit));
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b bVar, com.mbridge.msdk.foundation.error.b bVar2) {
        this.a.post(new b(bVar, bVar2));
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b bVar, String str, int i) {
        p0.b(c, "postResourceSuccess unitId=" + str);
        this.a.post(new c(bVar, str, i));
    }
}
