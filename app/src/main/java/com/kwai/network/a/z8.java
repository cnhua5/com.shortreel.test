package com.kwai.network.a;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class z8 implements a9 {
    public static final List<String> WHITE_LIST;
    public List<b9<z8>> mHolders;

    static {
        ArrayList arrayList = new ArrayList();
        WHITE_LIST = arrayList;
        arrayList.add("com.kwai.network.sdk.core.logreport.report.BaseReportAction");
    }

    private b9<z8> getHolder(Class<? extends z8> cls) {
        if (z8.class.equals(cls) || WHITE_LIST.contains(cls.getName())) {
            return null;
        }
        return y7.a.get(cls);
    }

    private synchronized List<b9<z8>> getHolders() {
        try {
            if (this.mHolders == null) {
                this.mHolders = new ArrayList();
                for (Class<?> superclass = getClass(); superclass != null && z8.class.isAssignableFrom(superclass); superclass = superclass.getSuperclass()) {
                    b9<z8> holder = getHolder(superclass);
                    if (holder != null) {
                        this.mHolders.add(0, holder);
                    }
                }
            }
            List<b9<z8>> list = this.mHolders;
            if (list == null || list.isEmpty()) {
                nd.b(new IllegalStateException("no holders for class: " + getClass()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mHolders;
    }

    public void afterParseJson(@Nullable JSONObject jSONObject) {
    }

    public void afterToJson(JSONObject jSONObject) {
    }

    public void beforeToJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.a9
    public void parseJson(@Nullable JSONObject jSONObject) {
        List<b9<z8>> holders = getHolders();
        for (int size = holders.size() - 1; size >= 0; size--) {
            holders.get(size).a(this, jSONObject);
        }
        afterParseJson(jSONObject);
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() {
        List<b9<z8>> holders = getHolders();
        JSONObject jSONObject = new JSONObject();
        beforeToJson(jSONObject);
        if (holders == null) {
            return jSONObject;
        }
        for (int size = holders.size() - 1; size >= 0; size--) {
            b9<z8> b9Var = holders.get(size);
            if (b9Var != null) {
                b9Var.b(this, jSONObject);
            }
        }
        afterToJson(jSONObject);
        return jSONObject;
    }
}
