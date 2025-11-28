package com.kwai.network.a;

import java.util.HashMap;

/* loaded from: classes6.dex */
public class aj {
    public Object a;
    public HashMap<String, Object> b;

    public Object a(String str) {
        HashMap<String, Object> map = this.b;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }
}
