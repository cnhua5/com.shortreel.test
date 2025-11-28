package com.kwai.network.a;

import android.text.TextUtils;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.e0;
import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0014H\u0002J\u0016\u0010\u0016\u001a\u00020\u00112\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/kwai/network/library/adnet/idc/NetIdcThirdCdnHelper;", "", "()V", "MAX_CDN_REQUEST_COUNT", "", "TAG", "", "cdnRequestCount", "index", "isRequest", "", "thirdCdnLists", "", "checkAndRefreshLocalCdnData", "cdnConfigString", "Lcom/kwai/network/framework/adCommon/model/config/AllianceColdConfig$CdnDomainsConfig;", "onRequestContinue", "", "requestCdnNetWork", "requestBreak", "Lkotlin/Function0;", "requestContinue", "requestThirdCdn", "cdnLists", "adNet_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class d7 {
    public static boolean a;
    public static List<String> b;
    public static int c;
    public static int d;

    @NotNull
    public static final d7 e = new d7();

    public static final class a extends e0.a<AllianceColdConfig.CdnDomainsConfig> {
        public final /* synthetic */ long b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Function0 d;
        public final /* synthetic */ Function0 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, String str, Function0 function0, Function0 function02, Class cls) {
            super(cls);
            this.b = j;
            this.c = str;
            this.d = function0;
            this.e = function02;
        }

        @Override // com.kwai.network.a.e0.b
        public void a(@NotNull e0.c call, @NotNull Exception e, @NotNull e0.b.a httpResponse) throws JSONException {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
            nd.a("NetIdcThirdCdnHelper", "requestCdnNetWork onFailure");
            t6.d.a(this.c, false, System.currentTimeMillis() - this.b, httpResponse.a, e.getMessage());
            this.e.invoke();
        }

        /* JADX WARN: Removed duplicated region for block: B:67:0x013b  */
        @Override // com.kwai.network.a.e0.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(com.kwai.network.a.e0.c r12, java.lang.Object r13, com.kwai.network.a.e0.b.a r14) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 329
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.d7.a.a(com.kwai.network.a.e0$c, java.lang.Object, com.kwai.network.a.e0$b$a):void");
        }
    }

    public static final class b extends Lambda implements Function0<Unit> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            d7.a = false;
            return Unit.INSTANCE;
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() throws JSONException {
            d7.a(d7.e);
            return Unit.INSTANCE;
        }
    }

    public final void a(int i, Function0<Unit> function0, Function0<Unit> function02) throws JSONException {
        Function0<Unit> function03;
        Exception exc;
        String str;
        List<String> list = b;
        if (list != null && !list.isEmpty()) {
            List<String> list2 = b;
            if (i < (list2 != null ? list2.size() : 0)) {
                nd.a("NetIdcThirdCdnHelper", "requestCdnNetWork index = " + i);
                try {
                    List<String> list3 = b;
                    if (list3 != null) {
                        try {
                            str = list3.get(i);
                        } catch (Exception e2) {
                            exc = e2;
                            function03 = function0;
                            nd.b("NetIdcThirdCdnHelper", "requestCdnNetWork error", exc);
                            function03.invoke();
                            return;
                        }
                    } else {
                        str = null;
                    }
                    String str2 = str;
                    e0 e0Var = (e0) ServiceManager.get(e0.class);
                    try {
                        if (e0Var == null || TextUtils.isEmpty(str2)) {
                            function0.invoke();
                            return;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url", str2);
                        if (t6.c) {
                            ((ja) ia.d).a("domain_failover_cdn_reqeust_start", jSONObject);
                        }
                        m6 m6Var = new m6();
                        m6Var.d = str2;
                        Intrinsics.checkNotNullExpressionValue(m6Var, "AllianceThirdCommonReque…       .url(cdnUpdateUrl)");
                        e0Var.a(m6Var, new a(jCurrentTimeMillis, str2, function0, function02, AllianceColdConfig.CdnDomainsConfig.class));
                        return;
                    } catch (Exception e3) {
                        e = e3;
                        exc = e;
                        nd.b("NetIdcThirdCdnHelper", "requestCdnNetWork error", exc);
                        function03.invoke();
                        return;
                    }
                } catch (Exception e4) {
                    e = e4;
                    function03 = function0;
                }
            }
        }
        function0.invoke();
    }

    public static final /* synthetic */ void a(d7 d7Var) throws JSONException {
        d7Var.getClass();
        int i = c + 1;
        c = i;
        List<String> list = b;
        if (i >= (list != null ? list.size() : 0)) {
            a = false;
        } else {
            d7Var.a(c, b7.a, c7.a);
        }
    }

    public final void a(@Nullable List<String> list) {
        if (a || list == null || list.isEmpty()) {
            return;
        }
        int i = d;
        d = i + 1;
        if (i < 3) {
            b = list;
            c = 0;
            a = true;
            a(0, b.a, c.a);
            return;
        }
        t6.c = false;
        nd.a("NetIdcThirdCdnHelper", "requestThirdCdn max count = " + d);
    }
}
