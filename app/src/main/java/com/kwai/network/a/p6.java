package com.kwai.network.a;

import androidx.annotation.Nullable;
import androidx.browser.trusted.sharing.ShareTarget;
import com.kwai.network.a.e0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class p6 implements e0.c {
    public String d;
    public String e;
    public byte[] f;
    public final Map<String, String> a = new HashMap();
    public final Map<String, String> b = new HashMap();
    public final Map<String, Object> c = new HashMap();
    public String g = ShareTarget.METHOD_POST;

    @Override // com.kwai.network.a.e0.c
    @Nullable
    public List<String> a() {
        return null;
    }

    @Override // com.kwai.network.a.e0.c
    public String b() {
        return this.d;
    }

    @Override // com.kwai.network.a.e0.c
    public boolean d() {
        return false;
    }

    @Override // com.kwai.network.a.e0.c
    public String e() {
        return this.g;
    }

    public boolean f() {
        return true;
    }

    public boolean g() {
        return true;
    }
}
