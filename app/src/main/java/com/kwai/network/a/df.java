package com.kwai.network.a;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class df {
    public final List<xe<wg, Path>> a;
    public final List<xe<Integer, Integer>> b;
    public final List<rg> c;

    public df(List<rg> list) {
        this.c = list;
        this.a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.a.add(list.get(i).a().a());
            this.b.add(list.get(i).b().a());
        }
    }

    public List<xe<wg, Path>> a() {
        return this.a;
    }

    public List<xe<Integer, Integer>> b() {
        return this.b;
    }
}
