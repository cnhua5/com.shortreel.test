package com.kwai.network.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0002J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/kwai/network/sdk/core/logreport/ApmReporter2;", "", "()V", "MAX_CACHE_SIZE", "", "TAG", "", "isReporting", "", "sReportCache", "Lcom/kwai/network/sdk/core/logreport/IReportCache;", "Lcom/kwai/network/sdk/core/logreport/KwaiCustomReportItem;", "realReport", "", "type", "report", "reportItem", "adCore_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class vu {
    public static volatile boolean a;
    public static final xu<yu> b;

    @NotNull
    public static final vu c = new vu();

    public static final class a extends dv {
        public final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List list, String str) {
            super(str);
            this.c = list;
        }

        @Override // com.kwai.network.a.dv
        public void a(int i, @NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            boolean z = vu.a;
            vu.a = false;
        }

        @Override // com.kwai.network.a.dv
        public void a() {
            ArrayList arrayList;
            xu<yu> xuVar = vu.b;
            List list = this.c;
            if (list == null || list.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((yu) it.next()).a);
                }
            }
            xuVar.b(arrayList);
            boolean z = vu.a;
            vu.a = false;
            long size = vu.b.size();
            nd.a("ApmReporter", "report 上报成功，本地缓存" + size);
            if (size >= 10) {
                vu.c.a("netWork");
            }
        }
    }

    static {
        hv hvVarA = hv.a();
        Intrinsics.checkNotNullExpressionValue(hvVarA, "ReportActionDBManager.getInstance()");
        b = hvVarA;
    }

    public final void a(String str) {
        nd.a("ApmReporter", ' ' + str + " 触发report 开始上报");
        if (a) {
            nd.a("ApmReporter", "report 正在上报中，不重复上报");
            return;
        }
        a = true;
        List<yu> listA = b.a(10);
        if (listA == null || listA.isEmpty()) {
            nd.c("ApmReporter", "report 数据为空");
        } else {
            new a(listA, r6.d).a(listA);
        }
    }
}
