package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public class hm {

    @NonNull
    private com.bytedance.sdk.openadsdk.core.mvp.hm fxn = new com.bytedance.sdk.openadsdk.core.mvp.hm();
    private Set<com.bytedance.sdk.openadsdk.core.mvp.hie> kg = new HashSet();

    @NonNull
    public com.bytedance.sdk.openadsdk.core.mvp.hm fxn() {
        return this.fxn;
    }

    public Set<com.bytedance.sdk.openadsdk.core.mvp.hie> kg() {
        return this.kg;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.mvp.hm hmVar) {
        if (hmVar == null) {
            hmVar = new com.bytedance.sdk.openadsdk.core.mvp.hm();
        }
        this.fxn = hmVar;
    }

    public void kg(Set<com.bytedance.sdk.openadsdk.core.mvp.hie> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        this.kg.addAll(set);
    }

    public void fxn(Set<com.bytedance.sdk.openadsdk.core.mvp.hie> set) {
        this.kg = set;
    }

    public void fxn(jz jzVar) {
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVar = this.fxn;
        if (hmVar != null) {
            hmVar.fxn(jzVar);
        }
    }
}
