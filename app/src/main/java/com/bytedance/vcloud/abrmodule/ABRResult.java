package com.bytedance.vcloud.abrmodule;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class ABRResult {
    private List<ABRResultElement> elements = new ArrayList();

    public void add(ABRResultElement aBRResultElement) {
        this.elements.add(aBRResultElement);
    }

    public ABRResultElement get(int i) {
        return this.elements.get(i);
    }

    public int size() {
        return this.elements.size();
    }
}
