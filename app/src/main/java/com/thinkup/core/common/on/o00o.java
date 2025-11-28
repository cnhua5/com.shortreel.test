package com.thinkup.core.common.on;

import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class o00o {
    public String m;
    public ConcurrentHashMap<String, o> m0;
    public int n;
    public int o;
    public int o0;
    public String om;
    public String on;
    public long oo;

    public static class o {
        public String m;
        public String n;
        public String o;
        public int o0;
        public long om;
        public int oo;

        public final String toString() {
            return "AdSourceImpressionInfo{unitId='" + this.o + "', hourTimeFormat='" + this.m + "', dateTimeFormat='" + this.n + "', dayShowCount=" + this.o0 + ", hourShowCount=" + this.oo + ", showTime=" + this.om + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public final o o(String str) {
        ConcurrentHashMap<String, o> concurrentHashMap = this.m0;
        if (concurrentHashMap != null) {
            return concurrentHashMap.get(str);
        }
        return null;
    }

    public final String toString() {
        return "PlacementImpressionInfo{format=" + this.o + ", placementId='" + this.m + "', dayShowCount=" + this.n + ", hourShowCount=" + this.o0 + ", showTime=" + this.oo + ", hourTimeFormat='" + this.om + "', dateTimeFormat='" + this.on + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    private synchronized void o(String str, o oVar) {
        try {
            if (this.m0 == null) {
                this.m0 = new ConcurrentHashMap<>(3);
            }
            this.m0.put(str, oVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
