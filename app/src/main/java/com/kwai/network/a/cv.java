package com.kwai.network.a;

import java.util.List;

/* loaded from: classes6.dex */
public class cv {
    public static final xu<yu> a = new zu();

    public static /* synthetic */ void a(cv cvVar, List list) {
        cvVar.getClass();
        if (list == null || list.isEmpty()) {
            nd.c("ReErrorReport", "reportCache 数据为空");
        } else {
            new bv(cvVar, r6.e, list).a(list);
        }
    }
}
